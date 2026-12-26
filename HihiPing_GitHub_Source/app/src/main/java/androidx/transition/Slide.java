package androidx.transition;

// Decompiled from: Landroidx/transition/Slide;
public class Slide extends androidx.transition.Visibility {

    // --- Static Fields ---
    private static java.lang.String PROPNAME_SCREEN_POSITION;
    private static final android.animation.TimeInterpolator sAccelerate;
    private static final androidx.transition.Slide$CalculateSlide sCalculateBottom;
    private static final androidx.transition.Slide$CalculateSlide sCalculateEnd;
    private static final androidx.transition.Slide$CalculateSlide sCalculateLeft;
    private static final androidx.transition.Slide$CalculateSlide sCalculateRight;
    private static final androidx.transition.Slide$CalculateSlide sCalculateStart;
    private static final androidx.transition.Slide$CalculateSlide sCalculateTop;
    private static final android.animation.TimeInterpolator sDecelerate;

    // --- Instance Fields ---
    private androidx.transition.Slide$CalculateSlide mSlideCalculator;
    private int mSlideEdge;

    static {
        v0 = "android:slide:screenPosition";
        androidx.transition.Slide.PROPNAME_SCREEN_POSITION = v0; // static java.lang.String
        v0 = new android.view.animation.DecelerateInterpolator();
        v0 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v0);
        androidx.transition.Slide.sDecelerate = v0; // static android.animation.TimeInterpolator
        v0 = new android.view.animation.AccelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateInterpolator(); */ android.view.animation.AccelerateInterpolator.<init>(v0);
        androidx.transition.Slide.sAccelerate = v0; // static android.animation.TimeInterpolator
        v0 = new androidx.transition.Slide$1();
        v0 = /* new androidx.transition.Slide$1(); */ androidx.transition.Slide$1.<init>(v0);
        androidx.transition.Slide.sCalculateLeft = v0; // static androidx.transition.Slide$CalculateSlide
        v0 = new androidx.transition.Slide$2();
        v0 = /* new androidx.transition.Slide$2(); */ androidx.transition.Slide$2.<init>(v0);
        androidx.transition.Slide.sCalculateStart = v0; // static androidx.transition.Slide$CalculateSlide
        v0 = new androidx.transition.Slide$3();
        v0 = /* new androidx.transition.Slide$3(); */ androidx.transition.Slide$3.<init>(v0);
        androidx.transition.Slide.sCalculateTop = v0; // static androidx.transition.Slide$CalculateSlide
        v0 = new androidx.transition.Slide$4();
        v0 = /* new androidx.transition.Slide$4(); */ androidx.transition.Slide$4.<init>(v0);
        androidx.transition.Slide.sCalculateRight = v0; // static androidx.transition.Slide$CalculateSlide
        v0 = new androidx.transition.Slide$5();
        v0 = /* new androidx.transition.Slide$5(); */ androidx.transition.Slide$5.<init>(v0);
        androidx.transition.Slide.sCalculateEnd = v0; // static androidx.transition.Slide$CalculateSlide
        v0 = new androidx.transition.Slide$6();
        v0 = /* new androidx.transition.Slide$6(); */ androidx.transition.Slide$6.<init>(v0);
        androidx.transition.Slide.sCalculateBottom = v0; // static androidx.transition.Slide$CalculateSlide
        return;
    }

    public void Slide() {
        v1 = this;
        v1 = /* new androidx.transition.Visibility(); */ androidx.transition.Visibility.<init>(v1);
        v0 = androidx.transition.Slide.sCalculateBottom; // static androidx.transition.Slide$CalculateSlide
        v1.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        v0 = 80;
        v1.mSlideEdge = v0; // int
        androidx.transition.Slide.setSlideEdge(v1, v0);
        return;
    }

    public void Slide(int p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.transition.Visibility(); */ androidx.transition.Visibility.<init>(v1);
        v0 = androidx.transition.Slide.sCalculateBottom; // static androidx.transition.Slide$CalculateSlide
        v1.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        v0 = 80;
        v1.mSlideEdge = v0; // int
        androidx.transition.Slide.setSlideEdge(v1, v2);
        return;
    }

    public void Slide(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new androidx.transition.Visibility(v6, v7); */ androidx.transition.Visibility.<init>(v5, v6, v7);
        v0 = androidx.transition.Slide.sCalculateBottom; // static androidx.transition.Slide$CalculateSlide
        v5.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        v0 = 80;
        v5.mSlideEdge = v0; // int
        v1 = androidx.transition.Styleable.SLIDE; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v1);
        v1 = result;
        v2 = v7;
        v2 = (org.xmlpull.v1.XmlPullParser) v0;
        v3 = "slideEdge";
        v4 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v1, v2, v3, v4, v0);
        v0 = result;
        android.content.res.TypedArray.recycle(v1);
        androidx.transition.Slide.setSlideEdge(v5, v0);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.view; // android.view.View
        v1 = 2;
        v1 = new int[v1];
        android.view.View.getLocationOnScreen(v0, v1);
        v2 = v5.values; // java.util.Map
        v3 = "android:slide:screenPosition";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v3, v1);
        return;
    }

    public void method_34368() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility.captureEndValues(v0, v1);
        androidx.transition.Slide.captureValues(v0, v1);
        return;
    }

    public void method_34369() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility.captureStartValues(v0, v1);
        androidx.transition.Slide.captureValues(v0, v1);
        return;
    }

    public void method_34371() {
        v1 = this;
        v0 = v1.mSlideEdge; // int
        return v0;
    }

    public void method_34372() {
        v18 = this;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v22 = v30;
        v0 = v18;
        v1 = v19;
        v11 = v20;
        v12 = v22;
        if (v12 != null) goto L_002c;
        v2 = 0;
        return v2;
        v2 = v12.values; // java.util.Map
        v3 = "android:slide:screenPosition";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v3);
        v2 = result;
        v2 = (int[]) v0;
        v13 = v2;
        v13 = (int[]) v0;
        result = android.view.View.getTranslationX(v20); // float
        v14 = result;
        result = android.view.View.getTranslationY(v20); // float
        v15 = result;
        v2 = v0.mSlideCalculator; // androidx.transition.Slide$CalculateSlide
        // interface: androidx.transition.Slide$CalculateSlide.getGoneX -> float
        result = androidx.transition.Slide$CalculateSlide.getGoneX(v2, v1, v11);
        v16 = result;
        v2 = v0.mSlideCalculator; // androidx.transition.Slide$CalculateSlide
        // interface: androidx.transition.Slide$CalculateSlide.getGoneY -> float
        result = androidx.transition.Slide$CalculateSlide.getGoneY(v2, v1, v11);
        v17 = result;
        v2 = 0;
        v4 = v0[v13];
        v2 = 1;
        v5 = v0[v13];
        v10 = androidx.transition.Slide.sDecelerate; // static android.animation.TimeInterpolator
        v2 = v20;
        v3 = v22;
        v6 = v16;
        v7 = v17;
        v8 = v14;
        v9 = v15;
        result = androidx.transition.TranslationAnimationCreator.createAnimation(v2, v3, v4, v5, v6, v7, v8, v9, v10); // android.animation.Animator
        v2 = result;
        return v2;
    }

    public void method_34373() {
        v18 = this;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v22 = v30;
        v0 = v18;
        v1 = v19;
        v11 = v20;
        v12 = v21;
        if (v12 != null) goto L_002c;
        v2 = 0;
        return v2;
        v2 = v12.values; // java.util.Map
        v3 = "android:slide:screenPosition";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v3);
        v2 = result;
        v2 = (int[]) v0;
        v13 = v2;
        v13 = (int[]) v0;
        result = android.view.View.getTranslationX(v20); // float
        v14 = result;
        result = android.view.View.getTranslationY(v20); // float
        v15 = result;
        v2 = v0.mSlideCalculator; // androidx.transition.Slide$CalculateSlide
        // interface: androidx.transition.Slide$CalculateSlide.getGoneX -> float
        result = androidx.transition.Slide$CalculateSlide.getGoneX(v2, v1, v11);
        v16 = result;
        v2 = v0.mSlideCalculator; // androidx.transition.Slide$CalculateSlide
        // interface: androidx.transition.Slide$CalculateSlide.getGoneY -> float
        result = androidx.transition.Slide$CalculateSlide.getGoneY(v2, v1, v11);
        v17 = result;
        v2 = 0;
        v4 = v0[v13];
        v2 = 1;
        v5 = v0[v13];
        v10 = androidx.transition.Slide.sAccelerate; // static android.animation.TimeInterpolator
        v2 = v20;
        v3 = v21;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        result = androidx.transition.TranslationAnimationCreator.createAnimation(v2, v3, v4, v5, v6, v7, v8, v9, v10); // android.animation.Animator
        v2 = result;
        return v2;
    }

    public void method_34375() {
        v2 = this;
        v3 = v8;
        switch (v3) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Invalid slide direction";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = androidx.transition.Slide.sCalculateEnd; // static androidx.transition.Slide$CalculateSlide
        v2.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        goto L_005c;
        v0 = androidx.transition.Slide.sCalculateStart; // static androidx.transition.Slide$CalculateSlide
        v2.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        goto L_005c;
        v0 = androidx.transition.Slide.sCalculateBottom; // static androidx.transition.Slide$CalculateSlide
        v2.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        goto L_005c;
        v0 = androidx.transition.Slide.sCalculateTop; // static androidx.transition.Slide$CalculateSlide
        v2.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        goto L_005c;
        v0 = androidx.transition.Slide.sCalculateRight; // static androidx.transition.Slide$CalculateSlide
        v2.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        goto L_005c;
        v0 = androidx.transition.Slide.sCalculateLeft; // static androidx.transition.Slide$CalculateSlide
        v2.mSlideCalculator = v0; // androidx.transition.Slide$CalculateSlide
        v2.mSlideEdge = v3; // int
        v0 = new androidx.transition.SidePropagation();
        v0 = /* new androidx.transition.SidePropagation(); */ androidx.transition.SidePropagation.<init>(v0);
        androidx.transition.SidePropagation.setSide(v0, v3);
        androidx.transition.Slide.setPropagation(v2, v0);
        return;
        v0 = v0;
        v0 = v0;
        v0 = cmpg-double(v0, v0);
        v0[v0] = v0;
        v128 = v5;
        v0 = -v0;
        // filled-new-array/range byte()
        v0 = "str_1441792";
        return v0;
        v0 = result;
    }

}
