package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/LinearLayoutCompat;
public class LinearLayoutCompat extends android.view.ViewGroup {

    // --- Static Fields ---
    public static final int HORIZONTAL;
    private static final int INDEX_BOTTOM;
    private static final int INDEX_CENTER_VERTICAL;
    private static final int INDEX_FILL;
    private static final int INDEX_TOP;
    public static final int SHOW_DIVIDER_BEGINNING;
    public static final int SHOW_DIVIDER_END;
    public static final int SHOW_DIVIDER_MIDDLE;
    public static final int SHOW_DIVIDER_NONE;
    public static final int VERTICAL;
    private static final int VERTICAL_GRAVITY_COUNT;

    // --- Instance Fields ---
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private android.graphics.drawable.Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    public void LinearLayoutCompat(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.LinearLayoutCompat(v2, v0); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v1, v2, v0);
        return;
    }

    public void LinearLayoutCompat(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.LinearLayoutCompat(v2, v3, v0); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v1, v2, v3, v0);
        return;
    }

    public void LinearLayoutCompat(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v7 = /* new android.view.ViewGroup(v8, v9, v10); */ android.view.ViewGroup.<init>(v7, v8, v9, v10);
        v0 = 1;
        v7.mBaselineAligned = v0; // boolean
        v1 = -1;
        v7.mBaselineAlignedChildIndex = v1; // int
        v2 = 0;
        v7.mBaselineChildTop = v2; // int
        v3 = 8388659;
        v7.mGravity = v3; // int
        v3 = androidx.appcompat.R$styleable.LinearLayoutCompat; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v8, v9, v3, v10, v2);
        v3 = result;
        v4 = androidx.appcompat.R$styleable.LinearLayoutCompat_android_orientation; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v3, v4, v1);
        v4 = result;
        if (v4 < 0) goto L_0054;
        androidx.appcompat.widget.LinearLayoutCompat.setOrientation(v7, v4);
        v5 = androidx.appcompat.R$styleable.LinearLayoutCompat_android_gravity; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v3, v5, v1);
        v4 = result;
        if (v4 < 0) goto L_006a;
        androidx.appcompat.widget.LinearLayoutCompat.setGravity(v7, v4);
        v5 = androidx.appcompat.R$styleable.LinearLayoutCompat_android_baselineAligned; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v3, v5, v0);
        v0 = result;
        if (v0 != null) goto L_0080;
        androidx.appcompat.widget.LinearLayoutCompat.setBaselineAligned(v7, v0);
        v5 = androidx.appcompat.R$styleable.LinearLayoutCompat_android_weightSum; // static int
        v6 = -1.0f; // 0xbf800000
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v3, v5, v6);
        v5 = result;
        v7.mWeightSum = v5; // float
        v5 = androidx.appcompat.R$styleable.LinearLayoutCompat_android_baselineAlignedChildIndex; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v3, v5, v1);
        v1 = result;
        v7.mBaselineAlignedChildIndex = v1; // int
        v1 = androidx.appcompat.R$styleable.LinearLayoutCompat_measureWithLargestChild; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v3, v1, v2);
        v1 = result;
        v7.mUseLargestChild = v1; // boolean
        v1 = androidx.appcompat.R$styleable.LinearLayoutCompat_divider; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v3, v1);
        v1 = result;
        androidx.appcompat.widget.LinearLayoutCompat.setDividerDrawable(v7, v1);
        v1 = androidx.appcompat.R$styleable.LinearLayoutCompat_showDividers; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v3, v1, v2);
        v1 = result;
        v7.mShowDividers = v1; // int
        v1 = androidx.appcompat.R$styleable.LinearLayoutCompat_dividerPadding; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v3, v1, v2);
        v1 = result;
        v7.mDividerPadding = v1; // int
        androidx.appcompat.widget.TintTypedArray.recycle(v3);
        return;
    }

    private void forceUniformHeight(int p0, int p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getMeasuredHeight -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getMeasuredHeight(v11);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v1);
        v0 = result;
        v1 = 0;
        if (v1 >= v12) goto L_0082;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v11, v1);
        v8 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v2 = result;
        v3 = 8;
        if (v2 == v3) goto L_007c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v2 = result;
        v9 = v2;
        v9 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v2 = v9.height; // int
        v3 = -1;
        if (v2 != v3) goto L_007c;
        v10 = v9.width; // int
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v8);
        v2 = result;
        v9.width = v2; // int
        v5 = 0;
        v7 = 0;
        v2 = v11;
        v3 = v8;
        v4 = v13;
        v6 = v0;
        androidx.appcompat.widget.LinearLayoutCompat.measureChildWithMargins(v2, v3, v4, v5, v6, v7);
        v9.width = v10; // int
        v1 = v1 + 1;
        goto L_0022;
        return;
    }

    private void forceUniformWidth(int p0, int p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getMeasuredWidth -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getMeasuredWidth(v11);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v1);
        v0 = result;
        v1 = 0;
        if (v1 >= v12) goto L_0082;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v11, v1);
        v8 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v2 = result;
        v3 = 8;
        if (v2 == v3) goto L_007c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v2 = result;
        v9 = v2;
        v9 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v2 = v9.width; // int
        v3 = -1;
        if (v2 != v3) goto L_007c;
        v10 = v9.height; // int
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v8);
        v2 = result;
        v9.height = v2; // int
        v5 = 0;
        v7 = 0;
        v2 = v11;
        v3 = v8;
        v4 = v0;
        v6 = v13;
        androidx.appcompat.widget.LinearLayoutCompat.measureChildWithMargins(v2, v3, v4, v5, v6, v7);
        v9.height = v10; // int
        v1 = v1 + 1;
        goto L_0022;
        return;
    }

    private void setChildFrame(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = v4 + v6;
        v1 = v5 + v7;
        android.view.View.layout(v3, v4, v5, v0, v1);
        return;
    }

    protected void removeAllViews() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) ? 1 : 0;
        return v0;
    }

     void LinearLayoutCompat(androidx.recyclerview.widget.ChildHelper$Callback p0) {
        v7 = this;
        v8 = p0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount(v7);
        v0 = result;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v7);
        v1 = result;
        v2 = 0;
        if (v2 >= v0) goto L_0086;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v2);
        v3 = result;
        if (v3 == null) goto L_0080;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v3);
        v4 = result;
        v5 = 8;
        if (v4 == v5) goto L_0080;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v7, v2);
        v4 = result;
        if (v4 == null) goto L_0080;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        if (v1 == null) goto L_0066;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v3);
        v5 = result;
        v6 = v4.rightMargin; // int
        v5 += v6;
        goto L_007a;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v3);
        v5 = result;
        v6 = v4.leftMargin; // int
        v5 -= v6;
        v6 = v7.mDividerWidth; // int
        v5 -= v6;
        androidx.appcompat.widget.LinearLayoutCompat.drawVerticalDivider(v7, v8, v5);
        v2 = v2 + 1;
        goto L_001a;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v7, v0);
        v2 = result;
        if (v2 == null) goto L_0108;
        v2 = v0 + -1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v2);
        v2 = result;
        if (v2 != null) goto L_00ca;
        if (v1 == null) goto L_00b0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v7);
        v3 = result;
        goto L_0102;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getWidth -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getWidth(v7);
        v3 = result;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v7);
        v4 = result;
        v3 -= v4;
        v4 = v7.mDividerWidth; // int
        v3 -= v4;
        goto L_0102;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        if (v1 == null) goto L_00f2;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v4 = result;
        v5 = v3.leftMargin; // int
        v4 -= v5;
        v5 = v7.mDividerWidth; // int
        v4 -= v5;
        v3 = v4;
        goto L_0102;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v2);
        v4 = result;
        v5 = v3.rightMargin; // int
        v4 += v5;
        v3 = v4;
        androidx.appcompat.widget.LinearLayoutCompat.drawVerticalDivider(v7, v8, v3);
        return;
    }

     void addView(android.view.View p0, int p1, boolean p2) {
        v6 = this;
        v7 = p0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_006a;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v6, v1);
        v2 = result;
        if (v2 == null) goto L_0064;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v3 = result;
        v4 = 8;
        if (v3 == v4) goto L_0064;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v6, v1);
        v3 = result;
        if (v3 == null) goto L_0064;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v4 = result;
        v5 = v3.topMargin; // int
        v4 -= v5;
        v5 = v6.mDividerHeight; // int
        v4 -= v5;
        androidx.appcompat.widget.LinearLayoutCompat.drawHorizontalDivider(v6, v7, v4);
        v1 = v1 + 1;
        goto L_0012;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v6, v0);
        v1 = result;
        if (v1 == null) goto L_00c6;
        v1 = v0 + -1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v6, v1);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_00a2;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getHeight -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getHeight(v6);
        v3 = result;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v6);
        v4 = result;
        v3 -= v4;
        v4 = v6.mDividerHeight; // int
        v3 -= v4;
        goto L_00c0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v3 = result;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v1);
        v4 = result;
        v5 = v3.bottomMargin; // int
        v2 = v4 + v5;
        v3 = v2;
        androidx.appcompat.widget.LinearLayoutCompat.drawHorizontalDivider(v6, v7, v3);
        return;
    }

     void addView(android.view.View p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mDivider; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v4);
        v1 = result;
        v2 = v4.mDividerPadding; // int
        v1 += v2;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getWidth -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getWidth(v4);
        v2 = result;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v4);
        v3 = result;
        v2 -= v3;
        v3 = v4.mDividerPadding; // int
        v2 -= v3;
        v3 = v4.mDividerHeight; // int
        v3 += v6;
        android.graphics.drawable.Drawable.setBounds(v0, v1, v6, v2, v3);
        v0 = v4.mDivider; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v5);
        return;
    }

     void attachViewToParent(android.view.View p0, int p1, android.view.ViewGroup$LayoutParams p2, boolean p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mDivider; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v5);
        v1 = result;
        v2 = v5.mDividerPadding; // int
        v1 += v2;
        v2 = v5.mDividerWidth; // int
        v2 += v7;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getHeight -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getHeight(v5);
        v3 = result;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v5);
        v4 = result;
        v3 -= v4;
        v4 = v5.mDividerPadding; // int
        v3 -= v4;
        android.graphics.drawable.Drawable.setBounds(v0, v7, v1, v2, v3);
        v0 = v5.mDivider; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v6);
        return;
    }

    protected int getOffset(int p0) {
        v1 = this;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.generateDefaultLayoutParams -> androidx.appcompat.widget.LinearLayoutCompat$LayoutParams
        result = androidx.appcompat.widget.LinearLayoutCompat.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected android.view.View getUnfilteredChildAt(int p0) {
        v3 = this;
        v0 = v3.mOrientation; // int
        v1 = -2;
        if (v0 != null) goto L_001a;
        v0 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v1, v1); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v0, v1, v1);
        return v0;
        v2 = 1;
        if (v0 != v2) goto L_002e;
        v0 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v2 = -1;
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v2, v1); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v0, v2, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public int getUnfilteredChildCount() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.generateLayoutParams -> androidx.appcompat.widget.LinearLayoutCompat$LayoutParams
        result = androidx.appcompat.widget.LinearLayoutCompat.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected void hide(android.view.View p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.generateLayoutParams -> androidx.appcompat.widget.LinearLayoutCompat$LayoutParams
        result = androidx.appcompat.widget.LinearLayoutCompat.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public void hideViewInternal(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getContext -> android.content.Context
        result = androidx.appcompat.widget.LinearLayoutCompat.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v1, v3); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected int indexOfChild(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v2); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v0, v2);
        return v0;
    }

    public boolean isHidden(android.view.View p0) {
        v6 = this;
        v0 = v6.mBaselineAlignedChildIndex; // int
        if (v0 >= 0) goto L_0016;
        // super: android.view.ViewGroup.getBaseline -> int
        result = android.view.ViewGroup.getBaseline(v6);
        v0 = result;
        return v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v6);
        v0 = result;
        v1 = v6.mBaselineAlignedChildIndex; // int
        if (v0 <= v1) goto L_00ec;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildAt(v6, v1);
        v0 = result;
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v0);
        v1 = result;
        v2 = -1;
        if (v1 != v2) goto L_0058;
        v3 = v6.mBaselineAlignedChildIndex; // int
        if (v3 != null) goto L_0046;
        return v2;
        v2 = new java.lang.RuntimeException();
        v3 = "mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.";
        v2 = /* new java.lang.RuntimeException(v3); */ java.lang.RuntimeException.<init>(v2, v3);
        throw v2;
        v2 = v6.mBaselineChildTop; // int
        v3 = v6.mOrientation; // int
        v4 = 1;
        if (v3 != v4) goto L_00d6;
        v3 = v6.mGravity; // int
        v3 = v3 & 112;
        v4 = 48;
        if (v3 == v4) goto L_00d6;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_00d6;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getBottom -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getBottom(v6);
        v4 = result;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getTop -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getTop(v6);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v6);
        v5 = result;
        v4 -= v5;
        v5 = v6.mTotalLength; // int
        v2 = v4 - v5;
        goto L_00d6;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getBottom -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getBottom(v6);
        v4 = result;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getTop -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getTop(v6);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v6);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v6);
        v5 = result;
        v4 -= v5;
        v5 = v6.mTotalLength; // int
        v4 -= v5;
        v4 = v4 / 2;
        v2 += v4;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v3 = result;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v4 = v3.topMargin; // int
        v4 += v2;
        v4 += v1;
        return v4;
        v0 = new java.lang.RuntimeException();
        v1 = "mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
        v0 = v16;
        v0[v0] = v0;
        v0 = 262144L;
    }

    public void removeAllViewsUnfiltered() {
        v1 = this;
        v0 = v1.mBaselineAlignedChildIndex; // int
        return v0;
    }

     void unhide(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void LinearLayoutCompat(androidx.recyclerview.widget.DefaultItemAnimator p0, java.util.ArrayList p1) {
        v1 = this;
        v0 = v1.mDivider; // android.graphics.drawable.Drawable
        return v0;
    }

    public void run() {
        v1 = this;
        v0 = v1.mDividerPadding; // int
        return v0;
    }

    public void LinearLayoutCompat(androidx.recyclerview.widget.DefaultItemAnimator p0, java.util.ArrayList p1) {
        v1 = this;
        v0 = v1.mDividerWidth; // int
        return v0;
    }

    public void run() {
        v1 = this;
        v0 = v1.mGravity; // int
        return v0;
    }

     void run() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

     void onAnimationStart(android.animation.Animator p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    public void LinearLayoutCompat(androidx.recyclerview.widget.DefaultItemAnimator p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1, android.view.View p2, android.view.ViewPropertyAnimator p3) {
        v1 = this;
        v0 = v1.mOrientation; // int
        return v0;
    }

    public void onAnimationCancel(android.animation.Animator p0) {
        v1 = this;
        v0 = v1.mShowDividers; // int
        return v0;
    }

     void onAnimationEnd(android.animation.Animator p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildAt(v1, v2);
        v0 = result;
        return v0;
    }

     void onAnimationStart(android.animation.Animator p0) {
        v1 = this;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v1);
        v0 = result;
        return v0;
    }

    public void LinearLayoutCompat(androidx.recyclerview.widget.DefaultItemAnimator p0, androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo p1, android.view.ViewPropertyAnimator p2, android.view.View p3) {
        v1 = this;
        v0 = v1.mWeightSum; // float
        return v0;
    }

    protected void onAnimationStart(android.animation.Animator p0) {
        v4 = this;
        v5 = p0;
        v0 = 0;
        v1 = 1;
        if (v5 != null) goto L_001e;
        v2 = v4.mShowDividers; // int
        v2 &= v1;
        if (v2 == null) goto L_001c;
        v0 = 1;
        return v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v4);
        v2 = result;
        if (v5 != v2) goto L_003a;
        v2 = v4.mShowDividers; // int
        v2 = v2 & 4;
        if (v2 == null) goto L_0038;
        v0 = 1;
        return v0;
        v1 = v4.mShowDividers; // int
        v1 = v1 & 2;
        if (v1 == null) goto L_0074;
        v0 = 0;
        v1 = v5 + -1;
        if (v1 < 0) goto L_0072;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildAt(v4, v1);
        v2 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v2 = result;
        v3 = 8;
        if (v2 == v3) goto L_006c;
        v0 = 1;
        goto L_0072;
        v1 = v1 + -1;
        goto L_004c;
        return v0;
        return v0;
    }

    public void LinearLayoutCompat(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1) {
        v1 = this;
        v0 = v1.mBaselineAligned; // boolean
        return v0;
    }

    public void LinearLayoutCompat(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, int p3, int p4, int p5) {
        v1 = this;
        v0 = v1.mUseLargestChild; // boolean
        return v0;
    }

     void LinearLayoutCompat(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1, int p2, int p3, int p4) {
        v33 = this;
        v34 = p0;
        v35 = p1;
        v36 = p2;
        v37 = p3;
        v6 = v33;
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v33); // boolean
        v7 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v33); // int
        v8 = result;
        v9 = v37 - v35;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v33); // int
        v0 = result;
        v10 = v9 - v0;
        v0 = v9 - v8;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v33); // int
        v1 = result;
        v11 = v0 - v1;
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount(v33); // int
        v12 = result;
        v0 = v6.mGravity; // int
        v1 = 8388615;
        v13 = v0 & v1;
        v14 = v0 & 112;
        v15 = v6.mBaselineAligned; // boolean
        v5 = v6.mMaxAscent; // int[]
        v4 = v6.mMaxDescent; // int[]
        result = androidx.core.view.ViewCompat.getLayoutDirection(v33); // int
        v3 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v13, v3);
        v0 = result;
        v16 = 2;
        switch (v0) { /* packed/sparse-switch */ }
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v33); // int
        v0 = result;
        goto L_00c4;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v33); // int
        v0 = result;
        v0 = v0 + v36;
        v0 = v0 - v34;
        v1 = v6.mTotalLength; // int
        v0 -= v1;
        goto L_00c4;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v33); // int
        v0 = result;
        v1 = v36 - v34;
        v2 = v6.mTotalLength; // int
        v1 -= v2;
        v1 = v1 / 2;
        v0 += v1;
        v1 = 0;
        v2 = 1;
        if (v7 == null) goto L_00dc;
        v1 = v12 + -1;
        v2 = -1;
        v17 = v1;
        v18 = v2;
        goto L_00e4;
        v17 = v1;
        v18 = v2;
        v1 = 0;
        v2 = v1;
        if (v2 >= v12) goto L_02dc;
        v1 = v18 * v2;
        v1 = v17 + v1;
        v19 = v7;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v6, v1);
        v7 = result;
        v20 = 1;
        if (v7 != null) goto L_0130;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.measureNullChild -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.measureNullChild(v6, v1);
        v21 = result;
        v0 = v0 + v21;
        v22 = v3;
        v31 = v4;
        v32 = v5;
        v29 = v8;
        v26 = v9;
        v28 = v10;
        goto L_02b8;
        v21 = v2;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v2 = result;
        v22 = v3;
        v3 = 8;
        if (v2 == v3) goto L_029e;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v23 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v24 = result;
        v2 = -1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v3 = result;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v25 = v2;
        v2 = -1;
        if (v15 == null) goto L_0188;
        v26 = v9;
        v9 = v3.height; // int
        if (v9 == v2) goto L_018c;
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v7);
        v9 = result;
        goto L_0190;
        v26 = v9;
        v9 = v25;
        v2 = v3.gravity; // int
        if (v2 >= 0) goto L_01a0;
        v2 = v14;
        v27 = v2;
        goto L_01a4;
        v27 = v2;
        v2 = v27 & 112;
        switch (v2) { /* packed/sparse-switch */ }
        v28 = v10;
        v2 = v8;
        v10 = v2;
        goto L_0226;
        v2 = v10 - v24;
        v28 = v10;
        v10 = v3.bottomMargin; // int
        v2 -= v10;
        v10 = -1;
        if (v9 == v10) goto L_01e6;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v10 = result;
        v10 -= v9;
        v9 = v1[v4];
        v25 = v25 - v10;
        v2 = v2 - v25;
        v10 = v2;
        goto L_0226;
        v10 = v2;
        goto L_0226;
        v28 = v10;
        v2 = v3.topMargin; // int
        v2 += v8;
        v10 = -1;
        if (v9 == v10) goto L_0206;
        v10 = v0[v5];
        v10 -= v9;
        v2 += v10;
        v10 = v2;
        goto L_0226;
        v10 = v2;
        goto L_0226;
        v28 = v10;
        v2 = v11 - v24;
        v2 = v2 / 2;
        v2 += v8;
        v10 = v3.topMargin; // int
        v2 += v10;
        v10 = v3.bottomMargin; // int
        v2 -= v10;
        v10 = v2;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v6, v1);
        v2 = result;
        if (v2 == null) goto L_0238;
        v2 = v6.mDividerWidth; // int
        v0 += v2;
        v2 = v3.leftMargin; // int
        v25 = v0 + v2;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getLocationOffset(v6, v7);
        v0 = result;
        v2 = v25 + v0;
        v0 = v33;
        v29 = v8;
        v8 = v1;
        v1 = v7;
        v30 = v9;
        v9 = v3;
        v3 = v10;
        v31 = v4;
        v4 = v23;
        v32 = v5;
        v5 = v24;
        androidx.appcompat.widget.LinearLayoutCompat.setChildFrame(v0, v1, v2, v3, v4, v5);
        v0 = v9.rightMargin; // int
        v0 = v23 + v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v6, v7);
        v1 = result;
        v0 += v1;
        v25 = v25 + v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v6, v7, v8);
        v0 = result;
        v2 = v21 + v0;
        v0 = v25;
        goto L_02b8;
        v31 = v4;
        v32 = v5;
        v29 = v8;
        v26 = v9;
        v28 = v10;
        v8 = v1;
        v2 = v21;
        v2 = v2 + 1;
        v7 = v19;
        v3 = v22;
        v9 = v26;
        v10 = v28;
        v8 = v29;
        v4 = v31;
        v5 = v32;
        goto L_00e8;
        return;
        v0 = v1;
        v0 = v0;
        v0 = 524288;
        v16 = v0;
        v0 = cmpg-double(v0, v0);
        v0[v0] = v0;
        v0 = cmp-long(v0, v0);
        v0 = v0.length;
        v0 = v0;
    }

     void LinearLayoutCompat() {
        v24 = this;
        v25 = v33;
        v26 = v34;
        v27 = v35;
        v28 = v36;
        v6 = v24;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v24); // int
        v7 = result;
        v8 = v27 - v25;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v24); // int
        v0 = result;
        v9 = v8 - v0;
        v0 = v8 - v7;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v24); // int
        v1 = result;
        v10 = v0 - v1;
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount(v24); // int
        v11 = result;
        v0 = v6.mGravity; // int
        v12 = v0 & 112;
        v1 = 8388615;
        v13 = v0 & v1;
        switch (v12) { /* packed/sparse-switch */ }
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v24); // int
        v0 = result;
        goto L_009c;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v24); // int
        v0 = result;
        v0 = v0 + v28;
        v0 = v0 - v26;
        v1 = v6.mTotalLength; // int
        v0 -= v1;
        goto L_009c;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v24); // int
        v0 = result;
        v1 = v28 - v26;
        v2 = v6.mTotalLength; // int
        v1 -= v2;
        v1 = v1 / 2;
        v0 += v1;
        v1 = 0;
        v14 = v1;
        if (v14 >= v11) goto L_01d8;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v6, v14);
        v15 = result;
        if (v15 != null) goto L_00c2;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.measureNullChild -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.measureNullChild(v6, v14);
        v1 = result;
        v0 += v1;
        v23 = v7;
        goto L_01cc;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v15);
        v1 = result;
        v2 = 8;
        if (v1 == v2) goto L_01c8;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v15);
        v16 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v15);
        v17 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v15);
        v1 = result;
        v5 = v1;
        v5 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = v5.gravity; // int
        if (v1 >= 0) goto L_0100;
        v1 = v13;
        v4 = v1;
        goto L_0102;
        v4 = v1;
        result = androidx.core.view.ViewCompat.getLayoutDirection(v24); // int
        v3 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v4, v3);
        v18 = result;
        v1 = v18 & 7;
        switch (v1) { /* packed/sparse-switch */ }
        v1 = v5.leftMargin; // int
        v1 += v7;
        v19 = v1;
        goto L_0152;
        v1 = v9 - v16;
        v2 = v5.rightMargin; // int
        v1 -= v2;
        v19 = v1;
        goto L_0152;
        v1 = v10 - v16;
        v1 = v1 / 2;
        v1 += v7;
        v2 = v5.leftMargin; // int
        v1 += v2;
        v2 = v5.rightMargin; // int
        v1 -= v2;
        v19 = v1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v6, v14);
        v1 = result;
        if (v1 == null) goto L_0164;
        v1 = v6.mDividerHeight; // int
        v0 += v1;
        v1 = v5.topMargin; // int
        v20 = v0 + v1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getLocationOffset(v6, v15);
        v0 = result;
        v21 = v20 + v0;
        v0 = v24;
        v1 = v15;
        v2 = v19;
        v22 = v3;
        v3 = v21;
        v21 = v4;
        v4 = v16;
        v23 = v7;
        v7 = v5;
        v5 = v17;
        androidx.appcompat.widget.LinearLayoutCompat.setChildFrame(v0, v1, v2, v3, v4, v5);
        v0 = v7.bottomMargin; // int
        v0 = v17 + v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v6, v15);
        v1 = result;
        v0 += v1;
        v20 = v20 + v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v6, v15, v14);
        v0 = result;
        v14 += v0;
        v0 = v20;
        goto L_01cc;
        v23 = v7;
        v14 = v14 + 1;
        v7 = v23;
        goto L_00a0;
        return;
        v0 = v16;
        v0[v0] = v0;
        v0 = 524288;
        v0 = v1;
        v0 = v0;
        return v0;
        v0 = v23;
    }

     void animateAddImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v6 = this;
        v7 = p0;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v0 = v6;
        v1 = v7;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.appcompat.widget.LinearLayoutCompat.measureChildWithMargins(v0, v1, v2, v3, v4, v5);
        return;
    }

     void animateChangeImpl(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo p0) {
        v48 = this;
        v49 = p0;
        v50 = v56;
        v7 = v48;
        v8 = v49;
        v9 = v50;
        v10 = 0;
        v7.mTotalLength = v10; // int
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = 1;
        v5 = 0;
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount(v48); // int
        v11 = result;
        result = android.view.View$MeasureSpec.getMode(v49); // int
        v12 = result;
        result = android.view.View$MeasureSpec.getMode(v50); // int
        v13 = result;
        v6 = 0;
        v14 = 0;
        v15 = v7.mMaxAscent; // int[]
        if (v15 == null) goto L_0056;
        v15 = v7.mMaxDescent; // int[]
        if (v15 != null) goto L_0068;
        v15 = 4;
        v10 = new int[v15];
        v7.mMaxAscent = v10; // int[]
        v10 = new int[v15];
        v7.mMaxDescent = v10; // int[]
        v10 = v7.mMaxAscent; // int[]
        v15 = v7.mMaxDescent; // int[]
        v17 = 3;
        v18 = v6;
        v6 = -1;
        v0[v10] = v6;
        v19 = 2;
        v0[v10] = v6;
        v20 = 1;
        v0[v10] = v6;
        v16 = 0;
        v0[v10] = v6;
        v0[v15] = v6;
        v0[v15] = v6;
        v0[v15] = v6;
        v0[v15] = v6;
        v6 = v7.mBaselineAligned; // boolean
        v22 = v14;
        v14 = v7.mUseLargestChild; // boolean
        v9 = 2.0f; // 0x40000000
        if (v12 != v9) goto L_00c0;
        v23 = 1;
        goto L_00c4;
        v23 = 0;
        v24 = 0;
        v25 = 0;
        v9 = v25;
        v45 = v5;
        v5 = v0;
        v0 = v45;
        v46 = v4;
        v4 = v1;
        v1 = v24;
        v24 = v22;
        v22 = v18;
        v18 = v46;
        v47 = v3;
        v3 = v2;
        v2 = v47;
        v28 = 0;
        if (v9 >= v11) goto L_04c8;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v9);
        v8 = result;
        if (v8 != null) goto L_013a;
        v30 = v1;
        v1 = v7.mTotalLength; // int
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.measureNullChild -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.measureNullChild(v7, v9);
        v26 = result;
        v1 = v1 + v26;
        v7.mTotalLength = v1; // int
        v21 = v6;
        v31 = v11;
        v1 = v30;
        v30 = v12;
        goto L_04b0;
        v30 = v1;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v1 = result;
        v31 = v2;
        v2 = 8;
        if (v1 != v2) goto L_0174;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v7, v8, v9);
        v1 = result;
        v9 += v1;
        v21 = v6;
        v1 = v30;
        v2 = v31;
        v31 = v11;
        v30 = v12;
        goto L_04b0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v7, v9);
        v1 = result;
        if (v1 == null) goto L_018e;
        v1 = v7.mTotalLength; // int
        v2 = v7.mDividerWidth; // int
        v1 += v2;
        v7.mTotalLength = v1; // int
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v1 = result;
        v2 = v1;
        v2 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = v2.weight; // float
        v29 = v0 + v1;
        v0 = 2.0f; // 0x40000000
        if (v12 != v0) goto L_0264;
        v0 = v2.width; // int
        if (v0 != null) goto L_0264;
        v0 = v2.weight; // float
        v0 = cmpl-float(v0, v28);
        if (v0 <= 0) goto L_0264;
        if (v23 == null) goto L_01e0;
        v0 = v7.mTotalLength; // int
        v1 = v2.leftMargin; // int
        v32 = v3;
        v3 = v2.rightMargin; // int
        v1 += v3;
        v0 += v1;
        v7.mTotalLength = v0; // int
        goto L_0200;
        v32 = v3;
        v0 = v7.mTotalLength; // int
        v1 = v2.leftMargin; // int
        v1 += v0;
        v3 = v2.rightMargin; // int
        v1 += v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v1 = result;
        v7.mTotalLength = v1; // int
        if (v6 == null) goto L_023a;
        v0 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v0);
        v1 = result;
        android.view.View.measure(v8, v1, v1);
        v1 = v2;
        v40 = v4;
        v21 = v6;
        v3 = v30;
        v36 = v31;
        v38 = v32;
        v31 = v11;
        v30 = v12;
        v11 = -1;
        v12 = v5;
        goto L_0376;
        v24 = 1;
        v1 = v2;
        v40 = v4;
        v21 = v6;
        v3 = v30;
        v36 = v31;
        v38 = v32;
        v31 = v11;
        v30 = v12;
        v11 = -1;
        v12 = v5;
        goto L_0376;
        v32 = v3;
        v0 = -0.0f; // 0x80000000
        v1 = v2.width; // int
        if (v1 != null) goto L_028c;
        v1 = v2.weight; // float
        v1 = cmpl-float(v1, v28);
        if (v1 <= 0) goto L_028c;
        v0 = 0;
        v1 = -2;
        v2.width = v1; // int
        v3 = v0;
        goto L_028e;
        v3 = v0;
        v0 = cmpl-float(v29, v28);
        if (v0 != null) goto L_02a0;
        v0 = v7.mTotalLength; // int
        v33 = v0;
        goto L_02a4;
        v33 = 0;
        v34 = 0;
        v0 = v48;
        v35 = v30;
        v1 = v8;
        v37 = v2;
        v36 = v31;
        v2 = v9;
        v39 = v3;
        v38 = v32;
        v3 = v49;
        v40 = v4;
        v4 = v33;
        v30 = v12;
        v12 = v5;
        v5 = v50;
        v21 = v6;
        v31 = v11;
        v11 = -1;
        v6 = v34;
        androidx.appcompat.widget.LinearLayoutCompat.measureChildBeforeLayout(v0, v1, v2, v3, v4, v5, v6);
        v0 = v39;
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0304;
        v1 = v37;
        v1.width = v0; // int
        goto L_0308;
        v1 = v37;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v8);
        v2 = result;
        if (v23 == null) goto L_0336;
        v3 = v7.mTotalLength; // int
        v4 = v1.leftMargin; // int
        v4 += v2;
        v5 = v1.rightMargin; // int
        v4 += v5;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v8);
        v5 = result;
        v4 += v5;
        v3 += v4;
        v7.mTotalLength = v3; // int
        goto L_0360;
        v3 = v7.mTotalLength; // int
        v4 = v3 + v2;
        v5 = v1.leftMargin; // int
        v4 += v5;
        v5 = v1.rightMargin; // int
        v4 += v5;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v8);
        v5 = result;
        v4 += v5;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v4 = result;
        v7.mTotalLength = v4; // int
        if (v14 == null) goto L_0372;
        v3 = v35;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v3 = result;
        goto L_0376;
        v3 = v35;
        v0 = 0;
        v2 = 2.0f; // 0x40000000
        if (v13 == v2) goto L_038e;
        v2 = v1.height; // int
        if (v2 != v11) goto L_038e;
        v22 = 1;
        v0 = 1;
        v2 = v1.topMargin; // int
        v4 = v1.bottomMargin; // int
        v2 += v4;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v8);
        v4 = result;
        v4 += v2;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v8);
        v5 = result;
        v6 = v40;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v6, v5);
        v5 = result;
        if (v21 == null) goto L_0424;
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v8);
        v6 = result;
        if (v6 == v11) goto L_041a;
        v11 = v1.gravity; // int
        if (v11 >= 0) goto L_03d4;
        v11 = v7.mGravity; // int
        goto L_03d8;
        v11 = v1.gravity; // int
        v11 = v11 & 112;
        v26 = v11 >> 4;
        v27 = -2;
        v26 = v26 & -2;
        v26 = v26 >> 1;
        v27 = v2;
        v2 = v0[v10];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v6);
        v2 = result;
        v0[v10] = v2;
        v2 = v0[v15];
        v33 = v3;
        v3 = v4 - v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v2 = result;
        v0[v15] = v2;
        goto L_042c;
        v27 = v2;
        v33 = v3;
        goto L_042c;
        v27 = v2;
        v33 = v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v12, v4);
        v2 = result;
        if (v18 == null) goto L_0446;
        v3 = v1.height; // int
        v6 = -1;
        if (v3 != v6) goto L_0446;
        v3 = 1;
        goto L_0448;
        v3 = 0;
        v6 = v1.weight; // float
        v6 = cmpl-float(v6, v28);
        if (v6 <= 0) goto L_046e;
        if (v0 == null) goto L_045e;
        v6 = v27;
        goto L_0460;
        v6 = v4;
        v11 = v36;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v6);
        v6 = result;
        goto L_0490;
        v11 = v36;
        if (v0 == null) goto L_047c;
        v6 = v27;
        goto L_047e;
        v6 = v4;
        v12 = v38;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v12, v6);
        v6 = result;
        v38 = v6;
        v6 = v11;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v7, v8, v9);
        v11 = result;
        v9 += v11;
        v18 = v3;
        v4 = v5;
        v0 = v29;
        v1 = v33;
        v3 = v38;
        v5 = v2;
        v2 = v6;
        v9 = v9 + 1;
        v8 = v49;
        v6 = v21;
        v12 = v30;
        v11 = v31;
        goto L_00fa;
        v21 = v6;
        v31 = v11;
        v30 = v12;
        v11 = v2;
        v2 = v3;
        v6 = v4;
        v12 = v5;
        v3 = v1;
        v1 = v7.mTotalLength; // int
        if (v1 <= 0) goto L_0506;
        v1 = v31;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v7, v1);
        v4 = result;
        if (v4 == null) goto L_050a;
        v4 = v7.mTotalLength; // int
        v5 = v7.mDividerWidth; // int
        v4 += v5;
        v7.mTotalLength = v4; // int
        goto L_050a;
        v1 = v31;
        v4 = v0[v10];
        v5 = -1;
        if (v4 != v5) goto L_0538;
        v4 = 0;
        v8 = v0[v10];
        if (v8 != v5) goto L_0538;
        v4 = v0[v10];
        if (v4 != v5) goto L_0538;
        v4 = v0[v10];
        if (v4 == v5) goto L_0530;
        goto L_0538;
        v40 = v6;
        v5 = v12;
        goto L_059e;
        v4 = v0[v10];
        v5 = 0;
        v8 = v0[v10];
        v9 = v0[v10];
        v5 = v0[v10];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v5);
        v5 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v5);
        v5 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v5);
        v4 = result;
        v5 = v0[v15];
        v8 = 0;
        v9 = v0[v15];
        v8 = v0[v15];
        v40 = v6;
        v6 = v0[v15];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v6);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v6);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v6);
        v5 = result;
        v6 = v4 + v5;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v12, v6);
        v6 = result;
        v5 = v6;
        if (v14 == null) goto L_0696;
        v4 = v30;
        v6 = -0.0f; // 0x80000000
        if (v4 == v6) goto L_05bc;
        if (v4 != null) goto L_05b4;
        goto L_05bc;
        v26 = v5;
        goto L_069e;
        v6 = 0;
        v7.mTotalLength = v6; // int
        v6 = 0;
        if (v6 >= v1) goto L_068c;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v6);
        v8 = result;
        if (v8 != null) goto L_05f0;
        v9 = v7.mTotalLength; // int
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.measureNullChild -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.measureNullChild(v7, v6);
        v12 = result;
        v9 += v12;
        v7.mTotalLength = v9; // int
        v26 = v5;
        v30 = v6;
        goto L_067e;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v9 = result;
        v12 = 8;
        if (v9 != v12) goto L_0610;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v7, v8, v6);
        v9 = result;
        v6 += v9;
        v26 = v5;
        goto L_0682;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v9 = result;
        v9 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        if (v23 == null) goto L_064c;
        v12 = v7.mTotalLength; // int
        v26 = v5;
        v5 = v9.leftMargin; // int
        v5 += v3;
        v30 = v6;
        v6 = v9.rightMargin; // int
        v5 += v6;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v8);
        v6 = result;
        v5 += v6;
        v12 += v5;
        v7.mTotalLength = v12; // int
        goto L_067e;
        v26 = v5;
        v30 = v6;
        v5 = v7.mTotalLength; // int
        v6 = v5 + v3;
        v12 = v9.leftMargin; // int
        v6 += v12;
        v12 = v9.rightMargin; // int
        v6 += v12;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v8);
        v12 = result;
        v6 += v12;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v6);
        v6 = result;
        v7.mTotalLength = v6; // int
        v6 = v30;
        v6 = v6 + 1;
        v5 = v26;
        goto L_05c4;
        v26 = v5;
        v30 = v6;
        goto L_069e;
        v26 = v5;
        v4 = v30;
        v5 = v7.mTotalLength; // int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v48); // int
        v6 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v48); // int
        v8 = result;
        v6 += v8;
        v5 += v6;
        v7.mTotalLength = v5; // int
        v5 = v7.mTotalLength; // int
        result = androidx.appcompat.widget.LinearLayoutCompat.getSuggestedMinimumWidth(v48); // int
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v6);
        v5 = result;
        v6 = v49;
        v8 = 0;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v5, v6, v8);
        v9 = result;
        v8 = 16777215;
        v5 = v9 & v8;
        v8 = v7.mTotalLength; // int
        v8 = v5 - v8;
        if (v24 != null) goto L_083a;
        if (v8 == null) goto L_0714;
        v30 = cmpl-float(v0, v28);
        if (v30 <= 0) goto L_0714;
        v31 = v0;
        v35 = v3;
        v33 = v5;
        v3 = v2;
        v2 = 2.0f; // 0x40000000
        goto L_084c;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v11);
        v2 = result;
        if (v14 == null) goto L_07fa;
        v12 = 2.0f; // 0x40000000
        if (v4 == v12) goto L_07fa;
        v12 = 0;
        if (v12 >= v1) goto L_07e4;
        v31 = v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v12);
        v0 = result;
        if (v0 == null) goto L_07be;
        v16 = v2;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v2 = result;
        v33 = v5;
        v5 = 8;
        if (v2 != v5) goto L_0760;
        v35 = v3;
        v2 = 2.0f; // 0x40000000
        goto L_07ce;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v2 = result;
        v2 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v5 = v2.weight; // float
        v17 = cmpl-float(v5, v28);
        if (v17 <= 0) goto L_07ac;
        v17 = v2;
        v19 = v5;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v5 = result;
        v35 = v3;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v0);
        v3 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v3 = result;
        android.view.View.measure(v0, v5, v3);
        goto L_07ce;
        v17 = v2;
        v35 = v3;
        v19 = v5;
        v2 = 2.0f; // 0x40000000
        goto L_07ce;
        v16 = v2;
        v35 = v3;
        v33 = v5;
        v2 = 2.0f; // 0x40000000
        v12 = v12 + 1;
        v2 = v16;
        v0 = v31;
        v5 = v33;
        v3 = v35;
        goto L_072a;
        v31 = v0;
        v16 = v2;
        v35 = v3;
        v33 = v5;
        v2 = 2.0f; // 0x40000000
        goto L_080e;
        v31 = v0;
        v16 = v2;
        v35 = v3;
        v33 = v5;
        v2 = 2.0f; // 0x40000000
        v12 = v50;
        v34 = v1;
        v25 = v9;
        v36 = v11;
        v2 = v16;
        v5 = v26;
        v26 = v14;
        v45 = v40;
        v40 = v4;
        v4 = v45;
        goto L_0c26;
        v31 = v0;
        v35 = v3;
        v33 = v5;
        v3 = v2;
        v2 = 2.0f; // 0x40000000
        v0 = v7.mWeightSum; // float
        v5 = cmpl-float(v0, v28);
        if (v5 <= 0) goto L_085a;
        goto L_085e;
        v0 = v31;
        v5 = -1;
        v0[v10] = v5;
        v0[v10] = v5;
        v0[v10] = v5;
        v12 = 0;
        v0[v10] = v5;
        v0[v15] = v5;
        v0[v15] = v5;
        v0[v15] = v5;
        v0[v15] = v5;
        v5 = -1;
        v7.mTotalLength = v12; // int
        v12 = 0;
        v2 = v12;
        v12 = v8;
        v8 = v5;
        v5 = v40;
        if (v2 >= v1) goto L_0b60;
        v36 = v11;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v2);
        v11 = result;
        if (v11 == null) goto L_0b24;
        v26 = v14;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v11);
        v14 = result;
        v34 = v1;
        v1 = 8;
        if (v14 != v1) goto L_08d6;
        v40 = v4;
        v25 = v9;
        v1 = v12;
        v27 = -2;
        v12 = v50;
        goto L_0b3e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v14 = result;
        v14 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = v14.weight; // float
        v37 = cmpl-float(v1, v28);
        if (v37 <= 0) goto L_09bc;
        v6 = (float) v12;
        v6 = v6 * v1;
        v6 /= v0;
        v6 = (int) v6;
        v0 -= v1;
        v12 -= v6;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v48); // int
        v37 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v48); // int
        v38 = result;
        v37 = v37 + v38;
        v38 = v0;
        v0 = v14.topMargin; // int
        v37 = v37 + v0;
        v0 = v14.bottomMargin; // int
        v0 = v37 + v0;
        v37 = v1;
        v1 = v14.height; // int
        v25 = v9;
        v39 = v12;
        v9 = 2.0f; // 0x40000000
        v12 = v50;
        // static: androidx.appcompat.widget.LinearLayoutCompat.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildMeasureSpec(v12, v0, v1);
        v0 = result;
        v1 = v14.width; // int
        if (v1 != null) goto L_0974;
        if (v4 == v9) goto L_0956;
        goto L_0974;
        if (v6 <= 0) goto L_095e;
        v1 = v6;
        goto L_0960;
        v1 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v9);
        v1 = result;
        android.view.View.measure(v11, v1, v0);
        v40 = v4;
        goto L_099a;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v11);
        v1 = result;
        v1 += v6;
        if (v1 >= 0) goto L_0984;
        v1 = 0;
        v40 = v4;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v9);
        v4 = result;
        android.view.View.measure(v11, v4, v0);
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v11);
        v1 = result;
        v4 = -1.7014118346046923e+38f; // 0xff000000
        v1 &= v4;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v5, v1);
        v5 = result;
        v0 = v38;
        v1 = v39;
        goto L_09d2;
        v37 = v1;
        v40 = v4;
        v25 = v9;
        v1 = v12;
        v9 = 2.0f; // 0x40000000
        v12 = v50;
        if (v23 == null) goto L_0a00;
        v4 = v7.mTotalLength; // int
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v11);
        v6 = result;
        v9 = v14.leftMargin; // int
        v6 += v9;
        v9 = v14.rightMargin; // int
        v6 += v9;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v11);
        v9 = result;
        v6 += v9;
        v4 += v6;
        v7.mTotalLength = v4; // int
        goto L_0a30;
        v4 = v7.mTotalLength; // int
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v11);
        v6 = result;
        v6 += v4;
        v9 = v14.leftMargin; // int
        v6 += v9;
        v9 = v14.rightMargin; // int
        v6 += v9;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v11);
        v9 = result;
        v6 += v9;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v6);
        v6 = result;
        v7.mTotalLength = v6; // int
        v4 = 2.0f; // 0x40000000
        if (v13 == v4) goto L_0a46;
        v4 = v14.height; // int
        v6 = -1;
        if (v4 != v6) goto L_0a46;
        v4 = 1;
        goto L_0a48;
        v4 = 0;
        v6 = v14.topMargin; // int
        v9 = v14.bottomMargin; // int
        v6 += v9;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v11);
        v9 = result;
        v9 += v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v9);
        v8 = result;
        v39 = v0;
        if (v4 == null) goto L_0a70;
        v0 = v6;
        goto L_0a72;
        v0 = v9;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v0);
        v0 = result;
        if (v18 == null) goto L_0a90;
        v3 = v14.height; // int
        v41 = v0;
        v0 = -1;
        if (v3 != v0) goto L_0a94;
        v0 = 1;
        goto L_0a96;
        v41 = v0;
        v0 = 0;
        if (v21 == null) goto L_0b0a;
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v11);
        v3 = result;
        v18 = v0;
        v0 = -1;
        if (v3 == v0) goto L_0b00;
        v0 = v14.gravity; // int
        if (v0 >= 0) goto L_0aba;
        v0 = v7.mGravity; // int
        goto L_0abe;
        v0 = v14.gravity; // int
        v0 = v0 & 112;
        v42 = v0 >> 4;
        v27 = -2;
        v42 = v42 & -2;
        v42 = v42 >> 1;
        v43 = v0;
        v0 = v0[v10];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v3);
        v0 = result;
        v0[v10] = v0;
        v0 = v0[v15];
        v44 = v1;
        v1 = v9 - v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        v0[v15] = v0;
        goto L_0b16;
        v44 = v1;
        v27 = -2;
        goto L_0b16;
        v18 = v0;
        v44 = v1;
        v27 = -2;
        v0 = v39;
        v3 = v41;
        v1 = v44;
        goto L_0b3e;
        v34 = v1;
        v40 = v4;
        v25 = v9;
        v1 = v12;
        v26 = v14;
        v27 = -2;
        v12 = v50;
        v2 = v2 + 1;
        v6 = v49;
        v12 = v1;
        v9 = v25;
        v14 = v26;
        v1 = v34;
        v11 = v36;
        v4 = v40;
        goto L_0894;
        v34 = v1;
        v40 = v4;
        v25 = v9;
        v36 = v11;
        v1 = v12;
        v26 = v14;
        v12 = v50;
        v2 = v7.mTotalLength; // int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v48); // int
        v4 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v48); // int
        v6 = result;
        v4 += v6;
        v2 += v4;
        v7.mTotalLength = v2; // int
        v2 = v0[v10];
        v4 = -1;
        if (v2 != v4) goto L_0bc0;
        v2 = 0;
        v6 = v0[v10];
        if (v6 != v4) goto L_0bc0;
        v2 = v0[v10];
        if (v2 != v4) goto L_0bc0;
        v2 = v0[v10];
        if (v2 == v4) goto L_0bbc;
        goto L_0bc0;
        v6 = v8;
        goto L_0c1e;
        v2 = v0[v10];
        v4 = 0;
        v6 = v0[v10];
        v9 = v0[v10];
        v11 = v0[v10];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v11);
        v9 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v9);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v6);
        v2 = result;
        v6 = v0[v15];
        v4 = v0[v15];
        v9 = v0[v15];
        v11 = v0[v15];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v11);
        v9 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v9);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v4);
        v4 = result;
        v6 = v2 + v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v6);
        v6 = result;
        v8 = v1;
        v2 = v3;
        v4 = v5;
        v5 = v6;
        if (v18 != null) goto L_0c34;
        v0 = 2.0f; // 0x40000000
        if (v13 == v0) goto L_0c34;
        v5 = v2;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v48); // int
        v0 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v48); // int
        v1 = result;
        v0 += v1;
        v5 += v0;
        result = androidx.appcompat.widget.LinearLayoutCompat.getSuggestedMinimumHeight(v48); // int
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v0);
        v0 = result;
        v1 = -1.7014118346046923e+38f; // 0xff000000
        v1 &= v4;
        v1 = v25 | v1;
        v3 = v4 << 16;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v0, v12, v3);
        v3 = result;
        androidx.appcompat.widget.LinearLayoutCompat.setMeasuredDimension(v7, v1, v3);
        if (v22 == null) goto L_0c88;
        v1 = v49;
        v3 = v34;
        androidx.appcompat.widget.LinearLayoutCompat.forceUniformHeight(v7, v3, v1);
        goto L_0c90;
        v1 = v49;
        v3 = v34;
        return;
    }

     boolean animateMove(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

     void animateMoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1, int p2, int p3, int p4) {
        v38 = this;
        v39 = p0;
        v40 = p1;
        v7 = v38;
        v8 = v39;
        v9 = v40;
        v10 = 0;
        v7.mTotalLength = v10; // int
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = 1;
        v5 = 0;
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildCount(v38); // int
        v11 = result;
        result = android.view.View$MeasureSpec.getMode(v39); // int
        v12 = result;
        result = android.view.View$MeasureSpec.getMode(v40); // int
        v13 = result;
        v6 = 0;
        v14 = 0;
        v15 = v7.mBaselineAlignedChildIndex; // int
        v10 = v7.mUseLargestChild; // boolean
        v17 = 0;
        v18 = 0;
        v19 = v14;
        v14 = v0;
        v0 = v5;
        v5 = v2;
        v2 = v18;
        v18 = v6;
        v6 = v1;
        v37 = v4;
        v4 = v3;
        v3 = v17;
        v17 = v37;
        v20 = v4;
        v1 = 8;
        v22 = 1;
        v23 = 0;
        if (v2 >= v11) goto L_038a;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v2);
        v4 = result;
        if (v4 != null) goto L_00bc;
        v1 = v7.mTotalLength; // int
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.measureNullChild -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.measureNullChild(v7, v2);
        v21 = result;
        v1 = v1 + v21;
        v7.mTotalLength = v1; // int
        v31 = v11;
        v26 = v13;
        v4 = v20;
        goto L_0372;
        v26 = v3;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v4);
        v3 = result;
        if (v3 != v1) goto L_00ea;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v7, v4, v2);
        v1 = result;
        v2 += v1;
        v31 = v11;
        v4 = v20;
        v3 = v26;
        v26 = v13;
        goto L_0372;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v7, v2);
        v1 = result;
        if (v1 == null) goto L_0104;
        v1 = v7.mTotalLength; // int
        v3 = v7.mDividerHeight; // int
        v1 += v3;
        v7.mTotalLength = v1; // int
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v1 = result;
        v3 = v1;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = v3.weight; // float
        v27 = v0 + v1;
        v1 = 2.0f; // 0x40000000
        if (v13 != v1) goto L_0182;
        v0 = v3.height; // int
        if (v0 != null) goto L_0182;
        v0 = v3.weight; // float
        v0 = cmpl-float(v0, v23);
        if (v0 <= 0) goto L_0182;
        v0 = v7.mTotalLength; // int
        v1 = v3.topMargin; // int
        v1 += v0;
        v28 = v2;
        v2 = v3.bottomMargin; // int
        v1 += v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v1 = result;
        v7.mTotalLength = v1; // int
        v19 = 1;
        v32 = v5;
        v33 = v6;
        v31 = v11;
        v21 = v20;
        v2 = v26;
        v25 = v28;
        v11 = 2.0f; // 0x40000000
        v26 = v13;
        v13 = v3;
        v3 = v4;
        goto L_0268;
        v28 = v2;
        v0 = -0.0f; // 0x80000000
        v1 = v3.height; // int
        if (v1 != null) goto L_01aa;
        v1 = v3.weight; // float
        v1 = cmpl-float(v1, v23);
        if (v1 <= 0) goto L_01aa;
        v0 = 0;
        v1 = -2;
        v3.height = v1; // int
        v2 = v0;
        goto L_01ac;
        v2 = v0;
        v29 = 0;
        v0 = cmpl-float(v27, v23);
        if (v0 != null) goto L_01c2;
        v0 = v7.mTotalLength; // int
        v30 = v0;
        goto L_01c6;
        v30 = 0;
        v0 = v38;
        v8 = -0.0f; // 0x80000000
        v21 = 2.0f; // 0x40000000
        v1 = v4;
        v8 = v2;
        v25 = v28;
        v2 = v25;
        v9 = v26;
        v26 = v13;
        v13 = v3;
        v3 = v39;
        v31 = v11;
        v21 = v20;
        v11 = 2.0f; // 0x40000000
        v20 = v4;
        v4 = v29;
        v32 = v5;
        v5 = v40;
        v33 = v6;
        v6 = v30;
        androidx.appcompat.widget.LinearLayoutCompat.measureChildBeforeLayout(v0, v1, v2, v3, v4, v5, v6);
        v0 = -0.0f; // 0x80000000
        if (v8 == v0) goto L_0222;
        v13.height = v8; // int
        result = android.view.View.getMeasuredHeight(v20); // int
        v0 = result;
        v1 = v7.mTotalLength; // int
        v2 = v1 + v0;
        v3 = v13.topMargin; // int
        v2 += v3;
        v3 = v13.bottomMargin; // int
        v2 += v3;
        v3 = v20;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v3);
        v4 = result;
        v2 += v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v2 = result;
        v7.mTotalLength = v2; // int
        if (v10 == null) goto L_0266;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v9);
        v2 = result;
        goto L_0268;
        v2 = v9;
        if (v15 < 0) goto L_0282;
        v4 = v25;
        v0 = v4 + 1;
        if (v15 != v0) goto L_0286;
        v0 = v7.mTotalLength; // int
        v7.mBaselineChildTop = v0; // int
        goto L_0286;
        v4 = v25;
        if (v4 >= v15) goto L_02aa;
        v0 = v13.weight; // float
        v0 = cmpl-float(v0, v23);
        if (v0 > 0) goto L_0298;
        goto L_02aa;
        v0 = new java.lang.RuntimeException();
        v1 = "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
        v0 = 0;
        if (v12 == v11) goto L_02c0;
        v1 = v13.width; // int
        v5 = -1;
        if (v1 != v5) goto L_02c0;
        v18 = 1;
        v0 = 1;
        v1 = v13.leftMargin; // int
        v5 = v13.rightMargin; // int
        v1 += v5;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v3);
        v5 = result;
        v5 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v5);
        v6 = result;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v3);
        v8 = result;
        v9 = v33;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v9, v8);
        v8 = result;
        if (v17 == null) goto L_0304;
        v9 = v13.width; // int
        v11 = -1;
        if (v9 != v11) goto L_0304;
        v9 = 1;
        goto L_0306;
        v9 = 0;
        v11 = v13.weight; // float
        v11 = cmpl-float(v11, v23);
        if (v11 <= 0) goto L_0330;
        if (v0 == null) goto L_031a;
        v11 = v1;
        goto L_031c;
        v11 = v5;
        v14 = v21;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v11);
        v11 = result;
        v20 = v1;
        v14 = v11;
        goto L_0352;
        v14 = v21;
        if (v0 == null) goto L_033c;
        v11 = v1;
        goto L_033e;
        v11 = v5;
        v20 = v1;
        v1 = v32;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v11);
        v1 = result;
        v32 = v1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v7, v3, v4);
        v1 = result;
        v1 += v4;
        v3 = v2;
        v17 = v9;
        v4 = v14;
        v0 = v27;
        v5 = v32;
        v2 = v1;
        v14 = v6;
        v6 = v8;
        v2 = v2 + 1;
        v8 = v39;
        v9 = v40;
        v13 = v26;
        v11 = v31;
        goto L_0078;
        v4 = v2;
        v9 = v3;
        v1 = v5;
        v31 = v11;
        v26 = v13;
        v3 = v20;
        v2 = 8;
        v11 = 2.0f; // 0x40000000
        v4 = v7.mTotalLength; // int
        if (v4 <= 0) goto L_03cc;
        v4 = v31;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.hasDividerBeforeChildAt(v7, v4);
        v5 = result;
        if (v5 == null) goto L_03d0;
        v5 = v7.mTotalLength; // int
        v8 = v7.mDividerHeight; // int
        v5 += v8;
        v7.mTotalLength = v5; // int
        goto L_03d0;
        v4 = v31;
        if (v10 == null) goto L_0494;
        v5 = v26;
        v8 = -0.0f; // 0x80000000
        if (v5 == v8) goto L_03ec;
        if (v5 != null) goto L_03e6;
        goto L_03ec;
        v33 = v6;
        goto L_049c;
        v8 = 0;
        v7.mTotalLength = v8; // int
        v8 = 0;
        if (v8 >= v4) goto L_048e;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v8);
        v13 = result;
        if (v13 != null) goto L_041e;
        v11 = v7.mTotalLength; // int
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.measureNullChild -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.measureNullChild(v7, v8);
        v20 = result;
        v11 = v11 + v20;
        v7.mTotalLength = v11; // int
        v33 = v6;
        goto L_047c;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v13);
        v11 = result;
        if (v11 != v2) goto L_043a;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildrenSkipCount(v7, v13, v8);
        v11 = result;
        v8 += v11;
        v33 = v6;
        goto L_047c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v11 = result;
        v11 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v2 = v7.mTotalLength; // int
        v21 = v2 + v9;
        v33 = v6;
        v6 = v11.topMargin; // int
        v21 = v21 + v6;
        v6 = v11.bottomMargin; // int
        v21 = v21 + v6;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v13);
        v6 = result;
        v6 = v21 + v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v6);
        v6 = result;
        v7.mTotalLength = v6; // int
        v8 = v8 + 1;
        v6 = v33;
        v2 = 8;
        v11 = 2.0f; // 0x40000000
        goto L_03f4;
        v33 = v6;
        goto L_049c;
        v33 = v6;
        v5 = v26;
        v2 = v7.mTotalLength; // int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v38); // int
        v6 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v38); // int
        v8 = result;
        v6 += v8;
        v2 += v6;
        v7.mTotalLength = v2; // int
        v2 = v7.mTotalLength; // int
        result = androidx.appcompat.widget.LinearLayoutCompat.getSuggestedMinimumHeight(v38); // int
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v6);
        v2 = result;
        v6 = v40;
        v8 = v9;
        v9 = 0;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v2, v6, v9);
        v11 = result;
        v9 = 16777215;
        v2 = v11 & v9;
        v9 = v7.mTotalLength; // int
        v9 = v2 - v9;
        if (v19 != null) goto L_0616;
        if (v9 == null) goto L_050e;
        v13 = cmpl-float(v0, v23);
        if (v13 <= 0) goto L_050e;
        v21 = v0;
        v26 = v2;
        v27 = v3;
        goto L_0622;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v3);
        v1 = result;
        if (v10 == null) goto L_05e4;
        v13 = 2.0f; // 0x40000000
        if (v5 == v13) goto L_05e4;
        v13 = 0;
        if (v13 >= v4) goto L_05d2;
        v21 = v0;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v13);
        v0 = result;
        if (v0 == null) goto L_05b0;
        v16 = v1;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v1 = result;
        v26 = v2;
        v2 = 8;
        if (v1 != v2) goto L_0556;
        v27 = v3;
        goto L_05bc;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v1 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v2 = v1.weight; // float
        v22 = cmpl-float(v2, v23);
        if (v22 <= 0) goto L_05a2;
        v22 = v1;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v0);
        v1 = result;
        v24 = v2;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v1 = result;
        v27 = v3;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v2);
        v3 = result;
        android.view.View.measure(v0, v1, v3);
        goto L_05bc;
        v22 = v1;
        v24 = v2;
        v27 = v3;
        goto L_05bc;
        v16 = v1;
        v26 = v2;
        v27 = v3;
        v13 = v13 + 1;
        v1 = v16;
        v0 = v21;
        v2 = v26;
        v3 = v27;
        goto L_0524;
        v21 = v0;
        v16 = v1;
        v26 = v2;
        v27 = v3;
        goto L_05f4;
        v21 = v0;
        v16 = v1;
        v26 = v2;
        v27 = v3;
        v13 = v39;
        v34 = v5;
        v28 = v8;
        v5 = v9;
        v29 = v10;
        v30 = v15;
        v1 = v16;
        v9 = v33;
        goto L_0888;
        v21 = v0;
        v26 = v2;
        v27 = v3;
        v0 = v7.mWeightSum; // float
        v2 = cmpl-float(v0, v23);
        if (v2 <= 0) goto L_0630;
        goto L_0634;
        v0 = v21;
        v2 = 0;
        v7.mTotalLength = v2; // int
        v3 = 0;
        v13 = v9;
        v9 = v33;
        if (v3 >= v4) goto L_0854;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getVirtualChildAt(v7, v3);
        v2 = result;
        v28 = v8;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v8 = result;
        v29 = v10;
        v10 = 8;
        if (v8 != v10) goto L_067a;
        v34 = v5;
        v33 = v13;
        v30 = v15;
        v13 = v39;
        goto L_0836;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v8 = result;
        v8 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v10 = v8.weight; // float
        v30 = cmpl-float(v10, v23);
        if (v30 <= 0) goto L_076c;
        v30 = v15;
        v15 = (float) v13;
        v15 = v15 * v10;
        v15 /= v0;
        v15 = (int) v15;
        v0 -= v10;
        v13 -= v15;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v38); // int
        v31 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v38); // int
        v32 = result;
        v31 = v31 + v32;
        v32 = v0;
        v0 = v8.leftMargin; // int
        v31 = v31 + v0;
        v0 = v8.rightMargin; // int
        v0 = v31 + v0;
        v31 = v10;
        v10 = v8.width; // int
        v33 = v13;
        v13 = v39;
        // static: androidx.appcompat.widget.LinearLayoutCompat.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildMeasureSpec(v13, v0, v10);
        v0 = result;
        v10 = v8.height; // int
        if (v10 != null) goto L_0722;
        v10 = 2.0f; // 0x40000000
        if (v5 == v10) goto L_06fc;
        v34 = v5;
        goto L_0726;
        if (v15 <= 0) goto L_0704;
        v10 = v15;
        goto L_0706;
        v10 = 0;
        v34 = v5;
        v5 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v10, v5);
        v10 = result;
        android.view.View.measure(v2, v0, v10);
        v35 = v15;
        goto L_0750;
        v34 = v5;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v2);
        v5 = result;
        v5 += v15;
        if (v5 >= 0) goto L_0736;
        v5 = 0;
        v35 = v15;
        v10 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v5, v10);
        v15 = result;
        android.view.View.measure(v2, v0, v15);
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v2);
        v5 = result;
        v5 = v5 & -256;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v9, v5);
        v9 = result;
        v0 = v32;
        goto L_0782;
        v34 = v5;
        v31 = v10;
        v5 = v13;
        v30 = v15;
        v13 = v39;
        v33 = v5;
        v5 = v8.leftMargin; // int
        v10 = v8.rightMargin; // int
        v5 += v10;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v2);
        v10 = result;
        v10 += v5;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v10);
        v14 = result;
        v15 = 2.0f; // 0x40000000
        if (v12 == v15) goto L_07b8;
        v15 = v8.width; // int
        v32 = v0;
        v0 = -1;
        if (v15 != v0) goto L_07bc;
        v0 = 1;
        goto L_07be;
        v32 = v0;
        v0 = 0;
        if (v0 == null) goto L_07c6;
        v15 = v5;
        goto L_07c8;
        v15 = v10;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v15);
        v1 = result;
        if (v17 == null) goto L_07e6;
        v15 = v8.width; // int
        v35 = v0;
        v0 = -1;
        if (v15 != v0) goto L_07ec;
        v15 = 1;
        goto L_07ee;
        v35 = v0;
        v0 = -1;
        v15 = 0;
        v0 = v7.mTotalLength; // int
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v2);
        v17 = result;
        v17 = v0 + v17;
        v36 = v1;
        v1 = v8.topMargin; // int
        v17 = v17 + v1;
        v1 = v8.bottomMargin; // int
        v17 = v17 + v1;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getNextLocationOffset(v7, v2);
        v1 = result;
        v1 = v17 + v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v1 = result;
        v7.mTotalLength = v1; // int
        v17 = v15;
        v0 = v32;
        v1 = v36;
        v3 = v3 + 1;
        v8 = v28;
        v10 = v29;
        v15 = v30;
        v13 = v33;
        v5 = v34;
        v2 = 0;
        goto L_0642;
        v34 = v5;
        v28 = v8;
        v29 = v10;
        v5 = v13;
        v30 = v15;
        v13 = v39;
        v2 = v7.mTotalLength; // int
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingTop(v38); // int
        v3 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingBottom(v38); // int
        v8 = result;
        v3 += v8;
        v2 += v3;
        v7.mTotalLength = v2; // int
        if (v17 != null) goto L_0896;
        v0 = 2.0f; // 0x40000000
        if (v12 == v0) goto L_0896;
        v14 = v1;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingLeft(v38); // int
        v0 = result;
        result = androidx.appcompat.widget.LinearLayoutCompat.getPaddingRight(v38); // int
        v2 = result;
        v0 += v2;
        v14 += v0;
        result = androidx.appcompat.widget.LinearLayoutCompat.getSuggestedMinimumWidth(v38); // int
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v0);
        v0 = result;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v0, v13, v9);
        v2 = result;
        androidx.appcompat.widget.LinearLayoutCompat.setMeasuredDimension(v7, v2, v11);
        if (v18 == null) goto L_08d2;
        androidx.appcompat.widget.LinearLayoutCompat.forceUniformWidth(v7, v4, v6);
        return;
    }

    protected boolean canReuseUpdatedViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, java.util.List p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDivider; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_0012;
        return;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_0024;
        androidx.appcompat.widget.LinearLayoutCompat.drawDividersVertical(v2, v3);
        goto L_002a;
        androidx.appcompat.widget.LinearLayoutCompat.drawDividersHorizontal(v2, v3);
        return;
    }

    public void cancelAll(java.util.List p0) {
        v1 = this;
        v2 = p0;
        android.view.ViewGroup.onInitializeAccessibilityEvent(v1, v2);
        v0 = androidx.appcompat.widget.LinearLayoutCompat.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setClassName(v2, v0);
        return;
    }

    public void dispatchAddFinished(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v1 = this;
        v2 = p0;
        android.view.ViewGroup.onInitializeAccessibilityNodeInfo(v1, v2);
        v0 = androidx.appcompat.widget.LinearLayoutCompat.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityNodeInfo.setClassName(v2, v0);
        return;
    }

    protected void dispatchAddStarting(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v2 = this;
        v3 = p0;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_002a;
        androidx.appcompat.widget.LinearLayoutCompat.layoutVertical(v2, v4, v5, v6, v7);
        goto L_0030;
        androidx.appcompat.widget.LinearLayoutCompat.layoutHorizontal(v2, v4, v5, v6, v7);
        return;
    }

    protected void dispatchAnimationsFinished() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_001e;
        androidx.appcompat.widget.LinearLayoutCompat.measureVertical(v2, v3, v4);
        goto L_0024;
        androidx.appcompat.widget.LinearLayoutCompat.measureHorizontal(v2, v3, v4);
        return;
    }

    public void endAnimations() {
        v0 = this;
        v1 = v6;
        v0.mBaselineAligned = v1; // boolean
        return;
    }

    public void endChangeAnimation(java.util.List p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1) {
        v3 = this;
        v4 = p0;
        if (v4 < 0) goto L_001e;
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v3);
        v0 = result;
        if (v4 >= v0) goto L_001e;
        v3.mBaselineAlignedChildIndex = v4; // int
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "base aligned child index out of range (0, ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v3);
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

    public boolean endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDivider; // android.graphics.drawable.Drawable
        if (v3 != v0) goto L_0012;
        return;
        v2.mDivider = v3; // android.graphics.drawable.Drawable
        v0 = 0;
        if (v3 == null) goto L_0036;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v3);
        v1 = result;
        v2.mDividerWidth = v1; // int
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v3);
        v1 = result;
        v2.mDividerHeight = v1; // int
        goto L_003e;
        v2.mDividerWidth = v0; // int
        v2.mDividerHeight = v0; // int
        if (v3 != null) goto L_0044;
        v0 = 1;
        androidx.appcompat.widget.LinearLayoutCompat.setWillNotDraw(v2, v0);
        androidx.appcompat.widget.LinearLayoutCompat.requestLayout(v2);
        return;
    }

    public long getAddDuration() {
        v0 = this;
        v1 = v6;
        v0.mDividerPadding = v1; // int
        return;
    }

    public long getChangeDuration() {
        v1 = this;
        v2 = v7;
        v0 = v1.mGravity; // int
        if (v0 == v2) goto L_003a;
        v0 = 8388615;
        v0 &= v2;
        if (v0 != null) goto L_0024;
        v0 = 8388611;
        v2 |= v0;
        v0 = v2 & 112;
        if (v0 != null) goto L_0030;
        v2 = v2 | 48;
        v1.mGravity = v2; // int
        androidx.appcompat.widget.LinearLayoutCompat.requestLayout(v1);
        return;
    }

    public long getMoveDuration() {
        v3 = this;
        v4 = v9;
        v0 = 8388615;
        v1 = v4 & v0;
        v2 = v3.mGravity; // int
        v0 &= v2;
        if (v0 == v1) goto L_0030;
        v0 = -8388616;
        v0 &= v2;
        v0 |= v1;
        v3.mGravity = v0; // int
        androidx.appcompat.widget.LinearLayoutCompat.requestLayout(v3);
        return;
    }

    public boolean isRunning() {
        v0 = this;
        v1 = v6;
        v0.mUseLargestChild = v1; // boolean
        return;
    }

    public void runPendingAnimations() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOrientation; // int
        if (v0 == v2) goto L_001a;
        v1.mOrientation = v2; // int
        androidx.appcompat.widget.LinearLayoutCompat.requestLayout(v1);
        return;
    }

    public void LinearLayoutCompat() {
        v1 = this;
        v2 = v7;
        v0 = v1.mShowDividers; // int
        if (v2 == v0) goto L_0016;
        androidx.appcompat.widget.LinearLayoutCompat.requestLayout(v1);
        v1.mShowDividers = v2; // int
        return;
    }

    public int compare(androidx.recyclerview.widget.DiffUtil$Snake p0, androidx.recyclerview.widget.DiffUtil$Snake p1) {
        v3 = this;
        v4 = p0;
        v0 = v4 & 112;
        v1 = v3.mGravity; // int
        v2 = v1 & 112;
        if (v2 == v0) goto L_0028;
        v1 = v1 & -113;
        v1 |= v0;
        v3.mGravity = v1; // int
        androidx.appcompat.widget.LinearLayoutCompat.requestLayout(v3);
        return;
    }

    public int compare(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v2);
        v0 = result;
        v1.mWeightSum = v0; // float
        return;
    }

    public boolean areContentsTheSame(int p0, int p1) {
        v1 = this;
        v0 = 0;
        return v0;
    }

}

// --- Inner/Anonymous class: LinearLayoutCompat$DividerMode ---
// Decompiled from: Landroidx/appcompat/widget/LinearLayoutCompat$DividerMode;
public interface LinearLayoutCompat$DividerMode extends java.lang.annotation.Annotation {

}

// --- Inner/Anonymous class: LinearLayoutCompat$OrientationMode ---
// Decompiled from: Landroidx/appcompat/widget/LinearLayoutCompat$OrientationMode;
public interface LinearLayoutCompat$OrientationMode extends java.lang.annotation.Annotation {

}
