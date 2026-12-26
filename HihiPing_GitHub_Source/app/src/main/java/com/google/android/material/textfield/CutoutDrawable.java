package com.google.android.material.textfield;

// Decompiled from: Lcom/google/android/material/textfield/CutoutDrawable;
 class CutoutDrawable extends android.graphics.drawable.GradientDrawable {


    // --- Instance Fields ---
    private final android.graphics.RectF cutoutBounds;
    private final android.graphics.Paint cutoutPaint;
    private int savedLayer;

     void CutoutDrawable() {
        v2 = this;
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v0 = new android.graphics.Paint();
        v1 = 1;
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v2.cutoutPaint = v0; // android.graphics.Paint
        com.google.android.material.textfield.CutoutDrawable.setPaintStyles(v2);
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v2.cutoutBounds = v0; // android.graphics.RectF
        return;
    }

    private void postDraw(android.graphics.Canvas p0) {
        v1 = this;
        v2 = p0;
        // virtual: com.google.android.material.textfield.CutoutDrawable.getCallback -> android.graphics.drawable.Drawable$Callback
        result = com.google.android.material.textfield.CutoutDrawable.getCallback(v1);
        v0 = result;
        // direct: com.google.android.material.textfield.CutoutDrawable.useHardwareLayer -> boolean
        result = com.google.android.material.textfield.CutoutDrawable.useHardwareLayer(v1, v0);
        v0 = result;
        if (v0 != null) goto L_0026;
        v0 = v1.savedLayer; // int
        android.graphics.Canvas.restoreToCount(v2, v0);
        return;
    }

    private void preDraw(android.graphics.Canvas p0) {
        v4 = this;
        v5 = p0;
        // virtual: com.google.android.material.textfield.CutoutDrawable.getCallback -> android.graphics.drawable.Drawable$Callback
        result = com.google.android.material.textfield.CutoutDrawable.getCallback(v4);
        v0 = result;
        // direct: com.google.android.material.textfield.CutoutDrawable.useHardwareLayer -> boolean
        result = com.google.android.material.textfield.CutoutDrawable.useHardwareLayer(v4, v0);
        v1 = result;
        if (v1 == null) goto L_0030;
        v1 = v0;
        v1 = (android.view.View) v0;
        v2 = 2;
        v3 = 0;
        android.view.View.setLayerType(v1, v2, v3);
        goto L_0036;
        com.google.android.material.textfield.CutoutDrawable.saveCanvasLayer(v4, v5);
        return;
    }

    private void saveCanvasLayer(android.graphics.Canvas p0) {
        v8 = this;
        v9 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0040;
        v3 = 0;
        v4 = 0;
        // virtual: android.graphics.Canvas.getWidth -> int
        result = android.graphics.Canvas.getWidth(v9);
        v0 = result;
        v5 = (float) v0;
        // virtual: android.graphics.Canvas.getHeight -> int
        result = android.graphics.Canvas.getHeight(v9);
        v0 = result;
        v6 = (float) v0;
        v7 = 0;
        v2 = v9;
        result = android.graphics.Canvas.saveLayer(v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        v8.savedLayer = v0; // int
        goto L_006c;
        v2 = 0;
        v3 = 0;
        // virtual: android.graphics.Canvas.getWidth -> int
        result = android.graphics.Canvas.getWidth(v9);
        v0 = result;
        v4 = (float) v0;
        // virtual: android.graphics.Canvas.getHeight -> int
        result = android.graphics.Canvas.getHeight(v9);
        v0 = result;
        v5 = (float) v0;
        v6 = 0;
        v7 = 31;
        v1 = v9;
        result = android.graphics.Canvas.saveLayer(v1, v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        v8.savedLayer = v0; // int
        return;
    }

    private void setPaintStyles() {
        v3 = this;
        v0 = v3.cutoutPaint; // android.graphics.Paint
        v1 = android.graphics.Paint$Style.FILL_AND_STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v1);
        v0 = v3.cutoutPaint; // android.graphics.Paint
        v1 = -1;
        android.graphics.Paint.setColor(v0, v1);
        v0 = v3.cutoutPaint; // android.graphics.Paint
        v1 = new android.graphics.PorterDuffXfermode();
        v2 = android.graphics.PorterDuff$Mode.DST_OUT; // static android.graphics.PorterDuff$Mode
        v1 = /* new android.graphics.PorterDuffXfermode(v2); */ android.graphics.PorterDuffXfermode.<init>(v1, v2);
        // virtual: android.graphics.Paint.setXfermode -> android.graphics.Xfermode
        result = android.graphics.Paint.setXfermode(v0, v1);
        return;
    }

    private boolean useHardwareLayer(android.graphics.drawable.Drawable$Callback p0) {
        v1 = this;
        v2 = p0;
        v0 = (v2 instanceof android.view.View) ? 1 : 0;
        return v0;
    }

    public void method_42637() {
        v2 = this;
        v3 = v8;
        com.google.android.material.textfield.CutoutDrawable.preDraw(v2, v3);
        android.graphics.drawable.GradientDrawable.draw(v2, v3);
        v0 = v2.cutoutBounds; // android.graphics.RectF
        v1 = v2.cutoutPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRect(v3, v0, v1);
        com.google.android.material.textfield.CutoutDrawable.postDraw(v2, v3);
        return;
    }

     void method_42639() {
        v1 = this;
        v0 = v1.cutoutBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.isEmpty -> boolean
        result = android.graphics.RectF.isEmpty(v0);
        v0 = result;
        v0 = v0 ^ 1;
        return v0;
    }

     void method_42643() {
        v1 = this;
        v0 = 0;
        com.google.android.material.textfield.CutoutDrawable.setCutout(v1, v0, v0, v0, v0);
        return;
    }

     void method_42645() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.cutoutBounds; // android.graphics.RectF
        v0 = v0.left; // float
        v0 = cmpl-float(v2, v0);
        if (v0 != null) goto L_0054;
        v0 = v1.cutoutBounds; // android.graphics.RectF
        v0 = v0.top; // float
        v0 = cmpl-float(v3, v0);
        if (v0 != null) goto L_0054;
        v0 = v1.cutoutBounds; // android.graphics.RectF
        v0 = v0.right; // float
        v0 = cmpl-float(v4, v0);
        if (v0 != null) goto L_0054;
        v0 = v1.cutoutBounds; // android.graphics.RectF
        v0 = v0.bottom; // float
        v0 = cmpl-float(v5, v0);
        if (v0 == null) goto L_0064;
        v0 = v1.cutoutBounds; // android.graphics.RectF
        android.graphics.RectF.set(v0, v2, v3, v4, v5);
        com.google.android.material.textfield.CutoutDrawable.invalidateSelf(v1);
        return;
    }

     void method_42646() {
        v4 = this;
        v5 = v10;
        v0 = v5.left; // float
        v1 = v5.top; // float
        v2 = v5.right; // float
        v3 = v5.bottom; // float
        com.google.android.material.textfield.CutoutDrawable.setCutout(v4, v0, v1, v2, v3);
        return;
    }

}
