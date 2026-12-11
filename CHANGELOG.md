# Changelog

## 1.3.6

- Added scheduled dimming startup and shutdown, with optional daily repetition.
- Custom presets now save color strength separately from preview dimming.
- Redesigned preset saving with a color-slot picker and clear overwrite confirmation.
- Refined the dimming scale, color previews, timer controls, and translations.

## 1.3.5.1

- Added experimental color strength to the custom filter editor. Each preset saves its color and strength together.
- Distinguished preview dimming from the saved color strength.
- Changed the default scheduled shutdown time to 06:00 for users without a saved time.

## 1.3.5

- Added optional scheduled overlay startup and shutdown, with individual clock times and opt-in daily repetition.
- Added compact, independently expandable timer settings with upcoming-action status and direct numeric time entry.
- Aligned the full 0–99 intensity scale with the available overlay opacity range while retaining window-opacity rendering for touch compatibility.
- Removed the experimental high-dimming warning, slider color changes, and intensity detent.
- Made debug builds install alongside the release app as Darken Debug, with separate app data and permissions.

## 1.3.4

- Refined the main screen layout for compact displays and temporarily kept portrait orientation.
- Added independent intensity previews for custom colors and refined color editing, preset handling, and related translations.
- Added widget placement settings and refined widget, notification, and launcher presentation.
- Improved notification-permission guidance and system-settings navigation with fallbacks.
- Refactored overlay and screen state management for more reliable synchronization across the app, Quick Settings tile, widget, and notifications.
- Added regression tests and completed architecture and lint cleanup.

## 1.3.2

- Save custom filter colors in three reusable presets. Built-in colors use their names, and other colors use their slot numbers.
- Load or reset presets from the color picker. Tap a selected palette color again to clear the selection.
- Keep preset controls visible while entering a hex color on smaller screens.
- Remember whether the filter color card is expanded and synchronize dimming controls with the Quick Settings tile and widget.
- Refine the home screen widget and disable Android backup and device-to-device transfer for app data.

## 1.3.1

- Fixed a bright strip near the camera cutout when dimming full-screen apps.
- Made Darken’s notification optional on Android 13 and newer. Existing notification permissions carry over on update.
- Gave the Quick Settings tile a monochrome icon based on the Darken logo.
- Replaced the Settings icon on the main screen with a symmetrical gear.
- Simplified the privacy policy dialog by removing its duplicate dismiss button.

## 1.3.0

- Added Simplified Chinese UI translation
- Synchronized notification dimming controls with the open app
- Stopped the overlay when the app is dismissed from Recents
- Made the status card toggle dimming
- Show a rainbow swatch for the inactive custom color option
- Added F-Droid metadata and Gradle distribution checksum

## 1.2.7

- Custom color: rainbow swatch opens a hue slider for a wider choice of tints
- Live color preview while dragging the slider; choice is saved when you release
- Hex field: fixed `#` prefix, uppercase digits, smoother typing
- Fix: hue slider no longer jumps to the start at the far right

## 1.2.6

- Minor fixes

## 1.2.5

- Minor fixes

## 1.2.4

- Home screen widget (1×1): toggle dimming on/off from the launcher
- Widget active/inactive state synced with overlay (gold frame when on)
- System widget corner radius and compact inset layout (Android 12+)
- Shared refresh for widget and Quick Settings tile

## 1.2.3

- Quick Settings: “Add tile” button in settings (Android 13+, system placement dialog)
- Android 12: manual tile add hint only (no broken settings link)
- QS tile shows active/inactive state matching overlay (subtitle On/Off)
- Fix: tile background updates on first tap while Quick Settings stays open
- Long-press tile opens the app

## 1.2.2

- Interactive notification redesign (larger controls, tap highlight, current level display)
- Separate compact layout for collapsed notification shade
- Dimming steps in notification: −10 / −2 / +2 / +10
- Fix: app ON/OFF toggle syncs when overlay is stopped from notification

## 1.2.1

- GUI optimizations (header card layout, intensity card)
- Minor feature tweaks (tap default intensity to apply, Quick Settings tile, notification mode in settings)
- General polish and small fixes

## Earlier releases

See git tags (`v1.0` … `v1.1.1`) and commit history.
