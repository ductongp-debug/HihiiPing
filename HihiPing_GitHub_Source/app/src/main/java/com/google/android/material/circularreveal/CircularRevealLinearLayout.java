package com.google.android.material.circularreveal;

// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealLinearLayout;
public class CircularRevealLinearLayout extends android.widget.LinearLayout implements com.google.android.material.circularreveal.CircularRevealWidget {


    // --- Instance Fields ---
    private final com.google.android.material.circularreveal.CircularRevealHelper helper;

    public void CircularRevealLinearLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.circularreveal.CircularRevealLinearLayout(v2, v0); */ com.google.android.material.circularreveal.CircularRevealLinearLayout.<init>(v1, v2, v0);
        return;
    }

    public void CircularRevealLinearLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new android.widget.LinearLayout(v2, v3); */ android.widget.LinearLayout.<init>(v1, v2, v3);
        v0 = new com.google.android.material.circularreveal.CircularRevealHelper();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealHelper(v1); */ com.google.android.material.circularreveal.CircularRevealHelper.<init>(v0, v1);
        v1.helper = v0; // com.google.android.material.circularreveal.CircularRevealHelper
        return;
    }

    public void method_39841() {
        v0 = this;
        v1 = v6;
        android.widget.LinearLayout.draw(v0, v1);
        return;
    }

    public void method_39842() {
        v1 = this;
        // super: android.widget.LinearLayout.isOpaque -> boolean
        result = android.widget.LinearLayout.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39843() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.buildCircularRevealCache(v0);
        return;
    }

    public void method_39844() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.destroyCircularRevealCache(v0);
        return;
    }

    public void method_39845() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_001a;
        com.google.android.material.circularreveal.CircularRevealHelper.draw(v0, v2);
        goto L_0020;
        android.widget.LinearLayout.draw(v1, v2);
        return;
    }

    public void method_39846() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable(v0);
        v0 = result;
        return v0;
    }

    public void method_39847() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor -> int
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor(v0);
        v0 = result;
        return v0;
    }

    public void method_39848() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo(v0);
        v0 = result;
        return v0;
    }

    public void method_39849() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_0016;
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.isOpaque -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.isOpaque(v0);
        v0 = result;
        return v0;
        // super: android.widget.LinearLayout.isOpaque -> boolean
        result = android.widget.LinearLayout.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39850() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealOverlayDrawable(v0, v2);
        return;
    }

    public void method_39851() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealScrimColor(v0, v2);
        return;
    }

    public void method_39852() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setRevealInfo(v0, v2);
        return;
    }

}
