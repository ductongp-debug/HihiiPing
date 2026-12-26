package androidx.transition;

// Decompiled from: Landroidx/transition/Fade;
public class Fade extends androidx.transition.Visibility {

    // --- Static Fields ---
    public static final int IN;
    private static java.lang.String LOG_TAG;
    public static final int OUT;
    private static java.lang.String PROPNAME_TRANSITION_ALPHA;

    static {
        v0 = "Fade";
        androidx.transition.Fade.LOG_TAG = v0; // static java.lang.String
        v0 = "android:fade:transitionAlpha";
        androidx.transition.Fade.PROPNAME_TRANSITION_ALPHA = v0; // static java.lang.String
        return;
    }

    public void Fade() {
        v0 = this;
        v0 = /* new androidx.transition.Visibility(); */ androidx.transition.Visibility.<init>(v0);
        return;
    }

    public void Fade(int p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.transition.Visibility(); */ androidx.transition.Visibility.<init>(v0);
        androidx.transition.Fade.setMode(v0, v1);
        return;
    }

    public void Fade(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new androidx.transition.Visibility(v6, v7); */ androidx.transition.Visibility.<init>(v5, v6, v7);
        v0 = androidx.transition.Styleable.FADE; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v0);
        v0 = result;
        v1 = v7;
        v1 = (android.content.res.XmlResourceParser) v0;
        // virtual: androidx.transition.Fade.getMode -> int
        result = androidx.transition.Fade.getMode(v5);
        v2 = result;
        v3 = "fadingMode";
        v4 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v0, v1, v3, v4, v2);
        v1 = result;
        androidx.transition.Fade.setMode(v5, v1);
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    private android.animation.Animator createAnimation(android.view.View p0, float p1, float p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = cmpl-float(v5, v6);
        if (v0 != null) goto L_001c;
        v0 = 0;
        return v0;
        androidx.transition.ViewUtils.setTransitionAlpha(v4, v5);
        v0 = androidx.transition.ViewUtils.TRANSITION_ALPHA; // static android.util.Property
        v1 = 1;
        v1 = new float[v1];
        v2 = 0;
        v0[v1] = v6;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v4, v0, v1);
        v0 = result;
        v1 = new androidx.transition.Fade$FadeAnimatorListener();
        v1 = /* new androidx.transition.Fade$FadeAnimatorListener(v4); */ androidx.transition.Fade$FadeAnimatorListener.<init>(v1, v4);
        android.animation.ObjectAnimator.addListener(v0, v1);
        v2 = new androidx.transition.Fade$1();
        v2 = /* new androidx.transition.Fade$1(v3, v4); */ androidx.transition.Fade$1.<init>(v2, v3, v4);
        // virtual: androidx.transition.Fade.addListener -> androidx.transition.Transition
        result = androidx.transition.Fade.addListener(v3, v2);
        return v0;
    }

    private static float getStartAlpha(androidx.transition.TransitionValues p0, float p1) {
        v3 = p0;
        v4 = p1;
        v0 = v4;
        if (v3 == null) goto L_0030;
        v1 = v3.values; // java.util.Map
        v2 = "android:fade:transitionAlpha";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (java.lang.Float) v0;
        if (v1 == null) goto L_0030;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v1);
        v0 = result;
        return v0;
    }

    public void method_33969() {
        v3 = this;
        v4 = v9;
        androidx.transition.Visibility.captureStartValues(v3, v4);
        v0 = v4.values; // java.util.Map
        v1 = v4.view; // android.view.View
        // static: androidx.transition.ViewUtils.getTransitionAlpha -> float
        result = androidx.transition.ViewUtils.getTransitionAlpha(v1);
        v1 = result;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v1);
        v1 = result;
        v2 = "android:fade:transitionAlpha";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v0, v2, v1);
        return;
    }

    public void method_33973() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v0 = 0;
        // static: androidx.transition.Fade.getStartAlpha -> float
        result = androidx.transition.Fade.getStartAlpha(v6, v0);
        v0 = result;
        v1 = 1.0f; // 0x3f800000
        v2 = cmpl-float(v0, v1);
        if (v2 != null) goto L_002c;
        v0 = 0;
        // direct: androidx.transition.Fade.createAnimation -> android.animation.Animator
        result = androidx.transition.Fade.createAnimation(v3, v5, v0, v1);
        v1 = result;
        return v1;
    }

    public void method_33974() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        androidx.transition.ViewUtils.saveNonTransitionAlpha(v4);
        v0 = 1.0f; // 0x3f800000
        // static: androidx.transition.Fade.getStartAlpha -> float
        result = androidx.transition.Fade.getStartAlpha(v5, v0);
        v0 = result;
        v1 = 0;
        // direct: androidx.transition.Fade.createAnimation -> android.animation.Animator
        result = androidx.transition.Fade.createAnimation(v2, v4, v0, v1);
        v1 = result;
        return v1;
    }

}
