package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/DrawableUtils;
public class DrawableUtils {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;
    private static java.lang.reflect.Method setConstantStateMethod;
    private static boolean setConstantStateMethodFetched;

    static {
        v0 = "DrawableUtils";
        com.google.android.material.internal.DrawableUtils.LOG_TAG = v0; // static java.lang.String
        return;
    }

    private void DrawableUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean setContainerConstantState(android.graphics.drawable.DrawableContainer p0, android.graphics.drawable.Drawable$ConstantState p1) {
        v1 = p0;
        v2 = p1;
        // static: com.google.android.material.internal.DrawableUtils.setContainerConstantStateV9 -> boolean
        result = com.google.android.material.internal.DrawableUtils.setContainerConstantStateV9(v1, v2);
        v0 = result;
        return v0;
    }

    private static boolean setContainerConstantStateV9(android.graphics.drawable.DrawableContainer p0, android.graphics.drawable.Drawable$ConstantState p1) {
        v7 = p0;
        v8 = p1;
        v0 = com.google.android.material.internal.DrawableUtils.setConstantStateMethodFetched; // static boolean
        v1 = "DrawableUtils";
        v2 = 0;
        v3 = 1;
        if (v0 != null) goto L_0058;
        v0 = android.graphics.drawable.DrawableContainer.class;
        v4 = "setConstantState";
        v5 = new java.lang.Class[v3];
        v6 = android.graphics.drawable.DrawableContainer$DrawableContainerState.class;
        v0[v5] = v6;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v4, v5);
        v0 = result;
        com.google.android.material.internal.DrawableUtils.setConstantStateMethod = v0; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v0, v3);
        goto L_0054;
        v0 = exception;
        v4 = "Could not fetch setConstantState(). Oh well.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v4);
        com.google.android.material.internal.DrawableUtils.setConstantStateMethodFetched = v3; // static boolean
        v0 = com.google.android.material.internal.DrawableUtils.setConstantStateMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_007e;
        v4 = new java.lang.Object[v3];
        v0[v4] = v8;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v7, v4);
        return v3;
        v0 = exception;
        v3 = "Could not invoke setConstantState(). Oh well.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v3);
        return v2;
    }

}
