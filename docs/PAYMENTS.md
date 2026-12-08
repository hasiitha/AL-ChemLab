# Payments and subscriptions

## The switch

Subscriptions are **off in v1**: every lab is free, there is no Subscribe tab, and the checkout endpoint refuses requests.

- Backend: `CHEMLAB_SUBSCRIPTIONS_ENABLED=true` turns them on. The app reads it from `GET /api/config` on start, so no new app build is needed.
- App without a backend (or before it is reachable): `VITE_SUBSCRIPTIONS_ENABLED=true` at build time. The last value from the backend is cached for offline use.

When on, the free labs are listed in `app/src/config.ts` (`freeLabs`) and everything else needs an active subscription.

## Where students pay

| Where the app runs | How they pay | How we hear about it |
|---|---|---|
| Web and PC | PayHere Recurring API (LKR, cards, local methods) | PayHere posts to `/api/webhooks/payhere`; the `md5sig` is verified before anything changes |
| iPhone and iPad | App Store in-app subscription | RevenueCat posts to `/api/webhooks/revenuecat` |
| Android | Google Play subscription | RevenueCat posts to `/api/webhooks/revenuecat` |

Apple and Google require their own billing for digital content inside store apps, so the store builds must not show the PayHere form. In the Capacitor build, replace `subscribe()` in `app/src/services/entitlements.ts` with the RevenueCat Capacitor SDK and set its `appUserID` to the device id, so purchases land on the same backend user.

## Setup checklist

1. Register the business and apply for a PayHere business account. Test with a sandbox merchant first (`PAYHERE_SANDBOX=true`).
2. Set `PAYHERE_MERCHANT_ID`, `PAYHERE_MERCHANT_SECRET`, `PAYHERE_RETURN_URL`, `PAYHERE_CANCEL_URL`, `PAYHERE_NOTIFY_URL` (must be a public HTTPS URL to the backend).
3. Set real prices: `CHEMLAB_PRICE_MONTHLY`, `CHEMLAB_PRICE_YEARLY` (LKR), and the same names and prices in `app/src/config.ts` and in the stores.
4. Apple Developer and Google Play developer accounts; create the subscription products; enrol in Apple's Small Business Program and check Google's reduced service fee tier.
5. RevenueCat project linked to both stores; webhook to `/api/webhooks/revenuecat` with an Authorization value equal to `REVENUECAT_WEBHOOK_AUTH`.

## Access rules

- A subscription gives access while `status = ACTIVE` and `expiresAt` is in the future.
- PayHere: access runs to the next charge date plus one day. A stopped subscription keeps access until then.
- The app caches the last known status so free and unlocked labs work offline.
