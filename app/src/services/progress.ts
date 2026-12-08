import type { LabResult } from '../engine/types';
import { api, online } from './api';
import { storage } from './storage';

const stateKey = (labId: string) => `chemlab.state.${labId}`;
const RESULTS = 'chemlab.results';

export const loadState = (labId: string) => storage.get<unknown>(stateKey(labId));
export const saveState = (labId: string, s: unknown) => storage.set(stateKey(labId), s);
export const clearState = (labId: string) => storage.remove(stateKey(labId));

export async function results(): Promise<LabResult[]> { return (await storage.get<LabResult[]>(RESULTS)) ?? []; }

/** Keep every finished attempt on the device, and send it to the backend when online. */
export async function recordResult(r: LabResult): Promise<void> {
  const all = await results();
  all.push(r);
  await storage.set(RESULTS, all.slice(-200));
  if (online()) { try { await api('/api/results', { method: 'POST', body: JSON.stringify(r) }); } catch { /* retried on the next sync */ } }
}

export function bestFor(all: LabResult[], labId: string): LabResult | undefined {
  return all.filter((r) => r.labId === labId).sort((a, b) => (b.calcScore - b.techniqueMistakes.length) - (a.calcScore - a.techniqueMistakes.length))[0];
}
