package com.google.android.material.circularreveal;

// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealRelativeLayout;
public class CircularRevealRelativeLayout extends android.widget.RelativeLayout implements com.google.android.material.circularreveal.CircularRevealWidget {


    // --- Instance Fields ---
    private final com.google.android.material.circularreveal.CircularRevealHelper helper;

    public void CircularRevealRelativeLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.circularreveal.CircularRevealRelativeLayout(v2, v0); */ com.google.android.material.circularreveal.CircularRevealRelativeLayout.<init>(v1, v2, v0);
        return;
    }

    public void CircularRevealRelativeLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new android.widget.RelativeLayout(v2, v3); */ android.widget.RelativeLayout.<init>(v1, v2, v3);
        v0 = new com.google.android.material.circularreveal.CircularRevealHelper();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealHelper(v1); */ com.google.android.material.circularreveal.CircularRevealHelper.<init>(v0, v1);
        v1.helper = v0; // com.google.android.material.circularreveal.CircularRevealHelper
        return;
    }

    public void method_39869() {
        v0 = this;
        v1 = v6;
        android.widget.RelativeLayout.draw(v0, v1);
        return;
    }

    public void method_39870() {
        v1 = this;
        // super: android.widget.RelativeLayout.isOpaque -> boolean
        result = android.widget.RelativeLayout.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39871() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.buildCircularRevealCache(v0);
        return;
    }

    public void method_39872() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.destroyCircularRevealCache(v0);
        return;
    }

    public void method_39873() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_001a;
        com.google.android.material.circularreveal.CircularRevealHelper.draw(v0, v2);
        goto L_0020;
        android.widget.RelativeLayout.draw(v1, v2);
        return;
    }

    public void method_39874() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable(v0);
        v0 = result;
        return v0;
    }

    public void method_39875() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor -> int
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor(v0);
        v0 = result;
        return v0;
    }

    public void method_39876() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo(v0);
        v0 = result;
        return v0;
    }

    public void method_39877() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_0016;
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.isOpaque -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.isOpaque(v0);
        v0 = result;
        return v0;
        // super: android.widget.RelativeLayout.isOpaque -> boolean
        result = android.widget.RelativeLayout.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39878() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealOverlayDrawable(v0, v2);
        return;
    }

    public void method_39879() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealScrimColor(v0, v2);
        return;
    }

    public void method_39880() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setRevealInfo(v0, v2);
        return;
    }

}
