# XAUUSD Smart SMC Pro — Android project

Android app for indicative XAUUSD technical analysis. It is **not** a broker terminal and cannot place, modify, or close trades.

## Features
- TradingView OANDA:XAUUSD chart with M5, M15 and H1 views.
- M5 / M15 / H1 rule-based market bias.
- Closed-candle swing-break checks, BOS, simple CHoCH, three-candle FVG, liquidity-sweep candidates, premium/discount and an opposite-candle OB candidate label.
- Multi-timeframe confirmation before displaying a trade plan.
- Entry, structural stop, TP1 (1.5R), TP2 (2.5R), confluence score and local signal history.
- Android local notifications while the app is open and refreshing.
- No API key, broker login, auto trading or order execution.

## Build an installable APK with GitHub Actions
This source project is not itself an APK. The included workflow compiles a debug APK in GitHub's hosted Android build environment.

1. Download and extract the ZIP archive.
2. Create a GitHub repository and upload the **contents** of the `XAUUSD_SMC_Android` folder to the repository root. Keep the hidden `.github` folder and its workflow file.
3. Open the repository's **Actions** tab. Select **Build Android APK** and press **Run workflow**.
4. When the workflow completes successfully, open that run and download artifact **XAUUSD-Smart-SMC-debug-apk**.
5. Extract `app-debug.apk`, copy it to the Android phone, tap it, and allow installation from that source if Android asks.

The workflow also runs automatically after a push to the `main` branch.

## Market-data limitations — read before use
The app requests Yahoo Finance's unofficial chart endpoint for `XAUUSD=X` at 5m, 15m and 60m intervals. This is not a documented or guaranteed market-data API. It can be delayed, blocked, incomplete or discontinued. The chart is a separate TradingView OANDA:XAUUSD embed, so its quote can differ from Yahoo's indicative data and from Exness. Check the live quote, spread and candles on the broker platform before considering any setup.

## Analysis limitations
The SMC labels are transparent technical heuristics, not verified institutional order flow. CHoCH and OB are simplified candidates, not definitive detections. The app excludes the latest potentially forming candle from its calculations, but feed timing and candle revisions can still affect results. Signals can be wrong; no win rate or profit is promised. Do not rely on this app alone for financial decisions.

## Notifications
Notifications are generated locally when a newly confirmed M5/M15 signal is detected during the in-app 60-second refresh loop. Background push notifications when the app is closed are not implemented.
