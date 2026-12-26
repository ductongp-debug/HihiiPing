package androidx.core.os;

// Decompiled from: Landroidx/core/os/CancellationSignal;
public final class CancellationSignal {


    // --- Instance Fields ---
    private boolean mCancelInProgress;
    private java.lang.Object mCancellationSignalObj;
    private boolean mIsCanceled;
    private androidx.core.os.CancellationSignal$OnCancelListener mOnCancelListener;

    public void CancellationSignal() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private void waitForCancelFinishedLocked() {
        v1 = this;
        v0 = v1.mCancelInProgress; // boolean
        if (v0 == null) goto L_0018;
        java.lang.Object.wait(v1);
        goto L_0004;
        v0 = exception;
        goto L_0012;
        return;
    }

    public com.google.android.material.tabs.TabLayout$Tab setIcon(int p0) {
        v6 = this;
        synchronized (v6) {
        v0 = 0;
        v1 = v6.mIsCanceled; // boolean
        if (v1 == null) goto L_0014;
        } // end synchronized v6
        return;
        v1 = 1;
        v6.mIsCanceled = v1; // boolean
        v6.mCancelInProgress = v1; // boolean
        v1 = v6.mOnCancelListener; // androidx.core.os.CancellationSignal$OnCancelListener
        v0 = v6.mCancellationSignalObj; // java.lang.Object
        v2 = v0;
        } // end synchronized v6
        v0 = 0;
        if (v1 == null) goto L_003c;
        androidx.core.os.CancellationSignal$OnCancelListener.onCancel(v1);
        goto L_003c;
        v3 = exception;
        goto L_005a;
        if (v2 == null) goto L_0070;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_0070;
        v3 = v2;
        v3 = (android.os.CancellationSignal) v0;
        android.os.CancellationSignal.cancel(v3);
        goto L_0070;
        synchronized (v6) {
        v6.mCancelInProgress = v0; // boolean
        java.lang.Object.notifyAll(v6);
        } // end synchronized v6
        throw v3;
        v0 = exception;
        } // end synchronized v6
        throw v0;
        synchronized (v6) {
        v6.mCancelInProgress = v0; // boolean
        java.lang.Object.notifyAll(v6);
        } // end synchronized v6
        return;
        v0 = exception;
        } // end synchronized v6
        throw v0;
        v0 = exception;
        v5 = v1;
        v1 = v0;
        v0 = v5;
        goto L_00a2;
        v2 = exception;
        v5 = v2;
        v2 = v0;
        v0 = v1;
        v1 = v5;
        goto L_00a2;
        v1 = exception;
        v2 = v0;
        } // end synchronized v6
        throw v1;
        v1 = exception;
        goto L_00a2;
    }

    public com.google.android.material.tabs.TabLayout$Tab setIcon(android.graphics.drawable.Drawable p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 >= v1) goto L_0014;
        v0 = 0;
        return v0;
        synchronized (v2) {
        v0 = v2.mCancellationSignalObj; // java.lang.Object
        if (v0 != null) goto L_003e;
        v0 = new android.os.CancellationSignal();
        v0 = /* new android.os.CancellationSignal(); */ android.os.CancellationSignal.<init>(v0);
        v2.mCancellationSignalObj = v0; // java.lang.Object
        v1 = v2.mIsCanceled; // boolean
        if (v1 == null) goto L_003e;
        v0 = (android.os.CancellationSignal) v0;
        android.os.CancellationSignal.cancel(v0);
        v0 = v2.mCancellationSignalObj; // java.lang.Object
        } // end synchronized v2
        return v0;
        v0 = exception;
        } // end synchronized v2
        throw v0;
    }

    public void setPosition(int p0) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.mIsCanceled; // boolean
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public com.google.android.material.tabs.TabLayout$Tab setTag(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        synchronized (v1) {
        androidx.core.os.CancellationSignal.waitForCancelFinishedLocked(v1);
        v0 = v1.mOnCancelListener; // androidx.core.os.CancellationSignal$OnCancelListener
        if (v0 != v2) goto L_001c;
        } // end synchronized v1
        return;
        v1.mOnCancelListener = v2; // androidx.core.os.CancellationSignal$OnCancelListener
        v0 = v1.mIsCanceled; // boolean
        if (v0 == null) goto L_0038;
        if (v2 != null) goto L_002e;
        goto L_0038;
        } // end synchronized v1
        androidx.core.os.CancellationSignal$OnCancelListener.onCancel(v2);
        return;
        } // end synchronized v1
        return;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public com.google.android.material.tabs.TabLayout$Tab setText(int p0) {
        v1 = this;
        // virtual: androidx.core.os.CancellationSignal.isCanceled -> boolean
        result = androidx.core.os.CancellationSignal.isCanceled(v1);
        v0 = result;
        if (v0 != null) goto L_0012;
        return;
        v0 = new androidx.core.os.OperationCanceledException();
        v0 = /* new androidx.core.os.OperationCanceledException(); */ androidx.core.os.OperationCanceledException.<init>(v0);
        throw v0;
    }

}
