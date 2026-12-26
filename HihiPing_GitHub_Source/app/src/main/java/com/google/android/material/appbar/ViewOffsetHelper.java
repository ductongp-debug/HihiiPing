package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/ViewOffsetHelper;
 class ViewOffsetHelper {


    // --- Instance Fields ---
    private int layoutLeft;
    private int layoutTop;
    private int offsetLeft;
    private int offsetTop;
    private final android.view.View view;

    public void ViewOffsetHelper(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.view = v1; // android.view.View
        return;
    }

    private void updateOffsets() {
        v4 = this;
        v0 = v4.view; // android.view.View
        v1 = v4.offsetTop; // int
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v2 = result;
        v3 = v4.layoutTop; // int
        v2 -= v3;
        v1 -= v2;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v0, v1);
        v0 = v4.view; // android.view.View
        v1 = v4.offsetLeft; // int
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v2 = result;
        v3 = v4.layoutLeft; // int
        v2 -= v3;
        v1 -= v2;
        androidx.core.view.ViewCompat.offsetLeftAndRight(v0, v1);
        return;
    }

    public void method_37723() {
        v1 = this;
        v0 = v1.layoutLeft; // int
        return v0;
    }

    public void method_37724() {
        v1 = this;
        v0 = v1.layoutTop; // int
        return v0;
    }

    public void method_37725() {
        v1 = this;
        v0 = v1.offsetLeft; // int
        return v0;
    }

    public void method_37726() {
        v1 = this;
        v0 = v1.offsetTop; // int
        return v0;
    }

    public void method_37727() {
        v1 = this;
        v0 = v1.view; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v0 = result;
        v1.layoutTop = v0; // int
        v0 = v1.view; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v0 = result;
        v1.layoutLeft = v0; // int
        com.google.android.material.appbar.ViewOffsetHelper.updateOffsets(v1);
        return;
    }

    public void method_37728() {
        v1 = this;
        v2 = v7;
        v0 = v1.offsetLeft; // int
        if (v0 == v2) goto L_001e;
        v1.offsetLeft = v2; // int
        com.google.android.material.appbar.ViewOffsetHelper.updateOffsets(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_37729() {
        v1 = this;
        v2 = v7;
        v0 = v1.offsetTop; // int
        if (v0 == v2) goto L_001e;
        v1.offsetTop = v2; // int
        com.google.android.material.appbar.ViewOffsetHelper.updateOffsets(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

}
