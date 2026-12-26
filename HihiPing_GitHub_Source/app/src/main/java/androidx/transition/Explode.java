package androidx.transition;

// Decompiled from: Landroidx/transition/Explode;
public class Explode extends androidx.transition.Visibility {

    // --- Static Fields ---
    private static java.lang.String PROPNAME_SCREEN_BOUNDS;
    private static final android.animation.TimeInterpolator sAccelerate;
    private static final android.animation.TimeInterpolator sDecelerate;

    // --- Instance Fields ---
    private int[] mTempLoc;

    static {
        v0 = "android:explode:screenBounds";
        androidx.transition.Explode.PROPNAME_SCREEN_BOUNDS = v0; // static java.lang.String
        v0 = new android.view.animation.DecelerateInterpolator();
        v0 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v0);
        androidx.transition.Explode.sDecelerate = v0; // static android.animation.TimeInterpolator
        v0 = new android.view.animation.AccelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateInterpolator(); */ android.view.animation.AccelerateInterpolator.<init>(v0);
        androidx.transition.Explode.sAccelerate = v0; // static android.animation.TimeInterpolator
        return;
    }

    public void Explode() {
        v1 = this;
        v1 = /* new androidx.transition.Visibility(); */ androidx.transition.Visibility.<init>(v1);
        v0 = 2;
        v0 = new int[v0];
        v1.mTempLoc = v0; // int[]
        v0 = new androidx.transition.CircularPropagation();
        v0 = /* new androidx.transition.CircularPropagation(); */ androidx.transition.CircularPropagation.<init>(v0);
        androidx.transition.Explode.setPropagation(v1, v0);
        return;
    }

    public void Explode(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.transition.Visibility(v2, v3); */ androidx.transition.Visibility.<init>(v1, v2, v3);
        v0 = 2;
        v0 = new int[v0];
        v1.mTempLoc = v0; // int[]
        v0 = new androidx.transition.CircularPropagation();
        v0 = /* new androidx.transition.CircularPropagation(); */ androidx.transition.CircularPropagation.<init>(v0);
        androidx.transition.Explode.setPropagation(v1, v0);
        return;
    }

    private static float calculateDistance(float p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = v2 * v2;
        v1 = v3 * v3;
        v0 += v1;
        v0 = (double) v0;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v0, v1);
        v0 = result;
        v0 = (float) v0;
        return v0;
    }

    private static float calculateMaxDistance(android.view.View p0, int p1, int p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v4);
        v0 = result;
        v0 -= v5;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v0);
        v0 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v1 = result;
        v1 -= v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v1);
        v1 = result;
        v2 = (float) v0;
        v3 = (float) v1;
        // static: androidx.transition.Explode.calculateDistance -> float
        result = androidx.transition.Explode.calculateDistance(v2, v3);
        v2 = result;
        return v2;
    }

    private void calculateOut(android.view.View p0, android.graphics.Rect p1, int[] p2) {
        v20 = this;
        v21 = p0;
        v22 = p1;
        v23 = p2;
        v0 = v20;
        v1 = v21;
        v2 = v0.mTempLoc; // int[]
        android.view.View.getLocationOnScreen(v1, v2);
        v2 = v0.mTempLoc; // int[]
        v3 = 0;
        v4 = v0[v2];
        v5 = 1;
        v2 = v0[v2];
        result = androidx.transition.Explode.getEpicenter(v20); // android.graphics.Rect
        v6 = result;
        if (v6 != null) goto L_0080;
        result = android.view.View.getWidth(v21); // int
        v7 = result;
        v7 = v7 / 2;
        v7 += v4;
        result = android.view.View.getTranslationX(v21); // float
        v8 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v8);
        v8 = result;
        v7 += v8;
        result = android.view.View.getHeight(v21); // int
        v8 = result;
        v8 = v8 / 2;
        v8 += v2;
        result = android.view.View.getTranslationY(v21); // float
        v9 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v9);
        v9 = result;
        v8 += v9;
        goto L_0090;
        // virtual: android.graphics.Rect.centerX -> int
        result = android.graphics.Rect.centerX(v6);
        v7 = result;
        // virtual: android.graphics.Rect.centerY -> int
        result = android.graphics.Rect.centerY(v6);
        v8 = result;
        result = android.graphics.Rect.centerX(v22); // int
        v9 = result;
        result = android.graphics.Rect.centerY(v22); // int
        v10 = result;
        v11 = v9 - v7;
        v11 = (float) v11;
        v12 = v10 - v8;
        v12 = (float) v12;
        v13 = 0;
        v14 = cmpl-float(v11, v13);
        if (v14 != null) goto L_00f0;
        v13 = cmpl-float(v12, v13);
        if (v13 != null) goto L_00f0;
        // static: java.lang.Math.random -> double
        result = java.lang.Math.random();
        v13 = result;
        v15 = 4611686018427387904L;
        v13 = v13 * v15;
        v13 = (float) v13;
        v14 = 1.0f; // 0x3f800000
        v11 = v13 - v14;
        // static: java.lang.Math.random -> double
        result = java.lang.Math.random();
        v17 = result;
        v19 = v6;
        v5 = v17 * v15;
        v5 = (float) v5;
        v12 = v5 - v14;
        goto L_00f4;
        v19 = v6;
        // static: androidx.transition.Explode.calculateDistance -> float
        result = androidx.transition.Explode.calculateDistance(v11, v12);
        v5 = result;
        v11 /= v5;
        v12 /= v5;
        v6 = v7 - v4;
        v14 = v8 - v2;
        // static: androidx.transition.Explode.calculateMaxDistance -> float
        result = androidx.transition.Explode.calculateMaxDistance(v1, v6, v14);
        v6 = result;
        v14 = v6 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v14);
        v14 = result;
        v0[v23] = v14;
        v3 = v6 * v12;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        v13 = 1;
        v0[v23] = v3;
        return;
    }

    private void captureValues(androidx.transition.TransitionValues p0) {
        v8 = this;
        v9 = p0;
        v0 = v9.view; // android.view.View
        v1 = v8.mTempLoc; // int[]
        android.view.View.getLocationOnScreen(v0, v1);
        v1 = v8.mTempLoc; // int[]
        v2 = 0;
        v2 = v0[v1];
        v3 = 1;
        v1 = v0[v1];
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v3 = result;
        v3 += v2;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v4 = result;
        v4 += v1;
        v5 = v9.values; // java.util.Map
        v6 = new android.graphics.Rect();
        v6 = /* new android.graphics.Rect(v2, v1, v3, v4); */ android.graphics.Rect.<init>(v6, v2, v1, v3, v4);
        v7 = "android:explode:screenBounds";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v7, v6);
        return;
    }

    public void method_33934() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility.captureEndValues(v0, v1);
        androidx.transition.Explode.captureValues(v0, v1);
        return;
    }

    public void method_33935() {
        v0 = this;
        v1 = v6;
        androidx.transition.Visibility.captureStartValues(v0, v1);
        androidx.transition.Explode.captureValues(v0, v1);
        return;
    }

    public void method_33938() {
        v17 = this;
        v18 = v26;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v0 = v17;
        v10 = v21;
        if (v10 != null) goto L_0024;
        v1 = 0;
        return v1;
        v1 = v10.values; // java.util.Map
        v2 = "android:explode:screenBounds";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v11 = v1;
        v11 = (android.graphics.Rect) v0;
        result = android.view.View.getTranslationX(v19); // float
        v12 = result;
        result = android.view.View.getTranslationY(v19); // float
        v13 = result;
        v1 = v0.mTempLoc; // int[]
        v14 = v18;
        androidx.transition.Explode.calculateOut(v0, v14, v11, v1);
        v1 = v0.mTempLoc; // int[]
        v2 = 0;
        v2 = v0[v1];
        v2 = (float) v2;
        v15 = v12 + v2;
        v2 = 1;
        v1 = v0[v1];
        v1 = (float) v1;
        v16 = v13 + v1;
        v3 = v11.left; // int
        v4 = v11.top; // int
        v9 = androidx.transition.Explode.sDecelerate; // static android.animation.TimeInterpolator
        v1 = v19;
        v2 = v21;
        v5 = v15;
        v6 = v16;
        v7 = v12;
        v8 = v13;
        result = androidx.transition.TranslationAnimationCreator.createAnimation(v1, v2, v3, v4, v5, v6, v7, v8, v9); // android.animation.Animator
        v1 = result;
        return v1;
    }

    public void method_33939() {
        v20 = this;
        v21 = v29;
        v22 = v30;
        v23 = v31;
        v24 = v32;
        v0 = v20;
        v10 = v23;
        if (v10 != null) goto L_0024;
        v1 = 0;
        return v1;
        v1 = v10.values; // java.util.Map
        v2 = "android:explode:screenBounds";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v11 = v1;
        v11 = (android.graphics.Rect) v0;
        v12 = v11.left; // int
        v13 = v11.top; // int
        result = android.view.View.getTranslationX(v22); // float
        v14 = result;
        result = android.view.View.getTranslationY(v22); // float
        v15 = result;
        v1 = v14;
        v2 = v15;
        v3 = v10.view; // android.view.View
        v4 = androidx.transition.R$id.transition_position; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v3, v4);
        v3 = result;
        v3 = (int[]) v0;
        v16 = v3;
        v0 = (int[]) v1;
        v3 = 1;
        v4 = 0;
        if (v16 == null) goto L_00a6;
        v5 = v0[v16];
        v6 = v11.left; // int
        v5 -= v6;
        v5 = (float) v5;
        v1 += v5;
        v5 = v0[v16];
        v6 = v11.top; // int
        v5 -= v6;
        v5 = (float) v5;
        v2 += v5;
        v5 = v0[v16];
        v6 = v0[v16];
        android.graphics.Rect.offsetTo(v11, v5, v6);
        v5 = v0.mTempLoc; // int[]
        v9 = v21;
        androidx.transition.Explode.calculateOut(v0, v9, v11, v5);
        v5 = v0.mTempLoc; // int[]
        v4 = v0[v5];
        v4 = (float) v4;
        v17 = v1 + v4;
        v1 = v0[v5];
        v1 = (float) v1;
        v18 = v2 + v1;
        v19 = androidx.transition.Explode.sAccelerate; // static android.animation.TimeInterpolator
        v1 = v22;
        v2 = v23;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v17;
        v8 = v18;
        v9 = v19;
        result = androidx.transition.TranslationAnimationCreator.createAnimation(v1, v2, v3, v4, v5, v6, v7, v8, v9); // android.animation.Animator
        v1 = result;
        return v1;
    }

}
