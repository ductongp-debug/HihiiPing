package androidx.appcompat.graphics.drawable;

// Decompiled from: Landroidx/appcompat/graphics/drawable/DrawableContainer;
 class DrawableContainer extends android.graphics.drawable.Drawable implements android.graphics.drawable.Drawable$Callback {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static final boolean DEFAULT_DITHER;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private int mAlpha;
    private java.lang.Runnable mAnimationRunnable;
    private androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback mBlockInvalidateCallback;
    private int mCurIndex;
    private android.graphics.drawable.Drawable mCurrDrawable;
    private androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState mDrawableContainerState;
    private long mEnterAnimationEnd;
    private long mExitAnimationEnd;
    private boolean mHasAlpha;
    private android.graphics.Rect mHotspotBounds;
    private android.graphics.drawable.Drawable mLastDrawable;
    private int mLastIndex;
    private boolean mMutated;

    static {
        v0 = "DrawableContainer";
        androidx.appcompat.graphics.drawable.DrawableContainer.TAG = v0; // static java.lang.String
        return;
    }

     void DrawableContainer() {
        v1 = this;
        v1 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v1);
        v0 = 255;
        v1.mAlpha = v0; // int
        v0 = -1;
        v1.mCurIndex = v0; // int
        v1.mLastIndex = v0; // int
        return;
    }

    private void initializeDrawableForDisplay(android.graphics.drawable.Drawable p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mBlockInvalidateCallback; // androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback();
        v0 = /* new androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback(); */ androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.<init>(v0);
        v5.mBlockInvalidateCallback = v0; // androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback
        v0 = v5.mBlockInvalidateCallback; // androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback
        // virtual: android.graphics.drawable.Drawable.getCallback -> android.graphics.drawable.Drawable$Callback
        result = android.graphics.drawable.Drawable.getCallback(v6);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.wrap -> androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback
        result = androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.wrap(v0, v1);
        v0 = result;
        android.graphics.drawable.Drawable.setCallback(v6, v0);
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mEnterFadeDuration; // int
        if (v0 > 0) goto L_0056;
        v0 = v5.mHasAlpha; // boolean
        if (v0 == null) goto L_0056;
        v0 = v5.mAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v6, v0);
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mHasColorFilter; // boolean
        if (v0 == null) goto L_0072;
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mColorFilter; // android.graphics.ColorFilter
        android.graphics.drawable.Drawable.setColorFilter(v6, v0);
        goto L_00a6;
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mHasTintList; // boolean
        if (v0 == null) goto L_008c;
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v6, v0);
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mHasTintMode; // boolean
        if (v0 == null) goto L_00a6;
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v6, v0);
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.isVisible -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer.isVisible(v5);
        v0 = result;
        v1 = 1;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v6, v0, v1);
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mDither; // boolean
        android.graphics.drawable.Drawable.setDither(v6, v0);
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getState -> int[]
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getState(v5);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v6, v0);
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getLevel -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getLevel(v5);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v6, v0);
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getBounds -> android.graphics.Rect
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getBounds(v5);
        v0 = result;
        android.graphics.drawable.Drawable.setBounds(v6, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0108;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getLayoutDirection -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getLayoutDirection(v5);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setLayoutDirection -> boolean
        result = android.graphics.drawable.Drawable.setLayoutDirection(v6, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0122;
        v0 = v5.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mAutoMirrored; // boolean
        android.graphics.drawable.Drawable.setAutoMirrored(v6, v0);
        v0 = v5.mHotspotBounds; // android.graphics.Rect
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_014c;
        if (v0 == null) goto L_014c;
        v1 = v0.left; // int
        v2 = v0.top; // int
        v3 = v0.right; // int
        v4 = v0.bottom; // int
        android.graphics.drawable.Drawable.setHotspotBounds(v6, v1, v2, v3, v4);
        v0 = v5.mBlockInvalidateCallback; // androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.unwrap -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.unwrap(v0);
        v0 = result;
        android.graphics.drawable.Drawable.setCallback(v6, v0);
        return;
        v0 = exception;
        v1 = v5.mBlockInvalidateCallback; // androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.unwrap -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer$BlockInvalidateCallback.unwrap(v1);
        v1 = result;
        android.graphics.drawable.Drawable.setCallback(v6, v1);
        throw v0;
    }

    private boolean needsMirroring() {
        v2 = this;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.isAutoMirrored -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer.isAutoMirrored(v2);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0020;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getLayoutDirection -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getLayoutDirection(v2);
        v0 = result;
        if (v0 != v1) goto L_0020;
        goto L_0022;
        v1 = 0;
        return v1;
    }

    static int resolveDensity(android.content.res.Resources p0, int p1) {
        v2 = p0;
        v3 = p1;
        if (v2 != null) goto L_0010;
        v0 = v3;
        goto L_001c;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v0 = result;
        v0 = v0.densityDpi; // int
        if (v0 != null) goto L_0026;
        v1 = 160;
        goto L_0028;
        v1 = v0;
        return v1;
    }

     android.graphics.Bitmap createIconWithBackground(int p0, int p1, int p2, int p3) {
        v11 = this;
        v12 = p0;
        v0 = 1;
        v11.mHasAlpha = v0; // boolean
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2 = 0;
        v3 = v11.mCurrDrawable; // android.graphics.drawable.Drawable
        v4 = 255L;
        v6 = 0L;
        if (v3 == null) goto L_007c;
        v8 = v11.mEnterAnimationEnd; // long
        v10 = cmp-long(v8, v6);
        if (v10 == null) goto L_0080;
        v10 = cmp-long(v8, v0);
        if (v10 > 0) goto L_004c;
        v8 = v11.mAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v3, v8);
        v11.mEnterAnimationEnd = v6; // long
        goto L_0080;
        v8 -= v0;
        v8 = v8 * v4;
        v3 = (int) v8;
        v8 = v11.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v8 = v8.mEnterFadeDuration; // int
        v3 /= v8;
        v8 = v11.mCurrDrawable; // android.graphics.drawable.Drawable
        v9 = v3 - 255;
        v10 = v11.mAlpha; // int
        v9 = v9 * v10;
        v9 = v9 / 255;
        android.graphics.drawable.Drawable.setAlpha(v8, v9);
        v2 = 1;
        goto L_0080;
        v11.mEnterAnimationEnd = v6; // long
        v3 = v11.mLastDrawable; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_00e2;
        v8 = v11.mExitAnimationEnd; // long
        v10 = cmp-long(v8, v6);
        if (v10 == null) goto L_00e6;
        v10 = cmp-long(v8, v0);
        if (v10 > 0) goto L_00b6;
        v4 = 0;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v3, v4, v4);
        v3 = 0;
        v11.mLastDrawable = v3; // android.graphics.drawable.Drawable
        v3 = -1;
        v11.mLastIndex = v3; // int
        v11.mExitAnimationEnd = v6; // long
        goto L_00e6;
        v8 -= v0;
        v8 = v8 * v4;
        v3 = (int) v8;
        v4 = v11.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v4 = v4.mExitFadeDuration; // int
        v3 /= v4;
        v4 = v11.mLastDrawable; // android.graphics.drawable.Drawable
        v5 = v11.mAlpha; // int
        v5 = v5 * v3;
        v5 = v5 / 255;
        android.graphics.drawable.Drawable.setAlpha(v4, v5);
        v2 = 1;
        goto L_00e6;
        v11.mExitAnimationEnd = v6; // long
        if (v12 == null) goto L_00fe;
        if (v2 == null) goto L_00fe;
        v3 = v11.mAnimationRunnable; // java.lang.Runnable
        v4 = 16L;
        v4 += v0;
        androidx.appcompat.graphics.drawable.DrawableContainer.scheduleSelf(v11, v3, v4, v5);
        return;
    }

    public void hideNormalContent(android.widget.RemoteViews p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.applyTheme(v0, v2);
        return;
    }

    public android.widget.RemoteViews makeBigContentView(androidx.core.app.NotificationBuilderWithBuilderAccessor p0) {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.canApplyTheme -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.canApplyTheme(v0);
        v0 = result;
        return v0;
    }

     android.widget.RemoteViews makeContentView(androidx.core.app.NotificationBuilderWithBuilderAccessor p0) {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.clearMutated(v0);
        v0 = 0;
        v1.mMutated = v0; // boolean
        return;
    }

     android.widget.RemoteViews makeHeadsUpContentView(androidx.core.app.NotificationBuilderWithBuilderAccessor p0) {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        return v0;
    }

    public void restoreFromCompatExtras(android.os.Bundle p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        android.graphics.drawable.Drawable.draw(v0, v2);
        v0 = v1.mLastDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0024;
        android.graphics.drawable.Drawable.draw(v0, v2);
        return;
    }

    public void setBuilder(androidx.core.app.NotificationCompat$Builder p0) {
        v1 = this;
        v0 = v1.mAlpha; // int
        return v0;
    }

    public void DrawableContainer(android.app.Notification p0) {
        v2 = this;
        // super: android.graphics.drawable.Drawable.getChangingConfigurations -> int
        result = android.graphics.drawable.Drawable.getChangingConfigurations(v2);
        v0 = result;
        v1 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getChangingConfigurations -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getChangingConfigurations(v1);
        v1 = result;
        v0 |= v1;
        return v0;
    }

    public final androidx.core.app.NotificationCompat$WearableExtender addAction(androidx.core.app.NotificationCompat$Action p0) {
        v2 = this;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.canConstantState -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.canConstantState(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getChangingConfigurations -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getChangingConfigurations(v2);
        v1 = result;
        v0.mChangingConfigurations = v1; // int
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        return v0;
        v0 = 0;
        return v0;
    }

    public androidx.core.app.NotificationCompat$WearableExtender addActions(java.util.List p0) {
        v1 = this;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

     androidx.core.app.NotificationCompat$WearableExtender addPage(android.app.Notification p0) {
        v1 = this;
        v0 = v1.mCurIndex; // int
        return v0;
    }

    public androidx.core.app.NotificationCompat$WearableExtender addPages(java.util.List p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mHotspotBounds; // android.graphics.Rect
        if (v0 == null) goto L_0018;
        android.graphics.Rect.set(v2, v0);
        goto L_001e;
        android.graphics.drawable.Drawable.getHotspotBounds(v1, v2);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender clearActions() {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantHeight -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantHeight(v0);
        v0 = result;
        return v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v0 = result;
        goto L_0036;
        v0 = -1;
        return v0;
    }

    public androidx.core.app.NotificationCompat$WearableExtender clearPages() {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantWidth -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantWidth(v0);
        v0 = result;
        return v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        goto L_0036;
        v0 = -1;
        return v0;
    }

    public androidx.core.app.NotificationCompat$Builder extend(androidx.core.app.NotificationCompat$Builder p0) {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantMinimumHeight -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantMinimumHeight(v0);
        v0 = result;
        return v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        // virtual: android.graphics.drawable.Drawable.getMinimumHeight -> int
        result = android.graphics.drawable.Drawable.getMinimumHeight(v0);
        v0 = result;
        goto L_0036;
        v0 = 0;
        return v0;
    }

    public android.app.Notification$Action getActionFromActionCompat(androidx.core.app.NotificationCompat$Action p0) {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isConstantSize(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantMinimumWidth -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantMinimumWidth(v0);
        v0 = result;
        return v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        // virtual: android.graphics.drawable.Drawable.getMinimumWidth -> int
        result = android.graphics.drawable.Drawable.getMinimumWidth(v0);
        v0 = result;
        goto L_0036;
        v0 = 0;
        return v0;
    }

    public java.util.List getActions() {
        v1 = this;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0028;
        // virtual: android.graphics.drawable.Drawable.isVisible -> boolean
        result = android.graphics.drawable.Drawable.isVisible(v0);
        v0 = result;
        if (v0 != null) goto L_001a;
        goto L_0028;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getOpacity -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getOpacity(v0);
        v0 = result;
        goto L_002a;
        v0 = -2;
        return v0;
    }

    public android.graphics.Bitmap getBackground() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        android.graphics.drawable.Drawable.getOutline(v0, v2);
        return;
    }

    public java.lang.String getBridgeTag() {
        v4 = this;
        v5 = v10;
        v0 = v4.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantPadding -> android.graphics.Rect
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getConstantPadding(v0);
        v0 = result;
        if (v0 == null) goto L_0040;
        android.graphics.Rect.set(v5, v0);
        v1 = v0.left; // int
        v2 = v0.top; // int
        v1 |= v2;
        v2 = v0.bottom; // int
        v1 |= v2;
        v2 = v0.right; // int
        v1 |= v2;
        if (v1 == null) goto L_003c;
        v1 = 1;
        goto L_003e;
        v1 = 0;
        goto L_005a;
        v1 = v4.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0052;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v1, v5);
        v1 = result;
        goto L_005a;
        // super: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v4, v5);
        v1 = result;
        // direct: androidx.appcompat.graphics.drawable.DrawableContainer.needsMirroring -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer.needsMirroring(v4);
        v2 = result;
        if (v2 == null) goto L_0076;
        v2 = v5.left; // int
        v3 = v5.right; // int
        v5.left = v3; // int
        v5.right = v2; // int
        return v1;
    }

    public int getContentIconGravity() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        if (v0 == null) goto L_0016;
        androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.invalidateCache(v0);
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0038;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCallback -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCallback(v1);
        v0 = result;
        if (v0 == null) goto L_0038;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCallback -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCallback(v1);
        v0 = result;
        android.graphics.drawable.Drawable$Callback.invalidateDrawable(v0, v1);
        return;
    }

    public int getCustomContentHeight() {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mAutoMirrored; // boolean
        return v0;
    }

    public int getCustomSizePreset() {
        v1 = this;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isStateful -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.isStateful(v0);
        v0 = result;
        return v0;
    }

    public android.app.PendingIntent getDisplayIntent() {
        v6 = this;
        v0 = 0;
        v1 = v6.mLastDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0022;
        android.graphics.drawable.Drawable.jumpToCurrentState(v1);
        v1 = 0;
        v6.mLastDrawable = v1; // android.graphics.drawable.Drawable
        v1 = -1;
        v6.mLastIndex = v1; // int
        v0 = 1;
        v1 = v6.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0046;
        android.graphics.drawable.Drawable.jumpToCurrentState(v1);
        v1 = v6.mHasAlpha; // boolean
        if (v1 == null) goto L_0046;
        v1 = v6.mCurrDrawable; // android.graphics.drawable.Drawable
        v2 = v6.mAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v1, v2);
        v1 = v6.mExitAnimationEnd; // long
        v3 = 0L;
        v5 = cmp-long(v1, v3);
        if (v5 == null) goto L_005c;
        v6.mExitAnimationEnd = v3; // long
        v0 = 1;
        v1 = v6.mEnterAnimationEnd; // long
        v5 = cmp-long(v1, v3);
        if (v5 == null) goto L_006e;
        v6.mEnterAnimationEnd = v3; // long
        v0 = 1;
        if (v0 == null) goto L_0078;
        androidx.appcompat.graphics.drawable.DrawableContainer.invalidateSelf(v6);
        return;
    }

    public int getGravity() {
        v2 = this;
        v0 = v2.mMutated; // boolean
        if (v0 != null) goto L_0032;
        // super: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v0 = result;
        if (v0 != v2) goto L_0032;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.cloneConstantState -> androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        result = androidx.appcompat.graphics.drawable.DrawableContainer.cloneConstantState(v2);
        v0 = result;
        androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.mutate(v0);
        androidx.appcompat.graphics.drawable.DrawableContainer.setConstantState(v2, v0);
        v1 = 1;
        v2.mMutated = v1; // boolean
        return v2;
    }

    protected boolean getHintAvoidBackgroundClipping() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLastDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0024;
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        return;
    }

    public boolean getHintContentIntentLaunchesActivity() {
        v2 = this;
        v3 = v8;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCurrentIndex -> int
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCurrentIndex(v2);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.setLayoutDirection -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.setLayoutDirection(v0, v3, v1);
        v0 = result;
        return v0;
    }

    protected boolean getHintHideIcon() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLastDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v0, v2);
        v0 = result;
        return v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_002c;
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    protected int getHintScreenTimeout() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLastDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        v0 = result;
        return v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_002c;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.util.List getPages() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v0;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0032;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCallback -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCallback(v1);
        v0 = result;
        if (v0 == null) goto L_0032;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCallback -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCallback(v1);
        v0 = result;
        android.graphics.drawable.Drawable$Callback.scheduleDrawable(v0, v1, v3, v4, v5);
        return;
    }

     androidx.core.app.NotificationCompat$WearableExtender setBackground(android.graphics.Bitmap p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.mCurIndex; // int
        v1 = 0;
        if (v9 != v0) goto L_0014;
        return v1;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v2 = result;
        v0 = v8.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mExitFadeDuration; // int
        v4 = -1;
        v5 = 0;
        v6 = 0L;
        if (v0 <= 0) goto L_0072;
        v0 = v8.mLastDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_003e;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v1, v1);
        v0 = v8.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0064;
        v8.mLastDrawable = v0; // android.graphics.drawable.Drawable
        v0 = v8.mCurIndex; // int
        v8.mLastIndex = v0; // int
        v0 = v8.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mExitFadeDuration; // int
        v0 = (long) v0;
        v0 += v2;
        v8.mExitAnimationEnd = v0; // long
        goto L_0080;
        v8.mLastDrawable = v5; // android.graphics.drawable.Drawable
        v8.mLastIndex = v4; // int
        v8.mExitAnimationEnd = v6; // long
        goto L_0080;
        v0 = v8.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0080;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v1, v1);
        if (v9 < 0) goto L_00cc;
        v0 = v8.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mNumChildren; // int
        if (v9 >= v0) goto L_00cc;
        v0 = v8.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getChild -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getChild(v0, v9);
        v0 = result;
        v8.mCurrDrawable = v0; // android.graphics.drawable.Drawable
        v8.mCurIndex = v9; // int
        if (v0 == null) goto L_00ca;
        v1 = v8.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = v1.mEnterFadeDuration; // int
        if (v1 <= 0) goto L_00c4;
        v1 = v8.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = v1.mEnterFadeDuration; // int
        v4 = (long) v1;
        v4 += v2;
        v8.mEnterAnimationEnd = v4; // long
        androidx.appcompat.graphics.drawable.DrawableContainer.initializeDrawableForDisplay(v8, v0);
        goto L_00d4;
        v8.mCurrDrawable = v5; // android.graphics.drawable.Drawable
        v8.mCurIndex = v4; // int
        v0 = v8.mEnterAnimationEnd; // long
        v4 = 1;
        v5 = cmp-long(v0, v6);
        if (v5 != null) goto L_00ee;
        v0 = v8.mExitAnimationEnd; // long
        v5 = cmp-long(v0, v6);
        if (v5 == null) goto L_0112;
        v0 = v8.mAnimationRunnable; // java.lang.Runnable
        if (v0 != null) goto L_0106;
        v0 = new androidx.appcompat.graphics.drawable.DrawableContainer$1();
        v0 = /* new androidx.appcompat.graphics.drawable.DrawableContainer$1(v8); */ androidx.appcompat.graphics.drawable.DrawableContainer$1.<init>(v0, v8);
        v8.mAnimationRunnable = v0; // java.lang.Runnable
        goto L_010c;
        androidx.appcompat.graphics.drawable.DrawableContainer.unscheduleSelf(v8, v0);
        androidx.appcompat.graphics.drawable.DrawableContainer.animate(v8, v4);
        androidx.appcompat.graphics.drawable.DrawableContainer.invalidateSelf(v8);
        return v4;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setBridgeTag(java.lang.String p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mHasAlpha; // boolean
        if (v0 == null) goto L_0018;
        v0 = v6.mAlpha; // int
        if (v0 == v7) goto L_004a;
        v0 = 1;
        v6.mHasAlpha = v0; // boolean
        v6.mAlpha = v7; // int
        v0 = v6.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_004a;
        v1 = v6.mEnterAnimationEnd; // long
        v3 = 0L;
        v5 = cmp-long(v1, v3);
        if (v5 != null) goto L_0042;
        android.graphics.drawable.Drawable.setAlpha(v0, v7);
        goto L_004a;
        v0 = 0;
        androidx.appcompat.graphics.drawable.DrawableContainer.animate(v6, v0);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setContentAction(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mAutoMirrored; // boolean
        if (v0 == v3) goto L_0032;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mAutoMirrored = v3; // boolean
        v0 = v2.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0032;
        v1 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = v1.mAutoMirrored; // boolean
        androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setContentIcon(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = 1;
        v0.mHasColorFilter = v1; // boolean
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mColorFilter; // android.graphics.ColorFilter
        if (v0 == v3) goto L_0034;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mColorFilter = v3; // android.graphics.ColorFilter
        v0 = v2.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        android.graphics.drawable.Drawable.setColorFilter(v0, v3);
        return;
    }

    protected androidx.core.app.NotificationCompat$WearableExtender setContentIconGravity(int p0) {
        v1 = this;
        v2 = p0;
        v1.mDrawableContainerState = v2; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v1.mCurIndex; // int
        if (v0 < 0) goto L_002a;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getChild -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.getChild(v2, v0);
        v0 = result;
        v1.mCurrDrawable = v0; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_002a;
        androidx.appcompat.graphics.drawable.DrawableContainer.initializeDrawableForDisplay(v1, v0);
        v0 = -1;
        v1.mLastIndex = v0; // int
        v0 = 0;
        v1.mLastDrawable = v0; // android.graphics.drawable.Drawable
        return;
    }

     androidx.core.app.NotificationCompat$WearableExtender setContentIntentAvailableOffline(boolean p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.selectDrawable -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer.selectDrawable(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setCustomContentHeight(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mDither; // boolean
        if (v0 == v3) goto L_0032;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mDither = v3; // boolean
        v0 = v2.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0032;
        v1 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = v1.mDither; // boolean
        android.graphics.drawable.Drawable.setDither(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setCustomSizePreset(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mEnterFadeDuration = v2; // int
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setDismissalId(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mExitFadeDuration = v2; // int
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setDisplayIntent(android.app.PendingIntent p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v2, v3);
        return;
    }

    public void setFlag(int p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v12;
        v5 = v13;
        v0 = v1.mHotspotBounds; // android.graphics.Rect
        if (v0 != null) goto L_002c;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(v2, v3, v4, v5); */ android.graphics.Rect.<init>(v0, v2, v3, v4, v5);
        v1.mHotspotBounds = v0; // android.graphics.Rect
        goto L_0032;
        android.graphics.Rect.set(v0, v2, v3, v4, v5);
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0040;
        androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(v0, v2, v3, v4, v5);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setGravity(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = 1;
        v0.mHasTintList = v1; // boolean
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mTintList; // android.content.res.ColorStateList
        if (v0 == v3) goto L_0030;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mTintList = v3; // android.content.res.ColorStateList
        v0 = v2.mCurrDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v3);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setHintAmbientBigPicture(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v1 = 1;
        v0.mHasTintMode = v1; // boolean
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == v3) goto L_0030;
        v0 = v2.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        v0.mTintMode = v3; // android.graphics.PorterDuff$Mode
        v0 = v2.mCurrDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v3);
        return;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setHintAvoidBackgroundClipping(boolean p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // super: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v3, v4);
        v0 = result;
        v1 = v2.mLastDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0022;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v3, v4);
        v1 = v2.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0030;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v3, v4);
        return v0;
    }

    public androidx.core.app.NotificationCompat$WearableExtender setHintContentIntentLaunchesActivity(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mCurrDrawable; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_002e;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCallback -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCallback(v1);
        v0 = result;
        if (v0 == null) goto L_002e;
        // virtual: androidx.appcompat.graphics.drawable.DrawableContainer.getCallback -> android.graphics.drawable.Drawable$Callback
        result = androidx.appcompat.graphics.drawable.DrawableContainer.getCallback(v1);
        v0 = result;
        android.graphics.drawable.Drawable$Callback.unscheduleDrawable(v0, v1, v3);
        return;
    }

    final androidx.core.app.NotificationCompat$WearableExtender setHintScreenTimeout(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawableContainerState; // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState.updateDensity(v0, v2);
        return;
    }

}

// --- Inner/Anonymous class: DrawableContainer$1 ---
// Decompiled from: Landroidx/appcompat/graphics/drawable/DrawableContainer$1;
 class DrawableContainer$1 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.appcompat.graphics.drawable.DrawableContainer this$0;

     void 1(androidx.appcompat.graphics.drawable.DrawableContainer p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.graphics.drawable.DrawableContainer
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setFullScreenIntent(android.app.PendingIntent p0, boolean p1) {
        v2 = this;
        v0 = v2.this$0; // androidx.appcompat.graphics.drawable.DrawableContainer
        v1 = 1;
        androidx.appcompat.graphics.drawable.DrawableContainer.animate(v0, v1);
        v0 = v2.this$0; // androidx.appcompat.graphics.drawable.DrawableContainer
        androidx.appcompat.graphics.drawable.DrawableContainer.invalidateSelf(v0);
        return;
    }

}

// --- Inner/Anonymous class: DrawableContainer$BlockInvalidateCallback ---
// Decompiled from: Landroidx/appcompat/graphics/drawable/DrawableContainer$BlockInvalidateCallback;
 class DrawableContainer$BlockInvalidateCallback implements android.graphics.drawable.Drawable$Callback {


    // --- Instance Fields ---
    private android.graphics.drawable.Drawable$Callback mCallback;

     void BlockInvalidateCallback() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setLargeIcon(android.graphics.Bitmap p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setLights(int p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v0;
        v0 = v1.mCallback; // android.graphics.drawable.Drawable$Callback
        if (v0 == null) goto L_001e;
        android.graphics.drawable.Drawable$Callback.scheduleDrawable(v0, v2, v3, v4, v5);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setLocalOnly(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mCallback; // android.graphics.drawable.Drawable$Callback
        if (v0 == null) goto L_001a;
        android.graphics.drawable.Drawable$Callback.unscheduleDrawable(v0, v2, v3);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setNumber(int p0) {
        v2 = this;
        v0 = v2.mCallback; // android.graphics.drawable.Drawable$Callback
        v1 = 0;
        v2.mCallback = v1; // android.graphics.drawable.Drawable$Callback
        return v0;
    }

    public androidx.core.app.NotificationCompat$Builder setOngoing(boolean p0) {
        v0 = this;
        v1 = p0;
        v0.mCallback = v1; // android.graphics.drawable.Drawable$Callback
        return v0;
    }

}
