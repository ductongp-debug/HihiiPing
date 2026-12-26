package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentTransition;
 class FragmentTransition {

    // --- Static Fields ---
    private static final int[] INVERSE_OPS;
    private static final androidx.fragment.app.FragmentTransitionImpl PLATFORM_IMPL;
    private static final androidx.fragment.app.FragmentTransitionImpl SUPPORT_IMPL;

    static {
        v0 = 10;
        v0 = new int[v0];
        // fill-array-data v0
        androidx.fragment.app.FragmentTransition.INVERSE_OPS = v0; // static int[]
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002a;
        v0 = new androidx.fragment.app.FragmentTransitionCompat21();
        v0 = /* new androidx.fragment.app.FragmentTransitionCompat21(); */ androidx.fragment.app.FragmentTransitionCompat21.<init>(v0);
        goto L_002c;
        v0 = 0;
        androidx.fragment.app.FragmentTransition.PLATFORM_IMPL = v0; // static androidx.fragment.app.FragmentTransitionImpl
        // static: androidx.fragment.app.FragmentTransition.resolveSupportImpl -> androidx.fragment.app.FragmentTransitionImpl
        result = androidx.fragment.app.FragmentTransition.resolveSupportImpl();
        v0 = result;
        androidx.fragment.app.FragmentTransition.SUPPORT_IMPL = v0; // static androidx.fragment.app.FragmentTransitionImpl
        return;
        v0 = v0;
        v0 = result;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    private void FragmentTransition() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void addSharedElementsWithMatchingNames(java.util.ArrayList p0, androidx.collection.ArrayMap p1, java.util.Collection p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v4);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0048;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v4, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v1);
        v2 = result;
        // interface: java.util.Collection.contains -> boolean
        result = java.util.Collection.contains(v5, v2);
        v2 = result;
        if (v2 == null) goto L_0042;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v1);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private static void addToFirstInLastOut(androidx.fragment.app.BackStackRecord p0, androidx.fragment.app.BackStackRecord$Op p1, android.util.SparseArray p2, boolean p3, boolean p4) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v26 = p4;
        v0 = v22;
        v1 = v23;
        v2 = v24;
        v3 = v25;
        v10 = v1.fragment; // androidx.fragment.app.Fragment
        if (v10 != null) goto L_002e;
        return;
        v11 = v10.mContainerId; // int
        if (v11 != null) goto L_0038;
        return;
        if (v3 == null) goto L_004a;
        v4 = androidx.fragment.app.FragmentTransition.INVERSE_OPS; // static int[]
        v5 = v1.cmd; // int
        v4 = v0[v4];
        goto L_004e;
        v4 = v1.cmd; // int
        v12 = v4;
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v7 = 0;
        v8 = 0;
        v9 = 1;
        switch (v12) { /* packed/sparse-switch */ }
        v13 = v4;
        v14 = v5;
        v15 = v6;
        v16 = v7;
        goto L_0172;
        if (v26 == null) goto L_0092;
        v13 = v10.mHiddenChanged; // boolean
        if (v13 == null) goto L_008e;
        v13 = v10.mHidden; // boolean
        if (v13 != null) goto L_008e;
        v13 = v10.mAdded; // boolean
        if (v13 == null) goto L_008e;
        v8 = 1;
        v4 = v8;
        goto L_0096;
        v4 = v10.mHidden; // boolean
        v7 = 1;
        v13 = v4;
        v14 = v5;
        v15 = v6;
        v16 = v7;
        goto L_0172;
        if (v26 == null) goto L_00c8;
        v13 = v10.mHiddenChanged; // boolean
        if (v13 == null) goto L_00c4;
        v13 = v10.mAdded; // boolean
        if (v13 == null) goto L_00c4;
        v13 = v10.mHidden; // boolean
        if (v13 == null) goto L_00c4;
        v8 = 1;
        v6 = v8;
        goto L_00dc;
        v13 = v10.mAdded; // boolean
        if (v13 == null) goto L_00da;
        v13 = v10.mHidden; // boolean
        if (v13 != null) goto L_00da;
        v8 = 1;
        v6 = v8;
        v5 = 1;
        v13 = v4;
        v14 = v5;
        v15 = v6;
        v16 = v7;
        goto L_0172;
        if (v26 == null) goto L_0126;
        v13 = v10.mAdded; // boolean
        if (v13 != null) goto L_0120;
        v13 = v10.mView; // android.view.View
        if (v13 == null) goto L_0120;
        v13 = v10.mView; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v13);
        v13 = result;
        if (v13 != null) goto L_0120;
        v13 = v10.mPostponedAlpha; // float
        v14 = 0;
        v13 = cmpl-float(v13, v14);
        if (v13 < 0) goto L_0120;
        v8 = 1;
        goto L_0122;
        v6 = v8;
        goto L_013a;
        v13 = v10.mAdded; // boolean
        if (v13 == null) goto L_0138;
        v13 = v10.mHidden; // boolean
        if (v13 != null) goto L_0138;
        v8 = 1;
        v6 = v8;
        v5 = 1;
        v13 = v4;
        v14 = v5;
        v15 = v6;
        v16 = v7;
        goto L_0172;
        if (v26 == null) goto L_0152;
        v4 = v10.mIsNewlyAdded; // boolean
        goto L_0166;
        v13 = v10.mAdded; // boolean
        if (v13 != null) goto L_0164;
        v13 = v10.mHidden; // boolean
        if (v13 != null) goto L_0164;
        v8 = 1;
        v4 = v8;
        v7 = 1;
        v13 = v4;
        v14 = v5;
        v15 = v6;
        v16 = v7;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v2, v11);
        v4 = result;
        v4 = (androidx.fragment.app.FragmentTransition$FragmentContainerTransition) v0;
        if (v13 == null) goto L_019c;
        // static: androidx.fragment.app.FragmentTransition.ensureContainer -> androidx.fragment.app.FragmentTransition$FragmentContainerTransition
        result = androidx.fragment.app.FragmentTransition.ensureContainer(v4, v2, v11);
        v4 = result;
        v4.lastIn = v10; // androidx.fragment.app.Fragment
        v4.lastInIsPop = v3; // boolean
        v4.lastInTransaction = v0; // androidx.fragment.app.BackStackRecord
        v8 = v4;
        goto L_019e;
        v8 = v4;
        v7 = 0;
        if (v26 != null) goto L_021a;
        if (v16 == null) goto L_021a;
        if (v8 == null) goto L_01b8;
        v4 = v8.firstOut; // androidx.fragment.app.Fragment
        if (v4 != v10) goto L_01b8;
        v8.firstOut = v7; // androidx.fragment.app.Fragment
        v6 = v0.mManager; // androidx.fragment.app.FragmentManagerImpl
        v4 = v10.mState; // int
        if (v4 >= v9) goto L_020e;
        v4 = v6.mCurState; // int
        if (v4 < v9) goto L_020e;
        v4 = v0.mReorderingAllowed; // boolean
        if (v4 != null) goto L_020e;
        androidx.fragment.app.FragmentManagerImpl.makeActive(v6, v10);
        v9 = 1;
        v17 = 0;
        v18 = 0;
        v19 = 0;
        v4 = v6;
        v5 = v10;
        v20 = v6;
        v6 = v9;
        v9 = v7;
        v7 = v17;
        v21 = v8;
        v8 = v18;
        v1 = v9;
        v9 = v19;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v4, v5, v6, v7, v8, v9);
        goto L_0220;
        v20 = v6;
        v1 = v7;
        v21 = v8;
        goto L_0220;
        v1 = v7;
        v21 = v8;
        if (v15 == null) goto L_024c;
        v4 = v21;
        if (v4 == null) goto L_0234;
        v5 = v4.firstOut; // androidx.fragment.app.Fragment
        if (v5 != null) goto L_0250;
        // static: androidx.fragment.app.FragmentTransition.ensureContainer -> androidx.fragment.app.FragmentTransition$FragmentContainerTransition
        result = androidx.fragment.app.FragmentTransition.ensureContainer(v4, v2, v11);
        v8 = result;
        v8.firstOut = v10; // androidx.fragment.app.Fragment
        v8.firstOutIsPop = v3; // boolean
        v8.firstOutTransaction = v0; // androidx.fragment.app.BackStackRecord
        goto L_0252;
        v4 = v21;
        v8 = v4;
        if (v26 != null) goto L_026a;
        if (v14 == null) goto L_026a;
        if (v8 == null) goto L_026a;
        v4 = v8.lastIn; // androidx.fragment.app.Fragment
        if (v4 != v10) goto L_026a;
        v8.lastIn = v1; // androidx.fragment.app.Fragment
        return;
        v0 = v0;
        v0 = v0;
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent(); // boolean
        v0 = v0[v0];
        // filled-new-array/range byte()
        v0 = v0[v0];
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent(); // boolean
    }

    public static void calculateFragments(androidx.fragment.app.BackStackRecord p0, android.util.SparseArray p1, boolean p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v4.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v4.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v3 = 0;
        androidx.fragment.app.FragmentTransition.addToFirstInLastOut(v4, v2, v5, v3, v6);
        v1 = v1 + 1;
        goto L_001a;
        return;
    }

    private static androidx.collection.ArrayMap calculateNameOverrides(int p0, java.util.ArrayList p1, java.util.ArrayList p2, int p3, int p4) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v15 = p4;
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1 = v15 + -1;
        if (v1 < v14) goto L_00c6;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v1);
        v2 = result;
        v2 = (androidx.fragment.app.BackStackRecord) v0;
        // virtual: androidx.fragment.app.BackStackRecord.interactsWith -> boolean
        result = androidx.fragment.app.BackStackRecord.interactsWith(v2, v11);
        v3 = result;
        if (v3 != null) goto L_0040;
        goto L_00c0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v13, v1);
        v3 = result;
        v3 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v3);
        v3 = result;
        v4 = v2.mSharedElementSourceNames; // java.util.ArrayList
        if (v4 == null) goto L_00c0;
        v4 = v2.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v3 == null) goto L_0076;
        v5 = v2.mSharedElementSourceNames; // java.util.ArrayList
        v6 = v2.mSharedElementTargetNames; // java.util.ArrayList
        goto L_007e;
        v6 = v2.mSharedElementSourceNames; // java.util.ArrayList
        v5 = v2.mSharedElementTargetNames; // java.util.ArrayList
        v7 = 0;
        if (v7 >= v4) goto L_00c0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v6, v7);
        v8 = result;
        v8 = (java.lang.String) v0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v7);
        v9 = result;
        v9 = (java.lang.String) v0;
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v0, v9);
        v10 = result;
        v10 = (java.lang.String) v0;
        if (v10 == null) goto L_00b4;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v0, v8, v10);
        goto L_00ba;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v0, v8, v9);
        v7 = v7 + 1;
        goto L_0080;
        v1 = v1 + -1;
        goto L_0022;
        return v0;
    }

    public static void calculatePopFragments(androidx.fragment.app.BackStackRecord p0, android.util.SparseArray p1, boolean p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v4.mManager; // androidx.fragment.app.FragmentManagerImpl
        v0 = v0.mContainer; // androidx.fragment.app.FragmentContainer
        // virtual: androidx.fragment.app.FragmentContainer.onHasView -> boolean
        result = androidx.fragment.app.FragmentContainer.onHasView(v0);
        v0 = result;
        if (v0 != null) goto L_0022;
        return;
        v0 = v4.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0054;
        v2 = v4.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v3 = 1;
        androidx.fragment.app.FragmentTransition.addToFirstInLastOut(v4, v2, v5, v3, v6);
        v1 = v1 + -1;
        goto L_0032;
        return;
    }

    static void callSharedElementStartEnd(androidx.fragment.app.Fragment p0, androidx.fragment.app.Fragment p1, boolean p2, androidx.collection.ArrayMap p3, boolean p4) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        if (v8 == null) goto L_0022;
        // virtual: androidx.fragment.app.Fragment.getEnterTransitionCallback -> androidx.core.app.SharedElementCallback
        result = androidx.fragment.app.Fragment.getEnterTransitionCallback(v7);
        v0 = result;
        goto L_002a;
        // virtual: androidx.fragment.app.Fragment.getEnterTransitionCallback -> androidx.core.app.SharedElementCallback
        result = androidx.fragment.app.Fragment.getEnterTransitionCallback(v6);
        v0 = result;
        if (v0 == null) goto L_0090;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        if (v9 != null) goto L_004c;
        v3 = 0;
        goto L_0054;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v9);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_007c;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v9, v4);
        v5 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v5);
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v9, v4);
        v5 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v5);
        v4 = v4 + 1;
        goto L_0056;
        v4 = 0;
        if (v10 == null) goto L_008a;
        androidx.core.app.SharedElementCallback.onSharedElementStart(v0, v2, v1, v4);
        goto L_0090;
        androidx.core.app.SharedElementCallback.onSharedElementEnd(v0, v2, v1, v4);
        return;
    }

    private static boolean canHandleAll(androidx.fragment.app.FragmentTransitionImpl p0, java.util.List p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v1 = result;
        if (v0 >= v1) goto L_0034;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v0);
        v2 = result;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.canHandle -> boolean
        result = androidx.fragment.app.FragmentTransitionImpl.canHandle(v3, v2);
        v2 = result;
        if (v2 != null) goto L_002e;
        v2 = 0;
        return v2;
        v0 = v0 + 1;
        goto L_0012;
        v0 = 1;
        return v0;
    }

    static androidx.collection.ArrayMap captureInSharedElements(androidx.fragment.app.FragmentTransitionImpl p0, androidx.collection.ArrayMap p1, java.lang.Object p2, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p3) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v0 = v14.lastIn; // androidx.fragment.app.Fragment
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v0);
        v1 = result;
        // virtual: androidx.collection.ArrayMap.isEmpty -> boolean
        result = androidx.collection.ArrayMap.isEmpty(v12);
        v2 = result;
        if (v2 != null) goto L_010e;
        if (v13 == null) goto L_010e;
        if (v1 != null) goto L_0034;
        goto L_010e;
        v2 = new androidx.collection.ArrayMap();
        v2 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v2);
        androidx.fragment.app.FragmentTransitionImpl.findNamedViews(v11, v2, v1);
        v3 = v14.lastInTransaction; // androidx.fragment.app.BackStackRecord
        v4 = v14.lastInIsPop; // boolean
        if (v4 == null) goto L_005e;
        // virtual: androidx.fragment.app.Fragment.getExitTransitionCallback -> androidx.core.app.SharedElementCallback
        result = androidx.fragment.app.Fragment.getExitTransitionCallback(v0);
        v4 = result;
        v5 = v3.mSharedElementSourceNames; // java.util.ArrayList
        goto L_006a;
        // virtual: androidx.fragment.app.Fragment.getEnterTransitionCallback -> androidx.core.app.SharedElementCallback
        result = androidx.fragment.app.Fragment.getEnterTransitionCallback(v0);
        v4 = result;
        v5 = v3.mSharedElementTargetNames; // java.util.ArrayList
        if (v5 == null) goto L_0082;
        // virtual: androidx.collection.ArrayMap.retainAll -> boolean
        result = androidx.collection.ArrayMap.retainAll(v2, v5);
        // virtual: androidx.collection.ArrayMap.values -> java.util.Collection
        result = androidx.collection.ArrayMap.values(v12);
        v6 = result;
        // virtual: androidx.collection.ArrayMap.retainAll -> boolean
        result = androidx.collection.ArrayMap.retainAll(v2, v6);
        if (v4 == null) goto L_0106;
        androidx.core.app.SharedElementCallback.onMapSharedElements(v4, v5, v2);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v5);
        v6 = result;
        v6 = v6 + -1;
        if (v6 < 0) goto L_0104;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v6);
        v7 = result;
        v7 = (java.lang.String) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v2, v7);
        v8 = result;
        v8 = (android.view.View) v0;
        if (v8 != null) goto L_00cc;
        // static: androidx.fragment.app.FragmentTransition.findKeyForValue -> java.lang.String
        result = androidx.fragment.app.FragmentTransition.findKeyForValue(v12, v7);
        v9 = result;
        if (v9 == null) goto L_00fc;
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v12, v9);
        goto L_00fc;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v8);
        v9 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v9);
        v9 = result;
        if (v9 != null) goto L_00fc;
        // static: androidx.fragment.app.FragmentTransition.findKeyForValue -> java.lang.String
        result = androidx.fragment.app.FragmentTransition.findKeyForValue(v12, v7);
        v9 = result;
        if (v9 == null) goto L_00fe;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v8);
        v10 = result;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v12, v9, v10);
        goto L_00fe;
        v6 = v6 + -1;
        goto L_0098;
        goto L_010c;
        androidx.fragment.app.FragmentTransition.retainValues(v12, v2);
        return v2;
        androidx.collection.ArrayMap.clear(v12);
        v2 = 0;
        return v2;
    }

    private static androidx.collection.ArrayMap captureOutSharedElements(androidx.fragment.app.FragmentTransitionImpl p0, androidx.collection.ArrayMap p1, java.lang.Object p2, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p3) {
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        // virtual: androidx.collection.ArrayMap.isEmpty -> boolean
        result = androidx.collection.ArrayMap.isEmpty(v11);
        v0 = result;
        if (v0 != null) goto L_00ee;
        if (v12 != null) goto L_0022;
        goto L_00ee;
        v0 = v13.firstOut; // androidx.fragment.app.Fragment
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v0);
        v2 = result;
        androidx.fragment.app.FragmentTransitionImpl.findNamedViews(v10, v1, v2);
        v2 = v13.firstOutTransaction; // androidx.fragment.app.BackStackRecord
        v3 = v13.firstOutIsPop; // boolean
        if (v3 == null) goto L_0058;
        // virtual: androidx.fragment.app.Fragment.getEnterTransitionCallback -> androidx.core.app.SharedElementCallback
        result = androidx.fragment.app.Fragment.getEnterTransitionCallback(v0);
        v3 = result;
        v4 = v2.mSharedElementTargetNames; // java.util.ArrayList
        goto L_0064;
        // virtual: androidx.fragment.app.Fragment.getExitTransitionCallback -> androidx.core.app.SharedElementCallback
        result = androidx.fragment.app.Fragment.getExitTransitionCallback(v0);
        v3 = result;
        v4 = v2.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: androidx.collection.ArrayMap.retainAll -> boolean
        result = androidx.collection.ArrayMap.retainAll(v1, v4);
        if (v3 == null) goto L_00de;
        androidx.core.app.SharedElementCallback.onMapSharedElements(v3, v4, v1);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v5 = result;
        v5 = v5 + -1;
        if (v5 < 0) goto L_00dc;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v5);
        v6 = result;
        v6 = (java.lang.String) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v1, v6);
        v7 = result;
        v7 = (android.view.View) v0;
        if (v7 != null) goto L_00a8;
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v11, v6);
        goto L_00d6;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v7);
        v8 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v8);
        v8 = result;
        if (v8 != null) goto L_00d6;
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v11, v6);
        v8 = result;
        v8 = (java.lang.String) v0;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v7);
        v9 = result;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v11, v9, v8);
        v5 = v5 + -1;
        goto L_0080;
        goto L_00ec;
        // virtual: androidx.collection.ArrayMap.keySet -> java.util.Set
        result = androidx.collection.ArrayMap.keySet(v1);
        v5 = result;
        // virtual: androidx.collection.ArrayMap.retainAll -> boolean
        result = androidx.collection.ArrayMap.retainAll(v11, v5);
        return v1;
        androidx.collection.ArrayMap.clear(v11);
        v0 = 0;
        return v0;
    }

    private static androidx.fragment.app.FragmentTransitionImpl chooseImpl(androidx.fragment.app.Fragment p0, androidx.fragment.app.Fragment p1) {
        v5 = p0;
        v6 = p1;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        if (v5 == null) goto L_004c;
        // virtual: androidx.fragment.app.Fragment.getExitTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getExitTransition(v5);
        v1 = result;
        if (v1 == null) goto L_0028;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v1);
        // virtual: androidx.fragment.app.Fragment.getReturnTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getReturnTransition(v5);
        v2 = result;
        if (v2 == null) goto L_003a;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        // virtual: androidx.fragment.app.Fragment.getSharedElementReturnTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getSharedElementReturnTransition(v5);
        v3 = result;
        if (v3 == null) goto L_004c;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        if (v6 == null) goto L_0086;
        // virtual: androidx.fragment.app.Fragment.getEnterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getEnterTransition(v6);
        v1 = result;
        if (v1 == null) goto L_0062;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v1);
        // virtual: androidx.fragment.app.Fragment.getReenterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getReenterTransition(v6);
        v2 = result;
        if (v2 == null) goto L_0074;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        // virtual: androidx.fragment.app.Fragment.getSharedElementEnterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getSharedElementEnterTransition(v6);
        v3 = result;
        if (v3 == null) goto L_0086;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_0096;
        return v2;
        v1 = androidx.fragment.app.FragmentTransition.PLATFORM_IMPL; // static androidx.fragment.app.FragmentTransitionImpl
        if (v1 == null) goto L_00ac;
        // static: androidx.fragment.app.FragmentTransition.canHandleAll -> boolean
        result = androidx.fragment.app.FragmentTransition.canHandleAll(v1, v0);
        v3 = result;
        if (v3 == null) goto L_00ac;
        return v1;
        v3 = androidx.fragment.app.FragmentTransition.SUPPORT_IMPL; // static androidx.fragment.app.FragmentTransitionImpl
        if (v3 == null) goto L_00c2;
        // static: androidx.fragment.app.FragmentTransition.canHandleAll -> boolean
        result = androidx.fragment.app.FragmentTransition.canHandleAll(v3, v0);
        v4 = result;
        if (v4 == null) goto L_00c2;
        return v3;
        if (v1 != null) goto L_00cc;
        if (v3 != null) goto L_00cc;
        return v2;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "Invalid Transition types";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    static java.util.ArrayList configureEnteringExitingViews(androidx.fragment.app.FragmentTransitionImpl p0, java.lang.Object p1, androidx.fragment.app.Fragment p2, java.util.ArrayList p3, android.view.View p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = 0;
        if (v4 == null) goto L_005a;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v0 = v1;
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v5);
        v1 = result;
        if (v1 == null) goto L_0038;
        androidx.fragment.app.FragmentTransitionImpl.captureTransitioningViews(v3, v0, v1);
        if (v6 == null) goto L_0042;
        // virtual: java.util.ArrayList.removeAll -> boolean
        result = java.util.ArrayList.removeAll(v0, v6);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v2 = result;
        if (v2 != null) goto L_005a;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v7);
        androidx.fragment.app.FragmentTransitionImpl.addTargets(v3, v4, v0);
        return v0;
    }

    private static java.lang.Object configureSharedElementsOrdered(androidx.fragment.app.FragmentTransitionImpl p0, android.view.ViewGroup p1, android.view.View p2, androidx.collection.ArrayMap p3, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p4, java.util.ArrayList p5, java.util.ArrayList p6, java.lang.Object p7, java.lang.Object p8) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v26 = p4;
        v27 = p5;
        v28 = p6;
        v29 = p7;
        v30 = p8;
        v13 = v22;
        v14 = v26;
        v15 = v27;
        v12 = v29;
        v11 = v14.lastIn; // androidx.fragment.app.Fragment
        v10 = v14.firstOut; // androidx.fragment.app.Fragment
        v0 = 0;
        if (v11 == null) goto L_016c;
        if (v10 != null) goto L_0056;
        v1 = v23;
        v20 = v10;
        v21 = v11;
        goto L_0178;
        v9 = v14.lastInIsPop; // boolean
        result = androidx.collection.ArrayMap.isEmpty(v25); // boolean
        v1 = result;
        if (v1 == null) goto L_006a;
        v1 = v0;
        goto L_0072;
        // static: androidx.fragment.app.FragmentTransition.getSharedElementTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransition.getSharedElementTransition(v13, v11, v10, v9);
        v1 = result;
        v8 = v25;
        // static: androidx.fragment.app.FragmentTransition.captureOutSharedElements -> androidx.collection.ArrayMap
        result = androidx.fragment.app.FragmentTransition.captureOutSharedElements(v13, v8, v1, v14);
        v7 = result;
        result = androidx.collection.ArrayMap.isEmpty(v25); // boolean
        v2 = result;
        if (v2 == null) goto L_0092;
        v1 = 0;
        v6 = v1;
        goto L_00a2;
        // virtual: androidx.collection.ArrayMap.values -> java.util.Collection
        result = androidx.collection.ArrayMap.values(v7);
        v2 = result;
        // virtual: java.util.ArrayList.addAll -> boolean
        result = java.util.ArrayList.addAll(v15, v2);
        v6 = v1;
        if (v12 != null) goto L_00b0;
        if (v30 != null) goto L_00b0;
        if (v6 != null) goto L_00b0;
        return v0;
        v0 = 1;
        androidx.fragment.app.FragmentTransition.callSharedElementStartEnd(v11, v10, v9, v7, v0);
        if (v6 == null) goto L_0112;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v5 = v0;
        v4 = v24;
        androidx.fragment.app.FragmentTransitionImpl.setSharedElementTargets(v13, v6, v4, v15);
        v3 = v14.firstOutIsPop; // boolean
        v2 = v14.firstOutTransaction; // androidx.fragment.app.BackStackRecord
        v0 = v22;
        v1 = v6;
        v16 = v2;
        v2 = v30;
        v17 = v3;
        v3 = v7;
        v4 = v17;
        v18 = v7;
        v7 = v5;
        v5 = v16;
        androidx.fragment.app.FragmentTransition.setOutEpicenter(v0, v1, v2, v3, v4, v5);
        if (v12 == null) goto L_010c;
        androidx.fragment.app.FragmentTransitionImpl.setEpicenter(v13, v12, v7);
        v16 = v7;
        goto L_011c;
        v18 = v7;
        v5 = 0;
        v16 = v5;
        v3 = v6;
        v7 = new androidx.fragment.app.FragmentTransition$4();
        v0 = v7;
        v1 = v22;
        v2 = v25;
        v4 = v26;
        v5 = v28;
        v17 = v6;
        v6 = v24;
        v13 = v7;
        v7 = v11;
        v8 = v10;
        v19 = v9;
        v20 = v10;
        v10 = v27;
        v21 = v11;
        v11 = v29;
        v12 = v16;
        androidx.fragment.app.FragmentTransition$4.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12);
        v1 = v23;
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v1, v13);
        return v1;
        v1 = v23;
        v20 = v10;
        v21 = v11;
        return v0;
    }

    private static java.lang.Object configureSharedElementsReordered(androidx.fragment.app.FragmentTransitionImpl p0, android.view.ViewGroup p1, android.view.View p2, androidx.collection.ArrayMap p3, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p4, java.util.ArrayList p5, java.util.ArrayList p6, java.lang.Object p7, java.lang.Object p8) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v26 = p4;
        v27 = p5;
        v28 = p6;
        v29 = p7;
        v30 = p8;
        v8 = v22;
        v9 = v24;
        v10 = v25;
        v11 = v26;
        v12 = v27;
        v13 = v28;
        v14 = v29;
        v15 = v11.lastIn; // androidx.fragment.app.Fragment
        v7 = v11.firstOut; // androidx.fragment.app.Fragment
        if (v15 == null) goto L_005c;
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v15);
        v0 = result;
        v1 = 0;
        android.view.View.setVisibility(v0, v1);
        v0 = 0;
        if (v15 == null) goto L_01b4;
        if (v7 != null) goto L_0072;
        v1 = v23;
        v21 = v7;
        goto L_01bc;
        v6 = v11.lastInIsPop; // boolean
        result = androidx.collection.ArrayMap.isEmpty(v25); // boolean
        v1 = result;
        if (v1 == null) goto L_0086;
        v1 = v0;
        goto L_008e;
        // static: androidx.fragment.app.FragmentTransition.getSharedElementTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransition.getSharedElementTransition(v8, v15, v7, v6);
        v1 = result;
        // static: androidx.fragment.app.FragmentTransition.captureOutSharedElements -> androidx.collection.ArrayMap
        result = androidx.fragment.app.FragmentTransition.captureOutSharedElements(v8, v10, v1, v11);
        v5 = result;
        // static: androidx.fragment.app.FragmentTransition.captureInSharedElements -> androidx.collection.ArrayMap
        result = androidx.fragment.app.FragmentTransition.captureInSharedElements(v8, v10, v1, v11);
        v4 = result;
        result = androidx.collection.ArrayMap.isEmpty(v25); // boolean
        v2 = result;
        if (v2 == null) goto L_00c6;
        v1 = 0;
        if (v5 == null) goto L_00b8;
        androidx.collection.ArrayMap.clear(v5);
        if (v4 == null) goto L_00c2;
        androidx.collection.ArrayMap.clear(v4);
        v3 = v1;
        goto L_00e8;
        result = androidx.collection.ArrayMap.keySet(v25); // java.util.Set
        v2 = result;
        androidx.fragment.app.FragmentTransition.addSharedElementsWithMatchingNames(v12, v5, v2);
        result = androidx.collection.ArrayMap.values(v25); // java.util.Collection
        v2 = result;
        androidx.fragment.app.FragmentTransition.addSharedElementsWithMatchingNames(v13, v4, v2);
        v3 = v1;
        if (v14 != null) goto L_00f6;
        if (v30 != null) goto L_00f6;
        if (v3 != null) goto L_00f6;
        return v0;
        v0 = 1;
        androidx.fragment.app.FragmentTransition.callSharedElementStartEnd(v15, v7, v6, v5, v0);
        if (v3 == null) goto L_0168;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v13, v9);
        androidx.fragment.app.FragmentTransitionImpl.setSharedElementTargets(v8, v3, v9, v12);
        v2 = v11.firstOutIsPop; // boolean
        v1 = v11.firstOutTransaction; // androidx.fragment.app.BackStackRecord
        v0 = v22;
        v16 = v1;
        v1 = v3;
        v17 = v2;
        v2 = v30;
        v18 = v3;
        v3 = v5;
        v9 = v4;
        v4 = v17;
        v19 = v5;
        v5 = v16;
        androidx.fragment.app.FragmentTransition.setOutEpicenter(v0, v1, v2, v3, v4, v5);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        // static: androidx.fragment.app.FragmentTransition.getInEpicenterView -> android.view.View
        result = androidx.fragment.app.FragmentTransition.getInEpicenterView(v9, v11, v14, v6);
        v1 = result;
        if (v1 == null) goto L_015e;
        androidx.fragment.app.FragmentTransitionImpl.setEpicenter(v8, v14, v0);
        v16 = v0;
        v17 = v1;
        goto L_017e;
        v18 = v3;
        v9 = v4;
        v19 = v5;
        v0 = 0;
        v1 = 0;
        v16 = v0;
        v17 = v1;
        v5 = new androidx.fragment.app.FragmentTransition$3();
        v0 = v5;
        v1 = v15;
        v2 = v7;
        v3 = v6;
        v4 = v9;
        v8 = v5;
        v5 = v17;
        v20 = v6;
        v6 = v22;
        v21 = v7;
        v7 = v16;
        androidx.fragment.app.FragmentTransition$3.<init>(v0, v1, v2, v3, v4, v5, v6, v7);
        v1 = v23;
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v1, v8);
        return v2;
        v1 = v23;
        v21 = v7;
        return v0;
    }

    private static void configureTransitionsOrdered(androidx.fragment.app.FragmentManagerImpl p0, int p1, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p2, android.view.View p3, androidx.collection.ArrayMap p4) {
        v30 = p0;
        v31 = p1;
        v32 = p2;
        v33 = p3;
        v34 = p4;
        v0 = v30;
        v10 = v32;
        v11 = v33;
        v12 = v34;
        v1 = 0;
        v2 = v0.mContainer; // androidx.fragment.app.FragmentContainer
        // virtual: androidx.fragment.app.FragmentContainer.onHasView -> boolean
        result = androidx.fragment.app.FragmentContainer.onHasView(v2);
        v2 = result;
        if (v2 == null) goto L_0050;
        v2 = v0.mContainer; // androidx.fragment.app.FragmentContainer
        v13 = v31;
        // virtual: androidx.fragment.app.FragmentContainer.onFindViewById -> android.view.View
        result = androidx.fragment.app.FragmentContainer.onFindViewById(v2, v13);
        v2 = result;
        v1 = v2;
        v1 = (android.view.ViewGroup) v0;
        v14 = v1;
        goto L_0056;
        v13 = v31;
        v14 = v1;
        if (v14 != null) goto L_005c;
        return;
        v15 = v10.lastIn; // androidx.fragment.app.Fragment
        v9 = v10.firstOut; // androidx.fragment.app.Fragment
        // static: androidx.fragment.app.FragmentTransition.chooseImpl -> androidx.fragment.app.FragmentTransitionImpl
        result = androidx.fragment.app.FragmentTransition.chooseImpl(v9, v15);
        v8 = result;
        if (v8 != null) goto L_0072;
        return;
        v7 = v10.lastInIsPop; // boolean
        v6 = v10.firstOutIsPop; // boolean
        // static: androidx.fragment.app.FragmentTransition.getEnterTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransition.getEnterTransition(v8, v15, v7);
        v5 = result;
        // static: androidx.fragment.app.FragmentTransition.getExitTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransition.getExitTransition(v8, v9, v6);
        v4 = result;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v3 = v1;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2 = v1;
        v1 = v8;
        v24 = v2;
        v2 = v14;
        v25 = v3;
        v3 = v33;
        v16 = v4;
        v4 = v34;
        v26 = v5;
        v5 = v32;
        v27 = v6;
        v6 = v25;
        v28 = v7;
        v7 = v24;
        v0 = v8;
        v8 = v26;
        v13 = v9;
        v9 = v16;
        result = androidx.fragment.app.FragmentTransition.configureSharedElementsOrdered(v1, v2, v3, v4, v5, v6, v7, v8, v9); // java.lang.Object
        v29 = result;
        v9 = v26;
        if (v9 != null) goto L_00fc;
        if (v29 != null) goto L_00fc;
        v1 = v16;
        if (v1 != null) goto L_0100;
        return;
        v1 = v16;
        v8 = v25;
        // static: androidx.fragment.app.FragmentTransition.configureEnteringExitingViews -> java.util.ArrayList
        result = androidx.fragment.app.FragmentTransition.configureEnteringExitingViews(v0, v1, v13, v8, v11);
        v25 = result;
        if (v25 == null) goto L_0124;
        result = java.util.ArrayList.isEmpty(v25); // boolean
        v2 = result;
        if (v2 == null) goto L_011e;
        goto L_0124;
        v26 = v1;
        goto L_012a;
        v4 = 0;
        v26 = v4;
        androidx.fragment.app.FragmentTransitionImpl.addTarget(v0, v9, v11);
        v6 = v10.lastInIsPop; // boolean
        v1 = v0;
        v2 = v9;
        v3 = v26;
        v4 = v29;
        v5 = v15;
        result = androidx.fragment.app.FragmentTransition.mergeTransitions(v1, v2, v3, v4, v5, v6); // java.lang.Object
        v7 = result;
        if (v7 == null) goto L_01be;
        v19 = new java.util.ArrayList();
        java.util.ArrayList.<init>(v19);
        v16 = v0;
        v17 = v7;
        v18 = v9;
        v20 = v26;
        v21 = v25;
        v22 = v29;
        v23 = v24;
        androidx.fragment.app.FragmentTransitionImpl.scheduleRemoveTargets(v16, v17, v18, v19, v20, v21, v22, v23);
        v1 = v0;
        v2 = v14;
        v3 = v15;
        v4 = v33;
        v5 = v24;
        v6 = v9;
        v10 = v7;
        v7 = v19;
        v16 = v8;
        v8 = v26;
        v17 = v9;
        v9 = v25;
        androidx.fragment.app.FragmentTransition.scheduleTargetChange(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        v1 = v24;
        androidx.fragment.app.FragmentTransitionImpl.setNameOverridesOrdered(v0, v14, v1, v12);
        androidx.fragment.app.FragmentTransitionImpl.beginDelayedTransition(v0, v14, v10);
        androidx.fragment.app.FragmentTransitionImpl.scheduleNameReset(v0, v14, v1, v12);
        goto L_01cc;
        v10 = v7;
        v16 = v8;
        v17 = v9;
        v1 = v24;
        return;
    }

    private static void configureTransitionsReordered(androidx.fragment.app.FragmentManagerImpl p0, int p1, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p2, android.view.View p3, androidx.collection.ArrayMap p4) {
        v23 = p0;
        v24 = p1;
        v25 = p2;
        v26 = p3;
        v27 = p4;
        v0 = v23;
        v10 = v25;
        v11 = v26;
        v1 = 0;
        v2 = v0.mContainer; // androidx.fragment.app.FragmentContainer
        // virtual: androidx.fragment.app.FragmentContainer.onHasView -> boolean
        result = androidx.fragment.app.FragmentContainer.onHasView(v2);
        v2 = result;
        if (v2 == null) goto L_004c;
        v2 = v0.mContainer; // androidx.fragment.app.FragmentContainer
        v12 = v24;
        // virtual: androidx.fragment.app.FragmentContainer.onFindViewById -> android.view.View
        result = androidx.fragment.app.FragmentContainer.onFindViewById(v2, v12);
        v2 = result;
        v1 = v2;
        v1 = (android.view.ViewGroup) v0;
        v13 = v1;
        goto L_0052;
        v12 = v24;
        v13 = v1;
        if (v13 != null) goto L_0058;
        return;
        v14 = v10.lastIn; // androidx.fragment.app.Fragment
        v15 = v10.firstOut; // androidx.fragment.app.Fragment
        // static: androidx.fragment.app.FragmentTransition.chooseImpl -> androidx.fragment.app.FragmentTransitionImpl
        result = androidx.fragment.app.FragmentTransition.chooseImpl(v15, v14);
        v9 = result;
        if (v9 != null) goto L_006e;
        return;
        v8 = v10.lastInIsPop; // boolean
        v7 = v10.firstOutIsPop; // boolean
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v6 = v1;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v5 = v1;
        // static: androidx.fragment.app.FragmentTransition.getEnterTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransition.getEnterTransition(v9, v14, v8);
        v4 = result;
        // static: androidx.fragment.app.FragmentTransition.getExitTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransition.getExitTransition(v9, v15, v7);
        v3 = result;
        v1 = v9;
        v2 = v13;
        v16 = v3;
        v3 = v26;
        v17 = v4;
        v4 = v27;
        v18 = v5;
        v5 = v25;
        v19 = v6;
        v6 = v18;
        v20 = v7;
        v7 = v19;
        v21 = v8;
        v8 = v17;
        v0 = v9;
        v9 = v16;
        result = androidx.fragment.app.FragmentTransition.configureSharedElementsReordered(v1, v2, v3, v4, v5, v6, v7, v8, v9); // java.lang.Object
        v9 = result;
        if (v8 != null) goto L_00f4;
        if (v9 != null) goto L_00f4;
        v7 = v16;
        if (v7 != null) goto L_00f8;
        return;
        v7 = v16;
        v6 = v18;
        // static: androidx.fragment.app.FragmentTransition.configureEnteringExitingViews -> java.util.ArrayList
        result = androidx.fragment.app.FragmentTransition.configureEnteringExitingViews(v0, v7, v15, v6, v11);
        v5 = result;
        v4 = v19;
        // static: androidx.fragment.app.FragmentTransition.configureEnteringExitingViews -> java.util.ArrayList
        result = androidx.fragment.app.FragmentTransition.configureEnteringExitingViews(v0, v8, v14, v4, v11);
        v3 = result;
        v1 = 4;
        androidx.fragment.app.FragmentTransition.setViewVisibility(v3, v1);
        v1 = v0;
        v2 = v8;
        v16 = v3;
        v3 = v7;
        v10 = v4;
        v4 = v9;
        v11 = v5;
        v5 = v14;
        v6 = v21;
        result = androidx.fragment.app.FragmentTransition.mergeTransitions(v1, v2, v3, v4, v5, v6); // java.lang.Object
        v6 = result;
        if (v6 == null) goto L_01a2;
        androidx.fragment.app.FragmentTransition.replaceHide(v0, v7, v15, v11);
        // virtual: androidx.fragment.app.FragmentTransitionImpl.prepareSetNameOverridesReordered -> java.util.ArrayList
        result = androidx.fragment.app.FragmentTransitionImpl.prepareSetNameOverridesReordered(v0, v10);
        v17 = result;
        v1 = v0;
        v2 = v6;
        v3 = v8;
        v4 = v16;
        v5 = v7;
        v12 = v6;
        v6 = v11;
        v19 = v7;
        v7 = v9;
        v22 = v8;
        v8 = v10;
        androidx.fragment.app.FragmentTransitionImpl.scheduleRemoveTargets(v1, v2, v3, v4, v5, v6, v7, v8);
        androidx.fragment.app.FragmentTransitionImpl.beginDelayedTransition(v0, v13, v12);
        v2 = v0;
        v3 = v13;
        v4 = v18;
        v5 = v10;
        v6 = v17;
        v7 = v27;
        androidx.fragment.app.FragmentTransitionImpl.setNameOverridesReordered(v2, v3, v4, v5, v6, v7);
        v1 = 0;
        v2 = v16;
        androidx.fragment.app.FragmentTransition.setViewVisibility(v2, v1);
        v1 = v18;
        androidx.fragment.app.FragmentTransitionImpl.swapSharedElementTargets(v0, v9, v1, v10);
        goto L_01b4;
        v12 = v6;
        v19 = v7;
        v22 = v8;
        v2 = v16;
        v1 = v18;
        return;
    }

    private static androidx.fragment.app.FragmentTransition$FragmentContainerTransition ensureContainer(androidx.fragment.app.FragmentTransition$FragmentContainerTransition p0, android.util.SparseArray p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v1 != null) goto L_0022;
        v0 = new androidx.fragment.app.FragmentTransition$FragmentContainerTransition();
        v0 = /* new androidx.fragment.app.FragmentTransition$FragmentContainerTransition(); */ androidx.fragment.app.FragmentTransition$FragmentContainerTransition.<init>(v0);
        v1 = v0;
        android.util.SparseArray.put(v2, v3, v1);
        return v1;
    }

    private static java.lang.String findKeyForValue(androidx.collection.ArrayMap p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v3);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003e;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v3, v1);
        v2 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v2);
        v2 = result;
        if (v2 == null) goto L_0038;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v3, v1);
        v2 = result;
        v2 = (java.lang.String) v0;
        return v2;
        v1 = v1 + 1;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    private static java.lang.Object getEnterTransition(androidx.fragment.app.FragmentTransitionImpl p0, androidx.fragment.app.Fragment p1, boolean p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v2 != null) goto L_0014;
        v0 = 0;
        return v0;
        if (v3 == null) goto L_0022;
        // virtual: androidx.fragment.app.Fragment.getReenterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getReenterTransition(v2);
        v0 = result;
        goto L_002a;
        // virtual: androidx.fragment.app.Fragment.getEnterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getEnterTransition(v2);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.cloneTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransitionImpl.cloneTransition(v1, v0);
        v0 = result;
        return v0;
    }

    private static java.lang.Object getExitTransition(androidx.fragment.app.FragmentTransitionImpl p0, androidx.fragment.app.Fragment p1, boolean p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v2 != null) goto L_0014;
        v0 = 0;
        return v0;
        if (v3 == null) goto L_0022;
        // virtual: androidx.fragment.app.Fragment.getReturnTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getReturnTransition(v2);
        v0 = result;
        goto L_002a;
        // virtual: androidx.fragment.app.Fragment.getExitTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getExitTransition(v2);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.cloneTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransitionImpl.cloneTransition(v1, v0);
        v0 = result;
        return v0;
    }

    static android.view.View getInEpicenterView(androidx.collection.ArrayMap p0, androidx.fragment.app.FragmentTransition$FragmentContainerTransition p1, java.lang.Object p2, boolean p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = v4.lastInTransaction; // androidx.fragment.app.BackStackRecord
        if (v5 == null) goto L_006c;
        if (v3 == null) goto L_006c;
        v1 = v0.mSharedElementSourceNames; // java.util.ArrayList
        if (v1 == null) goto L_006c;
        v1 = v0.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_006c;
        v1 = 0;
        if (v6 == null) goto L_004c;
        v2 = v0.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v1 = result;
        v1 = (java.lang.String) v0;
        goto L_005c;
        v2 = v0.mSharedElementTargetNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v1 = result;
        v1 = (java.lang.String) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v3, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        return v2;
        v1 = 0;
        return v1;
    }

    private static java.lang.Object getSharedElementTransition(androidx.fragment.app.FragmentTransitionImpl p0, androidx.fragment.app.Fragment p1, androidx.fragment.app.Fragment p2, boolean p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        if (v3 == null) goto L_0042;
        if (v4 != null) goto L_001a;
        goto L_0042;
        if (v5 == null) goto L_0028;
        // virtual: androidx.fragment.app.Fragment.getSharedElementReturnTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getSharedElementReturnTransition(v4);
        v0 = result;
        goto L_0030;
        // virtual: androidx.fragment.app.Fragment.getSharedElementEnterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getSharedElementEnterTransition(v3);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.cloneTransition -> java.lang.Object
        result = androidx.fragment.app.FragmentTransitionImpl.cloneTransition(v2, v0);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.wrapTransitionInSet -> java.lang.Object
        result = androidx.fragment.app.FragmentTransitionImpl.wrapTransitionInSet(v2, v0);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    private static java.lang.Object mergeTransitions(androidx.fragment.app.FragmentTransitionImpl p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, androidx.fragment.app.Fragment p4, boolean p5) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v0 = 1;
        if (v3 == null) goto L_003e;
        if (v4 == null) goto L_003e;
        if (v6 == null) goto L_003e;
        if (v7 == null) goto L_0034;
        // virtual: androidx.fragment.app.Fragment.getAllowReturnTransitionOverlap -> boolean
        result = androidx.fragment.app.Fragment.getAllowReturnTransitionOverlap(v6);
        v1 = result;
        goto L_003c;
        // virtual: androidx.fragment.app.Fragment.getAllowEnterTransitionOverlap -> boolean
        result = androidx.fragment.app.Fragment.getAllowEnterTransitionOverlap(v6);
        v1 = result;
        v0 = v1;
        if (v0 == null) goto L_004c;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.mergeTransitionsTogether -> java.lang.Object
        result = androidx.fragment.app.FragmentTransitionImpl.mergeTransitionsTogether(v2, v4, v3, v5);
        v1 = result;
        goto L_0054;
        // virtual: androidx.fragment.app.FragmentTransitionImpl.mergeTransitionsInSequence -> java.lang.Object
        result = androidx.fragment.app.FragmentTransitionImpl.mergeTransitionsInSequence(v2, v4, v3, v5);
        v1 = result;
        return v1;
    }

    private static void replaceHide(androidx.fragment.app.FragmentTransitionImpl p0, java.lang.Object p1, androidx.fragment.app.Fragment p2, java.util.ArrayList p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        if (v4 == null) goto L_005c;
        if (v3 == null) goto L_005c;
        v0 = v4.mAdded; // boolean
        if (v0 == null) goto L_005c;
        v0 = v4.mHidden; // boolean
        if (v0 == null) goto L_005c;
        v0 = v4.mHiddenChanged; // boolean
        if (v0 == null) goto L_005c;
        v0 = 1;
        androidx.fragment.app.Fragment.setHideReplaced(v4, v0);
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v4);
        v0 = result;
        androidx.fragment.app.FragmentTransitionImpl.scheduleHideFragmentView(v2, v3, v0, v5);
        v0 = v4.mContainer; // android.view.ViewGroup
        v1 = new androidx.fragment.app.FragmentTransition$1();
        v1 = /* new androidx.fragment.app.FragmentTransition$1(v5); */ androidx.fragment.app.FragmentTransition$1.<init>(v1, v5);
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v0, v1);
        return;
    }

    private static androidx.fragment.app.FragmentTransitionImpl resolveSupportImpl() {
        v0 = "androidx.transition.FragmentTransitionSupport";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v0);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v0, v2);
        v2 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v2, v1);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentTransitionImpl) v0;
        return v1;
        v0 = exception;
        v0 = 0;
        return v0;
    }

    private static void retainValues(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1) {
        v3 = p0;
        v4 = p1;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v3);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003c;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v3, v0);
        v1 = result;
        v1 = (java.lang.String) v0;
        // virtual: androidx.collection.ArrayMap.containsKey -> boolean
        result = androidx.collection.ArrayMap.containsKey(v4, v1);
        v2 = result;
        if (v2 != null) goto L_0036;
        // virtual: androidx.collection.ArrayMap.removeAt -> java.lang.Object
        result = androidx.collection.ArrayMap.removeAt(v3, v0);
        v0 = v0 + -1;
        goto L_0014;
        return;
    }

    private static void scheduleTargetChange(androidx.fragment.app.FragmentTransitionImpl p0, android.view.ViewGroup p1, androidx.fragment.app.Fragment p2, android.view.View p3, java.util.ArrayList p4, java.lang.Object p5, java.util.ArrayList p6, java.lang.Object p7, java.util.ArrayList p8) {
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        v14 = p4;
        v15 = p5;
        v16 = p6;
        v17 = p7;
        v18 = p8;
        v9 = new androidx.fragment.app.FragmentTransition$2();
        v0 = v9;
        v1 = v15;
        v2 = v10;
        v3 = v13;
        v4 = v12;
        v5 = v14;
        v6 = v16;
        v7 = v18;
        v8 = v17;
        androidx.fragment.app.FragmentTransition$2.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8);
        v0 = v11;
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v11, v9);
        return;
    }

    private static void setOutEpicenter(androidx.fragment.app.FragmentTransitionImpl p0, java.lang.Object p1, java.lang.Object p2, androidx.collection.ArrayMap p3, boolean p4, androidx.fragment.app.BackStackRecord p5) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v0 = v7.mSharedElementSourceNames; // java.util.ArrayList
        if (v0 == null) goto L_0076;
        v0 = v7.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0076;
        v0 = 0;
        if (v6 == null) goto L_0048;
        v1 = v7.mSharedElementTargetNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v0 = result;
        v0 = (java.lang.String) v0;
        goto L_0058;
        v1 = v7.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v0 = result;
        v0 = (java.lang.String) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v5, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        androidx.fragment.app.FragmentTransitionImpl.setEpicenter(v2, v3, v1);
        if (v4 == null) goto L_0076;
        androidx.fragment.app.FragmentTransitionImpl.setEpicenter(v2, v4, v1);
        return;
    }

    static void setViewVisibility(java.util.ArrayList p0, int p1) {
        v2 = p0;
        v3 = p1;
        if (v2 != null) goto L_000e;
        return;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0036;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        android.view.View.setVisibility(v1, v3);
        v0 = v0 + -1;
        goto L_001a;
        return;
    }

    static void startTransitions(androidx.fragment.app.FragmentManagerImpl p0, java.util.ArrayList p1, java.util.ArrayList p2, int p3, int p4, boolean p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v0 = v7.mCurState; // int
        v1 = 1;
        if (v0 >= v1) goto L_0024;
        return;
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v1 = v10;
        if (v1 >= v11) goto L_006c;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v1);
        v2 = result;
        v2 = (androidx.fragment.app.BackStackRecord) v0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v1);
        v3 = result;
        v3 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v3);
        v3 = result;
        if (v3 == null) goto L_0060;
        androidx.fragment.app.FragmentTransition.calculatePopFragments(v2, v0, v12);
        goto L_0066;
        androidx.fragment.app.FragmentTransition.calculateFragments(v2, v0, v12);
        v1 = v1 + 1;
        goto L_0030;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v1 = result;
        if (v1 == null) goto L_00d2;
        v1 = new android.view.View();
        v2 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v2);
        v2 = result;
        v1 = /* new android.view.View(v2); */ android.view.View.<init>(v1, v2);
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00d2;
        // virtual: android.util.SparseArray.keyAt -> int
        result = android.util.SparseArray.keyAt(v0, v3);
        v4 = result;
        // static: androidx.fragment.app.FragmentTransition.calculateNameOverrides -> androidx.collection.ArrayMap
        result = androidx.fragment.app.FragmentTransition.calculateNameOverrides(v4, v8, v9, v10, v11);
        v5 = result;
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v0, v3);
        v6 = result;
        v6 = (androidx.fragment.app.FragmentTransition$FragmentContainerTransition) v0;
        if (v12 == null) goto L_00c6;
        androidx.fragment.app.FragmentTransition.configureTransitionsReordered(v7, v4, v6, v1, v5);
        goto L_00cc;
        androidx.fragment.app.FragmentTransition.configureTransitionsOrdered(v7, v4, v6, v1, v5);
        v3 = v3 + 1;
        goto L_0098;
        return;
    }

    static boolean supportsTransition() {
        v0 = androidx.fragment.app.FragmentTransition.PLATFORM_IMPL; // static androidx.fragment.app.FragmentTransitionImpl
        if (v0 != null) goto L_0016;
        v0 = androidx.fragment.app.FragmentTransition.SUPPORT_IMPL; // static androidx.fragment.app.FragmentTransitionImpl
        if (v0 == null) goto L_0012;
        goto L_0016;
        v0 = 0;
        goto L_0018;
        v0 = 1;
        return v0;
    }

}
