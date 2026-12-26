package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/BackStackState;
final class BackStackState implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
    final int mBreadCrumbShortTitleRes;
    final java.lang.CharSequence mBreadCrumbShortTitleText;
    final int mBreadCrumbTitleRes;
    final java.lang.CharSequence mBreadCrumbTitleText;
    final int mIndex;
    final java.lang.String mName;
    final int[] mOps;
    final boolean mReorderingAllowed;
    final java.util.ArrayList mSharedElementSourceNames;
    final java.util.ArrayList mSharedElementTargetNames;
    final int mTransition;
    final int mTransitionStyle;

    static {
        v0 = new androidx.fragment.app.BackStackState$1();
        v0 = /* new androidx.fragment.app.BackStackState$1(); */ androidx.fragment.app.BackStackState$1.<init>(v0);
        androidx.fragment.app.BackStackState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    public void BackStackState(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.os.Parcel.createIntArray -> int[]
        result = android.os.Parcel.createIntArray(v2);
        v0 = result;
        v1.mOps = v0; // int[]
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mTransition = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mTransitionStyle = v0; // int
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v2);
        v0 = result;
        v1.mName = v0; // java.lang.String
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mIndex = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mBreadCrumbTitleRes = v0; // int
        v0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR; // static android.os.Parcelable$Creator
        // interface: android.os.Parcelable$Creator.createFromParcel -> java.lang.Object
        result = android.os.Parcelable$Creator.createFromParcel(v0, v2);
        v0 = result;
        v0 = (java.lang.CharSequence) v0;
        v1.mBreadCrumbTitleText = v0; // java.lang.CharSequence
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mBreadCrumbShortTitleRes = v0; // int
        v0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR; // static android.os.Parcelable$Creator
        // interface: android.os.Parcelable$Creator.createFromParcel -> java.lang.Object
        result = android.os.Parcelable$Creator.createFromParcel(v0, v2);
        v0 = result;
        v0 = (java.lang.CharSequence) v0;
        v1.mBreadCrumbShortTitleText = v0; // java.lang.CharSequence
        // virtual: android.os.Parcel.createStringArrayList -> java.util.ArrayList
        result = android.os.Parcel.createStringArrayList(v2);
        v0 = result;
        v1.mSharedElementSourceNames = v0; // java.util.ArrayList
        // virtual: android.os.Parcel.createStringArrayList -> java.util.ArrayList
        result = android.os.Parcel.createStringArrayList(v2);
        v0 = result;
        v1.mSharedElementTargetNames = v0; // java.util.ArrayList
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        if (v0 == null) goto L_00b2;
        v0 = 1;
        goto L_00b4;
        v0 = 0;
        v1.mReorderingAllowed = v0; // boolean
        return;
    }

    public void BackStackState(androidx.fragment.app.BackStackRecord p0) {
        v7 = this;
        v8 = p0;
        v7 = /* new java.lang.Object(); */ java.lang.Object.<init>(v7);
        v0 = v8.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v0 * 6;
        v1 = new int[v1];
        v7.mOps = v1; // int[]
        v1 = v8.mAddToBackStack; // boolean
        if (v1 == null) goto L_0118;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_00be;
        v3 = v8.mOps; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord$Op) v0;
        v4 = v7.mOps; // int[]
        v5 = v1 + 1;
        v6 = v3.cmd; // int
        v0[v4] = v6;
        v1 = v7.mOps; // int[]
        v4 = v5 + 1;
        v6 = v3.fragment; // androidx.fragment.app.Fragment
        if (v6 == null) goto L_0070;
        v6 = v3.fragment; // androidx.fragment.app.Fragment
        v6 = v6.mIndex; // int
        goto L_0072;
        v6 = -1;
        v0[v1] = v6;
        v1 = v7.mOps; // int[]
        v5 = v4 + 1;
        v6 = v3.enterAnim; // int
        v0[v1] = v6;
        v1 = v7.mOps; // int[]
        v4 = v5 + 1;
        v6 = v3.exitAnim; // int
        v0[v1] = v6;
        v1 = v7.mOps; // int[]
        v5 = v4 + 1;
        v6 = v3.popEnterAnim; // int
        v0[v1] = v6;
        v1 = v7.mOps; // int[]
        v4 = v5 + 1;
        v6 = v3.popExitAnim; // int
        v0[v1] = v6;
        v2 = v2 + 1;
        v1 = v4;
        goto L_0032;
        v2 = v8.mTransition; // int
        v7.mTransition = v2; // int
        v2 = v8.mTransitionStyle; // int
        v7.mTransitionStyle = v2; // int
        v2 = v8.mName; // java.lang.String
        v7.mName = v2; // java.lang.String
        v2 = v8.mIndex; // int
        v7.mIndex = v2; // int
        v2 = v8.mBreadCrumbTitleRes; // int
        v7.mBreadCrumbTitleRes = v2; // int
        v2 = v8.mBreadCrumbTitleText; // java.lang.CharSequence
        v7.mBreadCrumbTitleText = v2; // java.lang.CharSequence
        v2 = v8.mBreadCrumbShortTitleRes; // int
        v7.mBreadCrumbShortTitleRes = v2; // int
        v2 = v8.mBreadCrumbShortTitleText; // java.lang.CharSequence
        v7.mBreadCrumbShortTitleText = v2; // java.lang.CharSequence
        v2 = v8.mSharedElementSourceNames; // java.util.ArrayList
        v7.mSharedElementSourceNames = v2; // java.util.ArrayList
        v2 = v8.mSharedElementTargetNames; // java.util.ArrayList
        v7.mSharedElementTargetNames = v2; // java.util.ArrayList
        v2 = v8.mReorderingAllowed; // boolean
        v7.mReorderingAllowed = v2; // boolean
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "Not on back stack";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public void method_25623() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_25624() {
        v7 = this;
        v8 = v13;
        v0 = new androidx.fragment.app.BackStackRecord();
        v0 = /* new androidx.fragment.app.BackStackRecord(v8); */ androidx.fragment.app.BackStackRecord.<init>(v0, v8);
        v1 = 0;
        v2 = 0;
        v3 = v7.mOps; // int[]
        v3 = v3.length;
        if (v1 >= v3) goto L_013c;
        v3 = new androidx.fragment.app.BackStackRecord$Op();
        v3 = /* new androidx.fragment.app.BackStackRecord$Op(); */ androidx.fragment.app.BackStackRecord$Op.<init>(v3);
        v4 = v7.mOps; // int[]
        v5 = v1 + 1;
        v1 = v0[v4];
        v3.cmd = v1; // int
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_009e;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v4 = "Instantiate ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v4 = " op #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v4 = " base fragment #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v4 = v7.mOps; // int[]
        v4 = v0[v4];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v4 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v4, v1);
        v1 = v7.mOps; // int[]
        v4 = v5 + 1;
        v1 = v0[v1];
        if (v1 < 0) goto L_00c4;
        v5 = v8.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v5, v1);
        v5 = result;
        v5 = (androidx.fragment.app.Fragment) v0;
        v3.fragment = v5; // androidx.fragment.app.Fragment
        goto L_00ca;
        v5 = 0;
        v3.fragment = v5; // androidx.fragment.app.Fragment
        v5 = v7.mOps; // int[]
        v6 = v4 + 1;
        v4 = v0[v5];
        v3.enterAnim = v4; // int
        v4 = v7.mOps; // int[]
        v5 = v6 + 1;
        v4 = v0[v4];
        v3.exitAnim = v4; // int
        v4 = v7.mOps; // int[]
        v6 = v5 + 1;
        v4 = v0[v4];
        v3.popEnterAnim = v4; // int
        v4 = v7.mOps; // int[]
        v5 = v6 + 1;
        v4 = v0[v4];
        v3.popExitAnim = v4; // int
        v4 = v3.enterAnim; // int
        v0.mEnterAnim = v4; // int
        v4 = v3.exitAnim; // int
        v0.mExitAnim = v4; // int
        v4 = v3.popEnterAnim; // int
        v0.mPopEnterAnim = v4; // int
        v4 = v3.popExitAnim; // int
        v0.mPopExitAnim = v4; // int
        androidx.fragment.app.BackStackRecord.addOp(v0, v3);
        v2 = v2 + 1;
        v1 = v5;
        goto L_0016;
        v3 = v7.mTransition; // int
        v0.mTransition = v3; // int
        v3 = v7.mTransitionStyle; // int
        v0.mTransitionStyle = v3; // int
        v3 = v7.mName; // java.lang.String
        v0.mName = v3; // java.lang.String
        v3 = v7.mIndex; // int
        v0.mIndex = v3; // int
        v3 = 1;
        v0.mAddToBackStack = v3; // boolean
        v4 = v7.mBreadCrumbTitleRes; // int
        v0.mBreadCrumbTitleRes = v4; // int
        v4 = v7.mBreadCrumbTitleText; // java.lang.CharSequence
        v0.mBreadCrumbTitleText = v4; // java.lang.CharSequence
        v4 = v7.mBreadCrumbShortTitleRes; // int
        v0.mBreadCrumbShortTitleRes = v4; // int
        v4 = v7.mBreadCrumbShortTitleText; // java.lang.CharSequence
        v0.mBreadCrumbShortTitleText = v4; // java.lang.CharSequence
        v4 = v7.mSharedElementSourceNames; // java.util.ArrayList
        v0.mSharedElementSourceNames = v4; // java.util.ArrayList
        v4 = v7.mSharedElementTargetNames; // java.util.ArrayList
        v0.mSharedElementTargetNames = v4; // java.util.ArrayList
        v4 = v7.mReorderingAllowed; // boolean
        v0.mReorderingAllowed = v4; // boolean
        androidx.fragment.app.BackStackRecord.bumpBackStackNesting(v0, v3);
        return v0;
    }

    public void method_25625() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mOps; // int[]
        android.os.Parcel.writeIntArray(v3, v0);
        v0 = v2.mTransition; // int
        android.os.Parcel.writeInt(v3, v0);
        v0 = v2.mTransitionStyle; // int
        android.os.Parcel.writeInt(v3, v0);
        v0 = v2.mName; // java.lang.String
        android.os.Parcel.writeString(v3, v0);
        v0 = v2.mIndex; // int
        android.os.Parcel.writeInt(v3, v0);
        v0 = v2.mBreadCrumbTitleRes; // int
        android.os.Parcel.writeInt(v3, v0);
        v0 = v2.mBreadCrumbTitleText; // java.lang.CharSequence
        v1 = 0;
        android.text.TextUtils.writeToParcel(v0, v3, v1);
        v0 = v2.mBreadCrumbShortTitleRes; // int
        android.os.Parcel.writeInt(v3, v0);
        v0 = v2.mBreadCrumbShortTitleText; // java.lang.CharSequence
        android.text.TextUtils.writeToParcel(v0, v3, v1);
        v0 = v2.mSharedElementSourceNames; // java.util.ArrayList
        android.os.Parcel.writeStringList(v3, v0);
        v0 = v2.mSharedElementTargetNames; // java.util.ArrayList
        android.os.Parcel.writeStringList(v3, v0);
        v0 = v2.mReorderingAllowed; // boolean
        android.os.Parcel.writeInt(v3, v0);
        return;
    }

}
