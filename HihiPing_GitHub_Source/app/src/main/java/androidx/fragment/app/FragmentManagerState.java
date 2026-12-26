package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentManagerState;
final class FragmentManagerState implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
     androidx.fragment.app.FragmentState[] mActive;
     int[] mAdded;
     androidx.fragment.app.BackStackState[] mBackStack;
     int mNextFragmentIndex;
     int mPrimaryNavActiveIndex;

    static {
        v0 = new androidx.fragment.app.FragmentManagerState$1();
        v0 = /* new androidx.fragment.app.FragmentManagerState$1(); */ androidx.fragment.app.FragmentManagerState$1.<init>(v0);
        androidx.fragment.app.FragmentManagerState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    public void FragmentManagerState() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mPrimaryNavActiveIndex = v0; // int
        return;
    }

    public void FragmentManagerState(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mPrimaryNavActiveIndex = v0; // int
        v0 = androidx.fragment.app.FragmentState.CREATOR; // static android.os.Parcelable$Creator
        // virtual: android.os.Parcel.createTypedArray -> java.lang.Object[]
        result = android.os.Parcel.createTypedArray(v2, v0);
        v0 = result;
        v0 = (androidx.fragment.app.FragmentState[]) v0;
        v1.mActive = v0; // androidx.fragment.app.FragmentState[]
        // virtual: android.os.Parcel.createIntArray -> int[]
        result = android.os.Parcel.createIntArray(v2);
        v0 = result;
        v1.mAdded = v0; // int[]
        v0 = androidx.fragment.app.BackStackState.CREATOR; // static android.os.Parcelable$Creator
        // virtual: android.os.Parcel.createTypedArray -> java.lang.Object[]
        result = android.os.Parcel.createTypedArray(v2, v0);
        v0 = result;
        v0 = (androidx.fragment.app.BackStackState[]) v0;
        v1.mBackStack = v0; // androidx.fragment.app.BackStackState[]
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mPrimaryNavActiveIndex = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v2);
        v0 = result;
        v1.mNextFragmentIndex = v0; // int
        return;
    }

    public void method_26869() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_26870() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mActive; // androidx.fragment.app.FragmentState[]
        android.os.Parcel.writeTypedArray(v2, v0, v3);
        v0 = v1.mAdded; // int[]
        android.os.Parcel.writeIntArray(v2, v0);
        v0 = v1.mBackStack; // androidx.fragment.app.BackStackState[]
        android.os.Parcel.writeTypedArray(v2, v0, v3);
        v0 = v1.mPrimaryNavActiveIndex; // int
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mNextFragmentIndex; // int
        android.os.Parcel.writeInt(v2, v0);
        return;
    }

}
