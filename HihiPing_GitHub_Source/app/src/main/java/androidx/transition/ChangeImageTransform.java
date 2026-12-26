package androidx.transition;

// Decompiled from: Landroidx/transition/ChangeImageTransform;
public class ChangeImageTransform extends androidx.transition.Transition {

    // --- Static Fields ---
    private static final android.util.Property ANIMATED_TRANSFORM_PROPERTY;
    private static final android.animation.TypeEvaluator NULL_MATRIX_EVALUATOR;
    private static java.lang.String PROPNAME_BOUNDS;
    private static java.lang.String PROPNAME_MATRIX;
    private static final java.lang.String[] sTransitionProperties;

    static {
        v0 = "android:changeImageTransform:bounds";
        androidx.transition.ChangeImageTransform.PROPNAME_BOUNDS = v0; // static java.lang.String
        v0 = "android:changeImageTransform:matrix";
        androidx.transition.ChangeImageTransform.PROPNAME_MATRIX = v0; // static java.lang.String
        v0 = "android:changeImageTransform:matrix";
        v1 = "android:changeImageTransform:bounds";
        // filled-new-array java.lang.String[](v0, v1)
        v0 = result;
        androidx.transition.ChangeImageTransform.sTransitionProperties = v0; // static java.lang.String[]
        v0 = new androidx.transition.ChangeImageTransform$1();
        v0 = /* new androidx.transition.ChangeImageTransform$1(); */ androidx.transition.ChangeImageTransform$1.<init>(v0);
        androidx.transition.ChangeImageTransform.NULL_MATRIX_EVALUATOR = v0; // static android.animation.TypeEvaluator
        v0 = new androidx.transition.ChangeImageTransform$2();
        v1 = android.graphics.Matrix.class;
        v2 = "animatedTransform";
        v0 = /* new androidx.transition.ChangeImageTransform$2(v1, v2); */ androidx.transition.ChangeImageTransform$2.<init>(v0, v1, v2);
        androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY = v0; // static android.util.Property
        return;
    }

    public void ChangeImageTransform() {
        v0 = this;
        v0 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v0);
        return;
    }

    public void ChangeImageTransform(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.transition.Transition(v1, v2); */ androidx.transition.Transition.<init>(v0, v1, v2);
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v11 = this;
        v12 = p0;
        v0 = v12.view; // android.view.View
        v1 = (v0 instanceof android.widget.ImageView) ? 1 : 0;
        if (v1 == null) goto L_0086;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v1 = result;
        if (v1 == null) goto L_0022;
        goto L_0086;
        v1 = v0;
        v1 = (android.widget.ImageView) v0;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v1);
        v2 = result;
        if (v2 != null) goto L_0036;
        return;
        v3 = v12.values; // java.util.Map
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v0);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v0);
        v7 = result;
        v8 = new android.graphics.Rect();
        v8 = /* new android.graphics.Rect(v4, v5, v6, v7); */ android.graphics.Rect.<init>(v8, v4, v5, v6, v7);
        v9 = "android:changeImageTransform:bounds";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v3, v9, v8);
        // static: androidx.transition.ChangeImageTransform.copyImageMatrix -> android.graphics.Matrix
        result = androidx.transition.ChangeImageTransform.copyImageMatrix(v1);
        v9 = result;
        v10 = "android:changeImageTransform:matrix";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v3, v10, v9);
        return;
        return;
    }

    private static android.graphics.Matrix centerCropMatrix(android.widget.ImageView p0) {
        v15 = p0;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v15);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v1 = result;
        // virtual: android.widget.ImageView.getWidth -> int
        result = android.widget.ImageView.getWidth(v15);
        v2 = result;
        v3 = (float) v2;
        v4 = (float) v1;
        v3 /= v4;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v4 = result;
        // virtual: android.widget.ImageView.getHeight -> int
        result = android.widget.ImageView.getHeight(v15);
        v5 = result;
        v6 = (float) v5;
        v7 = (float) v4;
        v6 /= v7;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v3, v6);
        v7 = result;
        v8 = (float) v1;
        v8 = v8 * v7;
        v9 = (float) v4;
        v9 = v9 * v7;
        v10 = (float) v2;
        v10 -= v8;
        v11 = 2.0f; // 0x40000000
        v10 /= v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v10);
        v10 = result;
        v12 = (float) v5;
        v12 -= v9;
        v12 /= v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v11 = result;
        v12 = new android.graphics.Matrix();
        v12 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v12);
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v12, v7, v7);
        v13 = (float) v10;
        v14 = (float) v11;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v12, v13, v14);
        return v12;
    }

    private static android.graphics.Matrix copyImageMatrix(android.widget.ImageView p0) {
        v2 = p0;
        v0 = androidx.transition.ChangeImageTransform$3.$SwitchMap$android$widget$ImageView$ScaleType; // static int[]
        // virtual: android.widget.ImageView.getScaleType -> android.widget.ImageView$ScaleType
        result = android.widget.ImageView.getScaleType(v2);
        v1 = result;
        // virtual: android.widget.ImageView$ScaleType.ordinal -> int
        result = android.widget.ImageView$ScaleType.ordinal(v1);
        v1 = result;
        v0 = v0[v0];
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new android.graphics.Matrix();
        // virtual: android.widget.ImageView.getImageMatrix -> android.graphics.Matrix
        result = android.widget.ImageView.getImageMatrix(v2);
        v1 = result;
        v0 = /* new android.graphics.Matrix(v1); */ android.graphics.Matrix.<init>(v0, v1);
        return v0;
        // static: androidx.transition.ChangeImageTransform.centerCropMatrix -> android.graphics.Matrix
        result = androidx.transition.ChangeImageTransform.centerCropMatrix(v2);
        v0 = result;
        return v0;
        // static: androidx.transition.ChangeImageTransform.fitXYMatrix -> android.graphics.Matrix
        result = androidx.transition.ChangeImageTransform.fitXYMatrix(v2);
        v0 = result;
        return v0;
        v0 = v1;
        v0 = 0;
        v0 = exception;
    }

    private android.animation.ObjectAnimator createMatrixAnimator(android.widget.ImageView p0, android.graphics.Matrix p1, android.graphics.Matrix p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY; // static android.util.Property
        v1 = new androidx.transition.TransitionUtils$MatrixEvaluator();
        v1 = /* new androidx.transition.TransitionUtils$MatrixEvaluator(); */ androidx.transition.TransitionUtils$MatrixEvaluator.<init>(v1);
        v2 = 2;
        v2 = new android.graphics.Matrix[v2];
        v3 = 0;
        v0[v2] = v6;
        v3 = 1;
        v0[v2] = v7;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v5, v0, v1, v2);
        v0 = result;
        return v0;
    }

    private android.animation.ObjectAnimator createNullAnimator(android.widget.ImageView p0) {
        v5 = this;
        v6 = p0;
        v0 = androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY; // static android.util.Property
        v1 = androidx.transition.ChangeImageTransform.NULL_MATRIX_EVALUATOR; // static android.animation.TypeEvaluator
        v2 = 2;
        v2 = new android.graphics.Matrix[v2];
        v3 = 0;
        v4 = 0;
        v0[v2] = v4;
        v3 = 1;
        v0[v2] = v4;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v6, v0, v1, v2);
        v0 = result;
        return v0;
    }

    private static android.graphics.Matrix fitXYMatrix(android.widget.ImageView p0) {
        v5 = p0;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v5);
        v0 = result;
        v1 = new android.graphics.Matrix();
        v1 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v1);
        // virtual: android.widget.ImageView.getWidth -> int
        result = android.widget.ImageView.getWidth(v5);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v3 = result;
        v3 = (float) v3;
        v2 /= v3;
        // virtual: android.widget.ImageView.getHeight -> int
        result = android.widget.ImageView.getHeight(v5);
        v3 = result;
        v3 = (float) v3;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v4 = result;
        v4 = (float) v4;
        v3 /= v4;
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v1, v2, v3);
        return v1;
    }

    public void method_33778() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeImageTransform.captureValues(v0, v1);
        return;
    }

    public void method_33779() {
        v0 = this;
        v1 = v6;
        androidx.transition.ChangeImageTransform.captureValues(v0, v1);
        return;
    }

    public void method_33783() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = 0;
        if (v12 == null) goto L_010a;
        if (v13 != null) goto L_001e;
        goto L_010a;
        v1 = v12.values; // java.util.Map
        v2 = "android:changeImageTransform:bounds";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (android.graphics.Rect) v0;
        v3 = v13.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v2);
        v2 = result;
        v2 = (android.graphics.Rect) v0;
        if (v1 == null) goto L_0108;
        if (v2 != null) goto L_004e;
        goto L_0108;
        v3 = v12.values; // java.util.Map
        v4 = "android:changeImageTransform:matrix";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v3, v4);
        v3 = result;
        v3 = (android.graphics.Matrix) v0;
        v5 = v13.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v5, v4);
        v4 = result;
        v4 = (android.graphics.Matrix) v0;
        if (v3 != null) goto L_007c;
        if (v4 == null) goto L_008c;
        if (v3 == null) goto L_0090;
        // virtual: android.graphics.Matrix.equals -> boolean
        result = android.graphics.Matrix.equals(v3, v4);
        v5 = result;
        if (v5 == null) goto L_0090;
        v5 = 1;
        goto L_0092;
        v5 = 0;
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v1, v2);
        v6 = result;
        if (v6 == null) goto L_00a4;
        if (v5 == null) goto L_00a4;
        return v0;
        v0 = v13.view; // android.view.View
        v0 = (android.widget.ImageView) v0;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v0);
        v6 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v6);
        v7 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v6);
        v8 = result;
        androidx.transition.ImageViewUtils.startAnimateTransform(v0);
        if (v7 == null) goto L_00f8;
        if (v8 != null) goto L_00d4;
        goto L_00f8;
        if (v3 != null) goto L_00dc;
        v3 = androidx.transition.MatrixUtils.IDENTITY_MATRIX; // static android.graphics.Matrix
        if (v4 != null) goto L_00e4;
        v4 = androidx.transition.MatrixUtils.IDENTITY_MATRIX; // static android.graphics.Matrix
        v9 = androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY; // static android.util.Property
        android.util.Property.set(v9, v0, v3);
        // direct: androidx.transition.ChangeImageTransform.createMatrixAnimator -> android.animation.ObjectAnimator
        result = androidx.transition.ChangeImageTransform.createMatrixAnimator(v10, v0, v3, v4);
        v9 = result;
        goto L_0100;
        // direct: androidx.transition.ChangeImageTransform.createNullAnimator -> android.animation.ObjectAnimator
        result = androidx.transition.ChangeImageTransform.createNullAnimator(v10, v0);
        v9 = result;
        androidx.transition.ImageViewUtils.reserveEndAnimateTransform(v0, v9);
        return v9;
        return v0;
        return v0;
    }

    public void method_33787() {
        v1 = this;
        v0 = androidx.transition.ChangeImageTransform.sTransitionProperties; // static java.lang.String[]
        return v0;
    }

}
