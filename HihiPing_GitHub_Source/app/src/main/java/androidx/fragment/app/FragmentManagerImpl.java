package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentManagerImpl;
final class FragmentManagerImpl extends androidx.fragment.app.FragmentManager implements android.view.LayoutInflater$Factory2 {

    // --- Static Fields ---
    static final android.view.animation.Interpolator ACCELERATE_CUBIC;
    static final android.view.animation.Interpolator ACCELERATE_QUINT;
    static final int ANIM_DUR;
    public static final int ANIM_STYLE_CLOSE_ENTER;
    public static final int ANIM_STYLE_CLOSE_EXIT;
    public static final int ANIM_STYLE_FADE_ENTER;
    public static final int ANIM_STYLE_FADE_EXIT;
    public static final int ANIM_STYLE_OPEN_ENTER;
    public static final int ANIM_STYLE_OPEN_EXIT;
    static boolean DEBUG;
    static final android.view.animation.Interpolator DECELERATE_CUBIC;
    static final android.view.animation.Interpolator DECELERATE_QUINT;
    static java.lang.String TAG;
    static java.lang.String TARGET_REQUEST_CODE_STATE_TAG;
    static java.lang.String TARGET_STATE_TAG;
    static java.lang.String USER_VISIBLE_HINT_TAG;
    static java.lang.String VIEW_STATE_TAG;
    static java.lang.reflect.Field sAnimationListenerField;

    // --- Instance Fields ---
     android.util.SparseArray mActive;
    final java.util.ArrayList mAdded;
     java.util.ArrayList mAvailBackStackIndices;
     java.util.ArrayList mBackStack;
     java.util.ArrayList mBackStackChangeListeners;
     java.util.ArrayList mBackStackIndices;
     androidx.fragment.app.FragmentContainer mContainer;
     java.util.ArrayList mCreatedMenus;
     int mCurState;
     boolean mDestroyed;
     java.lang.Runnable mExecCommit;
     boolean mExecutingActions;
     boolean mHavePendingDeferredStart;
     androidx.fragment.app.FragmentHostCallback mHost;
    private final java.util.concurrent.CopyOnWriteArrayList mLifecycleCallbacks;
     boolean mNeedMenuInvalidate;
     int mNextFragmentIndex;
     java.lang.String mNoTransactionsBecause;
     androidx.fragment.app.Fragment mParent;
     java.util.ArrayList mPendingActions;
     java.util.ArrayList mPostponedTransactions;
     androidx.fragment.app.Fragment mPrimaryNav;
     androidx.fragment.app.FragmentManagerNonConfig mSavedNonConfig;
     android.util.SparseArray mStateArray;
     android.os.Bundle mStateBundle;
     boolean mStateSaved;
     boolean mStopped;
     java.util.ArrayList mTmpAddedFragments;
     java.util.ArrayList mTmpIsPop;
     java.util.ArrayList mTmpRecords;

    static {
        v0 = "FragmentManager";
        androidx.fragment.app.FragmentManagerImpl.TAG = v0; // static java.lang.String
        v0 = "android:target_req_state";
        androidx.fragment.app.FragmentManagerImpl.TARGET_REQUEST_CODE_STATE_TAG = v0; // static java.lang.String
        v0 = "android:target_state";
        androidx.fragment.app.FragmentManagerImpl.TARGET_STATE_TAG = v0; // static java.lang.String
        v0 = "android:user_visible_hint";
        androidx.fragment.app.FragmentManagerImpl.USER_VISIBLE_HINT_TAG = v0; // static java.lang.String
        v0 = "android:view_state";
        androidx.fragment.app.FragmentManagerImpl.VIEW_STATE_TAG = v0; // static java.lang.String
        v0 = 0;
        androidx.fragment.app.FragmentManagerImpl.DEBUG = v0; // static boolean
        v0 = 0;
        androidx.fragment.app.FragmentManagerImpl.sAnimationListenerField = v0; // static java.lang.reflect.Field
        v0 = new android.view.animation.DecelerateInterpolator();
        v1 = 2.5f; // 0x40200000
        v0 = /* new android.view.animation.DecelerateInterpolator(v1); */ android.view.animation.DecelerateInterpolator.<init>(v0, v1);
        androidx.fragment.app.FragmentManagerImpl.DECELERATE_QUINT = v0; // static android.view.animation.Interpolator
        v0 = new android.view.animation.DecelerateInterpolator();
        v2 = 1.5f; // 0x3fc00000
        v0 = /* new android.view.animation.DecelerateInterpolator(v2); */ android.view.animation.DecelerateInterpolator.<init>(v0, v2);
        androidx.fragment.app.FragmentManagerImpl.DECELERATE_CUBIC = v0; // static android.view.animation.Interpolator
        v0 = new android.view.animation.AccelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateInterpolator(v1); */ android.view.animation.AccelerateInterpolator.<init>(v0, v1);
        androidx.fragment.app.FragmentManagerImpl.ACCELERATE_QUINT = v0; // static android.view.animation.Interpolator
        v0 = new android.view.animation.AccelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateInterpolator(v2); */ android.view.animation.AccelerateInterpolator.<init>(v0, v2);
        androidx.fragment.app.FragmentManagerImpl.ACCELERATE_CUBIC = v0; // static android.view.animation.Interpolator
        return;
    }

     void FragmentManagerImpl() {
        v2 = this;
        v2 = /* new androidx.fragment.app.FragmentManager(); */ androidx.fragment.app.FragmentManager.<init>(v2);
        v0 = 0;
        v2.mNextFragmentIndex = v0; // int
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mAdded = v1; // java.util.ArrayList
        v1 = new java.util.concurrent.CopyOnWriteArrayList();
        v1 = /* new java.util.concurrent.CopyOnWriteArrayList(); */ java.util.concurrent.CopyOnWriteArrayList.<init>(v1);
        v2.mLifecycleCallbacks = v1; // java.util.concurrent.CopyOnWriteArrayList
        v2.mCurState = v0; // int
        v0 = 0;
        v2.mStateBundle = v0; // android.os.Bundle
        v2.mStateArray = v0; // android.util.SparseArray
        v0 = new androidx.fragment.app.FragmentManagerImpl$1();
        v0 = /* new androidx.fragment.app.FragmentManagerImpl$1(v2); */ androidx.fragment.app.FragmentManagerImpl$1.<init>(v0, v2);
        v2.mExecCommit = v0; // java.lang.Runnable
        return;
    }

    private void addAddedFragments(androidx.collection.ArraySet p0) {
        v10 = this;
        v11 = p0;
        v0 = v10.mCurState; // int
        v1 = 1;
        if (v0 >= v1) goto L_0014;
        return;
        v1 = 3;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        v1 = v10.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        v8 = v2;
        if (v8 >= v1) goto L_008e;
        v2 = v10.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v8);
        v2 = result;
        v9 = v2;
        v9 = (androidx.fragment.app.Fragment) v0;
        v2 = v9.mState; // int
        if (v2 >= v0) goto L_0088;
        // virtual: androidx.fragment.app.Fragment.getNextAnim -> int
        result = androidx.fragment.app.Fragment.getNextAnim(v9);
        v5 = result;
        // virtual: androidx.fragment.app.Fragment.getNextTransition -> int
        result = androidx.fragment.app.Fragment.getNextTransition(v9);
        v6 = result;
        v7 = 0;
        v2 = v10;
        v3 = v9;
        v4 = v0;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v2, v3, v4, v5, v6, v7);
        v2 = v9.mView; // android.view.View
        if (v2 == null) goto L_0088;
        v2 = v9.mHidden; // boolean
        if (v2 != null) goto L_0088;
        v2 = v9.mIsNewlyAdded; // boolean
        if (v2 == null) goto L_0088;
        // virtual: androidx.collection.ArraySet.add -> boolean
        result = androidx.collection.ArraySet.add(v11, v9);
        v8 = v8 + 1;
        goto L_002e;
        return;
    }

    private void animateRemoveFragment(androidx.fragment.app.Fragment p0, androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator p1, int p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v6.mView; // android.view.View
        v1 = v6.mContainer; // android.view.ViewGroup
        android.view.ViewGroup.startViewTransition(v1, v0);
        androidx.fragment.app.Fragment.setStateAfterAnimating(v6, v8);
        v2 = v7.animation; // android.view.animation.Animation
        if (v2 == null) goto L_006e;
        v2 = new androidx.fragment.app.FragmentManagerImpl$EndViewTransitionAnimator();
        v3 = v7.animation; // android.view.animation.Animation
        v2 = /* new androidx.fragment.app.FragmentManagerImpl$EndViewTransitionAnimator(v3, v1, v0); */ androidx.fragment.app.FragmentManagerImpl$EndViewTransitionAnimator.<init>(v2, v3, v1, v0);
        v3 = v6.mView; // android.view.View
        androidx.fragment.app.Fragment.setAnimatingAway(v6, v3);
        // static: androidx.fragment.app.FragmentManagerImpl.getAnimationListener -> android.view.animation.Animation$AnimationListener
        result = androidx.fragment.app.FragmentManagerImpl.getAnimationListener(v2);
        v3 = result;
        v4 = new androidx.fragment.app.FragmentManagerImpl$2();
        v4 = /* new androidx.fragment.app.FragmentManagerImpl$2(v5, v3, v1, v6); */ androidx.fragment.app.FragmentManagerImpl$2.<init>(v4, v5, v3, v1, v6);
        android.view.animation.Animation.setAnimationListener(v2, v4);
        androidx.fragment.app.FragmentManagerImpl.setHWLayerAnimListenerIfAlpha(v0, v7);
        v4 = v6.mView; // android.view.View
        android.view.View.startAnimation(v4, v2);
        goto L_00a6;
        v2 = v7.animator; // android.animation.Animator
        v3 = v7.animator; // android.animation.Animator
        androidx.fragment.app.Fragment.setAnimator(v6, v3);
        v3 = new androidx.fragment.app.FragmentManagerImpl$3();
        v3 = /* new androidx.fragment.app.FragmentManagerImpl$3(v5, v1, v0, v6); */ androidx.fragment.app.FragmentManagerImpl$3.<init>(v3, v5, v1, v0, v6);
        android.animation.Animator.addListener(v2, v3);
        v3 = v6.mView; // android.view.View
        android.animation.Animator.setTarget(v2, v3);
        v3 = v6.mView; // android.view.View
        androidx.fragment.app.FragmentManagerImpl.setHWLayerAnimListenerIfAlpha(v3, v7);
        android.animation.Animator.start(v2);
        return;
    }

    private void burpActive() {
        v3 = this;
        v0 = v3.mActive; // android.util.SparseArray
        if (v0 == null) goto L_0044;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0044;
        v1 = v3.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        if (v1 != null) goto L_003e;
        v1 = v3.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.keyAt -> int
        result = android.util.SparseArray.keyAt(v1, v0);
        v2 = result;
        android.util.SparseArray.delete(v1, v2);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private void checkStateLoss() {
        v3 = this;
        // virtual: androidx.fragment.app.FragmentManagerImpl.isStateSaved -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.isStateSaved(v3);
        v0 = result;
        if (v0 != null) goto L_004e;
        v0 = v3.mNoTransactionsBecause; // java.lang.String
        if (v0 != null) goto L_001a;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Can not perform this action inside of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mNoTransactionsBecause; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Can not perform this action after onSaveInstanceState";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void cleanupExec() {
        v1 = this;
        v0 = 0;
        v1.mExecutingActions = v0; // boolean
        v0 = v1.mTmpIsPop; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        v0 = v1.mTmpRecords; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        return;
    }

    private void dispatchStateChange(int p0) {
        v2 = this;
        v3 = p0;
        v0 = 1;
        v1 = 0;
        v2.mExecutingActions = v0; // boolean
        androidx.fragment.app.FragmentManagerImpl.moveToState(v2, v3, v1);
        v2.mExecutingActions = v1; // boolean
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v2);
        return;
        v0 = exception;
        v2.mExecutingActions = v1; // boolean
        throw v0;
    }

    private void endAnimatingAwayFragments() {
        v12 = this;
        v0 = v12.mActive; // android.util.SparseArray
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_00a4;
        v2 = v12.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        if (v2 == null) goto L_009e;
        // virtual: androidx.fragment.app.Fragment.getAnimatingAway -> android.view.View
        result = androidx.fragment.app.Fragment.getAnimatingAway(v2);
        v3 = result;
        if (v3 == null) goto L_0082;
        // virtual: androidx.fragment.app.Fragment.getStateAfterAnimating -> int
        result = androidx.fragment.app.Fragment.getStateAfterAnimating(v2);
        v9 = result;
        // virtual: androidx.fragment.app.Fragment.getAnimatingAway -> android.view.View
        result = androidx.fragment.app.Fragment.getAnimatingAway(v2);
        v10 = result;
        // virtual: android.view.View.getAnimation -> android.view.animation.Animation
        result = android.view.View.getAnimation(v10);
        v11 = result;
        if (v11 == null) goto L_0066;
        android.view.animation.Animation.cancel(v11);
        android.view.View.clearAnimation(v10);
        v3 = 0;
        androidx.fragment.app.Fragment.setAnimatingAway(v2, v3);
        v6 = 0;
        v7 = 0;
        v8 = 0;
        v3 = v12;
        v4 = v2;
        v5 = v9;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v3, v4, v5, v6, v7, v8);
        goto L_009e;
        // virtual: androidx.fragment.app.Fragment.getAnimator -> android.animation.Animator
        result = androidx.fragment.app.Fragment.getAnimator(v2);
        v3 = result;
        if (v3 == null) goto L_009e;
        // virtual: androidx.fragment.app.Fragment.getAnimator -> android.animation.Animator
        result = androidx.fragment.app.Fragment.getAnimator(v2);
        v3 = result;
        android.animation.Animator.end(v3);
        v1 = v1 + 1;
        goto L_001a;
        return;
    }

    private void ensureExecReady(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mExecutingActions; // boolean
        if (v0 != null) goto L_00aa;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0098;
        // static: android.os.Looper.myLooper -> android.os.Looper
        result = android.os.Looper.myLooper();
        v0 = result;
        v1 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getHandler -> android.os.Handler
        result = androidx.fragment.app.FragmentHostCallback.getHandler(v1);
        v1 = result;
        // virtual: android.os.Handler.getLooper -> android.os.Looper
        result = android.os.Handler.getLooper(v1);
        v1 = result;
        if (v0 != v1) goto L_0086;
        if (v3 != null) goto L_0042;
        androidx.fragment.app.FragmentManagerImpl.checkStateLoss(v2);
        v0 = v2.mTmpRecords; // java.util.ArrayList
        if (v0 != null) goto L_0066;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mTmpRecords = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mTmpIsPop = v0; // java.util.ArrayList
        v0 = 1;
        v2.mExecutingActions = v0; // boolean
        v0 = 0;
        v1 = 0;
        androidx.fragment.app.FragmentManagerImpl.executePostponedTransaction(v2, v1, v1);
        v2.mExecutingActions = v0; // boolean
        return;
        v1 = exception;
        v2.mExecutingActions = v0; // boolean
        throw v1;
        v0 = new java.lang.IllegalStateException();
        v1 = "Must be called from main thread of fragment host";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Fragment host has been destroyed";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "FragmentManager is already executing transactions";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private static void executeOps(java.util.ArrayList p0, java.util.ArrayList p1, int p2, int p3) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v0 = v7;
        if (v0 >= v8) goto L_006a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v0);
        v1 = result;
        v1 = (androidx.fragment.app.BackStackRecord) v0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v6, v0);
        v2 = result;
        v2 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v2);
        v2 = result;
        v3 = 1;
        if (v2 == null) goto L_0058;
        v4 = -1;
        androidx.fragment.app.BackStackRecord.bumpBackStackNesting(v1, v4);
        v4 = v8 + -1;
        if (v0 != v4) goto L_004e;
        goto L_0050;
        v3 = 0;
        androidx.fragment.app.BackStackRecord.executePopOps(v1, v3);
        goto L_0064;
        androidx.fragment.app.BackStackRecord.bumpBackStackNesting(v1, v3);
        androidx.fragment.app.BackStackRecord.executeOps(v1);
        v0 = v0 + 1;
        goto L_0012;
        return;
    }

    private void executeOpsTogether(java.util.ArrayList p0, java.util.ArrayList p1, int p2, int p3) {
        v17 = this;
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v21 = p3;
        v6 = v17;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        v10 = v21;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v9);
        v0 = result;
        v0 = (androidx.fragment.app.BackStackRecord) v0;
        v11 = v0.mReorderingAllowed; // boolean
        v0 = 0;
        v1 = v6.mTmpAddedFragments; // java.util.ArrayList
        if (v1 != null) goto L_0052;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v6.mTmpAddedFragments = v1; // java.util.ArrayList
        goto L_0058;
        java.util.ArrayList.clear(v1);
        v1 = v6.mTmpAddedFragments; // java.util.ArrayList
        v2 = v6.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.addAll -> boolean
        result = java.util.ArrayList.addAll(v1, v2);
        result = androidx.fragment.app.FragmentManagerImpl.getPrimaryNavigationFragment(v17); // androidx.fragment.app.Fragment
        v1 = result;
        v2 = v20;
        v12 = v0;
        v13 = v1;
        v14 = 1;
        if (v2 >= v10) goto L_00d6;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v2);
        v0 = result;
        v0 = (androidx.fragment.app.BackStackRecord) v0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v2);
        v1 = result;
        v1 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v1);
        v1 = result;
        if (v1 != null) goto L_00b0;
        v3 = v6.mTmpAddedFragments; // java.util.ArrayList
        // virtual: androidx.fragment.app.BackStackRecord.expandOps -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.BackStackRecord.expandOps(v0, v3, v13);
        v3 = result;
        v13 = v3;
        goto L_00be;
        v3 = v6.mTmpAddedFragments; // java.util.ArrayList
        // virtual: androidx.fragment.app.BackStackRecord.trackAddedFragmentsInPop -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.BackStackRecord.trackAddedFragmentsInPop(v0, v3, v13);
        v3 = result;
        v13 = v3;
        if (v12 != null) goto L_00ce;
        v3 = v0.mAddToBackStack; // boolean
        if (v3 == null) goto L_00cc;
        goto L_00ce;
        v14 = 0;
        v12 = v14;
        v2 = v2 + 1;
        goto L_0076;
        v0 = v6.mTmpAddedFragments; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        if (v11 != null) goto L_0100;
        v5 = 0;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v20;
        v4 = v21;
        androidx.fragment.app.FragmentTransition.startTransitions(v0, v1, v2, v3, v4, v5);
        androidx.fragment.app.FragmentManagerImpl.executeOps(v18, v19, v20, v21);
        v15 = v21;
        if (v11 == null) goto L_014a;
        v0 = new androidx.collection.ArraySet();
        v0 = /* new androidx.collection.ArraySet(); */ androidx.collection.ArraySet.<init>(v0);
        v5 = v0;
        androidx.fragment.app.FragmentManagerImpl.addAddedFragments(v6, v5);
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v20;
        v4 = v21;
        v16 = v5;
        result = androidx.fragment.app.FragmentManagerImpl.postponePostponableTransactions(v0, v1, v2, v3, v4, v5); // int
        v15 = result;
        v0 = v16;
        androidx.fragment.app.FragmentManagerImpl.makeRemovedFragmentsInvisible(v6, v0);
        if (v15 == v9) goto L_0176;
        if (v11 == null) goto L_0176;
        v5 = 1;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v20;
        v4 = v15;
        androidx.fragment.app.FragmentTransition.startTransitions(v0, v1, v2, v3, v4, v5);
        v0 = v6.mCurState; // int
        androidx.fragment.app.FragmentManagerImpl.moveToState(v6, v0, v14);
        v0 = v20;
        if (v0 >= v10) goto L_01c6;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v0);
        v1 = result;
        v1 = (androidx.fragment.app.BackStackRecord) v0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v0);
        v2 = result;
        v2 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v2);
        v2 = result;
        if (v2 == null) goto L_01ba;
        v3 = v1.mIndex; // int
        if (v3 < 0) goto L_01ba;
        v3 = v1.mIndex; // int
        androidx.fragment.app.FragmentManagerImpl.freeBackStackIndex(v6, v3);
        v3 = -1;
        v1.mIndex = v3; // int
        androidx.fragment.app.BackStackRecord.runOnCommitRunnables(v1);
        v0 = v0 + 1;
        goto L_017a;
        if (v12 == null) goto L_01d0;
        androidx.fragment.app.FragmentManagerImpl.reportBackStackChanged(v17);
        return;
    }

    private void executePostponedTransaction(java.util.ArrayList p0, java.util.ArrayList p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mPostponedTransactions; // java.util.ArrayList
        v1 = 0;
        if (v0 != null) goto L_001a;
        v0 = 0;
        goto L_0022;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v2 = 0;
        if (v2 >= v0) goto L_00fa;
        v3 = v7.mPostponedTransactions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener) v0;
        v4 = -1;
        if (v8 == null) goto L_0076;
        v5 = v3.mIsBack; // boolean
        if (v5 != null) goto L_0076;
        v5 = v3.mRecord; // androidx.fragment.app.BackStackRecord
        // virtual: java.util.ArrayList.indexOf -> int
        result = java.util.ArrayList.indexOf(v8, v5);
        v5 = result;
        if (v5 == v4) goto L_0076;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v5);
        v6 = result;
        v6 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v6);
        v6 = result;
        if (v6 == null) goto L_0076;
        androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.cancelTransaction(v3);
        goto L_00f4;
        // virtual: androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.isReady -> boolean
        result = androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.isReady(v3);
        v5 = result;
        if (v5 != null) goto L_009e;
        if (v8 == null) goto L_00f4;
        v5 = v3.mRecord; // androidx.fragment.app.BackStackRecord
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v6 = result;
        // virtual: androidx.fragment.app.BackStackRecord.interactsWith -> boolean
        result = androidx.fragment.app.BackStackRecord.interactsWith(v5, v8, v1, v6);
        v5 = result;
        if (v5 == null) goto L_00f4;
        v5 = v7.mPostponedTransactions; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v5, v2);
        v2 = v2 + -1;
        v0 = v0 + -1;
        if (v8 == null) goto L_00ee;
        v5 = v3.mIsBack; // boolean
        if (v5 != null) goto L_00ee;
        v5 = v3.mRecord; // androidx.fragment.app.BackStackRecord
        // virtual: java.util.ArrayList.indexOf -> int
        result = java.util.ArrayList.indexOf(v8, v5);
        v5 = result;
        v6 = v5;
        if (v5 == v4) goto L_00ee;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v6);
        v4 = result;
        v4 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v4);
        v4 = result;
        if (v4 == null) goto L_00ee;
        androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.cancelTransaction(v3);
        goto L_00f4;
        androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.completeTransaction(v3);
        v2 = v2 + 1;
        goto L_0024;
        return;
    }

    private androidx.fragment.app.Fragment findFragmentUnder(androidx.fragment.app.Fragment p0) {
        v7 = this;
        v8 = p0;
        v0 = v8.mContainer; // android.view.ViewGroup
        v1 = v8.mView; // android.view.View
        v2 = 0;
        if (v0 == null) goto L_005a;
        if (v1 != null) goto L_001c;
        goto L_005a;
        v3 = v7.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.indexOf -> int
        result = java.util.ArrayList.indexOf(v3, v8);
        v3 = result;
        v4 = v3 + -1;
        if (v4 < 0) goto L_0058;
        v5 = v7.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (androidx.fragment.app.Fragment) v0;
        v6 = v5.mContainer; // android.view.ViewGroup
        if (v6 != v0) goto L_0052;
        v6 = v5.mView; // android.view.View
        if (v6 == null) goto L_0052;
        return v5;
        v4 = v4 + -1;
        goto L_002c;
        return v2;
        return v2;
    }

    private void forcePostponedTransactions() {
        v2 = this;
        v0 = v2.mPostponedTransactions; // java.util.ArrayList
        if (v0 == null) goto L_0036;
        v0 = v2.mPostponedTransactions; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0036;
        v0 = v2.mPostponedTransactions; // java.util.ArrayList
        v1 = 0;
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v0, v1);
        v0 = result;
        v0 = (androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener) v0;
        androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.completeTransaction(v0);
        goto L_000c;
        return;
    }

    private boolean generateOpsForPendingActions(java.util.ArrayList p0, java.util.ArrayList p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = 0;
        synchronized (v4) {
        v1 = v4.mPendingActions; // java.util.ArrayList
        if (v1 == null) goto L_007c;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 != null) goto L_0026;
        goto L_007c;
        v1 = v4.mPendingActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0058;
        v3 = v4.mPendingActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.FragmentManagerImpl$OpGenerator) v0;
        // interface: androidx.fragment.app.FragmentManagerImpl$OpGenerator.generateOps -> boolean
        result = androidx.fragment.app.FragmentManagerImpl$OpGenerator.generateOps(v3, v5, v6);
        v3 = result;
        v0 |= v3;
        v2 = v2 + 1;
        goto L_0034;
        v2 = v4.mPendingActions; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        v2 = v4.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getHandler -> android.os.Handler
        result = androidx.fragment.app.FragmentHostCallback.getHandler(v2);
        v2 = result;
        v3 = v4.mExecCommit; // java.lang.Runnable
        android.os.Handler.removeCallbacks(v2, v3);
        } // end synchronized v4
        return v0;
        v1 = 0;
        } // end synchronized v4
        return v1;
        v1 = exception;
        } // end synchronized v4
        throw v1;
    }

    private static android.view.animation.Animation$AnimationListener getAnimationListener(android.view.animation.Animation p0) {
        v4 = p0;
        v0 = "FragmentManager";
        v1 = 0;
        v2 = androidx.fragment.app.FragmentManagerImpl.sAnimationListenerField; // static java.lang.reflect.Field
        if (v2 != null) goto L_0032;
        v2 = android.view.animation.Animation.class;
        v3 = "mListener";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v3);
        v2 = result;
        androidx.fragment.app.FragmentManagerImpl.sAnimationListenerField = v2; // static java.lang.reflect.Field
        v3 = 1;
        java.lang.reflect.Field.setAccessible(v2, v3);
        v2 = androidx.fragment.app.FragmentManagerImpl.sAnimationListenerField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v2, v4);
        v2 = result;
        v2 = (android.view.animation.Animation$AnimationListener) v0;
        v1 = v2;
        goto L_0066;
        v2 = exception;
        v3 = "Cannot access Animation's mListener field";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v3, v2);
        goto L_0066;
        v2 = exception;
        v3 = "No field with the name mListener is found in Animation class";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v3, v2);
        goto L_0044;
        return v1;
    }

    static androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator makeFadeAnimation(android.content.Context p0, float p1, float p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = new android.view.animation.AlphaAnimation();
        v0 = /* new android.view.animation.AlphaAnimation(v4, v5); */ android.view.animation.AlphaAnimation.<init>(v0, v4, v5);
        v1 = androidx.fragment.app.FragmentManagerImpl.DECELERATE_CUBIC; // static android.view.animation.Interpolator
        android.view.animation.AlphaAnimation.setInterpolator(v0, v1);
        v1 = 220L;
        android.view.animation.AlphaAnimation.setDuration(v0, v1, v2);
        v1 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v1 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v0); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v1, v0);
        return v1;
    }

    static androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator makeOpenCloseAnimation(android.content.Context p0, float p1, float p2, float p3, float p4) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v15 = p4;
        v0 = new android.view.animation.AnimationSet();
        v1 = 0;
        v0 = /* new android.view.animation.AnimationSet(v1); */ android.view.animation.AnimationSet.<init>(v0, v1);
        v10 = new android.view.animation.ScaleAnimation();
        v6 = 1;
        v7 = 0.5f; // 0x3f000000
        v8 = 1;
        v9 = 0.5f; // 0x3f000000
        v1 = v10;
        v2 = v12;
        v3 = v13;
        v4 = v12;
        v5 = v13;
        android.view.animation.ScaleAnimation.<init>(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        v2 = androidx.fragment.app.FragmentManagerImpl.DECELERATE_QUINT; // static android.view.animation.Interpolator
        android.view.animation.ScaleAnimation.setInterpolator(v1, v2);
        v2 = 220L;
        android.view.animation.ScaleAnimation.setDuration(v1, v2, v3);
        android.view.animation.AnimationSet.addAnimation(v0, v1);
        v4 = new android.view.animation.AlphaAnimation();
        v4 = /* new android.view.animation.AlphaAnimation(v14, v15); */ android.view.animation.AlphaAnimation.<init>(v4, v14, v15);
        v5 = androidx.fragment.app.FragmentManagerImpl.DECELERATE_CUBIC; // static android.view.animation.Interpolator
        android.view.animation.AlphaAnimation.setInterpolator(v4, v5);
        android.view.animation.AlphaAnimation.setDuration(v4, v2, v3);
        android.view.animation.AnimationSet.addAnimation(v0, v4);
        v2 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v2 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v0); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v2, v0);
        return v2;
    }

    private void makeRemovedFragmentsInvisible(androidx.collection.ArraySet p0) {
        v5 = this;
        v6 = p0;
        // virtual: androidx.collection.ArraySet.size -> int
        result = androidx.collection.ArraySet.size(v6);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004c;
        // virtual: androidx.collection.ArraySet.valueAt -> java.lang.Object
        result = androidx.collection.ArraySet.valueAt(v6, v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        v3 = v2.mAdded; // boolean
        if (v3 != null) goto L_0046;
        // virtual: androidx.fragment.app.Fragment.getView -> android.view.View
        result = androidx.fragment.app.Fragment.getView(v2);
        v3 = result;
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v3);
        v4 = result;
        v2.mPostponedAlpha = v4; // float
        v4 = 0;
        android.view.View.setAlpha(v3, v4);
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

    static boolean modifiesAlpha(android.animation.Animator p0) {
        v7 = p0;
        v0 = 0;
        if (v7 != null) goto L_000c;
        return v0;
        v1 = (v7 instanceof android.animation.ValueAnimator) ? 1 : 0;
        v2 = 1;
        if (v1 == null) goto L_0054;
        v1 = v7;
        v1 = (android.animation.ValueAnimator) v0;
        // virtual: android.animation.ValueAnimator.getValues -> android.animation.PropertyValuesHolder[]
        result = android.animation.ValueAnimator.getValues(v1);
        v3 = result;
        v4 = 0;
        v5 = v3.length;
        if (v4 >= v5) goto L_0052;
        v5 = v0[v3];
        // virtual: android.animation.PropertyValuesHolder.getPropertyName -> java.lang.String
        result = android.animation.PropertyValuesHolder.getPropertyName(v5);
        v5 = result;
        v6 = "alpha";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v5);
        v5 = result;
        if (v5 == null) goto L_004c;
        return v2;
        v4 = v4 + 1;
        goto L_0026;
        goto L_0098;
        v1 = (v7 instanceof android.animation.AnimatorSet) ? 1 : 0;
        if (v1 == null) goto L_0098;
        v1 = v7;
        v1 = (android.animation.AnimatorSet) v0;
        // virtual: android.animation.AnimatorSet.getChildAnimations -> java.util.ArrayList
        result = android.animation.AnimatorSet.getChildAnimations(v1);
        v1 = result;
        v3 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v4 = result;
        if (v3 >= v4) goto L_009a;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v3);
        v4 = result;
        v4 = (android.animation.Animator) v0;
        // static: androidx.fragment.app.FragmentManagerImpl.modifiesAlpha -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.modifiesAlpha(v4);
        v4 = result;
        if (v4 == null) goto L_0092;
        return v2;
        v3 = v3 + 1;
        goto L_006c;
        return v0;
    }

    static boolean modifiesAlpha(androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator p0) {
        v4 = p0;
        v0 = v4.animation; // android.view.animation.Animation
        v0 = (v0 instanceof android.view.animation.AlphaAnimation) ? 1 : 0;
        v1 = 1;
        if (v0 == null) goto L_0014;
        return v1;
        v0 = v4.animation; // android.view.animation.Animation
        v0 = (v0 instanceof android.view.animation.AnimationSet) ? 1 : 0;
        if (v0 == null) goto L_005a;
        v0 = v4.animation; // android.view.animation.Animation
        v0 = (android.view.animation.AnimationSet) v0;
        // virtual: android.view.animation.AnimationSet.getAnimations -> java.util.List
        result = android.view.animation.AnimationSet.getAnimations(v0);
        v0 = result;
        v2 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v3 = result;
        if (v2 >= v3) goto L_0056;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v2);
        v3 = result;
        v3 = (v3 instanceof android.view.animation.AlphaAnimation) ? 1 : 0;
        if (v3 == null) goto L_0050;
        return v1;
        v2 = v2 + 1;
        goto L_0032;
        v1 = 0;
        return v1;
        v0 = v4.animator; // android.animation.Animator
        // static: androidx.fragment.app.FragmentManagerImpl.modifiesAlpha -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.modifiesAlpha(v0);
        v0 = result;
        return v0;
    }

    private boolean popBackStackImmediate(java.lang.String p0, int p1, int p2) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v9);
        v0 = 1;
        androidx.fragment.app.FragmentManagerImpl.ensureExecReady(v9, v0);
        v1 = v9.mPrimaryNav; // androidx.fragment.app.Fragment
        if (v1 == null) goto L_0048;
        if (v11 >= 0) goto L_0048;
        if (v10 != null) goto L_0048;
        // virtual: androidx.fragment.app.Fragment.peekChildFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.peekChildFragmentManager(v1);
        v1 = result;
        if (v1 == null) goto L_0048;
        // virtual: androidx.fragment.app.FragmentManager.popBackStackImmediate -> boolean
        result = androidx.fragment.app.FragmentManager.popBackStackImmediate(v1);
        v2 = result;
        if (v2 == null) goto L_0048;
        return v0;
        v4 = v9.mTmpRecords; // java.util.ArrayList
        v5 = v9.mTmpIsPop; // java.util.ArrayList
        v3 = v9;
        v6 = v10;
        v7 = v11;
        v8 = v12;
        result = androidx.fragment.app.FragmentManagerImpl.popBackStackState(v3, v4, v5, v6, v7, v8); // boolean
        v1 = result;
        if (v1 == null) goto L_0088;
        v9.mExecutingActions = v0; // boolean
        v0 = v9.mTmpRecords; // java.util.ArrayList
        v2 = v9.mTmpIsPop; // java.util.ArrayList
        androidx.fragment.app.FragmentManagerImpl.removeRedundantOperationsAndExecute(v9, v0, v2);
        androidx.fragment.app.FragmentManagerImpl.cleanupExec(v9);
        goto L_0088;
        v0 = exception;
        androidx.fragment.app.FragmentManagerImpl.cleanupExec(v9);
        throw v0;
        androidx.fragment.app.FragmentManagerImpl.doPendingDeferredStart(v9);
        androidx.fragment.app.FragmentManagerImpl.burpActive(v9);
        return v1;
    }

    private int postponePostponableTransactions(java.util.ArrayList p0, java.util.ArrayList p1, int p2, int p3, androidx.collection.ArraySet p4) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v0 = v12;
        v1 = v12 + -1;
        if (v1 < v11) goto L_00cc;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v1);
        v2 = result;
        v2 = (androidx.fragment.app.BackStackRecord) v0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v10, v1);
        v3 = result;
        v3 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v3);
        v3 = result;
        // virtual: androidx.fragment.app.BackStackRecord.isPostponed -> boolean
        result = androidx.fragment.app.BackStackRecord.isPostponed(v2);
        v4 = result;
        v5 = 0;
        if (v4 == null) goto L_0064;
        v4 = v1 + 1;
        // virtual: androidx.fragment.app.BackStackRecord.interactsWith -> boolean
        result = androidx.fragment.app.BackStackRecord.interactsWith(v2, v9, v4, v12);
        v4 = result;
        if (v4 != null) goto L_0064;
        v4 = 1;
        goto L_0066;
        v4 = 0;
        if (v4 == null) goto L_00c6;
        v6 = v8.mPostponedTransactions; // java.util.ArrayList
        if (v6 != null) goto L_0080;
        v6 = new java.util.ArrayList();
        v6 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v6);
        v8.mPostponedTransactions = v6; // java.util.ArrayList
        v6 = new androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener();
        v6 = /* new androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener(v2, v3); */ androidx.fragment.app.FragmentManagerImpl$StartEnterTransitionListener.<init>(v6, v2, v3);
        v7 = v8.mPostponedTransactions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v6);
        androidx.fragment.app.BackStackRecord.setOnStartPostponedListener(v2, v6);
        if (v3 == null) goto L_00a6;
        androidx.fragment.app.BackStackRecord.executeOps(v2);
        goto L_00ac;
        androidx.fragment.app.BackStackRecord.executePopOps(v2, v5);
        v0 = v0 + -1;
        if (v1 == v0) goto L_00c0;
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v9, v1);
        java.util.ArrayList.add(v9, v0, v2);
        androidx.fragment.app.FragmentManagerImpl.addAddedFragments(v8, v13);
        v1 = v1 + -1;
        goto L_001e;
        return v0;
    }

    private void removeRedundantOperationsAndExecute(java.util.ArrayList p0, java.util.ArrayList p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        if (v7 == null) goto L_00ec;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v7);
        v0 = result;
        if (v0 == null) goto L_001e;
        goto L_00ec;
        if (v8 == null) goto L_00da;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v0 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v1 = result;
        if (v0 != v1) goto L_00da;
        androidx.fragment.app.FragmentManagerImpl.executePostponedTransaction(v6, v7, v8);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_00ce;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v2);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord) v0;
        v3 = v3.mReorderingAllowed; // boolean
        if (v3 != null) goto L_00c8;
        if (v1 == v2) goto L_006a;
        androidx.fragment.app.FragmentManagerImpl.executeOpsTogether(v6, v7, v8, v1, v2);
        v4 = v2 + 1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v2);
        v5 = result;
        v5 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v5);
        v5 = result;
        if (v5 == null) goto L_00bc;
        if (v4 >= v0) goto L_00bc;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v4);
        v5 = result;
        v5 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v5);
        v5 = result;
        if (v5 == null) goto L_00bc;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v4);
        v5 = result;
        v5 = (androidx.fragment.app.BackStackRecord) v0;
        v5 = v5.mReorderingAllowed; // boolean
        if (v5 != null) goto L_00bc;
        v4 = v4 + 1;
        goto L_0086;
        androidx.fragment.app.FragmentManagerImpl.executeOpsTogether(v6, v7, v8, v2, v4);
        v1 = v4;
        v2 = v4 + -1;
        v2 = v2 + 1;
        goto L_0048;
        if (v1 == v0) goto L_00d8;
        androidx.fragment.app.FragmentManagerImpl.executeOpsTogether(v6, v7, v8, v1, v0);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Internal error with the back stack records";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        return;
    }

    public static int reverseTransit(int p0) {
        v1 = p0;
        v0 = 0;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0020;
        v0 = 4097;
        goto L_0020;
        v0 = 4099;
        goto L_0020;
        v0 = 8194;
        return v0;
        v4097 = v0;
        v0 = v8194;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

    private static void setHWLayerAnimListenerIfAlpha(android.view.View p0, androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator p1) {
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0068;
        if (v4 != null) goto L_0012;
        goto L_0068;
        // static: androidx.fragment.app.FragmentManagerImpl.shouldRunOnHWLayer -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.shouldRunOnHWLayer(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0066;
        v0 = v4.animator; // android.animation.Animator
        if (v0 == null) goto L_003c;
        v0 = v4.animator; // android.animation.Animator
        v1 = new androidx.fragment.app.FragmentManagerImpl$AnimatorOnHWLayerIfNeededListener();
        v1 = /* new androidx.fragment.app.FragmentManagerImpl$AnimatorOnHWLayerIfNeededListener(v3); */ androidx.fragment.app.FragmentManagerImpl$AnimatorOnHWLayerIfNeededListener.<init>(v1, v3);
        android.animation.Animator.addListener(v0, v1);
        goto L_0066;
        v0 = v4.animation; // android.view.animation.Animation
        // static: androidx.fragment.app.FragmentManagerImpl.getAnimationListener -> android.view.animation.Animation$AnimationListener
        result = androidx.fragment.app.FragmentManagerImpl.getAnimationListener(v0);
        v0 = result;
        v1 = 2;
        v2 = 0;
        android.view.View.setLayerType(v3, v1, v2);
        v1 = v4.animation; // android.view.animation.Animation
        v2 = new androidx.fragment.app.FragmentManagerImpl$AnimateOnHWLayerIfNeededListener();
        v2 = /* new androidx.fragment.app.FragmentManagerImpl$AnimateOnHWLayerIfNeededListener(v3, v0); */ androidx.fragment.app.FragmentManagerImpl$AnimateOnHWLayerIfNeededListener.<init>(v2, v3, v0);
        android.view.animation.Animation.setAnimationListener(v1, v2);
        return;
        return;
    }

    private static void setRetaining(androidx.fragment.app.FragmentManagerNonConfig p0) {
        v4 = p0;
        if (v4 != null) goto L_000a;
        return;
        // virtual: androidx.fragment.app.FragmentManagerNonConfig.getFragments -> java.util.List
        result = androidx.fragment.app.FragmentManagerNonConfig.getFragments(v4);
        v0 = result;
        if (v0 == null) goto L_003e;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_003e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        v3 = 1;
        v2.mRetaining = v3; // boolean
        goto L_001e;
        // virtual: androidx.fragment.app.FragmentManagerNonConfig.getChildNonConfigs -> java.util.List
        result = androidx.fragment.app.FragmentManagerNonConfig.getChildNonConfigs(v4);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v1);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (androidx.fragment.app.FragmentManagerNonConfig) v0;
        androidx.fragment.app.FragmentManagerImpl.setRetaining(v3);
        goto L_0052;
        return;
    }

    static boolean shouldRunOnHWLayer(android.view.View p0, androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        if (v3 == null) goto L_004c;
        if (v4 != null) goto L_0014;
        goto L_004c;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v1 < v2) goto L_0048;
        // virtual: android.view.View.getLayerType -> int
        result = android.view.View.getLayerType(v3);
        v1 = result;
        if (v1 != null) goto L_0048;
        // static: androidx.core.view.ViewCompat.hasOverlappingRendering -> boolean
        result = androidx.core.view.ViewCompat.hasOverlappingRendering(v3);
        v1 = result;
        if (v1 == null) goto L_0048;
        // static: androidx.fragment.app.FragmentManagerImpl.modifiesAlpha -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.modifiesAlpha(v4);
        v1 = result;
        if (v1 == null) goto L_0048;
        v0 = 1;
        goto L_004a;
        return v0;
        return v0;
    }

    private void throwException(java.lang.RuntimeException p0) {
        v8 = this;
        v9 = p0;
        // virtual: java.lang.RuntimeException.getMessage -> java.lang.String
        result = java.lang.RuntimeException.getMessage(v9);
        v0 = result;
        v1 = "FragmentManager";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        v0 = "Activity state:";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        v0 = new androidx.core.util.LogWriter();
        v0 = /* new androidx.core.util.LogWriter(v1); */ androidx.core.util.LogWriter.<init>(v0, v1);
        v2 = new java.io.PrintWriter();
        v2 = /* new java.io.PrintWriter(v0); */ java.io.PrintWriter.<init>(v2, v0);
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        v4 = "Failed dumping state";
        v5 = 0;
        v6 = 0;
        v7 = "  ";
        if (v3 == null) goto L_006a;
        v5 = new java.lang.String[v5];
        androidx.fragment.app.FragmentHostCallback.onDump(v3, v7, v6, v2, v5);
        goto L_0068;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v4, v3);
        goto L_007e;
        v3 = new java.lang.String[v5];
        androidx.fragment.app.FragmentManagerImpl.dump(v8, v7, v6, v2, v3);
        goto L_007e;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v4, v3);
        throw v9;
    }

    public static int transitToStyleIndex(int p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = -1;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_003c;
        if (v3 == null) goto L_001a;
        v1 = 3;
        goto L_001c;
        v1 = 4;
        v0 = v1;
        goto L_003c;
        if (v3 == null) goto L_0028;
        v1 = 5;
        goto L_002a;
        v1 = 6;
        v0 = v1;
        goto L_003c;
        if (v3 == null) goto L_0036;
        v1 = 1;
        goto L_0038;
        v1 = 2;
        v0 = v1;
        return v0;
        v4097 = v0;
        v0 = v8194;
        v0 = 0;
        v0 = result;
        v0 = v0;
    }

     void method_26715() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackStack; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mBackStack = v0; // java.util.ArrayList
        v0 = v1.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    public void method_26716() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0044;
        v0 = "FragmentManager";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "add: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v1);
        androidx.fragment.app.FragmentManagerImpl.makeActive(v3, v4);
        v0 = v4.mDetached; // boolean
        if (v0 != null) goto L_00e2;
        v0 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v4);
        v0 = result;
        if (v0 != null) goto L_00b2;
        v0 = v3.mAdded; // java.util.ArrayList
        synchronized (v0) {
        v1 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v4);
        } // end synchronized v0
        v0 = 1;
        v4.mAdded = v0; // boolean
        v1 = 0;
        v4.mRemoving = v1; // boolean
        v2 = v4.mView; // android.view.View
        if (v2 != null) goto L_008c;
        v4.mHiddenChanged = v1; // boolean
        v1 = v4.mHasMenu; // boolean
        if (v1 == null) goto L_00a0;
        v1 = v4.mMenuVisible; // boolean
        if (v1 == null) goto L_00a0;
        v3.mNeedMenuInvalidate = v0; // boolean
        if (v5 == null) goto L_00e2;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v3, v4);
        goto L_00e2;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment already added: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        return;
    }

    public void method_26717() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackStackChangeListeners; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mBackStackChangeListeners = v0; // java.util.ArrayList
        v0 = v1.mBackStackChangeListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    public void method_26718() {
        v4 = this;
        v5 = v10;
        synchronized (v4) {
        v0 = v4.mAvailBackStackIndices; // java.util.ArrayList
        if (v0 == null) goto L_009c;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 > 0) goto L_0020;
        goto L_009c;
        v0 = v4.mAvailBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v1 = v1 + -1;
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v0, v1);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_008e;
        v1 = "FragmentManager";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Adding back stack index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        v3 = " with ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v2);
        v1 = v4.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v1, v0, v5);
        } // end synchronized v4
        return v0;
        v0 = v4.mBackStackIndices; // java.util.ArrayList
        if (v0 != null) goto L_00b2;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v4.mBackStackIndices = v0; // java.util.ArrayList
        v0 = v4.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_0108;
        v1 = "FragmentManager";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Setting back stack index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        v3 = " to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v2);
        v1 = v4.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v5);
        } // end synchronized v4
        return v0;
        v0 = exception;
        } // end synchronized v4
        throw v0;
    }

    public void method_26720() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_0026;
        v2.mHost = v3; // androidx.fragment.app.FragmentHostCallback
        v2.mContainer = v4; // androidx.fragment.app.FragmentContainer
        v2.mParent = v5; // androidx.fragment.app.Fragment
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Already attached";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_26721() {
        v3 = this;
        v4 = v9;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0040;
        v0 = "FragmentManager";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "attach: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v1);
        v0 = v4.mDetached; // boolean
        if (v0 == null) goto L_0102;
        v0 = 0;
        v4.mDetached = v0; // boolean
        v0 = v4.mAdded; // boolean
        if (v0 != null) goto L_0102;
        v0 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v4);
        v0 = result;
        if (v0 != null) goto L_00d2;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_009e;
        v0 = "FragmentManager";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "add from attach: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v1);
        v0 = v3.mAdded; // java.util.ArrayList
        synchronized (v0) {
        v1 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v4);
        } // end synchronized v0
        v0 = 1;
        v4.mAdded = v0; // boolean
        v1 = v4.mHasMenu; // boolean
        if (v1 == null) goto L_0102;
        v1 = v4.mMenuVisible; // boolean
        if (v1 == null) goto L_0102;
        v3.mNeedMenuInvalidate = v0; // boolean
        goto L_0102;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment already added: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        return;
    }

    public void method_26722() {
        v1 = this;
        v0 = new androidx.fragment.app.BackStackRecord();
        v0 = /* new androidx.fragment.app.BackStackRecord(v1); */ androidx.fragment.app.BackStackRecord.<init>(v0, v1);
        return v0;
    }

     void method_26726() {
        v9 = this;
        v10 = v18;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        if (v11 == null) goto L_0020;
        androidx.fragment.app.BackStackRecord.executePopOps(v10, v13);
        goto L_0026;
        androidx.fragment.app.BackStackRecord.executeOps(v10);
        v0 = new java.util.ArrayList();
        v1 = 1;
        v0 = /* new java.util.ArrayList(v1); */ java.util.ArrayList.<init>(v0, v1);
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(v1); */ java.util.ArrayList.<init>(v2, v1);
        v8 = v2;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v10);
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v11);
        v2 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v8, v2);
        if (v12 == null) goto L_0068;
        v5 = 0;
        v6 = 1;
        v7 = 1;
        v2 = v9;
        v3 = v0;
        v4 = v8;
        androidx.fragment.app.FragmentTransition.startTransitions(v2, v3, v4, v5, v6, v7);
        if (v13 == null) goto L_0076;
        v2 = v9.mCurState; // int
        androidx.fragment.app.FragmentManagerImpl.moveToState(v9, v2, v1);
        v1 = v9.mActive; // android.util.SparseArray
        if (v1 == null) goto L_00fa;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_00fa;
        v3 = v9.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v3 == null) goto L_00f4;
        v4 = v3.mView; // android.view.View
        if (v4 == null) goto L_00f4;
        v4 = v3.mIsNewlyAdded; // boolean
        if (v4 == null) goto L_00f4;
        v4 = v3.mContainerId; // int
        // virtual: androidx.fragment.app.BackStackRecord.interactsWith -> boolean
        result = androidx.fragment.app.BackStackRecord.interactsWith(v10, v4);
        v4 = result;
        if (v4 == null) goto L_00f4;
        v4 = v3.mPostponedAlpha; // float
        v5 = 0;
        v4 = cmpl-float(v4, v5);
        if (v4 <= 0) goto L_00dc;
        v4 = v3.mView; // android.view.View
        v6 = v3.mPostponedAlpha; // float
        android.view.View.setAlpha(v4, v6);
        if (v13 == null) goto L_00e6;
        v3.mPostponedAlpha = v5; // float
        goto L_00f4;
        v4 = -1.0f; // 0xbf800000
        v3.mPostponedAlpha = v4; // float
        v4 = 0;
        v3.mIsNewlyAdded = v4; // boolean
        v2 = v2 + 1;
        goto L_0088;
        return;
    }

     void method_26727() {
        v7 = this;
        v8 = v13;
        v0 = v8.mView; // android.view.View
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_010a;
        // virtual: androidx.fragment.app.Fragment.getNextTransition -> int
        result = androidx.fragment.app.Fragment.getNextTransition(v8);
        v0 = result;
        v3 = v8.mHidden; // boolean
        v3 ^= v1;
        // virtual: androidx.fragment.app.Fragment.getNextTransitionStyle -> int
        result = androidx.fragment.app.Fragment.getNextTransitionStyle(v8);
        v4 = result;
        // virtual: androidx.fragment.app.FragmentManagerImpl.loadAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.loadAnimation(v7, v8, v0, v3, v4);
        v0 = result;
        if (v0 == null) goto L_00ac;
        v3 = v0.animator; // android.animation.Animator
        if (v3 == null) goto L_00ac;
        v3 = v0.animator; // android.animation.Animator
        v4 = v8.mView; // android.view.View
        android.animation.Animator.setTarget(v3, v4);
        v3 = v8.mHidden; // boolean
        if (v3 == null) goto L_008c;
        // virtual: androidx.fragment.app.Fragment.isHideReplaced -> boolean
        result = androidx.fragment.app.Fragment.isHideReplaced(v8);
        v3 = result;
        if (v3 == null) goto L_0068;
        androidx.fragment.app.Fragment.setHideReplaced(v8, v2);
        goto L_0096;
        v3 = v8.mContainer; // android.view.ViewGroup
        v4 = v8.mView; // android.view.View
        android.view.ViewGroup.startViewTransition(v3, v4);
        v5 = v0.animator; // android.animation.Animator
        v6 = new androidx.fragment.app.FragmentManagerImpl$4();
        v6 = /* new androidx.fragment.app.FragmentManagerImpl$4(v7, v3, v4, v8); */ androidx.fragment.app.FragmentManagerImpl$4.<init>(v6, v7, v3, v4, v8);
        android.animation.Animator.addListener(v5, v6);
        goto L_0096;
        v3 = v8.mView; // android.view.View
        android.view.View.setVisibility(v3, v2);
        v3 = v8.mView; // android.view.View
        androidx.fragment.app.FragmentManagerImpl.setHWLayerAnimListenerIfAlpha(v3, v0);
        v3 = v0.animator; // android.animation.Animator
        android.animation.Animator.start(v3);
        goto L_010a;
        if (v0 == null) goto L_00d2;
        v3 = v8.mView; // android.view.View
        androidx.fragment.app.FragmentManagerImpl.setHWLayerAnimListenerIfAlpha(v3, v0);
        v3 = v8.mView; // android.view.View
        v4 = v0.animation; // android.view.animation.Animation
        android.view.View.startAnimation(v3, v4);
        v3 = v0.animation; // android.view.animation.Animation
        android.view.animation.Animation.start(v3);
        v3 = v8.mHidden; // boolean
        if (v3 == null) goto L_00ec;
        // virtual: androidx.fragment.app.Fragment.isHideReplaced -> boolean
        result = androidx.fragment.app.Fragment.isHideReplaced(v8);
        v3 = result;
        if (v3 != null) goto L_00ec;
        v3 = 8;
        goto L_00ee;
        v3 = 0;
        v4 = v8.mView; // android.view.View
        android.view.View.setVisibility(v4, v3);
        // virtual: androidx.fragment.app.Fragment.isHideReplaced -> boolean
        result = androidx.fragment.app.Fragment.isHideReplaced(v8);
        v4 = result;
        if (v4 == null) goto L_010a;
        androidx.fragment.app.Fragment.setHideReplaced(v8, v2);
        v0 = v8.mAdded; // boolean
        if (v0 == null) goto L_0126;
        v0 = v8.mHasMenu; // boolean
        if (v0 == null) goto L_0126;
        v0 = v8.mMenuVisible; // boolean
        if (v0 == null) goto L_0126;
        v7.mNeedMenuInvalidate = v1; // boolean
        v8.mHiddenChanged = v2; // boolean
        v0 = v8.mHidden; // boolean
        androidx.fragment.app.Fragment.onHiddenChanged(v8, v0);
        return;
    }

    public void method_26728() {
        v4 = this;
        v5 = v10;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0040;
        v0 = "FragmentManager";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "detach: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v1);
        v0 = v5.mDetached; // boolean
        if (v0 != null) goto L_00c2;
        v0 = 1;
        v5.mDetached = v0; // boolean
        v1 = v5.mAdded; // boolean
        if (v1 == null) goto L_00c2;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_008e;
        v1 = "FragmentManager";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "remove from detach: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v2);
        v1 = v4.mAdded; // java.util.ArrayList
        synchronized (v1) {
        v2 = v4.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v2, v5);
        } // end synchronized v1
        v1 = v5.mHasMenu; // boolean
        if (v1 == null) goto L_00b4;
        v1 = v5.mMenuVisible; // boolean
        if (v1 == null) goto L_00b4;
        v4.mNeedMenuInvalidate = v0; // boolean
        v0 = 0;
        v5.mAdded = v0; // boolean
        goto L_00c2;
        v0 = exception;
        } // end synchronized v1
        throw v0;
        return;
    }

    public void method_26729() {
        v1 = this;
        v0 = 0;
        v1.mStateSaved = v0; // boolean
        v1.mStopped = v0; // boolean
        v0 = 2;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

    public void method_26730() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0034;
        androidx.fragment.app.Fragment.performConfigurationChanged(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        return;
    }

    public void method_26731() {
        v5 = this;
        v6 = v11;
        v0 = v5.mCurState; // int
        v1 = 0;
        v2 = 1;
        if (v0 >= v2) goto L_0016;
        return v1;
        v0 = 0;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v0 >= v3) goto L_0050;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v0);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v3 == null) goto L_004a;
        // virtual: androidx.fragment.app.Fragment.performContextItemSelected -> boolean
        result = androidx.fragment.app.Fragment.performContextItemSelected(v3, v6);
        v4 = result;
        if (v4 == null) goto L_004a;
        return v2;
        v0 = v0 + 1;
        goto L_0018;
        return v1;
    }

    public void method_26732() {
        v1 = this;
        v0 = 0;
        v1.mStateSaved = v0; // boolean
        v1.mStopped = v0; // boolean
        v0 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

    public void method_26733() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mCurState; // int
        v1 = 1;
        if (v0 >= v1) goto L_001a;
        v0 = 0;
        return v0;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v2 >= v3) goto L_006e;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v3 == null) goto L_0068;
        // virtual: androidx.fragment.app.Fragment.performCreateOptionsMenu -> boolean
        result = androidx.fragment.app.Fragment.performCreateOptionsMenu(v3, v6, v7);
        v4 = result;
        if (v4 == null) goto L_0068;
        v0 = 1;
        if (v1 != null) goto L_0062;
        v4 = new java.util.ArrayList();
        v4 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v4);
        v1 = v4;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v3);
        v2 = v2 + 1;
        goto L_0020;
        v2 = v5.mCreatedMenus; // java.util.ArrayList
        if (v2 == null) goto L_00b4;
        v2 = 0;
        v3 = v5.mCreatedMenus; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v2 >= v3) goto L_00b4;
        v3 = v5.mCreatedMenus; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_00a8;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v3);
        v4 = result;
        if (v4 != null) goto L_00ae;
        androidx.fragment.app.Fragment.onDestroyOptionsMenu(v3);
        v2 = v2 + 1;
        goto L_0078;
        v5.mCreatedMenus = v1; // java.util.ArrayList
        return v0;
    }

    public void method_26734() {
        v1 = this;
        v0 = 1;
        v1.mDestroyed = v0; // boolean
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v1);
        v0 = 0;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        v0 = 0;
        v1.mHost = v0; // androidx.fragment.app.FragmentHostCallback
        v1.mContainer = v0; // androidx.fragment.app.FragmentContainer
        v1.mParent = v0; // androidx.fragment.app.Fragment
        return;
    }

    public void method_26735() {
        v1 = this;
        v0 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

    public void method_26736() {
        v2 = this;
        v0 = 0;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0030;
        androidx.fragment.app.Fragment.performLowMemory(v1);
        v0 = v0 + 1;
        goto L_0006;
        return;
    }

    public void method_26737() {
        v2 = this;
        v3 = v8;
        v0 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003c;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0036;
        androidx.fragment.app.Fragment.performMultiWindowModeChanged(v1, v3);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

     void method_26738() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentActivityCreated(v1, v4, v5, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v6 == null) goto L_0066;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0070;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentActivityCreated(v2, v3, v4, v5);
        goto L_0042;
        return;
    }

     void method_26739() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentAttached(v1, v4, v5, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v6 == null) goto L_0066;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0070;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentAttached(v2, v3, v4, v5);
        goto L_0042;
        return;
    }

     void method_26740() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentCreated(v1, v4, v5, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v6 == null) goto L_0066;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0070;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentCreated(v2, v3, v4, v5);
        goto L_0042;
        return;
    }

     void method_26741() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentDestroyed(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentDestroyed(v2, v3, v4);
        goto L_003e;
        return;
    }

     void method_26742() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentDetached(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentDetached(v2, v3, v4);
        goto L_003e;
        return;
    }

     void method_26743() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentPaused(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentPaused(v2, v3, v4);
        goto L_003e;
        return;
    }

     void method_26744() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentPreAttached(v1, v4, v5, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v6 == null) goto L_0066;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0070;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentPreAttached(v2, v3, v4, v5);
        goto L_0042;
        return;
    }

     void method_26745() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentPreCreated(v1, v4, v5, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v6 == null) goto L_0066;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0070;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentPreCreated(v2, v3, v4, v5);
        goto L_0042;
        return;
    }

     void method_26746() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentResumed(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentResumed(v2, v3, v4);
        goto L_003e;
        return;
    }

     void method_26747() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0036;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0036;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentSaveInstanceState(v1, v4, v5, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v6 == null) goto L_0066;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0070;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentSaveInstanceState(v2, v3, v4, v5);
        goto L_0042;
        return;
    }

     void method_26748() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentStarted(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentStarted(v2, v3, v4);
        goto L_003e;
        return;
    }

     void method_26749() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentStopped(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentStopped(v2, v3, v4);
        goto L_003e;
        return;
    }

     void method_26750() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_003a;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_003a;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentViewCreated(v1, v4, v5, v6, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0076;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v7 == null) goto L_006a;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_0074;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentViewCreated(v2, v3, v4, v5, v6);
        goto L_0046;
        return;
    }

     void method_26751() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mParent; // androidx.fragment.app.Fragment
        if (v0 == null) goto L_0032;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.fragment.app.FragmentManagerImpl) ? 1 : 0;
        if (v1 == null) goto L_0032;
        v1 = v0;
        v1 = (androidx.fragment.app.FragmentManagerImpl) v0;
        v2 = 1;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentViewDestroyed(v1, v4, v2);
        v0 = v3.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        if (v5 == null) goto L_0062;
        v2 = v1.mRecursive; // boolean
        if (v2 == null) goto L_006c;
        v2 = v1.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks.onFragmentViewDestroyed(v2, v3, v4);
        goto L_003e;
        return;
    }

    public void method_26752() {
        v5 = this;
        v6 = v11;
        v0 = v5.mCurState; // int
        v1 = 0;
        v2 = 1;
        if (v0 >= v2) goto L_0016;
        return v1;
        v0 = 0;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v0 >= v3) goto L_0050;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v0);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v3 == null) goto L_004a;
        // virtual: androidx.fragment.app.Fragment.performOptionsItemSelected -> boolean
        result = androidx.fragment.app.Fragment.performOptionsItemSelected(v3, v6);
        v4 = result;
        if (v4 == null) goto L_004a;
        return v2;
        v0 = v0 + 1;
        goto L_0018;
        return v1;
    }

    public void method_26753() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCurState; // int
        v1 = 1;
        if (v0 >= v1) goto L_0014;
        return;
        v0 = 0;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0046;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0040;
        androidx.fragment.app.Fragment.performOptionsMenuClosed(v1, v3);
        v0 = v0 + 1;
        goto L_0016;
        return;
    }

    public void method_26754() {
        v1 = this;
        v0 = 3;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

    public void method_26755() {
        v2 = this;
        v3 = v8;
        v0 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003c;
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0036;
        androidx.fragment.app.Fragment.performPictureInPictureModeChanged(v1, v3);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    public void method_26756() {
        v4 = this;
        v5 = v10;
        v0 = v4.mCurState; // int
        v1 = 1;
        if (v0 >= v1) goto L_0016;
        v0 = 0;
        return v0;
        v0 = 0;
        v1 = 0;
        v2 = v4.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_0052;
        v2 = v4.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        if (v2 == null) goto L_004c;
        // virtual: androidx.fragment.app.Fragment.performPrepareOptionsMenu -> boolean
        result = androidx.fragment.app.Fragment.performPrepareOptionsMenu(v2, v5);
        v3 = result;
        if (v3 == null) goto L_004c;
        v0 = 1;
        v1 = v1 + 1;
        goto L_001a;
        return v0;
    }

    public void method_26757() {
        v1 = this;
        v0 = 0;
        v1.mStateSaved = v0; // boolean
        v1.mStopped = v0; // boolean
        v0 = 4;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

    public void method_26758() {
        v1 = this;
        v0 = 0;
        v1.mStateSaved = v0; // boolean
        v1.mStopped = v0; // boolean
        v0 = 3;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

    public void method_26760() {
        v1 = this;
        v0 = 1;
        v1.mStopped = v0; // boolean
        v0 = 2;
        androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(v1, v0);
        return;
    }

     void method_26761() {
        v1 = this;
        v0 = v1.mHavePendingDeferredStart; // boolean
        if (v0 == null) goto L_0018;
        v0 = 0;
        v1.mHavePendingDeferredStart = v0; // boolean
        androidx.fragment.app.FragmentManagerImpl.startPendingDeferredFragments(v1);
        return;
    }

    public void method_26762() {
        v5 = this;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        v1 = "    ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = v5.mActive; // android.util.SparseArray
        if (v1 == null) goto L_00d0;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_00d0;
        java.io.PrintWriter.print(v8, v6);
        v2 = "Active Fragments in ";
        java.io.PrintWriter.print(v8, v2);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v5);
        v2 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v2);
        v2 = result;
        java.io.PrintWriter.print(v8, v2);
        v2 = ":";
        java.io.PrintWriter.println(v8, v2);
        v2 = 0;
        if (v2 >= v1) goto L_00d0;
        v3 = v5.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        java.io.PrintWriter.print(v8, v6);
        v4 = "  #";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.print(v8, v2);
        v4 = ": ";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.println(v8, v3);
        if (v3 == null) goto L_00ca;
        androidx.fragment.app.Fragment.dump(v3, v0, v7, v8, v9);
        v2 = v2 + 1;
        goto L_0082;
        v1 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_0140;
        java.io.PrintWriter.print(v8, v6);
        v2 = "Added Fragments:";
        java.io.PrintWriter.println(v8, v2);
        v2 = 0;
        if (v2 >= v1) goto L_0140;
        v3 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        java.io.PrintWriter.print(v8, v6);
        v4 = "  #";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.print(v8, v2);
        v4 = ": ";
        java.io.PrintWriter.print(v8, v4);
        // virtual: androidx.fragment.app.Fragment.toString -> java.lang.String
        result = androidx.fragment.app.Fragment.toString(v3);
        v4 = result;
        java.io.PrintWriter.println(v8, v4);
        v2 = v2 + 1;
        goto L_00f4;
        v2 = v5.mCreatedMenus; // java.util.ArrayList
        if (v2 == null) goto L_01b4;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v1 = result;
        if (v1 <= 0) goto L_01b4;
        java.io.PrintWriter.print(v8, v6);
        v2 = "Fragments Created Menus:";
        java.io.PrintWriter.println(v8, v2);
        v2 = 0;
        if (v2 >= v1) goto L_01b4;
        v3 = v5.mCreatedMenus; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        java.io.PrintWriter.print(v8, v6);
        v4 = "  #";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.print(v8, v2);
        v4 = ": ";
        java.io.PrintWriter.print(v8, v4);
        // virtual: androidx.fragment.app.Fragment.toString -> java.lang.String
        result = androidx.fragment.app.Fragment.toString(v3);
        v4 = result;
        java.io.PrintWriter.println(v8, v4);
        v2 = v2 + 1;
        goto L_0168;
        v2 = v5.mBackStack; // java.util.ArrayList
        if (v2 == null) goto L_022e;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v1 = result;
        if (v1 <= 0) goto L_022e;
        java.io.PrintWriter.print(v8, v6);
        v2 = "Back Stack:";
        java.io.PrintWriter.println(v8, v2);
        v2 = 0;
        if (v2 >= v1) goto L_022e;
        v3 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord) v0;
        java.io.PrintWriter.print(v8, v6);
        v4 = "  #";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.print(v8, v2);
        v4 = ": ";
        java.io.PrintWriter.print(v8, v4);
        // virtual: androidx.fragment.app.BackStackRecord.toString -> java.lang.String
        result = androidx.fragment.app.BackStackRecord.toString(v3);
        v4 = result;
        java.io.PrintWriter.println(v8, v4);
        androidx.fragment.app.BackStackRecord.dump(v3, v0, v7, v8, v9);
        v2 = v2 + 1;
        goto L_01dc;
        synchronized (v5) {
        v2 = v5.mBackStackIndices; // java.util.ArrayList
        if (v2 == null) goto L_029e;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v1 = v2;
        if (v1 <= 0) goto L_029e;
        java.io.PrintWriter.print(v8, v6);
        v2 = "Back Stack Indices:";
        java.io.PrintWriter.println(v8, v2);
        v2 = 0;
        if (v2 >= v1) goto L_029e;
        v3 = v5.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.BackStackRecord) v0;
        java.io.PrintWriter.print(v8, v6);
        v4 = "  #";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.print(v8, v2);
        v4 = ": ";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.println(v8, v3);
        v2 = v2 + 1;
        goto L_025a;
        v2 = v5.mAvailBackStackIndices; // java.util.ArrayList
        if (v2 == null) goto L_02de;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 <= 0) goto L_02de;
        java.io.PrintWriter.print(v8, v6);
        v2 = "mAvailBackStackIndices: ";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mAvailBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v2);
        v2 = result;
        // static: java.util.Arrays.toString -> java.lang.String
        result = java.util.Arrays.toString(v2);
        v2 = result;
        java.io.PrintWriter.println(v8, v2);
        } // end synchronized v5
        v2 = v5.mPendingActions; // java.util.ArrayList
        if (v2 == null) goto L_034c;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v1 = result;
        if (v1 <= 0) goto L_034c;
        java.io.PrintWriter.print(v8, v6);
        v2 = "Pending Actions:";
        java.io.PrintWriter.println(v8, v2);
        v2 = 0;
        if (v2 >= v1) goto L_034c;
        v3 = v5.mPendingActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.FragmentManagerImpl$OpGenerator) v0;
        java.io.PrintWriter.print(v8, v6);
        v4 = "  #";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.print(v8, v2);
        v4 = ": ";
        java.io.PrintWriter.print(v8, v4);
        java.io.PrintWriter.println(v8, v3);
        v2 = v2 + 1;
        goto L_0308;
        java.io.PrintWriter.print(v8, v6);
        v2 = "FragmentManager misc state:";
        java.io.PrintWriter.println(v8, v2);
        java.io.PrintWriter.print(v8, v6);
        v2 = "  mHost=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mHost; // androidx.fragment.app.FragmentHostCallback
        java.io.PrintWriter.println(v8, v2);
        java.io.PrintWriter.print(v8, v6);
        v2 = "  mContainer=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mContainer; // androidx.fragment.app.FragmentContainer
        java.io.PrintWriter.println(v8, v2);
        v2 = v5.mParent; // androidx.fragment.app.Fragment
        if (v2 == null) goto L_03ba;
        java.io.PrintWriter.print(v8, v6);
        v2 = "  mParent=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mParent; // androidx.fragment.app.Fragment
        java.io.PrintWriter.println(v8, v2);
        java.io.PrintWriter.print(v8, v6);
        v2 = "  mCurState=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mCurState; // int
        java.io.PrintWriter.print(v8, v2);
        v2 = " mStateSaved=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mStateSaved; // boolean
        java.io.PrintWriter.print(v8, v2);
        v2 = " mStopped=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mStopped; // boolean
        java.io.PrintWriter.print(v8, v2);
        v2 = " mDestroyed=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mDestroyed; // boolean
        java.io.PrintWriter.println(v8, v2);
        v2 = v5.mNeedMenuInvalidate; // boolean
        if (v2 == null) goto L_043c;
        java.io.PrintWriter.print(v8, v6);
        v2 = "  mNeedMenuInvalidate=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mNeedMenuInvalidate; // boolean
        java.io.PrintWriter.println(v8, v2);
        v2 = v5.mNoTransactionsBecause; // java.lang.String
        if (v2 == null) goto L_0460;
        java.io.PrintWriter.print(v8, v6);
        v2 = "  mNoTransactionsBecause=";
        java.io.PrintWriter.print(v8, v2);
        v2 = v5.mNoTransactionsBecause; // java.lang.String
        java.io.PrintWriter.println(v8, v2);
        return;
        v2 = exception;
        } // end synchronized v5
        throw v2;
    }

    public void method_26764() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v4 != null) goto L_0016;
        androidx.fragment.app.FragmentManagerImpl.checkStateLoss(v2);
        synchronized (v2) {
        v0 = v2.mDestroyed; // boolean
        if (v0 != null) goto L_0054;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_002a;
        goto L_0054;
        v0 = v2.mPendingActions; // java.util.ArrayList
        if (v0 != null) goto L_0040;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mPendingActions = v0; // java.util.ArrayList
        v0 = v2.mPendingActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        androidx.fragment.app.FragmentManagerImpl.scheduleCommit(v2);
        } // end synchronized v2
        return;
        if (v4 == null) goto L_005c;
        } // end synchronized v2
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Activity has been destroyed";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = exception;
        } // end synchronized v2
        throw v0;
    }

     void method_26766() {
        v3 = this;
        v4 = v9;
        v0 = v4.mFromLayout; // boolean
        if (v0 == null) goto L_0084;
        v0 = v4.mPerformedCreateView; // boolean
        if (v0 != null) goto L_0084;
        v0 = v4.mSavedFragmentState; // android.os.Bundle
        // virtual: androidx.fragment.app.Fragment.performGetLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.Fragment.performGetLayoutInflater(v4, v0);
        v0 = result;
        v1 = v4.mSavedFragmentState; // android.os.Bundle
        v2 = 0;
        androidx.fragment.app.Fragment.performCreateView(v4, v0, v2, v1);
        v0 = v4.mView; // android.view.View
        if (v0 == null) goto L_0080;
        v0 = v4.mView; // android.view.View
        v4.mInnerView = v0; // android.view.View
        v0 = v4.mView; // android.view.View
        v1 = 0;
        android.view.View.setSaveFromParentEnabled(v0, v1);
        v0 = v4.mHidden; // boolean
        if (v0 == null) goto L_0062;
        v0 = v4.mView; // android.view.View
        v2 = 8;
        android.view.View.setVisibility(v0, v2);
        v0 = v4.mView; // android.view.View
        v2 = v4.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.onViewCreated(v4, v0, v2);
        v0 = v4.mView; // android.view.View
        v2 = v4.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentViewCreated(v3, v4, v0, v2, v1);
        goto L_0084;
        v4.mInnerView = v2; // android.view.View
        return;
    }

    public void method_26767() {
        v4 = this;
        v0 = 1;
        androidx.fragment.app.FragmentManagerImpl.ensureExecReady(v4, v0);
        v1 = 0;
        v2 = v4.mTmpRecords; // java.util.ArrayList
        v3 = v4.mTmpIsPop; // java.util.ArrayList
        // direct: androidx.fragment.app.FragmentManagerImpl.generateOpsForPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.generateOpsForPendingActions(v4, v2, v3);
        v2 = result;
        if (v2 == null) goto L_004a;
        v4.mExecutingActions = v0; // boolean
        v2 = v4.mTmpRecords; // java.util.ArrayList
        v3 = v4.mTmpIsPop; // java.util.ArrayList
        androidx.fragment.app.FragmentManagerImpl.removeRedundantOperationsAndExecute(v4, v2, v3);
        androidx.fragment.app.FragmentManagerImpl.cleanupExec(v4);
        v1 = 1;
        goto L_000e;
        v0 = exception;
        androidx.fragment.app.FragmentManagerImpl.cleanupExec(v4);
        throw v0;
        androidx.fragment.app.FragmentManagerImpl.doPendingDeferredStart(v4);
        androidx.fragment.app.FragmentManagerImpl.burpActive(v4);
        return v1;
    }

    public void method_26768() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v4 == null) goto L_0022;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0020;
        v0 = v2.mDestroyed; // boolean
        if (v0 == null) goto L_0022;
        return;
        androidx.fragment.app.FragmentManagerImpl.ensureExecReady(v2, v4);
        v0 = v2.mTmpRecords; // java.util.ArrayList
        v1 = v2.mTmpIsPop; // java.util.ArrayList
        // interface: androidx.fragment.app.FragmentManagerImpl$OpGenerator.generateOps -> boolean
        result = androidx.fragment.app.FragmentManagerImpl$OpGenerator.generateOps(v3, v0, v1);
        v0 = result;
        if (v0 == null) goto L_0062;
        v0 = 1;
        v2.mExecutingActions = v0; // boolean
        v0 = v2.mTmpRecords; // java.util.ArrayList
        v1 = v2.mTmpIsPop; // java.util.ArrayList
        androidx.fragment.app.FragmentManagerImpl.removeRedundantOperationsAndExecute(v2, v0, v1);
        androidx.fragment.app.FragmentManagerImpl.cleanupExec(v2);
        goto L_0062;
        v0 = exception;
        androidx.fragment.app.FragmentManagerImpl.cleanupExec(v2);
        throw v0;
        androidx.fragment.app.FragmentManagerImpl.doPendingDeferredStart(v2);
        androidx.fragment.app.FragmentManagerImpl.burpActive(v2);
        return;
    }

    public void method_26771() {
        v1 = this;
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v1);
        v0 = result;
        androidx.fragment.app.FragmentManagerImpl.forcePostponedTransactions(v1);
        return v0;
    }

    public void method_26773() {
        v3 = this;
        v4 = v9;
        v0 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0040;
        v1 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_003a;
        v2 = v1.mFragmentId; // int
        if (v2 != v4) goto L_003a;
        return v1;
        v0 = v0 + -1;
        goto L_0018;
        v0 = v3.mActive; // android.util.SparseArray
        if (v0 == null) goto L_007c;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_007c;
        v1 = v3.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0076;
        v2 = v1.mFragmentId; // int
        if (v2 != v4) goto L_0076;
        return v1;
        v0 = v0 + -1;
        goto L_0054;
        v0 = 0;
        return v0;
    }

    public void method_26774() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_004c;
        v0 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_004c;
        v1 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0046;
        v2 = v1.mTag; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v2);
        v2 = result;
        if (v2 == null) goto L_0046;
        return v1;
        v0 = v0 + -1;
        goto L_001c;
        v0 = v3.mActive; // android.util.SparseArray
        if (v0 == null) goto L_0094;
        if (v4 == null) goto L_0094;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0094;
        v1 = v3.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_008e;
        v2 = v1.mTag; // java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v2);
        v2 = result;
        if (v2 == null) goto L_008e;
        return v1;
        v0 = v0 + -1;
        goto L_0064;
        v0 = 0;
        return v0;
    }

    public void method_26775() {
        v3 = this;
        v4 = v9;
        v0 = v3.mActive; // android.util.SparseArray
        if (v0 == null) goto L_004e;
        if (v4 == null) goto L_004e;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_004e;
        v1 = v3.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_0048;
        // virtual: androidx.fragment.app.Fragment.findFragmentByWho -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.Fragment.findFragmentByWho(v1, v4);
        v2 = result;
        v1 = v2;
        if (v2 == null) goto L_0048;
        return v1;
        v0 = v0 + -1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public void method_26778() {
        v3 = this;
        v4 = v9;
        synchronized (v3) {
        v0 = v3.mBackStackIndices; // java.util.ArrayList
        v1 = 0;
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v0, v4, v1);
        v0 = v3.mAvailBackStackIndices; // java.util.ArrayList
        if (v0 != null) goto L_002c;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mAvailBackStackIndices = v0; // java.util.ArrayList
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0064;
        v0 = "FragmentManager";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Freeing back stack index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v1);
        v0 = v3.mAvailBackStackIndices; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v1);
        } // end synchronized v3
        return;
        v0 = exception;
        } // end synchronized v3
        throw v0;
    }

     void method_26780() {
        v1 = this;
        v0 = v1.mActive; // android.util.SparseArray
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        return v0;
    }

     void method_26781() {
        v4 = this;
        v0 = v4.mActive; // android.util.SparseArray
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v1, v0);
        v2 = 0;
        if (v2 >= v0) goto L_0040;
        v3 = v4.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v3, v2);
        v3 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v3);
        v2 = v2 + 1;
        goto L_0024;
        return v1;
    }

    public void method_26783() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v0 = result;
        v0 = (androidx.fragment.app.FragmentManager$BackStackEntry) v0;
        return v0;
    }

    public void method_26784() {
        v1 = this;
        v0 = v1.mBackStack; // java.util.ArrayList
        if (v0 == null) goto L_0016;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void method_26785() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = -1;
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v6, v7, v0);
        v1 = result;
        if (v1 != v0) goto L_001e;
        v0 = 0;
        return v0;
        v0 = v5.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v1);
        v0 = result;
        v0 = (androidx.fragment.app.Fragment) v0;
        if (v0 != null) goto L_0078;
        v2 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Fragment no longer exists for key ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v7);
        v4 = ": index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v2, v3);
        androidx.fragment.app.FragmentManagerImpl.throwException(v5, v2);
        return v0;
    }

    public void method_26786() {
        v2 = this;
        v0 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v0 = result;
        return v0;
        v0 = v2.mAdded; // java.util.ArrayList
        synchronized (v0) {
        v1 = v2.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.clone -> java.lang.Object
        result = java.util.ArrayList.clone(v1);
        v1 = result;
        v1 = (java.util.List) v0;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     void method_26787() {
        v0 = this;
        return v0;
    }

    public void method_26788() {
        v1 = this;
        v0 = v1.mPrimaryNav; // androidx.fragment.app.Fragment
        return v0;
    }

    public void method_26789() {
        v2 = this;
        v3 = v8;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0040;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "hide: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        v0 = v3.mHidden; // boolean
        if (v0 != null) goto L_0058;
        v0 = 1;
        v3.mHidden = v0; // boolean
        v1 = v3.mHiddenChanged; // boolean
        v0 ^= v1;
        v3.mHiddenChanged = v0; // boolean
        return;
    }

    public void method_26790() {
        v1 = this;
        v0 = v1.mDestroyed; // boolean
        return v0;
    }

     void method_26791() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCurState; // int
        if (v0 < v2) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void method_26792() {
        v1 = this;
        v0 = v1.mStateSaved; // boolean
        if (v0 != null) goto L_001a;
        v0 = v1.mStopped; // boolean
        if (v0 == null) goto L_0016;
        goto L_001a;
        v0 = 0;
        goto L_001c;
        v0 = 1;
        return v0;
    }

     void method_26793() {
        v8 = this;
        v9 = v17;
        v10 = v18;
        v11 = v19;
        v12 = v20;
        // virtual: androidx.fragment.app.Fragment.getNextAnim -> int
        result = androidx.fragment.app.Fragment.getNextAnim(v9);
        v0 = result;
        // virtual: androidx.fragment.app.Fragment.onCreateAnimation -> android.view.animation.Animation
        result = androidx.fragment.app.Fragment.onCreateAnimation(v9, v10, v11, v0);
        v1 = result;
        if (v1 == null) goto L_0034;
        v2 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v2 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v1); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v2, v1);
        return v2;
        // virtual: androidx.fragment.app.Fragment.onCreateAnimator -> android.animation.Animator
        result = androidx.fragment.app.Fragment.onCreateAnimator(v9, v10, v11, v0);
        v2 = result;
        if (v2 == null) goto L_004c;
        v3 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v3 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v2); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v3, v2);
        return v3;
        if (v0 == null) goto L_010a;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v3 = result;
        // virtual: android.content.res.Resources.getResourceTypeName -> java.lang.String
        result = android.content.res.Resources.getResourceTypeName(v3, v0);
        v3 = result;
        v4 = "anim";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v3);
        v4 = result;
        v5 = 0;
        if (v4 == null) goto L_00b2;
        v6 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v6);
        v6 = result;
        // static: android.view.animation.AnimationUtils.loadAnimation -> android.view.animation.Animation
        result = android.view.animation.AnimationUtils.loadAnimation(v6, v0);
        v6 = result;
        v1 = v6;
        if (v1 == null) goto L_00a6;
        v6 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v6 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v1); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v6, v1);
        return v6;
        v5 = 1;
        goto L_00b2;
        v6 = exception;
        goto L_00b2;
        v6 = exception;
        throw v6;
        if (v5 != null) goto L_010a;
        v6 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v6);
        v6 = result;
        // static: android.animation.AnimatorInflater.loadAnimator -> android.animation.Animator
        result = android.animation.AnimatorInflater.loadAnimator(v6, v0);
        v6 = result;
        v2 = v6;
        if (v2 == null) goto L_00dc;
        v6 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v6 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v2); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v6, v2);
        return v6;
        goto L_010a;
        v6 = exception;
        if (v4 != null) goto L_0108;
        v7 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v7);
        v7 = result;
        // static: android.view.animation.AnimationUtils.loadAnimation -> android.view.animation.Animation
        result = android.view.animation.AnimationUtils.loadAnimation(v7, v0);
        v1 = result;
        if (v1 == null) goto L_010a;
        v7 = new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator();
        v7 = /* new androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator(v1); */ androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator.<init>(v7, v1);
        return v7;
        throw v6;
        v3 = 0;
        if (v10 != null) goto L_0112;
        return v3;
        // static: androidx.fragment.app.FragmentManagerImpl.transitToStyleIndex -> int
        result = androidx.fragment.app.FragmentManagerImpl.transitToStyleIndex(v10, v11);
        v4 = result;
        if (v4 >= 0) goto L_0120;
        return v3;
        v5 = 1064933786;
        v6 = 0;
        v7 = 1.0f; // 0x3f800000
        switch (v4) { /* packed/sparse-switch */ }
        if (v12 != null) goto L_01e2;
        v5 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.onHasWindowAnimations -> boolean
        result = androidx.fragment.app.FragmentHostCallback.onHasWindowAnimations(v5);
        v5 = result;
        if (v5 == null) goto L_01e2;
        v5 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.onGetWindowAnimations -> int
        result = androidx.fragment.app.FragmentHostCallback.onGetWindowAnimations(v5);
        v12 = result;
        goto L_01e2;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        // static: androidx.fragment.app.FragmentManagerImpl.makeFadeAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.makeFadeAnimation(v3, v7, v6);
        v3 = result;
        return v3;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        // static: androidx.fragment.app.FragmentManagerImpl.makeFadeAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.makeFadeAnimation(v3, v6, v7);
        v3 = result;
        return v3;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        v5 = 1065982362;
        // static: androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation(v3, v7, v5, v7, v6);
        v3 = result;
        return v3;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        // static: androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation(v3, v5, v7, v6, v7);
        v3 = result;
        return v3;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        // static: androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation(v3, v7, v5, v7, v6);
        v3 = result;
        return v3;
        v3 = v8.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v3);
        v3 = result;
        v5 = 1.125f; // 0x3f900000
        // static: androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.makeOpenCloseAnimation(v3, v5, v7, v6, v7);
        v3 = result;
        return v3;
        return v3;
        v0 = v0;
        v0[v0] = v0;
        // op_0x43
        if (v0 == null) goto L_01f8;
        goto L_3e01fc;
        v0 = 4194304;
    }

     void method_26794() {
        v2 = this;
        v3 = v8;
        v0 = v3.mIndex; // int
        if (v0 < 0) goto L_0012;
        return;
        v0 = v2.mNextFragmentIndex; // int
        v1 = v0 + 1;
        v2.mNextFragmentIndex = v1; // int
        v1 = v2.mParent; // androidx.fragment.app.Fragment
        androidx.fragment.app.Fragment.setIndex(v3, v0, v1);
        v0 = v2.mActive; // android.util.SparseArray
        if (v0 != null) goto L_003e;
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v2.mActive = v0; // android.util.SparseArray
        v0 = v2.mActive; // android.util.SparseArray
        v1 = v3.mIndex; // int
        android.util.SparseArray.put(v0, v1, v3);
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0084;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Allocated fragment index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        return;
    }

     void method_26796() {
        v3 = this;
        v4 = v9;
        v0 = v4.mIndex; // int
        if (v0 >= 0) goto L_0012;
        return;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_004a;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Freeing fragment index ";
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
        v0 = v3.mActive; // android.util.SparseArray
        v1 = v4.mIndex; // int
        v2 = 0;
        android.util.SparseArray.put(v0, v1, v2);
        androidx.fragment.app.Fragment.initState(v4);
        return;
    }

     void method_26801() {
        v10 = this;
        v11 = v16;
        if (v11 != null) goto L_000e;
        return;
        v0 = v10.mCurState; // int
        v1 = v11.mRemoving; // boolean
        v2 = 1;
        v3 = 0;
        if (v1 == null) goto L_003c;
        // virtual: androidx.fragment.app.Fragment.isInBackStack -> boolean
        result = androidx.fragment.app.Fragment.isInBackStack(v11);
        v1 = result;
        if (v1 == null) goto L_0034;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v0 = result;
        goto L_003c;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v3);
        v0 = result;
        // virtual: androidx.fragment.app.Fragment.getNextTransition -> int
        result = androidx.fragment.app.Fragment.getNextTransition(v11);
        v7 = result;
        // virtual: androidx.fragment.app.Fragment.getNextTransitionStyle -> int
        result = androidx.fragment.app.Fragment.getNextTransitionStyle(v11);
        v8 = result;
        v9 = 0;
        v4 = v10;
        v5 = v11;
        v6 = v0;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v4, v5, v6, v7, v8, v9);
        v1 = v11.mView; // android.view.View
        if (v1 == null) goto L_0128;
        // direct: androidx.fragment.app.FragmentManagerImpl.findFragmentUnder -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.findFragmentUnder(v10, v11);
        v1 = result;
        if (v1 == null) goto L_009e;
        v4 = v1.mView; // android.view.View
        v5 = v11.mContainer; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.indexOfChild -> int
        result = android.view.ViewGroup.indexOfChild(v5, v4);
        v6 = result;
        v7 = v11.mView; // android.view.View
        // virtual: android.view.ViewGroup.indexOfChild -> int
        result = android.view.ViewGroup.indexOfChild(v5, v7);
        v7 = result;
        if (v7 >= v6) goto L_009e;
        android.view.ViewGroup.removeViewAt(v5, v7);
        v8 = v11.mView; // android.view.View
        android.view.ViewGroup.addView(v5, v8, v6);
        v4 = v11.mIsNewlyAdded; // boolean
        if (v4 == null) goto L_0128;
        v4 = v11.mContainer; // android.view.ViewGroup
        if (v4 == null) goto L_0128;
        v4 = v11.mPostponedAlpha; // float
        v5 = 0;
        v4 = cmpl-float(v4, v5);
        if (v4 <= 0) goto L_00ca;
        v4 = v11.mView; // android.view.View
        v6 = v11.mPostponedAlpha; // float
        android.view.View.setAlpha(v4, v6);
        v11.mPostponedAlpha = v5; // float
        v11.mIsNewlyAdded = v3; // boolean
        // virtual: androidx.fragment.app.Fragment.getNextTransition -> int
        result = androidx.fragment.app.Fragment.getNextTransition(v11);
        v3 = result;
        // virtual: androidx.fragment.app.Fragment.getNextTransitionStyle -> int
        result = androidx.fragment.app.Fragment.getNextTransitionStyle(v11);
        v4 = result;
        // virtual: androidx.fragment.app.FragmentManagerImpl.loadAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.loadAnimation(v10, v11, v3, v2, v4);
        v2 = result;
        if (v2 == null) goto L_0128;
        v3 = v11.mView; // android.view.View
        androidx.fragment.app.FragmentManagerImpl.setHWLayerAnimListenerIfAlpha(v3, v2);
        v3 = v2.animation; // android.view.animation.Animation
        if (v3 == null) goto L_0110;
        v3 = v11.mView; // android.view.View
        v4 = v2.animation; // android.view.animation.Animation
        android.view.View.startAnimation(v3, v4);
        goto L_0128;
        v3 = v2.animator; // android.animation.Animator
        v4 = v11.mView; // android.view.View
        android.animation.Animator.setTarget(v3, v4);
        v3 = v2.animator; // android.animation.Animator
        android.animation.Animator.start(v3);
        v1 = v11.mHiddenChanged; // boolean
        if (v1 == null) goto L_0136;
        androidx.fragment.app.FragmentManagerImpl.completeShowHideFragment(v10, v11);
        return;
    }

     void method_26802() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 != null) goto L_002c;
        if (v6 != null) goto L_001a;
        goto L_002c;
        v0 = new java.lang.IllegalStateException();
        v1 = "No activity";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        if (v7 != null) goto L_003a;
        v0 = v5.mCurState; // int
        if (v6 != v0) goto L_003a;
        return;
        v5.mCurState = v6; // int
        v0 = v5.mActive; // android.util.SparseArray
        if (v0 == null) goto L_00ea;
        v0 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0074;
        v2 = v5.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        androidx.fragment.app.FragmentManagerImpl.moveFragmentToExpectedState(v5, v2);
        v1 = v1 + 1;
        goto L_0054;
        v1 = v5.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_00be;
        v3 = v5.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v3, v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v3 == null) goto L_00b8;
        v4 = v3.mRemoving; // boolean
        if (v4 != null) goto L_00aa;
        v4 = v3.mDetached; // boolean
        if (v4 == null) goto L_00b8;
        v4 = v3.mIsNewlyAdded; // boolean
        if (v4 != null) goto L_00b8;
        androidx.fragment.app.FragmentManagerImpl.moveFragmentToExpectedState(v5, v3);
        v2 = v2 + 1;
        goto L_0082;
        androidx.fragment.app.FragmentManagerImpl.startPendingDeferredFragments(v5);
        v2 = v5.mNeedMenuInvalidate; // boolean
        if (v2 == null) goto L_00ea;
        v2 = v5.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v2 == null) goto L_00ea;
        v3 = v5.mCurState; // int
        v4 = 4;
        if (v3 != v4) goto L_00ea;
        androidx.fragment.app.FragmentHostCallback.onSupportInvalidateOptionsMenu(v2);
        v2 = 0;
        v5.mNeedMenuInvalidate = v2; // boolean
        return;
    }

     void method_26803() {
        v6 = this;
        v7 = v12;
        v2 = v6.mCurState; // int
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v0, v1, v2, v3, v4, v5);
        return;
    }

     void method_26804() {
        v16 = this;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v21 = v30;
        v7 = v16;
        v8 = v17;
        v0 = v8.mAdded; // boolean
        v9 = 1;
        if (v0 == null) goto L_003a;
        v0 = v8.mDetached; // boolean
        if (v0 == null) goto L_0034;
        goto L_003a;
        v0 = v18;
        goto L_0044;
        v0 = v18;
        if (v0 <= v9) goto L_0044;
        v0 = 1;
        v1 = v8.mRemoving; // boolean
        if (v1 == null) goto L_0070;
        v1 = v8.mState; // int
        if (v0 <= v1) goto L_0070;
        v1 = v8.mState; // int
        if (v1 != null) goto L_006c;
        result = androidx.fragment.app.Fragment.isInBackStack(v17); // boolean
        v1 = result;
        if (v1 == null) goto L_006c;
        v0 = 1;
        goto L_0070;
        v0 = v8.mState; // int
        v1 = v8.mDeferStart; // boolean
        v10 = 3;
        v11 = 2;
        if (v1 == null) goto L_008a;
        v1 = v8.mState; // int
        if (v1 >= v10) goto L_008a;
        if (v0 <= v11) goto L_008a;
        v0 = 2;
        v1 = v8.mState; // int
        v12 = "FragmentManager";
        v13 = 0;
        v14 = 0;
        if (v1 > v0) goto L_0622;
        v1 = v8.mFromLayout; // boolean
        if (v1 == null) goto L_00ae;
        v1 = v8.mInLayout; // boolean
        if (v1 != null) goto L_00ae;
        return;
        result = androidx.fragment.app.Fragment.getAnimatingAway(v17); // android.view.View
        v1 = result;
        if (v1 != null) goto L_00c6;
        result = androidx.fragment.app.Fragment.getAnimator(v17); // android.animation.Animator
        v1 = result;
        if (v1 == null) goto L_00ee;
        androidx.fragment.app.Fragment.setAnimatingAway(v8, v13);
        androidx.fragment.app.Fragment.setAnimator(v8, v13);
        result = androidx.fragment.app.Fragment.getStateAfterAnimating(v17); // int
        v3 = result;
        v4 = 0;
        v5 = 0;
        v6 = 1;
        v1 = v16;
        v2 = v17;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v1, v2, v3, v4, v5, v6);
        v1 = v8.mState; // int
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0616;
        if (v0 <= 0) goto L_0384;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_0132;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "moveto CREATED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        if (v1 == null) goto L_01e8;
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        v2 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v2);
        v2 = result;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v2);
        v2 = result;
        android.os.Bundle.setClassLoader(v1, v2);
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        v2 = "android:view_state";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v1, v2);
        v1 = result;
        v8.mSavedViewState = v1; // android.util.SparseArray
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        v2 = "android:target_state";
        // virtual: androidx.fragment.app.FragmentManagerImpl.getFragment -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.getFragment(v7, v1, v2);
        v1 = result;
        v8.mTarget = v1; // androidx.fragment.app.Fragment
        v1 = v8.mTarget; // androidx.fragment.app.Fragment
        if (v1 == null) goto L_01a2;
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        v2 = "android:target_req_state";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v1, v2, v14);
        v1 = result;
        v8.mTargetRequestCode = v1; // int
        v1 = v8.mSavedUserVisibleHint; // java.lang.Boolean
        if (v1 == null) goto L_01c0;
        v1 = v8.mSavedUserVisibleHint; // java.lang.Boolean
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v1);
        v1 = result;
        v8.mUserVisibleHint = v1; // boolean
        v8.mSavedUserVisibleHint = v13; // java.lang.Boolean
        goto L_01d6;
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        v2 = "android:user_visible_hint";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v1, v2, v9);
        v1 = result;
        v8.mUserVisibleHint = v1; // boolean
        v1 = v8.mUserVisibleHint; // boolean
        if (v1 != null) goto L_01e8;
        v8.mDeferStart = v9; // boolean
        if (v0 <= v11) goto L_01e8;
        v0 = 2;
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        v8.mHost = v1; // androidx.fragment.app.FragmentHostCallback
        v1 = v7.mParent; // androidx.fragment.app.Fragment
        v8.mParentFragment = v1; // androidx.fragment.app.Fragment
        v1 = v7.mParent; // androidx.fragment.app.Fragment
        if (v1 == null) goto L_0206;
        v1 = v1.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        goto L_0212;
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getFragmentManagerImpl -> androidx.fragment.app.FragmentManagerImpl
        result = androidx.fragment.app.FragmentHostCallback.getFragmentManagerImpl(v1);
        v1 = result;
        v8.mFragmentManager = v1; // androidx.fragment.app.FragmentManagerImpl
        v1 = v8.mTarget; // androidx.fragment.app.Fragment
        v15 = "Fragment ";
        if (v1 == null) goto L_02b0;
        v1 = v7.mActive; // android.util.SparseArray
        v2 = v8.mTarget; // androidx.fragment.app.Fragment
        v2 = v2.mIndex; // int
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v1, v2);
        v1 = result;
        v2 = v8.mTarget; // androidx.fragment.app.Fragment
        if (v1 != v2) goto L_0264;
        v1 = v8.mTarget; // androidx.fragment.app.Fragment
        v1 = v1.mState; // int
        if (v1 >= v9) goto L_02b0;
        v2 = v8.mTarget; // androidx.fragment.app.Fragment
        v3 = 1;
        v4 = 0;
        v5 = 0;
        v6 = 1;
        v1 = v16;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v1, v2, v3, v4, v5, v6);
        goto L_02b0;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v15);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        v3 = " declared target fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v8.mTarget; // androidx.fragment.app.Fragment
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " that does not belong to this FragmentManager!";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v1);
        v1 = result;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentPreAttached(v7, v8, v1, v14);
        v8.mCalled = v14; // boolean
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v1);
        v1 = result;
        androidx.fragment.app.Fragment.onAttach(v8, v1);
        v1 = v8.mCalled; // boolean
        if (v1 == null) goto L_034e;
        v1 = v8.mParentFragment; // androidx.fragment.app.Fragment
        if (v1 != null) goto L_02f4;
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        androidx.fragment.app.FragmentHostCallback.onAttachFragment(v1, v8);
        goto L_02fe;
        v1 = v8.mParentFragment; // androidx.fragment.app.Fragment
        androidx.fragment.app.Fragment.onAttachFragment(v1, v8);
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v1);
        v1 = result;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentAttached(v7, v8, v1, v14);
        v1 = v8.mIsCreated; // boolean
        if (v1 != null) goto L_0338;
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentPreCreated(v7, v8, v1, v14);
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.performCreate(v8, v1);
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentCreated(v7, v8, v1, v14);
        goto L_0346;
        v1 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.restoreChildFragmentState(v8, v1);
        v8.mState = v9; // int
        v8.mRetaining = v14; // boolean
        v1 = v0;
        goto L_0386;
        v1 = new androidx.fragment.app.SuperNotCalledException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v15);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        v3 = " did not call through to super.onAttach()";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new androidx.fragment.app.SuperNotCalledException(v2); */ androidx.fragment.app.SuperNotCalledException.<init>(v1, v2);
        throw v1;
        v1 = v0;
        androidx.fragment.app.FragmentManagerImpl.ensureInflatedFragmentView(v16, v17);
        if (v1 <= v9) goto L_0588;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_03c2;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v2 = "moveto ACTIVITY_CREATED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v0);
        v0 = v8.mFromLayout; // boolean
        if (v0 != null) goto L_055e;
        v0 = 0;
        v2 = v8.mContainerId; // int
        if (v2 == null) goto L_04c4;
        v2 = v8.mContainerId; // int
        v3 = -1;
        if (v2 != v3) goto L_041e;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Cannot create fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v8);
        v4 = " for a container view with no id";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        androidx.fragment.app.FragmentManagerImpl.throwException(v7, v2);
        v2 = v7.mContainer; // androidx.fragment.app.FragmentContainer
        v3 = v8.mContainerId; // int
        // virtual: androidx.fragment.app.FragmentContainer.onFindViewById -> android.view.View
        result = androidx.fragment.app.FragmentContainer.onFindViewById(v2, v3);
        v2 = result;
        v2 = (android.view.ViewGroup) v0;
        if (v2 != null) goto L_04c2;
        v0 = v8.mRestored; // boolean
        if (v0 != null) goto L_04c2;
        result = androidx.fragment.app.Fragment.getResources(v17); // android.content.res.Resources
        v0 = result;
        v3 = v8.mContainerId; // int
        // virtual: android.content.res.Resources.getResourceName -> java.lang.String
        result = android.content.res.Resources.getResourceName(v0, v3);
        v0 = result;
        goto L_045e;
        v0 = exception;
        v3 = "unknown";
        v0 = v3;
        v3 = new java.lang.IllegalArgumentException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "No view found for id 0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v8.mContainerId; // int
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = " (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v5 = ") for fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v3, v4);
        androidx.fragment.app.FragmentManagerImpl.throwException(v7, v3);
        v0 = v2;
        v8.mContainer = v0; // android.view.ViewGroup
        v2 = v8.mSavedFragmentState; // android.os.Bundle
        // virtual: androidx.fragment.app.Fragment.performGetLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.Fragment.performGetLayoutInflater(v8, v2);
        v2 = result;
        v3 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.performCreateView(v8, v2, v0, v3);
        v2 = v8.mView; // android.view.View
        if (v2 == null) goto L_055a;
        v2 = v8.mView; // android.view.View
        v8.mInnerView = v2; // android.view.View
        v2 = v8.mView; // android.view.View
        android.view.View.setSaveFromParentEnabled(v2, v14);
        if (v0 == null) goto L_0506;
        v2 = v8.mView; // android.view.View
        android.view.ViewGroup.addView(v0, v2);
        v2 = v8.mHidden; // boolean
        if (v2 == null) goto L_051c;
        v2 = v8.mView; // android.view.View
        v3 = 8;
        android.view.View.setVisibility(v2, v3);
        v2 = v8.mView; // android.view.View
        v3 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.onViewCreated(v8, v2, v3);
        v2 = v8.mView; // android.view.View
        v3 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentViewCreated(v7, v8, v2, v3, v14);
        v2 = v8.mView; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v2 = result;
        if (v2 != null) goto L_0552;
        v2 = v8.mContainer; // android.view.ViewGroup
        if (v2 == null) goto L_0552;
        goto L_0554;
        v9 = 0;
        v8.mIsNewlyAdded = v9; // boolean
        goto L_055e;
        v8.mInnerView = v13; // android.view.View
        v0 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.performActivityCreated(v8, v0);
        v0 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentActivityCreated(v7, v8, v0, v14);
        v0 = v8.mView; // android.view.View
        if (v0 == null) goto L_0584;
        v0 = v8.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.restoreViewState(v8, v0);
        v8.mSavedFragmentState = v13; // android.os.Bundle
        v0 = v1;
        if (v0 <= v11) goto L_05cc;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_05c0;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "moveto STARTED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        androidx.fragment.app.Fragment.performStart(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentStarted(v7, v8, v14);
        if (v0 <= v10) goto L_0616;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_0602;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "moveto RESUMED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        androidx.fragment.app.Fragment.performResume(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentResumed(v7, v8, v14);
        v8.mSavedFragmentState = v13; // android.os.Bundle
        v8.mSavedViewState = v13; // android.util.SparseArray
        v2 = v19;
        v4 = v20;
        goto L_08f8;
        v1 = v8.mState; // int
        if (v1 <= v0) goto L_08f0;
        v1 = v8.mState; // int
        switch (v1) { /* packed/sparse-switch */ }
        v2 = v19;
        v4 = v20;
        goto L_08f8;
        v1 = 4;
        if (v0 >= v1) goto L_0684;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_0678;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "movefrom RESUMED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        androidx.fragment.app.Fragment.performPause(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentPaused(v7, v8, v14);
        if (v0 >= v10) goto L_06c6;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_06ba;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "movefrom STARTED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        androidx.fragment.app.Fragment.performStop(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentStopped(v7, v8, v14);
        if (v0 >= v11) goto L_07f0;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_06fc;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "movefrom ACTIVITY_CREATED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        v1 = v8.mView; // android.view.View
        if (v1 == null) goto L_0722;
        v1 = v7.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.onShouldSaveFragmentState -> boolean
        result = androidx.fragment.app.FragmentHostCallback.onShouldSaveFragmentState(v1, v8);
        v1 = result;
        if (v1 == null) goto L_0722;
        v1 = v8.mSavedViewState; // android.util.SparseArray
        if (v1 != null) goto L_0722;
        androidx.fragment.app.FragmentManagerImpl.saveFragmentViewState(v16, v17);
        androidx.fragment.app.Fragment.performDestroyView(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentViewDestroyed(v7, v8, v14);
        v1 = v8.mView; // android.view.View
        if (v1 == null) goto L_07c8;
        v1 = v8.mContainer; // android.view.ViewGroup
        if (v1 == null) goto L_07c8;
        v1 = v8.mContainer; // android.view.ViewGroup
        v2 = v8.mView; // android.view.View
        android.view.ViewGroup.endViewTransition(v1, v2);
        v1 = v8.mView; // android.view.View
        android.view.View.clearAnimation(v1);
        v1 = 0;
        v2 = v7.mCurState; // int
        v3 = 0;
        if (v2 <= 0) goto L_07a2;
        v2 = v7.mDestroyed; // boolean
        if (v2 != null) goto L_07a2;
        v2 = v8.mView; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v2 = result;
        if (v2 != null) goto L_0798;
        v2 = v8.mPostponedAlpha; // float
        v2 = cmpl-float(v2, v3);
        if (v2 < 0) goto L_0798;
        v2 = v19;
        v4 = v20;
        // virtual: androidx.fragment.app.FragmentManagerImpl.loadAnimation -> androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator
        result = androidx.fragment.app.FragmentManagerImpl.loadAnimation(v7, v8, v2, v14, v4);
        v1 = result;
        goto L_07aa;
        v2 = v19;
        v4 = v20;
        goto L_07aa;
        v2 = v19;
        v4 = v20;
        v8.mPostponedAlpha = v3; // float
        if (v1 == null) goto L_07b8;
        androidx.fragment.app.FragmentManagerImpl.animateRemoveFragment(v7, v8, v1, v0);
        v3 = v8.mContainer; // android.view.ViewGroup
        v5 = v8.mView; // android.view.View
        android.view.ViewGroup.removeView(v3, v5);
        goto L_07d0;
        v2 = v19;
        v4 = v20;
        v8.mContainer = v13; // android.view.ViewGroup
        v8.mView = v13; // android.view.View
        v8.mViewLifecycleOwner = v13; // androidx.lifecycle.LifecycleOwner
        v1 = v8.mViewLifecycleOwnerLiveData; // androidx.lifecycle.MutableLiveData
        androidx.lifecycle.MutableLiveData.setValue(v1, v13);
        v8.mInnerView = v13; // android.view.View
        v8.mInLayout = v14; // boolean
        goto L_0802;
        v2 = v19;
        v4 = v20;
        goto L_0802;
        v2 = v19;
        v4 = v20;
        if (v0 >= v9) goto L_08f8;
        v1 = v7.mDestroyed; // boolean
        if (v1 == null) goto L_0852;
        result = androidx.fragment.app.Fragment.getAnimatingAway(v17); // android.view.View
        v1 = result;
        if (v1 == null) goto L_0830;
        result = androidx.fragment.app.Fragment.getAnimatingAway(v17); // android.view.View
        v1 = result;
        androidx.fragment.app.Fragment.setAnimatingAway(v8, v13);
        android.view.View.clearAnimation(v1);
        goto L_0852;
        result = androidx.fragment.app.Fragment.getAnimator(v17); // android.animation.Animator
        v1 = result;
        if (v1 == null) goto L_0852;
        result = androidx.fragment.app.Fragment.getAnimator(v17); // android.animation.Animator
        v1 = result;
        androidx.fragment.app.Fragment.setAnimator(v8, v13);
        android.animation.Animator.cancel(v1);
        result = androidx.fragment.app.Fragment.getAnimatingAway(v17); // android.view.View
        v1 = result;
        if (v1 != null) goto L_08e6;
        result = androidx.fragment.app.Fragment.getAnimator(v17); // android.animation.Animator
        v1 = result;
        if (v1 == null) goto L_086c;
        goto L_08e6;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_089e;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "movefrom CREATED: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v12, v1);
        v1 = v8.mRetaining; // boolean
        if (v1 != null) goto L_08b4;
        androidx.fragment.app.Fragment.performDestroy(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentDestroyed(v7, v8, v14);
        goto L_08b8;
        v8.mState = v14; // int
        androidx.fragment.app.Fragment.performDetach(v17);
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentDetached(v7, v8, v14);
        if (v21 != null) goto L_08f8;
        v1 = v8.mRetaining; // boolean
        if (v1 != null) goto L_08d8;
        androidx.fragment.app.FragmentManagerImpl.makeInactive(v16, v17);
        goto L_08f8;
        v8.mHost = v13; // androidx.fragment.app.FragmentHostCallback
        v8.mParentFragment = v13; // androidx.fragment.app.Fragment
        v8.mFragmentManager = v13; // androidx.fragment.app.FragmentManagerImpl
        goto L_08f8;
        androidx.fragment.app.Fragment.setStateAfterAnimating(v8, v0);
        v0 = 1;
        goto L_08f8;
        v2 = v19;
        v4 = v20;
        v1 = v8.mState; // int
        if (v1 == v0) goto L_0962;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "moveToState: Fragment state for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        v3 = " not updated inline; ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = "expected state ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v3 = " found ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = v8.mState; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v12, v1);
        v8.mState = v0; // int
        return;
        v0 = v0;
        v0 = v0;
        v1 = v0[v0];
        v0[v0] = v2;
        android.app.ActivityManager$MemoryInfo.availMem = v2; // static long
        v0 = v0;
        v0 = v0;
        // op_0xe6
        v0[v0] = v0;
        switch (v0) { /* packed/sparse-switch */ }
    }

    public void method_26805() {
        v3 = this;
        v0 = 0;
        v3.mSavedNonConfig = v0; // androidx.fragment.app.FragmentManagerNonConfig
        v0 = 0;
        v3.mStateSaved = v0; // boolean
        v3.mStopped = v0; // boolean
        v0 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0046;
        v2 = v3.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.fragment.app.Fragment) v0;
        if (v2 == null) goto L_0040;
        androidx.fragment.app.Fragment.noteStateNotSaved(v2);
        v1 = v1 + 1;
        goto L_0022;
        return;
    }

    public void method_26806() {
        v16 = this;
        v17 = v25;
        v18 = v26;
        v19 = v27;
        v20 = v28;
        v6 = v16;
        v7 = v19;
        v8 = v20;
        v0 = "fragment";
        v9 = v18;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v9);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_003a;
        return v1;
        v0 = "class";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v1, v0);
        v0 = result;
        v2 = androidx.fragment.app.FragmentManagerImpl$FragmentTag.Fragment; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v2);
        v10 = result;
        v2 = 0;
        if (v0 != null) goto L_0066;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v10, v2);
        v0 = result;
        v11 = v0;
        goto L_0068;
        v11 = v0;
        v0 = 1;
        v3 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v10, v0, v3);
        v12 = result;
        v4 = 2;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v10, v4);
        v13 = result;
        android.content.res.TypedArray.recycle(v10);
        v4 = v6.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v4);
        v4 = result;
        // static: androidx.fragment.app.Fragment.isSupportFragmentClass -> boolean
        result = androidx.fragment.app.Fragment.isSupportFragmentClass(v4, v11);
        v4 = result;
        if (v4 != null) goto L_009e;
        return v1;
        if (v17 == null) goto L_00aa;
        result = android.view.View.getId(v17); // int
        v2 = result;
        v14 = v2;
        if (v14 != v3) goto L_00f8;
        if (v12 != v3) goto L_00f8;
        if (v13 == null) goto L_00ba;
        goto L_00f8;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        result = android.util.AttributeSet.getPositionDescription(v20); // java.lang.String
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ": Must specify unique android:id, android:tag, or have a parent with an id for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        if (v12 == v3) goto L_0106;
        // virtual: androidx.fragment.app.FragmentManagerImpl.findFragmentById -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.findFragmentById(v6, v12);
        v2 = result;
        goto L_0108;
        v2 = v1;
        if (v2 != null) goto L_0118;
        if (v13 == null) goto L_0118;
        // virtual: androidx.fragment.app.FragmentManagerImpl.findFragmentByTag -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.findFragmentByTag(v6, v13);
        v2 = result;
        if (v2 != null) goto L_0128;
        if (v14 == v3) goto L_0128;
        // virtual: androidx.fragment.app.FragmentManagerImpl.findFragmentById -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.findFragmentById(v6, v14);
        v2 = result;
        v3 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v3 == null) goto L_018c;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "onCreateView: id=0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v12);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " fname=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v11);
        v4 = " existing=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v4, v3);
        if (v2 != null) goto L_01e6;
        v3 = v6.mContainer; // androidx.fragment.app.FragmentContainer
        // virtual: androidx.fragment.app.FragmentContainer.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentContainer.instantiate(v3, v7, v11, v1);
        v2 = result;
        v2.mFromLayout = v0; // boolean
        if (v12 == null) goto L_01a8;
        v1 = v12;
        goto L_01aa;
        v1 = v14;
        v2.mFragmentId = v1; // int
        v2.mContainerId = v14; // int
        v2.mTag = v13; // java.lang.String
        v2.mInLayout = v0; // boolean
        v2.mFragmentManager = v6; // androidx.fragment.app.FragmentManagerImpl
        v1 = v6.mHost; // androidx.fragment.app.FragmentHostCallback
        v2.mHost = v1; // androidx.fragment.app.FragmentHostCallback
        v1 = v6.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v1);
        v1 = result;
        v3 = v2.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.onInflate(v2, v1, v8, v3);
        androidx.fragment.app.FragmentManagerImpl.addFragment(v6, v2, v0);
        v15 = v2;
        goto L_021a;
        v1 = v2.mInLayout; // boolean
        if (v1 != null) goto L_02b8;
        v2.mInLayout = v0; // boolean
        v1 = v6.mHost; // androidx.fragment.app.FragmentHostCallback
        v2.mHost = v1; // androidx.fragment.app.FragmentHostCallback
        v1 = v2.mRetaining; // boolean
        if (v1 != null) goto L_0218;
        v1 = v6.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v1);
        v1 = result;
        v3 = v2.mSavedFragmentState; // android.os.Bundle
        androidx.fragment.app.Fragment.onInflate(v2, v1, v8, v3);
        v15 = v2;
        v1 = v6.mCurState; // int
        if (v1 >= v0) goto L_0240;
        v0 = v15.mFromLayout; // boolean
        if (v0 == null) goto L_0240;
        v2 = 1;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v16;
        v1 = v15;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v0, v1, v2, v3, v4, v5);
        goto L_0246;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v6, v15);
        v0 = v15.mView; // android.view.View
        if (v0 == null) goto L_027c;
        if (v12 == null) goto L_025c;
        v0 = v15.mView; // android.view.View
        android.view.View.setId(v0, v12);
        v0 = v15.mView; // android.view.View
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v0);
        v0 = result;
        if (v0 != null) goto L_0276;
        v0 = v15.mView; // android.view.View
        android.view.View.setTag(v0, v13);
        v0 = v15.mView; // android.view.View
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v11);
        v2 = " did not create a view.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        result = android.util.AttributeSet.getPositionDescription(v20); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = ": Duplicate id 0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v12);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = ", tag ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v13);
        v3 = ", or parent id 0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v14);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = " with another fragment for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_26807() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        // virtual: androidx.fragment.app.FragmentManagerImpl.onCreateView -> android.view.View
        result = androidx.fragment.app.FragmentManagerImpl.onCreateView(v1, v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_26808() {
        v7 = this;
        v8 = v13;
        v0 = v8.mDeferStart; // boolean
        if (v0 == null) goto L_003a;
        v0 = v7.mExecutingActions; // boolean
        if (v0 == null) goto L_0020;
        v0 = 1;
        v7.mHavePendingDeferredStart = v0; // boolean
        return;
        v0 = 0;
        v8.mDeferStart = v0; // boolean
        v3 = v7.mCurState; // int
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v1 = v7;
        v2 = v8;
        androidx.fragment.app.FragmentManagerImpl.moveToState(v1, v2, v3, v4, v5, v6);
        return;
    }

    public void method_26809() {
        v4 = this;
        v0 = new androidx.fragment.app.FragmentManagerImpl$PopBackStackState();
        v1 = 0;
        v2 = -1;
        v3 = 0;
        v0 = /* new androidx.fragment.app.FragmentManagerImpl$PopBackStackState(v4, v1, v2, v3); */ androidx.fragment.app.FragmentManagerImpl$PopBackStackState.<init>(v0, v4, v1, v2, v3);
        androidx.fragment.app.FragmentManagerImpl.enqueueAction(v4, v0, v3);
        return;
    }

    public void method_26810() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v4 < 0) goto L_0026;
        v0 = new androidx.fragment.app.FragmentManagerImpl$PopBackStackState();
        v1 = 0;
        v0 = /* new androidx.fragment.app.FragmentManagerImpl$PopBackStackState(v3, v1, v4, v5); */ androidx.fragment.app.FragmentManagerImpl$PopBackStackState.<init>(v0, v3, v1, v4, v5);
        v1 = 0;
        androidx.fragment.app.FragmentManagerImpl.enqueueAction(v3, v0, v1);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Bad id: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_26811() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new androidx.fragment.app.FragmentManagerImpl$PopBackStackState();
        v1 = -1;
        v0 = /* new androidx.fragment.app.FragmentManagerImpl$PopBackStackState(v2, v3, v1, v4); */ androidx.fragment.app.FragmentManagerImpl$PopBackStackState.<init>(v0, v2, v3, v1, v4);
        v1 = 0;
        androidx.fragment.app.FragmentManagerImpl.enqueueAction(v2, v0, v1);
        return;
    }

    public void method_26812() {
        v3 = this;
        androidx.fragment.app.FragmentManagerImpl.checkStateLoss(v3);
        v0 = 0;
        v1 = -1;
        v2 = 0;
        // direct: androidx.fragment.app.FragmentManagerImpl.popBackStackImmediate -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.popBackStackImmediate(v3, v0, v1, v2);
        v0 = result;
        return v0;
    }

    public void method_26813() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.fragment.app.FragmentManagerImpl.checkStateLoss(v3);
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v3);
        if (v4 < 0) goto L_0028;
        v0 = 0;
        // direct: androidx.fragment.app.FragmentManagerImpl.popBackStackImmediate -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.popBackStackImmediate(v3, v0, v4, v5);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Bad id: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_26814() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.fragment.app.FragmentManagerImpl.checkStateLoss(v1);
        v0 = -1;
        // direct: androidx.fragment.app.FragmentManagerImpl.popBackStackImmediate -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.popBackStackImmediate(v1, v2, v0, v3);
        v0 = result;
        return v0;
    }

     void method_26816() {
        v5 = this;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v0 = v5.mBackStack; // java.util.ArrayList
        v1 = 0;
        if (v0 != null) goto L_0024;
        return v1;
        v2 = 1;
        if (v8 != null) goto L_006a;
        if (v9 >= 0) goto L_006a;
        v3 = v10 & 1;
        if (v3 != null) goto L_006a;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 -= v2;
        if (v0 >= 0) goto L_0046;
        return v1;
        v1 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v1, v0);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v1);
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v1);
        goto L_0160;
        v3 = -1;
        if (v8 != null) goto L_0074;
        if (v9 < 0) goto L_0114;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 -= v2;
        v3 = v0;
        if (v3 < 0) goto L_00c4;
        v0 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v0 = result;
        v0 = (androidx.fragment.app.BackStackRecord) v0;
        if (v8 == null) goto L_00ae;
        // virtual: androidx.fragment.app.BackStackRecord.getName -> java.lang.String
        result = androidx.fragment.app.BackStackRecord.getName(v0);
        v4 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v4);
        v4 = result;
        if (v4 == null) goto L_00ae;
        goto L_00c4;
        if (v9 < 0) goto L_00bc;
        v4 = v0.mIndex; // int
        if (v9 != v4) goto L_00bc;
        goto L_00c4;
        v3 = v3 + -1;
        goto L_0080;
        if (v3 >= 0) goto L_00ca;
        return v1;
        v0 = v10 & 1;
        if (v0 == null) goto L_0114;
        v3 = v3 + -1;
        if (v3 < 0) goto L_0114;
        v0 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v0 = result;
        v0 = (androidx.fragment.app.BackStackRecord) v0;
        if (v8 == null) goto L_0102;
        // virtual: androidx.fragment.app.BackStackRecord.getName -> java.lang.String
        result = androidx.fragment.app.BackStackRecord.getName(v0);
        v4 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v4);
        v4 = result;
        if (v4 != null) goto L_010e;
        if (v9 < 0) goto L_0114;
        v4 = v0.mIndex; // int
        if (v9 != v4) goto L_0114;
        v3 = v3 + -1;
        goto L_00d6;
        v0 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 -= v2;
        if (v3 != v0) goto L_0128;
        return v1;
        v0 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 -= v2;
        if (v0 <= v3) goto L_0160;
        v1 = v5.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v1, v0);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v1);
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v1);
        v0 = v0 + -1;
        goto L_0136;
        return v2;
    }

    public void method_26818() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v6.mIndex; // int
        if (v0 >= 0) goto L_0058;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        v2 = " is not currently in the FragmentManager";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        androidx.fragment.app.FragmentManagerImpl.throwException(v3, v0);
        v0 = v6.mIndex; // int
        android.os.Bundle.putInt(v4, v5, v0);
        return;
    }

    public void method_26819() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        v1 = new androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder();
        v1 = /* new androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder(v3, v4); */ androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder.<init>(v1, v3, v4);
        // virtual: java.util.concurrent.CopyOnWriteArrayList.add -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.add(v0, v1);
        return;
    }

    public void method_26820() {
        v4 = this;
        v5 = v10;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0056;
        v0 = "FragmentManager";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "remove: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = " nesting=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v5.mBackStackNesting; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v1);
        // virtual: androidx.fragment.app.Fragment.isInBackStack -> boolean
        result = androidx.fragment.app.Fragment.isInBackStack(v5);
        v0 = result;
        v1 = 1;
        v0 ^= v1;
        v2 = v5.mDetached; // boolean
        if (v2 == null) goto L_006e;
        if (v0 == null) goto L_009e;
        v2 = v4.mAdded; // java.util.ArrayList
        synchronized (v2) {
        v3 = v4.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v3, v5);
        } // end synchronized v2
        v2 = v5.mHasMenu; // boolean
        if (v2 == null) goto L_0094;
        v2 = v5.mMenuVisible; // boolean
        if (v2 == null) goto L_0094;
        v4.mNeedMenuInvalidate = v1; // boolean
        v2 = 0;
        v5.mAdded = v2; // boolean
        v5.mRemoving = v1; // boolean
        return;
        v1 = exception;
        } // end synchronized v2
        throw v1;
    }

    public void method_26821() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackStackChangeListeners; // java.util.ArrayList
        if (v0 == null) goto L_0016;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

     void method_26823() {
        v2 = this;
        v0 = v2.mBackStackChangeListeners; // java.util.ArrayList
        if (v0 == null) goto L_003a;
        v0 = 0;
        v1 = v2.mBackStackChangeListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v2.mBackStackChangeListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.FragmentManager$OnBackStackChangedListener) v0;
        androidx.fragment.app.FragmentManager$OnBackStackChangedListener.onBackStackChanged(v1);
        v0 = v0 + 1;
        goto L_000e;
        return;
    }

     void method_26824() {
        v16 = this;
        v17 = v23;
        v18 = v24;
        v1 = v16;
        if (v17 != null) goto L_0016;
        return;
        v2 = v17;
        v2 = (androidx.fragment.app.FragmentManagerState) v0;
        v0 = v2.mActive; // androidx.fragment.app.FragmentState[]
        if (v0 != null) goto L_0028;
        return;
        v0 = 0;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        if (v18 == null) goto L_0180;
        result = androidx.fragment.app.FragmentManagerNonConfig.getFragments(v18); // java.util.List
        v6 = result;
        result = androidx.fragment.app.FragmentManagerNonConfig.getChildNonConfigs(v18); // java.util.List
        v0 = result;
        result = androidx.fragment.app.FragmentManagerNonConfig.getViewModelStores(v18); // java.util.List
        v3 = result;
        if (v6 == null) goto L_005a;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v6);
        v7 = result;
        goto L_005c;
        v7 = 0;
        v8 = 0;
        if (v8 >= v7) goto L_017a;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v8);
        v9 = result;
        v9 = (androidx.fragment.app.Fragment) v0;
        v10 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v10 == null) goto L_00a6;
        v10 = "FragmentManager";
        v11 = new java.lang.StringBuilder();
        v11 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v11);
        v12 = "restoreAllState: re-attaching retained ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v11);
        v11 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v10, v11);
        v10 = 0;
        v11 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v11 = v11.length;
        if (v10 >= v11) goto L_00cc;
        v11 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v11 = v0[v11];
        v11 = v11.mIndex; // int
        v12 = v9.mIndex; // int
        if (v11 == v12) goto L_00cc;
        v10 = v10 + 1;
        goto L_00a8;
        v11 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v11 = v11.length;
        if (v10 != v11) goto L_010e;
        v11 = new java.lang.IllegalStateException();
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        v13 = "Could not find active fragment with index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        v13 = v9.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        v11 = /* new java.lang.IllegalStateException(v12); */ java.lang.IllegalStateException.<init>(v11, v12);
        androidx.fragment.app.FragmentManagerImpl.throwException(v1, v11);
        v11 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v11 = v0[v11];
        v11.mInstance = v9; // androidx.fragment.app.Fragment
        v9.mSavedViewState = v4; // android.util.SparseArray
        v9.mBackStackNesting = v5; // int
        v9.mInLayout = v5; // boolean
        v9.mAdded = v5; // boolean
        v9.mTarget = v4; // androidx.fragment.app.Fragment
        v12 = v11.mSavedFragmentState; // android.os.Bundle
        if (v12 == null) goto L_0172;
        v12 = v11.mSavedFragmentState; // android.os.Bundle
        v13 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v13);
        v13 = result;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v13);
        v13 = result;
        android.os.Bundle.setClassLoader(v12, v13);
        v12 = v11.mSavedFragmentState; // android.os.Bundle
        v13 = "android:view_state";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v12, v13);
        v12 = result;
        v9.mSavedViewState = v12; // android.util.SparseArray
        v12 = v11.mSavedFragmentState; // android.os.Bundle
        v9.mSavedFragmentState = v12; // android.os.Bundle
        v8 = v8 + 1;
        goto L_005e;
        v6 = v3;
        v3 = v0;
        goto L_0184;
        v6 = v3;
        v3 = v0;
        v0 = new android.util.SparseArray();
        v7 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v7 = v7.length;
        v0 = /* new android.util.SparseArray(v7); */ android.util.SparseArray.<init>(v0, v7);
        v1.mActive = v0; // android.util.SparseArray
        v0 = 0;
        v7 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v7 = v7.length;
        if (v0 >= v7) goto L_027a;
        v7 = v2.mActive; // androidx.fragment.app.FragmentState[]
        v7 = v0[v7];
        if (v7 == null) goto L_0272;
        v8 = 0;
        if (v3 == null) goto L_01d4;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v3);
        v9 = result;
        if (v0 >= v9) goto L_01d4;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v0);
        v9 = result;
        v8 = v9;
        v8 = (androidx.fragment.app.FragmentManagerNonConfig) v0;
        v14 = v8;
        goto L_01d6;
        v14 = v8;
        v8 = 0;
        if (v6 == null) goto L_01fa;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v6);
        v9 = result;
        if (v0 >= v9) goto L_01fa;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v0);
        v9 = result;
        v8 = v9;
        v8 = (androidx.lifecycle.ViewModelStore) v0;
        v15 = v8;
        goto L_01fc;
        v15 = v8;
        v9 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v10 = v1.mContainer; // androidx.fragment.app.FragmentContainer
        v11 = v1.mParent; // androidx.fragment.app.Fragment
        v8 = v7;
        v12 = v14;
        v13 = v15;
        result = androidx.fragment.app.FragmentState.instantiate(v8, v9, v10, v11, v12, v13); // androidx.fragment.app.Fragment
        v8 = result;
        v9 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v9 == null) goto L_0260;
        v9 = "FragmentManager";
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        v11 = "restoreAllState: active #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v0);
        v11 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v9, v10);
        v9 = v1.mActive; // android.util.SparseArray
        v10 = v8.mIndex; // int
        android.util.SparseArray.put(v9, v10, v8);
        v7.mInstance = v4; // androidx.fragment.app.Fragment
        v0 = v0 + 1;
        goto L_019a;
        if (v18 == null) goto L_031c;
        result = androidx.fragment.app.FragmentManagerNonConfig.getFragments(v18); // java.util.List
        v0 = result;
        if (v0 == null) goto L_0294;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v7 = result;
        goto L_0296;
        v7 = 0;
        v8 = 0;
        if (v8 >= v7) goto L_031c;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v8);
        v9 = result;
        v9 = (androidx.fragment.app.Fragment) v0;
        v10 = v9.mTargetIndex; // int
        if (v10 < 0) goto L_0316;
        v10 = v1.mActive; // android.util.SparseArray
        v11 = v9.mTargetIndex; // int
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v10, v11);
        v10 = result;
        v10 = (androidx.fragment.app.Fragment) v0;
        v9.mTarget = v10; // androidx.fragment.app.Fragment
        v10 = v9.mTarget; // androidx.fragment.app.Fragment
        if (v10 != null) goto L_0316;
        v10 = "FragmentManager";
        v11 = new java.lang.StringBuilder();
        v11 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v11);
        v12 = "Re-attaching retained fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v9);
        v12 = " target no longer exists: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v12);
        v12 = v9.mTargetIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v11);
        v11 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v10, v11);
        v8 = v8 + 1;
        goto L_0298;
        v0 = v1.mAdded; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        v0 = v2.mAdded; // int[]
        if (v0 == null) goto L_0428;
        v0 = 0;
        v7 = v0;
        v0 = v2.mAdded; // int[]
        v0 = v0.length;
        if (v7 >= v0) goto L_0428;
        v0 = v1.mActive; // android.util.SparseArray
        v8 = v2.mAdded; // int[]
        v8 = v0[v8];
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v8);
        v0 = result;
        v8 = v0;
        v8 = (androidx.fragment.app.Fragment) v0;
        if (v8 != null) goto L_0396;
        v0 = new java.lang.IllegalStateException();
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        v10 = "No instantiated fragment for index #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v10 = v2.mAdded; // int[]
        v10 = v0[v10];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v0 = /* new java.lang.IllegalStateException(v9); */ java.lang.IllegalStateException.<init>(v0, v9);
        androidx.fragment.app.FragmentManagerImpl.throwException(v1, v0);
        v0 = 1;
        v8.mAdded = v0; // boolean
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_03e6;
        v0 = "FragmentManager";
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        v10 = "restoreAllState: added #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v7);
        v10 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v0, v9);
        v0 = v1.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v8);
        v0 = result;
        if (v0 != null) goto L_0416;
        v9 = v1.mAdded; // java.util.ArrayList
        synchronized (v9) {
        v0 = v1.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v8);
        } // end synchronized v9
        v7 = v7 + 1;
        goto L_0332;
        v0 = exception;
        } // end synchronized v9
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v4 = "Already added!";
        v0 = /* new java.lang.IllegalStateException(v4); */ java.lang.IllegalStateException.<init>(v0, v4);
        throw v0;
        v0 = v2.mBackStack; // androidx.fragment.app.BackStackState[]
        if (v0 == null) goto L_0512;
        v0 = new java.util.ArrayList();
        v4 = v2.mBackStack; // androidx.fragment.app.BackStackState[]
        v4 = v4.length;
        v0 = /* new java.util.ArrayList(v4); */ java.util.ArrayList.<init>(v0, v4);
        v1.mBackStack = v0; // java.util.ArrayList
        v0 = 0;
        v4 = v2.mBackStack; // androidx.fragment.app.BackStackState[]
        v4 = v4.length;
        if (v0 >= v4) goto L_0510;
        v4 = v2.mBackStack; // androidx.fragment.app.BackStackState[]
        v4 = v0[v4];
        // virtual: androidx.fragment.app.BackStackState.instantiate -> androidx.fragment.app.BackStackRecord
        result = androidx.fragment.app.BackStackState.instantiate(v4, v1);
        v4 = result;
        v7 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v7 == null) goto L_04ec;
        v7 = "FragmentManager";
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "restoreAllState: back stack #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v0);
        v9 = " (index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = v4.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = "): ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v7, v8);
        v7 = new androidx.core.util.LogWriter();
        v8 = "FragmentManager";
        v7 = /* new androidx.core.util.LogWriter(v8); */ androidx.core.util.LogWriter.<init>(v7, v8);
        v8 = new java.io.PrintWriter();
        v8 = /* new java.io.PrintWriter(v7); */ java.io.PrintWriter.<init>(v8, v7);
        v9 = "  ";
        androidx.fragment.app.BackStackRecord.dump(v4, v9, v8, v5);
        java.io.PrintWriter.close(v8);
        v7 = v1.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v4);
        v7 = v4.mIndex; // int
        if (v7 < 0) goto L_0508;
        v7 = v4.mIndex; // int
        androidx.fragment.app.FragmentManagerImpl.setBackStackIndex(v1, v7, v4);
        v0 = v0 + 1;
        goto L_0446;
        goto L_0516;
        v1.mBackStack = v4; // java.util.ArrayList
        v0 = v2.mPrimaryNavActiveIndex; // int
        if (v0 < 0) goto L_0536;
        v0 = v1.mActive; // android.util.SparseArray
        v4 = v2.mPrimaryNavActiveIndex; // int
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v4);
        v0 = result;
        v0 = (androidx.fragment.app.Fragment) v0;
        v1.mPrimaryNav = v0; // androidx.fragment.app.Fragment
        v0 = v2.mNextFragmentIndex; // int
        v1.mNextFragmentIndex = v0; // int
        return;
    }

     void method_26825() {
        v1 = this;
        v0 = v1.mSavedNonConfig; // androidx.fragment.app.FragmentManagerNonConfig
        androidx.fragment.app.FragmentManagerImpl.setRetaining(v0);
        v0 = v1.mSavedNonConfig; // androidx.fragment.app.FragmentManagerNonConfig
        return v0;
    }

     void method_26827() {
        v13 = this;
        androidx.fragment.app.FragmentManagerImpl.forcePostponedTransactions(v13);
        androidx.fragment.app.FragmentManagerImpl.endAnimatingAwayFragments(v13);
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v13);
        v0 = 1;
        v13.mStateSaved = v0; // boolean
        v0 = 0;
        v13.mSavedNonConfig = v0; // androidx.fragment.app.FragmentManagerNonConfig
        v1 = v13.mActive; // android.util.SparseArray
        if (v1 == null) goto L_039c;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v1 = result;
        if (v1 > 0) goto L_003a;
        goto L_039c;
        v1 = v13.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v1 = result;
        v2 = new androidx.fragment.app.FragmentState[v1];
        v3 = 0;
        v4 = 0;
        v5 = " has cleared index: ";
        v6 = "Failure saving state: active ";
        v7 = ": ";
        v8 = "FragmentManager";
        if (v4 >= v1) goto L_01e8;
        v9 = v13.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v9, v4);
        v9 = result;
        v9 = (androidx.fragment.app.Fragment) v0;
        if (v9 == null) goto L_01e0;
        v10 = v9.mIndex; // int
        if (v10 >= 0) goto L_00c4;
        v10 = new java.lang.IllegalStateException();
        v11 = new java.lang.StringBuilder();
        v11 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v5);
        v5 = v9.mIndex; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v11);
        v5 = result;
        v10 = /* new java.lang.IllegalStateException(v5); */ java.lang.IllegalStateException.<init>(v10, v5);
        androidx.fragment.app.FragmentManagerImpl.throwException(v13, v10);
        v3 = 1;
        v5 = new androidx.fragment.app.FragmentState();
        v5 = /* new androidx.fragment.app.FragmentState(v9); */ androidx.fragment.app.FragmentState.<init>(v5, v9);
        v0[v2] = v5;
        v6 = v9.mState; // int
        if (v6 <= 0) goto L_0196;
        v6 = v5.mSavedFragmentState; // android.os.Bundle
        if (v6 != null) goto L_0196;
        // virtual: androidx.fragment.app.FragmentManagerImpl.saveFragmentBasicState -> android.os.Bundle
        result = androidx.fragment.app.FragmentManagerImpl.saveFragmentBasicState(v13, v9);
        v6 = result;
        v5.mSavedFragmentState = v6; // android.os.Bundle
        v6 = v9.mTarget; // androidx.fragment.app.Fragment
        if (v6 == null) goto L_019e;
        v6 = v9.mTarget; // androidx.fragment.app.Fragment
        v6 = v6.mIndex; // int
        if (v6 >= 0) goto L_014e;
        v6 = new java.lang.IllegalStateException();
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        v11 = "Failure saving state: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v9);
        v11 = " has target not in fragment manager: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        v11 = v9.mTarget; // androidx.fragment.app.Fragment
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        v6 = /* new java.lang.IllegalStateException(v10); */ java.lang.IllegalStateException.<init>(v6, v10);
        androidx.fragment.app.FragmentManagerImpl.throwException(v13, v6);
        v6 = v5.mSavedFragmentState; // android.os.Bundle
        if (v6 != null) goto L_0164;
        v6 = new android.os.Bundle();
        v6 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v6);
        v5.mSavedFragmentState = v6; // android.os.Bundle
        v6 = v5.mSavedFragmentState; // android.os.Bundle
        v10 = v9.mTarget; // androidx.fragment.app.Fragment
        v11 = "android:target_state";
        androidx.fragment.app.FragmentManagerImpl.putFragment(v13, v6, v11, v10);
        v6 = v9.mTargetRequestCode; // int
        if (v6 == null) goto L_019e;
        v6 = v5.mSavedFragmentState; // android.os.Bundle
        v10 = v9.mTargetRequestCode; // int
        v11 = "android:target_req_state";
        android.os.Bundle.putInt(v6, v11, v10);
        goto L_019e;
        v6 = v9.mSavedFragmentState; // android.os.Bundle
        v5.mSavedFragmentState = v6; // android.os.Bundle
        v6 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v6 == null) goto L_01e0;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v10 = "Saved state of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = v5.mSavedFragmentState; // android.os.Bundle
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v8, v6);
        v4 = v4 + 1;
        goto L_004e;
        if (v3 != null) goto L_0202;
        v4 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v4 == null) goto L_0200;
        v4 = "saveAllState: no fragments!";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v8, v4);
        return v0;
        v0 = 0;
        v4 = 0;
        v9 = v13.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v9);
        v1 = result;
        if (v1 <= 0) goto L_02da;
        v0 = new int[v1];
        v9 = 0;
        if (v9 >= v1) goto L_02da;
        v10 = v13.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v10, v9);
        v10 = result;
        v10 = (androidx.fragment.app.Fragment) v0;
        v10 = v10.mIndex; // int
        v0[v0] = v10;
        v10 = v0[v0];
        if (v10 >= 0) goto L_028a;
        v10 = new java.lang.IllegalStateException();
        v11 = new java.lang.StringBuilder();
        v11 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v6);
        v12 = v13.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v9);
        v12 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v5);
        v12 = v0[v0];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v11);
        v11 = result;
        v10 = /* new java.lang.IllegalStateException(v11); */ java.lang.IllegalStateException.<init>(v10, v11);
        androidx.fragment.app.FragmentManagerImpl.throwException(v13, v10);
        v10 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v10 == null) goto L_02d4;
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        v11 = "saveAllState: adding fragment #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v7);
        v11 = v13.mAdded; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v11, v9);
        v11 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v8, v10);
        v9 = v9 + 1;
        goto L_021c;
        v5 = v13.mBackStack; // java.util.ArrayList
        if (v5 == null) goto L_0366;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v5);
        v1 = result;
        if (v1 <= 0) goto L_0366;
        v4 = new androidx.fragment.app.BackStackState[v1];
        v5 = 0;
        if (v5 >= v1) goto L_0366;
        v6 = new androidx.fragment.app.BackStackState();
        v9 = v13.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v5);
        v9 = result;
        v9 = (androidx.fragment.app.BackStackRecord) v0;
        v6 = /* new androidx.fragment.app.BackStackState(v9); */ androidx.fragment.app.BackStackState.<init>(v6, v9);
        v0[v4] = v6;
        v6 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v6 == null) goto L_0360;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v9 = "saveAllState: adding back stack #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v9 = v13.mBackStack; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v5);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v8, v6);
        v5 = v5 + 1;
        goto L_02f4;
        v5 = new androidx.fragment.app.FragmentManagerState();
        v5 = /* new androidx.fragment.app.FragmentManagerState(); */ androidx.fragment.app.FragmentManagerState.<init>(v5);
        v5.mActive = v2; // androidx.fragment.app.FragmentState[]
        v5.mAdded = v0; // int[]
        v5.mBackStack = v4; // androidx.fragment.app.BackStackState[]
        v6 = v13.mPrimaryNav; // androidx.fragment.app.Fragment
        if (v6 == null) goto L_038c;
        v6 = v6.mIndex; // int
        v5.mPrimaryNavActiveIndex = v6; // int
        v6 = v13.mNextFragmentIndex; // int
        v5.mNextFragmentIndex = v6; // int
        androidx.fragment.app.FragmentManagerImpl.saveNonConfig(v13);
        return v5;
        return v0;
    }

     void method_26828() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.mStateBundle; // android.os.Bundle
        if (v1 != null) goto L_0020;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        v3.mStateBundle = v1; // android.os.Bundle
        v1 = v3.mStateBundle; // android.os.Bundle
        androidx.fragment.app.Fragment.performSaveInstanceState(v4, v1);
        v1 = v3.mStateBundle; // android.os.Bundle
        v2 = 0;
        androidx.fragment.app.FragmentManagerImpl.dispatchOnFragmentSaveInstanceState(v3, v4, v1, v2);
        v1 = v3.mStateBundle; // android.os.Bundle
        // virtual: android.os.Bundle.isEmpty -> boolean
        result = android.os.Bundle.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0050;
        v0 = v3.mStateBundle; // android.os.Bundle
        v1 = 0;
        v3.mStateBundle = v1; // android.os.Bundle
        v1 = v4.mView; // android.view.View
        if (v1 == null) goto L_005e;
        androidx.fragment.app.FragmentManagerImpl.saveFragmentViewState(v3, v4);
        v1 = v4.mSavedViewState; // android.util.SparseArray
        if (v1 == null) goto L_0086;
        if (v0 != null) goto L_0076;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        v0 = v1;
        v1 = v4.mSavedViewState; // android.util.SparseArray
        v2 = "android:view_state";
        android.os.Bundle.putSparseParcelableArray(v0, v2, v1);
        v1 = v4.mUserVisibleHint; // boolean
        if (v1 != null) goto L_00ae;
        if (v0 != null) goto L_009e;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        v0 = v1;
        v1 = v4.mUserVisibleHint; // boolean
        v2 = "android:user_visible_hint";
        android.os.Bundle.putBoolean(v0, v2, v1);
        return v0;
    }

    public void method_26829() {
        v3 = this;
        v4 = v9;
        v0 = v4.mIndex; // int
        if (v0 >= 0) goto L_0050;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is not currently in the FragmentManager";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        androidx.fragment.app.FragmentManagerImpl.throwException(v3, v0);
        v0 = v4.mState; // int
        v1 = 0;
        if (v0 <= 0) goto L_0072;
        // virtual: androidx.fragment.app.FragmentManagerImpl.saveFragmentBasicState -> android.os.Bundle
        result = androidx.fragment.app.FragmentManagerImpl.saveFragmentBasicState(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0070;
        v1 = new androidx.fragment.app.Fragment$SavedState();
        v1 = /* new androidx.fragment.app.Fragment$SavedState(v0); */ androidx.fragment.app.Fragment$SavedState.<init>(v1, v0);
        return v1;
        return v1;
    }

     void method_26830() {
        v2 = this;
        v3 = v8;
        v0 = v3.mInnerView; // android.view.View
        if (v0 != null) goto L_0012;
        return;
        v0 = v2.mStateArray; // android.util.SparseArray
        if (v0 != null) goto L_002a;
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v2.mStateArray = v0; // android.util.SparseArray
        goto L_0030;
        android.util.SparseArray.clear(v0);
        v0 = v3.mInnerView; // android.view.View
        v1 = v2.mStateArray; // android.util.SparseArray
        android.view.View.saveHierarchyState(v0, v1);
        v0 = v2.mStateArray; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_005c;
        v0 = v2.mStateArray; // android.util.SparseArray
        v3.mSavedViewState = v0; // android.util.SparseArray
        v0 = 0;
        v2.mStateArray = v0; // android.util.SparseArray
        return;
    }

     void method_26831() {
        v9 = this;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = v9.mActive; // android.util.SparseArray
        v4 = 0;
        if (v3 == null) goto L_0150;
        v3 = 0;
        v5 = v9.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v5);
        v5 = result;
        if (v3 >= v5) goto L_0150;
        v5 = v9.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v5, v3);
        v5 = result;
        v5 = (androidx.fragment.app.Fragment) v0;
        if (v5 == null) goto L_0148;
        v6 = v5.mRetainInstance; // boolean
        if (v6 == null) goto L_00a8;
        if (v0 != null) goto L_0052;
        v6 = new java.util.ArrayList();
        v6 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v6);
        v0 = v6;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v5);
        v6 = v5.mTarget; // androidx.fragment.app.Fragment
        if (v6 == null) goto L_006a;
        v6 = v5.mTarget; // androidx.fragment.app.Fragment
        v6 = v6.mIndex; // int
        goto L_006c;
        v6 = -1;
        v5.mTargetIndex = v6; // int
        v6 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v6 == null) goto L_00a8;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "retainNonConfig: keeping retained ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v7 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v7, v6);
        v6 = v5.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        if (v6 == null) goto L_00c4;
        v6 = v5.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.saveNonConfig(v6);
        v6 = v5.mChildFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v6 = v6.mSavedNonConfig; // androidx.fragment.app.FragmentManagerNonConfig
        goto L_00c8;
        v6 = v5.mChildNonConfig; // androidx.fragment.app.FragmentManagerNonConfig
        if (v1 != null) goto L_00fa;
        if (v6 == null) goto L_00fa;
        v7 = new java.util.ArrayList();
        v8 = v9.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v8);
        v8 = result;
        v7 = /* new java.util.ArrayList(v8); */ java.util.ArrayList.<init>(v7, v8);
        v1 = v7;
        v7 = 0;
        if (v7 >= v3) goto L_00fa;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v4);
        v7 = v7 + 1;
        goto L_00ea;
        if (v1 == null) goto L_0104;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v6);
        if (v2 != null) goto L_013a;
        v7 = v5.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v7 == null) goto L_013a;
        v7 = new java.util.ArrayList();
        v8 = v9.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v8);
        v8 = result;
        v7 = /* new java.util.ArrayList(v8); */ java.util.ArrayList.<init>(v7, v8);
        v2 = v7;
        v7 = 0;
        if (v7 >= v3) goto L_013a;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v4);
        v7 = v7 + 1;
        goto L_012a;
        if (v2 == null) goto L_0148;
        v7 = v5.mViewModelStore; // androidx.lifecycle.ViewModelStore
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v7);
        v3 = v3 + 1;
        goto L_0016;
        if (v0 != null) goto L_0162;
        if (v1 != null) goto L_0162;
        if (v2 != null) goto L_0162;
        v9.mSavedNonConfig = v4; // androidx.fragment.app.FragmentManagerNonConfig
        goto L_0170;
        v3 = new androidx.fragment.app.FragmentManagerNonConfig();
        v3 = /* new androidx.fragment.app.FragmentManagerNonConfig(v0, v1, v2); */ androidx.fragment.app.FragmentManagerNonConfig.<init>(v3, v0, v1, v2);
        v9.mSavedNonConfig = v3; // androidx.fragment.app.FragmentManagerNonConfig
        return;
    }

     void method_26832() {
        v4 = this;
        synchronized (v4) {
        v0 = v4.mPostponedTransactions; // java.util.ArrayList
        v1 = 0;
        v2 = 1;
        if (v0 == null) goto L_0022;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        v3 = v4.mPendingActions; // java.util.ArrayList
        if (v3 == null) goto L_003a;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v3 != v2) goto L_003a;
        v1 = 1;
        if (v0 != null) goto L_0042;
        if (v1 == null) goto L_006e;
        v2 = v4.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getHandler -> android.os.Handler
        result = androidx.fragment.app.FragmentHostCallback.getHandler(v2);
        v2 = result;
        v3 = v4.mExecCommit; // java.lang.Runnable
        android.os.Handler.removeCallbacks(v2, v3);
        v2 = v4.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getHandler -> android.os.Handler
        result = androidx.fragment.app.FragmentHostCallback.getHandler(v2);
        v2 = result;
        v3 = v4.mExecCommit; // java.lang.Runnable
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v2, v3);
        } // end synchronized v4
        return;
        v0 = exception;
        } // end synchronized v4
        throw v0;
    }

    public void method_26833() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        synchronized (v4) {
        v0 = v4.mBackStackIndices; // java.util.ArrayList
        if (v0 != null) goto L_0024;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v4.mBackStackIndices = v0; // java.util.ArrayList
        v0 = v4.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v5 >= v0) goto L_008c;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_007e;
        v1 = "FragmentManager";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Setting back stack index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = " to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v2);
        v1 = v4.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.set -> java.lang.Object
        result = java.util.ArrayList.set(v1, v5, v6);
        goto L_0156;
        if (v0 >= v5) goto L_0102;
        v1 = v4.mBackStackIndices; // java.util.ArrayList
        v2 = 0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        v1 = v4.mAvailBackStackIndices; // java.util.ArrayList
        if (v1 != null) goto L_00b2;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v4.mAvailBackStackIndices = v1; // java.util.ArrayList
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_00ea;
        v1 = "FragmentManager";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Adding available back stack index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v2);
        v1 = v4.mAvailBackStackIndices; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v2 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        v0 = v0 + 1;
        goto L_008c;
        v1 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_014c;
        v1 = "FragmentManager";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Adding back stack index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = " with ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v2);
        v1 = v4.mBackStackIndices; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v6);
        } // end synchronized v4
        return;
        v0 = exception;
        } // end synchronized v4
        throw v0;
    }

    public void method_26835() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_0078;
        v0 = v3.mActive; // android.util.SparseArray
        v1 = v4.mIndex; // int
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v1);
        v0 = result;
        if (v0 != v4) goto L_0036;
        v0 = v4.mHost; // androidx.fragment.app.FragmentHostCallback
        if (v0 == null) goto L_0078;
        // virtual: androidx.fragment.app.Fragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.getFragmentManager(v4);
        v0 = result;
        if (v0 != v3) goto L_0036;
        goto L_0078;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Fragment ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is not an active fragment of FragmentManager ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v3.mPrimaryNav = v4; // androidx.fragment.app.Fragment
        return;
    }

    public void method_26838() {
        v2 = this;
        v3 = v8;
        v0 = androidx.fragment.app.FragmentManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0040;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "show: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "FragmentManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        v0 = v3.mHidden; // boolean
        if (v0 == null) goto L_005a;
        v0 = 0;
        v3.mHidden = v0; // boolean
        v0 = v3.mHiddenChanged; // boolean
        v0 = v0 ^ 1;
        v3.mHiddenChanged = v0; // boolean
        return;
    }

     void method_26839() {
        v2 = this;
        v0 = v2.mActive; // android.util.SparseArray
        if (v0 != null) goto L_000e;
        return;
        v0 = 0;
        v1 = v2.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0040;
        v1 = v2.mActive; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        v1 = (androidx.fragment.app.Fragment) v0;
        if (v1 == null) goto L_003a;
        androidx.fragment.app.FragmentManagerImpl.performPendingDeferredStart(v2, v1);
        v0 = v0 + 1;
        goto L_0010;
        return;
    }

    public void method_26841() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v1 = 128;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = "FragmentManager{";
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
        v1 = " in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mParent; // androidx.fragment.app.Fragment
        if (v1 == null) goto L_0050;
        androidx.core.util.DebugUtils.buildShortClassTag(v1, v0);
        goto L_005a;
        v1 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        androidx.core.util.DebugUtils.buildShortClassTag(v1, v0);
        v1 = "}}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

    public void method_26843() {
        v4 = this;
        v5 = v10;
        v0 = v4.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        synchronized (v0) {
        v1 = 0;
        v2 = v4.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.size -> int
        result = java.util.concurrent.CopyOnWriteArrayList.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_004a;
        v3 = v4.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.get -> java.lang.Object
        result = java.util.concurrent.CopyOnWriteArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.fragment.app.FragmentManagerImpl$FragmentLifecycleCallbacksHolder) v0;
        v3 = v3.mCallback; // androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks
        if (v3 != v5) goto L_0044;
        v3 = v4.mLifecycleCallbacks; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> java.lang.Object
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v3, v1);
        goto L_004a;
        v1 = v1 + 1;
        goto L_001c;
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
