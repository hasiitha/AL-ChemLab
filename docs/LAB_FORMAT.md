# Lab data format

Each practical is a data pack, `app/src/labs/<id>/lab.json`, played by a runtime module. Labs of the same kind share a runtime: Practicals 14, 19, 20, 36, 44 and 45 are all titrations and will reuse the same pieces. Adding a lab should mostly mean writing its JSON and its reactions, not new code.

## Top-level fields

| Field | Meaning |
|---|---|
| `id`, `number` | `p19`, `19`. The id is also the URL hash (`#lab-p19`) and the backend lab id. |
| `title`, `shortTitle`, `aim`, `unit` | Shown in the catalogue and the lab header. `title` matches the NIE handbook. |
| `runtime` | Which runtime plays it, e.g. `titration-redox-v1`. |
| `version` | Bump when the data changes, so saved in-progress attempts can be migrated or reset. |
| `constants` | Numbers the chemistry uses: concentrations, molar masses, volumes, tolerances. |
| `colours` | Reagent and solution colours as `#rrggbb`. Real colours, not decoration. |
| `zones` | Lab map zones: `id`, `name`, position and size on the 400 × 500 map, optional `lock` text for zones not used in this practical. |
| `glassware`, `chemicals` | Items on the shelves. `needed: false` items are distractors: picking one explains it is not needed. Chemicals carry `colour`, `amberBottle`, `solid`. |
| `washable` | Items that must be washed before use. |
| `steps` | The procedure, in order: `phase`, `title`, `zone`, `done` (a condition), `why` (the explanation shown on tap and in timers). |
| `calculation` | Questions the student answers at the end: `label`, `unit`, `placeholder`, `check` (a named marking rule in the runtime), `tolerance`. |

## Conditions

A step's `done` is data, evaluated against the lab state by `app/src/engine/conditions.ts`:

```json
{ "path": "bal.m1", "op": "notNull" }
{ "path": "vf.mixed", "op": "gte", "value": 10 }
{ "all": [ { "path": "bu.filled" }, { "not": { "path": "funnelAt", "op": "eq", "value": "burette" } } ] }
{ "fn": "concordant" }
```

Ops: `truthy` (default), `notNull`, `eq`, `gt`, `gte`, `lt`. `fn` names a check the runtime provides when a rule is too specific for the data, such as "two accurate titres within 0.10 cm³".

## Runtime contract

A runtime exports `mount(root, data, ctx)` and returns `{ unmount }`. The shell passes:

- `ctx.saved`: the last saved state, to resume an attempt.
- `ctx.save(state)`: called every few seconds and on exit.
- `ctx.finish(result)`: called once the calculation is checked. The shell stores it on the device and sends it to the backend.
- `ctx.exit()`: back to the catalogue.

## Rules for new labs

- Procedures, readings and expected observations follow the NIE handbook and standard practice. Anything taken from elsewhere is noted in the lab's README.
- Every step has a `why`. Every mistake the runtime detects has a short title and a why.
- Readings are typed by the student at eye level. Nothing that a student would measure is shown as a number before they read it.
