import type { LabContext, LabData, LabRuntime } from '../engine/types';

/** Lab data packs and the runtime that plays each one. Loaded only when a lab is opened. */
export const LAB_LOADERS: Record<string, () => Promise<{ data: LabData; mount: (root: HTMLElement, data: LabData, ctx: LabContext) => LabRuntime }>> = {
  p19: async () => {
    const [data, rt] = await Promise.all([import('./p19/lab.json'), import('./p19/runtime.js')]);
    return { data: data.default as unknown as LabData, mount: rt.mount as any };
  },
};
