package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/PathSegment;
public final class PathSegment {


    // --- Instance Fields ---
    private final android.graphics.PointF mEnd;
    private final float mEndFraction;
    private final android.graphics.PointF mStart;
    private final float mStartFraction;

    public void PathSegment(android.graphics.PointF p0, float p1, android.graphics.PointF p2, float p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = "start == null";
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v2, v0);
        v0 = result;
        v0 = (android.graphics.PointF) v0;
        v1.mStart = v0; // android.graphics.PointF
        v1.mStartFraction = v3; // float
        v0 = "end == null";
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v4, v0);
        v0 = result;
        v0 = (android.graphics.PointF) v0;
        v1.mEnd = v0; // android.graphics.PointF
        v1.mEndFraction = v5; // float
        return;
    }

    public void onDrawableStateChanged(int[] p0) {
        v5 = this;
        v6 = p0;
        v0 = 1;
        if (v5 != v6) goto L_0010;
        return v0;
        v1 = (v6 instanceof androidx.core.graphics.PathSegment) ? 1 : 0;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        v1 = v6;
        v1 = (androidx.core.graphics.PathSegment) v0;
        v3 = v5.mStartFraction; // float
        v4 = v1.mStartFraction; // float
        // static: java.lang.Float.compare -> int
        result = java.lang.Float.compare(v3, v4);
        v3 = result;
        if (v3 != null) goto L_0074;
        v3 = v5.mEndFraction; // float
        v4 = v1.mEndFraction; // float
        // static: java.lang.Float.compare -> int
        result = java.lang.Float.compare(v3, v4);
        v3 = result;
        if (v3 != null) goto L_0074;
        v3 = v5.mStart; // android.graphics.PointF
        v4 = v1.mStart; // android.graphics.PointF
        // virtual: android.graphics.PointF.equals -> boolean
        result = android.graphics.PointF.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_0074;
        v3 = v5.mEnd; // android.graphics.PointF
        v4 = v1.mEnd; // android.graphics.PointF
        // virtual: android.graphics.PointF.equals -> boolean
        result = android.graphics.PointF.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_0074;
        goto L_0076;
        v0 = 0;
        return v0;
    }

    public void onElevationsChanged(float p0, float p1, float p2) {
        v1 = this;
        v0 = v1.mEnd; // android.graphics.PointF
        return v0;
    }

    public void onPaddingUpdated(android.graphics.Rect p0) {
        v1 = this;
        v0 = v1.mEndFraction; // float
        return v0;
    }

    public boolean requirePreDrawListener() {
        v1 = this;
        v0 = v1.mStart; // android.graphics.PointF
        return v0;
    }

    public void setBackgroundDrawable(android.content.res.ColorStateList p0, android.graphics.PorterDuff$Mode p1, android.content.res.ColorStateList p2, int p3) {
        v1 = this;
        v0 = v1.mStartFraction; // float
        return v0;
    }

    public void setRippleColor(android.content.res.ColorStateList p0) {
        v6 = this;
        v0 = v6.mStart; // android.graphics.PointF
        // virtual: android.graphics.PointF.hashCode -> int
        result = android.graphics.PointF.hashCode(v0);
        v0 = result;
        v1 = v0 * 31;
        v2 = v6.mStartFraction; // float
        v3 = 0;
        v4 = 0;
        v5 = cmpl-float(v2, v4);
        if (v5 == null) goto L_002e;
        // static: java.lang.Float.floatToIntBits -> int
        result = java.lang.Float.floatToIntBits(v2);
        v2 = result;
        goto L_0030;
        v2 = 0;
        v1 += v2;
        v0 = v1 * 31;
        v2 = v6.mEnd; // android.graphics.PointF
        // virtual: android.graphics.PointF.hashCode -> int
        result = android.graphics.PointF.hashCode(v2);
        v2 = result;
        v0 += v2;
        v1 = v0 * 31;
        v2 = v6.mEndFraction; // float
        v4 = cmpl-float(v2, v4);
        if (v4 == null) goto L_005c;
        // static: java.lang.Float.floatToIntBits -> int
        result = java.lang.Float.floatToIntBits(v2);
        v3 = result;
        v1 += v3;
        return v1;
    }

    public void updatePadding() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "PathSegment{start=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mStart; // android.graphics.PointF
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", startFraction=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mStartFraction; // float
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", end=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mEnd; // android.graphics.PointF
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", endFraction=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mEndFraction; // float
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 125;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}
