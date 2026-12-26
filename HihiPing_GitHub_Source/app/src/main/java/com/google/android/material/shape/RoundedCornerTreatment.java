package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/RoundedCornerTreatment;
public class RoundedCornerTreatment extends com.google.android.material.shape.CornerTreatment {


    // --- Instance Fields ---
    private final float radius;

    public void RoundedCornerTreatment(float p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new com.google.android.material.shape.CornerTreatment(); */ com.google.android.material.shape.CornerTreatment.<init>(v0);
        v0.radius = v1; // float
        return;
    }

    public void method_41703() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = v10.radius; // float
        v0 = v0 * v12;
        v1 = 0;
        com.google.android.material.shape.ShapePath.reset(v13, v1, v0);
        v0 = v10.radius; // float
        v1 = 2.0f; // 0x40000000
        v2 = v0 * v1;
        v6 = v2 * v12;
        v0 = v0 * v1;
        v7 = v0 * v12;
        v0 = 180.0f; // 0x43340000
        v8 = v11 + v0;
        v4 = 0;
        v5 = 0;
        v9 = 90.0f; // 0x42b40000
        v3 = v13;
        com.google.android.material.shape.ShapePath.addArc(v3, v4, v5, v6, v7, v8, v9);
        return;
    }

}
