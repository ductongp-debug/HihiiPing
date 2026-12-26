package androidx.transition;

// Decompiled from: Landroidx/transition/ViewUtilsBase;
 class ViewUtilsBase {


    // --- Instance Fields ---
    private float[] mMatrixValues;

     void ViewUtilsBase() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_35077() {
        v2 = this;
        v3 = v8;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v3);
        v0 = result;
        if (v0 != null) goto L_0020;
        v0 = androidx.transition.R$id.save_non_transition_alpha; // static int
        v1 = 0;
        android.view.View.setTag(v3, v0, v1);
        return;
    }

    public void method_35078() {
        v3 = this;
        v4 = v9;
        v0 = androidx.transition.R$id.save_non_transition_alpha; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v4, v0);
        v0 = result;
        v0 = (java.lang.Float) v0;
        if (v0 == null) goto L_0030;
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v4);
        v1 = result;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v0);
        v2 = result;
        v1 /= v2;
        return v1;
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v4);
        v1 = result;
        return v1;
    }

    public void method_35079() {
        v2 = this;
        v3 = v8;
        v0 = androidx.transition.R$id.save_non_transition_alpha; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v3, v0);
        v0 = result;
        if (v0 != null) goto L_0032;
        v0 = androidx.transition.R$id.save_non_transition_alpha; // static int
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v3);
        v1 = result;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v1);
        v1 = result;
        android.view.View.setTag(v3, v0, v1);
        return;
    }

    public void method_35080() {
        v10 = this;
        v11 = v17;
        v12 = v18;
        v0 = 1.0f; // 0x3f800000
        v1 = 2;
        v2 = 0;
        if (v12 == null) goto L_00ce;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v12);
        v3 = result;
        if (v3 == null) goto L_0026;
        goto L_00ce;
        v3 = v10.mMatrixValues; // float[]
        if (v3 != null) goto L_003c;
        v4 = 9;
        v4 = new float[v4];
        v3 = v4;
        v10.mMatrixValues = v4; // float[]
        android.graphics.Matrix.getValues(v12, v3);
        v4 = 3;
        v4 = v0[v3];
        v5 = v4 * v4;
        v0 -= v5;
        v5 = (double) v0;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v5, v6);
        v5 = result;
        v0 = (float) v5;
        v5 = 0;
        v6 = v0[v3];
        v6 = cmpg-float(v6, v2);
        if (v6 >= 0) goto L_006c;
        v6 = -1;
        goto L_006e;
        v6 = 1;
        v6 = (float) v6;
        v0 = v0 * v6;
        v6 = (double) v4;
        v8 = (double) v0;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v6, v7, v8, v9);
        v6 = result;
        // static: java.lang.Math.toDegrees -> double
        result = java.lang.Math.toDegrees(v6, v7);
        v6 = result;
        v6 = (float) v6;
        v5 = v0[v3];
        v5 /= v0;
        v7 = 4;
        v7 = v0[v3];
        v7 /= v0;
        v1 = v0[v3];
        v8 = 5;
        v8 = v0[v3];
        android.view.View.setPivotX(v11, v2);
        android.view.View.setPivotY(v11, v2);
        android.view.View.setTranslationX(v11, v1);
        android.view.View.setTranslationY(v11, v8);
        android.view.View.setRotation(v11, v6);
        android.view.View.setScaleX(v11, v5);
        android.view.View.setScaleY(v11, v7);
        goto L_0110;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v11);
        v3 = result;
        v3 /= v1;
        v3 = (float) v3;
        android.view.View.setPivotX(v11, v3);
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v11);
        v3 = result;
        v3 /= v1;
        v1 = (float) v3;
        android.view.View.setPivotY(v11, v1);
        android.view.View.setTranslationX(v11, v2);
        android.view.View.setTranslationY(v11, v2);
        android.view.View.setScaleX(v11, v0);
        android.view.View.setScaleY(v11, v0);
        android.view.View.setRotation(v11, v2);
        return;
    }

    public void method_35081() {
        v0 = this;
        v1 = v10;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        android.view.View.setLeft(v1, v2);
        android.view.View.setTop(v1, v3);
        android.view.View.setRight(v1, v4);
        android.view.View.setBottom(v1, v5);
        return;
    }

    public void method_35082() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = androidx.transition.R$id.save_non_transition_alpha; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v3, v0);
        v0 = result;
        v0 = (java.lang.Float) v0;
        if (v0 == null) goto L_0034;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v0);
        v1 = result;
        v1 = v1 * v4;
        android.view.View.setAlpha(v3, v1);
        goto L_003a;
        android.view.View.setAlpha(v3, v4);
        return;
    }

    public void method_35083() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v5);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_0046;
        v1 = v0;
        v1 = (android.view.View) v0;
        androidx.transition.ViewUtilsBase.transformMatrixToGlobal(v4, v1, v6);
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v1);
        v2 = result;
        v2 = -v2;
        v2 = (float) v2;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v1);
        v3 = result;
        v3 = -v3;
        v3 = (float) v3;
        // virtual: android.graphics.Matrix.preTranslate -> boolean
        result = android.graphics.Matrix.preTranslate(v6, v2, v3);
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v5);
        v1 = result;
        v1 = (float) v1;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.graphics.Matrix.preTranslate -> boolean
        result = android.graphics.Matrix.preTranslate(v6, v1, v2);
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v5);
        v1 = result;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v1);
        v2 = result;
        if (v2 != null) goto L_007a;
        // virtual: android.graphics.Matrix.preConcat -> boolean
        result = android.graphics.Matrix.preConcat(v6, v1);
        return;
    }

    public void method_35084() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v5);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_0042;
        v1 = v0;
        v1 = (android.view.View) v0;
        androidx.transition.ViewUtilsBase.transformMatrixToLocal(v4, v1, v6);
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v1);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v1);
        v3 = result;
        v3 = (float) v3;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v6, v2, v3);
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v5);
        v1 = result;
        v1 = (float) v1;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v6, v1, v2);
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v5);
        v1 = result;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v1);
        v2 = result;
        if (v2 != null) goto L_008c;
        v2 = new android.graphics.Matrix();
        v2 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v2);
        // virtual: android.graphics.Matrix.invert -> boolean
        result = android.graphics.Matrix.invert(v1, v2);
        v3 = result;
        if (v3 == null) goto L_008c;
        // virtual: android.graphics.Matrix.postConcat -> boolean
        result = android.graphics.Matrix.postConcat(v6, v2);
        return;
    }

}
