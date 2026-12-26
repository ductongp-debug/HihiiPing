package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/CutCornerTreatment;
public class CutCornerTreatment extends com.google.android.material.shape.CornerTreatment {


    // --- Instance Fields ---
    private final float size;

    public void CutCornerTreatment(float p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new com.google.android.material.shape.CornerTreatment(); */ com.google.android.material.shape.CornerTreatment.<init>(v0);
        v0.size = v1; // float
        return;
    }

    public void method_41587() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v5.size; // float
        v0 = v0 * v7;
        v1 = 0;
        com.google.android.material.shape.ShapePath.reset(v8, v1, v0);
        v0 = (double) v6;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v0, v1);
        v0 = result;
        v2 = v5.size; // float
        v2 = (double) v2;
        v0 = v0 * v2;
        v2 = (double) v7;
        v0 = v0 * v2;
        v0 = (float) v0;
        v1 = (double) v6;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v1, v2);
        v1 = result;
        v3 = v5.size; // float
        v3 = (double) v3;
        v1 = v1 * v3;
        v3 = (double) v7;
        v1 = v1 * v3;
        v1 = (float) v1;
        com.google.android.material.shape.ShapePath.lineTo(v8, v0, v1);
        return;
    }

}
