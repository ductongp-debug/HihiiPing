package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/TwilightCalculator;
 class TwilightCalculator {

    // --- Static Fields ---
    private static final float ALTIDUTE_CORRECTION_CIVIL_TWILIGHT;
    private static final float C1;
    private static final float C2;
    private static final float C3;
    public static final int DAY;
    private static final float DEGREES_TO_RADIANS;
    private static final float J0;
    public static final int NIGHT;
    private static final float OBLIQUITY;
    private static final long UTC_2000;
    private static androidx.appcompat.app.TwilightCalculator sInstance;

    // --- Instance Fields ---
    public int state;
    public long sunrise;
    public long sunset;

     void TwilightCalculator() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static androidx.appcompat.app.TwilightCalculator getInstance() {
        v0 = androidx.appcompat.app.TwilightCalculator.sInstance; // static androidx.appcompat.app.TwilightCalculator
        if (v0 != null) goto L_0016;
        v0 = new androidx.appcompat.app.TwilightCalculator();
        v0 = /* new androidx.appcompat.app.TwilightCalculator(); */ androidx.appcompat.app.TwilightCalculator.<init>(v0);
        androidx.appcompat.app.TwilightCalculator.sInstance = v0; // static androidx.appcompat.app.TwilightCalculator
        v0 = androidx.appcompat.app.TwilightCalculator.sInstance; // static androidx.appcompat.app.TwilightCalculator
        return v0;
    }

    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout p0, android.view.View p1, android.view.View p2) {
        v29 = this;
        v14 = v1;
        v0 = v2;
        v2 = v2;
        v0 = v29;
        v1 = 946728000000L;
        v3 = v30 - v1;
        v3 = (float) v3;
        v4 = 1285868416;
        v3 /= v4;
        v4 = 1015868197;
        v4 = v4 * v3;
        v5 = 1086828178;
        v4 += v5;
        v5 = (double) v4;
        v7 = (double) v4;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v7, v8);
        v7 = result;
        v9 = 4584977093208571904L;
        v7 = v7 * v9;
        v5 += v7;
        v7 = 2.0f; // 0x40000000
        v7 = v7 * v4;
        v7 = (double) v7;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v7, v8);
        v7 = result;
        v9 = 4555074754578481152L;
        v7 = v7 * v9;
        v5 += v7;
        v7 = 3.0f; // 0x40400000
        v7 = v7 * v4;
        v7 = (double) v7;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v7, v8);
        v7 = result;
        v9 = 4527795603731644416L;
        v7 = v7 * v9;
        v5 += v7;
        v7 = 4610769955021710130L;
        v7 += v5;
        v9 = 4614256656552045848L;
        v7 += v9;
        v9 = v0;
        v11 = -v9;
        v13 = 4645040803167600640L;
        v11 /= v13;
        v13 = 980151802;
        v14 = v3 - v13;
        v14 = (double) v14;
        v14 -= v11;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v14, v15);
        v14 = result;
        v14 = (float) v14;
        v13 += v14;
        v1 = (double) v13;
        v1 += v11;
        v1 = v1;
        v5 = (double) v4;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v5, v6);
        v5 = result;
        v19 = 4572760506128099233L;
        v5 = v5 * v19;
        v1 += v5;
        v5 = 4611686018427387904L;
        v5 = v5 * v7;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v5, v6);
        v5 = result;
        v19 = -4648766856319305620L;
        v5 = v5 * v19;
        v1 += v5;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v7, v8);
        v5 = result;
        v19 = 4601044547609296896L;
        result = java.lang.Math.sin(v19, v20); // double
        v19 = result;
        v5 = v5 * v19;
        // static: java.lang.Math.asin -> double
        result = java.lang.Math.asin(v5, v6);
        v5 = result;
        v19 = 4580687790437564416L;
        v19 = v19 * v32;
        v21 = -4631161762379464704L;
        result = java.lang.Math.sin(v21, v22); // double
        v21 = result;
        result = java.lang.Math.sin(v19, v20); // double
        v23 = result;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v5, v6);
        v25 = result;
        v23 = v23 * v25;
        v21 = v21 - v23;
        result = java.lang.Math.cos(v19, v20); // double
        v23 = result;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v5, v6);
        v25 = result;
        v23 = v23 * v25;
        v21 = v21 / v23;
        v23 = v14;
        v13 = -1L;
        v25 = 4607182418800017408L;
        v27 = cmpl-double(v21, v25);
        if (v27 < 0) goto L_01be;
        v15 = 1;
        v0.state = v15; // int
        v0.sunset = v13; // long
        v0.sunrise = v13; // long
        return;
        v25 = 13830554455654793216L;
        v15 = 0;
        v16 = cmpg-double(v21, v25);
        if (v16 > 0) goto L_01da;
        v0.state = v15; // int
        v0.sunset = v13; // long
        v0.sunrise = v13; // long
        return;
        result = java.lang.Math.acos(v21, v22); // double
        v13 = result;
        v25 = 4618760256179416344L;
        v13 = v13 / v25;
        v13 = (float) v13;
        v14 = v3;
        v16 = v4;
        v3 = (double) v13;
        v3 += v1;
        v25 = 4725570615333879808L;
        v3 = v3 * v25;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v3, v4);
        v3 = result;
        v27 = 946728000000L;
        v3 = v3 + v27;
        v0.sunset = v3; // long
        v3 = (double) v13;
        v3 = v1 - v3;
        v3 = v3 * v25;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v3, v4);
        v3 = result;
        v3 = v3 + v27;
        v0.sunrise = v3; // long
        v25 = cmp-long(v3, v30);
        if (v25 >= 0) goto L_0258;
        v3 = v0.sunset; // long
        v25 = cmp-long(v3, v30);
        if (v25 <= 0) goto L_0258;
        v0.state = v15; // int
        goto L_025e;
        v3 = 1;
        v0.state = v3; // int
        return;
    }

}
