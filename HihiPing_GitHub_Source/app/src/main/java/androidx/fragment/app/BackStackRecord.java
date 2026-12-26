package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/BackStackRecord;
final class BackStackRecord extends androidx.fragment.app.FragmentTransaction implements androidx.fragment.app.FragmentManager$BackStackEntry, androidx.fragment.app.FragmentManagerImpl$OpGenerator {

    // --- Static Fields ---
    static final int OP_ADD;
    static final int OP_ATTACH;
    static final int OP_DETACH;
    static final int OP_HIDE;
    static final int OP_NULL;
    static final int OP_REMOVE;
    static final int OP_REPLACE;
    static final int OP_SET_PRIMARY_NAV;
    static final int OP_SHOW;
    static final int OP_UNSET_PRIMARY_NAV;
    static java.lang.String TAG;

    // --- Instance Fields ---
     boolean mAddToBackStack;
     boolean mAllowAddToBackStack;
     int mBreadCrumbShortTitleRes;
     java.lang.CharSequence mBreadCrumbShortTitleText;
     int mBreadCrumbTitleRes;
     java.lang.CharSequence mBreadCrumbTitleText;
     java.util.ArrayList mCommitRunnables;
     boolean mCommitted;
     int mEnterAnim;
     int mExitAnim;
     int mIndex;
    final androidx.fragment.app.FragmentManagerImpl mManager;
     java.lang.String mName;
     java.util.ArrayList mOps;
     int mPopEnterAnim;
     int mPopExitAnim;
     boolean mReorderingAllowed;
     java.util.ArrayList mSharedElementSourceNames;
     java.util.ArrayList mSharedElementTargetNames;
     int mTransition;
     int mTransitionStyle;

    static {
        v0 = "FragmentManager";
        androidx.fragment.app.BackStackRecord.TAG = v0; // static java.lang.String
        return;
    }

    public void BackStackRecord(androidx.fragment.app.FragmentManagerImpl p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.fragment.app.FragmentTransaction(); */ androidx.fragment.app.FragmentTransaction.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mOps = v0; // java.util.ArrayList
        v0 = 1;
        v1.mAllowAddToBackStack = v0; // boolean
        v0 = -1;
        v1.mIndex = v0; // int
        v0 = 0;
        v1.mReorderingAllowed = v0; // boolean
        v1.mManager = v2; // androidx.fragment.app.FragmentManagerImpl
        return;
    }

    private void doAddOp(int p0, androidx.fragment.app.Fragment p1, java.lang.String p2, int p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v9);
        v0 = result;
        // virtual: java.lang.Class.getModifiers -> int
        result = java.lang.Class.getModifiers(v0);
        v1 = result;
        // virtual: java.lang.Class.isAnonymousClass -> boolean
        result = java.lang.Class.isAnonymousClass(v0);
        v2 = result;
        if (v2 != null) goto L_01a8;
        // static: java.lang.reflect.Modifier.isPublic -> boolean
        result = java.lang.reflect.Modifier.isPublic(v1);
        v2 = result;
        if (v2 == null) goto L_01a8;
        // virtual: java.lang.Class.isMemberClass -> boolean
        result = java.lang.Class.isMemberClass(v0);
        v2 = result;
        if (v2 == null) goto L_0054;
        // static: java.lang.reflect.Modifier.isStatic -> boolean
        result = java.lang.reflect.Modifier.isStatic(v1);
        v2 = result;
        if (v2 == null) goto L_01a8;
        v2 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        v9.mFragmentManager = v2; // androidx.fragment.app.FragmentManagerImpl
        v2 = " now ";
        v3 = ": was ";
        if (v10 == null) goto L_00d6;
        v4 = v9.mTag; // java.lang.String
        if (v4 == null) goto L_00d2;
        v4 = v9.mTag; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v4);
        v4 = result;
        if (v4 == null) goto L_0086;
        goto L_00d2;
        v4 = new java.lang.IllegalStateException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Can't change tag of fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v3 = v9.mTag; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v2 = result;
        v4 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v4, v2);
        throw v4;
        v9.mTag = v10; // java.lang.String
        if (v8 == null) goto L_0196;
        v4 = -1;
        if (v8 == v4) goto L_0148;
        v4 = v9.mFragmentId; // int
        if (v4 == null) goto L_013e;
        v4 = v9.mFragmentId; // int
        if (v4 != v8) goto L_00f2;
        goto L_013e;
        v4 = new java.lang.IllegalStateException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Can't change container ID of fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v3 = v9.mFragmentId; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v2 = result;
        v4 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v4, v2);
        throw v4;
        v9.mFragmentId = v8; // int
        v9.mContainerId = v8; // int
        goto L_0196;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Can't add fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v9);
        v4 = " with tag ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v10);
        v4 = " to container view with no id";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v2 = new androidx.fragment.app.BackStackRecord$Op();
        v2 = /* new androidx.fragment.app.BackStackRecord$Op(v11, v9); */ androidx.fragment.app.BackStackRecord$Op.<init>(v2, v11, v9);
        androidx.fragment.app.BackStackRecord.addOp(v7, v2);
        return;
        v2 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.Class.getCanonicalName -> java.lang.String
        result = java.lang.Class.getCanonicalName(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " must be a public static class to be  properly recreated from";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " instance state.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v2, v3);
        throw v2;
    }

    private static boolean isFragmentPostponed(androidx.fragment.app.BackStackRecord$Op p0) {
        v2 = p0;
        v0 = v2.fragment; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_003c;
        v1 = v0.mAdded; // boolean
        if (v1 == null) goto L_003c;
        v1 = v0.mView; // android.view.View
        if (v1 == null) goto L_003c;
        v1 = v0.mDetached; // boolean
        if (v1 != null) goto L_003c;
        v1 = v0.mHidden; // boolean
        if (v1 != null) goto L_003c;
        // virtual: androidx.fragment.app.Fragment.isPostponed -> boolean
        result = androidx.fragment.app.Fragment.isPostponed(v0);
        v1 = result;
        if (v1 == null) goto L_003c;
        v1 = 1;
        goto L_003e;
        v1 = 0;
        return v1;
    }

    public void method_25529() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = 1;
        androidx.fragment.app.BackStackRecord.doAddOp(v2, v3, v4, v0, v1);
        return v2;
    }

    public void method_25530() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 1;
        androidx.fragment.app.BackStackRecord.doAddOp(v1, v2, v3, v4, v0);
        return v1;
    }

    public void method_25531() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = 1;
        androidx.fragment.app.BackStackRecord.doAddOp(v2, v0, v3, v4, v1);
        return v2;
    }

     void method_25532() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        v0 = v1.mEnterAnim; // int
        v2.enterAnim = v0; // int
        v0 = v1.mExitAnim; // int
        v2.exitAnim = v0; // int
        v0 = v1.mPopEnterAnim; // int
        v2.popEnterAnim = v0; // int
        v0 = v1.mPopExitAnim; // int
        v2.popExitAnim = v0; // int
        return;
    }

    public void method_25533() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // static: androidx.fragment.app.FragmentTransition.supportsTransition -> boolean
        result = androidx.fragment.app.FragmentTransition.supportsTransition();
        v0 = result;
        if (v0 == null) goto L_010a;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v5);
        v0 = result;
        if (v0 == null) goto L_00f8;
        v1 = v4.mSharedElementSourceNames; // java.util.ArrayList
        if (v1 != null) goto L_004a;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v4.mSharedElementSourceNames = v1; // java.util.ArrayList
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v4.mSharedElementTargetNames = v1; // java.util.ArrayList
        goto L_006a;
        v1 = v4.mSharedElementTargetNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v6);
        v1 = result;
        if (v1 != null) goto L_00bc;
        v1 = v4.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v0);
        v1 = result;
        if (v1 != null) goto L_0080;
        v1 = v4.mSharedElementSourceNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v0);
        v1 = v4.mSharedElementTargetNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v6);
        goto L_010a;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "A shared element with the source name '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        v3 = " has already been added to the transaction.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "A shared element with the target name '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        v3 = "' has already been added to the transaction.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "Unique transitionNames are required for all sharedElements";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        return v4;
    }

    public void method_25534() {
        v2 = this;
        v3 = v8;
        v0 = v2.mAllowAddToBackStack; // boolean
        if (v0 == null) goto L_001c;
        v0 = 1;
        v2.mAddToBackStack = v0; // boolean
        v2.mName = v3; // java.lang.String
        return v2;
        v0 = new java.lang.IllegalStateException();
        v1 = "This FragmentTransaction is not allowed to be added to the back stack.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25535() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.BackStackRecord$Op();
        v1 = 7;
        v0 = /* new androidx.fragment.app.BackStackRecord$Op(v1, v3); */ androidx.fragment.app.BackStackRecord$Op.<init>(v0, v1, v3);
        androidx.fragment.app.BackStackRecord.addOp(v2, v0);
        return v2;
    }

     void method_25536() {
        v6 = this;
        v7 = v12;
        v0 = v6.mAddToBackStack; // boolean
        if (v0 != null) goto L_0012;
        return;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        v1 = "FragmentManager";
        if (v0 == null) goto L_005c;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v2 = "Bump nesting in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        v2 = " by ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        v0 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v2 = 0;
        if (v2 >= v0) goto L_00ea;
        v3 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v4 = v3.fragment; // androidx.fragment.app.Fragment
        if (v4 == null) goto L_00e4;
        v4 = v3.fragment; // androidx.fragment.app.Fragment
        v5 = v4.mBackStackNesting; // int
        v5 += v7;
        v4.mBackStackNesting = v5; // int
        v4 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v4 == null) goto L_00e4;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Bump nesting of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v3.fragment; // androidx.fragment.app.Fragment
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = " to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v3.fragment; // androidx.fragment.app.Fragment
        v5 = v5.mBackStackNesting; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v4);
        v2 = v2 + 1;
        goto L_006a;
        return;
    }

    public void method_25537() {
        v1 = this;
        v0 = 0;
        // virtual: androidx.fragment.app.BackStackRecord.commitInternal -> int
        result = androidx.fragment.app.BackStackRecord.commitInternal(v1, v0);
        v0 = result;
        return v0;
    }

    public void method_25538() {
        v1 = this;
        v0 = 1;
        // virtual: androidx.fragment.app.BackStackRecord.commitInternal -> int
        result = androidx.fragment.app.BackStackRecord.commitInternal(v1, v0);
        v0 = result;
        return v0;
    }

     void method_25539() {
        v4 = this;
        v5 = v10;
        v0 = v4.mCommitted; // boolean
        if (v0 != null) goto L_00a6;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0070;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Commit: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        v0 = new androidx.core.util.LogWriter();
        v0 = /* new androidx.core.util.LogWriter(v1); */ androidx.core.util.LogWriter.<init>(v0, v1);
        v1 = new java.io.PrintWriter();
        v1 = /* new java.io.PrintWriter(v0); */ java.io.PrintWriter.<init>(v1, v0);
        v2 = "  ";
        v3 = 0;
        androidx.fragment.app.BackStackRecord.dump(v4, v2, v3, v1, v3);
        java.io.PrintWriter.close(v1);
        v0 = 1;
        v4.mCommitted = v0; // boolean
        v0 = v4.mAddToBackStack; // boolean
        if (v0 == null) goto L_0090;
        v0 = v4.mManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.allocBackStackIndex -> int
        result = androidx.fragment.app.FragmentManagerImpl.allocBackStackIndex(v0, v4);
        v0 = result;
        v4.mIndex = v0; // int
        goto L_0096;
        v0 = -1;
        v4.mIndex = v0; // int
        v0 = v4.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.enqueueAction(v0, v4, v5);
        v0 = v4.mIndex; // int
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "commit already called";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25540() {
        v2 = this;
        // virtual: androidx.fragment.app.BackStackRecord.disallowAddToBackStack -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.BackStackRecord.disallowAddToBackStack(v2);
        v0 = v2.mManager; // androidx.fragment.app.FragmentManagerImpl
        v1 = 0;
        androidx.fragment.app.FragmentManagerImpl.execSingleAction(v0, v2, v1);
        return;
    }

    public void method_25541() {
        v2 = this;
        // virtual: androidx.fragment.app.BackStackRecord.disallowAddToBackStack -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.BackStackRecord.disallowAddToBackStack(v2);
        v0 = v2.mManager; // androidx.fragment.app.FragmentManagerImpl
        v1 = 1;
        androidx.fragment.app.FragmentManagerImpl.execSingleAction(v0, v2, v1);
        return;
    }

    public void method_25542() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.BackStackRecord$Op();
        v1 = 6;
        v0 = /* new androidx.fragment.app.BackStackRecord$Op(v1, v3); */ androidx.fragment.app.BackStackRecord$Op.<init>(v0, v1, v3);
        androidx.fragment.app.BackStackRecord.addOp(v2, v0);
        return v2;
    }

    public void method_25543() {
        v2 = this;
        v0 = v2.mAddToBackStack; // boolean
        if (v0 != null) goto L_0014;
        v0 = 0;
        v2.mAllowAddToBackStack = v0; // boolean
        return v2;
        v0 = new java.lang.IllegalStateException();
        v1 = "This transaction is already being added to the back stack";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25545() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = 1;
        androidx.fragment.app.BackStackRecord.dump(v1, v2, v4, v0);
        return;
    }

    public void method_25546() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        if (v9 == null) goto L_01de;
        java.io.PrintWriter.print(v8, v7);
        v0 = "mName=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mName; // java.lang.String
        java.io.PrintWriter.print(v8, v0);
        v0 = " mIndex=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mIndex; // int
        java.io.PrintWriter.print(v8, v0);
        v0 = " mCommitted=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mCommitted; // boolean
        java.io.PrintWriter.println(v8, v0);
        v0 = v6.mTransition; // int
        if (v0 == null) goto L_00a6;
        java.io.PrintWriter.print(v8, v7);
        v0 = "mTransition=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mTransition; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v8, v0);
        v0 = " mTransitionStyle=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mTransitionStyle; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.println(v8, v0);
        v0 = v6.mEnterAnim; // int
        if (v0 != null) goto L_00b6;
        v0 = v6.mExitAnim; // int
        if (v0 == null) goto L_00f8;
        java.io.PrintWriter.print(v8, v7);
        v0 = "mEnterAnim=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mEnterAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v8, v0);
        v0 = " mExitAnim=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mExitAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.println(v8, v0);
        v0 = v6.mPopEnterAnim; // int
        if (v0 != null) goto L_0108;
        v0 = v6.mPopExitAnim; // int
        if (v0 == null) goto L_014a;
        java.io.PrintWriter.print(v8, v7);
        v0 = "mPopEnterAnim=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mPopEnterAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v8, v0);
        v0 = " mPopExitAnim=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mPopExitAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.println(v8, v0);
        v0 = v6.mBreadCrumbTitleRes; // int
        if (v0 != null) goto L_015a;
        v0 = v6.mBreadCrumbTitleText; // java.lang.CharSequence
        if (v0 == null) goto L_0194;
        java.io.PrintWriter.print(v8, v7);
        v0 = "mBreadCrumbTitleRes=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mBreadCrumbTitleRes; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v8, v0);
        v0 = " mBreadCrumbTitleText=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mBreadCrumbTitleText; // java.lang.CharSequence
        java.io.PrintWriter.println(v8, v0);
        v0 = v6.mBreadCrumbShortTitleRes; // int
        if (v0 != null) goto L_01a4;
        v0 = v6.mBreadCrumbShortTitleText; // java.lang.CharSequence
        if (v0 == null) goto L_01de;
        java.io.PrintWriter.print(v8, v7);
        v0 = "mBreadCrumbShortTitleRes=#";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mBreadCrumbShortTitleRes; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v8, v0);
        v0 = " mBreadCrumbShortTitleText=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v6.mBreadCrumbShortTitleText; // java.lang.CharSequence
        java.io.PrintWriter.println(v8, v0);
        v0 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_03ba;
        java.io.PrintWriter.print(v8, v7);
        v0 = "Operations:";
        java.io.PrintWriter.println(v8, v0);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v7);
        v1 = "    ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_03ba;
        v3 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v4 = v3.cmd; // int
        switch (v4) { /* packed/sparse-switch */ }
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "cmd=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v3.cmd; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        goto L_02ca;
        v4 = "UNSET_PRIMARY_NAV";
        goto L_02ca;
        v4 = "SET_PRIMARY_NAV";
        goto L_02ca;
        v4 = "ATTACH";
        goto L_02ca;
        v4 = "DETACH";
        goto L_02ca;
        v4 = "SHOW";
        goto L_02ca;
        v4 = "HIDE";
        goto L_02ca;
        v4 = "REMOVE";
        goto L_02ca;
        v4 = "REPLACE";
        goto L_02ca;
        v4 = "ADD";
        goto L_02ca;
        v4 = "NULL";
        java.io.PrintWriter.print(v8, v7);
        v5 = "  Op #";
        java.io.PrintWriter.print(v8, v5);
        java.io.PrintWriter.print(v8, v2);
        v5 = ": ";
        java.io.PrintWriter.print(v8, v5);
        java.io.PrintWriter.print(v8, v4);
        v5 = " ";
        java.io.PrintWriter.print(v8, v5);
        v5 = v3.fragment; // androidx.fragment.app.Fragment
        java.io.PrintWriter.println(v8, v5);
        if (v9 == null) goto L_03b2;
        v5 = v3.enterAnim; // int
        if (v5 != null) goto L_031e;
        v5 = v3.exitAnim; // int
        if (v5 == null) goto L_0360;
        java.io.PrintWriter.print(v8, v7);
        v5 = "enterAnim=#";
        java.io.PrintWriter.print(v8, v5);
        v5 = v3.enterAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v5);
        v5 = result;
        java.io.PrintWriter.print(v8, v5);
        v5 = " exitAnim=#";
        java.io.PrintWriter.print(v8, v5);
        v5 = v3.exitAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v5);
        v5 = result;
        java.io.PrintWriter.println(v8, v5);
        v5 = v3.popEnterAnim; // int
        if (v5 != null) goto L_0370;
        v5 = v3.popExitAnim; // int
        if (v5 == null) goto L_03b2;
        java.io.PrintWriter.print(v8, v7);
        v5 = "popEnterAnim=#";
        java.io.PrintWriter.print(v8, v5);
        v5 = v3.popEnterAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v5);
        v5 = result;
        java.io.PrintWriter.print(v8, v5);
        v5 = " popExitAnim=#";
        java.io.PrintWriter.print(v8, v5);
        v5 = v3.popExitAnim; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v5);
        v5 = result;
        java.io.PrintWriter.println(v8, v5);
        v2 = v2 + 1;
        goto L_0232;
        return;
        v0 = result;
        if (v0 <= 0) goto L_03c4;
        if (v0 != null) goto L_03c8;
        if (v0 >= v0) goto L_03cc;
        v0 = cmp-long(v0, v0);
        v0 = cmpl-float(v0, v0);
        goto L_03d8;
        // filled-new-array/range byte()
        synchronized (v0) {
        v0 = 0L;
    }

     void method_25547() {
        v7 = this;
        v0 = v7.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v1 >= v0) goto L_0142;
        v3 = v7.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v4 = v3.fragment; // androidx.fragment.app.Fragment
        if (v4 == null) goto L_003e;
        v5 = v7.mTransition; // int
        v6 = v7.mTransitionStyle; // int
        androidx.fragment.app.Fragment.setNextTransition(v4, v5, v6);
        v5 = v3.cmd; // int
        switch (v5) { /* packed/sparse-switch */ }
        v2 = new java.lang.IllegalArgumentException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Unknown cmd: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = v3.cmd; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v2 = /* new java.lang.IllegalArgumentException(v5); */ java.lang.IllegalArgumentException.<init>(v2, v5);
        throw v2;
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        v6 = 0;
        androidx.fragment.app.FragmentManagerImpl.setPrimaryNavigationFragment(v5, v6);
        goto L_011c;
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.setPrimaryNavigationFragment(v5, v4);
        goto L_011c;
        v5 = v3.enterAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v4, v5);
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.attachFragment(v5, v4);
        goto L_011c;
        v5 = v3.exitAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v4, v5);
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.detachFragment(v5, v4);
        goto L_011c;
        v5 = v3.enterAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v4, v5);
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.showFragment(v5, v4);
        goto L_011c;
        v5 = v3.exitAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v4, v5);
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.hideFragment(v5, v4);
        goto L_011c;
        v5 = v3.exitAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v4, v5);
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.removeFragment(v5, v4);
        goto L_011c;
        v5 = v3.enterAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v4, v5);
        v5 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        v6 = 0;
        androidx.fragment.app.FragmentManagerImpl.addFragment(v5, v4, v6);
        v5 = v7.mReorderingAllowed; // boolean
        if (v5 != null) goto L_013a;
        v5 = v3.cmd; // int
        if (v5 == v2) goto L_013a;
        if (v4 == null) goto L_013a;
        v2 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.moveFragmentToExpectedState(v2, v4);
        v1 = v1 + 1;
        goto L_0012;
        v1 = v7.mReorderingAllowed; // boolean
        if (v1 != null) goto L_0158;
        v1 = v7.mManager; // androidx.fragment.app.FragmentManagerImpl
        v3 = v1.mCurState; // int
        androidx.fragment.app.FragmentManagerImpl.moveToState(v1, v3, v2);
        return;
        v1 = v0;
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0 = v86;
        v0[v0] = v0;
        // op_0x40
        if (v0 >= v0) goto L_0178;
        goto L_48017c;
        synchronized (v0) {
    }

     void method_25548() {
        v6 = this;
        v7 = v12;
        v0 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 1;
        v0 -= v1;
        if (v0 < 0) goto L_0150;
        v2 = v6.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v3 = v2.fragment; // androidx.fragment.app.Fragment
        if (v3 == null) goto L_004a;
        v4 = v6.mTransition; // int
        // static: androidx.fragment.app.FragmentManagerImpl.reverseTransit -> int
        result = androidx.fragment.app.FragmentManagerImpl.reverseTransit(v4);
        v4 = result;
        v5 = v6.mTransitionStyle; // int
        androidx.fragment.app.Fragment.setNextTransition(v3, v4, v5);
        v4 = v2.cmd; // int
        switch (v4) { /* packed/sparse-switch */ }
        v1 = new java.lang.IllegalArgumentException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Unknown cmd: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v2.cmd; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v1 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v1, v4);
        throw v1;
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.setPrimaryNavigationFragment(v4, v3);
        goto L_0128;
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        v5 = 0;
        androidx.fragment.app.FragmentManagerImpl.setPrimaryNavigationFragment(v4, v5);
        goto L_0128;
        v4 = v2.popExitAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v3, v4);
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.detachFragment(v4, v3);
        goto L_0128;
        v4 = v2.popEnterAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v3, v4);
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.attachFragment(v4, v3);
        goto L_0128;
        v4 = v2.popExitAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v3, v4);
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.hideFragment(v4, v3);
        goto L_0128;
        v4 = v2.popEnterAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v3, v4);
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.showFragment(v4, v3);
        goto L_0128;
        v4 = v2.popEnterAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v3, v4);
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        v5 = 0;
        androidx.fragment.app.FragmentManagerImpl.addFragment(v4, v3, v5);
        goto L_0128;
        v4 = v2.popExitAnim; // int
        androidx.fragment.app.Fragment.setNextAnim(v3, v4);
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.removeFragment(v4, v3);
        v4 = v6.mReorderingAllowed; // boolean
        if (v4 != null) goto L_0148;
        v4 = v2.cmd; // int
        v5 = 3;
        if (v4 == v5) goto L_0148;
        if (v3 == null) goto L_0148;
        v4 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.moveFragmentToExpectedState(v4, v3);
        v0 = v0 + -1;
        goto L_0018;
        v0 = v6.mReorderingAllowed; // boolean
        if (v0 != null) goto L_016a;
        if (v7 == null) goto L_016a;
        v0 = v6.mManager; // androidx.fragment.app.FragmentManagerImpl
        v2 = v0.mCurState; // int
        androidx.fragment.app.FragmentManagerImpl.moveToState(v0, v2, v1);
        return;
        v1 = v0;
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0 = v86;
        v0[v0] = v0;
        // op_0x40
        if (v0 >= v0) goto L_0188;
        goto L_46018c;
        synchronized (v0) {
    }

     void method_25549() {
        v11 = this;
        v12 = v18;
        v13 = v19;
        v0 = 0;
        v1 = v11.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_015c;
        v1 = v11.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v2 = v1.cmd; // int
        v3 = 9;
        v4 = 1;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_0156;
        v2 = v11.mOps; // java.util.ArrayList
        v5 = new androidx.fragment.app.BackStackRecord$Op();
        v5 = /* new androidx.fragment.app.BackStackRecord$Op(v3, v13); */ androidx.fragment.app.BackStackRecord$Op.<init>(v5, v3, v13);
        java.util.ArrayList.add(v2, v0, v5);
        v0 = v0 + 1;
        v13 = v1.fragment; // androidx.fragment.app.Fragment
        goto L_0156;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v12, v2);
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        if (v2 != v13) goto L_0156;
        v2 = v11.mOps; // java.util.ArrayList
        v5 = new androidx.fragment.app.BackStackRecord$Op();
        v6 = v1.fragment; // androidx.fragment.app.Fragment
        v5 = /* new androidx.fragment.app.BackStackRecord$Op(v3, v6); */ androidx.fragment.app.BackStackRecord$Op.<init>(v5, v3, v6);
        java.util.ArrayList.add(v2, v0, v5);
        v0 = v0 + 1;
        v13 = 0;
        goto L_0156;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        v5 = v2.mContainerId; // int
        v6 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v12);
        v7 = result;
        v7 -= v4;
        if (v7 < 0) goto L_012a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v7);
        v8 = result;
        v8 = (androidx.fragment.app.Fragment) v0;
        v9 = v8.mContainerId; // int
        if (v9 != v5) goto L_0124;
        if (v8 != v2) goto L_00c8;
        v6 = 1;
        goto L_0124;
        if (v8 != v13) goto L_00e6;
        v9 = v11.mOps; // java.util.ArrayList
        v10 = new androidx.fragment.app.BackStackRecord$Op();
        v10 = /* new androidx.fragment.app.BackStackRecord$Op(v3, v8); */ androidx.fragment.app.BackStackRecord$Op.<init>(v10, v3, v8);
        java.util.ArrayList.add(v9, v0, v10);
        v0 = v0 + 1;
        v13 = 0;
        v9 = new androidx.fragment.app.BackStackRecord$Op();
        v10 = 3;
        v9 = /* new androidx.fragment.app.BackStackRecord$Op(v10, v8); */ androidx.fragment.app.BackStackRecord$Op.<init>(v9, v10, v8);
        v10 = v1.enterAnim; // int
        v9.enterAnim = v10; // int
        v10 = v1.popEnterAnim; // int
        v9.popEnterAnim = v10; // int
        v10 = v1.exitAnim; // int
        v9.exitAnim = v10; // int
        v10 = v1.popExitAnim; // int
        v9.popExitAnim = v10; // int
        v10 = v11.mOps; // java.util.ArrayList
        java.util.ArrayList.add(v10, v0, v9);
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v12, v8);
        v0 += v4;
        v7 = v7 + -1;
        goto L_00a8;
        if (v6 == null) goto L_013e;
        v3 = v11.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v3, v0);
        v0 = v0 + -1;
        goto L_0148;
        v1.cmd = v4; // int
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v12, v2);
        goto L_0156;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v12, v2);
        v0 += v4;
        goto L_000e;
        return v13;
        v0 = v1;
        v0 = (double) v0;
        v0 = cmpg-float(v0, v0);
        v0 = 0.0f; // 0x00000000
        v0 = v3;
        v0 = 0.0f; // 0x00000000
        v0 = (double) v0;
        v0 = v0;
    }

    public void method_25550() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0044;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Run: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v2);
        v0 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v0);
        v0 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v0);
        v0 = v2.mAddToBackStack; // boolean
        if (v0 == null) goto L_006c;
        v0 = v2.mManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.addBackStackState(v0, v2);
        v0 = 1;
        return v0;
    }

    public void method_25551() {
        v2 = this;
        v0 = v2.mBreadCrumbShortTitleRes; // int
        if (v0 == null) goto L_002a;
        v0 = v2.mManager; // androidx.fragment.app.FragmentManagerImpl
        v0 = v0.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v0);
        v0 = result;
        v1 = v2.mBreadCrumbShortTitleRes; // int
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v1);
        v0 = result;
        return v0;
        v0 = v2.mBreadCrumbShortTitleText; // java.lang.CharSequence
        return v0;
    }

    public void method_25552() {
        v1 = this;
        v0 = v1.mBreadCrumbShortTitleRes; // int
        return v0;
    }

    public void method_25553() {
        v2 = this;
        v0 = v2.mBreadCrumbTitleRes; // int
        if (v0 == null) goto L_002a;
        v0 = v2.mManager; // androidx.fragment.app.FragmentManagerImpl
        v0 = v0.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v0);
        v0 = result;
        v1 = v2.mBreadCrumbTitleRes; // int
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v1);
        v0 = result;
        return v0;
        v0 = v2.mBreadCrumbTitleText; // java.lang.CharSequence
        return v0;
    }

    public void method_25554() {
        v1 = this;
        v0 = v1.mBreadCrumbTitleRes; // int
        return v0;
    }

    public void method_25555() {
        v1 = this;
        v0 = v1.mIndex; // int
        return v0;
    }

    public void method_25556() {
        v1 = this;
        v0 = v1.mName; // java.lang.String
        return v0;
    }

    public void method_25557() {
        v1 = this;
        v0 = v1.mTransition; // int
        return v0;
    }

    public void method_25558() {
        v1 = this;
        v0 = v1.mTransitionStyle; // int
        return v0;
    }

    public void method_25559() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.BackStackRecord$Op();
        v1 = 4;
        v0 = /* new androidx.fragment.app.BackStackRecord$Op(v1, v3); */ androidx.fragment.app.BackStackRecord$Op.<init>(v0, v1, v3);
        androidx.fragment.app.BackStackRecord.addOp(v2, v0);
        return v2;
    }

     void method_25560() {
        v5 = this;
        v6 = v11;
        v0 = v5.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v1 >= v0) goto L_004e;
        v3 = v5.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v4 = v3.fragment; // androidx.fragment.app.Fragment
        if (v4 == null) goto L_003c;
        v2 = v3.fragment; // androidx.fragment.app.Fragment
        v2 = v2.mContainerId; // int
        if (v2 == null) goto L_0048;
        if (v2 != v6) goto L_0048;
        v4 = 1;
        return v4;
        v1 = v1 + 1;
        goto L_0016;
        return v2;
    }

     void method_25561() {
        v12 = this;
        v13 = v20;
        v14 = v21;
        v15 = v22;
        v0 = 0;
        if (v15 != v14) goto L_0018;
        return v0;
        v1 = v12.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = -1;
        v3 = 0;
        if (v3 >= v1) goto L_00bc;
        v4 = v12.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v5 = v4.fragment; // androidx.fragment.app.Fragment
        if (v5 == null) goto L_004e;
        v5 = v4.fragment; // androidx.fragment.app.Fragment
        v5 = v5.mContainerId; // int
        goto L_0050;
        v5 = 0;
        if (v5 == null) goto L_00b6;
        if (v5 == v2) goto L_00b6;
        v2 = v5;
        v6 = v14;
        if (v6 >= v15) goto L_00b6;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v13, v6);
        v7 = result;
        v7 = (androidx.fragment.app.BackStackRecord) v0;
        v8 = v7.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v8 = result;
        v9 = 0;
        if (v9 >= v8) goto L_00b0;
        v10 = v7.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v10, v9);
        v10 = result;
        v10 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v11 = v10.fragment; // androidx.fragment.app.Fragment
        if (v11 == null) goto L_00a0;
        v11 = v10.fragment; // androidx.fragment.app.Fragment
        v11 = v11.mContainerId; // int
        goto L_00a2;
        v11 = 0;
        if (v11 != v5) goto L_00aa;
        v0 = 1;
        return v0;
        v9 = v9 + 1;
        goto L_007a;
        v6 = v6 + 1;
        goto L_005c;
        v3 = v3 + 1;
        goto L_0028;
        return v0;
    }

    public void method_25562() {
        v1 = this;
        v0 = v1.mAllowAddToBackStack; // boolean
        return v0;
    }

    public void method_25563() {
        v1 = this;
        v0 = v1.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        return v0;
    }

     void method_25565() {
        v3 = this;
        v0 = 0;
        v1 = v3.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003c;
        v1 = v3.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.BackStackRecord$Op) v0;
        // static: androidx.fragment.app.BackStackRecord.isFragmentPostponed -> boolean
        result = androidx.fragment.app.BackStackRecord.isFragmentPostponed(v1);
        v2 = result;
        if (v2 == null) goto L_0036;
        v2 = 1;
        return v2;
        v0 = v0 + 1;
        goto L_0006;
        v0 = 0;
        return v0;
    }

    public void method_25566() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.BackStackRecord$Op();
        v1 = 3;
        v0 = /* new androidx.fragment.app.BackStackRecord$Op(v1, v3); */ androidx.fragment.app.BackStackRecord$Op.<init>(v0, v1, v3);
        androidx.fragment.app.BackStackRecord.addOp(v2, v0);
        return v2;
    }

    public void method_25567() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        // virtual: androidx.fragment.app.BackStackRecord.replace -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.BackStackRecord.replace(v1, v2, v3, v0);
        v0 = result;
        return v0;
    }

    public void method_25568() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v3 == null) goto L_001e;
        v0 = 2;
        androidx.fragment.app.BackStackRecord.doAddOp(v2, v3, v4, v5, v0);
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Must use non-zero containerViewId";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_25569() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0034;
        // virtual: androidx.fragment.app.BackStackRecord.disallowAddToBackStack -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.BackStackRecord.disallowAddToBackStack(v2);
        v0 = v2.mCommitRunnables; // java.util.ArrayList
        if (v0 != null) goto L_0028;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mCommitRunnables = v0; // java.util.ArrayList
        v0 = v2.mCommitRunnables; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "runnable cannot be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_25570() {
        v3 = this;
        v0 = v3.mCommitRunnables; // java.util.ArrayList
        if (v0 == null) goto L_003c;
        v1 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v1 >= v0) goto L_0036;
        v2 = v3.mCommitRunnables; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (java.lang.Runnable) v0;
        java.lang.Runnable.run(v2);
        v1 = v1 + 1;
        goto L_0016;
        v0 = 0;
        v3.mCommitRunnables = v0; // java.util.ArrayList
        return;
    }

    public void method_25571() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.fragment.app.BackStackRecord.setReorderingAllowed -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.BackStackRecord.setReorderingAllowed(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_25572() {
        v1 = this;
        v2 = v7;
        v1.mBreadCrumbShortTitleRes = v2; // int
        v0 = 0;
        v1.mBreadCrumbShortTitleText = v0; // java.lang.CharSequence
        return v1;
    }

    public void method_25573() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        v1.mBreadCrumbShortTitleRes = v0; // int
        v1.mBreadCrumbShortTitleText = v2; // java.lang.CharSequence
        return v1;
    }

    public void method_25574() {
        v1 = this;
        v2 = v7;
        v1.mBreadCrumbTitleRes = v2; // int
        v0 = 0;
        v1.mBreadCrumbTitleText = v0; // java.lang.CharSequence
        return v1;
    }

    public void method_25575() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        v1.mBreadCrumbTitleRes = v0; // int
        v1.mBreadCrumbTitleText = v2; // java.lang.CharSequence
        return v1;
    }

    public void method_25576() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        // virtual: androidx.fragment.app.BackStackRecord.setCustomAnimations -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.BackStackRecord.setCustomAnimations(v1, v2, v3, v0, v0);
        v0 = result;
        return v0;
    }

    public void method_25577() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.mEnterAnim = v1; // int
        v0.mExitAnim = v2; // int
        v0.mPopEnterAnim = v3; // int
        v0.mPopExitAnim = v4; // int
        return v0;
    }

     void method_25578() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0046;
        v1 = v3.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.BackStackRecord$Op) v0;
        // static: androidx.fragment.app.BackStackRecord.isFragmentPostponed -> boolean
        result = androidx.fragment.app.BackStackRecord.isFragmentPostponed(v1);
        v2 = result;
        if (v2 == null) goto L_0040;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        androidx.fragment.app.Fragment.setOnStartEnterTransitionListener(v2, v4);
        v0 = v0 + 1;
        goto L_000a;
        return;
    }

    public void method_25579() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.BackStackRecord$Op();
        v1 = 8;
        v0 = /* new androidx.fragment.app.BackStackRecord$Op(v1, v3); */ androidx.fragment.app.BackStackRecord$Op.<init>(v0, v1, v3);
        androidx.fragment.app.BackStackRecord.addOp(v2, v0);
        return v2;
    }

    public void method_25580() {
        v0 = this;
        v1 = v6;
        v0.mReorderingAllowed = v1; // boolean
        return v0;
    }

    public void method_25581() {
        v0 = this;
        v1 = v6;
        v0.mTransition = v1; // int
        return v0;
    }

    public void method_25582() {
        v0 = this;
        v1 = v6;
        v0.mTransitionStyle = v1; // int
        return v0;
    }

    public void method_25583() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.BackStackRecord$Op();
        v1 = 5;
        v0 = /* new androidx.fragment.app.BackStackRecord$Op(v1, v3); */ androidx.fragment.app.BackStackRecord$Op.<init>(v0, v1, v3);
        androidx.fragment.app.BackStackRecord.addOp(v2, v0);
        return v2;
    }

    public void method_25584() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v1 = 128;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = "BackStackEntry{";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v2);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mIndex; // int
        if (v1 < 0) goto L_0052;
        v1 = " #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mName; // java.lang.String
        if (v1 == null) goto L_0070;
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mName; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

     void method_25585() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 0;
        v1 = v3.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0062;
        v1 = v3.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v2 = v1.cmd; // int
        switch (v2) { /* packed/sparse-switch */ }
        goto L_005c;
        v5 = v1.fragment; // androidx.fragment.app.Fragment
        goto L_005c;
        v5 = 0;
        goto L_005c;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v2);
        goto L_005c;
        v2 = v1.fragment; // androidx.fragment.app.Fragment
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v4, v2);
        v0 = v0 + 1;
        goto L_000e;
        return v5;
        v1 = v0;
        return v0;
        v0 = this;
        v0 = v3;
        v0 = v15;
        v0 = v0;
        v0 = v0;
    }

}
