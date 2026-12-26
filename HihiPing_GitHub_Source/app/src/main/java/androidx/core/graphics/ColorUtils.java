package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/ColorUtils;
public final class ColorUtils {

    // --- Static Fields ---
    private static final int MIN_ALPHA_SEARCH_MAX_ITERATIONS;
    private static final int MIN_ALPHA_SEARCH_PRECISION;
    private static final java.lang.ThreadLocal TEMP_ARRAY;
    private static final double XYZ_EPSILON;
    private static final double XYZ_KAPPA;
    private static final double XYZ_WHITE_REFERENCE_X;
    private static final double XYZ_WHITE_REFERENCE_Y;
    private static final double XYZ_WHITE_REFERENCE_Z;

    static {
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.core.graphics.ColorUtils.TEMP_ARRAY = v0; // static java.lang.ThreadLocal
        return;
    }

    private void ColorUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int HSLToColor(float[] p0) {
        v13 = p0;
        v0 = 0;
        v1 = v0[v13];
        v2 = 1;
        v2 = v0[v13];
        v3 = 2;
        v3 = v0[v13];
        v4 = 2.0f; // 0x40000000
        v5 = v3 * v4;
        v6 = 1.0f; // 0x3f800000
        v5 -= v6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v5 = v6 - v5;
        v5 = v5 * v2;
        v7 = 0.5f; // 0x3f000000
        v7 = v7 * v5;
        v7 = v3 - v7;
        v8 = 60.0f; // 0x42700000
        v8 = v1 / v8;
        v8 %= v4;
        v8 -= v6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v8);
        v4 = result;
        v6 -= v4;
        v6 = v6 * v5;
        v4 = (int) v1;
        v4 = v4 / 60;
        v8 = 0;
        v9 = 0;
        v10 = 0;
        v11 = 255.0f; // 0x437f0000
        switch (v4) { /* packed/sparse-switch */ }
        goto L_0188;
        v12 = v5 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v8 = result;
        v12 = v7 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v9 = result;
        v12 = v6 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v10 = result;
        goto L_0188;
        v12 = v6 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v8 = result;
        v12 = v7 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v9 = result;
        v12 = v5 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v10 = result;
        goto L_0188;
        v12 = v7 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v8 = result;
        v12 = v6 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v9 = result;
        v12 = v5 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v10 = result;
        goto L_0188;
        v12 = v7 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v8 = result;
        v12 = v5 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v9 = result;
        v12 = v6 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v10 = result;
        goto L_0188;
        v12 = v6 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v8 = result;
        v12 = v5 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v9 = result;
        v11 = v11 * v7;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v11);
        v10 = result;
        goto L_0188;
        v12 = v5 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v8 = result;
        v12 = v6 + v7;
        v12 = v12 * v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v9 = result;
        v11 = v11 * v7;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v11);
        v10 = result;
        v11 = 255;
        // static: androidx.core.graphics.ColorUtils.constrain -> int
        result = androidx.core.graphics.ColorUtils.constrain(v8, v0, v11);
        v8 = result;
        // static: androidx.core.graphics.ColorUtils.constrain -> int
        result = androidx.core.graphics.ColorUtils.constrain(v9, v0, v11);
        v9 = result;
        // static: androidx.core.graphics.ColorUtils.constrain -> int
        result = androidx.core.graphics.ColorUtils.constrain(v10, v0, v11);
        v0 = result;
        // static: android.graphics.Color.rgb -> int
        result = android.graphics.Color.rgb(v8, v9, v0);
        v10 = result;
        return v10;
        v0 = v0;
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent(); // boolean
        v0 = v0[v0];
        if (v0 != v0) goto L_01c4;
        v0 = byte.class;
        v0 = v0;
        v0 = v0;
    }

    public static int LABToColor(double p0, double p1, double p2) {
        v8 = v0;
        v10 = v0;
        v12 = v0;
        // static: androidx.core.graphics.ColorUtils.getTempDouble3Array -> double[]
        result = androidx.core.graphics.ColorUtils.getTempDouble3Array();
        v7 = result;
        v0 = v8;
        v2 = v10;
        v4 = v12;
        v6 = v7;
        androidx.core.graphics.ColorUtils.LABToXYZ(v0, v1, v2, v3, v4, v5, v6);
        v0 = 0;
        v1 = v0[v7];
        v0 = 1;
        v3 = v0[v7];
        v0 = 2;
        v5 = v0[v7];
        result = androidx.core.graphics.ColorUtils.XYZToColor(v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        return v0;
    }

    public static void LABToXYZ(double p0, double p1, double p2, double[] p3) {
        v7 = v1;
        v9 = v1;
        v11 = v1;
        v29 = p3;
        v0 = 4625196817309499392L;
        v2 = v23 + v0;
        v4 = 4637863191261478912L;
        v2 /= v4;
        v6 = 4647503709213818880L;
        v6 = v25 / v6;
        v6 += v2;
        v8 = 4641240890982006784L;
        v8 = v27 / v8;
        v8 = v2 - v8;
        v10 = 4613937818241073152L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v6, v7, v10, v11);
        v12 = result;
        v14 = 4576258758203452558L;
        v16 = 4651156726645941862L;
        v18 = cmpl-double(v12, v14);
        if (v18 <= 0) goto L_0068;
        v2 = v1;
        goto L_0074;
        v18 = v6 * v4;
        v18 = v18 - v0;
        v18 = v18 / v16;
        v20 = 4620692795244483847L;
        v22 = cmpl-double(v23, v20);
        if (v22 <= 0) goto L_0090;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v2, v3, v10, v11);
        v20 = result;
        goto L_0094;
        v20 = v23 / v16;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v8, v9, v10, v11);
        v10 = result;
        v12 = cmpl-double(v10, v14);
        if (v12 <= 0) goto L_00a8;
        v4 = v10;
        goto L_00b2;
        v4 = v4 * v8;
        v4 -= v0;
        v4 = v4 / v16;
        v0 = v4;
        v4 = 0;
        v12 = 4636388754964724318L;
        v12 = v12 * v18;
        v0[v29] = v12;
        v4 = 1;
        v12 = 4636737291354636288L;
        v12 = v12 * v20;
        v0[v29] = v12;
        v4 = 2;
        v12 = 4637362376909166477L;
        v12 = v12 * v0;
        v0[v29] = v12;
        return;
    }

    public static void RGBToHSL(int p0, int p1, int p2, float[] p3) {
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v19 = p3;
        v0 = v16;
        v1 = (float) v0;
        v2 = 255.0f; // 0x437f0000
        v1 /= v2;
        v3 = v17;
        v4 = (float) v3;
        v4 /= v2;
        v5 = v18;
        v6 = (float) v5;
        v6 /= v2;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v4, v6);
        v2 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v1, v2);
        v2 = result;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v4, v6);
        v7 = result;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v1, v7);
        v7 = result;
        v8 = v2 - v7;
        v9 = v2 + v7;
        v10 = 2.0f; // 0x40000000
        v9 /= v10;
        v11 = 1.0f; // 0x3f800000
        v12 = 0;
        v13 = cmpl-float(v2, v7);
        if (v13 != null) goto L_006e;
        v10 = v12;
        v13 = v12;
        goto L_00b8;
        v13 = cmpl-float(v2, v1);
        if (v13 != null) goto L_0084;
        v13 = v4 - v6;
        v13 /= v8;
        v14 = 6.0f; // 0x40c00000
        v13 %= v14;
        goto L_00a2;
        v13 = cmpl-float(v2, v4);
        if (v13 != null) goto L_0096;
        v13 = v6 - v1;
        v13 /= v8;
        v13 += v10;
        goto L_00a2;
        v13 = v1 - v4;
        v13 /= v8;
        v14 = 4.0f; // 0x40800000
        v13 += v14;
        v10 = v10 * v9;
        v10 -= v11;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v10);
        v10 = result;
        v10 = v11 - v10;
        v10 = v8 / v10;
        v14 = 60.0f; // 0x42700000
        v14 = v14 * v13;
        v15 = 360.0f; // 0x43b40000
        v14 %= v15;
        v13 = cmpg-float(v14, v12);
        if (v13 >= 0) goto L_00d0;
        v14 += v15;
        v13 = 0;
        // static: androidx.core.graphics.ColorUtils.constrain -> float
        result = androidx.core.graphics.ColorUtils.constrain(v14, v12, v15);
        v15 = result;
        v0[v19] = v15;
        v13 = 1;
        // static: androidx.core.graphics.ColorUtils.constrain -> float
        result = androidx.core.graphics.ColorUtils.constrain(v10, v12, v11);
        v15 = result;
        v0[v19] = v15;
        v13 = 2;
        // static: androidx.core.graphics.ColorUtils.constrain -> float
        result = androidx.core.graphics.ColorUtils.constrain(v9, v12, v11);
        v11 = result;
        v0[v19] = v11;
        return;
    }

    public static void RGBToLAB(int p0, int p1, int p2, double[] p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        androidx.core.graphics.ColorUtils.RGBToXYZ(v8, v9, v10, v11);
        v0 = 0;
        v1 = v0[v11];
        v0 = 1;
        v3 = v0[v11];
        v0 = 2;
        v5 = v0[v11];
        v7 = v11;
        androidx.core.graphics.ColorUtils.XYZToLAB(v1, v2, v3, v4, v5, v6, v7);
        return;
    }

    public static void RGBToXYZ(int p0, int p1, int p2, double[] p3) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v0 = v25;
        v1 = v0.length;
        v2 = 3;
        if (v1 != v2) goto L_01b8;
        v1 = v22;
        v2 = (double) v1;
        v4 = 4643176031446892544L;
        v2 /= v4;
        v6 = 4623462931452961751L;
        v8 = 4612586738352862003L;
        v10 = 4607430116779522785L;
        v12 = 4588087156379966505L;
        v14 = 4585990280393462802L;
        v16 = cmpg-double(v2, v14);
        if (v16 >= 0) goto L_006e;
        v16 = v2 / v6;
        goto L_007e;
        v16 = v2 + v12;
        v12 = v16 / v10;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v12, v13, v8, v9);
        v16 = result;
        v2 = v0;
        v12 = v23;
        v8 = (double) v12;
        v8 /= v4;
        v13 = cmpg-double(v8, v14);
        if (v13 >= 0) goto L_009c;
        v20 = v8 / v6;
        v6 = v0;
        goto L_00c0;
        v18 = 4588087156379966505L;
        v20 = v8 + v18;
        v6 = v20 / v10;
        v10 = 4612586738352862003L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v6, v7, v10, v11);
        v6 = result;
        v8 = v24;
        v9 = (double) v8;
        v9 /= v4;
        v4 = cmpg-double(v9, v14);
        if (v4 >= 0) goto L_00e0;
        v4 = 4623462931452961751L;
        v4 = v9 / v4;
        goto L_010a;
        v4 = 4588087156379966505L;
        v4 += v9;
        v13 = 4607430116779522785L;
        v4 /= v13;
        v13 = 4612586738352862003L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v4, v5, v13, v14);
        v4 = result;
        v9 = 0;
        v10 = 4601100757863216290L;
        v10 = v10 * v2;
        v13 = 4600113568824896677L;
        v13 = v13 * v6;
        v10 += v13;
        v13 = 4595671218152458420L;
        v13 = v13 * v4;
        v10 += v13;
        v13 = 4636737291354636288L;
        v10 = v10 * v13;
        v0[v0] = v10;
        v9 = 1;
        v10 = 4596827742536767164L;
        v10 = v10 * v2;
        v15 = 4604617168452267173L;
        v15 = v15 * v6;
        v10 += v15;
        v15 = 4589866978952703325L;
        v15 = v15 * v4;
        v10 += v15;
        v10 = v10 * v13;
        v0[v0] = v10;
        v9 = 2;
        v10 = 4581220067668151973L;
        v10 = v10 * v2;
        v15 = 4593253685872485938L;
        v15 = v15 * v6;
        v10 += v15;
        v15 = 4606736562436907729L;
        v15 = v15 * v4;
        v10 += v15;
        v10 = v10 * v13;
        v0[v0] = v10;
        return;
        v1 = v22;
        v12 = v23;
        v8 = v24;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "outXyz must have a length of 3.";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
    }

    public static int XYZToColor(double p0, double p1, double p2) {
        v2 = v1;
        v4 = v1;
        v6 = v1;
        v0 = 4614479601276245823L;
        v0 = v0 * v18;
        v2 = -4613770284334934970L;
        v2 = v2 * v20;
        v0 += v2;
        v2 = -4620718437840042171L;
        v2 = v2 * v22;
        v0 += v2;
        v2 = 4636737291354636288L;
        v0 /= v2;
        v4 = -4616469741951580845L;
        v4 = v4 * v18;
        v6 = 4611126671353668488L;
        v6 = v6 * v20;
        v4 += v6;
        v6 = 4586141601340942451L;
        v6 = v6 * v22;
        v4 += v6;
        v4 /= v2;
        v6 = 4588188037011619604L;
        v6 = v6 * v18;
        v8 = -4626854141972371735L;
        v8 = v8 * v20;
        v6 += v8;
        v8 = 4607439123978777526L;
        v8 = v8 * v22;
        v6 += v8;
        v6 /= v2;
        v2 = 4588087156379966505L;
        v8 = 4601177619296856747L;
        v10 = 4607430116779522785L;
        v12 = 4623462931452961751L;
        v14 = 4569365555819558681L;
        v16 = cmpl-double(v0, v14);
        if (v16 <= 0) goto L_00ec;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v0, v1, v8, v9);
        v16 = result;
        v16 = v16 * v10;
        v16 = v16 - v2;
        goto L_00f0;
        v16 = v0 * v12;
        v0 = v0;
        v16 = cmpl-double(v4, v14);
        if (v16 <= 0) goto L_010e;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v4, v5, v8, v9);
        v16 = result;
        v16 = v16 * v10;
        v16 = v16 - v2;
        goto L_0112;
        v16 = v4 * v12;
        v4 = v0;
        v16 = cmpl-double(v6, v14);
        if (v16 <= 0) goto L_012e;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v6, v7, v8, v9);
        v8 = result;
        v8 = v8 * v10;
        v8 -= v2;
        goto L_0132;
        v8 = v6 * v12;
        v2 = v8;
        v6 = 4643176031446892544L;
        v8 = v0 * v6;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v8, v9);
        v8 = result;
        v9 = (int) v8;
        v8 = 0;
        v10 = 255;
        // static: androidx.core.graphics.ColorUtils.constrain -> int
        result = androidx.core.graphics.ColorUtils.constrain(v9, v8, v10);
        v9 = result;
        v11 = v4 * v6;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v11, v12);
        v11 = result;
        v12 = (int) v11;
        // static: androidx.core.graphics.ColorUtils.constrain -> int
        result = androidx.core.graphics.ColorUtils.constrain(v12, v8, v10);
        v11 = result;
        v6 = v6 * v2;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v6, v7);
        v6 = result;
        v7 = (int) v6;
        // static: androidx.core.graphics.ColorUtils.constrain -> int
        result = androidx.core.graphics.ColorUtils.constrain(v7, v8, v10);
        v6 = result;
        // static: android.graphics.Color.rgb -> int
        result = android.graphics.Color.rgb(v9, v11, v6);
        v6 = result;
        return v6;
    }

    public static void XYZToLAB(double p0, double p1, double p2, double[] p3) {
        v7 = v0;
        v9 = v0;
        v11 = v0;
        v13 = p3;
        v0 = v13.length;
        v1 = 3;
        if (v0 != v1) goto L_00a0;
        v0 = 4636388754964724318L;
        v0 = v7 / v0;
        // static: androidx.core.graphics.ColorUtils.pivotXyzComponent -> double
        result = androidx.core.graphics.ColorUtils.pivotXyzComponent(v0, v1);
        v7 = result;
        v0 = 4636737291354636288L;
        v0 = v9 / v0;
        // static: androidx.core.graphics.ColorUtils.pivotXyzComponent -> double
        result = androidx.core.graphics.ColorUtils.pivotXyzComponent(v0, v1);
        v9 = result;
        v0 = 4637362376909166477L;
        v0 = v11 / v0;
        // static: androidx.core.graphics.ColorUtils.pivotXyzComponent -> double
        result = androidx.core.graphics.ColorUtils.pivotXyzComponent(v0, v1);
        v11 = result;
        v0 = 0;
        v1 = 0L;
        v3 = 4637863191261478912L;
        v3 = v3 * v9;
        v5 = 4625196817309499392L;
        v3 -= v5;
        // static: java.lang.Math.max -> double
        result = java.lang.Math.max(v1, v2, v3, v4);
        v1 = result;
        v0[v13] = v1;
        v0 = 1;
        v1 = 4647503709213818880L;
        v3 = v7 - v9;
        v3 = v3 * v1;
        v0[v13] = v3;
        v0 = 2;
        v1 = 4641240890982006784L;
        v3 = v9 - v11;
        v3 = v3 * v1;
        v0[v13] = v3;
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "outLab must have a length of 3.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static int blendARGB(int p0, int p1, float p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = 1.0f; // 0x3f800000
        v0 -= v11;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v9);
        v1 = result;
        v1 = (float) v1;
        v1 = v1 * v0;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v10);
        v2 = result;
        v2 = (float) v2;
        v2 = v2 * v11;
        v1 += v2;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v9);
        v2 = result;
        v2 = (float) v2;
        v2 = v2 * v0;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v10);
        v3 = result;
        v3 = (float) v3;
        v3 = v3 * v11;
        v2 += v3;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v9);
        v3 = result;
        v3 = (float) v3;
        v3 = v3 * v0;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v10);
        v4 = result;
        v4 = (float) v4;
        v4 = v4 * v11;
        v3 += v4;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v9);
        v4 = result;
        v4 = (float) v4;
        v4 = v4 * v0;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v10);
        v5 = result;
        v5 = (float) v5;
        v5 = v5 * v11;
        v4 += v5;
        v5 = (int) v1;
        v6 = (int) v2;
        v7 = (int) v3;
        v8 = (int) v4;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v5, v6, v7, v8);
        v5 = result;
        return v5;
    }

    public static void blendHSL(float[] p0, float[] p1, float p2, float[] p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = v7.length;
        v1 = 3;
        if (v0 != v1) goto L_0066;
        v0 = 1.0f; // 0x3f800000
        v0 -= v6;
        v1 = 0;
        v2 = v0[v4];
        v3 = v0[v5];
        // static: androidx.core.graphics.ColorUtils.circularInterpolate -> float
        result = androidx.core.graphics.ColorUtils.circularInterpolate(v2, v3, v6);
        v2 = result;
        v0[v7] = v2;
        v1 = 1;
        v2 = v0[v4];
        v2 = v2 * v0;
        v3 = v0[v5];
        v3 = v3 * v6;
        v2 += v3;
        v0[v7] = v2;
        v1 = 2;
        v2 = v0[v4];
        v2 = v2 * v0;
        v3 = v0[v5];
        v3 = v3 * v6;
        v2 += v3;
        v0[v7] = v2;
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "result must have a length of 3.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static void blendLAB(double[] p0, double[] p1, double p2, double[] p3) {
        v7 = p0;
        v8 = p1;
        v9 = v0;
        v11 = p3;
        v0 = v11.length;
        v1 = 3;
        if (v0 != v1) goto L_0068;
        v0 = 4607182418800017408L;
        v0 -= v9;
        v2 = 0;
        v3 = v0[v7];
        v3 = v3 * v0;
        v5 = v0[v8];
        v5 = v5 * v9;
        v3 += v5;
        v0[v11] = v3;
        v2 = 1;
        v3 = v0[v7];
        v3 = v3 * v0;
        v5 = v0[v8];
        v5 = v5 * v9;
        v3 += v5;
        v0[v11] = v3;
        v2 = 2;
        v3 = v0[v7];
        v3 = v3 * v0;
        v5 = v0[v8];
        v5 = v5 * v9;
        v3 += v5;
        v0[v11] = v3;
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "outResult must have a length of 3.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static double calculateContrast(int p0, int p1) {
        v8 = p0;
        v9 = p1;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v9);
        v0 = result;
        v1 = 255;
        if (v0 != v1) goto L_005e;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v8);
        v0 = result;
        if (v0 >= v1) goto L_002c;
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v8, v9);
        v8 = result;
        // static: androidx.core.graphics.ColorUtils.calculateLuminance -> double
        result = androidx.core.graphics.ColorUtils.calculateLuminance(v8);
        v0 = result;
        v2 = 4587366580439587226L;
        v0 += v2;
        // static: androidx.core.graphics.ColorUtils.calculateLuminance -> double
        result = androidx.core.graphics.ColorUtils.calculateLuminance(v9);
        v4 = result;
        v4 += v2;
        // static: java.lang.Math.max -> double
        result = java.lang.Math.max(v0, v1, v4, v5);
        v2 = result;
        // static: java.lang.Math.min -> double
        result = java.lang.Math.min(v0, v1, v4, v5);
        v6 = result;
        v2 /= v6;
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "background can not be translucent: #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v9);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static double calculateLuminance(int p0) {
        v5 = p0;
        // static: androidx.core.graphics.ColorUtils.getTempDouble3Array -> double[]
        result = androidx.core.graphics.ColorUtils.getTempDouble3Array();
        v0 = result;
        androidx.core.graphics.ColorUtils.colorToXYZ(v5, v0);
        v1 = 1;
        v1 = v0[v0];
        v3 = 4636737291354636288L;
        v1 /= v3;
        return v1;
    }

    public static int calculateMinimumAlpha(int p0, int p1, float p2) {
        v10 = p0;
        v11 = p1;
        v12 = p2;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v11);
        v0 = result;
        v1 = 255;
        if (v0 != v1) goto L_0086;
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v10, v1);
        v0 = result;
        // static: androidx.core.graphics.ColorUtils.calculateContrast -> double
        result = androidx.core.graphics.ColorUtils.calculateContrast(v0, v11);
        v1 = result;
        v3 = (double) v12;
        v5 = cmpg-double(v1, v3);
        if (v5 >= 0) goto L_003a;
        v3 = -1;
        return v3;
        v3 = 0;
        v4 = 0;
        v5 = 255;
        v6 = 10;
        if (v3 > v6) goto L_0084;
        v6 = v5 - v4;
        v7 = 1;
        if (v6 <= v7) goto L_0084;
        v6 = v4 + v5;
        v6 = v6 / 2;
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v10, v6);
        v0 = result;
        // static: androidx.core.graphics.ColorUtils.calculateContrast -> double
        result = androidx.core.graphics.ColorUtils.calculateContrast(v0, v11);
        v1 = result;
        v7 = (double) v12;
        v9 = cmpg-double(v1, v7);
        if (v9 >= 0) goto L_007a;
        v4 = v6;
        goto L_007c;
        v5 = v6;
        v3 = v3 + 1;
        goto L_0042;
        return v5;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "background can not be translucent: #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v11);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    static float circularInterpolate(float p0, float p1, float p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = v4 - v3;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v0);
        v0 = result;
        v1 = 360.0f; // 0x43b40000
        v2 = 180.0f; // 0x43340000
        v0 = cmpl-float(v0, v2);
        if (v0 <= 0) goto L_0036;
        v0 = cmpl-float(v4, v3);
        if (v0 <= 0) goto L_0034;
        v3 += v1;
        goto L_0036;
        v4 += v1;
        v0 = v4 - v3;
        v0 = v0 * v5;
        v0 += v3;
        v0 %= v1;
        return v0;
    }

    public static void colorToHSL(int p0, float[] p1) {
        v3 = p0;
        v4 = p1;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v3);
        v0 = result;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v3);
        v1 = result;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v3);
        v2 = result;
        androidx.core.graphics.ColorUtils.RGBToHSL(v0, v1, v2, v4);
        return;
    }

    public static void colorToLAB(int p0, double[] p1) {
        v3 = p0;
        v4 = p1;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v3);
        v0 = result;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v3);
        v1 = result;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v3);
        v2 = result;
        androidx.core.graphics.ColorUtils.RGBToLAB(v0, v1, v2, v4);
        return;
    }

    public static void colorToXYZ(int p0, double[] p1) {
        v3 = p0;
        v4 = p1;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v3);
        v0 = result;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v3);
        v1 = result;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v3);
        v2 = result;
        androidx.core.graphics.ColorUtils.RGBToXYZ(v0, v1, v2, v4);
        return;
    }

    private static int compositeAlpha(int p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v3 - 255;
        v1 = v2 - 255;
        v0 = v0 * v1;
        v0 = v0 / 255;
        v0 = v0 - 255;
        return v0;
    }

    public static int compositeColors(int p0, int p1) {
        v7 = p0;
        v8 = p1;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v8);
        v0 = result;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v7);
        v1 = result;
        // static: androidx.core.graphics.ColorUtils.compositeAlpha -> int
        result = androidx.core.graphics.ColorUtils.compositeAlpha(v1, v0);
        v2 = result;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v7);
        v3 = result;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v8);
        v4 = result;
        // static: androidx.core.graphics.ColorUtils.compositeComponent -> int
        result = androidx.core.graphics.ColorUtils.compositeComponent(v3, v1, v4, v0, v2);
        v3 = result;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v7);
        v4 = result;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v8);
        v5 = result;
        // static: androidx.core.graphics.ColorUtils.compositeComponent -> int
        result = androidx.core.graphics.ColorUtils.compositeComponent(v4, v1, v5, v0, v2);
        v4 = result;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v7);
        v5 = result;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v8);
        v6 = result;
        // static: androidx.core.graphics.ColorUtils.compositeComponent -> int
        result = androidx.core.graphics.ColorUtils.compositeComponent(v5, v1, v6, v0, v2);
        v5 = result;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v2, v3, v4, v5);
        v6 = result;
        return v6;
    }

    public static android.graphics.Color compositeColors(android.graphics.Color p0, android.graphics.Color p1) {
        v9 = p0;
        v10 = p1;
        // virtual: android.graphics.Color.getModel -> android.graphics.ColorSpace$Model
        result = android.graphics.Color.getModel(v9);
        v0 = result;
        // virtual: android.graphics.Color.getModel -> android.graphics.ColorSpace$Model
        result = android.graphics.Color.getModel(v10);
        v1 = result;
        // static: java.util.Objects.equals -> boolean
        result = java.util.Objects.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_00e2;
        // virtual: android.graphics.Color.getColorSpace -> android.graphics.ColorSpace
        result = android.graphics.Color.getColorSpace(v10);
        v0 = result;
        // virtual: android.graphics.Color.getColorSpace -> android.graphics.ColorSpace
        result = android.graphics.Color.getColorSpace(v9);
        v1 = result;
        // static: java.util.Objects.equals -> boolean
        result = java.util.Objects.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v9;
        goto L_0054;
        // virtual: android.graphics.Color.getColorSpace -> android.graphics.ColorSpace
        result = android.graphics.Color.getColorSpace(v10);
        v0 = result;
        // virtual: android.graphics.Color.convert -> android.graphics.Color
        result = android.graphics.Color.convert(v9, v0);
        v0 = result;
        // virtual: android.graphics.Color.getComponents -> float[]
        result = android.graphics.Color.getComponents(v0);
        v1 = result;
        // virtual: android.graphics.Color.getComponents -> float[]
        result = android.graphics.Color.getComponents(v10);
        v2 = result;
        // virtual: android.graphics.Color.alpha -> float
        result = android.graphics.Color.alpha(v0);
        v3 = result;
        // virtual: android.graphics.Color.alpha -> float
        result = android.graphics.Color.alpha(v10);
        v4 = result;
        v5 = 1.0f; // 0x3f800000
        v5 -= v3;
        v4 = v4 * v5;
        // virtual: android.graphics.Color.getComponentCount -> int
        result = android.graphics.Color.getComponentCount(v10);
        v5 = result;
        v5 = v5 + -1;
        v6 = v3 + v4;
        v0[v2] = v6;
        v6 = v0[v2];
        v7 = 0;
        v6 = cmpl-float(v6, v7);
        if (v6 <= 0) goto L_00ae;
        v6 = v0[v2];
        v3 /= v6;
        v6 = v0[v2];
        v4 /= v6;
        v6 = 0;
        if (v6 >= v5) goto L_00d0;
        v7 = v0[v1];
        v7 = v7 * v3;
        v8 = v0[v2];
        v8 = v8 * v4;
        v7 += v8;
        v0[v2] = v7;
        v6 = v6 + 1;
        goto L_00b0;
        // virtual: android.graphics.Color.getColorSpace -> android.graphics.ColorSpace
        result = android.graphics.Color.getColorSpace(v10);
        v6 = result;
        // static: android.graphics.Color.valueOf -> android.graphics.Color
        result = android.graphics.Color.valueOf(v2, v6);
        v6 = result;
        return v6;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Color models must match (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: android.graphics.Color.getModel -> android.graphics.ColorSpace$Model
        result = android.graphics.Color.getModel(v9);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " vs. ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: android.graphics.Color.getModel -> android.graphics.ColorSpace$Model
        result = android.graphics.Color.getModel(v10);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private static int compositeComponent(int p0, int p1, int p2, int p3, int p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        if (v7 != null) goto L_001c;
        v0 = 0;
        return v0;
        v0 = v3 * 255;
        v0 = v0 * v4;
        v1 = v5 * v6;
        v2 = v4 - 255;
        v1 = v1 * v2;
        v0 += v1;
        v1 = v7 * 255;
        v0 /= v1;
        return v0;
    }

    private static float constrain(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = cmpg-float(v1, v2);
        if (v0 >= 0) goto L_0018;
        v0 = v2;
        goto L_0026;
        v0 = cmpl-float(v1, v3);
        if (v0 <= 0) goto L_0024;
        v0 = v3;
        goto L_0026;
        v0 = v1;
        return v0;
    }

    private static int constrain(int p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v1 >= v2) goto L_0014;
        v0 = v2;
        goto L_001e;
        if (v1 <= v3) goto L_001c;
        v0 = v3;
        goto L_001e;
        v0 = v1;
        return v0;
    }

    public static double distanceEuclidean(double[] p0, double[] p1) {
        v9 = p0;
        v10 = p1;
        v0 = 0;
        v1 = v0[v9];
        v3 = v0[v10];
        v1 -= v3;
        v3 = 4611686018427387904L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v1, v2, v3, v4);
        v0 = result;
        v2 = 1;
        v5 = v0[v9];
        v7 = v0[v10];
        v5 -= v7;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v5, v6, v3, v4);
        v5 = result;
        v0 += v5;
        v2 = 2;
        v5 = v0[v9];
        v7 = v0[v10];
        v5 -= v7;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v5, v6, v3, v4);
        v2 = result;
        v0 += v2;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v0, v1);
        v0 = result;
        return v0;
    }

    private static double[] getTempDouble3Array() {
        v0 = androidx.core.graphics.ColorUtils.TEMP_ARRAY; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v1 = result;
        v1 = (double[]) v0;
        if (v1 != null) goto L_0020;
        v2 = 3;
        v1 = new double[v2];
        java.lang.ThreadLocal.set(v0, v1);
        return v1;
    }

    private static double pivotXyzComponent(double p0) {
        v4 = v0;
        v0 = 4576258758203452558L;
        v2 = cmpl-double(v4, v0);
        if (v2 <= 0) goto L_002a;
        v0 = 4599676419421066581L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v4, v5, v0, v1);
        v0 = result;
        goto L_0044;
        v0 = 4651156726645941862L;
        v0 = v0 * v4;
        v2 = 4625196817309499392L;
        v0 += v2;
        v2 = 4637863191261478912L;
        v0 /= v2;
        return v0;
    }

    public static int setAlphaComponent(int p0, int p1) {
        v2 = p0;
        v3 = p1;
        if (v3 < 0) goto L_0024;
        v0 = 255;
        if (v3 > v0) goto L_0024;
        v0 = 16777215;
        v0 &= v2;
        v1 = v3 << 24;
        v0 |= v1;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "alpha must be between 0 and 255.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}
