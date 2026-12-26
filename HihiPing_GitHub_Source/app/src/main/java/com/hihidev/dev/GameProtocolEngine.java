package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/GameProtocolEngine;
public final class GameProtocolEngine {

    // --- Static Fields ---
    public static final com.hihidev.dev.GameProtocolEngine INSTANCE;

    // --- Instance Fields ---
    private volatile int defaultMagic;
    private final java.util.ArrayList globalKeys;
    private final java.util.concurrent.ConcurrentHashMap lastCommands;
    private volatile long lastEspDecryptLog;
    private final java.util.concurrent.ConcurrentHashMap lastHeaderMiss;
    private volatile int[] learnedOrder;
    private final java.util.ArrayList magicBytes;
    private volatile int magicIndex;
    private final java.util.concurrent.ConcurrentHashMap sessions;
    private byte[] tcpHistory;

    static {
        v0 = new com.hihidev.dev.GameProtocolEngine();
        v0 = /* new com.hihidev.dev.GameProtocolEngine(); */ com.hihidev.dev.GameProtocolEngine.<init>(v0);
        com.hihidev.dev.GameProtocolEngine.INSTANCE = v0; // static com.hihidev.dev.GameProtocolEngine
        return;
    }

    private void GameProtocolEngine() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        v1.sessions = v0; // java.util.concurrent.ConcurrentHashMap
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        v1.lastCommands = v0; // java.util.concurrent.ConcurrentHashMap
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.globalKeys = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.magicBytes = v0; // java.util.ArrayList
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        v1.lastHeaderMiss = v0; // java.util.concurrent.ConcurrentHashMap
        v0 = 0;
        v0 = new byte[v0];
        v1.tcpHistory = v0; // byte[]
        v0 = 105;
        v1.defaultMagic = v0; // int
        return;
    }

    private static byte[] gunzip(byte[] p0) {
        v6 = p0;
        v0 = 0;
        if (v6 != null) goto L_000c;
        return v0;
        v1 = new java.util.zip.GZIPInputStream();
        v2 = new java.io.ByteArrayInputStream();
        v2 = /* new java.io.ByteArrayInputStream(v6); */ java.io.ByteArrayInputStream.<init>(v2, v6);
        v1 = /* new java.util.zip.GZIPInputStream(v2); */ java.util.zip.GZIPInputStream.<init>(v1, v2);
        v2 = new java.io.ByteArrayOutputStream();
        v3 = v6.length;
        v3 = v3 * 2;
        v4 = 9.183549615799121e-41f; // 0x00010000
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        v2 = /* new java.io.ByteArrayOutputStream(v3); */ java.io.ByteArrayOutputStream.<init>(v2, v3);
        v3 = 4096;
        v3 = new byte[v3];
        // virtual: java.util.zip.GZIPInputStream.read -> int
        result = java.util.zip.GZIPInputStream.read(v1, v3);
        v4 = result;
        if (v4 >= 0) goto L_0066;
        // virtual: java.io.ByteArrayOutputStream.toByteArray -> byte[]
        result = java.io.ByteArrayOutputStream.toByteArray(v2);
        v5 = result;
        java.io.ByteArrayOutputStream.close(v2);
        java.util.zip.GZIPInputStream.close(v1);
        return v5;
        if (v4 <= 0) goto L_0072;
        v5 = 0;
        java.io.ByteArrayOutputStream.write(v2, v3, v5, v4);
        java.util.zip.GZIPInputStream.close(v1);
        goto L_0084;
        v5 = exception;
        java.lang.Throwable.addSuppressed(v5, v5);
        // virtual: java.io.ByteArrayOutputStream.size -> int
        result = java.io.ByteArrayOutputStream.size(v2);
        v4 = result;
        v5 = 1.4693679385278594e-39f; // 0x00100000
        if (v4 <= v5) goto L_0044;
        java.io.ByteArrayOutputStream.close(v2);
        java.util.zip.GZIPInputStream.close(v1);
        return v0;
        v3 = exception;
        java.io.ByteArrayOutputStream.close(v2);
        goto L_00b6;
        v4 = exception;
        java.lang.Throwable.addSuppressed(v3, v4);
        throw v3;
        v2 = exception;
        java.util.zip.GZIPInputStream.close(v1);
        throw v2;
        v1 = exception;
        return v0;
    }

    private static boolean isGzip(byte[] p0) {
        v4 = p0;
        v0 = 1;
        v1 = 0;
        if (v4 == null) goto L_0038;
        v2 = v4.length;
        v3 = 2;
        if (v2 < v3) goto L_0038;
        v2 = v0[v4];
        v2 = v2 & 255;
        v3 = 31;
        if (v2 != v3) goto L_0038;
        v2 = v0[v4];
        v2 = v2 & 255;
        v3 = 139;
        if (v2 != v3) goto L_0038;
        goto L_003a;
        v0 = 0;
        return v0;
    }

    private static boolean isHex(char p0) {
        v1 = p0;
        v0 = 48;
        if (v1 < v0) goto L_0014;
        v0 = 57;
        if (v1 <= v0) goto L_0034;
        v0 = 97;
        if (v1 < v0) goto L_0024;
        v0 = 102;
        if (v1 <= v0) goto L_0034;
        v0 = 65;
        if (v1 < v0) goto L_003a;
        v0 = 70;
        if (v1 > v0) goto L_003a;
        v0 = 1;
        goto L_003c;
        v0 = 0;
        return v0;
    }

    private static boolean isHexBoundary(java.lang.String p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        if (v4 <= 0) goto L_0028;
        v1 = v4 + -1;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v3, v1);
        v1 = result;
        // static: com.hihidev.dev.GameProtocolEngine.isHex -> boolean
        result = com.hihidev.dev.GameProtocolEngine.isHex(v1);
        v1 = result;
        if (v1 == null) goto L_0028;
        return v0;
        v1 = v4 + 32;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v2 = result;
        if (v1 >= v2) goto L_004c;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v3, v1);
        v2 = result;
        // static: com.hihidev.dev.GameProtocolEngine.isHex -> boolean
        result = com.hihidev.dev.GameProtocolEngine.isHex(v2);
        v2 = result;
        if (v2 != null) goto L_004e;
        v0 = 1;
        return v0;
    }

    private static boolean isMocoCommand(int p0, boolean p1) {
        v0 = 323;
        result = noxid.fox.sckit.VMPPBridge.s_IZ_Z(v0, p0, p1); // boolean
        v0 = result;
        return v0;
    }

    private static boolean isPermutation(java.lang.String p0) {
        v6 = p0;
        v0 = 5;
        v1 = new boolean[v0];
        v2 = 0;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v6);
        v3 = result;
        v4 = 1;
        if (v2 >= v3) goto L_004a;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v6, v2);
        v3 = result;
        v3 = v3 + -48;
        if (v3 < 0) goto L_0046;
        if (v3 >= v0) goto L_0046;
        v5 = v0[v1];
        if (v5 == null) goto L_003a;
        goto L_0046;
        v0[v1] = v4;
        v2 = v2 + 1;
        goto L_000c;
        v0 = 0;
        return v0;
        return v4;
    }

    static com.hihidev.dev.UdpSessionParser lambda$decodeForOverlay$1(java.lang.String p0) {
        v1 = p0;
        v0 = new com.hihidev.dev.UdpSessionParser();
        v0 = /* new com.hihidev.dev.UdpSessionParser(); */ com.hihidev.dev.UdpSessionParser.<init>(v0);
        return v0;
    }

    static com.hihidev.dev.UdpSessionParser lambda$processUdp$0(java.lang.String p0) {
        v1 = p0;
        v0 = new com.hihidev.dev.UdpSessionParser();
        v0 = /* new com.hihidev.dev.UdpSessionParser(); */ com.hihidev.dev.UdpSessionParser.<init>(v0);
        return v0;
    }

    private static boolean looksLikeEntityBlock(byte[] p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = 0;
        if (v6 < 0) goto L_0060;
        v1 = v6 + 6;
        v2 = v5.length;
        if (v1 >= v2) goto L_0060;
        v1 = v0[v5];
        v1 = v1 & 255;
        if (v1 == null) goto L_0028;
        goto L_0060;
        v1 = v6 + 1;
        v1 = v0[v5];
        v1 = v1 & 255;
        v2 = v6 + 2;
        v2 = v0[v5];
        v2 = v2 & 255;
        v3 = 2;
        v4 = 1;
        if (v1 < v3) goto L_005e;
        v3 = 65;
        if (v1 >= v3) goto L_005e;
        if (v2 < v4) goto L_005e;
        v3 = 51;
        if (v2 >= v3) goto L_005e;
        v0 = 1;
        return v0;
        return v0;
    }

    private static boolean looksLikeEspPayload(byte[] p0) {
        v7 = p0;
        v0 = 0;
        if (v7 == null) goto L_0092;
        v1 = v7.length;
        v2 = 7;
        if (v1 >= v2) goto L_0016;
        goto L_0092;
        v1 = 0;
        v2 = v1 + 2;
        v3 = v7.length;
        v4 = 1;
        if (v2 < v3) goto L_004e;
        // static: com.hihidev.dev.GameProtocolEngine.looksLikeEntityBlock -> boolean
        result = com.hihidev.dev.GameProtocolEngine.looksLikeEntityBlock(v7, v0);
        v3 = result;
        if (v3 != null) goto L_004a;
        v3 = v0[v7];
        v3 = v3 & 255;
        if (v3 == null) goto L_004c;
        v3 = 2;
        // static: com.hihidev.dev.GameProtocolEngine.looksLikeEntityBlock -> boolean
        result = com.hihidev.dev.GameProtocolEngine.looksLikeEntityBlock(v7, v3);
        v3 = result;
        if (v3 == null) goto L_004c;
        v0 = 1;
        return v0;
        v3 = v0[v7];
        v3 = v3 & 255;
        v5 = 129;
        if (v3 < v5) goto L_0088;
        v5 = 137;
        if (v3 >= v5) goto L_0088;
        v5 = v1 + 1;
        v5 = v0[v7];
        v5 = v5 & 255;
        v6 = 128;
        if (v5 != v6) goto L_0088;
        v5 = v0[v7];
        v5 = v5 & 255;
        if (v5 != v6) goto L_0088;
        return v4;
        v1 = v1 + 1;
        goto L_0018;
        return v0;
    }

    private java.util.List overlayKeys(java.lang.String p0) {
        v7 = this;
        v8 = p0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        // virtual: com.hihidev.dev.GameProtocolEngine.getSessionKey -> byte[]
        result = com.hihidev.dev.GameProtocolEngine.getSessionKey(v7, v8);
        v1 = result;
        if (v1 == null) goto L_0024;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v1);
        v2 = v7.globalKeys; // java.util.ArrayList
        synchronized (v2) {
        v3 = v7.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v3 = v3 + -1;
        if (v3 < 0) goto L_0096;
        v4 = v7.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (byte[]) v0;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v5 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v5);
        v6 = result;
        if (v6 != null) goto L_0076;
        v6 = v4.length;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v4, v6);
        v6 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v6);
        goto L_008e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v5);
        v6 = result;
        v6 = (byte[]) v0;
        // static: java.util.Arrays.equals -> boolean
        result = java.util.Arrays.equals(v6, v4);
        v6 = result;
        if (v6 == null) goto L_0056;
        v3 = v3 + -1;
        goto L_003a;
        } // end synchronized v2
        return v0;
        v3 = exception;
        } // end synchronized v2
        throw v3;
    }

    private void recordMagic(int p0) {
        v3 = this;
        v4 = p0;
        v0 = 100;
        if (v4 < v0) goto L_005a;
        v0 = 110;
        if (v4 < v0) goto L_001c;
        goto L_005a;
        v3.defaultMagic = v4; // int
        v0 = v3.magicBytes; // java.util.ArrayList
        synchronized (v0) {
        v1 = v3.magicBytes; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v2 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v2);
        v1 = result;
        if (v1 != null) goto L_0050;
        v1 = v3.magicBytes; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v2 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        return;
    }

    private byte[] wrapHeader(byte[] p0, int p1, int[] p2) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = p2;
        v0 = v13.length;
        v1 = 8;
        v0 += v1;
        v2 = new byte[v0];
        v3 = 0;
        // virtual: com.hihidev.dev.GameProtocolEngine.nextMagic -> int
        result = com.hihidev.dev.GameProtocolEngine.nextMagic(v12);
        v4 = result;
        v4 = (byte) v4;
        v5 = 0;
        v0[v2] = v4;
        v4 = 2;
        v6 = v15.length;
        v7 = 0;
        v8 = 1;
        if (v7 >= v6) goto L_00c4;
        v9 = v0[v15];
        v10 = v4;
        if (v9 == null) goto L_00b0;
        if (v9 != v8) goto L_0068;
        v8 = v4 + 1;
        v11 = v14 ^ 202;
        v11 = (byte) v11;
        v0[v2] = v11;
        v10 = v4 + 2;
        v11 = v14 ^ 3;
        v11 = (byte) v11;
        v0[v2] = v11;
        goto L_00ba;
        v8 = 3;
        if (v9 != v8) goto L_0080;
        v10 = v4 + 1;
        v8 = v14 ^ 1;
        v8 = (byte) v8;
        v0[v2] = v8;
        goto L_00ba;
        v8 = 4;
        if (v9 != v8) goto L_00ba;
        v8 = v4 + 1;
        v11 = v13.length;
        v11 = v11 & 255;
        v11 ^= v14;
        v11 = (byte) v11;
        v0[v2] = v11;
        v10 = v4 + 2;
        v11 = v13.length;
        v11 >>>= v1;
        v11 = v11 & 255;
        v11 ^= v14;
        v11 = (byte) v11;
        v0[v2] = v11;
        goto L_00ba;
        v10 = v4 + 1;
        v8 = (byte) v14;
        v0[v2] = v8;
        v4 = v10;
        v7 = v7 + 1;
        goto L_0034;
        v6 = v13.length;
        java.lang.System.arraycopy(v13, v5, v2, v1, v6);
        // static: com.hihidev.dev.MocoMarkManager.crcTable -> byte[]
        result = com.hihidev.dev.MocoMarkManager.crcTable();
        v1 = result;
        v5 = 2;
        if (v5 >= v0) goto L_00fc;
        v6 = v3 << 1;
        v7 = v0[v2];
        v7 = v7 & 255;
        v6 ^= v7;
        v6 = v6 & 255;
        v6 = v0[v1];
        v3 = v6 & 255;
        v5 = v5 + 1;
        goto L_00d6;
        v5 = (byte) v3;
        v0[v2] = v5;
        return v2;
    }

    public void method_44054() {
        v5 = this;
        v6 = v11;
        if (v6 == null) goto L_00a4;
        v0 = v6.length;
        v1 = 16;
        if (v0 >= v1) goto L_001a;
        goto L_00a4;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v6, v1);
        v0 = result;
        v1 = v5.globalKeys; // java.util.ArrayList
        synchronized (v1) {
        v2 = v5.globalKeys; // java.util.ArrayList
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
        v3 = v5.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v0);
        v3 = v5.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v4 = 32;
        if (v3 <= v4) goto L_0086;
        v3 = v5.globalKeys; // java.util.ArrayList
        v4 = 0;
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v3, v4);
        v3 = "09Team";
        v4 = "Đã phát hiện khóa phiên từ lưu";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v4);
        } // end synchronized v1
        return;
        v2 = exception;
        } // end synchronized v1
        throw v2;
        return;
    }

    public void method_44055() {
        v0 = 324;
        result = noxid.fox.sckit.VMPPBridge.i_LLZ_L(v0, this, v2, v3, v4); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    public void method_44056() {
        v6 = this;
        v7 = v12;
        v0 = v6.sessions; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v0, v7);
        v0 = result;
        v0 = (com.hihidev.dev.UdpSessionParser) v0;
        if (v0 == null) goto L_0030;
        v1 = v0.xorKey; // int
        // virtual: com.hihidev.dev.UdpSessionParser.keyForXor -> byte[]
        result = com.hihidev.dev.UdpSessionParser.keyForXor(v0, v1);
        v1 = result;
        v2 = v1;
        if (v1 == null) goto L_0030;
        return v2;
        v1 = v6.globalKeys; // java.util.ArrayList
        synchronized (v1) {
        if (v0 == null) goto L_008e;
        v2 = v0.xorKey; // int
        if (v2 < 0) goto L_008e;
        v2 = v6.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v2 = v2 + -1;
        if (v2 < 0) goto L_008e;
        v3 = v6.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (byte[]) v0;
        v4 = 0;
        v4 = v0[v3];
        v4 = v4 & 255;
        v5 = v0.xorKey; // int
        if (v4 != v5) goto L_0086;
        v4 = v3.length;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v3, v4);
        v4 = result;
        } // end synchronized v1
        return v4;
        v2 = v2 + -1;
        goto L_0052;
        v2 = v6.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v2);
        v2 = result;
        if (v2 == null) goto L_00a4;
        v2 = 0;
        goto L_00c2;
        v2 = v6.globalKeys; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v3 = result;
        v3 = v3 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v3);
        v3 = result;
        v3 = (byte[]) v0;
        v2 = v3;
        } // end synchronized v1
        return v2;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

    public void method_44057() {
        v2 = this;
        v3 = v8;
        v0 = v2.sessions; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v0, v3);
        v0 = result;
        v0 = (com.hihidev.dev.UdpSessionParser) v0;
        if (v0 != null) goto L_0020;
        v1 = -1;
        return v1;
        v1 = v0.xorKey; // int
        return v1;
    }

    public void method_44059() {
        v1 = this;
        v0 = v1.learnedOrder; // int[]
        if (v0 == null) goto L_0012;
        v0 = 1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

    public void method_44063() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = 0;
        if (v6 == null) goto L_0016;
        v1 = 0;
        return v1;
        v1 = v4.lastCommands; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v1, v5);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        if (v1 == null) goto L_004c;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v2 = result;
        v3 = 2001;
        if (v2 == v3) goto L_004a;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v2 = result;
        v3 = 2012;
        if (v2 != v3) goto L_004c;
        v0 = 1;
        if (v0 == null) goto L_005e;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v2 = result;
        com.hihidev.dev.FreezeController.observePoseCommand(v5, v2);
        return v0;
    }

    public void method_44070() {
        v4 = this;
        v0 = v4.magicBytes; // java.util.ArrayList
        synchronized (v0) {
        v1 = v4.magicBytes; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_0022;
        v1 = v4.defaultMagic; // int
        } // end synchronized v0
        return v1;
        v1 = v4.magicBytes; // java.util.ArrayList
        v2 = v4.magicIndex; // int
        v3 = v2 + 1;
        v4.magicIndex = v3; // int
        v3 = v4.magicBytes; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v3 = v2 % v3;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v3);
        v3 = result;
        v3 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v3 = result;
        } // end synchronized v0
        return v3;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     void method_44072() {
        v1 = this;
        v2 = v7;
        v0 = v1.sessions; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v0, v2);
        v0 = result;
        v0 = (com.hihidev.dev.UdpSessionParser) v0;
        return v0;
    }

    public void method_44073() {
        v0 = 338;
        noxid.fox.sckit.VMPPBridge.i_LLZ_V(v0, this, v2, v3, v4);
        return;
    }

    public void method_44075() {
        v3 = this;
        v0 = v3.sessions; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        com.hihidev.dev.PoseFreezeEngine.reset();
        v0 = v3.lastCommands; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        v0 = v3.lastHeaderMiss; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        v0 = v3.magicBytes; // java.util.ArrayList
        synchronized (v0) {
        v1 = v3.magicBytes; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        } // end synchronized v0
        v0 = 0;
        v3.magicIndex = v0; // int
        v1 = v3.globalKeys; // java.util.ArrayList
        synchronized (v1) {
        v2 = v3.globalKeys; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        } // end synchronized v1
        v0 = new byte[v0];
        v3.tcpHistory = v0; // byte[]
        v0 = 0;
        v3.learnedOrder = v0; // int[]
        v0 = 0L;
        v3.lastEspDecryptLog = v0; // long
        return;
        v0 = exception;
        } // end synchronized v1
        throw v0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void method_44076() {
        v1 = this;
        v2 = v7;
        v0 = -1;
        com.hihidev.dev.GameProtocolEngine.scanTcp(v1, v2, v0);
        return;
    }

    public void method_44077() {
        v0 = 343;
        noxid.fox.sckit.VMPPBridge.i_LI_V(v0, this, v2, v3);
        return;
    }

    public void method_44078() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        v0 = v8.sessions; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v0, v9);
        v0 = result;
        v0 = (com.hihidev.dev.UdpSessionParser) v0;
        if (v0 != null) goto L_002a;
        v1 = 0;
        goto L_0032;
        // virtual: com.hihidev.dev.UdpSessionParser.headerOrder -> int[]
        result = com.hihidev.dev.UdpSessionParser.headerOrder(v0);
        v1 = result;
        v2 = 4;
        if (v1 != null) goto L_0044;
        v3 = new int[v2];
        // fill-array-data v3
        v1 = v3;
        v3 = v1.length;
        v4 = 5;
        if (v3 != v4) goto L_0076;
        v2 = new int[v2];
        v3 = 0;
        v4 = v1.length;
        v5 = 0;
        if (v5 >= v4) goto L_0074;
        v6 = v0[v1];
        v7 = 2;
        if (v6 == v7) goto L_006c;
        v0[v2] = v6;
        v3 = v3 + 1;
        v5 = v5 + 1;
        goto L_0056;
        v1 = v2;
        // direct: com.hihidev.dev.GameProtocolEngine.wrapHeader -> byte[]
        result = com.hihidev.dev.GameProtocolEngine.wrapHeader(v8, v10, v11, v1);
        v2 = result;
        return v2;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void method_44079() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 4;
        v0 = new int[v0];
        // fill-array-data v0
        // direct: com.hihidev.dev.GameProtocolEngine.wrapHeader -> byte[]
        result = com.hihidev.dev.GameProtocolEngine.wrapHeader(v1, v2, v3, v0);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

}
