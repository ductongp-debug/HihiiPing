package androidx.transition;

// Decompiled from: Landroidx/transition/ChangeScroll;
public class ChangeScroll extends androidx.transition.Transition {

    // --- Static Fields ---
    private static final java.lang.String[] PROPERTIES;
    private static java.lang.String PROPNAME_SCROLL_X;
    private static java.lang.String PROPNAME_SCROLL_Y;

    static {
        v0 = "android:changeScroll:x";
        androidx.transition.ChangeScroll.PROPNAME_SCROLL_X = v0; // static java.lang.String
        v0 = "android:changeScroll:y";
        androidx.transition.ChangeScroll.PROPNAME_SCROLL_Y = v0; // static java.lang.String
        v0 = "android:changeScroll:x";
        v1 = "android:changeScroll:y";
        // filled-new-array java.lang.String[](v0, v1)
        v0 = result;
        androidx.transition.ChangeScroll.PROPERTIES = v0; // static java.lang.String[]
        return;
    }

    public void ChangeScroll() {
        v0 = this;
        v0 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v0);
        return;
    }

    public void ChangeScroll(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.transition.Transition(v1, v2); */ androidx.transition.Transition.<init>(v0, v1, v2);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v3 = this;
        v4 = p0;
        v0 = v4.values; // java.util.Map
        v1 = v4.view; // android.view.View
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v1);
        v1 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v1);
        v1 = result;
        v2 = "android:changeScroll:x";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v0, v2, v1);
        v0 = v4.values; // java.util.Map
        v1 = v4.view; // android.view.View
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v1);
        v1 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v1);
        v1 = result;
        v2 = "android:changeScroll:y";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v0, v2, v1);
        return;
    }

    public void method_33798() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeScroll.captureValues(v0, v1);
        return;
    }

    public void method_33799() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeScroll.captureValues(v0, v1);
        return;
    }

    public void method_33801() {
        v12 = this;
        v13 = v20;
        v14 = v21;
        v15 = v22;
        if (v14 == null) goto L_00e8;
        if (v15 != null) goto L_001c;
        goto L_00e8;
        v0 = v15.view; // android.view.View
        v1 = v14.values; // java.util.Map
        v2 = "android:changeScroll:x";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v1 = result;
        v3 = v15.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v2);
        v2 = result;
        v2 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v2);
        v2 = result;
        v3 = v14.values; // java.util.Map
        v4 = "android:changeScroll:y";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v4);
        v3 = result;
        v3 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v3 = result;
        v5 = v15.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v5, v4);
        v4 = result;
        v4 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v4);
        v4 = result;
        v5 = 0;
        v6 = 0;
        v7 = 1;
        v8 = 0;
        v9 = 2;
        if (v1 == v2) goto L_00ba;
        android.view.View.setScrollX(v0, v1);
        v10 = new int[v9];
        v0[v10] = v1;
        v0[v10] = v2;
        v11 = "scrollX";
        // static: android.animation.ObjectAnimator.ofInt -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofInt(v0, v11, v10);
        v5 = result;
        if (v3 == v4) goto L_00de;
        android.view.View.setScrollY(v0, v3);
        v9 = new int[v9];
        v0[v9] = v3;
        v0[v9] = v4;
        v7 = "scrollY";
        // static: android.animation.ObjectAnimator.ofInt -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofInt(v0, v7, v9);
        v6 = result;
        // static: androidx.transition.TransitionUtils.mergeAnimators -> android.animation.Animator
        result = androidx.transition.TransitionUtils.mergeAnimators(v5, v6);
        v7 = result;
        return v7;
        v0 = 0;
        return v0;
    }

    public void method_33802() {
        v1 = this;
        v0 = androidx.transition.ChangeScroll.PROPERTIES; // static java.lang.String[]
        return v0;
    }

}
