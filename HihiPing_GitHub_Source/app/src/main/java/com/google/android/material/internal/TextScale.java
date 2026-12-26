package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/TextScale;
public class TextScale extends androidx.transition.Transition {

    // --- Static Fields ---
    private static java.lang.String PROPNAME_SCALE;

    static {
        v0 = "android:textscale:scale";
        com.google.android.material.internal.TextScale.PROPNAME_SCALE = v0; // static java.lang.String
        return;
    }

    public void TextScale() {
        v0 = this;
        v0 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v0);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.view; // android.view.View
        v0 = (v0 instanceof android.widget.TextView) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = v5.view; // android.view.View
        v0 = (android.widget.TextView) v0;
        v1 = v5.values; // java.util.Map
        // virtual: android.widget.TextView.getScaleX -> float
        result = android.widget.TextView.getScaleX(v0);
        v2 = result;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v2);
        v2 = result;
        v3 = "android:textscale:scale";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        return;
    }

    public void method_41234() {
        v0 = this;
        v1 = v6;
        com.google.android.material.internal.TextScale.captureValues(v0, v1);
        return;
    }

    public void method_41235() {
        v0 = this;
        v1 = v6;
        com.google.android.material.internal.TextScale.captureValues(v0, v1);
        return;
    }

    public void method_41237() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        v0 = 0;
        if (v10 == null) goto L_00d4;
        if (v11 == null) goto L_00d4;
        v1 = v10.view; // android.view.View
        v1 = (v1 instanceof android.widget.TextView) ? 1 : 0;
        if (v1 == null) goto L_00d4;
        v1 = v11.view; // android.view.View
        v1 = (v1 instanceof android.widget.TextView) ? 1 : 0;
        if (v1 != null) goto L_0036;
        goto L_00d4;
        v1 = v11.view; // android.view.View
        v1 = (android.widget.TextView) v0;
        v2 = v10.values; // java.util.Map
        v3 = v11.values; // java.util.Map
        v4 = "android:textscale:scale";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v4);
        v5 = result;
        v6 = 1.0f; // 0x3f800000
        if (v5 == null) goto L_0076;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v4);
        v5 = result;
        v5 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v5);
        v5 = result;
        goto L_007a;
        v5 = 1.0f; // 0x3f800000
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v4);
        v7 = result;
        if (v7 == null) goto L_009c;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v4);
        v4 = result;
        v4 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v4);
        v6 = result;
        v4 = v6;
        v6 = cmpl-float(v5, v4);
        if (v6 != null) goto L_00a8;
        return v0;
        v0 = 2;
        v0 = new float[v0];
        v6 = 0;
        v0[v0] = v5;
        v6 = 1;
        v0[v0] = v4;
        // static: android.animation.ValueAnimator.ofFloat -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.ofFloat(v0);
        v0 = result;
        v6 = new com.google.android.material.internal.TextScale$1();
        v6 = /* new com.google.android.material.internal.TextScale$1(v8, v1); */ com.google.android.material.internal.TextScale$1.<init>(v6, v8, v1);
        android.animation.ValueAnimator.addUpdateListener(v0, v6);
        return v0;
        return v0;
    }

}
