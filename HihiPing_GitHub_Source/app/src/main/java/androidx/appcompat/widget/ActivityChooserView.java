package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActivityChooserView;
public class ActivityChooserView extends android.view.ViewGroup implements androidx.appcompat.widget.ActivityChooserModel$ActivityChooserModelClient {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private final android.view.View mActivityChooserContent;
    private final android.graphics.drawable.Drawable mActivityChooserContentBackground;
    final androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter mAdapter;
    private final androidx.appcompat.widget.ActivityChooserView$Callbacks mCallbacks;
    private int mDefaultActionButtonContentDescription;
    final android.widget.FrameLayout mDefaultActivityButton;
    private final android.widget.ImageView mDefaultActivityButtonImage;
    final android.widget.FrameLayout mExpandActivityOverflowButton;
    private final android.widget.ImageView mExpandActivityOverflowButtonImage;
     int mInitialActivityCount;
    private boolean mIsAttachedToWindow;
     boolean mIsSelectingDefaultActivity;
    private final int mListPopupMaxWidth;
    private androidx.appcompat.widget.ListPopupWindow mListPopupWindow;
    final android.database.DataSetObserver mModelDataSetObserver;
     android.widget.PopupWindow$OnDismissListener mOnDismissListener;
    private final android.view.ViewTreeObserver$OnGlobalLayoutListener mOnGlobalLayoutListener;
     androidx.core.view.ActionProvider mProvider;

    static {
        v0 = "ActivityChooserView";
        androidx.appcompat.widget.ActivityChooserView.LOG_TAG = v0; // static java.lang.String
        return;
    }

    public void ActivityChooserView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ActivityChooserView(v2, v0); */ androidx.appcompat.widget.ActivityChooserView.<init>(v1, v2, v0);
        return;
    }

    public void ActivityChooserView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ActivityChooserView(v2, v3, v0); */ androidx.appcompat.widget.ActivityChooserView.<init>(v1, v2, v3, v0);
        return;
    }

    public void ActivityChooserView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v7 = /* new android.view.ViewGroup(v8, v9, v10); */ android.view.ViewGroup.<init>(v7, v8, v9, v10);
        v0 = new androidx.appcompat.widget.ActivityChooserView$1();
        v0 = /* new androidx.appcompat.widget.ActivityChooserView$1(v7); */ androidx.appcompat.widget.ActivityChooserView$1.<init>(v0, v7);
        v7.mModelDataSetObserver = v0; // android.database.DataSetObserver
        v0 = new androidx.appcompat.widget.ActivityChooserView$2();
        v0 = /* new androidx.appcompat.widget.ActivityChooserView$2(v7); */ androidx.appcompat.widget.ActivityChooserView$2.<init>(v0, v7);
        v7.mOnGlobalLayoutListener = v0; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        v0 = 4;
        v7.mInitialActivityCount = v0; // int
        v1 = androidx.appcompat.R$styleable.ActivityChooserView; // static int[]
        v2 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v8, v9, v1, v10, v2);
        v1 = result;
        v2 = androidx.appcompat.R$styleable.ActivityChooserView_initialActivityCount; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v2, v0);
        v0 = result;
        v7.mInitialActivityCount = v0; // int
        v0 = androidx.appcompat.R$styleable.ActivityChooserView_expandActivityOverflowButtonDrawable; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v0);
        v0 = result;
        android.content.res.TypedArray.recycle(v1);
        // virtual: androidx.appcompat.widget.ActivityChooserView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActivityChooserView.getContext(v7);
        v2 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v2);
        v2 = result;
        v3 = androidx.appcompat.R$layout.abc_activity_chooser_view; // static int
        v4 = 1;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v2, v3, v7, v4);
        v3 = new androidx.appcompat.widget.ActivityChooserView$Callbacks();
        v3 = /* new androidx.appcompat.widget.ActivityChooserView$Callbacks(v7); */ androidx.appcompat.widget.ActivityChooserView$Callbacks.<init>(v3, v7);
        v7.mCallbacks = v3; // androidx.appcompat.widget.ActivityChooserView$Callbacks
        v4 = androidx.appcompat.R$id.activity_chooser_view_content; // static int
        // virtual: androidx.appcompat.widget.ActivityChooserView.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActivityChooserView.findViewById(v7, v4);
        v4 = result;
        v7.mActivityChooserContent = v4; // android.view.View
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v4);
        v4 = result;
        v7.mActivityChooserContentBackground = v4; // android.graphics.drawable.Drawable
        v4 = androidx.appcompat.R$id.default_activity_button; // static int
        // virtual: androidx.appcompat.widget.ActivityChooserView.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActivityChooserView.findViewById(v7, v4);
        v4 = result;
        v4 = (android.widget.FrameLayout) v0;
        v7.mDefaultActivityButton = v4; // android.widget.FrameLayout
        android.widget.FrameLayout.setOnClickListener(v4, v3);
        android.widget.FrameLayout.setOnLongClickListener(v4, v3);
        v5 = androidx.appcompat.R$id.image; // static int
        // virtual: android.widget.FrameLayout.findViewById -> android.view.View
        result = android.widget.FrameLayout.findViewById(v4, v5);
        v4 = result;
        v4 = (android.widget.ImageView) v0;
        v7.mDefaultActivityButtonImage = v4; // android.widget.ImageView
        v4 = androidx.appcompat.R$id.expand_activities_button; // static int
        // virtual: androidx.appcompat.widget.ActivityChooserView.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActivityChooserView.findViewById(v7, v4);
        v4 = result;
        v4 = (android.widget.FrameLayout) v0;
        android.widget.FrameLayout.setOnClickListener(v4, v3);
        v3 = new androidx.appcompat.widget.ActivityChooserView$3();
        v3 = /* new androidx.appcompat.widget.ActivityChooserView$3(v7); */ androidx.appcompat.widget.ActivityChooserView$3.<init>(v3, v7);
        android.widget.FrameLayout.setAccessibilityDelegate(v4, v3);
        v3 = new androidx.appcompat.widget.ActivityChooserView$4();
        v3 = /* new androidx.appcompat.widget.ActivityChooserView$4(v7, v4); */ androidx.appcompat.widget.ActivityChooserView$4.<init>(v3, v7, v4);
        android.widget.FrameLayout.setOnTouchListener(v4, v3);
        v7.mExpandActivityOverflowButton = v4; // android.widget.FrameLayout
        v3 = androidx.appcompat.R$id.image; // static int
        // virtual: android.widget.FrameLayout.findViewById -> android.view.View
        result = android.widget.FrameLayout.findViewById(v4, v3);
        v3 = result;
        v3 = (android.widget.ImageView) v0;
        v7.mExpandActivityOverflowButtonImage = v3; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v3, v0);
        v3 = new androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter();
        v3 = /* new androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter(v7); */ androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.<init>(v3, v7);
        v7.mAdapter = v3; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        v5 = new androidx.appcompat.widget.ActivityChooserView$5();
        v5 = /* new androidx.appcompat.widget.ActivityChooserView$5(v7); */ androidx.appcompat.widget.ActivityChooserView$5.<init>(v5, v7);
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.registerDataSetObserver(v3, v5);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v3 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v3);
        v5 = result;
        v5 = v5.widthPixels; // int
        v5 = v5 / 2;
        v6 = androidx.appcompat.R$dimen.abc_config_prefDialogWidth; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v3, v6);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v6);
        v5 = result;
        v7.mListPopupMaxWidth = v5; // int
        return;
    }

    public int commit() {
        v2 = this;
        // virtual: androidx.appcompat.widget.ActivityChooserView.isShowingPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.isShowingPopup(v2);
        v0 = result;
        if (v0 == null) goto L_003c;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getListPopupWindow -> androidx.appcompat.widget.ListPopupWindow
        result = androidx.appcompat.widget.ActivityChooserView.getListPopupWindow(v2);
        v0 = result;
        androidx.appcompat.widget.ListPopupWindow.dismiss(v0);
        // virtual: androidx.appcompat.widget.ActivityChooserView.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.appcompat.widget.ActivityChooserView.getViewTreeObserver(v2);
        v0 = result;
        // virtual: android.view.ViewTreeObserver.isAlive -> boolean
        result = android.view.ViewTreeObserver.isAlive(v0);
        v1 = result;
        if (v1 == null) goto L_003c;
        v1 = v2.mOnGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.removeGlobalOnLayoutListener(v0, v1);
        v0 = 1;
        return v0;
    }

    public void commitNow() {
        v1 = this;
        v0 = v1.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel(v0);
        v0 = result;
        return v0;
    }

     void commitNowAllowingStateLoss() {
        v2 = this;
        v0 = v2.mListPopupWindow; // androidx.appcompat.widget.ListPopupWindow
        if (v0 != null) goto L_005e;
        v0 = new androidx.appcompat.widget.ListPopupWindow();
        // virtual: androidx.appcompat.widget.ActivityChooserView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActivityChooserView.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.ListPopupWindow(v1); */ androidx.appcompat.widget.ListPopupWindow.<init>(v0, v1);
        v2.mListPopupWindow = v0; // androidx.appcompat.widget.ListPopupWindow
        v1 = v2.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ListPopupWindow.setAdapter(v0, v1);
        v0 = v2.mListPopupWindow; // androidx.appcompat.widget.ListPopupWindow
        androidx.appcompat.widget.ListPopupWindow.setAnchorView(v0, v2);
        v0 = v2.mListPopupWindow; // androidx.appcompat.widget.ListPopupWindow
        v1 = 1;
        androidx.appcompat.widget.ListPopupWindow.setModal(v0, v1);
        v0 = v2.mListPopupWindow; // androidx.appcompat.widget.ListPopupWindow
        v1 = v2.mCallbacks; // androidx.appcompat.widget.ActivityChooserView$Callbacks
        androidx.appcompat.widget.ListPopupWindow.setOnItemClickListener(v0, v1);
        v0 = v2.mListPopupWindow; // androidx.appcompat.widget.ListPopupWindow
        v1 = v2.mCallbacks; // androidx.appcompat.widget.ActivityChooserView$Callbacks
        androidx.appcompat.widget.ListPopupWindow.setOnDismissListener(v0, v1);
        v0 = v2.mListPopupWindow; // androidx.appcompat.widget.ListPopupWindow
        return v0;
    }

    public void doAddOp(int p0, androidx.fragment.app.Fragment p1, java.lang.String p2, int p3) {
        v1 = this;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getListPopupWindow -> androidx.appcompat.widget.ListPopupWindow
        result = androidx.appcompat.widget.ActivityChooserView.getListPopupWindow(v1);
        v0 = result;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v0);
        v0 = result;
        return v0;
    }

    protected void executeOps() {
        v2 = this;
        android.view.ViewGroup.onAttachedToWindow(v2);
        v0 = v2.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v1 = v2.mModelDataSetObserver; // android.database.DataSetObserver
        androidx.appcompat.widget.ActivityChooserModel.registerObserver(v0, v1);
        v1 = 1;
        v2.mIsAttachedToWindow = v1; // boolean
        return;
    }

    protected void executePopOps(boolean p0) {
        v3 = this;
        android.view.ViewGroup.onDetachedFromWindow(v3);
        v0 = v3.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v1 = v3.mModelDataSetObserver; // android.database.DataSetObserver
        androidx.appcompat.widget.ActivityChooserModel.unregisterObserver(v0, v1);
        // virtual: androidx.appcompat.widget.ActivityChooserView.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.appcompat.widget.ActivityChooserView.getViewTreeObserver(v3);
        v1 = result;
        // virtual: android.view.ViewTreeObserver.isAlive -> boolean
        result = android.view.ViewTreeObserver.isAlive(v1);
        v2 = result;
        if (v2 == null) goto L_0042;
        v2 = v3.mOnGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.removeGlobalOnLayoutListener(v1, v2);
        // virtual: androidx.appcompat.widget.ActivityChooserView.isShowingPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.isShowingPopup(v3);
        v2 = result;
        if (v2 == null) goto L_0054;
        // virtual: androidx.appcompat.widget.ActivityChooserView.dismissPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.dismissPopup(v3);
        v2 = 0;
        v3.mIsAttachedToWindow = v2; // boolean
        return;
    }

    protected androidx.fragment.app.Fragment expandOps(java.util.ArrayList p0, androidx.fragment.app.Fragment p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v0 = v4.mActivityChooserContent; // android.view.View
        v1 = v8 - v6;
        v2 = v9 - v7;
        v3 = 0;
        android.view.View.layout(v0, v3, v3, v1, v2);
        // virtual: androidx.appcompat.widget.ActivityChooserView.isShowingPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.isShowingPopup(v4);
        v0 = result;
        if (v0 != null) goto L_003e;
        // virtual: androidx.appcompat.widget.ActivityChooserView.dismissPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.dismissPopup(v4);
        return;
    }

    protected boolean generateOps(java.util.ArrayList p0, java.util.ArrayList p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mActivityChooserContent; // android.view.View
        v1 = v3.mDefaultActivityButton; // android.widget.FrameLayout
        // virtual: android.widget.FrameLayout.getVisibility -> int
        result = android.widget.FrameLayout.getVisibility(v1);
        v1 = result;
        if (v1 == null) goto L_0034;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v5);
        v1 = result;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v5 = result;
        androidx.appcompat.widget.ActivityChooserView.measureChild(v3, v0, v4, v5);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v0);
        v1 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v0);
        v2 = result;
        androidx.appcompat.widget.ActivityChooserView.setMeasuredDimension(v3, v1, v2);
        return;
    }

    public java.lang.CharSequence getBreadCrumbShortTitle() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setDataModel(v0, v2);
        // virtual: androidx.appcompat.widget.ActivityChooserView.isShowingPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.isShowingPopup(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: androidx.appcompat.widget.ActivityChooserView.dismissPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.dismissPopup(v1);
        // virtual: androidx.appcompat.widget.ActivityChooserView.showPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.showPopup(v1);
        return;
    }

    public int getBreadCrumbShortTitleRes() {
        v0 = this;
        v1 = v6;
        v0.mDefaultActionButtonContentDescription = v1; // int
        return;
    }

    public java.lang.CharSequence getBreadCrumbTitle() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActivityChooserView.getContext(v2);
        v0 = result;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v3);
        v0 = result;
        v1 = v2.mExpandActivityOverflowButtonImage; // android.widget.ImageView
        android.widget.ImageView.setContentDescription(v1, v0);
        return;
    }

    public int getBreadCrumbTitleRes() {
        v1 = this;
        v2 = v7;
        v0 = v1.mExpandActivityOverflowButtonImage; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v0, v2);
        return;
    }

    public int getId() {
        v0 = this;
        v1 = v6;
        v0.mInitialActivityCount = v1; // int
        return;
    }

    public int getTransition() {
        v0 = this;
        v1 = v6;
        v0.mOnDismissListener = v1; // android.widget.PopupWindow$OnDismissListener
        return;
    }

    public int getTransitionStyle() {
        v0 = this;
        v1 = v6;
        v0.mProvider = v1; // androidx.core.view.ActionProvider
        return;
    }

    public androidx.fragment.app.FragmentTransaction hide(androidx.fragment.app.Fragment p0) {
        v2 = this;
        // virtual: androidx.appcompat.widget.ActivityChooserView.isShowingPopup -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.isShowingPopup(v2);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_002e;
        v0 = v2.mIsAttachedToWindow; // boolean
        if (v0 != null) goto L_001c;
        goto L_002e;
        v2.mIsSelectingDefaultActivity = v1; // boolean
        v0 = v2.mInitialActivityCount; // int
        androidx.appcompat.widget.ActivityChooserView.showPopupUnchecked(v2, v0);
        v0 = 1;
        return v0;
        return v1;
    }

     boolean interactsWith(int p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDataModel(v0);
        v0 = result;
        if (v0 == null) goto L_0140;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.appcompat.widget.ActivityChooserView.getViewTreeObserver(v9);
        v0 = result;
        v1 = v9.mOnGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.addOnGlobalLayoutListener(v0, v1);
        v0 = v9.mDefaultActivityButton; // android.widget.FrameLayout
        // virtual: android.widget.FrameLayout.getVisibility -> int
        result = android.widget.FrameLayout.getVisibility(v0);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 != null) goto L_0042;
        v0 = 1;
        goto L_0044;
        v0 = 0;
        v3 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getActivityCount -> int
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getActivityCount(v3);
        v3 = result;
        if (v0 == null) goto L_0058;
        v4 = 1;
        goto L_005a;
        v4 = 0;
        v5 = 2147483647;
        if (v10 == v5) goto L_0086;
        v5 = v10 + v4;
        if (v3 <= v5) goto L_0086;
        v5 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setShowFooterView(v5, v1);
        v5 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        v6 = v10 + -1;
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setMaxActivityCount(v5, v6);
        goto L_009a;
        v5 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setShowFooterView(v5, v2);
        v5 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setMaxActivityCount(v5, v10);
        // virtual: androidx.appcompat.widget.ActivityChooserView.getListPopupWindow -> androidx.appcompat.widget.ListPopupWindow
        result = androidx.appcompat.widget.ActivityChooserView.getListPopupWindow(v9);
        v5 = result;
        // virtual: androidx.appcompat.widget.ListPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.ListPopupWindow.isShowing(v5);
        v6 = result;
        if (v6 != null) goto L_013e;
        v6 = v9.mIsSelectingDefaultActivity; // boolean
        if (v6 != null) goto L_00c8;
        if (v0 != null) goto L_00bc;
        goto L_00c8;
        v6 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setShowDefaultActivity(v6, v2, v2);
        goto L_00d2;
        v6 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.setShowDefaultActivity(v6, v1, v0);
        v6 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.measureContentWidth -> int
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.measureContentWidth(v6);
        v6 = result;
        v7 = v9.mListPopupMaxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v6, v7);
        v6 = result;
        androidx.appcompat.widget.ListPopupWindow.setContentWidth(v5, v6);
        androidx.appcompat.widget.ListPopupWindow.show(v5);
        v7 = v9.mProvider; // androidx.core.view.ActionProvider
        if (v7 == null) goto L_0104;
        androidx.core.view.ActionProvider.subUiVisibilityChanged(v7, v1);
        // virtual: androidx.appcompat.widget.ListPopupWindow.getListView -> android.widget.ListView
        result = androidx.appcompat.widget.ListPopupWindow.getListView(v5);
        v1 = result;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActivityChooserView.getContext(v9);
        v7 = result;
        v8 = androidx.appcompat.R$string.abc_activitychooserview_choose_application; // static int
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v7, v8);
        v7 = result;
        android.widget.ListView.setContentDescription(v1, v7);
        // virtual: androidx.appcompat.widget.ListPopupWindow.getListView -> android.widget.ListView
        result = androidx.appcompat.widget.ListPopupWindow.getListView(v5);
        v1 = result;
        v7 = new android.graphics.drawable.ColorDrawable();
        v7 = /* new android.graphics.drawable.ColorDrawable(v2); */ android.graphics.drawable.ColorDrawable.<init>(v7, v2);
        android.widget.ListView.setSelector(v1, v7);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "No data model. Did you call #setDataModel?";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

     boolean interactsWith(java.util.ArrayList p0, int p1, int p2) {
        v9 = this;
        v0 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getCount -> int
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getCount(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 <= 0) goto L_0024;
        v0 = v9.mExpandActivityOverflowButton; // android.widget.FrameLayout
        android.widget.FrameLayout.setEnabled(v0, v2);
        goto L_002e;
        v0 = v9.mExpandActivityOverflowButton; // android.widget.FrameLayout
        android.widget.FrameLayout.setEnabled(v0, v1);
        v0 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getActivityCount -> int
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getActivityCount(v0);
        v0 = result;
        v3 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getHistorySize -> int
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getHistorySize(v3);
        v3 = result;
        if (v0 == v2) goto L_0064;
        if (v0 <= v2) goto L_0054;
        if (v3 <= 0) goto L_0054;
        goto L_0064;
        v1 = v9.mDefaultActivityButton; // android.widget.FrameLayout
        v2 = 8;
        android.widget.FrameLayout.setVisibility(v1, v2);
        goto L_00d4;
        v4 = v9.mDefaultActivityButton; // android.widget.FrameLayout
        android.widget.FrameLayout.setVisibility(v4, v1);
        v4 = v9.mAdapter; // androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter
        // virtual: androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDefaultActivity -> android.content.pm.ResolveInfo
        result = androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.getDefaultActivity(v4);
        v4 = result;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActivityChooserView.getContext(v9);
        v5 = result;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v5);
        v5 = result;
        v6 = v9.mDefaultActivityButtonImage; // android.widget.ImageView
        // virtual: android.content.pm.ResolveInfo.loadIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.ResolveInfo.loadIcon(v4, v5);
        v7 = result;
        android.widget.ImageView.setImageDrawable(v6, v7);
        v6 = v9.mDefaultActionButtonContentDescription; // int
        if (v6 == null) goto L_00d2;
        // virtual: android.content.pm.ResolveInfo.loadLabel -> java.lang.CharSequence
        result = android.content.pm.ResolveInfo.loadLabel(v4, v5);
        v6 = result;
        // virtual: androidx.appcompat.widget.ActivityChooserView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActivityChooserView.getContext(v9);
        v7 = result;
        v8 = v9.mDefaultActionButtonContentDescription; // int
        v2 = new java.lang.Object[v2];
        v0[v2] = v6;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v7, v8, v2);
        v1 = result;
        v2 = v9.mDefaultActivityButton; // android.widget.FrameLayout
        android.widget.FrameLayout.setContentDescription(v2, v1);
        v1 = v9.mDefaultActivityButton; // android.widget.FrameLayout
        // virtual: android.widget.FrameLayout.getVisibility -> int
        result = android.widget.FrameLayout.getVisibility(v1);
        v1 = result;
        if (v1 != null) goto L_00f4;
        v1 = v9.mActivityChooserContent; // android.view.View
        v2 = v9.mActivityChooserContentBackground; // android.graphics.drawable.Drawable
        android.view.View.setBackgroundDrawable(v1, v2);
        goto L_0100;
        v1 = v9.mActivityChooserContent; // android.view.View
        v2 = 0;
        android.view.View.setBackgroundDrawable(v1, v2);
        return;
    }

}
