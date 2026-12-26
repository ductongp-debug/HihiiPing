package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow;
public class ListPopupWindow implements androidx.appcompat.view.menu.ShowableListMenu {

    // --- Static Fields ---
    private static final boolean DEBUG;
    static final int EXPAND_LIST_TIMEOUT;
    public static final int INPUT_METHOD_FROM_FOCUSABLE;
    public static final int INPUT_METHOD_NEEDED;
    public static final int INPUT_METHOD_NOT_NEEDED;
    public static final int MATCH_PARENT;
    public static final int POSITION_PROMPT_ABOVE;
    public static final int POSITION_PROMPT_BELOW;
    private static java.lang.String TAG;
    public static final int WRAP_CONTENT;
    private static java.lang.reflect.Method sClipToWindowEnabledMethod;
    private static java.lang.reflect.Method sGetMaxAvailableHeightMethod;
    private static java.lang.reflect.Method sSetEpicenterBoundsMethod;

    // --- Instance Fields ---
    private android.widget.ListAdapter mAdapter;
    private android.content.Context mContext;
    private boolean mDropDownAlwaysVisible;
    private android.view.View mDropDownAnchorView;
    private int mDropDownGravity;
    private int mDropDownHeight;
    private int mDropDownHorizontalOffset;
     androidx.appcompat.widget.DropDownListView mDropDownList;
    private android.graphics.drawable.Drawable mDropDownListHighlight;
    private int mDropDownVerticalOffset;
    private boolean mDropDownVerticalOffsetSet;
    private int mDropDownWidth;
    private int mDropDownWindowLayoutType;
    private android.graphics.Rect mEpicenterBounds;
    private boolean mForceIgnoreOutsideTouch;
    final android.os.Handler mHandler;
    private final androidx.appcompat.widget.ListPopupWindow$ListSelectorHider mHideSelector;
    private boolean mIsAnimatedFromAnchor;
    private android.widget.AdapterView$OnItemClickListener mItemClickListener;
    private android.widget.AdapterView$OnItemSelectedListener mItemSelectedListener;
     int mListItemExpandMaximum;
    private boolean mModal;
    private android.database.DataSetObserver mObserver;
    private boolean mOverlapAnchor;
    private boolean mOverlapAnchorSet;
     android.widget.PopupWindow mPopup;
    private int mPromptPosition;
    private android.view.View mPromptView;
    final androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable mResizePopupRunnable;
    private final androidx.appcompat.widget.ListPopupWindow$PopupScrollListener mScrollListener;
    private java.lang.Runnable mShowDropDownRunnable;
    private final android.graphics.Rect mTempRect;
    private final androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor mTouchInterceptor;

    static {
        v0 = "ListPopupWindow";
        androidx.appcompat.widget.ListPopupWindow.TAG = v0; // static java.lang.String
        v0 = "ListPopupWindow";
        v1 = 0;
        v2 = 1;
        v3 = android.widget.PopupWindow.class;
        v4 = "setClipToScreenEnabled";
        v5 = new java.lang.Class[v2];
        v6 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v5] = v6;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v3, v4, v5);
        v3 = result;
        androidx.appcompat.widget.ListPopupWindow.sClipToWindowEnabledMethod = v3; // static java.lang.reflect.Method
        goto L_0046;
        v3 = exception;
        v4 = "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v4);
        v3 = android.widget.PopupWindow.class;
        v4 = "getMaxAvailableHeight";
        v5 = 3;
        v5 = new java.lang.Class[v5];
        v6 = android.view.View.class;
        v0[v5] = v6;
        v6 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v5] = v6;
        v6 = 2;
        v7 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v5] = v7;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v3, v4, v5);
        v3 = result;
        androidx.appcompat.widget.ListPopupWindow.sGetMaxAvailableHeightMethod = v3; // static java.lang.reflect.Method
        goto L_008c;
        v3 = exception;
        v4 = "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v4);
        v3 = android.widget.PopupWindow.class;
        v4 = "setEpicenterBounds";
        v2 = new java.lang.Class[v2];
        v5 = android.graphics.Rect.class;
        v0[v2] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v3, v4, v2);
        v1 = result;
        androidx.appcompat.widget.ListPopupWindow.sSetEpicenterBoundsMethod = v1; // static java.lang.reflect.Method
        goto L_00be;
        v1 = exception;
        v2 = "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v2);
        return;
    }

    public void ListPopupWindow(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = androidx.appcompat.R$attr.listPopupWindowStyle; // static int
        v1 = 0;
        v2 = /* new androidx.appcompat.widget.ListPopupWindow(v3, v1, v0); */ androidx.appcompat.widget.ListPopupWindow.<init>(v2, v3, v1, v0);
        return;
    }

    public void ListPopupWindow(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.listPopupWindowStyle; // static int
        v1 = /* new androidx.appcompat.widget.ListPopupWindow(v2, v3, v0); */ androidx.appcompat.widget.ListPopupWindow.<init>(v1, v2, v3, v0);
        return;
    }

    public void ListPopupWindow(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ListPopupWindow(v2, v3, v4, v0); */ androidx.appcompat.widget.ListPopupWindow.<init>(v1, v2, v3, v4, v0);
        return;
    }

    public void ListPopupWindow(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        v0 = -2;
        v4.mDropDownHeight = v0; // int
        v4.mDropDownWidth = v0; // int
        v0 = 1002;
        v4.mDropDownWindowLayoutType = v0; // int
        v0 = 1;
        v4.mIsAnimatedFromAnchor = v0; // boolean
        v1 = 0;
        v4.mDropDownGravity = v1; // int
        v4.mDropDownAlwaysVisible = v1; // boolean
        v4.mForceIgnoreOutsideTouch = v1; // boolean
        v2 = 2147483647;
        v4.mListItemExpandMaximum = v2; // int
        v4.mPromptPosition = v1; // int
        v2 = new androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable();
        v2 = /* new androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable(v4); */ androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable.<init>(v2, v4);
        v4.mResizePopupRunnable = v2; // androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable
        v2 = new androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor();
        v2 = /* new androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor(v4); */ androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor.<init>(v2, v4);
        v4.mTouchInterceptor = v2; // androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor
        v2 = new androidx.appcompat.widget.ListPopupWindow$PopupScrollListener();
        v2 = /* new androidx.appcompat.widget.ListPopupWindow$PopupScrollListener(v4); */ androidx.appcompat.widget.ListPopupWindow$PopupScrollListener.<init>(v2, v4);
        v4.mScrollListener = v2; // androidx.appcompat.widget.ListPopupWindow$PopupScrollListener
        v2 = new androidx.appcompat.widget.ListPopupWindow$ListSelectorHider();
        v2 = /* new androidx.appcompat.widget.ListPopupWindow$ListSelectorHider(v4); */ androidx.appcompat.widget.ListPopupWindow$ListSelectorHider.<init>(v2, v4);
        v4.mHideSelector = v2; // androidx.appcompat.widget.ListPopupWindow$ListSelectorHider
        v2 = new android.graphics.Rect();
        v2 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v2);
        v4.mTempRect = v2; // android.graphics.Rect
        v4.mContext = v5; // android.content.Context
        v2 = new android.os.Handler();
        // virtual: android.content.Context.getMainLooper -> android.os.Looper
        result = android.content.Context.getMainLooper(v5);
        v3 = result;
        v2 = /* new android.os.Handler(v3); */ android.os.Handler.<init>(v2, v3);
        v4.mHandler = v2; // android.os.Handler
        v2 = androidx.appcompat.R$styleable.ListPopupWindow; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v2, v7, v8);
        v2 = result;
        v3 = androidx.appcompat.R$styleable.ListPopupWindow_android_dropDownHorizontalOffset; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v3, v1);
        v3 = result;
        v4.mDropDownHorizontalOffset = v3; // int
        v3 = androidx.appcompat.R$styleable.ListPopupWindow_android_dropDownVerticalOffset; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v3, v1);
        v1 = result;
        v4.mDropDownVerticalOffset = v1; // int
        if (v1 == null) goto L_00e2;
        v4.mDropDownVerticalOffsetSet = v0; // boolean
        android.content.res.TypedArray.recycle(v2);
        v1 = new androidx.appcompat.widget.AppCompatPopupWindow();
        v1 = /* new androidx.appcompat.widget.AppCompatPopupWindow(v5, v6, v7, v8); */ androidx.appcompat.widget.AppCompatPopupWindow.<init>(v1, v5, v6, v7, v8);
        v4.mPopup = v1; // android.widget.PopupWindow
        android.widget.PopupWindow.setInputMethodMode(v1, v0);
        return;
    }

    private int buildDropDown() {
        v15 = this;
        v0 = 0;
        v1 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v2 = -1;
        v3 = 0;
        v4 = 1;
        if (v1 != null) goto L_0188;
        v1 = v15.mContext; // android.content.Context
        v5 = new androidx.appcompat.widget.ListPopupWindow$2();
        v5 = /* new androidx.appcompat.widget.ListPopupWindow$2(v15); */ androidx.appcompat.widget.ListPopupWindow$2.<init>(v5, v15);
        v15.mShowDropDownRunnable = v5; // java.lang.Runnable
        v5 = v15.mModal; // boolean
        v5 ^= v4;
        // virtual: androidx.appcompat.widget.ListPopupWindow.createDropDownListView -> androidx.appcompat.widget.DropDownListView
        result = androidx.appcompat.widget.ListPopupWindow.createDropDownListView(v15, v1, v5);
        v5 = result;
        v15.mDropDownList = v5; // androidx.appcompat.widget.DropDownListView
        v6 = v15.mDropDownListHighlight; // android.graphics.drawable.Drawable
        if (v6 == null) goto L_0046;
        androidx.appcompat.widget.DropDownListView.setSelector(v5, v6);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v6 = v15.mAdapter; // android.widget.ListAdapter
        androidx.appcompat.widget.DropDownListView.setAdapter(v5, v6);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v6 = v15.mItemClickListener; // android.widget.AdapterView$OnItemClickListener
        androidx.appcompat.widget.DropDownListView.setOnItemClickListener(v5, v6);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        androidx.appcompat.widget.DropDownListView.setFocusable(v5, v4);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        androidx.appcompat.widget.DropDownListView.setFocusableInTouchMode(v5, v4);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v6 = new androidx.appcompat.widget.ListPopupWindow$3();
        v6 = /* new androidx.appcompat.widget.ListPopupWindow$3(v15); */ androidx.appcompat.widget.ListPopupWindow$3.<init>(v6, v15);
        androidx.appcompat.widget.DropDownListView.setOnItemSelectedListener(v5, v6);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v6 = v15.mScrollListener; // androidx.appcompat.widget.ListPopupWindow$PopupScrollListener
        androidx.appcompat.widget.DropDownListView.setOnScrollListener(v5, v6);
        v5 = v15.mItemSelectedListener; // android.widget.AdapterView$OnItemSelectedListener
        if (v5 == null) goto L_00aa;
        v6 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        androidx.appcompat.widget.DropDownListView.setOnItemSelectedListener(v6, v5);
        v5 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v6 = v15.mPromptView; // android.view.View
        if (v6 == null) goto L_017c;
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v7, v1);
        android.widget.LinearLayout.setOrientation(v7, v4);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v9 = 1.0f; // 0x3f800000
        v8 = /* new android.widget.LinearLayout$LayoutParams(v2, v3, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v2, v3, v9);
        v9 = v15.mPromptPosition; // int
        switch (v9) { /* packed/sparse-switch */ }
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        v10 = "Invalid hint position ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v10 = v15.mPromptPosition; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v10 = "ListPopupWindow";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v10, v9);
        goto L_0130;
        android.widget.LinearLayout.addView(v7, v5, v8);
        android.widget.LinearLayout.addView(v7, v6);
        goto L_0130;
        android.widget.LinearLayout.addView(v7, v6);
        android.widget.LinearLayout.addView(v7, v5, v8);
        v9 = v15.mDropDownWidth; // int
        if (v9 < 0) goto L_0142;
        v9 = -0.0f; // 0x80000000
        v10 = v15.mDropDownWidth; // int
        goto L_0146;
        v9 = 0;
        v10 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v10, v9);
        v11 = result;
        v12 = 0;
        android.view.View.measure(v6, v11, v3);
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v13 = result;
        v8 = v13;
        v8 = (android.widget.LinearLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v6);
        v13 = result;
        v14 = v8.topMargin; // int
        v13 += v14;
        v14 = v8.bottomMargin; // int
        v13 += v14;
        v5 = v7;
        v0 = v13;
        v7 = v15.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setContentView(v7, v5);
        goto L_01c6;
        v1 = v15.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getContentView -> android.view.View
        result = android.widget.PopupWindow.getContentView(v1);
        v1 = result;
        v5 = v1;
        v5 = (android.view.ViewGroup) v0;
        v1 = v15.mPromptView; // android.view.View
        if (v1 == null) goto L_01c6;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v6 = result;
        v6 = (android.widget.LinearLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v1);
        v7 = result;
        v8 = v6.topMargin; // int
        v7 += v8;
        v8 = v6.bottomMargin; // int
        v0 = v7 + v8;
        v1 = v15.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.PopupWindow.getBackground(v1);
        v1 = result;
        if (v1 == null) goto L_020a;
        v6 = v15.mTempRect; // android.graphics.Rect
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v1, v6);
        v6 = v15.mTempRect; // android.graphics.Rect
        v6 = v6.top; // int
        v7 = v15.mTempRect; // android.graphics.Rect
        v7 = v7.bottom; // int
        v6 += v7;
        v7 = v15.mDropDownVerticalOffsetSet; // boolean
        if (v7 != null) goto L_0216;
        v7 = v15.mTempRect; // android.graphics.Rect
        v7 = v7.top; // int
        v7 = -v7;
        v15.mDropDownVerticalOffset = v7; // int
        goto L_0216;
        v6 = v15.mTempRect; // android.graphics.Rect
        android.graphics.Rect.setEmpty(v6);
        v6 = 0;
        v7 = v15.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getInputMethodMode -> int
        result = android.widget.PopupWindow.getInputMethodMode(v7);
        v7 = result;
        v8 = 2;
        if (v7 != v8) goto L_022a;
        v3 = 1;
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v15);
        v4 = result;
        v7 = v15.mDropDownVerticalOffset; // int
        // direct: androidx.appcompat.widget.ListPopupWindow.getMaxAvailableHeight -> int
        result = androidx.appcompat.widget.ListPopupWindow.getMaxAvailableHeight(v15, v4, v7, v3);
        v4 = result;
        v7 = v15.mDropDownAlwaysVisible; // boolean
        if (v7 != null) goto L_031a;
        v7 = v15.mDropDownHeight; // int
        if (v7 != v2) goto L_0250;
        goto L_031a;
        v2 = v15.mDropDownWidth; // int
        v7 = 2.0f; // 0x40000000
        switch (v2) { /* packed/sparse-switch */ }
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v7);
        v2 = result;
        goto L_02d8;
        v2 = v15.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.widthPixels; // int
        v8 = v15.mTempRect; // android.graphics.Rect
        v8 = v8.left; // int
        v9 = v15.mTempRect; // android.graphics.Rect
        v9 = v9.right; // int
        v8 += v9;
        v2 -= v8;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v7);
        v2 = result;
        goto L_02d8;
        v2 = v15.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.widthPixels; // int
        v7 = v15.mTempRect; // android.graphics.Rect
        v7 = v7.left; // int
        v8 = v15.mTempRect; // android.graphics.Rect
        v8 = v8.right; // int
        v7 += v8;
        v2 -= v7;
        v7 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v7);
        v2 = result;
        v7 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        v9 = 0;
        v10 = -1;
        v11 = v4 - v0;
        v12 = -1;
        v8 = v2;
        result = androidx.appcompat.widget.DropDownListView.measureHeightOfChildrenCompat(v7, v8, v9, v10, v11, v12); // int
        v7 = result;
        if (v7 <= 0) goto L_0314;
        v8 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getPaddingTop -> int
        result = androidx.appcompat.widget.DropDownListView.getPaddingTop(v8);
        v8 = result;
        v9 = v15.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getPaddingBottom -> int
        result = androidx.appcompat.widget.DropDownListView.getPaddingBottom(v9);
        v9 = result;
        v8 += v9;
        v9 = v6 + v8;
        v0 += v9;
        v8 = v7 + v0;
        return v8;
        v2 = v4 + v6;
        return v2;
        v0 = v0;
        // filled-new-array/range byte()
        v0 = v65534;
        // op_0xff
        v0 = new byte[v0];
        v0 = v0;
    }

    private int getMaxAvailableHeight(android.view.View p0, int p1, boolean p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = androidx.appcompat.widget.ListPopupWindow.sGetMaxAvailableHeightMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_006e;
        v1 = v5.mPopup; // android.widget.PopupWindow
        v2 = 3;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        v0[v2] = v6;
        v3 = 1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v4 = result;
        v0[v2] = v4;
        v3 = 2;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v8);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v1, v2);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = "ListPopupWindow";
        v2 = "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        v0 = v5.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getMaxAvailableHeight -> int
        result = android.widget.PopupWindow.getMaxAvailableHeight(v0, v6, v7);
        v0 = result;
        return v0;
    }

    private static boolean isConfirmKey(int p0) {
        v1 = p0;
        v0 = 66;
        if (v1 == v0) goto L_001a;
        v0 = 23;
        if (v1 != v0) goto L_0016;
        goto L_001a;
        v0 = 0;
        goto L_001c;
        v0 = 1;
        return v0;
    }

    private void removePromptView() {
        v3 = this;
        v0 = v3.mPromptView; // android.view.View
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_002c;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        v2 = v3.mPromptView; // android.view.View
        android.view.ViewGroup.removeView(v1, v2);
        return;
    }

    private void setPopupClipToScreenEnabled(boolean p0) {
        v5 = this;
        v6 = p0;
        v0 = androidx.appcompat.widget.ListPopupWindow.sClipToWindowEnabledMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0044;
        v1 = v5.mPopup; // android.widget.PopupWindow
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v6);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v1, v2);
        goto L_0044;
        v0 = exception;
        v1 = "ListPopupWindow";
        v2 = "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
    }

    public boolean isItemRemoved() {
        v2 = this;
        v0 = v2.mDropDownList; // androidx.appcompat.widget.DropDownListView
        if (v0 == null) goto L_001a;
        v1 = 1;
        androidx.appcompat.widget.DropDownListView.setListSelectionHidden(v0, v1);
        androidx.appcompat.widget.DropDownListView.requestLayout(v0);
        return;
    }

    public void ListPopupWindow() {
        v1 = this;
        v2 = v7;
        v0 = new androidx.appcompat.widget.ListPopupWindow$1();
        v0 = /* new androidx.appcompat.widget.ListPopupWindow$1(v1, v2); */ androidx.appcompat.widget.ListPopupWindow$1.<init>(v0, v1, v2);
        return v0;
    }

     int findReferenceIndexFromCache(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.DropDownListView();
        v0 = /* new androidx.appcompat.widget.DropDownListView(v2, v3); */ androidx.appcompat.widget.DropDownListView.<init>(v0, v2, v3);
        return v0;
    }

    public int getCachedSpanIndex(int p0, int p1) {
        v2 = this;
        v0 = v2.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.dismiss(v0);
        androidx.appcompat.widget.ListPopupWindow.removePromptView(v2);
        v0 = v2.mPopup; // android.widget.PopupWindow
        v1 = 0;
        android.widget.PopupWindow.setContentView(v0, v1);
        v2.mDropDownList = v1; // androidx.appcompat.widget.DropDownListView
        v0 = v2.mHandler; // android.os.Handler
        v1 = v2.mResizePopupRunnable; // androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable
        android.os.Handler.removeCallbacks(v0, v1);
        return;
    }

    public int getSpanGroupIndex(int p0, int p1) {
        v1 = this;
        v0 = v1.mDropDownAnchorView; // android.view.View
        return v0;
    }

    public int getSpanIndex(int p0, int p1) {
        v1 = this;
        v0 = v1.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getAnimationStyle -> int
        result = android.widget.PopupWindow.getAnimationStyle(v0);
        v0 = result;
        return v0;
    }

    public int getSpanSize(int p0) {
        v1 = this;
        v0 = v1.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.PopupWindow.getBackground(v0);
        v0 = result;
        return v0;
    }

    public void invalidateSpanIndexCache() {
        v1 = this;
        v0 = v1.mDropDownHeight; // int
        return v0;
    }

    public boolean isSpanIndexCacheEnabled() {
        v1 = this;
        v0 = v1.mDropDownHorizontalOffset; // int
        return v0;
    }

    public void setSpanIndexCacheEnabled(boolean p0) {
        v1 = this;
        v0 = v1.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getInputMethodMode -> int
        result = android.widget.PopupWindow.getInputMethodMode(v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mDropDownList; // androidx.appcompat.widget.DropDownListView
        return v0;
    }

    public void ListPopupWindow(android.content.Context p0, int p1, int p2, boolean p3) {
        v1 = this;
        v0 = v1.mPromptPosition; // int
        return v0;
    }

    public void ListPopupWindow(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v1 = this;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v1);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = 0;
        return v0;
        v0 = v1.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItem -> java.lang.Object
        result = androidx.appcompat.widget.DropDownListView.getSelectedItem(v0);
        v0 = result;
        return v0;
    }

    public void addDisappearingView(android.view.View p0) {
        v2 = this;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v2);
        v0 = result;
        if (v0 != null) goto L_0016;
        v0 = 9223372036854775808L;
        return v0;
        v0 = v2.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItemId -> long
        result = androidx.appcompat.widget.DropDownListView.getSelectedItemId(v0);
        v0 = result;
        return v0;
    }

    public void addDisappearingView(android.view.View p0, int p1) {
        v1 = this;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v1);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = -1;
        return v0;
        v0 = v1.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItemPosition -> int
        result = androidx.appcompat.widget.DropDownListView.getSelectedItemPosition(v0);
        v0 = result;
        return v0;
    }

    public void addView(android.view.View p0) {
        v1 = this;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v1);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = 0;
        return v0;
        v0 = v1.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedView -> android.view.View
        result = androidx.appcompat.widget.DropDownListView.getSelectedView(v0);
        v0 = result;
        return v0;
    }

    public void addView(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getSoftInputMode -> int
        result = android.widget.PopupWindow.getSoftInputMode(v0);
        v0 = result;
        return v0;
    }

    public void assignSpans(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, int p3, boolean p4) {
        v1 = this;
        v0 = v1.mDropDownVerticalOffsetSet; // boolean
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v1.mDropDownVerticalOffset; // int
        return v0;
    }

    public void cachePreLayoutSpanMapping() {
        v1 = this;
        v0 = v1.mDropDownWidth; // int
        return v0;
    }

    public int[] calculateItemBorders(int[] p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mDropDownAlwaysVisible; // boolean
        return v0;
    }

    public void calculateItemDecorationsForChild(android.view.View p0, android.graphics.Rect p1) {
        v2 = this;
        v0 = v2.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getInputMethodMode -> int
        result = android.widget.PopupWindow.getInputMethodMode(v0);
        v0 = result;
        v1 = 2;
        if (v0 != v1) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    public boolean checkLayoutParams(androidx.recyclerview.widget.RecyclerView$LayoutParams p0) {
        v1 = this;
        v0 = v1.mModal; // boolean
        return v0;
    }

    public int chooseSize(int p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.isShowing -> boolean
        result = android.widget.PopupWindow.isShowing(v0);
        v0 = result;
        return v0;
    }

    public void clearPreLayoutSpanMappingCache() {
        v10 = this;
        v11 = v17;
        v12 = v18;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v10);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0146;
        v0 = 62;
        if (v11 == v0) goto L_0146;
        v0 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItemPosition -> int
        result = androidx.appcompat.widget.DropDownListView.getSelectedItemPosition(v0);
        v0 = result;
        if (v0 >= 0) goto L_003e;
        // static: androidx.appcompat.widget.ListPopupWindow.isConfirmKey -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isConfirmKey(v11);
        v0 = result;
        if (v0 != null) goto L_0146;
        v0 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItemPosition -> int
        result = androidx.appcompat.widget.DropDownListView.getSelectedItemPosition(v0);
        v0 = result;
        v2 = v10.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.isAboveAnchor -> boolean
        result = android.widget.PopupWindow.isAboveAnchor(v2);
        v2 = result;
        v3 = 1;
        v2 ^= v3;
        v4 = v10.mAdapter; // android.widget.ListAdapter
        v5 = 2147483647;
        v6 = -0.0f; // 0x80000000
        if (v4 == null) goto L_00b2;
        // interface: android.widget.ListAdapter.areAllItemsEnabled -> boolean
        result = android.widget.ListAdapter.areAllItemsEnabled(v4);
        v7 = result;
        if (v7 == null) goto L_007c;
        v8 = 0;
        goto L_0088;
        v8 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.lookForSelectablePosition -> int
        result = androidx.appcompat.widget.DropDownListView.lookForSelectablePosition(v8, v1, v3);
        v8 = result;
        v5 = v8;
        if (v7 == null) goto L_009a;
        // interface: android.widget.ListAdapter.getCount -> int
        result = android.widget.ListAdapter.getCount(v4);
        v8 = result;
        v8 -= v3;
        goto L_00b0;
        v8 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // interface: android.widget.ListAdapter.getCount -> int
        result = android.widget.ListAdapter.getCount(v4);
        v9 = result;
        v9 -= v3;
        // virtual: androidx.appcompat.widget.DropDownListView.lookForSelectablePosition -> int
        result = androidx.appcompat.widget.DropDownListView.lookForSelectablePosition(v8, v9, v1);
        v8 = result;
        v6 = v8;
        v7 = 19;
        if (v2 == null) goto L_00c2;
        if (v11 != v7) goto L_00c2;
        if (v0 <= v5) goto L_00d2;
        v8 = 20;
        if (v2 != null) goto L_00ea;
        if (v11 != v8) goto L_00ea;
        if (v0 < v6) goto L_00ea;
        androidx.appcompat.widget.ListPopupWindow.clearListSelection(v10);
        v1 = v10.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setInputMethodMode(v1, v3);
        androidx.appcompat.widget.ListPopupWindow.show(v10);
        return v3;
        v9 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        androidx.appcompat.widget.DropDownListView.setListSelectionHidden(v9, v1);
        v9 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.onKeyDown -> boolean
        result = androidx.appcompat.widget.DropDownListView.onKeyDown(v9, v11, v12);
        v9 = result;
        if (v9 == null) goto L_012a;
        v7 = v10.mPopup; // android.widget.PopupWindow
        v8 = 2;
        android.widget.PopupWindow.setInputMethodMode(v7, v8);
        v7 = v10.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.requestFocusFromTouch -> boolean
        result = androidx.appcompat.widget.DropDownListView.requestFocusFromTouch(v7);
        androidx.appcompat.widget.ListPopupWindow.show(v10);
        switch (v11) { /* packed/sparse-switch */ }
        goto L_0146;
        return v3;
        if (v2 == null) goto L_0138;
        if (v11 != v8) goto L_0138;
        if (v0 != v6) goto L_0146;
        return v3;
        if (v2 != null) goto L_0146;
        if (v11 != v7) goto L_0146;
        if (v0 != v5) goto L_0146;
        return v3;
        return v1;
        v0 = v0;
        v0 = 0;
        v0 = 1507328;
        // op_0x42
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void collectPrefetchPositionsForLayoutState(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.LinearLayoutManager$LayoutState p1, androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = 4;
        if (v5 != v0) goto L_008e;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v4);
        v0 = result;
        if (v0 == null) goto L_008e;
        v0 = v4.mDropDownAnchorView; // android.view.View
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v6);
        v1 = result;
        v2 = 1;
        if (v1 != null) goto L_0050;
        // virtual: android.view.KeyEvent.getRepeatCount -> int
        result = android.view.KeyEvent.getRepeatCount(v6);
        v1 = result;
        if (v1 != null) goto L_0050;
        // virtual: android.view.View.getKeyDispatcherState -> android.view.KeyEvent$DispatcherState
        result = android.view.View.getKeyDispatcherState(v0);
        v1 = result;
        if (v1 == null) goto L_004e;
        android.view.KeyEvent$DispatcherState.startTracking(v1, v6, v4);
        return v2;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v6);
        v1 = result;
        if (v1 != v2) goto L_008e;
        // virtual: android.view.View.getKeyDispatcherState -> android.view.KeyEvent$DispatcherState
        result = android.view.View.getKeyDispatcherState(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        android.view.KeyEvent$DispatcherState.handleUpEvent(v1, v6);
        // virtual: android.view.KeyEvent.isTracking -> boolean
        result = android.view.KeyEvent.isTracking(v6);
        v3 = result;
        if (v3 == null) goto L_008e;
        // virtual: android.view.KeyEvent.isCanceled -> boolean
        result = android.view.KeyEvent.isCanceled(v6);
        v3 = result;
        if (v3 != null) goto L_008e;
        androidx.appcompat.widget.ListPopupWindow.dismiss(v4);
        return v2;
        v0 = 0;
        return v0;
    }

    public int convertFocusDirectionToLayoutDirection(int p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v2);
        v0 = result;
        if (v0 == null) goto L_004c;
        v0 = v2.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getSelectedItemPosition -> int
        result = androidx.appcompat.widget.DropDownListView.getSelectedItemPosition(v0);
        v0 = result;
        if (v0 < 0) goto L_004c;
        v0 = v2.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.onKeyUp -> boolean
        result = androidx.appcompat.widget.DropDownListView.onKeyUp(v0, v3, v4);
        v0 = result;
        if (v0 == null) goto L_004a;
        // static: androidx.appcompat.widget.ListPopupWindow.isConfirmKey -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isConfirmKey(v3);
        v1 = result;
        if (v1 == null) goto L_004a;
        androidx.appcompat.widget.ListPopupWindow.dismiss(v2);
        return v0;
        v0 = 0;
        return v0;
    }

    public void ensureAnchorIsInCorrectSpan(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p2, int p3) {
        v9 = this;
        v10 = p0;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v9);
        v0 = result;
        if (v0 == null) goto L_0058;
        v0 = v9.mItemClickListener; // android.widget.AdapterView$OnItemClickListener
        if (v0 == null) goto L_0054;
        v0 = v9.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition -> int
        result = androidx.appcompat.widget.DropDownListView.getFirstVisiblePosition(v0);
        v1 = result;
        v1 = v10 - v1;
        // virtual: androidx.appcompat.widget.DropDownListView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.DropDownListView.getChildAt(v0, v1);
        v7 = result;
        // virtual: androidx.appcompat.widget.DropDownListView.getAdapter -> android.widget.ListAdapter
        result = androidx.appcompat.widget.DropDownListView.getAdapter(v0);
        v8 = result;
        v1 = v9.mItemClickListener; // android.widget.AdapterView$OnItemClickListener
        // interface: android.widget.ListAdapter.getItemId -> long
        result = android.widget.ListAdapter.getItemId(v8, v10);
        v5 = result;
        v2 = v0;
        v3 = v7;
        v4 = v10;
        android.widget.AdapterView$OnItemClickListener.onItemClick(v1, v2, v3, v4, v5, v6);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void ensureLayoutState() {
        v2 = this;
        v0 = v2.mHandler; // android.os.Handler
        v1 = v2.mShowDropDownRunnable; // java.lang.Runnable
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v0, v1);
        return;
    }

    public android.view.View findContainingItemView(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mObserver; // android.database.DataSetObserver
        if (v0 != null) goto L_0020;
        v0 = new androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver();
        v0 = /* new androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver(v2); */ androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver.<init>(v0, v2);
        v2.mObserver = v0; // android.database.DataSetObserver
        goto L_002e;
        v1 = v2.mAdapter; // android.widget.ListAdapter
        if (v1 == null) goto L_002e;
        android.widget.ListAdapter.unregisterDataSetObserver(v1, v0);
        v2.mAdapter = v3; // android.widget.ListAdapter
        if (v3 == null) goto L_0040;
        v0 = v2.mObserver; // android.database.DataSetObserver
        android.widget.ListAdapter.registerDataSetObserver(v3, v0);
        v0 = v2.mDropDownList; // androidx.appcompat.widget.DropDownListView
        if (v0 == null) goto L_0052;
        v1 = v2.mAdapter; // android.widget.ListAdapter
        androidx.appcompat.widget.DropDownListView.setAdapter(v0, v1);
        return;
    }

    public android.view.View findReferenceChild(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, int p3, int p4) {
        v0 = this;
        v1 = p0;
        v0.mDropDownAnchorView = v1; // android.view.View
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateDefaultLayoutParams() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setAnimationStyle(v0, v2);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateLayoutParams(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setBackgroundDrawable(v0, v2);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.PopupWindow.getBackground(v0);
        v0 = result;
        if (v0 == null) goto L_003c;
        v1 = v3.mTempRect; // android.graphics.Rect
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v0, v1);
        v1 = v3.mTempRect; // android.graphics.Rect
        v1 = v1.left; // int
        v2 = v3.mTempRect; // android.graphics.Rect
        v2 = v2.right; // int
        v1 += v2;
        v1 += v4;
        v3.mDropDownWidth = v1; // int
        goto L_0042;
        androidx.appcompat.widget.ListPopupWindow.setWidth(v3, v4);
        return;
    }

    public android.view.View getChildAt(int p0) {
        v0 = this;
        v1 = p0;
        v0.mDropDownAlwaysVisible = v1; // boolean
        return;
    }

    public int getChildCount() {
        v0 = this;
        v1 = v6;
        v0.mDropDownGravity = v1; // int
        return;
    }

    public int getChildMeasureSpec(int p0, int p1, int p2, int p3, boolean p4) {
        v0 = this;
        v1 = p0;
        v0.mEpicenterBounds = v1; // android.graphics.Rect
        return;
    }

    public int getColumnCountForAccessibility(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v0 = this;
        v1 = p0;
        v0.mForceIgnoreOutsideTouch = v1; // boolean
        return;
    }

    public int getHeight() {
        v2 = this;
        v3 = v8;
        if (v3 >= 0) goto L_002c;
        v0 = -2;
        if (v0 == v3) goto L_002c;
        v0 = -1;
        if (v0 != v3) goto L_001a;
        goto L_002c;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2.mDropDownHeight = v3; // int
        return;
    }

    public int getHeightMode() {
        v0 = this;
        v1 = v6;
        v0.mDropDownHorizontalOffset = v1; // int
        return;
    }

    public int getMinimumHeight() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setInputMethodMode(v0, v2);
        return;
    }

     int getMinimumWidth() {
        v0 = this;
        v1 = v6;
        v0.mListItemExpandMaximum = v1; // int
        return;
    }

    public int getOrientation() {
        v0 = this;
        v1 = v6;
        v0.mDropDownListHighlight = v1; // android.graphics.drawable.Drawable
        return;
    }

    public int getPaddingBottom() {
        v1 = this;
        v2 = v7;
        v1.mModal = v2; // boolean
        v0 = v1.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setFocusable(v0, v2);
        return;
    }

    public int getPaddingLeft() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setOnDismissListener(v0, v2);
        return;
    }

    public int getPaddingRight() {
        v0 = this;
        v1 = v6;
        v0.mItemClickListener = v1; // android.widget.AdapterView$OnItemClickListener
        return;
    }

    public int getPaddingTop() {
        v0 = this;
        v1 = v6;
        v0.mItemSelectedListener = v1; // android.widget.AdapterView$OnItemSelectedListener
        return;
    }

    public int getPosition(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        v1.mOverlapAnchorSet = v0; // boolean
        v1.mOverlapAnchor = v2; // boolean
        return;
    }

    public int getRowCountForAccessibility(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v0 = this;
        v1 = p0;
        v0.mPromptPosition = v1; // int
        return;
    }

    public int getSpaceForSpanRange(int p0, int p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        androidx.appcompat.widget.ListPopupWindow.removePromptView(v1);
        v1.mPromptView = v2; // android.view.View
        if (v0 == null) goto L_0028;
        androidx.appcompat.widget.ListPopupWindow.show(v1);
        return;
    }

    public int getSpanCount() {
        v2 = this;
        v3 = v8;
        v0 = v2.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v2);
        v1 = result;
        if (v1 == null) goto L_003e;
        if (v0 == null) goto L_003e;
        v1 = 0;
        androidx.appcompat.widget.DropDownListView.setListSelectionHidden(v0, v1);
        androidx.appcompat.widget.DropDownListView.setSelection(v0, v3);
        // virtual: androidx.appcompat.widget.DropDownListView.getChoiceMode -> int
        result = androidx.appcompat.widget.DropDownListView.getChoiceMode(v0);
        v1 = result;
        if (v1 == null) goto L_003e;
        v1 = 1;
        androidx.appcompat.widget.DropDownListView.setItemChecked(v0, v3, v1);
        return;
    }

    public int getSpanGroupIndex(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setSoftInputMode(v0, v2);
        return;
    }

    public int getSpanIndex(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        v1 = this;
        v2 = p0;
        v1.mDropDownVerticalOffset = v2; // int
        v0 = 1;
        v1.mDropDownVerticalOffsetSet = v0; // boolean
        return;
    }

    public int getSpanSize(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        v0 = this;
        v1 = p0;
        v0.mDropDownWidth = v1; // int
        return;
    }

    public androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup getSpanSizeLookup() {
        v0 = this;
        v1 = v6;
        v0.mDropDownWindowLayoutType = v1; // int
        return;
    }

    public int getWidth() {
        v14 = this;
        // direct: androidx.appcompat.widget.ListPopupWindow.buildDropDown -> int
        result = androidx.appcompat.widget.ListPopupWindow.buildDropDown(v14);
        v0 = result;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isInputMethodNotNeeded -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isInputMethodNotNeeded(v14);
        v1 = result;
        v2 = v14.mPopup; // android.widget.PopupWindow
        v3 = v14.mDropDownWindowLayoutType; // int
        androidx.core.widget.PopupWindowCompat.setWindowLayoutType(v2, v3);
        v2 = v14.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.isShowing -> boolean
        result = android.widget.PopupWindow.isShowing(v2);
        v2 = result;
        v3 = 1;
        v4 = -2;
        v5 = 0;
        v6 = -1;
        if (v2 == null) goto L_0130;
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v14);
        v2 = result;
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v2);
        v2 = result;
        if (v2 != null) goto L_0050;
        return;
        v2 = v14.mDropDownWidth; // int
        if (v2 != v6) goto L_005c;
        v2 = -1;
        goto L_0076;
        if (v2 != v4) goto L_0072;
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v14);
        v2 = result;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v2 = result;
        goto L_0076;
        v2 = v14.mDropDownWidth; // int
        v7 = v14.mDropDownHeight; // int
        if (v7 != v6) goto L_00d4;
        if (v1 == null) goto L_0086;
        v4 = v0;
        goto L_0088;
        v4 = -1;
        if (v1 == null) goto L_00b0;
        v7 = v14.mPopup; // android.widget.PopupWindow
        v8 = v14.mDropDownWidth; // int
        if (v8 != v6) goto L_009c;
        v8 = -1;
        goto L_009e;
        v8 = 0;
        android.widget.PopupWindow.setWidth(v7, v8);
        v7 = v14.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setHeight(v7, v5);
        goto L_00e0;
        v7 = v14.mPopup; // android.widget.PopupWindow
        v8 = v14.mDropDownWidth; // int
        if (v8 != v6) goto L_00c0;
        v8 = -1;
        goto L_00c2;
        v8 = 0;
        android.widget.PopupWindow.setWidth(v7, v8);
        v7 = v14.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setHeight(v7, v6);
        goto L_00e0;
        if (v7 != v4) goto L_00dc;
        v4 = v0;
        goto L_00e0;
        v4 = v14.mDropDownHeight; // int
        v7 = v14.mPopup; // android.widget.PopupWindow
        v8 = v14.mForceIgnoreOutsideTouch; // boolean
        if (v8 != null) goto L_00f6;
        v8 = v14.mDropDownAlwaysVisible; // boolean
        if (v8 != null) goto L_00f6;
        goto L_00f8;
        v3 = 0;
        android.widget.PopupWindow.setOutsideTouchable(v7, v3);
        v8 = v14.mPopup; // android.widget.PopupWindow
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v14);
        v9 = result;
        v10 = v14.mDropDownHorizontalOffset; // int
        v11 = v14.mDropDownVerticalOffset; // int
        if (v2 >= 0) goto L_011a;
        v12 = -1;
        goto L_011c;
        v12 = v2;
        if (v4 >= 0) goto L_0124;
        v13 = -1;
        goto L_0126;
        v13 = v4;
        android.widget.PopupWindow.update(v8, v9, v10, v11, v12, v13);
        goto L_025c;
        v2 = v14.mDropDownWidth; // int
        if (v2 != v6) goto L_013c;
        v2 = -1;
        goto L_0156;
        if (v2 != v4) goto L_0152;
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v14);
        v2 = result;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v2 = result;
        goto L_0156;
        v2 = v14.mDropDownWidth; // int
        v7 = v14.mDropDownHeight; // int
        if (v7 != v6) goto L_0162;
        v4 = -1;
        goto L_016e;
        if (v7 != v4) goto L_016a;
        v4 = v0;
        goto L_016e;
        v4 = v14.mDropDownHeight; // int
        v7 = v14.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setWidth(v7, v2);
        v7 = v14.mPopup; // android.widget.PopupWindow
        android.widget.PopupWindow.setHeight(v7, v4);
        androidx.appcompat.widget.ListPopupWindow.setPopupClipToScreenEnabled(v14, v3);
        v7 = v14.mPopup; // android.widget.PopupWindow
        v8 = v14.mForceIgnoreOutsideTouch; // boolean
        if (v8 != null) goto L_01a0;
        v8 = v14.mDropDownAlwaysVisible; // boolean
        if (v8 != null) goto L_01a0;
        v8 = 1;
        goto L_01a2;
        v8 = 0;
        android.widget.PopupWindow.setOutsideTouchable(v7, v8);
        v7 = v14.mPopup; // android.widget.PopupWindow
        v8 = v14.mTouchInterceptor; // androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor
        android.widget.PopupWindow.setTouchInterceptor(v7, v8);
        v7 = v14.mOverlapAnchorSet; // boolean
        if (v7 == null) goto L_01cc;
        v7 = v14.mPopup; // android.widget.PopupWindow
        v8 = v14.mOverlapAnchor; // boolean
        androidx.core.widget.PopupWindowCompat.setOverlapAnchor(v7, v8);
        v7 = androidx.appcompat.widget.ListPopupWindow.sSetEpicenterBoundsMethod; // static java.lang.reflect.Method
        if (v7 == null) goto L_0200;
        v8 = v14.mPopup; // android.widget.PopupWindow
        v3 = new java.lang.Object[v3];
        v9 = v14.mEpicenterBounds; // android.graphics.Rect
        v0[v3] = v9;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v7, v8, v3);
        goto L_0200;
        v3 = exception;
        v5 = "ListPopupWindow";
        v7 = "Could not invoke setEpicenterBounds on PopupWindow";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v5, v7, v3);
        v3 = v14.mPopup; // android.widget.PopupWindow
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v14);
        v5 = result;
        v7 = v14.mDropDownHorizontalOffset; // int
        v8 = v14.mDropDownVerticalOffset; // int
        v9 = v14.mDropDownGravity; // int
        androidx.core.widget.PopupWindowCompat.showAsDropDown(v3, v5, v7, v8, v9);
        v3 = v14.mDropDownList; // androidx.appcompat.widget.DropDownListView
        androidx.appcompat.widget.DropDownListView.setSelection(v3, v6);
        v3 = v14.mModal; // boolean
        if (v3 == null) goto L_0240;
        v3 = v14.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.isInTouchMode -> boolean
        result = androidx.appcompat.widget.DropDownListView.isInTouchMode(v3);
        v3 = result;
        if (v3 == null) goto L_0246;
        androidx.appcompat.widget.ListPopupWindow.clearListSelection(v14);
        v3 = v14.mModal; // boolean
        if (v3 != null) goto L_025c;
        v3 = v14.mHandler; // android.os.Handler
        v5 = v14.mHideSelector; // androidx.appcompat.widget.ListPopupWindow$ListSelectorHider
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v3, v5);
        return;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$1 ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$1;
 class ListPopupWindow$1 extends androidx.appcompat.widget.ForwardingListener {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void 1(androidx.appcompat.widget.ListPopupWindow p0, android.view.View p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new androidx.appcompat.widget.ForwardingListener(v2); */ androidx.appcompat.widget.ForwardingListener.<init>(v0, v2);
        return;
    }

    public androidx.recyclerview.widget.DiffUtil$PostponedUpdate removePostponedUpdate(java.util.List p0, int p1, boolean p2) {
        v1 = this;
        // virtual: androidx.appcompat.widget.ListPopupWindow$1.getPopup -> androidx.appcompat.widget.ListPopupWindow
        result = androidx.appcompat.widget.ListPopupWindow$1.getPopup(v1);
        v0 = result;
        return v0;
    }

    public void 1() {
        v1 = this;
        v0 = v1.this$0; // androidx.appcompat.widget.ListPopupWindow
        return v0;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$2 ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$2;
 class ListPopupWindow$2 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void 2(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void 2() {
        v2 = this;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        // virtual: androidx.appcompat.widget.ListPopupWindow.getAnchorView -> android.view.View
        result = androidx.appcompat.widget.ListPopupWindow.getAnchorView(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: android.view.View.getWindowToken -> android.os.IBinder
        result = android.view.View.getWindowToken(v0);
        v1 = result;
        if (v1 == null) goto L_002a;
        v1 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        androidx.appcompat.widget.ListPopupWindow.show(v1);
        return;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$3 ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$3;
 class ListPopupWindow$3 implements android.widget.AdapterView$OnItemSelectedListener {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void 3(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void 3() {
        v2 = this;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v0;
        v0 = -1;
        if (v5 == v0) goto L_002e;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mDropDownList; // androidx.appcompat.widget.DropDownListView
        if (v0 == null) goto L_002e;
        v1 = 0;
        androidx.appcompat.widget.DropDownListView.setListSelectionHidden(v0, v1);
        return;
    }

    public androidx.recyclerview.widget.DiffUtil$DiffResult calculateDiff(androidx.recyclerview.widget.DiffUtil$Callback p0) {
        v0 = this;
        v1 = p0;
        return;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$ListSelectorHider ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$ListSelectorHider;
 class ListPopupWindow$ListSelectorHider implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void ListSelectorHider(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void drawHorizontal(android.graphics.Canvas p0, androidx.recyclerview.widget.RecyclerView p1) {
        v1 = this;
        v0 = v1.this$0; // androidx.appcompat.widget.ListPopupWindow
        androidx.appcompat.widget.ListPopupWindow.clearListSelection(v0);
        return;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$PopupDataSetObserver ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$PopupDataSetObserver;
 class ListPopupWindow$PopupDataSetObserver extends android.database.DataSetObserver {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void PopupDataSetObserver(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new android.database.DataSetObserver(); */ android.database.DataSetObserver.<init>(v0);
        return;
    }

    public void setDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v0 = v1.this$0; // androidx.appcompat.widget.ListPopupWindow
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.this$0; // androidx.appcompat.widget.ListPopupWindow
        androidx.appcompat.widget.ListPopupWindow.show(v0);
        return;
    }

    public void setOrientation(int p0) {
        v1 = this;
        v0 = v1.this$0; // androidx.appcompat.widget.ListPopupWindow
        androidx.appcompat.widget.ListPopupWindow.dismiss(v0);
        return;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$PopupScrollListener ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$PopupScrollListener;
 class ListPopupWindow$PopupScrollListener implements android.widget.AbsListView$OnScrollListener {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void PopupScrollListener(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void PopupScrollListener(androidx.recyclerview.widget.FastScroller p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public void onAnimationCancel(android.animation.Animator p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = 1;
        if (v4 != v0) goto L_005a;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        // virtual: androidx.appcompat.widget.ListPopupWindow.isInputMethodNotNeeded -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isInputMethodNotNeeded(v0);
        v0 = result;
        if (v0 != null) goto L_005a;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getContentView -> android.view.View
        result = android.widget.PopupWindow.getContentView(v0);
        v0 = result;
        if (v0 == null) goto L_005a;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mHandler; // android.os.Handler
        v1 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v1 = v1.mResizePopupRunnable; // androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable
        android.os.Handler.removeCallbacks(v0, v1);
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mResizePopupRunnable; // androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable
        androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable.run(v0);
        return;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$PopupTouchInterceptor ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$PopupTouchInterceptor;
 class ListPopupWindow$PopupTouchInterceptor implements android.view.View$OnTouchListener {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void PopupTouchInterceptor(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void PopupTouchInterceptor(androidx.recyclerview.widget.RecyclerView p0, android.graphics.drawable.StateListDrawable p1, android.graphics.drawable.Drawable p2, android.graphics.drawable.StateListDrawable p3, android.graphics.drawable.Drawable p4, int p5, int p6, int p7) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v9);
        v0 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v9);
        v1 = result;
        v1 = (int) v1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v9);
        v2 = result;
        v2 = (int) v2;
        if (v0 != null) goto L_0098;
        v3 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v3 = v3.mPopup; // android.widget.PopupWindow
        if (v3 == null) goto L_0098;
        v3 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v3 = v3.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.isShowing -> boolean
        result = android.widget.PopupWindow.isShowing(v3);
        v3 = result;
        if (v3 == null) goto L_0098;
        if (v1 < 0) goto L_0098;
        v3 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v3 = v3.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getWidth -> int
        result = android.widget.PopupWindow.getWidth(v3);
        v3 = result;
        if (v1 >= v3) goto L_0098;
        if (v2 < 0) goto L_0098;
        v3 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v3 = v3.mPopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.getHeight -> int
        result = android.widget.PopupWindow.getHeight(v3);
        v3 = result;
        if (v2 >= v3) goto L_0098;
        v3 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v3 = v3.mHandler; // android.os.Handler
        v4 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v4 = v4.mResizePopupRunnable; // androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable
        v5 = 250L;
        // virtual: android.os.Handler.postDelayed -> boolean
        result = android.os.Handler.postDelayed(v3, v4, v5, v6);
        goto L_00b4;
        v3 = 1;
        if (v0 != v3) goto L_00b4;
        v3 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v3 = v3.mHandler; // android.os.Handler
        v4 = v7.this$0; // androidx.appcompat.widget.ListPopupWindow
        v4 = v4.mResizePopupRunnable; // androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable
        android.os.Handler.removeCallbacks(v3, v4);
        v3 = 0;
        return v3;
    }

}

// --- Inner/Anonymous class: ListPopupWindow$ResizePopupRunnable ---
// Decompiled from: Landroidx/appcompat/widget/ListPopupWindow$ResizePopupRunnable;
 class ListPopupWindow$ResizePopupRunnable implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ListPopupWindow this$0;

     void ResizePopupRunnable(androidx.appcompat.widget.ListPopupWindow p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ListPopupWindow
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void drawHorizontalScrollbar(android.graphics.Canvas p0) {
        v2 = this;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mDropDownList; // androidx.appcompat.widget.DropDownListView
        if (v0 == null) goto L_007e;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v0);
        v0 = result;
        if (v0 == null) goto L_007e;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getCount -> int
        result = androidx.appcompat.widget.DropDownListView.getCount(v0);
        v0 = result;
        v1 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v1 = v1.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getChildCount -> int
        result = androidx.appcompat.widget.DropDownListView.getChildCount(v1);
        v1 = result;
        if (v0 <= v1) goto L_007e;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mDropDownList; // androidx.appcompat.widget.DropDownListView
        // virtual: androidx.appcompat.widget.DropDownListView.getChildCount -> int
        result = androidx.appcompat.widget.DropDownListView.getChildCount(v0);
        v0 = result;
        v1 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v1 = v1.mListItemExpandMaximum; // int
        if (v0 > v1) goto L_007e;
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        v0 = v0.mPopup; // android.widget.PopupWindow
        v1 = 2;
        android.widget.PopupWindow.setInputMethodMode(v0, v1);
        v0 = v2.this$0; // androidx.appcompat.widget.ListPopupWindow
        androidx.appcompat.widget.ListPopupWindow.show(v0);
        return;
    }

}
