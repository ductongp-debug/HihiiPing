package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/ReportFragment;
public class ReportFragment extends android.app.Fragment {

    // --- Static Fields ---
    private static java.lang.String REPORT_FRAGMENT_TAG;

    // --- Instance Fields ---
    private androidx.lifecycle.ReportFragment$ActivityInitializationListener mProcessListener;

    static {
        v0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
        androidx.lifecycle.ReportFragment.REPORT_FRAGMENT_TAG = v0; // static java.lang.String
        return;
    }

    public void ReportFragment() {
        v0 = this;
        v0 = /* new android.app.Fragment(); */ android.app.Fragment.<init>(v0);
        return;
    }

    private void dispatch(androidx.lifecycle.Lifecycle$Event p0) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.lifecycle.ReportFragment.getActivity -> android.app.Activity
        result = androidx.lifecycle.ReportFragment.getActivity(v3);
        v0 = result;
        v1 = (v0 instanceof androidx.lifecycle.LifecycleRegistryOwner) ? 1 : 0;
        if (v1 == null) goto L_002e;
        v1 = v0;
        v1 = (androidx.lifecycle.LifecycleRegistryOwner) v0;
        // interface: androidx.lifecycle.LifecycleRegistryOwner.getLifecycle -> androidx.lifecycle.LifecycleRegistry
        result = androidx.lifecycle.LifecycleRegistryOwner.getLifecycle(v1);
        v1 = result;
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v1, v4);
        return;
        v1 = (v0 instanceof androidx.lifecycle.LifecycleOwner) ? 1 : 0;
        if (v1 == null) goto L_0058;
        v1 = v0;
        v1 = (androidx.lifecycle.LifecycleOwner) v0;
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v1);
        v1 = result;
        v2 = (v1 instanceof androidx.lifecycle.LifecycleRegistry) ? 1 : 0;
        if (v2 == null) goto L_0058;
        v2 = v1;
        v2 = (androidx.lifecycle.LifecycleRegistry) v0;
        androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(v2, v4);
        return;
    }

    private void dispatchCreate(androidx.lifecycle.ReportFragment$ActivityInitializationListener p0) {
        v0 = this;
        v1 = p0;
        if (v1 == null) goto L_0012;
        androidx.lifecycle.ReportFragment$ActivityInitializationListener.onCreate(v1);
        return;
    }

    private void dispatchResume(androidx.lifecycle.ReportFragment$ActivityInitializationListener p0) {
        v0 = this;
        v1 = p0;
        if (v1 == null) goto L_0012;
        androidx.lifecycle.ReportFragment$ActivityInitializationListener.onResume(v1);
        return;
    }

    private void dispatchStart(androidx.lifecycle.ReportFragment$ActivityInitializationListener p0) {
        v0 = this;
        v1 = p0;
        if (v1 == null) goto L_0012;
        androidx.lifecycle.ReportFragment$ActivityInitializationListener.onStart(v1);
        return;
    }

    static androidx.lifecycle.ReportFragment get(android.app.Activity p0) {
        v2 = p0;
        // virtual: android.app.Activity.getFragmentManager -> android.app.FragmentManager
        result = android.app.Activity.getFragmentManager(v2);
        v0 = result;
        v1 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
        // virtual: android.app.FragmentManager.findFragmentByTag -> android.app.Fragment
        result = android.app.FragmentManager.findFragmentByTag(v0, v1);
        v0 = result;
        v0 = (androidx.lifecycle.ReportFragment) v0;
        return v0;
    }

    public static void injectIfNeededIn(android.app.Activity p0) {
        v4 = p0;
        // virtual: android.app.Activity.getFragmentManager -> android.app.FragmentManager
        result = android.app.Activity.getFragmentManager(v4);
        v0 = result;
        v1 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
        // virtual: android.app.FragmentManager.findFragmentByTag -> android.app.Fragment
        result = android.app.FragmentManager.findFragmentByTag(v0, v1);
        v2 = result;
        if (v2 != null) goto L_0044;
        // virtual: android.app.FragmentManager.beginTransaction -> android.app.FragmentTransaction
        result = android.app.FragmentManager.beginTransaction(v0);
        v2 = result;
        v3 = new androidx.lifecycle.ReportFragment();
        v3 = /* new androidx.lifecycle.ReportFragment(); */ androidx.lifecycle.ReportFragment.<init>(v3);
        // virtual: android.app.FragmentTransaction.add -> android.app.FragmentTransaction
        result = android.app.FragmentTransaction.add(v2, v3, v1);
        v1 = result;
        // virtual: android.app.FragmentTransaction.commit -> int
        result = android.app.FragmentTransaction.commit(v1);
        // virtual: android.app.FragmentManager.executePendingTransactions -> boolean
        result = android.app.FragmentManager.executePendingTransactions(v0);
        return;
    }

    public void method_27841() {
        v1 = this;
        v2 = v7;
        android.app.Fragment.onActivityCreated(v1, v2);
        v0 = v1.mProcessListener; // androidx.lifecycle.ReportFragment$ActivityInitializationListener
        androidx.lifecycle.ReportFragment.dispatchCreate(v1, v0);
        v0 = androidx.lifecycle.Lifecycle$Event.ON_CREATE; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.ReportFragment.dispatch(v1, v0);
        return;
    }

    public void method_27842() {
        v1 = this;
        android.app.Fragment.onDestroy(v1);
        v0 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.ReportFragment.dispatch(v1, v0);
        v0 = 0;
        v1.mProcessListener = v0; // androidx.lifecycle.ReportFragment$ActivityInitializationListener
        return;
    }

    public void method_27843() {
        v1 = this;
        android.app.Fragment.onPause(v1);
        v0 = androidx.lifecycle.Lifecycle$Event.ON_PAUSE; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.ReportFragment.dispatch(v1, v0);
        return;
    }

    public void method_27844() {
        v1 = this;
        android.app.Fragment.onResume(v1);
        v0 = v1.mProcessListener; // androidx.lifecycle.ReportFragment$ActivityInitializationListener
        androidx.lifecycle.ReportFragment.dispatchResume(v1, v0);
        v0 = androidx.lifecycle.Lifecycle$Event.ON_RESUME; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.ReportFragment.dispatch(v1, v0);
        return;
    }

    public void method_27845() {
        v1 = this;
        android.app.Fragment.onStart(v1);
        v0 = v1.mProcessListener; // androidx.lifecycle.ReportFragment$ActivityInitializationListener
        androidx.lifecycle.ReportFragment.dispatchStart(v1, v0);
        v0 = androidx.lifecycle.Lifecycle$Event.ON_START; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.ReportFragment.dispatch(v1, v0);
        return;
    }

    public void method_27846() {
        v1 = this;
        android.app.Fragment.onStop(v1);
        v0 = androidx.lifecycle.Lifecycle$Event.ON_STOP; // static androidx.lifecycle.Lifecycle$Event
        androidx.lifecycle.ReportFragment.dispatch(v1, v0);
        return;
    }

     void method_27847() {
        v0 = this;
        v1 = v6;
        v0.mProcessListener = v1; // androidx.lifecycle.ReportFragment$ActivityInitializationListener
        return;
    }

}
