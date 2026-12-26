package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/CardView;
public class CardView extends android.widget.FrameLayout {

    // --- Static Fields ---
    private static final int[] COLOR_BACKGROUND_ATTR;
    private static final androidx.cardview.widget.CardViewImpl IMPL;

    // --- Instance Fields ---
    private final androidx.cardview.widget.CardViewDelegate mCardViewDelegate;
    private boolean mCompatPadding;
    final android.graphics.Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final android.graphics.Rect mShadowBounds;
     int mUserSetMinHeight;
     int mUserSetMinWidth;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842801;
        v0[v0] = v2;
        androidx.cardview.widget.CardView.COLOR_BACKGROUND_ATTR = v0; // static int[]
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0032;
        v0 = new androidx.cardview.widget.CardViewApi21Impl();
        v0 = /* new androidx.cardview.widget.CardViewApi21Impl(); */ androidx.cardview.widget.CardViewApi21Impl.<init>(v0);
        androidx.cardview.widget.CardView.IMPL = v0; // static androidx.cardview.widget.CardViewImpl
        goto L_005c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_004e;
        v0 = new androidx.cardview.widget.CardViewApi17Impl();
        v0 = /* new androidx.cardview.widget.CardViewApi17Impl(); */ androidx.cardview.widget.CardViewApi17Impl.<init>(v0);
        androidx.cardview.widget.CardView.IMPL = v0; // static androidx.cardview.widget.CardViewImpl
        goto L_005c;
        v0 = new androidx.cardview.widget.CardViewBaseImpl();
        v0 = /* new androidx.cardview.widget.CardViewBaseImpl(); */ androidx.cardview.widget.CardViewBaseImpl.<init>(v0);
        androidx.cardview.widget.CardView.IMPL = v0; // static androidx.cardview.widget.CardViewImpl
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        androidx.cardview.widget.CardViewImpl.initStatic(v0);
        return;
    }

    public void CardView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.cardview.widget.CardView(v2, v0); */ androidx.cardview.widget.CardView.<init>(v1, v2, v0);
        return;
    }

    public void CardView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.cardview.R$attr.cardViewStyle; // static int
        v1 = /* new androidx.cardview.widget.CardView(v2, v3, v0); */ androidx.cardview.widget.CardView.<init>(v1, v2, v3, v0);
        return;
    }

    public void CardView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v17 = this;
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v0 = v17;
        android.widget.FrameLayout.<init>(v17, v18, v19, v20);
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v0.mContentPadding = v1; // android.graphics.Rect
        v2 = new android.graphics.Rect();
        v2 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v2);
        v0.mShadowBounds = v2; // android.graphics.Rect
        v4 = new androidx.cardview.widget.CardView$1();
        v4 = /* new androidx.cardview.widget.CardView$1(v0); */ androidx.cardview.widget.CardView$1.<init>(v4, v0);
        v0.mCardViewDelegate = v4; // androidx.cardview.widget.CardViewDelegate
        v2 = androidx.cardview.R$styleable.CardView; // static int[]
        v3 = androidx.cardview.R$style.CardView; // static int
        v10 = v18;
        v11 = v19;
        v12 = v20;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v10, v11, v2, v12, v3);
        v2 = result;
        v3 = androidx.cardview.R$styleable.CardView_cardBackgroundColor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v2, v3);
        v3 = result;
        v5 = 0;
        if (v3 == null) goto L_0082;
        v3 = androidx.cardview.R$styleable.CardView_cardBackgroundColor; // static int
        // virtual: android.content.res.TypedArray.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.TypedArray.getColorStateList(v2, v3);
        v3 = result;
        v13 = v3;
        goto L_00f6;
        result = androidx.cardview.widget.CardView.getContext(v17); // android.content.Context
        v3 = result;
        v6 = androidx.cardview.widget.CardView.COLOR_BACKGROUND_ATTR; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v3, v6);
        v3 = result;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v3, v5, v5);
        v6 = result;
        android.content.res.TypedArray.recycle(v3);
        v7 = 3;
        v7 = new float[v7];
        android.graphics.Color.colorToHSV(v6, v7);
        v8 = 2;
        v8 = v0[v7];
        v9 = 0.5f; // 0x3f000000
        v8 = cmpl-float(v8, v9);
        if (v8 <= 0) goto L_00d8;
        result = androidx.cardview.widget.CardView.getResources(v17); // android.content.res.Resources
        v8 = result;
        v9 = androidx.cardview.R$color.cardview_light_background; // static int
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v8, v9);
        v8 = result;
        goto L_00ec;
        result = androidx.cardview.widget.CardView.getResources(v17); // android.content.res.Resources
        v8 = result;
        v9 = androidx.cardview.R$color.cardview_dark_background; // static int
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v8, v9);
        v8 = result;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v8);
        v8 = result;
        v13 = v8;
        v3 = androidx.cardview.R$styleable.CardView_cardCornerRadius; // static int
        v6 = 0;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v2, v3, v6);
        v14 = result;
        v3 = androidx.cardview.R$styleable.CardView_cardElevation; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v2, v3, v6);
        v15 = result;
        v3 = androidx.cardview.R$styleable.CardView_cardMaxElevation; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v2, v3, v6);
        v3 = result;
        v6 = androidx.cardview.R$styleable.CardView_cardUseCompatPadding; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v6, v5);
        v6 = result;
        v0.mCompatPadding = v6; // boolean
        v6 = androidx.cardview.R$styleable.CardView_cardPreventCornerOverlap; // static int
        v7 = 1;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v6, v7);
        v6 = result;
        v0.mPreventCornerOverlap = v6; // boolean
        v6 = androidx.cardview.R$styleable.CardView_contentPadding; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v6, v5);
        v9 = result;
        v6 = androidx.cardview.R$styleable.CardView_contentPaddingLeft; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v6, v9);
        v6 = result;
        v1.left = v6; // int
        v6 = androidx.cardview.R$styleable.CardView_contentPaddingTop; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v6, v9);
        v6 = result;
        v1.top = v6; // int
        v6 = androidx.cardview.R$styleable.CardView_contentPaddingRight; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v6, v9);
        v6 = result;
        v1.right = v6; // int
        v6 = androidx.cardview.R$styleable.CardView_contentPaddingBottom; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v6, v9);
        v6 = result;
        v1.bottom = v6; // int
        v1 = cmpl-float(v15, v3);
        if (v1 <= 0) goto L_0198;
        v3 = v15;
        v1 = v3;
        goto L_019a;
        v1 = v3;
        v3 = androidx.cardview.R$styleable.CardView_android_minWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v3, v5);
        v3 = result;
        v0.mUserSetMinWidth = v3; // int
        v3 = androidx.cardview.R$styleable.CardView_android_minHeight; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v2, v3, v5);
        v3 = result;
        v0.mUserSetMinHeight = v3; // int
        android.content.res.TypedArray.recycle(v2);
        v3 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v5 = v18;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v16 = v9;
        v9 = v1;
        androidx.cardview.widget.CardViewImpl.initialize(v3, v4, v5, v6, v7, v8, v9);
        return;
    }

    static void access$001(androidx.cardview.widget.CardView p0, int p1, int p2, int p3, int p4) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        v4 = p4;
        android.widget.FrameLayout.setPadding(v0, v1, v2, v3, v4);
        return;
    }

    static void access$101(androidx.cardview.widget.CardView p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.widget.FrameLayout.setMinimumWidth(v0, v1);
        return;
    }

    static void access$201(androidx.cardview.widget.CardView p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.widget.FrameLayout.setMinimumHeight(v0, v1);
        return;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // interface: androidx.cardview.widget.CardViewImpl.getBackgroundColor -> android.content.res.ColorStateList
        result = androidx.cardview.widget.CardViewImpl.getBackgroundColor(v0, v1);
        v0 = result;
        return v0;
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup p0, androidx.transition.TransitionValues p1, androidx.transition.TransitionValues p2) {
        v2 = this;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // interface: androidx.cardview.widget.CardViewImpl.getElevation -> float
        result = androidx.cardview.widget.CardViewImpl.getElevation(v0, v1);
        v0 = result;
        return v0;
    }

    public java.lang.String[] getTransitionProperties() {
        v1 = this;
        v0 = v1.mContentPadding; // android.graphics.Rect
        v0 = v0.bottom; // int
        return v0;
    }

    public void CardView() {
        v1 = this;
        v0 = v1.mContentPadding; // android.graphics.Rect
        v0 = v0.left; // int
        return v0;
    }

    public android.graphics.Matrix evaluate(float p0, android.graphics.Matrix p1, android.graphics.Matrix p2) {
        v1 = this;
        v0 = v1.mContentPadding; // android.graphics.Rect
        v0 = v0.right; // int
        return v0;
    }

    public java.lang.Object evaluate(float p0, java.lang.Object p1, java.lang.Object p2) {
        v1 = this;
        v0 = v1.mContentPadding; // android.graphics.Rect
        v0 = v0.top; // int
        return v0;
    }

    public android.graphics.Matrix get(android.widget.ImageView p0) {
        v2 = this;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // interface: androidx.cardview.widget.CardViewImpl.getMaxElevation -> float
        result = androidx.cardview.widget.CardViewImpl.getMaxElevation(v0, v1);
        v0 = result;
        return v0;
    }

    public java.lang.Object get(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mPreventCornerOverlap; // boolean
        return v0;
    }

    public void set(android.widget.ImageView p0, android.graphics.Matrix p1) {
        v2 = this;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // interface: androidx.cardview.widget.CardViewImpl.getRadius -> float
        result = androidx.cardview.widget.CardViewImpl.getRadius(v0, v1);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mCompatPadding; // boolean
        return v0;
    }

    protected void CardView() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = (v0 instanceof androidx.cardview.widget.CardViewApi21Impl) ? 1 : 0;
        if (v1 != null) goto L_00a8;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v6);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_005c;
        v2 = v5.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // interface: androidx.cardview.widget.CardViewImpl.getMinWidth -> float
        result = androidx.cardview.widget.CardViewImpl.getMinWidth(v0, v2);
        v2 = result;
        v2 = (double) v2;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v2, v3);
        v2 = result;
        v2 = (int) v2;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v6);
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v3 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v1);
        v6 = result;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v7);
        v2 = result;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00a0;
        v3 = v5.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // interface: androidx.cardview.widget.CardViewImpl.getMinHeight -> float
        result = androidx.cardview.widget.CardViewImpl.getMinHeight(v0, v3);
        v0 = result;
        v3 = (double) v0;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v3, v4);
        v3 = result;
        v0 = (int) v3;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v7);
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v3);
        v3 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v7 = result;
        android.widget.FrameLayout.onMeasure(v5, v6, v7);
        goto L_00ae;
        android.widget.FrameLayout.onMeasure(v5, v6, v7);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void captureEndValues(androidx.transition.TransitionValues p0) {
        v3 = this;
        v4 = p0;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v3.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v4);
        v2 = result;
        androidx.cardview.widget.CardViewImpl.setBackgroundColor(v0, v1, v2);
        return;
    }

    public void captureStartValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        v3 = p0;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.setBackgroundColor(v0, v1, v3);
        return;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        v3 = p0;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.setElevation(v0, v1, v3);
        return;
    }

    public android.graphics.Matrix centerCropMatrix(android.widget.ImageView p0) {
        v2 = this;
        v3 = p0;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = v2.mContentPadding; // android.graphics.Rect
        android.graphics.Rect.set(v0, v3, v4, v5, v6);
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.updatePadding(v0, v1);
        return;
    }

    public android.graphics.Matrix copyImageMatrix(android.widget.ImageView p0) {
        v2 = this;
        v3 = p0;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.setMaxElevation(v0, v1, v3);
        return;
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup p0, androidx.transition.TransitionValues p1, androidx.transition.TransitionValues p2) {
        v0 = this;
        v1 = p0;
        v0.mUserSetMinHeight = v1; // int
        android.widget.FrameLayout.setMinimumHeight(v0, v1);
        return;
    }

    public android.animation.ObjectAnimator createMatrixAnimator(android.widget.ImageView p0, android.graphics.Matrix p1, android.graphics.Matrix p2) {
        v0 = this;
        v1 = p0;
        v0.mUserSetMinWidth = v1; // int
        android.widget.FrameLayout.setMinimumWidth(v0, v1);
        return;
    }

    public android.animation.ObjectAnimator createNullAnimator(android.widget.ImageView p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public android.graphics.Matrix fitXYMatrix(android.widget.ImageView p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public java.lang.String[] getTransitionProperties() {
        v2 = this;
        v3 = v8;
        v0 = v2.mPreventCornerOverlap; // boolean
        if (v3 == v0) goto L_0022;
        v2.mPreventCornerOverlap = v3; // boolean
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.onPreventCornerOverlapChanged(v0, v1);
        return;
    }

    static {
        v2 = v7;
        v3 = v8;
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.setRadius(v0, v1, v3);
        return;
    }

    public void CardView() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCompatPadding; // boolean
        if (v0 == v3) goto L_0022;
        v2.mCompatPadding = v3; // boolean
        v0 = androidx.cardview.widget.CardView.IMPL; // static androidx.cardview.widget.CardViewImpl
        v1 = v2.mCardViewDelegate; // androidx.cardview.widget.CardViewDelegate
        androidx.cardview.widget.CardViewImpl.onCompatPaddingChanged(v0, v1);
        return;
    }

}
