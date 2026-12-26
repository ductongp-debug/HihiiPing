package com.google.android.material.circularreveal.coordinatorlayout;

// Decompiled from: Lcom/google/android/material/circularreveal/coordinatorlayout/CircularRevealCoordinatorLayout;
public class CircularRevealCoordinatorLayout extends androidx.coordinatorlayout.widget.CoordinatorLayout implements com.google.android.material.circularreveal.CircularRevealWidget {


    // --- Instance Fields ---
    private final com.google.android.material.circularreveal.CircularRevealHelper helper;

    public void CircularRevealCoordinatorLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout(v2, v0); */ com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout.<init>(v1, v2, v0);
        return;
    }

    public void CircularRevealCoordinatorLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout(v2, v3); */ androidx.coordinatorlayout.widget.CoordinatorLayout.<init>(v1, v2, v3);
        v0 = new com.google.android.material.circularreveal.CircularRevealHelper();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealHelper(v1); */ com.google.android.material.circularreveal.CircularRevealHelper.<init>(v0, v1);
        v1.helper = v0; // com.google.android.material.circularreveal.CircularRevealHelper
        return;
    }

    public void method_39991() {
        v0 = this;
        v1 = v6;
        androidx.coordinatorlayout.widget.CoordinatorLayout.draw(v0, v1);
        return;
    }

    public void method_39992() {
        v1 = this;
        // super: androidx.coordinatorlayout.widget.CoordinatorLayout.isOpaque -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_39993() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.buildCircularRevealCache(v0);
        return;
    }

    public void method_39994() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.destroyCircularRevealCache(v0);
        return;
    }

    public void method_39995() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_001a;
        com.google.android.material.circularreveal.CircularRevealHelper.draw(v0, v2);
        goto L_0020;
        androidx.coordinatorlayout.widget.CoordinatorLayout.draw(v1, v2);
        return;
    }

    public void method_39996() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealOverlayDrawable(v0);
        v0 = result;
        return v0;
    }

    public void method_39997() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor -> int
        result = com.google.android.material.circularreveal.CircularRevealHelper.getCircularRevealScrimColor(v0);
        v0 = result;
        return v0;
    }

    public void method_39998() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealHelper.getRevealInfo(v0);
        v0 = result;
        return v0;
    }

    public void method_39999() {
        v1 = this;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        if (v0 == null) goto L_0016;
        // virtual: com.google.android.material.circularreveal.CircularRevealHelper.isOpaque -> boolean
        result = com.google.android.material.circularreveal.CircularRevealHelper.isOpaque(v0);
        v0 = result;
        return v0;
        // super: androidx.coordinatorlayout.widget.CoordinatorLayout.isOpaque -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public void method_40000() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealOverlayDrawable(v0, v2);
        return;
    }

    public void method_40001() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setCircularRevealScrimColor(v0, v2);
        return;
    }

    public void method_40002() {
        v1 = this;
        v2 = v7;
        v0 = v1.helper; // com.google.android.material.circularreveal.CircularRevealHelper
        com.google.android.material.circularreveal.CircularRevealHelper.setRevealInfo(v0, v2);
        return;
    }

}
