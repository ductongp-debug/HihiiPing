package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat;
public class AnimatedVectorDrawableCompat extends androidx.vectordrawable.graphics.drawable.VectorDrawableCommon implements androidx.vectordrawable.graphics.drawable.Animatable2Compat {

    // --- Static Fields ---
    private static java.lang.String ANIMATED_VECTOR;
    private static final boolean DBG_ANIMATION_VECTOR_DRAWABLE;
    private static java.lang.String LOGTAG;
    private static java.lang.String TARGET;

    // --- Instance Fields ---
    private androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState mAnimatedVectorState;
     java.util.ArrayList mAnimationCallbacks;
    private android.animation.Animator$AnimatorListener mAnimatorListener;
    private android.animation.ArgbEvaluator mArgbEvaluator;
     androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState mCachedConstantStateDelegate;
    final android.graphics.drawable.Drawable$Callback mCallback;
    private android.content.Context mContext;

    static {
        v0 = "animated-vector";
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.ANIMATED_VECTOR = v0; // static java.lang.String
        v0 = "AnimatedVDCompat";
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.LOGTAG = v0; // static java.lang.String
        v0 = "target";
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.TARGET = v0; // static java.lang.String
        return;
    }

     void AnimatedVectorDrawableCompat() {
        v1 = this;
        v0 = 0;
        v1 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat(v0, v0, v0); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.<init>(v1, v0, v0, v0);
        return;
    }

    private void AnimatedVectorDrawableCompat(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat(v2, v0, v0); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.<init>(v1, v2, v0, v0);
        return;
    }

    private void AnimatedVectorDrawableCompat(android.content.Context p0, androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState p1, android.content.res.Resources p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCommon(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.<init>(v2);
        v0 = 0;
        v2.mArgbEvaluator = v0; // android.animation.ArgbEvaluator
        v2.mAnimatorListener = v0; // android.animation.Animator$AnimatorListener
        v2.mAnimationCallbacks = v0; // java.util.ArrayList
        v0 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$1();
        v0 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$1(v2); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$1.<init>(v0, v2);
        v2.mCallback = v0; // android.graphics.drawable.Drawable$Callback
        v2.mContext = v3; // android.content.Context
        if (v4 == null) goto L_0040;
        v2.mAnimatedVectorState = v4; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        goto L_004e;
        v1 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState();
        v1 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState(v3, v4, v0, v5); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState.<init>(v1, v3, v4, v0, v5);
        v2.mAnimatedVectorState = v1; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        return;
    }

    public static void clearAnimationCallbacks(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        if (v2 == null) goto L_003a;
        v0 = (v2 instanceof android.graphics.drawable.Animatable) ? 1 : 0;
        if (v0 != null) goto L_0012;
        goto L_003a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002c;
        v0 = v2;
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        android.graphics.drawable.AnimatedVectorDrawable.clearAnimationCallbacks(v0);
        goto L_0038;
        v0 = v2;
        v0 = (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) v0;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.clearAnimationCallbacks(v0);
        return;
        return;
    }

    public static androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat create(android.content.Context p0, int p1) {
        v8 = p0;
        v9 = p1;
        v0 = "parser error";
        v1 = "AnimatedVDCompat";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 24;
        if (v2 < v3) goto L_0070;
        v0 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat();
        v0 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat(v8); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.<init>(v0, v8);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v8);
        v2 = result;
        // static: androidx.core.content.res.ResourcesCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.res.ResourcesCompat.getDrawable(v1, v9, v2);
        v1 = result;
        v0.mDelegateDrawable = v1; // android.graphics.drawable.Drawable
        v1 = v0.mDelegateDrawable; // android.graphics.drawable.Drawable
        v2 = v0.mCallback; // android.graphics.drawable.Drawable$Callback
        android.graphics.drawable.Drawable.setCallback(v1, v2);
        v1 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState();
        v2 = v0.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v2);
        v2 = result;
        v1 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState(v2); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState.<init>(v1, v2);
        v0.mCachedConstantStateDelegate = v1; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState
        return v0;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v2 = result;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v2, v9);
        v3 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v3);
        v4 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v3);
        v5 = result;
        v6 = v5;
        v7 = 2;
        if (v5 == v7) goto L_00a0;
        v5 = 1;
        if (v6 == v5) goto L_00a0;
        goto L_0088;
        if (v6 != v7) goto L_00be;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v5 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v8);
        v7 = result;
        // static: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.createFromXmlInner -> androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat
        result = androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.createFromXmlInner(v8, v5, v3, v4, v7);
        v0 = result;
        return v0;
        v5 = new org.xmlpull.v1.XmlPullParserException();
        v7 = "No start tag found";
        v5 = /* new org.xmlpull.v1.XmlPullParserException(v7); */ org.xmlpull.v1.XmlPullParserException.<init>(v5, v7);
        throw v5;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        goto L_00e4;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        v0 = 0;
        return v0;
    }

    public static androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat createFromXmlInner(android.content.Context p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v0 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat();
        v0 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat(v1); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.<init>(v0, v1);
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.inflate(v0, v2, v3, v4, v5);
        return v0;
    }

    public static void registerAnimationCallback(android.graphics.drawable.Drawable p0, androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p1) {
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_0044;
        if (v3 != null) goto L_0012;
        goto L_0044;
        v0 = (v2 instanceof android.graphics.drawable.Animatable) ? 1 : 0;
        if (v0 != null) goto L_001c;
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0036;
        v0 = v2;
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.registerPlatformCallback(v0, v3);
        goto L_0042;
        v0 = v2;
        v0 = (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) v0;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.registerAnimationCallback(v0, v3);
        return;
        return;
    }

    private static void registerPlatformCallback(android.graphics.drawable.AnimatedVectorDrawable p0, androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p1) {
        v1 = p0;
        v2 = p1;
        // virtual: androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.getPlatformCallback -> android.graphics.drawable.Animatable2$AnimationCallback
        result = androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.getPlatformCallback(v2);
        v0 = result;
        android.graphics.drawable.AnimatedVectorDrawable.registerAnimationCallback(v1, v0);
        return;
    }

    private void removeAnimatorSetListener() {
        v2 = this;
        v0 = v2.mAnimatorListener; // android.animation.Animator$AnimatorListener
        if (v0 == null) goto L_0024;
        v0 = v2.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        v1 = v2.mAnimatorListener; // android.animation.Animator$AnimatorListener
        android.animation.AnimatorSet.removeListener(v0, v1);
        v0 = 0;
        v2.mAnimatorListener = v0; // android.animation.Animator$AnimatorListener
        return;
    }

    private void setupAnimatorsForTarget(java.lang.String p0, android.animation.Animator p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getTargetByName -> java.lang.Object
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getTargetByName(v0, v4);
        v0 = result;
        android.animation.Animator.setTarget(v5, v0);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 >= v2) goto L_0034;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.setupColorAnimator(v3, v5);
        v1 = v3.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v1 = v1.mAnimators; // java.util.ArrayList
        if (v1 != null) goto L_0064;
        v1 = v3.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v1.mAnimators = v2; // java.util.ArrayList
        v1 = v3.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v2 = new androidx.collection.ArrayMap();
        v2 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v2);
        v1.mTargetNameMap = v2; // androidx.collection.ArrayMap
        v1 = v3.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v1 = v1.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v5);
        v1 = v3.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v1 = v1.mTargetNameMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v5, v4);
        return;
    }

    private void setupColorAnimator(android.animation.Animator p0) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof android.animation.AnimatorSet) ? 1 : 0;
        if (v0 == null) goto L_0048;
        v0 = v4;
        v0 = (android.animation.AnimatorSet) v0;
        // virtual: android.animation.AnimatorSet.getChildAnimations -> java.util.ArrayList
        result = android.animation.AnimatorSet.getChildAnimations(v0);
        v0 = result;
        if (v0 == null) goto L_0048;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v2 = result;
        if (v1 >= v2) goto L_0048;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v2 = result;
        v2 = (android.animation.Animator) v0;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.setupColorAnimator(v3, v2);
        v1 = v1 + 1;
        goto L_0024;
        v0 = (v4 instanceof android.animation.ObjectAnimator) ? 1 : 0;
        if (v0 == null) goto L_00a2;
        v0 = v4;
        v0 = (android.animation.ObjectAnimator) v0;
        // virtual: android.animation.ObjectAnimator.getPropertyName -> java.lang.String
        result = android.animation.ObjectAnimator.getPropertyName(v0);
        v1 = result;
        v2 = "fillColor";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v1);
        v2 = result;
        if (v2 != null) goto L_0082;
        v2 = "strokeColor";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v1);
        v2 = result;
        if (v2 == null) goto L_00a2;
        v2 = v3.mArgbEvaluator; // android.animation.ArgbEvaluator
        if (v2 != null) goto L_0098;
        v2 = new android.animation.ArgbEvaluator();
        v2 = /* new android.animation.ArgbEvaluator(); */ android.animation.ArgbEvaluator.<init>(v2);
        v3.mArgbEvaluator = v2; // android.animation.ArgbEvaluator
        v2 = v3.mArgbEvaluator; // android.animation.ArgbEvaluator
        android.animation.ObjectAnimator.setEvaluator(v0, v2);
        return;
    }

    public static boolean unregisterAnimationCallback(android.graphics.drawable.Drawable p0, androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p1) {
        v2 = p0;
        v3 = p1;
        v0 = 0;
        if (v2 == null) goto L_004a;
        if (v3 != null) goto L_0014;
        goto L_004a;
        v1 = (v2 instanceof android.graphics.drawable.Animatable) ? 1 : 0;
        if (v1 != null) goto L_001e;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_003a;
        v0 = v2;
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        // static: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterPlatformCallback -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterPlatformCallback(v0, v3);
        v0 = result;
        return v0;
        v0 = v2;
        v0 = (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) v0;
        // virtual: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterAnimationCallback -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterAnimationCallback(v0, v3);
        v0 = result;
        return v0;
        return v0;
    }

    private static boolean unregisterPlatformCallback(android.graphics.drawable.AnimatedVectorDrawable p0, androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p1) {
        v1 = p0;
        v2 = p1;
        // virtual: androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.getPlatformCallback -> android.graphics.drawable.Animatable2$AnimationCallback
        result = androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.getPlatformCallback(v2);
        v0 = result;
        // virtual: android.graphics.drawable.AnimatedVectorDrawable.unregisterAnimationCallback -> boolean
        result = android.graphics.drawable.AnimatedVectorDrawable.unregisterAnimationCallback(v1, v0);
        v0 = result;
        return v0;
    }

    public void method_35344() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.applyTheme(v0, v2);
        return;
        return;
    }

    public void method_35345() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.canApplyTheme -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.canApplyTheme(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_35346() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        android.graphics.drawable.AnimatedVectorDrawable.clearAnimationCallbacks(v0);
        return;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.removeAnimatorSetListener(v1);
        v0 = v1.mAnimationCallbacks; // java.util.ArrayList
        if (v0 != null) goto L_002c;
        return;
        java.util.ArrayList.clear(v0);
        return;
    }

    public void method_35348() {
        v0 = this;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.clearColorFilter(v0);
        return;
    }

    public void method_35351() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.draw(v0, v2);
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        // virtual: android.animation.AnimatorSet.isStarted -> boolean
        result = android.animation.AnimatorSet.isStarted(v0);
        v0 = result;
        if (v0 == null) goto L_0044;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.invalidateSelf(v1);
        return;
    }

    public void method_35352() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.getAlpha -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getAlpha(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getAlpha -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getAlpha(v0);
        v0 = result;
        return v0;
    }

    public void method_35353() {
        v2 = this;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getChangingConfigurations -> int
        result = android.graphics.drawable.Drawable.getChangingConfigurations(v0);
        v0 = result;
        return v0;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getChangingConfigurations -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getChangingConfigurations(v2);
        v0 = result;
        v1 = v2.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v1 = v1.mChangingConfigurations; // int
        v0 |= v1;
        return v0;
    }

    public void method_35354() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getColorFilter -> android.graphics.ColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getColorFilter(v1);
        v0 = result;
        return v0;
    }

    public void method_35355() {
        v2 = this;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0030;
        v0 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState();
        v1 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v1);
        v1 = result;
        v0 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState(v1); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_35356() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getCurrent -> android.graphics.drawable.Drawable
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getCurrent(v1);
        v0 = result;
        return v0;
    }

    public void method_35357() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getIntrinsicHeight -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getIntrinsicHeight(v0);
        v0 = result;
        return v0;
    }

    public void method_35358() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getIntrinsicWidth -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getIntrinsicWidth(v0);
        v0 = result;
        return v0;
    }

    public void method_35359() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumHeight -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumHeight(v1);
        v0 = result;
        return v0;
    }

    public void method_35360() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumWidth -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumWidth(v1);
        v0 = result;
        return v0;
    }

    public void method_35361() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getOpacity -> int
        result = android.graphics.drawable.Drawable.getOpacity(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getOpacity -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getOpacity(v0);
        v0 = result;
        return v0;
    }

    public void method_35362() {
        v1 = this;
        v2 = v7;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getPadding -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getPadding(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_35363() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getState -> int[]
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getState(v1);
        v0 = result;
        return v0;
    }

    public void method_35364() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getTransparentRegion -> android.graphics.Region
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getTransparentRegion(v1);
        v0 = result;
        return v0;
    }

    public void method_35365() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.inflate(v1, v2, v3, v4, v0);
        return;
    }

    public void method_35366() {
        v9 = this;
        v10 = v18;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v0 = v9.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0028;
        v0 = v9.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.inflate(v0, v10, v11, v12, v13);
        return;
        // interface: org.xmlpull.v1.XmlPullParser.getEventType -> int
        result = org.xmlpull.v1.XmlPullParser.getEventType(v11);
        v0 = result;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v11);
        v1 = result;
        v2 = 1;
        v1 += v2;
        if (v0 == v2) goto L_0146;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v11);
        v3 = result;
        if (v3 >= v1) goto L_0052;
        v3 = 3;
        if (v0 == v3) goto L_0146;
        v3 = 2;
        if (v0 != v3) goto L_013a;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v11);
        v3 = result;
        v4 = "animated-vector";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v3);
        v4 = result;
        v5 = 0;
        if (v4 == null) goto L_00d0;
        v4 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATED_VECTOR_DRAWABLE; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v10, v13, v12, v4);
        v4 = result;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v4, v5, v5);
        v6 = result;
        if (v6 == null) goto L_00c8;
        // static: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.create -> androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.create(v10, v6, v13);
        v7 = result;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setAllowCaching(v7, v5);
        v5 = v9.mCallback; // android.graphics.drawable.Drawable$Callback
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setCallback(v7, v5);
        v5 = v9.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v5 = v5.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        if (v5 == null) goto L_00c0;
        v5 = v9.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v5 = v5.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        v8 = 0;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setCallback(v5, v8);
        v5 = v9.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v5.mVectorDrawable = v7; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        android.content.res.TypedArray.recycle(v4);
        goto L_013a;
        v4 = "target";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v3);
        v4 = result;
        if (v4 == null) goto L_013a;
        v4 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET; // static int[]
        // virtual: android.content.res.Resources.obtainAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainAttributes(v10, v12, v4);
        v4 = result;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v4, v5);
        v6 = result;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v4, v2, v5);
        v5 = result;
        if (v5 == null) goto L_0132;
        v7 = v9.mContext; // android.content.Context
        if (v7 == null) goto L_011a;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator -> android.animation.Animator
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(v7, v5);
        v7 = result;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.setupAnimatorsForTarget(v9, v6, v7);
        goto L_0132;
        android.content.res.TypedArray.recycle(v4);
        v2 = new java.lang.IllegalStateException();
        v7 = "Context can't be null when inflating animators";
        v2 = /* new java.lang.IllegalStateException(v7); */ java.lang.IllegalStateException.<init>(v2, v7);
        throw v2;
        android.content.res.TypedArray.recycle(v4);
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v11);
        v0 = result;
        goto L_003c;
        v2 = v9.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState.setupAnimatorSet(v2);
        return;
    }

    public void method_35368() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.isAutoMirrored -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.isAutoMirrored(v0);
        v0 = result;
        return v0;
    }

    public void method_35369() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001e;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        // virtual: android.graphics.drawable.AnimatedVectorDrawable.isRunning -> boolean
        result = android.graphics.drawable.AnimatedVectorDrawable.isRunning(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        // virtual: android.animation.AnimatorSet.isRunning -> boolean
        result = android.animation.AnimatorSet.isRunning(v0);
        v0 = result;
        return v0;
    }

    public void method_35370() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.isStateful -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.isStateful(v0);
        v0 = result;
        return v0;
    }

    public void method_35371() {
        v0 = this;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.jumpToCurrentState(v0);
        return;
    }

    public void method_35372() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        return v1;
    }

    protected void method_35373() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setBounds(v0, v2);
        return;
    }

    protected void method_35374() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001e;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v0, v2);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setLevel -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setLevel(v0, v2);
        v0 = result;
        return v0;
    }

    protected void method_35375() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001e;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setState -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setState(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_35377() {
        v2 = this;
        v3 = v8;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0020;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.registerPlatformCallback(v0, v3);
        return;
        if (v3 != null) goto L_0026;
        return;
        v0 = v2.mAnimationCallbacks; // java.util.ArrayList
        if (v0 != null) goto L_003c;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mAnimationCallbacks = v0; // java.util.ArrayList
        v0 = v2.mAnimationCallbacks; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v3);
        v0 = result;
        if (v0 == null) goto L_004e;
        return;
        v0 = v2.mAnimationCallbacks; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        v0 = v2.mAnimatorListener; // android.animation.Animator$AnimatorListener
        if (v0 != null) goto L_006e;
        v0 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2();
        v0 = /* new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2(v2); */ androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2.<init>(v0, v2);
        v2.mAnimatorListener = v0; // android.animation.Animator$AnimatorListener
        v0 = v2.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        v1 = v2.mAnimatorListener; // android.animation.Animator$AnimatorListener
        android.animation.AnimatorSet.addListener(v0, v1);
        return;
    }

    public void method_35381() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setAlpha(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setAlpha(v0, v2);
        return;
    }

    public void method_35382() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setAutoMirrored(v0, v2);
        return;
    }

    public void method_35383() {
        v0 = this;
        v1 = v6;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setChangingConfigurations(v0, v1);
        return;
    }

    public void method_35384() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setColorFilter(v0, v1, v2);
        return;
    }

    public void method_35385() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setColorFilter(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setColorFilter(v0, v2);
        return;
    }

    public void method_35386() {
        v0 = this;
        v1 = v6;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setFilterBitmap(v0, v1);
        return;
    }

    public void method_35387() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setHotspot(v0, v1, v2);
        return;
    }

    public void method_35388() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setHotspotBounds(v0, v1, v2, v3, v4);
        return;
    }

    public void method_35389() {
        v1 = this;
        v2 = v7;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setState -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setState(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_35390() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTint(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setTint(v0, v2);
        return;
    }

    public void method_35391() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setTintList(v0, v2);
        return;
    }

    public void method_35392() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v2);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setTintMode(v0, v2);
        return;
    }

    public void method_35393() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v2, v3);
        v0 = result;
        return v0;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mVectorDrawable; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setVisible -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setVisible(v0, v2, v3);
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setVisible -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setVisible(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_35396() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        android.graphics.drawable.AnimatedVectorDrawable.start(v0);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        // virtual: android.animation.AnimatorSet.isStarted -> boolean
        result = android.animation.AnimatorSet.isStarted(v0);
        v0 = result;
        if (v0 == null) goto L_0032;
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        android.animation.AnimatorSet.start(v0);
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.invalidateSelf(v1);
        return;
    }

    public void method_35397() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        android.graphics.drawable.AnimatedVectorDrawable.stop(v0);
        return;
        v0 = v1.mAnimatedVectorState; // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState
        v0 = v0.mAnimatorSet; // android.animation.AnimatorSet
        android.animation.AnimatorSet.end(v0);
        return;
    }

    public void method_35399() {
        v2 = this;
        v3 = v8;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001e;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.AnimatedVectorDrawable) v0;
        // static: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterPlatformCallback -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterPlatformCallback(v0, v3);
        v0 = v2.mAnimationCallbacks; // java.util.ArrayList
        if (v0 == null) goto L_004c;
        if (v3 != null) goto L_002c;
        goto L_004c;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v3);
        v0 = result;
        v1 = v2.mAnimationCallbacks; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 != null) goto L_004a;
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.removeAnimatorSetListener(v2);
        return v0;
        v0 = 0;
        return v0;
    }

}
