package androidx.localbroadcastmanager.content;

// Decompiled from: Landroidx/localbroadcastmanager/content/LocalBroadcastManager;
public final class LocalBroadcastManager {

    // --- Static Fields ---
    private static final boolean DEBUG;
    static final int MSG_EXEC_PENDING_BROADCASTS;
    private static java.lang.String TAG;
    private static androidx.localbroadcastmanager.content.LocalBroadcastManager mInstance;
    private static final java.lang.Object mLock;

    // --- Instance Fields ---
    private final java.util.HashMap mActions;
    private final android.content.Context mAppContext;
    private final android.os.Handler mHandler;
    private final java.util.ArrayList mPendingBroadcasts;
    private final java.util.HashMap mReceivers;

    static {
        v0 = "LocalBroadcastManager";
        androidx.localbroadcastmanager.content.LocalBroadcastManager.TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.localbroadcastmanager.content.LocalBroadcastManager.mLock = v0; // static java.lang.Object
        return;
    }

    private void LocalBroadcastManager(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v2.mReceivers = v0; // java.util.HashMap
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v2.mActions = v0; // java.util.HashMap
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mPendingBroadcasts = v0; // java.util.ArrayList
        v2.mAppContext = v3; // android.content.Context
        v0 = new androidx.localbroadcastmanager.content.LocalBroadcastManager$1();
        // virtual: android.content.Context.getMainLooper -> android.os.Looper
        result = android.content.Context.getMainLooper(v3);
        v1 = result;
        v0 = /* new androidx.localbroadcastmanager.content.LocalBroadcastManager$1(v2, v1); */ androidx.localbroadcastmanager.content.LocalBroadcastManager$1.<init>(v0, v2, v1);
        v2.mHandler = v0; // android.os.Handler
        return;
    }

    public static androidx.localbroadcastmanager.content.LocalBroadcastManager getInstance(android.content.Context p0) {
        v3 = p0;
        v0 = androidx.localbroadcastmanager.content.LocalBroadcastManager.mLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.localbroadcastmanager.content.LocalBroadcastManager.mInstance; // static androidx.localbroadcastmanager.content.LocalBroadcastManager
        if (v1 != null) goto L_0028;
        v1 = new androidx.localbroadcastmanager.content.LocalBroadcastManager();
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v3);
        v2 = result;
        v1 = /* new androidx.localbroadcastmanager.content.LocalBroadcastManager(v2); */ androidx.localbroadcastmanager.content.LocalBroadcastManager.<init>(v1, v2);
        androidx.localbroadcastmanager.content.LocalBroadcastManager.mInstance = v1; // static androidx.localbroadcastmanager.content.LocalBroadcastManager
        v1 = androidx.localbroadcastmanager.content.LocalBroadcastManager.mInstance; // static androidx.localbroadcastmanager.content.LocalBroadcastManager
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     void method_28361() {
        v9 = this;
        v0 = 0;
        v1 = v9.mReceivers; // java.util.HashMap
        synchronized (v1) {
        v2 = v9.mPendingBroadcasts; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 > 0) goto L_0020;
        } // end synchronized v1
        return;
        v0 = new androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord[v2];
        v3 = v9.mPendingBroadcasts; // java.util.ArrayList
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v3, v0);
        v3 = v9.mPendingBroadcasts; // java.util.ArrayList
        java.util.ArrayList.clear(v3);
        } // end synchronized v1
        v1 = 0;
        v2 = v0.length;
        if (v1 >= v2) goto L_008e;
        v2 = v0[v0];
        v3 = v2.receivers; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_0088;
        v5 = v2.receivers; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) v0;
        v6 = v5.dead; // boolean
        if (v6 != null) goto L_0082;
        v6 = v5.receiver; // android.content.BroadcastReceiver
        v7 = v9.mAppContext; // android.content.Context
        v8 = v2.intent; // android.content.Intent
        android.content.BroadcastReceiver.onReceive(v6, v7, v8);
        v4 = v4 + 1;
        goto L_0054;
        v1 = v1 + 1;
        goto L_003c;
        goto L_0006;
        v2 = exception;
        } // end synchronized v1
        throw v2;
        v2 = exception;
        goto L_0092;
    }

    public void method_28363() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        v0 = v8.mReceivers; // java.util.HashMap
        synchronized (v0) {
        v1 = new androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord();
        v1 = /* new androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord(v10, v9); */ androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord.<init>(v1, v10, v9);
        v2 = v8.mReceivers; // java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v2, v9);
        v2 = result;
        v2 = (java.util.ArrayList) v0;
        v3 = 1;
        if (v2 != null) goto L_0048;
        v4 = new java.util.ArrayList();
        v4 = /* new java.util.ArrayList(v3); */ java.util.ArrayList.<init>(v4, v3);
        v2 = v4;
        v4 = v8.mReceivers; // java.util.HashMap
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v4, v9, v2);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        v4 = 0;
        // virtual: android.content.IntentFilter.countActions -> int
        result = android.content.IntentFilter.countActions(v10);
        v5 = result;
        if (v4 >= v5) goto L_009c;
        // virtual: android.content.IntentFilter.getAction -> java.lang.String
        result = android.content.IntentFilter.getAction(v10, v4);
        v5 = result;
        v6 = v8.mActions; // java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v6, v5);
        v6 = result;
        v6 = (java.util.ArrayList) v0;
        if (v6 != null) goto L_008e;
        v7 = new java.util.ArrayList();
        v7 = /* new java.util.ArrayList(v3); */ java.util.ArrayList.<init>(v7, v3);
        v6 = v7;
        v7 = v8.mActions; // java.util.HashMap
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v7, v5, v6);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v1);
        v4 = v4 + 1;
        goto L_0050;
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_28364() {
        v18 = this;
        v19 = v24;
        v1 = v18;
        v2 = v19;
        v3 = v1.mReceivers; // java.util.HashMap
        synchronized (v3) {
        result = android.content.Intent.getAction(v19); // java.lang.String
        v5 = result;
        v0 = v1.mAppContext; // android.content.Context
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v0);
        v0 = result;
        // virtual: android.content.Intent.resolveTypeIfNeeded -> java.lang.String
        result = android.content.Intent.resolveTypeIfNeeded(v2, v0);
        v0 = result;
        result = android.content.Intent.getData(v19); // android.net.Uri
        v8 = result;
        result = android.content.Intent.getScheme(v19); // java.lang.String
        v4 = result;
        v11 = v4;
        result = android.content.Intent.getCategories(v19); // java.util.Set
        v9 = result;
        result = android.content.Intent.getFlags(v19); // int
        v4 = result;
        v4 = v4 & 8;
        if (v4 == null) goto L_0062;
        v4 = 1;
        goto L_0064;
        v4 = 0;
        v14 = v4;
        if (v14 == null) goto L_00be;
        v4 = "LocalBroadcastManager";
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Resolving type ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v0);
        v7 = " scheme ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v11);
        v7 = " of intent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v4, v6);
        v4 = v1.mActions; // java.util.HashMap
        result = android.content.Intent.getAction(v19); // java.lang.String
        v6 = result;
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v4, v6);
        v4 = result;
        v4 = (java.util.ArrayList) v0;
        v15 = v4;
        if (v15 == null) goto L_0304;
        if (v14 == null) goto L_0110;
        v4 = "LocalBroadcastManager";
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Action list: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v15);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v4, v6);
        v4 = 0;
        v6 = 0;
        v10 = v4;
        v7 = v6;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v15);
        v4 = result;
        if (v7 >= v4) goto L_029a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v15, v7);
        v4 = result;
        v4 = (androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) v0;
        v6 = v4;
        if (v14 == null) goto L_016a;
        v4 = "LocalBroadcastManager";
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        v13 = "Matching against filter ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        v13 = v6.filter; // android.content.IntentFilter
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v4, v12);
        v4 = v6.broadcasting; // boolean
        if (v4 == null) goto L_01a4;
        if (v14 == null) goto L_0196;
        v4 = "LocalBroadcastManager";
        v12 = "  Filter's target already added";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v4, v12);
        v17 = v0;
        v16 = v7;
        v0 = v10;
        goto L_028c;
        v17 = v0;
        v16 = v7;
        v0 = v10;
        goto L_028c;
        v4 = v6.filter; // android.content.IntentFilter
        v12 = "LocalBroadcastManager";
        v13 = v6;
        v6 = v0;
        v16 = v7;
        v7 = v11;
        v17 = v0;
        v0 = v10;
        v10 = v12;
        result = android.content.IntentFilter.match(v4, v5, v6, v7, v8, v9, v10); // int
        v4 = result;
        if (v4 < 0) goto L_022a;
        if (v14 == null) goto L_0208;
        v6 = "LocalBroadcastManager";
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        v10 = "  Filter matched!  match=0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v10);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v4);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v6, v7);
        if (v0 != null) goto L_021a;
        v6 = new java.util.ArrayList();
        v6 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v6);
        v10 = v6;
        goto L_021c;
        v10 = v0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v10, v13);
        v0 = 1;
        v13.broadcasting = v0; // boolean
        goto L_028e;
        if (v14 == null) goto L_028c;
        switch (v4) { /* packed/sparse-switch */ }
        v6 = "unknown reason";
        goto L_025c;
        v6 = "type";
        goto L_025c;
        v6 = "data";
        goto L_025c;
        v6 = "action";
        goto L_025c;
        v6 = "category";
        v7 = "LocalBroadcastManager";
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        v12 = "  Filter did not match: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v7, v10);
        v10 = v0;
        v7 = v16 + 1;
        v0 = v17;
        goto L_0118;
        v17 = v0;
        v16 = v7;
        v0 = v10;
        if (v0 == null) goto L_0308;
        v4 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v6 = result;
        if (v4 >= v6) goto L_02ce;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v4);
        v6 = result;
        v6 = (androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) v0;
        v7 = 0;
        v6.broadcasting = v7; // boolean
        v4 = v4 + 1;
        goto L_02aa;
        v4 = v1.mPendingBroadcasts; // java.util.ArrayList
        v6 = new androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord();
        v6 = /* new androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord(v2, v0); */ androidx.localbroadcastmanager.content.LocalBroadcastManager$BroadcastRecord.<init>(v6, v2, v0);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v6);
        v4 = v1.mHandler; // android.os.Handler
        v6 = 1;
        // virtual: android.os.Handler.hasMessages -> boolean
        result = android.os.Handler.hasMessages(v4, v6);
        v4 = result;
        if (v4 != null) goto L_02fe;
        v4 = v1.mHandler; // android.os.Handler
        // virtual: android.os.Handler.sendEmptyMessage -> boolean
        result = android.os.Handler.sendEmptyMessage(v4, v6);
        } // end synchronized v3
        v3 = 1;
        return v3;
        v17 = v0;
        } // end synchronized v3
        v0 = 0;
        return v0;
        v0 = exception;
        } // end synchronized v3
        throw v0;
        v0 = v0;
        // op_0xfc
        // op_0xff
        v0 = 0;
        return v0;
        v0 = result;
        v0 = v0;
    }

    public void method_28365() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.localbroadcastmanager.content.LocalBroadcastManager.sendBroadcast -> boolean
        result = androidx.localbroadcastmanager.content.LocalBroadcastManager.sendBroadcast(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001a;
        androidx.localbroadcastmanager.content.LocalBroadcastManager.executePendingBroadcasts(v1);
        return;
    }

    public void method_28366() {
        v11 = this;
        v12 = v17;
        v0 = v11.mReceivers; // java.util.HashMap
        synchronized (v0) {
        v1 = v11.mReceivers; // java.util.HashMap
        // virtual: java.util.HashMap.remove -> java.lang.Object
        result = java.util.HashMap.remove(v1, v12);
        v1 = result;
        v1 = (java.util.ArrayList) v0;
        if (v1 != null) goto L_0026;
        } // end synchronized v0
        return;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v2 = result;
        v3 = 1;
        v2 -= v3;
        if (v2 < 0) goto L_00cc;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v2);
        v4 = result;
        v4 = (androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) v0;
        v4.dead = v3; // boolean
        v5 = 0;
        v6 = v4.filter; // android.content.IntentFilter
        // virtual: android.content.IntentFilter.countActions -> int
        result = android.content.IntentFilter.countActions(v6);
        v6 = result;
        if (v5 >= v6) goto L_00c6;
        v6 = v4.filter; // android.content.IntentFilter
        // virtual: android.content.IntentFilter.getAction -> java.lang.String
        result = android.content.IntentFilter.getAction(v6, v5);
        v6 = result;
        v7 = v11.mActions; // java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v7, v6);
        v7 = result;
        v7 = (java.util.ArrayList) v0;
        if (v7 == null) goto L_00c0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v8 = result;
        v8 -= v3;
        if (v8 < 0) goto L_00aa;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v8);
        v9 = result;
        v9 = (androidx.localbroadcastmanager.content.LocalBroadcastManager$ReceiverRecord) v0;
        v10 = v9.receiver; // android.content.BroadcastReceiver
        if (v10 != v12) goto L_00a4;
        v9.dead = v3; // boolean
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v7, v8);
        v8 = v8 + -1;
        goto L_0082;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v8 = result;
        if (v8 > 0) goto L_00c0;
        v8 = v11.mActions; // java.util.HashMap
        // virtual: java.util.HashMap.remove -> java.lang.Object
        result = java.util.HashMap.remove(v8, v6);
        v5 = v5 + 1;
        goto L_0048;
        v2 = v2 + -1;
        goto L_0032;
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
