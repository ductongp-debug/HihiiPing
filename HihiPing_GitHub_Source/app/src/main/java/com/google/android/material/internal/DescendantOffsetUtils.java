package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/DescendantOffsetUtils;
public class DescendantOffsetUtils {

    // --- Static Fields ---
    private static final java.lang.ThreadLocal matrix;
    private static final java.lang.ThreadLocal rectF;

    static {
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        com.google.android.material.internal.DescendantOffsetUtils.matrix = v0; // static java.lang.ThreadLocal
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        com.google.android.material.internal.DescendantOffsetUtils.rectF = v0; // static java.lang.ThreadLocal
        return;
    }

    public void DescendantOffsetUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void getDescendantRect(android.view.ViewGroup p0, android.view.View p1, android.graphics.Rect p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v4);
        v0 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v1 = result;
        v2 = 0;
        android.graphics.Rect.set(v5, v2, v2, v0, v1);
        com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantRect(v3, v4, v5);
        return;
    }

    private static void offsetDescendantMatrix(android.view.ViewParent p0, android.view.View p1, android.graphics.Matrix p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v5);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_004a;
        if (v0 == v4) goto L_004a;
        v1 = v0;
        v1 = (android.view.View) v0;
        com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantMatrix(v4, v1, v6);
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v1);
        v2 = result;
        v2 = -v2;
        v2 = (float) v2;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v1);
        v3 = result;
        v3 = -v3;
        v3 = (float) v3;
        // virtual: android.graphics.Matrix.preTranslate -> boolean
        result = android.graphics.Matrix.preTranslate(v6, v2, v3);
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v5);
        v1 = result;
        v1 = (float) v1;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.graphics.Matrix.preTranslate -> boolean
        result = android.graphics.Matrix.preTranslate(v6, v1, v2);
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v5);
        v1 = result;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v1);
        v1 = result;
        if (v1 != null) goto L_0086;
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v5);
        v1 = result;
        // virtual: android.graphics.Matrix.preConcat -> boolean
        result = android.graphics.Matrix.preConcat(v6, v1);
        return;
    }

    public static void offsetDescendantRect(android.view.ViewGroup p0, android.view.View p1, android.graphics.Rect p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = com.google.android.material.internal.DescendantOffsetUtils.matrix; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v1 = result;
        v1 = (android.graphics.Matrix) v0;
        if (v1 != null) goto L_0036;
        v2 = new android.graphics.Matrix();
        v2 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v2);
        v1 = v2;
        java.lang.ThreadLocal.set(v0, v1);
        goto L_003c;
        android.graphics.Matrix.reset(v1);
        com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantMatrix(v7, v8, v1);
        v0 = com.google.android.material.internal.DescendantOffsetUtils.rectF; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v2 = result;
        v2 = (android.graphics.RectF) v0;
        if (v2 != null) goto L_0068;
        v3 = new android.graphics.RectF();
        v3 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v3);
        v2 = v3;
        java.lang.ThreadLocal.set(v0, v2);
        android.graphics.RectF.set(v2, v9);
        // virtual: android.graphics.Matrix.mapRect -> boolean
        result = android.graphics.Matrix.mapRect(v1, v2);
        v0 = v2.left; // float
        v3 = 0.5f; // 0x3f000000
        v0 += v3;
        v0 = (int) v0;
        v4 = v2.top; // float
        v4 += v3;
        v4 = (int) v4;
        v5 = v2.right; // float
        v5 += v3;
        v5 = (int) v5;
        v6 = v2.bottom; // float
        v6 += v3;
        v3 = (int) v6;
        android.graphics.Rect.set(v9, v0, v4, v5, v3);
        return;
    }

}
