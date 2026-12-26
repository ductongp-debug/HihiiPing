package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/PathInterpolatorCompat;
public class PathInterpolatorCompat implements android.view.animation.Interpolator {

    // --- Static Fields ---
    public static final double EPSILON;
    public static final int MAX_NUM_POINTS;
    private static final float PRECISION;

    // --- Instance Fields ---
    private float[] mX;
    private float[] mY;

    public void PathInterpolatorCompat(android.content.Context p0, android.util.AttributeSet p1, org.xmlpull.v1.XmlPullParser p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v0 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v3);
        v1 = result;
        v2 = /* new androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat(v0, v1, v4, v5); */ androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.<init>(v2, v0, v1, v4, v5);
        return;
    }

    public void PathInterpolatorCompat(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, org.xmlpull.v1.XmlPullParser p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PATH_INTERPOLATOR; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v2, v3, v4, v0);
        v0 = result;
        androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.parseInterpolatorFromTypeArray(v1, v0, v5);
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    private void initCubic(float p0, float p1, float p2, float p3) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v1 = 0;
        android.graphics.Path.moveTo(v0, v1, v1);
        v6 = 1.0f; // 0x3f800000
        v7 = 1.0f; // 0x3f800000
        v1 = v0;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        android.graphics.Path.cubicTo(v1, v2, v3, v4, v5, v6, v7);
        androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initPath(v8, v0);
        return;
    }

    private void initPath(android.graphics.Path p0) {
        v12 = this;
        v13 = p0;
        v0 = new android.graphics.PathMeasure();
        v1 = 0;
        v0 = /* new android.graphics.PathMeasure(v13, v1); */ android.graphics.PathMeasure.<init>(v0, v13, v1);
        // virtual: android.graphics.PathMeasure.getLength -> float
        result = android.graphics.PathMeasure.getLength(v0);
        v2 = result;
        v3 = 990057071;
        v3 = v2 / v3;
        v3 = (int) v3;
        v4 = 1;
        v3 += v4;
        v5 = 3000;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v3);
        v3 = result;
        if (v3 <= 0) goto L_0212;
        v5 = new float[v3];
        v12.mX = v5; // float[]
        v5 = new float[v3];
        v12.mY = v5; // float[]
        v5 = 2;
        v5 = new float[v5];
        v6 = 0;
        if (v6 >= v3) goto L_008c;
        v7 = (float) v6;
        v7 = v7 * v2;
        v8 = v3 + -1;
        v8 = (float) v8;
        v7 /= v8;
        v8 = 0;
        // virtual: android.graphics.PathMeasure.getPosTan -> boolean
        result = android.graphics.PathMeasure.getPosTan(v0, v7, v5, v8);
        v8 = v12.mX; // float[]
        v9 = v0[v5];
        v0[v8] = v9;
        v8 = v12.mY; // float[]
        v9 = v0[v5];
        v0[v8] = v9;
        v6 = v6 + 1;
        goto L_0054;
        v4 = v12.mX; // float[]
        v4 = v0[v4];
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v4 = result;
        v6 = (double) v4;
        v8 = 4532020583610935537L;
        v4 = cmpl-double(v6, v8);
        if (v4 > 0) goto L_018a;
        v4 = v12.mY; // float[]
        v4 = v0[v4];
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v4 = result;
        v6 = (double) v4;
        v4 = cmpl-double(v6, v8);
        if (v4 > 0) goto L_018a;
        v4 = v12.mX; // float[]
        v6 = v3 + -1;
        v4 = v0[v4];
        v6 = 1.0f; // 0x3f800000
        v4 -= v6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v4 = result;
        v10 = (double) v4;
        v4 = cmpl-double(v10, v8);
        if (v4 > 0) goto L_018a;
        v4 = v12.mY; // float[]
        v7 = v3 + -1;
        v4 = v0[v4];
        v4 -= v6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v4 = result;
        v6 = (double) v4;
        v4 = cmpl-double(v6, v8);
        if (v4 > 0) goto L_018a;
        v1 = 0;
        v4 = 0;
        v6 = 0;
        if (v6 >= v3) goto L_016a;
        v7 = v12.mX; // float[]
        v8 = v4 + 1;
        v4 = v0[v7];
        v9 = cmpg-float(v4, v1);
        if (v9 < 0) goto L_013a;
        v0[v7] = v4;
        v1 = v4;
        v6 = v6 + 1;
        v4 = v8;
        goto L_0114;
        v7 = new java.lang.IllegalArgumentException();
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        v10 = "The Path cannot loop back on itself, x :";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v7 = /* new java.lang.IllegalArgumentException(v9); */ java.lang.IllegalArgumentException.<init>(v7, v9);
        throw v7;
        // virtual: android.graphics.PathMeasure.nextContour -> boolean
        result = android.graphics.PathMeasure.nextContour(v0);
        v6 = result;
        if (v6 != null) goto L_0178;
        return;
        v6 = new java.lang.IllegalArgumentException();
        v7 = "The Path should be continuous, can't have 2+ contours";
        v6 = /* new java.lang.IllegalArgumentException(v7); */ java.lang.IllegalArgumentException.<init>(v6, v7);
        throw v6;
        v4 = new java.lang.IllegalArgumentException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "The Path must start at (0,0) and end at (1,1) start: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = v12.mX; // float[]
        v7 = v0[v7];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = ",";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v8 = v12.mY; // float[]
        v1 = v0[v8];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v1);
        v1 = " end:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v1);
        v1 = v12.mX; // float[]
        v8 = v3 + -1;
        v1 = v0[v1];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v1 = v12.mY; // float[]
        v7 = v3 + -1;
        v1 = v0[v1];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v1 = result;
        v4 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v4, v1);
        throw v4;
        v1 = new java.lang.IllegalArgumentException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "The Path has a invalid length ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v1 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v1, v4);
        throw v1;
    }

    private void initQuad(float p0, float p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v1 = 0;
        android.graphics.Path.moveTo(v0, v1, v1);
        v1 = 1.0f; // 0x3f800000
        android.graphics.Path.quadTo(v0, v3, v4, v1, v1);
        androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initPath(v2, v0);
        return;
    }

    private void parseInterpolatorFromTypeArray(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = "pathData";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v10, v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        v1 = 4;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v9, v10, v0, v1);
        v0 = result;
        // static: androidx.core.graphics.PathParser.createPathFromPathData -> android.graphics.Path
        result = androidx.core.graphics.PathParser.createPathFromPathData(v0);
        v1 = result;
        if (v1 == null) goto L_003e;
        androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initPath(v8, v1);
        goto L_00ee;
        v2 = new android.view.InflateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "The path is null, which is created from ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new android.view.InflateException(v3); */ android.view.InflateException.<init>(v2, v3);
        throw v2;
        v0 = "controlX1";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v10, v0);
        v1 = result;
        if (v1 == null) goto L_0114;
        v1 = "controlY1";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v10, v1);
        v2 = result;
        if (v2 == null) goto L_0102;
        v2 = 0;
        v3 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v9, v10, v0, v2, v3);
        v0 = result;
        v2 = 1;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v9, v10, v1, v2, v3);
        v1 = result;
        v2 = "controlX2";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v10, v2);
        v4 = result;
        v5 = "controlY2";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v10, v5);
        v6 = result;
        if (v4 != v6) goto L_00f0;
        if (v4 != null) goto L_00d4;
        androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initQuad(v8, v0, v1);
        goto L_00ee;
        v7 = 2;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v9, v10, v2, v7, v3);
        v2 = result;
        v7 = 3;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v9, v10, v5, v7, v3);
        v3 = result;
        androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.initCubic(v8, v0, v1, v2, v3);
        return;
        v2 = new android.view.InflateException();
        v3 = "pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.";
        v2 = /* new android.view.InflateException(v3); */ android.view.InflateException.<init>(v2, v3);
        throw v2;
        v0 = new android.view.InflateException();
        v1 = "pathInterpolator requires the controlY1 attribute";
        v0 = /* new android.view.InflateException(v1); */ android.view.InflateException.<init>(v0, v1);
        throw v0;
        v0 = new android.view.InflateException();
        v1 = "pathInterpolator requires the controlX1 attribute";
        v0 = /* new android.view.InflateException(v1); */ android.view.InflateException.<init>(v0, v1);
        throw v0;
    }

    public void method_35478() {
        v8 = this;
        v9 = v14;
        v0 = 0;
        v1 = cmpg-float(v9, v0);
        if (v1 > 0) goto L_0014;
        return v0;
        v1 = 1.0f; // 0x3f800000
        v2 = cmpl-float(v9, v1);
        if (v2 < 0) goto L_0022;
        return v1;
        v1 = 0;
        v2 = v8.mX; // float[]
        v2 = v2.length;
        v3 = 1;
        v2 -= v3;
        v4 = v2 - v1;
        if (v4 <= v3) goto L_0056;
        v4 = v1 + v2;
        v4 = v4 / 2;
        v5 = v8.mX; // float[]
        v5 = v0[v5];
        v5 = cmpg-float(v9, v5);
        if (v5 >= 0) goto L_0052;
        v2 = v4;
        goto L_0054;
        v1 = v4;
        goto L_002e;
        v3 = v8.mX; // float[]
        v4 = v0[v3];
        v5 = v0[v3];
        v4 -= v5;
        v0 = cmpl-float(v4, v0);
        if (v0 != null) goto L_0076;
        v0 = v8.mY; // float[]
        v0 = v0[v0];
        return v0;
        v0 = v0[v3];
        v0 = v9 - v0;
        v3 = v0 / v4;
        v5 = v8.mY; // float[]
        v6 = v0[v5];
        v5 = v0[v5];
        v7 = v5 - v6;
        v7 = v7 * v3;
        v7 += v6;
        return v7;
    }

}
