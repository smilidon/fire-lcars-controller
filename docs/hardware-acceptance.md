# KFTT hardware acceptance

A LAN connection while USB is attached is not an unplugged test. An app restart is not a device reboot. Do not publish photos, audio, pairing secrets, endpoint settings or private APKs as evidence.

Already observed: the paired Activity recovered live status after force-stop/relaunch. A device-side helper changed and restored mute. Synthetic JPEG and AAC/MP4 uploads were validated. A signed revision now limits idle camera preview to 30 seconds; the timer passed a sensor-free Android framework test, not a physical preview test.

With someone at the unlocked Fire:

1. Open preview, leave it untouched and time its return to LCARS. Expect about 30 seconds and no Send prompt. Reopen preview, check the picture updates, cancel, and reopen. A stale PID in Android's camera dump is not proof either way.
2. Photograph a non-sensitive subject. Choose Keep; confirm the panel returns and no Dell upload is created. Repeat with Send; verify a positive storage receipt and a decodable JPEG privately.
3. Request a short microphone clip. Decline once; verify no recording. Approve a new request, record a harmless test phrase, check the visible indicator stops within the requested limit and confirm playback privately. Reopen the microphone to verify release. Remove disposable test media.
4. Note the current state of an idle player. Disconnect USB, refresh the panel, change mute from the touchscreen and restore the recorded state. Confirm fresh bridge requests for both actions, not cached status.
5. Reboot the Fire without USB. Check Wi-Fi reconnection, pairing persistence and whether LCARS opens automatically or needs manual launch. Verify fresh status. Leave the home panel open.

Record pass/fail per step. A successful host-side test, installation or presence of a sensor permission does not substitute for these checks.
