import { CONFIG } from '../config';
import { api, online } from './api';
import { storage } from './storage';

const KEY = 'chemlab.settings';

/** Load server settings (cached for offline use). Updates CONFIG.subscriptionsEnabled in place. */
export async function loadSettings(): Promise<void> {
  const cached = await storage.get<{ subscriptionsEnabled: boolean }>(KEY);
  if (cached && online()) CONFIG.subscriptionsEnabled = cached.subscriptionsEnabled;
  if (!online()) return;
  try {
    const s = await api<{ subscriptionsEnabled: boolean }>('/api/config');
    CONFIG.subscriptionsEnabled = !!s.subscriptionsEnabled;
    await storage.set(KEY, s);
  } catch { /* keep the cached or built-in value */ }
}
