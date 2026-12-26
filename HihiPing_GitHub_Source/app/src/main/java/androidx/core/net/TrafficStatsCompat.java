package androidx.core.net;

// Decompiled from: Landroidx/core/net/TrafficStatsCompat;
public final class TrafficStatsCompat {


    private void TrafficStatsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void clearThreadStatsTag() {
        android.net.TrafficStats.clearThreadStatsTag();
        return;
    }

    public static int getThreadStatsTag() {
        // static: android.net.TrafficStats.getThreadStatsTag -> int
        result = android.net.TrafficStats.getThreadStatsTag();
        v0 = result;
        return v0;
    }

    public static void incrementOperationCount(int p0) {
        v0 = p0;
        android.net.TrafficStats.incrementOperationCount(v0);
        return;
    }

    public static void incrementOperationCount(int p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.net.TrafficStats.incrementOperationCount(v0, v1);
        return;
    }

    public static void setThreadStatsTag(int p0) {
        v0 = p0;
        android.net.TrafficStats.setThreadStatsTag(v0);
        return;
    }

    public static void tagDatagramSocket(java.net.DatagramSocket p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0018;
        android.net.TrafficStats.tagDatagramSocket(v3);
        goto L_003e;
        // static: android.os.ParcelFileDescriptor.fromDatagramSocket -> android.os.ParcelFileDescriptor
        result = android.os.ParcelFileDescriptor.fromDatagramSocket(v3);
        v0 = result;
        v1 = new androidx.core.net.DatagramSocketWrapper();
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v0);
        v2 = result;
        v1 = /* new androidx.core.net.DatagramSocketWrapper(v3, v2); */ androidx.core.net.DatagramSocketWrapper.<init>(v1, v3, v2);
        android.net.TrafficStats.tagSocket(v1);
        // virtual: android.os.ParcelFileDescriptor.detachFd -> int
        result = android.os.ParcelFileDescriptor.detachFd(v0);
        return;
    }

    public static void tagSocket(java.net.Socket p0) {
        v0 = p0;
        android.net.TrafficStats.tagSocket(v0);
        return;
    }

    public static void untagDatagramSocket(java.net.DatagramSocket p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0018;
        android.net.TrafficStats.untagDatagramSocket(v3);
        goto L_003e;
        // static: android.os.ParcelFileDescriptor.fromDatagramSocket -> android.os.ParcelFileDescriptor
        result = android.os.ParcelFileDescriptor.fromDatagramSocket(v3);
        v0 = result;
        v1 = new androidx.core.net.DatagramSocketWrapper();
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v0);
        v2 = result;
        v1 = /* new androidx.core.net.DatagramSocketWrapper(v3, v2); */ androidx.core.net.DatagramSocketWrapper.<init>(v1, v3, v2);
        android.net.TrafficStats.untagSocket(v1);
        // virtual: android.os.ParcelFileDescriptor.detachFd -> int
        result = android.os.ParcelFileDescriptor.detachFd(v0);
        return;
    }

    public static void untagSocket(java.net.Socket p0) {
        v0 = p0;
        android.net.TrafficStats.untagSocket(v0);
        return;
    }

}
