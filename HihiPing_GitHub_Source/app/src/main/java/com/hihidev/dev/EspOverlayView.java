package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/EspOverlayView;
public final class EspOverlayView extends android.view.View implements android.view.Choreographer$FrameCallback {


    // --- Instance Fields ---
    private boolean attached;
    private final float density;
    private final android.graphics.Paint enemyBorderPaint;
    private final android.graphics.Paint enemyPaint;
    private final android.graphics.Paint espFillPaint;
    private final android.graphics.Paint espLinePaint;
    private boolean framePosted;
    private final android.graphics.Paint gridPaint;
    private final android.graphics.Paint hpPaint;
    private final android.graphics.Paint infoTextPaint;
    private com.hihidev.dev.EspEntityStore$Entity lastKnownLocalPlayer;
    private final android.graphics.Paint localPaint;
    private final android.graphics.Path path;
    private final android.graphics.Paint radarFill;
    private final android.graphics.RectF rect;
    private final float[] renderBuf;
    private final android.util.SparseArray smoothCache;
    private float smoothLocalY;
    private final android.graphics.Paint snapLinePaint;
    private final android.graphics.Paint textPaint;

    public void EspOverlayView(android.content.Context p0) {
        v16 = this;
        v17 = p0;
        v0 = v16;
        android.view.View.<init>(v16, v17);
        v1 = 0;
        v0.lastKnownLocalPlayer = v1; // com.hihidev.dev.EspEntityStore$Entity
        v2 = 512;
        v2 = new float[v2];
        v0.renderBuf = v2; // float[]
        v2 = new android.util.SparseArray();
        v2 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v2);
        v0.smoothCache = v2; // android.util.SparseArray
        v2 = nanf; // 0x7fc00000
        v0.smoothLocalY = v2; // float
        result = com.hihidev.dev.EspOverlayView.getResources(v16); // android.content.res.Resources
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v0.density = v2; // float
        v2 = new android.graphics.RectF();
        v2 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v2);
        v0.rect = v2; // android.graphics.RectF
        v2 = new android.graphics.Path();
        v2 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v2);
        v0.path = v2; // android.graphics.Path
        v2 = new android.graphics.Paint();
        v3 = 1;
        v2 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v2, v3);
        v0.radarFill = v2; // android.graphics.Paint
        v4 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v2, v4);
        v4 = 120;
        v5 = 10;
        v6 = 15;
        v7 = 30;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v4, v5, v6, v7);
        v4 = result;
        android.graphics.Paint.setColor(v2, v4);
        v4 = new android.graphics.Paint();
        v4 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v4, v3);
        v0.gridPaint = v4; // android.graphics.Paint
        v5 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v4, v5);
        v5 = 1060320051;
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v5);
        v5 = result;
        android.graphics.Paint.setStrokeWidth(v4, v5);
        v5 = 90;
        v6 = 56;
        v7 = 189;
        v8 = 248;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v5, v6, v7, v8);
        v5 = result;
        android.graphics.Paint.setColor(v4, v5);
        v5 = new android.graphics.Paint();
        v5 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v5, v3);
        v0.enemyPaint = v5; // android.graphics.Paint
        v9 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v5, v9);
        v9 = 255;
        v10 = 36;
        // static: android.graphics.Color.rgb -> int
        result = android.graphics.Color.rgb(v9, v10, v10);
        v10 = result;
        android.graphics.Paint.setColor(v5, v10);
        v10 = new android.graphics.Paint();
        v10 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v10, v3);
        v0.enemyBorderPaint = v10; // android.graphics.Paint
        v11 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v10, v11);
        v11 = 1067030938;
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v11);
        v12 = result;
        android.graphics.Paint.setStrokeWidth(v10, v12);
        v12 = -1;
        android.graphics.Paint.setColor(v10, v12);
        v13 = new android.graphics.Paint();
        v13 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v13, v3);
        v0.localPaint = v13; // android.graphics.Paint
        v14 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v13, v14);
        // static: android.graphics.Color.rgb -> int
        result = android.graphics.Color.rgb(v6, v7, v8);
        v6 = result;
        android.graphics.Paint.setColor(v13, v6);
        v6 = new android.graphics.Paint();
        v6 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v6, v3);
        v0.textPaint = v6; // android.graphics.Paint
        android.graphics.Paint.setColor(v6, v12);
        v7 = 10.5f; // 0x41280000
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v7);
        v7 = result;
        android.graphics.Paint.setTextSize(v6, v7);
        v7 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        // virtual: android.graphics.Paint.setTypeface -> android.graphics.Typeface
        result = android.graphics.Paint.setTypeface(v6, v7);
        v7 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v7);
        v7 = result;
        v8 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v8);
        v12 = result;
        v14 = 0;
        v15 = -1.7014118346046923e+38f; // 0xff000000
        android.graphics.Paint.setShadowLayer(v6, v7, v14, v12, v15);
        v7 = new android.graphics.Paint();
        v7 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v7, v3);
        v0.infoTextPaint = v7; // android.graphics.Paint
        v12 = 175;
        v15 = 240;
        v1 = 245;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v12, v15, v1, v9);
        v1 = result;
        android.graphics.Paint.setColor(v7, v1);
        v1 = 8.5f; // 0x41080000
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v1);
        v1 = result;
        android.graphics.Paint.setTextSize(v7, v1);
        v1 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        // virtual: android.graphics.Paint.setTypeface -> android.graphics.Typeface
        result = android.graphics.Paint.setTypeface(v7, v1);
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v11);
        v1 = result;
        v11 = 1061997773;
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v11);
        v11 = result;
        v12 = 180;
        v15 = 0;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v12, v15, v15, v15);
        v12 = result;
        android.graphics.Paint.setShadowLayer(v7, v1, v14, v11, v12);
        v1 = new android.graphics.Paint();
        v1 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v1, v3);
        v0.espLinePaint = v1; // android.graphics.Paint
        v11 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v1, v11);
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v8);
        v11 = result;
        android.graphics.Paint.setStrokeWidth(v1, v11);
        v11 = 80;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v11, v9, v9, v9);
        v11 = result;
        android.graphics.Paint.setColor(v1, v11);
        v11 = new android.graphics.Paint();
        v11 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v11, v3);
        v0.snapLinePaint = v11; // android.graphics.Paint
        v12 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v11, v12);
        // direct: com.hihidev.dev.EspOverlayView.dp -> float
        result = com.hihidev.dev.EspOverlayView.dp(v0, v8);
        v8 = result;
        android.graphics.Paint.setStrokeWidth(v11, v8);
        v8 = 75;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v8, v9, v9, v9);
        v8 = result;
        android.graphics.Paint.setColor(v11, v8);
        v8 = new android.graphics.Paint();
        v8 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v8, v3);
        v0.hpPaint = v8; // android.graphics.Paint
        v12 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v8, v12);
        v12 = new android.graphics.Paint();
        v12 = /* new android.graphics.Paint(v3); */ android.graphics.Paint.<init>(v12, v3);
        v3 = v12;
        v0.espFillPaint = v3; // android.graphics.Paint
        v12 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v3, v12);
        v12 = 12;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v12, v9, v9, v9);
        v9 = result;
        android.graphics.Paint.setColor(v3, v9);
        com.hihidev.dev.EspOverlayView.setWillNotDraw(v0, v15);
        com.hihidev.dev.EspOverlayView.setClickable(v0, v15);
        com.hihidev.dev.EspOverlayView.setFocusable(v0, v15);
        v9 = 2;
        com.hihidev.dev.EspOverlayView.setImportantForAccessibility(v0, v9);
        v12 = 0;
        com.hihidev.dev.EspOverlayView.setLayerType(v0, v9, v12);
        return;
    }

    private static float clamp(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v1);
        v0 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v2, v0);
        v0 = result;
        return v0;
    }

    private void cleanupCache(long p0) {
        v7 = this;
        v8 = v0;
        v0 = v7.smoothCache; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_0066;
        v0 = v7.smoothCache; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0066;
        v1 = v7.smoothCache; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        v1 = (com.hihidev.dev.EspOverlayView$SmoothEntity) v0;
        if (v1 == null) goto L_005e;
        v2 = v1.lastSeen; // long
        v2 = v8 - v2;
        v4 = 800L;
        v6 = cmp-long(v2, v4);
        if (v6 <= 0) goto L_005e;
        v2 = v7.smoothCache; // android.util.SparseArray
        android.util.SparseArray.removeAt(v2, v0);
        v0 = v0 + -1;
        goto L_0028;
        return;
    }

    private float dp(float p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.density; // float
        v0 = v0 * v2;
        return v0;
    }

    private void drawEsp(android.graphics.Canvas p0, com.hihidev.dev.EspEntityStore$Snapshot p1) {
        v0 = 154;
        noxid.fox.sckit.VMPPBridge.i_LL_V(v0, this, p0, p1);
        return;
    }

    private void drawRadar(android.graphics.Canvas p0, com.hihidev.dev.EspEntityStore$Snapshot p1) {
        v0 = 179;
        noxid.fox.sckit.VMPPBridge.i_LL_V(v0, this, p0, p1);
        return;
    }

    public static void hideOverlay(android.content.Context p0) {
        v1 = p0;
        v0 = 0;
        com.hihidev.dev.EspOverlayManager.setEspEnabled(v0);
        return;
    }

    private float[] project(com.hihidev.dev.EspEntityStore$Snapshot p0, com.hihidev.dev.EspEntityStore$Entity p1, float p2, float p3, float p4) {
        v0 = 178;
        result = noxid.fox.sckit.VMPPBridge.i_LLFFF_L(v0, this, p0, p1, p2, p3, p4); // java.lang.Object
        v0 = result;
        v0 = (float[]) v0;
        return v0;
    }

    private void scheduleFrame() {
        v0 = 185;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    public static void showOverlay(android.content.Context p0) {
        v1 = p0;
        com.hihidev.dev.EspOverlayManager.startCapture(v1);
        v0 = 1;
        com.hihidev.dev.EspOverlayManager.setEspEnabled(v0);
        return;
    }

    public void method_43554() {
        v0 = 188;
        noxid.fox.sckit.VMPPBridge.i_J_V(v0, this, v2, v3);
        return;
    }

    protected void method_43562() {
        v1 = this;
        android.view.View.onAttachedToWindow(v1);
        v0 = 1;
        v1.attached = v0; // boolean
        com.hihidev.dev.EspOverlayView.scheduleFrame(v1);
        return;
    }

    protected void method_43563() {
        v1 = this;
        v0 = 0;
        v1.attached = v0; // boolean
        v1.framePosted = v0; // boolean
        // static: android.view.Choreographer.getInstance -> android.view.Choreographer
        result = android.view.Choreographer.getInstance();
        v0 = result;
        android.view.Choreographer.removeFrameCallback(v0, v1);
        android.view.View.onDetachedFromWindow(v1);
        return;
    }

    protected void method_43564() {
        v10 = this;
        v11 = v16;
        android.view.View.onDraw(v10, v11);
        v0 = com.hihidev.dev.MyVpnService.isVpnRunning; // static boolean
        if (v0 != null) goto L_0018;
        return;
        // static: com.hihidev.dev.NativeBridge.getEspSnapshotSafe -> float[]
        result = com.hihidev.dev.NativeBridge.getEspSnapshotSafe();
        v0 = result;
        // static: com.hihidev.dev.EspEntityStore.fromNativeSnapshot -> com.hihidev.dev.EspEntityStore$Snapshot
        result = com.hihidev.dev.EspEntityStore.fromNativeSnapshot(v0);
        v0 = result;
        v1 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        // virtual: com.hihidev.dev.EspEntityStore.snapshot -> com.hihidev.dev.EspEntityStore$Snapshot
        result = com.hihidev.dev.EspEntityStore.snapshot(v1);
        v1 = result;
        if (v0 == null) goto L_008a;
        v2 = v0.entities; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v2);
        v2 = result;
        if (v2 == null) goto L_004c;
        goto L_008a;
        v2 = v0.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v2 != null) goto L_00aa;
        if (v1 == null) goto L_00aa;
        v2 = v1.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v2 == null) goto L_00aa;
        v2 = new com.hihidev.dev.EspEntityStore$Snapshot();
        v4 = v1.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        v5 = v0.entities; // java.util.List
        v6 = v0.yawRadians; // float
        v7 = v0.directionX; // float
        v8 = v0.directionY; // float
        v9 = v0.directionZ; // float
        v3 = v2;
        com.hihidev.dev.EspEntityStore$Snapshot.<init>(v3, v4, v5, v6, v7, v8, v9);
        v0 = v2;
        goto L_00aa;
        if (v1 == null) goto L_00a4;
        v2 = v1.entities; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v2);
        v2 = result;
        if (v2 != null) goto L_00a4;
        v0 = v1;
        goto L_00aa;
        if (v0 != null) goto L_00aa;
        v0 = v1;
        // static: com.hihidev.dev.EspOverlayManager.isEspEnabled -> boolean
        result = com.hihidev.dev.EspOverlayManager.isEspEnabled();
        v2 = result;
        if (v2 == null) goto L_00bc;
        com.hihidev.dev.EspOverlayView.drawEsp(v10, v11, v0);
        return;
    }

}
