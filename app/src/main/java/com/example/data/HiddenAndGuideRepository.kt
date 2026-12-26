package com.example.data

import com.example.model.AccessTier
import com.example.model.ActivityStatus
import com.example.model.BlueprintSlot
import com.example.model.GuideStep
import com.example.model.HiddenActivity
import com.example.model.SafetyWarning

object HiddenAndGuideRepository {

    val hiddenActivities: List<HiddenActivity> = listOf(
        HiddenActivity(
            id = "h_notif_hist",
            name = "Notification History Log",
            packageName = "com.android.settings",
            activityOrCommand = "com.android.settings/.Settings\$NotificationHistoryActivity",
            category = "System UI",
            status = ActivityStatus.WORKS,
            description = "Reveals every dismissed notification from the last 24 hours—often tucked away behind nested menus on XOS.",
            accessMethod = "Activity Launcher → Settings",
            note = "100% safe, reversible, and works without Shizuku."
        ),
        HiddenActivity(
            id = "h_refresh",
            name = "Peak Refresh Rate Toggle",
            packageName = "com.android.settings",
            activityOrCommand = "adb shell settings put system peak_refresh_rate 120.0",
            category = "Display",
            status = ActivityStatus.WORKS,
            description = "Forces the X6895 6.78″ IPS LCD to prioritize 120Hz fluidity across more apps instead of dropping aggressively to 60Hz.",
            accessMethod = "Display Settings or ADB / Shizuku",
            note = "Slightly increases battery use vs Auto Switch; pair with 6000mAh comfortably."
        ),
        HiddenActivity(
            id = "h_anim_scale",
            name = "Fractional Animation Speed",
            packageName = "android",
            activityOrCommand = "adb shell settings put global window_animation_scale 0.75",
            category = "Animations",
            status = ActivityStatus.WORKS,
            description = "Sets smoother custom transitions (0.75x) between Developer Options' blunt 0.5x and 1.0x presets.",
            accessMethod = "ADB or SystemUI Tuner + Shizuku",
            note = "Also apply to transition_animation_scale and animator_duration_scale."
        ),
        HiddenActivity(
            id = "h_freezer",
            name = "XOS App Freezer Dashboard",
            packageName = "com.transsion.phonemaster",
            activityOrCommand = "Search 'Freezer' in Activity Launcher",
            category = "Performance",
            status = ActivityStatus.WORKS,
            description = "Directly opens Infinix's hidden app hibernation grid so you can freeze rare apps while keeping KWGT/dynamicSpot excluded.",
            accessMethod = "Activity Launcher → Phone Master",
            note = "Double-check you do NOT freeze Smart Launcher, KWGT, KLWP, or dynamicSpot."
        ),
        HiddenActivity(
            id = "h_xhide",
            name = "XHide / Privacy Vault Config",
            packageName = "com.transsion.XOSLauncher",
            activityOrCommand = "Search 'XHide' or dial ##1234",
            category = "Privacy",
            status = ActivityStatus.WORKS,
            description = "Shortcut to hidden apps, vault locker, and Peek Proof shade controls when launcher pinch gestures are disabled by a third-party launcher.",
            accessMethod = "Activity Launcher or Dialer shortcut",
            note = "Essential if you switch to Smart Launcher 6 and still want XHide access."
        ),
        HiddenActivity(
            id = "h_engineer",
            name = "MediaTek EngineerMode",
            packageName = "com.mediatek.engineermode",
            activityOrCommand = "com.mediatek.engineermode/.EngineerMode",
            category = "Hardware",
            status = ActivityStatus.MODEL_DEPENDENT,
            description = "Deep Helio G100 diagnostic panel for LTE/4.5G bands, sensors, audio gain, and battery telemetry.",
            accessMethod = "Activity Launcher (if exported)",
            note = "READ-ONLY recommended! Changing RF band locks or calibration values can break cellular signal."
        ),
        HiddenActivity(
            id = "h_mindhub",
            name = "AI Mind Hub / Flash Memo",
            packageName = "com.transsion.ai",
            activityOrCommand = "Search 'MindHub' or 'Folax' in Activity Launcher",
            category = "XOS 16 AI",
            status = ActivityStatus.MODEL_DEPENDENT,
            description = "Exposes backend assistant toggles and sidebar integrations shipped with XOS 16.",
            accessMethod = "Activity Launcher → System packages",
            note = "Availability varies by regional firmware build."
        ),
        HiddenActivity(
            id = "h_dynamic",
            name = "Dynamic Bar Hidden Preferences",
            packageName = "com.android.settings",
            activityOrCommand = "Settings → Special Function → Dynamic Bar",
            category = "System UI",
            status = ActivityStatus.WORKS,
            description = "Controls native punch-hole pill triggers for charging, face unlock, background calls, and recording.",
            accessMethod = "Standard Settings or Activity Launcher",
            note = "Turn off duplicate event toggles if running dynamicSpot."
        ),
        HiddenActivity(
            id = "h_desktop",
            name = "Desktop Mode / Freeform Windows",
            packageName = "com.android.settings",
            activityOrCommand = "Developer Options → Enable Freeform Windows",
            category = "Experimental",
            status = ActivityStatus.MODEL_DEPENDENT,
            description = "Android 16 includes experimental desktop windowing flags and resizable floating windows inside Developer Options.",
            accessMethod = "Developer Options",
            note = "True external HDMI desktop output is hardware-limited on USB 2.0 budget ports; on-device multi-window works."
        ),
        HiddenActivity(
            id = "h_private_dns",
            name = "Private DNS (AdGuard / Clean)",
            packageName = "com.android.settings",
            activityOrCommand = "dns.adguard-dns.com",
            category = "Clean UI",
            status = ActivityStatus.WORKS,
            description = "Native Android setting that quietly reduces banner ads across free customization utilities without installing VPN apps.",
            accessMethod = "Settings → More Connections → Private DNS",
            note = "Fully reversible: switch back to Automatic anytime."
        ),
        HiddenActivity(
            id = "h_theme_internal",
            name = "Internal XTheme Asset Hooks",
            packageName = "com.transsion.theme",
            activityOrCommand = "Non-exported system overlay service",
            category = "Themes",
            status = ActivityStatus.RESTRICTED,
            description = "Signed theme engine that applies global icon/status overlays across XOS system apps.",
            accessMethod = "Blocked for third-party launching",
            note = "Protected by Android signature permissions—cannot be triggered directly via Activity Launcher without root."
        ),
        HiddenActivity(
            id = "h_fp_anim",
            name = "In-Display Fingerprint Menu",
            packageName = "com.android.systemui",
            activityOrCommand = "Hardware-gated (optical/ultrasonic only)",
            category = "Biometrics",
            status = ActivityStatus.RESTRICTED,
            description = "Even if a Transsion ROM still ships dormant optical fingerprint resources, X6895 lacks under-display sensor hardware.",
            accessMethod = "Unavailable on side-mounted X6895",
            note = "Do not force-launch—causes harmless crash popup or no effect."
        )
    )

    val safetyWarnings: List<SafetyWarning> = listOf(
        SafetyWarning(
            id = "w1",
            title = "Skip Fake 'In-Display Fingerprint' APKs",
            severity = "HIGH",
            description = "Your Infinix X6895 has a physical side-mounted fingerprint button and an IPS LCD display. Apps promising glowing under-display scans are cosmetic overlays that can break security or serve invasive ads."
        ),
        SafetyWarning(
            id = "w2",
            title = "Avoid Permanent AOD on IPS LCD",
            severity = "HIGH",
            description = "Unlike AMOLED pixels, IPS LCD keeps the entire backlight glowing on a black clock screen. Restrict AOD/Muviz Edge to music playback or tap-to-wake to protect your 6000mAh battery."
        ),
        SafetyWarning(
            id = "w3",
            title = "Android 16 'Restricted Settings' Gate",
            severity = "INFO",
            description = "When enabling Accessibility for dynamicSpot or One Shade, Android 16 greys out the switch until you open App Info → ⋮ (top right) → Allow Restricted Settings."
        ),
        SafetyWarning(
            id = "w4",
            title = "No Root / No Bootloader Unlock",
            severity = "SAFETY",
            description = "Keep your bootloader locked. Unlocking wipes data, weakens Play Integrity for banking apps, and risks losing seamless XOS 16 OTA updates."
        ),
        SafetyWarning(
            id = "w5",
            title = "XOS Phone Master Kills Background Apps",
            severity = "MEDIUM",
            description = "XOS aggressively freezes background services. Always whitelist Smart Launcher 6, KWGT, KLWP, dynamicSpot, and Shizuku as Unrestricted Battery + Lock in Recents."
        ),
        SafetyWarning(
            id = "w6",
            title = "Never Debloat Core com.transsion Packages",
            severity = "HIGH",
            description = "If using Canta + Shizuku, ONLY uninstall items clearly labeled 'Recommended'. Removing Phone Master, XOS Launcher, or Theme Engine components before replacing defaults can cause boot loops."
        )
    )

    val guideSteps: List<GuideStep> = listOf(
        GuideStep(
            id = "g1",
            phase = "Phase 1 · Native XOS 16 Foundation",
            stepNumber = 1,
            title = "Enable 120Hz High Refresh Rate",
            summary = "Unlock maximum smoothness across animations and scrolling.",
            actionDetail = "Go to Settings → Display & Brightness → Screen Refresh Rate → High Refresh Rate (120Hz). Turn on Dark Theme to complement frosted obsidian glass aesthetics.",
            accessTier = AccessTier.NATIVE,
            estimatedMinutes = "1 min"
        ),
        GuideStep(
            id = "g2",
            phase = "Phase 1 · Native XOS 16 Foundation",
            stepNumber = 2,
            title = "Configure Glow Space Lock Screen Depth",
            summary = "Get flagship 3D parallax lock screens with zero battery drain.",
            actionDetail = "Open Settings → Personalization → Lock Screen & Depth Effect. Select a sharp subject wallpaper with dark upper negative space so the clock tucks cleanly behind the subject.",
            accessTier = AccessTier.NATIVE,
            estimatedMinutes = "3 min"
        ),
        GuideStep(
            id = "g3",
            phase = "Phase 1 · Native XOS 16 Foundation",
            stepNumber = 3,
            title = "Tune Native Control Center & Dynamic Bar",
            summary = "Organize frosted-glass pill toggles and check built-in camera capsule.",
            actionDetail = "Swipe down the Control Center and tap the pencil icon to place Wi-Fi, Bluetooth, Hotspot, Dark Mode, and Bypass Charging within thumb reach. Enable Settings → Special Function → Dynamic Bar.",
            accessTier = AccessTier.NATIVE,
            estimatedMinutes = "2 min"
        ),
        GuideStep(
            id = "g4",
            phase = "Phase 1 · Native XOS 16 Foundation",
            stepNumber = 4,
            title = "Enable Private DNS for Clean Browsing",
            summary = "Cut intrusive banners across free customization apps safely.",
            actionDetail = "Go to Settings → More Connections → Private DNS → Private DNS Provider Hostname and enter dns.adguard-dns.com.",
            accessTier = AccessTier.NATIVE,
            commandSnippet = "dns.adguard-dns.com",
            estimatedMinutes = "1 min"
        ),
        GuideStep(
            id = "g5",
            phase = "Phase 2 · Home, Icons & Widgets",
            stepNumber = 5,
            title = "Install & Set Smart Launcher 6",
            summary = "Build a sleek flagship glass home layout with zero clutter.",
            actionDetail = "Download Smart Launcher 6 from the Apps tab. Set it as default Home App, turn on Ambient Theme → Dark Frosted Glass, and disable icon labels for an editorial look.",
            accessTier = AccessTier.NO_ROOT,
            estimatedMinutes = "4 min"
        ),
        GuideStep(
            id = "g6",
            phase = "Phase 2 · Home, Icons & Widgets",
            stepNumber = 6,
            title = "Generate Matching Icons with Icon Pack Studio",
            summary = "Turn every app icon into one cohesive obsidian/cyan set.",
            actionDetail = "Install Icon Pack Studio, choose a dark frosted or minimalist outline preset, match accent colors to your wallpaper, and apply directly inside Smart Launcher 6.",
            accessTier = AccessTier.NO_ROOT,
            estimatedMinutes = "4 min"
        ),
        GuideStep(
            id = "g7",
            phase = "Phase 2 · Home, Icons & Widgets",
            stepNumber = 7,
            title = "Add Minimalist KWGT Glass Widgets",
            summary = "Replace stock clocks with bespoke typography & battery pills.",
            actionDetail = "Place a 4×2 KWGT widget at the top of your home screen showing time, weather, and your 6000mAh charge status. Add a compact music pill underneath if desired.",
            accessTier = AccessTier.NO_ROOT,
            estimatedMinutes = "5 min"
        ),
        GuideStep(
            id = "g8",
            phase = "Phase 3 · Motion, Capsule & Polish",
            stepNumber = 8,
            title = "Upgrade Capsule Alerts with dynamicSpot",
            summary = "Add rich music waveform & timer animations around the punch-hole.",
            actionDetail = "Unlock Restricted Settings in App Info → ⋮ first. Enable Notification & Accessibility access, calibrate the pill around the center selfie camera, and disable overlapping native Dynamic Bar alerts.",
            accessTier = AccessTier.NO_ROOT,
            estimatedMinutes = "4 min"
        ),
        GuideStep(
            id = "g9",
            phase = "Phase 3 · Motion, Capsule & Polish",
            stepNumber = 9,
            title = "Set Subtle Music Edge Glow & 45W Show",
            summary = "Add flagship lighting reactions without draining IPS backlight.",
            actionDetail = "Keep XOS 16's built-in 45W Lightning FastCharge animation (or set Pika! Charging show to 8-second auto-dismiss). In Muviz Edge, enable edge lights strictly when Music plays—NO permanent AOD.",
            accessTier = AccessTier.NO_ROOT,
            estimatedMinutes = "3 min"
        ),
        GuideStep(
            id = "g10",
            phase = "Phase 4 · Optional Shizuku Power Tweaks",
            stepNumber = 10,
            title = "Pair Shizuku via Wireless Debugging",
            summary = "Unlock rootless ADB tweaks directly on your phone.",
            actionDetail = "Settings → About Phone → tap Build Number 7×. Inside Developer Options enable Wireless Debugging, open Shizuku → Pairing, enter the 6-digit notification code, and tap Start.",
            accessTier = AccessTier.SHIZUKU,
            estimatedMinutes = "4 min"
        ),
        GuideStep(
            id = "g11",
            phase = "Phase 4 · Optional Shizuku Power Tweaks",
            stepNumber = 11,
            title = "Dial In 0.75x Flagship Animation Scale",
            summary = "Make app opens feel silky and instant without abrupt jumps.",
            actionDetail = "Using SystemUI Tuner (approved via Shizuku) or PC ADB, apply 0.75x across Window, Transition, and Animator duration scales.",
            accessTier = AccessTier.SHIZUKU,
            commandSnippet = "adb shell settings put global window_animation_scale 0.75 && adb shell settings put global transition_animation_scale 0.75 && adb shell settings put global animator_duration_scale 0.75",
            estimatedMinutes = "2 min"
        ),
        GuideStep(
            id = "g12",
            phase = "Phase 4 · Optional Shizuku Power Tweaks",
            stepNumber = 12,
            title = "Whitelist Customization Apps & Test Reboot",
            summary = "Prevent XOS Phone Master from killing widgets or pills.",
            actionDetail = "Open Settings → Battery → App Battery Management. Set Smart Launcher 6, KWGT, KLWP, dynamicSpot, and Muviz Edge to Unrestricted. Lock Smart Launcher in Recents and verify stability.",
            accessTier = AccessTier.NO_ROOT,
            estimatedMinutes = "2 min"
        )
    )

    val flagshipBlueprint: List<BlueprintSlot> = listOf(
        BlueprintSlot("b1", "Launcher", "Smart Launcher 6", "Dark Frosted Ambient Theme · No labels"),
        BlueprintSlot("b2", "Icons", "Icon Pack Studio", "Obsidian squircle + subtle cyan rim"),
        BlueprintSlot("b3", "Home Wallpaper", "Wallpaper Engine / XOS AI", "30fps dark abstract depth loop"),
        BlueprintSlot("b4", "Lock Screen", "Native XOS 16 Depth", "Subject-over-clock 3D parallax"),
        BlueprintSlot("b5", "Widgets", "KWGT", "4×2 clean geometric clock + 6000mAh ring"),
        BlueprintSlot("b6", "Dynamic Pill", "dynamicSpot (or Native)", "Music equalizer & timers calibrated to cutout"),
        BlueprintSlot("b7", "Control Center", "Native XOS 16 Glow Space", "Zero extra battery drain, pill sliders"),
        BlueprintSlot("b8", "Charging & Edge", "Native 45W + Muviz Edge", "Edge lights on music only (protect IPS)"),
        BlueprintSlot("b9", "Fonts", "XTheme Official Fonts", "Clean geometric sans (avoid sketchy APKs)"),
        BlueprintSlot("b10", "Speed & Debloat", "Shizuku + SystemUI Tuner + Canta", "0.75x animations · Recommended removals only")
    )
}
