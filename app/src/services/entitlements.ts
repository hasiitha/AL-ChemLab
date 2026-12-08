import { CONFIG } from '../config';
import { api, online } from './api';
import { storage } from './storage';

export interface Entitlements { active: boolean; plan: string | null; expiresAt: string | null; demo?: boolean }
const KEY = 'chemlab.entitlements';
const NONE: Entitlements = { active: false, plan: null, expiresAt: null };

/** Current subscription. Online: asks the backend (cached for offline use). Demo mode: local only. */
export async function getEntitlements(): Promise<Entitlements> {
  const cached = (await storage.get<Entitlements>(KEY)) ?? NONE;
  if (!online()) return cached;
  try {
    const e = await api<Entitlements>('/api/me/entitlements');
    await storage.set(KEY, e);
    return e;
  } catch { return cached; }
}

export function canOpen(labId: string, e: Entitlements): boolean {
  if (!CONFIG.subscriptionsEnabled) return true;
  if (CONFIG.freeLabs.includes(labId)) return true;
  if (!e.active) return false;
  return !e.expiresAt || new Date(e.expiresAt) > new Date();
}

export interface CheckoutForm { action: string; fields: Record<string, string> }

/**
 * Start a subscription. Online on the web: the backend prepares a PayHere recurring payment and the
 * browser is sent to PayHere's page. Inside the store apps, in-app billing replaces this (see docs/PAYMENTS.md).
 * Demo mode: unlocks on this device only, clearly marked as a demo.
 */
export interface Customer { firstName: string; lastName: string; email: string; phone: string; address: string; city: string }

export async function subscribe(planId: string, customer?: Customer): Promise<'redirected' | 'demo'> {
  if (!online()) {
    const exp = new Date(); exp.setMonth(exp.getMonth() + (planId === 'yearly' ? 12 : 1));
    await storage.set(KEY, { active: true, plan: planId, expiresAt: exp.toISOString(), demo: true });
    return 'demo';
  }
  const form = await api<CheckoutForm>('/api/checkout/payhere', { method: 'POST', body: JSON.stringify({ plan: planId, ...customer }) });
  const f = document.createElement('form');
  f.method = 'POST'; f.action = form.action;
  for (const [k, v] of Object.entries(form.fields)) { const i = document.createElement('input'); i.type = 'hidden'; i.name = k; i.value = v; f.append(i); }
  document.body.append(f); f.submit();
  return 'redirected';
}

export async function clearDemo(): Promise<void> {
  const e = await storage.get<Entitlements>(KEY);
  if (e?.demo) await storage.remove(KEY);
}
