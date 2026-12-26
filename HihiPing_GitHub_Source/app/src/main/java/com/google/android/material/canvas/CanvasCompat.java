package com.google.android.material.canvas;

// Decompiled from: Lcom/google/android/material/canvas/CanvasCompat;
public class CanvasCompat {


    private void CanvasCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int saveLayerAlpha(android.graphics.Canvas p0, float p1, float p2, float p3, float p4, int p5) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 <= v1) goto L_002e;
        result = android.graphics.Canvas.saveLayerAlpha(v8, v9, v10, v11, v12, v13); // int
        v0 = result;
        return v0;
        v7 = 31;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        result = android.graphics.Canvas.saveLayerAlpha(v1, v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        return v0;
    }

    public static int saveLayerAlpha(android.graphics.Canvas p0, android.graphics.RectF p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 <= v1) goto L_0022;
        // virtual: android.graphics.Canvas.saveLayerAlpha -> int
        result = android.graphics.Canvas.saveLayerAlpha(v2, v3, v4);
        v0 = result;
        return v0;
        v0 = 31;
        // virtual: android.graphics.Canvas.saveLayerAlpha -> int
        result = android.graphics.Canvas.saveLayerAlpha(v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

}
