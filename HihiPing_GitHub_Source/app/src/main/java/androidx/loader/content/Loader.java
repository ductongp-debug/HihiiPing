package androidx.loader.content;

// Decompiled from: Landroidx/loader/content/Loader;
public class Loader {


    // --- Instance Fields ---
     boolean mAbandoned;
     boolean mContentChanged;
     android.content.Context mContext;
     int mId;
     androidx.loader.content.Loader$OnLoadCompleteListener mListener;
     androidx.loader.content.Loader$OnLoadCanceledListener mOnLoadCanceledListener;
     boolean mProcessingChange;
     boolean mReset;
     boolean mStarted;

    public void Loader(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mStarted = v0; // boolean
        v2.mAbandoned = v0; // boolean
        v1 = 1;
        v2.mReset = v1; // boolean
        v2.mContentChanged = v0; // boolean
        v2.mProcessingChange = v0; // boolean
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v3);
        v0 = result;
        v2.mContext = v0; // android.content.Context
        return;
    }

    public void method_28205() {
        v1 = this;
        v0 = 1;
        v1.mAbandoned = v0; // boolean
        androidx.loader.content.Loader.onAbandon(v1);
        return;
    }

    public void method_28206() {
        v1 = this;
        // virtual: androidx.loader.content.Loader.onCancelLoad -> boolean
        result = androidx.loader.content.Loader.onCancelLoad(v1);
        v0 = result;
        return v0;
    }

    public void method_28207() {
        v1 = this;
        v0 = 0;
        v1.mProcessingChange = v0; // boolean
        return;
    }

    public void method_28208() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.StringBuilder();
        v1 = 64;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        androidx.core.util.DebugUtils.buildShortClassTag(v3, v0);
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

    public void method_28209() {
        v1 = this;
        v0 = v1.mOnLoadCanceledListener; // androidx.loader.content.Loader$OnLoadCanceledListener
        if (v0 == null) goto L_0012;
        androidx.loader.content.Loader$OnLoadCanceledListener.onLoadCanceled(v0, v1);
        return;
    }

    public void method_28210() {
        v1 = this;
        v2 = v7;
        v0 = v1.mListener; // androidx.loader.content.Loader$OnLoadCompleteListener
        if (v0 == null) goto L_0016;
        androidx.loader.content.Loader$OnLoadCompleteListener.onLoadComplete(v0, v1, v2);
        return;
    }

    public void method_28211() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        java.io.PrintWriter.print(v4, v2);
        v0 = "mId=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mId; // int
        java.io.PrintWriter.print(v4, v0);
        v0 = " mListener=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mListener; // androidx.loader.content.Loader$OnLoadCompleteListener
        java.io.PrintWriter.println(v4, v0);
        v0 = v1.mStarted; // boolean
        if (v0 != null) goto L_005e;
        v0 = v1.mContentChanged; // boolean
        if (v0 != null) goto L_005e;
        v0 = v1.mProcessingChange; // boolean
        if (v0 == null) goto L_00a6;
        java.io.PrintWriter.print(v4, v2);
        v0 = "mStarted=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mStarted; // boolean
        java.io.PrintWriter.print(v4, v0);
        v0 = " mContentChanged=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mContentChanged; // boolean
        java.io.PrintWriter.print(v4, v0);
        v0 = " mProcessingChange=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mProcessingChange; // boolean
        java.io.PrintWriter.println(v4, v0);
        v0 = v1.mAbandoned; // boolean
        if (v0 != null) goto L_00b6;
        v0 = v1.mReset; // boolean
        if (v0 == null) goto L_00e8;
        java.io.PrintWriter.print(v4, v2);
        v0 = "mAbandoned=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mAbandoned; // boolean
        java.io.PrintWriter.print(v4, v0);
        v0 = " mReset=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mReset; // boolean
        java.io.PrintWriter.println(v4, v0);
        return;
    }

    public void method_28212() {
        v0 = this;
        androidx.loader.content.Loader.onForceLoad(v0);
        return;
    }

    public void method_28213() {
        v1 = this;
        v0 = v1.mContext; // android.content.Context
        return v0;
    }

    public void method_28214() {
        v1 = this;
        v0 = v1.mId; // int
        return v0;
    }

    public void method_28215() {
        v1 = this;
        v0 = v1.mAbandoned; // boolean
        return v0;
    }

    public void method_28216() {
        v1 = this;
        v0 = v1.mReset; // boolean
        return v0;
    }

    public void method_28217() {
        v1 = this;
        v0 = v1.mStarted; // boolean
        return v0;
    }

    protected void method_28218() {
        v0 = this;
        return;
    }

    protected void method_28219() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_28220() {
        v1 = this;
        v0 = v1.mStarted; // boolean
        if (v0 == null) goto L_0014;
        androidx.loader.content.Loader.forceLoad(v1);
        goto L_001a;
        v0 = 1;
        v1.mContentChanged = v0; // boolean
        return;
    }

    protected void method_28221() {
        v0 = this;
        return;
    }

    protected void method_28222() {
        v0 = this;
        return;
    }

    protected void method_28223() {
        v0 = this;
        return;
    }

    protected void method_28224() {
        v0 = this;
        return;
    }

    public void method_28225() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mListener; // androidx.loader.content.Loader$OnLoadCompleteListener
        if (v0 != null) goto L_001e;
        v2.mListener = v4; // androidx.loader.content.Loader$OnLoadCompleteListener
        v2.mId = v3; // int
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "There is already a listener registered";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28226() {
        v2 = this;
        v3 = v8;
        v0 = v2.mOnLoadCanceledListener; // androidx.loader.content.Loader$OnLoadCanceledListener
        if (v0 != null) goto L_0016;
        v2.mOnLoadCanceledListener = v3; // androidx.loader.content.Loader$OnLoadCanceledListener
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "There is already a listener registered";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28227() {
        v1 = this;
        androidx.loader.content.Loader.onReset(v1);
        v0 = 1;
        v1.mReset = v0; // boolean
        v0 = 0;
        v1.mStarted = v0; // boolean
        v1.mAbandoned = v0; // boolean
        v1.mContentChanged = v0; // boolean
        v1.mProcessingChange = v0; // boolean
        return;
    }

    public void method_28228() {
        v1 = this;
        v0 = v1.mProcessingChange; // boolean
        if (v0 == null) goto L_0012;
        androidx.loader.content.Loader.onContentChanged(v1);
        return;
    }

    public final void method_28229() {
        v1 = this;
        v0 = 1;
        v1.mStarted = v0; // boolean
        v0 = 0;
        v1.mReset = v0; // boolean
        v1.mAbandoned = v0; // boolean
        androidx.loader.content.Loader.onStartLoading(v1);
        return;
    }

    public void method_28230() {
        v1 = this;
        v0 = 0;
        v1.mStarted = v0; // boolean
        androidx.loader.content.Loader.onStopLoading(v1);
        return;
    }

    public void method_28231() {
        v2 = this;
        v0 = v2.mContentChanged; // boolean
        v1 = 0;
        v2.mContentChanged = v1; // boolean
        v1 = v2.mProcessingChange; // boolean
        v1 |= v0;
        v2.mProcessingChange = v1; // boolean
        return v0;
    }

    public void method_28232() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v1 = 64;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        androidx.core.util.DebugUtils.buildShortClassTag(v2, v0);
        v1 = " id=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mId; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

    public void method_28233() {
        v2 = this;
        v3 = v8;
        v0 = v2.mListener; // androidx.loader.content.Loader$OnLoadCompleteListener
        if (v0 == null) goto L_002e;
        if (v0 != v3) goto L_001c;
        v0 = 0;
        v2.mListener = v0; // androidx.loader.content.Loader$OnLoadCompleteListener
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Attempting to unregister the wrong listener";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "No listener register";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28234() {
        v2 = this;
        v3 = v8;
        v0 = v2.mOnLoadCanceledListener; // androidx.loader.content.Loader$OnLoadCanceledListener
        if (v0 == null) goto L_002e;
        if (v0 != v3) goto L_001c;
        v0 = 0;
        v2.mOnLoadCanceledListener = v0; // androidx.loader.content.Loader$OnLoadCanceledListener
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Attempting to unregister the wrong listener";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "No listener register";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

}

// --- Inner/Anonymous class: Loader$ForceLoadContentObserver ---
// Decompiled from: Landroidx/loader/content/Loader$ForceLoadContentObserver;
public final class Loader$ForceLoadContentObserver extends android.database.ContentObserver {


    // --- Instance Fields ---
    final androidx.loader.content.Loader this$0;

    public void ForceLoadContentObserver(androidx.loader.content.Loader p0) {
        v1 = this;
        v2 = p0;
        v1.this$0 = v2; // androidx.loader.content.Loader
        v0 = new android.os.Handler();
        v0 = /* new android.os.Handler(); */ android.os.Handler.<init>(v0);
        v1 = /* new android.database.ContentObserver(v0); */ android.database.ContentObserver.<init>(v1, v0);
        return;
    }

    public void method_28195() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_28196() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.loader.content.Loader
        androidx.loader.content.Loader.onContentChanged(v0);
        return;
    }

}

// --- Inner/Anonymous class: Loader$OnLoadCanceledListener ---
// Decompiled from: Landroidx/loader/content/Loader$OnLoadCanceledListener;
public interface Loader$OnLoadCanceledListener {


    public abstract void onLoadCanceled(androidx.loader.content.Loader p0);

}
