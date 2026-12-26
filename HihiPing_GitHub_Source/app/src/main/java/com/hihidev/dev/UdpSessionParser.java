package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/UdpSessionParser;
public final class UdpSessionParser {

    // --- Static Fields ---
    private static final int[][] ORDERS;

    // --- Instance Fields ---
    public final java.util.ArrayList keys;
    private volatile int[] order;
    private volatile int[] preferredOrder;
    public volatile byte[] sessionKey;
    public volatile int xorKey;

    static {
        // static: com.hihidev.dev.UdpSessionParser.buildOrders -> int[][]
        result = com.hihidev.dev.UdpSessionParser.buildOrders();
        v0 = result;
        com.hihidev.dev.UdpSessionParser.ORDERS = v0; // static int[][]
        return;
    }

    public void UdpSessionParser() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.xorKey = v0; // int
        v0 = 0;
        v0 = new byte[v0];
        v1.sessionKey = v0; // byte[]
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.keys = v0; // java.util.ArrayList
        return;
    }

    private static void addOrders(java.util.ArrayList p0, int[] p1, int p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v5.length;
        if (v6 != v0) goto L_0024;
        v0 = v5.length;
        // static: java.util.Arrays.copyOf -> int[]
        result = java.util.Arrays.copyOf(v5, v0);
        v0 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v0);
        return;
        v0 = v6;
        v1 = v5.length;
        if (v0 >= v1) goto L_005e;
        v1 = v0[v5];
        v2 = v0[v5];
        v0[v5] = v2;
        v0[v5] = v1;
        v2 = v6 + 1;
        com.hihidev.dev.UdpSessionParser.addOrders(v4, v5, v2);
        v2 = v0[v5];
        v3 = v0[v5];
        v0[v5] = v3;
        v0[v5] = v2;
        v0 = v0 + 1;
        goto L_0026;
        return;
    }

    private static int[][] buildOrders() {
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = 5;
        v1 = new int[v1];
        // fill-array-data v1
        v2 = 0;
        com.hihidev.dev.UdpSessionParser.addOrders(v0, v1, v2);
        v1 = 4;
        v1 = new int[v1];
        // fill-array-data v1
        com.hihidev.dev.UdpSessionParser.addOrders(v0, v1, v2);
        v1 = new int[v2];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v0, v1);
        v1 = result;
        v1 = (int[][]) v0;
        return v1;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v4;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v4;
    }

    private int[][] candidateOrders(int p0) {
        v10 = this;
        v11 = p0;
        v0 = 5;
        v1 = 4;
        v2 = 8;
        if (v11 != v2) goto L_001a;
        v2 = 4;
        goto L_001c;
        v2 = 5;
        v3 = v10.preferredOrder; // int[]
        v4 = 0;
        v5 = 1;
        if (v3 == null) goto L_007e;
        if (v2 != v1) goto L_0064;
        v6 = v3.length;
        if (v6 != v0) goto L_0064;
        v0 = new int[v1];
        v1 = 0;
        v6 = v3.length;
        v7 = 0;
        if (v7 >= v6) goto L_005a;
        v8 = v0[v3];
        v9 = 2;
        if (v8 == v9) goto L_0052;
        v0[v0] = v8;
        v1 = v1 + 1;
        v7 = v7 + 1;
        goto L_003c;
        v5 = new int[v5];
        v0[v5] = v0;
        return v5;
        v0 = v3.length;
        if (v0 != v2) goto L_007e;
        v0 = new int[v5];
        v1 = v3.length;
        // static: java.util.Arrays.copyOf -> int[]
        result = java.util.Arrays.copyOf(v3, v1);
        v1 = result;
        v0[v0] = v1;
        return v0;
        if (v2 != v1) goto L_0098;
        v0 = new int[v5];
        v1 = new int[v1];
        // fill-array-data v1
        v0[v0] = v1;
        goto L_009c;
        v0 = com.hihidev.dev.UdpSessionParser.ORDERS; // static int[][]
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    private void discoverHeader(byte[] p0, int p1, int p2, int p3) {
        v0 = 1093;
        noxid.fox.sckit.VMPPBridge.i_LIII_V(v0, this, p0, p1, p2, p3);
        return;
    }

    private static boolean isMocoCommand(int p0) {
        v1 = p0;
        v0 = 98;
        if (v1 < v0) goto L_0014;
        v0 = 130;
        if (v1 <= v0) goto L_0066;
        v0 = 137;
        if (v1 == v0) goto L_0066;
        v0 = 138;
        if (v1 == v0) goto L_0066;
        v0 = 141;
        if (v1 == v0) goto L_0066;
        v0 = 142;
        if (v1 == v0) goto L_0066;
        v0 = 168;
        if (v1 == v0) goto L_0066;
        v0 = 187;
        if (v1 == v0) goto L_0066;
        v0 = 195;
        if (v1 == v0) goto L_0066;
        v0 = 2001;
        if (v1 == v0) goto L_0066;
        v0 = 2012;
        if (v1 != v0) goto L_0060;
        goto L_0066;
        v0 = 0;
        goto L_0068;
        v0 = 1;
        return v0;
    }

    private static int readByte(byte[] p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = v0[v1];
        v0 = v0 & 255;
        v0 ^= v3;
        v0 = v0 & 255;
        return v0;
    }

    private static int readShort(byte[] p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v3 + 1;
        // static: com.hihidev.dev.UdpSessionParser.readByte -> int
        result = com.hihidev.dev.UdpSessionParser.readByte(v2, v0, v4);
        v0 = result;
        v0 = v0 << 8;
        // static: com.hihidev.dev.UdpSessionParser.readByte -> int
        result = com.hihidev.dev.UdpSessionParser.readByte(v2, v3, v4);
        v1 = result;
        v0 |= v1;
        return v0;
    }

    private boolean valid(byte[] p0, int p1, int p2, int p3, int p4, int[] p5) {
        v0 = 1099;
        result = noxid.fox.sckit.VMPPBridge.i_LIIIIL_Z(v0, this, p0, p1, p2, p3, p4, p5); // boolean
        v0 = result;
        return v0;
    }

    public void method_46340() {
        v4 = this;
        v5 = v10;
        if (v5 == null) goto L_0074;
        v0 = v5.length;
        v1 = 16;
        if (v0 >= v1) goto L_001a;
        goto L_0074;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v5, v1);
        v0 = result;
        v1 = v4.keys; // java.util.ArrayList
        synchronized (v1) {
        v2 = v4.keys; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_005c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (byte[]) v0;
        // static: java.util.Arrays.equals -> boolean
        result = java.util.Arrays.equals(v3, v0);
        v3 = result;
        if (v3 == null) goto L_0034;
        } // end synchronized v1
        return;
        v3 = v4.keys; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v0);
        v4.sessionKey = v0; // byte[]
        } // end synchronized v1
        return;
        v2 = exception;
        } // end synchronized v1
        throw v2;
        return;
    }

     void method_46345() {
        v2 = this;
        v0 = v2.order; // int[]
        if (v0 != null) goto L_0010;
        v1 = 0;
        return v1;
        v1 = v0.length;
        // static: java.util.Arrays.copyOf -> int[]
        result = java.util.Arrays.copyOf(v0, v1);
        v1 = result;
        return v1;
    }

     void method_46347() {
        v4 = this;
        v5 = v10;
        v0 = v4.keys; // java.util.ArrayList
        synchronized (v0) {
        v1 = v4.keys; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_0056;
        v2 = v4.keys; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (byte[]) v0;
        v3 = 0;
        v3 = v0[v2];
        v3 = v3 & 255;
        if (v3 != v5) goto L_004e;
        v3 = v2.length;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v2, v3);
        v3 = result;
        } // end synchronized v0
        return v3;
        v1 = v1 + -1;
        goto L_001e;
        v1 = v4.sessionKey; // byte[]
        v1 = v1.length;
        v2 = 16;
        if (v1 != v2) goto L_007a;
        v1 = v4.sessionKey; // byte[]
        v2 = v4.sessionKey; // byte[]
        v2 = v2.length;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v1, v2);
        v1 = result;
        } // end synchronized v0
        return v1;
        v1 = 0;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_46348() {
        v0 = 330;
        result = noxid.fox.sckit.VMPPBridge.i_LII_L(v0, this, v2, v3, v4); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.GameCommandHeader) v0;
        return v0;
    }

     void method_46351() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        if (v4 != null) goto L_0014;
        v1 = v0;
        goto L_001e;
        v1 = v4.length;
        // static: java.util.Arrays.copyOf -> int[]
        result = java.util.Arrays.copyOf(v4, v1);
        v1 = result;
        v2 = v3.preferredOrder; // int[]
        // static: java.util.Arrays.equals -> boolean
        result = java.util.Arrays.equals(v2, v1);
        v2 = result;
        if (v2 == null) goto L_0030;
        return;
        v3.preferredOrder = v1; // int[]
        v2 = -1;
        v3.xorKey = v2; // int
        v3.order = v0; // int[]
        return;
    }

}
