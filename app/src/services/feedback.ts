import { api, online } from './api';
import { storage } from './storage';

export type FeedbackKind = 'bug' | 'improvement' | 'new-lab' | 'content';
export interface Feedback { kind: FeedbackKind; labId: string | null; title: string; details: string; contact: string; appVersion: string; createdAt: string }

const OUTBOX = 'chemlab.feedback.outbox';

/** Send a suggestion. Offline (or demo mode) it waits in an outbox and is sent on the next flush. */
export async function sendFeedback(f: Feedback): Promise<'sent' | 'queued'> {
  if (online()) {
    try { await api('/api/feedback', { method: 'POST', body: JSON.stringify(f) }); return 'sent'; } catch { /* fall through to the outbox */ }
  }
  const box = (await storage.get<Feedback[]>(OUTBOX)) ?? [];
  box.push(f);
  await storage.set(OUTBOX, box.slice(-50));
  return 'queued';
}

export async function flushOutbox(): Promise<void> {
  if (!online()) return;
  const box = (await storage.get<Feedback[]>(OUTBOX)) ?? [];
  const left: Feedback[] = [];
  for (const f of box) { try { await api('/api/feedback', { method: 'POST', body: JSON.stringify(f) }); } catch { left.push(f); } }
  await storage.set(OUTBOX, left);
}

export async function queued(): Promise<number> { return ((await storage.get<Feedback[]>(OUTBOX)) ?? []).length; }
