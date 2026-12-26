package androidx.drawerlayout.widget;

// Decompiled from: Landroidx/drawerlayout/widget/DrawerLayout;
public class DrawerLayout extends android.view.ViewGroup {

    // --- Static Fields ---
    private static final boolean ALLOW_EDGE_LOCK;
    static final boolean CAN_HIDE_DESCENDANTS;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT;
    private static final int DEFAULT_SCRIM_COLOR;
    private static final int DRAWER_ELEVATION;
    static final int[] LAYOUT_ATTRS;
    public static final int LOCK_MODE_LOCKED_CLOSED;
    public static final int LOCK_MODE_LOCKED_OPEN;
    public static final int LOCK_MODE_UNDEFINED;
    public static final int LOCK_MODE_UNLOCKED;
    private static final int MIN_DRAWER_MARGIN;
    private static final int MIN_FLING_VELOCITY;
    private static final int PEEK_DELAY;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION;
    public static final int STATE_DRAGGING;
    public static final int STATE_IDLE;
    public static final int STATE_SETTLING;
    private static java.lang.String TAG;
    private static final int[] THEME_ATTRS;
    private static final float TOUCH_SLOP_SENSITIVITY;

    // --- Instance Fields ---
    private final androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate mChildAccessibilityDelegate;
    private android.graphics.Rect mChildHitRect;
    private android.graphics.Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDisallowInterceptRequested;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private java.lang.Object mLastInsets;
    private final androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback mLeftCallback;
    private final androidx.customview.widget.ViewDragHelper mLeftDragger;
    private androidx.drawerlayout.widget.DrawerLayout$DrawerListener mListener;
    private java.util.List mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private int mMinDrawerMargin;
    private final java.util.ArrayList mNonDrawerViews;
    private final androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback mRightCallback;
    private final androidx.customview.widget.ViewDragHelper mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private android.graphics.Paint mScrimPaint;
    private android.graphics.drawable.Drawable mShadowEnd;
    private android.graphics.drawable.Drawable mShadowLeft;
    private android.graphics.drawable.Drawable mShadowLeftResolved;
    private android.graphics.drawable.Drawable mShadowRight;
    private android.graphics.drawable.Drawable mShadowRightResolved;
    private android.graphics.drawable.Drawable mShadowStart;
    private android.graphics.drawable.Drawable mStatusBarBackground;
    private java.lang.CharSequence mTitleLeft;
    private java.lang.CharSequence mTitleRight;

    static {
        v0 = "DrawerLayout";
        androidx.drawerlayout.widget.DrawerLayout.TAG = v0; // static java.lang.String
        v0 = 1;
        v1 = new int[v0];
        v2 = 16843828;
        v3 = 0;
        v0[v1] = v2;
        androidx.drawerlayout.widget.DrawerLayout.THEME_ATTRS = v1; // static int[]
        v1 = new int[v0];
        v2 = 16842931;
        v0[v1] = v2;
        androidx.drawerlayout.widget.DrawerLayout.LAYOUT_ATTRS = v1; // static int[]
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v1 < v2) goto L_0042;
        v1 = 1;
        goto L_0044;
        v1 = 0;
        androidx.drawerlayout.widget.DrawerLayout.CAN_HIDE_DESCENDANTS = v1; // static boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_0056;
        goto L_0058;
        v0 = 0;
        androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION = v0; // static boolean
        return;
    }

    public void DrawerLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.drawerlayout.widget.DrawerLayout(v2, v0); */ androidx.drawerlayout.widget.DrawerLayout.<init>(v1, v2, v0);
        return;
    }

    public void DrawerLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.drawerlayout.widget.DrawerLayout(v2, v3, v0); */ androidx.drawerlayout.widget.DrawerLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void DrawerLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v8 = /* new android.view.ViewGroup(v9, v10, v11); */ android.view.ViewGroup.<init>(v8, v9, v10, v11);
        v0 = new androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate();
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate(); */ androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate.<init>(v0);
        v8.mChildAccessibilityDelegate = v0; // androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate
        v0 = -6.617444900424222e-24f; // 0x99000000
        v8.mScrimColor = v0; // int
        v0 = new android.graphics.Paint();
        v0 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v0);
        v8.mScrimPaint = v0; // android.graphics.Paint
        v0 = 1;
        v8.mFirstLayout = v0; // boolean
        v1 = 3;
        v8.mLockModeLeft = v1; // int
        v8.mLockModeRight = v1; // int
        v8.mLockModeStart = v1; // int
        v8.mLockModeEnd = v1; // int
        v2 = 0;
        v8.mShadowStart = v2; // android.graphics.drawable.Drawable
        v8.mShadowEnd = v2; // android.graphics.drawable.Drawable
        v8.mShadowLeft = v2; // android.graphics.drawable.Drawable
        v8.mShadowRight = v2; // android.graphics.drawable.Drawable
        v3 = 3.6734198463196485e-40f; // 0x00040000
        androidx.drawerlayout.widget.DrawerLayout.setDescendantFocusability(v8, v3);
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getResources -> android.content.res.Resources
        result = androidx.drawerlayout.widget.DrawerLayout.getResources(v8);
        v3 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v3);
        v3 = result;
        v3 = v3.density; // float
        v4 = 64.0f; // 0x42800000
        v4 = v4 * v3;
        v5 = 0.5f; // 0x3f000000
        v4 += v5;
        v4 = (int) v4;
        v8.mMinDrawerMargin = v4; // int
        v4 = 400.0f; // 0x43c80000
        v4 = v4 * v3;
        v5 = new androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback();
        v5 = /* new androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback(v8, v1); */ androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.<init>(v5, v8, v1);
        v8.mLeftCallback = v5; // androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback
        v1 = new androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback();
        v6 = 5;
        v1 = /* new androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback(v8, v6); */ androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.<init>(v1, v8, v6);
        v8.mRightCallback = v1; // androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback
        v6 = 1.0f; // 0x3f800000
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v8, v6, v5);
        v7 = result;
        v8.mLeftDragger = v7; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.setEdgeTrackingEnabled(v7, v0);
        androidx.customview.widget.ViewDragHelper.setMinVelocity(v7, v4);
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.setDragger(v5, v7);
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v8, v6, v1);
        v5 = result;
        v8.mRightDragger = v5; // androidx.customview.widget.ViewDragHelper
        v6 = 2;
        androidx.customview.widget.ViewDragHelper.setEdgeTrackingEnabled(v5, v6);
        androidx.customview.widget.ViewDragHelper.setMinVelocity(v5, v4);
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.setDragger(v1, v5);
        androidx.drawerlayout.widget.DrawerLayout.setFocusableInTouchMode(v8, v0);
        androidx.core.view.ViewCompat.setImportantForAccessibility(v8, v0);
        v0 = new androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate();
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate(v8); */ androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate.<init>(v0, v8);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v8, v0);
        v0 = 0;
        androidx.drawerlayout.widget.DrawerLayout.setMotionEventSplittingEnabled(v8, v0);
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v8);
        v1 = result;
        if (v1 == null) goto L_0184;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 21;
        if (v1 < v5) goto L_0180;
        v1 = new androidx.drawerlayout.widget.DrawerLayout$1();
        v1 = /* new androidx.drawerlayout.widget.DrawerLayout$1(v8); */ androidx.drawerlayout.widget.DrawerLayout$1.<init>(v1, v8);
        androidx.drawerlayout.widget.DrawerLayout.setOnApplyWindowInsetsListener(v8, v1);
        v1 = 1280;
        androidx.drawerlayout.widget.DrawerLayout.setSystemUiVisibility(v8, v1);
        v1 = androidx.drawerlayout.widget.DrawerLayout.THEME_ATTRS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v9, v1);
        v1 = result;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v0);
        v0 = result;
        v8.mStatusBarBackground = v0; // android.graphics.drawable.Drawable
        android.content.res.TypedArray.recycle(v1);
        goto L_0184;
        v0 = exception;
        android.content.res.TypedArray.recycle(v1);
        throw v0;
        v8.mStatusBarBackground = v2; // android.graphics.drawable.Drawable
        v0 = 10.0f; // 0x41200000
        v0 = v0 * v3;
        v8.mDrawerElevation = v0; // float
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v8.mNonDrawerViews = v0; // java.util.ArrayList
        return;
    }

    private boolean dispatchTransformedGenericPointerEvent(android.view.MotionEvent p0, android.view.View p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v8);
        v0 = result;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        // direct: androidx.drawerlayout.widget.DrawerLayout.getTransformedMotionEvent -> android.view.MotionEvent
        result = androidx.drawerlayout.widget.DrawerLayout.getTransformedMotionEvent(v6, v7, v8);
        v1 = result;
        // virtual: android.view.View.dispatchGenericMotionEvent -> boolean
        result = android.view.View.dispatchGenericMotionEvent(v8, v1);
        v2 = result;
        android.view.MotionEvent.recycle(v1);
        goto L_007a;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getScrollX -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getScrollX(v6);
        v1 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v2 = result;
        v1 -= v2;
        v1 = (float) v1;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getScrollY -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getScrollY(v6);
        v2 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v3 = result;
        v2 -= v3;
        v2 = (float) v2;
        android.view.MotionEvent.offsetLocation(v7, v1, v2);
        // virtual: android.view.View.dispatchGenericMotionEvent -> boolean
        result = android.view.View.dispatchGenericMotionEvent(v8, v7);
        v3 = result;
        v4 = -v1;
        v5 = -v2;
        android.view.MotionEvent.offsetLocation(v7, v4, v5);
        v2 = v3;
        return v2;
    }

    private android.view.MotionEvent getTransformedMotionEvent(android.view.MotionEvent p0, android.view.View p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getScrollX -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getScrollX(v5);
        v0 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v7);
        v1 = result;
        v0 -= v1;
        v0 = (float) v0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getScrollY -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getScrollY(v5);
        v1 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v2 = result;
        v1 -= v2;
        v1 = (float) v1;
        // static: android.view.MotionEvent.obtain -> android.view.MotionEvent
        result = android.view.MotionEvent.obtain(v6);
        v2 = result;
        android.view.MotionEvent.offsetLocation(v2, v0, v1);
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v7);
        v3 = result;
        // virtual: android.graphics.Matrix.isIdentity -> boolean
        result = android.graphics.Matrix.isIdentity(v3);
        v4 = result;
        if (v4 != null) goto L_0080;
        v4 = v5.mChildInvertedMatrix; // android.graphics.Matrix
        if (v4 != null) goto L_006c;
        v4 = new android.graphics.Matrix();
        v4 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v4);
        v5.mChildInvertedMatrix = v4; // android.graphics.Matrix
        v4 = v5.mChildInvertedMatrix; // android.graphics.Matrix
        // virtual: android.graphics.Matrix.invert -> boolean
        result = android.graphics.Matrix.invert(v3, v4);
        v4 = v5.mChildInvertedMatrix; // android.graphics.Matrix
        android.view.MotionEvent.transform(v2, v4);
        return v2;
    }

    static java.lang.String gravityToString(int p0) {
        v2 = p0;
        v0 = v2 & 3;
        v1 = 3;
        if (v0 != v1) goto L_0016;
        v0 = "LEFT";
        return v0;
        v0 = v2 & 5;
        v1 = 5;
        if (v0 != v1) goto L_0028;
        v0 = "RIGHT";
        return v0;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v2);
        v0 = result;
        return v0;
    }

    private static boolean hasOpaqueBackground(android.view.View p0) {
        v4 = p0;
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v4);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0024;
        // virtual: android.graphics.drawable.Drawable.getOpacity -> int
        result = android.graphics.drawable.Drawable.getOpacity(v0);
        v2 = result;
        v3 = -1;
        if (v2 != v3) goto L_0022;
        v1 = 1;
        return v1;
        return v1;
    }

    private boolean hasPeekingDrawer() {
        v4 = this;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0038;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v4, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v2 = result;
        v2 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v3 = v2.isPeeking; // boolean
        if (v3 == null) goto L_0032;
        v3 = 1;
        return v3;
        v1 = v1 + 1;
        goto L_000e;
        v1 = 0;
        return v1;
    }

    private boolean hasVisibleDrawer() {
        v1 = this;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findVisibleDrawer -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findVisibleDrawer(v1);
        v0 = result;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    static boolean includeChildForAccessibility(android.view.View p0) {
        v2 = p0;
        // static: androidx.core.view.ViewCompat.getImportantForAccessibility -> int
        result = androidx.core.view.ViewCompat.getImportantForAccessibility(v2);
        v0 = result;
        v1 = 4;
        if (v0 == v1) goto L_0024;
        // static: androidx.core.view.ViewCompat.getImportantForAccessibility -> int
        result = androidx.core.view.ViewCompat.getImportantForAccessibility(v2);
        v0 = result;
        v1 = 2;
        if (v0 == v1) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    private boolean isInBoundsOfChild(float p0, float p1, android.view.View p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v3.mChildHitRect; // android.graphics.Rect
        if (v0 != null) goto L_0026;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mChildHitRect = v0; // android.graphics.Rect
        v0 = v3.mChildHitRect; // android.graphics.Rect
        android.view.View.getHitRect(v6, v0);
        v0 = v3.mChildHitRect; // android.graphics.Rect
        v1 = (int) v4;
        v2 = (int) v5;
        // virtual: android.graphics.Rect.contains -> boolean
        result = android.graphics.Rect.contains(v0, v1, v2);
        v0 = result;
        return v0;
    }

    private boolean mirror(android.graphics.drawable.Drawable p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_0028;
        // static: androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(v2);
        v0 = result;
        if (v0 != null) goto L_001e;
        goto L_0028;
        // static: androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(v2, v3);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    private android.graphics.drawable.Drawable resolveLeftShadow() {
        v2 = this;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        if (v0 != null) goto L_0024;
        v1 = v2.mShadowStart; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0038;
        // direct: androidx.drawerlayout.widget.DrawerLayout.mirror -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.mirror(v2, v1, v0);
        v1 = v2.mShadowStart; // android.graphics.drawable.Drawable
        return v1;
        v1 = v2.mShadowEnd; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0038;
        // direct: androidx.drawerlayout.widget.DrawerLayout.mirror -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.mirror(v2, v1, v0);
        v1 = v2.mShadowEnd; // android.graphics.drawable.Drawable
        return v1;
        v1 = v2.mShadowLeft; // android.graphics.drawable.Drawable
        return v1;
    }

    private android.graphics.drawable.Drawable resolveRightShadow() {
        v2 = this;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        if (v0 != null) goto L_0024;
        v1 = v2.mShadowEnd; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0038;
        // direct: androidx.drawerlayout.widget.DrawerLayout.mirror -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.mirror(v2, v1, v0);
        v1 = v2.mShadowEnd; // android.graphics.drawable.Drawable
        return v1;
        v1 = v2.mShadowStart; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0038;
        // direct: androidx.drawerlayout.widget.DrawerLayout.mirror -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.mirror(v2, v1, v0);
        v1 = v2.mShadowStart; // android.graphics.drawable.Drawable
        return v1;
        v1 = v2.mShadowRight; // android.graphics.drawable.Drawable
        return v1;
    }

    private void resolveShadowDrawables() {
        v1 = this;
        v0 = androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION; // static boolean
        if (v0 == null) goto L_000e;
        return;
        // direct: androidx.drawerlayout.widget.DrawerLayout.resolveLeftShadow -> android.graphics.drawable.Drawable
        result = androidx.drawerlayout.widget.DrawerLayout.resolveLeftShadow(v1);
        v0 = result;
        v1.mShadowLeftResolved = v0; // android.graphics.drawable.Drawable
        // direct: androidx.drawerlayout.widget.DrawerLayout.resolveRightShadow -> android.graphics.drawable.Drawable
        result = androidx.drawerlayout.widget.DrawerLayout.resolveRightShadow(v1);
        v0 = result;
        v1.mShadowRightResolved = v0; // android.graphics.drawable.Drawable
        return;
    }

    private void updateChildrenImportantForAccessibility(android.view.View p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0052;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v4, v1);
        v2 = result;
        if (v6 != null) goto L_0032;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v4, v2);
        v3 = result;
        if (v3 == null) goto L_003a;
        if (v6 == null) goto L_0044;
        if (v2 != v5) goto L_0044;
        v3 = 1;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v2, v3);
        goto L_004c;
        v3 = 4;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v2, v3);
        v1 = v1 + 1;
        goto L_0016;
        return;
    }

    public void method_25350() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_000e;
        return;
        v0 = v1.mListeners; // java.util.List
        if (v0 != null) goto L_0024;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mListeners = v0; // java.util.List
        v0 = v1.mListeners; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

    public void method_25351() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDescendantFocusability -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDescendantFocusability(v6);
        v0 = result;
        v1 = 5.510129769479473e-40f; // 0x00060000
        if (v0 != v1) goto L_0022;
        return;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v6);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_006c;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v6, v2);
        v3 = result;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v6, v3);
        v4 = result;
        if (v4 == null) goto L_005c;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v6, v3);
        v4 = result;
        if (v4 == null) goto L_0066;
        v1 = 1;
        android.view.View.addFocusables(v3, v7, v8, v9);
        goto L_0066;
        v4 = v6.mNonDrawerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v3);
        v2 = v2 + 1;
        goto L_002e;
        if (v1 != null) goto L_00aa;
        v2 = v6.mNonDrawerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00aa;
        v4 = v6.mNonDrawerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v4);
        v5 = result;
        if (v5 != null) goto L_00a4;
        android.view.View.addFocusables(v4, v7, v8, v9);
        v3 = v3 + 1;
        goto L_007e;
        v2 = v6.mNonDrawerViews; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        return;
    }

    public void method_25352() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        android.view.ViewGroup.addView(v2, v3, v4, v5);
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findOpenDrawer -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findOpenDrawer(v2);
        v0 = result;
        if (v0 != null) goto L_003a;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v2, v3);
        v1 = result;
        if (v1 == null) goto L_0030;
        goto L_003a;
        v1 = 1;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v3, v1);
        goto L_0042;
        v1 = 4;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v3, v1);
        v1 = androidx.drawerlayout.widget.DrawerLayout.CAN_HIDE_DESCENDANTS; // static boolean
        if (v1 != null) goto L_0054;
        v1 = v2.mChildAccessibilityDelegate; // androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v3, v1);
        return;
    }

     void method_25353() {
        v11 = this;
        v0 = v11.mChildrenCanceledTouch; // boolean
        if (v0 != null) goto L_0056;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v9 = result;
        v5 = 3;
        v6 = 0;
        v7 = 0;
        v8 = 0;
        v1 = v9;
        v3 = v9;
        result = android.view.MotionEvent.obtain(v1, v2, v3, v4, v5, v6, v7, v8); // android.view.MotionEvent
        v0 = result;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v11);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_004a;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v11, v2);
        v3 = result;
        // virtual: android.view.View.dispatchTouchEvent -> boolean
        result = android.view.View.dispatchTouchEvent(v3, v0);
        v2 = v2 + 1;
        goto L_0032;
        android.view.MotionEvent.recycle(v0);
        v2 = 1;
        v11.mChildrenCanceledTouch = v2; // boolean
        return;
    }

     void method_25354() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerViewAbsoluteGravity -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerViewAbsoluteGravity(v2, v3);
        v0 = result;
        v1 = v0 & v4;
        if (v1 != v4) goto L_0020;
        v1 = 1;
        goto L_0022;
        v1 = 0;
        return v1;
    }

    protected void method_25355() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.drawerlayout.widget.DrawerLayout$LayoutParams) ? 1 : 0;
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

    public void method_25356() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawer(v1, v2, v0);
        return;
    }

    public void method_25357() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v4, v5);
        v0 = result;
        if (v0 == null) goto L_0020;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawer(v4, v0, v6);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "No drawer view found with gravity ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: androidx.drawerlayout.widget.DrawerLayout.gravityToString -> java.lang.String
        result = androidx.drawerlayout.widget.DrawerLayout.gravityToString(v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public void method_25358() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawer(v1, v2, v0);
        return;
    }

    public void method_25359() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v4, v5);
        v0 = result;
        if (v0 == null) goto L_00b0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v1 = v4.mFirstLayout; // boolean
        v2 = 0;
        v3 = 0;
        if (v1 == null) goto L_003a;
        v0.onScreen = v3; // float
        v0.openState = v2; // int
        goto L_00a8;
        v1 = 4;
        if (v6 == null) goto L_0092;
        v2 = v0.openState; // int
        v1 |= v2;
        v0.openState = v1; // int
        v1 = 3;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v4, v5, v1);
        v1 = result;
        if (v1 == null) goto L_0076;
        v1 = v4.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v2 = result;
        v2 = -v2;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v3 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v1, v5, v2, v3);
        goto L_00a8;
        v1 = v4.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getWidth -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getWidth(v4);
        v2 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v3 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v1, v5, v2, v3);
        goto L_00a8;
        androidx.drawerlayout.widget.DrawerLayout.moveDrawerToOffset(v4, v5, v3);
        v3 = v0.gravity; // int
        androidx.drawerlayout.widget.DrawerLayout.updateDrawerState(v4, v3, v2, v5);
        android.view.View.setVisibility(v5, v1);
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v4);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = " is not a sliding drawer";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_25360() {
        v1 = this;
        v0 = 0;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawers(v1, v0);
        return;
    }

     void method_25361() {
        v9 = this;
        v10 = v15;
        v0 = 0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v9);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_00a0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v9, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v9, v3);
        v5 = result;
        if (v5 == null) goto L_009a;
        if (v10 == null) goto L_0046;
        v5 = v4.isPeeking; // boolean
        if (v5 != null) goto L_0046;
        goto L_009a;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v3);
        v5 = result;
        v6 = 3;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v9, v3, v6);
        v6 = result;
        if (v6 == null) goto L_0076;
        v6 = v9.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        v7 = -v5;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v8 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v6, v3, v7, v8);
        v6 = result;
        v0 |= v6;
        goto L_0094;
        v6 = v9.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getWidth -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getWidth(v9);
        v7 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v8 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v6, v3, v7, v8);
        v6 = result;
        v0 |= v6;
        v6 = 0;
        v4.isPeeking = v6; // boolean
        v2 = v2 + 1;
        goto L_0014;
        v2 = v9.mLeftCallback; // androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.removeCallbacks(v2);
        v2 = v9.mRightCallback; // androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.removeCallbacks(v2);
        if (v0 == null) goto L_00be;
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v9);
        return;
    }

    public void method_25362() {
        v5 = this;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v5);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_003a;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v5, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v3 = result;
        v3 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v3 = v3.onScreen; // float
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v1, v3);
        v1 = result;
        v2 = v2 + 1;
        goto L_0010;
        v5.mScrimOpacity = v1; // float
        v2 = v5.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        v3 = 1;
        // virtual: androidx.customview.widget.ViewDragHelper.continueSettling -> boolean
        result = androidx.customview.widget.ViewDragHelper.continueSettling(v2, v3);
        v2 = result;
        v4 = v5.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.continueSettling -> boolean
        result = androidx.customview.widget.ViewDragHelper.continueSettling(v4, v3);
        v3 = result;
        if (v2 != null) goto L_0060;
        if (v3 == null) goto L_0066;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v5);
        return;
    }

    public void method_25363() {
        v6 = this;
        v7 = v12;
        // virtual: android.view.MotionEvent.getSource -> int
        result = android.view.MotionEvent.getSource(v7);
        v0 = result;
        v0 = v0 & 2;
        if (v0 == null) goto L_0098;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        v1 = 10;
        if (v0 == v1) goto L_0098;
        v0 = v6.mScrimOpacity; // float
        v1 = 0;
        v0 = cmpg-float(v0, v1);
        if (v0 > 0) goto L_0038;
        goto L_0098;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v6);
        v0 = result;
        if (v0 == null) goto L_0094;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v1 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v2 = result;
        v3 = v0 + -1;
        if (v3 < 0) goto L_0094;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v6, v3);
        v4 = result;
        // direct: androidx.drawerlayout.widget.DrawerLayout.isInBoundsOfChild -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isInBoundsOfChild(v6, v1, v2, v4);
        v5 = result;
        if (v5 == null) goto L_008e;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isContentView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isContentView(v6, v4);
        v5 = result;
        if (v5 == null) goto L_007e;
        goto L_008e;
        // direct: androidx.drawerlayout.widget.DrawerLayout.dispatchTransformedGenericPointerEvent -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.dispatchTransformedGenericPointerEvent(v6, v7, v4);
        v5 = result;
        if (v5 == null) goto L_008e;
        v5 = 1;
        return v5;
        v3 = v3 + -1;
        goto L_0058;
        v1 = 0;
        return v1;
        // super: android.view.ViewGroup.dispatchGenericMotionEvent -> boolean
        result = android.view.ViewGroup.dispatchGenericMotionEvent(v6, v7);
        v0 = result;
        return v0;
    }

     void method_25364() {
        v5 = this;
        v6 = v11;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v1 = v0.openState; // int
        v2 = 1;
        v1 &= v2;
        if (v1 != v2) goto L_0082;
        v1 = 0;
        v0.openState = v1; // int
        v2 = v5.mListeners; // java.util.List
        if (v2 == null) goto L_005a;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        v3 = v2 + -1;
        if (v3 < 0) goto L_005a;
        v4 = v5.mListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v3);
        v4 = result;
        v4 = (androidx.drawerlayout.widget.DrawerLayout$DrawerListener) v0;
        androidx.drawerlayout.widget.DrawerLayout$DrawerListener.onDrawerClosed(v4, v6);
        v3 = v3 + -1;
        goto L_003a;
        androidx.drawerlayout.widget.DrawerLayout.updateChildrenImportantForAccessibility(v5, v6, v1);
        // virtual: androidx.drawerlayout.widget.DrawerLayout.hasWindowFocus -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.hasWindowFocus(v5);
        v1 = result;
        if (v1 == null) goto L_0082;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getRootView -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getRootView(v5);
        v1 = result;
        if (v1 == null) goto L_0082;
        v2 = 32;
        android.view.View.sendAccessibilityEvent(v1, v2);
        return;
    }

     void method_25365() {
        v5 = this;
        v6 = v11;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v1 = v0.openState; // int
        v2 = 1;
        v1 &= v2;
        if (v1 != null) goto L_0074;
        v0.openState = v2; // int
        v1 = v5.mListeners; // java.util.List
        if (v1 == null) goto L_0058;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v3 = v1 + -1;
        if (v3 < 0) goto L_0058;
        v4 = v5.mListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v3);
        v4 = result;
        v4 = (androidx.drawerlayout.widget.DrawerLayout$DrawerListener) v0;
        androidx.drawerlayout.widget.DrawerLayout$DrawerListener.onDrawerOpened(v4, v6);
        v3 = v3 + -1;
        goto L_0038;
        androidx.drawerlayout.widget.DrawerLayout.updateChildrenImportantForAccessibility(v5, v6, v2);
        // virtual: androidx.drawerlayout.widget.DrawerLayout.hasWindowFocus -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.hasWindowFocus(v5);
        v1 = result;
        if (v1 == null) goto L_0074;
        v1 = 32;
        androidx.drawerlayout.widget.DrawerLayout.sendAccessibilityEvent(v5, v1);
        return;
    }

     void method_25366() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mListeners; // java.util.List
        if (v0 == null) goto L_0040;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0040;
        v2 = v3.mListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.drawerlayout.widget.DrawerLayout$DrawerListener) v0;
        androidx.drawerlayout.widget.DrawerLayout$DrawerListener.onDrawerSlide(v2, v4, v5);
        v1 = v1 + -1;
        goto L_0020;
        return;
    }

    protected void method_25368() {
        v19 = this;
        v20 = v28;
        v21 = v29;
        v6 = v1;
        v0 = v19;
        v7 = v20;
        v8 = v21;
        result = androidx.drawerlayout.widget.DrawerLayout.getHeight(v19); // int
        v9 = result;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isContentView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isContentView(v0, v8);
        v10 = result;
        v1 = 0;
        result = androidx.drawerlayout.widget.DrawerLayout.getWidth(v19); // int
        v2 = result;
        result = android.graphics.Canvas.save(v20); // int
        v11 = result;
        v3 = 3;
        if (v10 == null) goto L_00d6;
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v19); // int
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_00c0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v0, v5);
        v6 = result;
        if (v6 == v8) goto L_00ba;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v12 = result;
        if (v12 != null) goto L_00ba;
        // static: androidx.drawerlayout.widget.DrawerLayout.hasOpaqueBackground -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.hasOpaqueBackground(v6);
        v12 = result;
        if (v12 == null) goto L_00ba;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v0, v6);
        v12 = result;
        if (v12 == null) goto L_00ba;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v6);
        v12 = result;
        if (v12 >= v9) goto L_0090;
        goto L_00ba;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v0, v6, v3);
        v12 = result;
        if (v12 == null) goto L_00ac;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v6);
        v12 = result;
        if (v12 <= v1) goto L_00aa;
        v1 = v12;
        goto L_00ba;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v6);
        v12 = result;
        if (v12 >= v2) goto L_00ba;
        v2 = v12;
        v5 = v5 + 1;
        goto L_004e;
        v5 = 0;
        result = androidx.drawerlayout.widget.DrawerLayout.getHeight(v19); // int
        v6 = result;
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v7, v1, v5, v2, v6);
        v12 = v1;
        v13 = v2;
        goto L_00da;
        v12 = v1;
        v13 = v2;
        result = android.view.ViewGroup.drawChild(v19, v20, v21, v22, v23); // boolean
        v14 = result;
        android.graphics.Canvas.restoreToCount(v7, v11);
        v1 = v0.mScrimOpacity; // float
        v2 = 0;
        v4 = cmpl-float(v1, v2);
        if (v4 <= 0) goto L_0164;
        if (v10 == null) goto L_0164;
        v2 = v0.mScrimColor; // int
        v3 = -1.7014118346046923e+38f; // 0xff000000
        v3 &= v2;
        v15 = v3 >>> 24;
        v3 = (float) v15;
        v3 = v3 * v1;
        v6 = (int) v3;
        v1 = v6 << 24;
        v3 = 16777215;
        v2 &= v3;
        v5 = v1 | v2;
        v1 = v0.mScrimPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v1, v5);
        v2 = (float) v12;
        v4 = (float) v13;
        result = androidx.drawerlayout.widget.DrawerLayout.getHeight(v19); // int
        v1 = result;
        v1 = (float) v1;
        v3 = v0.mScrimPaint; // android.graphics.Paint
        v17 = v1;
        v1 = v20;
        v16 = v3;
        v3 = 0;
        v18 = v5;
        v5 = v17;
        v17 = v6;
        v6 = v16;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        goto L_0290;
        v1 = v0.mShadowLeftResolved; // android.graphics.drawable.Drawable
        v5 = 1.0f; // 0x3f800000
        if (v1 == null) goto L_01f4;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v0, v8, v3);
        v1 = result;
        if (v1 == null) goto L_01f4;
        v1 = v0.mShadowLeftResolved; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v1);
        v1 = result;
        result = android.view.View.getRight(v21); // int
        v3 = result;
        v6 = v0.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getEdgeSize -> int
        result = androidx.customview.widget.ViewDragHelper.getEdgeSize(v6);
        v6 = result;
        v15 = (float) v3;
        v4 = (float) v6;
        v15 /= v4;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v15, v5);
        v4 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v2, v4);
        v2 = result;
        v4 = v0.mShadowLeftResolved; // android.graphics.drawable.Drawable
        result = android.view.View.getTop(v21); // int
        v5 = result;
        v15 = v3 + v1;
        v17 = v1;
        result = android.view.View.getBottom(v21); // int
        v1 = result;
        android.graphics.drawable.Drawable.setBounds(v4, v3, v5, v15, v1);
        v1 = v0.mShadowLeftResolved; // android.graphics.drawable.Drawable
        v4 = 255.0f; // 0x437f0000
        v4 = v4 * v2;
        v4 = (int) v4;
        android.graphics.drawable.Drawable.setAlpha(v1, v4);
        v1 = v0.mShadowLeftResolved; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v7);
        goto L_0290;
        v1 = v0.mShadowRightResolved; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0290;
        v1 = 5;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v0, v8, v1);
        v1 = result;
        if (v1 == null) goto L_0290;
        v1 = v0.mShadowRightResolved; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v1);
        v1 = result;
        result = android.view.View.getLeft(v21); // int
        v3 = result;
        result = androidx.drawerlayout.widget.DrawerLayout.getWidth(v19); // int
        v4 = result;
        v4 -= v3;
        v6 = v0.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getEdgeSize -> int
        result = androidx.customview.widget.ViewDragHelper.getEdgeSize(v6);
        v6 = result;
        v15 = (float) v4;
        v2 = (float) v6;
        v15 /= v2;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v15, v5);
        v2 = result;
        v5 = 0;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v5, v2);
        v2 = result;
        v5 = v0.mShadowRightResolved; // android.graphics.drawable.Drawable
        v15 = v3 - v1;
        v17 = v1;
        result = android.view.View.getTop(v21); // int
        v1 = result;
        v18 = v4;
        result = android.view.View.getBottom(v21); // int
        v4 = result;
        android.graphics.drawable.Drawable.setBounds(v5, v15, v1, v3, v4);
        v1 = v0.mShadowRightResolved; // android.graphics.drawable.Drawable
        v4 = 255.0f; // 0x437f0000
        v4 = v4 * v2;
        v4 = (int) v4;
        android.graphics.drawable.Drawable.setAlpha(v1, v4);
        v1 = v0.mShadowRightResolved; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v7);
        return v14;
    }

     void method_25369() {
        v6 = this;
        v7 = v12;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v6);
        v0 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v7, v0);
        v0 = result;
        v0 = v0 & 7;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v6);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_004c;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v6, v2);
        v3 = result;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerViewAbsoluteGravity -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerViewAbsoluteGravity(v6, v3);
        v4 = result;
        v5 = v4 & 7;
        if (v5 != v0) goto L_0046;
        return v3;
        v2 = v2 + 1;
        goto L_0028;
        v2 = 0;
        return v2;
    }

     void method_25370() {
        v6 = this;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003a;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v6, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v4 = v3.openState; // int
        v5 = 1;
        v4 &= v5;
        if (v4 != v5) goto L_0034;
        return v2;
        v1 = v1 + 1;
        goto L_000e;
        v1 = 0;
        return v1;
    }

     void method_25371() {
        v4 = this;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003a;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v4, v1);
        v2 = result;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v4, v2);
        v3 = result;
        if (v3 == null) goto L_0034;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible(v4, v2);
        v3 = result;
        if (v3 == null) goto L_0034;
        return v2;
        v1 = v1 + 1;
        goto L_000e;
        v1 = 0;
        return v1;
    }

    protected void method_25372() {
        v2 = this;
        v0 = new androidx.drawerlayout.widget.DrawerLayout$LayoutParams();
        v1 = -1;
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$LayoutParams(v1, v1); */ androidx.drawerlayout.widget.DrawerLayout$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    public void method_25373() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.drawerlayout.widget.DrawerLayout$LayoutParams();
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getContext -> android.content.Context
        result = androidx.drawerlayout.widget.DrawerLayout.getContext(v2);
        v1 = result;
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$LayoutParams(v1, v3); */ androidx.drawerlayout.widget.DrawerLayout$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected void method_25374() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.drawerlayout.widget.DrawerLayout$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = new androidx.drawerlayout.widget.DrawerLayout$LayoutParams();
        v1 = v3;
        v1 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$LayoutParams(v1); */ androidx.drawerlayout.widget.DrawerLayout$LayoutParams.<init>(v0, v1);
        goto L_0046;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = new androidx.drawerlayout.widget.DrawerLayout$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$LayoutParams(v1); */ androidx.drawerlayout.widget.DrawerLayout$LayoutParams.<init>(v0, v1);
        goto L_0046;
        v0 = new androidx.drawerlayout.widget.DrawerLayout$LayoutParams();
        v0 = /* new androidx.drawerlayout.widget.DrawerLayout$LayoutParams(v3); */ androidx.drawerlayout.widget.DrawerLayout$LayoutParams.<init>(v0, v3);
        return v0;
    }

    public void method_25381() {
        v1 = this;
        v0 = androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION; // static boolean
        if (v0 == null) goto L_0012;
        v0 = v1.mDrawerElevation; // float
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_25382() {
        v3 = this;
        v4 = v9;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v3);
        v0 = result;
        v1 = 3;
        switch (v4) { /* packed/sparse-switch */ }
        goto L_0092;
        v2 = v3.mLockModeEnd; // int
        if (v2 == v1) goto L_0024;
        return v2;
        if (v0 != null) goto L_002e;
        v2 = v3.mLockModeRight; // int
        goto L_0032;
        v2 = v3.mLockModeLeft; // int
        if (v2 == v1) goto L_0092;
        return v2;
        v2 = v3.mLockModeStart; // int
        if (v2 == v1) goto L_0042;
        return v2;
        if (v0 != null) goto L_004c;
        v2 = v3.mLockModeLeft; // int
        goto L_0050;
        v2 = v3.mLockModeRight; // int
        if (v2 == v1) goto L_0092;
        return v2;
        v2 = v3.mLockModeRight; // int
        if (v2 == v1) goto L_0060;
        return v2;
        if (v0 != null) goto L_006a;
        v2 = v3.mLockModeEnd; // int
        goto L_006e;
        v2 = v3.mLockModeStart; // int
        if (v2 == v1) goto L_0092;
        return v2;
        v2 = v3.mLockModeLeft; // int
        if (v2 == v1) goto L_007e;
        return v2;
        if (v0 != null) goto L_0088;
        v2 = v3.mLockModeStart; // int
        goto L_008c;
        v2 = v3.mLockModeEnd; // int
        if (v2 == v1) goto L_0092;
        return v2;
        v1 = 0;
        return v1;
        v0 = v0;
        v0 = v5;
        v128 = v5;
        v0 = -v0;
        v0 = cmp-long(v0, v0);
        v0 = new byte();
        v0 = 0;
        v0 = v0;
    }

    public void method_25383() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v3, v4);
        v0 = result;
        if (v0 == null) goto L_002e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.gravity; // int
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode(v3, v0);
        v1 = result;
        return v1;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is not a drawer";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_25384() {
        v2 = this;
        v3 = v8;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v3, v0);
        v0 = result;
        v1 = 3;
        if (v0 != v1) goto L_0026;
        v1 = v2.mTitleLeft; // java.lang.CharSequence
        return v1;
        v1 = 5;
        if (v0 != v1) goto L_0032;
        v1 = v2.mTitleRight; // java.lang.CharSequence
        return v1;
        v1 = 0;
        return v1;
    }

     void method_25385() {
        v2 = this;
        v3 = v8;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.gravity; // int
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v1 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v0, v1);
        v1 = result;
        return v1;
    }

     void method_25386() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.onScreen; // float
        return v0;
    }

    public void method_25392() {
        v1 = this;
        v0 = v1.mStatusBarBackground; // android.graphics.drawable.Drawable
        return v0;
    }

     void method_25402() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.gravity; // int
        if (v0 != null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_25403() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v2, v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v2, v0);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public void method_25404() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0032;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v1 = v0.openState; // int
        v2 = 1;
        v1 &= v2;
        if (v1 != v2) goto L_002e;
        goto L_0030;
        v2 = 0;
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is not a drawer";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void method_25405() {
        v4 = this;
        v5 = v10;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.gravity; // int
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v5);
        v1 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v0, v1);
        v1 = result;
        v2 = v1 & 3;
        v3 = 1;
        if (v2 == null) goto L_0036;
        return v3;
        v2 = v1 & 5;
        if (v2 == null) goto L_0040;
        return v3;
        v2 = 0;
        return v2;
    }

    public void method_25406() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v2, v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible(v2, v0);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public void method_25407() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0036;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.onScreen; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_0032;
        v0 = 1;
        goto L_0034;
        v0 = 0;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is not a drawer";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void method_25411() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerViewOffset -> float
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerViewOffset(v6, v7);
        v0 = result;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v7);
        v1 = result;
        v2 = (float) v1;
        v2 = v2 * v0;
        v2 = (int) v2;
        v3 = (float) v1;
        v3 = v3 * v8;
        v3 = (int) v3;
        v4 = v3 - v2;
        v5 = 3;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v6, v7, v5);
        v5 = result;
        if (v5 == null) goto L_0044;
        v5 = v4;
        goto L_0046;
        v5 = -v4;
        android.view.View.offsetLeftAndRight(v7, v5);
        androidx.drawerlayout.widget.DrawerLayout.setDrawerViewOffset(v6, v7, v8);
        return;
    }

    protected void method_25412() {
        v1 = this;
        android.view.ViewGroup.onAttachedToWindow(v1);
        v0 = 1;
        v1.mFirstLayout = v0; // boolean
        return;
    }

    protected void method_25413() {
        v1 = this;
        android.view.ViewGroup.onDetachedFromWindow(v1);
        v0 = 1;
        v1.mFirstLayout = v0; // boolean
        return;
    }

    public void method_25414() {
        v4 = this;
        v5 = v10;
        android.view.ViewGroup.onDraw(v4, v5);
        v0 = v4.mDrawStatusBarBackground; // boolean
        if (v0 == null) goto L_0068;
        v0 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0068;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        v2 = 0;
        if (v0 < v1) goto L_0046;
        v0 = v4.mLastInsets; // java.lang.Object
        if (v0 == null) goto L_0042;
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v0);
        v0 = result;
        goto L_0044;
        v0 = 0;
        goto L_0048;
        v0 = 0;
        if (v0 <= 0) goto L_0068;
        v1 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getWidth -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getWidth(v4);
        v3 = result;
        android.graphics.drawable.Drawable.setBounds(v1, v2, v2, v3, v0);
        v1 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v5);
        return;
    }

    public void method_25415() {
        v10 = this;
        v11 = v16;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v11);
        v0 = result;
        v1 = v10.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent -> boolean
        result = androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent(v1, v11);
        v1 = result;
        v2 = v10.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent -> boolean
        result = androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent(v2, v11);
        v2 = result;
        v1 |= v2;
        v2 = 0;
        v3 = 1;
        v4 = 0;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00c2;
        v5 = v10.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        v6 = 3;
        // virtual: androidx.customview.widget.ViewDragHelper.checkTouchSlop -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkTouchSlop(v5, v6);
        v5 = result;
        if (v5 == null) goto L_00c2;
        v5 = v10.mLeftCallback; // androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.removeCallbacks(v5);
        v5 = v10.mRightCallback; // androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.removeCallbacks(v5);
        goto L_00c2;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawers(v10, v3);
        v10.mDisallowInterceptRequested = v4; // boolean
        v10.mChildrenCanceledTouch = v4; // boolean
        goto L_00c2;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v5 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v6 = result;
        v10.mInitialMotionX = v5; // float
        v10.mInitialMotionY = v6; // float
        v7 = v10.mScrimOpacity; // float
        v8 = 0;
        v7 = cmpl-float(v7, v8);
        if (v7 <= 0) goto L_00b8;
        v7 = v10.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        v8 = (int) v5;
        v9 = (int) v6;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v7, v8, v9);
        v7 = result;
        if (v7 == null) goto L_00b8;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isContentView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isContentView(v10, v7);
        v8 = result;
        if (v8 == null) goto L_00b8;
        v2 = 1;
        v10.mDisallowInterceptRequested = v4; // boolean
        v10.mChildrenCanceledTouch = v4; // boolean
        if (v1 != null) goto L_00e2;
        if (v2 != null) goto L_00e2;
        // direct: androidx.drawerlayout.widget.DrawerLayout.hasPeekingDrawer -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.hasPeekingDrawer(v10);
        v5 = result;
        if (v5 != null) goto L_00e2;
        v5 = v10.mChildrenCanceledTouch; // boolean
        if (v5 == null) goto L_00e0;
        goto L_00e2;
        v3 = 0;
        return v3;
        v0 = v0;
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = 6755399441317888L;
    }

    public void method_25416() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 4;
        if (v2 != v0) goto L_0028;
        // direct: androidx.drawerlayout.widget.DrawerLayout.hasVisibleDrawer -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.hasVisibleDrawer(v1);
        v0 = result;
        if (v0 == null) goto L_0028;
        android.view.KeyEvent.startTracking(v3);
        v0 = 1;
        return v0;
        // super: android.view.ViewGroup.onKeyDown -> boolean
        result = android.view.ViewGroup.onKeyDown(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_25417() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 4;
        if (v3 != v0) goto L_003c;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findVisibleDrawer -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findVisibleDrawer(v2);
        v0 = result;
        if (v0 == null) goto L_0030;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode(v2, v0);
        v1 = result;
        if (v1 != null) goto L_0030;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawers(v2);
        if (v0 == null) goto L_0038;
        v1 = 1;
        goto L_003a;
        v1 = 0;
        return v1;
        // super: android.view.ViewGroup.onKeyUp -> boolean
        result = android.view.ViewGroup.onKeyUp(v2, v3, v4);
        v0 = result;
        return v0;
    }

    protected void method_25418() {
        v17 = this;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v21 = v30;
        v22 = v31;
        v0 = v17;
        v1 = 1;
        v0.mInLayout = v1; // boolean
        v2 = v21 - v19;
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v17); // int
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_01ce;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v0, v4);
        v6 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v7 = result;
        v8 = 8;
        if (v7 != v8) goto L_0050;
        goto L_01c4;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v7 = result;
        v7 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isContentView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isContentView(v0, v6);
        v8 = result;
        if (v8 == null) goto L_0096;
        v5 = v7.leftMargin; // int
        v8 = v7.topMargin; // int
        v9 = v7.leftMargin; // int
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v10 = result;
        v9 += v10;
        v10 = v7.topMargin; // int
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v6);
        v11 = result;
        v10 += v11;
        android.view.View.layout(v6, v5, v8, v9, v10);
        goto L_01c4;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v8 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v6);
        v9 = result;
        v10 = 3;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v0, v6, v10);
        v10 = result;
        if (v10 == null) goto L_00d0;
        v10 = -v8;
        v11 = (float) v8;
        v12 = v7.onScreen; // float
        v11 = v11 * v12;
        v11 = (int) v11;
        v10 += v11;
        v11 = v8 + v10;
        v11 = (float) v11;
        v12 = (float) v8;
        v11 /= v12;
        goto L_00ea;
        v10 = (float) v8;
        v11 = v7.onScreen; // float
        v10 = v10 * v11;
        v10 = (int) v10;
        v10 = v2 - v10;
        v11 = v2 - v10;
        v11 = (float) v11;
        v12 = (float) v8;
        v11 /= v12;
        v12 = v7.onScreen; // float
        v12 = cmpl-float(v11, v12);
        if (v12 == null) goto L_00fa;
        v12 = 1;
        goto L_00fc;
        v12 = 0;
        v13 = v7.gravity; // int
        v13 = v13 & 112;
        switch (v13) { /* packed/sparse-switch */ }
        v1 = v7.topMargin; // int
        v5 = v10 + v8;
        v14 = v7.topMargin; // int
        v14 += v9;
        android.view.View.layout(v6, v10, v1, v5, v14);
        goto L_0192;
        v14 = v22 - v20;
        v15 = v7.bottomMargin; // int
        v15 = v14 - v15;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v6);
        v16 = result;
        v15 = v15 - v16;
        v1 = v10 + v8;
        v5 = v7.bottomMargin; // int
        v5 = v14 - v5;
        android.view.View.layout(v6, v10, v15, v1, v5);
        goto L_0192;
        v1 = v22 - v20;
        v5 = v1 - v9;
        v5 = v5 / 2;
        v14 = v7.topMargin; // int
        if (v5 >= v14) goto L_0166;
        v5 = v7.topMargin; // int
        goto L_0182;
        v14 = v5 + v9;
        v15 = v7.bottomMargin; // int
        v15 = v1 - v15;
        if (v14 <= v15) goto L_0182;
        v14 = v7.bottomMargin; // int
        v14 = v1 - v14;
        v5 = v14 - v9;
        v14 = v10 + v8;
        v15 = v5 + v9;
        android.view.View.layout(v6, v10, v5, v14, v15);
        if (v12 == null) goto L_019c;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerViewOffset(v0, v6, v11);
        v1 = v7.onScreen; // float
        v5 = 0;
        v1 = cmpl-float(v1, v5);
        if (v1 <= 0) goto L_01ae;
        v5 = 0;
        goto L_01b0;
        v5 = 4;
        v1 = v5;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v5 = result;
        if (v5 == v1) goto L_01c4;
        android.view.View.setVisibility(v6, v1);
        v4 = v4 + 1;
        v1 = 1;
        goto L_0030;
        v1 = 0;
        v0.mInLayout = v1; // boolean
        v0.mFirstLayout = v1; // boolean
        return;
        v0 = v16;
        v0[v0] = v0;
        // filled-new-array byte()
    }

    protected void method_25419() {
        v20 = this;
        v21 = v27;
        v22 = v28;
        v0 = v20;
        result = android.view.View$MeasureSpec.getMode(v21); // int
        v1 = result;
        result = android.view.View$MeasureSpec.getMode(v22); // int
        v2 = result;
        result = android.view.View$MeasureSpec.getSize(v21); // int
        v3 = result;
        result = android.view.View$MeasureSpec.getSize(v22); // int
        v4 = result;
        v5 = 2.0f; // 0x40000000
        if (v1 != v5) goto L_003c;
        if (v2 == v5) goto L_0078;
        result = androidx.drawerlayout.widget.DrawerLayout.isInEditMode(v20); // boolean
        v6 = result;
        if (v6 == null) goto L_0436;
        v6 = -0.0f; // 0x80000000
        if (v1 != v6) goto L_0056;
        v1 = 2.0f; // 0x40000000
        goto L_0062;
        if (v1 != null) goto L_0062;
        v1 = 2.0f; // 0x40000000
        v3 = 300;
        if (v2 != v6) goto L_006c;
        v2 = 2.0f; // 0x40000000
        goto L_0078;
        if (v2 != null) goto L_0078;
        v2 = 2.0f; // 0x40000000
        v4 = 300;
        androidx.drawerlayout.widget.DrawerLayout.setMeasuredDimension(v0, v3, v4);
        v6 = v0.mLastInsets; // java.lang.Object
        if (v6 == null) goto L_0096;
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v20); // boolean
        v6 = result;
        if (v6 == null) goto L_0096;
        v6 = 1;
        goto L_0098;
        v6 = 0;
        result = androidx.core.view.ViewCompat.getLayoutDirection(v20); // int
        v9 = result;
        v10 = 0;
        v11 = 0;
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v20); // int
        v12 = result;
        v13 = 0;
        if (v13 >= v12) goto L_0434;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v0, v13);
        v14 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v14);
        v15 = result;
        v7 = 8;
        if (v15 != v7) goto L_00e0;
        v17 = v1;
        v18 = v2;
        v19 = v6;
        v2 = 2.0f; // 0x40000000
        v15 = 0;
        goto L_0296;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v7 = result;
        v7 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        if (v6 == null) goto L_0244;
        v5 = v7.gravity; // int
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v5, v9);
        v5 = result;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v14);
        v16 = result;
        v8 = 21;
        if (v16 == null) goto L_01a0;
        v15 = android.os.Build$VERSION.SDK_INT; // static int
        if (v15 < v8) goto L_0190;
        v8 = v0.mLastInsets; // java.lang.Object
        v8 = (android.view.WindowInsets) v0;
        v15 = 3;
        if (v5 != v15) goto L_0152;
        // virtual: android.view.WindowInsets.getSystemWindowInsetLeft -> int
        result = android.view.WindowInsets.getSystemWindowInsetLeft(v8);
        v15 = result;
        v17 = v1;
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v8);
        v1 = result;
        v18 = v2;
        // virtual: android.view.WindowInsets.getSystemWindowInsetBottom -> int
        result = android.view.WindowInsets.getSystemWindowInsetBottom(v8);
        v2 = result;
        v19 = v6;
        v6 = 0;
        // virtual: android.view.WindowInsets.replaceSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.replaceSystemWindowInsets(v8, v15, v1, v6, v2);
        v8 = result;
        goto L_0186;
        v17 = v1;
        v18 = v2;
        v19 = v6;
        v6 = 0;
        v1 = 5;
        if (v5 != v1) goto L_0186;
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v8);
        v1 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetRight -> int
        result = android.view.WindowInsets.getSystemWindowInsetRight(v8);
        v2 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetBottom -> int
        result = android.view.WindowInsets.getSystemWindowInsetBottom(v8);
        v15 = result;
        // virtual: android.view.WindowInsets.replaceSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.replaceSystemWindowInsets(v8, v6, v1, v2, v15);
        v8 = result;
        // virtual: android.view.View.dispatchApplyWindowInsets -> android.view.WindowInsets
        result = android.view.View.dispatchApplyWindowInsets(v14, v8);
        v15 = 0;
        goto L_0252;
        v17 = v1;
        v18 = v2;
        v19 = v6;
        v15 = 0;
        goto L_0252;
        v17 = v1;
        v18 = v2;
        v19 = v6;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        if (v1 < v8) goto L_0240;
        v1 = v0.mLastInsets; // java.lang.Object
        v1 = (android.view.WindowInsets) v0;
        v2 = 3;
        if (v5 != v2) goto L_01e6;
        // virtual: android.view.WindowInsets.getSystemWindowInsetLeft -> int
        result = android.view.WindowInsets.getSystemWindowInsetLeft(v1);
        v2 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v1);
        v6 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetBottom -> int
        result = android.view.WindowInsets.getSystemWindowInsetBottom(v1);
        v8 = result;
        v15 = 0;
        // virtual: android.view.WindowInsets.replaceSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.replaceSystemWindowInsets(v1, v2, v6, v15, v8);
        v1 = result;
        goto L_020e;
        v15 = 0;
        v2 = 5;
        if (v5 != v2) goto L_020e;
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v1);
        v2 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetRight -> int
        result = android.view.WindowInsets.getSystemWindowInsetRight(v1);
        v6 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetBottom -> int
        result = android.view.WindowInsets.getSystemWindowInsetBottom(v1);
        v8 = result;
        // virtual: android.view.WindowInsets.replaceSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.replaceSystemWindowInsets(v1, v15, v2, v6, v8);
        v1 = result;
        // virtual: android.view.WindowInsets.getSystemWindowInsetLeft -> int
        result = android.view.WindowInsets.getSystemWindowInsetLeft(v1);
        v2 = result;
        v7.leftMargin = v2; // int
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v1);
        v2 = result;
        v7.topMargin = v2; // int
        // virtual: android.view.WindowInsets.getSystemWindowInsetRight -> int
        result = android.view.WindowInsets.getSystemWindowInsetRight(v1);
        v2 = result;
        v7.rightMargin = v2; // int
        // virtual: android.view.WindowInsets.getSystemWindowInsetBottom -> int
        result = android.view.WindowInsets.getSystemWindowInsetBottom(v1);
        v2 = result;
        v7.bottomMargin = v2; // int
        goto L_0252;
        v15 = 0;
        goto L_0252;
        v17 = v1;
        v18 = v2;
        v19 = v6;
        v15 = 0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isContentView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isContentView(v0, v14);
        v1 = result;
        if (v1 == null) goto L_02a2;
        v1 = v7.leftMargin; // int
        v1 = v3 - v1;
        v2 = v7.rightMargin; // int
        v1 -= v2;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v1 = result;
        v5 = v7.topMargin; // int
        v5 = v4 - v5;
        v6 = v7.bottomMargin; // int
        v5 -= v6;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v5, v2);
        v5 = result;
        android.view.View.measure(v14, v1, v5);
        v2 = v21;
        v0 = v22;
        goto L_03b6;
        v2 = 2.0f; // 0x40000000
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v0, v14);
        v1 = result;
        if (v1 == null) goto L_03d2;
        v1 = androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION; // static boolean
        if (v1 == null) goto L_02d4;
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v14);
        v1 = result;
        v5 = v0.mDrawerElevation; // float
        v1 = cmpl-float(v1, v5);
        if (v1 == null) goto L_02d4;
        androidx.core.view.ViewCompat.setElevation(v14, v5);
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerViewAbsoluteGravity -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerViewAbsoluteGravity(v0, v14);
        v1 = result;
        v1 = v1 & 7;
        v5 = 3;
        if (v1 != v5) goto L_02ec;
        v6 = 1;
        goto L_02ee;
        v6 = 0;
        v5 = v6;
        if (v5 == null) goto L_02f8;
        if (v10 != null) goto L_0302;
        if (v5 != null) goto L_036a;
        if (v11 != null) goto L_0302;
        goto L_036a;
        v2 = new java.lang.IllegalStateException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v8 = "Child drawer has absolute gravity ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        // static: androidx.drawerlayout.widget.DrawerLayout.gravityToString -> java.lang.String
        result = androidx.drawerlayout.widget.DrawerLayout.gravityToString(v1);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        v8 = " but this ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        v8 = "DrawerLayout";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        v8 = " already has a ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        v8 = "drawer view along that edge";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v2 = /* new java.lang.IllegalStateException(v6); */ java.lang.IllegalStateException.<init>(v2, v6);
        throw v2;
        if (v5 == null) goto L_0372;
        v10 = 1;
        goto L_0374;
        v11 = 1;
        v6 = v0.mMinDrawerMargin; // int
        v8 = v7.leftMargin; // int
        v6 += v8;
        v8 = v7.rightMargin; // int
        v6 += v8;
        v8 = v7.width; // int
        v2 = v21;
        // static: androidx.drawerlayout.widget.DrawerLayout.getChildMeasureSpec -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildMeasureSpec(v2, v6, v8);
        v6 = result;
        v8 = v7.topMargin; // int
        v15 = v7.bottomMargin; // int
        v8 += v15;
        v15 = v7.height; // int
        v0 = v22;
        // static: androidx.drawerlayout.widget.DrawerLayout.getChildMeasureSpec -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildMeasureSpec(v0, v8, v15);
        v8 = result;
        android.view.View.measure(v14, v6, v8);
        v13 = v13 + 1;
        v0 = v20;
        v1 = v17;
        v2 = v18;
        v6 = v19;
        v5 = 2.0f; // 0x40000000
        goto L_00ae;
        v2 = v21;
        v0 = v22;
        v1 = new java.lang.IllegalStateException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Child ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v14);
        v6 = " at index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v13);
        v6 = " does not have a valid layout_gravity - must be Gravity.LEFT, ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = "Gravity.RIGHT or Gravity.NO_GRAVITY";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v1 = /* new java.lang.IllegalStateException(v5); */ java.lang.IllegalStateException.<init>(v1, v5);
        throw v1;
        return;
        v6 = new java.lang.IllegalArgumentException();
        v7 = "DrawerLayout must be measured with MeasureSpec.EXACTLY.";
        v6 = /* new java.lang.IllegalArgumentException(v7); */ java.lang.IllegalArgumentException.<init>(v6, v7);
        throw v6;
    }

    protected void method_25420() {
        v4 = this;
        v5 = v10;
        v0 = (v5 instanceof androidx.drawerlayout.widget.DrawerLayout$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.view.ViewGroup.onRestoreInstanceState(v4, v5);
        return;
        v0 = v5;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$SavedState) v0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.drawerlayout.widget.DrawerLayout$SavedState.getSuperState(v0);
        v1 = result;
        android.view.ViewGroup.onRestoreInstanceState(v4, v1);
        v1 = v0.openDrawerGravity; // int
        if (v1 == null) goto L_004a;
        v1 = v0.openDrawerGravity; // int
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v4, v1);
        v1 = result;
        if (v1 == null) goto L_004a;
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v4, v1);
        v1 = v0.lockModeLeft; // int
        v2 = 3;
        if (v1 == v2) goto L_005e;
        v1 = v0.lockModeLeft; // int
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v4, v1, v2);
        v1 = v0.lockModeRight; // int
        if (v1 == v2) goto L_0072;
        v1 = v0.lockModeRight; // int
        v3 = 5;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v4, v1, v3);
        v1 = v0.lockModeStart; // int
        if (v1 == v2) goto L_008a;
        v1 = v0.lockModeStart; // int
        v3 = 8388611;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v4, v1, v3);
        v1 = v0.lockModeEnd; // int
        if (v1 == v2) goto L_00a2;
        v1 = v0.lockModeEnd; // int
        v2 = 8388613;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v4, v1, v2);
        return;
    }

    public void method_25421() {
        v0 = this;
        v1 = v6;
        androidx.drawerlayout.widget.DrawerLayout.resolveShadowDrawables(v0);
        return;
    }

    protected void method_25422() {
        v11 = this;
        // super: android.view.ViewGroup.onSaveInstanceState -> android.os.Parcelable
        result = android.view.ViewGroup.onSaveInstanceState(v11);
        v0 = result;
        v1 = new androidx.drawerlayout.widget.DrawerLayout$SavedState();
        v1 = /* new androidx.drawerlayout.widget.DrawerLayout$SavedState(v0); */ androidx.drawerlayout.widget.DrawerLayout$SavedState.<init>(v1, v0);
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v11);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_006e;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v11, v3);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v6 = v5.openState; // int
        v7 = 0;
        v8 = 1;
        if (v6 != v8) goto L_0048;
        v6 = 1;
        goto L_004a;
        v6 = 0;
        v9 = v5.openState; // int
        v10 = 2;
        if (v9 != v10) goto L_0056;
        v7 = 1;
        if (v6 != null) goto L_0066;
        if (v7 == null) goto L_0060;
        goto L_0066;
        v3 = v3 + 1;
        goto L_0020;
        v8 = v5.gravity; // int
        v1.openDrawerGravity = v8; // int
        v3 = v11.mLockModeLeft; // int
        v1.lockModeLeft = v3; // int
        v3 = v11.mLockModeRight; // int
        v1.lockModeRight = v3; // int
        v3 = v11.mLockModeStart; // int
        v1.lockModeStart = v3; // int
        v3 = v11.mLockModeEnd; // int
        v1.lockModeEnd = v3; // int
        return v1;
    }

    public void method_25423() {
        v14 = this;
        v15 = v20;
        v0 = v14.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.processTouchEvent(v0, v15);
        v0 = v14.mRightDragger; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.processTouchEvent(v0, v15);
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v15);
        v0 = result;
        v1 = 1;
        v2 = v0 & 255;
        v3 = 1;
        v4 = 0;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00fa;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawers(v14, v3);
        v14.mDisallowInterceptRequested = v4; // boolean
        v14.mChildrenCanceledTouch = v4; // boolean
        goto L_00fa;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v15);
        v2 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v15);
        v5 = result;
        v6 = 1;
        v7 = v14.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        v8 = (int) v2;
        v9 = (int) v5;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v7, v8, v9);
        v7 = result;
        if (v7 == null) goto L_00cc;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isContentView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isContentView(v14, v7);
        v8 = result;
        if (v8 == null) goto L_00cc;
        v8 = v14.mInitialMotionX; // float
        v8 = v2 - v8;
        v9 = v14.mInitialMotionY; // float
        v9 = v5 - v9;
        v10 = v14.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getTouchSlop -> int
        result = androidx.customview.widget.ViewDragHelper.getTouchSlop(v10);
        v10 = result;
        v11 = v8 * v8;
        v12 = v9 * v9;
        v11 += v12;
        v12 = v10 * v10;
        v12 = (float) v12;
        v11 = cmpg-float(v11, v12);
        if (v11 >= 0) goto L_00cc;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findOpenDrawer -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findOpenDrawer(v14);
        v11 = result;
        if (v11 == null) goto L_00cc;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode(v14, v11);
        v12 = result;
        v13 = 2;
        if (v12 != v13) goto L_00c8;
        goto L_00ca;
        v3 = 0;
        v6 = v3;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawers(v14, v6);
        v14.mDisallowInterceptRequested = v4; // boolean
        goto L_00fa;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v15);
        v2 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v15);
        v3 = result;
        v14.mInitialMotionX = v2; // float
        v14.mInitialMotionY = v3; // float
        v14.mDisallowInterceptRequested = v4; // boolean
        v14.mChildrenCanceledTouch = v4; // boolean
        return v1;
        v0 = v0;
        v0 = v0.availMem; // long
        v0 = result;
        v0 = v4;
    }

    public void method_25424() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v1, v2, v0);
        return;
    }

    public void method_25425() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v4, v5);
        v0 = result;
        if (v0 == null) goto L_0020;
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v4, v0, v6);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "No drawer view found with gravity ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: androidx.drawerlayout.widget.DrawerLayout.gravityToString -> java.lang.String
        result = androidx.drawerlayout.widget.DrawerLayout.gravityToString(v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public void method_25426() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v1, v2, v0);
        return;
    }

    public void method_25427() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v4, v5);
        v0 = result;
        if (v0 == null) goto L_00ba;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v1 = v4.mFirstLayout; // boolean
        v2 = 1.0f; // 0x3f800000
        if (v1 == null) goto L_0042;
        v0.onScreen = v2; // float
        v1 = 1;
        v0.openState = v1; // int
        androidx.drawerlayout.widget.DrawerLayout.updateChildrenImportantForAccessibility(v4, v5, v1);
        goto L_00b2;
        v1 = 0;
        if (v6 == null) goto L_009c;
        v2 = v0.openState; // int
        v2 = v2 | 2;
        v0.openState = v2; // int
        v2 = 3;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.checkDrawerViewAbsoluteGravity(v4, v5, v2);
        v2 = result;
        if (v2 == null) goto L_0076;
        v2 = v4.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v3 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v2, v5, v1, v3);
        goto L_00b2;
        v1 = v4.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getWidth -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getWidth(v4);
        v2 = result;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v3 = result;
        v2 -= v3;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v3 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v1, v5, v2, v3);
        goto L_00b2;
        androidx.drawerlayout.widget.DrawerLayout.moveDrawerToOffset(v4, v5, v2);
        v2 = v0.gravity; // int
        androidx.drawerlayout.widget.DrawerLayout.updateDrawerState(v4, v2, v1, v5);
        android.view.View.setVisibility(v5, v1);
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v4);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = " is not a sliding drawer";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_25430() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_000e;
        return;
        v0 = v1.mListeners; // java.util.List
        if (v0 != null) goto L_0018;
        return;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return;
    }

    public void method_25431() {
        v1 = this;
        v2 = v7;
        android.view.ViewGroup.requestDisallowInterceptTouchEvent(v1, v2);
        v1.mDisallowInterceptRequested = v2; // boolean
        if (v2 == null) goto L_001e;
        v0 = 1;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawers(v1, v0);
        return;
    }

    public void method_25432() {
        v1 = this;
        v0 = v1.mInLayout; // boolean
        if (v0 != null) goto L_0012;
        android.view.ViewGroup.requestLayout(v1);
        return;
    }

    public void method_25437() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mLastInsets = v2; // java.lang.Object
        v1.mDrawStatusBarBackground = v3; // boolean
        if (v3 != null) goto L_0028;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getBackground -> android.graphics.drawable.Drawable
        result = androidx.drawerlayout.widget.DrawerLayout.getBackground(v1);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        androidx.drawerlayout.widget.DrawerLayout.setWillNotDraw(v1, v0);
        androidx.drawerlayout.widget.DrawerLayout.requestLayout(v1);
        return;
    }

    public void method_25439() {
        v3 = this;
        v4 = v9;
        v3.mDrawerElevation = v4; // float
        v0 = 0;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildCount -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getChildCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_003e;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getChildAt -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.getChildAt(v3, v0);
        v1 = result;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v3, v1);
        v2 = result;
        if (v2 == null) goto L_0038;
        v2 = v3.mDrawerElevation; // float
        androidx.core.view.ViewCompat.setElevation(v1, v2);
        v0 = v0 + 1;
        goto L_000e;
        return;
    }

    public void method_25440() {
        v1 = this;
        v2 = v7;
        v0 = v1.mListener; // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
        if (v0 == null) goto L_0016;
        androidx.drawerlayout.widget.DrawerLayout.removeDrawerListener(v1, v0);
        if (v2 == null) goto L_0020;
        androidx.drawerlayout.widget.DrawerLayout.addDrawerListener(v1, v2);
        v1.mListener = v2; // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
        return;
    }

    public void method_25441() {
        v1 = this;
        v2 = v7;
        v0 = 3;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v1, v2, v0);
        v0 = 5;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v1, v2, v0);
        return;
    }

    public void method_25442() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v4, v0);
        v0 = result;
        switch (v4) { /* packed/sparse-switch */ }
        goto L_003e;
        v2.mLockModeEnd = v3; // int
        goto L_003e;
        v2.mLockModeStart = v3; // int
        goto L_003e;
        v2.mLockModeRight = v3; // int
        goto L_003e;
        v2.mLockModeLeft = v3; // int
        if (v3 == null) goto L_0058;
        v1 = 3;
        if (v0 != v1) goto L_004e;
        v1 = v2.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        goto L_0052;
        v1 = v2.mRightDragger; // androidx.customview.widget.ViewDragHelper
        androidx.customview.widget.ViewDragHelper.cancel(v1);
        switch (v3) { /* packed/sparse-switch */ }
        goto L_0086;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v2, v0);
        v1 = result;
        if (v1 == null) goto L_0086;
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v2, v1);
        goto L_0086;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity -> android.view.View
        result = androidx.drawerlayout.widget.DrawerLayout.findDrawerWithGravity(v2, v0);
        v1 = result;
        if (v1 == null) goto L_0086;
        androidx.drawerlayout.widget.DrawerLayout.closeDrawer(v2, v1);
        return;
        v0 = v0;
        v0 = v5;
        v128 = v5;
        v0 = -v0;
        v0 = exception;
        v0 = result;
        v0 = v0;
        v0 = v0;
        v0 = v1;
        return;
        v0 = v0;
    }

    public void method_25443() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerView -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerView(v3, v5);
        v0 = result;
        if (v0 == null) goto L_0030;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v0 = v0.gravity; // int
        androidx.drawerlayout.widget.DrawerLayout.setDrawerLockMode(v3, v4, v0);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = " is not a ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "drawer with appropriate layout_gravity";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_25444() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getContext -> android.content.Context
        result = androidx.drawerlayout.widget.DrawerLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        androidx.drawerlayout.widget.DrawerLayout.setDrawerShadow(v1, v0, v3);
        return;
    }

    public void method_25445() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION; // static boolean
        if (v0 == null) goto L_0016;
        return;
        v0 = 8388611;
        v1 = v4 & v0;
        if (v1 != v0) goto L_002a;
        v2.mShadowStart = v3; // android.graphics.drawable.Drawable
        goto L_005c;
        v0 = 8388613;
        v1 = v4 & v0;
        if (v1 != v0) goto L_003e;
        v2.mShadowEnd = v3; // android.graphics.drawable.Drawable
        goto L_005c;
        v0 = v4 & 3;
        v1 = 3;
        if (v0 != v1) goto L_004e;
        v2.mShadowLeft = v3; // android.graphics.drawable.Drawable
        goto L_005c;
        v0 = v4 & 5;
        v1 = 5;
        if (v0 != v1) goto L_006a;
        v2.mShadowRight = v3; // android.graphics.drawable.Drawable
        androidx.drawerlayout.widget.DrawerLayout.resolveShadowDrawables(v2);
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v2);
        return;
        return;
    }

    public void method_25446() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v3, v0);
        v0 = result;
        v1 = 3;
        if (v0 != v1) goto L_002a;
        v2.mTitleLeft = v4; // java.lang.CharSequence
        goto L_0034;
        v1 = 5;
        if (v0 != v1) goto L_0034;
        v2.mTitleRight = v4; // java.lang.CharSequence
        return;
    }

     void method_25447() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v0 = result;
        v0 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v1 = v0.onScreen; // float
        v1 = cmpl-float(v4, v1);
        if (v1 != null) goto L_0026;
        return;
        v0.onScreen = v4; // float
        androidx.drawerlayout.widget.DrawerLayout.dispatchOnDrawerSlide(v2, v3, v4);
        return;
    }

    public void method_25452() {
        v0 = this;
        v1 = v6;
        v0.mScrimColor = v1; // int
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v0);
        return;
    }

    public void method_25453() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_001e;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getContext -> android.content.Context
        result = androidx.drawerlayout.widget.DrawerLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        v1.mStatusBarBackground = v0; // android.graphics.drawable.Drawable
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v1);
        return;
    }

    public void method_25454() {
        v0 = this;
        v1 = v6;
        v0.mStatusBarBackground = v1; // android.graphics.drawable.Drawable
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v0);
        return;
    }

    public void method_25455() {
        v1 = this;
        v2 = v7;
        v0 = new android.graphics.drawable.ColorDrawable();
        v0 = /* new android.graphics.drawable.ColorDrawable(v2); */ android.graphics.drawable.ColorDrawable.<init>(v0, v2);
        v1.mStatusBarBackground = v0; // android.graphics.drawable.Drawable
        androidx.drawerlayout.widget.DrawerLayout.invalidate(v1);
        return;
    }

     void method_25459() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v6.mLeftDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getViewDragState -> int
        result = androidx.customview.widget.ViewDragHelper.getViewDragState(v0);
        v0 = result;
        v1 = v6.mRightDragger; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getViewDragState -> int
        result = androidx.customview.widget.ViewDragHelper.getViewDragState(v1);
        v1 = result;
        v2 = 1;
        if (v0 == v2) goto L_0048;
        if (v1 != v2) goto L_0034;
        goto L_0048;
        v2 = 2;
        if (v0 == v2) goto L_0044;
        if (v1 != v2) goto L_0040;
        goto L_0044;
        v2 = 0;
        goto L_004a;
        v2 = 2;
        goto L_004a;
        v2 = 1;
        if (v9 == null) goto L_008a;
        if (v8 != null) goto L_008a;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v3 = result;
        v3 = (androidx.drawerlayout.widget.DrawerLayout$LayoutParams) v0;
        v4 = v3.onScreen; // float
        v5 = 0;
        v4 = cmpl-float(v4, v5);
        if (v4 != null) goto L_0074;
        androidx.drawerlayout.widget.DrawerLayout.dispatchOnDrawerClosed(v6, v9);
        goto L_008a;
        v4 = v3.onScreen; // float
        v5 = 1.0f; // 0x3f800000
        v4 = cmpl-float(v4, v5);
        if (v4 != null) goto L_008a;
        androidx.drawerlayout.widget.DrawerLayout.dispatchOnDrawerOpened(v6, v9);
        v3 = v6.mDrawerState; // int
        if (v2 == v3) goto L_00ca;
        v6.mDrawerState = v2; // int
        v3 = v6.mListeners; // java.util.List
        if (v3 == null) goto L_00ca;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v3);
        v3 = result;
        v4 = v3 + -1;
        if (v4 < 0) goto L_00ca;
        v5 = v6.mListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v5, v4);
        v5 = result;
        v5 = (androidx.drawerlayout.widget.DrawerLayout$DrawerListener) v0;
        androidx.drawerlayout.widget.DrawerLayout$DrawerListener.onDrawerStateChanged(v5, v2);
        v4 = v4 + -1;
        goto L_00aa;
        return;
    }

}
