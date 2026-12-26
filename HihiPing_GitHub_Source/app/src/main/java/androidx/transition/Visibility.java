package androidx.transition;

// Decompiled from: Landroidx/transition/Visibility;
public abstract class Visibility extends androidx.transition.Transition {

    // --- Static Fields ---
    public static final int MODE_IN;
    public static final int MODE_OUT;
    private static java.lang.String PROPNAME_PARENT;
    private static java.lang.String PROPNAME_SCREEN_LOCATION;
    static java.lang.String PROPNAME_VISIBILITY;
    private static final java.lang.String[] sTransitionProperties;

    // --- Instance Fields ---
    private int mMode;

    static {
        v0 = "android:visibility:parent";
        androidx.transition.Visibility.PROPNAME_PARENT = v0; // static java.lang.String
        v0 = "android:visibility:screenLocation";
        androidx.transition.Visibility.PROPNAME_SCREEN_LOCATION = v0; // static java.lang.String
        v0 = "android:visibility:visibility";
        androidx.transition.Visibility.PROPNAME_VISIBILITY = v0; // static java.lang.String
        v0 = "android:visibility:visibility";
        v1 = "android:visibility:parent";
        // filled-new-array java.lang.String[](v0, v1)
        v0 = result;
        androidx.transition.Visibility.sTransitionProperties = v0; // static java.lang.String[]
        return;
    }

    public void Visibility() {
        v1 = this;
        v1 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v1);
        v0 = 3;
        v1.mMode = v0; // int
        return;
    }

    public void Visibility(android.content.Context p0, android.util.AttributeSet p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v4 = /* new androidx.transition.Transition(v5, v6); */ androidx.transition.Transition.<init>(v4, v5, v6);
        v0 = 3;
        v4.mMode = v0; // int
        v0 = androidx.transition.Styleable.VISIBILITY_TRANSITION; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v0);
        v0 = result;
        v1 = v6;
        v1 = (android.content.res.XmlResourceParser) v0;
        v2 = "transitionVisibilityMode";
        v3 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v0, v1, v2, v3, v3);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        if (v1 == null) goto L_004a;
        androidx.transition.Visibility.setMode(v4, v1);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.view; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v0 = result;
        v1 = v5.values; // java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v2 = result;
        v3 = "android:visibility:visibility";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = v5.values; // java.util.Map
        v2 = v5.view; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v2 = result;
        v3 = "android:visibility:parent";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = 2;
        v1 = new int[v1];
        v2 = v5.view; // android.view.View
        android.view.View.getLocationOnScreen(v2, v1);
        v2 = v5.values; // java.util.Map
        v3 = "android:visibility:screenLocation";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v3, v1);
        return;
    }

    private androidx.transition.Visibility$VisibilityInfo getVisibilityChangeInfo(androidx.transition.TransitionValues p0, androidx.transition.TransitionValues p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = new androidx.transition.Visibility$VisibilityInfo();
        v0 = /* new androidx.transition.Visibility$VisibilityInfo(); */ androidx.transition.Visibility$VisibilityInfo.<init>(v0);
        v1 = 0;
        v0.mVisibilityChange = v1; // boolean
        v0.mFadeIn = v1; // boolean
        v2 = "android:visibility:parent";
        v3 = 0;
        v4 = -1;
        v5 = "android:visibility:visibility";
        if (v8 == null) goto L_0076;
        v6 = v8.values; // java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v6, v5);
        v6 = result;
        if (v6 == null) goto L_0076;
        v6 = v8.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v6, v5);
        v6 = result;
        v6 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v6);
        v6 = result;
        v0.mStartVisibility = v6; // int
        v6 = v8.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v6, v2);
        v6 = result;
        v6 = (android.view.ViewGroup) v0;
        v0.mStartParent = v6; // android.view.ViewGroup
        goto L_007e;
        v0.mStartVisibility = v4; // int
        v0.mStartParent = v3; // android.view.ViewGroup
        if (v9 == null) goto L_00c4;
        v6 = v9.values; // java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v6, v5);
        v6 = result;
        if (v6 == null) goto L_00c4;
        v3 = v9.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v5);
        v3 = result;
        v3 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v3 = result;
        v0.mEndVisibility = v3; // int
        v3 = v9.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v2);
        v2 = result;
        v2 = (android.view.ViewGroup) v0;
        v0.mEndParent = v2; // android.view.ViewGroup
        goto L_00cc;
        v0.mEndVisibility = v4; // int
        v0.mEndParent = v3; // android.view.ViewGroup
        v2 = 1;
        if (v8 == null) goto L_0144;
        if (v9 == null) goto L_0144;
        v3 = v0.mStartVisibility; // int
        v4 = v0.mEndVisibility; // int
        if (v3 != v4) goto L_00f0;
        v3 = v0.mStartParent; // android.view.ViewGroup
        v4 = v0.mEndParent; // android.view.ViewGroup
        if (v3 != v4) goto L_00f0;
        return v0;
        v3 = v0.mStartVisibility; // int
        v4 = v0.mEndVisibility; // int
        if (v3 == v4) goto L_0120;
        v3 = v0.mStartVisibility; // int
        if (v3 != null) goto L_010e;
        v0.mFadeIn = v1; // boolean
        v0.mVisibilityChange = v2; // boolean
        goto L_016e;
        v1 = v0.mEndVisibility; // int
        if (v1 != null) goto L_016e;
        v0.mFadeIn = v2; // boolean
        v0.mVisibilityChange = v2; // boolean
        goto L_016e;
        v3 = v0.mEndParent; // android.view.ViewGroup
        if (v3 != null) goto L_0132;
        v0.mFadeIn = v1; // boolean
        v0.mVisibilityChange = v2; // boolean
        goto L_016e;
        v1 = v0.mStartParent; // android.view.ViewGroup
        if (v1 != null) goto L_016e;
        v0.mFadeIn = v2; // boolean
        v0.mVisibilityChange = v2; // boolean
        goto L_016e;
        if (v8 != null) goto L_015a;
        v3 = v0.mEndVisibility; // int
        if (v3 != null) goto L_015a;
        v0.mFadeIn = v2; // boolean
        v0.mVisibilityChange = v2; // boolean
        goto L_016e;
        if (v9 != null) goto L_016e;
        v3 = v0.mStartVisibility; // int
        if (v3 != null) goto L_016e;
        v0.mFadeIn = v1; // boolean
        v0.mVisibilityChange = v2; // boolean
        return v0;
    }

    public void method_35144() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility.captureValues(v0, v1);
        return;
    }

    public void method_35145() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility.captureValues(v0, v1);
        return;
    }

    public void method_35147() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        // direct: androidx.transition.Visibility.getVisibilityChangeInfo -> androidx.transition.Visibility$VisibilityInfo
        result = androidx.transition.Visibility.getVisibilityChangeInfo(v8, v10, v11);
        v0 = result;
        v1 = v0.mVisibilityChange; // boolean
        if (v1 == null) goto L_006c;
        v1 = v0.mStartParent; // android.view.ViewGroup
        if (v1 != null) goto L_0030;
        v1 = v0.mEndParent; // android.view.ViewGroup
        if (v1 == null) goto L_006c;
        v1 = v0.mFadeIn; // boolean
        if (v1 == null) goto L_0052;
        v5 = v0.mStartVisibility; // int
        v7 = v0.mEndVisibility; // int
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v6 = v11;
        result = androidx.transition.Visibility.onAppear(v2, v3, v4, v5, v6, v7); // android.animation.Animator
        v1 = result;
        return v1;
        v5 = v0.mStartVisibility; // int
        v7 = v0.mEndVisibility; // int
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v6 = v11;
        result = androidx.transition.Visibility.onDisappear(v2, v3, v4, v5, v6, v7); // android.animation.Animator
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public void method_35149() {
        v1 = this;
        v0 = v1.mMode; // int
        return v0;
    }

    public void method_35150() {
        v1 = this;
        v0 = androidx.transition.Visibility.sTransitionProperties; // static java.lang.String[]
        return v0;
    }

    public void method_35153() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = 0;
        if (v5 != null) goto L_0018;
        if (v6 != null) goto L_0018;
        return v0;
        if (v5 == null) goto L_0044;
        if (v6 == null) goto L_0044;
        v1 = v6.values; // java.util.Map
        v2 = "android:visibility:visibility";
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v1, v2);
        v1 = result;
        v3 = v5.values; // java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v3, v2);
        v2 = result;
        if (v1 == v2) goto L_0044;
        return v0;
        // direct: androidx.transition.Visibility.getVisibilityChangeInfo -> androidx.transition.Visibility$VisibilityInfo
        result = androidx.transition.Visibility.getVisibilityChangeInfo(v4, v5, v6);
        v1 = result;
        v2 = v1.mVisibilityChange; // boolean
        if (v2 == null) goto L_0066;
        v2 = v1.mStartVisibility; // int
        if (v2 == null) goto L_0064;
        v2 = v1.mEndVisibility; // int
        if (v2 != null) goto L_0066;
        v0 = 1;
        return v0;
    }

    public void method_35154() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        if (v5 != null) goto L_0010;
        return v0;
        v1 = v5.values; // java.util.Map
        v2 = "android:visibility:visibility";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v1 = result;
        v2 = v5.values; // java.util.Map
        v3 = "android:visibility:parent";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v3);
        v2 = result;
        v2 = (android.view.View) v0;
        if (v1 != null) goto L_004e;
        if (v2 == null) goto L_004e;
        v0 = 1;
        return v0;
    }

    public void method_35155() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = 0;
        return v0;
    }

    public void method_35156() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = v6.mMode; // int
        v1 = 1;
        v0 &= v1;
        v2 = 0;
        if (v0 != v1) goto L_0074;
        if (v10 != null) goto L_002c;
        goto L_0074;
        if (v8 != null) goto L_0066;
        v0 = v10.view; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = 0;
        // virtual: androidx.transition.Visibility.getMatchedTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.Visibility.getMatchedTransitionValues(v6, v0, v1);
        v3 = result;
        // virtual: androidx.transition.Visibility.getTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.Visibility.getTransitionValues(v6, v0, v1);
        v1 = result;
        // direct: androidx.transition.Visibility.getVisibilityChangeInfo -> androidx.transition.Visibility$VisibilityInfo
        result = androidx.transition.Visibility.getVisibilityChangeInfo(v6, v3, v1);
        v4 = result;
        v5 = v4.mVisibilityChange; // boolean
        if (v5 == null) goto L_0066;
        return v2;
        v0 = v10.view; // android.view.View
        // virtual: androidx.transition.Visibility.onAppear -> android.animation.Animator
        result = androidx.transition.Visibility.onAppear(v6, v7, v0, v8, v10);
        v0 = result;
        return v0;
        return v2;
    }

    public void method_35157() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = 0;
        return v0;
    }

    public void method_35158() {
        v19 = this;
        v20 = v29;
        v21 = v30;
        v22 = v31;
        v23 = v32;
        v24 = v33;
        v0 = v19;
        v1 = v20;
        v2 = v21;
        v3 = v23;
        v4 = v0.mMode; // int
        v5 = 2;
        v4 &= v5;
        v6 = 0;
        if (v4 == v5) goto L_0038;
        return v6;
        if (v2 == null) goto L_0042;
        v4 = v2.view; // android.view.View
        goto L_0044;
        v4 = v6;
        if (v3 == null) goto L_004e;
        v7 = v3.view; // android.view.View
        goto L_0050;
        v7 = v6;
        v8 = 0;
        v9 = 0;
        v10 = 1;
        if (v7 == null) goto L_00aa;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v7);
        v11 = result;
        if (v11 != null) goto L_006c;
        v12 = v24;
        goto L_00ae;
        v11 = 4;
        v12 = v24;
        if (v12 != v11) goto L_007c;
        v9 = v7;
        goto L_0146;
        if (v4 != v7) goto L_0086;
        v9 = v7;
        goto L_0146;
        v11 = v0.mCanRemoveViews; // boolean
        if (v11 == null) goto L_0092;
        v8 = v4;
        goto L_0146;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v11 = result;
        v11 = (android.view.View) v0;
        // static: androidx.transition.TransitionUtils.copyViewImage -> android.view.View
        result = androidx.transition.TransitionUtils.copyViewImage(v1, v4, v11);
        v8 = result;
        goto L_0146;
        v12 = v24;
        if (v7 == null) goto L_00b6;
        v8 = v7;
        goto L_0146;
        if (v4 == null) goto L_0146;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v11 = result;
        if (v11 != null) goto L_00ca;
        v8 = v4;
        goto L_0146;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v11 = result;
        v11 = (v11 instanceof android.view.View) ? 1 : 0;
        if (v11 == null) goto L_0146;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v11 = result;
        v11 = (android.view.View) v0;
        // virtual: androidx.transition.Visibility.getTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.Visibility.getTransitionValues(v0, v11, v10);
        v13 = result;
        // virtual: androidx.transition.Visibility.getMatchedTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.Visibility.getMatchedTransitionValues(v0, v11, v10);
        v14 = result;
        // direct: androidx.transition.Visibility.getVisibilityChangeInfo -> androidx.transition.Visibility$VisibilityInfo
        result = androidx.transition.Visibility.getVisibilityChangeInfo(v0, v13, v14);
        v15 = result;
        v6 = v15.mVisibilityChange; // boolean
        if (v6 != null) goto L_0114;
        // static: androidx.transition.TransitionUtils.copyViewImage -> android.view.View
        result = androidx.transition.TransitionUtils.copyViewImage(v1, v4, v11);
        v6 = result;
        v8 = v6;
        goto L_0146;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v11);
        v6 = result;
        if (v6 != null) goto L_0146;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v11);
        v6 = result;
        v5 = -1;
        if (v6 == v5) goto L_0146;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v1, v6);
        v5 = result;
        if (v5 == null) goto L_0146;
        v5 = v0.mCanRemoveViews; // boolean
        if (v5 == null) goto L_0146;
        v5 = v4;
        v8 = v5;
        v5 = v24;
        v6 = 0;
        if (v8 == null) goto L_0200;
        if (v2 == null) goto L_0200;
        v11 = v2.values; // java.util.Map
        v13 = "android:visibility:screenLocation";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v11, v13);
        v11 = result;
        v11 = (int[]) v0;
        v11 = (int[]) v0;
        v13 = v0[v11];
        v14 = v0[v11];
        v15 = 2;
        v15 = new int[v15];
        android.view.ViewGroup.getLocationOnScreen(v1, v15);
        v6 = v0[v15];
        v6 = v13 - v6;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v16 = result;
        v6 = v6 - v16;
        android.view.View.offsetLeftAndRight(v8, v6);
        v6 = v0[v15];
        v6 = v14 - v6;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v10 = result;
        v6 -= v10;
        android.view.View.offsetTopAndBottom(v8, v6);
        result = androidx.transition.ViewGroupUtils.getOverlay(v20); // androidx.transition.ViewGroupOverlayImpl
        v6 = result;
        androidx.transition.ViewGroupOverlayImpl.add(v6, v8);
        // virtual: androidx.transition.Visibility.onDisappear -> android.animation.Animator
        result = androidx.transition.Visibility.onDisappear(v0, v1, v8, v2, v3);
        v10 = result;
        if (v10 != null) goto L_01de;
        androidx.transition.ViewGroupOverlayImpl.remove(v6, v8);
        v17 = v4;
        v18 = v7;
        goto L_01fe;
        v16 = v8;
        v17 = v4;
        v4 = new androidx.transition.Visibility$1();
        v18 = v7;
        v7 = v16;
        v4 = /* new androidx.transition.Visibility$1(v0, v6, v7); */ androidx.transition.Visibility$1.<init>(v4, v0, v6, v7);
        android.animation.Animator.addListener(v10, v4);
        return v10;
        v17 = v4;
        v18 = v7;
        if (v9 == null) goto L_024c;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v9);
        v4 = result;
        androidx.transition.ViewUtils.setTransitionVisibility(v9, v6);
        // virtual: androidx.transition.Visibility.onDisappear -> android.animation.Animator
        result = androidx.transition.Visibility.onDisappear(v0, v1, v9, v2, v3);
        v6 = result;
        if (v6 == null) goto L_0244;
        v7 = new androidx.transition.Visibility$DisappearListener();
        v7 = /* new androidx.transition.Visibility$DisappearListener(v9, v5, v10); */ androidx.transition.Visibility$DisappearListener.<init>(v7, v9, v5, v10);
        android.animation.Animator.addListener(v6, v7);
        androidx.transition.AnimatorUtils.addPauseListener(v6, v7);
        // virtual: androidx.transition.Visibility.addListener -> androidx.transition.Transition
        result = androidx.transition.Visibility.addListener(v0, v7);
        goto L_024a;
        androidx.transition.ViewUtils.setTransitionVisibility(v9, v4);
        return v6;
        v4 = 0;
        return v4;
    }

    public void method_35159() {
        v2 = this;
        v3 = v8;
        v0 = v3 & -4;
        if (v0 != null) goto L_0016;
        v2.mMode = v3; // int
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Only MODE_IN and MODE_OUT flags are allowed";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}

// --- Inner/Anonymous class: Visibility$1 ---
// Decompiled from: Landroidx/transition/Visibility$1;
 class Visibility$1 extends android.animation.AnimatorListenerAdapter {


    // --- Instance Fields ---
    final androidx.transition.Visibility this$0;
    final android.view.View val$finalOverlayView;
    final androidx.transition.ViewGroupOverlayImpl val$overlay;

     void 1(androidx.transition.Visibility p0, androidx.transition.ViewGroupOverlayImpl p1, android.view.View p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0.this$0 = v1; // androidx.transition.Visibility
        v0.val$overlay = v2; // androidx.transition.ViewGroupOverlayImpl
        v0.val$finalOverlayView = v3; // android.view.View
        v0 = /* new android.animation.AnimatorListenerAdapter(); */ android.animation.AnimatorListenerAdapter.<init>(v0);
        return;
    }

    public void method_35095() {
        v2 = this;
        v3 = v8;
        v0 = v2.val$overlay; // androidx.transition.ViewGroupOverlayImpl
        v1 = v2.val$finalOverlayView; // android.view.View
        androidx.transition.ViewGroupOverlayImpl.remove(v0, v1);
        return;
    }

}

// --- Inner/Anonymous class: Visibility$DisappearListener ---
// Decompiled from: Landroidx/transition/Visibility$DisappearListener;
 class Visibility$DisappearListener extends android.animation.AnimatorListenerAdapter implements androidx.transition.Transition$TransitionListener, androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat {


    // --- Instance Fields ---
     boolean mCanceled;
    private final int mFinalVisibility;
    private boolean mLayoutSuppressed;
    private final android.view.ViewGroup mParent;
    private final boolean mSuppressLayout;
    private final android.view.View mView;

     void DisappearListener(android.view.View p0, int p1, boolean p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.animation.AnimatorListenerAdapter(); */ android.animation.AnimatorListenerAdapter.<init>(v1);
        v0 = 0;
        v1.mCanceled = v0; // boolean
        v1.mView = v2; // android.view.View
        v1.mFinalVisibility = v3; // int
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        v1.mParent = v0; // android.view.ViewGroup
        v1.mSuppressLayout = v4; // boolean
        v0 = 1;
        androidx.transition.Visibility$DisappearListener.suppressLayout(v1, v0);
        return;
    }

    private void hideViewWhenNotCanceled() {
        v2 = this;
        v0 = v2.mCanceled; // boolean
        if (v0 != null) goto L_0028;
        v0 = v2.mView; // android.view.View
        v1 = v2.mFinalVisibility; // int
        androidx.transition.ViewUtils.setTransitionVisibility(v0, v1);
        v0 = v2.mParent; // android.view.ViewGroup
        if (v0 == null) goto L_0028;
        android.view.ViewGroup.invalidate(v0);
        v0 = 0;
        androidx.transition.Visibility$DisappearListener.suppressLayout(v2, v0);
        return;
    }

    private void suppressLayout(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mSuppressLayout; // boolean
        if (v0 == null) goto L_002a;
        v0 = v1.mLayoutSuppressed; // boolean
        if (v0 == v2) goto L_002a;
        v0 = v1.mParent; // android.view.ViewGroup
        if (v0 == null) goto L_002a;
        v1.mLayoutSuppressed = v2; // boolean
        androidx.transition.ViewGroupUtils.suppressLayout(v0, v2);
        return;
    }

    public void method_35113() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.mCanceled = v0; // boolean
        return;
    }

    public void method_35114() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility$DisappearListener.hideViewWhenNotCanceled(v0);
        return;
    }

    public void method_35115() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCanceled; // boolean
        if (v0 != null) goto L_001e;
        v0 = v2.mView; // android.view.View
        v1 = v2.mFinalVisibility; // int
        androidx.transition.ViewUtils.setTransitionVisibility(v0, v1);
        return;
    }

    public void method_35116() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_35117() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCanceled; // boolean
        if (v0 != null) goto L_001c;
        v0 = v2.mView; // android.view.View
        v1 = 0;
        androidx.transition.ViewUtils.setTransitionVisibility(v0, v1);
        return;
    }

    public void method_35118() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_35119() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_35120() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility$DisappearListener.hideViewWhenNotCanceled(v0);
        // virtual: androidx.transition.Transition.removeListener -> androidx.transition.Transition
        result = androidx.transition.Transition.removeListener(v1, v0);
        return;
    }

    public void method_35121() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.transition.Visibility$DisappearListener.suppressLayout(v1, v0);
        return;
    }

    public void method_35122() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.transition.Visibility$DisappearListener.suppressLayout(v1, v0);
        return;
    }

    public void method_35123() {
        v0 = this;
        v1 = v6;
        return;
    }

}

// --- Inner/Anonymous class: Visibility$Mode ---
// Decompiled from: Landroidx/transition/Visibility$Mode;
public interface Visibility$Mode extends java.lang.annotation.Annotation {

}

// --- Inner/Anonymous class: Visibility$VisibilityInfo ---
// Decompiled from: Landroidx/transition/Visibility$VisibilityInfo;
 class Visibility$VisibilityInfo {


    // --- Instance Fields ---
     android.view.ViewGroup mEndParent;
     int mEndVisibility;
     boolean mFadeIn;
     android.view.ViewGroup mStartParent;
     int mStartVisibility;
     boolean mVisibilityChange;

     void VisibilityInfo() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

}
