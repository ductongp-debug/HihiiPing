package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/TriangleEdgeTreatment;
public class TriangleEdgeTreatment extends com.google.android.material.shape.EdgeTreatment {


    // --- Instance Fields ---
    private final boolean inside;
    private final float size;

    public void TriangleEdgeTreatment(float p0, boolean p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new com.google.android.material.shape.EdgeTreatment(); */ com.google.android.material.shape.EdgeTreatment.<init>(v0);
        v0.size = v1; // float
        v0.inside = v2; // boolean
        return;
    }

    public void method_41787() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = 2.0f; // 0x40000000
        v1 = v5 / v0;
        v2 = v4.size; // float
        v2 = v2 * v6;
        v1 -= v2;
        v2 = 0;
        com.google.android.material.shape.ShapePath.lineTo(v7, v1, v2);
        v1 = v5 / v0;
        v3 = v4.inside; // boolean
        if (v3 == null) goto L_003e;
        v3 = v4.size; // float
        goto L_0044;
        v3 = v4.size; // float
        v3 = -v3;
        v3 = v3 * v6;
        com.google.android.material.shape.ShapePath.lineTo(v7, v1, v3);
        v0 = v5 / v0;
        v1 = v4.size; // float
        v1 = v1 * v6;
        v0 += v1;
        com.google.android.material.shape.ShapePath.lineTo(v7, v0, v2);
        com.google.android.material.shape.ShapePath.lineTo(v7, v5, v2);
        return;
    }

}
