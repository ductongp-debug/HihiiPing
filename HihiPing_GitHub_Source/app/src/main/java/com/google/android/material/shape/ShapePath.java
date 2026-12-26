package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/ShapePath;
public class ShapePath {


    // --- Instance Fields ---
    public float endX;
    public float endY;
    private final java.util.List operations;
    public float startX;
    public float startY;

    public void ShapePath() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.operations = v0; // java.util.List
        v0 = 0;
        com.google.android.material.shape.ShapePath.reset(v1, v0, v0);
        return;
    }

    public void ShapePath(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.operations = v0; // java.util.List
        com.google.android.material.shape.ShapePath.reset(v1, v2, v3);
        return;
    }

    public void method_41731() {
        v7 = this;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v13 = v23;
        v0 = new com.google.android.material.shape.ShapePath$PathArcOperation();
        v0 = /* new com.google.android.material.shape.ShapePath$PathArcOperation(v8, v9, v10, v11); */ com.google.android.material.shape.ShapePath$PathArcOperation.<init>(v0, v8, v9, v10, v11);
        v0.startAngle = v12; // float
        v0.sweepAngle = v13; // float
        v1 = v7.operations; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v0);
        v1 = v8 + v10;
        v2 = 0.5f; // 0x3f000000
        v1 = v1 * v2;
        v3 = v10 - v8;
        v4 = 2.0f; // 0x40000000
        v3 /= v4;
        v5 = v12 + v13;
        v5 = (double) v5;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v5, v6);
        v5 = result;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v5, v6);
        v5 = result;
        v5 = (float) v5;
        v3 = v3 * v5;
        v1 += v3;
        v7.endX = v1; // float
        v1 = v9 + v11;
        v1 = v1 * v2;
        v2 = v11 - v9;
        v2 /= v4;
        v3 = v12 + v13;
        v3 = (double) v3;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v3, v4);
        v3 = result;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v3, v4);
        v3 = result;
        v3 = (float) v3;
        v2 = v2 * v3;
        v1 += v2;
        v7.endY = v1; // float
        return;
    }

    public void method_41732() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 0;
        v1 = v3.operations; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003c;
        v2 = v3.operations; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v0);
        v2 = result;
        v2 = (com.google.android.material.shape.ShapePath$PathOperation) v0;
        com.google.android.material.shape.ShapePath$PathOperation.applyToPath(v2, v4, v5);
        v0 = v0 + 1;
        goto L_001a;
        return;
    }

    public void method_41733() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new com.google.android.material.shape.ShapePath$PathLineOperation();
        v0 = /* new com.google.android.material.shape.ShapePath$PathLineOperation(); */ com.google.android.material.shape.ShapePath$PathLineOperation.<init>(v0);
        // static: com.google.android.material.shape.ShapePath$PathLineOperation.access$002 -> float
        result = com.google.android.material.shape.ShapePath$PathLineOperation.access$002(v0, v3);
        // static: com.google.android.material.shape.ShapePath$PathLineOperation.access$102 -> float
        result = com.google.android.material.shape.ShapePath$PathLineOperation.access$102(v0, v4);
        v1 = v2.operations; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v0);
        v2.endX = v3; // float
        v2.endY = v4; // float
        return;
    }

    public void method_41734() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = new com.google.android.material.shape.ShapePath$PathQuadOperation();
        v0 = /* new com.google.android.material.shape.ShapePath$PathQuadOperation(); */ com.google.android.material.shape.ShapePath$PathQuadOperation.<init>(v0);
        v0.controlX = v3; // float
        v0.controlY = v4; // float
        v0.endX = v5; // float
        v0.endY = v6; // float
        v1 = v2.operations; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v0);
        v2.endX = v5; // float
        v2.endY = v6; // float
        return;
    }

    public void method_41735() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.startX = v2; // float
        v1.startY = v3; // float
        v1.endX = v2; // float
        v1.endY = v3; // float
        v0 = v1.operations; // java.util.List
        java.util.List.clear(v0);
        return;
    }

}
