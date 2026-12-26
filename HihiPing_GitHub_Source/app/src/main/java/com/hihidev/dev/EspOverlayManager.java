package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/EspOverlayManager;
public final class EspOverlayManager {

    // --- Static Fields ---
    private static final android.os.Handler MAIN;
    private static android.content.Context applicationContext;
    private static volatile boolean captureActive;
    private static final java.util.concurrent.atomic.AtomicLong downlinkPackets;
    private static volatile boolean espEnabled;
    private static volatile boolean hudAvailable;
    private static com.hihidev.dev.EspOverlayView overlayView;
    private static volatile boolean radarEnabled;
    private static volatile int radarScale;
    private static final java.util.concurrent.atomic.AtomicLong uplinkPackets;
    private static android.view.WindowManager windowManager;

    static {
        v0 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v1 = result;
        v0 = /* new android.os.Handler(v1); */ android.os.Handler.<init>(v0, v1);
        com.hihidev.dev.EspOverlayManager.MAIN = v0; // static android.os.Handler
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.EspOverlayManager.uplinkPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.EspOverlayManager.downlinkPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = 0;
        com.hihidev.dev.EspOverlayManager.radarEnabled = v0; // static boolean
        v0 = 100;
        com.hihidev.dev.EspOverlayManager.radarScale = v0; // static int
        return;
    }

    private void EspOverlayManager() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void ensureOverlay() {
        v0 = com.hihidev.dev.EspOverlayManager.overlayView; // static com.hihidev.dev.EspOverlayView
        if (v0 == null) goto L_0014;
        // virtual: com.hihidev.dev.EspOverlayView.isAttachedToWindow -> boolean
        result = com.hihidev.dev.EspOverlayView.isAttachedToWindow(v0);
        v1 = result;
        if (v1 != null) goto L_00e0;
        v1 = com.hihidev.dev.EspOverlayManager.applicationContext; // static android.content.Context
        v2 = v1;
        if (v1 == null) goto L_00e0;
        // static: android.provider.Settings.canDrawOverlays -> boolean
        result = android.provider.Settings.canDrawOverlays(v2);
        v1 = result;
        if (v1 == null) goto L_00e0;
        com.hihidev.dev.EspOverlayManager.removeOverlay();
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v1);
        v1 = result;
        v1 = (android.view.WindowManager) v0;
        if (v1 != null) goto L_0048;
        return;
        v3 = new com.hihidev.dev.EspOverlayView();
        v3 = /* new com.hihidev.dev.EspOverlayView(v2); */ com.hihidev.dev.EspOverlayView.<init>(v3, v2);
        v10 = 16778008;
        v11 = new android.view.WindowManager$LayoutParams();
        v5 = -1;
        v6 = -1;
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v7 = 26;
        if (v4 < v7) goto L_0078;
        v4 = 2038;
        v7 = 2038;
        goto L_0080;
        v4 = 2002;
        v7 = 2002;
        v9 = -3;
        v4 = v11;
        v8 = v10;
        android.view.WindowManager$LayoutParams.<init>(v4, v5, v6, v7, v8, v9);
        v4 = v11;
        v5 = 8388659;
        v4.gravity = v5; // int
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 28;
        if (v5 < v6) goto L_00aa;
        v5 = 1;
        v4.layoutInDisplayCutoutMode = v5; // int
        android.view.WindowManager.addView(v1, v3, v4);
        com.hihidev.dev.EspOverlayManager.windowManager = v1; // static android.view.WindowManager
        com.hihidev.dev.EspOverlayManager.overlayView = v3; // static com.hihidev.dev.EspOverlayView
        v5 = "ESP/Radar application overlay attached";
        com.hihidev.dev.NetworkLog.state(v5);
        goto L_00e0;
        v1 = exception;
        v3 = 0;
        com.hihidev.dev.EspOverlayManager.windowManager = v3; // static android.view.WindowManager
        com.hihidev.dev.EspOverlayManager.overlayView = v3; // static com.hihidev.dev.EspOverlayView
        v3 = "ESP/Radar application overlay attach failed";
        com.hihidev.dev.NetworkLog.error(v3, v1);
        return;
    }

    public static int getRadarScale() {
        v0 = com.hihidev.dev.EspOverlayManager.radarScale; // static int
        return v0;
    }

    public static java.lang.String getStatus() {
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "�";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.EspOverlayManager.uplinkPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1, v2);
        v1 = " �";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.EspOverlayManager.downlinkPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1, v2);
        v1 = " · radar";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.EspOverlayManager.radarEnabled; // static boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " · esp";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.EspOverlayManager.espEnabled; // static boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " · targets";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        // virtual: com.hihidev.dev.EspEntityStore.entityCount -> int
        result = com.hihidev.dev.EspEntityStore.entityCount(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " ·";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.EspOverlayManager.radarScale; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "%";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: com.hihidev.dev.EspOverlayManager.isHudAvailable -> boolean
        result = com.hihidev.dev.EspOverlayManager.isHudAvailable();
        v1 = result;
        if (v1 == null) goto L_00c8;
        v1 = " · HU";
        goto L_00ce;
        v1 = " · cần quyền cửa";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    public static void initialize(android.content.Context p0) {
        v1 = p0;
        if (v1 != null) goto L_000a;
        return;
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v1);
        v0 = result;
        com.hihidev.dev.EspOverlayManager.applicationContext = v0; // static android.content.Context
        com.hihidev.dev.EspOverlayManager.refreshPermission();
        return;
    }

    public static boolean isAnyVisualEnabled() {
        v0 = com.hihidev.dev.MyVpnService.isVpnRunning; // static boolean
        if (v0 == null) goto L_001e;
        v0 = com.hihidev.dev.EspOverlayManager.radarEnabled; // static boolean
        if (v0 != null) goto L_0018;
        v0 = com.hihidev.dev.EspOverlayManager.espEnabled; // static boolean
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public static boolean isEspEnabled() {
        v0 = com.hihidev.dev.EspOverlayManager.espEnabled; // static boolean
        return v0;
    }

    public static boolean isHudAvailable() {
        v0 = com.hihidev.dev.EspOverlayManager.applicationContext; // static android.content.Context
        if (v0 == null) goto L_001a;
        // static: android.provider.Settings.canDrawOverlays -> boolean
        result = android.provider.Settings.canDrawOverlays(v0);
        v1 = result;
        if (v1 == null) goto L_001a;
        v1 = 1;
        goto L_001c;
        v1 = 0;
        return v1;
    }

    public static boolean isRadarEnabled() {
        v0 = 0;
        return v0;
    }

    static void lambda$refreshVisibility$1() {
        v0 = com.hihidev.dev.EspOverlayManager.applicationContext; // static android.content.Context
        if (v0 == null) goto L_001a;
        // static: android.provider.Settings.canDrawOverlays -> boolean
        result = android.provider.Settings.canDrawOverlays(v0);
        v1 = result;
        if (v1 == null) goto L_001a;
        v1 = 1;
        goto L_001c;
        v1 = 0;
        com.hihidev.dev.EspOverlayManager.hudAvailable = v1; // static boolean
        // static: com.hihidev.dev.EspOverlayManager.isAnyVisualEnabled -> boolean
        result = com.hihidev.dev.EspOverlayManager.isAnyVisualEnabled();
        v1 = result;
        if (v1 == null) goto L_003e;
        v1 = com.hihidev.dev.EspOverlayManager.hudAvailable; // static boolean
        if (v1 == null) goto L_003e;
        com.hihidev.dev.EspOverlayManager.ensureOverlay();
        goto L_0044;
        com.hihidev.dev.EspOverlayManager.removeOverlay();
        return;
    }

    static void lambda$setRadarScale$0() {
        v0 = com.hihidev.dev.EspOverlayManager.overlayView; // static com.hihidev.dev.EspOverlayView
        if (v0 == null) goto L_000e;
        com.hihidev.dev.EspOverlayView.invalidate(v0);
        return;
    }

    public static void recordPacket(boolean p0) {
        v1 = p0;
        if (v1 == null) goto L_0010;
        v0 = com.hihidev.dev.EspOverlayManager.downlinkPackets; // static java.util.concurrent.atomic.AtomicLong
        goto L_0014;
        v0 = com.hihidev.dev.EspOverlayManager.uplinkPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v0);
        return;
    }

    public static void refreshPermission() {
        v0 = com.hihidev.dev.EspOverlayManager.applicationContext; // static android.content.Context
        if (v0 == null) goto L_001a;
        // static: android.provider.Settings.canDrawOverlays -> boolean
        result = android.provider.Settings.canDrawOverlays(v0);
        v1 = result;
        if (v1 == null) goto L_001a;
        v1 = 1;
        goto L_001c;
        v1 = 0;
        com.hihidev.dev.EspOverlayManager.hudAvailable = v1; // static boolean
        com.hihidev.dev.EspOverlayManager.refreshVisibility();
        return;
    }

    private static void refreshVisibility() {
        v0 = 147;
        noxid.fox.sckit.VMPPBridge.s__V(v0);
        return;
    }

    public static void removeOverlay() {
        v0 = com.hihidev.dev.EspOverlayManager.overlayView; // static com.hihidev.dev.EspOverlayView
        v1 = com.hihidev.dev.EspOverlayManager.windowManager; // static android.view.WindowManager
        v2 = 0;
        com.hihidev.dev.EspOverlayManager.overlayView = v2; // static com.hihidev.dev.EspOverlayView
        com.hihidev.dev.EspOverlayManager.windowManager = v2; // static android.view.WindowManager
        if (v0 == null) goto L_0038;
        if (v1 != null) goto L_001e;
        goto L_0038;
        android.view.WindowManager.removeViewImmediate(v1, v0);
        goto L_002a;
        v2 = exception;
        v2 = "ESP/Radar application overlay detached";
        com.hihidev.dev.NetworkLog.state(v2);
        return;
        return;
    }

    public static void reset() {
        v0 = com.hihidev.dev.EspOverlayManager.uplinkPackets; // static java.util.concurrent.atomic.AtomicLong
        v1 = 0L;
        java.util.concurrent.atomic.AtomicLong.set(v0, v1, v2);
        v0 = com.hihidev.dev.EspOverlayManager.downlinkPackets; // static java.util.concurrent.atomic.AtomicLong
        java.util.concurrent.atomic.AtomicLong.set(v0, v1, v2);
        return;
    }

    public static void setEspEnabled(boolean p0) {
        v1 = p0;
        com.hihidev.dev.EspOverlayManager.espEnabled = v1; // static boolean
        if (v1 == null) goto L_0012;
        v0 = 1;
        com.hihidev.dev.EspOverlayManager.captureActive = v0; // static boolean
        com.hihidev.dev.EspOverlayManager.refreshVisibility();
        return;
    }

    public static void setRadarEnabled(boolean p0) {
        v1 = p0;
        v0 = 0;
        com.hihidev.dev.EspOverlayManager.radarEnabled = v0; // static boolean
        com.hihidev.dev.EspOverlayManager.refreshVisibility();
        return;
    }

    public static void setRadarScale(int p0) {
        v0 = 150;
        noxid.fox.sckit.VMPPBridge.s_I_V(v0, p0);
        return;
    }

    public static void startCapture(android.content.Context p0) {
        v1 = p0;
        com.hihidev.dev.EspOverlayManager.initialize(v1);
        v0 = 1;
        com.hihidev.dev.EspOverlayManager.captureActive = v0; // static boolean
        com.hihidev.dev.EspOverlayManager.refreshVisibility();
        return;
    }

    public static void stopCapture() {
        v0 = 152;
        noxid.fox.sckit.VMPPBridge.s__V(v0);
        return;
    }

}
