package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentTabHost;
public class FragmentTabHost extends android.widget.TabHost implements android.widget.TabHost$OnTabChangeListener {


    // --- Instance Fields ---
    private boolean mAttached;
    private int mContainerId;
    private android.content.Context mContext;
    private androidx.fragment.app.FragmentManager mFragmentManager;
    private androidx.fragment.app.FragmentTabHost$TabInfo mLastTab;
    private android.widget.TabHost$OnTabChangeListener mOnTabChangeListener;
    private android.widget.FrameLayout mRealTabContent;
    private final java.util.ArrayList mTabs;

    public void FragmentTabHost(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        v2 = /* new android.widget.TabHost(v3, v0); */ android.widget.TabHost.<init>(v2, v3, v0);
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mTabs = v1; // java.util.ArrayList
        androidx.fragment.app.FragmentTabHost.initFragmentTabHost(v2, v3, v0);
        return;
    }

    public void FragmentTabHost(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new android.widget.TabHost(v2, v3); */ android.widget.TabHost.<init>(v1, v2, v3);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTabs = v0; // java.util.ArrayList
        androidx.fragment.app.FragmentTabHost.initFragmentTabHost(v1, v2, v3);
        return;
    }

    private androidx.fragment.app.FragmentTransaction doTabChanged(java.lang.String p0, androidx.fragment.app.FragmentTransaction p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // direct: androidx.fragment.app.FragmentTabHost.getTabInfoForTag -> androidx.fragment.app.FragmentTabHost$TabInfo
        result = androidx.fragment.app.FragmentTabHost.getTabInfoForTag(v4, v5);
        v0 = result;
        v1 = v4.mLastTab; // androidx.fragment.app.FragmentTabHost$TabInfo
        if (v1 == v0) goto L_0098;
        if (v6 != null) goto L_002c;
        v1 = v4.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v1);
        v6 = result;
        v1 = v4.mLastTab; // androidx.fragment.app.FragmentTabHost$TabInfo
        if (v1 == null) goto L_004a;
        v1 = v1.fragment; // androidx.fragment.app.Fragment
        if (v1 == null) goto L_004a;
        v1 = v4.mLastTab; // androidx.fragment.app.FragmentTabHost$TabInfo
        v1 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.FragmentTransaction.detach -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.detach(v6, v1);
        if (v0 == null) goto L_0094;
        v1 = v0.fragment; // androidx.fragment.app.Fragment
        if (v1 != null) goto L_008a;
        v1 = v4.mContext; // android.content.Context
        v2 = v0.clss; // java.lang.Class
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v2);
        v2 = result;
        v3 = v0.args; // android.os.Bundle
        // static: androidx.fragment.app.Fragment.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.Fragment.instantiate(v1, v2, v3);
        v1 = result;
        v0.fragment = v1; // androidx.fragment.app.Fragment
        v1 = v4.mContainerId; // int
        v2 = v0.fragment; // androidx.fragment.app.Fragment
        v3 = v0.tag; // java.lang.String
        // virtual: androidx.fragment.app.FragmentTransaction.add -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.add(v6, v1, v2, v3);
        goto L_0094;
        v1 = v0.fragment; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.FragmentTransaction.attach -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.attach(v6, v1);
        v4.mLastTab = v0; // androidx.fragment.app.FragmentTabHost$TabInfo
        return v6;
    }

    private void ensureContent() {
        v3 = this;
        v0 = v3.mRealTabContent; // android.widget.FrameLayout
        if (v0 != null) goto L_005a;
        v0 = v3.mContainerId; // int
        // virtual: androidx.fragment.app.FragmentTabHost.findViewById -> android.view.View
        result = androidx.fragment.app.FragmentTabHost.findViewById(v3, v0);
        v0 = result;
        v0 = (android.widget.FrameLayout) v0;
        v3.mRealTabContent = v0; // android.widget.FrameLayout
        if (v0 == null) goto L_0026;
        goto L_005a;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "No tab content FrameLayout found for id ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mContainerId; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        return;
    }

    private void ensureHierarchy(android.content.Context p0) {
        v7 = this;
        v8 = p0;
        v0 = 16908307;
        // virtual: androidx.fragment.app.FragmentTabHost.findViewById -> android.view.View
        result = androidx.fragment.app.FragmentTabHost.findViewById(v7, v0);
        v1 = result;
        if (v1 != null) goto L_00be;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v8); */ android.widget.LinearLayout.<init>(v1, v8);
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = -1;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v3, v3);
        androidx.fragment.app.FragmentTabHost.addView(v7, v1, v2);
        v2 = new android.widget.TabWidget();
        v2 = /* new android.widget.TabWidget(v8); */ android.widget.TabWidget.<init>(v2, v8);
        android.widget.TabWidget.setId(v2, v0);
        v0 = 0;
        android.widget.TabWidget.setOrientation(v2, v0);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = -2;
        v6 = 0;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v3, v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v3, v5, v6);
        android.widget.LinearLayout.addView(v1, v2, v4);
        v4 = new android.widget.FrameLayout();
        v4 = /* new android.widget.FrameLayout(v8); */ android.widget.FrameLayout.<init>(v4, v8);
        v5 = 16908305;
        android.widget.FrameLayout.setId(v4, v5);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v5 = /* new android.widget.LinearLayout$LayoutParams(v0, v0, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v0, v0, v6);
        android.widget.LinearLayout.addView(v1, v4, v5);
        v5 = new android.widget.FrameLayout();
        v5 = /* new android.widget.FrameLayout(v8); */ android.widget.FrameLayout.<init>(v5, v8);
        v4 = v5;
        v7.mRealTabContent = v5; // android.widget.FrameLayout
        v6 = v7.mContainerId; // int
        android.widget.FrameLayout.setId(v5, v6);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v6 = 1.0f; // 0x3f800000
        v5 = /* new android.widget.LinearLayout$LayoutParams(v3, v0, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v3, v0, v6);
        android.widget.LinearLayout.addView(v1, v4, v5);
        return;
    }

    private androidx.fragment.app.FragmentTabHost$TabInfo getTabInfoForTag(java.lang.String p0) {
        v4 = this;
        v5 = p0;
        v0 = 0;
        v1 = v4.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0042;
        v2 = v4.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (androidx.fragment.app.FragmentTabHost$TabInfo) v0;
        v3 = v2.tag; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v5);
        v3 = result;
        if (v3 == null) goto L_003c;
        return v2;
        v0 = v0 + 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    private void initFragmentTabHost(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 1;
        v0 = new int[v0];
        v1 = 16842995;
        v2 = 0;
        v0[v0] = v1;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v5, v0, v2, v2);
        v0 = result;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v2, v2);
        v1 = result;
        v3.mContainerId = v1; // int
        android.content.res.TypedArray.recycle(v0);
        android.widget.TabHost.setOnTabChangedListener(v3, v3);
        return;
    }

    public void method_26987() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = new androidx.fragment.app.FragmentTabHost$DummyTabFactory();
        v1 = v4.mContext; // android.content.Context
        v0 = /* new androidx.fragment.app.FragmentTabHost$DummyTabFactory(v1); */ androidx.fragment.app.FragmentTabHost$DummyTabFactory.<init>(v0, v1);
        // virtual: android.widget.TabHost$TabSpec.setContent -> android.widget.TabHost$TabSpec
        result = android.widget.TabHost$TabSpec.setContent(v5, v0);
        // virtual: android.widget.TabHost$TabSpec.getTag -> java.lang.String
        result = android.widget.TabHost$TabSpec.getTag(v5);
        v0 = result;
        v1 = new androidx.fragment.app.FragmentTabHost$TabInfo();
        v1 = /* new androidx.fragment.app.FragmentTabHost$TabInfo(v0, v6, v7); */ androidx.fragment.app.FragmentTabHost$TabInfo.<init>(v1, v0, v6, v7);
        v2 = v4.mAttached; // boolean
        if (v2 == null) goto L_0082;
        v2 = v4.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.findFragmentByTag -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManager.findFragmentByTag(v2, v0);
        v2 = result;
        v1.fragment = v2; // androidx.fragment.app.Fragment
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        if (v2 == null) goto L_0082;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.Fragment.isDetached -> boolean
        result = androidx.fragment.app.Fragment.isDetached(v2);
        v2 = result;
        if (v2 != null) goto L_0082;
        v2 = v4.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v2);
        v2 = result;
        v3 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.FragmentTransaction.detach -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.detach(v2, v3);
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v2);
        v2 = v4.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        androidx.fragment.app.FragmentTabHost.addTab(v4, v5);
        return;
    }

    protected void method_26997() {
        v7 = this;
        android.widget.TabHost.onAttachedToWindow(v7);
        // virtual: androidx.fragment.app.FragmentTabHost.getCurrentTabTag -> java.lang.String
        result = androidx.fragment.app.FragmentTabHost.getCurrentTabTag(v7);
        v0 = result;
        v1 = 0;
        v2 = 0;
        v3 = v7.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v2 >= v3) goto L_0098;
        v4 = v7.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v2);
        v4 = result;
        v4 = (androidx.fragment.app.FragmentTabHost$TabInfo) v0;
        v5 = v7.mFragmentManager; // androidx.fragment.app.FragmentManager
        v6 = v4.tag; // java.lang.String
        // virtual: androidx.fragment.app.FragmentManager.findFragmentByTag -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManager.findFragmentByTag(v5, v6);
        v5 = result;
        v4.fragment = v5; // androidx.fragment.app.Fragment
        v5 = v4.fragment; // androidx.fragment.app.Fragment
        if (v5 == null) goto L_0092;
        v5 = v4.fragment; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.Fragment.isDetached -> boolean
        result = androidx.fragment.app.Fragment.isDetached(v5);
        v5 = result;
        if (v5 != null) goto L_0092;
        v5 = v4.tag; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v0);
        v5 = result;
        if (v5 == null) goto L_0078;
        v7.mLastTab = v4; // androidx.fragment.app.FragmentTabHost$TabInfo
        goto L_0092;
        if (v1 != null) goto L_0088;
        v5 = v7.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v5);
        v1 = result;
        v5 = v4.fragment; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.FragmentTransaction.detach -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.detach(v1, v5);
        v2 = v2 + 1;
        goto L_0022;
        v2 = 1;
        v7.mAttached = v2; // boolean
        // direct: androidx.fragment.app.FragmentTabHost.doTabChanged -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTabHost.doTabChanged(v7, v0, v1);
        v1 = result;
        if (v1 == null) goto L_00ba;
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v1);
        v2 = v7.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.executePendingTransactions -> boolean
        result = androidx.fragment.app.FragmentManager.executePendingTransactions(v2);
        return;
    }

    protected void method_26998() {
        v1 = this;
        android.widget.TabHost.onDetachedFromWindow(v1);
        v0 = 0;
        v1.mAttached = v0; // boolean
        return;
    }

    protected void method_26999() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.fragment.app.FragmentTabHost$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.widget.TabHost.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (androidx.fragment.app.FragmentTabHost$SavedState) v0;
        // virtual: androidx.fragment.app.FragmentTabHost$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.fragment.app.FragmentTabHost$SavedState.getSuperState(v0);
        v1 = result;
        android.widget.TabHost.onRestoreInstanceState(v2, v1);
        v1 = v0.curTab; // java.lang.String
        androidx.fragment.app.FragmentTabHost.setCurrentTabByTag(v2, v1);
        return;
    }

    protected void method_27000() {
        v3 = this;
        // super: android.widget.TabHost.onSaveInstanceState -> android.os.Parcelable
        result = android.widget.TabHost.onSaveInstanceState(v3);
        v0 = result;
        v1 = new androidx.fragment.app.FragmentTabHost$SavedState();
        v1 = /* new androidx.fragment.app.FragmentTabHost$SavedState(v0); */ androidx.fragment.app.FragmentTabHost$SavedState.<init>(v1, v0);
        // virtual: androidx.fragment.app.FragmentTabHost.getCurrentTabTag -> java.lang.String
        result = androidx.fragment.app.FragmentTabHost.getCurrentTabTag(v3);
        v2 = result;
        v1.curTab = v2; // java.lang.String
        return v1;
    }

    public void method_27001() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAttached; // boolean
        if (v0 == null) goto L_0024;
        v0 = 0;
        // direct: androidx.fragment.app.FragmentTabHost.doTabChanged -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTabHost.doTabChanged(v1, v2, v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v0);
        v0 = v1.mOnTabChangeListener; // android.widget.TabHost$OnTabChangeListener
        if (v0 == null) goto L_0032;
        android.widget.TabHost$OnTabChangeListener.onTabChanged(v0, v2);
        return;
    }

    public void method_27004() {
        v0 = this;
        v1 = v6;
        v0.mOnTabChangeListener = v1; // android.widget.TabHost$OnTabChangeListener
        return;
    }

    public void method_27005() {
        v2 = this;
        v0 = new java.lang.IllegalStateException();
        v1 = "Must call setup() that takes a Context and FragmentManager";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_27006() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.fragment.app.FragmentTabHost.ensureHierarchy(v0, v1);
        android.widget.TabHost.setup(v0);
        v0.mContext = v1; // android.content.Context
        v0.mFragmentManager = v2; // androidx.fragment.app.FragmentManager
        androidx.fragment.app.FragmentTabHost.ensureContent(v0);
        return;
    }

    public void method_27007() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.fragment.app.FragmentTabHost.ensureHierarchy(v2, v3);
        android.widget.TabHost.setup(v2);
        v2.mContext = v3; // android.content.Context
        v2.mFragmentManager = v4; // androidx.fragment.app.FragmentManager
        v2.mContainerId = v5; // int
        androidx.fragment.app.FragmentTabHost.ensureContent(v2);
        v0 = v2.mRealTabContent; // android.widget.FrameLayout
        android.widget.FrameLayout.setId(v0, v5);
        // virtual: androidx.fragment.app.FragmentTabHost.getId -> int
        result = androidx.fragment.app.FragmentTabHost.getId(v2);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_0052;
        v0 = 16908306;
        androidx.fragment.app.FragmentTabHost.setId(v2, v0);
        return;
    }

}
