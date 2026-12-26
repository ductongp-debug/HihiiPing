package androidx.viewpager.widget;

// Decompiled from: Landroidx/viewpager/widget/PagerTabStrip;
public class PagerTabStrip extends androidx.viewpager.widget.PagerTitleStrip {

    // --- Static Fields ---
    private static final int FULL_UNDERLINE_HEIGHT;
    private static final int INDICATOR_HEIGHT;
    private static final int MIN_PADDING_BOTTOM;
    private static final int MIN_STRIP_HEIGHT;
    private static final int MIN_TEXT_SPACING;
    private static final int TAB_PADDING;
    private static final int TAB_SPACING;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private boolean mDrawFullUnderline;
    private boolean mDrawFullUnderlineSet;
    private int mFullUnderlineHeight;
    private boolean mIgnoreTap;
    private int mIndicatorColor;
    private int mIndicatorHeight;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private int mMinPaddingBottom;
    private int mMinStripHeight;
    private int mMinTextSpacing;
    private int mTabAlpha;
    private int mTabPadding;
    private final android.graphics.Paint mTabPaint;
    private final android.graphics.Rect mTempRect;
    private int mTouchSlop;

    static {
        v0 = "PagerTabStrip";
        androidx.viewpager.widget.PagerTabStrip.TAG = v0; // static java.lang.String
        return;
    }

    public void PagerTabStrip(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.viewpager.widget.PagerTabStrip(v2, v0); */ androidx.viewpager.widget.PagerTabStrip.<init>(v1, v2, v0);
        return;
    }

    public void PagerTabStrip(android.content.Context p0, android.util.AttributeSet p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v6 = /* new androidx.viewpager.widget.PagerTitleStrip(v7, v8); */ androidx.viewpager.widget.PagerTitleStrip.<init>(v6, v7, v8);
        v0 = new android.graphics.Paint();
        v0 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v0);
        v6.mTabPaint = v0; // android.graphics.Paint
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v6.mTempRect = v1; // android.graphics.Rect
        v1 = 255;
        v6.mTabAlpha = v1; // int
        v1 = 0;
        v6.mDrawFullUnderline = v1; // boolean
        v6.mDrawFullUnderlineSet = v1; // boolean
        v2 = v6.mTextColor; // int
        v6.mIndicatorColor = v2; // int
        android.graphics.Paint.setColor(v0, v2);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v7);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v2 = 3.0f; // 0x40400000
        v2 = v2 * v0;
        v3 = 0.5f; // 0x3f000000
        v2 += v3;
        v2 = (int) v2;
        v6.mIndicatorHeight = v2; // int
        v2 = 6.0f; // 0x40c00000
        v2 = v2 * v0;
        v2 += v3;
        v2 = (int) v2;
        v6.mMinPaddingBottom = v2; // int
        v2 = 64.0f; // 0x42800000
        v2 = v2 * v0;
        v2 = (int) v2;
        v6.mMinTextSpacing = v2; // int
        v2 = 16.0f; // 0x41800000
        v2 = v2 * v0;
        v2 += v3;
        v2 = (int) v2;
        v6.mTabPadding = v2; // int
        v2 = 1.0f; // 0x3f800000
        v2 = v2 * v0;
        v2 += v3;
        v2 = (int) v2;
        v6.mFullUnderlineHeight = v2; // int
        v2 = 32.0f; // 0x42000000
        v2 = v2 * v0;
        v2 += v3;
        v2 = (int) v2;
        v6.mMinStripHeight = v2; // int
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v7);
        v2 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v2);
        v2 = result;
        v6.mTouchSlop = v2; // int
        // virtual: androidx.viewpager.widget.PagerTabStrip.getPaddingLeft -> int
        result = androidx.viewpager.widget.PagerTabStrip.getPaddingLeft(v6);
        v2 = result;
        // virtual: androidx.viewpager.widget.PagerTabStrip.getPaddingTop -> int
        result = androidx.viewpager.widget.PagerTabStrip.getPaddingTop(v6);
        v3 = result;
        // virtual: androidx.viewpager.widget.PagerTabStrip.getPaddingRight -> int
        result = androidx.viewpager.widget.PagerTabStrip.getPaddingRight(v6);
        v4 = result;
        // virtual: androidx.viewpager.widget.PagerTabStrip.getPaddingBottom -> int
        result = androidx.viewpager.widget.PagerTabStrip.getPaddingBottom(v6);
        v5 = result;
        androidx.viewpager.widget.PagerTabStrip.setPadding(v6, v2, v3, v4, v5);
        // virtual: androidx.viewpager.widget.PagerTabStrip.getTextSpacing -> int
        result = androidx.viewpager.widget.PagerTabStrip.getTextSpacing(v6);
        v2 = result;
        androidx.viewpager.widget.PagerTabStrip.setTextSpacing(v6, v2);
        androidx.viewpager.widget.PagerTabStrip.setWillNotDraw(v6, v1);
        v1 = v6.mPrevText; // android.widget.TextView
        v2 = 1;
        android.widget.TextView.setFocusable(v1, v2);
        v1 = v6.mPrevText; // android.widget.TextView
        v3 = new androidx.viewpager.widget.PagerTabStrip$1();
        v3 = /* new androidx.viewpager.widget.PagerTabStrip$1(v6); */ androidx.viewpager.widget.PagerTabStrip$1.<init>(v3, v6);
        android.widget.TextView.setOnClickListener(v1, v3);
        v1 = v6.mNextText; // android.widget.TextView
        android.widget.TextView.setFocusable(v1, v2);
        v1 = v6.mNextText; // android.widget.TextView
        v3 = new androidx.viewpager.widget.PagerTabStrip$2();
        v3 = /* new androidx.viewpager.widget.PagerTabStrip$2(v6); */ androidx.viewpager.widget.PagerTabStrip$2.<init>(v3, v6);
        android.widget.TextView.setOnClickListener(v1, v3);
        // virtual: androidx.viewpager.widget.PagerTabStrip.getBackground -> android.graphics.drawable.Drawable
        result = androidx.viewpager.widget.PagerTabStrip.getBackground(v6);
        v1 = result;
        if (v1 != null) goto L_0160;
        v6.mDrawFullUnderline = v2; // boolean
        return;
    }

    public void method_36397() {
        v1 = this;
        v0 = v1.mDrawFullUnderline; // boolean
        return v0;
    }

     void method_36399() {
        v2 = this;
        // super: androidx.viewpager.widget.PagerTitleStrip.getMinHeight -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getMinHeight(v2);
        v0 = result;
        v1 = v2.mMinStripHeight; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_36404() {
        v1 = this;
        v0 = v1.mIndicatorColor; // int
        return v0;
    }

    protected void method_36409() {
        v16 = this;
        v17 = v22;
        v0 = v16;
        androidx.viewpager.widget.PagerTitleStrip.onDraw(v16, v17);
        result = androidx.viewpager.widget.PagerTabStrip.getHeight(v16); // int
        v1 = result;
        v2 = v1;
        v3 = v0.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getLeft -> int
        result = android.widget.TextView.getLeft(v3);
        v3 = result;
        v4 = v0.mTabPadding; // int
        v3 -= v4;
        v4 = v0.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getRight -> int
        result = android.widget.TextView.getRight(v4);
        v4 = result;
        v5 = v0.mTabPadding; // int
        v4 += v5;
        v5 = v0.mIndicatorHeight; // int
        v5 = v2 - v5;
        v6 = v0.mTabPaint; // android.graphics.Paint
        v7 = v0.mTabAlpha; // int
        v7 = v7 << 24;
        v8 = v0.mIndicatorColor; // int
        v9 = 16777215;
        v8 &= v9;
        v7 |= v8;
        android.graphics.Paint.setColor(v6, v7);
        v11 = (float) v3;
        v12 = (float) v5;
        v13 = (float) v4;
        v14 = (float) v2;
        v15 = v0.mTabPaint; // android.graphics.Paint
        v10 = v17;
        android.graphics.Canvas.drawRect(v10, v11, v12, v13, v14, v15);
        v6 = v0.mDrawFullUnderline; // boolean
        if (v6 == null) goto L_00d4;
        v6 = v0.mTabPaint; // android.graphics.Paint
        v7 = -1.7014118346046923e+38f; // 0xff000000
        v8 = v0.mIndicatorColor; // int
        v8 &= v9;
        v7 |= v8;
        android.graphics.Paint.setColor(v6, v7);
        result = androidx.viewpager.widget.PagerTabStrip.getPaddingLeft(v16); // int
        v6 = result;
        v8 = (float) v6;
        v6 = v0.mFullUnderlineHeight; // int
        v6 = v1 - v6;
        v9 = (float) v6;
        result = androidx.viewpager.widget.PagerTabStrip.getWidth(v16); // int
        v6 = result;
        result = androidx.viewpager.widget.PagerTabStrip.getPaddingRight(v16); // int
        v7 = result;
        v6 -= v7;
        v10 = (float) v6;
        v11 = (float) v1;
        v12 = v0.mTabPaint; // android.graphics.Paint
        v7 = v17;
        android.graphics.Canvas.drawRect(v7, v8, v9, v10, v11, v12);
        return;
    }

    public void method_36410() {
        v6 = this;
        v7 = v12;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0020;
        v2 = v6.mIgnoreTap; // boolean
        if (v2 == null) goto L_0020;
        return v1;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v2 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v3 = result;
        v4 = 1;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00f6;
        v1 = v6.mInitialMotionX; // float
        v1 = v2 - v1;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v1);
        v1 = result;
        v5 = v6.mTouchSlop; // int
        v5 = (float) v5;
        v1 = cmpl-float(v1, v5);
        if (v1 > 0) goto L_0076;
        v1 = v6.mInitialMotionY; // float
        v1 = v3 - v1;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v1);
        v1 = result;
        v5 = v6.mTouchSlop; // int
        v5 = (float) v5;
        v1 = cmpl-float(v1, v5);
        if (v1 <= 0) goto L_00f6;
        v6.mIgnoreTap = v4; // boolean
        goto L_00f6;
        v1 = v6.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getLeft -> int
        result = android.widget.TextView.getLeft(v1);
        v1 = result;
        v5 = v6.mTabPadding; // int
        v1 -= v5;
        v1 = (float) v1;
        v1 = cmpg-float(v2, v1);
        if (v1 >= 0) goto L_00b2;
        v1 = v6.mPager; // androidx.viewpager.widget.ViewPager
        v5 = v6.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v5);
        v5 = result;
        v5 -= v4;
        androidx.viewpager.widget.ViewPager.setCurrentItem(v1, v5);
        goto L_00f6;
        v1 = v6.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getRight -> int
        result = android.widget.TextView.getRight(v1);
        v1 = result;
        v5 = v6.mTabPadding; // int
        v1 += v5;
        v1 = (float) v1;
        v1 = cmpl-float(v2, v1);
        if (v1 <= 0) goto L_00f6;
        v1 = v6.mPager; // androidx.viewpager.widget.ViewPager
        v5 = v6.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v5);
        v5 = result;
        v5 += v4;
        androidx.viewpager.widget.ViewPager.setCurrentItem(v1, v5);
        goto L_00f6;
        v6.mInitialMotionX = v2; // float
        v6.mInitialMotionY = v3; // float
        v6.mIgnoreTap = v1; // boolean
        return v4;
        v0 = v0;
        v0.availMem = v0; // long
        // filled-new-array/range byte()
    }

    public void method_36411() {
        v1 = this;
        v2 = v7;
        androidx.viewpager.widget.PagerTitleStrip.setBackgroundColor(v1, v2);
        v0 = v1.mDrawFullUnderlineSet; // boolean
        if (v0 != null) goto L_002a;
        v0 = -1.7014118346046923e+38f; // 0xff000000
        v0 &= v2;
        if (v0 != null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        v1.mDrawFullUnderline = v0; // boolean
        return;
    }

    public void method_36412() {
        v1 = this;
        v2 = v7;
        androidx.viewpager.widget.PagerTitleStrip.setBackgroundDrawable(v1, v2);
        v0 = v1.mDrawFullUnderlineSet; // boolean
        if (v0 != null) goto L_0024;
        if (v2 != null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        v1.mDrawFullUnderline = v0; // boolean
        return;
    }

    public void method_36413() {
        v1 = this;
        v2 = v7;
        androidx.viewpager.widget.PagerTitleStrip.setBackgroundResource(v1, v2);
        v0 = v1.mDrawFullUnderlineSet; // boolean
        if (v0 != null) goto L_0024;
        if (v2 != null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        v1.mDrawFullUnderline = v0; // boolean
        return;
    }

    public void method_36414() {
        v1 = this;
        v2 = v7;
        v1.mDrawFullUnderline = v2; // boolean
        v0 = 1;
        v1.mDrawFullUnderlineSet = v0; // boolean
        androidx.viewpager.widget.PagerTabStrip.invalidate(v1);
        return;
    }

    public void method_36415() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mMinPaddingBottom; // int
        if (v5 >= v0) goto L_0020;
        v5 = v1.mMinPaddingBottom; // int
        androidx.viewpager.widget.PagerTitleStrip.setPadding(v1, v2, v3, v4, v5);
        return;
    }

    public void method_36416() {
        v1 = this;
        v2 = v7;
        v1.mIndicatorColor = v2; // int
        v0 = v1.mTabPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v0, v2);
        androidx.viewpager.widget.PagerTabStrip.invalidate(v1);
        return;
    }

    public void method_36417() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.viewpager.widget.PagerTabStrip.getContext -> android.content.Context
        result = androidx.viewpager.widget.PagerTabStrip.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v2);
        v0 = result;
        androidx.viewpager.widget.PagerTabStrip.setTabIndicatorColor(v1, v0);
        return;
    }

    public void method_36418() {
        v1 = this;
        v2 = v7;
        v0 = v1.mMinTextSpacing; // int
        if (v2 >= v0) goto L_0014;
        v2 = v1.mMinTextSpacing; // int
        androidx.viewpager.widget.PagerTitleStrip.setTextSpacing(v1, v2);
        return;
    }

     void method_36420() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v7.mTempRect; // android.graphics.Rect
        // virtual: androidx.viewpager.widget.PagerTabStrip.getHeight -> int
        result = androidx.viewpager.widget.PagerTabStrip.getHeight(v7);
        v1 = result;
        v2 = v7.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getLeft -> int
        result = android.widget.TextView.getLeft(v2);
        v2 = result;
        v3 = v7.mTabPadding; // int
        v2 -= v3;
        v3 = v7.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getRight -> int
        result = android.widget.TextView.getRight(v3);
        v3 = result;
        v4 = v7.mTabPadding; // int
        v3 += v4;
        v4 = v7.mIndicatorHeight; // int
        v4 = v1 - v4;
        android.graphics.Rect.set(v0, v2, v4, v3, v1);
        androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(v7, v8, v9, v10);
        v5 = 0.5f; // 0x3f000000
        v5 = v9 - v5;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = 2.0f; // 0x40000000
        v5 = v5 * v6;
        v6 = 255.0f; // 0x437f0000
        v5 = v5 * v6;
        v5 = (int) v5;
        v7.mTabAlpha = v5; // int
        v5 = v7.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getLeft -> int
        result = android.widget.TextView.getLeft(v5);
        v5 = result;
        v6 = v7.mTabPadding; // int
        v5 -= v6;
        v2 = v7.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getRight -> int
        result = android.widget.TextView.getRight(v2);
        v2 = result;
        v6 = v7.mTabPadding; // int
        v2 += v6;
        android.graphics.Rect.union(v0, v5, v4, v2, v1);
        androidx.viewpager.widget.PagerTabStrip.invalidate(v7, v0);
        return;
    }

}
