package androidx.transition;

// Decompiled from: Landroidx/transition/ChangeBounds;
public class ChangeBounds extends androidx.transition.Transition {

    // --- Static Fields ---
    private static final android.util.Property BOTTOM_RIGHT_ONLY_PROPERTY;
    private static final android.util.Property BOTTOM_RIGHT_PROPERTY;
    private static final android.util.Property DRAWABLE_ORIGIN_PROPERTY;
    private static final android.util.Property POSITION_PROPERTY;
    private static java.lang.String PROPNAME_BOUNDS;
    private static java.lang.String PROPNAME_CLIP;
    private static java.lang.String PROPNAME_PARENT;
    private static java.lang.String PROPNAME_WINDOW_X;
    private static java.lang.String PROPNAME_WINDOW_Y;
    private static final android.util.Property TOP_LEFT_ONLY_PROPERTY;
    private static final android.util.Property TOP_LEFT_PROPERTY;
    private static androidx.transition.RectEvaluator sRectEvaluator;
    private static final java.lang.String[] sTransitionProperties;

    // --- Instance Fields ---
    private boolean mReparent;
    private boolean mResizeClip;
    private int[] mTempLocation;

    static {
        v0 = "android:changeBounds:bounds";
        androidx.transition.ChangeBounds.PROPNAME_BOUNDS = v0; // static java.lang.String
        v0 = "android:changeBounds:clip";
        androidx.transition.ChangeBounds.PROPNAME_CLIP = v0; // static java.lang.String
        v0 = "android:changeBounds:parent";
        androidx.transition.ChangeBounds.PROPNAME_PARENT = v0; // static java.lang.String
        v0 = "android:changeBounds:windowX";
        androidx.transition.ChangeBounds.PROPNAME_WINDOW_X = v0; // static java.lang.String
        v0 = "android:changeBounds:windowY";
        androidx.transition.ChangeBounds.PROPNAME_WINDOW_Y = v0; // static java.lang.String
        v0 = "android:changeBounds:bounds";
        v1 = "android:changeBounds:clip";
        v2 = "android:changeBounds:parent";
        v3 = "android:changeBounds:windowX";
        v4 = "android:changeBounds:windowY";
        // filled-new-array java.lang.String[](v0, v1, v2, v3, v4)
        v0 = result;
        androidx.transition.ChangeBounds.sTransitionProperties = v0; // static java.lang.String[]
        v0 = new androidx.transition.ChangeBounds$1();
        v1 = android.graphics.PointF.class;
        v2 = "boundsOrigin";
        v0 = /* new androidx.transition.ChangeBounds$1(v1, v2); */ androidx.transition.ChangeBounds$1.<init>(v0, v1, v2);
        androidx.transition.ChangeBounds.DRAWABLE_ORIGIN_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.ChangeBounds$2();
        v1 = android.graphics.PointF.class;
        v2 = "topLeft";
        v0 = /* new androidx.transition.ChangeBounds$2(v1, v2); */ androidx.transition.ChangeBounds$2.<init>(v0, v1, v2);
        androidx.transition.ChangeBounds.TOP_LEFT_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.ChangeBounds$3();
        v1 = android.graphics.PointF.class;
        v3 = "bottomRight";
        v0 = /* new androidx.transition.ChangeBounds$3(v1, v3); */ androidx.transition.ChangeBounds$3.<init>(v0, v1, v3);
        androidx.transition.ChangeBounds.BOTTOM_RIGHT_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.ChangeBounds$4();
        v1 = android.graphics.PointF.class;
        v0 = /* new androidx.transition.ChangeBounds$4(v1, v3); */ androidx.transition.ChangeBounds$4.<init>(v0, v1, v3);
        androidx.transition.ChangeBounds.BOTTOM_RIGHT_ONLY_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.ChangeBounds$5();
        v1 = android.graphics.PointF.class;
        v0 = /* new androidx.transition.ChangeBounds$5(v1, v2); */ androidx.transition.ChangeBounds$5.<init>(v0, v1, v2);
        androidx.transition.ChangeBounds.TOP_LEFT_ONLY_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.ChangeBounds$6();
        v1 = android.graphics.PointF.class;
        v2 = "position";
        v0 = /* new androidx.transition.ChangeBounds$6(v1, v2); */ androidx.transition.ChangeBounds$6.<init>(v0, v1, v2);
        androidx.transition.ChangeBounds.POSITION_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.RectEvaluator();
        v0 = /* new androidx.transition.RectEvaluator(); */ androidx.transition.RectEvaluator.<init>(v0);
        androidx.transition.ChangeBounds.sRectEvaluator = v0; // static androidx.transition.RectEvaluator
        return;
    }

    public void ChangeBounds() {
        v1 = this;
        v1 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v1);
        v0 = 2;
        v0 = new int[v0];
        v1.mTempLocation = v0; // int[]
        v0 = 0;
        v1.mResizeClip = v0; // boolean
        v1.mReparent = v0; // boolean
        return;
    }

    public void ChangeBounds(android.content.Context p0, android.util.AttributeSet p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v4 = /* new androidx.transition.Transition(v5, v6); */ androidx.transition.Transition.<init>(v4, v5, v6);
        v0 = 2;
        v0 = new int[v0];
        v4.mTempLocation = v0; // int[]
        v0 = 0;
        v4.mResizeClip = v0; // boolean
        v4.mReparent = v0; // boolean
        v1 = androidx.transition.Styleable.CHANGE_BOUNDS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v1);
        v1 = result;
        v2 = v6;
        v2 = (android.content.res.XmlResourceParser) v0;
        v3 = "resizeClip";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedBoolean -> boolean
        result = androidx.core.content.res.TypedArrayUtils.getNamedBoolean(v1, v2, v3, v0, v0);
        v0 = result;
        android.content.res.TypedArray.recycle(v1);
        androidx.transition.ChangeBounds.setResizeClip(v4, v0);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v7 = this;
        v8 = p0;
        v0 = v8.view; // android.view.View
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v0);
        v1 = result;
        if (v1 != null) goto L_0030;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v1 = result;
        if (v1 != null) goto L_0030;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v1 = result;
        if (v1 == null) goto L_0100;
        v1 = v8.values; // java.util.Map
        v2 = new android.graphics.Rect();
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v3 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v4 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v0);
        v5 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v0);
        v6 = result;
        v2 = /* new android.graphics.Rect(v3, v4, v5, v6); */ android.graphics.Rect.<init>(v2, v3, v4, v5, v6);
        v3 = "android:changeBounds:bounds";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = v8.values; // java.util.Map
        v2 = v8.view; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v2 = result;
        v3 = "android:changeBounds:parent";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = v7.mReparent; // boolean
        if (v1 == null) goto L_00e0;
        v1 = v8.view; // android.view.View
        v2 = v7.mTempLocation; // int[]
        android.view.View.getLocationInWindow(v1, v2);
        v1 = v8.values; // java.util.Map
        v2 = v7.mTempLocation; // int[]
        v3 = 0;
        v2 = v0[v2];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v2 = result;
        v3 = "android:changeBounds:windowX";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = v8.values; // java.util.Map
        v2 = v7.mTempLocation; // int[]
        v3 = 1;
        v2 = v0[v2];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v2 = result;
        v3 = "android:changeBounds:windowY";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = v7.mResizeClip; // boolean
        if (v1 == null) goto L_0100;
        v1 = v8.values; // java.util.Map
        // static: androidx.core.view.ViewCompat.getClipBounds -> android.graphics.Rect
        result = androidx.core.view.ViewCompat.getClipBounds(v0);
        v2 = result;
        v3 = "android:changeBounds:clip";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        return;
    }

    private boolean parentMatches(android.view.View p0, android.view.View p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = 1;
        v1 = v5.mReparent; // boolean
        if (v1 == null) goto L_0040;
        v1 = 1;
        // virtual: androidx.transition.ChangeBounds.getMatchedTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.ChangeBounds.getMatchedTransitionValues(v5, v6, v1);
        v2 = result;
        v3 = 0;
        if (v2 != null) goto L_0032;
        if (v6 != v7) goto L_002c;
        goto L_002e;
        v1 = 0;
        v0 = v1;
        goto L_0040;
        v4 = v2.view; // android.view.View
        if (v7 != v4) goto L_003c;
        goto L_003e;
        v1 = 0;
        v0 = v1;
        return v0;
    }

    public void method_33714() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeBounds.captureValues(v0, v1);
        return;
    }

    public void method_33715() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeBounds.captureValues(v0, v1);
        return;
    }

    public void method_33717() {
        v38 = this;
        v39 = v46;
        v40 = v47;
        v41 = v48;
        v8 = v38;
        v9 = v40;
        v10 = v41;
        if (v9 == null) goto L_07a6;
        if (v10 != null) goto L_0032;
        v15 = v39;
        v12 = v10;
        v0 = 0;
        v10 = v8;
        goto L_07b0;
        v11 = v9.values; // java.util.Map
        v12 = v10.values; // java.util.Map
        v1 = "android:changeBounds:parent";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v11, v1);
        v2 = result;
        v13 = v2;
        v13 = (android.view.ViewGroup) v0;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v12, v1);
        v1 = result;
        v14 = v1;
        v14 = (android.view.ViewGroup) v0;
        if (v13 == null) goto L_078a;
        if (v14 != null) goto L_0080;
        v15 = v39;
        v18 = v11;
        v19 = v12;
        v20 = v13;
        v21 = v14;
        v12 = v10;
        v10 = v8;
        goto L_07a2;
        v15 = v10.view; // android.view.View
        // direct: androidx.transition.ChangeBounds.parentMatches -> boolean
        result = androidx.transition.ChangeBounds.parentMatches(v8, v13, v14);
        v1 = result;
        if (v1 == null) goto L_05f4;
        v1 = v9.values; // java.util.Map
        v3 = "android:changeBounds:bounds";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v3);
        v1 = result;
        v6 = v1;
        v6 = (android.graphics.Rect) v0;
        v1 = v10.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v3);
        v1 = result;
        v5 = v1;
        v5 = (android.graphics.Rect) v0;
        v4 = v6.left; // int
        v1 = v5.left; // int
        v3 = v6.top; // int
        v7 = v5.top; // int
        v2 = v6.right; // int
        v18 = v11;
        v11 = v5.right; // int
        v19 = v12;
        v12 = v6.bottom; // int
        v20 = v13;
        v13 = v5.bottom; // int
        v21 = v14;
        v14 = v2 - v4;
        v22 = v6;
        v6 = v12 - v3;
        v23 = v5;
        v5 = v11 - v1;
        v0 = v13 - v7;
        v25 = v15;
        v15 = v9.values; // java.util.Map
        v9 = "android:changeBounds:clip";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v15, v9);
        v15 = result;
        v15 = (android.graphics.Rect) v0;
        v8 = v10.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v8, v9);
        v8 = result;
        v8 = (android.graphics.Rect) v0;
        v9 = 0;
        if (v14 == null) goto L_0136;
        if (v6 != null) goto L_013e;
        if (v5 == null) goto L_0156;
        if (v0 == null) goto L_0156;
        if (v4 != v1) goto L_0146;
        if (v3 == v7) goto L_014a;
        v9 = v9 + 1;
        if (v2 != v11) goto L_0152;
        if (v12 == v13) goto L_0156;
        v9 = v9 + 1;
        if (v15 == null) goto L_0166;
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v15, v8);
        v26 = result;
        if (v26 == null) goto L_016e;
        if (v15 != null) goto L_0172;
        if (v8 == null) goto L_0172;
        v9 = v9 + 1;
        if (v9 <= 0) goto L_05aa;
        v10 = v38;
        v26 = v15;
        v15 = v10.mResizeClip; // boolean
        v27 = v8;
        v8 = 2;
        if (v15 != null) goto L_03ce;
        v15 = v25;
        androidx.transition.ViewUtils.setLeftTopRightBottom(v15, v4, v3, v2, v12);
        if (v9 != v8) goto L_02ec;
        if (v14 != v5) goto L_020e;
        if (v6 != v0) goto L_020e;
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v8 = result;
        v25 = v9;
        v9 = (float) v4;
        v28 = v0;
        v0 = (float) v3;
        v29 = v6;
        v6 = (float) v1;
        v30 = v5;
        v5 = (float) v7;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v8, v9, v0, v6, v5);
        v0 = result;
        v5 = androidx.transition.ChangeBounds.POSITION_PROPERTY; // static android.util.Property
        // static: androidx.transition.ObjectAnimatorUtils.ofPointF -> android.animation.ObjectAnimator
        result = androidx.transition.ObjectAnimatorUtils.ofPointF(v15, v5, v0);
        v0 = result;
        v33 = v1;
        v17 = v2;
        v16 = v7;
        v37 = v11;
        v34 = v14;
        v8 = v15;
        v15 = v26;
        v32 = v28;
        v36 = v29;
        v35 = v30;
        v11 = 1;
        v30 = v3;
        v28 = v4;
        v29 = v12;
        goto L_0576;
        v28 = v0;
        v30 = v5;
        v29 = v6;
        v25 = v9;
        v0 = new androidx.transition.ChangeBounds$ViewBounds();
        v0 = /* new androidx.transition.ChangeBounds$ViewBounds(v15); */ androidx.transition.ChangeBounds$ViewBounds.<init>(v0, v15);
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v5 = result;
        v6 = (float) v4;
        v9 = (float) v3;
        v8 = (float) v1;
        v31 = v14;
        v14 = (float) v7;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v5, v6, v9, v8, v14);
        v5 = result;
        v6 = androidx.transition.ChangeBounds.TOP_LEFT_PROPERTY; // static android.util.Property
        // static: androidx.transition.ObjectAnimatorUtils.ofPointF -> android.animation.ObjectAnimator
        result = androidx.transition.ObjectAnimatorUtils.ofPointF(v0, v6, v5);
        v6 = result;
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v8 = result;
        v9 = (float) v2;
        v14 = (float) v12;
        v32 = v5;
        v5 = (float) v11;
        v33 = v15;
        v15 = (float) v13;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v8, v9, v14, v5, v15);
        v5 = result;
        v8 = androidx.transition.ChangeBounds.BOTTOM_RIGHT_PROPERTY; // static android.util.Property
        // static: androidx.transition.ObjectAnimatorUtils.ofPointF -> android.animation.ObjectAnimator
        result = androidx.transition.ObjectAnimatorUtils.ofPointF(v0, v8, v5);
        v8 = result;
        v9 = new android.animation.AnimatorSet();
        v9 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v9);
        v14 = 2;
        v14 = new android.animation.Animator[v14];
        v15 = 0;
        v0[v14] = v6;
        v15 = 1;
        v0[v14] = v8;
        android.animation.AnimatorSet.playTogether(v9, v14);
        v14 = v9;
        v15 = new androidx.transition.ChangeBounds$7();
        v15 = /* new androidx.transition.ChangeBounds$7(v10, v0); */ androidx.transition.ChangeBounds$7.<init>(v15, v10, v0);
        android.animation.AnimatorSet.addListener(v9, v15);
        v17 = v2;
        v16 = v7;
        v37 = v11;
        v0 = v14;
        v15 = v26;
        v32 = v28;
        v36 = v29;
        v35 = v30;
        v34 = v31;
        v8 = v33;
        v11 = 1;
        v33 = v1;
        v30 = v3;
        v28 = v4;
        v29 = v12;
        goto L_0576;
        v28 = v0;
        v30 = v5;
        v29 = v6;
        v25 = v9;
        v31 = v14;
        v33 = v15;
        if (v4 != v1) goto L_0370;
        if (v3 == v7) goto L_0312;
        v8 = v33;
        goto L_0374;
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v0 = result;
        v5 = (float) v2;
        v6 = (float) v12;
        v8 = (float) v11;
        v9 = (float) v13;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v0, v5, v6, v8, v9);
        v0 = result;
        v5 = androidx.transition.ChangeBounds.BOTTOM_RIGHT_ONLY_PROPERTY; // static android.util.Property
        v8 = v33;
        // static: androidx.transition.ObjectAnimatorUtils.ofPointF -> android.animation.ObjectAnimator
        result = androidx.transition.ObjectAnimatorUtils.ofPointF(v8, v5, v0);
        v0 = result;
        v33 = v1;
        v17 = v2;
        v16 = v7;
        v37 = v11;
        v15 = v26;
        v32 = v28;
        v36 = v29;
        v35 = v30;
        v34 = v31;
        v11 = 1;
        v30 = v3;
        v28 = v4;
        v29 = v12;
        goto L_0576;
        v8 = v33;
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v0 = result;
        v5 = (float) v4;
        v6 = (float) v3;
        v9 = (float) v1;
        v14 = (float) v7;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v0, v5, v6, v9, v14);
        v0 = result;
        v5 = androidx.transition.ChangeBounds.TOP_LEFT_ONLY_PROPERTY; // static android.util.Property
        // static: androidx.transition.ObjectAnimatorUtils.ofPointF -> android.animation.ObjectAnimator
        result = androidx.transition.ObjectAnimatorUtils.ofPointF(v8, v5, v0);
        v0 = result;
        v33 = v1;
        v17 = v2;
        v16 = v7;
        v37 = v11;
        v15 = v26;
        v32 = v28;
        v36 = v29;
        v35 = v30;
        v34 = v31;
        v11 = 1;
        v30 = v3;
        v28 = v4;
        v29 = v12;
        goto L_0576;
        v28 = v0;
        v30 = v5;
        v29 = v6;
        v31 = v14;
        v8 = v25;
        v25 = v9;
        v9 = v31;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v5);
        v14 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v0);
        v15 = result;
        v28 = v2;
        v2 = v4 + v14;
        v29 = v12;
        v12 = v3 + v15;
        androidx.transition.ViewUtils.setLeftTopRightBottom(v8, v4, v3, v2, v12);
        v2 = 0;
        if (v4 != v1) goto L_042e;
        if (v3 == v7) goto L_041e;
        goto L_042e;
        v33 = v1;
        v12 = v2;
        v32 = v3;
        v31 = v4;
        goto L_0464;
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v12 = result;
        v30 = v2;
        v2 = (float) v4;
        v31 = v4;
        v4 = (float) v3;
        v32 = v3;
        v3 = (float) v1;
        v33 = v1;
        v1 = (float) v7;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v12, v2, v4, v3, v1);
        v1 = result;
        v2 = androidx.transition.ChangeBounds.POSITION_PROPERTY; // static android.util.Property
        // static: androidx.transition.ObjectAnimatorUtils.ofPointF -> android.animation.ObjectAnimator
        result = androidx.transition.ObjectAnimatorUtils.ofPointF(v8, v2, v1);
        v2 = result;
        v12 = v2;
        v30 = v32;
        v3 = v27;
        if (v26 != null) goto L_0480;
        v1 = new android.graphics.Rect();
        v2 = 0;
        v1 = /* new android.graphics.Rect(v2, v2, v9, v6); */ android.graphics.Rect.<init>(v1, v2, v2, v9, v6);
        v4 = v1;
        goto L_0486;
        v2 = 0;
        v4 = v26;
        if (v27 != null) goto L_0498;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(v2, v2, v5, v0); */ android.graphics.Rect.<init>(v1, v2, v2, v5, v0);
        v2 = v1;
        goto L_049c;
        v2 = v27;
        v1 = 0;
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v4, v2);
        v26 = result;
        if (v26 != null) goto L_0538;
        androidx.core.view.ViewCompat.setClipBounds(v8, v4);
        v32 = v0;
        v0 = androidx.transition.ChangeBounds.sRectEvaluator; // static androidx.transition.RectEvaluator
        v26 = v1;
        v1 = 2;
        v1 = new java.lang.Object[v1];
        v17 = 0;
        v0[v1] = v4;
        v16 = 1;
        v0[v1] = v2;
        v17 = v2;
        v2 = "clipBounds";
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v8, v2, v0, v1);
        v2 = result;
        v1 = new androidx.transition.ChangeBounds$8();
        v0 = v1;
        v34 = v9;
        v9 = v1;
        v1 = v38;
        v24 = v14;
        v27 = v17;
        v17 = v28;
        v14 = v2;
        v2 = v8;
        v28 = v31;
        v31 = v4;
        v4 = v33;
        v35 = v5;
        v5 = v7;
        v36 = v6;
        v6 = v11;
        v16 = v7;
        v37 = v11;
        v11 = 1;
        v7 = v13;
        androidx.transition.ChangeBounds$8.<init>(v0, v1, v2, v3, v4, v5, v6, v7);
        android.animation.ObjectAnimator.addListener(v14, v9);
        v1 = v14;
        goto L_056a;
        v32 = v0;
        v26 = v1;
        v27 = v2;
        v35 = v5;
        v36 = v6;
        v16 = v7;
        v34 = v9;
        v37 = v11;
        v24 = v14;
        v17 = v28;
        v28 = v31;
        v11 = 1;
        v31 = v4;
        // static: androidx.transition.TransitionUtils.mergeAnimators -> android.animation.Animator
        result = androidx.transition.TransitionUtils.mergeAnimators(v12, v1);
        v0 = result;
        v15 = v31;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v8);
        v1 = result;
        v1 = (v1 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_05a8;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v8);
        v1 = result;
        v1 = (android.view.ViewGroup) v0;
        androidx.transition.ViewGroupUtils.suppressLayout(v1, v11);
        v2 = new androidx.transition.ChangeBounds$9();
        v2 = /* new androidx.transition.ChangeBounds$9(v10, v1); */ androidx.transition.ChangeBounds$9.<init>(v2, v10, v1);
        // virtual: androidx.transition.ChangeBounds.addListener -> androidx.transition.Transition
        result = androidx.transition.ChangeBounds.addListener(v10, v2);
        return v0;
        v10 = v38;
        v32 = v0;
        v33 = v1;
        v17 = v2;
        v30 = v3;
        v28 = v4;
        v35 = v5;
        v36 = v6;
        v16 = v7;
        v27 = v8;
        v37 = v11;
        v29 = v12;
        v34 = v14;
        v26 = v15;
        v8 = v25;
        v25 = v9;
        v6 = v40;
        v12 = v41;
        goto L_0688;
        v10 = v8;
        v18 = v11;
        v19 = v12;
        v20 = v13;
        v21 = v14;
        v8 = v15;
        v11 = 1;
        v6 = v40;
        v0 = v6.values; // java.util.Map
        v1 = "android:changeBounds:windowX";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v1);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v7 = result;
        v0 = v6.values; // java.util.Map
        v2 = "android:changeBounds:windowY";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v2);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v9 = result;
        v12 = v41;
        v0 = v12.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v1);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v13 = result;
        v0 = v12.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v2);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v14 = result;
        if (v7 != v13) goto L_068c;
        if (v9 == v14) goto L_0688;
        goto L_068c;
        v0 = 0;
        return v0;
        v0 = v10.mTempLocation; // int[]
        v15 = v39;
        android.view.ViewGroup.getLocationInWindow(v15, v0);
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v8);
        v0 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v8);
        v1 = result;
        v2 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v0, v1, v2);
        v5 = result;
        v0 = new android.graphics.Canvas();
        v0 = /* new android.graphics.Canvas(v5); */ android.graphics.Canvas.<init>(v0, v5);
        v4 = v0;
        android.view.View.draw(v8, v4);
        v0 = new android.graphics.drawable.BitmapDrawable();
        v0 = /* new android.graphics.drawable.BitmapDrawable(v5); */ android.graphics.drawable.BitmapDrawable.<init>(v0, v5);
        v3 = v0;
        // static: androidx.transition.ViewUtils.getTransitionAlpha -> float
        result = androidx.transition.ViewUtils.getTransitionAlpha(v8);
        v16 = result;
        v0 = 0;
        androidx.transition.ViewUtils.setTransitionAlpha(v8, v0);
        result = androidx.transition.ViewUtils.getOverlay(v39); // androidx.transition.ViewOverlayImpl
        v0 = result;
        androidx.transition.ViewOverlayImpl.add(v0, v3);
        result = androidx.transition.ChangeBounds.getPathMotion(v38); // androidx.transition.PathMotion
        v0 = result;
        v1 = v10.mTempLocation; // int[]
        v2 = 0;
        v1 = v1[v1];
        v2 = v7 - v17;
        v2 = (float) v2;
        v1 = v1[v1];
        v11 = v9 - v17;
        v11 = (float) v11;
        v17 = 0;
        v6 = v1[v1];
        v24 = v4;
        v4 = v13 - v22;
        v4 = (float) v4;
        v22 = v5;
        v5 = 1;
        v1 = v0[v1];
        v1 = v14 - v1;
        v1 = (float) v1;
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v0, v2, v11, v4, v1);
        v11 = result;
        v0 = androidx.transition.ChangeBounds.DRAWABLE_ORIGIN_PROPERTY; // static android.util.Property
        // static: androidx.transition.PropertyValuesHolderUtils.ofPointF -> android.animation.PropertyValuesHolder
        result = androidx.transition.PropertyValuesHolderUtils.ofPointF(v0, v11);
        v23 = result;
        v0 = new android.animation.PropertyValuesHolder[v5];
        v1 = 0;
        v1[v0] = v7;
        // static: android.animation.ObjectAnimator.ofPropertyValuesHolder -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofPropertyValuesHolder(v3, v0);
        v5 = result;
        v4 = new androidx.transition.ChangeBounds$10();
        v0 = v4;
        v1 = v38;
        v2 = v39;
        v17 = v3;
        v6 = v4;
        v4 = v8;
        v25 = v7;
        v7 = v5;
        v5 = v16;
        androidx.transition.ChangeBounds$10.<init>(v0, v1, v2, v3, v4, v5);
        android.animation.ObjectAnimator.addListener(v7, v6);
        return v7;
        v15 = v39;
        v18 = v11;
        v19 = v12;
        v20 = v13;
        v21 = v14;
        v12 = v10;
        v10 = v8;
        v0 = 0;
        return v0;
        v15 = v39;
        v12 = v10;
        v0 = 0;
        v10 = v8;
        return v0;
    }

    public void method_33720() {
        v1 = this;
        v0 = v1.mResizeClip; // boolean
        return v0;
    }

    public void method_33721() {
        v1 = this;
        v0 = androidx.transition.ChangeBounds.sTransitionProperties; // static java.lang.String[]
        return v0;
    }

    public void method_33723() {
        v0 = this;
        v1 = v6;
        v0.mResizeClip = v1; // boolean
        return;
    }

}
