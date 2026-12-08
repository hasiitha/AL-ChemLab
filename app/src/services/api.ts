import { CONFIG } from '../config';
import { deviceId } from './storage';

export const online = () => !!CONFIG.apiBase;

export async function api<T>(path: string, init: RequestInit = {}): Promise<T> {
  const res = await fetch(CONFIG.apiBase + path, {
    ...init,
    headers: { 'Content-Type': 'application/json', 'X-Device-Id': await deviceId(), ...(init.headers || {}) },
  });
  if (!res.ok) throw new Error(`${res.status} ${await res.text()}`);
  return res.status === 204 ? (undefined as T) : ((await res.json()) as T);
}
