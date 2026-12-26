package androidx.loader.content;

// Decompiled from: Landroidx/loader/content/CursorLoader;
public class CursorLoader extends androidx.loader.content.AsyncTaskLoader {


    // --- Instance Fields ---
     androidx.core.os.CancellationSignal mCancellationSignal;
     android.database.Cursor mCursor;
    final androidx.loader.content.Loader$ForceLoadContentObserver mObserver;
     java.lang.String[] mProjection;
     java.lang.String mSelection;
     java.lang.String[] mSelectionArgs;
     java.lang.String mSortOrder;
     android.net.Uri mUri;

    public void CursorLoader(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.loader.content.AsyncTaskLoader(v2); */ androidx.loader.content.AsyncTaskLoader.<init>(v1, v2);
        v0 = new androidx.loader.content.Loader$ForceLoadContentObserver();
        v0 = /* new androidx.loader.content.Loader$ForceLoadContentObserver(v1); */ androidx.loader.content.Loader$ForceLoadContentObserver.<init>(v0, v1);
        v1.mObserver = v0; // androidx.loader.content.Loader$ForceLoadContentObserver
        return;
    }

    public void CursorLoader(android.content.Context p0, android.net.Uri p1, java.lang.String[] p2, java.lang.String p3, java.lang.String[] p4, java.lang.String p5) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v1 = /* new androidx.loader.content.AsyncTaskLoader(v2); */ androidx.loader.content.AsyncTaskLoader.<init>(v1, v2);
        v0 = new androidx.loader.content.Loader$ForceLoadContentObserver();
        v0 = /* new androidx.loader.content.Loader$ForceLoadContentObserver(v1); */ androidx.loader.content.Loader$ForceLoadContentObserver.<init>(v0, v1);
        v1.mObserver = v0; // androidx.loader.content.Loader$ForceLoadContentObserver
        v1.mUri = v3; // android.net.Uri
        v1.mProjection = v4; // java.lang.String[]
        v1.mSelection = v5; // java.lang.String
        v1.mSelectionArgs = v6; // java.lang.String[]
        v1.mSortOrder = v7; // java.lang.String
        return;
    }

    public void method_28138() {
        v1 = this;
        androidx.loader.content.AsyncTaskLoader.cancelLoadInBackground(v1);
        synchronized (v1) {
        v0 = v1.mCancellationSignal; // androidx.core.os.CancellationSignal
        if (v0 == null) goto L_001a;
        androidx.core.os.CancellationSignal.cancel(v0);
        } // end synchronized v1
        return;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public void method_28139() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.loader.content.CursorLoader.isReset -> boolean
        result = androidx.loader.content.CursorLoader.isReset(v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        if (v3 == null) goto L_001e;
        android.database.Cursor.close(v3);
        return;
        v0 = v2.mCursor; // android.database.Cursor
        v2.mCursor = v3; // android.database.Cursor
        // virtual: androidx.loader.content.CursorLoader.isStarted -> boolean
        result = androidx.loader.content.CursorLoader.isStarted(v2);
        v1 = result;
        if (v1 == null) goto L_003a;
        androidx.loader.content.AsyncTaskLoader.deliverResult(v2, v3);
        if (v0 == null) goto L_0054;
        if (v0 == v3) goto L_0054;
        // interface: android.database.Cursor.isClosed -> boolean
        result = android.database.Cursor.isClosed(v0);
        v1 = result;
        if (v1 != null) goto L_0054;
        android.database.Cursor.close(v0);
        return;
    }

    public void method_28140() {
        v0 = this;
        v1 = v6;
        v1 = (android.database.Cursor) v0;
        androidx.loader.content.CursorLoader.deliverResult(v0, v1);
        return;
    }

    public void method_28141() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        androidx.loader.content.AsyncTaskLoader.dump(v1, v2, v3, v4, v5);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mUri=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mUri; // android.net.Uri
        java.io.PrintWriter.println(v4, v0);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mProjection=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mProjection; // java.lang.String[]
        // static: java.util.Arrays.toString -> java.lang.String
        result = java.util.Arrays.toString(v0);
        v0 = result;
        java.io.PrintWriter.println(v4, v0);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mSelection=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mSelection; // java.lang.String
        java.io.PrintWriter.println(v4, v0);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mSelectionArgs=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mSelectionArgs; // java.lang.String[]
        // static: java.util.Arrays.toString -> java.lang.String
        result = java.util.Arrays.toString(v0);
        v0 = result;
        java.io.PrintWriter.println(v4, v0);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mSortOrder=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mSortOrder; // java.lang.String
        java.io.PrintWriter.println(v4, v0);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mCursor=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mCursor; // android.database.Cursor
        java.io.PrintWriter.println(v4, v0);
        java.io.PrintWriter.print(v4, v2);
        v0 = "mContentChanged=";
        java.io.PrintWriter.print(v4, v0);
        v0 = v1.mContentChanged; // boolean
        java.io.PrintWriter.println(v4, v0);
        return;
    }

    public void method_28144() {
        v1 = this;
        v0 = v1.mProjection; // java.lang.String[]
        return v0;
    }

    public void method_28145() {
        v1 = this;
        v0 = v1.mSelection; // java.lang.String
        return v0;
    }

    public void method_28146() {
        v1 = this;
        v0 = v1.mSelectionArgs; // java.lang.String[]
        return v0;
    }

    public void method_28147() {
        v1 = this;
        v0 = v1.mSortOrder; // java.lang.String
        return v0;
    }

    public void method_28148() {
        v1 = this;
        v0 = v1.mUri; // android.net.Uri
        return v0;
    }

    public void method_28152() {
        v9 = this;
        synchronized (v9) {
        // virtual: androidx.loader.content.CursorLoader.isLoadInBackgroundCanceled -> boolean
        result = androidx.loader.content.CursorLoader.isLoadInBackgroundCanceled(v9);
        v0 = result;
        if (v0 != null) goto L_0098;
        v0 = new androidx.core.os.CancellationSignal();
        v0 = /* new androidx.core.os.CancellationSignal(); */ androidx.core.os.CancellationSignal.<init>(v0);
        v9.mCancellationSignal = v0; // androidx.core.os.CancellationSignal
        } // end synchronized v9
        v0 = 0;
        // virtual: androidx.loader.content.CursorLoader.getContext -> android.content.Context
        result = androidx.loader.content.CursorLoader.getContext(v9);
        v1 = result;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v1);
        v2 = result;
        v3 = v9.mUri; // android.net.Uri
        v4 = v9.mProjection; // java.lang.String[]
        v5 = v9.mSelection; // java.lang.String
        v6 = v9.mSelectionArgs; // java.lang.String[]
        v7 = v9.mSortOrder; // java.lang.String
        v8 = v9.mCancellationSignal; // androidx.core.os.CancellationSignal
        result = androidx.core.content.ContentResolverCompat.query(v2, v3, v4, v5, v6, v7, v8); // android.database.Cursor
        v1 = result;
        if (v1 == null) goto L_0074;
        // interface: android.database.Cursor.getCount -> int
        result = android.database.Cursor.getCount(v1);
        v2 = v9.mObserver; // androidx.loader.content.Loader$ForceLoadContentObserver
        android.database.Cursor.registerContentObserver(v1, v2);
        goto L_0074;
        v2 = exception;
        android.database.Cursor.close(v1);
        throw v2;
        synchronized (v9) {
        v9.mCancellationSignal = v0; // androidx.core.os.CancellationSignal
        } // end synchronized v9
        return v1;
        v0 = exception;
        } // end synchronized v9
        throw v0;
        v1 = exception;
        synchronized (v9) {
        v9.mCancellationSignal = v0; // androidx.core.os.CancellationSignal
        } // end synchronized v9
        throw v1;
        v0 = exception;
        } // end synchronized v9
        throw v0;
        v0 = new androidx.core.os.OperationCanceledException();
        v0 = /* new androidx.core.os.OperationCanceledException(); */ androidx.core.os.OperationCanceledException.<init>(v0);
        throw v0;
        v0 = exception;
        } // end synchronized v9
        throw v0;
    }

    public void method_28153() {
        v1 = this;
        // virtual: androidx.loader.content.CursorLoader.loadInBackground -> android.database.Cursor
        result = androidx.loader.content.CursorLoader.loadInBackground(v1);
        v0 = result;
        return v0;
    }

    public void method_28154() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_001e;
        // interface: android.database.Cursor.isClosed -> boolean
        result = android.database.Cursor.isClosed(v2);
        v0 = result;
        if (v0 != null) goto L_001e;
        android.database.Cursor.close(v2);
        return;
    }

    public void method_28155() {
        v0 = this;
        v1 = v6;
        v1 = (android.database.Cursor) v0;
        androidx.loader.content.CursorLoader.onCanceled(v0, v1);
        return;
    }

    protected void method_28156() {
        v1 = this;
        androidx.loader.content.AsyncTaskLoader.onReset(v1);
        androidx.loader.content.CursorLoader.onStopLoading(v1);
        v0 = v1.mCursor; // android.database.Cursor
        if (v0 == null) goto L_002e;
        // interface: android.database.Cursor.isClosed -> boolean
        result = android.database.Cursor.isClosed(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.mCursor; // android.database.Cursor
        android.database.Cursor.close(v0);
        v0 = 0;
        v1.mCursor = v0; // android.database.Cursor
        return;
    }

    protected void method_28157() {
        v1 = this;
        v0 = v1.mCursor; // android.database.Cursor
        if (v0 == null) goto L_0012;
        androidx.loader.content.CursorLoader.deliverResult(v1, v0);
        // virtual: androidx.loader.content.CursorLoader.takeContentChanged -> boolean
        result = androidx.loader.content.CursorLoader.takeContentChanged(v1);
        v0 = result;
        if (v0 != null) goto L_0026;
        v0 = v1.mCursor; // android.database.Cursor
        if (v0 != null) goto L_002c;
        androidx.loader.content.CursorLoader.forceLoad(v1);
        return;
    }

    protected void method_28158() {
        v0 = this;
        // virtual: androidx.loader.content.CursorLoader.cancelLoad -> boolean
        result = androidx.loader.content.CursorLoader.cancelLoad(v0);
        return;
    }

    public void method_28159() {
        v0 = this;
        v1 = v6;
        v0.mProjection = v1; // java.lang.String[]
        return;
    }

    public void method_28160() {
        v0 = this;
        v1 = v6;
        v0.mSelection = v1; // java.lang.String
        return;
    }

    public void method_28161() {
        v0 = this;
        v1 = v6;
        v0.mSelectionArgs = v1; // java.lang.String[]
        return;
    }

    public void method_28162() {
        v0 = this;
        v1 = v6;
        v0.mSortOrder = v1; // java.lang.String
        return;
    }

    public void method_28163() {
        v0 = this;
        v1 = v6;
        v0.mUri = v1; // android.net.Uri
        return;
    }

}
