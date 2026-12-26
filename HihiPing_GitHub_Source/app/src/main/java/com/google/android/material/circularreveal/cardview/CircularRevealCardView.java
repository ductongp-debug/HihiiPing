package com.google.android.material.circularreveal.cardview;

// Decompiled from: Lcom/google/android/material/circularreveal/cardview/CircularRevealCardView;
public class CircularRevealCardView extends androidx.cardview.widget.CardView implements com.google.android.material.circularreveal.CircularRevealWidget {


    // --- Instance Fields ---
    private final com.google.android.material.circularreveal.CircularRevealHelper helper;

    public void CircularRevealCardView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.circularreveal.cardview.CircularRevealCardView(v2, v0); */ com.google.android.material.circularreveal.cardview.CircularRevealCardView.<init>(v1, v2, v0);
        return;
    }

    public void CircularRevealCardView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.cardview.widget.CardView(v2, v3); */ androidx.cardview.widget.CardView.<init>(v1, v2, v3);
        v0 = new com.google.android.material.circularreveal.CircularRevealHelper();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealHelper(v1); */ com.google.android.material.circularreveal.CircularRevealHelper.<init>(v0, v1);
        v1.helper = v0; // com.google.android.material.circularreveal.CircularRevealHelper
        return;
    }

    public void method_39963() {
        v0 = this;
        v1 = v6;
        androidx.cardview.widget.CardView.draw(v0, v1);
        return;
    }

    public void method_39964() {
        v1 = this;
        // super: androidx.cardview.widget.CardView.isOpaque -> boolean
        result = androidx.cardview.widget.CardView.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39965() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.buildCircularRevealCache(v0);
        return;
    }

    public void method_39966() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.destroyCircularRevealCache(v0);
        return;
    }

    public void method_39967() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_001a;
        com.google.android.material.circularreveal.CircularRevealHelper.draw(v0, v2);
        goto L_0020;
        androidx.cardview.widget.CardView.draw(v1, v2);
        return;
    }

    public void method_39968() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable(v0);
        v0 = result;
        return v0;
    }

    public void method_39969() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor -> int
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor(v0);
        v0 = result;
        return v0;
    }

    public void method_39970() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo(v0);
        v0 = result;
        return v0;
    }

    public void method_39971() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_0016;
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.isOpaque -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.isOpaque(v0);
        v0 = result;
        return v0;
        // super: androidx.cardview.widget.CardView.isOpaque -> boolean
        result = androidx.cardview.widget.CardView.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39972() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealOverlayDrawable(v0, v2);
        return;
    }

    public void method_39973() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealScrimColor(v0, v2);
        return;
    }

    public void method_39974() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setRevealInfo(v0, v2);
        return;
    }

}
