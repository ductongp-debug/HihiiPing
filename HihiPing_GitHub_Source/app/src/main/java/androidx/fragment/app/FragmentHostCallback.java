package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentHostCallback;
public abstract class FragmentHostCallback extends androidx.fragment.app.FragmentContainer {


    // --- Instance Fields ---
    private final android.app.Activity mActivity;
    private final android.content.Context mContext;
    final androidx.fragment.app.FragmentManagerImpl mFragmentManager;
    private final android.os.Handler mHandler;
    private final int mWindowAnimations;

     void FragmentHostCallback(android.app.Activity p0, android.content.Context p1, android.os.Handler p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new androidx.fragment.app.FragmentContainer(); */ androidx.fragment.app.FragmentContainer.<init>(v1);
        v0 = new androidx.fragment.app.FragmentManagerImpl();
        v0 = /* new androidx.fragment.app.FragmentManagerImpl(); */ androidx.fragment.app.FragmentManagerImpl.<init>(v0);
        v1.mFragmentManager = v0; // androidx.fragment.app.FragmentManagerImpl
        v1.mActivity = v2; // android.app.Activity
        v0 = "context == null";
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v3, v0);
        v0 = result;
        v0 = (android.content.Context) v0;
        v1.mContext = v0; // android.content.Context
        v0 = "handler == null";
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v4, v0);
        v0 = result;
        v0 = (android.os.Handler) v0;
        v1.mHandler = v0; // android.os.Handler
        v1.mWindowAnimations = v5; // int
        return;
    }

    public void FragmentHostCallback(android.content.Context p0, android.os.Handler p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = (v2 instanceof android.app.Activity) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v2;
        v0 = (android.app.Activity) v0;
        goto L_0022;
        v0 = 0;
        v1 = /* new androidx.fragment.app.FragmentHostCallback(v0, v2, v3, v4); */ androidx.fragment.app.FragmentHostCallback.<init>(v1, v0, v2, v3, v4);
        return;
    }

     void FragmentHostCallback(androidx.fragment.app.FragmentActivity p0) {
        v2 = this;
        v3 = p0;
        v0 = v3.mHandler; // android.os.Handler
        v1 = 0;
        v2 = /* new androidx.fragment.app.FragmentHostCallback(v3, v3, v0, v1); */ androidx.fragment.app.FragmentHostCallback.<init>(v2, v3, v3, v0, v1);
        return;
    }

     void method_26363() {
        v1 = this;
        v0 = v1.mActivity; // android.app.Activity
        return v0;
    }

     void method_26364() {
        v1 = this;
        v0 = v1.mContext; // android.content.Context
        return v0;
    }

     void method_26365() {
        v1 = this;
        v0 = v1.mFragmentManager; // androidx.fragment.app.FragmentManagerImpl
        return v0;
    }

     void method_26366() {
        v1 = this;
        v0 = v1.mHandler; // android.os.Handler
        return v0;
    }

     void method_26368() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_26369() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public void method_26370() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public abstract void method_26371();

    public void method_26372() {
        v1 = this;
        v0 = v1.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        return v0;
    }

    public void method_26373() {
        v1 = this;
        v0 = v1.mWindowAnimations; // int
        return v0;
    }

    public void method_26374() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_26375() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_26376() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        return;
    }

    public void method_26377() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        return v0;
    }

    public void method_26378() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_26379() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        androidx.fragment.app.FragmentHostCallback.onStartActivityFromFragment(v1, v2, v3, v4, v0);
        return;
    }

    public void method_26380() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = -1;
        if (v5 != v0) goto L_0026;
        v0 = v2.mContext; // android.content.Context
        android.content.Context.startActivity(v0, v4);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Starting activity with a requestCode requires a FragmentActivity host";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_26381() {
        v10 = this;
        v11 = v23;
        v12 = v24;
        v13 = v25;
        v14 = v26;
        v15 = v27;
        v16 = v28;
        v17 = v29;
        v18 = v30;
        v0 = -1;
        v9 = v13;
        if (v9 != v0) goto L_004e;
        v0 = v10;
        v1 = v0.mActivity; // android.app.Activity
        v2 = v12;
        v3 = v13;
        v4 = v14;
        v5 = v15;
        v6 = v16;
        v7 = v17;
        v8 = v18;
        androidx.core.app.ActivityCompat.startIntentSenderForResult(v1, v2, v3, v4, v5, v6, v7, v8);
        return;
        v0 = v10;
        v1 = new java.lang.IllegalStateException();
        v2 = "Starting intent sender with a requestCode requires a FragmentActivity host";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public void method_26382() {
        v0 = this;
        return;
    }

}
