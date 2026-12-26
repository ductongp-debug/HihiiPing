package androidx.transition;

// Decompiled from: Landroidx/transition/ChangeClipBounds;
public class ChangeClipBounds extends androidx.transition.Transition {

    // --- Static Fields ---
    private static java.lang.String PROPNAME_BOUNDS;
    private static java.lang.String PROPNAME_CLIP;
    private static final java.lang.String[] sTransitionProperties;

    static {
        v0 = "android:clipBounds:bounds";
        androidx.transition.ChangeClipBounds.PROPNAME_BOUNDS = v0; // static java.lang.String
        v0 = "android:clipBounds:clip";
        androidx.transition.ChangeClipBounds.PROPNAME_CLIP = v0; // static java.lang.String
        v0 = "android:clipBounds:clip";
        // filled-new-array java.lang.String[](v0)
        v0 = result;
        androidx.transition.ChangeClipBounds.sTransitionProperties = v0; // static java.lang.String[]
        return;
    }

    public void ChangeClipBounds() {
        v0 = this;
        v0 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v0);
        return;
    }

    public void ChangeClipBounds(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.transition.Transition(v1, v2); */ androidx.transition.Transition.<init>(v0, v1, v2);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v6 = this;
        v7 = p0;
        v0 = v7.view; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v1 = result;
        v2 = 8;
        if (v1 != v2) goto L_001e;
        return;
        // static: androidx.core.view.ViewCompat.getClipBounds -> android.graphics.Rect
        result = androidx.core.view.ViewCompat.getClipBounds(v0);
        v1 = result;
        v2 = v7.values; // java.util.Map
        v3 = "android:clipBounds:clip";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v3, v1);
        if (v1 != null) goto L_0066;
        v2 = new android.graphics.Rect();
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v3 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v4 = result;
        v5 = 0;
        v2 = /* new android.graphics.Rect(v5, v5, v3, v4); */ android.graphics.Rect.<init>(v2, v5, v5, v3, v4);
        v3 = v7.values; // java.util.Map
        v4 = "android:clipBounds:bounds";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v3, v4, v2);
        return;
    }

    public void method_33738() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeClipBounds.captureValues(v0, v1);
        return;
    }

    public void method_33739() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeClipBounds.captureValues(v0, v1);
        return;
    }

    public void method_33741() {
        v9 = this;
        v10 = v17;
        v11 = v18;
        v12 = v19;
        v0 = 0;
        if (v11 == null) goto L_0112;
        if (v12 == null) goto L_0112;
        v1 = v11.values; // java.util.Map
        v2 = "android:clipBounds:clip";
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0112;
        v1 = v12.values; // java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v1, v2);
        v1 = result;
        if (v1 != null) goto L_0042;
        goto L_0112;
        v1 = v11.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (android.graphics.Rect) v0;
        v3 = v12.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v2);
        v2 = result;
        v2 = (android.graphics.Rect) v0;
        v3 = 1;
        v4 = 0;
        if (v2 != null) goto L_006e;
        v5 = 1;
        goto L_0070;
        v5 = 0;
        if (v1 != null) goto L_007a;
        if (v2 != null) goto L_007a;
        return v0;
        v6 = "android:clipBounds:bounds";
        if (v1 != null) goto L_0098;
        v7 = v11.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v7, v6);
        v6 = result;
        v1 = v6;
        v1 = (android.graphics.Rect) v0;
        goto L_00ae;
        if (v2 != null) goto L_00ae;
        v7 = v12.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v7, v6);
        v6 = result;
        v2 = v6;
        v2 = (android.graphics.Rect) v0;
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v1, v2);
        v6 = result;
        if (v6 == null) goto L_00bc;
        return v0;
        v0 = v12.view; // android.view.View
        androidx.core.view.ViewCompat.setClipBounds(v0, v1);
        v0 = new androidx.transition.RectEvaluator();
        v6 = new android.graphics.Rect();
        v6 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v6);
        v0 = /* new androidx.transition.RectEvaluator(v6); */ androidx.transition.RectEvaluator.<init>(v0, v6);
        v6 = v12.view; // android.view.View
        v7 = androidx.transition.ViewUtils.CLIP_BOUNDS; // static android.util.Property
        v8 = 2;
        v8 = new android.graphics.Rect[v8];
        v0[v8] = v1;
        v0[v8] = v2;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v6, v7, v0, v8);
        v3 = result;
        if (v5 == null) goto L_0110;
        v4 = v12.view; // android.view.View
        v6 = new androidx.transition.ChangeClipBounds$1();
        v6 = /* new androidx.transition.ChangeClipBounds$1(v9, v4); */ androidx.transition.ChangeClipBounds$1.<init>(v6, v9, v4);
        android.animation.ObjectAnimator.addListener(v3, v6);
        return v3;
        return v0;
    }

    public void method_33742() {
        v1 = this;
        v0 = androidx.transition.ChangeClipBounds.sTransitionProperties; // static java.lang.String[]
        return v0;
    }

}
