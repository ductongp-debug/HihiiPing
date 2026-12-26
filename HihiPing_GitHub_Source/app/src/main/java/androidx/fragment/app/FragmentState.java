package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentState;
final class FragmentState implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
    final android.os.Bundle mArguments;
    final java.lang.String mClassName;
    final int mContainerId;
    final boolean mDetached;
    final int mFragmentId;
    final boolean mFromLayout;
    final boolean mHidden;
    final int mIndex;
     androidx.fragment.app.Fragment mInstance;
    final boolean mRetainInstance;
     android.os.Bundle mSavedFragmentState;
    final java.lang.String mTag;

    static {
        v0 = new androidx.fragment.app.FragmentState$1();
        v0 = /* new androidx.fragment.app.FragmentState$1(); */ androidx.fragment.app.FragmentState$1.<init>(v0);
        androidx.fragment.app.FragmentState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

     void FragmentState(android.os.Parcel p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v4);
        v0 = result;
        v3.mClassName = v0; // java.lang.String
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        v3.mIndex = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_003a;
        v0 = 1;
        goto L_003c;
        v0 = 0;
        v3.mFromLayout = v0; // boolean
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        v3.mFragmentId = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        v3.mContainerId = v0; // int
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v4);
        v0 = result;
        v3.mTag = v0; // java.lang.String
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        if (v0 == null) goto L_0074;
        v0 = 1;
        goto L_0076;
        v0 = 0;
        v3.mRetainInstance = v0; // boolean
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        if (v0 == null) goto L_008a;
        v0 = 1;
        goto L_008c;
        v0 = 0;
        v3.mDetached = v0; // boolean
        // virtual: android.os.Parcel.readBundle -> android.os.Bundle
        result = android.os.Parcel.readBundle(v4);
        v0 = result;
        v3.mArguments = v0; // android.os.Bundle
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v4);
        v0 = result;
        if (v0 == null) goto L_00aa;
        goto L_00ac;
        v1 = 0;
        v3.mHidden = v1; // boolean
        // virtual: android.os.Parcel.readBundle -> android.os.Bundle
        result = android.os.Parcel.readBundle(v4);
        v0 = result;
        v3.mSavedFragmentState = v0; // android.os.Bundle
        return;
    }

     void FragmentState(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        v1.mClassName = v0; // java.lang.String
        v0 = v2.mIndex; // int
        v1.mIndex = v0; // int
        v0 = v2.mFromLayout; // boolean
        v1.mFromLayout = v0; // boolean
        v0 = v2.mFragmentId; // int
        v1.mFragmentId = v0; // int
        v0 = v2.mContainerId; // int
        v1.mContainerId = v0; // int
        v0 = v2.mTag; // java.lang.String
        v1.mTag = v0; // java.lang.String
        v0 = v2.mRetainInstance; // boolean
        v1.mRetainInstance = v0; // boolean
        v0 = v2.mDetached; // boolean
        v1.mDetached = v0; // boolean
        v0 = v2.mArguments; // android.os.Bundle
        v1.mArguments = v0; // android.os.Bundle
        v0 = v2.mHidden; // boolean
        v1.mHidden = v0; // boolean
        return;
    }

    public void method_26915() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_26916() {
        v3 = this;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v0 = v3.mInstance; // androidx.fragment.app.Fragment
        if (v0 != null) goto L_0142;
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v4);
        v0 = result;
        v1 = v3.mArguments; // android.os.Bundle
        if (v1 == null) goto L_003e;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v0);
        v2 = result;
        android.os.Bundle.setClassLoader(v1, v2);
        if (v5 == null) goto L_0058;
        v1 = v3.mClassName; // java.lang.String
        v2 = v3.mArguments; // android.os.Bundle
        // virtual: androidx.fragment.app.FragmentContainer.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentContainer.instantiate(v5, v0, v1, v2);
        v1 = result;
        v3.mInstance = v1; // androidx.fragment.app.Fragment
        goto L_006c;
        v1 = v3.mClassName; // java.lang.String
        v2 = v3.mArguments; // android.os.Bundle
        // static: androidx.fragment.app.Fragment.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.Fragment.instantiate(v0, v1, v2);
        v1 = result;
        v3.mInstance = v1; // androidx.fragment.app.Fragment
        v1 = v3.mSavedFragmentState; // android.os.Bundle
        if (v1 == null) goto L_008e;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v0);
        v2 = result;
        android.os.Bundle.setClassLoader(v1, v2);
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mSavedFragmentState; // android.os.Bundle
        v1.mSavedFragmentState = v2; // android.os.Bundle
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mIndex; // int
        androidx.fragment.app.Fragment.setIndex(v1, v2, v6);
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mFromLayout; // boolean
        v1.mFromLayout = v2; // boolean
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = 1;
        v1.mRestored = v2; // boolean
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mFragmentId; // int
        v1.mFragmentId = v2; // int
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mContainerId; // int
        v1.mContainerId = v2; // int
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mTag; // java.lang.String
        v1.mTag = v2; // java.lang.String
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mRetainInstance; // boolean
        v1.mRetainInstance = v2; // boolean
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mDetached; // boolean
        v1.mDetached = v2; // boolean
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v3.mHidden; // boolean
        v1.mHidden = v2; // boolean
        v1 = v3.mInstance; // androidx.fragment.app.Fragment
        v2 = v4.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v1.mFragmentManager = v2; // androidx.fragment.app.FragmentManagerImpl
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_0142;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Instantiated fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mInstance; // androidx.fragment.app.Fragment
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v2, v1);
        v0 = v3.mInstance; // androidx.fragment.app.Fragment
        v0.mChildNonConfig = v7; // androidx.fragment.app.FragmentManagerNonConfig
        v0 = v3.mInstance; // androidx.fragment.app.Fragment
        v0.mViewModelStore = v8; // androidx.lifecycle.ViewModelStore
        v0 = v3.mInstance; // androidx.fragment.app.Fragment
        return v0;
    }

    public void method_26917() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mClassName; // java.lang.String
        android.os.Parcel.writeString(v2, v0);
        v0 = v1.mIndex; // int
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mFromLayout; // boolean
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mFragmentId; // int
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mContainerId; // int
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mTag; // java.lang.String
        android.os.Parcel.writeString(v2, v0);
        v0 = v1.mRetainInstance; // boolean
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mDetached; // boolean
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mArguments; // android.os.Bundle
        android.os.Parcel.writeBundle(v2, v0);
        v0 = v1.mHidden; // boolean
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mSavedFragmentState; // android.os.Bundle
        android.os.Parcel.writeBundle(v2, v0);
        return;
    }

}
