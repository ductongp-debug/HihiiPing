package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/CircularBorderDrawableLollipop;
public class CircularBorderDrawableLollipop extends com.google.android.material.internal.CircularBorderDrawable {


    public void CircularBorderDrawableLollipop() {
        v0 = this;
        v0 = /* new com.google.android.material.internal.CircularBorderDrawable(); */ com.google.android.material.internal.CircularBorderDrawable.<init>(v0);
        return;
    }

    public void method_40644() {
        v1 = this;
        v2 = v7;
        v0 = v1.rect; // android.graphics.Rect
        com.google.android.material.internal.CircularBorderDrawableLollipop.copyBounds(v1, v0);
        v0 = v1.rect; // android.graphics.Rect
        android.graphics.Outline.setOval(v2, v0);
        return;
    }

}
