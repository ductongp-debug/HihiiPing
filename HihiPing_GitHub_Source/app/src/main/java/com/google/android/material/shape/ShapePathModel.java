package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/ShapePathModel;
public class ShapePathModel {

    // --- Static Fields ---
    private static final com.google.android.material.shape.CornerTreatment DEFAULT_CORNER_TREATMENT;
    private static final com.google.android.material.shape.EdgeTreatment DEFAULT_EDGE_TREATMENT;

    // --- Instance Fields ---
    private com.google.android.material.shape.EdgeTreatment bottomEdge;
    private com.google.android.material.shape.CornerTreatment bottomLeftCorner;
    private com.google.android.material.shape.CornerTreatment bottomRightCorner;
    private com.google.android.material.shape.EdgeTreatment leftEdge;
    private com.google.android.material.shape.EdgeTreatment rightEdge;
    private com.google.android.material.shape.EdgeTreatment topEdge;
    private com.google.android.material.shape.CornerTreatment topLeftCorner;
    private com.google.android.material.shape.CornerTreatment topRightCorner;

    static {
        v0 = new com.google.android.material.shape.CornerTreatment();
        v0 = /* new com.google.android.material.shape.CornerTreatment(); */ com.google.android.material.shape.CornerTreatment.<init>(v0);
        com.google.android.material.shape.ShapePathModel.DEFAULT_CORNER_TREATMENT = v0; // static com.google.android.material.shape.CornerTreatment
        v0 = new com.google.android.material.shape.EdgeTreatment();
        v0 = /* new com.google.android.material.shape.EdgeTreatment(); */ com.google.android.material.shape.EdgeTreatment.<init>(v0);
        com.google.android.material.shape.ShapePathModel.DEFAULT_EDGE_TREATMENT = v0; // static com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void ShapePathModel() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = com.google.android.material.shape.ShapePathModel.DEFAULT_CORNER_TREATMENT; // static com.google.android.material.shape.CornerTreatment
        v1.topLeftCorner = v0; // com.google.android.material.shape.CornerTreatment
        v1.topRightCorner = v0; // com.google.android.material.shape.CornerTreatment
        v1.bottomRightCorner = v0; // com.google.android.material.shape.CornerTreatment
        v1.bottomLeftCorner = v0; // com.google.android.material.shape.CornerTreatment
        v0 = com.google.android.material.shape.ShapePathModel.DEFAULT_EDGE_TREATMENT; // static com.google.android.material.shape.EdgeTreatment
        v1.topEdge = v0; // com.google.android.material.shape.EdgeTreatment
        v1.rightEdge = v0; // com.google.android.material.shape.EdgeTreatment
        v1.bottomEdge = v0; // com.google.android.material.shape.EdgeTreatment
        v1.leftEdge = v0; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41745() {
        v1 = this;
        v0 = v1.bottomEdge; // com.google.android.material.shape.EdgeTreatment
        return v0;
    }

    public void method_41746() {
        v1 = this;
        v0 = v1.bottomLeftCorner; // com.google.android.material.shape.CornerTreatment
        return v0;
    }

    public void method_41747() {
        v1 = this;
        v0 = v1.bottomRightCorner; // com.google.android.material.shape.CornerTreatment
        return v0;
    }

    public void method_41748() {
        v1 = this;
        v0 = v1.leftEdge; // com.google.android.material.shape.EdgeTreatment
        return v0;
    }

    public void method_41749() {
        v1 = this;
        v0 = v1.rightEdge; // com.google.android.material.shape.EdgeTreatment
        return v0;
    }

    public void method_41750() {
        v1 = this;
        v0 = v1.topEdge; // com.google.android.material.shape.EdgeTreatment
        return v0;
    }

    public void method_41751() {
        v1 = this;
        v0 = v1.topLeftCorner; // com.google.android.material.shape.CornerTreatment
        return v0;
    }

    public void method_41752() {
        v1 = this;
        v0 = v1.topRightCorner; // com.google.android.material.shape.CornerTreatment
        return v0;
    }

    public void method_41753() {
        v0 = this;
        v1 = v6;
        v0.topLeftCorner = v1; // com.google.android.material.shape.CornerTreatment
        v0.topRightCorner = v1; // com.google.android.material.shape.CornerTreatment
        v0.bottomRightCorner = v1; // com.google.android.material.shape.CornerTreatment
        v0.bottomLeftCorner = v1; // com.google.android.material.shape.CornerTreatment
        return;
    }

    public void method_41754() {
        v0 = this;
        v1 = v6;
        v0.leftEdge = v1; // com.google.android.material.shape.EdgeTreatment
        v0.topEdge = v1; // com.google.android.material.shape.EdgeTreatment
        v0.rightEdge = v1; // com.google.android.material.shape.EdgeTreatment
        v0.bottomEdge = v1; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41755() {
        v0 = this;
        v1 = v6;
        v0.bottomEdge = v1; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41756() {
        v0 = this;
        v1 = v6;
        v0.bottomLeftCorner = v1; // com.google.android.material.shape.CornerTreatment
        return;
    }

    public void method_41757() {
        v0 = this;
        v1 = v6;
        v0.bottomRightCorner = v1; // com.google.android.material.shape.CornerTreatment
        return;
    }

    public void method_41758() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.topLeftCorner = v1; // com.google.android.material.shape.CornerTreatment
        v0.topRightCorner = v2; // com.google.android.material.shape.CornerTreatment
        v0.bottomRightCorner = v3; // com.google.android.material.shape.CornerTreatment
        v0.bottomLeftCorner = v4; // com.google.android.material.shape.CornerTreatment
        return;
    }

    public void method_41759() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.leftEdge = v1; // com.google.android.material.shape.EdgeTreatment
        v0.topEdge = v2; // com.google.android.material.shape.EdgeTreatment
        v0.rightEdge = v3; // com.google.android.material.shape.EdgeTreatment
        v0.bottomEdge = v4; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41760() {
        v0 = this;
        v1 = v6;
        v0.leftEdge = v1; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41761() {
        v0 = this;
        v1 = v6;
        v0.rightEdge = v1; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41762() {
        v0 = this;
        v1 = v6;
        v0.topEdge = v1; // com.google.android.material.shape.EdgeTreatment
        return;
    }

    public void method_41763() {
        v0 = this;
        v1 = v6;
        v0.topLeftCorner = v1; // com.google.android.material.shape.CornerTreatment
        return;
    }

    public void method_41764() {
        v0 = this;
        v1 = v6;
        v0.topRightCorner = v1; // com.google.android.material.shape.CornerTreatment
        return;
    }

}
