package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/DropDownListView;
 class DropDownListView extends android.widget.ListView {

    // --- Static Fields ---
    public static final int INVALID_POSITION;
    public static final int NO_POSITION;

    // --- Instance Fields ---
    private androidx.core.view.ViewPropertyAnimatorCompat mClickAnimation;
    private boolean mDrawsInPressedState;
    private boolean mHijackFocus;
    private java.lang.reflect.Field mIsChildViewEnabled;
    private boolean mListSelectionHidden;
    private int mMotionPosition;
     androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable mResolveHoverRunnable;
    private androidx.core.widget.ListViewAutoScrollHelper mScrollHelper;
    private int mSelectionBottomPadding;
    private int mSelectionLeftPadding;
    private int mSelectionRightPadding;
    private int mSelectionTopPadding;
    private androidx.appcompat.widget.DropDownListView$GateKeeperDrawable mSelector;
    private final android.graphics.Rect mSelectorRect;

     void DropDownListView(android.content.Context p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = androidx.appcompat.R$attr.dropDownListViewStyle; // static int
        v1 = 0;
        v2 = /* new android.widget.ListView(v3, v1, v0); */ android.widget.ListView.<init>(v2, v3, v1, v0);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mSelectorRect = v0; // android.graphics.Rect
        v0 = 0;
        v2.mSelectionLeftPadding = v0; // int
        v2.mSelectionTopPadding = v0; // int
        v2.mSelectionRightPadding = v0; // int
        v2.mSelectionBottomPadding = v0; // int
        v2.mHijackFocus = v4; // boolean
        androidx.appcompat.widget.DropDownListView.setCacheColorHint(v2, v0);
        v0 = android.widget.AbsListView.class;
        v1 = "mIsChildViewEnabled";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v1);
        v0 = result;
        v2.mIsChildViewEnabled = v0; // java.lang.reflect.Field
        v1 = 1;
        java.lang.reflect.Field.setAccessible(v0, v1);
        goto L_006a;
        v0 = exception;
        java.lang.NoSuchFieldException.printStackTrace(v0);
        return;
    }

    private void clearPressedItem() {
        v3 = this;
        v0 = 0;
        v3.mDrawsInPressedState = v0; // boolean
        androidx.appcompat.widget.DropDownListView.setPressed(v3, v0);
        androidx.appcompat.widget.DropDownListView.drawableStateChanged(v3);
        v1 = v3.mMotionPosition; // int
        // virtual: androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition -> int
        result = androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition(v3);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.appcompat.widget.DropDownListView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.DropDownListView.getChildAt(v3, v1);
        v1 = result;
        if (v1 == null) goto L_0036;
        android.view.View.setPressed(v1, v0);
        v0 = v3.mClickAnimation; // androidx.core.view.ViewPropertyAnimatorCompat
        if (v0 == null) goto L_004a;
        androidx.core.view.ViewPropertyAnimatorCompat.cancel(v0);
        v0 = 0;
        v3.mClickAnimation = v0; // androidx.core.view.ViewPropertyAnimatorCompat
        return;
    }

    private void clickPressedItem(android.view.View p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.appcompat.widget.DropDownListView.getItemIdAtPosition -> long
        result = androidx.appcompat.widget.DropDownListView.getItemIdAtPosition(v2, v4);
        v0 = result;
        // virtual: androidx.appcompat.widget.DropDownListView.performItemClick -> boolean
        result = androidx.appcompat.widget.DropDownListView.performItemClick(v2, v3, v4, v0, v1);
        return;
    }

    private void drawSelectorCompat(android.graphics.Canvas p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSelectorRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0034;
        // virtual: androidx.appcompat.widget.DropDownListView.getSelector -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.DropDownListView.getSelector(v2);
        v0 = result;
        if (v0 == null) goto L_0034;
        v1 = v2.mSelectorRect; // android.graphics.Rect
        android.graphics.drawable.Drawable.setBounds(v0, v1);
        android.graphics.drawable.Drawable.draw(v0, v3);
        return;
    }

    private void positionSelectorCompat(int p0, android.view.View p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mSelectorRect; // android.graphics.Rect
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v7);
        v1 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v2 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v7);
        v3 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v7);
        v4 = result;
        android.graphics.Rect.set(v0, v1, v2, v3, v4);
        v1 = v0.left; // int
        v2 = v5.mSelectionLeftPadding; // int
        v1 -= v2;
        v0.left = v1; // int
        v1 = v0.top; // int
        v2 = v5.mSelectionTopPadding; // int
        v1 -= v2;
        v0.top = v1; // int
        v1 = v0.right; // int
        v2 = v5.mSelectionRightPadding; // int
        v1 += v2;
        v0.right = v1; // int
        v1 = v0.bottom; // int
        v2 = v5.mSelectionBottomPadding; // int
        v1 += v2;
        v0.bottom = v1; // int
        v1 = v5.mIsChildViewEnabled; // java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.getBoolean -> boolean
        result = java.lang.reflect.Field.getBoolean(v1, v5);
        v1 = result;
        // virtual: android.view.View.isEnabled -> boolean
        result = android.view.View.isEnabled(v7);
        v2 = result;
        if (v2 == v1) goto L_00ae;
        v2 = v5.mIsChildViewEnabled; // java.lang.reflect.Field
        if (v1 != null) goto L_0092;
        v3 = 1;
        goto L_0094;
        v3 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v3);
        v3 = result;
        java.lang.reflect.Field.set(v2, v5, v3);
        v2 = -1;
        if (v6 == v2) goto L_00ae;
        androidx.appcompat.widget.DropDownListView.refreshDrawableState(v5);
        goto L_00b8;
        v1 = exception;
        java.lang.IllegalAccessException.printStackTrace(v1);
        return;
    }

    private void positionSelectorLikeFocusCompat(int p0, android.view.View p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        // virtual: androidx.appcompat.widget.DropDownListView.getSelector -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.DropDownListView.getSelector(v8);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0026;
        v3 = -1;
        if (v9 == v3) goto L_0026;
        v3 = 1;
        goto L_0028;
        v3 = 0;
        if (v3 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v2, v2);
        androidx.appcompat.widget.DropDownListView.positionSelectorCompat(v8, v9, v10);
        if (v3 == null) goto L_006c;
        v4 = v8.mSelectorRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.exactCenterX -> float
        result = android.graphics.Rect.exactCenterX(v4);
        v5 = result;
        // virtual: android.graphics.Rect.exactCenterY -> float
        result = android.graphics.Rect.exactCenterY(v4);
        v6 = result;
        // virtual: androidx.appcompat.widget.DropDownListView.getVisibility -> int
        result = androidx.appcompat.widget.DropDownListView.getVisibility(v8);
        v7 = result;
        if (v7 != null) goto L_005e;
        goto L_0060;
        v1 = 0;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v1, v2);
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v5, v6);
        return;
    }

    private void positionSelectorLikeTouchCompat(int p0, android.view.View p1, float p2, float p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        androidx.appcompat.widget.DropDownListView.positionSelectorLikeFocusCompat(v2, v3, v4);
        // virtual: androidx.appcompat.widget.DropDownListView.getSelector -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.DropDownListView.getSelector(v2);
        v0 = result;
        if (v0 == null) goto L_0032;
        v1 = -1;
        if (v3 == v1) goto L_0032;
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v5, v6);
        return;
    }

    private void setPressedItem(android.view.View p0, int p1, float p2, float p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v0 = 1;
        v6.mDrawsInPressedState = v0; // boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_002c;
        androidx.appcompat.widget.DropDownListView.drawableHotspotChanged(v6, v9, v10);
        // virtual: androidx.appcompat.widget.DropDownListView.isPressed -> boolean
        result = androidx.appcompat.widget.DropDownListView.isPressed(v6);
        v1 = result;
        if (v1 != null) goto L_003e;
        androidx.appcompat.widget.DropDownListView.setPressed(v6, v0);
        androidx.appcompat.widget.DropDownListView.layoutChildren(v6);
        v1 = v6.mMotionPosition; // int
        v3 = -1;
        v4 = 0;
        if (v1 == v3) goto L_007c;
        // virtual: androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition -> int
        result = androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition(v6);
        v3 = result;
        v1 -= v3;
        // virtual: androidx.appcompat.widget.DropDownListView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.DropDownListView.getChildAt(v6, v1);
        v1 = result;
        if (v1 == null) goto L_007c;
        if (v1 == v7) goto L_007c;
        // virtual: android.view.View.isPressed -> boolean
        result = android.view.View.isPressed(v1);
        v3 = result;
        if (v3 == null) goto L_007c;
        android.view.View.setPressed(v1, v4);
        v6.mMotionPosition = v8; // int
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v7);
        v1 = result;
        v1 = (float) v1;
        v1 = v9 - v1;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v3 = result;
        v3 = (float) v3;
        v3 = v10 - v3;
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        if (v5 < v2) goto L_00aa;
        android.view.View.drawableHotspotChanged(v7, v1, v3);
        // virtual: android.view.View.isPressed -> boolean
        result = android.view.View.isPressed(v7);
        v2 = result;
        if (v2 != null) goto L_00bc;
        android.view.View.setPressed(v7, v0);
        androidx.appcompat.widget.DropDownListView.positionSelectorLikeTouchCompat(v6, v8, v7, v9, v10);
        androidx.appcompat.widget.DropDownListView.setSelectorEnabled(v6, v4);
        androidx.appcompat.widget.DropDownListView.refreshDrawableState(v6);
        return;
    }

    private void setSelectorEnabled(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mSelector; // androidx.appcompat.widget.DropDownListView$GateKeeperDrawable
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.DropDownListView$GateKeeperDrawable.setEnabled(v0, v2);
        return;
    }

    private boolean touchModeDrawsInPressedStateCompat() {
        v1 = this;
        v0 = v1.mDrawsInPressedState; // boolean
        return v0;
    }

    private void updateSelectorStateCompat() {
        v2 = this;
        // virtual: androidx.appcompat.widget.DropDownListView.getSelector -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.DropDownListView.getSelector(v2);
        v0 = result;
        if (v0 == null) goto L_0036;
        // direct: androidx.appcompat.widget.DropDownListView.touchModeDrawsInPressedStateCompat -> boolean
        result = androidx.appcompat.widget.DropDownListView.touchModeDrawsInPressedStateCompat(v2);
        v1 = result;
        if (v1 == null) goto L_0036;
        // virtual: androidx.appcompat.widget.DropDownListView.isPressed -> boolean
        result = androidx.appcompat.widget.DropDownListView.isPressed(v2);
        v1 = result;
        if (v1 == null) goto L_0036;
        // virtual: androidx.appcompat.widget.DropDownListView.getDrawableState -> int[]
        result = androidx.appcompat.widget.DropDownListView.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

    protected boolean exists() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.appcompat.widget.DropDownListView.drawSelectorCompat(v1, v2);
        android.widget.ListView.dispatchDraw(v1, v2);
        return;
    }

    protected boolean isFile() {
        v1 = this;
        v0 = v1.mResolveHoverRunnable; // androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable
        if (v0 == null) goto L_000e;
        return;
        android.widget.ListView.drawableStateChanged(v1);
        v0 = 1;
        androidx.appcompat.widget.DropDownListView.setSelectorEnabled(v1, v0);
        androidx.appcompat.widget.DropDownListView.updateSelectorStateCompat(v1);
        return;
    }

    public java.lang.Throwable doInBackground(java.lang.Void[] p0) {
        v1 = this;
        v0 = v1.mHijackFocus; // boolean
        if (v0 != null) goto L_001e;
        // super: android.widget.ListView.hasFocus -> boolean
        result = android.widget.ListView.hasFocus(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        goto L_001e;
        v0 = 0;
        goto L_0020;
        v0 = 1;
        return v0;
    }

    public android.os.AsyncTask execute(java.lang.Object[] p0) {
        v1 = this;
        v0 = v1.mHijackFocus; // boolean
        if (v0 != null) goto L_001e;
        // super: android.widget.ListView.hasWindowFocus -> boolean
        result = android.widget.ListView.hasWindowFocus(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        goto L_001e;
        v0 = 0;
        goto L_0020;
        v0 = 1;
        return v0;
    }

    public void onPostExecute(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mHijackFocus; // boolean
        if (v0 != null) goto L_001e;
        // super: android.widget.ListView.isFocused -> boolean
        result = android.widget.ListView.isFocused(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        goto L_001e;
        v0 = 0;
        goto L_0020;
        v0 = 1;
        return v0;
    }

    public void onPostExecute(java.lang.Throwable p0) {
        v1 = this;
        v0 = v1.mHijackFocus; // boolean
        if (v0 == null) goto L_0014;
        v0 = v1.mListSelectionHidden; // boolean
        if (v0 != null) goto L_0020;
        // super: android.widget.ListView.isInTouchMode -> boolean
        result = android.widget.ListView.isInTouchMode(v1);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void onLayout(android.print.PrintAttributes p0, android.print.PrintAttributes p1, android.os.CancellationSignal p2, android.print.PrintDocumentAdapter$LayoutResultCallback p3, android.os.Bundle p4) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // virtual: androidx.appcompat.widget.DropDownListView.getAdapter -> android.widget.ListAdapter
        result = androidx.appcompat.widget.DropDownListView.getAdapter(v4);
        v0 = result;
        v1 = -1;
        if (v0 == null) goto L_00a6;
        // virtual: androidx.appcompat.widget.DropDownListView.isInTouchMode -> boolean
        result = androidx.appcompat.widget.DropDownListView.isInTouchMode(v4);
        v2 = result;
        if (v2 == null) goto L_0028;
        goto L_00a6;
        // interface: android.widget.ListAdapter.getCount -> int
        result = android.widget.ListAdapter.getCount(v0);
        v2 = result;
        // virtual: androidx.appcompat.widget.DropDownListView.getAdapter -> android.widget.ListAdapter
        result = androidx.appcompat.widget.DropDownListView.getAdapter(v4);
        v3 = result;
        // interface: android.widget.ListAdapter.areAllItemsEnabled -> boolean
        result = android.widget.ListAdapter.areAllItemsEnabled(v3);
        v3 = result;
        if (v3 != null) goto L_0098;
        if (v6 == null) goto L_0068;
        v3 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v5);
        v5 = result;
        if (v5 >= v2) goto L_008a;
        // interface: android.widget.ListAdapter.isEnabled -> boolean
        result = android.widget.ListAdapter.isEnabled(v0, v5);
        v3 = result;
        if (v3 != null) goto L_008a;
        v5 = v5 + 1;
        goto L_0052;
        v3 = v2 + -1;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v3);
        v5 = result;
        if (v5 < 0) goto L_008a;
        // interface: android.widget.ListAdapter.isEnabled -> boolean
        result = android.widget.ListAdapter.isEnabled(v0, v5);
        v3 = result;
        if (v3 != null) goto L_008a;
        v5 = v5 + -1;
        goto L_0074;
        if (v5 < 0) goto L_0096;
        if (v5 < v2) goto L_0094;
        goto L_0096;
        return v5;
        return v1;
        if (v5 < 0) goto L_00a4;
        if (v5 < v2) goto L_00a2;
        goto L_00a4;
        return v5;
        return v1;
        return v1;
    }

    public void onWrite(android.print.PageRange[] p0, android.os.ParcelFileDescriptor p1, android.os.CancellationSignal p2, android.print.PrintDocumentAdapter$WriteResultCallback p3) {
        v22 = this;
        v23 = p0;
        v24 = p1;
        v25 = p2;
        v26 = p3;
        v27 = v36;
        v0 = v26;
        v1 = v27;
        result = androidx.appcompat.widget.DropDownListView.getListPaddingTop(v22); // int
        v2 = result;
        result = androidx.appcompat.widget.DropDownListView.getListPaddingBottom(v22); // int
        v3 = result;
        result = androidx.appcompat.widget.DropDownListView.getListPaddingLeft(v22); // int
        v4 = result;
        result = androidx.appcompat.widget.DropDownListView.getListPaddingRight(v22); // int
        v5 = result;
        result = androidx.appcompat.widget.DropDownListView.getDividerHeight(v22); // int
        v6 = result;
        result = androidx.appcompat.widget.DropDownListView.getDivider(v22); // android.graphics.drawable.Drawable
        v7 = result;
        result = androidx.appcompat.widget.DropDownListView.getAdapter(v22); // android.widget.ListAdapter
        v8 = result;
        if (v8 != null) goto L_0062;
        v9 = v2 + v3;
        return v9;
        v9 = v2 + v3;
        if (v6 <= 0) goto L_0072;
        if (v7 == null) goto L_0072;
        v11 = v6;
        goto L_0074;
        v11 = 0;
        v12 = 0;
        v13 = 0;
        v14 = 0;
        // interface: android.widget.ListAdapter.getCount -> int
        result = android.widget.ListAdapter.getCount(v8);
        v15 = result;
        v16 = 0;
        v10 = v16;
        if (v10 >= v15) goto L_0160;
        v17 = v2;
        // interface: android.widget.ListAdapter.getItemViewType -> int
        result = android.widget.ListAdapter.getItemViewType(v8, v10);
        v2 = result;
        if (v2 == v14) goto L_00a2;
        v13 = 0;
        v14 = v2;
        v18 = v2;
        v2 = v22;
        // interface: android.widget.ListAdapter.getView -> android.view.View
        result = android.widget.ListAdapter.getView(v8, v10, v13, v2);
        v13 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v19 = result;
        if (v19 != null) goto L_00ce;
        result = androidx.appcompat.widget.DropDownListView.generateDefaultLayoutParams(v22); // android.view.ViewGroup$LayoutParams
        v2 = result;
        android.view.View.setLayoutParams(v13, v2);
        goto L_00d2;
        v2 = v19;
        v19 = v3;
        v3 = v2.height; // int
        if (v3 <= 0) goto L_00f8;
        v3 = v2.height; // int
        v20 = v2;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v2 = result;
        v3 = v2;
        v2 = 0;
        goto L_0106;
        v20 = v2;
        v2 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v2);
        v3 = result;
        v2 = v23;
        android.view.View.measure(v13, v2, v3);
        android.view.View.forceLayout(v13);
        if (v10 <= 0) goto L_011c;
        v9 += v11;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v13);
        v21 = result;
        v9 = v9 + v21;
        if (v9 < v0) goto L_0148;
        if (v1 < 0) goto L_0142;
        if (v10 <= v1) goto L_0142;
        if (v12 <= 0) goto L_0142;
        if (v9 == v0) goto L_0142;
        v16 = v12;
        goto L_0146;
        v16 = v0;
        return v0;
        if (v1 < 0) goto L_0152;
        if (v10 < v1) goto L_0152;
        v12 = v9;
        v10 = v10 + 1;
        v2 = v17;
        v3 = v19;
        goto L_008a;
        return v9;
    }

    protected void DropDownListView(androidx.print.PrintHelper$PrintUriAdapter$1 p0) {
        v1 = this;
        v0 = 0;
        v1.mResolveHoverRunnable = v0; // androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable
        android.widget.ListView.onDetachedFromWindow(v1);
        return;
    }

    public void onCancel() {
        v11 = this;
        v12 = v18;
        v13 = v19;
        v0 = 1;
        v1 = 0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v12);
        v2 = result;
        v3 = 1;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_0088;
        v0 = 0;
        goto L_0088;
        v0 = 0;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v12, v13);
        v4 = result;
        if (v4 >= 0) goto L_0038;
        v0 = 0;
        goto L_0088;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v12, v4);
        v5 = result;
        v5 = (int) v5;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v12, v4);
        v6 = result;
        v6 = (int) v6;
        // virtual: androidx.appcompat.widget.DropDownListView.pointToPosition -> int
        result = androidx.appcompat.widget.DropDownListView.pointToPosition(v11, v5, v6);
        v7 = result;
        v8 = -1;
        if (v7 != v8) goto L_005e;
        v1 = 1;
        goto L_0088;
        // virtual: androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition -> int
        result = androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition(v11);
        v8 = result;
        v8 = v7 - v8;
        // virtual: androidx.appcompat.widget.DropDownListView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.DropDownListView.getChildAt(v11, v8);
        v8 = result;
        v9 = (float) v5;
        v10 = (float) v6;
        androidx.appcompat.widget.DropDownListView.setPressedItem(v11, v8, v7, v9, v10);
        v0 = 1;
        if (v2 != v3) goto L_0088;
        androidx.appcompat.widget.DropDownListView.clickPressedItem(v11, v8, v7);
        if (v0 == null) goto L_0090;
        if (v1 == null) goto L_0096;
        androidx.appcompat.widget.DropDownListView.clearPressedItem(v11);
        if (v0 == null) goto L_00c6;
        v4 = v11.mScrollHelper; // androidx.core.widget.ListViewAutoScrollHelper
        if (v4 != null) goto L_00b0;
        v4 = new androidx.core.widget.ListViewAutoScrollHelper();
        v4 = /* new androidx.core.widget.ListViewAutoScrollHelper(v11); */ androidx.core.widget.ListViewAutoScrollHelper.<init>(v4, v11);
        v11.mScrollHelper = v4; // androidx.core.widget.ListViewAutoScrollHelper
        v4 = v11.mScrollHelper; // androidx.core.widget.ListViewAutoScrollHelper
        // virtual: androidx.core.widget.ListViewAutoScrollHelper.setEnabled -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.ListViewAutoScrollHelper.setEnabled(v4, v3);
        v3 = v11.mScrollHelper; // androidx.core.widget.ListViewAutoScrollHelper
        // virtual: androidx.core.widget.ListViewAutoScrollHelper.onTouch -> boolean
        result = androidx.core.widget.ListViewAutoScrollHelper.onTouch(v3, v11, v12);
        goto L_00d6;
        v3 = v11.mScrollHelper; // androidx.core.widget.ListViewAutoScrollHelper
        if (v3 == null) goto L_00d6;
        v4 = 0;
        // virtual: androidx.core.widget.ListViewAutoScrollHelper.setEnabled -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.ListViewAutoScrollHelper.setEnabled(v3, v4);
        return v0;
        v1 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void DropDownListView(androidx.print.PrintHelper$PrintUriAdapter p0, android.os.CancellationSignal p1, android.print.PrintAttributes p2, android.print.PrintAttributes p3, android.print.PrintDocumentAdapter$LayoutResultCallback p4) {
        v6 = this;
        v7 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 >= v1) goto L_001e;
        // super: android.widget.ListView.onHoverEvent -> boolean
        result = android.widget.ListView.onHoverEvent(v6, v7);
        v0 = result;
        return v0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v7);
        v0 = result;
        v1 = 10;
        if (v0 != v1) goto L_004a;
        v1 = v6.mResolveHoverRunnable; // androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable
        if (v1 != null) goto L_004a;
        v1 = new androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable();
        v1 = /* new androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable(v6); */ androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable.<init>(v1, v6);
        v6.mResolveHoverRunnable = v1; // androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable
        androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable.post(v1);
        // super: android.widget.ListView.onHoverEvent -> boolean
        result = android.widget.ListView.onHoverEvent(v6, v7);
        v1 = result;
        v2 = 9;
        v3 = -1;
        if (v0 == v2) goto L_006c;
        v2 = 7;
        if (v0 != v2) goto L_0064;
        goto L_006c;
        androidx.appcompat.widget.DropDownListView.setSelection(v6, v3);
        goto L_00d8;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v2 = result;
        v2 = (int) v2;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v4 = result;
        v4 = (int) v4;
        // virtual: androidx.appcompat.widget.DropDownListView.pointToPosition -> int
        result = androidx.appcompat.widget.DropDownListView.pointToPosition(v6, v2, v4);
        v2 = result;
        if (v2 == v3) goto L_00d6;
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItemPosition -> int
        result = androidx.appcompat.widget.DropDownListView.getSelectedItemPosition(v6);
        v3 = result;
        if (v2 == v3) goto L_00d6;
        // virtual: androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition -> int
        result = androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition(v6);
        v3 = result;
        v3 = v2 - v3;
        // virtual: androidx.appcompat.widget.DropDownListView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.DropDownListView.getChildAt(v6, v3);
        v3 = result;
        // virtual: android.view.View.isEnabled -> boolean
        result = android.view.View.isEnabled(v3);
        v4 = result;
        if (v4 == null) goto L_00d0;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v4 = result;
        // virtual: androidx.appcompat.widget.DropDownListView.getTop -> int
        result = androidx.appcompat.widget.DropDownListView.getTop(v6);
        v5 = result;
        v4 -= v5;
        androidx.appcompat.widget.DropDownListView.setSelectionFromTop(v6, v2, v4);
        androidx.appcompat.widget.DropDownListView.updateSelectorStateCompat(v6);
        return v1;
    }

    public java.lang.Object doInBackground(java.lang.Object[] p0) {
        v2 = this;
        v3 = p0;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v3);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0038;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v3);
        v0 = result;
        v0 = (int) v0;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v3);
        v1 = result;
        v1 = (int) v1;
        // virtual: androidx.appcompat.widget.DropDownListView.pointToPosition -> int
        result = androidx.appcompat.widget.DropDownListView.pointToPosition(v2, v0, v1);
        v0 = result;
        v2.mMotionPosition = v0; // int
        v0 = v2.mResolveHoverRunnable; // androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable
        if (v0 == null) goto L_0046;
        androidx.appcompat.widget.DropDownListView$ResolveHoverRunnable.cancel(v0);
        // super: android.widget.ListView.onTouchEvent -> boolean
        result = android.widget.ListView.onTouchEvent(v2, v3);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
    }

     int getColorMode() {
        v0 = this;
        v1 = v6;
        v0.mListSelectionHidden = v1; // boolean
        return;
    }

    public void printBitmap(java.lang.String p0, android.graphics.Bitmap p1, androidx.print.PrintHelper$OnPrintFinishCallback p2) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0018;
        v0 = new androidx.appcompat.widget.DropDownListView$GateKeeperDrawable();
        v0 = /* new androidx.appcompat.widget.DropDownListView$GateKeeperDrawable(v3); */ androidx.appcompat.widget.DropDownListView$GateKeeperDrawable.<init>(v0, v3);
        goto L_001a;
        v0 = 0;
        v2.mSelector = v0; // androidx.appcompat.widget.DropDownListView$GateKeeperDrawable
        android.widget.ListView.setSelector(v2, v0);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        if (v3 == null) goto L_0038;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v3, v0);
        v1 = v0.left; // int
        v2.mSelectionLeftPadding = v1; // int
        v1 = v0.top; // int
        v2.mSelectionTopPadding = v1; // int
        v1 = v0.right; // int
        v2.mSelectionRightPadding = v1; // int
        v1 = v0.bottom; // int
        v2.mSelectionBottomPadding = v1; // int
        return;
    }

}
