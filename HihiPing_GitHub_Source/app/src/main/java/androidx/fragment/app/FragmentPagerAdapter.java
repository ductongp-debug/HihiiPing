package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentPagerAdapter;
public abstract class FragmentPagerAdapter extends androidx.viewpager.widget.PagerAdapter {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private androidx.fragment.app.FragmentTransaction mCurTransaction;
    private androidx.fragment.app.Fragment mCurrentPrimaryItem;
    private final androidx.fragment.app.FragmentManager mFragmentManager;

    static {
        v0 = "FragmentPagerAdapter";
        androidx.fragment.app.FragmentPagerAdapter.TAG = v0; // static java.lang.String
        return;
    }

    public void FragmentPagerAdapter(androidx.fragment.app.FragmentManager p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.viewpager.widget.PagerAdapter(); */ androidx.viewpager.widget.PagerAdapter.<init>(v1);
        v0 = 0;
        v1.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        v1.mCurrentPrimaryItem = v0; // androidx.fragment.app.Fragment
        v1.mFragmentManager = v2; // androidx.fragment.app.FragmentManager
        return;
    }

    private static java.lang.String makeFragmentName(int p0, long p1) {
        v2 = p0;
        v3 = v0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "android:switcher:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v1 = ":";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    public void method_26884() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        if (v0 != null) goto L_0028;
        v0 = v2.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v0);
        v0 = result;
        v2.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        v0 = v2.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        v1 = v5;
        v1 = (androidx.fragment.app.Fragment) v0;
        // virtual: androidx.fragment.app.FragmentTransaction.detach -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.detach(v0, v1);
        return;
    }

    public void method_26885() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentTransaction.commitNowAllowingStateLoss(v0);
        v0 = 0;
        v1.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        return;
    }

    public abstract void method_26886();

    public void method_26887() {
        v2 = this;
        v3 = v8;
        v0 = (long) v3;
        return v0;
    }

    public void method_26888() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        v0 = v7.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        if (v0 != null) goto L_0024;
        v0 = v7.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v0);
        v0 = result;
        v7.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        // virtual: androidx.fragment.app.FragmentPagerAdapter.getItemId -> long
        result = androidx.fragment.app.FragmentPagerAdapter.getItemId(v7, v9);
        v0 = result;
        // virtual: android.view.ViewGroup.getId -> int
        result = android.view.ViewGroup.getId(v8);
        v2 = result;
        // static: androidx.fragment.app.FragmentPagerAdapter.makeFragmentName -> java.lang.String
        result = androidx.fragment.app.FragmentPagerAdapter.makeFragmentName(v2, v0, v1);
        v2 = result;
        v3 = v7.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.findFragmentByTag -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManager.findFragmentByTag(v3, v2);
        v3 = result;
        if (v3 == null) goto L_0058;
        v4 = v7.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        // virtual: androidx.fragment.app.FragmentTransaction.attach -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.attach(v4, v3);
        goto L_0082;
        // virtual: androidx.fragment.app.FragmentPagerAdapter.getItem -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentPagerAdapter.getItem(v7, v9);
        v3 = result;
        v4 = v7.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        // virtual: android.view.ViewGroup.getId -> int
        result = android.view.ViewGroup.getId(v8);
        v5 = result;
        // virtual: android.view.ViewGroup.getId -> int
        result = android.view.ViewGroup.getId(v8);
        v6 = result;
        // static: androidx.fragment.app.FragmentPagerAdapter.makeFragmentName -> java.lang.String
        result = androidx.fragment.app.FragmentPagerAdapter.makeFragmentName(v6, v0, v1);
        v6 = result;
        // virtual: androidx.fragment.app.FragmentTransaction.add -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.add(v4, v5, v3, v6);
        v4 = v7.mCurrentPrimaryItem; // androidx.fragment.app.Fragment
        if (v3 == v4) goto L_0098;
        v4 = 0;
        androidx.fragment.app.Fragment.setMenuVisibility(v3, v4);
        androidx.fragment.app.Fragment.setUserVisibleHint(v3, v4);
        return v3;
    }

    public void method_26889() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v3;
        v0 = (androidx.fragment.app.Fragment) v0;
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v0);
        v0 = result;
        if (v0 != v2) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    public void method_26891() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_26892() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_26893() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v6;
        v0 = (androidx.fragment.app.Fragment) v0;
        v1 = v3.mCurrentPrimaryItem; // androidx.fragment.app.Fragment
        if (v0 == v1) goto L_0046;
        if (v1 == null) goto L_0034;
        v2 = 0;
        androidx.fragment.app.Fragment.setMenuVisibility(v1, v2);
        v1 = v3.mCurrentPrimaryItem; // androidx.fragment.app.Fragment
        androidx.fragment.app.Fragment.setUserVisibleHint(v1, v2);
        v1 = 1;
        androidx.fragment.app.Fragment.setMenuVisibility(v0, v1);
        androidx.fragment.app.Fragment.setUserVisibleHint(v0, v1);
        v3.mCurrentPrimaryItem = v0; // androidx.fragment.app.Fragment
        return;
    }

    public void method_26894() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.ViewGroup.getId -> int
        result = android.view.ViewGroup.getId(v4);
        v0 = result;
        v1 = -1;
        if (v0 == v1) goto L_0018;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewPager with adapter ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " requires a view id";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

}
