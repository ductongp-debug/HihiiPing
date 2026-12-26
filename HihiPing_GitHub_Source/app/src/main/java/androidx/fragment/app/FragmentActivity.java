package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentActivity;
public class FragmentActivity extends androidx.core.app.ComponentActivity implements androidx.lifecycle.ViewModelStoreOwner, androidx.core.app.ActivityCompat$OnRequestPermissionsResultCallback, androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator {

    // --- Static Fields ---
    static java.lang.String ALLOCATED_REQUEST_INDICIES_TAG;
    static java.lang.String FRAGMENTS_TAG;
    static final int MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS;
    static final int MSG_RESUME_PENDING;
    static java.lang.String NEXT_CANDIDATE_REQUEST_INDEX_TAG;
    static java.lang.String REQUEST_FRAGMENT_WHO_TAG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
     boolean mCreated;
    final androidx.fragment.app.FragmentController mFragments;
    final android.os.Handler mHandler;
     int mNextCandidateRequestIndex;
     androidx.collection.SparseArrayCompat mPendingFragmentActivityResults;
     boolean mRequestedPermissionsFromFragment;
     boolean mResumed;
     boolean mStartedActivityFromFragment;
     boolean mStartedIntentSenderFromFragment;
     boolean mStopped;
    private androidx.lifecycle.ViewModelStore mViewModelStore;

    static {
        v0 = "android:support:request_indicies";
        androidx.fragment.app.FragmentActivity.ALLOCATED_REQUEST_INDICIES_TAG = v0; // static java.lang.String
        v0 = "android:support:fragments";
        androidx.fragment.app.FragmentActivity.FRAGMENTS_TAG = v0; // static java.lang.String
        v0 = "android:support:next_request_index";
        androidx.fragment.app.FragmentActivity.NEXT_CANDIDATE_REQUEST_INDEX_TAG = v0; // static java.lang.String
        v0 = "android:support:request_fragment_who";
        androidx.fragment.app.FragmentActivity.REQUEST_FRAGMENT_WHO_TAG = v0; // static java.lang.String
        v0 = "FragmentActivity";
        androidx.fragment.app.FragmentActivity.TAG = v0; // static java.lang.String
        return;
    }

    public void FragmentActivity() {
        v1 = this;
        v1 = /* new androidx.core.app.ComponentActivity(); */ androidx.core.app.ComponentActivity.<init>(v1);
        v0 = new androidx.fragment.app.FragmentActivity$1();
        v0 = /* new androidx.fragment.app.FragmentActivity$1(v1); */ androidx.fragment.app.FragmentActivity$1.<init>(v0, v1);
        v1.mHandler = v0; // android.os.Handler
        v0 = new androidx.fragment.app.FragmentActivity$HostCallbacks();
        v0 = /* new androidx.fragment.app.FragmentActivity$HostCallbacks(v1); */ androidx.fragment.app.FragmentActivity$HostCallbacks.<init>(v0, v1);
        // static: androidx.fragment.app.FragmentController.createController -> androidx.fragment.app.FragmentController
        result = androidx.fragment.app.FragmentController.createController(v0);
        v0 = result;
        v1.mFragments = v0; // androidx.fragment.app.FragmentController
        v0 = 1;
        v1.mStopped = v0; // boolean
        return;
    }

    private int allocateRequestIndex(androidx.fragment.app.Fragment p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v0);
        v0 = result;
        v1 = 65534;
        if (v0 >= v1) goto L_0064;
        v0 = v4.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        v2 = v4.mNextCandidateRequestIndex; // int
        // virtual: androidx.collection.SparseArrayCompat.indexOfKey -> int
        result = androidx.collection.SparseArrayCompat.indexOfKey(v0, v2);
        v0 = result;
        if (v0 < 0) goto L_0042;
        v0 = v4.mNextCandidateRequestIndex; // int
        v0 = v0 + 1;
        v0 %= v1;
        v4.mNextCandidateRequestIndex = v0; // int
        goto L_001e;
        v0 = v4.mNextCandidateRequestIndex; // int
        v2 = v4.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        v3 = v5.mWho; // java.lang.String
        androidx.collection.SparseArrayCompat.put(v2, v0, v3);
        v2 = v4.mNextCandidateRequestIndex; // int
        v2 = v2 + 1;
        v2 %= v1;
        v4.mNextCandidateRequestIndex = v2; // int
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Too many pending Fragment activity results.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    static void checkForValidRequestCode(int p0) {
        v2 = p0;
        v0 = nanf; // 0xffff0000
        v0 &= v2;
        if (v0 != null) goto L_0010;
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Can only use lower 16 bits for requestCode";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private void markFragmentsCreated() {
        v2 = this;
        // virtual: androidx.fragment.app.FragmentActivity.getSupportFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.FragmentActivity.getSupportFragmentManager(v2);
        v0 = result;
        v1 = androidx.lifecycle.Lifecycle$State.CREATED; // static androidx.lifecycle.Lifecycle$State
        // static: androidx.fragment.app.FragmentActivity.markState -> boolean
        result = androidx.fragment.app.FragmentActivity.markState(v0, v1);
        v0 = result;
        if (v0 != null) goto L_001e;
        return;
        goto L_0004;
    }

    private static boolean markState(androidx.fragment.app.FragmentManager p0, androidx.lifecycle.Lifecycle$State p1) {
        v6 = p0;
        v7 = p1;
        v0 = 0;
        // virtual: androidx.fragment.app.FragmentManager.getFragments -> java.util.List
        result = androidx.fragment.app.FragmentManager.getFragments(v6);
        v1 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v1);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_007c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (androidx.fragment.app.Fragment) v0;
        if (v3 != null) goto L_0038;
        goto L_001a;
        // virtual: androidx.fragment.app.Fragment.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.fragment.app.Fragment.getLifecycle(v3);
        v4 = result;
        // virtual: androidx.lifecycle.Lifecycle.getCurrentState -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.Lifecycle.getCurrentState(v4);
        v4 = result;
        v5 = androidx.lifecycle.Lifecycle$State.STARTED; // static androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.isAtLeast -> boolean
        result = androidx.lifecycle.Lifecycle$State.isAtLeast(v4, v5);
        v4 = result;
        if (v4 == null) goto L_0064;
        v4 = v3.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        androidx.lifecycle.LifecycleRegistry.markState(v4, v7);
        v0 = 1;
        // virtual: androidx.fragment.app.Fragment.peekChildFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.Fragment.peekChildFragmentManager(v3);
        v4 = result;
        if (v4 == null) goto L_007a;
        // static: androidx.fragment.app.FragmentActivity.markState -> boolean
        result = androidx.fragment.app.FragmentActivity.markState(v4, v7);
        v5 = result;
        v0 |= v5;
        goto L_001a;
        return v0;
    }

    final void method_26145() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.onCreateView -> android.view.View
        result = androidx.fragment.app.FragmentController.onCreateView(v0, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_26147() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        androidx.core.app.ComponentActivity.dump(v2, v3, v4, v5, v6);
        java.io.PrintWriter.print(v5, v3);
        v0 = "Local FragmentActivity ";
        java.io.PrintWriter.print(v5, v0);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v2);
        v0 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v0);
        v0 = result;
        java.io.PrintWriter.print(v5, v0);
        v0 = " State:";
        java.io.PrintWriter.println(v5, v0);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v1 = "  ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        java.io.PrintWriter.print(v5, v0);
        v1 = "mCreated=";
        java.io.PrintWriter.print(v5, v1);
        v1 = v2.mCreated; // boolean
        java.io.PrintWriter.print(v5, v1);
        v1 = " mResumed=";
        java.io.PrintWriter.print(v5, v1);
        v1 = v2.mResumed; // boolean
        java.io.PrintWriter.print(v5, v1);
        v1 = " mStopped=";
        java.io.PrintWriter.print(v5, v1);
        v1 = v2.mStopped; // boolean
        java.io.PrintWriter.print(v5, v1);
        // virtual: androidx.fragment.app.FragmentActivity.getApplication -> android.app.Application
        result = androidx.fragment.app.FragmentActivity.getApplication(v2);
        v1 = result;
        if (v1 == null) goto L_00d4;
        // static: androidx.loader.app.LoaderManager.getInstance -> androidx.loader.app.LoaderManager
        result = androidx.loader.app.LoaderManager.getInstance(v2);
        v1 = result;
        androidx.loader.app.LoaderManager.dump(v1, v0, v4, v5, v6);
        v1 = v2.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.getSupportFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.FragmentController.getSupportFragmentManager(v1);
        v1 = result;
        androidx.fragment.app.FragmentManager.dump(v1, v3, v4, v5, v6);
        return;
    }

    public void method_26150() {
        v2 = this;
        // virtual: androidx.fragment.app.FragmentActivity.getLastNonConfigurationInstance -> java.lang.Object
        result = androidx.fragment.app.FragmentActivity.getLastNonConfigurationInstance(v2);
        v0 = result;
        v0 = (androidx.fragment.app.FragmentActivity$NonConfigurationInstances) v0;
        if (v0 == null) goto L_001c;
        v1 = v0.custom; // java.lang.Object
        goto L_001e;
        v1 = 0;
        return v1;
    }

    public void method_26153() {
        v1 = this;
        // super: androidx.core.app.ComponentActivity.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.core.app.ComponentActivity.getLifecycle(v1);
        v0 = result;
        return v0;
    }

    public void method_26156() {
        v1 = this;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.getSupportFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.FragmentController.getSupportFragmentManager(v0);
        v0 = result;
        return v0;
    }

    public void method_26157() {
        v1 = this;
        // static: androidx.loader.app.LoaderManager.getInstance -> androidx.loader.app.LoaderManager
        result = androidx.loader.app.LoaderManager.getInstance(v1);
        v0 = result;
        return v0;
    }

    public void method_26158() {
        v2 = this;
        // virtual: androidx.fragment.app.FragmentActivity.getApplication -> android.app.Application
        result = androidx.fragment.app.FragmentActivity.getApplication(v2);
        v0 = result;
        if (v0 == null) goto L_004e;
        v0 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v0 != null) goto L_0048;
        // virtual: androidx.fragment.app.FragmentActivity.getLastNonConfigurationInstance -> java.lang.Object
        result = androidx.fragment.app.FragmentActivity.getLastNonConfigurationInstance(v2);
        v0 = result;
        v0 = (androidx.fragment.app.FragmentActivity$NonConfigurationInstances) v0;
        if (v0 == null) goto L_0032;
        v1 = v0.viewModelStore; // androidx.lifecycle.ViewModelStore
        v2.mViewModelStore = v1; // androidx.lifecycle.ViewModelStore
        v1 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v1 != null) goto L_0048;
        v1 = new androidx.lifecycle.ViewModelStore();
        v1 = /* new androidx.lifecycle.ViewModelStore(); */ androidx.lifecycle.ViewModelStore.<init>(v1);
        v2.mViewModelStore = v1; // androidx.lifecycle.ViewModelStore
        v0 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    protected void method_26165() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v6.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.noteStateNotSaved(v0);
        v0 = v7 >> 16;
        if (v0 == null) goto L_00a4;
        v0 = v0 + -1;
        v1 = v6.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.get -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.get(v1, v0);
        v1 = result;
        v1 = (java.lang.String) v0;
        v2 = v6.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        androidx.collection.SparseArrayCompat.remove(v2, v0);
        v2 = "FragmentActivity";
        if (v1 != null) goto L_0058;
        v3 = "Activity result delivered for unknown Fragment.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v3);
        return;
        v3 = v6.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.findFragmentByWho -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentController.findFragmentByWho(v3, v1);
        v3 = result;
        if (v3 != null) goto L_0094;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Activity result no fragment exists for who: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v4);
        goto L_00a2;
        v2 = 65535;
        v2 &= v7;
        androidx.fragment.app.Fragment.onActivityResult(v3, v2, v8, v9);
        return;
        // static: androidx.core.app.ActivityCompat.getPermissionCompatDelegate -> androidx.core.app.ActivityCompat$PermissionCompatDelegate
        result = androidx.core.app.ActivityCompat.getPermissionCompatDelegate();
        v1 = result;
        if (v1 == null) goto L_00be;
        // interface: androidx.core.app.ActivityCompat$PermissionCompatDelegate.onActivityResult -> boolean
        result = androidx.core.app.ActivityCompat$PermissionCompatDelegate.onActivityResult(v1, v6, v7, v8, v9);
        v2 = result;
        if (v2 == null) goto L_00be;
        return;
        androidx.core.app.ComponentActivity.onActivityResult(v6, v7, v8, v9);
        return;
    }

    public void method_26166() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_26167() {
        v4 = this;
        v0 = v4.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.getSupportFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.FragmentController.getSupportFragmentManager(v0);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentManager.isStateSaved -> boolean
        result = androidx.fragment.app.FragmentManager.isStateSaved(v0);
        v1 = result;
        if (v1 == null) goto L_002a;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 25;
        if (v2 > v3) goto L_002a;
        return;
        if (v1 != null) goto L_003a;
        // virtual: androidx.fragment.app.FragmentManager.popBackStackImmediate -> boolean
        result = androidx.fragment.app.FragmentManager.popBackStackImmediate(v0);
        v2 = result;
        if (v2 != null) goto L_0040;
        androidx.core.app.ComponentActivity.onBackPressed(v4);
        return;
    }

    public void method_26168() {
        v1 = this;
        v2 = v7;
        androidx.core.app.ComponentActivity.onConfigurationChanged(v1, v2);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.noteStateNotSaved(v0);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchConfigurationChanged(v0, v2);
        return;
    }

    protected void method_26169() {
        v0 = 1268;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        return;
    }

    public void method_26171() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v4 != null) goto L_0030;
        // super: androidx.core.app.ComponentActivity.onCreatePanelMenu -> boolean
        result = androidx.core.app.ComponentActivity.onCreatePanelMenu(v3, v4, v5);
        v0 = result;
        v1 = v3.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentActivity.getMenuInflater -> android.view.MenuInflater
        result = androidx.fragment.app.FragmentActivity.getMenuInflater(v3);
        v2 = result;
        // virtual: androidx.fragment.app.FragmentController.dispatchCreateOptionsMenu -> boolean
        result = androidx.fragment.app.FragmentController.dispatchCreateOptionsMenu(v1, v5, v2);
        v1 = result;
        v0 |= v1;
        return v0;
        // super: androidx.core.app.ComponentActivity.onCreatePanelMenu -> boolean
        result = androidx.core.app.ComponentActivity.onCreatePanelMenu(v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_26172() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        // virtual: androidx.fragment.app.FragmentActivity.dispatchFragmentsOnCreateView -> android.view.View
        result = androidx.fragment.app.FragmentActivity.dispatchFragmentsOnCreateView(v2, v3, v4, v5, v6);
        v0 = result;
        if (v0 != null) goto L_002a;
        // super: androidx.core.app.ComponentActivity.onCreateView -> android.view.View
        result = androidx.core.app.ComponentActivity.onCreateView(v2, v3, v4, v5, v6);
        v1 = result;
        return v1;
        return v0;
    }

    public void method_26173() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = 0;
        // virtual: androidx.fragment.app.FragmentActivity.dispatchFragmentsOnCreateView -> android.view.View
        result = androidx.fragment.app.FragmentActivity.dispatchFragmentsOnCreateView(v2, v0, v3, v4, v5);
        v0 = result;
        if (v0 != null) goto L_0028;
        // super: androidx.core.app.ComponentActivity.onCreateView -> android.view.View
        result = androidx.core.app.ComponentActivity.onCreateView(v2, v3, v4, v5);
        v1 = result;
        return v1;
        return v0;
    }

    protected void method_26174() {
        v1 = this;
        androidx.core.app.ComponentActivity.onDestroy(v1);
        v0 = v1.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v0 == null) goto L_0028;
        // virtual: androidx.fragment.app.FragmentActivity.isChangingConfigurations -> boolean
        result = androidx.fragment.app.FragmentActivity.isChangingConfigurations(v1);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = v1.mViewModelStore; // androidx.lifecycle.ViewModelStore
        androidx.lifecycle.ViewModelStore.clear(v0);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchDestroy(v0);
        return;
    }

    public void method_26176() {
        v1 = this;
        androidx.core.app.ComponentActivity.onLowMemory(v1);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchLowMemory(v0);
        return;
    }

    public void method_26177() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // super: androidx.core.app.ComponentActivity.onMenuItemSelected -> boolean
        result = androidx.core.app.ComponentActivity.onMenuItemSelected(v1, v2, v3);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        return v0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = 0;
        return v0;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.dispatchContextItemSelected -> boolean
        result = androidx.fragment.app.FragmentController.dispatchContextItemSelected(v0, v3);
        v0 = result;
        return v0;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.dispatchOptionsItemSelected -> boolean
        result = androidx.fragment.app.FragmentController.dispatchOptionsItemSelected(v0, v3);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void method_26179() {
        v1 = this;
        v2 = v7;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchMultiWindowModeChanged(v0, v2);
        return;
    }

    protected void method_26180() {
        v1 = this;
        v2 = v7;
        androidx.core.app.ComponentActivity.onNewIntent(v1, v2);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.noteStateNotSaved(v0);
        return;
    }

    public void method_26181() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_001e;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchOptionsMenuClosed(v0, v3);
        androidx.core.app.ComponentActivity.onPanelClosed(v1, v2, v3);
        return;
        v0 = v0;
        v0 = v0;
    }

    protected void method_26182() {
        v2 = this;
        androidx.core.app.ComponentActivity.onPause(v2);
        v0 = 0;
        v2.mResumed = v0; // boolean
        v0 = v2.mHandler; // android.os.Handler
        v1 = 2;
        // virtual: android.os.Handler.hasMessages -> boolean
        result = android.os.Handler.hasMessages(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0032;
        v0 = v2.mHandler; // android.os.Handler
        android.os.Handler.removeMessages(v0, v1);
        androidx.fragment.app.FragmentActivity.onResumeFragments(v2);
        v0 = v2.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchPause(v0);
        return;
    }

    public void method_26183() {
        v1 = this;
        v2 = v7;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchPictureInPictureModeChanged(v0, v2);
        return;
    }

    protected void method_26185() {
        v2 = this;
        androidx.core.app.ComponentActivity.onPostResume(v2);
        v0 = v2.mHandler; // android.os.Handler
        v1 = 2;
        android.os.Handler.removeMessages(v0, v1);
        androidx.fragment.app.FragmentActivity.onResumeFragments(v2);
        v0 = v2.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentController.execPendingActions(v0);
        return;
    }

    protected void method_26186() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        // super: androidx.core.app.ComponentActivity.onPreparePanel -> boolean
        result = androidx.core.app.ComponentActivity.onPreparePanel(v1, v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_26187() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v3 != null) goto L_0030;
        if (v5 == null) goto L_0030;
        // virtual: androidx.fragment.app.FragmentActivity.onPrepareOptionsPanel -> boolean
        result = androidx.fragment.app.FragmentActivity.onPrepareOptionsPanel(v2, v4, v5);
        v0 = result;
        v1 = v2.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.dispatchPrepareOptionsMenu -> boolean
        result = androidx.fragment.app.FragmentController.dispatchPrepareOptionsMenu(v1, v5);
        v1 = result;
        v0 |= v1;
        return v0;
        // super: androidx.core.app.ComponentActivity.onPreparePanel -> boolean
        result = androidx.core.app.ComponentActivity.onPreparePanel(v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_26188() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v6.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.noteStateNotSaved(v0);
        v0 = v7 >> 16;
        v1 = 65535;
        v0 &= v1;
        if (v0 == null) goto L_00a4;
        v0 = v0 + -1;
        v2 = v6.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.get -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.get(v2, v0);
        v2 = result;
        v2 = (java.lang.String) v0;
        v3 = v6.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        androidx.collection.SparseArrayCompat.remove(v3, v0);
        v3 = "FragmentActivity";
        if (v2 != null) goto L_0060;
        v1 = "Activity result delivered for unknown Fragment.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v1);
        return;
        v4 = v6.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.findFragmentByWho -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentController.findFragmentByWho(v4, v2);
        v4 = result;
        if (v4 != null) goto L_009c;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v5 = "Activity result no fragment exists for who: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v1);
        goto L_00a4;
        v1 &= v7;
        androidx.fragment.app.Fragment.onRequestPermissionsResult(v4, v1, v8, v9);
        return;
    }

    protected void method_26189() {
        v2 = this;
        androidx.core.app.ComponentActivity.onResume(v2);
        v0 = v2.mHandler; // android.os.Handler
        v1 = 2;
        // virtual: android.os.Handler.sendEmptyMessage -> boolean
        result = android.os.Handler.sendEmptyMessage(v0, v1);
        v0 = 1;
        v2.mResumed = v0; // boolean
        v0 = v2.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentController.execPendingActions(v0);
        return;
    }

    protected void method_26190() {
        v1 = this;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchResume(v0);
        return;
    }

    public void method_26191() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public final void method_26192() {
        v4 = this;
        // virtual: androidx.fragment.app.FragmentActivity.onRetainCustomNonConfigurationInstance -> java.lang.Object
        result = androidx.fragment.app.FragmentActivity.onRetainCustomNonConfigurationInstance(v4);
        v0 = result;
        v1 = v4.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.retainNestedNonConfig -> androidx.fragment.app.FragmentManagerNonConfig
        result = androidx.fragment.app.FragmentController.retainNestedNonConfig(v1);
        v1 = result;
        if (v1 != null) goto L_002c;
        v2 = v4.mViewModelStore; // androidx.lifecycle.ViewModelStore
        if (v2 != null) goto L_002c;
        if (v0 != null) goto L_002c;
        v2 = 0;
        return v2;
        v2 = new androidx.fragment.app.FragmentActivity$NonConfigurationInstances();
        v2 = /* new androidx.fragment.app.FragmentActivity$NonConfigurationInstances(); */ androidx.fragment.app.FragmentActivity$NonConfigurationInstances.<init>(v2);
        v2.custom = v0; // java.lang.Object
        v3 = v4.mViewModelStore; // androidx.lifecycle.ViewModelStore
        v2.viewModelStore = v3; // androidx.lifecycle.ViewModelStore
        v2.fragments = v1; // androidx.fragment.app.FragmentManagerNonConfig
        return v2;
    }

    protected void method_26193() {
        v5 = this;
        v6 = v11;
        androidx.core.app.ComponentActivity.onSaveInstanceState(v5, v6);
        androidx.fragment.app.FragmentActivity.markFragmentsCreated(v5);
        v0 = v5.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.saveAllState -> android.os.Parcelable
        result = androidx.fragment.app.FragmentController.saveAllState(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        v1 = "android:support:fragments";
        android.os.Bundle.putParcelable(v6, v1, v0);
        v1 = v5.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_00c4;
        v1 = v5.mNextCandidateRequestIndex; // int
        v2 = "android:support:next_request_index";
        android.os.Bundle.putInt(v6, v2, v1);
        v1 = v5.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v1);
        v1 = result;
        v1 = new int[v1];
        v2 = v5.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v2);
        v2 = result;
        v2 = new java.lang.String[v2];
        v3 = 0;
        v4 = v5.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v4);
        v4 = result;
        if (v3 >= v4) goto L_00ac;
        v4 = v5.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.keyAt -> int
        result = androidx.collection.SparseArrayCompat.keyAt(v4, v3);
        v4 = result;
        v0[v1] = v4;
        v4 = v5.mPendingFragmentActivityResults; // androidx.collection.SparseArrayCompat
        // virtual: androidx.collection.SparseArrayCompat.valueAt -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.valueAt(v4, v3);
        v4 = result;
        v4 = (java.lang.String) v0;
        v0[v2] = v4;
        v3 = v3 + 1;
        goto L_0072;
        v3 = "android:support:request_indicies";
        android.os.Bundle.putIntArray(v6, v3, v1);
        v3 = "android:support:request_fragment_who";
        android.os.Bundle.putStringArray(v6, v3, v2);
        return;
    }

    protected void method_26194() {
        v1 = this;
        androidx.core.app.ComponentActivity.onStart(v1);
        v0 = 0;
        v1.mStopped = v0; // boolean
        v0 = v1.mCreated; // boolean
        if (v0 != null) goto L_0028;
        v0 = 1;
        v1.mCreated = v0; // boolean
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchActivityCreated(v0);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.noteStateNotSaved(v0);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentController.execPendingActions(v0);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchStart(v0);
        return;
    }

    public void method_26195() {
        v1 = this;
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.noteStateNotSaved(v0);
        return;
    }

    protected void method_26196() {
        v1 = this;
        androidx.core.app.ComponentActivity.onStop(v1);
        v0 = 1;
        v1.mStopped = v0; // boolean
        androidx.fragment.app.FragmentActivity.markFragmentsCreated(v1);
        v0 = v1.mFragments; // androidx.fragment.app.FragmentController
        androidx.fragment.app.FragmentController.dispatchStop(v0);
        return;
    }

     void method_26199() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = -1;
        if (v7 != v0) goto L_001e;
        androidx.core.app.ActivityCompat.requestPermissions(v4, v6, v7);
        return;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v7);
        v0 = 0;
        v1 = 1;
        v4.mRequestedPermissionsFromFragment = v1; // boolean
        // direct: androidx.fragment.app.FragmentActivity.allocateRequestIndex -> int
        result = androidx.fragment.app.FragmentActivity.allocateRequestIndex(v4, v5);
        v1 = result;
        v2 = v1 + 1;
        v2 = v2 << 16;
        v3 = 65535;
        v3 &= v7;
        v2 += v3;
        androidx.core.app.ActivityCompat.requestPermissions(v4, v6, v2);
        v4.mRequestedPermissionsFromFragment = v0; // boolean
        return;
        v1 = exception;
        v4.mRequestedPermissionsFromFragment = v0; // boolean
        throw v1;
    }

    public void method_26200() {
        v0 = this;
        v1 = v6;
        androidx.core.app.ActivityCompat.setEnterSharedElementCallback(v0, v1);
        return;
    }

    public void method_26201() {
        v0 = this;
        v1 = v6;
        androidx.core.app.ActivityCompat.setExitSharedElementCallback(v0, v1);
        return;
    }

    public void method_26203() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mStartedActivityFromFragment; // boolean
        if (v0 != null) goto L_0020;
        v0 = -1;
        if (v3 == v0) goto L_0020;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v3);
        androidx.core.app.ComponentActivity.startActivityForResult(v1, v2, v3);
        return;
    }

    public void method_26204() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mStartedActivityFromFragment; // boolean
        if (v0 != null) goto L_0024;
        v0 = -1;
        if (v3 == v0) goto L_0024;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v3);
        androidx.core.app.ComponentActivity.startActivityForResult(v1, v2, v3, v4);
        return;
    }

    public void method_26205() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        androidx.fragment.app.FragmentActivity.startActivityFromFragment(v1, v2, v3, v4, v0);
        return;
    }

    public void method_26206() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v0 = 1;
        v4.mStartedActivityFromFragment = v0; // boolean
        v0 = -1;
        v1 = 0;
        if (v7 != v0) goto L_002e;
        androidx.core.app.ActivityCompat.startActivityForResult(v4, v6, v0, v8);
        v4.mStartedActivityFromFragment = v1; // boolean
        return;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v7);
        // direct: androidx.fragment.app.FragmentActivity.allocateRequestIndex -> int
        result = androidx.fragment.app.FragmentActivity.allocateRequestIndex(v4, v5);
        v0 = result;
        v2 = v0 + 1;
        v2 = v2 << 16;
        v3 = 65535;
        v3 &= v7;
        v2 += v3;
        androidx.core.app.ActivityCompat.startActivityForResult(v4, v6, v2, v8);
        v4.mStartedActivityFromFragment = v1; // boolean
        return;
        v0 = exception;
        v4.mStartedActivityFromFragment = v1; // boolean
        throw v0;
    }

    public void method_26207() {
        v1 = this;
        v2 = v12;
        v3 = v13;
        v4 = v14;
        v5 = v15;
        v6 = v16;
        v7 = v17;
        v0 = v1.mStartedIntentSenderFromFragment; // boolean
        if (v0 != null) goto L_0030;
        v0 = -1;
        if (v3 == v0) goto L_0030;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v3);
        androidx.core.app.ComponentActivity.startIntentSenderForResult(v1, v2, v3, v4, v5, v6, v7);
        return;
    }

    public void method_26208() {
        v1 = this;
        v2 = v13;
        v3 = v14;
        v4 = v15;
        v5 = v16;
        v6 = v17;
        v7 = v18;
        v8 = v19;
        v0 = v1.mStartedIntentSenderFromFragment; // boolean
        if (v0 != null) goto L_0034;
        v0 = -1;
        if (v3 == v0) goto L_0034;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v3);
        androidx.core.app.ComponentActivity.startIntentSenderForResult(v1, v2, v3, v4, v5, v6, v7, v8);
        return;
    }

    public void method_26209() {
        v12 = this;
        v13 = v25;
        v14 = v26;
        v15 = v27;
        v16 = v28;
        v17 = v29;
        v18 = v30;
        v19 = v31;
        v20 = v32;
        v9 = v12;
        v10 = v15;
        v0 = 1;
        v9.mStartedIntentSenderFromFragment = v0; // boolean
        v0 = -1;
        v11 = 0;
        if (v10 != v0) goto L_005c;
        v1 = v12;
        v2 = v14;
        v3 = v15;
        v4 = v16;
        v5 = v17;
        v6 = v18;
        v7 = v19;
        v8 = v20;
        androidx.core.app.ActivityCompat.startIntentSenderForResult(v1, v2, v3, v4, v5, v6, v7, v8);
        v9.mStartedIntentSenderFromFragment = v11; // boolean
        return;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v15);
        // direct: androidx.fragment.app.FragmentActivity.allocateRequestIndex -> int
        result = androidx.fragment.app.FragmentActivity.allocateRequestIndex(v12, v13);
        v0 = result;
        v1 = v0 + 1;
        v1 = v1 << 16;
        v2 = 65535;
        v2 &= v10;
        v3 = v1 + v2;
        v1 = v12;
        v2 = v14;
        v4 = v16;
        v5 = v17;
        v6 = v18;
        v7 = v19;
        v8 = v20;
        androidx.core.app.ActivityCompat.startIntentSenderForResult(v1, v2, v3, v4, v5, v6, v7, v8);
        v9.mStartedIntentSenderFromFragment = v11; // boolean
        return;
        v0 = exception;
        v9.mStartedIntentSenderFromFragment = v11; // boolean
        throw v0;
    }

    public void method_26210() {
        v0 = this;
        androidx.core.app.ActivityCompat.finishAfterTransition(v0);
        return;
    }

    public void method_26211() {
        v0 = this;
        androidx.fragment.app.FragmentActivity.invalidateOptionsMenu(v0);
        return;
    }

    public void method_26212() {
        v0 = this;
        androidx.core.app.ActivityCompat.postponeEnterTransition(v0);
        return;
    }

    public void method_26213() {
        v0 = this;
        androidx.core.app.ActivityCompat.startPostponedEnterTransition(v0);
        return;
    }

    public final void method_26214() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRequestedPermissionsFromFragment; // boolean
        if (v0 != null) goto L_001c;
        v0 = -1;
        if (v2 == v0) goto L_001c;
        androidx.fragment.app.FragmentActivity.checkForValidRequestCode(v2);
        return;
    }

}

// --- Inner/Anonymous class: FragmentActivity$1 ---
// Decompiled from: Landroidx/fragment/app/FragmentActivity$1;
 class FragmentActivity$1 extends android.os.Handler {


    // --- Instance Fields ---
    final androidx.fragment.app.FragmentActivity this$0;

     void 1(androidx.fragment.app.FragmentActivity p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.fragment.app.FragmentActivity
        v0 = /* new android.os.Handler(); */ android.os.Handler.<init>(v0);
        return;
    }

    public void method_26077() {
        v1 = this;
        v2 = v7;
        v0 = v2.what; // int
        switch (v0) { /* packed/sparse-switch */ }
        android.os.Handler.handleMessage(v1, v2);
        goto L_0034;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.onResumeFragments(v0);
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        v0 = v0.mFragments; // androidx.fragment.app.FragmentController
        // virtual: androidx.fragment.app.FragmentController.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentController.execPendingActions(v0);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

}

// --- Inner/Anonymous class: FragmentActivity$HostCallbacks ---
// Decompiled from: Landroidx/fragment/app/FragmentActivity$HostCallbacks;
 class FragmentActivity$HostCallbacks extends androidx.fragment.app.FragmentHostCallback {


    // --- Instance Fields ---
    final androidx.fragment.app.FragmentActivity this$0;

    public void HostCallbacks(androidx.fragment.app.FragmentActivity p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.fragment.app.FragmentActivity
        v0 = /* new androidx.fragment.app.FragmentHostCallback(v1); */ androidx.fragment.app.FragmentHostCallback.<init>(v0, v1);
        return;
    }

    public void method_26081() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.onAttachFragment(v0, v2);
        return;
    }

    public void method_26082() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.dump(v0, v2, v3, v4, v5);
        return;
    }

    public void method_26083() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: androidx.fragment.app.FragmentActivity.findViewById -> android.view.View
        result = androidx.fragment.app.FragmentActivity.findViewById(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_26084() {
        v1 = this;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        return v0;
    }

    public void method_26085() {
        v1 = this;
        // virtual: androidx.fragment.app.FragmentActivity$HostCallbacks.onGetHost -> androidx.fragment.app.FragmentActivity
        result = androidx.fragment.app.FragmentActivity$HostCallbacks.onGetHost(v1);
        v0 = result;
        return v0;
    }

    public void method_26086() {
        v2 = this;
        v0 = v2.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: androidx.fragment.app.FragmentActivity.getLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.FragmentActivity.getLayoutInflater(v0);
        v0 = result;
        v1 = v2.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: android.view.LayoutInflater.cloneInContext -> android.view.LayoutInflater
        result = android.view.LayoutInflater.cloneInContext(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_26087() {
        v2 = this;
        v0 = v2.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: androidx.fragment.app.FragmentActivity.getWindow -> android.view.Window
        result = androidx.fragment.app.FragmentActivity.getWindow(v0);
        v0 = result;
        if (v0 != null) goto L_0018;
        v1 = 0;
        goto L_0024;
        // virtual: android.view.Window.getAttributes -> android.view.WindowManager$LayoutParams
        result = android.view.Window.getAttributes(v0);
        v1 = result;
        v1 = v1.windowAnimations; // int
        return v1;
    }

    public void method_26088() {
        v2 = this;
        v0 = v2.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: androidx.fragment.app.FragmentActivity.getWindow -> android.view.Window
        result = androidx.fragment.app.FragmentActivity.getWindow(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        // virtual: android.view.Window.peekDecorView -> android.view.View
        result = android.view.Window.peekDecorView(v0);
        v1 = result;
        if (v1 == null) goto L_0024;
        v1 = 1;
        goto L_0026;
        v1 = 0;
        return v1;
    }

    public void method_26089() {
        v1 = this;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: androidx.fragment.app.FragmentActivity.getWindow -> android.view.Window
        result = androidx.fragment.app.FragmentActivity.getWindow(v0);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_26090() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.requestPermissionsFromFragment(v0, v2, v3, v4);
        return;
    }

    public void method_26091() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        // virtual: androidx.fragment.app.FragmentActivity.isFinishing -> boolean
        result = androidx.fragment.app.FragmentActivity.isFinishing(v0);
        v0 = result;
        v0 = v0 ^ 1;
        return v0;
    }

    public void method_26092() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        // static: androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale -> boolean
        result = androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_26093() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.startActivityFromFragment(v0, v2, v3, v4);
        return;
    }

    public void method_26094() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.startActivityFromFragment(v0, v2, v3, v4, v5);
        return;
    }

    public void method_26095() {
        v10 = this;
        v11 = v23;
        v12 = v24;
        v13 = v25;
        v14 = v26;
        v15 = v27;
        v16 = v28;
        v17 = v29;
        v18 = v30;
        v0 = v10;
        v1 = v0.this$0; // androidx.fragment.app.FragmentActivity
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        androidx.fragment.app.FragmentActivity.startIntentSenderFromFragment(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        return;
    }

    public void method_26096() {
        v1 = this;
        v0 = v1.this$0; // androidx.fragment.app.FragmentActivity
        androidx.fragment.app.FragmentActivity.supportInvalidateOptionsMenu(v0);
        return;
    }

}

// --- Inner/Anonymous class: FragmentActivity$NonConfigurationInstances ---
// Decompiled from: Landroidx/fragment/app/FragmentActivity$NonConfigurationInstances;
final class FragmentActivity$NonConfigurationInstances {


    // --- Instance Fields ---
     java.lang.Object custom;
     androidx.fragment.app.FragmentManagerNonConfig fragments;
     androidx.lifecycle.ViewModelStore viewModelStore;

     void NonConfigurationInstances() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

}
