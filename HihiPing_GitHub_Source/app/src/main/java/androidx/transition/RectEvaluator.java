package androidx.transition;

// Decompiled from: Landroidx/transition/RectEvaluator;
 class RectEvaluator implements android.animation.TypeEvaluator {


    // --- Instance Fields ---
    private android.graphics.Rect mRect;

     void RectEvaluator() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

     void RectEvaluator(android.graphics.Rect p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mRect = v1; // android.graphics.Rect
        return;
    }

    public void method_34271() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v8.left; // int
        v1 = v9.left; // int
        v2 = v8.left; // int
        v1 -= v2;
        v1 = (float) v1;
        v1 = v1 * v7;
        v1 = (int) v1;
        v0 += v1;
        v1 = v8.top; // int
        v2 = v9.top; // int
        v3 = v8.top; // int
        v2 -= v3;
        v2 = (float) v2;
        v2 = v2 * v7;
        v2 = (int) v2;
        v1 += v2;
        v2 = v8.right; // int
        v3 = v9.right; // int
        v4 = v8.right; // int
        v3 -= v4;
        v3 = (float) v3;
        v3 = v3 * v7;
        v3 = (int) v3;
        v2 += v3;
        v3 = v8.bottom; // int
        v4 = v9.bottom; // int
        v5 = v8.bottom; // int
        v4 -= v5;
        v4 = (float) v4;
        v4 = v4 * v7;
        v4 = (int) v4;
        v3 += v4;
        v4 = v6.mRect; // android.graphics.Rect
        if (v4 != null) goto L_0084;
        v4 = new android.graphics.Rect();
        v4 = /* new android.graphics.Rect(v0, v1, v2, v3); */ android.graphics.Rect.<init>(v4, v0, v1, v2, v3);
        return v4;
        android.graphics.Rect.set(v4, v0, v1, v2, v3);
        v4 = v6.mRect; // android.graphics.Rect
        return v4;
    }

    public void method_34272() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v2 = (android.graphics.Rect) v0;
        v3 = (android.graphics.Rect) v0;
        // virtual: androidx.transition.RectEvaluator.evaluate -> android.graphics.Rect
        result = androidx.transition.RectEvaluator.evaluate(v0, v1, v2, v3);
        v1 = result;
        return v1;
    }

}
