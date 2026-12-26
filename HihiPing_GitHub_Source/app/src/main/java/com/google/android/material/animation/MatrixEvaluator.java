package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/MatrixEvaluator;
public class MatrixEvaluator implements android.animation.TypeEvaluator {


    // --- Instance Fields ---
    private final float[] tempEndValues;
    private final android.graphics.Matrix tempMatrix;
    private final float[] tempStartValues;

    public void MatrixEvaluator() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 9;
        v1 = new float[v0];
        v2.tempStartValues = v1; // float[]
        v0 = new float[v0];
        v2.tempEndValues = v0; // float[]
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v2.tempMatrix = v0; // android.graphics.Matrix
        return;
    }

    public void method_36995() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v5.tempStartValues; // float[]
        android.graphics.Matrix.getValues(v7, v0);
        v0 = v5.tempEndValues; // float[]
        android.graphics.Matrix.getValues(v8, v0);
        v0 = 0;
        v1 = 9;
        if (v0 >= v1) goto L_0056;
        v1 = v5.tempEndValues; // float[]
        v2 = v0[v1];
        v3 = v5.tempStartValues; // float[]
        v4 = v0[v3];
        v2 -= v4;
        v3 = v0[v3];
        v4 = v6 * v2;
        v3 += v4;
        v0[v1] = v3;
        v0 = v0 + 1;
        goto L_0026;
        v0 = v5.tempMatrix; // android.graphics.Matrix
        v1 = v5.tempEndValues; // float[]
        android.graphics.Matrix.setValues(v0, v1);
        v0 = v5.tempMatrix; // android.graphics.Matrix
        return v0;
    }

    public void method_36996() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v2 = (android.graphics.Matrix) v0;
        v3 = (android.graphics.Matrix) v0;
        // virtual: com.google.android.material.animation.MatrixEvaluator.evaluate -> android.graphics.Matrix
        result = com.google.android.material.animation.MatrixEvaluator.evaluate(v0, v1, v2, v3);
        v1 = result;
        return v1;
    }

}
