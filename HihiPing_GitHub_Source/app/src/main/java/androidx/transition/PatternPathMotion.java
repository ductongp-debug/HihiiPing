package androidx.transition;

// Decompiled from: Landroidx/transition/PatternPathMotion;
public class PatternPathMotion extends androidx.transition.PathMotion {


    // --- Instance Fields ---
    private android.graphics.Path mOriginalPatternPath;
    private final android.graphics.Path mPatternPath;
    private final android.graphics.Matrix mTempMatrix;

    public void PatternPathMotion() {
        v3 = this;
        v3 = /* new androidx.transition.PathMotion(); */ androidx.transition.PathMotion.<init>(v3);
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v3.mPatternPath = v0; // android.graphics.Path
        v1 = new android.graphics.Matrix();
        v1 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v1);
        v3.mTempMatrix = v1; // android.graphics.Matrix
        v1 = 1.0f; // 0x3f800000
        v2 = 0;
        android.graphics.Path.lineTo(v0, v1, v2);
        v3.mOriginalPatternPath = v0; // android.graphics.Path
        return;
    }

    public void PatternPathMotion(android.content.Context p0, android.util.AttributeSet p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v4 = /* new androidx.transition.PathMotion(); */ androidx.transition.PathMotion.<init>(v4);
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v4.mPatternPath = v0; // android.graphics.Path
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v4.mTempMatrix = v0; // android.graphics.Matrix
        v0 = androidx.transition.Styleable.PATTERN_PATH_MOTION; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v0);
        v0 = result;
        v1 = v6;
        v1 = (org.xmlpull.v1.XmlPullParser) v0;
        v2 = "patternPathData";
        v3 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v0, v1, v2, v3);
        v1 = result;
        if (v1 == null) goto L_006c;
        // static: androidx.core.graphics.PathParser.createPathFromPathData -> android.graphics.Path
        result = androidx.core.graphics.PathParser.createPathFromPathData(v1);
        v2 = result;
        androidx.transition.PatternPathMotion.setPatternPath(v4, v2);
        android.content.res.TypedArray.recycle(v0);
        return;
        v2 = new java.lang.RuntimeException();
        v3 = "pathData must be supplied for patternPathMotion";
        v2 = /* new java.lang.RuntimeException(v3); */ java.lang.RuntimeException.<init>(v2, v3);
        throw v2;
        v1 = exception;
        android.content.res.TypedArray.recycle(v0);
        throw v1;
    }

    public void PatternPathMotion(android.graphics.Path p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.transition.PathMotion(); */ androidx.transition.PathMotion.<init>(v1);
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v1.mPatternPath = v0; // android.graphics.Path
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v1.mTempMatrix = v0; // android.graphics.Matrix
        androidx.transition.PatternPathMotion.setPatternPath(v1, v2);
        return;
    }

    private static float distance(float p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = v2 * v2;
        v1 = v3 * v3;
        v0 += v1;
        v0 = (double) v0;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v0, v1);
        v0 = result;
        v0 = (float) v0;
        return v0;
    }

    public void method_34233() {
        v8 = this;
        v9 = v17;
        v10 = v18;
        v11 = v19;
        v12 = v20;
        v0 = v11 - v9;
        v1 = v12 - v10;
        // static: androidx.transition.PatternPathMotion.distance -> float
        result = androidx.transition.PatternPathMotion.distance(v0, v1);
        v2 = result;
        v3 = (double) v1;
        v5 = (double) v0;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v3, v4, v5, v6);
        v3 = result;
        v5 = v8.mTempMatrix; // android.graphics.Matrix
        android.graphics.Matrix.setScale(v5, v2, v2);
        v5 = v8.mTempMatrix; // android.graphics.Matrix
        // static: java.lang.Math.toDegrees -> double
        result = java.lang.Math.toDegrees(v3, v4);
        v6 = result;
        v6 = (float) v6;
        // virtual: android.graphics.Matrix.postRotate -> boolean
        result = android.graphics.Matrix.postRotate(v5, v6);
        v5 = v8.mTempMatrix; // android.graphics.Matrix
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v5, v9, v10);
        v5 = new android.graphics.Path();
        v5 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v5);
        v6 = v8.mPatternPath; // android.graphics.Path
        v7 = v8.mTempMatrix; // android.graphics.Matrix
        android.graphics.Path.transform(v6, v7, v5);
        return v5;
    }

    public void method_34234() {
        v1 = this;
        v0 = v1.mOriginalPatternPath; // android.graphics.Path
        return v0;
    }

    public void method_34235() {
        v18 = this;
        v19 = v24;
        v0 = v18;
        v1 = v19;
        v2 = new android.graphics.PathMeasure();
        v3 = 0;
        v2 = /* new android.graphics.PathMeasure(v1, v3); */ android.graphics.PathMeasure.<init>(v2, v1, v3);
        // virtual: android.graphics.PathMeasure.getLength -> float
        result = android.graphics.PathMeasure.getLength(v2);
        v4 = result;
        v5 = 2;
        v5 = new float[v5];
        v6 = 0;
        // virtual: android.graphics.PathMeasure.getPosTan -> boolean
        result = android.graphics.PathMeasure.getPosTan(v2, v4, v5, v6);
        v7 = v0[v5];
        v8 = 1;
        v9 = v0[v5];
        v10 = 0;
        // virtual: android.graphics.PathMeasure.getPosTan -> boolean
        result = android.graphics.PathMeasure.getPosTan(v2, v10, v5, v6);
        v3 = v0[v5];
        v6 = v0[v5];
        v8 = cmpl-float(v3, v7);
        if (v8 != null) goto L_0070;
        v8 = cmpl-float(v6, v9);
        if (v8 == null) goto L_005e;
        goto L_0070;
        v8 = new java.lang.IllegalArgumentException();
        v10 = "pattern must not end at the starting point";
        v8 = /* new java.lang.IllegalArgumentException(v10); */ java.lang.IllegalArgumentException.<init>(v8, v10);
        throw v8;
        v8 = v0.mTempMatrix; // android.graphics.Matrix
        v10 = -v3;
        v11 = -v6;
        android.graphics.Matrix.setTranslate(v8, v10, v11);
        v8 = v7 - v3;
        v10 = v9 - v6;
        // static: androidx.transition.PatternPathMotion.distance -> float
        result = androidx.transition.PatternPathMotion.distance(v8, v10);
        v11 = result;
        v12 = 1.0f; // 0x3f800000
        v12 /= v11;
        v13 = v0.mTempMatrix; // android.graphics.Matrix
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v13, v12, v12);
        v13 = (double) v10;
        v15 = v2;
        v16 = v3;
        v2 = (double) v8;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v13, v14, v2, v3);
        v2 = result;
        v13 = v0.mTempMatrix; // android.graphics.Matrix
        v14 = v4;
        v17 = v5;
        v4 = -v2;
        // static: java.lang.Math.toDegrees -> double
        result = java.lang.Math.toDegrees(v4, v5);
        v4 = result;
        v4 = (float) v4;
        // virtual: android.graphics.Matrix.postRotate -> boolean
        result = android.graphics.Matrix.postRotate(v13, v4);
        v4 = v0.mTempMatrix; // android.graphics.Matrix
        v5 = v0.mPatternPath; // android.graphics.Path
        android.graphics.Path.transform(v1, v4, v5);
        v0.mOriginalPatternPath = v1; // android.graphics.Path
        return;
    }

}
