package com.example.data

import com.example.model.AccessTier
import com.example.model.ConfidenceLevel
import com.example.model.CreatorFinding
import com.example.model.CustomizationMethod
import com.example.model.ReportSection
import com.example.model.SpecItem
import com.example.model.StudioTab

object ResearchRepository {

    const val CREATOR_HANDLE = "@spark40evolution"
    const val CREATOR_PROFILE_NAME = "TECNO HQ"
    const val CREATOR_PROFILE_URL = "https://www.tiktok.com/@spark40evolution"

    const val INVESTIGATION_HONESTY_NOTE =
        "Direct TikTok scraping is blocked, and public web search indexes currently return no directly indexed videos or profile pages for @spark40evolution. Rather than inventing video titles, clips, or screenshots, this report separates verified TECNO Spark 40 / HiOS 15 capabilities from confirmed Infinix X6895 (Hot 70) / XOS 16 techniques. Every finding carries an explicit confidence tag."

    val reportSections: List<ReportSection> = listOf(
        ReportSection("01", "Creator & Target Audit", "What @spark40evolution / TECNO HQ showcases & access limits", StudioTab.OVERVIEW),
        ReportSection("02", "Evidence & Confidence", "Verified vs. inferred Transsion HiOS/XOS techniques", StudioTab.OVERVIEW),
        ReportSection("03", "How Each Effect Works", "16 customization methods decoded for Android 16", StudioTab.METHODS),
        ReportSection("04", "Verified App Directory", "19 legitimate tools with official Play Store links", StudioTab.APPS),
        ReportSection("05", "Hidden XOS Activities", "Real Transsion, MediaTek & Android 16 entry points", StudioTab.HIDDEN),
        ReportSection("06", "Step-by-Step Setup", "Phased interactive tutorial with saved checkmarks", StudioTab.GUIDE),
        ReportSection("07", "Official Downloads", "Direct Play Store links inside every app card", StudioTab.APPS),
        ReportSection("08", "Safety & Root Limits", "What fails on IPS LCD, side fingerprint & no-root", StudioTab.HIDDEN),
        ReportSection("09", "Final X6895 Blueprint", "Flagship-grade Glow Space daily setup", StudioTab.GUIDE)
    )

    val deviceSpecs: List<SpecItem> = listOf(
        SpecItem("model", "Commercial Model", "Infinix Hot 70 (4G)", "Model code X6895"),
        SpecItem("os", "OS & Interface", "Android 16 · XOS 16", "Glow Space UI; up to 3 OS upgrades"),
        SpecItem("chipset", "Chipset", "Helio G100 Ultimate", "6nm · 2×A76 2.2GHz + 6×A55 2.0GHz"),
        SpecItem("gpu", "GPU", "Mali-G57 MC2", "Handles 120Hz UI; moderate 3D load"),
        SpecItem("ram", "RAM Options", "4 / 6 / 8 GB LPDDR4X", "+4–8 GB virtual Extended RAM"),
        SpecItem("storage", "Storage", "128 / 256 GB UFS 2.2", "Fast asset reads for KLWP/themes"),
        SpecItem("display", "Display", "6.78″ IPS LCD · 120Hz", "720×1576 · 240Hz touch · 700 nits HBM"),
        SpecItem("battery", "Battery & Charge", "6000mAh · 45W Fast", "Supports Bypass Charging for thermals"),
        SpecItem("biometric", "Fingerprint", "Side-mounted", "Power button — no under-display anim"),
        SpecItem("camera", "Cameras & IP", "50MP / 8MP · IP65", "Punch-hole selfie for Dynamic Bar")
    )

    val creatorFindings: List<CreatorFinding> = listOf(
        CreatorFinding(
            id = "f1",
            area = "Profile Indexing",
            summary = "Exact handle @spark40evolution under TECNO HQ is unindexed in public web search; TikTok restricts direct automated browsing.",
            likelyMethod = "May be private, recently renamed, region-locked, or unindexed by search engines.",
            confidence = ConfidenceLevel.UNVERIFIED,
            x6895Status = "Verify directly inside TikTok app"
        ),
        CreatorFinding(
            id = "f2",
            area = "Dynamic Port / Pill UI",
            summary = "TECNO Spark 40 series heavily showcases capsule alerts around the camera punch-hole for charging, calls, and face unlock.",
            likelyMethod = "Built-in HiOS 15 Dynamic Port (or third-party dynamicSpot for extra media/timer triggers).",
            confidence = ConfidenceLevel.HIGH,
            x6895Status = "Native Dynamic Bar built into XOS 16"
        ),
        CreatorFinding(
            id = "f3",
            area = "Themes, Icons & Fonts",
            summary = "Spark 40 transformation clips commonly swap entire icon packs, lock clocks, and fonts in seconds.",
            likelyMethod = "HiOS Theme Store (HiTheme) or third-party launchers + Icon Pack Studio / zFont 3.",
            confidence = ConfidenceLevel.HIGH,
            x6895Status = "Fully reproducible on XOS 16"
        ),
        CreatorFinding(
            id = "f4",
            area = "Lock Screen Depth & 3D",
            summary = "Modern Transsion showcases highlight layered portrait clocks and subtle tilt-responsive lock screens.",
            likelyMethod = "HiOS 15 / XOS 16 native Depth Effect engine & AI Wallpaper Studio (or KLWP/KLCK).",
            confidence = ConfidenceLevel.HIGH,
            x6895Status = "Native Glow Space Depth Effect"
        ),
        CreatorFinding(
            id = "f5",
            area = "In-Display Fingerprint Glow",
            summary = "Spark 40 Pro / Pro+ (AMOLED) supports optical fingerprint ripple animations, whereas base Spark 40 uses side-mounted capacitive hardware.",
            likelyMethod = "System biometric overlay exclusive to optical/ultrasonic AMOLED hardware.",
            confidence = ConfidenceLevel.VERIFIED,
            x6895Status = "Not possible on X6895 side sensor"
        ),
        CreatorFinding(
            id = "f6",
            area = "Video Wallpapers & Loops",
            summary = "Viral TikTok transformation clips frequently save looping videos straight to the lock screen.",
            likelyMethod = "Gallery → Set as Video Wallpaper, Wallpaper Engine, or TikTok wallpaper plugin.",
            confidence = ConfidenceLevel.MEDIUM,
            x6895Status = "Works natively (battery trade-off)"
        )
    )

    val customizationMethods: List<CustomizationMethod> = listOf(
        CustomizationMethod(
            id = "m_icons",
            category = "Icons",
            effect = "Custom App Icons & Adaptive Packs",
            primaryTool = "Icon Pack Studio",
            developer = "Smart Launcher Team",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — Android 16 compatible",
            pricing = "Free (Pro optional)",
            howItWorks = "Generates an entire themed icon APK locally matching your wallpaper palette, frosted shapes, or minimalist monochrome strokes. Works natively inside Smart Launcher 6 and Lawnchair, or via Shortcut Maker on stock XOS Launcher.",
            x6895Caveat = "Stock XOS 16 Launcher only applies official XTheme icon packs globally; third-party packs require Smart Launcher 6, Lawnchair, or per-icon Shortcut Maker swaps.",
            setupSteps = listOf(
                "Install Icon Pack Studio and choose or design a frosted obsidian preset.",
                "Apply directly in Smart Launcher 6 (Settings → Global Appearance → Icon Appearance).",
                "On stock XOS Launcher, use Shortcut Maker to create custom icons for key apps."
            ),
            alternatives = listOf("XOS 16 XTheme Store", "Shortcut Maker", "Whicons / Arcticons")
        ),
        CustomizationMethod(
            id = "m_live_wall",
            category = "Wallpapers",
            effect = "Live & Interactive Video Wallpapers",
            primaryTool = "Wallpaper Engine",
            developer = "Wallpaper Engine Team",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — set Unrestricted battery",
            pricing = "Free companion (requires desktop sync or local files)",
            howItWorks = "Uses Android's standard WallpaperService API to render looping videos, shaders, and gyro-reactive scenes smoothly on your 120Hz display.",
            x6895Caveat = "Heavy 60fps shader loops tax the Mali-G57 MC2 GPU and IPS backlight. Cap playback to 30fps and disable when Battery Saver activates.",
            setupSteps = listOf(
                "Install Wallpaper Engine from Google Play.",
                "Import a lightweight MP4 loop or pair over Wi-Fi with Wallpaper Engine on PC.",
                "Set battery optimization to Unrestricted if Android 16 freezes playback."
            ),
            alternatives = listOf("KLWP (Kustom Live Wallpaper)", "Stock XOS AI Wallpaper Studio", "Gallery Video Wallpaper")
        ),
        CustomizationMethod(
            id = "m_lock",
            category = "Lock Screen",
            effect = "Custom Depth Lock Screens & Widgets",
            primaryTool = "XOS 16 Depth Engine / KLCK",
            developer = "Infinix (Native) / Kustom Industries",
            accessTier = AccessTier.NATIVE,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — native XOS 16 Glow Space",
            pricing = "Native Free · KLCK Free (Pro removes ads/import lock)",
            howItWorks = "XOS 16 natively separates foreground subjects from the background for cinematic blur and 3D tilt clocks. KLCK adds a custom overlay layer above the lock screen for fully custom KWGT-style layouts.",
            x6895Caveat = "Native XOS 16 Depth Effect is far smoother and more secure than KLCK. Third-party lock screens can sometimes flash or lag behind the side fingerprint unlock.",
            setupSteps = listOf(
                "Open Settings → Personalization → Lock Screen & Depth Effect.",
                "Pick a high-contrast portrait photo to enable subject-over-clock layering.",
                "Only add KLCK if you want custom info layouts and disable its security bypass."
            ),
            alternatives = listOf("KLCK Kustom Lock Screen Maker", "Muviz Edge (music clock layer)")
        ),
        CustomizationMethod(
            id = "m_home",
            category = "Home Screen",
            effect = "Pro Minimalist Home Screen Layouts",
            primaryTool = "Smart Launcher 6",
            developer = "Smart Launcher Team",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — minor gesture delay possible",
            pricing = "Free (Pro one-time/sub optional)",
            howItWorks = "Replaces XOS Launcher with auto-categorized app drawers, Ambient Theme frosted glass surfaces, fine grid control, and built-in widget stacking.",
            x6895Caveat = "Like all third-party launchers on Android 16 without root QuickSwitch, swipe-home gesture animations may show a brief frame hitch compared to stock XOS Launcher.",
            setupSteps = listOf(
                "Install Smart Launcher 6 and set it under Settings → Apps → Default Apps → Home App.",
                "Enable Ambient Theme → Frosted Glass to mirror XOS 16 Glow Space.",
                "Disable battery optimization for Smart Launcher 6 in XOS Phone Master."
            ),
            alternatives = listOf("Lawnchair (open source Pixel feel)", "Niagara Launcher (one-handed)", "Nova Launcher (owned by Instabridge since 2026)")
        ),
        CustomizationMethod(
            id = "m_theme",
            category = "Themes",
            effect = "Global System Themes & Frosted Glass",
            primaryTool = "XOS 16 Glow Space / XTheme",
            developer = "Transsion / Infinix",
            accessTier = AccessTier.NATIVE,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = false,
            requiresApk = false,
            android16Ready = "Yes — built into XOS 16",
            pricing = "Free & paid theme packs in store",
            howItWorks = "Applies signed system overlays (RROs) directly across icons, settings headers, dialer, and lock screen without root or ADB.",
            x6895Caveat = "Unofficial APK theme files from Telegram/TikTok risk malware or broken UI after Android 16 updates. Stick to signed XTheme assets or launcher-level theming.",
            setupSteps = listOf(
                "Open XTheme → Themes → Dark / Minimalist categories.",
                "Apply icons only or lock style separately via Customize tab.",
                "Avoid granting XTheme promotional push notifications."
            ),
            alternatives = listOf("Material You Dynamic Color", "Smart Launcher Ambient Theme")
        ),
        CustomizationMethod(
            id = "m_control",
            category = "Control Center",
            effect = "Custom Quick Settings & Notification Shade",
            primaryTool = "One Shade (or Native Glow Space)",
            developer = "ZipoApps / Treydev Inc.",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.HIGH,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Partial — Accessibility Restricted Settings",
            pricing = "Free with ads / Pro upgrade",
            howItWorks = "Draws an overlay Quick Settings shade triggered by a top-edge gesture using Accessibility Service and Notification Listener permissions.",
            x6895Caveat = "XOS 16 ALREADY redesigned its native Control Center with frosted glass pill toggles and sliders! Use native first — One Shade adds battery drain, occasional double-shade glitches, and requires granting Restricted Settings in Android 16.",
            setupSteps = listOf(
                "Recommended: Use XOS 16's built-in Control Center and reorder tiles via the Edit pencil.",
                "If testing One Shade: App Info → ⋮ → Allow Restricted Settings → enable Accessibility.",
                "Lock One Shade in Recents to prevent XOS Phone Master from killing the gesture."
            ),
            alternatives = listOf("Native XOS 16 Glow Space Panel", "Power Shade")
        ),
        CustomizationMethod(
            id = "m_dynamic",
            category = "Dynamic Bar",
            effect = "Dynamic Island-Style Capsule Notifications",
            primaryTool = "dynamicSpot",
            developer = "Jawomo",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — requires Restricted Settings",
            pricing = "Free (Pro unlocks lock screen & extra apps)",
            howItWorks = "Renders an expandable pill overlay centered on the X6895 front punch-hole camera for music waveforms, timers, charging states, and incoming notification previews.",
            x6895Caveat = "Disable XOS 16's native Dynamic Bar for duplicate events (e.g., charging/music) so two pills don't overlap on the camera cutout.",
            setupSteps = listOf(
                "In Settings → Special Function → Dynamic Bar, toggle off overlapping alerts if using dynamicSpot.",
                "Install dynamicSpot, grant Notification Access and Accessibility (unlock Restricted Settings first).",
                "Fine-tune X/Y offset and pill width around the X6895 center punch-hole."
            ),
            alternatives = listOf("Built-in XOS 16 Dynamic Bar (zero extra battery drain)")
        ),
        CustomizationMethod(
            id = "m_fp",
            category = "Fingerprint",
            effect = "Fingerprint Unlock Animations",
            primaryTool = "Hardware-Dependent System Feature",
            developer = "Transsion / Infinix",
            accessTier = AccessTier.ROOT_ONLY,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = false,
            requiresApk = false,
            android16Ready = "No — hardware limited on X6895",
            pricing = "N/A on side-mounted sensor",
            howItWorks = "Optical/ultrasonic in-display fingerprint scanners emit light beneath OLED glass and trigger concentric ripple animations around the finger location.",
            x6895Caveat = "HONEST LIMITATION: The Infinix X6895 (Hot 70) uses an IPS LCD panel and a physical side-mounted power-button fingerprint sensor. True in-display fingerprint animations are NOT possible—even with root! Ignore TikTok APKs claiming to unlock fake in-display scanners.",
            setupSteps = listOf(
                "Do NOT install fake 'fingerprint lock' apps—they are cosmetic lock-screen delays that weaken security.",
                "Instead, customize Face Unlock capsule feedback via Dynamic Bar and keep the fast side sensor."
            ),
            alternatives = listOf("XOS 16 Face Unlock animation", "Muviz Edge subtle unlock/edge glow")
        ),
        CustomizationMethod(
            id = "m_charging",
            category = "Charging",
            effect = "Animated Charging Shows & Rings",
            primaryTool = "Pika! Charging show",
            developer = "Pika Studio",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.HIGH,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — keep Unrestricted battery",
            pricing = "Free with ads / VIP unlock",
            howItWorks = "Listens for ACTION_POWER_CONNECTED broadcasts and launches a full-screen animated overlay showing wattage ring, neon liquid, or minimal percentage.",
            x6895Caveat = "XOS 16 already ships built-in 45W Lightning FastCharge animations. Third-party charging shows rely on Display Over Other Apps and may show ads—disable auto-start only after verifying they don't keep the IPS screen awake overnight.",
            setupSteps = listOf(
                "Test native XOS 16 45W animation first when plugged into the inbox charger.",
                "In Pika! Charging show, select 'Turn off after 10 seconds' to protect your 6000mAh cycle & backlight."
            ),
            alternatives = listOf("Native XOS 16 45W Animation", "KLWP custom battery ring widget")
        ),
        CustomizationMethod(
            id = "m_fonts",
            category = "Fonts",
            effect = "System-Wide Custom Fonts",
            primaryTool = "zFont 3 + XOS Font Engine",
            developer = "Htetz Naing",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.HIGH,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Check XOS 16 theme compatibility",
            pricing = "Free (ads)",
            howItWorks = "Builds a custom font package compatible with Transsion HiOS/XOS font selectors or routes through Settings → Display → Font Style without root.",
            x6895Caveat = "XOS 16 tightens third-party font injection in some regions. If zFont 3's direct apply fails on Android 16, fall back to XTheme's free font library or use custom fonts inside KWGT/KLWP/Smart Launcher.",
            setupSteps = listOf(
                "First check Settings → Display & Brightness → Font Style (or XTheme → Fonts).",
                "Open zFont 3 → pick a clean font (e.g., Inter / Space Grotesk style) → select Infinix/XOS mode.",
                "Never sideload random system font APKs from unverified Telegram links."
            ),
            alternatives = listOf("XTheme Official Font Store", "Smart Launcher font override")
        ),
        CustomizationMethod(
            id = "m_widgets",
            category = "Widgets",
            effect = "Bespoke Glass Clocks, Weather & Stats",
            primaryTool = "KWGT (Kustom Widget Maker)",
            developer = "Kustom Industries",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — works great on 120Hz",
            pricing = "Free (Pro key required to import presets)",
            howItWorks = "WYSIWYG vector engine that pulls battery, CPU, weather, calendar, and music metadata directly into touch-interactive home screen widgets.",
            x6895Caveat = "Set KWGT update mode to 'Smart' or 'Default' and exclude from Phone Master App Freezer so clock minutes never stall.",
            setupSteps = listOf(
                "Install KWGT + optionally KWGT Pro Key for community widget packs.",
                "Add a blank 4×2 KWGT widget to your home screen, tap it, and load your preset.",
                "Disable Battery Optimization for KWGT in Settings → Battery."
            ),
            alternatives = listOf("Smart Launcher built-in glass widgets", "Native XOS 16 card widgets")
        ),
        CustomizationMethod(
            id = "m_aod",
            category = "Always-On Display",
            effect = "AOD Clock & Edge Music Lights",
            primaryTool = "Muviz Edge",
            developer = "Sparkine Labs",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.HIGH,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — use Music/Charge triggers only",
            pricing = "Free (Pro unlocks extra visualizers)",
            howItWorks = "Displays customizable edge lighting arcs around screen borders or music-reactive AOD clocks when notifications or audio play.",
            x6895Caveat = "CRITICAL IPS LCD WARNING: Unlike AMOLED, the X6895 IPS LCD lights up the ENTIRE backlight even for a tiny black-screen clock. Leaving AOD running 24/7 will drain your 6000mAh battery rapidly. Enable AOD strictly for 'Tap to wake' or 'While charging'.",
            setupSteps = listOf(
                "In Muviz Edge, enable Edge Lighting only while screen is ON during music playback.",
                "Disable permanent Always-On Display mode to preserve battery and avoid backlight wear."
            ),
            alternatives = listOf("XOS 16 Tap-to-Show Lock Screen Clock")
        ),
        CustomizationMethod(
            id = "m_klwp",
            category = "3D & Interactive",
            effect = "Full-Screen Multi-Page Animated UIs",
            primaryTool = "KLWP (Kustom Live Wallpaper)",
            developer = "Kustom Industries",
            accessTier = AccessTier.NO_ROOT,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — enable Wallpaper Scrolling",
            pricing = "Free (Pro required for importing themes)",
            howItWorks = "Replaces your static wallpaper with a live, gyro-reactive, scrollable canvas containing animations, blurred cards, weather scenes, and tap actions synchronized to launcher page swipes.",
            x6895Caveat = "Pair KLWP with Smart Launcher 6 or Lawnchair (with wallpaper scrolling ON) for seamless multi-page depth animations without exceeding Helio G100 Ultimate thermal headroom.",
            setupSteps = listOf(
                "Match your launcher desktop page count to the KLWP preset (e.g., 3 pages).",
                "Enable Wallpaper Scrolling in launcher settings.",
                "Allow KLWP Unrestricted background battery & disable Touch Vibration if desired."
            ),
            alternatives = listOf("XOS 16 AI 3D Portrait Wallpaper", "Wallpaper Engine")
        ),
        CustomizationMethod(
            id = "m_anim",
            category = "Animations",
            effect = "Snappy 120Hz Transitions & App Launches",
            primaryTool = "Developer Options + SystemUI Tuner",
            developer = "Android OS / Zachary Wander",
            accessTier = AccessTier.SHIZUKU,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — full Android 16 support",
            pricing = "Free (open/freemium)",
            howItWorks = "Adjusts Window, Transition, and Animator duration scales (e.g., 0.5x or custom 0.75x via SystemUI Tuner + Shizuku) and locks refresh rate consistency on the 120Hz panel.",
            x6895Caveat = "0.5x feels ultra-snappy on Helio G100 Ultimate; 0.75x (via Shizuku/ADB) preserves smooth spring curves without feeling abrupt.",
            setupSteps = listOf(
                "Enable Developer Options: tap Build Number 7 times in About Phone.",
                "Set Window, Transition & Animator duration scales to 0.5x (or use ADB for 0.75x).",
                "Force 120Hz refresh rate under Display → Screen Refresh Rate → High Refresh Rate."
            ),
            alternatives = listOf("Stock XOS 16 Motion Settings", "Shizuku + adb settings put global")
        ),
        CustomizationMethod(
            id = "m_shizuku",
            category = "System Tweaks",
            effect = "Elevated Tweaks & Bloat Removal (No Root)",
            primaryTool = "Shizuku + Canta",
            developer = "RikkaApps / samolego",
            accessTier = AccessTier.SHIZUKU,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = true,
            requiresApk = false,
            android16Ready = "Yes — pair via Wireless Debugging",
            pricing = "Free & Open Source",
            howItWorks = "Shizuku uses Android's built-in Wireless Debugging to expose ADB-level system APIs directly to approved apps (like Canta and SystemUI Tuner) without unlocking the bootloader or rooting.",
            x6895Caveat = "Shizuku stops after every phone reboot until restarted via Wireless Debugging (takes ~5 seconds). Never uninstall core com.transsion launcher/settings packages in Canta.",
            setupSteps = listOf(
                "Connect to Wi-Fi and enable Wireless Debugging inside Developer Options.",
                "Open Shizuku → Pairing → enter the 6-digit pairing code notification.",
                "Tap Start; then open Canta to safely remove ONLY 'Recommended' bloatware."
            ),
            alternatives = listOf("PC ADB platform-tools", "Hail (app freezer via Shizuku)")
        ),
        CustomizationMethod(
            id = "m_root",
            category = "Root-Only Mods",
            effect = "QuickSwitch Gestures, LSPosed & SystemUI Overlays",
            primaryTool = "Magisk / LSPosed / Substratum",
            developer = "Community Open Source",
            accessTier = AccessTier.ROOT_ONLY,
            confidence = ConfidenceLevel.VERIFIED,
            playStoreAvailable = false,
            requiresApk = true,
            android16Ready = "Requires unlocked bootloader",
            pricing = "Free (high risk)",
            howItWorks = "Hooks directly into Android framework services to replace system icons globally, force seamless third-party launcher recents gestures (QuickSwitch), or theme SystemUI XML resources.",
            x6895Caveat = "EXCLUDED FOR YOUR SETUP: Bootloader unlocking wipes data, risks breaking banking/Play Integrity apps, and jeopardizes OTA XOS 16 updates. Every recommended setup in this app avoids root completely.",
            setupSteps = listOf(
                "Recommended: Skip all root modifications on Infinix X6895.",
                "Use Shizuku + Wireless Debugging for 90% of safe power-user benefits."
            ),
            alternatives = listOf("Shizuku + SystemUI Tuner", "XOS 16 Native Glow Space")
        )
    )
}
