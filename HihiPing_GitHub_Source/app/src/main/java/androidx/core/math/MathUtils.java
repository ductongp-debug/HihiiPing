package androidx.core.math;

// Decompiled from: Landroidx/core/math/MathUtils;
public class MathUtils {


    private void MathUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static double clamp(double p0, double p1, double p2) {
        v1 = v0;
        v3 = v0;
        v5 = v0;
        v0 = cmpg-double(v1, v3);
        if (v0 >= 0) goto L_0016;
        return v3;
        v0 = cmpl-double(v1, v5);
        if (v0 <= 0) goto L_0020;
        return v5;
        return v1;
    }

    public static float clamp(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = cmpg-float(v1, v2);
        if (v0 >= 0) goto L_0016;
        return v2;
        v0 = cmpl-float(v1, v3);
        if (v0 <= 0) goto L_0020;
        return v3;
        return v1;
    }

    public static int clamp(int p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        if (v0 >= v1) goto L_0012;
        return v1;
        if (v0 <= v2) goto L_0018;
        return v2;
        return v0;
    }

}
