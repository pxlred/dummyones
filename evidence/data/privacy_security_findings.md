# Auvalys 5.0.0 — privacy and security findings

Source: `decompiled/auvalys-5.0.0/` (jadx 1.5.3). Paths below are relative to that folder.
These are observations about what the code does. None of them proves misuse; the issue is that a
closed-source app cannot be checked by anyone outside the developer.

| Severity | Finding | Where |
|---|---|---|
| High | In-app Google sign-in (`accounts.google.com/ServiceLogin?continue=https://music.youtube.com`), then reads Google session cookies `SAPISID`, `__Secure-1PAPISID`, `__Secure-3PAPISID` | `sources/defpackage/xu.java:110`, `sources/defpackage/wq3.java:239` |
| Medium | Reads Spotify session cookie `sp_dc`; app text says "Your Spotify sign-in stays only on this phone" | `sources/defpackage/ih8.java:454`, `resources/res/values-en/strings.xml:2354` |
| High | Own backend; base URL stored AES-GCM encrypted, key = SHA-256("7c2cfaa26f91590d1c198e60abded7fd" ‖ SHA-256(signing certificate DER)), AAD = entry name. `server.base` decrypts to `https://srv.auvalys.id` | `sources/defpackage/ir7.java:8`, `sources/defpackage/hr7.java:96,150,184`, `sources/defpackage/s5.java:29` |
| High | Uploads with an Auvalys account: `PUT /v1/backup`, `PUT /v1/users/me/stats`, `PUT /v1/users/me/taste`, `PUT /v1/users/me/username`, `PUT /v1/users/me/avatar`; social: `/v1/rooms`, `/v1/temu`, `/v1/invites/` | `sources/defpackage/s5.java:929`, `sw6.java:387`, `vz8.java:397` |
| High | Self-update: `REQUEST_INSTALL_PACKAGES` + `UPDATE_PACKAGES_WITHOUT_USER_ACTION`; update APK URL hidden in encrypted config (`server.update.apk`); installs with `setRequireUserAction(2)` (USER_ACTION_NOT_REQUIRED) | `resources/AndroidManifest.xml:22-23`, `sources/defpackage/ht6.java:666` |
| Medium | Permissions: camera, microphone (+ foreground microphone service), overlay, boot, exact alarms, read audio | `resources/AndroidManifest.xml` |
| Low | Account sign-in returns through custom scheme `auvalys://auth/done` (claimable by other apps) | `sources/com/auvalys/music/feature/account/auvalys/AuthDoneActivity.java:51` |
| — | No privacy policy linked inside the app (only two Spotify sign-in statements) | `resources/res/values-en/strings.xml` |

Not found / good practice: no third-party analytics or crash SDKs; cleartext traffic disabled, system CAs only
(`resources/res/xml/network_security_config.xml`); `allowBackup="false"`; settings backup skips keys containing
cookie/token/sapisid/sp_dc/password/... (`sources/defpackage/ts7.java:10`).

Only `server.base` was decrypted for this analysis. The other encrypted entries (including an API key) were left alone.
