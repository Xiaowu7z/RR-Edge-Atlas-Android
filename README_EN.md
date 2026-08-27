# RR Edge Atlas Android

> 📱 **Android edition** · 💻 [RR Edge Atlas for desktop](https://github.com/Xiaowu7z/RR-Edge-Atlas) · 💬 [RR-vps community](https://t.me/GMgP4NG7lncwZGE1)

[中文](README.md) · [English](README_EN.md)

RR Edge Atlas Android evaluates domain-entry quality locally on an Android device. It pins candidate IPs while preserving SNI, Host, and certificate validation, then uses staged transfer tests and worst-address-first ranking to identify stable entries for the current device and network.

## Install and update

Current release: **2.8.0** (versionCode 22)

- [Add to Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.cfoptimizer%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FXiaowu7z%2FRR-Edge-Atlas-Android%22%2C%22author%22%3A%22Xiaowu7z%22%2C%22name%22%3A%22RR%20Edge%20Atlas%20Android%22%7D)
- [Download RR-Edge-Atlas-Android-2.8.0.apk](https://github.com/Xiaowu7z/RR-Edge-Atlas-Android/releases/download/v2.8.0/RR-Edge-Atlas-Android-2.8.0.apk)
- [All Android releases](https://github.com/Xiaowu7z/RR-Edge-Atlas-Android/releases)

### Installing and using Obtainium

1. Open the [official latest Obtainium release](https://github.com/ImranR98/Obtainium/releases/latest). Most modern Android phones use `app-arm64-v8a-release.apk`; choose the universal `app-release.apk` if you are unsure. Obtainium is also available from [F-Droid](https://f-droid.org/packages/dev.imranr.obtainium.fdroid/).
2. Install Obtainium. Android may ask you to allow the current browser or file manager to install this APK.
3. Tap **Add to Obtainium** above, open the link with Obtainium, and confirm `RR Edge Atlas Android`.
4. The first install or update may ask you to allow Obtainium to install unknown apps. Grant that permission, return to Obtainium, and tap Install or Update.
5. Later, refresh Obtainium or run an update check to download and install new releases.

If the one-tap link does not open, use Add App in Obtainium and paste:

```text
https://github.com/Xiaowu7z/RR-Edge-Atlas-Android
```

APK SHA-256: `3758d8938ba573221caa83a2bd6f148eb43e88ca7f28cd8e74525242172764e7`.

Obtainium should track this repository rather than the mixed desktop/Android release repository. Existing entries that track `Xiaowu7z/RR-Edge-Atlas` must be removed or edited because adding a dedicated repository does not migrate an Obtainium source automatically. The original repository continues to contain both desktop and Android source; this repository is the dedicated Android download and update channel.

Android 2.8.0 starts using a dedicated release certificate. Devices with 2.7.1 installed must uninstall it first. Releases after 2.8.0 retain the same `com.cfoptimizer` application ID and release certificate, so they can upgrade in place.

## Features

- Independent IPv4, IPv6, and dual-stack benchmarks.
- Balanced and Asia entry-hunting modes.
- Built-in 1,000-domain seed pool plus custom domain input.
- TXT, CSV, TSV, JSON, Base64, and HTTP/HTTPS subscription imports.
- Final Address Floor, failed probes counted as zero, success-rate, variance, TTFB, and best/worst-IP ranking.
- Safe Cloudflare CNAME create/update with conflict protection.
- Up to 50 local history entries.

The app requests only Internet and network-state permissions. File import uses Android's system document picker and does not request broad storage access.

## Build

JDK 17 and Android SDK 34 are required. The repository includes a Gradle Wrapper:

```bash
./gradlew :logic-tests:check :app:lintDebug :app:assembleDebug
```

Release signing is injected outside the repository. See [RELEASE_SIGNING.md](RELEASE_SIGNING.md) for the certificate fingerprint, environment variables, GitHub Secrets, and mandatory release checks.

## Scope

This project is intended only for personal network-quality evaluation and domain selection on networks you own or are authorized to test. It does not provide port scanning, vulnerability testing, stress testing, or access-control bypass features. Follow applicable laws, provider policies, and service terms.

Cloudflare, Android, and other names and marks belong to their respective owners. This is an independent, unofficial project and is not affiliated with, sponsored by, or endorsed by those providers. See [NOTICE.md](NOTICE.md).
