package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/ViewUtils;
public class ViewUtils {


    public void ViewUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean isLayoutRtl(android.view.View p0) {
        v2 = p0;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0016;
        goto L_0018;
        v1 = 0;
        return v1;
    }

    public static android.graphics.PorterDuff$Mode parseTintMode(int p0, android.graphics.PorterDuff$Mode p1) {
        v1 = p0;
        v2 = p1;
        switch (v1) { /* packed/sparse-switch */ }
        return v2;
        v0 = android.graphics.PorterDuff$Mode.ADD; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SCREEN; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.MULTIPLY; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_ATOP; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_OVER; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v14;
        return v0;
        return v0;
        v0 = 0;
        return v0;
        v0 = exception;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

}
