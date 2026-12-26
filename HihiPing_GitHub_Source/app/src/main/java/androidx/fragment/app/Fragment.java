package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/Fragment;
public class Fragment implements android.content.ComponentCallbacks, android.view.View$OnCreateContextMenuListener, androidx.lifecycle.LifecycleOwner, androidx.lifecycle.ViewModelStoreOwner {

    // --- Static Fields ---
    static final int ACTIVITY_CREATED;
    static final int CREATED;
    static final int INITIALIZING;
    static final int RESUMED;
    static final int STARTED;
    static final java.lang.Object USE_DEFAULT_TRANSITION;
    private static final androidx.collection.SimpleArrayMap sClassMap;

    // --- Instance Fields ---
     boolean mAdded;
     androidx.fragment.app.Fragment$AnimationInfo mAnimationInfo;
     android.os.Bundle mArguments;
     int mBackStackNesting;
     boolean mCalled;
     androidx.fragment.app.FragmentManagerImpl mChildFragmentManager;
     androidx.fragment.app.FragmentManagerNonConfig mChildNonConfig;
     android.view.ViewGroup mContainer;
     int mContainerId;
     boolean mDeferStart;
     boolean mDetached;
     int mFragmentId;
     androidx.fragment.app.FragmentManagerImpl mFragmentManager;
     boolean mFromLayout;
     boolean mHasMenu;
     boolean mHidden;
     boolean mHiddenChanged;
     androidx.fragment.app.FragmentHostCallback mHost;
     boolean mInLayout;
     int mIndex;
     android.view.View mInnerView;
     boolean mIsCreated;
     boolean mIsNewlyAdded;
     android.view.LayoutInflater mLayoutInflater;
     androidx.lifecycle.LifecycleRegistry mLifecycleRegistry;
     boolean mMenuVisible;
     androidx.fragment.app.Fragment mParentFragment;
     boolean mPerformedCreateView;
     float mPostponedAlpha;
     boolean mRemoving;
     boolean mRestored;
     boolean mRetainInstance;
     boolean mRetaining;
     android.os.Bundle mSavedFragmentState;
     java.lang.Boolean mSavedUserVisibleHint;
     android.util.SparseArray mSavedViewState;
     int mState;
     java.lang.String mTag;
     androidx.fragment.app.Fragment mTarget;
     int mTargetIndex;
     int mTargetRequestCode;
     boolean mUserVisibleHint;
     android.view.View mView;
     androidx.lifecycle.LifecycleOwner mViewLifecycleOwner;
     androidx.lifecycle.MutableLiveData mViewLifecycleOwnerLiveData;
     androidx.lifecycle.LifecycleRegistry mViewLifecycleRegistry;
     androidx.lifecycle.ViewModelStore mViewModelStore;
     java.lang.String mWho;

    static {
        v0 = new androidx.collection.SimpleArrayMap();
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        androidx.fragment.app.Fragment.sClassMap = v0; // static androidx.collection.SimpleArrayMap
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION = v0; // static java.lang.Object
        return;
    }

    public void Fragment() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mState = v0; // int
        v0 = -1;
        v1.mIndex = v0; // int
        v1.mTargetIndex = v0; // int
        v0 = 1;
        v1.mMenuVisible = v0; // boolean
        v1.mUserVisibleHint = v0; // boolean
        v0 = new androidx.lifecycle.LifecycleRegistry();
        v0 = /* new androidx.lifecycle.LifecycleRegistry(v1); */ androidx.lifecycle.LifecycleRegistry.<init>(v0, v1);
        v1.mLifecycleRegistry = v0; // androidx.lifecycle.LifecycleRegistry
        v0 = new androidx.lifecycle.MutableLiveData();
        v0 = /* new androidx.lifecycle.MutableLiveData(); */ androidx.lifecycle.MutableLiveData.<init>(v0);
        v1.mViewLifecycleOwnerLiveData = v0; // androidx.lifecycle.MutableLiveData
        return;
    }

    private androidx.fragment.app.Fragment$AnimationInfo ensureAnimationInfo() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_001a;
        v0 = new androidx.fragment.app.Fragment$AnimationInfo();
        v0 = /* new androidx.fragment.app.Fragment$AnimationInfo(); */ androidx.fragment.app.Fragment$AnimationInfo.<init>(v0);
        v1.mAnimationInfo = v0; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        return v0;
    }

    public static androidx.fragment.app.Fragment instantiate(android.content.Context p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        v0 = 0;
        // static: androidx.fragment.app.Fragment.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.Fragment.instantiate(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static androidx.fragment.app.Fragment instantiate(android.content.Context p0, java.lang.String p1, android.os.Bundle p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = " empty constructor that is public";
        v1 = ": make sure class name exists, is public, and has an";
        v2 = "Unable to instantiate fragment ";
        v3 = androidx.fragment.app.Fragment.sClassMap; // static androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v3, v7);
        v4 = result;
        v4 = (java.lang.Class) v0;
        if (v4 != null) goto L_004a;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v6);
        v5 = result;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v5, v7);
        v5 = result;
        v4 = v5;
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v3, v7, v4);
        v3 = 0;
        v5 = new java.lang.Class[v3];
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v4, v5);
        v5 = result;
        v3 = new java.lang.Object[v3];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v5, v3);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v8 == null) goto L_0088;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v5 = result;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v5);
        v5 = result;
        android.os.Bundle.setClassLoader(v8, v5);
        androidx.fragment.app.Fragment.setArguments(v3, v8);
        return v3;
        v0 = exception;
        v1 = new androidx.fragment.app.Fragment$InstantiationException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v7);
        v2 = ": calling Fragment constructor caused an exception";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        v1 = /* new androidx.fragment.app.Fragment$InstantiationException(v2, v0); */ androidx.fragment.app.Fragment$InstantiationException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        v1 = new androidx.fragment.app.Fragment$InstantiationException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v7);
        v2 = ": could not find Fragment constructor";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        v1 = /* new androidx.fragment.app.Fragment$InstantiationException(v2, v0); */ androidx.fragment.app.Fragment$InstantiationException.<init>(v1, v2, v0);
        throw v1;
        v3 = exception;
        v4 = new androidx.fragment.app.Fragment$InstantiationException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v0 = result;
        v4 = /* new androidx.fragment.app.Fragment$InstantiationException(v0, v3); */ androidx.fragment.app.Fragment$InstantiationException.<init>(v4, v0, v3);
        throw v4;
        v3 = exception;
        v4 = new androidx.fragment.app.Fragment$InstantiationException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v0 = result;
        v4 = /* new androidx.fragment.app.Fragment$InstantiationException(v0, v3); */ androidx.fragment.app.Fragment$InstantiationException.<init>(v4, v0, v3);
        throw v4;
        v3 = exception;
        v4 = new androidx.fragment.app.Fragment$InstantiationException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v0 = result;
        v4 = /* new androidx.fragment.app.Fragment$InstantiationException(v0, v3); */ androidx.fragment.app.Fragment$InstantiationException.<init>(v4, v0, v3);
        throw v4;
    }

    static boolean isSupportFragmentClass(android.content.Context p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        v0 = androidx.fragment.app.Fragment.sClassMap; // static androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v4);
        v1 = result;
        v1 = (java.lang.Class) v0;
        if (v1 != null) goto L_0034;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v3);
        v2 = result;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v2, v4);
        v2 = result;
        v1 = v2;
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v0, v4, v1);
        v0 = androidx.fragment.app.Fragment.class;
        // virtual: java.lang.Class.isAssignableFrom -> boolean
        result = java.lang.Class.isAssignableFrom(v0, v1);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = 0;
        return v1;
    }

     void method_25807() {
        v3 = this;
        v0 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0028;
        v1 = 0;
        v0.mEnterTransitionPostponed = v1; // boolean
        v0 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mStartEnterTransitionListener; // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        v1 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v2 = 0;
        v1.mStartEnterTransitionListener = v2; // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        if (v0 == null) goto L_0032;
        androidx.fragment.app.Fragment$OnStartEnterTransitionListener.onStartEnterTransition(v0);
        return;
    }

    public void method_25808() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mFragmentId=#";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mFragmentId; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v6, v0);
        v0 = " mContainerId=#";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mContainerId; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v6, v0);
        v0 = " mTag=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mTag; // java.lang.String
        java.io.PrintWriter.println(v6, v0);
        java.io.PrintWriter.print(v6, v4);
        v0 = "mState=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mState; // int
        java.io.PrintWriter.print(v6, v0);
        v0 = " mIndex=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mIndex; // int
        java.io.PrintWriter.print(v6, v0);
        v0 = " mWho=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mWho; // java.lang.String
        java.io.PrintWriter.print(v6, v0);
        v0 = " mBackStackNesting=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mBackStackNesting; // int
        java.io.PrintWriter.println(v6, v0);
        java.io.PrintWriter.print(v6, v4);
        v0 = "mAdded=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mAdded; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mRemoving=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mRemoving; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mFromLayout=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mFromLayout; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mInLayout=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mInLayout; // boolean
        java.io.PrintWriter.println(v6, v0);
        java.io.PrintWriter.print(v6, v4);
        v0 = "mHidden=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mHidden; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mDetached=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mDetached; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mMenuVisible=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mMenuVisible; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mHasMenu=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mHasMenu; // boolean
        java.io.PrintWriter.println(v6, v0);
        java.io.PrintWriter.print(v6, v4);
        v0 = "mRetainInstance=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mRetainInstance; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mRetaining=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mRetaining; // boolean
        java.io.PrintWriter.print(v6, v0);
        v0 = " mUserVisibleHint=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mUserVisibleHint; // boolean
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_01f2;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mFragmentManager=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0216;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mHost=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mParentFragment; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_023a;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mParentFragment=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mParentFragment; // androidx.fragment.app.Fragment
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mArguments; // android.os.Bundle
        if (v0 == null) goto L_025e;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mArguments=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mArguments; // android.os.Bundle
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mSavedFragmentState; // android.os.Bundle
        if (v0 == null) goto L_0282;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mSavedFragmentState=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mSavedFragmentState; // android.os.Bundle
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mSavedViewState; // android.util.SparseArray
        if (v0 == null) goto L_02a6;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mSavedViewState=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mSavedViewState; // android.util.SparseArray
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mTarget; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_02e0;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mTarget=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mTarget; // androidx.fragment.app.Fragment
        java.io.PrintWriter.print(v6, v0);
        v0 = " mTargetRequestCode=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mTargetRequestCode; // int
        java.io.PrintWriter.println(v6, v0);
        // virtual: androidx.fragment.app.Fragment.getNextAnim -> int
        result = androidx.fragment.app.Fragment.getNextAnim(v3);
        v0 = result;
        if (v0 == null) goto L_030c;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mNextAnim=";
        java.io.PrintWriter.print(v6, v0);
        // virtual: androidx.fragment.app.Fragment.getNextAnim -> int
        result = androidx.fragment.app.Fragment.getNextAnim(v3);
        v0 = result;
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mContainer; // android.view.ViewGroup
        if (v0 == null) goto L_0330;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mContainer=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mContainer; // android.view.ViewGroup
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_0354;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mView=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mView; // android.view.View
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mInnerView; // android.view.View
        if (v0 == null) goto L_0378;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mInnerView=";
        java.io.PrintWriter.print(v6, v0);
        v0 = v3.mView; // android.view.View
        java.io.PrintWriter.println(v6, v0);
        // virtual: androidx.fragment.app.Fragment.getAnimatingAway -> android.view.View
        result = androidx.fragment.app.Fragment.getAnimatingAway(v3);
        v0 = result;
        if (v0 == null) goto L_03c4;
        java.io.PrintWriter.print(v6, v4);
        v0 = "mAnimatingAway=";
        java.io.PrintWriter.print(v6, v0);
        // virtual: androidx.fragment.app.Fragment.getAnimatingAway -> android.view.View
        result = androidx.fragment.app.Fragment.getAnimatingAway(v3);
        v0 = result;
        java.io.PrintWriter.println(v6, v0);
        java.io.PrintWriter.print(v6, v4);
        v0 = "mStateAfterAnimating=";
        java.io.PrintWriter.print(v6, v0);
        // virtual: androidx.fragment.app.Fragment.getStateAfterAnimating -> int
        result = androidx.fragment.app.Fragment.getStateAfterAnimating(v3);
        v0 = result;
        java.io.PrintWriter.println(v6, v0);
        // virtual: androidx.fragment.app.Fragment.getContext -> android.content.Context
        result = androidx.fragment.app.Fragment.getContext(v3);
        v0 = result;
        if (v0 == null) goto L_03de;
        // static: androidx.loader.app.LoaderManager.getInstance -> androidx.loader.app.LoaderManager
        result = androidx.loader.app.LoaderManager.getInstance(v3);
        v0 = result;
        androidx.loader.app.LoaderManager.dump(v0, v4, v5, v6, v7);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0454;
        java.io.PrintWriter.print(v6, v4);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Child ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ":";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        java.io.PrintWriter.println(v6, v0);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = "  ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        androidx.fragment.app.FragmentManagerImpl.dump(v0, v1, v5, v6, v7);
        return;
    }

    public final void method_25810() {
        v1 = this;
        v2 = v7;
        // super: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v1, v2);
        v0 = result;
        return v0;
    }

     void method_25811() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWho; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        return v1;
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_002c;
        // virtual: androidx.fragment.app.FragmentManagerImpl.findFragmentByWho -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.findFragmentByWho(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public final void method_25812() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_001c;
        // virtual: androidx.fragment.app.FragmentHostCallback.getActivity -> android.app.Activity
        result = androidx.fragment.app.FragmentHostCallback.getActivity(v0);
        v0 = result;
        v0 = (androidx.fragment.app.FragmentActivity) v0;
        return v0;
    }

    public void method_25813() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 == null) goto L_0028;
        v0 = v0.mAllowEnterTransitionOverlap; // java.lang.Boolean
        if (v0 != null) goto L_0016;
        goto L_0028;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mAllowEnterTransitionOverlap; // java.lang.Boolean
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        goto L_002a;
        v0 = 1;
        return v0;
    }

    public void method_25814() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 == null) goto L_0028;
        v0 = v0.mAllowReturnTransitionOverlap; // java.lang.Boolean
        if (v0 != null) goto L_0016;
        goto L_0028;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mAllowReturnTransitionOverlap; // java.lang.Boolean
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        goto L_002a;
        v0 = 1;
        return v0;
    }

     void method_25815() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mAnimatingAway; // android.view.View
        return v0;
    }

     void method_25816() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mAnimator; // android.animation.Animator
        return v0;
    }

    public final void method_25817() {
        v1 = this;
        v0 = v1.mArguments; // android.os.Bundle
        return v0;
    }

    public final void method_25818() {
        v2 = this;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 != null) goto L_005c;
        androidx.fragment.app.Fragment.instantiateChildFragmentManager(v2);
        v0 = v2.mState; // int
        v1 = 4;
        if (v0 < v1) goto L_0028;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchResume(v0);
        goto L_005c;
        v1 = 3;
        if (v0 < v1) goto L_003a;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchStart(v0);
        goto L_005c;
        v1 = 2;
        if (v0 < v1) goto L_004c;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchActivityCreated(v0);
        goto L_005c;
        v1 = 1;
        if (v0 < v1) goto L_005c;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchCreate(v0);
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        return v0;
    }

    public void method_25819() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v0);
        v0 = result;
        return v0;
    }

    public void method_25820() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mEnterTransition; // java.lang.Object
        return v0;
    }

     void method_25821() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mEnterTransitionCallback; // androidx.core.app.SharedElementCallback
        return v0;
    }

    public void method_25822() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mExitTransition; // java.lang.Object
        return v0;
    }

     void method_25823() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mExitTransitionCallback; // androidx.core.app.SharedElementCallback
        return v0;
    }

    public final void method_25824() {
        v1 = this;
        v0 = v1.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        return v0;
    }

    public final void method_25825() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: androidx.fragment.app.FragmentHostCallback.onGetHost -> java.lang.Object
        result = androidx.fragment.app.FragmentHostCallback.onGetHost(v0);
        v0 = result;
        return v0;
    }

    public final void method_25826() {
        v1 = this;
        v0 = v1.mFragmentId; // int
        return v0;
    }

    public final void method_25827() {
        v1 = this;
        v0 = v1.mLayoutInflater; // android.view.LayoutInflater
        if (v0 != null) goto L_0018;
        v0 = 0;
        // virtual: androidx.fragment.app.Fragment.performGetLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.Fragment.performGetLayoutInflater(v1, v0);
        v0 = result;
        return v0;
        return v0;
    }

    public void method_25828() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.FragmentHostCallback.onGetLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.FragmentHostCallback.onGetLayoutInflater(v0);
        v0 = result;
        // virtual: androidx.fragment.app.Fragment.getChildFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getChildFragmentManager(v2);
        v1 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.getLayoutInflaterFactory -> android.view.LayoutInflater$Factory2
        result = androidx.fragment.app.FragmentManagerImpl.getLayoutInflaterFactory(v1);
        v1 = result;
        androidx.core.view.LayoutInflaterCompat.setFactory2(v0, v1);
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25829() {
        v1 = this;
        v0 = v1.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        return v0;
    }

    public void method_25830() {
        v1 = this;
        // static: androidx.loader.app.LoaderManager.getInstance -> androidx.loader.app.LoaderManager
        result = androidx.loader.app.LoaderManager.getInstance(v1);
        v0 = result;
        return v0;
    }

     void method_25831() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mNextAnim; // int
        return v0;
    }

     void method_25832() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mNextTransition; // int
        return v0;
    }

     void method_25833() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mNextTransitionStyle; // int
        return v0;
    }

    public final void method_25834() {
        v1 = this;
        v0 = v1.mParentFragment; // androidx.fragment.app.Fragment
        return v0;
    }

    public void method_25835() {
        v2 = this;
        v0 = v2.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mReenterTransition; // java.lang.Object
        v1 = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION; // static java.lang.Object
        if (v0 != v1) goto L_0026;
        // virtual: androidx.fragment.app.Fragment.getExitTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getExitTransition(v2);
        v0 = result;
        goto L_002e;
        v0 = v2.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mReenterTransition; // java.lang.Object
        return v0;
    }

    public final void method_25836() {
        v1 = this;
        // virtual: androidx.fragment.app.Fragment.requireContext -> android.content.Context
        result = androidx.fragment.app.Fragment.requireContext(v1);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        return v0;
    }

    public final void method_25837() {
        v1 = this;
        v0 = v1.mRetainInstance; // boolean
        return v0;
    }

    public void method_25838() {
        v2 = this;
        v0 = v2.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mReturnTransition; // java.lang.Object
        v1 = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION; // static java.lang.Object
        if (v0 != v1) goto L_0026;
        // virtual: androidx.fragment.app.Fragment.getEnterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getEnterTransition(v2);
        v0 = result;
        goto L_002e;
        v0 = v2.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mReturnTransition; // java.lang.Object
        return v0;
    }

    public void method_25839() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mSharedElementEnterTransition; // java.lang.Object
        return v0;
    }

    public void method_25840() {
        v2 = this;
        v0 = v2.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mSharedElementReturnTransition; // java.lang.Object
        v1 = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION; // static java.lang.Object
        if (v0 != v1) goto L_0026;
        // virtual: androidx.fragment.app.Fragment.getSharedElementEnterTransition -> java.lang.Object
        result = androidx.fragment.app.Fragment.getSharedElementEnterTransition(v2);
        v0 = result;
        goto L_002e;
        v0 = v2.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mSharedElementReturnTransition; // java.lang.Object
        return v0;
    }

     void method_25841() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mStateAfterAnimating; // int
        return v0;
    }

    public final void method_25842() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.fragment.app.Fragment.getResources -> android.content.res.Resources
        result = androidx.fragment.app.Fragment.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2);
        v0 = result;
        return v0;
    }

    public final void method_25843() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.fragment.app.Fragment.getResources -> android.content.res.Resources
        result = androidx.fragment.app.Fragment.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public final void method_25844() {
        v1 = this;
        v0 = v1.mTag; // java.lang.String
        return v0;
    }

    public final void method_25845() {
        v1 = this;
        v0 = v1.mTarget; // androidx.fragment.app.Fragment
        return v0;
    }

    public final void method_25846() {
        v1 = this;
        v0 = v1.mTargetRequestCode; // int
        return v0;
    }

    public final void method_25847() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.fragment.app.Fragment.getResources -> android.content.res.Resources
        result = androidx.fragment.app.Fragment.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getText -> java.lang.CharSequence
        result = android.content.res.Resources.getText(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_25848() {
        v1 = this;
        v0 = v1.mUserVisibleHint; // boolean
        return v0;
    }

    public void method_25849() {
        v1 = this;
        v0 = v1.mView; // android.view.View
        return v0;
    }

    public void method_25850() {
        v2 = this;
        v0 = v2.mViewLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        if (v0 == null) goto L_000e;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25851() {
        v1 = this;
        v0 = v1.mViewLifecycleOwnerLiveData; // androidx.lifecycle.MutableLiveData
        return v0;
    }

    public void method_25852() {
        v2 = this;
        // virtual: androidx.fragment.app.Fragment.getContext -> android.content.Context
        result = androidx.fragment.app.Fragment.getContext(v2);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v0 != null) goto L_0026;
        v0 = new androidx.lifecycle.ViewModelStore();
        v0 = /* new androidx.lifecycle.ViewModelStore(); */ androidx.lifecycle.ViewModelStore.<init>(v0);
        v2.mViewModelStore = v0; // androidx.lifecycle.ViewModelStore
        v0 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Can't access ViewModels from detached fragment";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public final void method_25853() {
        v1 = this;
        v0 = v1.mHasMenu; // boolean
        return v0;
    }

    public final void method_25854() {
        v1 = this;
        // super: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v1);
        v0 = result;
        return v0;
    }

     void method_25855() {
        v2 = this;
        v0 = -1;
        v2.mIndex = v0; // int
        v0 = 0;
        v2.mWho = v0; // java.lang.String
        v1 = 0;
        v2.mAdded = v1; // boolean
        v2.mRemoving = v1; // boolean
        v2.mFromLayout = v1; // boolean
        v2.mInLayout = v1; // boolean
        v2.mRestored = v1; // boolean
        v2.mBackStackNesting = v1; // int
        v2.mFragmentManager = v0; // androidx.fragment.app.FragmentManagerImpl
        v2.mChildFragmentManager = v0; // androidx.fragment.app.FragmentManagerImpl
        v2.mHost = v0; // androidx.fragment.app.FragmentHostCallback
        v2.mFragmentId = v1; // int
        v2.mContainerId = v1; // int
        v2.mTag = v0; // java.lang.String
        v2.mHidden = v1; // boolean
        v2.mDetached = v1; // boolean
        v2.mRetaining = v1; // boolean
        return;
    }

     void method_25858() {
        v3 = this;
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0030;
        v0 = new androidx.fragment.app.FragmentManagerImpl();
        v0 = /* new androidx.fragment.app.FragmentManagerImpl(); */ androidx.fragment.app.FragmentManagerImpl.<init>(v0);
        v3.mChildFragmentManager = v0; // androidx.fragment.app.FragmentManagerImpl
        v1 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        v2 = new androidx.fragment.app.Fragment$2();
        v2 = /* new androidx.fragment.app.Fragment$2(v3); */ androidx.fragment.app.Fragment$2.<init>(v2, v3);
        androidx.fragment.app.FragmentManagerImpl.attachController(v0, v1, v2, v3);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Fragment has not been attached yet.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public final void method_25859() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0018;
        v0 = v1.mAdded; // boolean
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public final void method_25860() {
        v1 = this;
        v0 = v1.mDetached; // boolean
        return v0;
    }

    public final void method_25861() {
        v1 = this;
        v0 = v1.mHidden; // boolean
        return v0;
    }

     void method_25862() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mIsHideReplaced; // boolean
        return v0;
    }

    final void method_25863() {
        v1 = this;
        v0 = v1.mBackStackNesting; // int
        if (v0 <= 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public final void method_25864() {
        v1 = this;
        v0 = v1.mInLayout; // boolean
        return v0;
    }

    public final void method_25865() {
        v1 = this;
        v0 = v1.mMenuVisible; // boolean
        return v0;
    }

     void method_25866() {
        v1 = this;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v0.mEnterTransitionPostponed; // boolean
        return v0;
    }

    public final void method_25867() {
        v1 = this;
        v0 = v1.mRemoving; // boolean
        return v0;
    }

    public final void method_25868() {
        v2 = this;
        v0 = v2.mState; // int
        v1 = 4;
        if (v0 < v1) goto L_0012;
        v0 = 1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

    public final void method_25869() {
        v1 = this;
        v0 = v1.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        // virtual: androidx.fragment.app.FragmentManagerImpl.isStateSaved -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.isStateSaved(v0);
        v0 = result;
        return v0;
    }

    public final void method_25871() {
        v1 = this;
        // virtual: androidx.fragment.app.Fragment.isAdded -> boolean
        result = androidx.fragment.app.Fragment.isAdded(v1);
        v0 = result;
        if (v0 == null) goto L_0044;
        // virtual: androidx.fragment.app.Fragment.isHidden -> boolean
        result = androidx.fragment.app.Fragment.isHidden(v1);
        v0 = result;
        if (v0 != null) goto L_0044;
        v0 = v1.mView; // android.view.View
        if (v0 == null) goto L_0044;
        // virtual: android.view.View.getWindowToken -> android.os.IBinder
        result = android.view.View.getWindowToken(v0);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v1.mView; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_0044;
        v0 = 1;
        goto L_0046;
        v0 = 0;
        return v0;
    }

     void method_25872() {
        v1 = this;
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0012;
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        return;
    }

    public void method_25873() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25874() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        return;
    }

    public void method_25875() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25876() {
        v2 = this;
        v3 = v8;
        v0 = 1;
        v2.mCalled = v0; // boolean
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_001a;
        v0 = 0;
        goto L_0022;
        // virtual: androidx.fragment.app.FragmentHostCallback.getActivity -> android.app.Activity
        result = androidx.fragment.app.FragmentHostCallback.getActivity(v0);
        v0 = result;
        if (v0 == null) goto L_0032;
        v1 = 0;
        v2.mCalled = v1; // boolean
        androidx.fragment.app.Fragment.onAttach(v2, v0);
        return;
    }

    public void method_25877() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25878() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25879() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_25880() {
        v0 = 1260;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        return;
    }

    public void method_25881() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

    public void method_25882() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

    public void method_25883() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.fragment.app.Fragment.getActivity -> androidx.fragment.app.FragmentActivity
        result = androidx.fragment.app.Fragment.getActivity(v1);
        v0 = result;
        androidx.fragment.app.FragmentActivity.onCreateContextMenu(v0, v2, v3, v4);
        return;
    }

    public void method_25884() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_25885() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

    public void method_25886() {
        v3 = this;
        v0 = 1;
        v3.mCalled = v0; // boolean
        // virtual: androidx.fragment.app.Fragment.getActivity -> androidx.fragment.app.FragmentActivity
        result = androidx.fragment.app.Fragment.getActivity(v3);
        v1 = result;
        if (v1 == null) goto L_0024;
        // virtual: androidx.fragment.app.FragmentActivity.isChangingConfigurations -> boolean
        result = androidx.fragment.app.FragmentActivity.isChangingConfigurations(v1);
        v2 = result;
        if (v2 == null) goto L_0024;
        goto L_0026;
        v0 = 0;
        v2 = v3.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v2 == null) goto L_0038;
        if (v0 != null) goto L_0038;
        androidx.lifecycle.ViewModelStore.clear(v2);
        return;
    }

    public void method_25887() {
        v0 = this;
        return;
    }

    public void method_25888() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25889() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25890() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.fragment.app.Fragment.getLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.Fragment.getLayoutInflater(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_25891() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25892() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25893() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = 1;
        v2.mCalled = v0; // boolean
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_0022;
        v0 = 0;
        goto L_002a;
        // virtual: androidx.fragment.app.FragmentHostCallback.getActivity -> android.app.Activity
        result = androidx.fragment.app.FragmentHostCallback.getActivity(v0);
        v0 = result;
        if (v0 == null) goto L_003a;
        v1 = 0;
        v2.mCalled = v1; // boolean
        androidx.fragment.app.Fragment.onInflate(v2, v0, v4, v5);
        return;
    }

    public void method_25894() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25895() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25896() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_25897() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25898() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25899() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25900() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25901() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        return;
    }

    public void method_25902() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25903() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25904() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25905() {
        v1 = this;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

    public void method_25906() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_25907() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.mCalled = v0; // boolean
        return;
    }

     void method_25908() {
        v1 = this;
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        return v0;
    }

     void method_25909() {
        v3 = this;
        v4 = v9;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0016;
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        v0 = 2;
        v3.mState = v0; // int
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onActivityCreated(v3, v4);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_0040;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_003e;
        androidx.fragment.app.FragmentManagerImpl.dispatchActivityCreated(v0);
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onActivityCreated()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25910() {
        v1 = this;
        v2 = v7;
        androidx.fragment.app.Fragment.onConfigurationChanged(v1, v2);
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentManagerImpl.dispatchConfigurationChanged(v0, v2);
        return;
    }

     void method_25911() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHidden; // boolean
        if (v0 != null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.onContextItemSelected -> boolean
        result = androidx.fragment.app.Fragment.onContextItemSelected(v2, v3);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0020;
        return v1;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchContextItemSelected -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchContextItemSelected(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0036;
        return v1;
        v0 = 0;
        return v0;
    }

     void method_25912() {
        v3 = this;
        v4 = v9;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0016;
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        v0 = 1;
        v3.mState = v0; // int
        v1 = 0;
        v3.mCalled = v1; // boolean
        androidx.fragment.app.Fragment.onCreate(v3, v4);
        v3.mIsCreated = v0; // boolean
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_0044;
        v0 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_CREATE; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onCreate()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25913() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = v2.mHidden; // boolean
        if (v1 != null) goto L_0040;
        v1 = v2.mHasMenu; // boolean
        if (v1 == null) goto L_002e;
        v1 = v2.mMenuVisible; // boolean
        if (v1 == null) goto L_002e;
        v0 = 1;
        androidx.fragment.app.Fragment.onCreateOptionsMenu(v2, v3, v4);
        v1 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v1 == null) goto L_0040;
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchCreateOptionsMenu -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchCreateOptionsMenu(v1, v3, v4);
        v1 = result;
        v0 |= v1;
        return v0;
    }

     void method_25914() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_001e;
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        v0 = 1;
        v2.mPerformedCreateView = v0; // boolean
        v0 = new androidx.fragment.app.Fragment$3();
        v0 = /* new androidx.fragment.app.Fragment$3(v2); */ androidx.fragment.app.Fragment$3.<init>(v0, v2);
        v2.mViewLifecycleOwner = v0; // androidx.lifecycle.LifecycleOwner
        v0 = 0;
        v2.mViewLifecycleRegistry = v0; // androidx.lifecycle.LifecycleRegistry
        // virtual: androidx.fragment.app.Fragment.onCreateView -> android.view.View
        result = androidx.fragment.app.Fragment.onCreateView(v2, v3, v4, v5);
        v1 = result;
        v2.mView = v1; // android.view.View
        if (v1 == null) goto L_0062;
        v0 = v2.mViewLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v0);
        v0 = v2.mViewLifecycleOwnerLiveData; // androidx.lifecycle.MutableLiveData
        v1 = v2.mViewLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        androidx.lifecycle.MutableLiveData.setValue(v0, v1);
        goto L_006e;
        v1 = v2.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        if (v1 != null) goto L_0070;
        v2.mViewLifecycleOwner = v0; // androidx.lifecycle.LifecycleOwner
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Called getViewLifecycleOwner() but onCreateView() returned null";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

     void method_25915() {
        v3 = this;
        v0 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0020;
        androidx.fragment.app.FragmentManagerImpl.dispatchDestroy(v0);
        v0 = 0;
        v3.mState = v0; // int
        v3.mCalled = v0; // boolean
        v3.mIsCreated = v0; // boolean
        androidx.fragment.app.Fragment.onDestroy(v3);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_0044;
        v0 = 0;
        v3.mChildFragmentManager = v0; // androidx.fragment.app.FragmentManagerImpl
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onDestroy()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25916() {
        v3 = this;
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_001a;
        v0 = v3.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0028;
        androidx.fragment.app.FragmentManagerImpl.dispatchDestroyView(v0);
        v0 = 1;
        v3.mState = v0; // int
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onDestroyView(v3);
        v1 = v3.mCalled; // boolean
        if (v1 == null) goto L_0056;
        // static: androidx.loader.app.LoaderManager.getInstance -> androidx.loader.app.LoaderManager
        result = androidx.loader.app.LoaderManager.getInstance(v3);
        v1 = result;
        androidx.loader.app.LoaderManager.markForRedelivery(v1);
        v3.mPerformedCreateView = v0; // boolean
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onDestroyView()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25917() {
        v3 = this;
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onDetach(v3);
        v0 = 0;
        v3.mLayoutInflater = v0; // android.view.LayoutInflater
        v1 = v3.mCalled; // boolean
        if (v1 == null) goto L_0084;
        v1 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v1 == null) goto L_0082;
        v2 = v3.mRetaining; // boolean
        if (v2 == null) goto L_003a;
        androidx.fragment.app.FragmentManagerImpl.dispatchDestroy(v1);
        v3.mChildFragmentManager = v0; // androidx.fragment.app.FragmentManagerImpl
        goto L_0082;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Child FragmentManager of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " was not ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " destroyed and this fragment is not retaining instance";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onDetach()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25918() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.fragment.app.Fragment.onGetLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.Fragment.onGetLayoutInflater(v1, v2);
        v0 = result;
        v1.mLayoutInflater = v0; // android.view.LayoutInflater
        return v0;
    }

     void method_25919() {
        v1 = this;
        androidx.fragment.app.Fragment.onLowMemory(v1);
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0018;
        androidx.fragment.app.FragmentManagerImpl.dispatchLowMemory(v0);
        return;
    }

     void method_25920() {
        v1 = this;
        v2 = v7;
        androidx.fragment.app.Fragment.onMultiWindowModeChanged(v1, v2);
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentManagerImpl.dispatchMultiWindowModeChanged(v0, v2);
        return;
    }

     void method_25921() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHidden; // boolean
        if (v0 != null) goto L_0046;
        v0 = v2.mHasMenu; // boolean
        v1 = 1;
        if (v0 == null) goto L_0030;
        v0 = v2.mMenuVisible; // boolean
        if (v0 == null) goto L_0030;
        // virtual: androidx.fragment.app.Fragment.onOptionsItemSelected -> boolean
        result = androidx.fragment.app.Fragment.onOptionsItemSelected(v2, v3);
        v0 = result;
        if (v0 == null) goto L_0030;
        return v1;
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0046;
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchOptionsItemSelected -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchOptionsItemSelected(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0046;
        return v1;
        v0 = 0;
        return v0;
    }

     void method_25922() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHidden; // boolean
        if (v0 != null) goto L_0034;
        v0 = v1.mHasMenu; // boolean
        if (v0 == null) goto L_0026;
        v0 = v1.mMenuVisible; // boolean
        if (v0 == null) goto L_0026;
        androidx.fragment.app.Fragment.onOptionsMenuClosed(v1, v2);
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0034;
        androidx.fragment.app.FragmentManagerImpl.dispatchOptionsMenuClosed(v0, v2);
        return;
    }

     void method_25923() {
        v3 = this;
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_001a;
        v0 = v3.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_PAUSE; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_PAUSE; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0036;
        androidx.fragment.app.FragmentManagerImpl.dispatchPause(v0);
        v0 = 3;
        v3.mState = v0; // int
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onPause(v3);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_0052;
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onPause()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25924() {
        v1 = this;
        v2 = v7;
        androidx.fragment.app.Fragment.onPictureInPictureModeChanged(v1, v2);
        v0 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentManagerImpl.dispatchPictureInPictureModeChanged(v0, v2);
        return;
    }

     void method_25925() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mHidden; // boolean
        if (v1 != null) goto L_003c;
        v1 = v2.mHasMenu; // boolean
        if (v1 == null) goto L_002a;
        v1 = v2.mMenuVisible; // boolean
        if (v1 == null) goto L_002a;
        v0 = 1;
        androidx.fragment.app.Fragment.onPrepareOptionsMenu(v2, v3);
        v1 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v1 == null) goto L_003c;
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchPrepareOptionsMenu -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchPrepareOptionsMenu(v1, v3);
        v1 = result;
        v0 |= v1;
        return v0;
    }

     void method_25926() {
        v3 = this;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v0);
        v0 = 4;
        v3.mState = v0; // int
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onResume(v3);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_0074;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_004e;
        androidx.fragment.app.FragmentManagerImpl.dispatchResume(v0);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v0);
        v0 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_RESUME; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_0072;
        v0 = v3.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_RESUME; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onResume()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25927() {
        v2 = this;
        v3 = v8;
        androidx.fragment.app.Fragment.onSaveInstanceState(v2, v3);
        v0 = v2.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_002e;
        // virtual: androidx.fragment.app.FragmentManagerImpl.saveAllState -> android.os.Parcelable
        result = androidx.fragment.app.FragmentManagerImpl.saveAllState(v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = "android:support:fragments";
        android.os.Bundle.putParcelable(v3, v1, v0);
        return;
    }

     void method_25928() {
        v3 = this;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v0);
        v0 = 3;
        v3.mState = v0; // int
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onStart(v3);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_006a;
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0044;
        androidx.fragment.app.FragmentManagerImpl.dispatchStart(v0);
        v0 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_START; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_0068;
        v0 = v3.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_START; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onStart()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

     void method_25929() {
        v3 = this;
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_001a;
        v0 = v3.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_STOP; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_STOP; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        v0 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0036;
        androidx.fragment.app.FragmentManagerImpl.dispatchStop(v0);
        v0 = 2;
        v3.mState = v0; // int
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onStop(v3);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_0052;
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onStop()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

    public void method_25930() {
        v2 = this;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v2);
        v0 = result;
        v1 = 1;
        v0.mEnterTransitionPostponed = v1; // boolean
        return;
    }

    public void method_25931() {
        v0 = this;
        v1 = v6;
        android.view.View.setOnCreateContextMenuListener(v1, v0);
        return;
    }

    public final void method_25932() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_001c;
        androidx.fragment.app.FragmentHostCallback.onRequestPermissionsFromFragment(v0, v3, v4, v5);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " not attached to Activity";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public final void method_25933() {
        v4 = this;
        // virtual: androidx.fragment.app.Fragment.getActivity -> androidx.fragment.app.FragmentActivity
        result = androidx.fragment.app.Fragment.getActivity(v4);
        v0 = result;
        if (v0 == null) goto L_0012;
        return v0;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v3 = " not attached to an activity.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public final void method_25934() {
        v4 = this;
        // virtual: androidx.fragment.app.Fragment.getContext -> android.content.Context
        result = androidx.fragment.app.Fragment.getContext(v4);
        v0 = result;
        if (v0 == null) goto L_0012;
        return v0;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v3 = " not attached to a context.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public final void method_25935() {
        v4 = this;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v4);
        v0 = result;
        if (v0 == null) goto L_0012;
        return v0;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v3 = " not associated with a fragment manager.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public final void method_25936() {
        v4 = this;
        // virtual: androidx.fragment.app.Fragment.getHost -> java.lang.Object
        result = androidx.fragment.app.Fragment.getHost(v4);
        v0 = result;
        if (v0 == null) goto L_0012;
        return v0;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v3 = " not attached to a host.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

     void method_25937() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_004a;
        v0 = "android:support:fragments";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v4, v0);
        v0 = result;
        if (v0 == null) goto L_004a;
        v1 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v1 != null) goto L_002c;
        androidx.fragment.app.Fragment.instantiateChildFragmentManager(v3);
        v1 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v2 = v3.mChildNonConfig; // androidx.fragment.app.FragmentManagerNonConfig
        androidx.fragment.app.FragmentManagerImpl.restoreAllState(v1, v0, v2);
        v1 = 0;
        v3.mChildNonConfig = v1; // androidx.fragment.app.FragmentManagerNonConfig
        v1 = v3.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchCreate(v1);
        return;
    }

    final void method_25938() {
        v3 = this;
        v4 = v9;
        v0 = v3.mSavedViewState; // android.util.SparseArray
        if (v0 == null) goto L_0020;
        v1 = v3.mInnerView; // android.view.View
        android.view.View.restoreHierarchyState(v1, v0);
        v0 = 0;
        v3.mSavedViewState = v0; // android.util.SparseArray
        v0 = 0;
        v3.mCalled = v0; // boolean
        androidx.fragment.app.Fragment.onViewStateRestored(v3, v4);
        v0 = v3.mCalled; // boolean
        if (v0 == null) goto L_004c;
        v0 = v3.mView; // android.view.View
        if (v0 == null) goto L_004a;
        v0 = v3.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$Event.ON_CREATE; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v0, v1);
        return;
        v0 = new androidx.fragment.app.SuperNotCalledException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " did not call through to super.onViewStateRestored()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new androidx.fragment.app.SuperNotCalledException(v1); */ androidx.fragment.app.SuperNotCalledException.<init>(v0, v1);
        throw v0;
    }

    public void method_25939() {
        v2 = this;
        v3 = v8;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v2);
        v0 = result;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v3);
        v1 = result;
        v0.mAllowEnterTransitionOverlap = v1; // java.lang.Boolean
        return;
    }

    public void method_25940() {
        v2 = this;
        v3 = v8;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v2);
        v0 = result;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v3);
        v1 = result;
        v0.mAllowReturnTransitionOverlap = v1; // java.lang.Boolean
        return;
    }

     void method_25941() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mAnimatingAway = v2; // android.view.View
        return;
    }

     void method_25942() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mAnimator = v2; // android.animation.Animator
        return;
    }

    public void method_25943() {
        v2 = this;
        v3 = v8;
        v0 = v2.mIndex; // int
        if (v0 < 0) goto L_0030;
        // virtual: androidx.fragment.app.Fragment.isStateSaved -> boolean
        result = androidx.fragment.app.Fragment.isStateSaved(v2);
        v0 = result;
        if (v0 != null) goto L_001e;
        goto L_0030;
        v0 = new java.lang.IllegalStateException();
        v1 = "Fragment already active and state has been saved";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v2.mArguments = v3; // android.os.Bundle
        return;
    }

    public void method_25944() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mEnterTransitionCallback = v2; // androidx.core.app.SharedElementCallback
        return;
    }

    public void method_25945() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mEnterTransition = v2; // java.lang.Object
        return;
    }

    public void method_25946() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mExitTransitionCallback = v2; // androidx.core.app.SharedElementCallback
        return;
    }

    public void method_25947() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mExitTransition = v2; // java.lang.Object
        return;
    }

    public void method_25948() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHasMenu; // boolean
        if (v0 == v2) goto L_0036;
        v1.mHasMenu = v2; // boolean
        // virtual: androidx.fragment.app.Fragment.isAdded -> boolean
        result = androidx.fragment.app.Fragment.isAdded(v1);
        v0 = result;
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.isHidden -> boolean
        result = androidx.fragment.app.Fragment.isHidden(v1);
        v0 = result;
        if (v0 != null) goto L_0036;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        androidx.fragment.app.FragmentHostCallback.onSupportInvalidateOptionsMenu(v0);
        return;
    }

     void method_25949() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mIsHideReplaced = v2; // boolean
        return;
    }

    final void method_25950() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v2.mIndex = v3; // int
        if (v4 == null) goto L_004c;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = v4.mWho; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ":";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v2.mWho = v0; // java.lang.String
        goto L_0078;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "android:fragment:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v2.mWho = v0; // java.lang.String
        return;
    }

    public void method_25951() {
        v2 = this;
        v3 = v8;
        v0 = v2.mIndex; // int
        if (v0 >= 0) goto L_002a;
        if (v3 == null) goto L_0022;
        v0 = v3.mState; // android.os.Bundle
        if (v0 == null) goto L_0022;
        v0 = v3.mState; // android.os.Bundle
        goto L_0024;
        v0 = 0;
        v2.mSavedFragmentState = v0; // android.os.Bundle
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Fragment already active";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25952() {
        v1 = this;
        v2 = v7;
        v0 = v1.mMenuVisible; // boolean
        if (v0 == v2) goto L_003e;
        v1.mMenuVisible = v2; // boolean
        v0 = v1.mHasMenu; // boolean
        if (v0 == null) goto L_003e;
        // virtual: androidx.fragment.app.Fragment.isAdded -> boolean
        result = androidx.fragment.app.Fragment.isAdded(v1);
        v0 = result;
        if (v0 == null) goto L_003e;
        // virtual: androidx.fragment.app.Fragment.isHidden -> boolean
        result = androidx.fragment.app.Fragment.isHidden(v1);
        v0 = result;
        if (v0 != null) goto L_003e;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        androidx.fragment.app.FragmentHostCallback.onSupportInvalidateOptionsMenu(v0);
        return;
    }

     void method_25953() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_0016;
        if (v2 != null) goto L_0016;
        return;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mNextAnim = v2; // int
        return;
    }

     void method_25954() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        if (v0 != null) goto L_001e;
        if (v2 != null) goto L_001e;
        if (v3 != null) goto L_001e;
        return;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0.mNextTransition = v2; // int
        v0 = v1.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0.mNextTransitionStyle = v3; // int
        return;
    }

     void method_25955() {
        v3 = this;
        v4 = v9;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v3);
        v0 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mStartEnterTransitionListener; // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        if (v4 != v0) goto L_001c;
        return;
        if (v4 == null) goto L_005e;
        v0 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mStartEnterTransitionListener; // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        if (v0 != null) goto L_002e;
        goto L_005e;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Trying to set a replacement startPostponedEnterTransition on ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0 = v0.mEnterTransitionPostponed; // boolean
        if (v0 == null) goto L_0072;
        v0 = v3.mAnimationInfo; // androidx.fragment.app.Fragment$AnimationInfo
        v0.mStartEnterTransitionListener = v4; // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        if (v4 == null) goto L_007c;
        androidx.fragment.app.Fragment$OnStartEnterTransitionListener.startListening(v4);
        return;
    }

    public void method_25956() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mReenterTransition = v2; // java.lang.Object
        return;
    }

    public void method_25957() {
        v0 = this;
        v1 = v6;
        v0.mRetainInstance = v1; // boolean
        return;
    }

    public void method_25958() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mReturnTransition = v2; // java.lang.Object
        return;
    }

    public void method_25959() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mSharedElementEnterTransition = v2; // java.lang.Object
        return;
    }

    public void method_25960() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mSharedElementReturnTransition = v2; // java.lang.Object
        return;
    }

     void method_25961() {
        v1 = this;
        v2 = v7;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v1);
        v0 = result;
        v0.mStateAfterAnimating = v2; // int
        return;
    }

    public void method_25962() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v6);
        v0 = result;
        if (v7 == null) goto L_0022;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v7);
        v1 = result;
        goto L_0024;
        v1 = 0;
        if (v0 == null) goto L_006e;
        if (v1 == null) goto L_006e;
        if (v0 != v1) goto L_0032;
        goto L_006e;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v7);
        v4 = " must share the same FragmentManager to be set as a target fragment";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v2 = v7;
        if (v2 == null) goto L_00d0;
        if (v2 == v6) goto L_0082;
        // virtual: androidx.fragment.app.Fragment.getTargetFragment -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.Fragment.getTargetFragment(v2);
        v2 = result;
        goto L_0070;
        v3 = new java.lang.IllegalArgumentException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Setting ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        v5 = " as the target of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        v5 = " would create a target cycle";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v3, v4);
        throw v3;
        v6.mTarget = v7; // androidx.fragment.app.Fragment
        v6.mTargetRequestCode = v8; // int
        return;
    }

    public void method_25963() {
        v2 = this;
        v3 = v8;
        v0 = v2.mUserVisibleHint; // boolean
        v1 = 3;
        if (v0 != null) goto L_0044;
        if (v3 == null) goto L_0044;
        v0 = v2.mState; // int
        if (v0 >= v1) goto L_0044;
        v0 = v2.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0044;
        // virtual: androidx.fragment.app.Fragment.isAdded -> boolean
        result = androidx.fragment.app.Fragment.isAdded(v2);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v2.mIsCreated; // boolean
        if (v0 == null) goto L_0044;
        v0 = v2.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.performPendingDeferredStart(v0, v2);
        v2.mUserVisibleHint = v3; // boolean
        v0 = v2.mState; // int
        if (v0 >= v1) goto L_0058;
        if (v3 != null) goto L_0058;
        v0 = 1;
        goto L_005a;
        v0 = 0;
        v2.mDeferStart = v0; // boolean
        v0 = v2.mSavedFragmentState; // android.os.Bundle
        if (v0 == null) goto L_0072;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v3);
        v0 = result;
        v2.mSavedUserVisibleHint = v0; // java.lang.Boolean
        return;
    }

    public void method_25964() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_001a;
        // virtual: androidx.fragment.app.FragmentHostCallback.onShouldShowRequestPermissionRationale -> boolean
        result = androidx.fragment.app.FragmentHostCallback.onShouldShowRequestPermissionRationale(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_25965() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.fragment.app.Fragment.startActivity(v1, v2, v0);
        return;
    }

    public void method_25966() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_001e;
        v1 = -1;
        androidx.fragment.app.FragmentHostCallback.onStartActivityFromFragment(v0, v3, v4, v1, v5);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " not attached to Activity";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25967() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.fragment.app.Fragment.startActivityForResult(v1, v2, v3, v0);
        return;
    }

    public void method_25968() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0020;
        androidx.fragment.app.FragmentHostCallback.onStartActivityFromFragment(v0, v3, v4, v5, v6);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " not attached to Activity";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25969() {
        v10 = this;
        v11 = v22;
        v12 = v23;
        v13 = v24;
        v14 = v25;
        v15 = v26;
        v16 = v27;
        v17 = v28;
        v9 = v10;
        v0 = v9.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0046;
        v1 = v10;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        androidx.fragment.app.FragmentHostCallback.onStartIntentSenderFromFragment(v0, v1, v2, v3, v4, v5, v6, v7, v8);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v10);
        v2 = " not attached to Activity";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25970() {
        v2 = this;
        v0 = v2.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v0 == null) goto L_0064;
        v0 = v0.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_0016;
        goto L_0064;
        // static: android.os.Looper.myLooper -> android.os.Looper
        result = android.os.Looper.myLooper();
        v0 = result;
        v1 = v2.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v1 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getHandler -> android.os.Handler
        result = androidx.fragment.app.FragmentHostCallback.getHandler(v1);
        v1 = result;
        // virtual: android.os.Handler.getLooper -> android.os.Looper
        result = android.os.Handler.getLooper(v1);
        v1 = result;
        if (v0 == v1) goto L_005c;
        v0 = v2.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v0 = v0.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getHandler -> android.os.Handler
        result = androidx.fragment.app.FragmentHostCallback.getHandler(v0);
        v0 = result;
        v1 = new androidx.fragment.app.Fragment$1();
        v1 = /* new androidx.fragment.app.Fragment$1(v2); */ androidx.fragment.app.Fragment$1.<init>(v1, v2);
        // virtual: android.os.Handler.postAtFrontOfQueue -> boolean
        result = android.os.Handler.postAtFrontOfQueue(v0, v1);
        goto L_0072;
        androidx.fragment.app.Fragment.callStartTransitionListener(v2);
        goto L_0072;
        // direct: androidx.fragment.app.Fragment.ensureAnimationInfo -> androidx.fragment.app.Fragment$AnimationInfo
        result = androidx.fragment.app.Fragment.ensureAnimationInfo(v2);
        v0 = result;
        v1 = 0;
        v0.mEnterTransitionPostponed = v1; // boolean
        return;
    }

    public void method_25971() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v1 = 128;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        androidx.core.util.DebugUtils.buildShortClassTag(v2, v0);
        v1 = v2.mIndex; // int
        if (v1 < 0) goto L_0036;
        v1 = " #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mFragmentId; // int
        if (v1 == null) goto L_005c;
        v1 = " id=0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mFragmentId; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mTag; // java.lang.String
        if (v1 == null) goto L_007a;
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mTag; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 125;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

    public void method_25972() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        android.view.View.setOnCreateContextMenuListener(v2, v0);
        return;
    }

}

// --- Inner/Anonymous class: Fragment$1 ---
// Decompiled from: Landroidx/fragment/app/Fragment$1;
 class Fragment$1 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.fragment.app.Fragment this$0;

     void 1(androidx.fragment.app.Fragment p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.fragment.app.Fragment
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_25693() {
        v1 = this;
        v0 = v1.this$0; // androidx.fragment.app.Fragment
        androidx.fragment.app.Fragment.callStartTransitionListener(v0);
        return;
    }

}

// --- Inner/Anonymous class: Fragment$2 ---
// Decompiled from: Landroidx/fragment/app/Fragment$2;
 class Fragment$2 extends androidx.fragment.app.FragmentContainer {


    // --- Instance Fields ---
    final androidx.fragment.app.Fragment this$0;

     void 2(androidx.fragment.app.Fragment p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.fragment.app.Fragment
        v0 = /* new androidx.fragment.app.FragmentContainer(); */ androidx.fragment.app.FragmentContainer.<init>(v0);
        return;
    }

    public void method_25697() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.this$0; // androidx.fragment.app.Fragment
        v0 = v0.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentHostCallback.instantiate(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_25698() {
        v2 = this;
        v3 = v8;
        v0 = v2.this$0; // androidx.fragment.app.Fragment
        v0 = v0.mView; // android.view.View
        if (v0 == null) goto L_0026;
        v0 = v2.this$0; // androidx.fragment.app.Fragment
        v0 = v0.mView; // android.view.View
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v3);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Fragment does not have a view";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_25699() {
        v1 = this;
        v0 = v1.this$0; // androidx.fragment.app.Fragment
        v0 = v0.mView; // android.view.View
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

}

// --- Inner/Anonymous class: Fragment$3 ---
// Decompiled from: Landroidx/fragment/app/Fragment$3;
 class Fragment$3 implements androidx.lifecycle.LifecycleOwner {


    // --- Instance Fields ---
    final androidx.fragment.app.Fragment this$0;

     void 3(androidx.fragment.app.Fragment p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.fragment.app.Fragment
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_25705() {
        v3 = this;
        v0 = v3.this$0; // androidx.fragment.app.Fragment
        v0 = v0.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        if (v0 != null) goto L_002a;
        v0 = v3.this$0; // androidx.fragment.app.Fragment
        v1 = new androidx.lifecycle.LifecycleRegistry();
        v2 = v3.this$0; // androidx.fragment.app.Fragment
        v2 = v2.mViewLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        v1 = /* new androidx.lifecycle.LifecycleRegistry(v2); */ androidx.lifecycle.LifecycleRegistry.<init>(v1, v2);
        v0.mViewLifecycleRegistry = v1; // androidx.lifecycle.LifecycleRegistry
        v0 = v3.this$0; // androidx.fragment.app.Fragment
        v0 = v0.mViewLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        return v0;
    }

}

// --- Inner/Anonymous class: Fragment$AnimationInfo ---
// Decompiled from: Landroidx/fragment/app/Fragment$AnimationInfo;
 class Fragment$AnimationInfo {


    // --- Instance Fields ---
     java.lang.Boolean mAllowEnterTransitionOverlap;
     java.lang.Boolean mAllowReturnTransitionOverlap;
     android.view.View mAnimatingAway;
     android.animation.Animator mAnimator;
     java.lang.Object mEnterTransition;
     androidx.core.app.SharedElementCallback mEnterTransitionCallback;
     boolean mEnterTransitionPostponed;
     java.lang.Object mExitTransition;
     androidx.core.app.SharedElementCallback mExitTransitionCallback;
     boolean mIsHideReplaced;
     int mNextAnim;
     int mNextTransition;
     int mNextTransitionStyle;
     java.lang.Object mReenterTransition;
     java.lang.Object mReturnTransition;
     java.lang.Object mSharedElementEnterTransition;
     java.lang.Object mSharedElementReturnTransition;
     androidx.fragment.app.Fragment$OnStartEnterTransitionListener mStartEnterTransitionListener;
     int mStateAfterAnimating;

     void AnimationInfo() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mEnterTransition = v0; // java.lang.Object
        v1 = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION; // static java.lang.Object
        v2.mReturnTransition = v1; // java.lang.Object
        v2.mExitTransition = v0; // java.lang.Object
        v1 = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION; // static java.lang.Object
        v2.mReenterTransition = v1; // java.lang.Object
        v2.mSharedElementEnterTransition = v0; // java.lang.Object
        v1 = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION; // static java.lang.Object
        v2.mSharedElementReturnTransition = v1; // java.lang.Object
        v2.mEnterTransitionCallback = v0; // androidx.core.app.SharedElementCallback
        v2.mExitTransitionCallback = v0; // androidx.core.app.SharedElementCallback
        return;
    }

}

// --- Inner/Anonymous class: Fragment$InstantiationException ---
// Decompiled from: Landroidx/fragment/app/Fragment$InstantiationException;
public class Fragment$InstantiationException extends java.lang.RuntimeException {


    public void InstantiationException(java.lang.String p0, java.lang.Exception p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.RuntimeException(v1, v2); */ java.lang.RuntimeException.<init>(v0, v1, v2);
        return;
    }

}

// --- Inner/Anonymous class: Fragment$OnStartEnterTransitionListener ---
// Decompiled from: Landroidx/fragment/app/Fragment$OnStartEnterTransitionListener;
 interface Fragment$OnStartEnterTransitionListener {


    public abstract void onStartEnterTransition();

    public abstract void startListening();

}

// --- Inner/Anonymous class: Fragment$SavedState$1 ---
// Decompiled from: Landroidx/fragment/app/Fragment$SavedState$1;
final class Fragment$SavedState$1 implements android.os.Parcelable$ClassLoaderCreator {


     void 1() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_25717() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.fragment.app.Fragment$SavedState();
        v1 = 0;
        v0 = /* new androidx.fragment.app.Fragment$SavedState(v3, v1); */ androidx.fragment.app.Fragment$SavedState.<init>(v0, v3, v1);
        return v0;
    }

    public void method_25718() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.fragment.app.Fragment$SavedState();
        v0 = /* new androidx.fragment.app.Fragment$SavedState(v2, v3); */ androidx.fragment.app.Fragment$SavedState.<init>(v0, v2, v3);
        return v0;
    }

    public void method_25719() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.fragment.app.Fragment$SavedState$1.createFromParcel -> androidx.fragment.app.Fragment$SavedState
        result = androidx.fragment.app.Fragment$SavedState$1.createFromParcel(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_25720() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        // virtual: androidx.fragment.app.Fragment$SavedState$1.createFromParcel -> androidx.fragment.app.Fragment$SavedState
        result = androidx.fragment.app.Fragment$SavedState$1.createFromParcel(v0, v1, v2);
        v1 = result;
        return v1;
    }

    public void method_25721() {
        v1 = this;
        v2 = v7;
        v0 = new androidx.fragment.app.Fragment$SavedState[v2];
        return v0;
    }

    public void method_25722() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.fragment.app.Fragment$SavedState$1.newArray -> androidx.fragment.app.Fragment$SavedState[]
        result = androidx.fragment.app.Fragment$SavedState$1.newArray(v0, v1);
        v1 = result;
        return v1;
    }

}

// --- Inner/Anonymous class: Fragment$SavedState ---
// Decompiled from: Landroidx/fragment/app/Fragment$SavedState;
public class Fragment$SavedState implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
    final android.os.Bundle mState;

    static {
        v0 = new androidx.fragment.app.Fragment$SavedState$1();
        v0 = /* new androidx.fragment.app.Fragment$SavedState$1(); */ androidx.fragment.app.Fragment$SavedState$1.<init>(v0);
        androidx.fragment.app.Fragment$SavedState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

     void SavedState(android.os.Bundle p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mState = v1; // android.os.Bundle
        return;
    }

     void SavedState(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.os.Parcel.readBundle -> android.os.Bundle
        result = android.os.Parcel.readBundle(v2);
        v0 = result;
        v1.mState = v0; // android.os.Bundle
        if (v3 == null) goto L_002c;
        if (v0 == null) goto L_002c;
        android.os.Bundle.setClassLoader(v0, v3);
        return;
    }

    public void method_25735() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_25736() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mState; // android.os.Bundle
        android.os.Parcel.writeBundle(v2, v0);
        return;
    }

}
