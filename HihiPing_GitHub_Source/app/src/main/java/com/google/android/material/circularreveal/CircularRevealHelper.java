package com.google.android.material.circularreveal;

// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealHelper;
public class CircularRevealHelper {

    // --- Static Fields ---
    public static final int BITMAP_SHADER;
    public static final int CLIP_PATH;
    private static final boolean DEBUG;
    public static final int REVEAL_ANIMATOR;
    public static final int STRATEGY;

    // --- Instance Fields ---
    private boolean buildingCircularRevealCache;
    private android.graphics.Paint debugPaint;
    private final com.google.android.material.circularreveal.CircularRevealHelper$Delegate delegate;
    private boolean hasCircularRevealCache;
    private android.graphics.drawable.Drawable overlayDrawable;
    private com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo;
    private final android.graphics.Paint revealPaint;
    private final android.graphics.Path revealPath;
    private final android.graphics.Paint scrimPaint;
    private final android.view.View view;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0016;
        v0 = 2;
        com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY = v0; // static int
        goto L_0032;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_002c;
        v0 = 1;
        com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY = v0; // static int
        goto L_0032;
        v0 = 0;
        com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY = v0; // static int
        return;
    }

    public void CircularRevealHelper(com.google.android.material.circularreveal.CircularRevealHelper$Delegate p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v3.delegate = v4; // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
        v0 = v4;
        v0 = (android.view.View) v0;
        v3.view = v0; // android.view.View
        v1 = 0;
        android.view.View.setWillNotDraw(v0, v1);
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v3.revealPath = v0; // android.graphics.Path
        v0 = new android.graphics.Paint();
        v2 = 7;
        v0 = /* new android.graphics.Paint(v2); */ android.graphics.Paint.<init>(v0, v2);
        v3.revealPaint = v0; // android.graphics.Paint
        v0 = new android.graphics.Paint();
        v2 = 1;
        v0 = /* new android.graphics.Paint(v2); */ android.graphics.Paint.<init>(v0, v2);
        v3.scrimPaint = v0; // android.graphics.Paint
        android.graphics.Paint.setColor(v0, v1);
        return;
    }

    private void drawDebugCircle(android.graphics.Canvas p0, int p1, float p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = v4.debugPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v0, v6);
        v0 = v4.debugPaint; // android.graphics.Paint
        android.graphics.Paint.setStrokeWidth(v0, v7);
        v0 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v0 = v0.centerX; // float
        v1 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = v1.centerY; // float
        v2 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v2 = v2.radius; // float
        v3 = 2.0f; // 0x40000000
        v3 = v7 / v3;
        v2 -= v3;
        v3 = v4.debugPaint; // android.graphics.Paint
        android.graphics.Canvas.drawCircle(v5, v0, v1, v2, v3);
        return;
    }

    private void drawDebugMode(android.graphics.Canvas p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.delegate; // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate.actualDraw(v0, v5);
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim(v4);
        v0 = result;
        if (v0 == null) goto L_0040;
        v0 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v0 = v0.centerX; // float
        v1 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = v1.centerY; // float
        v2 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v2 = v2.radius; // float
        v3 = v4.scrimPaint; // android.graphics.Paint
        android.graphics.Canvas.drawCircle(v5, v0, v1, v2, v3);
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawCircularReveal -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawCircularReveal(v4);
        v0 = result;
        if (v0 == null) goto L_0068;
        v0 = -1.7014118346046923e+38f; // 0xff000000
        v1 = 10.0f; // 0x41200000
        com.google.android.material.circularreveal.CircularRevealHelper.drawDebugCircle(v4, v5, v0, v1);
        v0 = nanf; // 0xffff0000
        v1 = 5.0f; // 0x40a00000
        com.google.android.material.circularreveal.CircularRevealHelper.drawDebugCircle(v4, v5, v0, v1);
        com.google.android.material.circularreveal.CircularRevealHelper.drawOverlayDrawable(v4, v5);
        return;
    }

    private void drawOverlayDrawable(android.graphics.Canvas p0) {
        v5 = this;
        v6 = p0;
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawOverlayDrawable -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawOverlayDrawable(v5);
        v0 = result;
        if (v0 == null) goto L_006a;
        v0 = v5.overlayDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v0);
        v0 = result;
        v1 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = v1.centerX; // float
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v2 = result;
        v2 = (float) v2;
        v3 = 2.0f; // 0x40000000
        v2 /= v3;
        v1 -= v2;
        v2 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v2 = v2.centerY; // float
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v0);
        v4 = result;
        v4 = (float) v4;
        v4 /= v3;
        v2 -= v4;
        android.graphics.Canvas.translate(v6, v1, v2);
        v3 = v5.overlayDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v3, v6);
        v3 = -v1;
        v4 = -v2;
        android.graphics.Canvas.translate(v6, v3, v4);
        return;
    }

    private float getDistanceToFurthestCorner(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo p0) {
        v6 = this;
        v7 = p0;
        v0 = v7.centerX; // float
        v1 = v7.centerY; // float
        v2 = v6.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v2 = result;
        v4 = (float) v2;
        v2 = v6.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v2 = result;
        v5 = (float) v2;
        v2 = 0;
        v3 = 0;
        result = com.google.android.material.math.MathUtils.distanceToFurthestCorner(v0, v1, v2, v3, v4, v5); // float
        v0 = result;
        return v0;
    }

    private void invalidateRevealInfo() {
        v5 = this;
        v0 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY; // static int
        v1 = 1;
        if (v0 != v1) goto L_0042;
        v0 = v5.revealPath; // android.graphics.Path
        android.graphics.Path.rewind(v0);
        v0 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        if (v0 == null) goto L_0042;
        v1 = v5.revealPath; // android.graphics.Path
        v0 = v0.centerX; // float
        v2 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v2 = v2.centerY; // float
        v3 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v3 = v3.radius; // float
        v4 = android.graphics.Path$Direction.CW; // static android.graphics.Path$Direction
        android.graphics.Path.addCircle(v1, v0, v2, v3, v4);
        v0 = v5.view; // android.view.View
        android.view.View.invalidate(v0);
        return;
    }

    private boolean shouldDrawCircularReveal() {
        v4 = this;
        v0 = v4.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = 0;
        v2 = 1;
        if (v0 == null) goto L_0026;
        // virtual: com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.isInvalid -> boolean
        result = com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.isInvalid(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        goto L_0026;
        v0 = 0;
        goto L_0028;
        v0 = 1;
        v3 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY; // static int
        if (v3 != null) goto L_0040;
        if (v0 != null) goto L_003e;
        v3 = v4.hasCircularRevealCache; // boolean
        if (v3 == null) goto L_003e;
        v1 = 1;
        return v1;
        if (v0 != null) goto L_0046;
        v1 = 1;
        return v1;
    }

    private boolean shouldDrawOverlayDrawable() {
        v1 = this;
        v0 = v1.buildingCircularRevealCache; // boolean
        if (v0 != null) goto L_0022;
        v0 = v1.overlayDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v0 = v1.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private boolean shouldDrawScrim() {
        v1 = this;
        v0 = v1.buildingCircularRevealCache; // boolean
        if (v0 != null) goto L_002a;
        v0 = v1.scrimPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColor -> int
        result = android.graphics.Paint.getColor(v0);
        v0 = result;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    public void method_39819() {
        v7 = this;
        v0 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY; // static int
        if (v0 != null) goto L_00b2;
        v0 = 1;
        v7.buildingCircularRevealCache = v0; // boolean
        v1 = 0;
        v7.hasCircularRevealCache = v1; // boolean
        v2 = v7.view; // android.view.View
        android.view.View.buildDrawingCache(v2);
        v2 = v7.view; // android.view.View
        // virtual: android.view.View.getDrawingCache -> android.graphics.Bitmap
        result = android.view.View.getDrawingCache(v2);
        v2 = result;
        if (v2 != null) goto L_008a;
        v3 = v7.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v3);
        v3 = result;
        if (v3 == null) goto L_008a;
        v3 = v7.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v3);
        v3 = result;
        if (v3 == null) goto L_008a;
        v3 = v7.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v3);
        v3 = result;
        v4 = v7.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v4 = result;
        v5 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v3, v4, v5);
        v2 = result;
        v3 = new android.graphics.Canvas();
        v3 = /* new android.graphics.Canvas(v2); */ android.graphics.Canvas.<init>(v3, v2);
        v4 = v7.view; // android.view.View
        android.view.View.draw(v4, v3);
        if (v2 == null) goto L_00aa;
        v3 = v7.revealPaint; // android.graphics.Paint
        v4 = new android.graphics.BitmapShader();
        v5 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v6 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v4 = /* new android.graphics.BitmapShader(v2, v5, v6); */ android.graphics.BitmapShader.<init>(v4, v2, v5, v6);
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v3, v4);
        v7.buildingCircularRevealCache = v1; // boolean
        v7.hasCircularRevealCache = v0; // boolean
        return;
    }

    public void method_39820() {
        v2 = this;
        v0 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY; // static int
        if (v0 != null) goto L_0032;
        v0 = 0;
        v2.hasCircularRevealCache = v0; // boolean
        v0 = v2.view; // android.view.View
        android.view.View.destroyDrawingCache(v0);
        v0 = v2.revealPaint; // android.graphics.Paint
        v1 = 0;
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v0, v1);
        v0 = v2.view; // android.view.View
        android.view.View.invalidate(v0);
        return;
    }

    public void method_39821() {
        v8 = this;
        v9 = v14;
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawCircularReveal -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawCircularReveal(v8);
        v0 = result;
        if (v0 == null) goto L_0146;
        v0 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY; // static int
        switch (v0) { /* packed/sparse-switch */ }
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Unsupported strategy ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = /* new java.lang.IllegalStateException(v0); */ java.lang.IllegalStateException.<init>(v1, v0);
        throw v1;
        v0 = v8.delegate; // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate.actualDraw(v0, v9);
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim(v8);
        v0 = result;
        if (v0 == null) goto L_0188;
        v2 = 0;
        v3 = 0;
        v0 = v8.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v0 = result;
        v4 = (float) v0;
        v0 = v8.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v0 = result;
        v5 = (float) v0;
        v6 = v8.scrimPaint; // android.graphics.Paint
        v1 = v9;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        goto L_0188;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v9);
        v0 = result;
        v1 = v8.revealPath; // android.graphics.Path
        // virtual: android.graphics.Canvas.clipPath -> boolean
        result = android.graphics.Canvas.clipPath(v9, v1);
        v1 = v8.delegate; // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate.actualDraw(v1, v9);
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim(v8);
        v1 = result;
        if (v1 == null) goto L_00e8;
        v3 = 0;
        v4 = 0;
        v1 = v8.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v1);
        v1 = result;
        v5 = (float) v1;
        v1 = v8.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v1);
        v1 = result;
        v6 = (float) v1;
        v7 = v8.scrimPaint; // android.graphics.Paint
        v2 = v9;
        android.graphics.Canvas.drawRect(v2, v3, v4, v5, v6, v7);
        android.graphics.Canvas.restoreToCount(v9, v0);
        goto L_0188;
        v0 = v8.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v0 = v0.centerX; // float
        v1 = v8.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = v1.centerY; // float
        v2 = v8.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v2 = v2.radius; // float
        v3 = v8.revealPaint; // android.graphics.Paint
        android.graphics.Canvas.drawCircle(v9, v0, v1, v2, v3);
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim(v8);
        v0 = result;
        if (v0 == null) goto L_0188;
        v0 = v8.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v0 = v0.centerX; // float
        v1 = v8.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = v1.centerY; // float
        v2 = v8.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v2 = v2.radius; // float
        v3 = v8.scrimPaint; // android.graphics.Paint
        android.graphics.Canvas.drawCircle(v9, v0, v1, v2, v3);
        goto L_0188;
        v0 = v8.delegate; // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
        com.google.android.material.circularreveal.CircularRevealHelper$Delegate.actualDraw(v0, v9);
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawScrim(v8);
        v0 = result;
        if (v0 == null) goto L_0188;
        v2 = 0;
        v3 = 0;
        v0 = v8.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v0 = result;
        v4 = (float) v0;
        v0 = v8.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v0 = result;
        v5 = (float) v0;
        v6 = v8.scrimPaint; // android.graphics.Paint
        v1 = v9;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        com.google.android.material.circularreveal.CircularRevealHelper.drawOverlayDrawable(v8, v9);
        return;
        v0 = v0;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        // op_0x3e
        v0 = "str_393216";
    }

    public void method_39825() {
        v1 = this;
        v0 = v1.overlayDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_39826() {
        v1 = this;
        v0 = v1.scrimPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColor -> int
        result = android.graphics.Paint.getColor(v0);
        v0 = result;
        return v0;
    }

    public void method_39828() {
        v2 = this;
        v0 = v2.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v1 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v1 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v0); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v1, v0);
        v0 = v1;
        // virtual: com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.isInvalid -> boolean
        result = com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.isInvalid(v0);
        v1 = result;
        if (v1 == null) goto L_0034;
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.getDistanceToFurthestCorner -> float
        result = com.google.android.material.circularreveal.CircularRevealHelper.getDistanceToFurthestCorner(v2, v0);
        v1 = result;
        v0.radius = v1; // float
        return v0;
    }

    public void method_39830() {
        v1 = this;
        v0 = v1.delegate; // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
        // interface: com.google.android.material.circularreveal.CircularRevealHelper$Delegate.actualIsOpaque -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper$Delegate.actualIsOpaque(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawCircularReveal -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.shouldDrawCircularReveal(v1);
        v0 = result;
        if (v0 != null) goto L_0026;
        v0 = 1;
        goto L_0028;
        v0 = 0;
        return v0;
    }

    public void method_39831() {
        v1 = this;
        v2 = v7;
        v1.overlayDrawable = v2; // android.graphics.drawable.Drawable
        v0 = v1.view; // android.view.View
        android.view.View.invalidate(v0);
        return;
    }

    public void method_39832() {
        v1 = this;
        v2 = v7;
        v0 = v1.scrimPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v0, v2);
        v0 = v1.view; // android.view.View
        android.view.View.invalidate(v0);
        return;
    }

    public void method_39833() {
        v3 = this;
        v4 = v9;
        if (v4 != null) goto L_0016;
        v0 = 0;
        v3.revealInfo = v0; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        goto L_0062;
        v0 = v3.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        if (v0 != null) goto L_0030;
        v0 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v4); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v0, v4);
        v3.revealInfo = v0; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        goto L_0036;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.set(v0, v4);
        v0 = v4.radius; // float
        // direct: com.google.android.material.circularreveal.CircularRevealHelper.getDistanceToFurthestCorner -> float
        result = com.google.android.material.circularreveal.CircularRevealHelper.getDistanceToFurthestCorner(v3, v4);
        v1 = result;
        v2 = 953267991;
        // static: com.google.android.material.math.MathUtils.geq -> boolean
        result = com.google.android.material.math.MathUtils.geq(v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0062;
        v0 = v3.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = 2139095039;
        v0.radius = v1; // float
        com.google.android.material.circularreveal.CircularRevealHelper.invalidateRevealInfo(v3);
        return;
    }

}
