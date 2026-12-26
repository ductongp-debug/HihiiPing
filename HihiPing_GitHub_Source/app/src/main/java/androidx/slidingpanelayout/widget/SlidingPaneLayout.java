package androidx.slidingpanelayout.widget;

// Decompiled from: Landroidx/slidingpanelayout/widget/SlidingPaneLayout;
public class SlidingPaneLayout extends android.view.ViewGroup {

    // --- Static Fields ---
    private static final int DEFAULT_FADE_COLOR;
    private static final int DEFAULT_OVERHANG_SIZE;
    private static final int MIN_FLING_VELOCITY;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private boolean mCanSlide;
    private int mCoveredFadeColor;
    private boolean mDisplayListReflectionLoaded;
    final androidx.customview.widget.ViewDragHelper mDragHelper;
    private boolean mFirstLayout;
    private java.lang.reflect.Method mGetDisplayList;
    private float mInitialMotionX;
    private float mInitialMotionY;
     boolean mIsUnableToDrag;
    private final int mOverhangSize;
    private androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener mPanelSlideListener;
    private int mParallaxBy;
    private float mParallaxOffset;
    final java.util.ArrayList mPostedRunnables;
     boolean mPreservedOpenState;
    private java.lang.reflect.Field mRecreateDisplayList;
    private android.graphics.drawable.Drawable mShadowDrawableLeft;
    private android.graphics.drawable.Drawable mShadowDrawableRight;
     float mSlideOffset;
     int mSlideRange;
     android.view.View mSlideableView;
    private int mSliderFadeColor;
    private final android.graphics.Rect mTmpRect;

    static {
        v0 = "SlidingPaneLayout";
        androidx.slidingpanelayout.widget.SlidingPaneLayout.TAG = v0; // static java.lang.String
        return;
    }

    public void SlidingPaneLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout(v2, v0); */ androidx.slidingpanelayout.widget.SlidingPaneLayout.<init>(v1, v2, v0);
        return;
    }

    public void SlidingPaneLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout(v2, v3, v0); */ androidx.slidingpanelayout.widget.SlidingPaneLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void SlidingPaneLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new android.view.ViewGroup(v5, v6, v7); */ android.view.ViewGroup.<init>(v4, v5, v6, v7);
        v0 = -858993460;
        v4.mSliderFadeColor = v0; // int
        v0 = 1;
        v4.mFirstLayout = v0; // boolean
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v4.mTmpRect = v1; // android.graphics.Rect
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v4.mPostedRunnables = v1; // java.util.ArrayList
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v1 = v1.density; // float
        v2 = 32.0f; // 0x42000000
        v2 = v2 * v1;
        v3 = 0.5f; // 0x3f000000
        v2 += v3;
        v2 = (int) v2;
        v4.mOverhangSize = v2; // int
        v2 = 0;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setWillNotDraw(v4, v2);
        v2 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate();
        v2 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate(v4); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate.<init>(v2, v4);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v4, v2);
        androidx.core.view.ViewCompat.setImportantForAccessibility(v4, v0);
        v0 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback();
        v0 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback(v4); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback.<init>(v0, v4);
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v4, v3, v0);
        v0 = result;
        v4.mDragHelper = v0; // androidx.customview.widget.ViewDragHelper
        v2 = 400.0f; // 0x43c80000
        v2 = v2 * v1;
        androidx.customview.widget.ViewDragHelper.setMinVelocity(v0, v2);
        return;
    }

    private boolean closePane(android.view.View p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mFirstLayout; // boolean
        v1 = 0;
        if (v0 != null) goto L_0028;
        v0 = 0;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.smoothSlideTo -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.smoothSlideTo(v2, v0, v4);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_0028;
        return v1;
        v2.mPreservedOpenState = v1; // boolean
        v0 = 1;
        return v0;
    }

    private void dimChildView(android.view.View p0, float p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v0 = result;
        v0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v1 = 0;
        v1 = cmpl-float(v9, v1);
        if (v1 <= 0) goto L_0098;
        if (v10 == null) goto L_0098;
        v1 = -1.7014118346046923e+38f; // 0xff000000
        v1 &= v10;
        v1 = v1 >>> 24;
        v2 = (float) v1;
        v2 = v2 * v9;
        v2 = (int) v2;
        v3 = v2 << 24;
        v4 = 16777215;
        v4 &= v10;
        v3 |= v4;
        v4 = v0.dimPaint; // android.graphics.Paint
        if (v4 != null) goto L_0060;
        v4 = new android.graphics.Paint();
        v4 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v4);
        v0.dimPaint = v4; // android.graphics.Paint
        v4 = v0.dimPaint; // android.graphics.Paint
        v5 = new android.graphics.PorterDuffColorFilter();
        v6 = android.graphics.PorterDuff$Mode.SRC_OVER; // static android.graphics.PorterDuff$Mode
        v5 = /* new android.graphics.PorterDuffColorFilter(v3, v6); */ android.graphics.PorterDuffColorFilter.<init>(v5, v3, v6);
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v4, v5);
        // virtual: android.view.View.getLayerType -> int
        result = android.view.View.getLayerType(v8);
        v4 = result;
        v5 = 2;
        if (v4 == v5) goto L_0090;
        v4 = v0.dimPaint; // android.graphics.Paint
        android.view.View.setLayerType(v8, v5, v4);
        androidx.slidingpanelayout.widget.SlidingPaneLayout.invalidateChildRegion(v7, v8);
        goto L_00d4;
        // virtual: android.view.View.getLayerType -> int
        result = android.view.View.getLayerType(v8);
        v1 = result;
        if (v1 == null) goto L_00d4;
        v1 = v0.dimPaint; // android.graphics.Paint
        if (v1 == null) goto L_00b8;
        v1 = v0.dimPaint; // android.graphics.Paint
        v2 = 0;
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v1, v2);
        v1 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable();
        v1 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable(v7, v8); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable.<init>(v1, v7, v8);
        v2 = v7.mPostedRunnables; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        androidx.core.view.ViewCompat.postOnAnimation(v7, v1);
        goto L_00d6;
        return;
    }

    private boolean openPane(android.view.View p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mFirstLayout; // boolean
        if (v0 != null) goto L_002a;
        v0 = 1.0f; // 0x3f800000
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.smoothSlideTo -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.smoothSlideTo(v1, v0, v3);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v0 = 0;
        return v0;
        v0 = 1;
        v1.mPreservedOpenState = v0; // boolean
        return v0;
    }

    private void parallaxOtherViews(float p0) {
        v11 = this;
        v12 = p0;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v11);
        v0 = result;
        v1 = v11.mSlideableView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v1 = result;
        v1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v2 = v1.dimWhenOffset; // boolean
        if (v2 == null) goto L_003e;
        if (v0 == null) goto L_0032;
        v2 = v1.rightMargin; // int
        goto L_0036;
        v2 = v1.leftMargin; // int
        if (v2 > 0) goto L_003e;
        v2 = 1;
        goto L_0040;
        v2 = 0;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v11);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_00c0;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v11, v4);
        v5 = result;
        v6 = v11.mSlideableView; // android.view.View
        if (v5 != v6) goto L_0060;
        goto L_00ba;
        v6 = v11.mParallaxOffset; // float
        v7 = 1.0f; // 0x3f800000
        v6 = v7 - v6;
        v8 = v11.mParallaxBy; // int
        v9 = (float) v8;
        v6 = v6 * v9;
        v6 = (int) v6;
        v11.mParallaxOffset = v12; // float
        v9 = v7 - v12;
        v8 = (float) v8;
        v9 = v9 * v8;
        v8 = (int) v9;
        v9 = v6 - v8;
        if (v0 == null) goto L_0094;
        v10 = -v9;
        goto L_0096;
        v10 = v9;
        android.view.View.offsetLeftAndRight(v5, v10);
        if (v2 == null) goto L_00ba;
        v10 = v11.mParallaxOffset; // float
        if (v0 == null) goto L_00ac;
        v10 -= v7;
        goto L_00b0;
        v10 = v7 - v10;
        v7 = v11.mCoveredFadeColor; // int
        androidx.slidingpanelayout.widget.SlidingPaneLayout.dimChildView(v11, v5, v10, v7);
        v4 = v4 + 1;
        goto L_004a;
        return;
    }

    private static boolean viewIsOpaque(android.view.View p0) {
        v5 = p0;
        // virtual: android.view.View.isOpaque -> boolean
        result = android.view.View.isOpaque(v5);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0014;
        return v1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        v3 = 0;
        if (v0 < v2) goto L_0024;
        return v3;
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v5);
        v0 = result;
        if (v0 == null) goto L_0044;
        // virtual: android.graphics.drawable.Drawable.getOpacity -> int
        result = android.graphics.drawable.Drawable.getOpacity(v0);
        v2 = result;
        v4 = -1;
        if (v2 != v4) goto L_0040;
        goto L_0042;
        v1 = 0;
        return v1;
        return v3;
    }

    protected void method_33009() {
        v14 = this;
        v15 = v24;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v0 = v15;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        v2 = 1;
        if (v1 == null) goto L_00d0;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v15);
        v3 = result;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v15);
        v4 = result;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v1);
        v5 = result;
        v6 = v5 + -1;
        if (v6 < 0) goto L_00d0;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v6);
        v13 = result;
        v7 = v18 + v3;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v13);
        v8 = result;
        if (v7 < v8) goto L_00ca;
        v7 = v18 + v3;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v13);
        v8 = result;
        if (v7 >= v8) goto L_00ca;
        v7 = v19 + v4;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v13);
        v8 = result;
        if (v7 < v8) goto L_00ca;
        v7 = v19 + v4;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v13);
        v8 = result;
        if (v7 >= v8) goto L_00ca;
        v9 = 1;
        v7 = v18 + v3;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v13);
        v8 = result;
        v11 = v7 - v8;
        v7 = v19 + v4;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v13);
        v8 = result;
        v12 = v7 - v8;
        v7 = v14;
        v8 = v13;
        v10 = v17;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.canScroll(v7, v8, v9, v10, v11, v12); // boolean
        v7 = result;
        if (v7 == null) goto L_00ca;
        return v2;
        v6 = v6 + -1;
        goto L_0046;
        if (v16 == null) goto L_00fc;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v14);
        v1 = result;
        if (v1 == null) goto L_00e8;
        v1 = v17;
        v3 = v1;
        goto L_00ee;
        v1 = v17;
        v3 = -v1;
        // virtual: android.view.View.canScrollHorizontally -> boolean
        result = android.view.View.canScrollHorizontally(v15, v3);
        v3 = result;
        if (v3 == null) goto L_0100;
        goto L_0102;
        v1 = v17;
        v2 = 0;
        return v2;
    }

    public void method_33010() {
        v1 = this;
        v0 = v1.mCanSlide; // boolean
        return v0;
    }

    protected void method_33011() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0020;
        // super: android.view.ViewGroup.checkLayoutParams -> boolean
        result = android.view.ViewGroup.checkLayoutParams(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_33012() {
        v2 = this;
        v0 = v2.mSlideableView; // android.view.View
        v1 = 0;
        // direct: androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane(v2, v0, v1);
        v0 = result;
        return v0;
    }

    public void method_33014() {
        v2 = this;
        v0 = v2.mDragHelper; // androidx.customview.widget.ViewDragHelper
        v1 = 1;
        // virtual: androidx.customview.widget.ViewDragHelper.continueSettling -> boolean
        result = androidx.customview.widget.ViewDragHelper.continueSettling(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v2.mCanSlide; // boolean
        if (v0 != null) goto L_002a;
        v0 = v2.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.abort(v0);
        return;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v2);
        return;
    }

     void method_33016() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPanelSlideListener; // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        if (v0 == null) goto L_0016;
        androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener.onPanelClosed(v0, v2);
        v0 = 32;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.sendAccessibilityEvent(v1, v0);
        return;
    }

     void method_33017() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPanelSlideListener; // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        if (v0 == null) goto L_0016;
        androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener.onPanelOpened(v0, v2);
        v0 = 32;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.sendAccessibilityEvent(v1, v0);
        return;
    }

     void method_33018() {
        v2 = this;
        v3 = v8;
        v0 = v2.mPanelSlideListener; // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        if (v0 == null) goto L_001a;
        v1 = v2.mSlideOffset; // float
        androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener.onPanelSlide(v0, v3, v1);
        return;
    }

    public void method_33019() {
        v8 = this;
        v9 = v14;
        android.view.ViewGroup.draw(v8, v9);
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v8);
        v0 = result;
        if (v0 == null) goto L_0020;
        v1 = v8.mShadowDrawableRight; // android.graphics.drawable.Drawable
        goto L_0024;
        v1 = v8.mShadowDrawableLeft; // android.graphics.drawable.Drawable
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v8);
        v2 = result;
        v3 = 1;
        if (v2 <= v3) goto L_003c;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v8, v3);
        v2 = result;
        goto L_003e;
        v2 = 0;
        if (v2 == null) goto L_0094;
        if (v1 != null) goto L_0048;
        goto L_0094;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v3 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v2);
        v4 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v1);
        v5 = result;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v8);
        v6 = result;
        if (v6 == null) goto L_007a;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v2);
        v6 = result;
        v7 = v6 + v5;
        goto L_0086;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v7 = result;
        v6 = v7 - v5;
        android.graphics.drawable.Drawable.setBounds(v1, v6, v3, v7, v4);
        android.graphics.drawable.Drawable.draw(v1, v9);
        return;
        return;
    }

    protected void method_33020() {
        v5 = this;
        v6 = v14;
        v7 = v15;
        v8 = v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v0 = result;
        v0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v6);
        v1 = result;
        v2 = v5.mCanSlide; // boolean
        if (v2 == null) goto L_009e;
        v2 = v0.slideable; // boolean
        if (v2 != null) goto L_009e;
        v2 = v5.mSlideableView; // android.view.View
        if (v2 == null) goto L_009e;
        v2 = v5.mTmpRect; // android.graphics.Rect
        // virtual: android.graphics.Canvas.getClipBounds -> boolean
        result = android.graphics.Canvas.getClipBounds(v6, v2);
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v5);
        v2 = result;
        if (v2 == null) goto L_0074;
        v2 = v5.mTmpRect; // android.graphics.Rect
        v3 = v2.left; // int
        v4 = v5.mSlideableView; // android.view.View
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v4);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        v2.left = v3; // int
        goto L_0094;
        v2 = v5.mTmpRect; // android.graphics.Rect
        v3 = v2.right; // int
        v4 = v5.mSlideableView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v4 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        v2.right = v3; // int
        v2 = v5.mTmpRect; // android.graphics.Rect
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v6, v2);
        // super: android.view.ViewGroup.drawChild -> boolean
        result = android.view.ViewGroup.drawChild(v5, v6, v7, v8, v9);
        v2 = result;
        android.graphics.Canvas.restoreToCount(v6, v1);
        return v2;
    }

    protected void method_33021() {
        v1 = this;
        v0 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams();
        v0 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams(); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.<init>(v0);
        return v0;
    }

    public void method_33022() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams();
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getContext -> android.content.Context
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getContext(v2);
        v1 = result;
        v0 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams(v1, v3); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected void method_33023() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams(v1); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.<init>(v0, v1);
        goto L_002c;
        v0 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams();
        v0 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams(v3); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.<init>(v0, v3);
        return v0;
    }

    public void method_33027() {
        v1 = this;
        v0 = v1.mCoveredFadeColor; // int
        return v0;
    }

    public void method_33033() {
        v1 = this;
        v0 = v1.mParallaxBy; // int
        return v0;
    }

    public void method_33035() {
        v1 = this;
        v0 = v1.mSliderFadeColor; // int
        return v0;
    }

     void method_33038() {
        v6 = this;
        v7 = v12;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_002c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v0 = result;
        v0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v0 = v0.dimPaint; // android.graphics.Paint
        androidx.core.view.ViewCompat.setLayerPaint(v7, v0);
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_00e6;
        v0 = v6.mDisplayListReflectionLoaded; // boolean
        v1 = 0;
        v2 = 1;
        v3 = "SlidingPaneLayout";
        if (v0 != null) goto L_00a6;
        v0 = android.view.View.class;
        v4 = "getDisplayList";
        v5 = v1;
        v5 = (java.lang.Class[]) v0;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v4, v5);
        v0 = result;
        v6.mGetDisplayList = v0; // java.lang.reflect.Method
        goto L_0076;
        v0 = exception;
        v4 = "Couldn't fetch getDisplayList method; dimming won't work right.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v4, v0);
        v0 = android.view.View.class;
        v4 = "mRecreateDisplayList";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v4);
        v0 = result;
        v6.mRecreateDisplayList = v0; // java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v0, v2);
        goto L_00a2;
        v0 = exception;
        v4 = "Couldn't fetch mRecreateDisplayList field; dimming will be slow.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v4, v0);
        v6.mDisplayListReflectionLoaded = v2; // boolean
        v0 = v6.mGetDisplayList; // java.lang.reflect.Method
        if (v0 == null) goto L_00de;
        v0 = v6.mRecreateDisplayList; // java.lang.reflect.Field
        if (v0 != null) goto L_00b8;
        goto L_00de;
        java.lang.reflect.Field.setBoolean(v0, v7, v2);
        v0 = v6.mGetDisplayList; // java.lang.reflect.Method
        v1 = (java.lang.Object[]) v0;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v7, v1);
        goto L_00e6;
        v0 = exception;
        v1 = "Error refreshing display list state";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v1, v0);
        goto L_00e6;
        android.view.View.invalidate(v7);
        return;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v7);
        v0 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v1 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v7);
        v2 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v7);
        v3 = result;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v6, v0, v1, v2, v3);
        return;
    }

     void method_33039() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        if (v5 != null) goto L_0010;
        return v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v1 = result;
        v1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v2 = v4.mCanSlide; // boolean
        if (v2 == null) goto L_003c;
        v2 = v1.dimWhenOffset; // boolean
        if (v2 == null) goto L_003c;
        v2 = v4.mSlideOffset; // float
        v3 = 0;
        v2 = cmpl-float(v2, v3);
        if (v2 <= 0) goto L_003c;
        v0 = 1;
        return v0;
    }

     void method_33042() {
        v2 = this;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0014;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    public void method_33043() {
        v2 = this;
        v0 = v2.mCanSlide; // boolean
        if (v0 == null) goto L_0022;
        v0 = v2.mSlideOffset; // float
        v1 = 1.0f; // 0x3f800000
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_001e;
        goto L_0022;
        v0 = 0;
        goto L_0024;
        v0 = 1;
        return v0;
    }

    public void method_33044() {
        v1 = this;
        v0 = v1.mCanSlide; // boolean
        return v0;
    }

    protected void method_33045() {
        v1 = this;
        android.view.ViewGroup.onAttachedToWindow(v1);
        v0 = 1;
        v1.mFirstLayout = v0; // boolean
        return;
    }

    protected void method_33046() {
        v3 = this;
        android.view.ViewGroup.onDetachedFromWindow(v3);
        v0 = 1;
        v3.mFirstLayout = v0; // boolean
        v0 = 0;
        v1 = v3.mPostedRunnables; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003e;
        v2 = v3.mPostedRunnables; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable) v0;
        androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable.run(v2);
        v0 = v0 + 1;
        goto L_001e;
        v0 = v3.mPostedRunnables; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        return;
    }

    public void method_33047() {
        v10 = this;
        v11 = v16;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v11);
        v0 = result;
        v1 = v10.mCanSlide; // boolean
        v2 = 1;
        if (v1 != null) goto L_005c;
        if (v0 != null) goto L_005c;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v10);
        v1 = result;
        if (v1 <= v2) goto L_005c;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v10, v2);
        v1 = result;
        if (v1 == null) goto L_005c;
        v3 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v4 = result;
        v4 = (int) v4;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v5 = result;
        v5 = (int) v5;
        // virtual: androidx.customview.widget.ViewDragHelper.isViewUnder -> boolean
        result = androidx.customview.widget.ViewDragHelper.isViewUnder(v3, v1, v4, v5);
        v3 = result;
        v3 ^= v2;
        v10.mPreservedOpenState = v3; // boolean
        v1 = v10.mCanSlide; // boolean
        if (v1 == null) goto L_0156;
        v1 = v10.mIsUnableToDrag; // boolean
        if (v1 == null) goto L_0074;
        if (v0 == null) goto L_0074;
        goto L_0156;
        v1 = 3;
        v3 = 0;
        if (v0 == v1) goto L_014a;
        if (v0 != v2) goto L_0082;
        goto L_014a;
        v1 = 0;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0130;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v4 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v5 = result;
        v6 = v10.mInitialMotionX; // float
        v6 = v4 - v6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v6);
        v6 = result;
        v7 = v10.mInitialMotionY; // float
        v7 = v5 - v7;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v7);
        v7 = result;
        v8 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getTouchSlop -> int
        result = androidx.customview.widget.ViewDragHelper.getTouchSlop(v8);
        v8 = result;
        v9 = (float) v8;
        v9 = cmpl-float(v6, v9);
        if (v9 <= 0) goto L_0130;
        v9 = cmpl-float(v7, v6);
        if (v9 <= 0) goto L_0130;
        v9 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.cancel(v9);
        v10.mIsUnableToDrag = v2; // boolean
        return v3;
        v10.mIsUnableToDrag = v3; // boolean
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v4 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v5 = result;
        v10.mInitialMotionX = v4; // float
        v10.mInitialMotionY = v5; // float
        v6 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        v7 = v10.mSlideableView; // android.view.View
        v8 = (int) v4;
        v9 = (int) v5;
        // virtual: androidx.customview.widget.ViewDragHelper.isViewUnder -> boolean
        result = androidx.customview.widget.ViewDragHelper.isViewUnder(v6, v7, v8, v9);
        v6 = result;
        if (v6 == null) goto L_0130;
        v6 = v10.mSlideableView; // android.view.View
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isDimmed -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isDimmed(v10, v6);
        v6 = result;
        if (v6 == null) goto L_0130;
        v1 = 1;
        v4 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent -> boolean
        result = androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent(v4, v11);
        v4 = result;
        if (v4 != null) goto L_0148;
        if (v1 == null) goto L_0146;
        goto L_0148;
        v2 = 0;
        return v2;
        v1 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.cancel(v1);
        return v3;
        v1 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.cancel(v1);
        // super: android.view.ViewGroup.onInterceptTouchEvent -> boolean
        result = android.view.ViewGroup.onInterceptTouchEvent(v10, v11);
        v1 = result;
        return v1;
        v0 = v0;
        if (v0 != v0) goto L_0174;
        v0 = v4;
    }

    protected void method_33048() {
        v21 = this;
        v22 = v31;
        v23 = v32;
        v24 = v33;
        v25 = v34;
        v26 = v35;
        v0 = v21;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v21); // boolean
        v1 = result;
        v2 = 1;
        if (v1 == null) goto L_0038;
        v3 = v0.mDragHelper; // androidx.customview.widget.ViewDragHelper
        v4 = 2;
        androidx.customview.widget.ViewDragHelper.setEdgeTrackingEnabled(v3, v4);
        goto L_0042;
        v3 = v0.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.setEdgeTrackingEnabled(v3, v2);
        v3 = v25 - v23;
        if (v1 == null) goto L_0054;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v21); // int
        v4 = result;
        goto L_005c;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v21); // int
        v4 = result;
        if (v1 == null) goto L_006a;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v21); // int
        v5 = result;
        goto L_0072;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v21); // int
        v5 = result;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingTop(v21); // int
        v6 = result;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v21); // int
        v7 = result;
        v8 = v4;
        v9 = v8;
        v10 = v0.mFirstLayout; // boolean
        if (v10 == null) goto L_00aa;
        v10 = v0.mCanSlide; // boolean
        if (v10 == null) goto L_00a4;
        v10 = v0.mPreservedOpenState; // boolean
        if (v10 == null) goto L_00a4;
        v10 = 1.0f; // 0x3f800000
        goto L_00a6;
        v10 = 0;
        v0.mSlideOffset = v10; // float
        v10 = 0;
        if (v10 >= v7) goto L_01fa;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v0, v10);
        v14 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v14);
        v15 = result;
        v2 = 8;
        if (v15 != v2) goto L_00d4;
        v20 = v4;
        v11 = 1.0f; // 0x3f800000
        goto L_01ec;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v2 = result;
        v2 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v14);
        v15 = result;
        v16 = 0;
        v13 = v2.slideable; // boolean
        if (v13 == null) goto L_017a;
        v13 = v2.leftMargin; // int
        v12 = v2.rightMargin; // int
        v13 += v12;
        v12 = v3 - v5;
        v11 = v0.mOverhangSize; // int
        v12 -= v11;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v12);
        v11 = result;
        v11 -= v8;
        v11 -= v13;
        v0.mSlideRange = v11; // int
        if (v1 == null) goto L_0122;
        v12 = v2.rightMargin; // int
        goto L_0126;
        v12 = v2.leftMargin; // int
        v18 = v8 + v12;
        v18 = v18 + v11;
        v19 = v15 / 2;
        v20 = v4;
        v4 = v18 + v19;
        v18 = v13;
        v13 = v3 - v5;
        if (v4 <= v13) goto L_014a;
        v13 = 1;
        goto L_014c;
        v13 = 0;
        v2.dimWhenOffset = v13; // boolean
        v4 = (float) v11;
        v13 = v0.mSlideOffset; // float
        v4 = v4 * v13;
        v4 = (int) v4;
        v13 = v4 + v12;
        v8 += v13;
        v13 = (float) v4;
        v19 = v2;
        v2 = v0.mSlideRange; // int
        v2 = (float) v2;
        v13 /= v2;
        v0.mSlideOffset = v13; // float
        v11 = 1.0f; // 0x3f800000
        goto L_01b4;
        v19 = v2;
        v20 = v4;
        v2 = v0.mCanSlide; // boolean
        if (v2 == null) goto L_01ae;
        v2 = v0.mParallaxBy; // int
        if (v2 == null) goto L_01ae;
        v4 = v0.mSlideOffset; // float
        v11 = 1.0f; // 0x3f800000
        v4 = v11 - v4;
        v2 = (float) v2;
        v4 = v4 * v2;
        v2 = (int) v4;
        v8 = v9;
        v16 = v2;
        goto L_01b4;
        v11 = 1.0f; // 0x3f800000
        v8 = v9;
        if (v1 == null) goto L_01c6;
        v2 = v3 - v8;
        v2 = v2 + v16;
        v4 = v2 - v15;
        goto L_01ce;
        v4 = v8 - v16;
        v2 = v4 + v15;
        v12 = v6;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v14);
        v13 = result;
        v13 += v12;
        android.view.View.layout(v14, v4, v6, v2, v13);
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v14);
        v17 = result;
        v9 = v9 + v17;
        v10 = v10 + 1;
        v4 = v20;
        v2 = 1;
        goto L_00ac;
        v20 = v4;
        v2 = v0.mFirstLayout; // boolean
        if (v2 == null) goto L_0276;
        v2 = v0.mCanSlide; // boolean
        if (v2 == null) goto L_024c;
        v2 = v0.mParallaxBy; // int
        if (v2 == null) goto L_0220;
        v2 = v0.mSlideOffset; // float
        androidx.slidingpanelayout.widget.SlidingPaneLayout.parallaxOtherViews(v0, v2);
        v2 = v0.mSlideableView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v2 = result;
        v2 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v2 = v2.dimWhenOffset; // boolean
        if (v2 == null) goto L_026c;
        v2 = v0.mSlideableView; // android.view.View
        v4 = v0.mSlideOffset; // float
        v10 = v0.mSliderFadeColor; // int
        androidx.slidingpanelayout.widget.SlidingPaneLayout.dimChildView(v0, v2, v4, v10);
        goto L_026c;
        v2 = 0;
        if (v2 >= v7) goto L_026c;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v0, v2);
        v4 = result;
        v10 = v0.mSliderFadeColor; // int
        v11 = 0;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.dimChildView(v0, v4, v11, v10);
        v2 = v2 + 1;
        goto L_024e;
        v2 = v0.mSlideableView; // android.view.View
        androidx.slidingpanelayout.widget.SlidingPaneLayout.updateObscuredViewsVisibility(v0, v2);
        v2 = 0;
        v0.mFirstLayout = v2; // boolean
        return;
    }

    protected void method_33049() {
        v29 = this;
        v30 = v36;
        v31 = v37;
        v0 = v29;
        result = android.view.View$MeasureSpec.getMode(v30); // int
        v1 = result;
        result = android.view.View$MeasureSpec.getSize(v30); // int
        v2 = result;
        result = android.view.View$MeasureSpec.getMode(v31); // int
        v3 = result;
        result = android.view.View$MeasureSpec.getSize(v31); // int
        v4 = result;
        v5 = -0.0f; // 0x80000000
        v6 = 2.0f; // 0x40000000
        if (v1 == v6) goto L_0072;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isInEditMode(v29); // boolean
        v7 = result;
        if (v7 == null) goto L_0060;
        if (v1 != v5) goto L_0052;
        v1 = 2.0f; // 0x40000000
        goto L_00a2;
        if (v1 != null) goto L_00a2;
        v1 = 2.0f; // 0x40000000
        v2 = 300;
        goto L_00a2;
        v5 = new java.lang.IllegalStateException();
        v6 = "Width must have an exact value or MATCH_PARENT";
        v5 = /* new java.lang.IllegalStateException(v6); */ java.lang.IllegalStateException.<init>(v5, v6);
        throw v5;
        if (v3 != null) goto L_00a2;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isInEditMode(v29); // boolean
        v7 = result;
        if (v7 == null) goto L_0090;
        if (v3 != null) goto L_00a2;
        v3 = -0.0f; // 0x80000000
        v4 = 300;
        goto L_00a2;
        v5 = new java.lang.IllegalStateException();
        v6 = "Height must not be UNSPECIFIED";
        v5 = /* new java.lang.IllegalStateException(v6); */ java.lang.IllegalStateException.<init>(v5, v6);
        throw v5;
        v7 = 0;
        v8 = 0;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_00e2;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingTop(v29); // int
        v9 = result;
        v9 = v4 - v9;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingBottom(v29); // int
        v10 = result;
        v9 -= v10;
        v8 = v9;
        v7 = v9;
        goto L_00e2;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingTop(v29); // int
        v9 = result;
        v9 = v4 - v9;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingBottom(v29); // int
        v10 = result;
        v8 = v9 - v10;
        v9 = 0;
        v10 = 0;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v29); // int
        v11 = result;
        v11 = v2 - v11;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v29); // int
        v12 = result;
        v11 -= v12;
        v12 = v11;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v29); // int
        v13 = result;
        v14 = 2;
        if (v13 <= v14) goto L_011e;
        v14 = "SlidingPaneLayout";
        v15 = "onMeasure: More than two child views are not supported.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v14, v15);
        v14 = 0;
        v0.mSlideableView = v14; // android.view.View
        v14 = 0;
        v15 = 8;
        v17 = 1;
        v19 = 0;
        if (v14 >= v13) goto L_0296;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v0, v14);
        v6 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v21 = result;
        v5 = v21;
        v5 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v21 = v1;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v1 = result;
        if (v1 != v15) goto L_016c;
        v1 = 0;
        v5.dimWhenOffset = v1; // boolean
        v22 = v4;
        goto L_027e;
        v1 = v5.weight; // float
        v1 = cmpl-float(v1, v19);
        if (v1 <= 0) goto L_018e;
        v1 = v5.weight; // float
        v9 += v1;
        v1 = v5.width; // int
        if (v1 != null) goto L_018e;
        v22 = v4;
        goto L_027e;
        v1 = v5.leftMargin; // int
        v15 = v5.rightMargin; // int
        v1 += v15;
        v15 = v5.width; // int
        v22 = v4;
        v4 = -2;
        if (v15 != v4) goto L_01b8;
        v4 = v11 - v1;
        v15 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v15);
        v4 = result;
        goto L_01e4;
        v4 = v5.width; // int
        v15 = -1;
        if (v4 != v15) goto L_01d4;
        v4 = v11 - v1;
        v15 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v15);
        v4 = result;
        goto L_01e4;
        v15 = 2.0f; // 0x40000000
        v4 = v5.width; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v15);
        v4 = result;
        v15 = v5.height; // int
        v19 = v1;
        v1 = -2;
        if (v15 != v1) goto L_0200;
        v1 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v1);
        v15 = result;
        goto L_0228;
        v1 = v5.height; // int
        v15 = -1;
        if (v1 != v15) goto L_0218;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v1);
        v15 = result;
        goto L_0228;
        v1 = 2.0f; // 0x40000000
        v15 = v5.height; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v15, v1);
        v15 = result;
        android.view.View.measure(v6, v4, v15);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v1 = result;
        v18 = v4;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v6);
        v4 = result;
        v20 = v9;
        v9 = -0.0f; // 0x80000000
        if (v3 != v9) goto L_025a;
        if (v4 <= v7) goto L_025a;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v8);
        v7 = result;
        v12 -= v1;
        if (v12 >= 0) goto L_0264;
        v9 = 1;
        goto L_0266;
        v9 = 0;
        v5.slideable = v9; // boolean
        v9 |= v10;
        v10 = v5.slideable; // boolean
        if (v10 == null) goto L_0278;
        v0.mSlideableView = v6; // android.view.View
        v10 = v9;
        v9 = v20;
        v14 = v14 + 1;
        v1 = v21;
        v4 = v22;
        v5 = -0.0f; // 0x80000000
        v6 = 2.0f; // 0x40000000
        goto L_0126;
        v21 = v1;
        v22 = v4;
        if (v10 != null) goto L_02bc;
        v1 = cmpl-float(v9, v19);
        if (v1 <= 0) goto L_02ac;
        goto L_02bc;
        v24 = v3;
        v28 = v8;
        v25 = v13;
        goto L_0574;
        v1 = v0.mOverhangSize; // int
        v1 = v11 - v1;
        v4 = 0;
        if (v4 >= v13) goto L_0564;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v0, v4);
        v5 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v5);
        v6 = result;
        if (v6 != v15) goto L_02f6;
        v27 = v1;
        v24 = v3;
        v28 = v8;
        v25 = v13;
        v1 = 2.0f; // 0x40000000
        goto L_0548;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v5);
        v14 = result;
        if (v14 != v15) goto L_0326;
        v27 = v1;
        v24 = v3;
        v28 = v8;
        v25 = v13;
        v1 = 2.0f; // 0x40000000
        goto L_0548;
        v14 = v6.width; // int
        if (v14 != null) goto L_033e;
        v14 = v6.weight; // float
        v14 = cmpl-float(v14, v19);
        if (v14 <= 0) goto L_033e;
        v14 = 1;
        goto L_0340;
        v14 = 0;
        if (v14 == null) goto L_034a;
        v23 = 0;
        goto L_0352;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v5);
        v23 = result;
        v24 = v23;
        if (v10 == null) goto L_0444;
        v15 = v0.mSlideableView; // android.view.View
        if (v5 == v15) goto L_0444;
        v15 = v6.width; // int
        if (v15 >= 0) goto L_0424;
        v15 = v24;
        if (v15 > v1) goto L_0398;
        v24 = v3;
        v3 = v6.weight; // float
        v3 = cmpl-float(v3, v19);
        if (v3 <= 0) goto L_0384;
        goto L_039c;
        v27 = v1;
        v28 = v8;
        v25 = v13;
        v1 = 2.0f; // 0x40000000
        goto L_0548;
        v24 = v3;
        if (v14 == null) goto L_03ea;
        v3 = v6.height; // int
        v25 = v13;
        v13 = -2;
        if (v3 != v13) goto L_03c0;
        v3 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v3);
        v13 = result;
        v3 = 2.0f; // 0x40000000
        goto L_0402;
        v3 = v6.height; // int
        v13 = -1;
        if (v3 != v13) goto L_03d8;
        v3 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v3);
        v13 = result;
        goto L_0402;
        v3 = 2.0f; // 0x40000000
        v13 = v6.height; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v13, v3);
        v13 = result;
        goto L_0402;
        v25 = v13;
        v3 = 2.0f; // 0x40000000
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v5);
        v13 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v13, v3);
        v13 = result;
        v26 = v14;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v3);
        v14 = result;
        android.view.View.measure(v5, v14, v13);
        v27 = v1;
        v28 = v8;
        v1 = 2.0f; // 0x40000000
        goto L_0548;
        v25 = v13;
        v26 = v14;
        v15 = v24;
        v24 = v3;
        v27 = v1;
        v28 = v8;
        v1 = 2.0f; // 0x40000000
        goto L_0548;
        v25 = v13;
        v26 = v14;
        v15 = v24;
        v24 = v3;
        v3 = v6.weight; // float
        v3 = cmpl-float(v3, v19);
        if (v3 <= 0) goto L_053c;
        v3 = v6.width; // int
        if (v3 != null) goto L_04b8;
        v3 = v6.height; // int
        v13 = -2;
        if (v3 != v13) goto L_0486;
        v3 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v3);
        v14 = result;
        v3 = v14;
        v14 = 2.0f; // 0x40000000
        goto L_04ce;
        v3 = -0.0f; // 0x80000000
        v14 = v6.height; // int
        v3 = -1;
        if (v14 != v3) goto L_04a6;
        v14 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v14);
        v16 = result;
        v3 = v16;
        goto L_04ce;
        v14 = 2.0f; // 0x40000000
        v3 = v6.height; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v14);
        v3 = result;
        goto L_04ce;
        v13 = -2;
        v14 = 2.0f; // 0x40000000
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v5);
        v3 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v14);
        v3 = result;
        if (v10 == null) goto L_0504;
        v13 = v6.leftMargin; // int
        v14 = v6.rightMargin; // int
        v13 += v14;
        v14 = v11 - v13;
        v27 = v1;
        v28 = v8;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v14, v1);
        v8 = result;
        if (v15 == v14) goto L_04fe;
        android.view.View.measure(v5, v8, v3);
        v1 = 2.0f; // 0x40000000
        goto L_0548;
        v27 = v1;
        v28 = v8;
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v12);
        v8 = result;
        v13 = v6.weight; // float
        v14 = (float) v8;
        v13 = v13 * v14;
        v13 /= v9;
        v13 = (int) v13;
        v14 = v15 + v13;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v14, v1);
        v14 = result;
        android.view.View.measure(v5, v14, v3);
        goto L_0548;
        v27 = v1;
        v28 = v8;
        v1 = 2.0f; // 0x40000000
        v4 = v4 + 1;
        v3 = v24;
        v13 = v25;
        v1 = v27;
        v8 = v28;
        v15 = 8;
        goto L_02c6;
        v27 = v1;
        v24 = v3;
        v28 = v8;
        v25 = v13;
        v1 = v2;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingTop(v29); // int
        v3 = result;
        v3 += v7;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingBottom(v29); // int
        v4 = result;
        v3 += v4;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setMeasuredDimension(v0, v1, v3);
        v0.mCanSlide = v10; // boolean
        v4 = v0.mDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getViewDragState -> int
        result = androidx.customview.widget.ViewDragHelper.getViewDragState(v4);
        v4 = result;
        if (v4 == null) goto L_05b2;
        if (v10 != null) goto L_05b2;
        v4 = v0.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.abort(v4);
        return;
        v0 = v0;
        v0 = 0;
        v0 = v0;
    }

     void method_33050() {
        v10 = this;
        v11 = v16;
        v0 = v10.mSlideableView; // android.view.View
        if (v0 != null) goto L_0018;
        v0 = 0;
        v10.mSlideOffset = v0; // float
        return;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v10);
        v0 = result;
        v1 = v10.mSlideableView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v1 = result;
        v1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        v2 = v10.mSlideableView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v2 = result;
        if (v0 == null) goto L_004e;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getWidth -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getWidth(v10);
        v3 = result;
        v3 -= v11;
        v3 -= v2;
        goto L_0050;
        v3 = v11;
        if (v0 == null) goto L_005e;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v10);
        v4 = result;
        goto L_0066;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v10);
        v4 = result;
        if (v0 == null) goto L_0070;
        v5 = v1.rightMargin; // int
        goto L_0074;
        v5 = v1.leftMargin; // int
        v6 = v4 + v5;
        v7 = v3 - v6;
        v7 = (float) v7;
        v8 = v10.mSlideRange; // int
        v8 = (float) v8;
        v7 /= v8;
        v10.mSlideOffset = v7; // float
        v8 = v10.mParallaxBy; // int
        if (v8 == null) goto L_0098;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.parallaxOtherViews(v10, v7);
        v7 = v1.dimWhenOffset; // boolean
        if (v7 == null) goto L_00b2;
        v7 = v10.mSlideableView; // android.view.View
        v8 = v10.mSlideOffset; // float
        v9 = v10.mSliderFadeColor; // int
        androidx.slidingpanelayout.widget.SlidingPaneLayout.dimChildView(v10, v7, v8, v9);
        v7 = v10.mSlideableView; // android.view.View
        androidx.slidingpanelayout.widget.SlidingPaneLayout.dispatchOnPanelSlide(v10, v7);
        return;
    }

    protected void method_33051() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.view.ViewGroup.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) v0;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState.getSuperState(v0);
        v1 = result;
        android.view.ViewGroup.onRestoreInstanceState(v2, v1);
        v1 = v0.isOpen; // boolean
        if (v1 == null) goto L_003c;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.openPane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.openPane(v2);
        goto L_0042;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane(v2);
        v1 = v0.isOpen; // boolean
        v2.mPreservedOpenState = v1; // boolean
        return;
    }

    protected void method_33052() {
        v3 = this;
        // super: android.view.ViewGroup.onSaveInstanceState -> android.os.Parcelable
        result = android.view.ViewGroup.onSaveInstanceState(v3);
        v0 = result;
        v1 = new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState();
        v1 = /* new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState(v0); */ androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState.<init>(v1, v0);
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isSlideable -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isSlideable(v3);
        v2 = result;
        if (v2 == null) goto L_002c;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isOpen -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isOpen(v3);
        v2 = result;
        goto L_0030;
        v2 = v3.mPreservedOpenState; // boolean
        v1.isOpen = v2; // boolean
        return v1;
    }

    protected void method_33053() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        android.view.ViewGroup.onSizeChanged(v1, v2, v3, v4, v5);
        if (v2 == v4) goto L_0024;
        v0 = 1;
        v1.mFirstLayout = v0; // boolean
        return;
    }

    public void method_33054() {
        v10 = this;
        v11 = v16;
        v0 = v10.mCanSlide; // boolean
        if (v0 != null) goto L_001a;
        // super: android.view.ViewGroup.onTouchEvent -> boolean
        result = android.view.ViewGroup.onTouchEvent(v10, v11);
        v0 = result;
        return v0;
        v0 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.processTouchEvent(v0, v11);
        v0 = 1;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v11);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_00ca;
        v1 = v10.mSlideableView; // android.view.View
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isDimmed -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isDimmed(v10, v1);
        v1 = result;
        if (v1 == null) goto L_00ca;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v1 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v2 = result;
        v3 = v10.mInitialMotionX; // float
        v3 = v1 - v3;
        v4 = v10.mInitialMotionY; // float
        v4 = v2 - v4;
        v5 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getTouchSlop -> int
        result = androidx.customview.widget.ViewDragHelper.getTouchSlop(v5);
        v5 = result;
        v6 = v3 * v3;
        v7 = v4 * v4;
        v6 += v7;
        v7 = v5 * v5;
        v7 = (float) v7;
        v6 = cmpg-float(v6, v7);
        if (v6 >= 0) goto L_00ca;
        v6 = v10.mDragHelper; // androidx.customview.widget.ViewDragHelper
        v7 = v10.mSlideableView; // android.view.View
        v8 = (int) v1;
        v9 = (int) v2;
        // virtual: androidx.customview.widget.ViewDragHelper.isViewUnder -> boolean
        result = androidx.customview.widget.ViewDragHelper.isViewUnder(v6, v7, v8, v9);
        v6 = result;
        if (v6 == null) goto L_00ca;
        v6 = v10.mSlideableView; // android.view.View
        v7 = 0;
        // direct: androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane(v10, v6, v7);
        goto L_00ca;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v1 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v2 = result;
        v10.mInitialMotionX = v1; // float
        v10.mInitialMotionY = v2; // float
        return v0;
        v0 = v0;
        // op_0x41
        v0 = v0;
    }

    public void method_33055() {
        v2 = this;
        v0 = v2.mSlideableView; // android.view.View
        v1 = 0;
        // direct: androidx.slidingpanelayout.widget.SlidingPaneLayout.openPane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.openPane(v2, v0, v1);
        v0 = result;
        return v0;
    }

    public void method_33058() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        android.view.ViewGroup.requestChildFocus(v1, v2, v3);
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isInTouchMode -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isInTouchMode(v1);
        v0 = result;
        if (v0 != null) goto L_0038;
        v0 = v1.mCanSlide; // boolean
        if (v0 != null) goto L_0038;
        v0 = v1.mSlideableView; // android.view.View
        if (v2 != v0) goto L_0032;
        v0 = 1;
        goto L_0034;
        v0 = 0;
        v1.mPreservedOpenState = v0; // boolean
        return;
    }

     void method_33061() {
        v5 = this;
        v0 = 0;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v5);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v5, v0);
        v2 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v3 = result;
        v4 = 4;
        if (v3 != v4) goto L_0030;
        v3 = 0;
        android.view.View.setVisibility(v2, v3);
        v0 = v0 + 1;
        goto L_000e;
        return;
    }

    public void method_33062() {
        v0 = this;
        v1 = v6;
        v0.mCoveredFadeColor = v1; // int
        return;
    }

    public void method_33064() {
        v0 = this;
        v1 = v6;
        v0.mPanelSlideListener = v1; // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        return;
    }

    public void method_33065() {
        v0 = this;
        v1 = v6;
        v0.mParallaxBy = v1; // int
        androidx.slidingpanelayout.widget.SlidingPaneLayout.requestLayout(v0);
        return;
    }

    public void method_33066() {
        v0 = this;
        v1 = v6;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setShadowDrawableLeft(v0, v1);
        return;
    }

    public void method_33067() {
        v0 = this;
        v1 = v6;
        v0.mShadowDrawableLeft = v1; // android.graphics.drawable.Drawable
        return;
    }

    public void method_33068() {
        v0 = this;
        v1 = v6;
        v0.mShadowDrawableRight = v1; // android.graphics.drawable.Drawable
        return;
    }

    public void method_33069() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getResources -> android.content.res.Resources
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v0, v2);
        v0 = result;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setShadowDrawable(v1, v0);
        return;
    }

    public void method_33070() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getContext -> android.content.Context
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setShadowDrawableLeft(v1, v0);
        return;
    }

    public void method_33071() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getContext -> android.content.Context
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setShadowDrawableRight(v1, v0);
        return;
    }

    public void method_33072() {
        v0 = this;
        v1 = v6;
        v0.mSliderFadeColor = v1; // int
        return;
    }

    public void method_33074() {
        v0 = this;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.closePane(v0);
        return;
    }

    public void method_33075() {
        v0 = this;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.openPane -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.openPane(v0);
        return;
    }

     void method_33076() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        v0 = v8.mCanSlide; // boolean
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport -> boolean
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v8);
        v0 = result;
        v2 = v8.mSlideableView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v2 = result;
        v2 = (androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) v0;
        if (v0 == null) goto L_0070;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v8);
        v3 = result;
        v4 = v2.rightMargin; // int
        v3 += v4;
        v4 = v8.mSlideableView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v4);
        v4 = result;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getWidth -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getWidth(v8);
        v5 = result;
        v5 = (float) v5;
        v6 = (float) v3;
        v7 = v8.mSlideRange; // int
        v7 = (float) v7;
        v7 = v7 * v9;
        v6 += v7;
        v7 = (float) v4;
        v6 += v7;
        v5 -= v6;
        v3 = (int) v5;
        goto L_0090;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft -> int
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v8);
        v3 = result;
        v4 = v2.leftMargin; // int
        v3 += v4;
        v4 = (float) v3;
        v5 = v8.mSlideRange; // int
        v5 = (float) v5;
        v5 = v5 * v9;
        v4 += v5;
        v4 = (int) v4;
        v3 = v4;
        v4 = v8.mDragHelper; // androidx.customview.widget.ViewDragHelper
        v5 = v8.mSlideableView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v6 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v4, v5, v3, v6);
        v4 = result;
        if (v4 == null) goto L_00bc;
        androidx.slidingpanelayout.widget.SlidingPaneLayout.setAllChildrenVisible(v8);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v8);
        v1 = 1;
        return v1;
        return v1;
    }

     void method_33077() {
        v19 = this;
        v20 = v25;
        v0 = v20;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.isLayoutRtlSupport(v19); // boolean
        v1 = result;
        if (v1 == null) goto L_002c;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getWidth(v19); // int
        v2 = result;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v19); // int
        v3 = result;
        v2 -= v3;
        goto L_0034;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v19); // int
        v2 = result;
        if (v1 == null) goto L_0042;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingLeft(v19); // int
        v3 = result;
        goto L_0054;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getWidth(v19); // int
        v3 = result;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingRight(v19); // int
        v4 = result;
        v3 -= v4;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingTop(v19); // int
        v4 = result;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getHeight(v19); // int
        v5 = result;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getPaddingBottom(v19); // int
        v6 = result;
        v5 -= v6;
        if (v0 == null) goto L_00a0;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.viewIsOpaque(v20); // boolean
        v6 = result;
        if (v6 == null) goto L_00a0;
        result = android.view.View.getLeft(v20); // int
        v6 = result;
        result = android.view.View.getRight(v20); // int
        v7 = result;
        result = android.view.View.getTop(v20); // int
        v8 = result;
        result = android.view.View.getBottom(v20); // int
        v9 = result;
        goto L_00a8;
        v6 = 0;
        v9 = v6;
        v8 = v6;
        v7 = v6;
        v10 = 0;
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildCount(v19); // int
        v11 = result;
        if (v10 >= v11) goto L_017a;
        v12 = v19;
        // virtual: androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt -> android.view.View
        result = androidx.slidingpanelayout.widget.SlidingPaneLayout.getChildAt(v12, v10);
        v13 = result;
        if (v13 != v0) goto L_00ce;
        v16 = v1;
        goto L_0182;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v13);
        v14 = result;
        v15 = 8;
        if (v14 != v15) goto L_00e4;
        v16 = v1;
        goto L_016c;
        if (v1 == null) goto L_00ec;
        v14 = v3;
        goto L_00ee;
        v14 = v2;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v13);
        v15 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v15);
        v14 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v13);
        v15 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v15);
        v15 = result;
        if (v1 == null) goto L_0116;
        v0 = v2;
        goto L_0118;
        v0 = v3;
        v16 = v1;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v13);
        v1 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v13);
        v1 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v1);
        v1 = result;
        if (v14 < v6) goto L_015a;
        if (v15 < v8) goto L_015a;
        if (v0 > v7) goto L_015a;
        if (v1 > v9) goto L_015a;
        v17 = 4;
        v18 = v0;
        v0 = v17;
        goto L_0166;
        v17 = 0;
        v18 = v0;
        v0 = v17;
        android.view.View.setVisibility(v13, v0);
        v10 = v10 + 1;
        v0 = v20;
        v1 = v16;
        goto L_00b2;
        v12 = v19;
        v16 = v1;
        return;
    }

}
