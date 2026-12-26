package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/VisibilityAwareImageButton;
public class VisibilityAwareImageButton extends android.widget.ImageButton {


    // --- Instance Fields ---
    private int userSetVisibility;

    public void VisibilityAwareImageButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.VisibilityAwareImageButton(v2, v0); */ com.google.android.material.internal.VisibilityAwareImageButton.<init>(v1, v2, v0);
        return;
    }

    public void VisibilityAwareImageButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.VisibilityAwareImageButton(v2, v3, v0); */ com.google.android.material.internal.VisibilityAwareImageButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void VisibilityAwareImageButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.widget.ImageButton(v2, v3, v4); */ android.widget.ImageButton.<init>(v1, v2, v3, v4);
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getVisibility -> int
        result = com.google.android.material.internal.VisibilityAwareImageButton.getVisibility(v1);
        v0 = result;
        v1.userSetVisibility = v0; // int
        return;
    }

    public final void method_41284() {
        v1 = this;
        v0 = v1.userSetVisibility; // int
        return v0;
    }

    public final void method_41287() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        android.widget.ImageButton.setVisibility(v0, v1);
        if (v2 == null) goto L_001a;
        v0.userSetVisibility = v1; // int
        return;
    }

    public void method_41310() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        com.google.android.material.internal.VisibilityAwareImageButton.internalSetVisibility(v1, v2, v0);
        return;
    }

}
