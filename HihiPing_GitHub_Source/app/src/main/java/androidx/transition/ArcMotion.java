package androidx.transition;

// Decompiled from: Landroidx/transition/ArcMotion;
public class ArcMotion extends androidx.transition.PathMotion {

    // --- Static Fields ---
    private static final float DEFAULT_MAX_ANGLE_DEGREES;
    private static final float DEFAULT_MAX_TANGENT;
    private static final float DEFAULT_MIN_ANGLE_DEGREES;

    // --- Instance Fields ---
    private float mMaximumAngle;
    private float mMaximumTangent;
    private float mMinimumHorizontalAngle;
    private float mMinimumHorizontalTangent;
    private float mMinimumVerticalAngle;
    private float mMinimumVerticalTangent;

    static {
        v0 = 4630122629401935872L;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v0, v1);
        v0 = result;
        // static: java.lang.Math.tan -> double
        result = java.lang.Math.tan(v0, v1);
        v0 = result;
        v0 = (float) v0;
        androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT = v0; // static float
        return;
    }

    public void ArcMotion() {
        v2 = this;
        v2 = /* new androidx.transition.PathMotion(); */ androidx.transition.PathMotion.<init>(v2);
        v0 = 0;
        v2.mMinimumHorizontalAngle = v0; // float
        v2.mMinimumVerticalAngle = v0; // float
        v1 = 70.0f; // 0x428c0000
        v2.mMaximumAngle = v1; // float
        v2.mMinimumHorizontalTangent = v0; // float
        v2.mMinimumVerticalTangent = v0; // float
        v0 = androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT; // static float
        v2.mMaximumTangent = v0; // float
        return;
    }

    public void ArcMotion(android.content.Context p0, android.util.AttributeSet p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v7 = /* new androidx.transition.PathMotion(v8, v9); */ androidx.transition.PathMotion.<init>(v7, v8, v9);
        v0 = 0;
        v7.mMinimumHorizontalAngle = v0; // float
        v7.mMinimumVerticalAngle = v0; // float
        v1 = 70.0f; // 0x428c0000
        v7.mMaximumAngle = v1; // float
        v7.mMinimumHorizontalTangent = v0; // float
        v7.mMinimumVerticalTangent = v0; // float
        v2 = androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT; // static float
        v7.mMaximumTangent = v2; // float
        v2 = androidx.transition.Styleable.ARC_MOTION; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v8, v9, v2);
        v2 = result;
        v3 = v9;
        v3 = (org.xmlpull.v1.XmlPullParser) v0;
        v4 = "minimumVerticalAngle";
        v5 = 1;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v3, v4, v5, v0);
        v4 = result;
        androidx.transition.ArcMotion.setMinimumVerticalAngle(v7, v4);
        v5 = "minimumHorizontalAngle";
        v6 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v3, v5, v6, v0);
        v0 = result;
        androidx.transition.ArcMotion.setMinimumHorizontalAngle(v7, v0);
        v5 = "maximumAngle";
        v6 = 2;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v3, v5, v6, v1);
        v1 = result;
        androidx.transition.ArcMotion.setMaximumAngle(v7, v1);
        android.content.res.TypedArray.recycle(v2);
        return;
    }

    private static float toTangent(float p0) {
        v2 = p0;
        v0 = 0;
        v0 = cmpg-float(v2, v0);
        if (v0 < 0) goto L_0038;
        v0 = 90.0f; // 0x42b40000
        v0 = cmpl-float(v2, v0);
        if (v0 > 0) goto L_0038;
        v0 = 2.0f; // 0x40000000
        v0 = v2 / v0;
        v0 = (double) v0;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v0, v1);
        v0 = result;
        // static: java.lang.Math.tan -> double
        result = java.lang.Math.tan(v0, v1);
        v0 = result;
        v0 = (float) v0;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Arc must be between 0 and 90 degrees";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_33589() {
        v1 = this;
        v0 = v1.mMaximumAngle; // float
        return v0;
    }

    public void method_33590() {
        v1 = this;
        v0 = v1.mMinimumHorizontalAngle; // float
        return v0;
    }

    public void method_33591() {
        v1 = this;
        v0 = v1.mMinimumVerticalAngle; // float
        return v0;
    }

    public void method_33592() {
        v31 = this;
        v32 = v40;
        v33 = v41;
        v34 = v42;
        v35 = v43;
        v0 = v31;
        v1 = v32;
        v2 = v33;
        v3 = new android.graphics.Path();
        v3 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v3);
        v10 = v3;
        android.graphics.Path.moveTo(v10, v1, v2);
        v11 = v34 - v1;
        v12 = v35 - v2;
        v3 = v11 * v11;
        v4 = v12 * v12;
        v13 = v3 + v4;
        v3 = v1 + v34;
        v4 = 2.0f; // 0x40000000
        v14 = v3 / v4;
        v3 = v2 + v35;
        v15 = v3 / v4;
        v3 = 0.25f; // 0x3e800000
        v16 = v13 * v3;
        v3 = cmpl-float(v2, v35);
        if (v3 <= 0) goto L_006e;
        v3 = 1;
        goto L_0070;
        v3 = 0;
        v17 = v3;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v11);
        v3 = result;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v12);
        v5 = result;
        v3 = cmpg-float(v3, v5);
        if (v3 >= 0) goto L_00c4;
        v3 = v12 * v4;
        v3 = v13 / v3;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v3);
        v3 = result;
        if (v17 == null) goto L_00aa;
        v5 = v35 + v3;
        v6 = v34;
        goto L_00b2;
        v5 = v2 + v3;
        v6 = v32;
        v7 = v0.mMinimumVerticalTangent; // float
        v8 = v16 * v7;
        v8 = v8 * v7;
        v18 = v8;
        goto L_0106;
        v3 = v11 * v4;
        v3 = v13 / v3;
        if (v17 == null) goto L_00e4;
        v5 = v1 + v3;
        v6 = v33;
        v30 = v6;
        v6 = v5;
        v5 = v30;
        goto L_00f6;
        v5 = v34 - v3;
        v6 = v35;
        v30 = v6;
        v6 = v5;
        v5 = v30;
        v7 = v0.mMinimumHorizontalTangent; // float
        v8 = v16 * v7;
        v8 = v8 * v7;
        v18 = v8;
        v19 = v14 - v6;
        v20 = v15 - v5;
        v3 = v19 * v19;
        v7 = v20 * v20;
        v21 = v3 + v7;
        v3 = v0.mMaximumTangent; // float
        v7 = v16 * v3;
        v22 = v7 * v3;
        v3 = 0;
        v7 = cmpg-float(v21, v18);
        if (v7 >= 0) goto L_013a;
        v3 = v18;
        v23 = v3;
        goto L_0150;
        v7 = cmpl-float(v21, v22);
        if (v7 <= 0) goto L_014c;
        v3 = v22;
        v23 = v3;
        goto L_0150;
        v23 = v3;
        v3 = 0;
        v3 = cmpl-float(v23, v3);
        if (v3 == null) goto L_018c;
        v3 = v23 / v21;
        v7 = (double) v3;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v7, v8);
        v7 = result;
        v7 = (float) v7;
        v8 = v6 - v14;
        v8 = v8 * v7;
        v6 = v14 + v8;
        v8 = v5 - v15;
        v8 = v8 * v7;
        v5 = v15 + v8;
        v24 = v5;
        v25 = v6;
        goto L_0194;
        v24 = v5;
        v25 = v6;
        v3 = v1 + v25;
        v26 = v3 / v4;
        v3 = v2 + v24;
        v27 = v3 / v4;
        v3 = v25 + v34;
        v28 = v3 / v4;
        v3 = v24 + v35;
        v29 = v3 / v4;
        v3 = v10;
        v4 = v26;
        v5 = v27;
        v6 = v28;
        v7 = v29;
        v8 = v34;
        v9 = v35;
        android.graphics.Path.cubicTo(v3, v4, v5, v6, v7, v8, v9);
        return v10;
    }

    public void method_33593() {
        v1 = this;
        v2 = v7;
        v1.mMaximumAngle = v2; // float
        // static: androidx.transition.ArcMotion.toTangent -> float
        result = androidx.transition.ArcMotion.toTangent(v2);
        v0 = result;
        v1.mMaximumTangent = v0; // float
        return;
    }

    public void method_33594() {
        v1 = this;
        v2 = v7;
        v1.mMinimumHorizontalAngle = v2; // float
        // static: androidx.transition.ArcMotion.toTangent -> float
        result = androidx.transition.ArcMotion.toTangent(v2);
        v0 = result;
        v1.mMinimumHorizontalTangent = v0; // float
        return;
    }

    public void method_33595() {
        v1 = this;
        v2 = v7;
        v1.mMinimumVerticalAngle = v2; // float
        // static: androidx.transition.ArcMotion.toTangent -> float
        result = androidx.transition.ArcMotion.toTangent(v2);
        v0 = result;
        v1.mMinimumVerticalTangent = v0; // float
        return;
    }

}
