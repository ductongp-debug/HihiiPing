package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AlertController;
 class AlertController {


    // --- Instance Fields ---
     android.widget.ListAdapter mAdapter;
    private int mAlertDialogLayout;
    private final android.view.View$OnClickListener mButtonHandler;
    private final int mButtonIconDimen;
     android.widget.Button mButtonNegative;
    private android.graphics.drawable.Drawable mButtonNegativeIcon;
     android.os.Message mButtonNegativeMessage;
    private java.lang.CharSequence mButtonNegativeText;
     android.widget.Button mButtonNeutral;
    private android.graphics.drawable.Drawable mButtonNeutralIcon;
     android.os.Message mButtonNeutralMessage;
    private java.lang.CharSequence mButtonNeutralText;
    private int mButtonPanelLayoutHint;
    private int mButtonPanelSideLayout;
     android.widget.Button mButtonPositive;
    private android.graphics.drawable.Drawable mButtonPositiveIcon;
     android.os.Message mButtonPositiveMessage;
    private java.lang.CharSequence mButtonPositiveText;
     int mCheckedItem;
    private final android.content.Context mContext;
    private android.view.View mCustomTitleView;
    final androidx.appcompat.app.AppCompatDialog mDialog;
     android.os.Handler mHandler;
    private android.graphics.drawable.Drawable mIcon;
    private int mIconId;
    private android.widget.ImageView mIconView;
     int mListItemLayout;
     int mListLayout;
     android.widget.ListView mListView;
    private java.lang.CharSequence mMessage;
    private android.widget.TextView mMessageView;
     int mMultiChoiceItemLayout;
     androidx.core.widget.NestedScrollView mScrollView;
    private boolean mShowTitle;
     int mSingleChoiceItemLayout;
    private java.lang.CharSequence mTitle;
    private android.widget.TextView mTitleView;
    private android.view.View mView;
    private int mViewLayoutResId;
    private int mViewSpacingBottom;
    private int mViewSpacingLeft;
    private int mViewSpacingRight;
    private boolean mViewSpacingSpecified;
    private int mViewSpacingTop;
    private final android.view.Window mWindow;

    public void AlertController(android.content.Context p0, androidx.appcompat.app.AppCompatDialog p1, android.view.Window p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        v0 = 0;
        v4.mViewSpacingSpecified = v0; // boolean
        v4.mIconId = v0; // int
        v1 = -1;
        v4.mCheckedItem = v1; // int
        v4.mButtonPanelLayoutHint = v0; // int
        v1 = new androidx.appcompat.app.AlertController$1();
        v1 = /* new androidx.appcompat.app.AlertController$1(v4); */ androidx.appcompat.app.AlertController$1.<init>(v1, v4);
        v4.mButtonHandler = v1; // android.view.View$OnClickListener
        v4.mContext = v5; // android.content.Context
        v4.mDialog = v6; // androidx.appcompat.app.AppCompatDialog
        v4.mWindow = v7; // android.view.Window
        v1 = new androidx.appcompat.app.AlertController$ButtonHandler();
        v1 = /* new androidx.appcompat.app.AlertController$ButtonHandler(v6); */ androidx.appcompat.app.AlertController$ButtonHandler.<init>(v1, v6);
        v4.mHandler = v1; // android.os.Handler
        v1 = androidx.appcompat.R$styleable.AlertDialog; // static int[]
        v2 = androidx.appcompat.R$attr.alertDialogStyle; // static int
        v3 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v3, v1, v2, v0);
        v1 = result;
        v2 = androidx.appcompat.R$styleable.AlertDialog_android_layout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v2 = result;
        v4.mAlertDialogLayout = v2; // int
        v2 = androidx.appcompat.R$styleable.AlertDialog_buttonPanelSideLayout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v2 = result;
        v4.mButtonPanelSideLayout = v2; // int
        v2 = androidx.appcompat.R$styleable.AlertDialog_listLayout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v2 = result;
        v4.mListLayout = v2; // int
        v2 = androidx.appcompat.R$styleable.AlertDialog_multiChoiceItemLayout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v2 = result;
        v4.mMultiChoiceItemLayout = v2; // int
        v2 = androidx.appcompat.R$styleable.AlertDialog_singleChoiceItemLayout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v2 = result;
        v4.mSingleChoiceItemLayout = v2; // int
        v2 = androidx.appcompat.R$styleable.AlertDialog_listItemLayout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v2 = result;
        v4.mListItemLayout = v2; // int
        v2 = androidx.appcompat.R$styleable.AlertDialog_showTitle; // static int
        v3 = 1;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v2, v3);
        v2 = result;
        v4.mShowTitle = v2; // boolean
        v2 = androidx.appcompat.R$styleable.AlertDialog_buttonIconDimen; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v2, v0);
        v0 = result;
        v4.mButtonIconDimen = v0; // int
        android.content.res.TypedArray.recycle(v1);
        // virtual: androidx.appcompat.app.AppCompatDialog.supportRequestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDialog.supportRequestWindowFeature(v6, v3);
        return;
    }

    static boolean canTextInput(android.view.View p0) {
        v5 = p0;
        // virtual: android.view.View.onCheckIsTextEditor -> boolean
        result = android.view.View.onCheckIsTextEditor(v5);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0014;
        return v1;
        v0 = (v5 instanceof android.view.ViewGroup) ? 1 : 0;
        v2 = 0;
        if (v0 != null) goto L_0020;
        return v2;
        v0 = v5;
        v0 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v3 = result;
        if (v3 <= 0) goto L_004c;
        v3 = v3 + -1;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v3);
        v5 = result;
        // static: androidx.appcompat.app.AlertController.canTextInput -> boolean
        result = androidx.appcompat.app.AlertController.canTextInput(v5);
        v4 = result;
        if (v4 == null) goto L_002e;
        return v1;
        return v2;
    }

    private void centerButton(android.widget.Button p0) {
        v2 = this;
        v3 = p0;
        // virtual: android.widget.Button.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.Button.getLayoutParams(v3);
        v0 = result;
        v0 = (android.widget.LinearLayout$LayoutParams) v0;
        v1 = 1;
        v0.gravity = v1; // int
        v1 = 0.5f; // 0x3f000000
        v0.weight = v1; // float
        android.widget.Button.setLayoutParams(v3, v0);
        return;
    }

    static void manageScrollIndicators(android.view.View p0, android.view.View p1, android.view.View p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = 0;
        v1 = 4;
        if (v4 == null) goto L_002e;
        v2 = -1;
        // virtual: android.view.View.canScrollVertically -> boolean
        result = android.view.View.canScrollVertically(v3, v2);
        v2 = result;
        if (v2 == null) goto L_0026;
        v2 = 0;
        goto L_0028;
        v2 = 4;
        android.view.View.setVisibility(v4, v2);
        if (v5 == null) goto L_004a;
        v2 = 1;
        // virtual: android.view.View.canScrollVertically -> boolean
        result = android.view.View.canScrollVertically(v3, v2);
        v2 = result;
        if (v2 == null) goto L_0042;
        goto L_0044;
        v0 = 4;
        android.view.View.setVisibility(v5, v0);
        return;
    }

    private android.view.ViewGroup resolvePanel(android.view.View p0, android.view.View p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_002e;
        v0 = (v4 instanceof android.view.ViewStub) ? 1 : 0;
        if (v0 == null) goto L_0026;
        v0 = v4;
        v0 = (android.view.ViewStub) v0;
        // virtual: android.view.ViewStub.inflate -> android.view.View
        result = android.view.ViewStub.inflate(v0);
        v4 = result;
        v0 = v4;
        v0 = (android.view.ViewGroup) v0;
        return v0;
        if (v4 == null) goto L_004e;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_004e;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.removeView(v1, v4);
        v0 = (v3 instanceof android.view.ViewStub) ? 1 : 0;
        if (v0 == null) goto L_0064;
        v0 = v3;
        v0 = (android.view.ViewStub) v0;
        // virtual: android.view.ViewStub.inflate -> android.view.View
        result = android.view.ViewStub.inflate(v0);
        v3 = result;
        v0 = v3;
        v0 = (android.view.ViewGroup) v0;
        return v0;
    }

    private int selectContentView() {
        v3 = this;
        v0 = v3.mButtonPanelSideLayout; // int
        if (v0 != null) goto L_0012;
        v0 = v3.mAlertDialogLayout; // int
        return v0;
        v1 = v3.mButtonPanelLayoutHint; // int
        v2 = 1;
        if (v1 != v2) goto L_001e;
        return v0;
        v0 = v3.mAlertDialogLayout; // int
        return v0;
    }

    private void setScrollIndicators(android.view.ViewGroup p0, android.view.View p1, int p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v0 = v6.mWindow; // android.view.Window
        v1 = androidx.appcompat.R$id.scrollIndicatorUp; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v0, v1);
        v0 = result;
        v1 = v6.mWindow; // android.view.Window
        v2 = androidx.appcompat.R$id.scrollIndicatorDown; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v1, v2);
        v1 = result;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 23;
        if (v2 < v3) goto L_005c;
        androidx.core.view.ViewCompat.setScrollIndicators(v8, v9, v10);
        if (v0 == null) goto L_0050;
        android.view.ViewGroup.removeView(v7, v0);
        if (v1 == null) goto L_0104;
        android.view.ViewGroup.removeView(v7, v1);
        goto L_0104;
        if (v0 == null) goto L_0070;
        v2 = v9 & 1;
        if (v2 != null) goto L_0070;
        android.view.ViewGroup.removeView(v7, v0);
        v0 = 0;
        if (v1 == null) goto L_0084;
        v2 = v9 & 2;
        if (v2 != null) goto L_0084;
        android.view.ViewGroup.removeView(v7, v1);
        v1 = 0;
        if (v0 != null) goto L_008c;
        if (v1 == null) goto L_0104;
        v2 = v0;
        v3 = v1;
        v4 = v6.mMessage; // java.lang.CharSequence
        if (v4 == null) goto L_00c2;
        v4 = v6.mScrollView; // androidx.core.widget.NestedScrollView
        v5 = new androidx.appcompat.app.AlertController$2();
        v5 = /* new androidx.appcompat.app.AlertController$2(v6, v2, v3); */ androidx.appcompat.app.AlertController$2.<init>(v5, v6, v2, v3);
        androidx.core.widget.NestedScrollView.setOnScrollChangeListener(v4, v5);
        v4 = v6.mScrollView; // androidx.core.widget.NestedScrollView
        v5 = new androidx.appcompat.app.AlertController$3();
        v5 = /* new androidx.appcompat.app.AlertController$3(v6, v2, v3); */ androidx.appcompat.app.AlertController$3.<init>(v5, v6, v2, v3);
        // virtual: androidx.core.widget.NestedScrollView.post -> boolean
        result = androidx.core.widget.NestedScrollView.post(v4, v5);
        goto L_0104;
        v4 = v6.mListView; // android.widget.ListView
        if (v4 == null) goto L_00f0;
        v5 = new androidx.appcompat.app.AlertController$4();
        v5 = /* new androidx.appcompat.app.AlertController$4(v6, v2, v3); */ androidx.appcompat.app.AlertController$4.<init>(v5, v6, v2, v3);
        android.widget.ListView.setOnScrollListener(v4, v5);
        v4 = v6.mListView; // android.widget.ListView
        v5 = new androidx.appcompat.app.AlertController$5();
        v5 = /* new androidx.appcompat.app.AlertController$5(v6, v2, v3); */ androidx.appcompat.app.AlertController$5.<init>(v5, v6, v2, v3);
        // virtual: android.widget.ListView.post -> boolean
        result = android.widget.ListView.post(v4, v5);
        goto L_0104;
        if (v2 == null) goto L_00fa;
        android.view.ViewGroup.removeView(v7, v2);
        if (v3 == null) goto L_0104;
        android.view.ViewGroup.removeView(v7, v3);
        return;
    }

    private void setupButtons(android.view.ViewGroup p0) {
        v9 = this;
        v10 = p0;
        v0 = 1;
        v1 = 2;
        v2 = 4;
        v3 = 0;
        v4 = 16908313;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v10, v4);
        v4 = result;
        v4 = (android.widget.Button) v0;
        v9.mButtonPositive = v4; // android.widget.Button
        v5 = v9.mButtonHandler; // android.view.View$OnClickListener
        android.widget.Button.setOnClickListener(v4, v5);
        v4 = v9.mButtonPositiveText; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v4 = result;
        v5 = 8;
        v6 = 0;
        v7 = 0;
        if (v4 == null) goto L_005c;
        v4 = v9.mButtonPositiveIcon; // android.graphics.drawable.Drawable
        if (v4 != null) goto L_005c;
        v4 = v9.mButtonPositive; // android.widget.Button
        android.widget.Button.setVisibility(v4, v5);
        goto L_0096;
        v4 = v9.mButtonPositive; // android.widget.Button
        v8 = v9.mButtonPositiveText; // java.lang.CharSequence
        android.widget.Button.setText(v4, v8);
        v4 = v9.mButtonPositiveIcon; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_008a;
        v8 = v9.mButtonIconDimen; // int
        android.graphics.drawable.Drawable.setBounds(v4, v7, v7, v8, v8);
        v4 = v9.mButtonPositive; // android.widget.Button
        v8 = v9.mButtonPositiveIcon; // android.graphics.drawable.Drawable
        android.widget.Button.setCompoundDrawables(v4, v8, v6, v6, v6);
        v4 = v9.mButtonPositive; // android.widget.Button
        android.widget.Button.setVisibility(v4, v7);
        v3 |= v0;
        v4 = 16908314;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v10, v4);
        v4 = result;
        v4 = (android.widget.Button) v0;
        v9.mButtonNegative = v4; // android.widget.Button
        v8 = v9.mButtonHandler; // android.view.View$OnClickListener
        android.widget.Button.setOnClickListener(v4, v8);
        v4 = v9.mButtonNegativeText; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v4 = result;
        if (v4 == null) goto L_00da;
        v4 = v9.mButtonNegativeIcon; // android.graphics.drawable.Drawable
        if (v4 != null) goto L_00da;
        v4 = v9.mButtonNegative; // android.widget.Button
        android.widget.Button.setVisibility(v4, v5);
        goto L_0114;
        v4 = v9.mButtonNegative; // android.widget.Button
        v8 = v9.mButtonNegativeText; // java.lang.CharSequence
        android.widget.Button.setText(v4, v8);
        v4 = v9.mButtonNegativeIcon; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_0108;
        v8 = v9.mButtonIconDimen; // int
        android.graphics.drawable.Drawable.setBounds(v4, v7, v7, v8, v8);
        v4 = v9.mButtonNegative; // android.widget.Button
        v8 = v9.mButtonNegativeIcon; // android.graphics.drawable.Drawable
        android.widget.Button.setCompoundDrawables(v4, v8, v6, v6, v6);
        v4 = v9.mButtonNegative; // android.widget.Button
        android.widget.Button.setVisibility(v4, v7);
        v3 |= v1;
        v4 = 16908315;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v10, v4);
        v4 = result;
        v4 = (android.widget.Button) v0;
        v9.mButtonNeutral = v4; // android.widget.Button
        v8 = v9.mButtonHandler; // android.view.View$OnClickListener
        android.widget.Button.setOnClickListener(v4, v8);
        v4 = v9.mButtonNeutralText; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v4 = result;
        if (v4 == null) goto L_0158;
        v4 = v9.mButtonNeutralIcon; // android.graphics.drawable.Drawable
        if (v4 != null) goto L_0158;
        v4 = v9.mButtonNeutral; // android.widget.Button
        android.widget.Button.setVisibility(v4, v5);
        goto L_0192;
        v4 = v9.mButtonNeutral; // android.widget.Button
        v8 = v9.mButtonNeutralText; // java.lang.CharSequence
        android.widget.Button.setText(v4, v8);
        v4 = v9.mButtonPositiveIcon; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_0186;
        v8 = v9.mButtonIconDimen; // int
        android.graphics.drawable.Drawable.setBounds(v4, v7, v7, v8, v8);
        v4 = v9.mButtonPositive; // android.widget.Button
        v8 = v9.mButtonPositiveIcon; // android.graphics.drawable.Drawable
        android.widget.Button.setCompoundDrawables(v4, v8, v6, v6, v6);
        v4 = v9.mButtonNeutral; // android.widget.Button
        android.widget.Button.setVisibility(v4, v7);
        v3 |= v2;
        v4 = v9.mContext; // android.content.Context
        // static: androidx.appcompat.app.AlertController.shouldCenterSingleButton -> boolean
        result = androidx.appcompat.app.AlertController.shouldCenterSingleButton(v4);
        v4 = result;
        if (v4 == null) goto L_01d0;
        if (v3 != v0) goto L_01b2;
        v4 = v9.mButtonPositive; // android.widget.Button
        androidx.appcompat.app.AlertController.centerButton(v9, v4);
        goto L_01d0;
        if (v3 != v1) goto L_01c2;
        v4 = v9.mButtonNegative; // android.widget.Button
        androidx.appcompat.app.AlertController.centerButton(v9, v4);
        goto L_01d0;
        if (v3 != v2) goto L_01d0;
        v4 = v9.mButtonNeutral; // android.widget.Button
        androidx.appcompat.app.AlertController.centerButton(v9, v4);
        if (v3 == null) goto L_01d6;
        v7 = 1;
        v4 = v7;
        if (v4 != null) goto L_01e2;
        android.view.ViewGroup.setVisibility(v10, v5);
        return;
    }

    private void setupContent(android.view.ViewGroup p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mWindow; // android.view.Window
        v1 = androidx.appcompat.R$id.scrollView; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v0, v1);
        v0 = result;
        v0 = (androidx.core.widget.NestedScrollView) v0;
        v5.mScrollView = v0; // androidx.core.widget.NestedScrollView
        v1 = 0;
        androidx.core.widget.NestedScrollView.setFocusable(v0, v1);
        v0 = v5.mScrollView; // androidx.core.widget.NestedScrollView
        androidx.core.widget.NestedScrollView.setNestedScrollingEnabled(v0, v1);
        v0 = 16908299;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v6, v0);
        v0 = result;
        v0 = (android.widget.TextView) v0;
        v5.mMessageView = v0; // android.widget.TextView
        if (v0 != null) goto L_004e;
        return;
        v1 = v5.mMessage; // java.lang.CharSequence
        if (v1 == null) goto L_005e;
        android.widget.TextView.setText(v0, v1);
        goto L_00be;
        v1 = 8;
        android.widget.TextView.setVisibility(v0, v1);
        v0 = v5.mScrollView; // androidx.core.widget.NestedScrollView
        v2 = v5.mMessageView; // android.widget.TextView
        androidx.core.widget.NestedScrollView.removeView(v0, v2);
        v0 = v5.mListView; // android.widget.ListView
        if (v0 == null) goto L_00b8;
        v0 = v5.mScrollView; // androidx.core.widget.NestedScrollView
        // virtual: androidx.core.widget.NestedScrollView.getParent -> android.view.ViewParent
        result = androidx.core.widget.NestedScrollView.getParent(v0);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        v1 = v5.mScrollView; // androidx.core.widget.NestedScrollView
        // virtual: android.view.ViewGroup.indexOfChild -> int
        result = android.view.ViewGroup.indexOfChild(v0, v1);
        v1 = result;
        android.view.ViewGroup.removeViewAt(v0, v1);
        v2 = v5.mListView; // android.widget.ListView
        v3 = new android.view.ViewGroup$LayoutParams();
        v4 = -1;
        v3 = /* new android.view.ViewGroup$LayoutParams(v4, v4); */ android.view.ViewGroup$LayoutParams.<init>(v3, v4, v4);
        android.view.ViewGroup.addView(v0, v2, v1, v3);
        goto L_00be;
        android.view.ViewGroup.setVisibility(v6, v1);
        return;
    }

    private void setupCustomContent(android.view.ViewGroup p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mView; // android.view.View
        v1 = 0;
        if (v0 == null) goto L_0018;
        v0 = v7.mView; // android.view.View
        goto L_003c;
        v0 = v7.mViewLayoutResId; // int
        if (v0 == null) goto L_003a;
        v0 = v7.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v2 = v7.mViewLayoutResId; // int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v2, v8, v1);
        v0 = result;
        goto L_003c;
        v0 = 0;
        if (v0 == null) goto L_0042;
        v1 = 1;
        if (v1 == null) goto L_0052;
        // static: androidx.appcompat.app.AlertController.canTextInput -> boolean
        result = androidx.appcompat.app.AlertController.canTextInput(v0);
        v2 = result;
        if (v2 != null) goto L_0060;
        v2 = v7.mWindow; // android.view.Window
        v3 = 1.8367099231598242e-40f; // 0x00020000
        android.view.Window.setFlags(v2, v3, v3);
        if (v1 == null) goto L_00c4;
        v2 = v7.mWindow; // android.view.Window
        v3 = androidx.appcompat.R$id.custom; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v2, v3);
        v2 = result;
        v2 = (android.widget.FrameLayout) v0;
        v3 = new android.view.ViewGroup$LayoutParams();
        v4 = -1;
        v3 = /* new android.view.ViewGroup$LayoutParams(v4, v4); */ android.view.ViewGroup$LayoutParams.<init>(v3, v4, v4);
        android.widget.FrameLayout.addView(v2, v0, v3);
        v3 = v7.mViewSpacingSpecified; // boolean
        if (v3 == null) goto L_00a8;
        v3 = v7.mViewSpacingLeft; // int
        v4 = v7.mViewSpacingTop; // int
        v5 = v7.mViewSpacingRight; // int
        v6 = v7.mViewSpacingBottom; // int
        android.widget.FrameLayout.setPadding(v2, v3, v4, v5, v6);
        v3 = v7.mListView; // android.widget.ListView
        if (v3 == null) goto L_00c2;
        // virtual: android.view.ViewGroup.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.ViewGroup.getLayoutParams(v8);
        v3 = result;
        v3 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v4 = 0;
        v3.weight = v4; // float
        goto L_00ce;
        v2 = 8;
        android.view.ViewGroup.setVisibility(v8, v2);
        return;
    }

    private void setupTitle(android.view.ViewGroup p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mCustomTitleView; // android.view.View
        v1 = 8;
        if (v0 == null) goto L_0048;
        v0 = new android.view.ViewGroup$LayoutParams();
        v2 = -1;
        v3 = -2;
        v0 = /* new android.view.ViewGroup$LayoutParams(v2, v3); */ android.view.ViewGroup$LayoutParams.<init>(v0, v2, v3);
        v2 = v7.mCustomTitleView; // android.view.View
        v3 = 0;
        android.view.ViewGroup.addView(v8, v2, v3, v0);
        v2 = v7.mWindow; // android.view.Window
        v3 = androidx.appcompat.R$id.title_template; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v2, v3);
        v2 = result;
        android.view.View.setVisibility(v2, v1);
        goto L_0134;
        v0 = v7.mWindow; // android.view.Window
        v2 = 16908294;
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v0, v2);
        v0 = result;
        v0 = (android.widget.ImageView) v0;
        v7.mIconView = v0; // android.widget.ImageView
        v0 = v7.mTitle; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        v0 = v0 ^ 1;
        if (v0 == null) goto L_010e;
        v2 = v7.mShowTitle; // boolean
        if (v2 == null) goto L_010e;
        v2 = v7.mWindow; // android.view.Window
        v3 = androidx.appcompat.R$id.alertTitle; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v2, v3);
        v2 = result;
        v2 = (android.widget.TextView) v0;
        v7.mTitleView = v2; // android.widget.TextView
        v3 = v7.mTitle; // java.lang.CharSequence
        android.widget.TextView.setText(v2, v3);
        v2 = v7.mIconId; // int
        if (v2 == null) goto L_00b4;
        v1 = v7.mIconView; // android.widget.ImageView
        android.widget.ImageView.setImageResource(v1, v2);
        goto L_0134;
        v2 = v7.mIcon; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_00c8;
        v1 = v7.mIconView; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v1, v2);
        goto L_0134;
        v2 = v7.mTitleView; // android.widget.TextView
        v3 = v7.mIconView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getPaddingLeft -> int
        result = android.widget.ImageView.getPaddingLeft(v3);
        v3 = result;
        v4 = v7.mIconView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getPaddingTop -> int
        result = android.widget.ImageView.getPaddingTop(v4);
        v4 = result;
        v5 = v7.mIconView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getPaddingRight -> int
        result = android.widget.ImageView.getPaddingRight(v5);
        v5 = result;
        v6 = v7.mIconView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getPaddingBottom -> int
        result = android.widget.ImageView.getPaddingBottom(v6);
        v6 = result;
        android.widget.TextView.setPadding(v2, v3, v4, v5, v6);
        v2 = v7.mIconView; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v2, v1);
        goto L_0134;
        v2 = v7.mWindow; // android.view.Window
        v3 = androidx.appcompat.R$id.title_template; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v2, v3);
        v2 = result;
        android.view.View.setVisibility(v2, v1);
        v3 = v7.mIconView; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v3, v1);
        android.view.ViewGroup.setVisibility(v8, v1);
        return;
    }

    private void setupView() {
        v18 = this;
        v0 = v18;
        v1 = v0.mWindow; // android.view.Window
        v2 = androidx.appcompat.R$id.parentPanel; // static int
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v1, v2);
        v1 = result;
        v2 = androidx.appcompat.R$id.topPanel; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v2);
        v2 = result;
        v3 = androidx.appcompat.R$id.contentPanel; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v3);
        v3 = result;
        v4 = androidx.appcompat.R$id.buttonPanel; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v4);
        v4 = result;
        v5 = androidx.appcompat.R$id.customPanel; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v5);
        v5 = result;
        v5 = (android.view.ViewGroup) v0;
        androidx.appcompat.app.AlertController.setupCustomContent(v0, v5);
        v6 = androidx.appcompat.R$id.topPanel; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v5, v6);
        v6 = result;
        v7 = androidx.appcompat.R$id.contentPanel; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v5, v7);
        v7 = result;
        v8 = androidx.appcompat.R$id.buttonPanel; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v5, v8);
        v8 = result;
        // direct: androidx.appcompat.app.AlertController.resolvePanel -> android.view.ViewGroup
        result = androidx.appcompat.app.AlertController.resolvePanel(v0, v6, v2);
        v9 = result;
        // direct: androidx.appcompat.app.AlertController.resolvePanel -> android.view.ViewGroup
        result = androidx.appcompat.app.AlertController.resolvePanel(v0, v7, v3);
        v10 = result;
        // direct: androidx.appcompat.app.AlertController.resolvePanel -> android.view.ViewGroup
        result = androidx.appcompat.app.AlertController.resolvePanel(v0, v8, v4);
        v11 = result;
        androidx.appcompat.app.AlertController.setupContent(v0, v10);
        androidx.appcompat.app.AlertController.setupButtons(v0, v11);
        androidx.appcompat.app.AlertController.setupTitle(v0, v9);
        v12 = 8;
        if (v5 == null) goto L_00b8;
        // virtual: android.view.ViewGroup.getVisibility -> int
        result = android.view.ViewGroup.getVisibility(v5);
        v15 = result;
        if (v15 == v12) goto L_00b8;
        v15 = 1;
        goto L_00ba;
        v15 = 0;
        if (v9 == null) goto L_00ce;
        // virtual: android.view.ViewGroup.getVisibility -> int
        result = android.view.ViewGroup.getVisibility(v9);
        v13 = result;
        if (v13 == v12) goto L_00ce;
        v13 = 1;
        goto L_00d0;
        v13 = 0;
        if (v11 == null) goto L_00e4;
        // virtual: android.view.ViewGroup.getVisibility -> int
        result = android.view.ViewGroup.getVisibility(v11);
        v14 = result;
        if (v14 == v12) goto L_00e4;
        v12 = 1;
        goto L_00e6;
        v12 = 0;
        if (v12 != null) goto L_0118;
        if (v10 == null) goto L_0112;
        v14 = androidx.appcompat.R$id.textSpacerNoButtons; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v10, v14);
        v14 = result;
        if (v14 == null) goto L_010c;
        v17 = v1;
        v1 = 0;
        android.view.View.setVisibility(v14, v1);
        goto L_011c;
        v17 = v1;
        goto L_011c;
        v17 = v1;
        goto L_011c;
        v17 = v1;
        if (v13 == null) goto L_015e;
        v1 = v0.mScrollView; // androidx.core.widget.NestedScrollView
        if (v1 == null) goto L_0130;
        v14 = 1;
        androidx.core.widget.NestedScrollView.setClipToPadding(v1, v14);
        v1 = 0;
        v14 = v0.mMessage; // java.lang.CharSequence
        if (v14 != null) goto L_0142;
        v14 = v0.mListView; // android.widget.ListView
        if (v14 == null) goto L_014e;
        v14 = androidx.appcompat.R$id.titleDividerNoCustom; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v9, v14);
        v1 = result;
        if (v1 == null) goto L_015a;
        v14 = 0;
        android.view.View.setVisibility(v1, v14);
        v14 = 0;
        goto L_0182;
        if (v10 == null) goto L_0180;
        v1 = androidx.appcompat.R$id.textSpacerNoTitle; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v10, v1);
        v1 = result;
        if (v1 == null) goto L_017c;
        v14 = 0;
        android.view.View.setVisibility(v1, v14);
        goto L_0182;
        v14 = 0;
        goto L_0182;
        v14 = 0;
        v1 = v0.mListView; // android.widget.ListView
        v14 = (v1 instanceof androidx.appcompat.app.AlertController$RecycleListView) ? 1 : 0;
        if (v14 == null) goto L_0198;
        v1 = (androidx.appcompat.app.AlertController$RecycleListView) v0;
        androidx.appcompat.app.AlertController$RecycleListView.setHasDecor(v1, v13, v12);
        if (v15 != null) goto L_01de;
        v1 = v0.mListView; // android.widget.ListView
        if (v1 == null) goto L_01a6;
        goto L_01aa;
        v1 = v0.mScrollView; // androidx.core.widget.NestedScrollView
        if (v1 == null) goto L_01d8;
        if (v13 == null) goto L_01b6;
        v14 = 1;
        goto L_01b8;
        v14 = 0;
        if (v12 == null) goto L_01c2;
        v16 = 2;
        goto L_01c6;
        v16 = 0;
        v14 = v14 | v16;
        v16 = v2;
        v2 = 3;
        androidx.appcompat.app.AlertController.setScrollIndicators(v0, v10, v1, v14, v2);
        goto L_01e2;
        v16 = v2;
        goto L_01e2;
        v16 = v2;
        v1 = v0.mListView; // android.widget.ListView
        if (v1 == null) goto L_0210;
        v2 = v0.mAdapter; // android.widget.ListAdapter
        if (v2 == null) goto L_0210;
        android.widget.ListView.setAdapter(v1, v2);
        v2 = v0.mCheckedItem; // int
        v14 = -1;
        if (v2 <= v14) goto L_0210;
        v14 = 1;
        android.widget.ListView.setItemChecked(v1, v2, v14);
        android.widget.ListView.setSelection(v1, v2);
        return;
    }

    private static boolean shouldCenterSingleButton(android.content.Context p0) {
        v4 = p0;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v4);
        v1 = result;
        v2 = androidx.appcompat.R$attr.alertDialogCenterButtons; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v1 = v0.data; // int
        if (v1 == null) goto L_002c;
        goto L_002e;
        v3 = 0;
        return v3;
    }

    public void setSwitchTypeface(android.graphics.Typeface p0) {
        v1 = this;
        v2 = p0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = 0;
        return v0;
        v0 = v1.mButtonPositive; // android.widget.Button
        return v0;
        v0 = v1.mButtonNegative; // android.widget.Button
        return v0;
        v0 = v1.mButtonNeutral; // android.widget.Button
        return v0;
        v65533 = v65535;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

    public void setSwitchTypeface(android.graphics.Typeface p0, int p1) {
        v3 = this;
        v4 = p0;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1 = v3.mContext; // android.content.Context
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        v2 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v4, v0, v2);
        v1 = v0.resourceId; // int
        return v1;
    }

    public void setSwitchTypefaceByIndex(int p0, int p1) {
        v1 = this;
        v0 = v1.mListView; // android.widget.ListView
        return v0;
    }

    public void setTextOff(java.lang.CharSequence p0) {
        v2 = this;
        // direct: androidx.appcompat.app.AlertController.selectContentView -> int
        result = androidx.appcompat.app.AlertController.selectContentView(v2);
        v0 = result;
        v1 = v2.mDialog; // androidx.appcompat.app.AppCompatDialog
        androidx.appcompat.app.AppCompatDialog.setContentView(v1, v0);
        androidx.appcompat.app.AlertController.setupView(v2);
        return;
    }

    public void setThumbDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mScrollView; // androidx.core.widget.NestedScrollView
        if (v0 == null) goto L_0024;
        // virtual: androidx.core.widget.NestedScrollView.executeKeyEvent -> boolean
        result = androidx.core.widget.NestedScrollView.executeKeyEvent(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void setThumbPosition(float p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mScrollView; // androidx.core.widget.NestedScrollView
        if (v0 == null) goto L_0024;
        // virtual: androidx.core.widget.NestedScrollView.executeKeyEvent -> boolean
        result = androidx.core.widget.NestedScrollView.executeKeyEvent(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void setThumbTintList(android.content.res.ColorStateList p0) {
        v2 = this;
        v3 = p0;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        if (v6 != null) goto L_002c;
        if (v5 == null) goto L_002c;
        v0 = v2.mHandler; // android.os.Handler
        // virtual: android.os.Handler.obtainMessage -> android.os.Message
        result = android.os.Handler.obtainMessage(v0, v3, v5);
        v6 = result;
        switch (v3) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Button does not exist";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2.mButtonPositiveText = v4; // java.lang.CharSequence
        v2.mButtonPositiveMessage = v6; // android.os.Message
        v2.mButtonPositiveIcon = v7; // android.graphics.drawable.Drawable
        goto L_006e;
        v2.mButtonNegativeText = v4; // java.lang.CharSequence
        v2.mButtonNegativeMessage = v6; // android.os.Message
        v2.mButtonNegativeIcon = v7; // android.graphics.drawable.Drawable
        goto L_006e;
        v2.mButtonNeutralText = v4; // java.lang.CharSequence
        v2.mButtonNeutralMessage = v6; // android.os.Message
        v2.mButtonNeutralIcon = v7; // android.graphics.drawable.Drawable
        return;
        v65533 = v65535;
        v0 = "";
        v0 = 0;
        v0 = result;
    }

    public void setThumbTintMode(android.graphics.PorterDuff$Mode p0) {
        v0 = this;
        v1 = p0;
        v0.mButtonPanelLayoutHint = v1; // int
        return;
    }

    public void setTrackDrawable(android.graphics.drawable.Drawable p0) {
        v0 = this;
        v1 = p0;
        v0.mCustomTitleView = v1; // android.view.View
        return;
    }

    public void setTrackResource(int p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        v2.mIcon = v0; // android.graphics.drawable.Drawable
        v2.mIconId = v3; // int
        v0 = v2.mIconView; // android.widget.ImageView
        if (v0 == null) goto L_0040;
        if (v3 == null) goto L_0036;
        v1 = 0;
        android.widget.ImageView.setVisibility(v0, v1);
        v0 = v2.mIconView; // android.widget.ImageView
        v1 = v2.mIconId; // int
        android.widget.ImageView.setImageResource(v0, v1);
        goto L_0040;
        v1 = 8;
        android.widget.ImageView.setVisibility(v0, v1);
        return;
    }

    public void setTrackTintList(android.content.res.ColorStateList p0) {
        v2 = this;
        v3 = p0;
        v2.mIcon = v3; // android.graphics.drawable.Drawable
        v0 = 0;
        v2.mIconId = v0; // int
        v1 = v2.mIconView; // android.widget.ImageView
        if (v1 == null) goto L_003a;
        if (v3 == null) goto L_0030;
        android.widget.ImageView.setVisibility(v1, v0);
        v0 = v2.mIconView; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v0, v3);
        goto L_003a;
        v0 = 8;
        android.widget.ImageView.setVisibility(v1, v0);
        return;
    }

    public void setTrackTintMode(android.graphics.PorterDuff$Mode p0) {
        v1 = this;
        v2 = p0;
        v1.mMessage = v2; // java.lang.CharSequence
        v0 = v1.mMessageView; // android.widget.TextView
        if (v0 == null) goto L_001a;
        android.widget.TextView.setText(v0, v2);
        return;
    }

    public void toggle() {
        v1 = this;
        v2 = v7;
        v1.mTitle = v2; // java.lang.CharSequence
        v0 = v1.mTitleView; // android.widget.TextView
        if (v0 == null) goto L_001a;
        android.widget.TextView.setText(v0, v2);
        return;
    }

    public boolean verifyDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1.mView = v0; // android.view.View
        v1.mViewLayoutResId = v2; // int
        v0 = 0;
        v1.mViewSpacingSpecified = v0; // boolean
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v1.mView = v2; // android.view.View
        v0 = 0;
        v1.mViewLayoutResId = v0; // int
        v1.mViewSpacingSpecified = v0; // boolean
        return;
    }

    public void AlertController() {
        v1 = this;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v1.mView = v2; // android.view.View
        v0 = 0;
        v1.mViewLayoutResId = v0; // int
        v0 = 1;
        v1.mViewSpacingSpecified = v0; // boolean
        v1.mViewSpacingLeft = v3; // int
        v1.mViewSpacingTop = v4; // int
        v1.mViewSpacingRight = v5; // int
        v1.mViewSpacingBottom = v6; // int
        return;
    }

}
