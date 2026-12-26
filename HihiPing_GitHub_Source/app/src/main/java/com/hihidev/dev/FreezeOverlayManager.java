package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/FreezeOverlayManager;
public final class FreezeOverlayManager {

    // --- Static Fields ---
    private static volatile boolean enabled;

    private void FreezeOverlayManager() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void initialize(android.content.Context p0) {
        v0 = p0;
        return;
    }

    public static boolean isEnabled() {
        v0 = com.hihidev.dev.FreezeOverlayManager.enabled; // static boolean
        return v0;
    }

    public static boolean isOverlayRequired() {
        v0 = 0;
        return v0;
    }

    public static void refreshPermission() {
        return;
    }

    public static void setEnabled(boolean p0) {
        v1 = p0;
        com.hihidev.dev.FreezeOverlayManager.enabled = v1; // static boolean
        com.hihidev.dev.FreezeController.setManualFreeze(v1);
        v0 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        if (v0 == null) goto L_001c;
        com.hihidev.dev.MyVpnService.setFreezeState(v0, v1);
        return;
    }

    public static void startCapture(android.content.Context p0) {
        v0 = p0;
        return;
    }

    public static void stopCapture() {
        v0 = 0;
        com.hihidev.dev.FreezeOverlayManager.enabled = v0; // static boolean
        com.hihidev.dev.FreezeController.setManualFreeze(v0);
        v1 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        if (v1 == null) goto L_001a;
        com.hihidev.dev.MyVpnService.setFreezeState(v1, v0);
        return;
    }

}
