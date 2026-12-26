package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/MainActivity;
public class MainActivity extends android.app.Activity implements android.view.View$OnClickListener {

    // --- Static Fields ---
    private static java.lang.String ACTION_APPLY_FLOAT_APPEARANCE;
    private static java.lang.String COLOR_ACCENT;
    private static java.lang.String COLOR_ACCENT2;
    private static java.lang.String COLOR_BG_GRADIENT_END;
    private static java.lang.String COLOR_BG_GRADIENT_START;
    private static java.lang.String COLOR_CARD_BG;
    private static java.lang.String COLOR_CARD_STROKE;
    private static java.lang.String COLOR_DANGER;
    private static java.lang.String COLOR_GOLD;
    private static java.lang.String COLOR_SUCCESS;
    private static java.lang.String COLOR_TEXT;
    private static java.lang.String COLOR_TEXT_SEC;
    private static java.lang.String KEY_TARGET_PACKAGE;
    private static java.lang.String PREFS;
    private static java.lang.String PREFS_NAME;
    private static final int REQ_NOTIFICATION_PERMISSION;
    private static final int REQ_OVERLAY;
    private static final int REQ_VPN;
    private static boolean isInitialPingLoaded;
    private static int lastPing;
    private static long pingCount;
    private static int pingMax;
    private static int pingMin;
    private static long pingSum;
    private static final java.util.ArrayList staticPingPoints;

    // --- Instance Fields ---
    private android.graphics.Typeface DelayXFont;
    private android.content.BroadcastReceiver batteryReceiver;
    private float batteryTemp;
    private com.hihidev.dev.MainActivity$BigStartButtonView bigStartButtonView;
    private android.widget.LinearLayout bottomNav;
    private android.widget.TextView btnDisplayState;
    private android.widget.FrameLayout btnFloatingPreview;
    private android.widget.TextView btnNotifState;
    private android.widget.TextView btnVpnState;
    private java.io.File cachedThermalFile;
    private android.view.View cardAimLagSettings;
    private android.view.View cardEspSettings;
    private android.view.View cardFloatingSettings;
    private android.view.View cardFreeze;
    private android.view.View cardGhost;
    private android.view.View cardTeleport;
    private int currentCustomizerButton;
    private int currentOpacity1;
    private int currentOpacity2;
    private int currentOpacity3;
    private java.lang.String currentSelectedMode;
    private int currentSize1;
    private int currentSize2;
    private int currentSize3;
    private com.hihidev.dev.MainActivity$CyberDialView cyberDialView;
    private android.graphics.Typeface defaultFont;
    private boolean engineOn;
    private android.widget.LinearLayout headerView;
    private android.widget.ImageView iconHome;
    private android.widget.ImageView iconImpair;
    private final android.os.Handler integrityWatchdogHandler;
    private java.lang.Runnable integrityWatchdogRunnable;
    private boolean isMonitoring;
    private boolean isPreviewActive;
    private boolean isSound1On;
    private boolean isSound2On;
    private boolean isSound3On;
    private boolean isVisible1On;
    private boolean isVisible2On;
    private boolean isVisible3On;
    private android.widget.ImageView ivGameIcon;
    private long lastBackPressedTime;
    private java.lang.String lastBroadcastKey;
    private long lastCpuIdle;
    private long lastCpuTotal;
    private android.widget.LinearLayout layoutTempBars;
    private android.view.TextureView mainVideoBgView;
    private com.hihidev.dev.VideoHelper$VideoPlayerController mainVideoController;
    private android.os.Handler monitorHandler;
    private java.lang.Thread networkThread;
    private android.widget.SeekBar opacitySeekBar1;
    private android.widget.SeekBar opacitySeekBar2;
    private android.widget.SeekBar opacitySeekBar3;
    private android.widget.TextView opacityValue1;
    private android.widget.TextView opacityValue2;
    private android.widget.TextView opacityValue3;
    private com.hihidev.dev.CyberParticleView particleView;
    private com.hihidev.dev.MainActivity$PingLineChartView pingChartView;
    private android.content.SharedPreferences prefs;
    private float realCpuTemp;
    private int realCpuUsage;
    private long resumeTime;
    private java.lang.String selPkg;
    private java.lang.String selectedFreezeName;
    private java.lang.String selectedGhostName;
    private java.lang.String selectedTeleName;
    private android.widget.SeekBar sizeSeekBar1;
    private android.widget.SeekBar sizeSeekBar2;
    private android.widget.SeekBar sizeSeekBar3;
    private android.widget.TextView sizeValue1;
    private android.widget.TextView sizeValue2;
    private android.widget.TextView sizeValue3;
    private android.view.View soundThumb1;
    private android.view.View soundThumb2;
    private android.view.View soundThumb3;
    private android.widget.LinearLayout soundToggle1;
    private android.widget.LinearLayout soundToggle2;
    private android.widget.LinearLayout soundToggle3;
    private android.os.Handler statusCheckHandler;
    private java.lang.Runnable statusCheckRunnable;
    private android.widget.LinearLayout tabAllBg;
    private android.widget.LinearLayout tabRiskBg;
    private android.widget.LinearLayout tabSafeBg;
    private android.widget.TextView tvActiveModuleStatusWord;
    private android.widget.TextView tvBatteryTempBottom;
    private android.widget.TextView tvCpuTempBig;
    private android.widget.TextView tvCpuUsagePercent;
    private android.widget.TextView tvDeviceTempStatusTop;
    private android.widget.TextView tvDialModeBtn;
    private android.widget.TextView tvDialStatus;
    private android.widget.TextView tvHome;
    private android.widget.TextView tvImpair;
    private android.widget.TextView tvModeSummaryValue;
    private android.widget.TextView tvPingAvg;
    private android.widget.TextView tvPingHeaderRight;
    private android.widget.TextView tvPingJitter;
    private android.widget.TextView tvPingMax;
    private android.widget.TextView tvPingMin;
    private android.widget.TextView tvPingStatusWord;
    private android.widget.TextView tvPreviewIconText;
    private android.widget.TextView tvPreviewIndicator;
    private android.widget.TextView tvRamUsageMb;
    private android.widget.TextView tvRunFfMaxText;
    private android.widget.TextView tvSelectedGameName;
    private android.widget.TextView tvSelectedGameSub;
    private android.widget.TextView tvServerStatusCard;
    private android.widget.TextView tvTabAll;
    private android.widget.TextView tvTabRisk;
    private android.widget.TextView tvTabSafe;
    private android.view.View vActiveModuleDot;
    private android.view.View viewFloatingCustomize;
    private android.widget.ScrollView viewHome;
    private android.widget.ScrollView viewImpair;
    private android.view.View visibilityThumb1;
    private android.view.View visibilityThumb2;
    private android.view.View visibilityThumb3;
    private android.widget.LinearLayout visibilityToggle1;
    private android.widget.LinearLayout visibilityToggle2;
    private android.widget.LinearLayout visibilityToggle3;
    private final android.os.Handler vpnStartHandler;
    private java.lang.Runnable vpnStartTimeout;
    private boolean vpnStarting;
    private final android.content.BroadcastReceiver vpnStateReceiver;
    private boolean waiting;
    private android.view.View warningRowRisk;
    private android.view.View warningRowSafe;

    static {
        v0 = "com.hihidev.dev.APPLY_FLOAT_APPEARANCE";
        com.hihidev.dev.MainActivity.ACTION_APPLY_FLOAT_APPEARANCE = v0; // static java.lang.String
        v0 = "#00E5FF";
        com.hihidev.dev.MainActivity.COLOR_ACCENT = v0; // static java.lang.String
        v0 = "#00E5FF";
        com.hihidev.dev.MainActivity.COLOR_ACCENT2 = v0; // static java.lang.String
        v0 = "#05080C";
        com.hihidev.dev.MainActivity.COLOR_BG_GRADIENT_END = v0; // static java.lang.String
        v0 = "#05080C";
        com.hihidev.dev.MainActivity.COLOR_BG_GRADIENT_START = v0; // static java.lang.String
        v0 = "#E00D1117";
        com.hihidev.dev.MainActivity.COLOR_CARD_BG = v0; // static java.lang.String
        v0 = "#1A242D";
        com.hihidev.dev.MainActivity.COLOR_CARD_STROKE = v0; // static java.lang.String
        v0 = "#FF3D71";
        com.hihidev.dev.MainActivity.COLOR_DANGER = v0; // static java.lang.String
        v0 = "#F59E0B";
        com.hihidev.dev.MainActivity.COLOR_GOLD = v0; // static java.lang.String
        v0 = "#00E096";
        com.hihidev.dev.MainActivity.COLOR_SUCCESS = v0; // static java.lang.String
        v0 = "#FFFFFF";
        com.hihidev.dev.MainActivity.COLOR_TEXT = v0; // static java.lang.String
        v0 = "#8A9BB5";
        com.hihidev.dev.MainActivity.COLOR_TEXT_SEC = v0; // static java.lang.String
        v0 = "target_package";
        com.hihidev.dev.MainActivity.KEY_TARGET_PACKAGE = v0; // static java.lang.String
        v0 = "xevpn_prefs";
        com.hihidev.dev.MainActivity.PREFS = v0; // static java.lang.String
        v0 = "DelayxPrefs";
        com.hihidev.dev.MainActivity.PREFS_NAME = v0; // static java.lang.String
        v0 = 2147483647;
        com.hihidev.dev.MainActivity.pingMin = v0; // static int
        v0 = 0;
        com.hihidev.dev.MainActivity.pingMax = v0; // static int
        v1 = 0L;
        com.hihidev.dev.MainActivity.pingSum = v1; // static long
        com.hihidev.dev.MainActivity.pingCount = v1; // static long
        com.hihidev.dev.MainActivity.lastPing = v0; // static int
        com.hihidev.dev.MainActivity.isInitialPingLoaded = v0; // static boolean
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        com.hihidev.dev.MainActivity.staticPingPoints = v0; // static java.util.ArrayList
        return;
    }

    public void MainActivity() {
        v7 = this;
        v7 = /* new android.app.Activity(); */ android.app.Activity.<init>(v7);
        v0 = 0;
        v7.engineOn = v0; // boolean
        v1 = 0;
        v7.selPkg = v1; // java.lang.String
        v7.waiting = v0; // boolean
        v7.vpnStarting = v0; // boolean
        v2 = "";
        v7.lastBroadcastKey = v2; // java.lang.String
        v2 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v3 = result;
        v2 = /* new android.os.Handler(v3); */ android.os.Handler.<init>(v2, v3);
        v7.vpnStartHandler = v2; // android.os.Handler
        v7.isMonitoring = v0; // boolean
        v2 = 0L;
        v7.resumeTime = v2; // long
        v4 = "Dịch chuy";
        v7.currentSelectedMode = v4; // java.lang.String
        v5 = "Đóng b�";
        v7.selectedFreezeName = v5; // java.lang.String
        v5 = "Ẩn th";
        v7.selectedGhostName = v5; // java.lang.String
        v7.selectedTeleName = v4; // java.lang.String
        v7.isPreviewActive = v0; // boolean
        v4 = 1;
        v7.currentCustomizerButton = v4; // int
        v5 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v6 = result;
        v5 = /* new android.os.Handler(v6); */ android.os.Handler.<init>(v5, v6);
        v7.monitorHandler = v5; // android.os.Handler
        v5 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v6 = result;
        v5 = /* new android.os.Handler(v6); */ android.os.Handler.<init>(v5, v6);
        v7.statusCheckHandler = v5; // android.os.Handler
        v5 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v6 = result;
        v5 = /* new android.os.Handler(v6); */ android.os.Handler.<init>(v5, v6);
        v7.integrityWatchdogHandler = v5; // android.os.Handler
        v5 = 0;
        v7.batteryTemp = v5; // float
        v7.realCpuTemp = v5; // float
        v7.realCpuUsage = v0; // int
        v7.lastCpuTotal = v2; // long
        v7.lastCpuIdle = v2; // long
        v7.cachedThermalFile = v1; // java.io.File
        v7.isSound1On = v0; // boolean
        v7.isVisible1On = v4; // boolean
        v7.isSound2On = v0; // boolean
        v7.isVisible2On = v4; // boolean
        v7.isSound3On = v0; // boolean
        v7.isVisible3On = v4; // boolean
        v0 = 90;
        v7.currentSize1 = v0; // int
        v1 = 100;
        v7.currentOpacity1 = v1; // int
        v7.currentSize2 = v0; // int
        v7.currentOpacity2 = v1; // int
        v7.currentSize3 = v0; // int
        v7.currentOpacity3 = v1; // int
        v0 = new com.hihidev.dev.MainActivity$1();
        v0 = /* new com.hihidev.dev.MainActivity$1(v7); */ com.hihidev.dev.MainActivity$1.<init>(v0, v7);
        v7.vpnStateReceiver = v0; // android.content.BroadcastReceiver
        v0 = new com.hihidev.dev.MainActivity$2();
        v0 = /* new com.hihidev.dev.MainActivity$2(v7); */ com.hihidev.dev.MainActivity$2.<init>(v0, v7);
        v7.batteryReceiver = v0; // android.content.BroadcastReceiver
        v7.lastBackPressedTime = v2; // long
        return;
    }

    static boolean access$000(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.vpnStarting; // boolean
        return v0;
    }

    static boolean access$002(com.hihidev.dev.MainActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.vpnStarting = v1; // boolean
        return v1;
    }

    static boolean access$100(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.engineOn; // boolean
        return v0;
    }

    static void access$1000(com.hihidev.dev.MainActivity p0, android.view.View p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.stopBlink(v0, v1);
        return;
    }

    static boolean access$102(com.hihidev.dev.MainActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.engineOn = v1; // boolean
        return v1;
    }

    static void access$1100(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.redirectToLoginFromGate(v0);
        return;
    }

    static void access$1200(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.switchTab(v0, v1);
        return;
    }

    static android.view.View access$1300(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.cardAimLagSettings; // android.view.View
        return v0;
    }

    static int access$1400(com.hihidev.dev.MainActivity p0, float p1) {
        v1 = p0;
        v2 = p1;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v2);
        v0 = result;
        return v0;
    }

    static void access$1500(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.stopEngine(v0);
        return;
    }

    static void access$1600(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.checkOverlay(v0);
        return;
    }

    static java.lang.String access$1702(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        v0.currentSelectedMode = v1; // java.lang.String
        return v1;
    }

    static java.lang.String access$1802(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        v0.selectedFreezeName = v1; // java.lang.String
        return v1;
    }

    static java.lang.String access$1902(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        v0.selectedGhostName = v1; // java.lang.String
        return v1;
    }

    static boolean access$200(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.waiting; // boolean
        return v0;
    }

    static java.lang.String access$2002(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        v0.selectedTeleName = v1; // java.lang.String
        return v1;
    }

    static boolean access$202(com.hihidev.dev.MainActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.waiting = v1; // boolean
        return v1;
    }

    static android.widget.TextView access$2100(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.tvModeSummaryValue; // android.widget.TextView
        return v0;
    }

    static android.widget.TextView access$2200(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.tvDialModeBtn; // android.widget.TextView
        return v0;
    }

    static android.widget.TextView access$2300(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.tvDialStatus; // android.widget.TextView
        return v0;
    }

    static void access$2400(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.showFloatingCustomize(v0);
        return;
    }

    static void access$2500(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.hideFloatingCustomize(v0);
        return;
    }

    static android.widget.FrameLayout access$2600(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.btnFloatingPreview; // android.widget.FrameLayout
        return v0;
    }

    static android.widget.TextView access$2700(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.tvPreviewIconText; // android.widget.TextView
        return v0;
    }

    static int access$2800(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.currentCustomizerButton; // int
        return v0;
    }

    static int access$2802(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentCustomizerButton = v1; // int
        return v1;
    }

    static android.content.SharedPreferences access$2900(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.prefs; // android.content.SharedPreferences
        return v0;
    }

    static void access$300(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.cancelVpnStartTimeout(v0);
        return;
    }

    static android.graphics.Typeface access$3000(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.DelayXFont; // android.graphics.Typeface
        return v0;
    }

    static boolean access$3100(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.isPreviewActive; // boolean
        return v0;
    }

    static boolean access$3102(com.hihidev.dev.MainActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.isPreviewActive = v1; // boolean
        return v1;
    }

    static android.widget.TextView access$3200(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.tvPreviewIndicator; // android.widget.TextView
        return v0;
    }

    static int access$3302(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentSize1 = v1; // int
        return v1;
    }

    static int access$3402(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentSize2 = v1; // int
        return v1;
    }

    static int access$3502(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentSize3 = v1; // int
        return v1;
    }

    static void access$3600(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.sendAppearanceUpdate(v0);
        return;
    }

    static int access$3702(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentOpacity1 = v1; // int
        return v1;
    }

    static int access$3802(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentOpacity2 = v1; // int
        return v1;
    }

    static int access$3902(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.currentOpacity3 = v1; // int
        return v1;
    }

    static void access$400(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.updateActiveModuleStatusVisual(v0);
        return;
    }

    static void access$4000(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.showPackageSelectionDialog(v0);
        return;
    }

    static java.lang.String access$4100(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.selPkg; // java.lang.String
        return v0;
    }

    static java.lang.String access$4102(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        v0.selPkg = v1; // java.lang.String
        return v1;
    }

    static void access$4200(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.updateGameSelectorUI(v0);
        return;
    }

    static void access$4300(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.openNotificationSettings(v0);
        return;
    }

    static void access$4400(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.refreshPermissionStates(v0);
        return;
    }

    static java.util.ArrayList access$4500() {
        v0 = com.hihidev.dev.MainActivity.staticPingPoints; // static java.util.ArrayList
        return v0;
    }

    static int access$4600(com.hihidev.dev.MainActivity p0, int p1) {
        v1 = p0;
        v2 = p1;
        // direct: com.hihidev.dev.MainActivity.getPingColor -> int
        result = com.hihidev.dev.MainActivity.getPingColor(v1, v2);
        v0 = result;
        return v0;
    }

    static boolean access$4700(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.isMonitoring; // boolean
        return v0;
    }

    static int access$4800() {
        v0 = com.hihidev.dev.MainActivity.lastPing; // static int
        return v0;
    }

    static int access$4900(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.realCpuUsage; // int
        return v0;
    }

    static int access$4902(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.realCpuUsage = v1; // int
        return v1;
    }

    static void access$500(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.toast(v0, v1);
        return;
    }

    static float access$5000(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.realCpuTemp; // float
        return v0;
    }

    static float access$5002(com.hihidev.dev.MainActivity p0, float p1) {
        v0 = p0;
        v1 = p1;
        v0.realCpuTemp = v1; // float
        return v1;
    }

    static int access$5100(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        // direct: com.hihidev.dev.MainActivity.getRealCpuUsage -> int
        result = com.hihidev.dev.MainActivity.getRealCpuUsage(v1);
        v0 = result;
        return v0;
    }

    static float access$5200(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        // direct: com.hihidev.dev.MainActivity.getRealCpuTemperature -> float
        result = com.hihidev.dev.MainActivity.getRealCpuTemperature(v1);
        v0 = result;
        return v0;
    }

    static void access$5300(com.hihidev.dev.MainActivity p0, int p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.updatePingStats(v0, v1);
        return;
    }

    static void access$5400(com.hihidev.dev.MainActivity p0, int p1, float p2, long p3) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = v0;
        com.hihidev.dev.MainActivity.updateHardwareStatsUI(v0, v1, v2, v3, v4);
        return;
    }

    static android.os.Handler access$5500(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.monitorHandler; // android.os.Handler
        return v0;
    }

    static void access$5600(com.hihidev.dev.MainActivity p0, android.widget.LinearLayout p1, android.view.View p2, boolean p3, boolean p4, boolean p5, java.lang.String p6) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        v4 = p4;
        v5 = p5;
        v6 = p6;
        com.hihidev.dev.MainActivity.updateToggleState(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    static void access$5700(com.hihidev.dev.MainActivity p0, int p1, java.lang.String p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.hihidev.dev.MainActivity.toggleSound(v0, v1, v2);
        return;
    }

    static void access$5800(com.hihidev.dev.MainActivity p0, int p1, java.lang.String p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.hihidev.dev.MainActivity.toggleVisibility(v0, v1, v2);
        return;
    }

    static void access$5900(com.hihidev.dev.MainActivity p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.hihidev.dev.MainActivity.setSizeForFeature(v0, v1, v2);
        return;
    }

    static void access$600(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.resetVpnStartState(v0, v1);
        return;
    }

    static void access$6000(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.saveImpairSettings(v0);
        return;
    }

    static void access$6100(com.hihidev.dev.MainActivity p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.hihidev.dev.MainActivity.setOpacityForFeature(v0, v1, v2);
        return;
    }

    static void access$6200(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.startVpnServiceAfterGate(v0);
        return;
    }

    static android.os.Handler access$6300(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.integrityWatchdogHandler; // android.os.Handler
        return v0;
    }

    static void access$6400(com.hihidev.dev.MainActivity p0, java.lang.String p1, int p2, int p3) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        com.hihidev.dev.MainActivity.updateServerStatusCard(v0, v1, v2, v3);
        return;
    }

    static android.os.Handler access$6500(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.statusCheckHandler; // android.os.Handler
        return v0;
    }

    static java.lang.Runnable access$6600(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.statusCheckRunnable; // java.lang.Runnable
        return v0;
    }

    static void access$6700(com.hihidev.dev.MainActivity p0) {
        v0 = p0;
        com.hihidev.dev.MainActivity.stopPeriodicStatusCheck(v0);
        return;
    }

    static void access$6800(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.showApkClosedDialog(v0, v1);
        return;
    }

    static void access$6900(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.MainActivity.showVpnDisabledNotice(v0, v1);
        return;
    }

    static float access$700(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.batteryTemp; // float
        return v0;
    }

    static java.lang.String access$7000(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.lastBroadcastKey; // java.lang.String
        return v0;
    }

    static java.lang.String access$7002(com.hihidev.dev.MainActivity p0, java.lang.String p1) {
        v0 = p0;
        v1 = p1;
        v0.lastBroadcastKey = v1; // java.lang.String
        return v1;
    }

    static float access$702(com.hihidev.dev.MainActivity p0, float p1) {
        v0 = p0;
        v1 = p1;
        v0.batteryTemp = v1; // float
        return v1;
    }

    static void access$7100(com.hihidev.dev.MainActivity p0, java.lang.String p1, java.lang.String p2, java.lang.String p3) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        com.hihidev.dev.MainActivity.showServerBroadcastDialog(v0, v1, v2, v3);
        return;
    }

    static android.widget.TextView access$800(com.hihidev.dev.MainActivity p0) {
        v1 = p0;
        v0 = v1.tvBatteryTempBottom; // android.widget.TextView
        return v0;
    }

    static boolean access$900() {
        v0 = com.hihidev.dev.MainActivity.isInitialPingLoaded; // static boolean
        return v0;
    }

    private android.widget.TextView addDeviceStatCol(android.widget.LinearLayout p0, java.lang.String p1, java.lang.String p2, java.lang.String p3, java.lang.String p4) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v8); */ android.widget.LinearLayout.<init>(v0, v8);
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 17;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = 0;
        v5 = -2;
        v6 = 1.0f; // 0x3f800000
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5, v6);
        android.widget.LinearLayout.setLayoutParams(v0, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v8); */ android.widget.TextView.<init>(v3, v8);
        android.widget.TextView.setText(v3, v10);
        v5 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = 10.0f; // 0x41200000
        android.widget.TextView.setTextSize(v3, v5);
        android.widget.TextView.setGravity(v3, v2);
        v5 = 0;
        android.widget.TextView.setTypeface(v3, v5, v1);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v8); */ android.widget.TextView.<init>(v6, v8);
        android.widget.TextView.setText(v6, v11);
        v7 = "...";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v11, v7);
        v7 = result;
        if (v7 == null) goto L_00b0;
        com.hihidev.dev.MainActivity.startBlink(v8, v6);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v7 = result;
        android.widget.TextView.setTextColor(v6, v7);
        v7 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v6, v7);
        android.widget.TextView.setTypeface(v6, v5, v1);
        v1 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v1);
        v1 = result;
        v5 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v5);
        v5 = result;
        android.widget.TextView.setPadding(v6, v4, v1, v4, v5);
        android.widget.TextView.setGravity(v6, v2);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v8); */ android.widget.TextView.<init>(v1, v8);
        android.widget.TextView.setText(v1, v12);
        v4 = "#4B5563";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.TextView.setTextColor(v1, v4);
        v4 = 9.0f; // 0x41100000
        android.widget.TextView.setTextSize(v1, v4);
        android.widget.TextView.setGravity(v1, v2);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v6);
        android.widget.LinearLayout.addView(v0, v1);
        android.widget.LinearLayout.addView(v9, v0);
        return v6;
    }

    private android.widget.TextView addPingStatCol(android.widget.LinearLayout p0, java.lang.String p1, java.lang.String p2) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v9); */ android.widget.LinearLayout.<init>(v0, v9);
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 17;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = 0;
        v5 = -2;
        v6 = 1.0f; // 0x3f800000
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5, v6);
        android.widget.LinearLayout.setLayoutParams(v0, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v3, v9);
        android.widget.TextView.setText(v3, v11);
        v5 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v6 = result;
        android.widget.TextView.setTextColor(v3, v6);
        v6 = 10.0f; // 0x41200000
        android.widget.TextView.setTextSize(v3, v6);
        v6 = 0;
        android.widget.TextView.setTypeface(v3, v6, v1);
        android.widget.TextView.setGravity(v3, v2);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v7, v9);
        v8 = "...";
        android.widget.TextView.setText(v7, v8);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v8 = result;
        android.widget.TextView.setTextColor(v7, v8);
        v8 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v7, v8);
        android.widget.TextView.setTypeface(v7, v6, v1);
        v1 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v1);
        v1 = result;
        v6 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v6);
        v6 = result;
        android.widget.TextView.setPadding(v7, v4, v1, v4, v6);
        android.widget.TextView.setGravity(v7, v2);
        com.hihidev.dev.MainActivity.startBlink(v9, v7);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v1, v9);
        v4 = "ms";
        android.widget.TextView.setText(v1, v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v4 = result;
        android.widget.TextView.setTextColor(v1, v4);
        v4 = 9.0f; // 0x41100000
        android.widget.TextView.setTextSize(v1, v4);
        android.widget.TextView.setGravity(v1, v2);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v7);
        android.widget.LinearLayout.addView(v0, v1);
        android.widget.LinearLayout.addView(v10, v0);
        return v7;
    }

    private void applyModernSeekBarStyle(android.widget.SeekBar p0, int p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v0 = 0;
        android.widget.SeekBar.setPadding(v12, v0, v0, v0, v0);
        v1 = 1;
        android.widget.SeekBar.setKeyProgressIncrement(v12, v1);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        android.graphics.drawable.GradientDrawable.setShape(v2, v0);
        v3 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v3);
        v4 = result;
        v4 = (float) v4;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v4);
        v4 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        android.graphics.drawable.GradientDrawable.setShape(v4, v0);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v3);
        v5 = result;
        v5 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v5);
        android.graphics.drawable.GradientDrawable.setColor(v4, v13);
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        android.graphics.drawable.GradientDrawable.setShape(v5, v0);
        v6 = 5.0f; // 0x40a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v6);
        android.graphics.drawable.GradientDrawable.setColor(v5, v13);
        v6 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v6);
        v7 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setSize(v5, v7, v6);
        v6 = new android.graphics.drawable.ClipDrawable();
        v7 = 8388611;
        v6 = /* new android.graphics.drawable.ClipDrawable(v4, v7, v1); */ android.graphics.drawable.ClipDrawable.<init>(v6, v4, v7, v1);
        v7 = new android.graphics.drawable.LayerDrawable();
        v8 = 2;
        v8 = new android.graphics.drawable.Drawable[v8];
        v0[v8] = v2;
        v0[v8] = v6;
        v7 = /* new android.graphics.drawable.LayerDrawable(v8); */ android.graphics.drawable.LayerDrawable.<init>(v7, v8);
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        v9 = 23;
        if (v8 < v9) goto L_0122;
        v8 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v8);
        v9 = result;
        android.graphics.drawable.LayerDrawable.setLayerHeight(v7, v0, v9);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v8);
        v8 = result;
        android.graphics.drawable.LayerDrawable.setLayerHeight(v7, v1, v8);
        v8 = 16;
        android.graphics.drawable.LayerDrawable.setLayerGravity(v7, v0, v8);
        android.graphics.drawable.LayerDrawable.setLayerGravity(v7, v1, v8);
        android.widget.SeekBar.setProgressDrawable(v12, v7);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v8 = 21;
        v9 = 9.0f; // 0x41100000
        if (v1 < v8) goto L_0172;
        v1 = new android.graphics.drawable.RippleDrawable();
        v8 = "#33FFFFFF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v8);
        v8 = result;
        v10 = 0;
        v1 = /* new android.graphics.drawable.RippleDrawable(v8, v5, v10); */ android.graphics.drawable.RippleDrawable.<init>(v1, v8, v5, v10);
        android.widget.SeekBar.setThumb(v12, v1);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v9);
        v8 = result;
        android.widget.SeekBar.setThumbOffset(v12, v8);
        goto L_0186;
        android.widget.SeekBar.setThumb(v12, v5);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v9);
        v1 = result;
        android.widget.SeekBar.setThumbOffset(v12, v1);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v9);
        v1 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v3);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v3);
        v3 = result;
        android.widget.SeekBar.setPadding(v12, v1, v8, v1, v3);
        v3 = 36.0f; // 0x42100000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v11, v3);
        v3 = result;
        android.widget.SeekBar.setMinimumHeight(v12, v3);
        android.widget.SeekBar.setSplitTrack(v12, v0);
        return;
    }

    private void cancelVpnStartTimeout() {
        v2 = this;
        v0 = v2.vpnStartTimeout; // java.lang.Runnable
        if (v0 == null) goto L_001c;
        v1 = v2.vpnStartHandler; // android.os.Handler
        android.os.Handler.removeCallbacks(v1, v0);
        v0 = 0;
        v2.vpnStartTimeout = v0; // java.lang.Runnable
        return;
    }

    private void checkOverlay() {
        v0 = 699;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void checkVpn() {
        v0 = 700;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private android.widget.LinearLayout createActiveModuleHeader() {
        v10 = this;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v10); */ android.widget.LinearLayout.<init>(v0, v10);
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 16;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v3);
        v3 = result;
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v4);
        v5 = result;
        android.widget.LinearLayout.setPadding(v0, v1, v3, v1, v5);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v10); */ android.widget.TextView.<init>(v3, v10);
        v5 = "Active Module";
        android.widget.TextView.setText(v3, v5);
        v5 = -1;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = 20.0f; // 0x41a00000
        android.widget.TextView.setTextSize(v3, v5);
        v5 = 0;
        v6 = 1;
        android.widget.TextView.setTypeface(v3, v5, v6);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = -2;
        v9 = 1.0f; // 0x3f800000
        v7 = /* new android.widget.LinearLayout$LayoutParams(v1, v8, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v1, v8, v9);
        android.widget.TextView.setLayoutParams(v3, v7);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v10); */ android.widget.LinearLayout.<init>(v7, v10);
        android.widget.LinearLayout.setOrientation(v7, v1);
        android.widget.LinearLayout.setGravity(v7, v2);
        v1 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v1);
        v1 = result;
        v2 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v2);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v4);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v2);
        v2 = result;
        android.widget.LinearLayout.setPadding(v7, v1, v8, v4, v2);
        v1 = new android.view.View();
        v1 = /* new android.view.View(v10); */ android.view.View.<init>(v1, v10);
        v10.vActiveModuleDot = v1; // android.view.View
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v2);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v2);
        v8 = result;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v4, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v4, v8);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v2);
        v2 = result;
        v1.rightMargin = v2; // int
        v2 = v10.vActiveModuleDot; // android.view.View
        android.view.View.setLayoutParams(v2, v1);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v10); */ android.widget.TextView.<init>(v2, v10);
        v10.tvActiveModuleStatusWord = v2; // android.widget.TextView
        v4 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v2, v4);
        v2 = v10.tvActiveModuleStatusWord; // android.widget.TextView
        android.widget.TextView.setTypeface(v2, v5, v6);
        v2 = v10.tvActiveModuleStatusWord; // android.widget.TextView
        v4 = 1034147594;
        android.widget.TextView.setLetterSpacing(v2, v4);
        v2 = v10.vActiveModuleDot; // android.view.View
        android.widget.LinearLayout.addView(v7, v2);
        v2 = v10.tvActiveModuleStatusWord; // android.widget.TextView
        android.widget.LinearLayout.addView(v7, v2);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v7);
        com.hihidev.dev.MainActivity.updateActiveModuleStatusVisual(v10);
        return v0;
    }

    private android.widget.LinearLayout createAimLagCard() {
        v9 = this;
        // direct: com.hihidev.dev.MainActivity.createDarkCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createDarkCard(v9);
        v0 = result;
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = -1;
        v3 = -2;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v3);
        v2 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v2);
        v3 = result;
        v1.topMargin = v3; // int
        android.widget.LinearLayout.setLayoutParams(v0, v1);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v3, v9);
        v4 = "⚡ Aim lag & đóng ";
        android.widget.TextView.setText(v3, v4);
        v4 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v3, v4);
        v4 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v5 = result;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = v9.defaultFont; // android.graphics.Typeface
        v6 = 1;
        if (v5 == null) goto L_0078;
        android.widget.TextView.setTypeface(v3, v5, v6);
        goto L_0080;
        v5 = 0;
        android.widget.TextView.setTypeface(v3, v5, v6);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v5, v9);
        v6 = "Giữ vị trí và hỗ trợ ghìm tâm chuẩn xác";
        android.widget.TextView.setText(v5, v6);
        android.widget.TextView.setTextSize(v5, v2);
        v6 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.widget.TextView.setTextColor(v5, v6);
        v6 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v6);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v2);
        v2 = result;
        v7 = 0;
        android.widget.TextView.setPadding(v5, v7, v6, v7, v2);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v5);
        // static: com.hihidev.dev.EspSettings.isAimLagEnabled -> boolean
        result = com.hihidev.dev.EspSettings.isAimLagEnabled(v9);
        v2 = result;
        v6 = new com.hihidev.dev.MainActivity$51();
        v6 = /* new com.hihidev.dev.MainActivity$51(v9); */ com.hihidev.dev.MainActivity$51.<init>(v6, v9);
        v7 = "Aim lag";
        // direct: com.hihidev.dev.MainActivity.createEspToggleRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspToggleRow(v9, v7, v2, v4, v6);
        v2 = result;
        android.widget.LinearLayout.addView(v0, v2);
        // static: com.hihidev.dev.EspSettings.isMagnetEnabled -> boolean
        result = com.hihidev.dev.EspSettings.isMagnetEnabled(v9);
        v2 = result;
        v6 = new com.hihidev.dev.MainActivity$52();
        v6 = /* new com.hihidev.dev.MainActivity$52(v9); */ com.hihidev.dev.MainActivity$52.<init>(v6, v9);
        v7 = "Hút t�";
        v8 = "#8B5CF6";
        // direct: com.hihidev.dev.MainActivity.createEspToggleRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspToggleRow(v9, v7, v2, v8, v6);
        v2 = result;
        android.widget.LinearLayout.addView(v0, v2);
        // static: com.hihidev.dev.EspSettings.isAutoFreeze -> boolean
        result = com.hihidev.dev.EspSettings.isAutoFreeze(v9);
        v2 = result;
        v6 = new com.hihidev.dev.MainActivity$53();
        v6 = /* new com.hihidev.dev.MainActivity$53(v9); */ com.hihidev.dev.MainActivity$53.<init>(v6, v9);
        v7 = "Tự động đóng băng";
        // direct: com.hihidev.dev.MainActivity.createEspToggleRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspToggleRow(v9, v7, v2, v4, v6);
        v2 = result;
        android.widget.LinearLayout.addView(v0, v2);
        // static: com.hihidev.dev.EspSettings.isScopeFreeze -> boolean
        result = com.hihidev.dev.EspSettings.isScopeFreeze(v9);
        v2 = result;
        v4 = new com.hihidev.dev.MainActivity$54();
        v4 = /* new com.hihidev.dev.MainActivity$54(v9); */ com.hihidev.dev.MainActivity$54.<init>(v4, v9);
        v6 = "Đóng băng khi mở";
        v7 = "#F59E0B";
        // direct: com.hihidev.dev.MainActivity.createEspToggleRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspToggleRow(v9, v6, v2, v7, v4);
        v2 = result;
        android.widget.LinearLayout.addView(v0, v2);
        // static: com.hihidev.dev.FreezeController.isManualFreeze -> boolean
        result = com.hihidev.dev.FreezeController.isManualFreeze();
        v2 = result;
        v4 = new com.hihidev.dev.MainActivity$55();
        v4 = /* new com.hihidev.dev.MainActivity$55(v9); */ com.hihidev.dev.MainActivity$55.<init>(v4, v9);
        v6 = "Đóng băng thủ";
        v7 = "#FF3366";
        // direct: com.hihidev.dev.MainActivity.createEspToggleRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspToggleRow(v9, v6, v2, v7, v4);
        v2 = result;
        android.widget.LinearLayout.addView(v0, v2);
        return v0;
    }

    private android.widget.LinearLayout createAppPermissionRow(java.lang.String p0, java.lang.String p1, java.lang.String p2, int p3) {
        v19 = this;
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v23 = p3;
        v0 = v19;
        v1 = v23;
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 0;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = -1;
        v6 = -2;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v5, v6);
        android.widget.LinearLayout.setLayoutParams(v2, v4);
        v4 = 16;
        android.widget.LinearLayout.setGravity(v2, v4);
        v5 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v7 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v8 = result;
        android.widget.LinearLayout.setPadding(v2, v3, v7, v3, v8);
        v7 = new android.widget.ImageView();
        v7 = /* new android.widget.ImageView(v0); */ android.widget.ImageView.<init>(v7, v0);
        result = com.hihidev.dev.MainActivity.getResources(v19); // android.content.res.Resources
        v8 = result;
        result = com.hihidev.dev.MainActivity.getPackageName(v19); // java.lang.String
        v9 = result;
        v10 = "drawable";
        v11 = v22;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v8, v11, v10, v9);
        v8 = result;
        if (v8 == null) goto L_009c;
        android.widget.ImageView.setImageResource(v7, v8);
        v9 = android.widget.ImageView$ScaleType.FIT_CENTER; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v7, v9);
        v9 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v10 = result;
        android.widget.ImageView.setColorFilter(v7, v10);
        v10 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v10);
        v10 = result;
        android.widget.ImageView.setPadding(v7, v10, v10, v10, v10);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v13 = 44.0f; // 0x42300000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v14 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v13 = result;
        v12 = /* new android.widget.LinearLayout$LayoutParams(v14, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v14, v13);
        android.widget.ImageView.setLayoutParams(v7, v12);
        v12 = new android.graphics.drawable.GradientDrawable();
        v12 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v12);
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        v14 = "#1A";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        v14 = "#";
        v15 = "";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v9, v14, v15);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v9 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v12, v9);
        v9 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v9);
        v9 = result;
        v9 = (float) v9;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v12, v9);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        if (v9 < v4) goto L_0164;
        android.widget.ImageView.setBackground(v7, v12);
        goto L_016a;
        android.widget.ImageView.setBackgroundDrawable(v7, v12);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v4, v0);
        v9 = 1;
        android.widget.LinearLayout.setOrientation(v4, v9);
        v13 = new android.widget.LinearLayout$LayoutParams();
        v14 = 1.0f; // 0x3f800000
        v13 = /* new android.widget.LinearLayout$LayoutParams(v3, v6, v14); */ android.widget.LinearLayout$LayoutParams.<init>(v13, v3, v6, v14);
        v3 = v13;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        v3.leftMargin = v6; // int
        v6 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v6 = result;
        v3.rightMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v4, v3);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v6, v0);
        v13 = v20;
        android.widget.TextView.setText(v6, v13);
        v14 = "#FFFFFF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v14 = result;
        android.widget.TextView.setTextColor(v6, v14);
        android.widget.TextView.setTextSize(v6, v5);
        v14 = 0;
        android.widget.TextView.setTypeface(v6, v14, v9);
        v15 = new android.widget.TextView();
        v15 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v15, v0);
        v9 = v21;
        android.widget.TextView.setText(v15, v9);
        v16 = "#8A9BB5";
        result = android.graphics.Color.parseColor(v16); // int
        v14 = result;
        android.widget.TextView.setTextColor(v15, v14);
        v14 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v15, v14);
        v5 = 0;
        v14 = 1066192077;
        android.widget.TextView.setLineSpacing(v15, v5, v14);
        android.widget.LinearLayout.addView(v4, v6);
        android.widget.LinearLayout.addView(v4, v15);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v14 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v5, v14);
        v16 = v3;
        v14 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v3 = result;
        v17 = v6;
        v6 = 6.0f; // 0x40c00000
        v18 = v8;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v14 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v6 = result;
        android.widget.TextView.setPadding(v5, v3, v8, v14, v6);
        v3 = 0;
        v6 = 1;
        android.widget.TextView.setTypeface(v5, v3, v6);
        v3 = new com.hihidev.dev.MainActivity$47();
        v3 = /* new com.hihidev.dev.MainActivity$47(v0, v1); */ com.hihidev.dev.MainActivity$47.<init>(v3, v0, v1);
        android.widget.TextView.setOnClickListener(v5, v3);
        android.widget.LinearLayout.setOnClickListener(v2, v3);
        android.widget.LinearLayout.addView(v2, v7);
        android.widget.LinearLayout.addView(v2, v4);
        android.widget.LinearLayout.addView(v2, v5);
        if (v1 != null) goto L_02bc;
        v0.btnDisplayState = v5; // android.widget.TextView
        goto L_02d4;
        v6 = 1;
        if (v1 != v6) goto L_02ca;
        v0.btnVpnState = v5; // android.widget.TextView
        goto L_02d4;
        v6 = 2;
        if (v1 != v6) goto L_02d4;
        v0.btnNotifState = v5; // android.widget.TextView
        return v2;
    }

    private android.widget.LinearLayout createBigStartButtonSection() {
        v4 = this;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v4); */ android.widget.LinearLayout.<init>(v0, v4);
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v1 = 17;
        android.widget.LinearLayout.setGravity(v0, v1);
        v1 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v4, v1);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v4, v1);
        v1 = result;
        v3 = 0;
        android.widget.LinearLayout.setPadding(v0, v3, v2, v3, v1);
        v1 = new com.hihidev.dev.MainActivity$BigStartButtonView();
        v1 = /* new com.hihidev.dev.MainActivity$BigStartButtonView(v4, v4); */ com.hihidev.dev.MainActivity$BigStartButtonView.<init>(v1, v4, v4);
        v4.bigStartButtonView = v1; // com.hihidev.dev.MainActivity$BigStartButtonView
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = 220.0f; // 0x435c0000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v4, v2);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v4, v2);
        v2 = result;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v3, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v3, v2);
        v2 = v4.bigStartButtonView; // com.hihidev.dev.MainActivity$BigStartButtonView
        com.hihidev.dev.MainActivity$BigStartButtonView.setLayoutParams(v2, v1);
        v2 = v4.bigStartButtonView; // com.hihidev.dev.MainActivity$BigStartButtonView
        v3 = new com.hihidev.dev.MainActivity$45();
        v3 = /* new com.hihidev.dev.MainActivity$45(v4); */ com.hihidev.dev.MainActivity$45.<init>(v3, v4);
        com.hihidev.dev.MainActivity$BigStartButtonView.setOnClickListener(v2, v3);
        v2 = v4.bigStartButtonView; // com.hihidev.dev.MainActivity$BigStartButtonView
        android.widget.LinearLayout.addView(v0, v2);
        return v0;
    }

    private android.widget.LinearLayout createBottomNav() {
        v16 = this;
        v1 = v16;
        v2 = "drawable";
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v0, v1);
        v3 = v0;
        v4 = 0;
        android.widget.LinearLayout.setOrientation(v3, v4);
        v0 = "#05080C";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.widget.LinearLayout.setBackgroundColor(v3, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 21;
        if (v0 < v5) goto L_0056;
        v0 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v0);
        v0 = result;
        v0 = (float) v0;
        android.widget.LinearLayout.setElevation(v3, v0);
        v0 = new android.view.View();
        v0 = /* new android.view.View(v1); */ android.view.View.<init>(v0, v1);
        v5 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v6 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v6);
        v7 = result;
        v8 = -1;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v8, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v8, v7);
        android.view.View.setLayoutParams(v5, v0);
        v0 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.view.View.setBackgroundColor(v5, v0);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v0, v1);
        v7 = v0;
        android.widget.LinearLayout.setOrientation(v7, v4);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v0 = /* new android.widget.LinearLayout$LayoutParams(v8, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v8, v8);
        android.widget.LinearLayout.setLayoutParams(v7, v0);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v0, v1);
        v9 = v0;
        v10 = 1;
        android.widget.LinearLayout.setOrientation(v9, v10);
        v11 = 17;
        android.widget.LinearLayout.setGravity(v9, v11);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v0 = /* new android.widget.LinearLayout$LayoutParams(v4, v8, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v4, v8, v6);
        android.widget.LinearLayout.setLayoutParams(v9, v0);
        v0 = new android.widget.ImageView();
        v0 = /* new android.widget.ImageView(v1); */ android.widget.ImageView.<init>(v0, v1);
        v1.iconHome = v0; // android.widget.ImageView
        v0 = new android.widget.LinearLayout$LayoutParams();
        v12 = 26.0f; // 0x41d00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v12);
        v13 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v12);
        v14 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v13, v14); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v13, v14);
        v13 = v0;
        v0 = v1.iconHome; // android.widget.ImageView
        android.widget.ImageView.setLayoutParams(v0, v13);
        v0 = v1.iconHome; // android.widget.ImageView
        v14 = android.widget.ImageView$ScaleType.FIT_CENTER; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v0, v14);
        result = com.hihidev.dev.MainActivity.getResources(v16); // android.content.res.Resources
        v0 = result;
        v14 = "ic_home";
        result = com.hihidev.dev.MainActivity.getPackageName(v16); // java.lang.String
        v15 = result;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v0, v14, v2, v15);
        v0 = result;
        if (v0 == null) goto L_015c;
        v14 = v1.iconHome; // android.widget.ImageView
        android.widget.ImageView.setImageResource(v14, v0);
        goto L_015c;
        v0 = exception;
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v1); */ android.widget.TextView.<init>(v0, v1);
        v1.tvHome = v0; // android.widget.TextView
        v14 = "Trang ch�";
        android.widget.TextView.setText(v0, v14);
        v0 = v1.tvHome; // android.widget.TextView
        v14 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v0, v14);
        v0 = v1.tvHome; // android.widget.TextView
        v15 = 0;
        android.widget.TextView.setTypeface(v0, v15, v10);
        v0 = v1.tvHome; // android.widget.TextView
        android.widget.TextView.setGravity(v0, v11);
        v0 = v1.tvHome; // android.widget.TextView
        v15 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v15);
        v14 = result;
        android.widget.TextView.setPadding(v0, v4, v14, v4, v4);
        v0 = v1.iconHome; // android.widget.ImageView
        android.widget.LinearLayout.addView(v9, v0);
        v0 = v1.tvHome; // android.widget.TextView
        android.widget.LinearLayout.addView(v9, v0);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v0, v1);
        v14 = v0;
        android.widget.LinearLayout.setOrientation(v14, v10);
        android.widget.LinearLayout.setGravity(v14, v11);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v0 = /* new android.widget.LinearLayout$LayoutParams(v4, v8, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v4, v8, v6);
        android.widget.LinearLayout.setLayoutParams(v14, v0);
        v0 = new android.widget.ImageView();
        v0 = /* new android.widget.ImageView(v1); */ android.widget.ImageView.<init>(v0, v1);
        v1.iconImpair = v0; // android.widget.ImageView
        v0 = new android.widget.LinearLayout$LayoutParams();
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v12);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v12);
        v8 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v6, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v6, v8);
        v6 = v0;
        v0 = v1.iconImpair; // android.widget.ImageView
        android.widget.ImageView.setLayoutParams(v0, v6);
        v0 = v1.iconImpair; // android.widget.ImageView
        v8 = android.widget.ImageView$ScaleType.FIT_CENTER; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v0, v8);
        result = com.hihidev.dev.MainActivity.getResources(v16); // android.content.res.Resources
        v0 = result;
        v8 = "ic_settings";
        result = com.hihidev.dev.MainActivity.getPackageName(v16); // java.lang.String
        v12 = result;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v0, v8, v2, v12);
        v0 = result;
        if (v0 == null) goto L_0262;
        v2 = v1.iconImpair; // android.widget.ImageView
        android.widget.ImageView.setImageResource(v2, v0);
        goto L_0262;
        v0 = exception;
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v1); */ android.widget.TextView.<init>(v0, v1);
        v1.tvImpair = v0; // android.widget.TextView
        v2 = "Cài đ";
        android.widget.TextView.setText(v0, v2);
        v0 = v1.tvImpair; // android.widget.TextView
        v2 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v0, v2);
        v0 = v1.tvImpair; // android.widget.TextView
        v2 = 0;
        android.widget.TextView.setTypeface(v0, v2, v10);
        v0 = v1.tvImpair; // android.widget.TextView
        android.widget.TextView.setGravity(v0, v11);
        v0 = v1.tvImpair; // android.widget.TextView
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v1, v15);
        v2 = result;
        android.widget.TextView.setPadding(v0, v4, v2, v4, v4);
        v0 = v1.iconImpair; // android.widget.ImageView
        android.widget.LinearLayout.addView(v14, v0);
        v0 = v1.tvImpair; // android.widget.TextView
        android.widget.LinearLayout.addView(v14, v0);
        android.widget.LinearLayout.addView(v7, v9);
        android.widget.LinearLayout.addView(v7, v14);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v0, v1);
        android.widget.LinearLayout.setOrientation(v0, v10);
        android.widget.LinearLayout.addView(v0, v5);
        android.widget.LinearLayout.addView(v0, v7);
        v2 = new com.hihidev.dev.MainActivity$5();
        v2 = /* new com.hihidev.dev.MainActivity$5(v1); */ com.hihidev.dev.MainActivity$5.<init>(v2, v1);
        android.widget.LinearLayout.setOnClickListener(v9, v2);
        v2 = new com.hihidev.dev.MainActivity$6();
        v2 = /* new com.hihidev.dev.MainActivity$6(v1); */ com.hihidev.dev.MainActivity$6.<init>(v2, v1);
        android.widget.LinearLayout.setOnClickListener(v14, v2);
        return v0;
    }

    private android.widget.LinearLayout createBulletRow(java.lang.String p0, java.lang.String p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v0, v7);
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v4 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v4);
        android.widget.LinearLayout.setLayoutParams(v0, v2);
        v2 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v2 = result;
        v3 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v3 = result;
        android.widget.LinearLayout.setPadding(v0, v1, v2, v1, v3);
        v1 = new android.view.View();
        v1 = /* new android.view.View(v7); */ android.view.View.<init>(v1, v7);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v3 = result;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v4, v3);
        v3 = 5.0f; // 0x40a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v3 = result;
        v2.topMargin = v3; // int
        v3 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v3 = result;
        v2.rightMargin = v3; // int
        android.view.View.setLayoutParams(v1, v2);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v4 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v3, v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v4 < v5) goto L_00d4;
        android.view.View.setBackground(v1, v3);
        goto L_00da;
        android.view.View.setBackgroundDrawable(v1, v3);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v4, v7);
        android.widget.TextView.setText(v4, v9);
        v5 = "#FFFFFF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v4, v5);
        v5 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v4, v5);
        v5 = 0;
        v6 = 1067869798;
        android.widget.TextView.setLineSpacing(v4, v5, v6);
        v5 = v7.defaultFont; // android.graphics.Typeface
        if (v5 == null) goto L_0124;
        android.widget.TextView.setTypeface(v4, v5);
        android.widget.LinearLayout.addView(v0, v1);
        android.widget.LinearLayout.addView(v0, v4);
        return v0;
    }

    private android.view.View createColorDotsRow(java.lang.String p0, java.lang.String p1, java.lang.Runnable p2) {
        v22 = this;
        v23 = p0;
        v24 = p1;
        v25 = p2;
        v7 = v22;
        v0 = new android.widget.HorizontalScrollView();
        v0 = /* new android.widget.HorizontalScrollView(v7); */ android.widget.HorizontalScrollView.<init>(v0, v7);
        v8 = v0;
        v0 = 0;
        android.widget.HorizontalScrollView.setHorizontalScrollBarEnabled(v8, v0);
        v1 = 2;
        android.widget.HorizontalScrollView.setOverScrollMode(v8, v1);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v1, v7);
        v9 = v1;
        android.widget.LinearLayout.setOrientation(v9, v0);
        v1 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v1);
        v1 = result;
        v10 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v10);
        v2 = result;
        android.widget.LinearLayout.setPadding(v9, v0, v1, v0, v2);
        v11 = "#FFFFFF";
        v12 = "#1E222B";
        v13 = "#2563EB";
        v14 = "#22C55E";
        v15 = "#EF4444";
        v16 = "#F59E0B";
        v17 = "#8B5CF6";
        v18 = "#06B6D4";
        v19 = "#9CA3AF";
        v20 = "#EC4899";
        v21 = "#E11D48";
        // filled-new-array/range java.lang.String[](v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21)
        v0 = result;
        v11 = v0;
        v0 = v11.length;
        v12 = new android.widget.FrameLayout[v0];
        v0 = v11.length;
        v13 = new android.widget.TextView[v0];
        v14 = new com.hihidev.dev.MainActivity$37();
        v0 = v14;
        v1 = v22;
        v2 = v23;
        v3 = v24;
        v4 = v11;
        v5 = v13;
        v6 = v12;
        com.hihidev.dev.MainActivity$37.<init>(v0, v1, v2, v3, v4, v5, v6);
        v4 = v14;
        v0 = 0;
        v6 = v0;
        v0 = v11.length;
        if (v6 >= v0) goto L_022a;
        v14 = v0[v11];
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v7); */ android.widget.FrameLayout.<init>(v0, v7);
        v15 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v1 = 34.0f; // 0x42080000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v1);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v1);
        v1 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v1);
        v5 = v0;
        if (v6 <= 0) goto L_0122;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v10);
        v0 = result;
        v5.leftMargin = v0; // int
        android.widget.FrameLayout.setLayoutParams(v15, v5);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v3 = v0;
        v0 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v3, v0);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v1);
        v1 = 1.5f; // 0x3fc00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v1);
        v1 = result;
        v2 = "#333A4D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v3, v1, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_0180;
        android.widget.FrameLayout.setBackground(v15, v3);
        goto L_0186;
        android.widget.FrameLayout.setBackgroundDrawable(v15, v3);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v1, v7);
        v2 = v1;
        v1 = "�";
        android.widget.TextView.setText(v2, v1);
        v1 = "#FFFFFF";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v14, v1);
        v1 = result;
        if (v1 == null) goto L_01b8;
        v1 = -1.7014118346046923e+38f; // 0xff000000
        goto L_01ba;
        v1 = -1;
        android.widget.TextView.setTextColor(v2, v1);
        v1 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v2, v1);
        v1 = 0;
        android.widget.TextView.setTypeface(v2, v1, v0);
        v0 = 17;
        android.widget.TextView.setGravity(v2, v0);
        android.widget.FrameLayout.addView(v15, v2);
        v0[v12] = v15;
        v0[v13] = v2;
        v1 = new com.hihidev.dev.MainActivity$38();
        v0 = v1;
        v10 = v1;
        v1 = v22;
        v17 = v2;
        v2 = v23;
        v18 = v3;
        v3 = v14;
        v19 = v5;
        v5 = v25;
        com.hihidev.dev.MainActivity$38.<init>(v0, v1, v2, v3, v4, v5);
        android.widget.FrameLayout.setOnClickListener(v15, v10);
        android.widget.LinearLayout.addView(v9, v15);
        v6 = v6 + 1;
        v10 = 8.0f; // 0x41000000
        goto L_00dc;
        java.lang.Runnable.run(v4);
        android.widget.HorizontalScrollView.addView(v8, v9);
        return v8;
    }

    private android.view.View createCustomSwitch(boolean p0, com.hihidev.dev.MainActivity$OnSwitchChangeListener p1) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v12); */ android.widget.FrameLayout.<init>(v0, v12);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = 50.0f; // 0x42480000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v2);
        v2 = result;
        v3 = 28.0f; // 0x41e00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v3);
        v3 = result;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v3);
        android.widget.FrameLayout.setLayoutParams(v0, v1);
        v1 = new android.view.View();
        v1 = /* new android.view.View(v12); */ android.view.View.<init>(v1, v12);
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = 22.0f; // 0x41b00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v3);
        v3 = result;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v4, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v4, v3);
        v8 = v2;
        v2 = 16;
        v8.gravity = v2; // int
        if (v13 == null) goto L_007c;
        v3 = 25.0f; // 0x41c80000
        goto L_0080;
        v3 = 3.0f; // 0x40400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v3);
        v3 = result;
        v8.leftMargin = v3; // int
        android.view.View.setLayoutParams(v1, v8);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v9 = v3;
        v3 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v9, v3);
        v3 = -1;
        android.graphics.drawable.GradientDrawable.setColor(v9, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        if (v3 < v2) goto L_00c0;
        android.view.View.setBackground(v1, v9);
        goto L_00c6;
        android.view.View.setBackgroundDrawable(v1, v9);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v10 = v3;
        v3 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v3);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v10, v3);
        if (v13 == null) goto L_00f4;
        v3 = "#FF334B";
        goto L_00fa;
        v3 = "#262A38";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v10, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        if (v3 < v2) goto L_011a;
        android.widget.FrameLayout.setBackground(v0, v10);
        goto L_0120;
        android.widget.FrameLayout.setBackgroundDrawable(v0, v10);
        android.widget.FrameLayout.addView(v0, v1);
        v11 = new com.hihidev.dev.MainActivity$36();
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v10;
        v6 = v1;
        v7 = v14;
        com.hihidev.dev.MainActivity$36.<init>(v2, v3, v4, v5, v6, v7);
        android.widget.FrameLayout.setOnClickListener(v0, v11);
        return v0;
    }

    private android.widget.LinearLayout createCustomizerEntryCard() {
        v16 = this;
        v0 = v16;
        result = com.hihidev.dev.MainActivity.createDarkCard(v16); // android.widget.LinearLayout
        v1 = result;
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v3 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v7 = result;
        android.widget.LinearLayout.setPadding(v1, v4, v5, v6, v7);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = -1;
        v6 = -2;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v5, v6);
        v7 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        v4.bottomMargin = v7; // int
        android.widget.LinearLayout.setLayoutParams(v1, v4);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v8 = "Tùy ch�";
        android.widget.TextView.setText(v7, v8);
        v8 = "#71788E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v9 = result;
        android.widget.TextView.setTextColor(v7, v9);
        v9 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v7, v9);
        v10 = 0;
        android.widget.TextView.setTypeface(v7, v10, v2);
        v11 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v11 = result;
        v12 = 0;
        android.widget.TextView.setPadding(v7, v12, v12, v12, v11);
        android.widget.LinearLayout.addView(v1, v7);
        v11 = new android.widget.LinearLayout();
        v11 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v11, v0);
        android.widget.LinearLayout.setOrientation(v11, v12);
        v13 = 16;
        android.widget.LinearLayout.setGravity(v11, v13);
        v14 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v15 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v5 = result;
        android.widget.LinearLayout.setPadding(v11, v15, v9, v10, v5);
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        v9 = "#181B26";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v5, v9);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v9 = result;
        v9 = (float) v9;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v9);
        v9 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v9);
        v10 = result;
        v15 = "#222636";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v15 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v5, v10, v15);
        v10 = android.os.Build$VERSION.SDK_INT; // static int
        if (v10 < v13) goto L_0160;
        android.widget.LinearLayout.setBackground(v11, v5);
        goto L_0166;
        android.widget.LinearLayout.setBackgroundDrawable(v11, v5);
        v10 = new android.widget.FrameLayout();
        v10 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v10, v0);
        v15 = new android.widget.LinearLayout$LayoutParams();
        v3 = 42.0f; // 0x42280000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v3 = result;
        v15 = /* new android.widget.LinearLayout$LayoutParams(v6, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v15, v6, v3);
        v3 = v15;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v6 = result;
        v3.rightMargin = v6; // int
        android.widget.FrameLayout.setLayoutParams(v10, v3);
        v6 = new android.graphics.drawable.GradientDrawable();
        v6 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v6);
        v15 = "#2D2516";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v15 = result;
        android.graphics.drawable.GradientDrawable.setColor(v6, v15);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v14 = result;
        v14 = (float) v14;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v6, v14);
        v14 = android.os.Build$VERSION.SDK_INT; // static int
        if (v14 < v13) goto L_01e2;
        android.widget.FrameLayout.setBackground(v10, v6);
        goto L_01e8;
        android.widget.FrameLayout.setBackgroundDrawable(v10, v6);
        v13 = new android.widget.TextView();
        v13 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v13, v0);
        v14 = "�";
        android.widget.TextView.setText(v13, v14);
        v14 = "#F59E0B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v14 = result;
        android.widget.TextView.setTextColor(v13, v14);
        v14 = 20.0f; // 0x41a00000
        android.widget.TextView.setTextSize(v13, v14);
        v14 = 17;
        android.widget.TextView.setGravity(v13, v14);
        android.widget.FrameLayout.addView(v10, v13);
        v14 = new android.widget.LinearLayout();
        v14 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v14, v0);
        android.widget.LinearLayout.setOrientation(v14, v2);
        v15 = new android.widget.LinearLayout$LayoutParams();
        v2 = -2;
        v15 = /* new android.widget.LinearLayout$LayoutParams(v12, v2, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v15, v12, v2, v9);
        android.widget.LinearLayout.setLayoutParams(v14, v15);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v9 = "Nút n�";
        android.widget.TextView.setText(v2, v9);
        v9 = -1;
        android.widget.TextView.setTextColor(v2, v9);
        v9 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v2, v9);
        v9 = 0;
        v15 = 1;
        android.widget.TextView.setTypeface(v2, v9, v15);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v15 = "Vị trí • Kích thư�";
        android.widget.TextView.setText(v9, v15);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v15 = result;
        android.widget.TextView.setTextColor(v9, v15);
        v15 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v9, v15);
        v15 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v15);
        v15 = result;
        android.widget.TextView.setPadding(v9, v12, v15, v12, v12);
        android.widget.LinearLayout.addView(v14, v2);
        android.widget.LinearLayout.addView(v14, v9);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v12, v0);
        v15 = "�";
        android.widget.TextView.setText(v12, v15);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.widget.TextView.setTextColor(v12, v8);
        v8 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v12, v8);
        android.widget.LinearLayout.addView(v11, v10);
        android.widget.LinearLayout.addView(v11, v14);
        android.widget.LinearLayout.addView(v11, v12);
        v8 = new com.hihidev.dev.MainActivity$15();
        v8 = /* new com.hihidev.dev.MainActivity$15(v0); */ com.hihidev.dev.MainActivity$15.<init>(v8, v0);
        android.widget.LinearLayout.setOnClickListener(v11, v8);
        android.widget.LinearLayout.addView(v1, v11);
        return v1;
    }

    private android.widget.LinearLayout createDarkCard() {
        v6 = this;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v0, v6);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = -1;
        v3 = -2;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v3);
        android.widget.LinearLayout.setLayoutParams(v0, v1);
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        v2 = "#E00D1117";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v2);
        v2 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v2 = result;
        v3 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v1, v2, v3);
        v2 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_0092;
        android.widget.LinearLayout.setBackground(v0, v1);
        goto L_0098;
        android.widget.LinearLayout.setBackgroundDrawable(v0, v1);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v2 = result;
        android.widget.LinearLayout.setPadding(v0, v3, v4, v5, v2);
        return v0;
    }

    private android.widget.LinearLayout createDeviceTempCard() {
        v30 = this;
        v6 = v30;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v0, v6);
        v7 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v1 = -1;
        v2 = -2;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v1, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v1, v2);
        v8 = v0;
        v0 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v0);
        v3 = result;
        v8.topMargin = v3; // int
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v0);
        v3 = result;
        v8.bottomMargin = v3; // int
        android.widget.LinearLayout.setLayoutParams(v7, v8);
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v7, v3);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v4, v6);
        v9 = v4;
        v4 = 0;
        android.widget.LinearLayout.setOrientation(v9, v4);
        v5 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v5);
        v10 = result;
        android.widget.LinearLayout.setPadding(v9, v4, v4, v4, v10);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v10, v6);
        v11 = "▐ Thông Tin Hệ ";
        android.widget.TextView.setText(v10, v11);
        v11 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v12 = result;
        android.widget.TextView.setTextColor(v10, v12);
        android.widget.TextView.setTextSize(v10, v5);
        v5 = 0;
        android.widget.TextView.setTypeface(v10, v5, v3);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v13 = 1.0f; // 0x3f800000
        v12 = /* new android.widget.LinearLayout$LayoutParams(v4, v2, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v4, v2, v13);
        android.widget.TextView.setLayoutParams(v10, v12);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v12, v6);
        v6.tvDeviceTempStatusTop = v12; // android.widget.TextView
        v14 = "...";
        android.widget.TextView.setText(v12, v14);
        v12 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        v15 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v0 = result;
        android.widget.TextView.setTextColor(v12, v0);
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        v12 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v0, v12);
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        android.widget.TextView.setTypeface(v0, v5, v3);
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        v12 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v12);
        v5 = result;
        v3 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v3);
        v1 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v12);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v3);
        v4 = result;
        android.widget.TextView.setPadding(v0, v5, v1, v2, v4);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v5 = v0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "#1A";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v2 = "#";
        v4 = "";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v15, v2, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.graphics.drawable.GradientDrawable.setColor(v5, v0);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v13);
        v0 = result;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v13 = "#4D";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v13);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v15, v2, v4);
        v13 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v5, v0, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v12);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v0 < v3) goto L_01f8;
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        android.widget.TextView.setBackground(v0, v5);
        goto L_0202;
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        android.widget.TextView.setBackgroundDrawable(v0, v5);
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        com.hihidev.dev.MainActivity.startBlink(v6, v0);
        android.widget.LinearLayout.addView(v9, v10);
        v0 = v6.tvDeviceTempStatusTop; // android.widget.TextView
        android.widget.LinearLayout.addView(v9, v0);
        android.widget.LinearLayout.addView(v7, v9);
        result = com.hihidev.dev.MainActivity.createDarkCard(v30); // android.widget.LinearLayout
        v13 = result;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v0, v6);
        v12 = 0;
        android.widget.LinearLayout.setOrientation(v0, v12);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v25 = v5;
        v3 = -1;
        v5 = -2;
        v12 = /* new android.widget.LinearLayout$LayoutParams(v3, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v3, v5);
        android.widget.LinearLayout.setLayoutParams(v0, v12);
        v3 = 16;
        android.widget.LinearLayout.setGravity(v0, v3);
        v3 = new android.widget.ImageView();
        v3 = /* new android.widget.ImageView(v6); */ android.widget.ImageView.<init>(v3, v6);
        v12 = v3;
        result = com.hihidev.dev.MainActivity.getResources(v30); // android.content.res.Resources
        v3 = result;
        result = com.hihidev.dev.MainActivity.getPackageName(v30); // java.lang.String
        v5 = result;
        v26 = v8;
        v8 = "ic_experiment";
        v27 = v9;
        v9 = "drawable";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v3, v8, v9, v5);
        v8 = result;
        if (v8 == null) goto L_02a0;
        android.widget.ImageView.setImageResource(v12, v8);
        v3 = android.widget.ImageView$ScaleType.FIT_CENTER; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v12, v3);
        v3 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v5 = result;
        android.widget.ImageView.setColorFilter(v12, v5);
        v5 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v5);
        v9 = result;
        android.widget.ImageView.setPadding(v12, v9, v9, v9, v9);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v28 = v8;
        v8 = 60.0f; // 0x42700000
        v29 = v9;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v8);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v8);
        v8 = result;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v9, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v9, v8);
        v8 = v5;
        android.widget.ImageView.setLayoutParams(v12, v8);
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        v9 = v5;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v1);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v3, v2, v4);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v1 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setColor(v9, v1);
        v1 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v2 = result;
        v2 = (float) v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v9, v2);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v2 < v3) goto L_0368;
        android.widget.ImageView.setBackground(v12, v9);
        goto L_036e;
        android.widget.ImageView.setBackgroundDrawable(v12, v9);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v2, v6);
        v5 = v2;
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v5, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v1 = 0;
        v3 = 1.0f; // 0x3f800000
        v4 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v1, v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v1, v4, v3);
        v4 = v2;
        v1 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v1 = result;
        v4.leftMargin = v1; // int
        android.widget.LinearLayout.setLayoutParams(v5, v4);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v1, v6);
        v3 = v1;
        v1 = "Nhiệt Đ�";
        android.widget.TextView.setText(v3, v1);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v1 = result;
        android.widget.TextView.setTextColor(v3, v1);
        v1 = 10.0f; // 0x41200000
        android.widget.TextView.setTextSize(v3, v1);
        v1 = 0;
        v2 = 1;
        android.widget.TextView.setTypeface(v3, v1, v2);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v1, v6);
        v6.tvCpuTempBig = v1; // android.widget.TextView
        android.widget.TextView.setText(v1, v14);
        v1 = v6.tvCpuTempBig; // android.widget.TextView
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v2 = result;
        android.widget.TextView.setTextColor(v1, v2);
        v1 = v6.tvCpuTempBig; // android.widget.TextView
        v2 = 36.0f; // 0x42100000
        android.widget.TextView.setTextSize(v1, v2);
        v1 = v6.tvCpuTempBig; // android.widget.TextView
        v2 = 0;
        v14 = 1;
        android.widget.TextView.setTypeface(v1, v2, v14);
        v1 = v6.tvCpuTempBig; // android.widget.TextView
        com.hihidev.dev.MainActivity.startBlink(v6, v1);
        android.widget.LinearLayout.addView(v5, v3);
        v1 = v6.tvCpuTempBig; // android.widget.TextView
        android.widget.LinearLayout.addView(v5, v1);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v1, v6);
        v14 = v1;
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v14, v1);
        v1 = 5;
        android.widget.LinearLayout.setGravity(v14, v1);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v1, v6);
        v15 = v1;
        v1 = "T�";
        android.widget.TextView.setText(v15, v1);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v1 = result;
        android.widget.TextView.setTextColor(v15, v1);
        v1 = 9.0f; // 0x41100000
        android.widget.TextView.setTextSize(v15, v1);
        v1 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v2 = result;
        v11 = 0;
        android.widget.TextView.setPadding(v15, v11, v11, v11, v2);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v2, v6);
        v6.layoutTempBars = v2; // android.widget.LinearLayout
        android.widget.LinearLayout.setOrientation(v2, v11);
        v2 = v6.layoutTempBars; // android.widget.LinearLayout
        v11 = 80;
        android.widget.LinearLayout.setGravity(v2, v11);
        v2 = v6.layoutTempBars; // android.widget.LinearLayout
        v11 = new android.widget.LinearLayout$LayoutParams();
        v1 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v1 = result;
        v16 = v3;
        v3 = -2;
        v11 = /* new android.widget.LinearLayout$LayoutParams(v3, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v3, v1);
        android.widget.LinearLayout.setLayoutParams(v2, v11);
        v1 = 4;
        v2 = new int[v1];
        // fill-array-data v2
        v11 = v2;
        v2 = 0;
        if (v2 >= v1) goto L_05b8;
        v3 = new android.view.View();
        v3 = /* new android.view.View(v6); */ android.view.View.<init>(v3, v6);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v24 = v4;
        v17 = v8;
        v4 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v4);
        v8 = result;
        v4 = v0[v11];
        v4 = (float) v4;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v4);
        v4 = result;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v8, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v8, v4);
        v4 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v4);
        v8 = result;
        v1.leftMargin = v8; // int
        android.view.View.setLayoutParams(v3, v1);
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        v22 = "#1A242D";
        result = android.graphics.Color.parseColor(v22); // int
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v4);
        v4 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v4);
        v4 = result;
        v4 = (float) v4;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v22 = v1;
        v1 = 16;
        if (v4 < v1) goto L_0596;
        android.view.View.setBackground(v3, v8);
        goto L_059c;
        android.view.View.setBackgroundDrawable(v3, v8);
        v4 = v6.layoutTempBars; // android.widget.LinearLayout
        android.widget.LinearLayout.addView(v4, v3);
        v2 = v2 + 1;
        v8 = v17;
        v4 = v24;
        v1 = 4;
        goto L_04fa;
        v24 = v4;
        v17 = v8;
        android.widget.LinearLayout.addView(v14, v15);
        v1 = v6.layoutTempBars; // android.widget.LinearLayout
        android.widget.LinearLayout.addView(v14, v1);
        android.widget.LinearLayout.addView(v0, v12);
        android.widget.LinearLayout.addView(v0, v5);
        android.widget.LinearLayout.addView(v0, v14);
        android.widget.LinearLayout.addView(v13, v0);
        v1 = new android.view.View();
        v1 = /* new android.view.View(v6); */ android.view.View.<init>(v1, v6);
        v8 = v1;
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = -1;
        v3 = 1;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v3);
        v4 = v1;
        v1 = 30.0f; // 0x41f00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v1 = result;
        v2 = 30.0f; // 0x41f00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v2);
        v2 = result;
        v3 = 0;
        android.widget.LinearLayout$LayoutParams.setMargins(v4, v3, v1, v3, v2);
        android.view.View.setLayoutParams(v8, v4);
        v1 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.view.View.setBackgroundColor(v8, v1);
        android.widget.LinearLayout.addView(v13, v8);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v1, v6);
        v3 = v1;
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v3, v1);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v18 = v0;
        v0 = -2;
        v2 = -1;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v0); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v0);
        android.widget.LinearLayout.setLayoutParams(v3, v1);
        v0 = 3.0f; // 0x40400000
        android.widget.LinearLayout.setWeightSum(v3, v0);
        v0 = 17;
        android.widget.LinearLayout.setGravity(v3, v0);
        v2 = "CPU";
        v19 = "...";
        v20 = "sử d�";
        v21 = "#00E5FF";
        v0 = v30;
        v1 = v3;
        v22 = v3;
        v3 = v19;
        v23 = v4;
        v19 = v24;
        v4 = v20;
        v24 = v5;
        v20 = v25;
        v5 = v21;
        result = com.hihidev.dev.MainActivity.addDeviceStatCol(v0, v1, v2, v3, v4, v5); // android.widget.TextView
        v0 = result;
        v6.tvCpuUsagePercent = v0; // android.widget.TextView
        v2 = "RAM";
        v3 = "...";
        v4 = "sử d�";
        v5 = "#00E5FF";
        v0 = v30;
        v1 = v22;
        result = com.hihidev.dev.MainActivity.addDeviceStatCol(v0, v1, v2, v3, v4, v5); // android.widget.TextView
        v0 = result;
        v6.tvRamUsageMb = v0; // android.widget.TextView
        v2 = "PIN";
        v3 = "...";
        v4 = "nhiệt ";
        v5 = "#F59E0B";
        v0 = v30;
        result = com.hihidev.dev.MainActivity.addDeviceStatCol(v0, v1, v2, v3, v4, v5); // android.widget.TextView
        v0 = result;
        v6.tvBatteryTempBottom = v0; // android.widget.TextView
        v0 = v22;
        android.widget.LinearLayout.addView(v13, v0);
        android.widget.LinearLayout.addView(v7, v13);
        return v7;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = result;
        return v0;
        v0 = 0;
    }

    private android.widget.LinearLayout createDialHeroCard(android.widget.ScrollView p0) {
        v16 = this;
        v17 = p0;
        v0 = v16;
        result = com.hihidev.dev.MainActivity.createDarkCard(v16); // android.widget.LinearLayout
        v1 = result;
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        android.widget.LinearLayout.setGravity(v1, v2);
        v3 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v4 = result;
        v5 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        android.widget.LinearLayout.setPadding(v1, v4, v6, v3, v5);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v6 = result;
        v3.bottomMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v6 = new com.hihidev.dev.MainActivity$CyberDialView();
        v6 = /* new com.hihidev.dev.MainActivity$CyberDialView(v0); */ com.hihidev.dev.MainActivity$CyberDialView.<init>(v6, v0);
        v0.cyberDialView = v6; // com.hihidev.dev.MainActivity$CyberDialView
        v6 = new android.widget.LinearLayout$LayoutParams();
        v7 = 190.0f; // 0x433e0000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        v6 = /* new android.widget.LinearLayout$LayoutParams(v8, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v8, v7);
        v6.gravity = v2; // int
        v7 = v0.cyberDialView; // com.hihidev.dev.MainActivity$CyberDialView
        com.hihidev.dev.MainActivity$CyberDialView.setLayoutParams(v7, v6);
        v7 = v0.cyberDialView; // com.hihidev.dev.MainActivity$CyberDialView
        v8 = v0.engineOn; // boolean
        com.hihidev.dev.MainActivity$CyberDialView.setRunning(v7, v8);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v0.tvDialStatus = v7; // android.widget.TextView
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "�";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = v0.currentSelectedMode; // java.lang.String
        if (v9 == null) goto L_00ec;
        goto L_00f2;
        v9 = "Chưa chọn ch�";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        android.widget.TextView.setText(v7, v8);
        v7 = v0.tvDialStatus; // android.widget.TextView
        v8 = "#71788E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.widget.TextView.setTextColor(v7, v8);
        v7 = v0.tvDialStatus; // android.widget.TextView
        v8 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v7, v8);
        v7 = v0.tvDialStatus; // android.widget.TextView
        v9 = 0;
        android.widget.TextView.setTypeface(v7, v9, v2);
        v7 = v0.tvDialStatus; // android.widget.TextView
        v10 = 0;
        android.widget.TextView.setIncludeFontPadding(v7, v10);
        v7 = v0.tvDialStatus; // android.widget.TextView
        v11 = 17;
        android.widget.TextView.setGravity(v7, v11);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v7 = /* new android.widget.LinearLayout$LayoutParams(v5, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v5, v5);
        v12 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v13 = result;
        v7.topMargin = v13; // int
        v13 = v0.tvDialStatus; // android.widget.TextView
        android.widget.TextView.setLayoutParams(v13, v7);
        v13 = new android.widget.LinearLayout();
        v13 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v13, v0);
        android.widget.LinearLayout.setOrientation(v13, v10);
        android.widget.LinearLayout.setGravity(v13, v11);
        v11 = 22.0f; // 0x41b00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v14 = result;
        v15 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v15);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v11 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v15);
        v15 = result;
        android.widget.LinearLayout.setPadding(v13, v14, v2, v11, v15);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v2 = /* new android.widget.LinearLayout$LayoutParams(v5, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v5, v5);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        v2.topMargin = v4; // int
        android.widget.LinearLayout.setLayoutParams(v13, v2);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v11 = "#1D212B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v11);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v11 = result;
        v11 = (float) v11;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v11);
        v11 = android.os.Build$VERSION.SDK_INT; // static int
        v12 = 16;
        if (v11 < v12) goto L_021a;
        android.widget.LinearLayout.setBackground(v13, v4);
        goto L_0220;
        android.widget.LinearLayout.setBackgroundDrawable(v13, v4);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v14 = "�";
        android.widget.TextView.setText(v11, v14);
        v14 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v15 = result;
        android.widget.TextView.setTextColor(v11, v15);
        android.widget.TextView.setTextSize(v11, v8);
        android.widget.TextView.setGravity(v11, v12);
        android.widget.TextView.setIncludeFontPadding(v11, v10);
        v15 = new android.widget.TextView();
        v15 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v15, v0);
        v0.tvDialModeBtn = v15; // android.widget.TextView
        v5 = v0.currentSelectedMode; // java.lang.String
        if (v5 == null) goto L_0276;
        goto L_027c;
        v5 = "Chọn ch�";
        android.widget.TextView.setText(v15, v5);
        v5 = v0.tvDialModeBtn; // android.widget.TextView
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v14 = result;
        android.widget.TextView.setTextColor(v5, v14);
        v5 = v0.tvDialModeBtn; // android.widget.TextView
        android.widget.TextView.setTextSize(v5, v8);
        v5 = v0.tvDialModeBtn; // android.widget.TextView
        v8 = 1;
        android.widget.TextView.setTypeface(v5, v9, v8);
        v5 = v0.tvDialModeBtn; // android.widget.TextView
        android.widget.TextView.setIncludeFontPadding(v5, v10);
        v5 = v0.tvDialModeBtn; // android.widget.TextView
        android.widget.TextView.setGravity(v5, v12);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v8 = -2;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v8, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v8, v8);
        v8 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v8 = result;
        v5.leftMargin = v8; // int
        v8 = v0.tvDialModeBtn; // android.widget.TextView
        android.widget.TextView.setLayoutParams(v8, v5);
        android.widget.LinearLayout.addView(v13, v11);
        v8 = v0.tvDialModeBtn; // android.widget.TextView
        android.widget.LinearLayout.addView(v13, v8);
        v8 = new com.hihidev.dev.MainActivity$8();
        v9 = v17;
        v8 = /* new com.hihidev.dev.MainActivity$8(v0, v9); */ com.hihidev.dev.MainActivity$8.<init>(v8, v0, v9);
        android.widget.LinearLayout.setOnClickListener(v13, v8);
        v8 = v0.cyberDialView; // com.hihidev.dev.MainActivity$CyberDialView
        android.widget.LinearLayout.addView(v1, v8);
        v8 = v0.tvDialStatus; // android.widget.TextView
        android.widget.LinearLayout.addView(v1, v8);
        android.widget.LinearLayout.addView(v1, v13);
        return v1;
    }

    private android.widget.LinearLayout createDisplayTabContent(java.lang.Runnable p0) {
        v24 = this;
        v25 = p0;
        v0 = v24;
        v1 = v25;
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v6 = 0;
        android.widget.LinearLayout.setPadding(v2, v6, v5, v6, v6);
        result = com.hihidev.dev.MainActivity.createDarkCard(v24); // android.widget.LinearLayout
        v5 = result;
        android.widget.LinearLayout.setOrientation(v5, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v7 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v10 = result;
        android.widget.LinearLayout.setPadding(v5, v7, v8, v9, v10);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = -1;
        v9 = -2;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v8, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v8, v9);
        v10 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v10);
        v11 = result;
        v7.bottomMargin = v11; // int
        android.widget.LinearLayout.setLayoutParams(v5, v7);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v12 = "▶ Biểu tượng";
        android.widget.TextView.setText(v11, v12);
        android.widget.TextView.setTextColor(v11, v8);
        v12 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v11, v12);
        v13 = 0;
        android.widget.TextView.setTypeface(v11, v13, v3);
        v14 = new android.widget.TextView();
        v14 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v14, v0);
        v15 = "Hiển thị khi nút nổi đang ở tr�";
        android.widget.TextView.setText(v14, v15);
        v15 = "#71788E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v12 = result;
        android.widget.TextView.setTextColor(v14, v12);
        v12 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v14, v12);
        v12 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v10 = result;
        v12 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v4 = result;
        android.widget.TextView.setPadding(v14, v6, v10, v6, v4);
        android.widget.LinearLayout.addView(v5, v11);
        android.widget.LinearLayout.addView(v5, v14);
        v4 = v0.prefs; // android.content.SharedPreferences
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        v3 = "btn_";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v3);
        v13 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v13);
        v13 = "_icon_play";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        v9 = "��";
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v4, v10, v9);
        v4 = result;
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v3);
        v10 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.createIconsGrid -> android.view.View
        result = com.hihidev.dev.MainActivity.createIconsGrid(v0, v9, v4, v1);
        v9 = result;
        android.widget.LinearLayout.addView(v5, v9);
        v9 = new android.widget.LinearLayout();
        v9 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v9, v0);
        android.widget.LinearLayout.setOrientation(v9, v6);
        v10 = 16;
        android.widget.LinearLayout.setGravity(v9, v10);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v10 = result;
        android.widget.LinearLayout.setPadding(v9, v6, v10, v6, v6);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        v13 = "Kích thước biểu";
        android.widget.TextView.setText(v10, v13);
        android.widget.TextView.setTextColor(v10, v8);
        v13 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v10, v13);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v8 = 1.0f; // 0x3f800000
        v13 = -2;
        v12 = /* new android.widget.LinearLayout$LayoutParams(v6, v13, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v6, v13, v8);
        android.widget.TextView.setLayoutParams(v10, v12);
        v8 = new android.widget.TextView();
        v8 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v8, v0);
        v12 = v0.prefs; // android.content.SharedPreferences
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v3);
        v6 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v6);
        v6 = "_icon_size";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v6 = result;
        v13 = 40;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v12, v6, v13);
        v6 = result;
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v6);
        v13 = "%";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        android.widget.TextView.setText(v8, v12);
        v12 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.widget.TextView.setTextColor(v8, v12);
        v12 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v8, v12);
        v12 = 0;
        v13 = 1;
        android.widget.TextView.setTypeface(v8, v12, v13);
        android.widget.LinearLayout.addView(v9, v10);
        android.widget.LinearLayout.addView(v9, v8);
        android.widget.LinearLayout.addView(v5, v9);
        v12 = new com.hihidev.dev.MainActivity$33();
        v12 = /* new com.hihidev.dev.MainActivity$33(v0, v8, v1); */ com.hihidev.dev.MainActivity$33.<init>(v12, v0, v8, v1);
        v13 = 100;
        // direct: com.hihidev.dev.MainActivity.createRedSeekBar -> android.widget.SeekBar
        result = com.hihidev.dev.MainActivity.createRedSeekBar(v0, v13, v6, v12);
        v12 = result;
        android.widget.LinearLayout.addView(v5, v12);
        v13 = new android.widget.TextView();
        v13 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v13, v0);
        v20 = v4;
        v4 = "Màu biểu t�";
        android.widget.TextView.setText(v13, v4);
        v4 = -1;
        android.widget.TextView.setTextColor(v13, v4);
        v4 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v13, v4);
        v4 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        v19 = v6;
        v6 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v6 = result;
        v21 = v7;
        v7 = 0;
        android.widget.TextView.setPadding(v13, v7, v4, v7, v6);
        android.widget.LinearLayout.addView(v5, v13);
        v4 = v0.prefs; // android.content.SharedPreferences
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v3);
        v7 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = "_icon_color";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v22 = v8;
        v8 = "#FFFFFF";
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v4, v6, v8);
        v4 = result;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v3);
        v8 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.createColorDotsRow -> android.view.View
        result = com.hihidev.dev.MainActivity.createColorDotsRow(v0, v6, v4, v1);
        v6 = result;
        android.widget.LinearLayout.addView(v5, v6);
        android.widget.LinearLayout.addView(v2, v5);
        result = com.hihidev.dev.MainActivity.createDarkCard(v24); // android.widget.LinearLayout
        v6 = result;
        v7 = 1;
        android.widget.LinearLayout.setOrientation(v6, v7);
        v7 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v8 = result;
        v18 = v4;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v4 = result;
        v23 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        android.widget.LinearLayout.setPadding(v6, v8, v4, v5, v7);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = -2;
        v7 = -1;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v7, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v7, v5);
        v5 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v4.bottomMargin = v5; // int
        android.widget.LinearLayout.setLayoutParams(v6, v4);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v7 = "⏹ Biểu tượng";
        android.widget.TextView.setText(v5, v7);
        v7 = -1;
        android.widget.TextView.setTextColor(v5, v7);
        v7 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v5, v7);
        v7 = 0;
        v8 = 1;
        android.widget.TextView.setTypeface(v5, v7, v8);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v8 = "Hiển thị khi nút nổi đang ở tr�";
        android.widget.TextView.setText(v7, v8);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v8 = result;
        android.widget.TextView.setTextColor(v7, v8);
        v8 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v7, v8);
        v8 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v8 = result;
        v15 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v15);
        v15 = result;
        v16 = v4;
        v4 = 0;
        android.widget.TextView.setPadding(v7, v4, v8, v4, v15);
        android.widget.LinearLayout.addView(v6, v5);
        android.widget.LinearLayout.addView(v6, v7);
        v4 = v0.prefs; // android.content.SharedPreferences
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v3);
        v15 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v15);
        v15 = "_icon_stop";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v15);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        v17 = v5;
        v5 = "��";
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v4, v8, v5);
        v4 = result;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v3 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v15);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.createIconsGrid -> android.view.View
        result = com.hihidev.dev.MainActivity.createIconsGrid(v0, v3, v4, v1);
        v3 = result;
        android.widget.LinearLayout.addView(v6, v3);
        android.widget.LinearLayout.addView(v2, v6);
        return v2;
    }

    private android.widget.LinearLayout createEspSettingsCard() {
        v0 = 705;
        result = noxid.fox.sckit.VMPPBridge.i__L(v0, this); // java.lang.Object
        v0 = result;
        v0 = (android.widget.LinearLayout) v0;
        return v0;
    }

    private android.widget.LinearLayout createEspToggleRow(java.lang.String p0, boolean p1, java.lang.String p2, android.view.View$OnClickListener p3) {
        v17 = this;
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v21 = p3;
        v7 = v17;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v0, v7);
        v8 = v0;
        v0 = 0;
        android.widget.LinearLayout.setOrientation(v8, v0);
        v1 = 16;
        android.widget.LinearLayout.setGravity(v8, v1);
        v2 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v3 = result;
        v4 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v4);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v4);
        v4 = result;
        android.widget.LinearLayout.setPadding(v8, v3, v5, v2, v4);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v4 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v4);
        v9 = v2;
        v2 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v2 = result;
        v9.topMargin = v2; // int
        android.widget.LinearLayout.setLayoutParams(v8, v9);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v10 = v2;
        v2 = "#1E1932";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setColor(v10, v2);
        v2 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v5 = result;
        v5 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v10, v5);
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        if (v5 < v1) goto L_00d0;
        android.widget.LinearLayout.setBackground(v8, v10);
        goto L_00d6;
        android.widget.LinearLayout.setBackgroundDrawable(v8, v10);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v5, v7);
        v11 = v5;
        v12 = v18;
        android.widget.TextView.setText(v11, v12);
        v5 = "#FFFFFF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v11, v5);
        android.widget.TextView.setTextSize(v11, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v5 = 1.0f; // 0x3f800000
        v2 = /* new android.widget.LinearLayout$LayoutParams(v0, v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v0, v4, v5);
        android.widget.TextView.setLayoutParams(v11, v2);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v0, v7);
        v13 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v2 = 52.0f; // 0x42500000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v2 = result;
        v4 = 28.0f; // 0x41e00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v4);
        v4 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v4);
        android.widget.LinearLayout.setLayoutParams(v13, v0);
        android.widget.LinearLayout.setGravity(v13, v1);
        v0 = new android.view.View();
        v0 = /* new android.view.View(v7); */ android.view.View.<init>(v0, v7);
        v14 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v2 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v2 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v4, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v4, v2);
        v15 = v0;
        android.view.View.setLayoutParams(v14, v15);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v6 = v0;
        v0 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v6, v0);
        android.graphics.drawable.GradientDrawable.setColor(v6, v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 < v1) goto L_01b2;
        android.view.View.setBackground(v14, v6);
        goto L_01b8;
        android.view.View.setBackgroundDrawable(v14, v6);
        android.widget.LinearLayout.addView(v13, v14);
        v4 = 0;
        v5 = 0;
        v0 = v17;
        v1 = v13;
        v2 = v14;
        v3 = v19;
        v16 = v6;
        v6 = v20;
        com.hihidev.dev.MainActivity.updateToggleState(v0, v1, v2, v3, v4, v5, v6);
        android.widget.LinearLayout.addView(v8, v11);
        android.widget.LinearLayout.addView(v8, v13);
        v6 = new com.hihidev.dev.MainActivity$59();
        v0 = v6;
        v1 = v17;
        v2 = v21;
        v3 = v13;
        v4 = v14;
        v5 = v20;
        com.hihidev.dev.MainActivity$59.<init>(v0, v1, v2, v3, v4, v5);
        android.widget.LinearLayout.setOnClickListener(v8, v6);
        return v8;
    }

    private android.widget.LinearLayout createFeatureCard(java.lang.String p0, java.lang.String p1, java.lang.String p2, int p3) {
        v0 = 711;
        result = noxid.fox.sckit.VMPPBridge.i_LLLI_L(v0, this, p0, p1, p2, p3); // java.lang.Object
        v0 = result;
        v0 = (android.widget.LinearLayout) v0;
        return v0;
    }

    private android.view.View createFloatingCustomizeView() {
        v51 = this;
        v15 = v51;
        v0 = new android.widget.RelativeLayout();
        v0 = /* new android.widget.RelativeLayout(v15); */ android.widget.RelativeLayout.<init>(v0, v15);
        v14 = v0;
        v0 = "#090B10";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.widget.RelativeLayout.setBackgroundColor(v14, v0);
        v6 = 1;
        android.widget.RelativeLayout.setClickable(v14, v6);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v15); */ android.widget.LinearLayout.<init>(v0, v15);
        v13 = v0;
        // static: android.view.View.generateViewId -> int
        result = android.view.View.generateViewId();
        v0 = result;
        android.widget.LinearLayout.setId(v13, v0);
        v7 = 0;
        android.widget.LinearLayout.setOrientation(v13, v7);
        v8 = 16;
        android.widget.LinearLayout.setGravity(v13, v8);
        v9 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v9);
        v0 = result;
        v10 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v10);
        v1 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v9);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v10);
        v3 = result;
        android.widget.LinearLayout.setPadding(v13, v0, v1, v2, v3);
        v0 = "#0B0E15";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.widget.LinearLayout.setBackgroundColor(v13, v0);
        v0 = new android.widget.RelativeLayout$LayoutParams();
        v1 = 64.0f; // 0x42800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v1);
        v1 = result;
        v11 = -1;
        v0 = /* new android.widget.RelativeLayout$LayoutParams(v11, v1); */ android.widget.RelativeLayout$LayoutParams.<init>(v0, v11, v1);
        v12 = v0;
        v0 = 10;
        android.widget.RelativeLayout$LayoutParams.addRule(v12, v0);
        android.widget.LinearLayout.setLayoutParams(v13, v12);
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v15); */ android.widget.FrameLayout.<init>(v0, v15);
        v5 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v1 = 38.0f; // 0x42180000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v1);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v1);
        v1 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v1);
        v4 = v0;
        v0 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v0);
        v1 = result;
        v4.rightMargin = v1; // int
        android.widget.FrameLayout.setLayoutParams(v5, v4);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        v2 = v1;
        v1 = "#2B141C";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v1);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v0);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v0);
        v1 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v1);
        v0 = result;
        v3 = "#421C27";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v0, v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 < v8) goto L_016c;
        android.widget.FrameLayout.setBackground(v5, v2);
        goto L_0172;
        android.widget.FrameLayout.setBackgroundDrawable(v5, v2);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v0, v15);
        v3 = "�";
        android.widget.TextView.setText(v0, v3);
        v3 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.widget.TextView.setTextColor(v0, v3);
        v3 = 20.0f; // 0x41a00000
        android.widget.TextView.setTextSize(v0, v3);
        v10 = 17;
        android.widget.TextView.setGravity(v0, v10);
        android.widget.FrameLayout.addView(v5, v0);
        v3 = new com.hihidev.dev.MainActivity$16();
        v3 = /* new com.hihidev.dev.MainActivity$16(v15); */ com.hihidev.dev.MainActivity$16.<init>(v3, v15);
        android.widget.FrameLayout.setOnClickListener(v5, v3);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v15); */ android.widget.LinearLayout.<init>(v3, v15);
        android.widget.LinearLayout.setOrientation(v3, v6);
        v10 = new android.widget.LinearLayout$LayoutParams();
        v8 = -2;
        v10 = /* new android.widget.LinearLayout$LayoutParams(v7, v8, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v10, v7, v8, v1);
        android.widget.LinearLayout.setLayoutParams(v3, v10);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v1, v15);
        v8 = "Tùy ch�";
        android.widget.TextView.setText(v1, v8);
        android.widget.TextView.setTextColor(v1, v11);
        android.widget.TextView.setTextSize(v1, v9);
        v8 = 0;
        android.widget.TextView.setTypeface(v1, v8, v6);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v11, v15);
        v9 = "Freeze";
        android.widget.TextView.setText(v11, v9);
        v24 = "#F59E0B";
        result = android.graphics.Color.parseColor(v24); // int
        v7 = result;
        android.widget.TextView.setTextColor(v11, v7);
        v7 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v11, v7);
        android.widget.TextView.setTypeface(v11, v8, v6);
        android.widget.LinearLayout.addView(v3, v1);
        android.widget.LinearLayout.addView(v3, v11);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v15); */ android.widget.LinearLayout.<init>(v7, v15);
        v6 = 0;
        android.widget.LinearLayout.setOrientation(v7, v6);
        v6 = 16;
        android.widget.LinearLayout.setGravity(v7, v6);
        v6 = 3;
        v8 = new android.widget.TextView[v6];
        v6 = "Ghost";
        v30 = v0;
        v0 = "Teleport";
        // filled-new-array java.lang.String[](v9, v6, v0)
        v0 = result;
        v9 = v3;
        v6 = 20.0f; // 0x41a00000
        v3 = v0;
        v0 = new com.hihidev.dev.MainActivity$17();
        v0 = /* new com.hihidev.dev.MainActivity$17(v15); */ com.hihidev.dev.MainActivity$17.<init>(v0, v15);
        v17 = new com.hihidev.dev.MainActivity$18();
        v31 = v0;
        v0 = v17;
        v20 = v1;
        v1 = v51;
        v33 = v2;
        v2 = v11;
        v34 = v4;
        v4 = v8;
        v6 = v5;
        v5 = v31;
        com.hihidev.dev.MainActivity$18.<init>(v0, v1, v2, v3, v4, v5);
        v1 = 0;
        v4 = 3;
        if (v1 >= v4) goto L_0378;
        v4 = v1 + 1;
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v5, v15);
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v4);
        v2 = result;
        android.widget.TextView.setText(v5, v2);
        v2 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v5, v2);
        v38 = v3;
        v2 = 0;
        v3 = 1;
        android.widget.TextView.setTypeface(v5, v2, v3);
        v2 = 17;
        android.widget.TextView.setGravity(v5, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v39 = v10;
        v3 = 34.0f; // 0x42080000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v10, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v10, v3);
        v3 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v2.rightMargin = v3; // int
        android.widget.TextView.setLayoutParams(v5, v2);
        v0[v8] = v5;
        v3 = new com.hihidev.dev.MainActivity$19();
        v3 = /* new com.hihidev.dev.MainActivity$19(v15, v4, v0); */ com.hihidev.dev.MainActivity$19.<init>(v3, v15, v4, v0);
        android.widget.TextView.setOnClickListener(v5, v3);
        android.widget.LinearLayout.addView(v7, v5);
        v1 = v1 + 1;
        v3 = v38;
        v10 = v39;
        goto L_02d2;
        v38 = v3;
        v39 = v10;
        v1 = new android.widget.FrameLayout();
        v1 = /* new android.widget.FrameLayout(v15); */ android.widget.FrameLayout.<init>(v1, v15);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = 34.0f; // 0x42080000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v5 = result;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v4, v5);
        v3 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v4 = result;
        v2.rightMargin = v4; // int
        android.widget.FrameLayout.setLayoutParams(v1, v2);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v4 = "#1D202B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v5 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v5);
        v5 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v5);
        v5 = result;
        v5 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v5);
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v10 = 16;
        if (v5 < v10) goto L_0406;
        android.widget.FrameLayout.setBackground(v1, v3);
        goto L_040c;
        android.widget.FrameLayout.setBackgroundDrawable(v1, v3);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v5, v15);
        v10 = v5;
        v5 = "��";
        android.widget.TextView.setText(v10, v5);
        v5 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v10, v5);
        v5 = 14.0f; // 0x41600000
        android.widget.TextView.setTextSize(v10, v5);
        v5 = 17;
        android.widget.TextView.setGravity(v10, v5);
        android.widget.FrameLayout.addView(v1, v10);
        v5 = new android.widget.FrameLayout();
        v5 = /* new android.widget.FrameLayout(v15); */ android.widget.FrameLayout.<init>(v5, v15);
        v40 = v2;
        v2 = new android.widget.LinearLayout$LayoutParams();
        v41 = v3;
        v36 = v8;
        v3 = 34.0f; // 0x42080000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v8, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v8, v3);
        android.widget.FrameLayout.setLayoutParams(v5, v2);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v3);
        v3 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_04ce;
        android.widget.FrameLayout.setBackground(v5, v2);
        goto L_04d4;
        android.widget.FrameLayout.setBackgroundDrawable(v5, v2);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v3, v15);
        v4 = "�";
        android.widget.TextView.setText(v3, v4);
        result = android.graphics.Color.parseColor(v24); // int
        v4 = result;
        android.widget.TextView.setTextColor(v3, v4);
        v4 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v3, v4);
        v4 = 0;
        v8 = 1;
        android.widget.TextView.setTypeface(v3, v4, v8);
        v4 = 17;
        android.widget.TextView.setGravity(v3, v4);
        android.widget.FrameLayout.addView(v5, v3);
        android.widget.LinearLayout.addView(v7, v1);
        android.widget.LinearLayout.addView(v7, v5);
        android.widget.LinearLayout.addView(v13, v6);
        android.widget.LinearLayout.addView(v13, v9);
        android.widget.LinearLayout.addView(v13, v7);
        android.widget.RelativeLayout.addView(v14, v13);
        v4 = new android.widget.ScrollView();
        v4 = /* new android.widget.ScrollView(v15); */ android.widget.ScrollView.<init>(v4, v15);
        v8 = v4;
        v4 = 1;
        android.widget.ScrollView.setFillViewport(v8, v4);
        v4 = new android.widget.RelativeLayout$LayoutParams();
        v24 = v1;
        v1 = -1;
        v4 = /* new android.widget.RelativeLayout$LayoutParams(v1, v1); */ android.widget.RelativeLayout$LayoutParams.<init>(v4, v1, v1);
        v1 = v4;
        // virtual: android.widget.LinearLayout.getId -> int
        result = android.widget.LinearLayout.getId(v13);
        v4 = result;
        v42 = v2;
        v2 = 3;
        android.widget.RelativeLayout$LayoutParams.addRule(v1, v2, v4);
        android.widget.ScrollView.setLayoutParams(v8, v1);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v15); */ android.widget.LinearLayout.<init>(v2, v15);
        v4 = 1;
        android.widget.LinearLayout.setOrientation(v2, v4);
        v29 = v1;
        v4 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v1 = result;
        v43 = v3;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v3 = result;
        v44 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v5 = result;
        v4 = 40.0f; // 0x42200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v4 = result;
        android.widget.LinearLayout.setPadding(v2, v1, v3, v5, v4);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v15); */ android.widget.LinearLayout.<init>(v1, v15);
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v1, v3);
        v3 = 17;
        android.widget.LinearLayout.setGravity(v1, v3);
        v3 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v4 = result;
        v5 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v5);
        v5 = result;
        v45 = v6;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v6 = result;
        v3 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        android.widget.LinearLayout.setPadding(v1, v4, v5, v6, v3);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = 210.0f; // 0x43520000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v4 = result;
        v5 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v5, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v5, v4);
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v6 = v4;
        v4 = "#10131C";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v6, v4);
        v4 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v5 = result;
        v4 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v6, v4);
        v4 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v5 = result;
        v32 = "#1C202E";
        result = android.graphics.Color.parseColor(v32); // int
        v4 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v6, v5, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v4 < v5) goto L_06a6;
        android.widget.LinearLayout.setBackground(v1, v6);
        goto L_06ac;
        android.widget.LinearLayout.setBackgroundDrawable(v1, v6);
        v4 = new android.widget.FrameLayout();
        v4 = /* new android.widget.FrameLayout(v15); */ android.widget.FrameLayout.<init>(v4, v15);
        v15.btnFloatingPreview = v4; // android.widget.FrameLayout
        v5 = new android.widget.LinearLayout$LayoutParams();
        v32 = v3;
        v3 = 70.0f; // 0x428c0000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v47 = v6;
        v6 = 70.0f; // 0x428c0000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v6);
        v6 = result;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v3, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v3, v6);
        android.widget.FrameLayout.setLayoutParams(v4, v5);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v3, v15);
        v15.tvPreviewIconText = v3; // android.widget.TextView
        v4 = 17;
        android.widget.TextView.setGravity(v3, v4);
        v3 = v15.btnFloatingPreview; // android.widget.FrameLayout
        v4 = v15.tvPreviewIconText; // android.widget.TextView
        v5 = new android.widget.FrameLayout$LayoutParams();
        v6 = -1;
        v5 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v6, v6);
        android.widget.FrameLayout.addView(v3, v4, v5);
        v3 = v15.btnFloatingPreview; // android.widget.FrameLayout
        v4 = new com.hihidev.dev.MainActivity$20();
        v6 = v31;
        v4 = /* new com.hihidev.dev.MainActivity$20(v15, v6); */ com.hihidev.dev.MainActivity$20.<init>(v4, v15, v6);
        android.widget.FrameLayout.setOnClickListener(v3, v4);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v3, v15);
        v15.tvPreviewIndicator = v3; // android.widget.TextView
        v4 = "● Chạm để xe";
        android.widget.TextView.setText(v3, v4);
        v3 = v15.tvPreviewIndicator; // android.widget.TextView
        v4 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.TextView.setTextColor(v3, v4);
        v3 = v15.tvPreviewIndicator; // android.widget.TextView
        v4 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v3, v4);
        v3 = v15.tvPreviewIndicator; // android.widget.TextView
        v4 = 0;
        v5 = 1;
        android.widget.TextView.setTypeface(v3, v4, v5);
        v3 = v15.tvPreviewIndicator; // android.widget.TextView
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v5 = result;
        v16 = v7;
        v17 = v8;
        v7 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v7);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v7);
        v7 = result;
        android.widget.TextView.setPadding(v3, v5, v8, v4, v7);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v4);
        v4 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v4 = result;
        v3.topMargin = v4; // int
        v4 = v15.tvPreviewIndicator; // android.widget.TextView
        android.widget.TextView.setLayoutParams(v4, v3);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v8 = v4;
        v4 = "#1B1E28";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v4);
        v4 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v5 = result;
        v4 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v4 < v5) goto L_0830;
        v4 = v15.tvPreviewIndicator; // android.widget.TextView
        android.widget.TextView.setBackground(v4, v8);
        goto L_083a;
        v4 = v15.tvPreviewIndicator; // android.widget.TextView
        android.widget.TextView.setBackgroundDrawable(v4, v8);
        v4 = v15.btnFloatingPreview; // android.widget.FrameLayout
        android.widget.LinearLayout.addView(v1, v4);
        v4 = v15.tvPreviewIndicator; // android.widget.TextView
        android.widget.LinearLayout.addView(v1, v4);
        android.widget.LinearLayout.addView(v2, v1);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v15); */ android.widget.LinearLayout.<init>(v4, v15);
        v7 = v4;
        v4 = 0;
        android.widget.LinearLayout.setOrientation(v7, v4);
        v4 = 3.0f; // 0x40400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v5 = result;
        v21 = v1;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v1 = result;
        v26 = v3;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v4 = result;
        android.widget.LinearLayout.setPadding(v7, v5, v1, v3, v4);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v3 = 44.0f; // 0x42300000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v4 = -1;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v4, v3);
        v3 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v3);
        v3 = result;
        v1.topMargin = v3; // int
        android.widget.LinearLayout.setLayoutParams(v7, v1);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v4 = "#161922";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v4);
        v4 = 22.0f; // 0x41b00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v15, v4);
        v4 = result;
        v4 = (float) v4;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v4 < v5) goto L_0910;
        android.widget.LinearLayout.setBackground(v7, v3);
        goto L_0916;
        android.widget.LinearLayout.setBackgroundDrawable(v7, v3);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v4, v15);
        v5 = v4;
        v4 = "✨ Kiểu ";
        android.widget.TextView.setText(v5, v4);
        v4 = 17;
        android.widget.TextView.setGravity(v5, v4);
        v4 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v5, v4);
        v19 = v1;
        v1 = 1;
        v4 = 0;
        android.widget.TextView.setTypeface(v5, v4, v1);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v23 = v3;
        v31 = v8;
        v3 = 0;
        v4 = 1.0f; // 0x3f800000
        v8 = -1;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v3, v8, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v3, v8, v4);
        android.widget.TextView.setLayoutParams(v5, v1);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v1, v15);
        v3 = "������ Hi�";
        android.widget.TextView.setText(v1, v3);
        v3 = 17;
        android.widget.TextView.setGravity(v1, v3);
        v3 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v1, v3);
        v3 = 0;
        v4 = 1;
        android.widget.TextView.setTypeface(v1, v3, v4);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v35 = v9;
        v4 = 1.0f; // 0x3f800000
        v8 = 0;
        v9 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v8, v9, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v8, v9, v4);
        android.widget.TextView.setLayoutParams(v1, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v15); */ android.widget.TextView.<init>(v3, v15);
        v4 = "������ Tươ";
        android.widget.TextView.setText(v3, v4);
        v4 = 17;
        android.widget.TextView.setGravity(v3, v4);
        v4 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v3, v4);
        v4 = 0;
        v8 = 1;
        android.widget.TextView.setTypeface(v3, v4, v8);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v18 = v10;
        v8 = 1.0f; // 0x3f800000
        v9 = 0;
        v10 = -1;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v9, v10, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v9, v10, v8);
        android.widget.TextView.setLayoutParams(v3, v4);
        android.widget.LinearLayout.addView(v7, v5);
        android.widget.LinearLayout.addView(v7, v1);
        android.widget.LinearLayout.addView(v7, v3);
        android.widget.LinearLayout.addView(v2, v7);
        // direct: com.hihidev.dev.MainActivity.createStyleTabContent -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createStyleTabContent(v15, v6);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.createDisplayTabContent -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createDisplayTabContent(v15, v6);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.createInteractionTabContent -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createInteractionTabContent(v15, v6);
        v8 = result;
        v4 = 8;
        android.widget.LinearLayout.setVisibility(v9, v4);
        android.widget.LinearLayout.setVisibility(v8, v4);
        android.widget.LinearLayout.addView(v2, v10);
        android.widget.LinearLayout.addView(v2, v9);
        android.widget.LinearLayout.addView(v2, v8);
        v22 = new com.hihidev.dev.MainActivity$21();
        v4 = v22;
        v27 = v5;
        v25 = v44;
        v5 = v51;
        v37 = v6;
        v28 = v45;
        v44 = v47;
        v6 = v27;
        v45 = v7;
        v7 = v10;
        v46 = v8;
        v50 = v31;
        v31 = v2;
        v2 = v17;
        v17 = v36;
        v36 = v50;
        v8 = v1;
        v47 = v9;
        v48 = v10;
        v50 = v39;
        v39 = v18;
        v18 = v50;
        v10 = v3;
        v49 = v11;
        v11 = v46;
        com.hihidev.dev.MainActivity$21.<init>(v4, v5, v6, v7, v8, v9, v10, v11);
        v9 = v22;
        v10 = new com.hihidev.dev.MainActivity$22();
        v4 = v10;
        v6 = v48;
        v7 = v47;
        v8 = v46;
        com.hihidev.dev.MainActivity$22.<init>(v4, v5, v6, v7, v8, v9);
        v4 = v27;
        android.widget.TextView.setOnClickListener(v4, v10);
        v5 = new com.hihidev.dev.MainActivity$23();
        v10 = v5;
        v11 = v51;
        v6 = v12;
        v12 = v48;
        v7 = v13;
        v13 = v47;
        v8 = v14;
        v14 = v46;
        v15 = v9;
        com.hihidev.dev.MainActivity$23.<init>(v10, v11, v12, v13, v14, v15);
        android.widget.TextView.setOnClickListener(v1, v5);
        v5 = new com.hihidev.dev.MainActivity$24();
        v10 = v5;
        com.hihidev.dev.MainActivity$24.<init>(v10, v11, v12, v13, v14, v15);
        android.widget.TextView.setOnClickListener(v3, v5);
        java.lang.Runnable.run(v9);
        java.lang.Runnable.run(v0);
        v5 = v31;
        android.widget.ScrollView.addView(v2, v5);
        android.widget.RelativeLayout.addView(v8, v2);
        return v8;
    }

    private android.widget.LinearLayout createFloatingSettingsCard() {
        v8 = this;
        // direct: com.hihidev.dev.MainActivity.createDarkCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createDarkCard(v8);
        v0 = result;
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = -1;
        v3 = -2;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v3);
        v2 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v2);
        v3 = result;
        v1.topMargin = v3; // int
        android.widget.LinearLayout.setLayoutParams(v0, v1);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v8); */ android.widget.TextView.<init>(v3, v8);
        v4 = "Menu nút n�";
        android.widget.TextView.setText(v3, v4);
        v4 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v3, v4);
        v4 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v5 = result;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = v8.defaultFont; // android.graphics.Typeface
        v6 = 1;
        if (v5 == null) goto L_0078;
        android.widget.TextView.setTypeface(v3, v5, v6);
        goto L_0080;
        v5 = 0;
        android.widget.TextView.setTypeface(v3, v5, v6);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v8); */ android.widget.TextView.<init>(v5, v8);
        v6 = "Mở menu điều khiển nhanh ngay trên màn ";
        android.widget.TextView.setText(v5, v6);
        android.widget.TextView.setTextSize(v5, v2);
        v6 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.widget.TextView.setTextColor(v5, v6);
        v6 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v6);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v2);
        v2 = result;
        v7 = 0;
        android.widget.TextView.setPadding(v5, v7, v6, v7, v2);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v5);
        v2 = com.hihidev.dev.FloatingService.isFloatingRunning; // static boolean
        v6 = new com.hihidev.dev.MainActivity$56();
        v6 = /* new com.hihidev.dev.MainActivity$56(v8); */ com.hihidev.dev.MainActivity$56.<init>(v6, v8);
        v7 = "Bật menu nút ";
        // direct: com.hihidev.dev.MainActivity.createEspToggleRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspToggleRow(v8, v7, v2, v4, v6);
        v4 = result;
        android.widget.LinearLayout.addView(v0, v4);
        return v0;
    }

    private android.widget.LinearLayout createGameSelectorCard() {
        v13 = this;
        // direct: com.hihidev.dev.MainActivity.createDarkCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createDarkCard(v13);
        v0 = result;
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 16;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v3);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v3);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v3);
        v7 = result;
        android.widget.LinearLayout.setPadding(v0, v4, v5, v6, v7);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = -1;
        v6 = -2;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v5, v6);
        v7 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v7);
        v8 = result;
        v4.bottomMargin = v8; // int
        android.widget.LinearLayout.setLayoutParams(v0, v4);
        v8 = new android.widget.ImageView();
        v8 = /* new android.widget.ImageView(v13); */ android.widget.ImageView.<init>(v8, v13);
        v13.ivGameIcon = v8; // android.widget.ImageView
        v8 = new android.widget.LinearLayout$LayoutParams();
        v9 = 52.0f; // 0x42500000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v9);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v9);
        v9 = result;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v10, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v10, v9);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v3);
        v3 = result;
        v8.rightMargin = v3; // int
        v3 = v13.ivGameIcon; // android.widget.ImageView
        android.widget.ImageView.setLayoutParams(v3, v8);
        v3 = v13.ivGameIcon; // android.widget.ImageView
        v9 = android.widget.ImageView$ScaleType.CENTER_CROP; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v3, v9);
        com.hihidev.dev.MainActivity.updateGameIconDrawable(v13);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v13); */ android.widget.LinearLayout.<init>(v3, v13);
        v9 = 1;
        android.widget.LinearLayout.setOrientation(v3, v9);
        v10 = new android.widget.LinearLayout$LayoutParams();
        v11 = 1.0f; // 0x3f800000
        v10 = /* new android.widget.LinearLayout$LayoutParams(v1, v6, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v10, v1, v6, v11);
        android.widget.LinearLayout.setLayoutParams(v3, v10);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v1, v13);
        v13.tvSelectedGameName = v1; // android.widget.TextView
        // direct: com.hihidev.dev.MainActivity.getSelectedGameDisplayName -> java.lang.String
        result = com.hihidev.dev.MainActivity.getSelectedGameDisplayName(v13);
        v6 = result;
        android.widget.TextView.setText(v1, v6);
        v1 = v13.tvSelectedGameName; // android.widget.TextView
        android.widget.TextView.setTextColor(v1, v5);
        v1 = v13.tvSelectedGameName; // android.widget.TextView
        android.widget.TextView.setTextSize(v1, v7);
        v1 = v13.tvSelectedGameName; // android.widget.TextView
        v5 = 0;
        android.widget.TextView.setTypeface(v1, v5, v9);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v1, v13);
        v13.tvSelectedGameSub = v1; // android.widget.TextView
        v5 = "2.131.1";
        android.widget.TextView.setText(v1, v5);
        v1 = v13.tvSelectedGameSub; // android.widget.TextView
        v5 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v6 = result;
        android.widget.TextView.setTextColor(v1, v6);
        v1 = v13.tvSelectedGameSub; // android.widget.TextView
        v6 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v1, v6);
        v1 = v13.tvSelectedGameName; // android.widget.TextView
        android.widget.LinearLayout.addView(v3, v1);
        v1 = v13.tvSelectedGameSub; // android.widget.TextView
        android.widget.LinearLayout.addView(v3, v1);
        v1 = new android.widget.FrameLayout();
        v1 = /* new android.widget.FrameLayout(v13); */ android.widget.FrameLayout.<init>(v1, v13);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v7 = 36.0f; // 0x42100000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v7);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v7);
        v7 = result;
        v6 = /* new android.widget.LinearLayout$LayoutParams(v10, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v10, v7);
        android.widget.FrameLayout.setLayoutParams(v1, v6);
        v7 = new android.graphics.drawable.GradientDrawable();
        v7 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v7);
        android.graphics.drawable.GradientDrawable.setShape(v7, v9);
        v9 = "#141C26";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v7, v9);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v11);
        v9 = result;
        v10 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v10);
        v10 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v7, v9, v10);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        if (v9 < v2) goto L_01f8;
        android.widget.FrameLayout.setBackground(v1, v7);
        goto L_01fe;
        android.widget.FrameLayout.setBackgroundDrawable(v1, v7);
        v2 = new android.widget.ImageView();
        v2 = /* new android.widget.ImageView(v13); */ android.widget.ImageView.<init>(v2, v13);
        // virtual: com.hihidev.dev.MainActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.MainActivity.getResources(v13);
        v9 = result;
        // virtual: com.hihidev.dev.MainActivity.getPackageName -> java.lang.String
        result = com.hihidev.dev.MainActivity.getPackageName(v13);
        v10 = result;
        v11 = "ic_chevron_down";
        v12 = "drawable";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v9, v11, v12, v10);
        v9 = result;
        if (v9 == null) goto L_0236;
        android.widget.ImageView.setImageResource(v2, v9);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.ImageView.setColorFilter(v2, v5);
        v5 = new android.widget.FrameLayout$LayoutParams();
        v10 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v10);
        v11 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v10);
        v10 = result;
        v5 = /* new android.widget.FrameLayout$LayoutParams(v11, v10); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v11, v10);
        v10 = 17;
        v5.gravity = v10; // int
        android.widget.FrameLayout.addView(v1, v2, v5);
        v10 = v13.ivGameIcon; // android.widget.ImageView
        android.widget.LinearLayout.addView(v0, v10);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v1);
        v10 = new com.hihidev.dev.MainActivity$43();
        v10 = /* new com.hihidev.dev.MainActivity$43(v13); */ com.hihidev.dev.MainActivity$43.<init>(v10, v13);
        android.widget.LinearLayout.setOnClickListener(v0, v10);
        return v0;
    }

    private android.widget.LinearLayout createHardwareStatsCard() {
        v13 = this;
        // direct: com.hihidev.dev.MainActivity.createDarkCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createDarkCard(v13);
        v0 = result;
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v2);
        v3 = result;
        v4 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v4);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v2);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v4);
        v4 = result;
        android.widget.LinearLayout.setPadding(v0, v3, v5, v2, v4);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v4 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v4);
        android.widget.LinearLayout.setLayoutParams(v0, v2);
        v2 = new com.hihidev.dev.MainActivity$CpuChipIconView();
        v2 = /* new com.hihidev.dev.MainActivity$CpuChipIconView(v13, v13); */ com.hihidev.dev.MainActivity$CpuChipIconView.<init>(v2, v13, v13);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v3, v13);
        v13.tvCpuUsagePercent = v3; // android.widget.TextView
        v5 = "CPU";
        // direct: com.hihidev.dev.MainActivity.createStatColumn -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createStatColumn(v13, v5, v2, v3);
        v2 = result;
        v3 = new com.hihidev.dev.MainActivity$RamListIconView();
        v3 = /* new com.hihidev.dev.MainActivity$RamListIconView(v13, v13); */ com.hihidev.dev.MainActivity$RamListIconView.<init>(v3, v13, v13);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v5, v13);
        v13.tvRamUsageMb = v5; // android.widget.TextView
        v6 = "RAM";
        // direct: com.hihidev.dev.MainActivity.createStatColumn -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createStatColumn(v13, v6, v3, v5);
        v3 = result;
        v5 = new com.hihidev.dev.MainActivity$PingChartIconView();
        v5 = /* new com.hihidev.dev.MainActivity$PingChartIconView(v13, v13); */ com.hihidev.dev.MainActivity$PingChartIconView.<init>(v5, v13, v13);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v6, v13);
        v13.tvPingHeaderRight = v6; // android.widget.TextView
        v7 = "PING";
        // direct: com.hihidev.dev.MainActivity.createStatColumn -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createStatColumn(v13, v7, v5, v6);
        v5 = result;
        v6 = new android.view.View();
        v6 = /* new android.view.View(v13); */ android.view.View.<init>(v6, v13);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v8);
        v9 = result;
        v10 = 50.0f; // 0x42480000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v10);
        v11 = result;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v9, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v9, v11);
        android.view.View.setLayoutParams(v6, v7);
        v7 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v9 = result;
        android.view.View.setBackgroundColor(v6, v9);
        v9 = new android.view.View();
        v9 = /* new android.view.View(v13); */ android.view.View.<init>(v9, v13);
        v11 = new android.widget.LinearLayout$LayoutParams();
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v8);
        v12 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v13, v10);
        v10 = result;
        v11 = /* new android.widget.LinearLayout$LayoutParams(v12, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v12, v10);
        android.view.View.setLayoutParams(v9, v11);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        android.view.View.setBackgroundColor(v9, v7);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v7 = /* new android.widget.LinearLayout$LayoutParams(v1, v4, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v1, v4, v8);
        android.widget.LinearLayout.addView(v0, v2, v7);
        android.widget.LinearLayout.addView(v0, v6);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v7 = /* new android.widget.LinearLayout$LayoutParams(v1, v4, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v1, v4, v8);
        android.widget.LinearLayout.addView(v0, v3, v7);
        android.widget.LinearLayout.addView(v0, v9);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v7 = /* new android.widget.LinearLayout$LayoutParams(v1, v4, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v1, v4, v8);
        android.widget.LinearLayout.addView(v0, v5, v7);
        v1 = v13.tvCpuUsagePercent; // android.widget.TextView
        v4 = "--%";
        android.widget.TextView.setText(v1, v4);
        v1 = v13.tvRamUsageMb; // android.widget.TextView
        v4 = "-- MB";
        android.widget.TextView.setText(v1, v4);
        v1 = v13.tvPingHeaderRight; // android.widget.TextView
        v4 = "-- ms";
        android.widget.TextView.setText(v1, v4);
        return v0;
    }

    private android.widget.LinearLayout createHeaderView() {
        v21 = this;
        v0 = v21;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = 0;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v3 = 16;
        android.widget.LinearLayout.setGravity(v1, v3);
        v4 = "#080A0F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.LinearLayout.setBackgroundColor(v1, v4);
        v4 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v6 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v7 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v8 = result;
        android.widget.LinearLayout.setPadding(v1, v5, v7, v4, v8);
        v4 = new android.widget.FrameLayout();
        v4 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v4, v0);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v7 = 42.0f; // 0x42280000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v8, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v8, v7);
        android.widget.FrameLayout.setLayoutParams(v4, v5);
        v7 = new android.graphics.drawable.GradientDrawable();
        v7 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v7);
        v8 = "#1B141C";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setColor(v7, v8);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v8 = result;
        v8 = (float) v8;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v7, v8);
        v8 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v9 = result;
        v10 = "#2D1622";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v10);
        v10 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v7, v9, v10);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        if (v9 < v3) goto L_00f4;
        android.widget.FrameLayout.setBackground(v4, v7);
        goto L_00fa;
        android.widget.FrameLayout.setBackgroundDrawable(v4, v7);
        v9 = new android.widget.ImageView();
        v9 = /* new android.widget.ImageView(v0); */ android.widget.ImageView.<init>(v9, v0);
        result = com.hihidev.dev.MainActivity.getResources(v21); // android.content.res.Resources
        v10 = result;
        result = com.hihidev.dev.MainActivity.getPackageName(v21); // java.lang.String
        v11 = result;
        v12 = "logo";
        v13 = "drawable";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v10, v12, v13, v11);
        v10 = result;
        if (v10 != null) goto L_014a;
        result = com.hihidev.dev.MainActivity.getResources(v21); // android.content.res.Resources
        v11 = result;
        result = com.hihidev.dev.MainActivity.getPackageName(v21); // java.lang.String
        v12 = result;
        v14 = "app_avatar";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v11, v14, v13, v12);
        v10 = result;
        if (v10 == null) goto L_0154;
        android.widget.ImageView.setImageResource(v9, v10);
        v11 = android.widget.ImageView$ScaleType.CENTER_CROP; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v9, v11);
        v11 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v12 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v13 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v14 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v11 = result;
        android.widget.ImageView.setPadding(v9, v12, v13, v14, v11);
        v11 = new android.widget.FrameLayout$LayoutParams();
        v12 = -1;
        v11 = /* new android.widget.FrameLayout$LayoutParams(v12, v12); */ android.widget.FrameLayout$LayoutParams.<init>(v11, v12, v12);
        android.widget.FrameLayout.addView(v4, v9, v11);
        v11 = new android.widget.LinearLayout();
        v11 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v11, v0);
        v13 = 1;
        android.widget.LinearLayout.setOrientation(v11, v13);
        v14 = new android.widget.LinearLayout$LayoutParams();
        v15 = -2;
        v14 = /* new android.widget.LinearLayout$LayoutParams(v2, v15, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v14, v2, v15, v8);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v15 = result;
        v14.leftMargin = v15; // int
        android.widget.LinearLayout.setLayoutParams(v11, v14);
        v15 = new android.widget.TextView();
        v15 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v15, v0);
        v8 = new android.text.SpannableString();
        v6 = "Hihi Ping vip V3";
        v8 = /* new android.text.SpannableString(v6); */ android.text.SpannableString.<init>(v8, v6);
        v6 = v8;
        v8 = new android.text.style.ForegroundColorSpan();
        v8 = /* new android.text.style.ForegroundColorSpan(v12); */ android.text.style.ForegroundColorSpan.<init>(v8, v12);
        v12 = 4;
        v3 = 33;
        android.text.SpannableString.setSpan(v6, v8, v2, v12, v3);
        v8 = new android.text.style.ForegroundColorSpan();
        v16 = "#00E5FF";
        result = android.graphics.Color.parseColor(v16); // int
        v2 = result;
        v8 = /* new android.text.style.ForegroundColorSpan(v2); */ android.text.style.ForegroundColorSpan.<init>(v8, v2);
        // virtual: android.text.SpannableString.length -> int
        result = android.text.SpannableString.length(v6);
        v2 = result;
        android.text.SpannableString.setSpan(v6, v8, v12, v2, v3);
        android.widget.TextView.setText(v15, v6);
        v2 = 19.0f; // 0x41980000
        android.widget.TextView.setTextSize(v15, v2);
        v2 = v0.DelayXFont; // android.graphics.Typeface
        if (v2 == null) goto L_023e;
        goto L_0242;
        v2 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v15, v2, v13);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v3 = "• Hihi Ping vip V3";
        android.widget.TextView.setText(v2, v3);
        result = android.graphics.Color.parseColor(v16); // int
        v3 = result;
        android.widget.TextView.setTextColor(v2, v3);
        v3 = 9.0f; // 0x41100000
        android.widget.TextView.setTextSize(v2, v3);
        v3 = v0.DelayXFont; // android.graphics.Typeface
        if (v3 == null) goto L_0282;
        goto L_0286;
        v3 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v3, v13);
        v3 = 1034147594;
        android.widget.TextView.setLetterSpacing(v2, v3);
        android.widget.LinearLayout.addView(v11, v15);
        android.widget.LinearLayout.addView(v11, v2);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v8 = 0;
        android.widget.LinearLayout.setOrientation(v3, v8);
        v8 = 16;
        android.widget.LinearLayout.setGravity(v3, v8);
        v8 = new android.widget.FrameLayout();
        v8 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v8, v0);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v13 = 38.0f; // 0x42180000
        v16 = v2;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v2 = result;
        v17 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v5 = result;
        v12 = /* new android.widget.LinearLayout$LayoutParams(v2, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v2, v5);
        v2 = v12;
        v5 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v2.rightMargin = v5; // int
        android.widget.FrameLayout.setLayoutParams(v8, v2);
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        v12 = "#15222E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.graphics.drawable.GradientDrawable.setColor(v5, v12);
        v12 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v13 = result;
        v12 = (float) v13;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v12);
        v12 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v13 = result;
        v12 = "#1C3549";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v5, v13, v12);
        v12 = android.os.Build$VERSION.SDK_INT; // static int
        v13 = 16;
        if (v12 < v13) goto L_0370;
        android.widget.FrameLayout.setBackground(v8, v5);
        goto L_0376;
        android.widget.FrameLayout.setBackgroundDrawable(v8, v5);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v12, v0);
        v13 = "��";
        android.widget.TextView.setText(v12, v13);
        v13 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v12, v13);
        v13 = 17;
        android.widget.TextView.setGravity(v12, v13);
        android.widget.FrameLayout.addView(v8, v12);
        v13 = new android.widget.FrameLayout();
        v13 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v13, v0);
        v19 = v2;
        v2 = new android.widget.LinearLayout$LayoutParams();
        v20 = v5;
        v18 = v6;
        v5 = 38.0f; // 0x42180000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v6, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v6, v5);
        android.widget.FrameLayout.setLayoutParams(v13, v2);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v5 = "#161922";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v5);
        v5 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v5 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v5);
        v5 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v6 = "#222736";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v5, v6);
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 16;
        if (v5 < v6) goto L_0448;
        android.widget.FrameLayout.setBackground(v13, v2);
        goto L_044e;
        android.widget.FrameLayout.setBackgroundDrawable(v13, v2);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v6 = "�";
        android.widget.TextView.setText(v5, v6);
        v6 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.widget.TextView.setTextColor(v5, v6);
        v6 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v5, v6);
        v6 = 17;
        android.widget.TextView.setGravity(v5, v6);
        android.widget.FrameLayout.addView(v13, v5);
        v6 = new com.hihidev.dev.MainActivity$46();
        v6 = /* new com.hihidev.dev.MainActivity$46(v0); */ com.hihidev.dev.MainActivity$46.<init>(v6, v0);
        android.widget.FrameLayout.setOnClickListener(v13, v6);
        android.widget.LinearLayout.addView(v3, v8);
        android.widget.LinearLayout.addView(v3, v13);
        android.widget.LinearLayout.addView(v1, v4);
        android.widget.LinearLayout.addView(v1, v11);
        android.widget.LinearLayout.addView(v1, v3);
        return v1;
    }

    private android.widget.LinearLayout createHealthCard() {
        v14 = this;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v0, v14);
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 16;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v3);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v3);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v3);
        v7 = result;
        android.widget.LinearLayout.setPadding(v0, v4, v5, v6, v7);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = -1;
        v6 = -2;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v5, v6);
        v6 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v6);
        v7 = result;
        v4.bottomMargin = v7; // int
        android.widget.LinearLayout.setLayoutParams(v0, v4);
        v7 = new android.graphics.drawable.GradientDrawable();
        v7 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v7);
        v8 = "#0D1815";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setColor(v7, v8);
        v8 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v8);
        v8 = result;
        v8 = (float) v8;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v7, v8);
        v8 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v8);
        v8 = result;
        v9 = "#143526";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v7, v8, v9);
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        if (v8 < v2) goto L_00d2;
        android.widget.LinearLayout.setBackground(v0, v7);
        goto L_00d8;
        android.widget.LinearLayout.setBackgroundDrawable(v0, v7);
        v8 = new android.widget.FrameLayout();
        v8 = /* new android.widget.FrameLayout(v14); */ android.widget.FrameLayout.<init>(v8, v14);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v10 = 38.0f; // 0x42180000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v10);
        v11 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v10);
        v10 = result;
        v9 = /* new android.widget.LinearLayout$LayoutParams(v11, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v11, v10);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v6);
        v10 = result;
        v9.rightMargin = v10; // int
        android.widget.FrameLayout.setLayoutParams(v8, v9);
        v10 = new android.graphics.drawable.GradientDrawable();
        v10 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v10);
        v11 = "#153A2A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.graphics.drawable.GradientDrawable.setColor(v10, v11);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v10, v6);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        if (v6 < v2) goto L_0152;
        android.widget.FrameLayout.setBackground(v8, v10);
        goto L_0158;
        android.widget.FrameLayout.setBackgroundDrawable(v8, v10);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v2, v14);
        v6 = "�";
        android.widget.TextView.setText(v2, v6);
        v6 = "#22C55E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.widget.TextView.setTextColor(v2, v6);
        v6 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v2, v6);
        v6 = 17;
        android.widget.TextView.setGravity(v2, v6);
        android.widget.FrameLayout.addView(v8, v2);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v6, v14);
        v11 = 1;
        android.widget.LinearLayout.setOrientation(v6, v11);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v12, v14);
        v13 = "Sức khỏe: Ổ";
        android.widget.TextView.setText(v12, v13);
        android.widget.TextView.setTextColor(v12, v5);
        android.widget.TextView.setTextSize(v12, v3);
        v3 = 0;
        android.widget.TextView.setTypeface(v12, v3, v11);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v3, v14);
        v5 = "Chưa ghi nhận lần tắt b�";
        android.widget.TextView.setText(v3, v5);
        v5 = "#6B8A7A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v3, v5);
        v5 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v5);
        v5 = result;
        android.widget.TextView.setPadding(v3, v1, v5, v1, v1);
        android.widget.LinearLayout.addView(v6, v12);
        android.widget.LinearLayout.addView(v6, v3);
        android.widget.LinearLayout.addView(v0, v8);
        android.widget.LinearLayout.addView(v0, v6);
        return v0;
    }

    private android.widget.ScrollView createHomeView() {
        v8 = this;
        v0 = new android.widget.ScrollView();
        v0 = /* new android.widget.ScrollView(v8); */ android.widget.ScrollView.<init>(v0, v8);
        v1 = 1;
        android.widget.ScrollView.setFillViewport(v0, v1);
        v2 = 2;
        android.widget.ScrollView.setOverScrollMode(v0, v2);
        v3 = 0;
        android.widget.ScrollView.setVerticalScrollBarEnabled(v0, v3);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v8); */ android.widget.LinearLayout.<init>(v3, v8);
        android.widget.LinearLayout.setOrientation(v3, v1);
        v4 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v4);
        v5 = result;
        v6 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v6);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v4);
        v4 = result;
        v7 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v7);
        v7 = result;
        android.widget.LinearLayout.setPadding(v3, v5, v6, v4, v7);
        // direct: com.hihidev.dev.MainActivity.createDialHeroCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createDialHeroCard(v8, v0);
        v4 = result;
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createRunFfMaxButton -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createRunFfMaxButton(v8);
        v4 = result;
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createHealthCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createHealthCard(v8);
        v4 = result;
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createTwoStatusCards -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createTwoStatusCards(v8);
        v4 = result;
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createModeSelectionCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createModeSelectionCard(v8, v0);
        v4 = result;
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createAimLagCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createAimLagCard(v8);
        v4 = result;
        v8.cardAimLagSettings = v4; // android.view.View
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createFloatingSettingsCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createFloatingSettingsCard(v8);
        v4 = result;
        v8.cardFloatingSettings = v4; // android.view.View
        android.widget.LinearLayout.addView(v3, v4);
        // direct: com.hihidev.dev.MainActivity.createEspSettingsCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createEspSettingsCard(v8);
        v4 = result;
        v8.cardEspSettings = v4; // android.view.View
        android.widget.LinearLayout.addView(v3, v4);
        v4 = "Đóng b�";
        v5 = "Đóng băng kẻ địch khi gi";
        v6 = "#00E5FF";
        // direct: com.hihidev.dev.MainActivity.createFeatureCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createFeatureCard(v8, v4, v5, v6, v1);
        v1 = result;
        v8.cardFreeze = v1; // android.view.View
        v1 = "Ẩn th";
        v4 = "Ẩn thân khỏi tầm nhìn";
        // direct: com.hihidev.dev.MainActivity.createFeatureCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createFeatureCard(v8, v1, v4, v6, v2);
        v1 = result;
        v8.cardGhost = v1; // android.view.View
        v1 = "Dịch chuy";
        v2 = "Dịch chuyển tức thời đến vị";
        v4 = "#F59E0B";
        v5 = 3;
        // direct: com.hihidev.dev.MainActivity.createFeatureCard -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createFeatureCard(v8, v1, v2, v4, v5);
        v1 = result;
        v8.cardTeleport = v1; // android.view.View
        v1 = v8.cardFreeze; // android.view.View
        android.widget.LinearLayout.addView(v3, v1);
        v1 = v8.cardGhost; // android.view.View
        android.widget.LinearLayout.addView(v3, v1);
        v1 = v8.cardTeleport; // android.view.View
        android.widget.LinearLayout.addView(v3, v1);
        // direct: com.hihidev.dev.MainActivity.createWarningBox -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createWarningBox(v8);
        v1 = result;
        android.widget.LinearLayout.addView(v3, v1);
        android.widget.ScrollView.addView(v0, v3);
        return v0;
    }

    private android.view.View createIconsGrid(java.lang.String p0, java.lang.String p1, java.lang.Runnable p2) {
        v43 = this;
        v44 = p0;
        v45 = p1;
        v46 = p2;
        v6 = v43;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v0, v6);
        v7 = v0;
        v0 = 1;
        android.widget.LinearLayout.setOrientation(v7, v0);
        v8 = "��";
        v9 = "��";
        v10 = "��";
        v11 = "��";
        v12 = "��";
        v13 = "��";
        v14 = "��";
        v15 = "��";
        v16 = "�";
        v17 = "��";
        v18 = "�";
        v19 = "�";
        v20 = "��";
        v21 = "�";
        v22 = "�";
        v23 = "��";
        v24 = "��";
        v25 = "��";
        v26 = "��";
        v27 = "��";
        v28 = "��";
        v29 = "��";
        v30 = "��";
        v31 = "��";
        v32 = "��";
        v33 = "�";
        v34 = "��";
        v35 = "�";
        v36 = "�";
        v37 = "��";
        v38 = "��";
        v39 = "��";
        v40 = "��";
        v41 = "�";
        v42 = "�";
        // filled-new-array/range java.lang.String[](v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42)
        v0 = result;
        v8 = v0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v9 = v0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v10 = v0;
        v11 = new com.hihidev.dev.MainActivity$39();
        v0 = v11;
        v1 = v43;
        v2 = v44;
        v3 = v45;
        v4 = v10;
        v5 = v9;
        com.hihidev.dev.MainActivity$39.<init>(v0, v1, v2, v3, v4, v5);
        v4 = v11;
        v11 = v8.length;
        v12 = 5;
        v0 = 0;
        v13 = v0;
        if (v13 >= v11) goto L_024e;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v0, v6);
        v14 = v0;
        v15 = 0;
        android.widget.LinearLayout.setOrientation(v14, v15);
        v0 = 3.0f; // 0x40400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v0);
        v1 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v0);
        v0 = result;
        android.widget.LinearLayout.setPadding(v14, v15, v1, v15, v0);
        v0 = 0;
        v5 = v0;
        if (v5 >= v12) goto L_0232;
        v3 = v13 + v5;
        if (v3 < v11) goto L_0156;
        v18 = v8;
        goto L_023a;
        v2 = v0[v8];
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v6); */ android.widget.FrameLayout.<init>(v0, v6);
        v1 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v15 = 48.0f; // 0x42400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v15);
        v15 = result;
        v17 = v3;
        v3 = 1.0f; // 0x3f800000
        v18 = v8;
        v8 = 0;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v8, v15, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v8, v15, v3);
        v15 = v0;
        if (v5 <= 0) goto L_01a0;
        v0 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v0);
        v0 = result;
        v15.leftMargin = v0; // int
        android.widget.FrameLayout.setLayoutParams(v1, v15);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v0, v6);
        v3 = v0;
        android.widget.TextView.setText(v3, v2);
        v0 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v3, v0);
        v0 = 17;
        android.widget.TextView.setGravity(v3, v0);
        v0 = new android.widget.FrameLayout$LayoutParams();
        v8 = -1;
        v0 = /* new android.widget.FrameLayout$LayoutParams(v8, v8); */ android.widget.FrameLayout$LayoutParams.<init>(v0, v8, v8);
        android.widget.FrameLayout.addView(v1, v3, v0);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v9, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v10, v3);
        v8 = new com.hihidev.dev.MainActivity$40();
        v0 = v8;
        v6 = v1;
        v1 = v43;
        v19 = v2;
        v2 = v44;
        v20 = v3;
        v3 = v19;
        v21 = v5;
        v5 = v46;
        com.hihidev.dev.MainActivity$40.<init>(v0, v1, v2, v3, v4, v5);
        android.widget.FrameLayout.setOnClickListener(v6, v8);
        android.widget.LinearLayout.addView(v14, v6);
        v5 = v21 + 1;
        v15 = 0;
        v6 = v43;
        v8 = v18;
        goto L_0142;
        v21 = v5;
        v18 = v8;
        android.widget.LinearLayout.addView(v7, v14);
        v13 += v12;
        v6 = v43;
        v8 = v18;
        goto L_010c;
        java.lang.Runnable.run(v4);
        return v7;
    }

    private android.widget.ScrollView createImpairView() {
        v1 = this;
        v0 = new android.widget.ScrollView();
        v0 = /* new android.widget.ScrollView(v1); */ android.widget.ScrollView.<init>(v0, v1);
        return v0;
    }

    private android.widget.LinearLayout createInteractionTabContent(java.lang.Runnable p0) {
        v24 = this;
        v25 = p0;
        v0 = v24;
        v1 = v25;
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v6 = 0;
        android.widget.LinearLayout.setPadding(v2, v6, v5, v6, v6);
        v7 = "������ Không";
        v8 = "������ Soun";
        v9 = "������ Sound";
        v10 = "������ G";
        v11 = "������ T";
        v12 = "������ G";
        v13 = "������ G";
        v14 = "������ Dr";
        v15 = "������ Dr";
        v16 = "������ Dr";
        v17 = "������ Dr";
        v18 = "⚡ Confirm";
        v19 = "⚡ Confirm";
        // filled-new-array/range java.lang.String[](v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19)
        v5 = result;
        result = com.hihidev.dev.MainActivity.createDarkCard(v24); // android.widget.LinearLayout
        v7 = result;
        android.widget.LinearLayout.setOrientation(v7, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v11 = result;
        android.widget.LinearLayout.setPadding(v7, v8, v9, v10, v11);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v9 = -1;
        v10 = -2;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v9, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v9, v10);
        v11 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v12 = result;
        v8.bottomMargin = v12; // int
        android.widget.LinearLayout.setLayoutParams(v7, v8);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v12, v0);
        v13 = "������ Âm thanh b�";
        android.widget.TextView.setText(v12, v13);
        android.widget.TextView.setTextColor(v12, v9);
        v13 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v12, v13);
        v14 = 0;
        android.widget.TextView.setTypeface(v12, v14, v3);
        v15 = new android.widget.TextView();
        v15 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v15, v0);
        v14 = "Phát khi nút nổi chuyển sang trạng ";
        android.widget.TextView.setText(v15, v14);
        v14 = "#71788E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v13 = result;
        android.widget.TextView.setTextColor(v15, v13);
        v13 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v15, v13);
        v13 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v11 = result;
        v13 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v9 = result;
        android.widget.TextView.setPadding(v15, v6, v11, v6, v9);
        android.widget.LinearLayout.addView(v7, v12);
        android.widget.LinearLayout.addView(v7, v15);
        v9 = v0.prefs; // android.content.SharedPreferences
        v11 = new java.lang.StringBuilder();
        v11 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v11);
        v6 = "btn_";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v6);
        v13 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v13);
        v13 = "_sound_start";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v11);
        v11 = result;
        v10 = 11;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v9, v11, v10);
        v9 = result;
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v6);
        v11 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.createSoundChipsGrid -> android.view.View
        result = com.hihidev.dev.MainActivity.createSoundChipsGrid(v0, v10, v9, v5, v1);
        v10 = result;
        android.widget.LinearLayout.addView(v7, v10);
        android.widget.LinearLayout.addView(v2, v7);
        result = com.hihidev.dev.MainActivity.createDarkCard(v24); // android.widget.LinearLayout
        v10 = result;
        android.widget.LinearLayout.setOrientation(v10, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v11 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v13 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v3 = result;
        v21 = v7;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v7 = result;
        android.widget.LinearLayout.setPadding(v10, v11, v13, v3, v7);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v7 = -2;
        v11 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v11, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v11, v7);
        v7 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v11 = result;
        v3.bottomMargin = v11; // int
        android.widget.LinearLayout.setLayoutParams(v10, v3);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v11 = "������ Âm thanh k�";
        android.widget.TextView.setText(v7, v11);
        v11 = -1;
        android.widget.TextView.setTextColor(v7, v11);
        v11 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v7, v11);
        v11 = 0;
        v13 = 1;
        android.widget.TextView.setTypeface(v7, v11, v13);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v13 = "Phát khi nút nổi chuyển sang trạng ";
        android.widget.TextView.setText(v11, v13);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v13 = result;
        android.widget.TextView.setTextColor(v11, v13);
        v13 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v11, v13);
        v13 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v4 = result;
        v13 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v13 = result;
        v20 = v3;
        v3 = 0;
        android.widget.TextView.setPadding(v11, v3, v4, v3, v13);
        android.widget.LinearLayout.addView(v10, v7);
        android.widget.LinearLayout.addView(v10, v11);
        v3 = v0.prefs; // android.content.SharedPreferences
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        v13 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v13);
        v13 = "_sound_end";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v23 = v7;
        v7 = 9;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v3, v4, v7);
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        v7 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.createSoundChipsGrid -> android.view.View
        result = com.hihidev.dev.MainActivity.createSoundChipsGrid(v0, v4, v3, v5, v1);
        v4 = result;
        android.widget.LinearLayout.addView(v10, v4);
        android.widget.LinearLayout.addView(v2, v10);
        result = com.hihidev.dev.MainActivity.createDarkCard(v24); // android.widget.LinearLayout
        v4 = result;
        v7 = 1;
        android.widget.LinearLayout.setOrientation(v4, v7);
        v7 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v13 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v1 = result;
        v22 = v3;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        android.widget.LinearLayout.setPadding(v4, v13, v1, v3, v7);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v3 = -2;
        v7 = -1;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v7, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v7, v3);
        v3 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v7 = result;
        v1.bottomMargin = v7; // int
        android.widget.LinearLayout.setLayoutParams(v4, v1);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v7 = "������ Đ�";
        android.widget.TextView.setText(v3, v7);
        v7 = -1;
        android.widget.TextView.setTextColor(v3, v7);
        v7 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v3, v7);
        v7 = 0;
        v13 = 1;
        android.widget.TextView.setTypeface(v3, v7, v13);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v13 = "Phản hồi rung giống khi Phát ";
        android.widget.TextView.setText(v7, v13);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v13 = result;
        android.widget.TextView.setTextColor(v7, v13);
        v13 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v7, v13);
        v13 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v13 = result;
        v14 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v14 = result;
        v16 = v1;
        v1 = 0;
        android.widget.TextView.setPadding(v7, v1, v13, v1, v14);
        android.widget.LinearLayout.addView(v4, v3);
        android.widget.LinearLayout.addView(v4, v7);
        v1 = v0.prefs; // android.content.SharedPreferences
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v6);
        v14 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        v14 = "_vibe_start";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v13 = result;
        v14 = 1;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v1, v13, v14);
        v1 = result;
        v13 = new com.hihidev.dev.MainActivity$34();
        v13 = /* new com.hihidev.dev.MainActivity$34(v0); */ com.hihidev.dev.MainActivity$34.<init>(v13, v0);
        v14 = "������  Rung khi b�";
        // direct: com.hihidev.dev.MainActivity.createSwitchRow -> android.view.View
        result = com.hihidev.dev.MainActivity.createSwitchRow(v0, v14, v1, v13);
        v13 = result;
        android.widget.LinearLayout.addView(v4, v13);
        v13 = v0.prefs; // android.content.SharedPreferences
        v14 = new java.lang.StringBuilder();
        v14 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v14);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v14, v6);
        v6 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v14, v6);
        v6 = "_vibe_end";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v14, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v14);
        v6 = result;
        v14 = 1;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v13, v6, v14);
        v6 = result;
        v13 = new com.hihidev.dev.MainActivity$35();
        v13 = /* new com.hihidev.dev.MainActivity$35(v0); */ com.hihidev.dev.MainActivity$35.<init>(v13, v0);
        v14 = "������  Rung khi kế";
        // direct: com.hihidev.dev.MainActivity.createSwitchRow -> android.view.View
        result = com.hihidev.dev.MainActivity.createSwitchRow(v0, v14, v6, v13);
        v13 = result;
        android.widget.LinearLayout.addView(v4, v13);
        android.widget.LinearLayout.addView(v2, v4);
        return v2;
    }

    private android.view.View createModeItemRow(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.lang.String p3, int p4, java.util.List p5) {
        v31 = this;
        v32 = p0;
        v33 = p1;
        v34 = p2;
        v35 = p3;
        v36 = p4;
        v37 = p5;
        v7 = v31;
        v8 = v32;
        v9 = v34;
        v10 = v36;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v0, v7);
        v11 = v0;
        v0 = 0;
        android.widget.LinearLayout.setOrientation(v11, v0);
        v1 = 16;
        android.widget.LinearLayout.setGravity(v11, v1);
        v2 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v6 = result;
        android.widget.LinearLayout.setPadding(v11, v3, v4, v5, v6);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        v12 = v3;
        v3 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v6 = result;
        v12.topMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v11, v12);
        v6 = new android.graphics.drawable.GradientDrawable();
        v6 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v6);
        v13 = v6;
        v6 = "#181B26";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v13, v6);
        v6 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v13, v6);
        v6 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v6);
        v14 = result;
        v15 = "#222636";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v15 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v13, v14, v15);
        v14 = android.os.Build$VERSION.SDK_INT; // static int
        if (v14 < v1) goto L_0100;
        android.widget.LinearLayout.setBackground(v11, v13);
        goto L_0106;
        android.widget.LinearLayout.setBackgroundDrawable(v11, v13);
        v14 = new android.widget.FrameLayout();
        v14 = /* new android.widget.FrameLayout(v7); */ android.widget.FrameLayout.<init>(v14, v7);
        v15 = new android.widget.LinearLayout$LayoutParams();
        v3 = 42.0f; // 0x42280000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v3 = result;
        v15 = /* new android.widget.LinearLayout$LayoutParams(v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v15, v4, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v3 = result;
        v15.rightMargin = v3; // int
        android.widget.FrameLayout.setLayoutParams(v14, v15);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v4 = v3;
        v3 = "#202433";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        if (v3 < v1) goto L_0182;
        android.widget.FrameLayout.setBackground(v14, v4);
        goto L_0188;
        android.widget.FrameLayout.setBackgroundDrawable(v14, v4);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v3, v7);
        v2 = v35;
        android.widget.TextView.setText(v3, v2);
        v1 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v3, v1);
        v1 = 17;
        android.widget.TextView.setGravity(v3, v1);
        android.widget.FrameLayout.addView(v14, v3);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v1, v7);
        v0 = 1;
        android.widget.LinearLayout.setOrientation(v1, v0);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v2 = 0;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v5, v6);
        android.widget.LinearLayout.setLayoutParams(v1, v0);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v7); */ android.widget.LinearLayout.<init>(v0, v7);
        v6 = v0;
        android.widget.LinearLayout.setOrientation(v6, v2);
        v0 = 16;
        android.widget.LinearLayout.setGravity(v6, v0);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        v2 = v0;
        android.widget.TextView.setText(v2, v8);
        v0 = -1;
        android.widget.TextView.setTextColor(v2, v0);
        v0 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v2, v0);
        v0 = 0;
        v5 = 1;
        android.widget.TextView.setTypeface(v2, v0, v5);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        android.widget.TextView.setText(v0, v9);
        v5 = 9.0f; // 0x41100000
        android.widget.TextView.setTextSize(v0, v5);
        v24 = v3;
        v3 = 1;
        v5 = 0;
        android.widget.TextView.setTypeface(v0, v5, v3);
        v3 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v5 = result;
        v25 = v4;
        v4 = 2.0f; // 0x40000000
        v26 = v12;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v4);
        v12 = result;
        v27 = v13;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v13 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v4);
        v3 = result;
        android.widget.TextView.setPadding(v0, v5, v12, v13, v3);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v5, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v5, v5);
        v12 = v3;
        v3 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v5 = result;
        v12.leftMargin = v5; // int
        android.widget.TextView.setLayoutParams(v0, v12);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v13 = v3;
        v3 = "An toà";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v9);
        v3 = result;
        if (v3 != null) goto L_030a;
        v3 = "SAFE";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v9);
        v3 = result;
        if (v3 == null) goto L_02de;
        goto L_030a;
        v3 = "#332211";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v13, v3);
        v3 = "#F59E0B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.widget.TextView.setTextColor(v0, v3);
        goto L_0332;
        v3 = "#143526";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v13, v3);
        v3 = "#22C55E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.widget.TextView.setTextColor(v0, v3);
        v3 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v3);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v13, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v3 < v5) goto L_035c;
        android.widget.TextView.setBackground(v0, v13);
        goto L_0362;
        android.widget.TextView.setBackgroundDrawable(v0, v13);
        android.widget.LinearLayout.addView(v6, v2);
        android.widget.LinearLayout.addView(v6, v0);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v3, v7);
        v5 = v3;
        v3 = v33;
        android.widget.TextView.setText(v5, v3);
        v23 = "#71788E";
        result = android.graphics.Color.parseColor(v23); // int
        v4 = result;
        android.widget.TextView.setTextColor(v5, v4);
        v4 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v5, v4);
        v23 = v0;
        v4 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v4);
        v0 = result;
        v4 = 0;
        android.widget.TextView.setPadding(v5, v4, v0, v4, v4);
        android.widget.LinearLayout.addView(v1, v6);
        android.widget.LinearLayout.addView(v1, v5);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        v4 = v0;
        v0 = 17;
        android.widget.TextView.setGravity(v4, v0);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v20 = v2;
        v2 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v2);
        v2 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v3, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v3, v2);
        v3 = v0;
        v0 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v0);
        v0 = result;
        v3.leftMargin = v0; // int
        android.widget.TextView.setLayoutParams(v4, v3);
        v0 = 2;
        v2 = new java.lang.Object[v0];
        result = java.lang.Integer.valueOf(v36); // java.lang.Integer
        v16 = result;
        v21 = 0;
        v1[v2] = v0;
        v0 = 1;
        v0[v2] = v8;
        android.widget.TextView.setTag(v4, v2);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        android.graphics.drawable.GradientDrawable.setShape(v2, v0);
        v0 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v7, v0);
        v0 = result;
        v28 = "#2D3244";
        v29 = v3;
        result = android.graphics.Color.parseColor(v28); // int
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v0, v3);
        v0 = 0;
        android.graphics.drawable.GradientDrawable.setColor(v2, v0);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v3 = v0;
        v0 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v3, v0);
        v21 = "#FF334B";
        result = android.graphics.Color.parseColor(v21); // int
        v0 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v0);
        v0 = 0;
        v21 = v0;
        v0 = 1;
        if (v10 != v0) goto L_04bc;
        v0 = v7.selectedFreezeName; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v0);
        v0 = result;
        v21 = v0;
        goto L_04ec;
        v0 = 2;
        if (v10 != v0) goto L_04d6;
        v0 = v7.selectedGhostName; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v0);
        v0 = result;
        v21 = v0;
        goto L_04ec;
        v0 = 3;
        if (v10 != v0) goto L_04ec;
        v0 = v7.selectedTeleName; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v0);
        v0 = result;
        v21 = v0;
        if (v21 == null) goto L_0532;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v16 = v5;
        v5 = 16;
        if (v0 < v5) goto L_050a;
        android.widget.TextView.setBackground(v4, v3);
        goto L_0510;
        android.widget.TextView.setBackgroundDrawable(v4, v3);
        v0 = "�";
        android.widget.TextView.setText(v4, v0);
        v0 = -1;
        android.widget.TextView.setTextColor(v4, v0);
        v0 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v4, v0);
        goto L_055c;
        v16 = v5;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v0 < v5) goto L_054c;
        android.widget.TextView.setBackground(v4, v2);
        goto L_0552;
        android.widget.TextView.setBackgroundDrawable(v4, v2);
        v0 = "";
        android.widget.TextView.setText(v4, v0);
        v5 = v37;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v5, v4);
        android.widget.LinearLayout.addView(v11, v14);
        android.widget.LinearLayout.addView(v11, v1);
        android.widget.LinearLayout.addView(v11, v4);
        v0 = new com.hihidev.dev.MainActivity$14();
        v18 = v0;
        v17 = v23;
        v19 = v1;
        v1 = v31;
        v22 = v2;
        v2 = v32;
        v28 = v3;
        v23 = v24;
        v24 = v29;
        v3 = v36;
        v29 = v4;
        v4 = v37;
        v5 = v28;
        v30 = v6;
        v6 = v22;
        com.hihidev.dev.MainActivity$14.<init>(v0, v1, v2, v3, v4, v5, v6);
        android.widget.LinearLayout.setOnClickListener(v11, v0);
        return v11;
    }

    private android.widget.LinearLayout createModeSelectionCard(android.widget.ScrollView p0) {
        v29 = this;
        v30 = p0;
        v14 = v29;
        result = com.hihidev.dev.MainActivity.createDarkCard(v29); // android.widget.LinearLayout
        v15 = result;
        v0 = 1;
        android.widget.LinearLayout.setOrientation(v15, v0);
        v1 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v1);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v1);
        v3 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v1);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v1);
        v5 = result;
        android.widget.LinearLayout.setPadding(v15, v2, v3, v4, v5);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v4 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v4);
        v13 = v2;
        v2 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v2);
        v5 = result;
        v13.bottomMargin = v5; // int
        android.widget.LinearLayout.setLayoutParams(v15, v13);
        v5 = new android.widget.LinearLayout();
        v5 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v5, v14);
        v12 = v5;
        v5 = 0;
        android.widget.LinearLayout.setOrientation(v12, v5);
        v6 = 16;
        android.widget.LinearLayout.setGravity(v12, v6);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v7, v14);
        v11 = v7;
        android.widget.LinearLayout.setOrientation(v11, v0);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = 1.0f; // 0x3f800000
        v7 = /* new android.widget.LinearLayout$LayoutParams(v5, v4, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v5, v4, v8);
        android.widget.LinearLayout.setLayoutParams(v11, v7);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v4, v14);
        v10 = v4;
        v4 = "Chế ";
        android.widget.TextView.setText(v10, v4);
        v4 = "#71788E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.TextView.setTextColor(v10, v4);
        v4 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v10, v4);
        v4 = 0;
        android.widget.TextView.setTypeface(v10, v4, v0);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v7, v14);
        v9 = v7;
        v7 = "Tối ưu hóa trải ";
        android.widget.TextView.setText(v9, v7);
        android.widget.TextView.setTextColor(v9, v3);
        android.widget.TextView.setTextSize(v9, v1);
        android.widget.TextView.setTypeface(v9, v4, v0);
        v1 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v1);
        v1 = result;
        android.widget.TextView.setPadding(v9, v5, v1, v5, v5);
        android.widget.LinearLayout.addView(v11, v10);
        android.widget.LinearLayout.addView(v11, v9);
        v1 = new android.widget.FrameLayout();
        v1 = /* new android.widget.FrameLayout(v14); */ android.widget.FrameLayout.<init>(v1, v14);
        v7 = v1;
        v1 = new android.widget.LinearLayout$LayoutParams();
        v8 = 34.0f; // 0x42080000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v8);
        v0 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v8);
        v8 = result;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v0, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v0, v8);
        android.widget.FrameLayout.setLayoutParams(v7, v1);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v8 = v0;
        v0 = "#1D212B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v0);
        v0 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v0);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 < v6) goto L_01ac;
        android.widget.FrameLayout.setBackground(v7, v8);
        goto L_01b2;
        android.widget.FrameLayout.setBackgroundDrawable(v7, v8);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v0, v14);
        v1 = v0;
        v0 = "�";
        android.widget.TextView.setText(v1, v0);
        v0 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.widget.TextView.setTextColor(v1, v0);
        android.widget.TextView.setTextSize(v1, v2);
        v0 = 17;
        android.widget.TextView.setGravity(v1, v0);
        android.widget.FrameLayout.addView(v7, v1);
        android.widget.LinearLayout.addView(v12, v11);
        android.widget.LinearLayout.addView(v12, v7);
        android.widget.LinearLayout.addView(v15, v12);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v4, v14);
        android.widget.LinearLayout.setOrientation(v4, v5);
        v5 = 3.0f; // 0x40400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v5);
        v0 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v5);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v5);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v5);
        v5 = result;
        android.widget.LinearLayout.setPadding(v4, v0, v6, v2, v5);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v2 = 42.0f; // 0x42280000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v2);
        v2 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v3, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v3, v2);
        v6 = v0;
        v0 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v0);
        v0 = result;
        v6.topMargin = v0; // int
        android.widget.LinearLayout.setLayoutParams(v4, v6);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v5 = v0;
        v0 = "#181B26";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.graphics.drawable.GradientDrawable.setColor(v5, v0);
        v0 = 21.0f; // 0x41a80000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v0);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_02b8;
        android.widget.LinearLayout.setBackground(v4, v5);
        goto L_02be;
        android.widget.LinearLayout.setBackgroundDrawable(v4, v5);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v0, v14);
        v2 = v0;
        v0 = "Cơ b�";
        android.widget.TextView.setText(v2, v0);
        v0 = 17;
        android.widget.TextView.setGravity(v2, v0);
        v0 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v2, v0);
        v0 = 0;
        v3 = 1;
        android.widget.TextView.setTypeface(v2, v0, v3);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v23 = v1;
        v24 = v5;
        v1 = -1;
        v3 = 1.0f; // 0x3f800000
        v5 = 0;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v5, v1, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v5, v1, v3);
        android.widget.TextView.setLayoutParams(v2, v0);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v14); */ android.widget.TextView.<init>(v0, v14);
        v5 = v0;
        v0 = "Pro";
        android.widget.TextView.setText(v5, v0);
        v0 = 17;
        android.widget.TextView.setGravity(v5, v0);
        v0 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v5, v0);
        v0 = 0;
        v1 = 1;
        android.widget.TextView.setTypeface(v5, v0, v1);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v16 = v6;
        v1 = 1.0f; // 0x3f800000
        v3 = -1;
        v6 = 0;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v6, v3, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v6, v3, v1);
        android.widget.TextView.setLayoutParams(v5, v0);
        android.widget.LinearLayout.addView(v4, v2);
        android.widget.LinearLayout.addView(v4, v5);
        android.widget.LinearLayout.addView(v15, v4);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v0, v14);
        v6 = v0;
        v0 = 1;
        android.widget.LinearLayout.setOrientation(v6, v0);
        v1 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v1);
        v3 = result;
        v1 = 0;
        android.widget.LinearLayout.setPadding(v6, v1, v3, v1, v1);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v14); */ android.widget.LinearLayout.<init>(v3, v14);
        android.widget.LinearLayout.setOrientation(v3, v0);
        v0 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v0);
        v0 = result;
        android.widget.LinearLayout.setPadding(v3, v1, v0, v1, v1);
        v0 = 8;
        android.widget.LinearLayout.setVisibility(v3, v0);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v1 = v0;
        v0 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v0);
        v0 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v14, v0);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v0);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v17 = v1;
        v1 = 0;
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        v18 = new com.hihidev.dev.MainActivity$10();
        v19 = v0;
        v0 = v18;
        v20 = v17;
        v17 = v23;
        v1 = v29;
        v21 = v2;
        v2 = v6;
        v22 = v12;
        v12 = v3;
        v3 = v21;
        v23 = v4;
        v4 = v20;
        v25 = v5;
        v26 = v15;
        v15 = v6;
        v6 = v19;
        com.hihidev.dev.MainActivity$10.<init>(v0, v1, v2, v3, v4, v5, v6);
        v5 = v18;
        v0 = new com.hihidev.dev.MainActivity$11();
        v0 = /* new com.hihidev.dev.MainActivity$11(v14, v15, v12, v5); */ com.hihidev.dev.MainActivity$11.<init>(v0, v14, v15, v12, v5);
        v4 = v21;
        android.widget.TextView.setOnClickListener(v4, v0);
        v0 = new com.hihidev.dev.MainActivity$12();
        v0 = /* new com.hihidev.dev.MainActivity$12(v14, v15, v12, v5); */ com.hihidev.dev.MainActivity$12.<init>(v0, v14, v15, v12, v5);
        v3 = v25;
        android.widget.TextView.setOnClickListener(v3, v0);
        java.lang.Runnable.run(v5);
        v6 = new java.util.ArrayList();
        v6 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v6);
        v18 = 1;
        v1 = "Đóng b�";
        v2 = "Đóng băng kẻ địch • Bắ";
        v21 = "An toà";
        v25 = "�";
        v0 = v29;
        v27 = v3;
        v3 = v21;
        v21 = v4;
        v4 = v25;
        v25 = v5;
        v5 = v18;
        result = com.hihidev.dev.MainActivity.createModeItemRow(v0, v1, v2, v3, v4, v5, v6); // android.view.View
        v0 = result;
        android.widget.LinearLayout.addView(v15, v0);
        v0 = 2;
        v1 = "Ẩn th";
        v2 = "Ẩn thân khỏi tầm nhìn";
        v3 = "An toà";
        v4 = "��";
        v5 = v7;
        v7 = v29;
        v18 = v8;
        v8 = v1;
        v1 = v9;
        v9 = v2;
        v2 = v10;
        v10 = v3;
        v3 = v11;
        v11 = v4;
        v4 = v22;
        v22 = v1;
        v1 = v12;
        v12 = v0;
        v0 = v13;
        v13 = v6;
        result = com.hihidev.dev.MainActivity.createModeItemRow(v7, v8, v9, v10, v11, v12, v13); // android.view.View
        v7 = result;
        android.widget.LinearLayout.addView(v15, v7);
        v12 = 2;
        v8 = "Ẩn thân giữ";
        v9 = "Ẩn thân giữ bóng • B";
        v10 = "An toà";
        v11 = "��";
        v7 = v29;
        result = com.hihidev.dev.MainActivity.createModeItemRow(v7, v8, v9, v10, v11, v12, v13); // android.view.View
        v7 = result;
        android.widget.LinearLayout.addView(v15, v7);
        v12 = 3;
        v8 = "Dịch chuy";
        v9 = "Dịch chuyển tức thời đến vị";
        v10 = "Rủi ro c";
        v11 = "�";
        v7 = v29;
        result = com.hihidev.dev.MainActivity.createModeItemRow(v7, v8, v9, v10, v11, v12, v13); // android.view.View
        v7 = result;
        android.widget.LinearLayout.addView(v1, v7);
        v13 = v26;
        android.widget.LinearLayout.addView(v13, v15);
        android.widget.LinearLayout.addView(v13, v1);
        v12 = new com.hihidev.dev.MainActivity$13();
        v7 = v12;
        v8 = v29;
        v9 = v23;
        v10 = v15;
        v11 = v1;
        v26 = v0;
        v0 = v12;
        v12 = v25;
        v28 = v13;
        v13 = v17;
        com.hihidev.dev.MainActivity$13.<init>(v7, v8, v9, v10, v11, v12, v13);
        android.widget.FrameLayout.setOnClickListener(v5, v0);
        return v12;
    }

    private android.widget.LinearLayout createModernOpacityLayout(java.lang.String p0, int p1, java.lang.String p2) {
        v0 = 724;
        result = noxid.fox.sckit.VMPPBridge.i_LIL_L(v0, this, p0, p1, p2); // java.lang.Object
        v0 = result;
        v0 = (android.widget.LinearLayout) v0;
        return v0;
    }

    private android.widget.LinearLayout createModernSizeLayout(java.lang.String p0, int p1, java.lang.String p2) {
        v0 = 723;
        result = noxid.fox.sckit.VMPPBridge.i_LIL_L(v0, this, p0, p1, p2); // java.lang.Object
        v0 = result;
        v0 = (android.widget.LinearLayout) v0;
        return v0;
    }

    private android.widget.LinearLayout createPermissionCard() {
        v16 = this;
        v0 = v16;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        v4 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v6 = result;
        v3.topMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        v7 = 0;
        android.widget.LinearLayout.setOrientation(v6, v7);
        v8 = 16;
        android.widget.LinearLayout.setGravity(v6, v8);
        v9 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v9);
        v10 = result;
        android.widget.LinearLayout.setPadding(v6, v7, v7, v7, v10);
        v10 = new android.widget.LinearLayout();
        v10 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v10, v0);
        android.widget.LinearLayout.setOrientation(v10, v7);
        android.widget.LinearLayout.setGravity(v10, v8);
        v11 = new android.widget.LinearLayout$LayoutParams();
        v12 = 1.0f; // 0x3f800000
        v11 = /* new android.widget.LinearLayout$LayoutParams(v7, v5, v12); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v7, v5, v12);
        android.widget.LinearLayout.setLayoutParams(v10, v11);
        v5 = new android.view.View();
        v5 = /* new android.view.View(v0); */ android.view.View.<init>(v5, v0);
        v11 = new android.widget.LinearLayout$LayoutParams();
        v13 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v14 = result;
        v15 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v15);
        v7 = result;
        v11 = /* new android.widget.LinearLayout$LayoutParams(v14, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v14, v7);
        android.view.View.setLayoutParams(v5, v11);
        v7 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v11 = result;
        android.view.View.setBackgroundColor(v5, v11);
        v11 = new android.graphics.drawable.GradientDrawable();
        v11 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v11);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        android.graphics.drawable.GradientDrawable.setColor(v11, v7);
        v7 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        v7 = (float) v7;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v11, v7);
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v8) goto L_011a;
        android.view.View.setBackground(v5, v11);
        goto L_0120;
        android.view.View.setBackgroundDrawable(v5, v11);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v14 = " Quyền Truy Cập Hệ";
        android.widget.TextView.setText(v7, v14);
        v14 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v14 = result;
        android.widget.TextView.setTextColor(v7, v14);
        android.widget.TextView.setTextSize(v7, v9);
        v9 = 0;
        android.widget.TextView.setTypeface(v7, v9, v2);
        android.widget.LinearLayout.addView(v10, v5);
        android.widget.LinearLayout.addView(v10, v7);
        v14 = new android.widget.TextView();
        v14 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v14, v0);
        v15 = "Bắt Bu";
        android.widget.TextView.setText(v14, v15);
        v15 = "#F59E0B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v8 = result;
        android.widget.TextView.setTextColor(v14, v8);
        v8 = 9.0f; // 0x41100000
        android.widget.TextView.setTextSize(v14, v8);
        android.widget.TextView.setTypeface(v14, v9, v2);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v13);
        v13 = result;
        android.widget.TextView.setPadding(v14, v8, v9, v2, v13);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "#1A";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = "#";
        v13 = "";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v15, v9, v13);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v4 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v4 = result;
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v12 = "#33";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v12);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v15, v9, v13);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v4, v8);
        v4 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        v4 = (float) v4;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v8 = 16;
        if (v4 < v8) goto L_027e;
        android.widget.TextView.setBackground(v14, v2);
        goto L_0284;
        android.widget.TextView.setBackgroundDrawable(v14, v2);
        android.widget.LinearLayout.addView(v6, v10);
        android.widget.LinearLayout.addView(v6, v14);
        result = com.hihidev.dev.MainActivity.createDarkCard(v16); // android.widget.LinearLayout
        v4 = result;
        v8 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v9 = result;
        v12 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v13 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v12 = result;
        android.widget.LinearLayout.setPadding(v4, v9, v13, v8, v12);
        v8 = "Hiển thị nú";
        v9 = "Cho phép hiển thị menu trên m�";
        v12 = "ic_monitor";
        v13 = 0;
        // direct: com.hihidev.dev.MainActivity.createAppPermissionRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createAppPermissionRow(v0, v8, v9, v12, v13);
        v8 = result;
        android.widget.LinearLayout.addView(v4, v8);
        v8 = "Kết nối";
        v9 = "Tạo luồng mạng riêng tư v�";
        v12 = "ic_local";
        v13 = 1;
        // direct: com.hihidev.dev.MainActivity.createAppPermissionRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createAppPermissionRow(v0, v8, v9, v12, v13);
        v8 = result;
        android.widget.LinearLayout.addView(v4, v8);
        v8 = 2;
        v9 = "Nhận thông ";
        v12 = "Theo dõi tình trạng hoạt đ�";
        v13 = "ic_notification";
        // direct: com.hihidev.dev.MainActivity.createAppPermissionRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createAppPermissionRow(v0, v9, v12, v13, v8);
        v8 = result;
        android.widget.LinearLayout.addView(v4, v8);
        android.widget.LinearLayout.addView(v1, v6);
        android.widget.LinearLayout.addView(v1, v4);
        return v1;
    }

    private android.widget.LinearLayout createPingMonitorCard() {
        v16 = this;
        v0 = v16;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v4 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v4);
        v5 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        v2.topMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v1, v2);
        v6 = 1;
        android.widget.LinearLayout.setOrientation(v1, v6);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v7, v0);
        v8 = 0;
        android.widget.LinearLayout.setOrientation(v7, v8);
        v9 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v9);
        v10 = result;
        android.widget.LinearLayout.setPadding(v7, v8, v8, v8, v10);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        v11 = "▐ Độ Trễ Mạ";
        android.widget.TextView.setText(v10, v11);
        v11 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v12 = result;
        android.widget.TextView.setTextColor(v10, v12);
        android.widget.TextView.setTextSize(v10, v9);
        v9 = 0;
        android.widget.TextView.setTypeface(v10, v9, v6);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v13 = 1.0f; // 0x3f800000
        v12 = /* new android.widget.LinearLayout$LayoutParams(v8, v4, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v8, v4, v13);
        android.widget.TextView.setLayoutParams(v10, v12);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v12, v0);
        v0.tvPingHeaderRight = v12; // android.widget.TextView
        v14 = "...";
        android.widget.TextView.setText(v12, v14);
        v12 = v0.tvPingHeaderRight; // android.widget.TextView
        v14 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v15 = result;
        android.widget.TextView.setTextColor(v12, v15);
        v12 = v0.tvPingHeaderRight; // android.widget.TextView
        v15 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v12, v15);
        v12 = v0.tvPingHeaderRight; // android.widget.TextView
        android.widget.TextView.setTypeface(v12, v9, v6);
        v12 = v0.tvPingHeaderRight; // android.widget.TextView
        com.hihidev.dev.MainActivity.startBlink(v0, v12);
        android.widget.LinearLayout.addView(v7, v10);
        v12 = v0.tvPingHeaderRight; // android.widget.TextView
        android.widget.LinearLayout.addView(v7, v12);
        android.widget.LinearLayout.addView(v1, v7);
        result = com.hihidev.dev.MainActivity.createDarkCard(v16); // android.widget.LinearLayout
        v12 = result;
        v15 = new android.widget.LinearLayout();
        v15 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v15, v0);
        android.widget.LinearLayout.setOrientation(v15, v8);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v6 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v3, v4);
        android.widget.LinearLayout.setLayoutParams(v15, v6);
        v6 = 4.0f; // 0x40800000
        android.widget.LinearLayout.setWeightSum(v15, v6);
        v6 = 17;
        android.widget.LinearLayout.setGravity(v15, v6);
        v6 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v6 = result;
        v9 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v9);
        v9 = result;
        android.widget.LinearLayout.setPadding(v15, v8, v6, v8, v9);
        v6 = "MIN";
        // direct: com.hihidev.dev.MainActivity.addPingStatCol -> android.widget.TextView
        result = com.hihidev.dev.MainActivity.addPingStatCol(v0, v15, v6, v14);
        v6 = result;
        v0.tvPingMin = v6; // android.widget.TextView
        v6 = "AVG";
        v9 = "#F59E0B";
        // direct: com.hihidev.dev.MainActivity.addPingStatCol -> android.widget.TextView
        result = com.hihidev.dev.MainActivity.addPingStatCol(v0, v15, v6, v9);
        v6 = result;
        v0.tvPingAvg = v6; // android.widget.TextView
        v6 = "MAX";
        v14 = "#FF3D71";
        // direct: com.hihidev.dev.MainActivity.addPingStatCol -> android.widget.TextView
        result = com.hihidev.dev.MainActivity.addPingStatCol(v0, v15, v6, v14);
        v6 = result;
        v0.tvPingMax = v6; // android.widget.TextView
        v6 = "JITTER";
        v14 = "#00E5FF";
        // direct: com.hihidev.dev.MainActivity.addPingStatCol -> android.widget.TextView
        result = com.hihidev.dev.MainActivity.addPingStatCol(v0, v15, v6, v14);
        v6 = result;
        v0.tvPingJitter = v6; // android.widget.TextView
        android.widget.LinearLayout.addView(v12, v15);
        v6 = new com.hihidev.dev.MainActivity$PingLineChartView();
        v6 = /* new com.hihidev.dev.MainActivity$PingLineChartView(v0, v0); */ com.hihidev.dev.MainActivity$PingLineChartView.<init>(v6, v0, v0);
        v0.pingChartView = v6; // com.hihidev.dev.MainActivity$PingLineChartView
        v14 = new android.widget.LinearLayout$LayoutParams();
        v4 = 80.0f; // 0x42a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        v14 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v14, v3, v4);
        com.hihidev.dev.MainActivity$PingLineChartView.setLayoutParams(v6, v14);
        v3 = v0.pingChartView; // com.hihidev.dev.MainActivity$PingLineChartView
        android.widget.LinearLayout.addView(v12, v3);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        android.widget.LinearLayout.setOrientation(v3, v8);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v4 = result;
        android.widget.LinearLayout.setPadding(v3, v8, v4, v8, v8);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v5 = "— Biểu đồ theo thời ";
        android.widget.TextView.setText(v4, v5);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v5 = result;
        android.widget.TextView.setTextColor(v4, v5);
        v5 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v4, v5);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v11 = -2;
        v6 = /* new android.widget.LinearLayout$LayoutParams(v8, v11, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v8, v11, v13);
        android.widget.TextView.setLayoutParams(v4, v6);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v6, v0);
        v0.tvPingStatusWord = v6; // android.widget.TextView
        v8 = "• Đang t�";
        android.widget.TextView.setText(v6, v8);
        v6 = v0.tvPingStatusWord; // android.widget.TextView
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v8 = result;
        android.widget.TextView.setTextColor(v6, v8);
        v6 = v0.tvPingStatusWord; // android.widget.TextView
        android.widget.TextView.setTextSize(v6, v5);
        v5 = v0.tvPingStatusWord; // android.widget.TextView
        v6 = 0;
        v8 = 1;
        android.widget.TextView.setTypeface(v5, v6, v8);
        android.widget.LinearLayout.addView(v3, v4);
        v5 = v0.tvPingStatusWord; // android.widget.TextView
        android.widget.LinearLayout.addView(v3, v5);
        android.widget.LinearLayout.addView(v12, v3);
        android.widget.LinearLayout.addView(v1, v12);
        v5 = com.hihidev.dev.MainActivity.isInitialPingLoaded; // static boolean
        if (v5 == null) goto L_02d6;
        v5 = com.hihidev.dev.MainActivity.lastPing; // static int
        com.hihidev.dev.MainActivity.updatePingStats(v0, v5);
        return v1;
    }

    private android.widget.SeekBar createRedSeekBar(int p0, int p1, android.widget.SeekBar$OnSeekBarChangeListener p2) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = new android.widget.SeekBar();
        v0 = /* new android.widget.SeekBar(v9); */ android.widget.SeekBar.<init>(v0, v9);
        android.widget.SeekBar.setMax(v0, v10);
        android.widget.SeekBar.setProgress(v0, v11);
        v1 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v1);
        v2 = result;
        v3 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v1);
        v1 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v3);
        v3 = result;
        android.widget.SeekBar.setPadding(v0, v2, v4, v1, v3);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        v2 = "#262A38";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v2);
        v2 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v2);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v3);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v4 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v5 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v5);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v2);
        v2 = result;
        v2 = (float) v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v2);
        v2 = new android.graphics.drawable.ClipDrawable();
        v5 = 8388611;
        v6 = 1;
        v2 = /* new android.graphics.drawable.ClipDrawable(v3, v5, v6); */ android.graphics.drawable.ClipDrawable.<init>(v2, v3, v5, v6);
        v5 = new android.graphics.drawable.LayerDrawable();
        v7 = 2;
        v7 = new android.graphics.drawable.Drawable[v7];
        v8 = 0;
        v0[v7] = v1;
        v0[v7] = v2;
        v5 = /* new android.graphics.drawable.LayerDrawable(v7); */ android.graphics.drawable.LayerDrawable.<init>(v5, v7);
        v7 = 2.3877229001077715e-38f; // 0x01020000
        android.graphics.drawable.LayerDrawable.setId(v5, v8, v7);
        v7 = 16908301;
        android.graphics.drawable.LayerDrawable.setId(v5, v6, v7);
        android.widget.SeekBar.setProgressDrawable(v0, v5);
        v7 = new android.graphics.drawable.GradientDrawable();
        v7 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v7);
        android.graphics.drawable.GradientDrawable.setShape(v7, v6);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v7, v4);
        v4 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v4);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setSize(v7, v6, v4);
        android.widget.SeekBar.setThumb(v0, v7);
        if (v12 == null) goto L_0144;
        android.widget.SeekBar.setOnSeekBarChangeListener(v0, v12);
        return v0;
    }

    private android.widget.LinearLayout createRunFfMaxButton() {
        v10 = this;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v10); */ android.widget.LinearLayout.<init>(v0, v10);
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 17;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = 54.0f; // 0x42580000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v4);
        v4 = result;
        v5 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v5, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v5, v4);
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v4);
        v4 = result;
        v3.bottomMargin = v4; // int
        android.widget.LinearLayout.setLayoutParams(v0, v3);
        v4 = new android.graphics.drawable.GradientDrawable();
        v6 = android.graphics.drawable.GradientDrawable$Orientation.LEFT_RIGHT; // static android.graphics.drawable.GradientDrawable$Orientation
        v7 = 2;
        v7 = new int[v7];
        v8 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        v0[v7] = v8;
        v8 = "#DF1D38";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        v9 = 1;
        v0[v7] = v8;
        v4 = /* new android.graphics.drawable.GradientDrawable(v6, v7); */ android.graphics.drawable.GradientDrawable.<init>(v4, v6, v7);
        v6 = 27.0f; // 0x41d80000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v6);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v7 = 16;
        if (v6 < v7) goto L_00b2;
        android.widget.LinearLayout.setBackground(v0, v4);
        goto L_00b8;
        android.widget.LinearLayout.setBackgroundDrawable(v0, v4);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v10); */ android.widget.TextView.<init>(v6, v10);
        v10.tvRunFfMaxText = v6; // android.widget.TextView
        v7 = v10.engineOn; // boolean
        if (v7 == null) goto L_00d8;
        v7 = "■  Dừng";
        goto L_00de;
        v7 = "▶  Chạy F";
        android.widget.TextView.setText(v6, v7);
        v6 = v10.tvRunFfMaxText; // android.widget.TextView
        android.widget.TextView.setTextColor(v6, v5);
        v5 = v10.tvRunFfMaxText; // android.widget.TextView
        v6 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v5, v6);
        v5 = v10.tvRunFfMaxText; // android.widget.TextView
        v6 = 0;
        android.widget.TextView.setTypeface(v5, v6, v9);
        v5 = v10.tvRunFfMaxText; // android.widget.TextView
        v6 = 1031127695;
        android.widget.TextView.setLetterSpacing(v5, v6);
        v5 = v10.tvRunFfMaxText; // android.widget.TextView
        android.widget.TextView.setIncludeFontPadding(v5, v1);
        v1 = v10.tvRunFfMaxText; // android.widget.TextView
        android.widget.TextView.setGravity(v1, v2);
        v1 = v10.tvRunFfMaxText; // android.widget.TextView
        android.widget.LinearLayout.addView(v0, v1);
        v1 = new com.hihidev.dev.MainActivity$9();
        v1 = /* new com.hihidev.dev.MainActivity$9(v10); */ com.hihidev.dev.MainActivity$9.<init>(v1, v10);
        android.widget.LinearLayout.setOnClickListener(v0, v1);
        return v0;
    }

    private android.view.View createSoundChipsGrid(java.lang.String p0, int p1, java.lang.String[] p2, java.lang.Runnable p3) {
        v19 = this;
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v23 = p3;
        v6 = v19;
        v7 = v22;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v0, v6);
        v8 = v0;
        v9 = 1;
        android.widget.LinearLayout.setOrientation(v8, v9);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v10 = v0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v11 = v0;
        v4 = new com.hihidev.dev.MainActivity$41();
        v12 = v20;
        v4 = /* new com.hihidev.dev.MainActivity$41(v6, v12, v10, v11); */ com.hihidev.dev.MainActivity$41.<init>(v4, v6, v12, v10, v11);
        v13 = v7.length;
        v0 = 0;
        if (v0 >= v13) goto L_01b2;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v6); */ android.widget.LinearLayout.<init>(v1, v6);
        v14 = v1;
        v15 = 0;
        android.widget.LinearLayout.setOrientation(v14, v15);
        v1 = 3.0f; // 0x40400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v2 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v1);
        v1 = result;
        android.widget.LinearLayout.setPadding(v14, v15, v2, v15, v1);
        v1 = v0 % 5;
        if (v1 != null) goto L_009a;
        v1 = 2;
        goto L_009c;
        v1 = 3;
        v5 = v1;
        v1 = 0;
        v2 = v0;
        if (v1 >= v5) goto L_018e;
        if (v2 >= v13) goto L_018e;
        v3 = v2;
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v6); */ android.widget.FrameLayout.<init>(v0, v6);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v15 = 38.0f; // 0x42180000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v15);
        v15 = result;
        v16 = v5;
        v5 = 1.0f; // 0x3f800000
        v12 = 0;
        v9 = /* new android.widget.LinearLayout$LayoutParams(v12, v15, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v12, v15, v5);
        if (v1 <= 0) goto L_00ea;
        v5 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v6, v5);
        v5 = result;
        v9.leftMargin = v5; // int
        android.widget.FrameLayout.setLayoutParams(v0, v9);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v6); */ android.widget.TextView.<init>(v5, v6);
        v15 = v5;
        v5 = v0[v7];
        android.widget.TextView.setText(v15, v5);
        v5 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v15, v5);
        v5 = 0;
        v12 = 1;
        android.widget.TextView.setTypeface(v15, v5, v12);
        v5 = 17;
        android.widget.TextView.setGravity(v15, v5);
        v5 = new android.widget.FrameLayout$LayoutParams();
        v12 = -1;
        v5 = /* new android.widget.FrameLayout$LayoutParams(v12, v12); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v12, v12);
        android.widget.FrameLayout.addView(v0, v15, v5);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v10, v0);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v11, v15);
        v12 = new com.hihidev.dev.MainActivity$42();
        v5 = v0;
        v0 = v12;
        v17 = v1;
        v1 = v19;
        v18 = v2;
        v2 = v20;
        v6 = v5;
        v5 = v23;
        com.hihidev.dev.MainActivity$42.<init>(v0, v1, v2, v3, v4, v5);
        android.widget.FrameLayout.setOnClickListener(v6, v12);
        android.widget.LinearLayout.addView(v14, v6);
        v1 = v17 + 1;
        v2 = v18 + 1;
        v9 = 1;
        v15 = 0;
        v6 = v19;
        v12 = v20;
        v5 = v16;
        goto L_00a2;
        v17 = v1;
        v18 = v2;
        v16 = v5;
        android.widget.LinearLayout.addView(v8, v14);
        v9 = 1;
        v6 = v19;
        v12 = v20;
        v0 = v18;
        goto L_005a;
        java.lang.Runnable.run(v4);
        return v8;
    }

    private android.widget.LinearLayout createStartStopCard() {
        v12 = this;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v12); */ android.widget.LinearLayout.<init>(v0, v12);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = -1;
        v3 = -2;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v2, v3);
        android.widget.LinearLayout.setLayoutParams(v0, v1);
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v3 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v3);
        v3 = result;
        v4 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v4);
        v5 = result;
        android.widget.LinearLayout.setPadding(v0, v1, v3, v1, v5);
        v3 = new android.widget.Button();
        v3 = /* new android.widget.Button(v12); */ android.widget.Button.<init>(v3, v12);
        v5 = "⚡ Khởi ";
        android.widget.Button.setText(v3, v5);
        android.widget.Button.setTextColor(v3, v2);
        v2 = 14.0f; // 0x41600000
        android.widget.Button.setTextSize(v3, v2);
        v5 = v12.defaultFont; // android.graphics.Typeface
        v6 = 0;
        v7 = 1;
        if (v5 == null) goto L_0084;
        android.widget.Button.setTypeface(v3, v5, v7);
        goto L_008a;
        android.widget.Button.setTypeface(v3, v6, v7);
        v5 = new android.graphics.drawable.GradientDrawable();
        v8 = android.graphics.drawable.GradientDrawable$Orientation.LEFT_RIGHT; // static android.graphics.drawable.GradientDrawable$Orientation
        v9 = 3;
        v9 = new int[v9];
        v10 = "#00F2FE";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v10);
        v10 = result;
        v0[v9] = v10;
        v10 = "#3B82F6";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v10);
        v10 = result;
        v0[v9] = v10;
        v10 = 2;
        v11 = "#8B5CF6";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        v0[v9] = v11;
        v5 = /* new android.graphics.drawable.GradientDrawable(v8, v9); */ android.graphics.drawable.GradientDrawable.<init>(v5, v8, v9);
        v8 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v8);
        v9 = result;
        v9 = (float) v9;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v9);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        v10 = 16;
        if (v9 < v10) goto L_0100;
        android.widget.Button.setBackground(v3, v5);
        goto L_0106;
        android.widget.Button.setBackgroundDrawable(v3, v5);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        v11 = 21;
        if (v9 < v11) goto L_0122;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v4);
        v9 = result;
        v9 = (float) v9;
        android.widget.Button.setElevation(v3, v9);
        v9 = new android.widget.Button();
        v9 = /* new android.widget.Button(v12); */ android.widget.Button.<init>(v9, v12);
        v11 = "■ T";
        android.widget.Button.setText(v9, v11);
        v11 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.widget.Button.setTextColor(v9, v11);
        android.widget.Button.setTextSize(v9, v2);
        v2 = v12.defaultFont; // android.graphics.Typeface
        if (v2 == null) goto L_0164;
        android.widget.Button.setTypeface(v9, v2, v7);
        goto L_016a;
        android.widget.Button.setTypeface(v9, v6, v7);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v6 = "#151D2F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v6);
        v6 = 1067030938;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v6);
        v7 = result;
        v11 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v7, v11);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v8);
        v7 = result;
        v7 = (float) v7;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v7);
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v10) goto L_01cc;
        android.widget.Button.setBackground(v9, v2);
        goto L_01d2;
        android.widget.Button.setBackgroundDrawable(v9, v2);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = 54.0f; // 0x42580000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v8);
        v10 = result;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v1, v10, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v1, v10, v6);
        v6 = v7;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v4);
        v7 = result;
        v6.rightMargin = v7; // int
        android.widget.Button.setLayoutParams(v3, v6);
        v7 = new android.widget.LinearLayout$LayoutParams();
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v8);
        v8 = result;
        v10 = 1061997773;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v1, v8, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v1, v8, v10);
        v1 = v7;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v12, v4);
        v4 = result;
        v1.leftMargin = v4; // int
        android.widget.Button.setLayoutParams(v9, v1);
        v4 = new com.hihidev.dev.MainActivity$48();
        v4 = /* new com.hihidev.dev.MainActivity$48(v12); */ com.hihidev.dev.MainActivity$48.<init>(v4, v12);
        android.widget.Button.setOnClickListener(v3, v4);
        v4 = new com.hihidev.dev.MainActivity$49();
        v4 = /* new com.hihidev.dev.MainActivity$49(v12); */ com.hihidev.dev.MainActivity$49.<init>(v4, v12);
        android.widget.Button.setOnClickListener(v9, v4);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v9);
        return v0;
    }

    private android.widget.LinearLayout createStatColumn(java.lang.String p0, android.view.View p1, android.widget.TextView p2) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v9); */ android.widget.LinearLayout.<init>(v0, v9);
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 17;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = new android.widget.FrameLayout();
        v3 = /* new android.widget.FrameLayout(v9); */ android.widget.FrameLayout.<init>(v3, v9);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = 44.0f; // 0x42300000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v5);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v5);
        v7 = result;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v6, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v6, v7);
        v6 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v6);
        v6 = result;
        v4.bottomMargin = v6; // int
        android.widget.FrameLayout.setLayoutParams(v3, v4);
        v6 = new android.graphics.drawable.GradientDrawable();
        v6 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v6);
        v7 = "#141C26";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        android.graphics.drawable.GradientDrawable.setColor(v6, v7);
        v7 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v7);
        v7 = result;
        v7 = (float) v7;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v6, v7);
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        v8 = 16;
        if (v7 < v8) goto L_00b2;
        android.widget.FrameLayout.setBackground(v3, v6);
        goto L_00b8;
        android.widget.FrameLayout.setBackgroundDrawable(v3, v6);
        v7 = new android.widget.FrameLayout$LayoutParams();
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v5);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v5);
        v5 = result;
        v7 = /* new android.widget.FrameLayout$LayoutParams(v8, v5); */ android.widget.FrameLayout$LayoutParams.<init>(v7, v8, v5);
        v5 = v7;
        v5.gravity = v2; // int
        android.widget.FrameLayout.addView(v3, v11, v5);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v2, v9);
        android.widget.TextView.setText(v2, v10);
        v7 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        android.widget.TextView.setTextColor(v2, v7);
        v7 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v2, v7);
        v7 = 0;
        android.widget.TextView.setTypeface(v2, v7, v1);
        v8 = 1034147594;
        android.widget.TextView.setLetterSpacing(v2, v8);
        v8 = -1;
        android.widget.TextView.setTextColor(v12, v8);
        v8 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v12, v8);
        android.widget.TextView.setTypeface(v12, v7, v1);
        v1 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v1);
        v1 = result;
        v7 = 0;
        android.widget.TextView.setPadding(v12, v7, v1, v7, v7);
        android.widget.LinearLayout.addView(v0, v3);
        android.widget.LinearLayout.addView(v0, v2);
        android.widget.LinearLayout.addView(v0, v12);
        return v0;
    }

    private android.widget.LinearLayout createStyleTabContent(java.lang.Runnable p0) {
        v56 = this;
        v57 = p0;
        v0 = v56;
        v1 = v57;
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v6 = 0;
        android.widget.LinearLayout.setPadding(v2, v6, v5, v6, v6);
        result = com.hihidev.dev.MainActivity.createDarkCard(v56); // android.widget.LinearLayout
        v5 = result;
        android.widget.LinearLayout.setOrientation(v5, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v7 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v10 = result;
        android.widget.LinearLayout.setPadding(v5, v7, v8, v9, v10);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = -1;
        v9 = -2;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v8, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v8, v9);
        v10 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v10);
        v11 = result;
        v7.bottomMargin = v11; // int
        android.widget.LinearLayout.setLayoutParams(v5, v7);
        v11 = new android.widget.LinearLayout();
        v11 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v11, v0);
        android.widget.LinearLayout.setOrientation(v11, v6);
        v12 = 16;
        android.widget.LinearLayout.setGravity(v11, v12);
        v13 = new android.widget.TextView();
        v13 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v13, v0);
        v14 = "������ Kích thư";
        android.widget.TextView.setText(v13, v14);
        android.widget.TextView.setTextColor(v13, v8);
        android.widget.TextView.setTextSize(v13, v4);
        v14 = 0;
        android.widget.TextView.setTypeface(v13, v14, v3);
        v15 = new android.widget.LinearLayout$LayoutParams();
        v12 = 1.0f; // 0x3f800000
        v15 = /* new android.widget.LinearLayout$LayoutParams(v6, v9, v12); */ android.widget.LinearLayout$LayoutParams.<init>(v15, v6, v9, v12);
        android.widget.TextView.setLayoutParams(v13, v15);
        v15 = new android.widget.TextView();
        v15 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v15, v0);
        v12 = v0.prefs; // android.content.SharedPreferences
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v10 = "btn_";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v10);
        v8 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        v8 = "_size";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v8 = 75;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v12, v6, v8);
        v6 = result;
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v6);
        v12 = "%";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        android.widget.TextView.setText(v15, v8);
        v8 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v9 = result;
        android.widget.TextView.setTextColor(v15, v9);
        v9 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v15, v9);
        android.widget.TextView.setTypeface(v15, v14, v3);
        android.widget.LinearLayout.addView(v11, v13);
        android.widget.LinearLayout.addView(v11, v15);
        android.widget.LinearLayout.addView(v5, v11);
        v9 = new com.hihidev.dev.MainActivity$25();
        v9 = /* new com.hihidev.dev.MainActivity$25(v0, v15, v1); */ com.hihidev.dev.MainActivity$25.<init>(v9, v0, v15, v1);
        v14 = 100;
        // direct: com.hihidev.dev.MainActivity.createRedSeekBar -> android.widget.SeekBar
        result = com.hihidev.dev.MainActivity.createRedSeekBar(v0, v14, v6, v9);
        v9 = result;
        android.widget.LinearLayout.addView(v5, v9);
        android.widget.LinearLayout.addView(v2, v5);
        result = com.hihidev.dev.MainActivity.createDarkCard(v56); // android.widget.LinearLayout
        v14 = result;
        android.widget.LinearLayout.setOrientation(v14, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v3 = result;
        v19 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v20 = v6;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v6 = result;
        v21 = v7;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v7 = result;
        android.widget.LinearLayout.setPadding(v14, v3, v5, v6, v7);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v5 = -2;
        v6 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v6, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v6, v5);
        v5 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        v3.bottomMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v14, v3);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v6 = "������ Hình";
        android.widget.TextView.setText(v5, v6);
        v6 = -1;
        android.widget.TextView.setTextColor(v5, v6);
        android.widget.TextView.setTextSize(v5, v4);
        v6 = 0;
        v7 = 1;
        android.widget.TextView.setTypeface(v5, v6, v7);
        android.widget.LinearLayout.addView(v14, v5);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        v7 = 0;
        android.widget.LinearLayout.setOrientation(v6, v7);
        v22 = v3;
        v4 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v3 = result;
        v23 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        android.widget.LinearLayout.setPadding(v6, v7, v3, v7, v5);
        v3 = "Vuôn";
        v4 = "Bo gó";
        v5 = "Trò";
        v7 = "Sao";
        // filled-new-array java.lang.String[](v3, v4, v5, v7)
        v3 = result;
        v4 = "�";
        v5 = "�";
        v7 = "�";
        v24 = v9;
        v9 = "�";
        // filled-new-array java.lang.String[](v4, v5, v7, v9)
        v4 = result;
        v5 = 4;
        v7 = new android.widget.FrameLayout[v5];
        v9 = v0.prefs; // android.content.SharedPreferences
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v10);
        v26 = v11;
        v11 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v11);
        v11 = "_shape";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v11 = 1;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v9, v5, v11);
        v5 = result;
        v9 = new com.hihidev.dev.MainActivity$26();
        v9 = /* new com.hihidev.dev.MainActivity$26(v0, v7); */ com.hihidev.dev.MainActivity$26.<init>(v9, v0, v7);
        v11 = 0;
        v27 = v5;
        v5 = 4;
        if (v11 >= v5) goto L_046a;
        v25 = v11;
        v5 = new android.widget.FrameLayout();
        v5 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v5, v0);
        v31 = v13;
        v13 = new android.widget.LinearLayout$LayoutParams();
        v32 = v15;
        v15 = 65.0f; // 0x42820000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v15);
        v15 = result;
        v33 = v2;
        v34 = v12;
        v2 = 1.0f; // 0x3f800000
        v12 = 0;
        v13 = /* new android.widget.LinearLayout$LayoutParams(v12, v15, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v13, v12, v15, v2);
        v2 = v13;
        if (v11 <= 0) goto L_0372;
        v12 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v12);
        v12 = result;
        v2.leftMargin = v12; // int
        android.widget.FrameLayout.setLayoutParams(v5, v2);
        v12 = new android.widget.LinearLayout();
        v12 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v12, v0);
        v13 = 1;
        android.widget.LinearLayout.setOrientation(v12, v13);
        v13 = 17;
        android.widget.LinearLayout.setGravity(v12, v13);
        v13 = new android.widget.TextView();
        v13 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v13, v0);
        v15 = v0[v4];
        android.widget.TextView.setText(v13, v15);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v15 = result;
        android.widget.TextView.setTextColor(v13, v15);
        v15 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v13, v15);
        v15 = new android.widget.TextView();
        v15 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v15, v0);
        v29 = v2;
        v2 = v0[v3];
        android.widget.TextView.setText(v15, v2);
        v2 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.widget.TextView.setTextColor(v15, v2);
        v2 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v15, v2);
        v2 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v2 = result;
        v35 = v3;
        v3 = 0;
        android.widget.TextView.setPadding(v15, v3, v2, v3, v3);
        android.widget.LinearLayout.addView(v12, v13);
        android.widget.LinearLayout.addView(v12, v15);
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = -1;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v3, v3);
        android.widget.FrameLayout.addView(v5, v12, v2);
        v0[v7] = v5;
        v2 = new com.hihidev.dev.MainActivity$27();
        v3 = v25;
        v2 = /* new com.hihidev.dev.MainActivity$27(v0, v3, v9, v1); */ com.hihidev.dev.MainActivity$27.<init>(v2, v0, v3, v9, v1);
        android.widget.FrameLayout.setOnClickListener(v5, v2);
        android.widget.LinearLayout.addView(v6, v5);
        v11 = v11 + 1;
        v5 = v27;
        v13 = v31;
        v15 = v32;
        v2 = v33;
        v12 = v34;
        v3 = v35;
        goto L_0318;
        v33 = v2;
        v35 = v3;
        v34 = v12;
        v31 = v13;
        v32 = v15;
        java.lang.Runnable.run(v9);
        android.widget.LinearLayout.addView(v14, v6);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 0;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v5 = 16;
        android.widget.LinearLayout.setGravity(v2, v5);
        v5 = 4.0f; // 0x40800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        android.widget.LinearLayout.setPadding(v2, v3, v5, v3, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v5 = "Độ bo ";
        android.widget.TextView.setText(v3, v5);
        v5 = -1;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v3, v5);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v11 = 1.0f; // 0x3f800000
        v12 = -2;
        v13 = 0;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v13, v12, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v13, v12, v11);
        android.widget.TextView.setLayoutParams(v3, v5);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v11 = v0.prefs; // android.content.SharedPreferences
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v10);
        v13 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        v13 = "_corner";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        v13 = 24;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v11, v12, v13);
        v11 = result;
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v11);
        v13 = v34;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        android.widget.TextView.setText(v5, v12);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v12 = result;
        android.widget.TextView.setTextColor(v5, v12);
        v12 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v5, v12);
        v12 = 0;
        v15 = 1;
        android.widget.TextView.setTypeface(v5, v12, v15);
        android.widget.LinearLayout.addView(v2, v3);
        android.widget.LinearLayout.addView(v2, v5);
        android.widget.LinearLayout.addView(v14, v2);
        v12 = 50;
        v15 = new com.hihidev.dev.MainActivity$28();
        v15 = /* new com.hihidev.dev.MainActivity$28(v0, v5, v1); */ com.hihidev.dev.MainActivity$28.<init>(v15, v0, v5, v1);
        // direct: com.hihidev.dev.MainActivity.createRedSeekBar -> android.widget.SeekBar
        result = com.hihidev.dev.MainActivity.createRedSeekBar(v0, v12, v11, v15);
        v12 = result;
        android.widget.LinearLayout.addView(v14, v12);
        v15 = v33;
        android.widget.LinearLayout.addView(v15, v14);
        v25 = v2;
        result = com.hihidev.dev.MainActivity.createDarkCard(v56); // android.widget.LinearLayout
        v2 = result;
        v28 = v3;
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v30 = v4;
        v3 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v4 = result;
        v33 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v5 = result;
        v34 = v6;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v6 = result;
        v36 = v7;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v7 = result;
        android.widget.LinearLayout.setPadding(v2, v4, v5, v6, v7);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -2;
        v5 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v5, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v5, v4);
        v4 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v3.bottomMargin = v5; // int
        android.widget.LinearLayout.setLayoutParams(v2, v3);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v4, v0);
        v5 = 0;
        android.widget.LinearLayout.setOrientation(v4, v5);
        v5 = 16;
        android.widget.LinearLayout.setGravity(v4, v5);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v6 = "������ ";
        android.widget.TextView.setText(v5, v6);
        v6 = -1;
        android.widget.TextView.setTextColor(v5, v6);
        v6 = 14.0f; // 0x41600000
        android.widget.TextView.setTextSize(v5, v6);
        v6 = 0;
        v7 = 1;
        android.widget.TextView.setTypeface(v5, v6, v7);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v37 = v3;
        v38 = v9;
        v3 = -2;
        v7 = 1.0f; // 0x3f800000
        v9 = 0;
        v6 = /* new android.widget.LinearLayout$LayoutParams(v9, v3, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v9, v3, v7);
        android.widget.TextView.setLayoutParams(v5, v6);
        v3 = v0.prefs; // android.content.SharedPreferences
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v10);
        v7 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = "_border_on";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v7 = 1;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v3, v6, v7);
        v3 = result;
        v6 = new com.hihidev.dev.MainActivity$29();
        v6 = /* new com.hihidev.dev.MainActivity$29(v0, v1); */ com.hihidev.dev.MainActivity$29.<init>(v6, v0, v1);
        // direct: com.hihidev.dev.MainActivity.createCustomSwitch -> android.view.View
        result = com.hihidev.dev.MainActivity.createCustomSwitch(v0, v3, v6);
        v6 = result;
        android.widget.LinearLayout.addView(v4, v5);
        android.widget.LinearLayout.addView(v4, v6);
        android.widget.LinearLayout.addView(v2, v4);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v7, v0);
        v9 = 0;
        android.widget.LinearLayout.setOrientation(v7, v9);
        v9 = 16;
        android.widget.LinearLayout.setGravity(v7, v9);
        v39 = v3;
        v9 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v9);
        v3 = result;
        v9 = 0;
        android.widget.LinearLayout.setPadding(v7, v9, v3, v9, v9);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v9 = "Độ dày ";
        android.widget.TextView.setText(v3, v9);
        v9 = -1;
        android.widget.TextView.setTextColor(v3, v9);
        v9 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v3, v9);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v40 = v4;
        v41 = v5;
        v42 = v6;
        v4 = 1.0f; // 0x3f800000
        v5 = -2;
        v6 = 0;
        v9 = /* new android.widget.LinearLayout$LayoutParams(v6, v5, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v6, v5, v4);
        android.widget.TextView.setLayoutParams(v3, v9);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v5 = v0.prefs; // android.content.SharedPreferences
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v10);
        v9 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        v9 = "_border_w";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v9 = 9;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v5, v6, v9);
        v5 = result;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        android.widget.TextView.setText(v4, v6);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v6 = result;
        android.widget.TextView.setTextColor(v4, v6);
        v6 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v4, v6);
        v6 = 0;
        v9 = 1;
        android.widget.TextView.setTypeface(v4, v6, v9);
        android.widget.LinearLayout.addView(v7, v3);
        android.widget.LinearLayout.addView(v7, v4);
        android.widget.LinearLayout.addView(v2, v7);
        v6 = 20;
        v9 = new com.hihidev.dev.MainActivity$30();
        v9 = /* new com.hihidev.dev.MainActivity$30(v0, v4, v1); */ com.hihidev.dev.MainActivity$30.<init>(v9, v0, v4, v1);
        // direct: com.hihidev.dev.MainActivity.createRedSeekBar -> android.widget.SeekBar
        result = com.hihidev.dev.MainActivity.createRedSeekBar(v0, v6, v5, v9);
        v6 = result;
        android.widget.LinearLayout.addView(v2, v6);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v43 = v3;
        v3 = "Màu vi�";
        android.widget.TextView.setText(v9, v3);
        v3 = -1;
        android.widget.TextView.setTextColor(v9, v3);
        v3 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v9, v3);
        v3 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v3 = result;
        v44 = v4;
        v45 = v5;
        v4 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v4 = 0;
        android.widget.TextView.setPadding(v9, v4, v3, v4, v5);
        android.widget.LinearLayout.addView(v2, v9);
        v3 = v0.prefs; // android.content.SharedPreferences
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v5 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = "_border_color";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v46 = v6;
        v6 = "#00E5FF";
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v3, v4, v6);
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v6 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.createColorDotsRow -> android.view.View
        result = com.hihidev.dev.MainActivity.createColorDotsRow(v0, v4, v3, v1);
        v4 = result;
        android.widget.LinearLayout.addView(v2, v4);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v4, v0);
        v5 = 0;
        android.widget.LinearLayout.setOrientation(v4, v5);
        v6 = 16;
        android.widget.LinearLayout.setGravity(v4, v6);
        v47 = v3;
        v6 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v3 = result;
        android.widget.LinearLayout.setPadding(v4, v5, v3, v5, v5);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v5 = "Độ trong s";
        android.widget.TextView.setText(v3, v5);
        v6 = -1;
        android.widget.TextView.setTextColor(v3, v6);
        v6 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v3, v6);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v48 = v7;
        v49 = v9;
        v50 = v11;
        v7 = 1.0f; // 0x3f800000
        v9 = -2;
        v11 = 0;
        v6 = /* new android.widget.LinearLayout$LayoutParams(v11, v9, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v11, v9, v7);
        android.widget.TextView.setLayoutParams(v3, v6);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v6, v0);
        v7 = v0.prefs; // android.content.SharedPreferences
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v11 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v11);
        v11 = "_border_alpha";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v11 = 0;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v7, v9, v11);
        v7 = result;
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        android.widget.TextView.setText(v6, v9);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v9 = result;
        android.widget.TextView.setTextColor(v6, v9);
        v9 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v6, v9);
        v9 = 0;
        v11 = 1;
        android.widget.TextView.setTypeface(v6, v9, v11);
        android.widget.LinearLayout.addView(v4, v3);
        android.widget.LinearLayout.addView(v4, v6);
        android.widget.LinearLayout.addView(v2, v4);
        v9 = new com.hihidev.dev.MainActivity$31();
        v9 = /* new com.hihidev.dev.MainActivity$31(v0, v6, v1); */ com.hihidev.dev.MainActivity$31.<init>(v9, v0, v6, v1);
        v11 = 100;
        // direct: com.hihidev.dev.MainActivity.createRedSeekBar -> android.widget.SeekBar
        result = com.hihidev.dev.MainActivity.createRedSeekBar(v0, v11, v7, v9);
        v9 = result;
        android.widget.LinearLayout.addView(v2, v9);
        android.widget.LinearLayout.addView(v15, v2);
        result = com.hihidev.dev.MainActivity.createDarkCard(v56); // android.widget.LinearLayout
        v11 = result;
        v51 = v2;
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v11, v2);
        v52 = v3;
        v2 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v3 = result;
        v53 = v4;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v4 = result;
        v54 = v6;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v6 = result;
        v55 = v7;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v7 = result;
        android.widget.LinearLayout.setPadding(v11, v3, v4, v6, v7);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -2;
        v4 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v4, v3);
        v3 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v3 = result;
        v2.bottomMargin = v3; // int
        android.widget.LinearLayout.setLayoutParams(v11, v2);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v4 = "������";
        android.widget.TextView.setText(v3, v4);
        v4 = -1;
        android.widget.TextView.setTextColor(v3, v4);
        v4 = 14.0f; // 0x41600000
        android.widget.TextView.setTextSize(v3, v4);
        v4 = 0;
        v6 = 1;
        android.widget.TextView.setTypeface(v3, v4, v6);
        v4 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v6 = result;
        v4 = 0;
        android.widget.TextView.setPadding(v3, v4, v4, v4, v6);
        android.widget.LinearLayout.addView(v11, v3);
        v4 = v0.prefs; // android.content.SharedPreferences
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v10);
        v7 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = "_bg_color";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v18 = v2;
        v2 = "#151821";
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v4, v6, v2);
        v2 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v6 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.createColorDotsRow -> android.view.View
        result = com.hihidev.dev.MainActivity.createColorDotsRow(v0, v4, v2, v1);
        v4 = result;
        android.widget.LinearLayout.addView(v11, v4);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v4, v0);
        v6 = 0;
        android.widget.LinearLayout.setOrientation(v4, v6);
        v7 = 16;
        android.widget.LinearLayout.setGravity(v4, v7);
        v7 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v7);
        v7 = result;
        android.widget.LinearLayout.setPadding(v4, v6, v7, v6, v6);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v6, v0);
        android.widget.TextView.setText(v6, v5);
        v5 = -1;
        android.widget.TextView.setTextColor(v6, v5);
        v5 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v6, v5);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v16 = v2;
        v17 = v3;
        v2 = -2;
        v3 = 0;
        v7 = 1.0f; // 0x3f800000
        v5 = /* new android.widget.LinearLayout$LayoutParams(v3, v2, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v3, v2, v7);
        android.widget.TextView.setLayoutParams(v6, v5);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v3 = v0.prefs; // android.content.SharedPreferences
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v10);
        v7 = v0.currentCustomizerButton; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v7);
        v7 = "_bg_alpha";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v7 = 80;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v3, v5, v7);
        v3 = result;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        android.widget.TextView.setText(v2, v5);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v5 = result;
        android.widget.TextView.setTextColor(v2, v5);
        v5 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v2, v5);
        v5 = 0;
        v7 = 1;
        android.widget.TextView.setTypeface(v2, v5, v7);
        android.widget.LinearLayout.addView(v4, v6);
        android.widget.LinearLayout.addView(v4, v2);
        android.widget.LinearLayout.addView(v11, v4);
        v5 = new com.hihidev.dev.MainActivity$32();
        v5 = /* new com.hihidev.dev.MainActivity$32(v0, v2, v1); */ com.hihidev.dev.MainActivity$32.<init>(v5, v0, v2, v1);
        v7 = 100;
        // direct: com.hihidev.dev.MainActivity.createRedSeekBar -> android.widget.SeekBar
        result = com.hihidev.dev.MainActivity.createRedSeekBar(v0, v7, v3, v5);
        v5 = result;
        android.widget.LinearLayout.addView(v11, v5);
        android.widget.LinearLayout.addView(v15, v11);
        return v15;
    }

    private android.view.View createSwitchRow(java.lang.String p0, boolean p1, com.hihidev.dev.MainActivity$OnSwitchChangeListener p2) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v9); */ android.widget.LinearLayout.<init>(v0, v9);
        v1 = 0;
        android.widget.LinearLayout.setOrientation(v0, v1);
        v2 = 16;
        android.widget.LinearLayout.setGravity(v0, v2);
        v3 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v3);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v3);
        v5 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v3);
        v6 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v3);
        v3 = result;
        android.widget.LinearLayout.setPadding(v0, v4, v5, v6, v3);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        v6 = 8.0f; // 0x41000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v6);
        v6 = result;
        v3.bottomMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v0, v3);
        v6 = new android.graphics.drawable.GradientDrawable();
        v6 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v6);
        v7 = "#181B26";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        android.graphics.drawable.GradientDrawable.setColor(v6, v7);
        v7 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v9, v7);
        v8 = result;
        v8 = (float) v8;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v6, v8);
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        if (v8 < v2) goto L_00be;
        android.widget.LinearLayout.setBackground(v0, v6);
        goto L_00c4;
        android.widget.LinearLayout.setBackgroundDrawable(v0, v6);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v2, v9);
        android.widget.TextView.setText(v2, v10);
        android.widget.TextView.setTextColor(v2, v4);
        android.widget.TextView.setTextSize(v2, v7);
        v4 = 0;
        v7 = 1;
        android.widget.TextView.setTypeface(v2, v4, v7);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v7 = 1.0f; // 0x3f800000
        v4 = /* new android.widget.LinearLayout$LayoutParams(v1, v5, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v1, v5, v7);
        android.widget.TextView.setLayoutParams(v2, v4);
        // direct: com.hihidev.dev.MainActivity.createCustomSwitch -> android.view.View
        result = com.hihidev.dev.MainActivity.createCustomSwitch(v9, v11, v12);
        v1 = result;
        android.widget.LinearLayout.addView(v0, v2);
        android.widget.LinearLayout.addView(v0, v1);
        return v0;
    }

    private android.widget.LinearLayout createTwoStatusCards() {
        v29 = this;
        v0 = v29;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = 0;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        v6 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v7 = result;
        v3.bottomMargin = v7; // int
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v7, v0);
        v8 = 1;
        android.widget.LinearLayout.setOrientation(v7, v8);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v10 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v11 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v12 = result;
        android.widget.LinearLayout.setPadding(v7, v9, v10, v11, v12);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v10 = 1.0f; // 0x3f800000
        v9 = /* new android.widget.LinearLayout$LayoutParams(v2, v5, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v2, v5, v10);
        v11 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v12 = result;
        v9.rightMargin = v12; // int
        android.widget.LinearLayout.setLayoutParams(v7, v9);
        v12 = new android.graphics.drawable.GradientDrawable();
        v12 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v12);
        v13 = "#13151D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v14 = result;
        android.graphics.drawable.GradientDrawable.setColor(v12, v14);
        v14 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v15 = result;
        v15 = (float) v15;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v12, v15);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v10);
        v15 = result;
        v16 = "#1E2230";
        result = android.graphics.Color.parseColor(v16); // int
        v14 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v12, v15, v14);
        v14 = android.os.Build$VERSION.SDK_INT; // static int
        v15 = 16;
        if (v14 < v15) goto L_00fe;
        android.widget.LinearLayout.setBackground(v7, v12);
        goto L_0104;
        android.widget.LinearLayout.setBackgroundDrawable(v7, v12);
        v14 = new android.widget.LinearLayout();
        v14 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v14, v0);
        android.widget.LinearLayout.setOrientation(v14, v2);
        android.widget.LinearLayout.setGravity(v14, v15);
        v11 = new android.widget.FrameLayout();
        v11 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v11, v0);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v6 = 36.0f; // 0x42100000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v2 = result;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v4, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v4, v2);
        android.widget.FrameLayout.setLayoutParams(v11, v5);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v4 = "#162738";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        v4 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v5 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v5);
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        if (v5 < v15) goto L_018c;
        android.widget.FrameLayout.setBackground(v11, v2);
        goto L_0192;
        android.widget.FrameLayout.setBackgroundDrawable(v11, v2);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v6 = "��";
        android.widget.TextView.setText(v5, v6);
        v6 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v5, v6);
        v15 = 17;
        android.widget.TextView.setGravity(v5, v15);
        android.widget.FrameLayout.addView(v11, v5);
        v15 = new android.view.View();
        v15 = /* new android.view.View(v0); */ android.view.View.<init>(v15, v0);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v6 = 0;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v6, v8, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v6, v8, v10);
        android.view.View.setLayoutParams(v15, v4);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v6 = "�";
        android.widget.TextView.setText(v4, v6);
        v23 = "#4B5568";
        result = android.graphics.Color.parseColor(v23); // int
        v10 = result;
        android.widget.TextView.setTextColor(v4, v10);
        v10 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v4, v10);
        android.widget.LinearLayout.addView(v14, v11);
        android.widget.LinearLayout.addView(v14, v15);
        android.widget.LinearLayout.addView(v14, v4);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        v8 = "Kết n";
        android.widget.TextView.setText(v10, v8);
        v8 = "#71788E";
        v24 = v2;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v2 = result;
        android.widget.TextView.setTextColor(v10, v2);
        v2 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v10, v2);
        v2 = 0;
        v25 = v3;
        v3 = 1;
        android.widget.TextView.setTypeface(v10, v2, v3);
        v3 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v2 = result;
        v3 = 0;
        android.widget.TextView.setPadding(v10, v3, v2, v3, v3);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v3 = "VPN";
        android.widget.TextView.setText(v2, v3);
        v3 = -1;
        android.widget.TextView.setTextColor(v2, v3);
        v3 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v2, v3);
        v26 = v4;
        v3 = 0;
        v4 = 1;
        android.widget.TextView.setTypeface(v2, v3, v4);
        v3 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v3);
        v4 = result;
        v3 = 0;
        android.widget.TextView.setPadding(v2, v3, v4, v3, v3);
        android.widget.LinearLayout.addView(v7, v14);
        android.widget.LinearLayout.addView(v7, v10);
        android.widget.LinearLayout.addView(v7, v2);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v4 = 1;
        android.widget.LinearLayout.setOrientation(v3, v4);
        v20 = v2;
        v4 = 14.0f; // 0x41600000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v2 = result;
        v27 = v5;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v5 = result;
        v28 = v9;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        android.widget.LinearLayout.setPadding(v3, v2, v5, v9, v4);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v4 = -2;
        v5 = 1.0f; // 0x3f800000
        v9 = 0;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v9, v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v9, v4, v5);
        v4 = 6.0f; // 0x40c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v4 = result;
        v2.leftMargin = v4; // int
        android.widget.LinearLayout.setLayoutParams(v3, v2);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v5 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v5);
        v5 = 18.0f; // 0x41900000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v5 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v5);
        v5 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v9 = result;
        result = android.graphics.Color.parseColor(v16); // int
        v5 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v4, v9, v5);
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v9 = 16;
        if (v5 < v9) goto L_03a6;
        android.widget.LinearLayout.setBackground(v3, v4);
        goto L_03ac;
        android.widget.LinearLayout.setBackgroundDrawable(v3, v4);
        v5 = new android.widget.LinearLayout();
        v5 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v5, v0);
        v9 = 0;
        android.widget.LinearLayout.setOrientation(v5, v9);
        v9 = 16;
        android.widget.LinearLayout.setGravity(v5, v9);
        v9 = new android.widget.FrameLayout();
        v9 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v9, v0);
        v13 = new android.widget.LinearLayout$LayoutParams();
        v16 = v2;
        v17 = v4;
        v2 = 36.0f; // 0x42100000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v4 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v2);
        v2 = result;
        v13 = /* new android.widget.LinearLayout$LayoutParams(v4, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v13, v4, v2);
        android.widget.FrameLayout.setLayoutParams(v9, v13);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v4 = "#2D1923";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        v4 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v4);
        v13 = result;
        v4 = (float) v13;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v13 = 16;
        if (v4 < v13) goto L_0446;
        android.widget.FrameLayout.setBackground(v9, v2);
        goto L_044c;
        android.widget.FrameLayout.setBackgroundDrawable(v9, v2);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v13 = "�";
        android.widget.TextView.setText(v4, v13);
        v13 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.widget.TextView.setTextColor(v4, v13);
        v13 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v4, v13);
        v13 = 17;
        android.widget.TextView.setGravity(v4, v13);
        android.widget.FrameLayout.addView(v9, v4);
        v13 = new android.view.View();
        v13 = /* new android.view.View(v0); */ android.view.View.<init>(v13, v0);
        v18 = v2;
        v2 = new android.widget.LinearLayout$LayoutParams();
        v19 = v4;
        v21 = v10;
        v22 = v11;
        v4 = 1.0f; // 0x3f800000
        v10 = 1;
        v11 = 0;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v11, v10, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v11, v10, v4);
        android.view.View.setLayoutParams(v13, v2);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        android.widget.TextView.setText(v2, v6);
        result = android.graphics.Color.parseColor(v23); // int
        v4 = result;
        android.widget.TextView.setTextColor(v2, v4);
        v4 = 16.0f; // 0x41800000
        android.widget.TextView.setTextSize(v2, v4);
        android.widget.LinearLayout.addView(v5, v9);
        android.widget.LinearLayout.addView(v5, v13);
        android.widget.LinearLayout.addView(v5, v2);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v6 = "Chế ";
        android.widget.TextView.setText(v4, v6);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v6 = result;
        android.widget.TextView.setTextColor(v4, v6);
        v6 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v4, v6);
        v6 = 0;
        v8 = 1;
        android.widget.TextView.setTypeface(v4, v6, v8);
        v6 = 10.0f; // 0x41200000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v6 = result;
        v8 = 0;
        android.widget.TextView.setPadding(v4, v8, v6, v8, v8);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v6, v0);
        v0.tvModeSummaryValue = v6; // android.widget.TextView
        v8 = v0.currentSelectedMode; // java.lang.String
        android.widget.TextView.setText(v6, v8);
        v6 = v0.tvModeSummaryValue; // android.widget.TextView
        v8 = -1;
        android.widget.TextView.setTextColor(v6, v8);
        v6 = v0.tvModeSummaryValue; // android.widget.TextView
        v8 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v6, v8);
        v6 = v0.tvModeSummaryValue; // android.widget.TextView
        v8 = 0;
        v10 = 1;
        android.widget.TextView.setTypeface(v6, v8, v10);
        v6 = v0.tvModeSummaryValue; // android.widget.TextView
        v8 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v8 = result;
        v10 = 0;
        android.widget.TextView.setPadding(v6, v10, v8, v10, v10);
        android.widget.LinearLayout.addView(v3, v5);
        android.widget.LinearLayout.addView(v3, v4);
        v6 = v0.tvModeSummaryValue; // android.widget.TextView
        android.widget.LinearLayout.addView(v3, v6);
        android.widget.LinearLayout.addView(v1, v7);
        android.widget.LinearLayout.addView(v1, v3);
        return v1;
    }

    private android.widget.LinearLayout createWarningBox() {
        v16 = this;
        v0 = v16;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        v5 = 24.0f; // 0x41c00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        v3.topMargin = v6; // int
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v6 = result;
        v3.bottomMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v6 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v7 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v8 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v9 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v10 = result;
        android.widget.LinearLayout.setPadding(v1, v7, v8, v9, v10);
        v7 = new android.graphics.drawable.GradientDrawable();
        v7 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v7);
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "#1A";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = "#F59E0B";
        v10 = "#";
        v11 = "";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v9, v10, v11);
        v12 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setColor(v7, v8);
        v8 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v12 = result;
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        v14 = "#4D";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v9, v10, v11);
        v14 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v13 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v7, v12, v13);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v7, v6);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v12 = 16;
        if (v6 < v12) goto L_0134;
        android.widget.LinearLayout.setBackground(v1, v7);
        goto L_013a;
        android.widget.LinearLayout.setBackgroundDrawable(v1, v7);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        v13 = 0;
        android.widget.LinearLayout.setOrientation(v6, v13);
        android.widget.LinearLayout.setGravity(v6, v12);
        v14 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v15 = result;
        android.widget.LinearLayout.setPadding(v6, v13, v13, v13, v15);
        v13 = new android.widget.ImageView();
        v13 = /* new android.widget.ImageView(v0); */ android.widget.ImageView.<init>(v13, v0);
        result = com.hihidev.dev.MainActivity.getResources(v16); // android.content.res.Resources
        v15 = result;
        result = com.hihidev.dev.MainActivity.getPackageName(v16); // java.lang.String
        v14 = result;
        v4 = "ic_lightning";
        v8 = "drawable";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v15, v4, v8, v14);
        v4 = result;
        if (v4 == null) goto L_01ae;
        android.widget.ImageView.setImageResource(v13, v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v8 = result;
        android.widget.ImageView.setColorFilter(v13, v8);
        goto L_01de;
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v14 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v14);
        v14 = android.os.Build$VERSION.SDK_INT; // static int
        if (v14 < v12) goto L_01d8;
        android.widget.ImageView.setBackground(v13, v8);
        goto L_01de;
        android.widget.ImageView.setBackgroundDrawable(v13, v8);
        v8 = new android.widget.LinearLayout$LayoutParams();
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v12 = result;
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v5);
        v5 = result;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v12, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v12, v5);
        v5 = v8;
        v8 = 12.0f; // 0x41400000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v8);
        v8 = result;
        v5.rightMargin = v8; // int
        android.widget.ImageView.setLayoutParams(v13, v5);
        v8 = new android.widget.TextView();
        v8 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v8, v0);
        v12 = "Lưu ý sử ";
        android.widget.TextView.setText(v8, v12);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v12 = result;
        android.widget.TextView.setTextColor(v8, v12);
        v12 = 14.0f; // 0x41600000
        android.widget.TextView.setTextSize(v8, v12);
        v12 = 0;
        android.widget.TextView.setTypeface(v8, v12, v2);
        android.widget.LinearLayout.addView(v6, v13);
        android.widget.LinearLayout.addView(v6, v8);
        v2 = new android.view.View();
        v2 = /* new android.view.View(v0); */ android.view.View.<init>(v2, v0);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v14 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v14);
        v14 = result;
        v15 = -1;
        v12 = /* new android.widget.LinearLayout$LayoutParams(v15, v14); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v15, v14);
        android.view.View.setLayoutParams(v2, v12);
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        v14 = "#33";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v14);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v9, v10, v11);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v9 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.view.View.setBackgroundColor(v2, v9);
        v9 = new android.view.View();
        v9 = /* new android.view.View(v0); */ android.view.View.<init>(v9, v0);
        v10 = new android.widget.LinearLayout$LayoutParams();
        v11 = 16.0f; // 0x41800000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v0, v11);
        v11 = result;
        v12 = -1;
        v10 = /* new android.widget.LinearLayout$LayoutParams(v12, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v10, v12, v11);
        android.view.View.setLayoutParams(v9, v10);
        v10 = "#00E096";
        v11 = "Tính năng đóng băng và ẩn thân hoạt động an toàn khi ";
        // direct: com.hihidev.dev.MainActivity.createBulletRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createBulletRow(v0, v10, v11);
        v10 = result;
        v0.warningRowSafe = v10; // android.view.View
        v10 = "#FF3D71";
        v11 = "Tính năng dịch chuyển tức thời chỉ nên sử dụng khi cần thiế";
        // direct: com.hihidev.dev.MainActivity.createBulletRow -> android.widget.LinearLayout
        result = com.hihidev.dev.MainActivity.createBulletRow(v0, v10, v11);
        v10 = result;
        v0.warningRowRisk = v10; // android.view.View
        android.widget.LinearLayout.addView(v1, v6);
        android.widget.LinearLayout.addView(v1, v2);
        android.widget.LinearLayout.addView(v1, v9);
        v10 = v0.warningRowSafe; // android.view.View
        android.widget.LinearLayout.addView(v1, v10);
        v10 = v0.warningRowRisk; // android.view.View
        android.widget.LinearLayout.addView(v1, v10);
        return v1;
    }

    private int dpToPx(float p0) {
        v1 = this;
        v2 = p0;
        // virtual: com.hihidev.dev.MainActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.MainActivity.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v0 = v0 * v2;
        v0 = (int) v0;
        return v0;
    }

    private int getActiveBarsCount(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 20;
        if (v2 > v0) goto L_0014;
        v0 = 1;
        return v0;
        v0 = 30;
        if (v2 > v0) goto L_0020;
        v0 = 2;
        return v0;
        v0 = 40;
        if (v2 > v0) goto L_002c;
        v0 = 3;
        return v0;
        v0 = 4;
        return v0;
    }

    private int getCurrentVersionCode() {
        v0 = 752;
        result = noxid.fox.sckit.VMPPBridge.i__I(v0, this); // int
        v0 = result;
        return v0;
    }

    private int getOpacityForFeature(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        if (v2 != v0) goto L_0014;
        v0 = v1.currentOpacity1; // int
        return v0;
        v0 = 2;
        if (v2 != v0) goto L_0020;
        v0 = v1.currentOpacity2; // int
        return v0;
        v0 = v1.currentOpacity3; // int
        return v0;
    }

    private int getPingColor(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 60;
        if (v2 > v0) goto L_0020;
        v0 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
        v0 = 120;
        if (v2 > v0) goto L_0038;
        v0 = "#F59E0B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
        v0 = "#FF3D71";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
    }

    private float getRealCpuTemperature() {
        v0 = 755;
        result = noxid.fox.sckit.VMPPBridge.i__F(v0, this); // float
        v0 = result;
        return v0;
    }

    private int getRealCpuUsage() {
        v0 = 761;
        result = noxid.fox.sckit.VMPPBridge.i__I(v0, this); // int
        v0 = result;
        return v0;
    }

    private java.lang.String getSelectedGameDisplayName() {
        v2 = this;
        v0 = v2.selPkg; // java.lang.String
        v1 = "com.dts.freefiremax";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = "Free Fire MAX";
        return v0;
        v0 = "Free Fire (com.dts.freefireth)";
        return v0;
    }

    private int getSizeForFeature(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        if (v2 != v0) goto L_0014;
        v0 = v1.currentSize1; // int
        return v0;
        v0 = 2;
        if (v2 != v0) goto L_0020;
        v0 = v1.currentSize2; // int
        return v0;
        v0 = v1.currentSize3; // int
        return v0;
    }

    private boolean getSoundForFeature(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        if (v2 != v0) goto L_0014;
        v0 = v1.isSound1On; // boolean
        return v0;
        v0 = 2;
        if (v2 != v0) goto L_0020;
        v0 = v1.isSound2On; // boolean
        return v0;
        v0 = v1.isSound3On; // boolean
        return v0;
    }

    private int getTemperatureColor(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 25;
        if (v2 > v0) goto L_0020;
        v0 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
        v0 = 35;
        if (v2 > v0) goto L_0038;
        v0 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
        v0 = 45;
        if (v2 > v0) goto L_0050;
        v0 = "#F59E0B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
        v0 = "#FF3D71";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v0);
        v0 = result;
        return v0;
    }

    private java.lang.String getTemperatureStatus(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 25;
        if (v2 > v0) goto L_0018;
        v0 = "Má";
        return v0;
        v0 = 35;
        if (v2 > v0) goto L_0028;
        v0 = "Bình thư�";
        return v0;
        v0 = 45;
        if (v2 > v0) goto L_0038;
        v0 = "�";
        return v0;
        v0 = "Nguy hi�";
        return v0;
    }

    private boolean getVisibilityForFeature(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        if (v2 != v0) goto L_0014;
        v0 = v1.isVisible1On; // boolean
        return v0;
        v0 = 2;
        if (v2 != v0) goto L_0020;
        v0 = v1.isVisible2On; // boolean
        return v0;
        v0 = v1.isVisible3On; // boolean
        return v0;
    }

    private void hideFloatingCustomize() {
        v2 = this;
        v0 = v2.viewFloatingCustomize; // android.view.View
        if (v0 == null) goto L_0016;
        v1 = 8;
        android.view.View.setVisibility(v0, v1);
        return;
    }

    private void launchFreeFireMax() {
        v0 = 767;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void loadHardwareStatsInstantly() {
        v8 = this;
        v0 = 0L;
        v2 = "activity";
        // virtual: com.hihidev.dev.MainActivity.getSystemService -> java.lang.Object
        result = com.hihidev.dev.MainActivity.getSystemService(v8, v2);
        v2 = result;
        v2 = (android.app.ActivityManager) v0;
        v3 = new android.app.ActivityManager$MemoryInfo();
        v3 = /* new android.app.ActivityManager$MemoryInfo(); */ android.app.ActivityManager$MemoryInfo.<init>(v3);
        android.app.ActivityManager.getMemoryInfo(v2, v3);
        v4 = v3.totalMem; // long
        v6 = v3.availMem; // long
        v4 -= v6;
        v6 = 1048576L;
        v4 /= v6;
        v0 = v4;
        goto L_0044;
        v2 = exception;
        // direct: com.hihidev.dev.MainActivity.getRealCpuTemperature -> float
        result = com.hihidev.dev.MainActivity.getRealCpuTemperature(v8);
        v2 = result;
        v8.realCpuTemp = v2; // float
        // direct: com.hihidev.dev.MainActivity.getRealCpuUsage -> int
        result = com.hihidev.dev.MainActivity.getRealCpuUsage(v8);
        v2 = result;
        v8.realCpuUsage = v2; // int
        v3 = v8.realCpuTemp; // float
        com.hihidev.dev.MainActivity.updateHardwareStatsUI(v8, v2, v3, v0, v1);
        return;
    }

    private void loadImpairSettings() {
        v3 = this;
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconSize1";
        v2 = 90;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v1, v2);
        v0 = result;
        v3.currentSize1 = v0; // int
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconSize2";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v1, v2);
        v0 = result;
        v3.currentSize2 = v0; // int
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconSize3";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v1, v2);
        v0 = result;
        v3.currentSize3 = v0; // int
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconOpacity1";
        v2 = 100;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v1, v2);
        v0 = result;
        v3.currentOpacity1 = v0; // int
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconOpacity2";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v1, v2);
        v0 = result;
        v3.currentOpacity2 = v0; // int
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconOpacity3";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v1, v2);
        v0 = result;
        v3.currentOpacity3 = v0; // int
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconSound1";
        v2 = 0;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v0 = result;
        v3.isSound1On = v0; // boolean
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconSound2";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v0 = result;
        v3.isSound2On = v0; // boolean
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconSound3";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v0 = result;
        v3.isSound3On = v0; // boolean
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconVisible1";
        v2 = 1;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v0 = result;
        v3.isVisible1On = v0; // boolean
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconVisible2";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v0 = result;
        v3.isVisible2On = v0; // boolean
        v0 = v3.prefs; // android.content.SharedPreferences
        v1 = "iconVisible3";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v0 = result;
        v3.isVisible3On = v0; // boolean
        return;
    }

    private void openNotificationSettings() {
        v0 = 769;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private java.lang.String readLineFromFile(java.io.File p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        if (v4 == null) goto L_0052;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v4);
        v1 = result;
        if (v1 == null) goto L_0052;
        // virtual: java.io.File.canRead -> boolean
        result = java.io.File.canRead(v4);
        v1 = result;
        if (v1 != null) goto L_002a;
        goto L_0052;
        v1 = new java.io.BufferedReader();
        v2 = new java.io.FileReader();
        v2 = /* new java.io.FileReader(v4); */ java.io.FileReader.<init>(v2, v4);
        v1 = /* new java.io.BufferedReader(v2); */ java.io.BufferedReader.<init>(v1, v2);
        // virtual: java.io.BufferedReader.readLine -> java.lang.String
        result = java.io.BufferedReader.readLine(v1);
        v2 = result;
        java.io.BufferedReader.close(v1);
        return v2;
        v1 = exception;
        return v0;
        return v0;
    }

    private void redirectToLoginFromGate() {
        return;
    }

    private void refreshPermissionStates() {
        v7 = this;
        v0 = 0;
        v1 = 1;
        v2 = 0;
        // static: android.net.VpnService.prepare -> android.content.Intent
        result = android.net.VpnService.prepare(v7);
        v3 = result;
        if (v3 != null) goto L_001c;
        v3 = 1;
        goto L_001e;
        v3 = 0;
        v0 = v3;
        goto L_0026;
        v3 = exception;
        v3 = v7.btnVpnState; // android.widget.TextView
        com.hihidev.dev.MainActivity.updatePermissionButtonState(v7, v3, v0);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 23;
        if (v3 < v4) goto L_0052;
        // static: android.provider.Settings.canDrawOverlays -> boolean
        result = android.provider.Settings.canDrawOverlays(v7);
        v3 = result;
        if (v3 == null) goto L_004c;
        goto L_0052;
        v3 = 0;
        goto L_0054;
        v3 = 1;
        v4 = v7.btnDisplayState; // android.widget.TextView
        com.hihidev.dev.MainActivity.updatePermissionButtonState(v7, v4, v3);
        v4 = 1;
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 33;
        if (v5 < v6) goto L_0090;
        v5 = "android.permission.POST_NOTIFICATIONS";
        // virtual: com.hihidev.dev.MainActivity.checkSelfPermission -> int
        result = com.hihidev.dev.MainActivity.checkSelfPermission(v7, v5);
        v5 = result;
        if (v5 != null) goto L_0082;
        goto L_0084;
        v1 = 0;
        v4 = v1;
        goto L_0090;
        v1 = exception;
        goto L_0086;
        v1 = v7.btnNotifState; // android.widget.TextView
        com.hihidev.dev.MainActivity.updatePermissionButtonState(v7, v1, v4);
        return;
    }

    private void registerVpnStateReceiver() {
        v3 = this;
        v0 = new android.content.IntentFilter();
        v1 = "com.hihidev.dev.md.SYNC";
        v0 = /* new android.content.IntentFilter(v1); */ android.content.IntentFilter.<init>(v0, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 33;
        if (v1 < v2) goto L_0030;
        v1 = v3.vpnStateReceiver; // android.content.BroadcastReceiver
        v2 = 4;
        // virtual: com.hihidev.dev.MainActivity.registerReceiver -> android.content.Intent
        result = com.hihidev.dev.MainActivity.registerReceiver(v3, v1, v0, v2);
        goto L_003a;
        v1 = v3.vpnStateReceiver; // android.content.BroadcastReceiver
        // virtual: com.hihidev.dev.MainActivity.registerReceiver -> android.content.Intent
        result = com.hihidev.dev.MainActivity.registerReceiver(v3, v1, v0);
        return;
    }

    private void requestIgnoreBatteryOptimizations() {
        v0 = 773;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private boolean requireAuthenticatedSession() {
        v0 = 1;
        return v0;
    }

    private void resetVpnStartState(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        com.hihidev.dev.MainActivity.cancelVpnStartTimeout(v1);
        v0 = 0;
        v1.vpnStarting = v0; // boolean
        v1.waiting = v0; // boolean
        v1.engineOn = v0; // boolean
        com.hihidev.dev.MainActivity.updateActiveModuleStatusVisual(v1);
        com.hihidev.dev.security.AntiCrack.markVpnStopped();
        goto L_002e;
        v0 = exception;
        if (v2 == null) goto L_0044;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v2);
        v0 = result;
        if (v0 <= 0) goto L_0044;
        com.hihidev.dev.MainActivity.toast(v1, v2);
        return;
    }

    private void saveImpairSettings() {
        v0 = 782;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void scheduleVpnStartTimeout() {
        v0 = 784;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void sendAppearanceUpdate() {
        v0 = 783;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void setOpacityForFeature(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 1;
        if (v2 != v0) goto L_001a;
        v1.currentOpacity1 = v3; // int
        goto L_002c;
        v0 = 2;
        if (v2 != v0) goto L_0028;
        v1.currentOpacity2 = v3; // int
        goto L_002c;
        v1.currentOpacity3 = v3; // int
        return;
    }

    private void setSizeForFeature(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 1;
        if (v2 != v0) goto L_001a;
        v1.currentSize1 = v3; // int
        goto L_002c;
        v0 = 2;
        if (v2 != v0) goto L_0028;
        v1.currentSize2 = v3; // int
        goto L_002c;
        v1.currentSize3 = v3; // int
        return;
    }

    private void showApkClosedDialog(java.lang.String p0) {
        v0 = 789;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void showAuthenticationGate() {
        return;
    }

    private void showFloatingCustomize() {
        v2 = this;
        v0 = v2.viewFloatingCustomize; // android.view.View
        if (v0 == null) goto L_0014;
        v1 = 0;
        android.view.View.setVisibility(v0, v1);
        return;
    }

    private void showPackageSelectionDialog() {
        v0 = 791;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void showServerBroadcastDialog(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        if (p1 == null) goto L_0016;
        v0 = "Chào m�";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(p1, v0);
        v0 = result;
        if (v0 == null) goto L_0016;
        return;
        v0 = 794;
        noxid.fox.sckit.VMPPBridge.i_LLL_V(v0, this, p0, p1, p2);
        return;
    }

    private void showServerShutdownDialog(java.lang.String p0) {
        v0 = 796;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void showServerUpdateDialog(java.lang.String p0, java.lang.String p1) {
        v0 = 798;
        noxid.fox.sckit.VMPPBridge.i_LL_V(v0, this, p0, p1);
        return;
    }

    private void showVpnDisabledNotice(java.lang.String p0) {
        v0 = 801;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void startBlink(android.view.View p0) {
        v7 = this;
        v8 = p0;
        if (v8 != null) goto L_000e;
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 11;
        if (v0 < v1) goto L_00b6;
        v0 = 2;
        v1 = new float[v0];
        // fill-array-data v1
        v2 = "scaleX";
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v2, v1);
        v1 = result;
        v2 = new float[v0];
        // fill-array-data v2
        v3 = "scaleY";
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v3, v2);
        v2 = result;
        v3 = new float[v0];
        // fill-array-data v3
        v4 = "alpha";
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v4, v3);
        v3 = result;
        v4 = 3;
        v4 = new android.animation.PropertyValuesHolder[v4];
        v5 = 0;
        v0[v4] = v1;
        v5 = 1;
        v0[v4] = v2;
        v0[v4] = v3;
        // static: android.animation.ObjectAnimator.ofPropertyValuesHolder -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofPropertyValuesHolder(v8, v4);
        v4 = result;
        v5 = 800L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v4, v5, v6);
        android.animation.ObjectAnimator.setRepeatMode(v4, v0);
        v0 = -1;
        android.animation.ObjectAnimator.setRepeatCount(v4, v0);
        v0 = new android.view.animation.AccelerateDecelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateDecelerateInterpolator(); */ android.view.animation.AccelerateDecelerateInterpolator.<init>(v0);
        android.animation.ObjectAnimator.setInterpolator(v4, v0);
        android.animation.ObjectAnimator.start(v4);
        android.view.View.setTag(v8, v4);
        return;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
        v102 = com.hihidev.dev.R$id.right; // static int
        v0 = v0;
        v0 = v0;
        v15 = -v3;
        v102 = com.hihidev.dev.R$id.right; // static int
        v0 = v0;
        v0 = v0;
        v153 = v25 >>> v63;
        v15 = -v3;
    }

    private void startEngine() {
        v0 = 704;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void startHardwareMonitor() {
        v2 = this;
        v0 = 1;
        v2.isMonitoring = v0; // boolean
        v0 = new java.lang.Thread();
        v1 = new com.hihidev.dev.MainActivity$50();
        v1 = /* new com.hihidev.dev.MainActivity$50(v2); */ com.hihidev.dev.MainActivity$50.<init>(v1, v2);
        v0 = /* new java.lang.Thread(v1); */ java.lang.Thread.<init>(v0, v1);
        v2.networkThread = v0; // java.lang.Thread
        java.lang.Thread.start(v0);
        return;
    }

    private void startIntegrityWatchdog() {
        v0 = 806;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void startPeriodicStatusCheck() {
        v0 = 808;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void startVpnServiceAfterGate() {
        v0 = 810;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void stopBlink(android.view.View p0) {
        v2 = this;
        v3 = p0;
        if (v3 != null) goto L_000e;
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 11;
        if (v0 < v1) goto L_004c;
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v3);
        v0 = result;
        v1 = (v0 instanceof android.animation.ObjectAnimator) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (android.animation.ObjectAnimator) v0;
        android.animation.ObjectAnimator.cancel(v1);
        v1 = 1.0f; // 0x3f800000
        android.view.View.setAlpha(v3, v1);
        android.view.View.setScaleX(v3, v1);
        android.view.View.setScaleY(v3, v1);
        return;
    }

    private void stopEngine() {
        v3 = this;
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = "stop";
        // static: com.hihidev.dev.NativeBridge.safeVpnCommand -> boolean
        result = com.hihidev.dev.NativeBridge.safeVpnCommand(v0);
        goto L_0022;
        v0 = exception;
        com.hihidev.dev.MainActivity.cancelVpnStartTimeout(v3);
        v0 = 0;
        v3.vpnStarting = v0; // boolean
        v3.waiting = v0; // boolean
        v3.engineOn = v0; // boolean
        com.hihidev.dev.MainActivity.updateActiveModuleStatusVisual(v3);
        v0 = "Da dung VPN.";
        com.hihidev.dev.MainActivity.toast(v3, v0);
        v0 = new android.content.Intent();
        v1 = com.hihidev.dev.MyVpnService.class;
        v0 = /* new android.content.Intent(v3, v1); */ android.content.Intent.<init>(v0, v3, v1);
        v1 = "com.hihidev.dev.md.sx";
        // virtual: android.content.Intent.setAction -> android.content.Intent
        result = android.content.Intent.setAction(v0, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 26;
        if (v1 < v2) goto L_0078;
        // virtual: com.hihidev.dev.MainActivity.startForegroundService -> android.content.ComponentName
        result = com.hihidev.dev.MainActivity.startForegroundService(v3, v0);
        goto L_0084;
        // virtual: com.hihidev.dev.MainActivity.startService -> android.content.ComponentName
        result = com.hihidev.dev.MainActivity.startService(v3, v0);
        goto L_0084;
        v0 = exception;
        com.hihidev.dev.security.AntiCrack.markVpnStopped();
        goto L_0092;
        v0 = exception;
        v0 = new android.content.Intent();
        v1 = com.hihidev.dev.FloatingService.class;
        v0 = /* new android.content.Intent(v3, v1); */ android.content.Intent.<init>(v0, v3, v1);
        // virtual: com.hihidev.dev.MainActivity.stopService -> boolean
        result = com.hihidev.dev.MainActivity.stopService(v3, v0);
        goto L_00ae;
        v0 = exception;
        return;
    }

    private void stopHardwareMonitor() {
        v2 = this;
        v0 = 0;
        v2.isMonitoring = v0; // boolean
        v0 = v2.monitorHandler; // android.os.Handler
        v1 = 0;
        android.os.Handler.removeCallbacksAndMessages(v0, v1);
        v0 = v2.networkThread; // java.lang.Thread
        if (v0 == null) goto L_0028;
        java.lang.Thread.interrupt(v0);
        v2.networkThread = v1; // java.lang.Thread
        return;
    }

    private void stopIntegrityWatchdog() {
        v2 = this;
        v0 = v2.integrityWatchdogRunnable; // java.lang.Runnable
        if (v0 == null) goto L_001c;
        v1 = v2.integrityWatchdogHandler; // android.os.Handler
        android.os.Handler.removeCallbacks(v1, v0);
        v0 = 0;
        v2.integrityWatchdogRunnable = v0; // java.lang.Runnable
        return;
    }

    private void stopPeriodicStatusCheck() {
        v2 = this;
        v0 = v2.statusCheckHandler; // android.os.Handler
        if (v0 == null) goto L_001a;
        v1 = v2.statusCheckRunnable; // java.lang.Runnable
        if (v1 == null) goto L_001a;
        android.os.Handler.removeCallbacks(v0, v1);
        return;
    }

    private void switchImpairSubTab(int p0) {
        v0 = 814;
        noxid.fox.sckit.VMPPBridge.i_I_V(v0, this, p0);
        return;
    }

    private void switchTab(int p0) {
        v0 = 817;
        noxid.fox.sckit.VMPPBridge.i_I_V(v0, this, p0);
        return;
    }

    private void toast(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = new com.hihidev.dev.MainActivity$71();
        v0 = /* new com.hihidev.dev.MainActivity$71(v1, v2); */ com.hihidev.dev.MainActivity$71.<init>(v0, v1, v2);
        com.hihidev.dev.MainActivity.runOnUiThread(v1, v0);
        return;
    }

    private void toggleSound(int p0, java.lang.String p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v0 = 1;
        if (v10 != v0) goto L_0040;
        v1 = v9.isSound1On; // boolean
        v5 = v1 ^ 1;
        v9.isSound1On = v5; // boolean
        v3 = v9.soundToggle1; // android.widget.LinearLayout
        if (v3 == null) goto L_00a4;
        v4 = v9.soundThumb1; // android.view.View
        if (v4 == null) goto L_00a4;
        v6 = 0;
        v7 = 1;
        v2 = v9;
        v8 = v11;
        com.hihidev.dev.MainActivity.updateToggleState(v2, v3, v4, v5, v6, v7, v8);
        goto L_00a4;
        v1 = 2;
        if (v10 != v1) goto L_0074;
        v1 = v9.isSound2On; // boolean
        v5 = v1 ^ 1;
        v9.isSound2On = v5; // boolean
        v3 = v9.soundToggle2; // android.widget.LinearLayout
        if (v3 == null) goto L_00a4;
        v4 = v9.soundThumb2; // android.view.View
        if (v4 == null) goto L_00a4;
        v6 = 0;
        v7 = 1;
        v2 = v9;
        v8 = v11;
        com.hihidev.dev.MainActivity.updateToggleState(v2, v3, v4, v5, v6, v7, v8);
        goto L_00a4;
        v1 = 3;
        if (v10 != v1) goto L_00a4;
        v1 = v9.isSound3On; // boolean
        v5 = v1 ^ 1;
        v9.isSound3On = v5; // boolean
        v3 = v9.soundToggle3; // android.widget.LinearLayout
        if (v3 == null) goto L_00a4;
        v4 = v9.soundThumb3; // android.view.View
        if (v4 == null) goto L_00a4;
        v6 = 0;
        v7 = 1;
        v2 = v9;
        v8 = v11;
        com.hihidev.dev.MainActivity.updateToggleState(v2, v3, v4, v5, v6, v7, v8);
        com.hihidev.dev.MainActivity.saveImpairSettings(v9);
        return;
    }

    private void toggleVisibility(int p0, java.lang.String p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v0 = 1;
        if (v10 != v0) goto L_0040;
        v1 = v9.isVisible1On; // boolean
        v5 = v1 ^ 1;
        v9.isVisible1On = v5; // boolean
        v3 = v9.visibilityToggle1; // android.widget.LinearLayout
        if (v3 == null) goto L_00a4;
        v4 = v9.visibilityThumb1; // android.view.View
        if (v4 == null) goto L_00a4;
        v6 = 1;
        v7 = 1;
        v2 = v9;
        v8 = v11;
        com.hihidev.dev.MainActivity.updateToggleState(v2, v3, v4, v5, v6, v7, v8);
        goto L_00a4;
        v1 = 2;
        if (v10 != v1) goto L_0074;
        v1 = v9.isVisible2On; // boolean
        v5 = v1 ^ 1;
        v9.isVisible2On = v5; // boolean
        v3 = v9.visibilityToggle2; // android.widget.LinearLayout
        if (v3 == null) goto L_00a4;
        v4 = v9.visibilityThumb2; // android.view.View
        if (v4 == null) goto L_00a4;
        v6 = 1;
        v7 = 1;
        v2 = v9;
        v8 = v11;
        com.hihidev.dev.MainActivity.updateToggleState(v2, v3, v4, v5, v6, v7, v8);
        goto L_00a4;
        v1 = 3;
        if (v10 != v1) goto L_00a4;
        v1 = v9.isVisible3On; // boolean
        v5 = v1 ^ 1;
        v9.isVisible3On = v5; // boolean
        v3 = v9.visibilityToggle3; // android.widget.LinearLayout
        if (v3 == null) goto L_00a4;
        v4 = v9.visibilityThumb3; // android.view.View
        if (v4 == null) goto L_00a4;
        v6 = 1;
        v7 = 1;
        v2 = v9;
        v8 = v11;
        com.hihidev.dev.MainActivity.updateToggleState(v2, v3, v4, v5, v6, v7, v8);
        com.hihidev.dev.MainActivity.saveImpairSettings(v9);
        return;
    }

    private void updateActiveModuleStatusVisual() {
        v8 = this;
        v0 = v8.tvActiveModuleStatusWord; // android.widget.TextView
        if (v0 == null) goto L_01e4;
        v1 = v8.vActiveModuleDot; // android.view.View
        if (v1 != null) goto L_0018;
        goto L_01e4;
        // virtual: android.widget.TextView.getParent -> android.view.ViewParent
        result = android.widget.TextView.getParent(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v8.engineOn; // boolean
        v2 = 1.0f; // 0x3f800000
        v3 = 18.0f; // 0x41900000
        v4 = 1;
        v5 = 16;
        if (v1 == null) goto L_0106;
        v1 = v8.tvActiveModuleStatusWord; // android.widget.TextView
        v6 = "Hoạt đ";
        android.widget.TextView.setText(v1, v6);
        v1 = v8.tvActiveModuleStatusWord; // android.widget.TextView
        v6 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v7 = result;
        android.widget.TextView.setTextColor(v1, v7);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        android.graphics.drawable.GradientDrawable.setShape(v1, v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        if (v4 < v5) goto L_0096;
        v4 = v8.vActiveModuleDot; // android.view.View
        android.view.View.setBackground(v4, v1);
        goto L_00a0;
        v4 = v8.vActiveModuleDot; // android.view.View
        android.view.View.setBackgroundDrawable(v4, v1);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v6 = "#0B1B15";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v6);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v3);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v2);
        v2 = result;
        v3 = "#133829";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v4, v2, v3);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 < v5) goto L_00fc;
        android.view.View.setBackground(v0, v4);
        goto L_0102;
        android.view.View.setBackgroundDrawable(v0, v4);
        goto L_01d4;
        v1 = v8.tvActiveModuleStatusWord; // android.widget.TextView
        v6 = "Đã d�";
        android.widget.TextView.setText(v1, v6);
        v1 = v8.tvActiveModuleStatusWord; // android.widget.TextView
        v6 = "#8A9BB5";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.widget.TextView.setTextColor(v1, v6);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        android.graphics.drawable.GradientDrawable.setShape(v1, v4);
        v4 = "#FF3D71";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        if (v4 < v5) goto L_0168;
        v4 = v8.vActiveModuleDot; // android.view.View
        android.view.View.setBackground(v4, v1);
        goto L_0172;
        v4 = v8.vActiveModuleDot; // android.view.View
        android.view.View.setBackgroundDrawable(v4, v1);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v6 = "#181216";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v6);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v3);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v3);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v2);
        v2 = result;
        v3 = "#2B181E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v4, v2, v3);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 < v5) goto L_01ce;
        android.view.View.setBackground(v0, v4);
        goto L_01d4;
        android.view.View.setBackgroundDrawable(v0, v4);
        v1 = v8.bigStartButtonView; // com.hihidev.dev.MainActivity$BigStartButtonView
        if (v1 == null) goto L_01e2;
        com.hihidev.dev.MainActivity$BigStartButtonView.invalidate(v1);
        return;
        return;
    }

    private void updateGameIconDrawable() {
        v0 = 821;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void updateGameSelectorUI() {
        v2 = this;
        v0 = v2.tvSelectedGameName; // android.widget.TextView
        if (v0 == null) goto L_001a;
        // direct: com.hihidev.dev.MainActivity.getSelectedGameDisplayName -> java.lang.String
        result = com.hihidev.dev.MainActivity.getSelectedGameDisplayName(v2);
        v1 = result;
        android.widget.TextView.setText(v0, v1);
        com.hihidev.dev.MainActivity.updateGameIconDrawable(v2);
        return;
    }

    private void updateHardwareStatsUI(int p0, float p1, long p2) {
        v0 = 826;
        noxid.fox.sckit.VMPPBridge.i_IFJ_V(v0, this, p0, p1, p2, v5);
        return;
    }

    private void updatePermissionButtonState(android.widget.TextView p0, boolean p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        if (v11 != null) goto L_0012;
        return;
        v0 = 16;
        v1 = 8.0f; // 0x41000000
        v2 = "#4D";
        v3 = 1.0f; // 0x3f800000
        v4 = "#1A";
        v5 = "";
        v6 = "#";
        if (v12 == null) goto L_00fe;
        v7 = "Đã C";
        android.widget.TextView.setText(v11, v7);
        v7 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v8 = result;
        android.widget.TextView.setTextColor(v11, v8);
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v4);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v7, v6, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v4 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v4);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v3);
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v7, v6, v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v2 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v8, v3, v2);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v1);
        v1 = result;
        v1 = (float) v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        if (v1 < v0) goto L_00f4;
        android.widget.TextView.setBackground(v11, v8);
        goto L_00fa;
        android.widget.TextView.setBackgroundDrawable(v11, v8);
        goto L_01c0;
        v7 = "Cấp Quy";
        android.widget.TextView.setText(v11, v7);
        v7 = "#FF3D71";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v8 = result;
        android.widget.TextView.setTextColor(v11, v8);
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v4);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v7, v6, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v4 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v4);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v3);
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v7, v6, v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v2 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v8, v3, v2);
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v10, v1);
        v1 = result;
        v1 = (float) v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        if (v1 < v0) goto L_01ba;
        android.widget.TextView.setBackground(v11, v8);
        goto L_01c0;
        android.widget.TextView.setBackgroundDrawable(v11, v8);
        return;
    }

    private void updatePingStats(int p0) {
        v0 = 834;
        noxid.fox.sckit.VMPPBridge.i_I_V(v0, this, p0);
        return;
    }

    private void updateServerStatusCard(java.lang.String p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v1.tvServerStatusCard; // android.widget.TextView
        if (v0 != null) goto L_001a;
        return;
        android.widget.TextView.setText(v0, v2);
        v0 = v1.tvServerStatusCard; // android.widget.TextView
        android.widget.TextView.setTextColor(v0, v3);
        goto L_0030;
        v0 = exception;
        return;
    }

    private void updateToggleState(android.widget.LinearLayout p0, android.view.View p1, boolean p2, boolean p3, boolean p4, java.lang.String p5) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v14 = p5;
        if (v9 == null) goto L_002e;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v11);
        v0 = result;
        android.widget.LinearLayout.setTag(v9, v0);
        // virtual: android.widget.LinearLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.LinearLayout.getLayoutParams(v9);
        v0 = result;
        v0 = v0.width; // int
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v1 = result;
        v1 = v1.width; // int
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        if (v11 == null) goto L_0066;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v3);
        goto L_007a;
        v3 = "#1A242D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v3);
        v3 = 20.0f; // 0x41a00000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v3);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_00a4;
        android.widget.LinearLayout.setBackground(v9, v2);
        goto L_00aa;
        android.widget.LinearLayout.setBackgroundDrawable(v9, v2);
        v3 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.MainActivity.dpToPx -> int
        result = com.hihidev.dev.MainActivity.dpToPx(v8, v3);
        v4 = result;
        v4 = (float) v4;
        if (v11 == null) goto L_00cc;
        v5 = v0 - v1;
        v5 = (float) v5;
        v3 = v3 * v4;
        v5 -= v3;
        goto L_00ce;
        v5 = v4;
        v3 = v5;
        if (v13 == null) goto L_0118;
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 12;
        if (v5 < v6) goto L_0118;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v10);
        v5 = result;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v5, v3);
        v5 = result;
        v6 = 250L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v5, v6, v7);
        v5 = result;
        v6 = new android.view.animation.AccelerateDecelerateInterpolator();
        v6 = /* new android.view.animation.AccelerateDecelerateInterpolator(); */ android.view.animation.AccelerateDecelerateInterpolator.<init>(v6);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v5, v6);
        v5 = result;
        android.view.ViewPropertyAnimator.start(v5);
        goto L_0150;
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 11;
        if (v5 < v6) goto L_012e;
        android.view.View.setTranslationX(v10, v3);
        goto L_0150;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v5 = result;
        v5 = (android.widget.LinearLayout$LayoutParams) v0;
        v6 = (int) v3;
        v7 = 0;
        android.widget.LinearLayout$LayoutParams.setMargins(v5, v6, v7, v7, v7);
        android.view.View.setLayoutParams(v10, v5);
        android.view.View.requestLayout(v10);
        return;
    }

    protected void method_45437() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        android.app.Activity.onActivityResult(v2, v3, v4, v5);
        v0 = 0;
        v2.waiting = v0; // boolean
        v0 = 1001;
        v1 = 1002;
        if (v3 == v1) goto L_002c;
        if (v3 != v0) goto L_0068;
        com.hihidev.dev.MainActivity.refreshPermissionStates(v2);
        if (v3 != v0) goto L_0046;
        v0 = -1;
        if (v4 != v0) goto L_0046;
        com.hihidev.dev.MainActivity.startEngine(v2);
        goto L_0068;
        if (v3 != v1) goto L_0068;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0062;
        // static: android.provider.Settings.canDrawOverlays -> boolean
        result = android.provider.Settings.canDrawOverlays(v2);
        v0 = result;
        if (v0 == null) goto L_0068;
        com.hihidev.dev.MainActivity.checkVpn(v2);
        return;
    }

    public void method_45438() {
        v0 = 837;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    public void method_45439() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_45440() {
        v0 = 840;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        local.telegram.Gate.show(this);
        return;
    }

    protected void method_45441() {
        v1 = this;
        android.app.Activity.onDestroy(v1);
        v0 = v1.particleView; // com.hihidev.dev.CyberParticleView
        if (v0 == null) goto L_0018;
        com.hihidev.dev.CyberParticleView.pause(v0);
        v0 = v1.mainVideoController; // com.hihidev.dev.VideoHelper$VideoPlayerController
        if (v0 == null) goto L_0026;
        com.hihidev.dev.VideoHelper$VideoPlayerController.release(v0);
        v0 = v1.batteryReceiver; // android.content.BroadcastReceiver
        com.hihidev.dev.MainActivity.unregisterReceiver(v1, v0);
        goto L_0036;
        v0 = exception;
        v0 = v1.vpnStateReceiver; // android.content.BroadcastReceiver
        com.hihidev.dev.MainActivity.unregisterReceiver(v1, v0);
        goto L_0046;
        v0 = exception;
        com.hihidev.dev.MainActivity.cancelVpnStartTimeout(v1);
        com.hihidev.dev.MainActivity.stopHardwareMonitor(v1);
        com.hihidev.dev.MainActivity.stopPeriodicStatusCheck(v1);
        com.hihidev.dev.MainActivity.stopIntegrityWatchdog(v1);
        v0 = v1.engineOn; // boolean
        if (v0 == null) goto L_006c;
        com.hihidev.dev.MainActivity.stopEngine(v1);
        return;
    }

    protected void method_45442() {
        v1 = this;
        android.app.Activity.onPause(v1);
        v0 = v1.particleView; // com.hihidev.dev.CyberParticleView
        if (v0 == null) goto L_0018;
        com.hihidev.dev.CyberParticleView.pause(v0);
        v0 = v1.mainVideoController; // com.hihidev.dev.VideoHelper$VideoPlayerController
        if (v0 == null) goto L_0026;
        com.hihidev.dev.VideoHelper$VideoPlayerController.onPause(v0);
        com.hihidev.dev.MainActivity.stopHardwareMonitor(v1);
        return;
    }

    public void method_45443() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        android.app.Activity.onRequestPermissionsResult(v1, v2, v3, v4);
        v0 = 101;
        if (v2 != v0) goto L_0050;
        v0 = v4.length;
        if (v0 <= 0) goto L_0044;
        v0 = 0;
        v0 = v0[v4];
        if (v0 != null) goto L_0044;
        v0 = "Đã cấp quyền th�";
        com.hihidev.dev.MainActivity.toast(v1, v0);
        com.hihidev.dev.MainActivity.refreshPermissionStates(v1);
        goto L_0050;
        v0 = "Cần cấp quyền thông báo để nh�";
        com.hihidev.dev.MainActivity.toast(v1, v0);
        return;
    }

    protected void method_45444() {
        v2 = this;
        android.app.Activity.onResume(v2);
        v0 = v2.particleView; // com.hihidev.dev.CyberParticleView
        if (v0 == null) goto L_0018;
        com.hihidev.dev.CyberParticleView.resume(v0);
        v0 = v2.mainVideoController; // com.hihidev.dev.VideoHelper$VideoPlayerController
        if (v0 == null) goto L_0026;
        com.hihidev.dev.VideoHelper$VideoPlayerController.onResume(v0);
        // static: com.hihidev.dev.security.KimQuynh.checkLogin -> boolean
        result = com.hihidev.dev.security.KimQuynh.checkLogin(v2);
        v0 = result;
        if (v0 != null) goto L_004e;
        v0 = v2.engineOn; // boolean
        if (v0 == null) goto L_0046;
        com.hihidev.dev.MainActivity.stopEngine(v2);
        goto L_0046;
        v0 = exception;
        com.hihidev.dev.MainActivity.redirectToLoginFromGate(v2);
        return;
        v0 = 0;
        v2.waiting = v0; // boolean
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v0 = result;
        v2.resumeTime = v0; // long
        com.hihidev.dev.MainActivity.refreshPermissionStates(v2);
        com.hihidev.dev.MainActivity.loadHardwareStatsInstantly(v2);
        com.hihidev.dev.MainActivity.stopHardwareMonitor(v2);
        com.hihidev.dev.MainActivity.startHardwareMonitor(v2);
        return;
    }

}
