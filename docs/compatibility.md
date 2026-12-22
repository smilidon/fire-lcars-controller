# Kindle Fire HD (KFTT): compatibility notes

The attached Fire identified itself as KFTT, stock Android API 15. ADB works and Android advertises a front camera and microphone. Those facts do not establish a working dashboard or working capture.

| Candidate | Compatibility and tradeoffs |
|---|---|
| Local fullscreen Activity + bundled LCARS page | [WebView](https://developer.android.com/reference/android/webkit/WebView) predates API 15. Reuse the [House Remote ES5 panel and allowlisted bridge](https://github.com/smilidon/omarchy-t410/tree/quattro/poweredge-t410/touchpad-omarchy/house-remote), preserving its MIT notice. Keep the HA credential on the host. Test old WebKit layout and HTTPS trust on the physical Fire. Fullscreen is not lock-task mode (the latter [requires API 21](https://developer.android.com/work/dpc/dedicated-devices/lock-task-mode)). |
| Dedicated remote display | [android-vnc-viewer manifest](https://github.com/antlersoft/android-vnc-viewer/blob/5ee8d4333f8d8bd3f9372907e044765a7a16c4a9/androidVNC/AndroidManifest.xml) declares min API 3. Trial as a separate GPL application against an isolated LCARS-only desktop. SDK floor alone does not establish secure transport, usability, or active maintenance. Does not provide tablet sensors. |
| Current WebView Kiosk | [Upstream build](https://github.com/nktnet1/webview-kiosk/blob/f53918a79c23ab1084faa86fc840b2ca88987718/app/build.gradle.kts) requires API 21. Not eligible on stock KFTT. Lowering the manifest minimum is not a compatibility fix. |

## On-demand sensors

[Front-camera selection](https://developer.android.com/reference/android/hardware/Camera#getNumberOfCameras()) starts at API 9. [MediaRecorder duration limit](https://developer.android.com/reference/android/media/MediaRecorder#setMaxDuration(int)) starts at API 3. Prefer a bounded native still or short audio capture with visible indication, immediate stop and release; do not enable an always-on camera server. [libstreaming](https://github.com/fyhertz/libstreaming/tree/3a78d2219a4cf5bc972cdc59a8f84349fda277c6) is an Apache-2.0 alternative if streaming is needed; only its MediaRecorder path is plausible on API 15.

## Selection and acceptance

No deployment draw recorded by this research note. Only draw among candidates passing the same requirements. Prefer reuse without forking until a necessary upstream change is identified.

1. Verify APK minimum SDK and digest; test actual rendering, tap accuracy and status refresh.
2. Require trusted private transport, rejection of invalid credentials and an allowlisted reversible action; never replay an offline tap on reconnect.
3. Verify independent Wi-Fi operation without USB and recovery after sleep and restart.
4. Test a fresh front-camera image and a bounded playable microphone clip separately; test stop, timeout, and sensor release. Keep captures and provisioning secrets out of GitHub.

Four existing Python bridge mock tests passed on the Dell. Live deployment and sensor acceptance are tracked separately in [issue 1](https://github.com/smilidon/fire-lcars-controller/issues/1).
