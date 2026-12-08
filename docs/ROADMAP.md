# Roadmap and lab tracker

This file is the running record of what is built and what is next. Update it in the same change as any lab work.

## Phases

1. **Engine, toolkit and the measuring/titration family.** Practicals 3–6, 14, 19, 20, 36–38, 44, 45. These share the balance, measuring cylinder, pipette, burette and volumetric flask.
2. **Test-tube and qualitative labs.** Practicals 10, 11, 13, 15, 16, 18, 21–29. Needs a reaction-and-observation engine (colours, precipitates, gas tests, flame colours).
3. **Everything else.** Gases, heating, energetics, kinetics, equilibrium, electrochemistry, industrial labs and demonstrations: 1, 2, 7–9, 12, 17, 30–35, 39–43.
4. **Release.** Accounts and sign-in, store billing through RevenueCat, App Store and Google Play submission, privacy policy. Runs alongside phase 2.

## Done in 0.1.0

- App shell: catalogue of all 45 practicals, unit filter, free and locked labs, paywall, suggestion page.
- Lab data format (`docs/LAB_FORMAT.md`) and condition language; Practical 19 moved onto it.
- Shared toolkit of equipment drawings (`app/src/toolkit/glassware.js`).
- Backend: device accounts, entitlements, PayHere recurring checkout and verified notifications, RevenueCat webhook, results, suggestions with weekly digest and review API, optional GitHub Issues copy.

## Done in 0.1.1

- Subscriptions switch, off for v1: all labs free, paywall hidden, checkout closed. Backend setting `CHEMLAB_SUBSCRIPTIONS_ENABLED` overrides the app at start-up.

## Done in 0.1.1 (deploy)

- GitHub Pages workflow for the web app; Heroku setup (Procfile, Java 21, Postgres via buildpack) and deploy workflow for the backend.
- Native Android and iOS projects (Capacitor 6) with icons and splash screens; Android workflow for test APKs and signed Play Store bundles. See `docs/DEPLOY.md`.

## Next

- Split the Practical 19 runtime further: move balance, pipette, burette and reading views into toolkit components that other labs mount.
- Build Practicals 3 and 4 (free labs) on those components.
- Sign-in (email or Google) so a subscription follows a student across devices.
- Flyway migrations instead of `ddl-auto: update`.

## All 45 practicals

| # | Practical | Phase | Status | Free |
|---|---|---|---|---|
| 1 | Demonstrating properties of cathode rays | 3 | To build |  |
| 2 | Displaying the shapes of molecules and ions by using models | 3 | To build |  |
| 3 | Handling glassware and four beam balance | 1 | To build | Yes |
| 4 | Preparation of standard solutions | 1 | To build | Yes |
| 5 | Experimental determination of the molar volume of a gas | 1 | To build |  |
| 6 | Experimental determination of relative atomic mass of magnesium using molar volume of hydrogen gas | 1 | To build |  |
| 7 | Experimental determination of the enthalpy of acid/base neutralization | 3 | To build |  |
| 8 | Validation of Hess law through experiments | 3 | To build |  |
| 9 | Comparison of reactions of s block metals with air, water, and acids | 3 | To build |  |
| 10 | Identification of elements in compounds by the flame test (Li, Na, K, Ca, Ba, Sr) | 2 | To build |  |
| 11 | Identification of anions (halides, SO₄²⁻, SO₃²⁻, S₂O₃²⁻, S²⁻, CO₃²⁻, NO₃⁻) | 2 | To build |  |
| 12 | Showing the presence of nitrogen in air by experiment | 3 | To build |  |
| 13 | Identification of halides | 2 | To build |  |
| 14 | Standardization of a solution of thiosulphate ions using KIO₃ and KI | 1 | To build |  |
| 15 | Identification of ammonia gas and ammonium salts | 2 | To build |  |
| 16 | Testing solubility of salts of s block elements | 2 | To build |  |
| 17 | Testing thermal stability of nitrates and carbonates of s block elements | 3 | To build |  |
| 18 | Identification of the colours of complex ions in aqueous medium | 2 | To build |  |
| 19 | Determination of the concentration of a ferrous ion solution using acidified potassium permanganate | 1 | Playable | Yes |
| 20 | Determination of the concentration of a KMnO₄ solution using acidified standard K₂C₂O₄ solution | 1 | To build |  |
| 21 | Observing the colours of the complexes of Cu(II), Ni(II) and Co(II) salts with hydrochloric acid and ammonia solutions | 2 | To build |  |
| 22 | Experimental observations of different oxidation states (+2, +4, +6, +7) of manganese-containing compounds using redox reactions | 2 | To build |  |
| 23 | Tests to identify Ni²⁺, Fe²⁺, Fe³⁺, Cu²⁺ and Cr³⁺ ions using NaOH and NH₃ | 2 | To build |  |
| 24 | Observation of reactions and properties of alkenes and alkynes | 2 | To build |  |
| 25 | Examination of the properties of alcohols | 2 | To build |  |
| 26 | Examination of the properties of phenol | 2 | To build |  |
| 27 | Tests for aldehydes and ketones | 2 | To build |  |
| 28 | Examination of the properties of carboxylic acids | 2 | To build |  |
| 29 | Tests for aniline | 2 | To build |  |
| 30 | Experimental determination of the effect of acid concentration on the reaction rate between Mg and acids | 3 | To build |  |
| 31 | Experimental determination of the effect of concentration on the reaction rate between Na₂S₂O₃ and HNO₃ | 3 | To build |  |
| 32 | Experimental determination of the order of reaction with respect to Fe³⁺ for the reaction between Fe³⁺ and I⁻ | 3 | To build |  |
| 33 | Experimental study of the characteristics of a dynamic equilibrium system using the Fe³⁺ and SCN⁻ system | 3 | To build |  |
| 34 | Experimental study of the effect of temperature on the equilibrium system of NO₂ and N₂O₄ | 3 | To build |  |
| 35 | Experimental determination of the acidic/basic/neutral nature of aqueous salt solutions by testing pH | 3 | To build |  |
| 36 | Titration between Na₂CO₃ and HCl using phenolphthalein and methyl orange | 1 | To build |  |
| 37 | Experimental determination of the solubility product of Ca(OH)₂ | 1 | To build |  |
| 38 | Experimental determination of the distribution coefficient of ethanoic acid between water and 2-butanol | 1 | To build |  |
| 39 | Experimental determination of the relative position of commonly available metals in the electrochemical series | 3 | To build |  |
| 40 | Preparation of standard Ag(s), AgCl(s)|Cl⁻(aq) electrode | 3 | To build |  |
| 41 | Preparation of a soap sample in the laboratory | 3 | To build |  |
| 42 | Extracting essential oil by steam distillation | 3 | To build |  |
| 43 | Preparation of biodiesel | 3 | To build |  |
| 44 | Determination of the percentage of acetic acid in vinegar | 1 | To build |  |
| 45 | Determination of dissolved oxygen level in water by the Winkler method | 1 | To build |  |
