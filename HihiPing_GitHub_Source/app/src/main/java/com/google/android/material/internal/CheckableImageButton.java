package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/CheckableImageButton;
public class CheckableImageButton extends androidx.appcompat.widget.AppCompatImageButton implements android.widget.Checkable {

    // --- Static Fields ---
    private static final int[] DRAWABLE_STATE_CHECKED;

    // --- Instance Fields ---
    private boolean checked;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842912;
        v0[v0] = v2;
        com.google.android.material.internal.CheckableImageButton.DRAWABLE_STATE_CHECKED = v0; // static int[]
        return;
    }

    public void CheckableImageButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.CheckableImageButton(v2, v0); */ com.google.android.material.internal.CheckableImageButton.<init>(v1, v2, v0);
        return;
    }

    public void CheckableImageButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.imageButtonStyle; // static int
        v1 = /* new com.google.android.material.internal.CheckableImageButton(v2, v3, v0); */ com.google.android.material.internal.CheckableImageButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void CheckableImageButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new androidx.appcompat.widget.AppCompatImageButton(v2, v3, v4); */ androidx.appcompat.widget.AppCompatImageButton.<init>(v1, v2, v3, v4);
        v0 = new com.google.android.material.internal.CheckableImageButton$1();
        v0 = /* new com.google.android.material.internal.CheckableImageButton$1(v1); */ com.google.android.material.internal.CheckableImageButton$1.<init>(v0, v1);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v1, v0);
        return;
    }

    public void method_40568() {
        v1 = this;
        v0 = v1.checked; // boolean
        return v0;
    }

    public void method_40571() {
        v2 = this;
        v3 = v8;
        v0 = v2.checked; // boolean
        if (v0 == null) goto L_002a;
        v0 = com.google.android.material.internal.CheckableImageButton.DRAWABLE_STATE_CHECKED; // static int[]
        v1 = v0.length;
        v1 += v3;
        // super: androidx.appcompat.widget.AppCompatImageButton.onCreateDrawableState -> int[]
        result = androidx.appcompat.widget.AppCompatImageButton.onCreateDrawableState(v2, v1);
        v1 = result;
        // static: com.google.android.material.internal.CheckableImageButton.mergeDrawableStates -> int[]
        result = com.google.android.material.internal.CheckableImageButton.mergeDrawableStates(v1, v0);
        v0 = result;
        return v0;
        // super: androidx.appcompat.widget.AppCompatImageButton.onCreateDrawableState -> int[]
        result = androidx.appcompat.widget.AppCompatImageButton.onCreateDrawableState(v2, v3);
        v0 = result;
        return v0;
    }

    public void method_40574() {
        v1 = this;
        v2 = v7;
        v0 = v1.checked; // boolean
        if (v0 == v2) goto L_0024;
        v1.checked = v2; // boolean
        com.google.android.material.internal.CheckableImageButton.refreshDrawableState(v1);
        v0 = 2048;
        com.google.android.material.internal.CheckableImageButton.sendAccessibilityEvent(v1, v0);
        return;
    }

    public void method_40580() {
        v1 = this;
        v0 = v1.checked; // boolean
        v0 = v0 ^ 1;
        com.google.android.material.internal.CheckableImageButton.setChecked(v1, v0);
        return;
    }

}
