package com.google.android.material.snackbar;

// Decompiled from: Lcom/google/android/material/snackbar/SnackbarManager;
 class SnackbarManager {

    // --- Static Fields ---
    private static final int LONG_DURATION_MS;
    static final int MSG_TIMEOUT;
    private static final int SHORT_DURATION_MS;
    private static com.google.android.material.snackbar.SnackbarManager snackbarManager;

    // --- Instance Fields ---
    private com.google.android.material.snackbar.SnackbarManager$SnackbarRecord currentSnackbar;
    private final android.os.Handler handler;
    private final java.lang.Object lock;
    private com.google.android.material.snackbar.SnackbarManager$SnackbarRecord nextSnackbar;

    private void SnackbarManager() {
        v3 = this;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v3.lock = v0; // java.lang.Object
        v0 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v1 = result;
        v2 = new com.google.android.material.snackbar.SnackbarManager$1();
        v2 = /* new com.google.android.material.snackbar.SnackbarManager$1(v3); */ com.google.android.material.snackbar.SnackbarManager$1.<init>(v2, v3);
        v0 = /* new android.os.Handler(v1, v2); */ android.os.Handler.<init>(v0, v1, v2);
        v3.handler = v0; // android.os.Handler
        return;
    }

    private boolean cancelSnackbarLocked(com.google.android.material.snackbar.SnackbarManager$SnackbarRecord p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v3.callback; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (com.google.android.material.snackbar.SnackbarManager$Callback) v0;
        if (v0 == null) goto L_0034;
        v1 = v2.handler; // android.os.Handler
        android.os.Handler.removeCallbacksAndMessages(v1, v3);
        com.google.android.material.snackbar.SnackbarManager$Callback.dismiss(v0, v4);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    static com.google.android.material.snackbar.SnackbarManager getInstance() {
        v0 = com.google.android.material.snackbar.SnackbarManager.snackbarManager; // static com.google.android.material.snackbar.SnackbarManager
        if (v0 != null) goto L_0016;
        v0 = new com.google.android.material.snackbar.SnackbarManager();
        v0 = /* new com.google.android.material.snackbar.SnackbarManager(); */ com.google.android.material.snackbar.SnackbarManager.<init>(v0);
        com.google.android.material.snackbar.SnackbarManager.snackbarManager = v0; // static com.google.android.material.snackbar.SnackbarManager
        v0 = com.google.android.material.snackbar.SnackbarManager.snackbarManager; // static com.google.android.material.snackbar.SnackbarManager
        return v0;
    }

    private boolean isCurrentSnackbarLocked(com.google.android.material.snackbar.SnackbarManager$Callback p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v0 == null) goto L_0022;
        // virtual: com.google.android.material.snackbar.SnackbarManager$SnackbarRecord.isSnackbar -> boolean
        result = com.google.android.material.snackbar.SnackbarManager$SnackbarRecord.isSnackbar(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private boolean isNextSnackbarLocked(com.google.android.material.snackbar.SnackbarManager$Callback p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.nextSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v0 == null) goto L_0022;
        // virtual: com.google.android.material.snackbar.SnackbarManager$SnackbarRecord.isSnackbar -> boolean
        result = com.google.android.material.snackbar.SnackbarManager$SnackbarRecord.isSnackbar(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private void scheduleTimeoutLocked(com.google.android.material.snackbar.SnackbarManager$SnackbarRecord p0) {
        v5 = this;
        v6 = p0;
        v0 = v6.duration; // int
        v1 = -2;
        if (v0 != v1) goto L_0014;
        return;
        v0 = 2750;
        v1 = v6.duration; // int
        if (v1 <= 0) goto L_0028;
        v0 = v6.duration; // int
        goto L_0036;
        v1 = v6.duration; // int
        v2 = -1;
        if (v1 != v2) goto L_0036;
        v0 = 1500;
        v1 = v5.handler; // android.os.Handler
        android.os.Handler.removeCallbacksAndMessages(v1, v6);
        v1 = v5.handler; // android.os.Handler
        v2 = 0;
        // static: android.os.Message.obtain -> android.os.Message
        result = android.os.Message.obtain(v1, v2, v6);
        v2 = result;
        v3 = (long) v0;
        // virtual: android.os.Handler.sendMessageDelayed -> boolean
        result = android.os.Handler.sendMessageDelayed(v1, v2, v3, v4);
        return;
    }

    private void showNextSnackbarLocked() {
        v2 = this;
        v0 = v2.nextSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v0 == null) goto L_0038;
        v2.currentSnackbar = v0; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1 = 0;
        v2.nextSnackbar = v1; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v0 = v0.callback; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (com.google.android.material.snackbar.SnackbarManager$Callback) v0;
        if (v0 == null) goto L_0034;
        com.google.android.material.snackbar.SnackbarManager$Callback.show(v0);
        goto L_0038;
        v2.currentSnackbar = v1; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        return;
    }

    public void method_42115() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v2, v3);
        v1 = result;
        if (v1 == null) goto L_002c;
        v1 = v2.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        // direct: com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked(v2, v1, v4);
        goto L_0042;
        // direct: com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked(v2, v3);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = v2.nextSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        // direct: com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked(v2, v1, v4);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     void method_42117() {
        v2 = this;
        v3 = v8;
        v0 = v2.lock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v1 == v3) goto L_001e;
        v1 = v2.nextSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v1 != v3) goto L_0026;
        v1 = 2;
        // direct: com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked(v2, v3, v1);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42118() {
        v2 = this;
        v3 = v8;
        v0 = v2.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v2, v3);
        v1 = result;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42119() {
        v2 = this;
        v3 = v8;
        v0 = v2.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v2, v3);
        v1 = result;
        if (v1 != null) goto L_0030;
        // direct: com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked(v2, v3);
        v1 = result;
        if (v1 == null) goto L_002a;
        goto L_0030;
        v1 = 0;
        goto L_0032;
        v1 = 1;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42122() {
        v2 = this;
        v3 = v8;
        v0 = v2.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v2, v3);
        v1 = result;
        if (v1 == null) goto L_002e;
        v1 = 0;
        v2.currentSnackbar = v1; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1 = v2.nextSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v1 == null) goto L_002e;
        com.google.android.material.snackbar.SnackbarManager.showNextSnackbarLocked(v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42123() {
        v2 = this;
        v3 = v8;
        v0 = v2.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v2, v3);
        v1 = result;
        if (v1 == null) goto L_0024;
        v1 = v2.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        com.google.android.material.snackbar.SnackbarManager.scheduleTimeoutLocked(v2, v1);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42124() {
        v3 = this;
        v4 = v9;
        v0 = v3.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v3, v4);
        v1 = result;
        if (v1 == null) goto L_003e;
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1 = v1.paused; // boolean
        if (v1 != null) goto L_003e;
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v2 = 1;
        v1.paused = v2; // boolean
        v1 = v3.handler; // android.os.Handler
        v2 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        android.os.Handler.removeCallbacksAndMessages(v1, v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42125() {
        v3 = this;
        v4 = v9;
        v0 = v3.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v3, v4);
        v1 = result;
        if (v1 == null) goto L_003a;
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1 = v1.paused; // boolean
        if (v1 == null) goto L_003a;
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v2 = 0;
        v1.paused = v2; // boolean
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        com.google.android.material.snackbar.SnackbarManager.scheduleTimeoutLocked(v3, v1);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_42127() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentSnackbarLocked(v3, v5);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1.duration = v4; // int
        v1 = v3.handler; // android.os.Handler
        v2 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        android.os.Handler.removeCallbacksAndMessages(v1, v2);
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        com.google.android.material.snackbar.SnackbarManager.scheduleTimeoutLocked(v3, v1);
        } // end synchronized v0
        return;
        // direct: com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isNextSnackbarLocked(v3, v5);
        v1 = result;
        if (v1 == null) goto L_005a;
        v1 = v3.nextSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1.duration = v4; // int
        goto L_0068;
        v1 = new com.google.android.material.snackbar.SnackbarManager$SnackbarRecord();
        v1 = /* new com.google.android.material.snackbar.SnackbarManager$SnackbarRecord(v4, v5); */ com.google.android.material.snackbar.SnackbarManager$SnackbarRecord.<init>(v1, v4, v5);
        v3.nextSnackbar = v1; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        v1 = v3.currentSnackbar; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        if (v1 == null) goto L_0082;
        v2 = 4;
        // direct: com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.cancelSnackbarLocked(v3, v1, v2);
        v1 = result;
        if (v1 == null) goto L_0082;
        } // end synchronized v0
        return;
        v1 = 0;
        v3.currentSnackbar = v1; // com.google.android.material.snackbar.SnackbarManager$SnackbarRecord
        com.google.android.material.snackbar.SnackbarManager.showNextSnackbarLocked(v3);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
