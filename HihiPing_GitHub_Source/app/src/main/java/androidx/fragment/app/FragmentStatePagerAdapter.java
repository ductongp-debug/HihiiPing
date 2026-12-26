package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentStatePagerAdapter;
public abstract class FragmentStatePagerAdapter extends androidx.viewpager.widget.PagerAdapter {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private androidx.fragment.app.FragmentTransaction mCurTransaction;
    private androidx.fragment.app.Fragment mCurrentPrimaryItem;
    private final androidx.fragment.app.FragmentManager mFragmentManager;
    private java.util.ArrayList mFragments;
    private java.util.ArrayList mSavedState;

    static {
        v0 = "FragmentStatePagerAdapt";
        androidx.fragment.app.FragmentStatePagerAdapter.TAG = v0; // static java.lang.String
        return;
    }

    public void FragmentStatePagerAdapter(androidx.fragment.app.FragmentManager p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new androidx.viewpager.widget.PagerAdapter(); */ androidx.viewpager.widget.PagerAdapter.<init>(v2);
        v0 = 0;
        v2.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mSavedState = v1; // java.util.ArrayList
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mFragments = v1; // java.util.ArrayList
        v2.mCurrentPrimaryItem = v0; // androidx.fragment.app.Fragment
        v2.mFragmentManager = v3; // androidx.fragment.app.FragmentManager
        return;
    }

    public void method_26925() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v7;
        v0 = (androidx.fragment.app.Fragment) v0;
        v1 = v4.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        if (v1 != null) goto L_002e;
        v1 = v4.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v1);
        v1 = result;
        v4.mCurTransaction = v1; // androidx.fragment.app.FragmentTransaction
        v1 = v4.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v1 > v6) goto L_004c;
        v1 = v4.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        goto L_002e;
        v1 = v4.mSavedState; // java.util.ArrayList
        // virtual: androidx.fragment.app.Fragment.isAdded -> boolean
        result = androidx.fragment.app.Fragment.isAdded(v0);
        v3 = result;
        if (v3 == null) goto L_006a;
        v3 = v4.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.saveFragmentInstanceState -> androidx.fragment.app.Fragment$SavedState
        result = androidx.fragment.app.FragmentManager.saveFragmentInstanceState(v3, v0);
        v3 = result;
        goto L_006c;
        v3 = v2;
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v1, v6, v3);
        v1 = v4.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v1, v6, v2);
        v1 = v4.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        // virtual: androidx.fragment.app.FragmentTransaction.remove -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.remove(v1, v0);
        return;
    }

    public void method_26926() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentTransaction.commitNowAllowingStateLoss(v0);
        v0 = 0;
        v1.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        return;
    }

    public abstract void method_26927();

    public void method_26928() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 <= v5) goto L_0032;
        v0 = v3.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v5);
        v0 = result;
        v0 = (androidx.fragment.app.Fragment) v0;
        if (v0 == null) goto L_0032;
        return v0;
        v0 = v3.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        if (v0 != null) goto L_004a;
        v0 = v3.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v0);
        v0 = result;
        v3.mCurTransaction = v0; // androidx.fragment.app.FragmentTransaction
        // virtual: androidx.fragment.app.FragmentStatePagerAdapter.getItem -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentStatePagerAdapter.getItem(v3, v5);
        v0 = result;
        v1 = v3.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= v5) goto L_007c;
        v1 = v3.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v5);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment$SavedState) v0;
        if (v1 == null) goto L_007c;
        androidx.fragment.app.Fragment.setInitialSavedState(v0, v1);
        v1 = v3.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 > v5) goto L_009a;
        v1 = v3.mFragments; // java.util.ArrayList
        v2 = 0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        goto L_007c;
        v1 = 0;
        androidx.fragment.app.Fragment.setMenuVisibility(v0, v1);
        androidx.fragment.app.Fragment.setUserVisibleHint(v0, v1);
        v1 = v3.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v1, v5, v0);
        v1 = v3.mCurTransaction; // androidx.fragment.app.FragmentTransaction
        // virtual: android.view.ViewGroup.getId -> int
        result = android.view.ViewGroup.getId(v4);
        v2 = result;
        // virtual: androidx.fragment.app.FragmentTransaction.add -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.add(v1, v2, v0);
        return v0;
    }

    public void method_26929() {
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

    public void method_26930() {
        v9 = this;
        v10 = v16;
        v11 = v17;
        if (v10 == null) goto L_0122;
        v0 = v10;
        v0 = (android.os.Bundle) v0;
        android.os.Bundle.setClassLoader(v0, v11);
        v1 = "states";
        // virtual: android.os.Bundle.getParcelableArray -> android.os.Parcelable[]
        result = android.os.Bundle.getParcelableArray(v0, v1);
        v1 = result;
        v2 = v9.mSavedState; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        v2 = v9.mFragments; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        if (v1 == null) goto L_0062;
        v2 = 0;
        v3 = v1.length;
        if (v2 >= v3) goto L_0062;
        v3 = v9.mSavedState; // java.util.ArrayList
        v4 = v0[v1];
        v4 = (androidx.fragment.app.Fragment$SavedState) v0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v4);
        v2 = v2 + 1;
        goto L_0044;
        // virtual: android.os.Bundle.keySet -> java.util.Set
        result = android.os.Bundle.keySet(v0);
        v2 = result;
        // interface: java.lang.Iterable.iterator -> java.util.Iterator
        result = java.lang.Iterable.iterator(v2);
        v3 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v4 = result;
        if (v4 == null) goto L_0122;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v4 = result;
        v4 = (java.lang.String) v0;
        v5 = "f";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v4, v5);
        v5 = result;
        if (v5 == null) goto L_0120;
        v5 = 1;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v4, v5);
        v5 = result;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v5);
        v5 = result;
        v6 = v9.mFragmentManager; // androidx.fragment.app.FragmentManager
        // virtual: androidx.fragment.app.FragmentManager.getFragment -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManager.getFragment(v6, v0, v4);
        v6 = result;
        if (v6 == null) goto L_00f0;
        v7 = v9.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v7 = result;
        if (v7 > v5) goto L_00dc;
        v7 = v9.mFragments; // java.util.ArrayList
        v8 = 0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v8);
        goto L_00be;
        v7 = 0;
        androidx.fragment.app.Fragment.setMenuVisibility(v6, v7);
        v7 = v9.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v7, v5, v6);
        goto L_0120;
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        v8 = "Bad fragment at key ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        v8 = "FragmentStatePagerAdapt";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v8, v7);
        goto L_0072;
        return;
    }

    public void method_26931() {
        v5 = this;
        v0 = 0;
        v1 = v5.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_0048;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        v0 = v1;
        v1 = v5.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = new androidx.fragment.app.Fragment$SavedState[v1];
        v2 = v5.mSavedState; // java.util.ArrayList
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v2, v1);
        v2 = "states";
        android.os.Bundle.putParcelableArray(v0, v2, v1);
        v1 = 0;
        v2 = v5.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_00be;
        v2 = v5.mFragments; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        if (v2 == null) goto L_00b8;
        // virtual: androidx.fragment.app.Fragment.isAdded -> boolean
        result = androidx.fragment.app.Fragment.isAdded(v2);
        v3 = result;
        if (v3 == null) goto L_00b8;
        if (v0 != null) goto L_008a;
        v3 = new android.os.Bundle();
        v3 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v3);
        v0 = v3;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "f";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = v5.mFragmentManager; // androidx.fragment.app.FragmentManager
        androidx.fragment.app.FragmentManager.putFragment(v4, v0, v3, v2);
        v1 = v1 + 1;
        goto L_004a;
        return v0;
    }

    public void method_26932() {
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

    public void method_26933() {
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
