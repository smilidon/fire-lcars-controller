# Kindle Fire HD 7 (2012): stock OS hardware results

The LCARS panel runs on the KFTT model with stock Fire OS 7.5.1 (Android 4.0.3). No OS replacement was needed for these checks.

- **Startup:** After a real reboot the system delivered the boot event and the panel activity resumed without a USB launch command. This did not replace Amazon Home or dismiss the lock screen.
- **LAN readings:** The Chair screen displayed house load and grid import. The bridge logged six consecutive successful panel requests two seconds apart after native helper calls were serialized. That short run is not a long-term reliability test.
- **Lights over Wi-Fi:** The installed helper read the inventory twice, three seconds apart. Both replies matched the bridge on all 11 labels and states. Both had the same revision, so this did not test a change of state. USB launched the test; the requests travelled over Wi-Fi. No light command was sent.
- **Lights on screen:** Browser tests cover state changes, stale readings and viewport sizes. A complete comparison of the Fire's Lights screen with the bridge and a reversible physical light test are still pending.
- **USB display:** The installed panel requests that an already-lit display stay on while the panel is in the foreground on USB power. Pause and unplug transitions were tested in simulation, not by timing the physical screen.
- **Camera and microphone:** The device reports both. The panel has local confirmation and separate send controls. Those code checks do not establish successful capture or transfer on this device.

For the next hardware check, unlock normally, open Lights, and compare the visible labels and states with a fresh bridge reading before sending any light command.

## Why the local panel was tested

Of the three [researched candidates](compatibility.md), the local WebView panel reused House Remote and demonstrated live Chair readings on this Fire. The dedicated VNC viewer does not by itself provide the tablet camera or microphone. The reviewed WebView Kiosk release requires API 21; this Fire runs API 15. No two candidates have passed the same hardware acceptance checks, so there is no random deployment draw to report.
