package com.google.android.material.bottomappbar;

// Decompiled from: Lcom/google/android/material/bottomappbar/BottomAppBarTopEdgeTreatment;
public class BottomAppBarTopEdgeTreatment extends com.google.android.material.shape.EdgeTreatment {

    // --- Static Fields ---
    private static final int ANGLE_LEFT;
    private static final int ANGLE_UP;
    private static final int ARC_HALF;
    private static final int ARC_QUARTER;

    // --- Instance Fields ---
    private float cradleVerticalOffset;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public void BottomAppBarTopEdgeTreatment(float p0, float p1, float p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new com.google.android.material.shape.EdgeTreatment(); */ com.google.android.material.shape.EdgeTreatment.<init>(v2);
        v2.fabMargin = v3; // float
        v2.roundedCornerRadius = v4; // float
        v2.cradleVerticalOffset = v5; // float
        v0 = 0;
        v1 = cmpg-float(v5, v0);
        if (v1 < 0) goto L_0032;
        v2.horizontalOffset = v0; // float
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "cradleVerticalOffset must be positive.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void method_38035() {
        v1 = this;
        v0 = v1.cradleVerticalOffset; // float
        return v0;
    }

    public void method_38036() {
        v26 = this;
        v27 = v34;
        v28 = v35;
        v29 = v36;
        v0 = v26;
        v1 = v27;
        v9 = v29;
        v2 = v0.fabDiameter; // float
        v10 = 0;
        v3 = cmpl-float(v2, v10);
        if (v3 != null) goto L_0032;
        com.google.android.material.shape.ShapePath.lineTo(v9, v1, v10);
        return;
        v3 = v0.fabMargin; // float
        v11 = 2.0f; // 0x40000000
        v3 = v3 * v11;
        v12 = v3 + v2;
        v13 = v12 / v11;
        v2 = v0.roundedCornerRadius; // float
        v14 = v28 * v2;
        v2 = v1 / v11;
        v3 = v0.horizontalOffset; // float
        v15 = v2 + v3;
        v2 = v0.cradleVerticalOffset; // float
        v2 = v2 * v28;
        v3 = 1.0f; // 0x3f800000
        v4 = v3 - v28;
        v4 = v4 * v13;
        v16 = v2 + v4;
        v17 = v16 / v13;
        v2 = cmpl-float(v17, v3);
        if (v2 < 0) goto L_0086;
        com.google.android.material.shape.ShapePath.lineTo(v9, v1, v10);
        return;
        v18 = v13 + v14;
        v19 = v18 * v18;
        v20 = v16 + v14;
        v2 = v20 * v20;
        v2 = v19 - v2;
        v2 = (double) v2;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v2, v3);
        v2 = result;
        v8 = (float) v2;
        v21 = v15 - v8;
        v22 = v15 + v8;
        v2 = v8 / v20;
        v2 = (double) v2;
        // static: java.lang.Math.atan -> double
        result = java.lang.Math.atan(v2, v3);
        v2 = result;
        // static: java.lang.Math.toDegrees -> double
        result = java.lang.Math.toDegrees(v2, v3);
        v2 = result;
        v7 = (float) v2;
        v2 = 90.0f; // 0x42b40000
        v23 = v2 - v7;
        v2 = v21 - v14;
        com.google.android.material.shape.ShapePath.lineTo(v9, v2, v10);
        v3 = v21 - v14;
        v4 = 0;
        v5 = v21 + v14;
        v6 = v14 * v11;
        v24 = 270.0f; // 0x43870000
        v2 = v29;
        v25 = v7;
        v7 = v24;
        v24 = v8;
        v8 = v25;
        com.google.android.material.shape.ShapePath.addArc(v2, v3, v4, v5, v6, v7, v8);
        v3 = v15 - v13;
        v2 = -v13;
        v4 = v2 - v16;
        v5 = v15 + v13;
        v6 = v13 - v16;
        v2 = 180.0f; // 0x43340000
        v7 = v2 - v23;
        v8 = v23 * v11;
        v8 -= v2;
        v2 = v29;
        com.google.android.material.shape.ShapePath.addArc(v2, v3, v4, v5, v6, v7, v8);
        v3 = v22 - v14;
        v4 = 0;
        v5 = v22 + v14;
        v6 = v14 * v11;
        v2 = 270.0f; // 0x43870000
        v7 = v2 - v25;
        v2 = v29;
        v8 = v25;
        com.google.android.material.shape.ShapePath.addArc(v2, v3, v4, v5, v6, v7, v8);
        com.google.android.material.shape.ShapePath.lineTo(v9, v1, v10);
        return;
    }

     void method_38037() {
        v1 = this;
        v0 = v1.fabMargin; // float
        return v0;
    }

     void method_38038() {
        v1 = this;
        v0 = v1.roundedCornerRadius; // float
        return v0;
    }

     void method_38039() {
        v1 = this;
        v0 = v1.fabDiameter; // float
        return v0;
    }

     void method_38040() {
        v1 = this;
        v0 = v1.horizontalOffset; // float
        return v0;
    }

     void method_38041() {
        v0 = this;
        v1 = v6;
        v0.cradleVerticalOffset = v1; // float
        return;
    }

     void method_38042() {
        v0 = this;
        v1 = v6;
        v0.fabMargin = v1; // float
        return;
    }

     void method_38043() {
        v0 = this;
        v1 = v6;
        v0.roundedCornerRadius = v1; // float
        return;
    }

     void method_38044() {
        v0 = this;
        v1 = v6;
        v0.fabDiameter = v1; // float
        return;
    }

     void method_38045() {
        v0 = this;
        v1 = v6;
        v0.horizontalOffset = v1; // float
        return;
    }

}
