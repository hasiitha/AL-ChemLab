/** Number helpers shared by every lab. */
export const r2 = (x: number): string => (Math.round(x * 100) / 100).toFixed(2);
/** Round to the nearest 0.05, the resolution of a burette reading. */
export const r20 = (x: number): number => Math.round(x * 20) / 20;

/** Format a value for a worked solution: plain for ordinary sizes, a × 10^n otherwise. */
export function sci(x: number): string {
  if (!isFinite(x)) return '—';
  const e = Math.floor(Math.log10(Math.abs(x)));
  const m = x / Math.pow(10, e);
  return e >= -2 && e <= 2 ? x.toPrecision(4) : `${m.toFixed(3)} × 10^${e}`;
}

/** Mix two #rrggbb colours; t = 0 gives a, t = 1 gives b. */
export function mix(a: string, b: string, t: number): string {
  t = Math.max(0, Math.min(1, t));
  const p = (h: string) => [1, 3, 5].map((i) => parseInt(h.slice(i, i + 2), 16));
  const A = p(a), B = p(b);
  return '#' + A.map((v, i) => Math.round(v + (B[i] - v) * t).toString(16).padStart(2, '0')).join('');
}

const SUP: Record<string, string> = { '⁰': '0', '¹': '1', '²': '2', '³': '3', '⁴': '4', '⁵': '5', '⁶': '6', '⁷': '7', '⁸': '8', '⁹': '9', '⁻': '-' };

/**
 * Parse a student's typed answer. Accepts 0.000501, 5.01e-4, 5.01x10^-4, 5.01×10⁻⁴ and 5.01 × 10-4.
 * Returns NaN for anything that is not a number.
 */
export function parseNum(input: unknown): number {
  if (input == null) return NaN;
  let s = String(input).trim().replace(/\s+/g, '').replace(/−/g, '-').replace(/,/g, '');
  s = s.replace(/[⁰¹²³⁴⁵⁶⁷⁸⁹⁻]/g, (c) => SUP[c]);
  const m = s.match(/^([+-]?\d*\.?\d+)[x×X*]10\^?([+-]?\d+)$/);
  if (m) return parseFloat(m[1]) * Math.pow(10, parseInt(m[2], 10));
  return /^[+-]?\d*\.?\d+(e[+-]?\d+)?$/i.test(s) ? parseFloat(s) : NaN;
}
