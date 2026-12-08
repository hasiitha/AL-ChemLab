/**
 * Step-completion conditions, written as data in each lab's JSON file.
 *
 *   { "path": "bal.m1", "op": "notNull" }
 *   { "path": "vf.mixed", "op": "gte", "value": 10 }
 *   { "all": [ ... ] }   { "any": [ ... ] }   { "not": { ... } }
 *   { "fn": "concordant" }   // a named check the lab runtime provides
 */
export type Cond =
  | { path: string; op?: 'truthy' | 'eq' | 'gt' | 'gte' | 'lt' | 'notNull'; value?: unknown }
  | { all: Cond[] }
  | { any: Cond[] }
  | { not: Cond }
  | { fn: string };

export type CondFns = Record<string, (state: any) => boolean>;

export function getPath(obj: any, path: string): any {
  return path.split('.').reduce((o, k) => (o == null ? undefined : o[k]), obj);
}

export function evalCond(c: Cond, state: any, fns: CondFns = {}): boolean {
  if ('all' in c) return c.all.every((x) => evalCond(x, state, fns));
  if ('any' in c) return c.any.some((x) => evalCond(x, state, fns));
  if ('not' in c) return !evalCond(c.not, state, fns);
  if ('fn' in c) {
    const f = fns[c.fn];
    if (!f) throw new Error(`Unknown condition function: ${c.fn}`);
    return !!f(state);
  }
  const v = getPath(state, c.path);
  switch (c.op ?? 'truthy') {
    case 'truthy': return !!v;
    case 'notNull': return v != null;
    case 'eq': return v === c.value;
    case 'gt': return typeof v === 'number' && v > (c.value as number);
    case 'gte': return typeof v === 'number' && v >= (c.value as number);
    case 'lt': return typeof v === 'number' && v < (c.value as number);
  }
}
