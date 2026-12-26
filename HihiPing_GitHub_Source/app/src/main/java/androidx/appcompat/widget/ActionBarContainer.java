package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActionBarContainer;
public class ActionBarContainer extends android.widget.FrameLayout {


    // --- Instance Fields ---
    private android.view.View mActionBarView;
     android.graphics.drawable.Drawable mBackground;
    private android.view.View mContextView;
    private int mHeight;
     boolean mIsSplit;
     boolean mIsStacked;
    private boolean mIsTransitioning;
     android.graphics.drawable.Drawable mSplitBackground;
     android.graphics.drawable.Drawable mStackedBackground;
    private android.view.View mTabContainer;

    public void ActionBarContainer(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ActionBarContainer(v2, v0); */ androidx.appcompat.widget.ActionBarContainer.<init>(v1, v2, v0);
        return;
    }

    public void ActionBarContainer(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new android.widget.FrameLayout(v6, v7); */ android.widget.FrameLayout.<init>(v5, v6, v7);
        v0 = new androidx.appcompat.widget.ActionBarBackgroundDrawable();
        v0 = /* new androidx.appcompat.widget.ActionBarBackgroundDrawable(v5); */ androidx.appcompat.widget.ActionBarBackgroundDrawable.<init>(v0, v5);
        androidx.core.view.ViewCompat.setBackground(v5, v0);
        v1 = androidx.appcompat.R$styleable.ActionBar; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v1);
        v1 = result;
        v2 = androidx.appcompat.R$styleable.ActionBar_background; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v2);
        v2 = result;
        v5.mBackground = v2; // android.graphics.drawable.Drawable
        v2 = androidx.appcompat.R$styleable.ActionBar_backgroundStacked; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v2);
        v2 = result;
        v5.mStackedBackground = v2; // android.graphics.drawable.Drawable
        v2 = androidx.appcompat.R$styleable.ActionBar_height; // static int
        v3 = -1;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v2, v3);
        v2 = result;
        v5.mHeight = v2; // int
        // virtual: androidx.appcompat.widget.ActionBarContainer.getId -> int
        result = androidx.appcompat.widget.ActionBarContainer.getId(v5);
        v2 = result;
        v3 = androidx.appcompat.R$id.split_action_bar; // static int
        v4 = 1;
        if (v2 != v3) goto L_0086;
        v5.mIsSplit = v4; // boolean
        v2 = androidx.appcompat.R$styleable.ActionBar_backgroundSplit; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v2);
        v2 = result;
        v5.mSplitBackground = v2; // android.graphics.drawable.Drawable
        android.content.res.TypedArray.recycle(v1);
        v2 = v5.mIsSplit; // boolean
        v3 = 0;
        if (v2 == null) goto L_00a0;
        v2 = v5.mSplitBackground; // android.graphics.drawable.Drawable
        if (v2 != null) goto L_00b2;
        goto L_00b4;
        v2 = v5.mBackground; // android.graphics.drawable.Drawable
        if (v2 != null) goto L_00b2;
        v2 = v5.mStackedBackground; // android.graphics.drawable.Drawable
        if (v2 != null) goto L_00b2;
        goto L_009e;
        v4 = 0;
        androidx.appcompat.widget.ActionBarContainer.setWillNotDraw(v5, v4);
        return;
    }

    private int getMeasuredHeightWithMargins(android.view.View p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v4);
        v1 = result;
        v2 = v0.topMargin; // int
        v1 += v2;
        v2 = v0.bottomMargin; // int
        v1 += v2;
        return v1;
    }

    private boolean isCollapsed(android.view.View p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_002e;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v3);
        v0 = result;
        v1 = 8;
        if (v0 == v1) goto L_002e;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v3);
        v0 = result;
        if (v0 != null) goto L_002a;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

    protected java.lang.String typeToString(int p0) {
        v2 = this;
        android.widget.FrameLayout.drawableStateChanged(v2);
        v0 = v2.mBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0030;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v2.mBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.ActionBarContainer.getDrawableState -> int[]
        result = androidx.appcompat.widget.ActionBarContainer.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        v0 = v2.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0056;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0056;
        v0 = v2.mStackedBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.ActionBarContainer.getDrawableState -> int[]
        result = androidx.appcompat.widget.ActionBarContainer.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        v0 = v2.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_007c;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_007c;
        v0 = v2.mSplitBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.ActionBarContainer.getDrawableState -> int[]
        result = androidx.appcompat.widget.ActionBarContainer.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

    public void ActionBarContainer() {
        v1 = this;
        v0 = v1.mTabContainer; // android.view.View
        return v0;
    }

    public void ActionBarContainer(android.view.inputmethod.InputConnection p0, boolean p1, androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener p2) {
        v1 = this;
        android.widget.FrameLayout.jumpDrawablesToCurrentState(v1);
        v0 = v1.mBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        v0 = v1.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0026;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        v0 = v1.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        return;
    }

    public boolean performPrivateCommand(java.lang.String p0, android.os.Bundle p1) {
        v1 = this;
        android.widget.FrameLayout.onFinishInflate(v1);
        v0 = androidx.appcompat.R$id.action_bar; // static int
        // virtual: androidx.appcompat.widget.ActionBarContainer.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActionBarContainer.findViewById(v1, v0);
        v0 = result;
        v1.mActionBarView = v0; // android.view.View
        v0 = androidx.appcompat.R$id.action_context_bar; // static int
        // virtual: androidx.appcompat.widget.ActionBarContainer.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActionBarContainer.findViewById(v1, v0);
        v0 = result;
        v1.mContextView = v0; // android.view.View
        return;
    }

    public boolean onCommitContent(androidx.core.view.inputmethod.InputContentInfoCompat p0, int p1, android.os.Bundle p2) {
        v1 = this;
        v2 = p0;
        // super: android.widget.FrameLayout.onHoverEvent -> boolean
        result = android.widget.FrameLayout.onHoverEvent(v1, v2);
        v0 = 1;
        return v0;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mIsTransitioning; // boolean
        if (v0 != null) goto L_0022;
        // super: android.widget.FrameLayout.onInterceptTouchEvent -> boolean
        result = android.widget.FrameLayout.onInterceptTouchEvent(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        goto L_0022;
        v0 = 0;
        goto L_0024;
        v0 = 1;
        return v0;
    }

    public void ActionBarContainer() {
        v8 = this;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        android.widget.FrameLayout.onLayout(v8, v9, v10, v11, v12, v13);
        v0 = v8.mTabContainer; // android.view.View
        v1 = 8;
        v2 = 0;
        if (v0 == null) goto L_003c;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v3 = result;
        if (v3 == v1) goto L_003c;
        v3 = 1;
        goto L_003e;
        v3 = 0;
        if (v0 == null) goto L_0082;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v4 = result;
        if (v4 == v1) goto L_0082;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight(v8);
        v1 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v4 = result;
        v4 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v0);
        v5 = result;
        v6 = v1 - v5;
        v7 = v4.bottomMargin; // int
        v6 -= v7;
        v7 = v4.bottomMargin; // int
        v7 = v1 - v7;
        android.view.View.layout(v0, v10, v6, v12, v7);
        v1 = 0;
        v4 = v8.mIsSplit; // boolean
        if (v4 == null) goto L_00b0;
        v4 = v8.mSplitBackground; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_0198;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth(v8);
        v5 = result;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight(v8);
        v6 = result;
        android.graphics.drawable.Drawable.setBounds(v4, v2, v2, v5, v6);
        v1 = 1;
        goto L_0198;
        v4 = v8.mBackground; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_0160;
        v4 = v8.mActionBarView; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v4);
        v4 = result;
        if (v4 != null) goto L_0104;
        v2 = v8.mBackground; // android.graphics.drawable.Drawable
        v4 = v8.mActionBarView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v4 = result;
        v5 = v8.mActionBarView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v5 = result;
        v6 = v8.mActionBarView; // android.view.View
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v6);
        v6 = result;
        v7 = v8.mActionBarView; // android.view.View
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v7);
        v7 = result;
        android.graphics.drawable.Drawable.setBounds(v2, v4, v5, v6, v7);
        goto L_015e;
        v4 = v8.mContextView; // android.view.View
        if (v4 == null) goto L_0154;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v4);
        v4 = result;
        if (v4 != null) goto L_0154;
        v2 = v8.mBackground; // android.graphics.drawable.Drawable
        v4 = v8.mContextView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v4 = result;
        v5 = v8.mContextView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v5 = result;
        v6 = v8.mContextView; // android.view.View
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v6);
        v6 = result;
        v7 = v8.mContextView; // android.view.View
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v7);
        v7 = result;
        android.graphics.drawable.Drawable.setBounds(v2, v4, v5, v6, v7);
        goto L_015e;
        v4 = v8.mBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v4, v2, v2, v2, v2);
        v1 = 1;
        v8.mIsStacked = v3; // boolean
        if (v3 == null) goto L_0198;
        v2 = v8.mStackedBackground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0198;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v0);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v0);
        v7 = result;
        android.graphics.drawable.Drawable.setBounds(v2, v4, v5, v6, v7);
        v1 = 1;
        if (v1 == null) goto L_01a2;
        androidx.appcompat.widget.ActionBarContainer.invalidate(v8);
        return;
    }

    public boolean commitContent(android.view.inputmethod.InputConnection p0, android.view.inputmethod.EditorInfo p1, androidx.core.view.inputmethod.InputContentInfoCompat p2, int p3, android.os.Bundle p4) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mActionBarView; // android.view.View
        v1 = -0.0f; // 0x80000000
        if (v0 != null) goto L_0046;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v7);
        v0 = result;
        if (v0 != v1) goto L_0046;
        v0 = v5.mHeight; // int
        if (v0 < 0) goto L_0046;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v7);
        v2 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v0 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v1);
        v7 = result;
        android.widget.FrameLayout.onMeasure(v5, v6, v7);
        v0 = v5.mActionBarView; // android.view.View
        if (v0 != null) goto L_0056;
        return;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v7);
        v0 = result;
        v2 = v5.mTabContainer; // android.view.View
        if (v2 == null) goto L_00f4;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v2 = result;
        v3 = 8;
        if (v2 == v3) goto L_00f4;
        v2 = 2.0f; // 0x40000000
        if (v0 == v2) goto L_00f4;
        v2 = v5.mActionBarView; // android.view.View
        // direct: androidx.appcompat.widget.ActionBarContainer.isCollapsed -> boolean
        result = androidx.appcompat.widget.ActionBarContainer.isCollapsed(v5, v2);
        v2 = result;
        if (v2 != null) goto L_009c;
        v2 = v5.mActionBarView; // android.view.View
        // direct: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins(v5, v2);
        v2 = result;
        goto L_00bc;
        v2 = v5.mContextView; // android.view.View
        // direct: androidx.appcompat.widget.ActionBarContainer.isCollapsed -> boolean
        result = androidx.appcompat.widget.ActionBarContainer.isCollapsed(v5, v2);
        v2 = result;
        if (v2 != null) goto L_00ba;
        v2 = v5.mContextView; // android.view.View
        // direct: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins(v5, v2);
        v2 = result;
        goto L_00bc;
        v2 = 0;
        if (v0 != v1) goto L_00ca;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v7);
        v1 = result;
        goto L_00d0;
        v1 = 2147483647;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth(v5);
        v3 = result;
        v4 = v5.mTabContainer; // android.view.View
        // direct: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeightWithMargins(v5, v4);
        v4 = result;
        v4 += v2;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v1);
        v4 = result;
        androidx.appcompat.widget.ActionBarContainer.setMeasuredDimension(v5, v3, v4);
        return;
    }

    public android.view.inputmethod.InputConnection createWrapper(android.view.inputmethod.InputConnection p0, android.view.inputmethod.EditorInfo p1, androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener p2) {
        v1 = this;
        v2 = p0;
        // super: android.widget.FrameLayout.onTouchEvent -> boolean
        result = android.widget.FrameLayout.onTouchEvent(v1, v2);
        v0 = 1;
        return v0;
    }

    public java.lang.Object getInputContentInfo() {
        v5 = this;
        v6 = v11;
        v0 = v5.mBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v0 = v5.mBackground; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ActionBarContainer.unscheduleDrawable(v5, v0);
        v5.mBackground = v6; // android.graphics.drawable.Drawable
        if (v6 == null) goto L_006e;
        android.graphics.drawable.Drawable.setCallback(v6, v5);
        v0 = v5.mActionBarView; // android.view.View
        if (v0 == null) goto L_006e;
        v1 = v5.mBackground; // android.graphics.drawable.Drawable
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v0 = result;
        v2 = v5.mActionBarView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v2 = result;
        v3 = v5.mActionBarView; // android.view.View
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v3);
        v3 = result;
        v4 = v5.mActionBarView; // android.view.View
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v4);
        v4 = result;
        android.graphics.drawable.Drawable.setBounds(v1, v0, v2, v3, v4);
        v0 = v5.mIsSplit; // boolean
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0084;
        v0 = v5.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_0096;
        goto L_0098;
        v0 = v5.mBackground; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_0096;
        v0 = v5.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_0096;
        goto L_0082;
        v1 = 0;
        androidx.appcompat.widget.ActionBarContainer.setWillNotDraw(v5, v1);
        androidx.appcompat.widget.ActionBarContainer.invalidate(v5);
        return;
    }

    public android.net.Uri getLinkUri() {
        v4 = this;
        v5 = v10;
        v0 = v4.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v0 = v4.mSplitBackground; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ActionBarContainer.unscheduleDrawable(v4, v0);
        v4.mSplitBackground = v5; // android.graphics.drawable.Drawable
        v0 = 0;
        if (v5 == null) goto L_0058;
        android.graphics.drawable.Drawable.setCallback(v5, v4);
        v1 = v4.mIsSplit; // boolean
        if (v1 == null) goto L_0058;
        v1 = v4.mSplitBackground; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0058;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth(v4);
        v2 = result;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight(v4);
        v3 = result;
        android.graphics.drawable.Drawable.setBounds(v1, v0, v0, v2, v3);
        v1 = v4.mIsSplit; // boolean
        v2 = 1;
        if (v1 == null) goto L_006e;
        v1 = v4.mSplitBackground; // android.graphics.drawable.Drawable
        if (v1 != null) goto L_0080;
        v0 = 1;
        goto L_0080;
        v1 = v4.mBackground; // android.graphics.drawable.Drawable
        if (v1 != null) goto L_0080;
        v1 = v4.mStackedBackground; // android.graphics.drawable.Drawable
        if (v1 != null) goto L_0080;
        goto L_006a;
        androidx.appcompat.widget.ActionBarContainer.setWillNotDraw(v4, v0);
        androidx.appcompat.widget.ActionBarContainer.invalidate(v4);
        return;
    }

    public void releasePermission() {
        v5 = this;
        v6 = v11;
        v0 = v5.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v0 = v5.mStackedBackground; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ActionBarContainer.unscheduleDrawable(v5, v0);
        v5.mStackedBackground = v6; // android.graphics.drawable.Drawable
        if (v6 == null) goto L_0076;
        android.graphics.drawable.Drawable.setCallback(v6, v5);
        v0 = v5.mIsStacked; // boolean
        if (v0 == null) goto L_0076;
        v0 = v5.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0076;
        v1 = v5.mTabContainer; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v1);
        v1 = result;
        v2 = v5.mTabContainer; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v2 = result;
        v3 = v5.mTabContainer; // android.view.View
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v3);
        v3 = result;
        v4 = v5.mTabContainer; // android.view.View
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v4);
        v4 = result;
        android.graphics.drawable.Drawable.setBounds(v0, v1, v2, v3, v4);
        v0 = v5.mIsSplit; // boolean
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_008c;
        v0 = v5.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_009e;
        goto L_00a0;
        v0 = v5.mBackground; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_009e;
        v0 = v5.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_009e;
        goto L_008a;
        v1 = 0;
        androidx.appcompat.widget.ActionBarContainer.setWillNotDraw(v5, v1);
        androidx.appcompat.widget.ActionBarContainer.invalidate(v5);
        return;
    }

    public void requestPermission() {
        v2 = this;
        v3 = v8;
        v0 = v2.mTabContainer; // android.view.View
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.ActionBarContainer.removeView(v2, v0);
        v2.mTabContainer = v3; // android.view.View
        if (v3 == null) goto L_0040;
        androidx.appcompat.widget.ActionBarContainer.addView(v2, v3);
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.ScrollingTabContainerView.getLayoutParams(v3);
        v0 = result;
        v1 = -1;
        v0.width = v1; // int
        v1 = -2;
        v0.height = v1; // int
        v1 = 0;
        androidx.appcompat.widget.ScrollingTabContainerView.setAllowCollapse(v3, v1);
        return;
    }

    public void ActionBarContainer(android.net.Uri p0, android.content.ClipDescription p1, android.net.Uri p2) {
        v1 = this;
        v2 = p0;
        v1.mIsTransitioning = v2; // boolean
        if (v2 == null) goto L_0016;
        v0 = 5.510129769479473e-40f; // 0x00060000
        goto L_001a;
        v0 = 3.6734198463196485e-40f; // 0x00040000
        androidx.appcompat.widget.ActionBarContainer.setDescendantFocusability(v1, v0);
        return;
    }

    public android.content.ClipDescription getDescription() {
        v3 = this;
        v4 = v9;
        android.widget.FrameLayout.setVisibility(v3, v4);
        v0 = 0;
        if (v4 != null) goto L_0018;
        v1 = 1;
        goto L_001a;
        v1 = 0;
        v2 = v3.mBackground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0028;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v1, v0);
        v2 = v3.mStackedBackground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0036;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v1, v0);
        v2 = v3.mSplitBackground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0044;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v1, v0);
        return;
    }

    public android.net.Uri getLinkUri() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void releasePermission() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        if (v4 == null) goto L_001e;
        // super: android.widget.FrameLayout.startActionModeForChild -> android.view.ActionMode
        result = android.widget.FrameLayout.startActionModeForChild(v1, v2, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    protected android.net.Uri getContentUri() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackground; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0018;
        v0 = v1.mIsSplit; // boolean
        if (v0 == null) goto L_0044;
        v0 = v1.mStackedBackground; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0028;
        v0 = v1.mIsStacked; // boolean
        if (v0 != null) goto L_0044;
        v0 = v1.mSplitBackground; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0038;
        v0 = v1.mIsSplit; // boolean
        if (v0 != null) goto L_0044;
        // super: android.widget.FrameLayout.verifyDrawable -> boolean
        result = android.widget.FrameLayout.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0048;
        v0 = 1;
        goto L_004a;
        v0 = 0;
        return v0;
    }

}
