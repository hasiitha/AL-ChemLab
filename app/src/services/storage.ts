import { Capacitor } from '@capacitor/core';
import { Preferences } from '@capacitor/preferences';

/** Key-value storage: native Preferences inside the iOS/Android app, localStorage in a browser. */
export const storage = {
  async get<T>(key: string): Promise<T | null> {
    try {
      const raw = Capacitor.isNativePlatform() ? (await Preferences.get({ key })).value : localStorage.getItem(key);
      return raw ? (JSON.parse(raw) as T) : null;
    } catch { return null; }
  },
  async set(key: string, value: unknown): Promise<void> {
    try {
      const raw = JSON.stringify(value);
      if (Capacitor.isNativePlatform()) await Preferences.set({ key, value: raw });
      else localStorage.setItem(key, raw);
    } catch { /* storage full or blocked: the lab still works, it just won't resume */ }
  },
  async remove(key: string): Promise<void> {
    try { if (Capacitor.isNativePlatform()) await Preferences.remove({ key }); else localStorage.removeItem(key); } catch { /* ignore */ }
  },
};

/** A stable anonymous id for this install, sent to the backend until real sign-in is added. */
export async function deviceId(): Promise<string> {
  let id = await storage.get<string>('chemlab.device');
  if (!id) { id = crypto.randomUUID(); await storage.set('chemlab.device', id); }
  return id;
}
