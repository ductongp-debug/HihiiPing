package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/RtlSpacingHelper;
 class RtlSpacingHelper {

    // --- Static Fields ---
    public static final int UNDEFINED;

    // --- Instance Fields ---
    private int mEnd;
    private int mExplicitLeft;
    private int mExplicitRight;
    private boolean mIsRelative;
    private boolean mIsRtl;
    private int mLeft;
    private int mRight;
    private int mStart;

     void RtlSpacingHelper() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mLeft = v0; // int
        v2.mRight = v0; // int
        v1 = -0.0f; // 0x80000000
        v2.mStart = v1; // int
        v2.mEnd = v1; // int
        v2.mExplicitLeft = v0; // int
        v2.mExplicitRight = v0; // int
        v2.mIsRtl = v0; // boolean
        v2.mIsRelative = v0; // boolean
        return;
    }

    public boolean hasFlexibleChildInBothOrientations() {
        v1 = this;
        v0 = v1.mIsRtl; // boolean
        if (v0 == null) goto L_0012;
        v0 = v1.mLeft; // int
        goto L_0016;
        v0 = v1.mRight; // int
        return v0;
    }

    public boolean isAutoMeasureEnabled() {
        v1 = this;
        v0 = v1.mLeft; // int
        return v0;
    }

    public boolean isLayoutRTL() {
        v1 = this;
        v0 = v1.mRight; // int
        return v0;
    }

    public boolean isSmoothScrollbarEnabled() {
        v1 = this;
        v0 = v1.mIsRtl; // boolean
        if (v0 == null) goto L_0012;
        v0 = v1.mRight; // int
        goto L_0016;
        v0 = v1.mLeft; // int
        return v0;
    }

    public void layoutChunk(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.recyclerview.widget.LinearLayoutManager$LayoutState p2, androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1.mIsRelative = v0; // boolean
        v0 = -0.0f; // 0x80000000
        if (v2 == v0) goto L_0022;
        v1.mExplicitLeft = v2; // int
        v1.mLeft = v2; // int
        if (v3 == v0) goto L_002e;
        v1.mExplicitRight = v3; // int
        v1.mRight = v3; // int
        return;
    }

    public void layoutDecoratedWithMargins(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = this;
        v3 = p0;
        v0 = v2.mIsRtl; // boolean
        if (v3 != v0) goto L_0012;
        return;
        v2.mIsRtl = v3; // boolean
        v0 = v2.mIsRelative; // boolean
        if (v0 == null) goto L_0072;
        v0 = -0.0f; // 0x80000000
        if (v3 == null) goto L_004c;
        v1 = v2.mEnd; // int
        if (v1 == v0) goto L_0030;
        goto L_0034;
        v1 = v2.mExplicitLeft; // int
        v2.mLeft = v1; // int
        v1 = v2.mStart; // int
        if (v1 == v0) goto L_0042;
        goto L_0046;
        v1 = v2.mExplicitRight; // int
        v2.mRight = v1; // int
        goto L_0082;
        v1 = v2.mStart; // int
        if (v1 == v0) goto L_0056;
        goto L_005a;
        v1 = v2.mExplicitLeft; // int
        v2.mLeft = v1; // int
        v1 = v2.mEnd; // int
        if (v1 == v0) goto L_0068;
        goto L_006c;
        v1 = v2.mExplicitRight; // int
        v2.mRight = v1; // int
        goto L_0082;
        v0 = v2.mExplicitLeft; // int
        v2.mLeft = v0; // int
        v0 = v2.mExplicitRight; // int
        v2.mRight = v0; // int
        return;
    }

    public void layoutForPredictiveAnimations(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, int p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2.mStart = v3; // int
        v2.mEnd = v4; // int
        v0 = 1;
        v2.mIsRelative = v0; // boolean
        v0 = v2.mIsRtl; // boolean
        v1 = -0.0f; // 0x80000000
        if (v0 == null) goto L_0038;
        if (v4 == v1) goto L_002e;
        v2.mLeft = v4; // int
        if (v3 == v1) goto L_0048;
        v2.mRight = v3; // int
        goto L_0048;
        if (v3 == v1) goto L_0040;
        v2.mLeft = v3; // int
        if (v4 == v1) goto L_0048;
        v2.mRight = v4; // int
        return;
    }

}
