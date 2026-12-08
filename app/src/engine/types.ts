import type { Cond } from './conditions';

/** A lab's data pack: everything that changes from practical to practical. */
export interface LabData {
  id: string;
  number: number;
  unit: string;
  version: number;
  title: string;
  shortTitle: string;
  aim: string;
  /** Which runtime module plays this lab (labs of the same kind share one). */
  runtime: string;
  constants: Record<string, number>;
  colours: Record<string, string>;
  zones: Zone[];
  glassware: Item[];
  chemicals: Chemical[];
  washable: string[];
  steps: Step[];
  calculation: CalcQuestion[];
}
export interface Zone { id: string; name: string; x: number; y: number; w: number; h: number; lock?: string }
export interface Item { id: string; name: string; short: string; needed: boolean }
export interface Chemical extends Item { colour: string; amberBottle?: boolean; solid?: boolean }
export interface Step { phase: string; title: string; zone: string; done: Cond; why: string }
export interface CalcQuestion { label: string; unit: string; placeholder: string; check: string; tolerance: number }

/** What the app shell gives a lab runtime. */
export interface LabContext {
  /** Saved in-progress state, or null for a fresh start. */
  saved: unknown | null;
  save(state: unknown): void;
  /** Called once the student has checked their calculation. */
  finish(result: LabResult): void;
  exit(): void;
}
export interface LabResult {
  labId: string;
  mode: 'practice' | 'exam';
  techniqueMistakes: { key: string; text: string }[];
  calcScore: number;
  calcOutOf: number;
  readings: unknown;
  finishedAt: string;
}
export interface LabRuntime { unmount(): void }
