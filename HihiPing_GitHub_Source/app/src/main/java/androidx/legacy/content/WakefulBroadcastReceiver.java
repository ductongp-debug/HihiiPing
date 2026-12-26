package androidx.legacy.content;

// Decompiled from: Landroidx/legacy/content/WakefulBroadcastReceiver;
public abstract class WakefulBroadcastReceiver extends android.content.BroadcastReceiver {

    // --- Static Fields ---
    private static java.lang.String EXTRA_WAKE_LOCK_ID;
    private static int mNextId;
    private static final android.util.SparseArray sActiveWakeLocks;

    static {
        v0 = "androidx.contentpager.content.wakelockid";
        androidx.legacy.content.WakefulBroadcastReceiver.EXTRA_WAKE_LOCK_ID = v0; // static java.lang.String
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks = v0; // static android.util.SparseArray
        v0 = 1;
        androidx.legacy.content.WakefulBroadcastReceiver.mNextId = v0; // static int
        return;
    }

    public void WakefulBroadcastReceiver() {
        v0 = this;
        v0 = /* new android.content.BroadcastReceiver(); */ android.content.BroadcastReceiver.<init>(v0);
        return;
    }

    public static boolean completeWakefulIntent(android.content.Intent p0) {
        v7 = p0;
        v0 = "androidx.contentpager.content.wakelockid";
        v1 = 0;
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v7, v0, v1);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v1;
        v1 = androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks; // static android.util.SparseArray
        synchronized (v1) {
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v1, v0);
        v2 = result;
        v2 = (android.os.PowerManager$WakeLock) v0;
        v3 = 1;
        if (v2 == null) goto L_0042;
        android.os.PowerManager$WakeLock.release(v2);
        android.util.SparseArray.remove(v1, v0);
        } // end synchronized v1
        return v3;
        v4 = "WakefulBroadcastReceiv.";
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "No active wake lock id #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v4, v5);
        } // end synchronized v1
        return v3;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

    public static android.content.ComponentName startWakefulService(android.content.Context p0, android.content.Intent p1) {
        v7 = p0;
        v8 = p1;
        v0 = androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks; // static android.util.SparseArray
        synchronized (v0) {
        v1 = androidx.legacy.content.WakefulBroadcastReceiver.mNextId; // static int
        v2 = v1;
        v3 = 1;
        v1 += v3;
        androidx.legacy.content.WakefulBroadcastReceiver.mNextId = v1; // static int
        if (v1 > 0) goto L_0024;
        androidx.legacy.content.WakefulBroadcastReceiver.mNextId = v3; // static int
        v1 = "androidx.contentpager.content.wakelockid";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v8, v1, v2);
        // virtual: android.content.Context.startService -> android.content.ComponentName
        result = android.content.Context.startService(v7, v8);
        v1 = result;
        if (v1 != null) goto L_0042;
        v3 = 0;
        } // end synchronized v0
        return v3;
        v4 = "power";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v7, v4);
        v4 = result;
        v4 = (android.os.PowerManager) v0;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "androidx.core:wake:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: android.content.ComponentName.flattenToShortString -> java.lang.String
        result = android.content.ComponentName.flattenToShortString(v1);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // virtual: android.os.PowerManager.newWakeLock -> android.os.PowerManager$WakeLock
        result = android.os.PowerManager.newWakeLock(v4, v3, v5);
        v3 = result;
        v5 = 0;
        android.os.PowerManager$WakeLock.setReferenceCounted(v3, v5);
        v5 = 60000L;
        android.os.PowerManager$WakeLock.acquire(v3, v5, v6);
        android.util.SparseArray.put(v0, v2, v3);
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
