package androidx.viewpager.widget;

// Decompiled from: Landroidx/viewpager/widget/PagerTitleStrip;
public class PagerTitleStrip extends android.view.ViewGroup {

    // --- Static Fields ---
    private static final int[] ATTRS;
    private static final float SIDE_ALPHA;
    private static final int[] TEXT_ATTRS;
    private static final int TEXT_SPACING;

    // --- Instance Fields ---
     android.widget.TextView mCurrText;
    private int mGravity;
    private int mLastKnownCurrentPage;
     float mLastKnownPositionOffset;
     android.widget.TextView mNextText;
    private int mNonPrimaryAlpha;
    private final androidx.viewpager.widget.PagerTitleStrip$PageListener mPageListener;
     androidx.viewpager.widget.ViewPager mPager;
     android.widget.TextView mPrevText;
    private int mScaledTextSpacing;
     int mTextColor;
    private boolean mUpdatingPositions;
    private boolean mUpdatingText;
    private java.lang.ref.WeakReference mWatchingAdapter;

    static {
        v0 = 4;
        v0 = new int[v0];
        // fill-array-data v0
        androidx.viewpager.widget.PagerTitleStrip.ATTRS = v0; // static int[]
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843660;
        v0[v0] = v2;
        androidx.viewpager.widget.PagerTitleStrip.TEXT_ATTRS = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        if (v0 < v0) goto L_0232;
        v0 = v1 & v1;
        v0 = v1 << v1;
        v0 = v1 % v1;
    }

    public void PagerTitleStrip(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.viewpager.widget.PagerTitleStrip(v2, v0); */ androidx.viewpager.widget.PagerTitleStrip.<init>(v1, v2, v0);
        return;
    }

    public void PagerTitleStrip(android.content.Context p0, android.util.AttributeSet p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v6 = /* new android.view.ViewGroup(v7, v8); */ android.view.ViewGroup.<init>(v6, v7, v8);
        v0 = -1;
        v6.mLastKnownCurrentPage = v0; // int
        v0 = -1.0f; // 0xbf800000
        v6.mLastKnownPositionOffset = v0; // float
        v0 = new androidx.viewpager.widget.PagerTitleStrip$PageListener();
        v0 = /* new androidx.viewpager.widget.PagerTitleStrip$PageListener(v6); */ androidx.viewpager.widget.PagerTitleStrip$PageListener.<init>(v0, v6);
        v6.mPageListener = v0; // androidx.viewpager.widget.PagerTitleStrip$PageListener
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        v6.mPrevText = v0; // android.widget.TextView
        androidx.viewpager.widget.PagerTitleStrip.addView(v6, v0);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        v6.mCurrText = v0; // android.widget.TextView
        androidx.viewpager.widget.PagerTitleStrip.addView(v6, v0);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        v6.mNextText = v0; // android.widget.TextView
        androidx.viewpager.widget.PagerTitleStrip.addView(v6, v0);
        v0 = androidx.viewpager.widget.PagerTitleStrip.ATTRS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v0);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v1, v1);
        v2 = result;
        if (v2 == null) goto L_00a2;
        v3 = v6.mPrevText; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setTextAppearance(v3, v2);
        v3 = v6.mCurrText; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setTextAppearance(v3, v2);
        v3 = v6.mNextText; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setTextAppearance(v3, v2);
        v3 = 1;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v3, v1);
        v3 = result;
        if (v3 == null) goto L_00b8;
        v4 = (float) v3;
        androidx.viewpager.widget.PagerTitleStrip.setTextSize(v6, v1, v4);
        v4 = 2;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v4);
        v5 = result;
        if (v5 == null) goto L_00ec;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v0, v4, v1);
        v4 = result;
        v5 = v6.mPrevText; // android.widget.TextView
        android.widget.TextView.setTextColor(v5, v4);
        v5 = v6.mCurrText; // android.widget.TextView
        android.widget.TextView.setTextColor(v5, v4);
        v5 = v6.mNextText; // android.widget.TextView
        android.widget.TextView.setTextColor(v5, v4);
        v4 = 3;
        v5 = 80;
        // virtual: android.content.res.TypedArray.getInteger -> int
        result = android.content.res.TypedArray.getInteger(v0, v4, v5);
        v4 = result;
        v6.mGravity = v4; // int
        android.content.res.TypedArray.recycle(v0);
        v4 = v6.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getTextColors -> android.content.res.ColorStateList
        result = android.widget.TextView.getTextColors(v4);
        v4 = result;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v4);
        v4 = result;
        v6.mTextColor = v4; // int
        v4 = 1058642330;
        androidx.viewpager.widget.PagerTitleStrip.setNonPrimaryAlpha(v6, v4);
        v4 = v6.mPrevText; // android.widget.TextView
        v5 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        android.widget.TextView.setEllipsize(v4, v5);
        v4 = v6.mCurrText; // android.widget.TextView
        v5 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        android.widget.TextView.setEllipsize(v4, v5);
        v4 = v6.mNextText; // android.widget.TextView
        v5 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        android.widget.TextView.setEllipsize(v4, v5);
        v4 = 0;
        if (v2 == null) goto L_0172;
        v5 = androidx.viewpager.widget.PagerTitleStrip.TEXT_ATTRS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v2, v5);
        v5 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v5, v1, v1);
        v4 = result;
        android.content.res.TypedArray.recycle(v5);
        if (v4 == null) goto L_0196;
        v1 = v6.mPrevText; // android.widget.TextView
        androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(v1);
        v1 = v6.mCurrText; // android.widget.TextView
        androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(v1);
        v1 = v6.mNextText; // android.widget.TextView
        androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(v1);
        goto L_01b4;
        v1 = v6.mPrevText; // android.widget.TextView
        android.widget.TextView.setSingleLine(v1);
        v1 = v6.mCurrText; // android.widget.TextView
        android.widget.TextView.setSingleLine(v1);
        v1 = v6.mNextText; // android.widget.TextView
        android.widget.TextView.setSingleLine(v1);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v7);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v1 = v1.density; // float
        v5 = 16.0f; // 0x41800000
        v5 = v5 * v1;
        v5 = (int) v5;
        v6.mScaledTextSpacing = v5; // int
        return;
    }

    private static void setSingleLineAllCaps(android.widget.TextView p0) {
        v2 = p0;
        v0 = new androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform();
        // virtual: android.widget.TextView.getContext -> android.content.Context
        result = android.widget.TextView.getContext(v2);
        v1 = result;
        v0 = /* new androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform(v1); */ androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform.<init>(v0, v1);
        android.widget.TextView.setTransformationMethod(v2, v0);
        return;
    }

     void method_36499() {
        v2 = this;
        v0 = 0;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getBackground -> android.graphics.drawable.Drawable
        result = androidx.viewpager.widget.PagerTitleStrip.getBackground(v2);
        v1 = result;
        if (v1 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v1);
        v0 = result;
        return v0;
    }

    public void method_36505() {
        v1 = this;
        v0 = v1.mScaledTextSpacing; // int
        return v0;
    }

    protected void method_36507() {
        v4 = this;
        android.view.ViewGroup.onAttachedToWindow(v4);
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getParent -> android.view.ViewParent
        result = androidx.viewpager.widget.PagerTitleStrip.getParent(v4);
        v0 = result;
        v1 = (v0 instanceof androidx.viewpager.widget.ViewPager) ? 1 : 0;
        if (v1 == null) goto L_0060;
        v1 = v0;
        v1 = (androidx.viewpager.widget.ViewPager) v0;
        // virtual: androidx.viewpager.widget.ViewPager.getAdapter -> androidx.viewpager.widget.PagerAdapter
        result = androidx.viewpager.widget.ViewPager.getAdapter(v1);
        v2 = result;
        v3 = v4.mPageListener; // androidx.viewpager.widget.PagerTitleStrip$PageListener
        // virtual: androidx.viewpager.widget.ViewPager.setInternalPageChangeListener -> androidx.viewpager.widget.ViewPager$OnPageChangeListener
        result = androidx.viewpager.widget.ViewPager.setInternalPageChangeListener(v1, v3);
        v3 = v4.mPageListener; // androidx.viewpager.widget.PagerTitleStrip$PageListener
        androidx.viewpager.widget.ViewPager.addOnAdapterChangeListener(v1, v3);
        v4.mPager = v1; // androidx.viewpager.widget.ViewPager
        v3 = v4.mWatchingAdapter; // java.lang.ref.WeakReference
        if (v3 == null) goto L_0056;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v3);
        v3 = result;
        v3 = (androidx.viewpager.widget.PagerAdapter) v0;
        goto L_0058;
        v3 = 0;
        androidx.viewpager.widget.PagerTitleStrip.updateAdapter(v4, v3, v2);
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "PagerTitleStrip must be a direct child of a ViewPager.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    protected void method_36508() {
        v3 = this;
        android.view.ViewGroup.onDetachedFromWindow(v3);
        v0 = v3.mPager; // androidx.viewpager.widget.ViewPager
        if (v0 == null) goto L_003e;
        // virtual: androidx.viewpager.widget.ViewPager.getAdapter -> androidx.viewpager.widget.PagerAdapter
        result = androidx.viewpager.widget.ViewPager.getAdapter(v0);
        v0 = result;
        v1 = 0;
        androidx.viewpager.widget.PagerTitleStrip.updateAdapter(v3, v0, v1);
        v0 = v3.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.setInternalPageChangeListener -> androidx.viewpager.widget.ViewPager$OnPageChangeListener
        result = androidx.viewpager.widget.ViewPager.setInternalPageChangeListener(v0, v1);
        v0 = v3.mPager; // androidx.viewpager.widget.ViewPager
        v2 = v3.mPageListener; // androidx.viewpager.widget.PagerTitleStrip$PageListener
        androidx.viewpager.widget.ViewPager.removeOnAdapterChangeListener(v0, v2);
        v3.mPager = v1; // androidx.viewpager.widget.ViewPager
        return;
    }

    protected void method_36510() {
        v3 = this;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v0 = v3.mPager; // androidx.viewpager.widget.ViewPager
        if (v0 == null) goto L_003e;
        v0 = v3.mLastKnownPositionOffset; // float
        v1 = 0;
        v2 = cmpl-float(v0, v1);
        if (v2 < 0) goto L_0030;
        goto L_0032;
        v0 = 0;
        v1 = v3.mLastKnownCurrentPage; // int
        v2 = 1;
        androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(v3, v1, v0, v2);
        return;
    }

    protected void method_36511() {
        v10 = this;
        v11 = v17;
        v12 = v18;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v11);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        if (v0 != v1) goto L_00cc;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getPaddingTop -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingTop(v10);
        v2 = result;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getPaddingBottom -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingBottom(v10);
        v3 = result;
        v2 += v3;
        v3 = -2;
        // static: androidx.viewpager.widget.PagerTitleStrip.getChildMeasureSpec -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getChildMeasureSpec(v12, v2, v3);
        v4 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v11);
        v5 = result;
        v6 = (float) v5;
        v7 = 1045220557;
        v6 = v6 * v7;
        v6 = (int) v6;
        // static: androidx.viewpager.widget.PagerTitleStrip.getChildMeasureSpec -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getChildMeasureSpec(v11, v6, v3);
        v3 = result;
        v7 = v10.mPrevText; // android.widget.TextView
        android.widget.TextView.measure(v7, v3, v4);
        v7 = v10.mCurrText; // android.widget.TextView
        android.widget.TextView.measure(v7, v3, v4);
        v7 = v10.mNextText; // android.widget.TextView
        android.widget.TextView.measure(v7, v3, v4);
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v12);
        v7 = result;
        if (v7 != v1) goto L_008a;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v12);
        v1 = result;
        goto L_00ac;
        v1 = v10.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v1);
        v1 = result;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getMinHeight -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getMinHeight(v10);
        v8 = result;
        v9 = v1 + v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v9);
        v9 = result;
        v1 = v9;
        v8 = v10.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredState -> int
        result = android.widget.TextView.getMeasuredState(v8);
        v8 = result;
        v9 = v8 << 16;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v1, v12, v9);
        v9 = result;
        androidx.viewpager.widget.PagerTitleStrip.setMeasuredDimension(v10, v5, v9);
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "Must measure with an exact width";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public void method_36512() {
        v1 = this;
        v0 = v1.mUpdatingText; // boolean
        if (v0 != null) goto L_0012;
        android.view.ViewGroup.requestLayout(v1);
        return;
    }

    public void method_36516() {
        v0 = this;
        v1 = v6;
        v0.mGravity = v1; // int
        androidx.viewpager.widget.PagerTitleStrip.requestLayout(v0);
        return;
    }

    public void method_36518() {
        v3 = this;
        v4 = v9;
        v0 = 255.0f; // 0x437f0000
        v0 = v0 * v4;
        v0 = (int) v0;
        v0 = v0 & 255;
        v3.mNonPrimaryAlpha = v0; // int
        v0 = v0 << 24;
        v1 = v3.mTextColor; // int
        v2 = 16777215;
        v1 &= v2;
        v0 |= v1;
        v1 = v3.mPrevText; // android.widget.TextView
        android.widget.TextView.setTextColor(v1, v0);
        v1 = v3.mNextText; // android.widget.TextView
        android.widget.TextView.setTextColor(v1, v0);
        return;
    }

    public void method_36521() {
        v3 = this;
        v4 = v9;
        v3.mTextColor = v4; // int
        v0 = v3.mCurrText; // android.widget.TextView
        android.widget.TextView.setTextColor(v0, v4);
        v0 = v3.mNonPrimaryAlpha; // int
        v0 = v0 << 24;
        v1 = v3.mTextColor; // int
        v2 = 16777215;
        v1 &= v2;
        v0 |= v1;
        v1 = v3.mPrevText; // android.widget.TextView
        android.widget.TextView.setTextColor(v1, v0);
        v1 = v3.mNextText; // android.widget.TextView
        android.widget.TextView.setTextColor(v1, v0);
        return;
    }

    public void method_36522() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mPrevText; // android.widget.TextView
        android.widget.TextView.setTextSize(v0, v2, v3);
        v0 = v1.mCurrText; // android.widget.TextView
        android.widget.TextView.setTextSize(v0, v2, v3);
        v0 = v1.mNextText; // android.widget.TextView
        android.widget.TextView.setTextSize(v0, v2, v3);
        return;
    }

    public void method_36523() {
        v0 = this;
        v1 = v6;
        v0.mScaledTextSpacing = v1; // int
        androidx.viewpager.widget.PagerTitleStrip.requestLayout(v0);
        return;
    }

     void method_36524() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v3 == null) goto L_0020;
        v0 = v2.mPageListener; // androidx.viewpager.widget.PagerTitleStrip$PageListener
        androidx.viewpager.widget.PagerAdapter.unregisterDataSetObserver(v3, v0);
        v0 = 0;
        v2.mWatchingAdapter = v0; // java.lang.ref.WeakReference
        if (v4 == null) goto L_003c;
        v0 = v2.mPageListener; // androidx.viewpager.widget.PagerTitleStrip$PageListener
        androidx.viewpager.widget.PagerAdapter.registerDataSetObserver(v4, v0);
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v4); */ java.lang.ref.WeakReference.<init>(v0, v4);
        v2.mWatchingAdapter = v0; // java.lang.ref.WeakReference
        v0 = v2.mPager; // androidx.viewpager.widget.ViewPager
        if (v0 == null) goto L_0066;
        v1 = -1;
        v2.mLastKnownCurrentPage = v1; // int
        v1 = -1.0f; // 0xbf800000
        v2.mLastKnownPositionOffset = v1; // float
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v0);
        v0 = result;
        androidx.viewpager.widget.PagerTitleStrip.updateText(v2, v0, v4);
        androidx.viewpager.widget.PagerTitleStrip.requestLayout(v2);
        return;
    }

     void method_36525() {
        v10 = this;
        v11 = v17;
        v12 = v18;
        v0 = 0;
        if (v12 == null) goto L_001c;
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v12);
        v1 = result;
        goto L_001e;
        v1 = 0;
        v2 = 1;
        v10.mUpdatingText = v2; // boolean
        v3 = 0;
        if (v11 < v2) goto L_003a;
        if (v12 == null) goto L_003a;
        v2 = v11 + -1;
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageTitle -> java.lang.CharSequence
        result = androidx.viewpager.widget.PagerAdapter.getPageTitle(v12, v2);
        v3 = result;
        v2 = v10.mPrevText; // android.widget.TextView
        android.widget.TextView.setText(v2, v3);
        v2 = v10.mCurrText; // android.widget.TextView
        if (v12 == null) goto L_005a;
        if (v11 >= v1) goto L_005a;
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageTitle -> java.lang.CharSequence
        result = androidx.viewpager.widget.PagerAdapter.getPageTitle(v12, v11);
        v4 = result;
        goto L_005c;
        v4 = 0;
        android.widget.TextView.setText(v2, v4);
        v2 = 0;
        v3 = v11 + 1;
        if (v3 >= v1) goto L_007c;
        if (v12 == null) goto L_007c;
        v3 = v11 + 1;
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageTitle -> java.lang.CharSequence
        result = androidx.viewpager.widget.PagerAdapter.getPageTitle(v12, v3);
        v2 = result;
        v3 = v10.mNextText; // android.widget.TextView
        android.widget.TextView.setText(v3, v2);
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getWidth -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getWidth(v10);
        v3 = result;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getPaddingLeft -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingLeft(v10);
        v4 = result;
        v3 -= v4;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getPaddingRight -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingRight(v10);
        v4 = result;
        v3 -= v4;
        v4 = (float) v3;
        v5 = 1061997773;
        v4 = v4 * v5;
        v4 = (int) v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v4);
        v4 = result;
        v5 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v5);
        v6 = result;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getHeight -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getHeight(v10);
        v7 = result;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getPaddingTop -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingTop(v10);
        v8 = result;
        v7 -= v8;
        // virtual: androidx.viewpager.widget.PagerTitleStrip.getPaddingBottom -> int
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingBottom(v10);
        v8 = result;
        v7 -= v8;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v7);
        v8 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v5);
        v5 = result;
        v9 = v10.mPrevText; // android.widget.TextView
        android.widget.TextView.measure(v9, v6, v5);
        v9 = v10.mCurrText; // android.widget.TextView
        android.widget.TextView.measure(v9, v6, v5);
        v9 = v10.mNextText; // android.widget.TextView
        android.widget.TextView.measure(v9, v6, v5);
        v10.mLastKnownCurrentPage = v11; // int
        v9 = v10.mUpdatingPositions; // boolean
        if (v9 != null) goto L_0124;
        v9 = v10.mLastKnownPositionOffset; // float
        androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(v10, v11, v9, v0);
        v10.mUpdatingText = v0; // boolean
        return;
    }

     void method_36526() {
        v17 = this;
        v18 = v25;
        v19 = v26;
        v20 = v27;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v0.mLastKnownCurrentPage; // int
        if (v1 == v3) goto L_0038;
        v3 = v0.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getAdapter -> androidx.viewpager.widget.PagerAdapter
        result = androidx.viewpager.widget.ViewPager.getAdapter(v3);
        v3 = result;
        androidx.viewpager.widget.PagerTitleStrip.updateText(v0, v1, v3);
        goto L_004a;
        if (v20 != null) goto L_004a;
        v1 = v0.mLastKnownPositionOffset; // float
        v1 = cmpl-float(v2, v1);
        if (v1 != null) goto L_004a;
        return;
        v1 = 1;
        v0.mUpdatingPositions = v1; // boolean
        v1 = v0.mPrevText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v1);
        v1 = result;
        v3 = v0.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v3);
        v3 = result;
        v4 = v0.mNextText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v4);
        v4 = result;
        v5 = v3 / 2;
        result = androidx.viewpager.widget.PagerTitleStrip.getWidth(v17); // int
        v6 = result;
        result = androidx.viewpager.widget.PagerTitleStrip.getHeight(v17); // int
        v7 = result;
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingLeft(v17); // int
        v8 = result;
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingRight(v17); // int
        v9 = result;
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingTop(v17); // int
        v10 = result;
        result = androidx.viewpager.widget.PagerTitleStrip.getPaddingBottom(v17); // int
        v11 = result;
        v12 = v8 + v5;
        v13 = v9 + v5;
        v12 = v6 - v12;
        v12 -= v13;
        v14 = 0.5f; // 0x3f000000
        v14 += v2;
        v15 = 1.0f; // 0x3f800000
        v16 = cmpl-float(v14, v15);
        if (v16 <= 0) goto L_00ca;
        v14 -= v15;
        v13 = v6 - v13;
        v12 = (float) v12;
        v12 = v12 * v14;
        v12 = (int) v12;
        v13 -= v12;
        v13 -= v5;
        v3 += v13;
        v5 = v0.mPrevText; // android.widget.TextView
        // virtual: android.widget.TextView.getBaseline -> int
        result = android.widget.TextView.getBaseline(v5);
        v5 = result;
        v12 = v0.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getBaseline -> int
        result = android.widget.TextView.getBaseline(v12);
        v12 = result;
        v14 = v0.mNextText; // android.widget.TextView
        // virtual: android.widget.TextView.getBaseline -> int
        result = android.widget.TextView.getBaseline(v14);
        v14 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v12);
        v15 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v15, v14);
        v15 = result;
        v5 = v15 - v5;
        v12 = v15 - v12;
        v15 -= v14;
        v14 = v0.mPrevText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v14);
        v14 = result;
        v14 += v5;
        v2 = v0.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v2);
        v2 = result;
        v2 += v12;
        v18 = v4;
        v4 = v0.mNextText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v4);
        v4 = result;
        v4 += v15;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v2);
        v2 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v4);
        v2 = result;
        v4 = v0.mGravity; // int
        v4 = v4 & 112;
        switch (v4) { /* packed/sparse-switch */ }
        v5 += v10;
        v12 += v10;
        v7 = v10 + v15;
        goto L_018e;
        v7 -= v11;
        v7 -= v2;
        v5 += v7;
        v12 += v7;
        v7 += v15;
        goto L_018e;
        v7 -= v10;
        v7 -= v11;
        v7 -= v2;
        v7 = v7 / 2;
        v5 += v7;
        v12 += v7;
        v7 += v15;
        v2 = v0.mCurrText; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v2);
        v4 = result;
        v4 += v12;
        android.widget.TextView.layout(v2, v13, v12, v3, v4);
        v2 = v0.mScaledTextSpacing; // int
        v13 -= v2;
        v13 -= v1;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v8, v13);
        v2 = result;
        v4 = v0.mPrevText; // android.widget.TextView
        v1 += v2;
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v4);
        v8 = result;
        v8 += v5;
        android.widget.TextView.layout(v4, v2, v5, v1, v8);
        v6 -= v9;
        v6 = v6 - v18;
        v1 = v0.mScaledTextSpacing; // int
        v3 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v3);
        v1 = result;
        v2 = v0.mNextText; // android.widget.TextView
        v4 = v1 + v18;
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v2);
        v3 = result;
        v3 += v7;
        android.widget.TextView.layout(v2, v1, v7, v4, v3);
        v1 = v19;
        v0.mLastKnownPositionOffset = v1; // float
        v1 = 0;
        v0.mUpdatingPositions = v1; // boolean
        return;
        v0 = v16;
        v0[v0] = v0;
        return;
        v0 = v0;
    }

}

// --- Inner/Anonymous class: PagerTitleStrip$PageListener ---
// Decompiled from: Landroidx/viewpager/widget/PagerTitleStrip$PageListener;
 class PagerTitleStrip$PageListener extends android.database.DataSetObserver implements androidx.viewpager.widget.ViewPager$OnPageChangeListener, androidx.viewpager.widget.ViewPager$OnAdapterChangeListener {


    // --- Instance Fields ---
    private int mScrollState;
    final androidx.viewpager.widget.PagerTitleStrip this$0;

     void PageListener(androidx.viewpager.widget.PagerTitleStrip p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.viewpager.widget.PagerTitleStrip
        v0 = /* new android.database.DataSetObserver(); */ android.database.DataSetObserver.<init>(v0);
        return;
    }

    public void method_36449() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.this$0; // androidx.viewpager.widget.PagerTitleStrip
        androidx.viewpager.widget.PagerTitleStrip.updateAdapter(v0, v3, v4);
        return;
    }

    public void method_36450() {
        v4 = this;
        v0 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v1 = v0.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v1);
        v1 = result;
        v2 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v2 = v2.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getAdapter -> androidx.viewpager.widget.PagerAdapter
        result = androidx.viewpager.widget.ViewPager.getAdapter(v2);
        v2 = result;
        androidx.viewpager.widget.PagerTitleStrip.updateText(v0, v1, v2);
        v0 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v0 = v0.mLastKnownPositionOffset; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 < 0) goto L_0044;
        v0 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v1 = v0.mLastKnownPositionOffset; // float
        v0 = v1;
        v1 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v2 = v1.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v2);
        v2 = result;
        v3 = 1;
        androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(v1, v2, v0, v3);
        return;
    }

    public void method_36451() {
        v0 = this;
        v1 = v6;
        v0.mScrollState = v1; // int
        return;
    }

    public void method_36452() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = 0.5f; // 0x3f000000
        v0 = cmpl-float(v4, v0);
        if (v0 <= 0) goto L_0020;
        v3 = v3 + 1;
        v0 = v2.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v1 = 0;
        androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(v0, v3, v4, v1);
        return;
    }

    public void method_36453() {
        v4 = this;
        v5 = v10;
        v0 = v4.mScrollState; // int
        if (v0 != null) goto L_006a;
        v0 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v1 = v0.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v1);
        v1 = result;
        v2 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v2 = v2.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getAdapter -> androidx.viewpager.widget.PagerAdapter
        result = androidx.viewpager.widget.ViewPager.getAdapter(v2);
        v2 = result;
        androidx.viewpager.widget.PagerTitleStrip.updateText(v0, v1, v2);
        v0 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v0 = v0.mLastKnownPositionOffset; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 < 0) goto L_0050;
        v0 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v1 = v0.mLastKnownPositionOffset; // float
        v0 = v1;
        v1 = v4.this$0; // androidx.viewpager.widget.PagerTitleStrip
        v2 = v1.mPager; // androidx.viewpager.widget.ViewPager
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v2);
        v2 = result;
        v3 = 1;
        androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(v1, v2, v0, v3);
        return;
    }

}

// --- Inner/Anonymous class: PagerTitleStrip$SingleLineAllCapsTransform ---
// Decompiled from: Landroidx/viewpager/widget/PagerTitleStrip$SingleLineAllCapsTransform;
 class PagerTitleStrip$SingleLineAllCapsTransform extends android.text.method.SingleLineTransformationMethod {


    // --- Instance Fields ---
    private java.util.Locale mLocale;

     void SingleLineAllCapsTransform(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new android.text.method.SingleLineTransformationMethod(); */ android.text.method.SingleLineTransformationMethod.<init>(v1);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v0 = result;
        v0 = v0.locale; // java.util.Locale
        v1.mLocale = v0; // java.util.Locale
        return;
    }

    public void method_36461() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // super: android.text.method.SingleLineTransformationMethod.getTransformation -> java.lang.CharSequence
        result = android.text.method.SingleLineTransformationMethod.getTransformation(v2, v3, v4);
        v3 = result;
        if (v3 == null) goto L_002e;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v3);
        v0 = result;
        v1 = v2.mLocale; // java.util.Locale
        // virtual: java.lang.String.toUpperCase -> java.lang.String
        result = java.lang.String.toUpperCase(v0, v1);
        v0 = result;
        goto L_0030;
        v0 = 0;
        return v0;
    }

}
