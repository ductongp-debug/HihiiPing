package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/MaterialShapeDrawable;
public class MaterialShapeDrawable extends android.graphics.drawable.Drawable implements androidx.core.graphics.drawable.TintAwareDrawable {


    // --- Instance Fields ---
    private int alpha;
    private final com.google.android.material.shape.ShapePath[] cornerPaths;
    private final android.graphics.Matrix[] cornerTransforms;
    private final android.graphics.Matrix[] edgeTransforms;
    private float interpolation;
    private final android.graphics.Matrix matrix;
    private final android.graphics.Paint paint;
    private android.graphics.Paint$Style paintStyle;
    private final android.graphics.Path path;
    private final android.graphics.PointF pointF;
    private float scale;
    private final float[] scratch;
    private final float[] scratch2;
    private final android.graphics.Region scratchRegion;
    private int shadowColor;
    private int shadowElevation;
    private boolean shadowEnabled;
    private int shadowRadius;
    private final com.google.android.material.shape.ShapePath shapePath;
    private com.google.android.material.shape.ShapePathModel shapedViewModel;
    private float strokeWidth;
    private android.graphics.PorterDuffColorFilter tintFilter;
    private android.content.res.ColorStateList tintList;
    private android.graphics.PorterDuff$Mode tintMode;
    private final android.graphics.Region transparentRegion;
    private boolean useTintColorForShadow;

    public void MaterialShapeDrawable() {
        v1 = this;
        v0 = 0;
        v1 = /* new com.google.android.material.shape.MaterialShapeDrawable(v0); */ com.google.android.material.shape.MaterialShapeDrawable.<init>(v1, v0);
        return;
    }

    public void MaterialShapeDrawable(com.google.android.material.shape.ShapePathModel p0) {
        v4 = this;
        v5 = p0;
        v4 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v4);
        v0 = new android.graphics.Paint();
        v0 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v0);
        v4.paint = v0; // android.graphics.Paint
        v0 = 4;
        v1 = new android.graphics.Matrix[v0];
        v4.cornerTransforms = v1; // android.graphics.Matrix[]
        v1 = new android.graphics.Matrix[v0];
        v4.edgeTransforms = v1; // android.graphics.Matrix[]
        v1 = new com.google.android.material.shape.ShapePath[v0];
        v4.cornerPaths = v1; // com.google.android.material.shape.ShapePath[]
        v1 = new android.graphics.Matrix();
        v1 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v1);
        v4.matrix = v1; // android.graphics.Matrix
        v1 = new android.graphics.Path();
        v1 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v1);
        v4.path = v1; // android.graphics.Path
        v1 = new android.graphics.PointF();
        v1 = /* new android.graphics.PointF(); */ android.graphics.PointF.<init>(v1);
        v4.pointF = v1; // android.graphics.PointF
        v1 = new com.google.android.material.shape.ShapePath();
        v1 = /* new com.google.android.material.shape.ShapePath(); */ com.google.android.material.shape.ShapePath.<init>(v1);
        v4.shapePath = v1; // com.google.android.material.shape.ShapePath
        v1 = new android.graphics.Region();
        v1 = /* new android.graphics.Region(); */ android.graphics.Region.<init>(v1);
        v4.transparentRegion = v1; // android.graphics.Region
        v1 = new android.graphics.Region();
        v1 = /* new android.graphics.Region(); */ android.graphics.Region.<init>(v1);
        v4.scratchRegion = v1; // android.graphics.Region
        v1 = 2;
        v2 = new float[v1];
        v4.scratch = v2; // float[]
        v1 = new float[v1];
        v4.scratch2 = v1; // float[]
        v1 = 0;
        v4.shapedViewModel = v1; // com.google.android.material.shape.ShapePathModel
        v2 = 0;
        v4.shadowEnabled = v2; // boolean
        v4.useTintColorForShadow = v2; // boolean
        v2 = 1.0f; // 0x3f800000
        v4.interpolation = v2; // float
        v3 = -1.7014118346046923e+38f; // 0xff000000
        v4.shadowColor = v3; // int
        v3 = 5;
        v4.shadowElevation = v3; // int
        v3 = 10;
        v4.shadowRadius = v3; // int
        v3 = 255;
        v4.alpha = v3; // int
        v4.scale = v2; // float
        v2 = 0;
        v4.strokeWidth = v2; // float
        v2 = android.graphics.Paint$Style.FILL_AND_STROKE; // static android.graphics.Paint$Style
        v4.paintStyle = v2; // android.graphics.Paint$Style
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        v4.tintMode = v2; // android.graphics.PorterDuff$Mode
        v4.tintList = v1; // android.content.res.ColorStateList
        v4.shapedViewModel = v5; // com.google.android.material.shape.ShapePathModel
        v1 = 0;
        if (v1 >= v0) goto L_0138;
        v2 = v4.cornerTransforms; // android.graphics.Matrix[]
        v3 = new android.graphics.Matrix();
        v3 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v3);
        v0[v2] = v3;
        v2 = v4.edgeTransforms; // android.graphics.Matrix[]
        v3 = new android.graphics.Matrix();
        v3 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v3);
        v0[v2] = v3;
        v2 = v4.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v3 = new com.google.android.material.shape.ShapePath();
        v3 = /* new com.google.android.material.shape.ShapePath(); */ com.google.android.material.shape.ShapePath.<init>(v3);
        v0[v2] = v3;
        v1 = v1 + 1;
        goto L_00f6;
        return;
    }

    private float angleOfCorner(int p0, int p1, int p2) {
        v18 = this;
        v19 = p0;
        v20 = p1;
        v21 = p2;
        v0 = v18;
        v1 = v19;
        v2 = v20;
        v3 = v21;
        v4 = v1 + -1;
        v4 = v4 + 4;
        v4 = v4 % 4;
        v5 = v0.pointF; // android.graphics.PointF
        com.google.android.material.shape.MaterialShapeDrawable.getCoordinatesOfCorner(v0, v4, v2, v3, v5);
        v4 = v0.pointF; // android.graphics.PointF
        v4 = v4.x; // float
        v5 = v0.pointF; // android.graphics.PointF
        v5 = v5.y; // float
        v6 = v1 + 1;
        v6 = v6 % 4;
        v7 = v0.pointF; // android.graphics.PointF
        com.google.android.material.shape.MaterialShapeDrawable.getCoordinatesOfCorner(v0, v6, v2, v3, v7);
        v6 = v0.pointF; // android.graphics.PointF
        v6 = v6.x; // float
        v7 = v0.pointF; // android.graphics.PointF
        v7 = v7.y; // float
        v8 = v0.pointF; // android.graphics.PointF
        com.google.android.material.shape.MaterialShapeDrawable.getCoordinatesOfCorner(v0, v1, v2, v3, v8);
        v8 = v0.pointF; // android.graphics.PointF
        v8 = v8.x; // float
        v9 = v0.pointF; // android.graphics.PointF
        v9 = v9.y; // float
        v10 = v4 - v8;
        v11 = v5 - v9;
        v12 = v6 - v8;
        v13 = v7 - v9;
        v14 = (double) v11;
        v0 = (double) v10;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v14, v15, v0, v1);
        v0 = result;
        v0 = (float) v0;
        v14 = (double) v13;
        v1 = (double) v12;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v14, v15, v1, v2);
        v1 = result;
        v1 = (float) v1;
        v2 = v0 - v1;
        v14 = 0;
        v14 = cmpg-float(v2, v14);
        if (v14 >= 0) goto L_00ce;
        v14 = (double) v2;
        v16 = 4618760256179416344L;
        v14 = v14 + v16;
        v2 = (float) v14;
        return v2;
    }

    private float angleOfEdge(int p0, int p1, int p2) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = p2;
        v0 = v13;
        v1 = v13 + 1;
        v1 = v1 % 4;
        v2 = v12.pointF; // android.graphics.PointF
        com.google.android.material.shape.MaterialShapeDrawable.getCoordinatesOfCorner(v12, v0, v14, v15, v2);
        v2 = v12.pointF; // android.graphics.PointF
        v2 = v2.x; // float
        v3 = v12.pointF; // android.graphics.PointF
        v3 = v3.y; // float
        v4 = v12.pointF; // android.graphics.PointF
        com.google.android.material.shape.MaterialShapeDrawable.getCoordinatesOfCorner(v12, v1, v14, v15, v4);
        v4 = v12.pointF; // android.graphics.PointF
        v4 = v4.x; // float
        v5 = v12.pointF; // android.graphics.PointF
        v5 = v5.y; // float
        v6 = v4 - v2;
        v7 = v5 - v3;
        v8 = (double) v7;
        v10 = (double) v6;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v8, v9, v10, v11);
        v8 = result;
        v8 = (float) v8;
        return v8;
    }

    private void appendCornerPath(int p0, android.graphics.Path p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.scratch; // float[]
        v1 = v4.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v1 = v0[v1];
        v1 = v1.startX; // float
        v2 = 0;
        v0[v0] = v1;
        v0 = v4.scratch; // float[]
        v1 = v4.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v1 = v0[v1];
        v1 = v1.startY; // float
        v3 = 1;
        v0[v0] = v1;
        v0 = v4.cornerTransforms; // android.graphics.Matrix[]
        v0 = v0[v0];
        v1 = v4.scratch; // float[]
        android.graphics.Matrix.mapPoints(v0, v1);
        if (v5 != null) goto L_0064;
        v0 = v4.scratch; // float[]
        v1 = v0[v0];
        v0 = v0[v0];
        android.graphics.Path.moveTo(v6, v1, v0);
        goto L_0076;
        v0 = v4.scratch; // float[]
        v1 = v0[v0];
        v0 = v0[v0];
        android.graphics.Path.lineTo(v6, v1, v0);
        v0 = v4.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v0 = v0[v0];
        v1 = v4.cornerTransforms; // android.graphics.Matrix[]
        v1 = v0[v1];
        com.google.android.material.shape.ShapePath.applyToPath(v0, v1, v6);
        return;
    }

    private void appendEdgePath(int p0, android.graphics.Path p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = v7 + 1;
        v0 = v0 % 4;
        v1 = v6.scratch; // float[]
        v2 = v6.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v2 = v0[v2];
        v2 = v2.endX; // float
        v3 = 0;
        v0[v1] = v2;
        v1 = v6.scratch; // float[]
        v2 = v6.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v2 = v0[v2];
        v2 = v2.endY; // float
        v4 = 1;
        v0[v1] = v2;
        v1 = v6.cornerTransforms; // android.graphics.Matrix[]
        v1 = v0[v1];
        v2 = v6.scratch; // float[]
        android.graphics.Matrix.mapPoints(v1, v2);
        v1 = v6.scratch2; // float[]
        v2 = v6.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v2 = v0[v2];
        v2 = v2.startX; // float
        v0[v1] = v2;
        v1 = v6.scratch2; // float[]
        v2 = v6.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v2 = v0[v2];
        v2 = v2.startY; // float
        v0[v1] = v2;
        v1 = v6.cornerTransforms; // android.graphics.Matrix[]
        v1 = v0[v1];
        v2 = v6.scratch2; // float[]
        android.graphics.Matrix.mapPoints(v1, v2);
        v1 = v6.scratch; // float[]
        v2 = v0[v1];
        v5 = v6.scratch2; // float[]
        v3 = v0[v5];
        v2 -= v3;
        v2 = (double) v2;
        v1 = v0[v1];
        v4 = v0[v5];
        v1 -= v4;
        v4 = (double) v1;
        // static: java.lang.Math.hypot -> double
        result = java.lang.Math.hypot(v2, v3, v4, v5);
        v1 = result;
        v1 = (float) v1;
        v2 = v6.shapePath; // com.google.android.material.shape.ShapePath
        v3 = 0;
        com.google.android.material.shape.ShapePath.reset(v2, v3, v3);
        // direct: com.google.android.material.shape.MaterialShapeDrawable.getEdgeTreatmentForIndex -> com.google.android.material.shape.EdgeTreatment
        result = com.google.android.material.shape.MaterialShapeDrawable.getEdgeTreatmentForIndex(v6, v7);
        v2 = result;
        v3 = v6.interpolation; // float
        v4 = v6.shapePath; // com.google.android.material.shape.ShapePath
        com.google.android.material.shape.EdgeTreatment.getEdgePath(v2, v1, v3, v4);
        v2 = v6.shapePath; // com.google.android.material.shape.ShapePath
        v3 = v6.edgeTransforms; // android.graphics.Matrix[]
        v3 = v0[v3];
        com.google.android.material.shape.ShapePath.applyToPath(v2, v3, v8);
        return;
    }

    private void getCoordinatesOfCorner(int p0, int p1, int p2, android.graphics.PointF p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = 0;
        switch (v3) { /* packed/sparse-switch */ }
        android.graphics.PointF.set(v6, v0, v0);
        goto L_004a;
        v1 = (float) v5;
        android.graphics.PointF.set(v6, v0, v1);
        goto L_004a;
        v0 = (float) v4;
        v1 = (float) v5;
        android.graphics.PointF.set(v6, v0, v1);
        goto L_004a;
        v1 = (float) v4;
        android.graphics.PointF.set(v6, v1, v0);
        return;
        v1 = v0;
        v0 = 0.0f; // 0x00000000
        return;
        v0 = v0;
    }

    private com.google.android.material.shape.CornerTreatment getCornerTreatmentForIndex(int p0) {
        v1 = this;
        v2 = p0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getTopLeftCorner -> com.google.android.material.shape.CornerTreatment
        result = com.google.android.material.shape.ShapePathModel.getTopLeftCorner(v0);
        v0 = result;
        return v0;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getBottomLeftCorner -> com.google.android.material.shape.CornerTreatment
        result = com.google.android.material.shape.ShapePathModel.getBottomLeftCorner(v0);
        v0 = result;
        return v0;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getBottomRightCorner -> com.google.android.material.shape.CornerTreatment
        result = com.google.android.material.shape.ShapePathModel.getBottomRightCorner(v0);
        v0 = result;
        return v0;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getTopRightCorner -> com.google.android.material.shape.CornerTreatment
        result = com.google.android.material.shape.ShapePathModel.getTopRightCorner(v0);
        v0 = result;
        return v0;
        v1 = v0;
        v0 = 2814749768220672L;
    }

    private com.google.android.material.shape.EdgeTreatment getEdgeTreatmentForIndex(int p0) {
        v1 = this;
        v2 = p0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getTopEdge -> com.google.android.material.shape.EdgeTreatment
        result = com.google.android.material.shape.ShapePathModel.getTopEdge(v0);
        v0 = result;
        return v0;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getLeftEdge -> com.google.android.material.shape.EdgeTreatment
        result = com.google.android.material.shape.ShapePathModel.getLeftEdge(v0);
        v0 = result;
        return v0;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getBottomEdge -> com.google.android.material.shape.EdgeTreatment
        result = com.google.android.material.shape.ShapePathModel.getBottomEdge(v0);
        v0 = result;
        return v0;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        // virtual: com.google.android.material.shape.ShapePathModel.getRightEdge -> com.google.android.material.shape.EdgeTreatment
        result = com.google.android.material.shape.ShapePathModel.getRightEdge(v0);
        v0 = result;
        return v0;
        v1 = v0;
        v0 = 2814749768220672L;
    }

    private void getPath(int p0, int p1, android.graphics.Path p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        com.google.android.material.shape.MaterialShapeDrawable.getPathForSize(v4, v5, v6, v7);
        v0 = v4.scale; // float
        v1 = 1.0f; // 0x3f800000
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_0028;
        return;
        v0 = v4.matrix; // android.graphics.Matrix
        android.graphics.Matrix.reset(v0);
        v0 = v4.matrix; // android.graphics.Matrix
        v1 = v4.scale; // float
        v2 = v5 / 2;
        v2 = (float) v2;
        v3 = v6 / 2;
        v3 = (float) v3;
        android.graphics.Matrix.setScale(v0, v1, v1, v2, v3);
        v0 = v4.matrix; // android.graphics.Matrix
        android.graphics.Path.transform(v7, v0);
        return;
    }

    private static int modulateAlpha(int p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v3 >>> 7;
        v0 += v3;
        v1 = v2 * v0;
        v1 = v1 >>> 8;
        return v1;
    }

    private void setCornerPathAndTransform(int p0, int p1, int p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.pointF; // android.graphics.PointF
        com.google.android.material.shape.MaterialShapeDrawable.getCoordinatesOfCorner(v5, v6, v7, v8, v0);
        // direct: com.google.android.material.shape.MaterialShapeDrawable.angleOfCorner -> float
        result = com.google.android.material.shape.MaterialShapeDrawable.angleOfCorner(v5, v6, v7, v8);
        v0 = result;
        // direct: com.google.android.material.shape.MaterialShapeDrawable.getCornerTreatmentForIndex -> com.google.android.material.shape.CornerTreatment
        result = com.google.android.material.shape.MaterialShapeDrawable.getCornerTreatmentForIndex(v5, v6);
        v1 = result;
        v2 = v5.interpolation; // float
        v3 = v5.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v3 = v0[v3];
        com.google.android.material.shape.CornerTreatment.getCornerPath(v1, v0, v2, v3);
        v1 = v6 + -1;
        v1 = v1 + 4;
        v1 = v1 % 4;
        // direct: com.google.android.material.shape.MaterialShapeDrawable.angleOfEdge -> float
        result = com.google.android.material.shape.MaterialShapeDrawable.angleOfEdge(v5, v1, v7, v8);
        v1 = result;
        v2 = 1070141403;
        v1 += v2;
        v2 = v5.cornerTransforms; // android.graphics.Matrix[]
        v2 = v0[v2];
        android.graphics.Matrix.reset(v2);
        v2 = v5.cornerTransforms; // android.graphics.Matrix[]
        v2 = v0[v2];
        v3 = v5.pointF; // android.graphics.PointF
        v3 = v3.x; // float
        v4 = v5.pointF; // android.graphics.PointF
        v4 = v4.y; // float
        android.graphics.Matrix.setTranslate(v2, v3, v4);
        v2 = v5.cornerTransforms; // android.graphics.Matrix[]
        v2 = v0[v2];
        v3 = (double) v1;
        // static: java.lang.Math.toDegrees -> double
        result = java.lang.Math.toDegrees(v3, v4);
        v3 = result;
        v3 = (float) v3;
        // virtual: android.graphics.Matrix.preRotate -> boolean
        result = android.graphics.Matrix.preRotate(v2, v3);
        return;
    }

    private void setEdgeTransform(int p0, int p1, int p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.scratch; // float[]
        v1 = v5.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v1 = v0[v1];
        v1 = v1.endX; // float
        v2 = 0;
        v0[v0] = v1;
        v0 = v5.scratch; // float[]
        v1 = v5.cornerPaths; // com.google.android.material.shape.ShapePath[]
        v1 = v0[v1];
        v1 = v1.endY; // float
        v3 = 1;
        v0[v0] = v1;
        v0 = v5.cornerTransforms; // android.graphics.Matrix[]
        v0 = v0[v0];
        v1 = v5.scratch; // float[]
        android.graphics.Matrix.mapPoints(v0, v1);
        // direct: com.google.android.material.shape.MaterialShapeDrawable.angleOfEdge -> float
        result = com.google.android.material.shape.MaterialShapeDrawable.angleOfEdge(v5, v6, v7, v8);
        v0 = result;
        v1 = v5.edgeTransforms; // android.graphics.Matrix[]
        v1 = v0[v1];
        android.graphics.Matrix.reset(v1);
        v1 = v5.edgeTransforms; // android.graphics.Matrix[]
        v1 = v0[v1];
        v4 = v5.scratch; // float[]
        v2 = v0[v4];
        v3 = v0[v4];
        android.graphics.Matrix.setTranslate(v1, v2, v3);
        v1 = v5.edgeTransforms; // android.graphics.Matrix[]
        v1 = v0[v1];
        v2 = (double) v0;
        // static: java.lang.Math.toDegrees -> double
        result = java.lang.Math.toDegrees(v2, v3);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.graphics.Matrix.preRotate -> boolean
        result = android.graphics.Matrix.preRotate(v1, v2);
        return;
    }

    private void updateTintFilter() {
        v3 = this;
        v0 = v3.tintList; // android.content.res.ColorStateList
        if (v0 == null) goto L_004a;
        v1 = v3.tintMode; // android.graphics.PorterDuff$Mode
        if (v1 != null) goto L_0018;
        goto L_004a;
        // virtual: com.google.android.material.shape.MaterialShapeDrawable.getState -> int[]
        result = com.google.android.material.shape.MaterialShapeDrawable.getState(v3);
        v1 = result;
        v2 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v1, v2);
        v0 = result;
        v1 = new android.graphics.PorterDuffColorFilter();
        v2 = v3.tintMode; // android.graphics.PorterDuff$Mode
        v1 = /* new android.graphics.PorterDuffColorFilter(v0, v2); */ android.graphics.PorterDuffColorFilter.<init>(v1, v0, v2);
        v3.tintFilter = v1; // android.graphics.PorterDuffColorFilter
        v1 = v3.useTintColorForShadow; // boolean
        if (v1 == null) goto L_0048;
        v3.shadowColor = v0; // int
        return;
        v0 = 0;
        v3.tintFilter = v0; // android.graphics.PorterDuffColorFilter
        return;
    }

    public void method_41661() {
        v9 = this;
        v10 = v15;
        v0 = v9.paint; // android.graphics.Paint
        v1 = v9.tintFilter; // android.graphics.PorterDuffColorFilter
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v1);
        v0 = v9.paint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getAlpha -> int
        result = android.graphics.Paint.getAlpha(v0);
        v0 = result;
        v1 = v9.paint; // android.graphics.Paint
        v2 = v9.alpha; // int
        // static: com.google.android.material.shape.MaterialShapeDrawable.modulateAlpha -> int
        result = com.google.android.material.shape.MaterialShapeDrawable.modulateAlpha(v0, v2);
        v2 = result;
        android.graphics.Paint.setAlpha(v1, v2);
        v1 = v9.paint; // android.graphics.Paint
        v2 = v9.strokeWidth; // float
        android.graphics.Paint.setStrokeWidth(v1, v2);
        v1 = v9.paint; // android.graphics.Paint
        v2 = v9.paintStyle; // android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v1, v2);
        v1 = v9.shadowElevation; // int
        if (v1 <= 0) goto L_007c;
        v2 = v9.shadowEnabled; // boolean
        if (v2 == null) goto L_007c;
        v2 = v9.paint; // android.graphics.Paint
        v3 = v9.shadowRadius; // int
        v3 = (float) v3;
        v4 = 0;
        v1 = (float) v1;
        v5 = v9.shadowColor; // int
        android.graphics.Paint.setShadowLayer(v2, v3, v4, v1, v5);
        v1 = v9.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        if (v1 == null) goto L_00b0;
        // virtual: android.graphics.Canvas.getWidth -> int
        result = android.graphics.Canvas.getWidth(v10);
        v1 = result;
        // virtual: android.graphics.Canvas.getHeight -> int
        result = android.graphics.Canvas.getHeight(v10);
        v2 = result;
        v3 = v9.path; // android.graphics.Path
        com.google.android.material.shape.MaterialShapeDrawable.getPath(v9, v1, v2, v3);
        v1 = v9.path; // android.graphics.Path
        v2 = v9.paint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v10, v1, v2);
        goto L_00d4;
        v4 = 0;
        v5 = 0;
        // virtual: android.graphics.Canvas.getWidth -> int
        result = android.graphics.Canvas.getWidth(v10);
        v1 = result;
        v6 = (float) v1;
        // virtual: android.graphics.Canvas.getHeight -> int
        result = android.graphics.Canvas.getHeight(v10);
        v1 = result;
        v7 = (float) v1;
        v8 = v9.paint; // android.graphics.Paint
        v3 = v10;
        android.graphics.Canvas.drawRect(v3, v4, v5, v6, v7, v8);
        v1 = v9.paint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v1, v0);
        return;
    }

    public void method_41666() {
        v1 = this;
        v0 = v1.interpolation; // float
        return v0;
    }

    public void method_41667() {
        v1 = this;
        v0 = -3;
        return v0;
    }

    public void method_41668() {
        v1 = this;
        v0 = v1.paintStyle; // android.graphics.Paint$Style
        return v0;
    }

    public void method_41670() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        android.graphics.Path.rewind(v5);
        v0 = v2.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        if (v0 != null) goto L_0020;
        return;
        v0 = 0;
        v1 = 4;
        if (v0 >= v1) goto L_003c;
        com.google.android.material.shape.MaterialShapeDrawable.setCornerPathAndTransform(v2, v0, v3, v4);
        com.google.android.material.shape.MaterialShapeDrawable.setEdgeTransform(v2, v0, v3, v4);
        v0 = v0 + 1;
        goto L_0022;
        v0 = 0;
        if (v0 >= v1) goto L_0056;
        com.google.android.material.shape.MaterialShapeDrawable.appendCornerPath(v2, v0, v5);
        com.google.android.material.shape.MaterialShapeDrawable.appendEdgePath(v2, v0, v5);
        v0 = v0 + 1;
        goto L_003e;
        android.graphics.Path.close(v5);
        return;
    }

    public void method_41671() {
        v1 = this;
        v0 = v1.scale; // float
        return v0;
    }

    public void method_41672() {
        v1 = this;
        v0 = v1.shadowElevation; // int
        return v0;
    }

    public void method_41673() {
        v1 = this;
        v0 = v1.shadowRadius; // int
        return v0;
    }

    public void method_41674() {
        v1 = this;
        v0 = v1.shapedViewModel; // com.google.android.material.shape.ShapePathModel
        return v0;
    }

    public void method_41676() {
        v1 = this;
        v0 = v1.strokeWidth; // float
        return v0;
    }

    public void method_41677() {
        v1 = this;
        v0 = v1.tintList; // android.content.res.ColorStateList
        return v0;
    }

    public void method_41678() {
        v4 = this;
        // virtual: com.google.android.material.shape.MaterialShapeDrawable.getBounds -> android.graphics.Rect
        result = com.google.android.material.shape.MaterialShapeDrawable.getBounds(v4);
        v0 = result;
        v1 = v4.transparentRegion; // android.graphics.Region
        // virtual: android.graphics.Region.set -> boolean
        result = android.graphics.Region.set(v1, v0);
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v1 = result;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v0);
        v2 = result;
        v3 = v4.path; // android.graphics.Path
        com.google.android.material.shape.MaterialShapeDrawable.getPath(v4, v1, v2, v3);
        v1 = v4.scratchRegion; // android.graphics.Region
        v2 = v4.path; // android.graphics.Path
        v3 = v4.transparentRegion; // android.graphics.Region
        // virtual: android.graphics.Region.setPath -> boolean
        result = android.graphics.Region.setPath(v1, v2, v3);
        v1 = v4.transparentRegion; // android.graphics.Region
        v2 = v4.scratchRegion; // android.graphics.Region
        v3 = android.graphics.Region$Op.DIFFERENCE; // static android.graphics.Region$Op
        // virtual: android.graphics.Region.op -> boolean
        result = android.graphics.Region.op(v1, v2, v3);
        v1 = v4.transparentRegion; // android.graphics.Region
        return v1;
    }

    public void method_41680() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: com.google.android.material.shape.MaterialShapeDrawable.getTransparentRegion -> android.graphics.Region
        result = com.google.android.material.shape.MaterialShapeDrawable.getTransparentRegion(v1);
        v0 = result;
        // virtual: android.graphics.Region.contains -> boolean
        result = android.graphics.Region.contains(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_41681() {
        v1 = this;
        v0 = v1.shadowEnabled; // boolean
        return v0;
    }

    public void method_41683() {
        v0 = this;
        v1 = v6;
        v0.alpha = v1; // int
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41684() {
        v1 = this;
        v2 = v7;
        v0 = v1.paint; // android.graphics.Paint
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v1);
        return;
    }

    public void method_41687() {
        v0 = this;
        v1 = v6;
        v0.interpolation = v1; // float
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41688() {
        v0 = this;
        v1 = v6;
        v0.paintStyle = v1; // android.graphics.Paint$Style
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41689() {
        v0 = this;
        v1 = v6;
        v0.scale = v1; // float
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41690() {
        v1 = this;
        v2 = v7;
        v1.shadowColor = v2; // int
        v0 = 0;
        v1.useTintColorForShadow = v0; // boolean
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v1);
        return;
    }

    public void method_41691() {
        v0 = this;
        v1 = v6;
        v0.shadowElevation = v1; // int
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41692() {
        v0 = this;
        v1 = v6;
        v0.shadowEnabled = v1; // boolean
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41693() {
        v0 = this;
        v1 = v6;
        v0.shadowRadius = v1; // int
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41694() {
        v0 = this;
        v1 = v6;
        v0.shapedViewModel = v1; // com.google.android.material.shape.ShapePathModel
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41695() {
        v0 = this;
        v1 = v6;
        v0.strokeWidth = v1; // float
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41696() {
        v1 = this;
        v2 = v7;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        com.google.android.material.shape.MaterialShapeDrawable.setTintList(v1, v0);
        return;
    }

    public void method_41697() {
        v0 = this;
        v1 = v6;
        v0.tintList = v1; // android.content.res.ColorStateList
        com.google.android.material.shape.MaterialShapeDrawable.updateTintFilter(v0);
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41698() {
        v0 = this;
        v1 = v6;
        v0.tintMode = v1; // android.graphics.PorterDuff$Mode
        com.google.android.material.shape.MaterialShapeDrawable.updateTintFilter(v0);
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_41699() {
        v0 = this;
        v1 = v6;
        v0.useTintColorForShadow = v1; // boolean
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

}
