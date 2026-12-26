package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentController;
public class FragmentController {


    // --- Instance Fields ---
    private final androidx.fragment.app.FragmentHostCallback mHost;

    private void FragmentController(androidx.fragment.app.FragmentHostCallback p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mHost = v1; // androidx.fragment.app.FragmentHostCallback
        return;
    }

    public static androidx.fragment.app.FragmentController createController(androidx.fragment.app.FragmentHostCallback p0) {
        v1 = p0;
        v0 = new androidx.fragment.app.FragmentController();
        v0 = /* new androidx.fragment.app.FragmentController(v1); */ androidx.fragment.app.FragmentController.<init>(v0, v1);
        return v0;
    }

    public void method_26277() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v1 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        androidx.fragment.app.FragmentManagerImpl.attachController(v0, v1, v1, v3);
        return;
    }

    public void method_26279() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchActivityCreated(v0);
        return;
    }

    public void method_26280() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchConfigurationChanged(v0, v2);
        return;
    }

    public void method_26281() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchContextItemSelected -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchContextItemSelected(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_26282() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchCreate(v0);
        return;
    }

    public void method_26283() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchCreateOptionsMenu -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchCreateOptionsMenu(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_26284() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchDestroy(v0);
        return;
    }

    public void method_26285() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchDestroyView(v0);
        return;
    }

    public void method_26286() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchLowMemory(v0);
        return;
    }

    public void method_26287() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchMultiWindowModeChanged(v0, v2);
        return;
    }

    public void method_26288() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchOptionsItemSelected -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchOptionsItemSelected(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_26289() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchOptionsMenuClosed(v0, v2);
        return;
    }

    public void method_26290() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchPause(v0);
        return;
    }

    public void method_26291() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchPictureInPictureModeChanged(v0, v2);
        return;
    }

    public void method_26292() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.dispatchPrepareOptionsMenu -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.dispatchPrepareOptionsMenu(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_26293() {
        v0 = this;
        return;
    }

    public void method_26294() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchResume(v0);
        return;
    }

    public void method_26295() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchStart(v0);
        return;
    }

    public void method_26296() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.dispatchStop(v0);
        return;
    }

    public void method_26297() {
        v0 = this;
        return;
    }

    public void method_26298() {
        v0 = this;
        return;
    }

    public void method_26299() {
        v0 = this;
        return;
    }

    public void method_26300() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_26301() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public void method_26302() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.execPendingActions -> boolean
        result = androidx.fragment.app.FragmentManagerImpl.execPendingActions(v0);
        v0 = result;
        return v0;
    }

    public void method_26303() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.findFragmentByWho -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.FragmentManagerImpl.findFragmentByWho(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_26304() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.getActiveFragments -> java.util.List
        result = androidx.fragment.app.FragmentManagerImpl.getActiveFragments(v0);
        v0 = result;
        return v0;
    }

    public void method_26305() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.getActiveFragmentCount -> int
        result = androidx.fragment.app.FragmentManagerImpl.getActiveFragmentCount(v0);
        v0 = result;
        return v0;
    }

    public void method_26306() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getFragmentManagerImpl -> androidx.fragment.app.FragmentManagerImpl
        result = androidx.fragment.app.FragmentHostCallback.getFragmentManagerImpl(v0);
        v0 = result;
        return v0;
    }

    public void method_26307() {
        v2 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_26308() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.noteStateNotSaved(v0);
        return;
    }

    public void method_26309() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.onCreateView -> android.view.View
        result = androidx.fragment.app.FragmentManagerImpl.onCreateView(v0, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_26310() {
        v0 = this;
        return;
    }

    public void method_26311() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        androidx.fragment.app.FragmentManagerImpl.restoreAllState(v0, v2, v3);
        return;
    }

    public void method_26312() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        v1 = new androidx.fragment.app.FragmentManagerNonConfig();
        v2 = 0;
        v1 = /* new androidx.fragment.app.FragmentManagerNonConfig(v5, v2, v2); */ androidx.fragment.app.FragmentManagerNonConfig.<init>(v1, v5, v2, v2);
        androidx.fragment.app.FragmentManagerImpl.restoreAllState(v0, v4, v1);
        return;
    }

    public void method_26313() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_26314() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_26315() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.retainNonConfig -> androidx.fragment.app.FragmentManagerNonConfig
        result = androidx.fragment.app.FragmentManagerImpl.retainNonConfig(v0);
        v0 = result;
        return v0;
    }

    public void method_26316() {
        v2 = this;
        v0 = v2.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.retainNonConfig -> androidx.fragment.app.FragmentManagerNonConfig
        result = androidx.fragment.app.FragmentManagerImpl.retainNonConfig(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        // virtual: androidx.fragment.app.FragmentManagerNonConfig.getFragments -> java.util.List
        result = androidx.fragment.app.FragmentManagerNonConfig.getFragments(v0);
        v1 = result;
        goto L_0024;
        v1 = 0;
        return v1;
    }

    public void method_26317() {
        v1 = this;
        v0 = v1.mHost; // androidx.fragment.app.FragmentHostCallback
        v0 = v0.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        // virtual: androidx.fragment.app.FragmentManagerImpl.saveAllState -> android.os.Parcelable
        result = androidx.fragment.app.FragmentManagerImpl.saveAllState(v0);
        v0 = result;
        return v0;
    }

}
