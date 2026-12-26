package androidx.transition;

// Decompiled from: Landroidx/transition/ChangeTransform;
public class ChangeTransform extends androidx.transition.Transition {

    // --- Static Fields ---
    private static final android.util.Property NON_TRANSLATIONS_PROPERTY;
    private static java.lang.String PROPNAME_INTERMEDIATE_MATRIX;
    private static java.lang.String PROPNAME_INTERMEDIATE_PARENT_MATRIX;
    private static java.lang.String PROPNAME_MATRIX;
    private static java.lang.String PROPNAME_PARENT;
    private static java.lang.String PROPNAME_PARENT_MATRIX;
    private static java.lang.String PROPNAME_TRANSFORMS;
    private static final boolean SUPPORTS_VIEW_REMOVAL_SUPPRESSION;
    private static final android.util.Property TRANSLATIONS_PROPERTY;
    private static final java.lang.String[] sTransitionProperties;

    // --- Instance Fields ---
    private boolean mReparent;
    private android.graphics.Matrix mTempMatrix;
     boolean mUseOverlay;

    static {
        v0 = "android:changeTransform:intermediateMatrix";
        androidx.transition.ChangeTransform.PROPNAME_INTERMEDIATE_MATRIX = v0; // static java.lang.String
        v0 = "android:changeTransform:intermediateParentMatrix";
        androidx.transition.ChangeTransform.PROPNAME_INTERMEDIATE_PARENT_MATRIX = v0; // static java.lang.String
        v0 = "android:changeTransform:matrix";
        androidx.transition.ChangeTransform.PROPNAME_MATRIX = v0; // static java.lang.String
        v0 = "android:changeTransform:parent";
        androidx.transition.ChangeTransform.PROPNAME_PARENT = v0; // static java.lang.String
        v0 = "android:changeTransform:parentMatrix";
        androidx.transition.ChangeTransform.PROPNAME_PARENT_MATRIX = v0; // static java.lang.String
        v0 = "android:changeTransform:transforms";
        androidx.transition.ChangeTransform.PROPNAME_TRANSFORMS = v0; // static java.lang.String
        v0 = "android:changeTransform:matrix";
        v1 = "android:changeTransform:transforms";
        v2 = "android:changeTransform:parentMatrix";
        // filled-new-array java.lang.String[](v0, v1, v2)
        v0 = result;
        androidx.transition.ChangeTransform.sTransitionProperties = v0; // static java.lang.String[]
        v0 = new androidx.transition.ChangeTransform$1();
        v1 = float[].class;
        v2 = "nonTranslations";
        v0 = /* new androidx.transition.ChangeTransform$1(v1, v2); */ androidx.transition.ChangeTransform$1.<init>(v0, v1, v2);
        androidx.transition.ChangeTransform.NON_TRANSLATIONS_PROPERTY = v0; // static android.util.Property
        v0 = new androidx.transition.ChangeTransform$2();
        v1 = android.graphics.PointF.class;
        v2 = "translations";
        v0 = /* new androidx.transition.ChangeTransform$2(v1, v2); */ androidx.transition.ChangeTransform$2.<init>(v0, v1, v2);
        androidx.transition.ChangeTransform.TRANSLATIONS_PROPERTY = v0; // static android.util.Property
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_009a;
        v0 = 1;
        goto L_009c;
        v0 = 0;
        androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION = v0; // static boolean
        return;
    }

    public void ChangeTransform() {
        v1 = this;
        v1 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v1);
        v0 = 1;
        v1.mUseOverlay = v0; // boolean
        v1.mReparent = v0; // boolean
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v1.mTempMatrix = v0; // android.graphics.Matrix
        return;
    }

    public void ChangeTransform(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new androidx.transition.Transition(v6, v7); */ androidx.transition.Transition.<init>(v5, v6, v7);
        v0 = 1;
        v5.mUseOverlay = v0; // boolean
        v5.mReparent = v0; // boolean
        v1 = new android.graphics.Matrix();
        v1 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v1);
        v5.mTempMatrix = v1; // android.graphics.Matrix
        v1 = androidx.transition.Styleable.CHANGE_TRANSFORM; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v1);
        v1 = result;
        v2 = v7;
        v2 = (org.xmlpull.v1.XmlPullParser) v0;
        v3 = "reparentWithOverlay";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedBoolean -> boolean
        result = androidx.core.content.res.TypedArrayUtils.getNamedBoolean(v1, v2, v3, v0, v0);
        v2 = result;
        v5.mUseOverlay = v2; // boolean
        v2 = v7;
        v2 = (org.xmlpull.v1.XmlPullParser) v0;
        v3 = "reparent";
        v4 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedBoolean -> boolean
        result = androidx.core.content.res.TypedArrayUtils.getNamedBoolean(v1, v2, v3, v4, v0);
        v0 = result;
        v5.mReparent = v0; // boolean
        android.content.res.TypedArray.recycle(v1);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v8 = this;
        v9 = p0;
        v0 = v9.view; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v1 = result;
        v2 = 8;
        if (v1 != v2) goto L_001e;
        return;
        v1 = v9.values; // java.util.Map
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v2 = result;
        v3 = "android:changeTransform:parent";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        v1 = new androidx.transition.ChangeTransform$Transforms();
        v1 = /* new androidx.transition.ChangeTransform$Transforms(v0); */ androidx.transition.ChangeTransform$Transforms.<init>(v1, v0);
        v2 = v9.values; // java.util.Map
        v3 = "android:changeTransform:transforms";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v3, v1);
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v0);
        v2 = result;
        if (v2 == null) goto L_0078;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v2);
        v3 = result;
        if (v3 == null) goto L_006a;
        goto L_0078;
        v3 = new android.graphics.Matrix();
        v3 = /* new android.graphics.Matrix(v2); */ android.graphics.Matrix.<init>(v3, v2);
        v2 = v3;
        goto L_007a;
        v2 = 0;
        v3 = v9.values; // java.util.Map
        v4 = "android:changeTransform:matrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v3, v4, v2);
        v3 = v8.mReparent; // boolean
        if (v3 == null) goto L_0114;
        v3 = new android.graphics.Matrix();
        v3 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v3);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v4 = result;
        v4 = (android.view.ViewGroup) v0;
        androidx.transition.ViewUtils.transformMatrixToGlobal(v4, v3);
        // virtual: android.view.ViewGroup.getScrollX -> int
        result = android.view.ViewGroup.getScrollX(v4);
        v5 = result;
        v5 = -v5;
        v5 = (float) v5;
        // virtual: android.view.ViewGroup.getScrollY -> int
        result = android.view.ViewGroup.getScrollY(v4);
        v6 = result;
        v6 = -v6;
        v6 = (float) v6;
        // virtual: android.graphics.Matrix.preTranslate -> boolean
        result = android.graphics.Matrix.preTranslate(v3, v5, v6);
        v5 = v9.values; // java.util.Map
        v6 = "android:changeTransform:parentMatrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v6, v3);
        v5 = v9.values; // java.util.Map
        v6 = androidx.transition.R$id.transition_transform; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v0, v6);
        v6 = result;
        v7 = "android:changeTransform:intermediateMatrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v7, v6);
        v5 = v9.values; // java.util.Map
        v6 = androidx.transition.R$id.parent_matrix; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v0, v6);
        v6 = result;
        v7 = "android:changeTransform:intermediateParentMatrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v7, v6);
        return;
    }

    private void createGhostView(android.view.ViewGroup p0, androidx.transition.TransitionValues p1, androidx.transition.TransitionValues p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = v11.view; // android.view.View
        v1 = v11.values; // java.util.Map
        v2 = "android:changeTransform:parentMatrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (android.graphics.Matrix) v0;
        v2 = new android.graphics.Matrix();
        v2 = /* new android.graphics.Matrix(v1); */ android.graphics.Matrix.<init>(v2, v1);
        androidx.transition.ViewUtils.transformMatrixToLocal(v9, v2);
        // static: androidx.transition.GhostViewUtils.addGhost -> androidx.transition.GhostViewImpl
        result = androidx.transition.GhostViewUtils.addGhost(v0, v9, v2);
        v3 = result;
        if (v3 != null) goto L_0048;
        return;
        v4 = v10.values; // java.util.Map
        v5 = "android:changeTransform:parent";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v4, v5);
        v4 = result;
        v4 = (android.view.ViewGroup) v0;
        v5 = v10.view; // android.view.View
        androidx.transition.GhostViewImpl.reserveEndViewTransition(v3, v4, v5);
        v4 = v8;
        v5 = v4.mParent; // androidx.transition.TransitionSet
        if (v5 == null) goto L_0078;
        v4 = v4.mParent; // androidx.transition.TransitionSet
        goto L_006a;
        v5 = new androidx.transition.ChangeTransform$GhostListener();
        v5 = /* new androidx.transition.ChangeTransform$GhostListener(v0, v3); */ androidx.transition.ChangeTransform$GhostListener.<init>(v5, v0, v3);
        // virtual: androidx.transition.Transition.addListener -> androidx.transition.Transition
        result = androidx.transition.Transition.addListener(v4, v5);
        v6 = androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION; // static boolean
        if (v6 == null) goto L_00b2;
        v6 = v10.view; // android.view.View
        v7 = v11.view; // android.view.View
        if (v6 == v7) goto L_00a8;
        v6 = v10.view; // android.view.View
        v7 = 0;
        androidx.transition.ViewUtils.setTransitionAlpha(v6, v7);
        v6 = 1.0f; // 0x3f800000
        androidx.transition.ViewUtils.setTransitionAlpha(v0, v6);
        return;
    }

    private android.animation.ObjectAnimator createTransformAnimator(androidx.transition.TransitionValues p0, androidx.transition.TransitionValues p1, boolean p2) {
        v20 = this;
        v21 = p0;
        v22 = p1;
        v23 = p2;
        v0 = v22;
        v1 = v21;
        v2 = v1.values; // java.util.Map
        v3 = "android:changeTransform:matrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v3);
        v2 = result;
        v2 = (android.graphics.Matrix) v0;
        v4 = v0.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v4, v3);
        v3 = result;
        v3 = (android.graphics.Matrix) v0;
        if (v2 != null) goto L_0046;
        v2 = androidx.transition.MatrixUtils.IDENTITY_MATRIX; // static android.graphics.Matrix
        if (v3 != null) goto L_004e;
        v3 = androidx.transition.MatrixUtils.IDENTITY_MATRIX; // static android.graphics.Matrix
        // virtual: android.graphics.Matrix.equals -> boolean
        result = android.graphics.Matrix.equals(v2, v3);
        v4 = result;
        if (v4 == null) goto L_005e;
        v4 = 0;
        return v4;
        v4 = v0.values; // java.util.Map
        v5 = "android:changeTransform:transforms";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v4, v5);
        v4 = result;
        v11 = v4;
        v11 = (androidx.transition.ChangeTransform$Transforms) v0;
        v12 = v0.view; // android.view.View
        androidx.transition.ChangeTransform.setIdentityTransforms(v12);
        v4 = 9;
        v13 = new float[v4];
        android.graphics.Matrix.getValues(v2, v13);
        v14 = new float[v4];
        android.graphics.Matrix.getValues(v3, v14);
        v5 = new androidx.transition.ChangeTransform$PathAnimatorMatrix();
        v5 = /* new androidx.transition.ChangeTransform$PathAnimatorMatrix(v12, v13); */ androidx.transition.ChangeTransform$PathAnimatorMatrix.<init>(v5, v12, v13);
        v15 = v5;
        v5 = androidx.transition.ChangeTransform.NON_TRANSLATIONS_PROPERTY; // static android.util.Property
        v6 = new androidx.transition.FloatArrayEvaluator();
        v4 = new float[v4];
        v6 = /* new androidx.transition.FloatArrayEvaluator(v4); */ androidx.transition.FloatArrayEvaluator.<init>(v6, v4);
        v4 = 2;
        v7 = new float[v4];
        v8 = 0;
        v0[v7] = v13;
        v9 = 1;
        v0[v7] = v14;
        // static: android.animation.PropertyValuesHolder.ofObject -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofObject(v5, v6, v7);
        v16 = result;
        result = androidx.transition.ChangeTransform.getPathMotion(v20); // androidx.transition.PathMotion
        v5 = result;
        v6 = v0[v13];
        v7 = 5;
        v10 = v0[v13];
        v9 = v0[v14];
        v7 = v0[v14];
        // virtual: androidx.transition.PathMotion.getPath -> android.graphics.Path
        result = androidx.transition.PathMotion.getPath(v5, v6, v10, v9, v7);
        v10 = result;
        v5 = androidx.transition.ChangeTransform.TRANSLATIONS_PROPERTY; // static android.util.Property
        // static: androidx.transition.PropertyValuesHolderUtils.ofPointF -> android.animation.PropertyValuesHolder
        result = androidx.transition.PropertyValuesHolderUtils.ofPointF(v5, v10);
        v18 = result;
        v4 = new android.animation.PropertyValuesHolder[v4];
        v1[v4] = v0;
        v5 = 1;
        v1[v4] = v2;
        // static: android.animation.ObjectAnimator.ofPropertyValuesHolder -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofPropertyValuesHolder(v15, v4);
        v9 = result;
        v7 = v3;
        v17 = new androidx.transition.ChangeTransform$3();
        v4 = v17;
        v5 = v20;
        v6 = v23;
        v8 = v12;
        v0 = v9;
        v9 = v11;
        v19 = v10;
        v10 = v15;
        androidx.transition.ChangeTransform$3.<init>(v4, v5, v6, v7, v8, v9, v10);
        android.animation.ObjectAnimator.addListener(v0, v4);
        androidx.transition.AnimatorUtils.addPauseListener(v0, v4);
        return v0;
    }

    private boolean parentsMatch(android.view.ViewGroup p0, android.view.ViewGroup p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = 0;
        // virtual: androidx.transition.ChangeTransform.isValidTarget -> boolean
        result = androidx.transition.ChangeTransform.isValidTarget(v5, v6);
        v1 = result;
        v2 = 0;
        v3 = 1;
        if (v1 == null) goto L_0046;
        // virtual: androidx.transition.ChangeTransform.isValidTarget -> boolean
        result = androidx.transition.ChangeTransform.isValidTarget(v5, v7);
        v1 = result;
        if (v1 != null) goto L_002c;
        goto L_0046;
        // virtual: androidx.transition.ChangeTransform.getMatchedTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.ChangeTransform.getMatchedTransitionValues(v5, v6, v3);
        v1 = result;
        if (v1 == null) goto L_004e;
        v4 = v1.view; // android.view.View
        if (v7 != v4) goto L_0042;
        v2 = 1;
        v0 = v2;
        goto L_004e;
        if (v6 != v7) goto L_004c;
        v2 = 1;
        v0 = v2;
        return v0;
    }

    static void setIdentityTransforms(android.view.View p0) {
        v9 = p0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = 1.0f; // 0x3f800000
        v5 = 1.0f; // 0x3f800000
        v6 = 0;
        v7 = 0;
        v8 = 0;
        v0 = v9;
        androidx.transition.ChangeTransform.setTransforms(v0, v1, v2, v3, v4, v5, v6, v7, v8);
        return;
    }

    private void setMatricesForParent(androidx.transition.TransitionValues p0, androidx.transition.TransitionValues p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = v8.values; // java.util.Map
        v1 = "android:changeTransform:parentMatrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v1);
        v0 = result;
        v0 = (android.graphics.Matrix) v0;
        v2 = v8.view; // android.view.View
        v3 = androidx.transition.R$id.parent_matrix; // static int
        android.view.View.setTag(v2, v3, v0);
        v2 = v6.mTempMatrix; // android.graphics.Matrix
        android.graphics.Matrix.reset(v2);
        // virtual: android.graphics.Matrix.invert -> boolean
        result = android.graphics.Matrix.invert(v0, v2);
        v3 = v7.values; // java.util.Map
        v4 = "android:changeTransform:matrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v4);
        v3 = result;
        v3 = (android.graphics.Matrix) v0;
        if (v3 != null) goto L_0070;
        v5 = new android.graphics.Matrix();
        v5 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v5);
        v3 = v5;
        v5 = v7.values; // java.util.Map
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v4, v3);
        v4 = v7.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v4, v1);
        v1 = result;
        v1 = (android.graphics.Matrix) v0;
        // virtual: android.graphics.Matrix.postConcat -> boolean
        result = android.graphics.Matrix.postConcat(v3, v1);
        // virtual: android.graphics.Matrix.postConcat -> boolean
        result = android.graphics.Matrix.postConcat(v3, v2);
        return;
    }

    static void setTransforms(android.view.View p0, float p1, float p2, float p3, float p4, float p5, float p6, float p7, float p8) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        v4 = p4;
        v5 = p5;
        v6 = p6;
        v7 = p7;
        v8 = p8;
        android.view.View.setTranslationX(v0, v1);
        android.view.View.setTranslationY(v0, v2);
        androidx.core.view.ViewCompat.setTranslationZ(v0, v3);
        android.view.View.setScaleX(v0, v4);
        android.view.View.setScaleY(v0, v5);
        android.view.View.setRotationX(v0, v6);
        android.view.View.setRotationY(v0, v7);
        android.view.View.setRotation(v0, v8);
        return;
    }

    public void method_33887() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeTransform.captureValues(v0, v1);
        return;
    }

    public void method_33888() {
        v2 = this;
        v3 = v8;
        androidx.transition.ChangeTransform.captureValues(v2, v3);
        v0 = androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION; // static boolean
        if (v0 != null) goto L_0030;
        v0 = v3.view; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        v1 = v3.view; // android.view.View
        android.view.ViewGroup.startViewTransition(v0, v1);
        return;
    }

    public void method_33890() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        if (v9 == null) goto L_010e;
        if (v10 == null) goto L_010e;
        v0 = v9.values; // java.util.Map
        v1 = "android:changeTransform:parent";
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v0, v1);
        v0 = result;
        if (v0 == null) goto L_010e;
        v0 = v10.values; // java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v0, v1);
        v0 = result;
        if (v0 != null) goto L_0042;
        goto L_010e;
        v0 = v9.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v1);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        v2 = v10.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v1);
        v1 = result;
        v1 = (android.view.ViewGroup) v0;
        v2 = v7.mReparent; // boolean
        if (v2 == null) goto L_007a;
        // direct: androidx.transition.ChangeTransform.parentsMatch -> boolean
        result = androidx.transition.ChangeTransform.parentsMatch(v7, v0, v1);
        v2 = result;
        if (v2 != null) goto L_007a;
        v2 = 1;
        goto L_007c;
        v2 = 0;
        v3 = v9.values; // java.util.Map
        v4 = "android:changeTransform:intermediateMatrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v4);
        v3 = result;
        v3 = (android.graphics.Matrix) v0;
        if (v3 == null) goto L_00a6;
        v4 = v9.values; // java.util.Map
        v5 = "android:changeTransform:matrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v4, v5, v3);
        v4 = v9.values; // java.util.Map
        v5 = "android:changeTransform:intermediateParentMatrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v4, v5);
        v4 = result;
        v4 = (android.graphics.Matrix) v0;
        if (v4 == null) goto L_00d0;
        v5 = v9.values; // java.util.Map
        v6 = "android:changeTransform:parentMatrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v6, v4);
        if (v2 == null) goto L_00da;
        androidx.transition.ChangeTransform.setMatricesForParent(v7, v9, v10);
        // direct: androidx.transition.ChangeTransform.createTransformAnimator -> android.animation.ObjectAnimator
        result = androidx.transition.ChangeTransform.createTransformAnimator(v7, v9, v10, v2);
        v5 = result;
        if (v2 == null) goto L_00fa;
        if (v5 == null) goto L_00fa;
        v6 = v7.mUseOverlay; // boolean
        if (v6 == null) goto L_00fa;
        androidx.transition.ChangeTransform.createGhostView(v7, v8, v9, v10);
        goto L_010c;
        v6 = androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION; // static boolean
        if (v6 != null) goto L_010c;
        v6 = v9.view; // android.view.View
        android.view.ViewGroup.endViewTransition(v0, v6);
        return v5;
        v0 = 0;
        return v0;
    }

    public void method_33895() {
        v1 = this;
        v0 = v1.mReparent; // boolean
        return v0;
    }

    public void method_33896() {
        v1 = this;
        v0 = v1.mUseOverlay; // boolean
        return v0;
    }

    public void method_33897() {
        v1 = this;
        v0 = androidx.transition.ChangeTransform.sTransitionProperties; // static java.lang.String[]
        return v0;
    }

    public void method_33902() {
        v0 = this;
        v1 = v6;
        v0.mReparent = v1; // boolean
        return;
    }

    public void method_33903() {
        v0 = this;
        v1 = v6;
        v0.mUseOverlay = v1; // boolean
        return;
    }

}
