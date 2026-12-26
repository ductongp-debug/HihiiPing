package androidx.asynclayoutinflater.view;

// Decompiled from: Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;
public final class AsyncLayoutInflater {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
     android.os.Handler mHandler;
    private android.os.Handler$Callback mHandlerCallback;
     androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread mInflateThread;
     android.view.LayoutInflater mInflater;

    static {
        v0 = "AsyncLayoutInflater";
        androidx.asynclayoutinflater.view.AsyncLayoutInflater.TAG = v0; // static java.lang.String
        return;
    }

    public void AsyncLayoutInflater(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$1();
        v0 = /* new androidx.asynclayoutinflater.view.AsyncLayoutInflater$1(v2); */ androidx.asynclayoutinflater.view.AsyncLayoutInflater$1.<init>(v0, v2);
        v2.mHandlerCallback = v0; // android.os.Handler$Callback
        v0 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater();
        v0 = /* new androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater(v3); */ androidx.asynclayoutinflater.view.AsyncLayoutInflater$BasicInflater.<init>(v0, v3);
        v2.mInflater = v0; // android.view.LayoutInflater
        v0 = new android.os.Handler();
        v1 = v2.mHandlerCallback; // android.os.Handler$Callback
        v0 = /* new android.os.Handler(v1); */ android.os.Handler.<init>(v0, v1);
        v2.mHandler = v0; // android.os.Handler
        // static: androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread.getInstance -> androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread
        result = androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread.getInstance();
        v0 = result;
        v2.mInflateThread = v0; // androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread
        return;
    }

    public java.lang.Object get(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        if (v5 == null) goto L_003c;
        v0 = v2.mInflateThread; // androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread
        // virtual: androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread.obtainRequest -> androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateRequest
        result = androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread.obtainRequest(v0);
        v0 = result;
        v0.inflater = v2; // androidx.asynclayoutinflater.view.AsyncLayoutInflater
        v0.resid = v3; // int
        v0.parent = v4; // android.view.ViewGroup
        v0.callback = v5; // androidx.asynclayoutinflater.view.AsyncLayoutInflater$OnInflateFinishedListener
        v1 = v2.mInflateThread; // androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread
        androidx.asynclayoutinflater.view.AsyncLayoutInflater$InflateThread.enqueue(v1, v0);
        return;
        v0 = new java.lang.NullPointerException();
        v1 = "callback argument may not be null!";
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

}
