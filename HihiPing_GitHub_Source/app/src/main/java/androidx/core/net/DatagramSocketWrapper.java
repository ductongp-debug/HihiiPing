package androidx.core.net;

// Decompiled from: Landroidx/core/net/DatagramSocketWrapper;
 class DatagramSocketWrapper extends java.net.Socket {


     void DatagramSocketWrapper(java.net.DatagramSocket p0, java.io.FileDescriptor p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = new androidx.core.net.DatagramSocketWrapper$DatagramSocketImplWrapper();
        v0 = /* new androidx.core.net.DatagramSocketWrapper$DatagramSocketImplWrapper(v2, v3); */ androidx.core.net.DatagramSocketWrapper$DatagramSocketImplWrapper.<init>(v0, v2, v3);
        v1 = /* new java.net.Socket(v0); */ java.net.Socket.<init>(v1, v0);
        return;
    }

}
