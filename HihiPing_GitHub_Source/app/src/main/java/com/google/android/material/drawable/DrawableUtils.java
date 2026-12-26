package com.google.android.material.drawable;

// Decompiled from: Lcom/google/android/material/drawable/DrawableUtils;
public class DrawableUtils {


    private void DrawableUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.graphics.PorterDuffColorFilter updateTintFilter(android.graphics.drawable.Drawable p0, android.content.res.ColorStateList p1, android.graphics.PorterDuff$Mode p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        if (v3 == null) goto L_0036;
        if (v4 != null) goto L_0018;
        goto L_0036;
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v2);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v3, v0, v1);
        v0 = result;
        v1 = new android.graphics.PorterDuffColorFilter();
        v1 = /* new android.graphics.PorterDuffColorFilter(v0, v4); */ android.graphics.PorterDuffColorFilter.<init>(v1, v0, v4);
        return v1;
        v0 = 0;
        return v0;
    }

}
