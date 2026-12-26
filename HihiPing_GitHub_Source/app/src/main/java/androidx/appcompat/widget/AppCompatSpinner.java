package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatSpinner;
public class AppCompatSpinner extends android.widget.Spinner implements androidx.core.view.TintableBackgroundView {

    // --- Static Fields ---
    private static final int[] ATTRS_ANDROID_SPINNERMODE;
    private static final int MAX_ITEMS_MEASURED;
    private static final int MODE_DIALOG;
    private static final int MODE_DROPDOWN;
    private static final int MODE_THEME;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
     int mDropDownWidth;
    private androidx.appcompat.widget.ForwardingListener mForwardingListener;
     androidx.appcompat.widget.AppCompatSpinner$DropdownPopup mPopup;
    private final android.content.Context mPopupContext;
    private final boolean mPopupSet;
    private android.widget.SpinnerAdapter mTempAdapter;
    final android.graphics.Rect mTempRect;

    static {
        v0 = "AppCompatSpinner";
        androidx.appcompat.widget.AppCompatSpinner.TAG = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843505;
        v0[v0] = v2;
        androidx.appcompat.widget.AppCompatSpinner.ATTRS_ANDROID_SPINNERMODE = v0; // static int[]
        return;
    }

    public void AppCompatSpinner(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatSpinner(v2, v0); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatSpinner(android.content.Context p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = androidx.appcompat.R$attr.spinnerStyle; // static int
        v1 = 0;
        v2 = /* new androidx.appcompat.widget.AppCompatSpinner(v3, v1, v0, v4); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v2, v3, v1, v0, v4);
        return;
    }

    public void AppCompatSpinner(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.spinnerStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatSpinner(v2, v3, v0); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatSpinner(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = -1;
        v1 = /* new androidx.appcompat.widget.AppCompatSpinner(v2, v3, v4, v0); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v1, v2, v3, v4, v0);
        return;
    }

    public void AppCompatSpinner(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        androidx.appcompat.widget.AppCompatSpinner.<init>(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void AppCompatSpinner(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, android.content.res.Resources$Theme p4) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v8 = /* new android.widget.Spinner(v9, v10, v11); */ android.widget.Spinner.<init>(v8, v9, v10, v11);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v8.mTempRect = v0; // android.graphics.Rect
        v0 = androidx.appcompat.R$styleable.Spinner; // static int[]
        v1 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v9, v10, v0, v11, v1);
        v0 = result;
        v2 = new androidx.appcompat.widget.AppCompatBackgroundHelper();
        v2 = /* new androidx.appcompat.widget.AppCompatBackgroundHelper(v8); */ androidx.appcompat.widget.AppCompatBackgroundHelper.<init>(v2, v8);
        v8.mBackgroundTintHelper = v2; // androidx.appcompat.widget.AppCompatBackgroundHelper
        v2 = 0;
        if (v13 == null) goto L_005e;
        v3 = new androidx.appcompat.view.ContextThemeWrapper();
        v3 = /* new androidx.appcompat.view.ContextThemeWrapper(v9, v13); */ androidx.appcompat.view.ContextThemeWrapper.<init>(v3, v9, v13);
        v8.mPopupContext = v3; // android.content.Context
        goto L_0094;
        v3 = androidx.appcompat.R$styleable.Spinner_popupTheme; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v3, v1);
        v3 = result;
        if (v3 == null) goto L_007e;
        v4 = new androidx.appcompat.view.ContextThemeWrapper();
        v4 = /* new androidx.appcompat.view.ContextThemeWrapper(v9, v3); */ androidx.appcompat.view.ContextThemeWrapper.<init>(v4, v9, v3);
        v8.mPopupContext = v4; // android.content.Context
        goto L_0094;
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 23;
        if (v4 >= v5) goto L_008e;
        v4 = v9;
        goto L_0090;
        v4 = v2;
        v8.mPopupContext = v4; // android.content.Context
        v3 = v8.mPopupContext; // android.content.Context
        v4 = 1;
        if (v3 == null) goto L_0172;
        v3 = -1;
        if (v12 != v3) goto L_0102;
        v3 = 0;
        v5 = androidx.appcompat.widget.AppCompatSpinner.ATTRS_ANDROID_SPINNERMODE; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v9, v10, v5, v11, v1);
        v5 = result;
        v3 = v5;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v1);
        v5 = result;
        if (v5 == null) goto L_00ca;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v1, v1);
        v5 = result;
        v12 = v5;
        if (v3 == null) goto L_0102;
        android.content.res.TypedArray.recycle(v3);
        goto L_0102;
        v1 = exception;
        goto L_00f6;
        v5 = exception;
        v6 = "AppCompatSpinner";
        v7 = "Could not read android:spinnerMode";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v6, v7, v5);
        if (v3 == null) goto L_0102;
        goto L_00ce;
        if (v3 == null) goto L_0100;
        android.content.res.TypedArray.recycle(v3);
        throw v1;
        if (v12 != v4) goto L_0172;
        v3 = new androidx.appcompat.widget.AppCompatSpinner$DropdownPopup();
        v5 = v8.mPopupContext; // android.content.Context
        v3 = /* new androidx.appcompat.widget.AppCompatSpinner$DropdownPopup(v8, v5, v10, v11); */ androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.<init>(v3, v8, v5, v10, v11);
        v5 = v8.mPopupContext; // android.content.Context
        v6 = androidx.appcompat.R$styleable.Spinner; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v5, v10, v6, v11, v1);
        v1 = result;
        v5 = androidx.appcompat.R$styleable.Spinner_android_dropDownWidth; // static int
        v6 = -2;
        // virtual: androidx.appcompat.widget.TintTypedArray.getLayoutDimension -> int
        result = androidx.appcompat.widget.TintTypedArray.getLayoutDimension(v1, v5, v6);
        v5 = result;
        v8.mDropDownWidth = v5; // int
        v5 = androidx.appcompat.R$styleable.Spinner_android_popupBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v1, v5);
        v5 = result;
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setBackgroundDrawable(v3, v5);
        v5 = androidx.appcompat.R$styleable.Spinner_android_prompt; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getString -> java.lang.String
        result = androidx.appcompat.widget.TintTypedArray.getString(v0, v5);
        v5 = result;
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setPromptText(v3, v5);
        androidx.appcompat.widget.TintTypedArray.recycle(v1);
        v8.mPopup = v3; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        v5 = new androidx.appcompat.widget.AppCompatSpinner$1();
        v5 = /* new androidx.appcompat.widget.AppCompatSpinner$1(v8, v8, v3); */ androidx.appcompat.widget.AppCompatSpinner$1.<init>(v5, v8, v8, v3);
        v8.mForwardingListener = v5; // androidx.appcompat.widget.ForwardingListener
        v1 = androidx.appcompat.R$styleable.Spinner_android_entries; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getTextArray -> java.lang.CharSequence[]
        result = androidx.appcompat.widget.TintTypedArray.getTextArray(v0, v1);
        v1 = result;
        if (v1 == null) goto L_01a2;
        v3 = new android.widget.ArrayAdapter();
        v5 = 17367048;
        v3 = /* new android.widget.ArrayAdapter(v9, v5, v1); */ android.widget.ArrayAdapter.<init>(v3, v9, v5, v1);
        v5 = androidx.appcompat.R$layout.support_simple_spinner_dropdown_item; // static int
        android.widget.ArrayAdapter.setDropDownViewResource(v3, v5);
        androidx.appcompat.widget.AppCompatSpinner.setAdapter(v8, v3);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        v8.mPopupSet = v4; // boolean
        v3 = v8.mTempAdapter; // android.widget.SpinnerAdapter
        if (v3 == null) goto L_01be;
        androidx.appcompat.widget.AppCompatSpinner.setAdapter(v8, v3);
        v8.mTempAdapter = v2; // android.widget.SpinnerAdapter
        v2 = v8.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        androidx.appcompat.widget.AppCompatBackgroundHelper.loadFromAttributes(v2, v10, v11);
        return;
    }

     void setOutEpicenter(androidx.fragment.app.FragmentTransitionImpl p0, java.lang.Object p1, java.lang.Object p2, androidx.collection.ArrayMap p3, boolean p4, androidx.fragment.app.BackStackRecord p5) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v0 = 0;
        if (v13 != null) goto L_0014;
        return v0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getMeasuredWidth -> int
        result = androidx.appcompat.widget.AppCompatSpinner.getMeasuredWidth(v12);
        v4 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v0);
        v4 = result;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getMeasuredHeight -> int
        result = androidx.appcompat.widget.AppCompatSpinner.getMeasuredHeight(v12);
        v5 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v5, v0);
        v5 = result;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getSelectedItemPosition -> int
        result = androidx.appcompat.widget.AppCompatSpinner.getSelectedItemPosition(v12);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v6);
        v6 = result;
        // interface: android.widget.SpinnerAdapter.getCount -> int
        result = android.widget.SpinnerAdapter.getCount(v13);
        v7 = result;
        v8 = v6 + 15;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v7, v8);
        v7 = result;
        v8 = v7 - v6;
        v9 = v8 - 15;
        v9 = v6 - v9;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v9);
        v0 = result;
        v6 = v0;
        if (v6 >= v7) goto L_00ce;
        // interface: android.widget.SpinnerAdapter.getItemViewType -> int
        result = android.widget.SpinnerAdapter.getItemViewType(v13, v6);
        v9 = result;
        if (v9 == v3) goto L_008c;
        v3 = v9;
        v2 = 0;
        // interface: android.widget.SpinnerAdapter.getView -> android.view.View
        result = android.widget.SpinnerAdapter.getView(v13, v6, v2, v12);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v10 = result;
        if (v10 != null) goto L_00b2;
        v10 = new android.view.ViewGroup$LayoutParams();
        v11 = -2;
        v10 = /* new android.view.ViewGroup$LayoutParams(v11, v11); */ android.view.ViewGroup$LayoutParams.<init>(v10, v11, v11);
        android.view.View.setLayoutParams(v2, v10);
        android.view.View.measure(v2, v4, v5);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v2);
        v10 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v10);
        v1 = result;
        v6 = v6 + 1;
        goto L_0078;
        if (v14 == null) goto L_00f0;
        v6 = v12.mTempRect; // android.graphics.Rect
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v14, v6);
        v6 = v12.mTempRect; // android.graphics.Rect
        v6 = v6.left; // int
        v9 = v12.mTempRect; // android.graphics.Rect
        v9 = v9.right; // int
        v6 += v9;
        v1 += v6;
        return v1;
    }

    protected void setViewVisibility(java.util.ArrayList p0, int p1) {
        v1 = this;
        android.widget.Spinner.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        return;
    }

    public android.graphics.Rect onGetEpicenter(android.transition.Transition p0) {
        v2 = this;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getHorizontalOffset -> int
        result = androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getHorizontalOffset(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002c;
        // super: android.widget.Spinner.getDropDownHorizontalOffset -> int
        result = android.widget.Spinner.getDropDownHorizontalOffset(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AppCompatSpinner(androidx.fragment.app.FragmentTransitionCompat21 p0, android.view.View p1, java.util.ArrayList p2) {
        v2 = this;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getVerticalOffset -> int
        result = androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getVerticalOffset(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002c;
        // super: android.widget.Spinner.getDropDownVerticalOffset -> int
        result = android.widget.Spinner.getDropDownVerticalOffset(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onTransitionCancel(android.transition.Transition p0) {
        v2 = this;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0012;
        v0 = v2.mDropDownWidth; // int
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0028;
        // super: android.widget.Spinner.getDropDownWidth -> int
        result = android.widget.Spinner.getDropDownWidth(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onTransitionCancel(android.transition.Transition p0) {
        v2 = this;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getBackground -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getBackground(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002c;
        // super: android.widget.Spinner.getPopupBackground -> android.graphics.drawable.Drawable
        result = android.widget.Spinner.getPopupBackground(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onTransitionEnd(android.transition.Transition p0) {
        v2 = this;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0012;
        v0 = v2.mPopupContext; // android.content.Context
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0028;
        // super: android.widget.Spinner.getPopupContext -> android.content.Context
        result = android.widget.Spinner.getPopupContext(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onTransitionPause(android.transition.Transition p0) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getHintText -> java.lang.CharSequence
        result = androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.getHintText(v0);
        v0 = result;
        goto L_001e;
        // super: android.widget.Spinner.getPrompt -> java.lang.CharSequence
        result = android.widget.Spinner.getPrompt(v1);
        v0 = result;
        return v0;
    }

    public void onTransitionStart(android.transition.Transition p0) {
        v1 = this;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void AppCompatSpinner(androidx.fragment.app.FragmentTransitionCompat21 p0, android.graphics.Rect p1) {
        v1 = this;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintMode(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    protected void addTarget(java.lang.Object p0, android.view.View p1) {
        v1 = this;
        android.widget.Spinner.onDetachedFromWindow(v1);
        v0 = v1.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.isShowing -> boolean
        result = androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_0028;
        v0 = v1.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.dismiss(v0);
        return;
    }

    protected void addTargets(java.lang.Object p0, java.util.ArrayList p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        android.widget.Spinner.onMeasure(v3, v4, v5);
        v0 = v3.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0072;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v4);
        v0 = result;
        v1 = -0.0f; // 0x80000000
        if (v0 != v1) goto L_0072;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getMeasuredWidth -> int
        result = androidx.appcompat.widget.AppCompatSpinner.getMeasuredWidth(v3);
        v0 = result;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getAdapter -> android.widget.SpinnerAdapter
        result = androidx.appcompat.widget.AppCompatSpinner.getAdapter(v3);
        v1 = result;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getBackground -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatSpinner.getBackground(v3);
        v2 = result;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.compatMeasureContentWidth -> int
        result = androidx.appcompat.widget.AppCompatSpinner.compatMeasureContentWidth(v3, v1, v2);
        v1 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v1 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v4);
        v2 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v2);
        v1 = result;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getMeasuredHeight -> int
        result = androidx.appcompat.widget.AppCompatSpinner.getMeasuredHeight(v3);
        v2 = result;
        androidx.appcompat.widget.AppCompatSpinner.setMeasuredDimension(v3, v1, v2);
        return;
    }

    public void beginDelayedTransition(android.view.ViewGroup p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mForwardingListener; // androidx.appcompat.widget.ForwardingListener
        if (v0 == null) goto L_0020;
        // virtual: androidx.appcompat.widget.ForwardingListener.onTouch -> boolean
        result = androidx.appcompat.widget.ForwardingListener.onTouch(v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        return v0;
        // super: android.widget.Spinner.onTouchEvent -> boolean
        result = android.widget.Spinner.onTouchEvent(v1, v2);
        v0 = result;
        return v0;
    }

    public void bfsAddViewChildren(java.util.List p0, android.view.View p1) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0026;
        // virtual: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.isShowing -> boolean
        result = androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.isShowing(v0);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = v1.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.show(v0);
        v0 = 1;
        return v0;
        // super: android.widget.Spinner.performClick -> boolean
        result = android.widget.Spinner.performClick(v1);
        v0 = result;
        return v0;
    }

    public java.lang.Object cloneTransition(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v1 = (android.widget.SpinnerAdapter) v0;
        androidx.appcompat.widget.AppCompatSpinner.setAdapter(v0, v1);
        return;
    }

    public void getBoundsOnScreen(android.view.View p0, android.graphics.Rect p1) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPopupSet; // boolean
        if (v0 != null) goto L_0016;
        v4.mTempAdapter = v5; // android.widget.SpinnerAdapter
        return;
        android.widget.Spinner.setAdapter(v4, v5);
        v0 = v4.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0050;
        v0 = v4.mPopupContext; // android.content.Context
        if (v0 != null) goto L_0034;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatSpinner.getContext(v4);
        v0 = result;
        v1 = v4.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        v2 = new androidx.appcompat.widget.AppCompatSpinner$DropDownAdapter();
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v0);
        v3 = result;
        v2 = /* new androidx.appcompat.widget.AppCompatSpinner$DropDownAdapter(v5, v3); */ androidx.appcompat.widget.AppCompatSpinner$DropDownAdapter.<init>(v2, v5, v3);
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setAdapter(v1, v2);
        return;
    }

    public boolean hasSimpleTarget(android.transition.Transition p0) {
        v1 = this;
        v2 = p0;
        android.widget.Spinner.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public boolean isNullOrEmpty(java.util.List p0) {
        v1 = this;
        v2 = p0;
        android.widget.Spinner.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public java.lang.Object mergeTransitionsInSequence(java.lang.Object p0, java.lang.Object p1, java.lang.Object p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setHorizontalOffset(v0, v3);
        goto L_002a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        android.widget.Spinner.setDropDownHorizontalOffset(v2, v3);
        return;
    }

    public java.lang.Object mergeTransitionsTogether(java.lang.Object p0, java.lang.Object p1, java.lang.Object p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setVerticalOffset(v0, v3);
        goto L_002a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        android.widget.Spinner.setDropDownVerticalOffset(v2, v3);
        return;
    }

    public void removeTarget(java.lang.Object p0, android.view.View p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0016;
        v2.mDropDownWidth = v3; // int
        goto L_0028;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0028;
        android.widget.Spinner.setDropDownWidth(v2, v3);
        return;
    }

    public void scheduleHideFragmentView(java.lang.Object p0, android.view.View p1, java.util.ArrayList p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setBackgroundDrawable(v0, v3);
        goto L_002a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        android.widget.Spinner.setPopupBackgroundDrawable(v2, v3);
        return;
    }

    public void scheduleRemoveTargets(java.lang.Object p0, java.lang.Object p1, java.util.ArrayList p2, java.lang.Object p3, java.util.ArrayList p4, java.lang.Object p5, java.util.ArrayList p6) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.AppCompatSpinner.getPopupContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatSpinner.getPopupContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.AppCompatSpinner.setPopupBackgroundDrawable(v1, v0);
        return;
    }

    public void setEpicenter(java.lang.Object p0, android.graphics.Rect p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPopup; // androidx.appcompat.widget.AppCompatSpinner$DropdownPopup
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.setPromptText(v0, v2);
        goto L_001e;
        android.widget.Spinner.setPrompt(v1, v2);
        return;
    }

    public void setSharedElementTargets(java.lang.Object p0, android.view.View p1, java.util.ArrayList p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public void swapSharedElementTargets(java.lang.Object p0, java.util.ArrayList p1, java.util.ArrayList p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

}
