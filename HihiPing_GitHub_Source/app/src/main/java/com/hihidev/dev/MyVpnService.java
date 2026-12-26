package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/MyVpnService;
public class MyVpnService extends android.net.VpnService implements java.lang.Runnable {

    // --- Static Fields ---
    public static java.lang.String ACTION_FREEZE;
    public static java.lang.String ACTION_GHOST;
    public static java.lang.String ACTION_START;
    public static java.lang.String ACTION_STATUS;
    public static java.lang.String ACTION_STOP;
    public static java.lang.String ACT_JITTER;
    public static java.lang.String ACT_SET_AUTO_POS;
    public static java.lang.String ACT_TELE_SETPOS;
    private static final int AUTO_FREEZE_BURST_THRESHOLD;
    private static final int AUTO_FREEZE_MIN_SIZE;
    private static final long AUTO_FREEZE_WINDOW_MS;
    public static java.lang.String A_F1;
    public static java.lang.String A_G1;
    public static java.lang.String A_S0;
    public static java.lang.String A_S1;
    public static java.lang.String A_SE;
    public static java.lang.String A_ST;
    public static java.lang.String A_SX;
    public static java.lang.String A_TK;
    public static java.lang.String BC_SYNC;
    private static final int[] BLOCKED_PORTS;
    public static java.lang.String BROADCAST_POS;
    private static final int BUF_SIZE;
    private static final int HEARTBEAT_PACKET_SIZE;
    private static final int IPV4_HEADER_MIN;
    private static final int TCP_MSS;
    static final int TELE_BUF_MAX;
    private static final int UDP_PAYLOAD_MAX_HARD;
    private static final int UDP_PAYLOAD_MIN_HARD;
    private static java.lang.String VPN_CHANNEL_ID;
    private static final int VPN_NOTIFICATION_ID;
    private static final int[] _RBUF_POOL;
    private static final int[] _SBUF_POOL;
    private static final java.lang.String[] _SESS_NAMES;
    private static final int[] _SO_TIMEOUT_POOL;
    public static boolean isVpnRunning;
    public static volatile com.hihidev.dev.MyVpnService sInstance;

    // --- Instance Fields ---
    private final int PAYLOAD_INTERVAL_MS;
    private final int PAYLOAD_PACKET_SIZE;
    private final int RTT_JITTER_MAX;
    private final int RTT_JITTER_MIN;
    volatile int _burstMax;
    final java.util.ArrayList _burstPackets;
    volatile int _cachedRbuf;
    volatile int _cachedSbuf;
    final java.util.concurrent.ConcurrentLinkedQueue _freezeBuf;
    final java.util.concurrent.ConcurrentLinkedQueue _freezeOutBuf;
    volatile int _knownSrvIp1;
    volatile int _knownSrvIp2;
    volatile int _knownSrvIp3;
    volatile long _lastPosBroadcast;
    volatile com.hihidev.dev.MyVpnService$_TP _latestClientMovePacket;
    volatile int _sessNameIdx;
    volatile int _soTimeoutIdx;
    volatile int _sportBase;
    volatile int _sportRotateCnt;
    volatile int _sportRotateThresh;
    volatile com.hihidev.dev.MyVpnService$_TP _teleAnchorPacket;
    final java.util.concurrent.ConcurrentLinkedQueue _teleBuf;
    volatile boolean _teleInfinityActive;
    volatile long _teleLastEnd;
    volatile long _teleStartTime;
    volatile boolean a4;
    volatile boolean active;
    final java.util.concurrent.atomic.AtomicLong bi;
    final java.util.concurrent.ConcurrentHashMap blockedIpMap;
    final java.util.concurrent.atomic.AtomicLong bo;
    final java.util.concurrent.atomic.AtomicLong drop;
    volatile boolean forceBlockOriginalPos;
    volatile boolean freeze;
    volatile int freezeMode;
    volatile boolean ghost;
    volatile int ghostMode;
    volatile boolean hasTeleDest;
     java.util.concurrent.ExecutorService icmpExecutor;
    volatile boolean jitterInfinity;
    volatile boolean jitterMode;
    volatile int lastGhostDropTime;
    volatile long lastMatchPacketTime;
    volatile int lastSrvDp;
    volatile int lastSrvIp;
    volatile int lastSrvSp;
    volatile long lastStatMaintenance;
    final java.util.concurrent.ConcurrentHashMap map;
    volatile long myPosLastUpdate;
    private volatile boolean payloadActive;
    private java.lang.Thread payloadThread;
     java.lang.String pkg;
     java.util.concurrent.ExecutorService pool;
    volatile int posBlockCounter;
    volatile boolean postTelePatchActive;
    final java.util.Random rng;
    private volatile boolean rttJitterEnabled;
    volatile boolean run;
    final java.util.concurrent.atomic.AtomicLong sent;
     java.util.concurrent.ExecutorService tcpExecutor;
    final java.util.concurrent.ConcurrentHashMap tcpSessionMap;
    volatile boolean teleActiveMode;
    volatile boolean teleFinished;
    volatile int teleMode;
    volatile boolean teleSmoothInfinity;
     java.lang.Thread th;
    volatile int tip;
     android.os.ParcelFileDescriptor tun;
    volatile java.nio.channels.FileChannel tunOutChannel;
    volatile long unfreeze;
    volatile boolean userStopped;

    static {
        v0 = "com.hihidev.dev.md.f1";
        com.hihidev.dev.MyVpnService.ACTION_FREEZE = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.g1";
        com.hihidev.dev.MyVpnService.ACTION_GHOST = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.s1";
        com.hihidev.dev.MyVpnService.ACTION_START = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.st";
        com.hihidev.dev.MyVpnService.ACTION_STATUS = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.sx";
        com.hihidev.dev.MyVpnService.ACTION_STOP = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.jt";
        com.hihidev.dev.MyVpnService.ACT_JITTER = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.ap";
        com.hihidev.dev.MyVpnService.ACT_SET_AUTO_POS = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.tp";
        com.hihidev.dev.MyVpnService.ACT_TELE_SETPOS = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.f1";
        com.hihidev.dev.MyVpnService.A_F1 = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.g1";
        com.hihidev.dev.MyVpnService.A_G1 = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.s0";
        com.hihidev.dev.MyVpnService.A_S0 = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.s1";
        com.hihidev.dev.MyVpnService.A_S1 = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.se";
        com.hihidev.dev.MyVpnService.A_SE = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.st";
        com.hihidev.dev.MyVpnService.A_ST = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.sx";
        com.hihidev.dev.MyVpnService.A_SX = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.tk";
        com.hihidev.dev.MyVpnService.A_TK = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.SYNC";
        com.hihidev.dev.MyVpnService.BC_SYNC = v0; // static java.lang.String
        v0 = "com.hihidev.dev.md.POS";
        com.hihidev.dev.MyVpnService.BROADCAST_POS = v0; // static java.lang.String
        v0 = "vpn_ch";
        com.hihidev.dev.MyVpnService.VPN_CHANNEL_ID = v0; // static java.lang.String
        v0 = 3;
        v1 = new int[v0];
        // fill-array-data v1
        com.hihidev.dev.MyVpnService._RBUF_POOL = v1; // static int[]
        v1 = new int[v0];
        // fill-array-data v1
        com.hihidev.dev.MyVpnService._SBUF_POOL = v1; // static int[]
        v1 = "VPN-C1";
        v2 = "VPN-C2";
        // filled-new-array java.lang.String[](v1, v2)
        v1 = result;
        com.hihidev.dev.MyVpnService._SESS_NAMES = v1; // static java.lang.String[]
        v0 = new int[v0];
        // fill-array-data v0
        com.hihidev.dev.MyVpnService._SO_TIMEOUT_POOL = v0; // static int[]
        v0 = 0;
        com.hihidev.dev.MyVpnService.isVpnRunning = v0; // static boolean
        v0 = new int[v0];
        com.hihidev.dev.MyVpnService.BLOCKED_PORTS = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        // op_0x40
        v0 = -v0;
        v0 = v0;
        v0 = v0;
        v0 = (v0 instanceof byte) ? 1 : 0;
        // op_0x40
        v0 = -v0;
        v0 = v0;
        v0 = v10000;
        v58 = v0 << v0;
        v14 = (v4 instanceof byte) ? 1 : 0;
    }

    public void MyVpnService() {
        v7 = this;
        v7 = /* new android.net.VpnService(); */ android.net.VpnService.<init>(v7);
        v0 = 0L;
        v7.lastStatMaintenance = v0; // long
        v7.lastMatchPacketTime = v0; // long
        v2 = 1.1754943508222875e-38f; // 0x00800000
        v7._cachedRbuf = v2; // int
        v2 = 5.877471754111438e-39f; // 0x00400000
        v7._cachedSbuf = v2; // int
        v2 = 100;
        v7._burstMax = v2; // int
        v2 = 0;
        v7._sportRotateCnt = v2; // int
        v3 = 200;
        v7._sportRotateThresh = v3; // int
        v4 = 1024;
        v7._sportBase = v4; // int
        v7._sessNameIdx = v2; // int
        v7._soTimeoutIdx = v2; // int
        v7.active = v2; // boolean
        v7.userStopped = v2; // boolean
        v7.freeze = v2; // boolean
        v7.ghost = v2; // boolean
        v7.a4 = v2; // boolean
        v7.unfreeze = v0; // long
        v7.jitterMode = v2; // boolean
        v7.jitterInfinity = v2; // boolean
        v4 = new java.util.concurrent.ConcurrentHashMap();
        v4 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v4);
        v7.blockedIpMap = v4; // java.util.concurrent.ConcurrentHashMap
        v4 = new java.util.concurrent.ConcurrentLinkedQueue();
        v4 = /* new java.util.concurrent.ConcurrentLinkedQueue(); */ java.util.concurrent.ConcurrentLinkedQueue.<init>(v4);
        v7._teleBuf = v4; // java.util.concurrent.ConcurrentLinkedQueue
        v4 = new java.util.concurrent.ConcurrentLinkedQueue();
        v4 = /* new java.util.concurrent.ConcurrentLinkedQueue(); */ java.util.concurrent.ConcurrentLinkedQueue.<init>(v4);
        v7._freezeBuf = v4; // java.util.concurrent.ConcurrentLinkedQueue
        v4 = new java.util.concurrent.ConcurrentLinkedQueue();
        v4 = /* new java.util.concurrent.ConcurrentLinkedQueue(); */ java.util.concurrent.ConcurrentLinkedQueue.<init>(v4);
        v7._freezeOutBuf = v4; // java.util.concurrent.ConcurrentLinkedQueue
        v7._teleInfinityActive = v2; // boolean
        v7._teleLastEnd = v0; // long
        v7._teleStartTime = v0; // long
        v4 = 9;
        v7.teleMode = v4; // int
        v7.freezeMode = v2; // int
        v7.ghostMode = v2; // int
        v4 = 1;
        v7.teleSmoothInfinity = v4; // boolean
        v7.postTelePatchActive = v2; // boolean
        v7.myPosLastUpdate = v0; // long
        v7._lastPosBroadcast = v0; // long
        v7.lastSrvIp = v2; // int
        v7.lastSrvSp = v2; // int
        v7.lastSrvDp = v2; // int
        v7.hasTeleDest = v2; // boolean
        v0 = 0;
        v7._teleAnchorPacket = v0; // com.hihidev.dev.MyVpnService$_TP
        v7._latestClientMovePacket = v0; // com.hihidev.dev.MyVpnService$_TP
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v7._burstPackets = v1; // java.util.ArrayList
        v7.teleFinished = v2; // boolean
        v7.forceBlockOriginalPos = v2; // boolean
        v7.teleActiveMode = v2; // boolean
        v7.posBlockCounter = v2; // int
        v1 = new java.util.concurrent.ConcurrentHashMap();
        v1 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v1);
        v7.tcpSessionMap = v1; // java.util.concurrent.ConcurrentHashMap
        v7._knownSrvIp1 = v2; // int
        v7._knownSrvIp2 = v2; // int
        v7._knownSrvIp3 = v2; // int
        v7.run = v2; // boolean
        v1 = "";
        v7.pkg = v1; // java.lang.String
        // static: java.util.concurrent.Executors.newCachedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newCachedThreadPool();
        v1 = result;
        v7.pool = v1; // java.util.concurrent.ExecutorService
        v1 = new java.util.concurrent.ConcurrentHashMap();
        v1 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v1);
        v7.map = v1; // java.util.concurrent.ConcurrentHashMap
        v7.lastGhostDropTime = v2; // int
        v7.rttJitterEnabled = v4; // boolean
        v7.RTT_JITTER_MIN = v4; // int
        v1 = 4;
        v7.RTT_JITTER_MAX = v1; // int
        v7.payloadActive = v2; // boolean
        v7.payloadThread = v0; // java.lang.Thread
        v0 = 4000;
        v7.PAYLOAD_INTERVAL_MS = v0; // int
        v0 = 16;
        v7.PAYLOAD_PACKET_SIZE = v0; // int
        v0 = new java.util.Random();
        v0 = /* new java.util.Random(); */ java.util.Random.<init>(v0);
        v7.rng = v0; // java.util.Random
        v4 = new java.util.concurrent.atomic.AtomicLong();
        v4 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v4);
        v7.bi = v4; // java.util.concurrent.atomic.AtomicLong
        v4 = new java.util.concurrent.atomic.AtomicLong();
        v4 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v4);
        v7.bo = v4; // java.util.concurrent.atomic.AtomicLong
        v4 = new java.util.concurrent.atomic.AtomicLong();
        v4 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v4);
        v7.sent = v4; // java.util.concurrent.atomic.AtomicLong
        v4 = new java.util.concurrent.atomic.AtomicLong();
        v4 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v4);
        v7.drop = v4; // java.util.concurrent.atomic.AtomicLong
        v4 = 10;
        v5 = 8;
        v6 = 2;
        // static: com.hihidev.dev.MyVpnService.ip -> int
        result = com.hihidev.dev.MyVpnService.ip(v4, v5, v2, v6);
        v2 = result;
        v7.tip = v2; // int
        v2 = 300;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v0, v2);
        v2 = result;
        v2 += v3;
        v7._sportRotateThresh = v2; // int
        v2 = 50000;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v0, v2);
        v0 = result;
        v0 = v0 + 10000;
        v7._sportBase = v0; // int
        // static: java.util.concurrent.Executors.newCachedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newCachedThreadPool();
        v0 = result;
        v7.tcpExecutor = v0; // java.util.concurrent.ExecutorService
        // static: java.util.concurrent.Executors.newFixedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newFixedThreadPool(v1);
        v0 = result;
        v7.icmpExecutor = v0; // java.util.concurrent.ExecutorService
        com.hihidev.dev.MyVpnService.initAntiBanIps(v7);
        return;
    }

    static void access$000(com.hihidev.dev.MyVpnService p0, com.hihidev.dev.MyVpnService$TcpSession p1, long p2, java.nio.channels.FileChannel p3) {
        v0 = p0;
        v1 = p1;
        v2 = v0;
        v4 = p3;
        com.hihidev.dev.MyVpnService.startTcpHandler(v0, v1, v2, v3, v4);
        return;
    }

    static boolean access$100(com.hihidev.dev.MyVpnService p0, byte[] p1, int p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        // direct: com.hihidev.dev.MyVpnService.isMovementPacket -> boolean
        result = com.hihidev.dev.MyVpnService.isMovementPacket(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    static void access$200(com.hihidev.dev.MyVpnService p0, byte[] p1, int p2, int p3, int p4) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        v4 = p4;
        com.hihidev.dev.MyVpnService.sendGhostPacket(v0, v1, v2, v3, v4);
        return;
    }

    static byte[] access$300(com.hihidev.dev.MyVpnService p0, byte[] p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // direct: com.hihidev.dev.MyVpnService.filterCleanByte -> byte[]
        result = com.hihidev.dev.MyVpnService.filterCleanByte(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public static byte[] decryptTeaCipher(byte[] p0, byte[] p1) {
        v1 = p0;
        v2 = p1;
        // static: com.hihidev.dev.TeaCipher.decryptCbc -> byte[]
        result = com.hihidev.dev.TeaCipher.decryptCbc(v1, v2);
        v0 = result;
        return v0;
    }

    public static byte[] encryptTeaCipher(byte[] p0, byte[] p1) {
        v1 = p0;
        v2 = p1;
        // static: com.hihidev.dev.TeaCipher.encryptCbc -> byte[]
        result = com.hihidev.dev.TeaCipher.encryptCbc(v1, v2);
        v0 = result;
        return v0;
    }

    private byte[] filterCleanByte(byte[] p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        if (v4 == null) goto L_009c;
        if (v5 > 0) goto L_0018;
        goto L_009c;
        v0 = 0;
        v1 = v5 + -4;
        if (v0 >= v1) goto L_0098;
        v1 = v0[v4];
        v1 = v1 & 255;
        v2 = 222;
        if (v1 != v2) goto L_008c;
        v1 = v0 + 1;
        v1 = v0[v4];
        v1 = v1 & 255;
        v2 = 173;
        if (v1 != v2) goto L_008c;
        v1 = v0 + 2;
        v1 = v0[v4];
        v1 = v1 & 255;
        v2 = 190;
        if (v1 != v2) goto L_008c;
        v1 = v0 + 3;
        v1 = v0[v4];
        v1 = v1 & 255;
        v2 = 239;
        if (v1 != v2) goto L_008c;
        v1 = 0;
        v0[v4] = v1;
        v2 = v0 + 1;
        v0[v4] = v1;
        v2 = v0 + 2;
        v0[v4] = v1;
        v2 = v0 + 3;
        v0[v4] = v1;
        v0 = v0 + 1;
        goto L_001a;
        v0 = exception;
        return v4;
        return v4;
    }

    private void initAntiBanIps() {
        v1 = this;
        v0 = v1.blockedIpMap; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        return;
    }

    static int ip(int p0, int p1, int p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = v2 << 24;
        v1 = v3 << 16;
        v0 |= v1;
        v1 = v4 << 8;
        v0 |= v1;
        v0 |= v5;
        return v0;
    }

    private boolean isBlockedPort(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    private boolean isGamePort(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        return v0;
    }

    private boolean isMovementPacket(byte[] p0, int p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = v6 + 4;
        v1 = v6 + v7;
        v2 = 0;
        if (v0 < v1) goto L_0020;
        return v2;
        v1 = v0[v5];
        v1 = v1 & 255;
        v3 = 15;
        if (v1 > v3) goto L_0032;
        v2 = 1;
        return v2;
    }

    public static boolean isServiceRunning() {
        v0 = com.hihidev.dev.MyVpnService.isVpnRunning; // static boolean
        return v0;
    }

    private boolean isWhitelistedIp(int p0) {
        v3 = this;
        v4 = p0;
        v0 = 1737804288;
        v1 = -256;
        v2 = v4 & v1;
        if (v2 != v0) goto L_0020;
        v2 = 1;
        goto L_0022;
        v2 = 0;
        return v2;
    }

    private boolean nativeAllowsServiceAction(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = 1;
        if (v3 == null) goto L_0086;
        v1 = "com.hihidev.dev.md.sx";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v3);
        v1 = result;
        if (v1 != null) goto L_0086;
        v1 = "com.hihidev.dev.md.s0";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v3);
        v1 = result;
        if (v1 != null) goto L_0086;
        v1 = "com.hihidev.dev.md.st";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v3);
        v1 = result;
        if (v1 != null) goto L_0086;
        v1 = "com.hihidev.dev.md.se";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v3);
        v1 = result;
        if (v1 == null) goto L_005a;
        goto L_0086;
        // static: com.hihidev.dev.security.SessionManager.get -> com.hihidev.dev.security.SessionManager
        result = com.hihidev.dev.security.SessionManager.get();
        v1 = result;
        // virtual: com.hihidev.dev.security.SessionManager.isValid -> boolean
        result = com.hihidev.dev.security.SessionManager.isValid(v1);
        v1 = result;
        if (v1 != null) goto L_0080;
        // static: com.hihidev.dev.security.KimQuynh.checkLogin -> boolean
        result = com.hihidev.dev.security.KimQuynh.checkLogin(v2);
        v1 = result;
        if (v1 == null) goto L_007e;
        goto L_0080;
        v0 = 0;
        return v0;
        v1 = exception;
        return v0;
        return v0;
    }

    private byte randomTTL() {
        v2 = this;
        v0 = v2.rng; // java.util.Random
        v1 = 37;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v0, v1);
        v0 = result;
        v0 = v0 + 52;
        v0 = (byte) v0;
        return v0;
    }

    static int ri(byte[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v0[v2];
        v0 = v0 & 255;
        v0 = v0 << 24;
        v1 = v3 + 1;
        v1 = v0[v2];
        v1 = v1 & 255;
        v1 = v1 << 16;
        v0 |= v1;
        v1 = v3 + 2;
        v1 = v0[v2];
        v1 = v1 & 255;
        v1 = v1 << 8;
        v0 |= v1;
        v1 = v3 + 3;
        v1 = v0[v2];
        v1 = v1 & 255;
        v0 |= v1;
        return v0;
    }

    static int rs(byte[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v0[v2];
        v0 = v0 & 255;
        v0 = v0 << 8;
        v1 = v3 + 1;
        v1 = v0[v2];
        v1 = v1 & 255;
        v0 |= v1;
        return v0;
    }

    private void sendGhostPacket(byte[] p0, int p1, int p2, int p3) {
        v0 = 957;
        noxid.fox.sckit.VMPPBridge.i_LIII_V(v0, this, p0, p1, p2, p3);
        return;
    }

    private void startPayloadThread() {
        v1 = this;
        v0 = 0;
        v1.payloadActive = v0; // boolean
        return;
    }

    private void startTcpHandler(com.hihidev.dev.MyVpnService$TcpSession p0, long p1, java.nio.channels.FileChannel p2) {
        v0 = 958;
        noxid.fox.sckit.VMPPBridge.i_LJL_V(v0, this, p0, p1, v4, p2);
        return;
    }

    private void stopPayloadThread() {
        v1 = this;
        v0 = 0;
        v1.payloadActive = v0; // boolean
        v0 = v1.payloadThread; // java.lang.Thread
        if (v0 == null) goto L_001e;
        java.lang.Thread.interrupt(v0);
        v0 = 0;
        v1.payloadThread = v0; // java.lang.Thread
        return;
    }

    static byte[] tb(int p0) {
        v3 = p0;
        v0 = 4;
        v0 = new byte[v0];
        v1 = v3 >> 24;
        v1 = (byte) v1;
        v2 = 0;
        v0[v0] = v1;
        v1 = v3 >> 16;
        v1 = (byte) v1;
        v2 = 1;
        v0[v0] = v1;
        v1 = v3 >> 8;
        v1 = (byte) v1;
        v2 = 2;
        v0[v0] = v1;
        v1 = (byte) v3;
        v2 = 3;
        v0[v0] = v1;
        return v0;
    }

     void method_45659() {
        v0 = 961;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

     void method_45660() {
        v0 = 962;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

     void method_45661() {
        v0 = 968;
        noxid.fox.sckit.VMPPBridge.i_IZ_V(v0, this, v2, v3);
        return;
    }

     void method_45662() {
        v1 = this;
        v2 = v7;
        v0 = v1.teleSmoothInfinity; // boolean
        com.hihidev.dev.MyVpnService._doTele(v1, v2, v0);
        return;
    }

     void method_45663() {
        v0 = 971;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

     void method_45664() {
        v4 = this;
        v0 = v4._teleBuf; // java.util.concurrent.ConcurrentLinkedQueue
        // virtual: java.util.concurrent.ConcurrentLinkedQueue.isEmpty -> boolean
        result = java.util.concurrent.ConcurrentLinkedQueue.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 0;
        v4.jitterInfinity = v0; // boolean
        return;
        v0 = new java.util.ArrayList();
        v1 = v4._teleBuf; // java.util.concurrent.ConcurrentLinkedQueue
        v0 = /* new java.util.ArrayList(v1); */ java.util.ArrayList.<init>(v0, v1);
        v1 = v4._teleBuf; // java.util.concurrent.ConcurrentLinkedQueue
        java.util.concurrent.ConcurrentLinkedQueue.clear(v1);
        v1 = new java.lang.Thread();
        v2 = new com.hihidev.dev.MyVpnService$6();
        v2 = /* new com.hihidev.dev.MyVpnService$6(v4, v0); */ com.hihidev.dev.MyVpnService$6.<init>(v2, v4, v0);
        v3 = "JitterInfinity";
        v1 = /* new java.lang.Thread(v2, v3); */ java.lang.Thread.<init>(v1, v2, v3);
        java.lang.Thread.start(v1);
        return;
    }

     void method_45665() {
        v6 = this;
        v7 = v12;
        v0 = v6._latestClientMovePacket; // com.hihidev.dev.MyVpnService$_TP
        v1 = new java.util.ArrayList();
        v2 = v6._teleBuf; // java.util.concurrent.ConcurrentLinkedQueue
        v1 = /* new java.util.ArrayList(v2); */ java.util.ArrayList.<init>(v1, v2);
        v2 = v6._teleBuf; // java.util.concurrent.ConcurrentLinkedQueue
        java.util.concurrent.ConcurrentLinkedQueue.clear(v2);
        v2 = 1;
        v6._teleInfinityActive = v2; // boolean
        v2 = v6;
        v3 = new java.lang.Thread();
        v4 = new com.hihidev.dev.MyVpnService$8();
        v4 = /* new com.hihidev.dev.MyVpnService$8(v6, v0, v2, v1); */ com.hihidev.dev.MyVpnService$8.<init>(v4, v6, v0, v2, v1);
        v5 = "TeleInfinity";
        v3 = /* new java.lang.Thread(v4, v5); */ java.lang.Thread.<init>(v3, v4, v5);
        java.lang.Thread.start(v3);
        return;
    }

     void method_45670() {
        v6 = this;
        v0 = 1.1754943508222875e-38f; // 0x00800000
        v6._cachedRbuf = v0; // int
        v0 = 5.877471754111438e-39f; // 0x00400000
        v6._cachedSbuf = v0; // int
        v0 = 64;
        v6._burstMax = v0; // int
        v0 = "cfg";
        v1 = 0;
        // virtual: com.hihidev.dev.MyVpnService.getSharedPreferences -> android.content.SharedPreferences
        result = com.hihidev.dev.MyVpnService.getSharedPreferences(v6, v0, v1);
        v0 = result;
        v2 = "rtt_jitter";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        v6.rttJitterEnabled = v1; // boolean
        // static: com.hihidev.dev.EspSettings.isAimLagEnabled -> boolean
        result = com.hihidev.dev.EspSettings.isAimLagEnabled(v6);
        v1 = result;
        // static: com.hihidev.dev.EspSettings.isAutoFreeze -> boolean
        result = com.hihidev.dev.EspSettings.isAutoFreeze(v6);
        v2 = result;
        // static: com.hihidev.dev.EspSettings.isScopeFreeze -> boolean
        result = com.hihidev.dev.EspSettings.isScopeFreeze(v6);
        v3 = result;
        // static: com.hihidev.dev.EspSettings.isMagnetEnabled -> boolean
        result = com.hihidev.dev.EspSettings.isMagnetEnabled(v6);
        v4 = result;
        com.hihidev.dev.FreezeController.setAimLag(v1);
        com.hihidev.dev.FreezeController.setAutoFreeze(v2);
        com.hihidev.dev.FreezeController.setScopeFreeze(v3);
        com.hihidev.dev.NetworkFeatures.setMagnet(v4);
        v5 = "aim_lag";
        com.hihidev.dev.NativeBridge.applyFeatureSafe(v5, v1);
        v5 = "auto_freeze";
        com.hihidev.dev.NativeBridge.applyFeatureSafe(v5, v2);
        v5 = "scope_freeze";
        com.hihidev.dev.NativeBridge.applyFeatureSafe(v5, v3);
        v5 = "magnet";
        com.hihidev.dev.NativeBridge.applyFeatureSafe(v5, v4);
        v5 = v6.payloadActive; // boolean
        if (v5 != null) goto L_00bc;
        v5 = v6.run; // boolean
        if (v5 == null) goto L_00bc;
        com.hihidev.dev.MyVpnService.startPayloadThread(v6);
        return;
    }

     void method_45671() {
        v0 = 978;
        noxid.fox.sckit.VMPPBridge.i_FFF_V(v0, this, v2, v3, v4);
        return;
    }

     void method_45672() {
        v7 = this;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v0 = result;
        v2 = v7._lastPosBroadcast; // long
        v2 = v0 - v2;
        v4 = 33L;
        v6 = cmp-long(v2, v4);
        if (v6 >= 0) goto L_0022;
        return;
        v7._lastPosBroadcast = v0; // long
        return;
    }

     void method_45673() {
        v11 = this;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        v0 = v13 + 20;
        v1 = new byte[v0];
        v2 = 69;
        v3 = 0;
        v0[v1] = v2;
        v2 = 1;
        v0[v1] = v3;
        v4 = v0 >> 8;
        v4 = (byte) v4;
        v5 = 2;
        v0[v1] = v4;
        v4 = 3;
        v5 = v0 & 255;
        v5 = (byte) v5;
        v0[v1] = v5;
        // virtual: com.hihidev.dev.MyVpnService.nextIpId -> int
        result = com.hihidev.dev.MyVpnService.nextIpId(v11);
        v4 = result;
        v5 = 4;
        v6 = v4 >> 8;
        v6 = (byte) v6;
        v0[v1] = v6;
        v5 = 5;
        v6 = v4 & 255;
        v6 = (byte) v6;
        v0[v1] = v6;
        v5 = 6;
        v0[v1] = v3;
        v5 = 7;
        v0[v1] = v3;
        // direct: com.hihidev.dev.MyVpnService.randomTTL -> byte
        result = com.hihidev.dev.MyVpnService.randomTTL(v11);
        v5 = result;
        v6 = 8;
        v0[v1] = v5;
        v5 = 9;
        v0[v1] = v2;
        v2 = 10;
        v0[v1] = v3;
        v5 = 11;
        v0[v1] = v3;
        v7 = 12;
        v8 = v14 >> 24;
        v8 = (byte) v8;
        v0[v1] = v8;
        v7 = 13;
        v8 = v14 >> 16;
        v8 = (byte) v8;
        v0[v1] = v8;
        v7 = 14;
        v8 = v14 >> 8;
        v8 = (byte) v8;
        v0[v1] = v8;
        v7 = 15;
        v8 = (byte) v14;
        v0[v1] = v8;
        v7 = v15 >> 24;
        v7 = (byte) v7;
        v8 = 16;
        v0[v1] = v7;
        v7 = 17;
        v8 = v15 >> 16;
        v8 = (byte) v8;
        v0[v1] = v8;
        v7 = 18;
        v8 = v15 >> 8;
        v8 = (byte) v8;
        v0[v1] = v8;
        v7 = 19;
        v8 = (byte) v15;
        v0[v1] = v8;
        v7 = 20;
        // virtual: com.hihidev.dev.MyVpnService.checksumRfc791 -> short
        result = com.hihidev.dev.MyVpnService.checksumRfc791(v11, v1, v3, v7);
        v8 = result;
        v9 = v8 >> 8;
        v9 = (byte) v9;
        v0[v1] = v9;
        v2 = v8 & 255;
        v2 = (byte) v2;
        v0[v1] = v2;
        java.lang.System.arraycopy(v12, v3, v1, v7, v13);
        v0[v1] = v3;
        v2 = 21;
        v0[v1] = v3;
        v2 = 22;
        v0[v1] = v3;
        v5 = 23;
        v0[v1] = v3;
        v3 = 0;
        v7 = 20;
        v9 = v0 + -1;
        if (v7 >= v9) goto L_0172;
        v9 = v0[v1];
        v9 = v9 & 255;
        v9 <<= v6;
        v10 = v7 + 1;
        v10 = v0[v1];
        v10 = v10 & 255;
        v9 |= v10;
        v3 += v9;
        v7 = v7 + 2;
        goto L_0148;
        v7 = v13 & 1;
        if (v7 == null) goto L_018c;
        v7 = v0 + -1;
        v7 = v0[v1];
        v7 = v7 & 255;
        v6 = v7 << 8;
        v3 += v6;
        v6 = v3 >> 16;
        v7 = 65535;
        if (v6 == null) goto L_01aa;
        v6 = v3 & v7;
        v7 = v3 >> 16;
        v3 = v6 + v7;
        goto L_018c;
        v6 = ~v3;
        v6 &= v7;
        v6 = (short) v6;
        v7 = v6 >> 8;
        v7 = (byte) v7;
        v0[v1] = v7;
        v2 = v6 & 255;
        v2 = (byte) v2;
        v0[v1] = v2;
        return v1;
        v0 = exception;
        v1 = 0;
        return v1;
    }

     void method_45674() {
        v23 = this;
        v24 = v35;
        v25 = v36;
        v26 = v37;
        v11 = v1;
        v13 = v1;
        v6 = v23;
        v7 = v24;
        v8 = v25;
        v9 = v0;
        v11 = v0;
        v0 = 0;
        if (v8 == null) goto L_0038;
        v1 = v8.length;
        goto L_003a;
        v1 = 0;
        v13 = v1;
        v14 = 20;
        v1 = v14 + 20;
        v15 = v1 + v13;
        v5 = new byte[v15];
        v1 = 69;
        v0[v5] = v1;
        v1 = 1;
        v0[v5] = v0;
        v1 = v15 >> 8;
        v1 = (byte) v1;
        v2 = 2;
        v0[v5] = v1;
        v1 = v15 & 255;
        v1 = (byte) v1;
        v2 = 3;
        v0[v5] = v1;
        result = com.hihidev.dev.MyVpnService.nextIpId(v23); // int
        v4 = result;
        v1 = v4 >> 8;
        v1 = (byte) v1;
        v2 = 4;
        v0[v5] = v1;
        v1 = v4 & 255;
        v1 = (byte) v1;
        v3 = 5;
        v0[v5] = v1;
        v1 = 64;
        v3 = 6;
        v0[v5] = v1;
        v1 = 7;
        v0[v5] = v0;
        result = com.hihidev.dev.MyVpnService.randomTTL(v23); // byte
        v1 = result;
        v16 = 8;
        v0[v5] = v1;
        v1 = 9;
        v0[v5] = v3;
        v1 = v7.dstIp; // int
        v3 = 24;
        v1 >>= v3;
        v1 = (byte) v1;
        v17 = 12;
        v0[v5] = v1;
        v1 = v7.dstIp; // int
        v17 = 16;
        v1 = v1 >> 16;
        v1 = (byte) v1;
        v18 = 13;
        v0[v5] = v1;
        v1 = v7.dstIp; // int
        v1 = v1 >> 8;
        v1 = (byte) v1;
        v18 = 14;
        v0[v5] = v1;
        v1 = v7.dstIp; // int
        v1 = (byte) v1;
        v18 = 15;
        v0[v5] = v1;
        v1 = v7.srcIp; // int
        v1 >>= v3;
        v1 = (byte) v1;
        v0[v5] = v1;
        v1 = v7.srcIp; // int
        v1 = v1 >> 16;
        v1 = (byte) v1;
        v18 = 17;
        v0[v5] = v1;
        v1 = v7.srcIp; // int
        v1 = v1 >> 8;
        v1 = (byte) v1;
        v18 = 18;
        v0[v5] = v1;
        v1 = 19;
        v2 = v7.srcIp; // int
        v2 = (byte) v2;
        v0[v5] = v2;
        v1 = 10;
        v0[v5] = v0;
        v2 = 11;
        v0[v5] = v0;
        v3 = 20;
        // virtual: com.hihidev.dev.MyVpnService.checksumRfc791 -> short
        result = com.hihidev.dev.MyVpnService.checksumRfc791(v6, v5, v0, v3);
        v3 = result;
        v0 = v3 >> 8;
        v0 = (byte) v0;
        v0[v5] = v0;
        v0 = v3 & 255;
        v0 = (byte) v0;
        v0[v5] = v0;
        v21 = 20;
        v0 = v7.dstPort; // int
        v0 = v0 >> 8;
        v0 = (byte) v0;
        v0[v5] = v0;
        v0 = v21 + 1;
        v1 = v7.dstPort; // int
        v1 = v1 & 255;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 2;
        v1 = v7.srcPort; // int
        v1 = v1 >> 8;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 3;
        v1 = v7.srcPort; // int
        v1 = v1 & 255;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 4;
        v22 = v3;
        v1 = 24;
        v2 = v9 >> v1;
        v1 = (int) v2;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 5;
        v1 = v9 >> v17;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v5] = v1;
        v0 = v21 + 6;
        v1 = v9 >> v16;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v5] = v1;
        v0 = v21 + 7;
        v1 = (int) v9;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 8;
        v1 = 24;
        v1 = v11 >> v1;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v5] = v1;
        v0 = v21 + 9;
        v1 = v11 >> v17;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v5] = v1;
        v0 = v21 + 10;
        v1 = v11 >> v16;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v5] = v1;
        v0 = v21 + 11;
        v1 = (int) v11;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 12;
        v1 = v14 / 4;
        v2 = 4;
        v1 <<= v2;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 13;
        v1[v5] = v10;
        v0 = 50000;
        v1 = v6.rng; // java.util.Random
        v2 = 15536;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v1, v2);
        v1 = result;
        v3 = v1 + v0;
        v0 = v21 + 14;
        v1 = v3 >> 8;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 15;
        v1 = v3 & 255;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v21 + 16;
        v1 = 0;
        v0[v5] = v1;
        v0 = v21 + 17;
        v0[v5] = v1;
        v0 = v21 + 18;
        v0[v5] = v1;
        v0 = v21 + 19;
        v0[v5] = v1;
        if (v8 == null) goto L_02be;
        v0 = v21 + v14;
        java.lang.System.arraycopy(v8, v1, v5, v0, v13);
        v2 = 20;
        v16 = v14 + v13;
        v1 = v7.dstIp; // int
        v0 = v7.srcIp; // int
        v17 = v0;
        v0 = v23;
        v18 = v1;
        v1 = v5;
        v20 = v3;
        v19 = v22;
        v3 = v16;
        v16 = v4;
        v4 = v18;
        v18 = v5;
        v5 = v17;
        result = com.hihidev.dev.MyVpnService.computeTcpChecksumRfc793(v0, v1, v2, v3, v4, v5); // short
        v0 = result;
        v1 = v21 + 16;
        v2 = v0 >> 8;
        v2 = (byte) v2;
        v0[v18] = v2;
        v1 = v21 + 17;
        v2 = v0 & 255;
        v2 = (byte) v2;
        v0[v18] = v2;
        return v2;
    }

     void method_45675() {
        v23 = this;
        v24 = v33;
        v9 = v1;
        v11 = v1;
        v6 = v23;
        v7 = v24;
        v8 = v0;
        v10 = v0;
        v0 = 13;
        v1 = new byte[v0];
        // fill-array-data v1
        v12 = v1;
        v13 = 12;
        v14 = v13 + 20;
        v15 = v14 + 20;
        v5 = new byte[v15];
        v1 = 69;
        v2 = 0;
        v0[v5] = v1;
        v1 = 1;
        v3 = 16;
        v0[v5] = v3;
        v1 = v15 >> 8;
        v1 = (byte) v1;
        v4 = 2;
        v0[v5] = v1;
        v1 = v15 & 255;
        v1 = (byte) v1;
        v4 = 3;
        v0[v5] = v1;
        result = com.hihidev.dev.MyVpnService.nextIpId(v23); // int
        v4 = result;
        v1 = v4 >> 8;
        v1 = (byte) v1;
        v16 = 4;
        v0[v5] = v1;
        v1 = v4 & 255;
        v1 = (byte) v1;
        v17 = 5;
        v0[v5] = v1;
        v1 = 64;
        v17 = 6;
        v0[v5] = v1;
        v1 = 7;
        v0[v5] = v2;
        result = com.hihidev.dev.MyVpnService.randomTTL(v23); // byte
        v1 = result;
        v18 = 8;
        v0[v5] = v1;
        v1 = 9;
        v1[v5] = v1;
        v1 = v7.dstIp; // int
        v17 = 24;
        v1 = v1 >> 24;
        v1 = (byte) v1;
        v19 = 12;
        v0[v5] = v1;
        v1 = v7.dstIp; // int
        v1 >>= v3;
        v1 = (byte) v1;
        v0[v5] = v1;
        v0 = v7.dstIp; // int
        v0 = v0 >> 8;
        v0 = (byte) v0;
        v1 = 14;
        v0[v5] = v0;
        v0 = v7.dstIp; // int
        v0 = (byte) v0;
        v1 = 15;
        v0[v5] = v0;
        v0 = v7.srcIp; // int
        v0 = v0 >> 24;
        v0 = (byte) v0;
        v0[v5] = v0;
        v0 = v7.srcIp; // int
        v0 >>= v3;
        v0 = (byte) v0;
        v1 = 17;
        v0[v5] = v0;
        v0 = v7.srcIp; // int
        v0 = v0 >> 8;
        v0 = (byte) v0;
        v1 = 18;
        v0[v5] = v0;
        v0 = v7.srcIp; // int
        v0 = (byte) v0;
        v19 = 19;
        v0[v5] = v0;
        v0 = 10;
        v0[v5] = v2;
        v19 = 11;
        v0[v5] = v2;
        v1 = 20;
        // virtual: com.hihidev.dev.MyVpnService.checksumRfc791 -> short
        result = com.hihidev.dev.MyVpnService.checksumRfc791(v6, v5, v2, v1);
        v1 = result;
        v2 = v1 >> 8;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v1 & 255;
        v0 = (byte) v0;
        v0[v5] = v0;
        v19 = 20;
        v0 = v7.dstPort; // int
        v0 = v0 >> 8;
        v0 = (byte) v0;
        v0[v5] = v0;
        v0 = v19 + 1;
        v2 = v7.dstPort; // int
        v2 = v2 & 255;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 2;
        v2 = v7.srcPort; // int
        v2 = v2 >> 8;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 3;
        v2 = v7.srcPort; // int
        v2 = v2 & 255;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 4;
        v22 = v4;
        v3 = v8 >> v17;
        v4 = (int) v3;
        v3 = (byte) v4;
        v0[v5] = v3;
        v0 = v19 + 5;
        v2 = 16;
        v3 = v8 >> v2;
        v4 = (int) v3;
        v3 = (byte) v4;
        v0[v5] = v3;
        v0 = v19 + 6;
        v3 = v8 >> v18;
        v4 = (int) v3;
        v3 = (byte) v4;
        v0[v5] = v3;
        v0 = v19 + 7;
        v3 = (int) v8;
        v3 = (byte) v3;
        v0[v5] = v3;
        v0 = v19 + 8;
        v3 = v10 >> v17;
        v4 = (int) v3;
        v3 = (byte) v4;
        v0[v5] = v3;
        v0 = v19 + 9;
        v2 = 16;
        v2 = v10 >> v2;
        v3 = (int) v2;
        v2 = (byte) v3;
        v0[v5] = v2;
        v0 = v19 + 10;
        v2 = v10 >> v18;
        v3 = (int) v2;
        v2 = (byte) v3;
        v0[v5] = v2;
        v0 = v19 + 11;
        v2 = (int) v10;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 12;
        v2 = v14 / 4;
        v2 = v2 << 4;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 13;
        v2 = 18;
        v0[v5] = v2;
        v0 = v6.rng; // java.util.Random
        v2 = 15536;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v0, v2);
        v0 = result;
        v2 = 50000;
        v4 = v0 + v2;
        v0 = v19 + 14;
        v2 = v4 >> 8;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 15;
        v2 = v4 & 255;
        v2 = (byte) v2;
        v0[v5] = v2;
        v0 = v19 + 16;
        v2 = 0;
        v0[v5] = v2;
        v0 = v19 + 17;
        v0[v5] = v2;
        v0 = v19 + 18;
        v0[v5] = v2;
        v0 = v19 + 19;
        v0[v5] = v2;
        v0 = v19 + 20;
        java.lang.System.arraycopy(v12, v2, v5, v0, v13);
        v3 = v7.dstIp; // int
        v2 = v7.srcIp; // int
        v16 = 20;
        v0 = v23;
        v17 = v1;
        v1 = v5;
        v18 = v2;
        v2 = v16;
        v16 = v3;
        v3 = v14;
        v21 = v4;
        v20 = v22;
        v4 = v16;
        v16 = v5;
        v5 = v18;
        result = com.hihidev.dev.MyVpnService.computeTcpChecksumRfc793(v0, v1, v2, v3, v4, v5); // short
        v0 = result;
        v1 = v19 + 16;
        v2 = v0 >> 8;
        v2 = (byte) v2;
        v0[v16] = v2;
        v1 = v19 + 17;
        v2 = v0 & 255;
        v2 = (byte) v2;
        v0[v16] = v2;
        return v0;
        v0 = v0;
        v0 = exception;
        v4 = v46085;
        v3 = v0;
        v257 = v516;
    }

    public void method_45676() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

     void method_45677() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = 0;
        v1 = v6;
        v2 = v6 + v7;
        v2 = v2 + -1;
        if (v1 >= v2) goto L_0044;
        v2 = v0[v5];
        v2 = v2 & 255;
        v2 = v2 << 8;
        v3 = v1 + 1;
        v3 = v0[v5];
        v3 = v3 & 255;
        v2 |= v3;
        v0 += v2;
        v1 = v1 + 2;
        goto L_0014;
        v1 = v7 & 1;
        if (v1 == null) goto L_0062;
        v1 = v6 + v7;
        v1 = v1 + -1;
        v1 = v0[v5];
        v1 = v1 & 255;
        v1 = v1 << 8;
        v0 += v1;
        v1 = v0 >> 16;
        v2 = 65535;
        if (v1 == null) goto L_0080;
        v1 = v0 & v2;
        v2 = v0 >> 16;
        v0 = v1 + v2;
        goto L_0062;
        v1 = ~v0;
        v1 &= v2;
        v1 = (short) v1;
        return v1;
    }

     void method_45678() {
        v11 = this;
        v12 = v20;
        v13 = v0;
        v15 = v23;
        v0 = v12.closed; // boolean
        if (v0 == null) goto L_001a;
        return;
        v0 = 1;
        v12.closed = v0; // boolean
        v0 = v12.outQueue; // java.util.concurrent.LinkedBlockingQueue
        v1 = 0;
        v2 = new byte[v1];
        // virtual: java.util.concurrent.LinkedBlockingQueue.offer -> boolean
        result = java.util.concurrent.LinkedBlockingQueue.offer(v0, v2);
        v0 = v12.channel; // java.nio.channels.SocketChannel
        if (v0 == null) goto L_0048;
        v0 = v12.channel; // java.nio.channels.SocketChannel
        java.nio.channels.SocketChannel.close(v0);
        goto L_0048;
        v0 = exception;
        v0 = v11.tcpSessionMap; // java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v13, v14);
        v2 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.remove -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.remove(v0, v2);
        synchronized (v12) {
        v5 = 0;
        v6 = 17;
        v7 = v12.serverSeq; // long
        v9 = v12.clientSeq; // long
        v3 = v11;
        v4 = v12;
        result = com.hihidev.dev.MyVpnService.buildTcpPacket(v3, v4, v5, v6, v7, v8, v9, v10); // byte[]
        v0 = result;
        com.hihidev.dev.MyVpnService.writeTunSafe(v11, v15, v0, v1, v1);
        } // end synchronized v12
        return;
        v0 = exception;
        } // end synchronized v12
        throw v0;
    }

     void method_45679() {
        v3 = this;
        v0 = v3.map; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.values -> java.util.Collection
        result = java.util.concurrent.ConcurrentHashMap.values(v0);
        v0 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0060;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (com.hihidev.dev.MyVpnService$SE) v0;
        if (v1 == null) goto L_005c;
        v2 = v1.channel; // java.nio.channels.DatagramChannel
        if (v2 == null) goto L_005c;
        v2 = v1.channel; // java.nio.channels.DatagramChannel
        // virtual: java.nio.channels.DatagramChannel.isOpen -> boolean
        result = java.nio.channels.DatagramChannel.isOpen(v2);
        v2 = result;
        if (v2 == null) goto L_005c;
        v2 = v1.channel; // java.nio.channels.DatagramChannel
        java.nio.channels.DatagramChannel.close(v2);
        goto L_005c;
        v1 = exception;
        goto L_0018;
        v1 = v3.map; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v1);
        return;
    }

     void method_45680() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = 0;
        v1 = v10 >>> 16;
        v2 = 65535;
        v1 &= v2;
        v0 += v1;
        v1 = v10 & v2;
        v0 += v1;
        v1 = v11 >>> 16;
        v1 &= v2;
        v0 += v1;
        v1 = v11 & v2;
        v0 += v1;
        v0 = v0 + 6;
        v0 += v9;
        v1 = v8 + v9;
        v3 = v8;
        v4 = v3 + 1;
        if (v4 >= v1) goto L_0074;
        v4 = v0[v7];
        v4 = v4 & 255;
        v4 = v4 << 8;
        v5 = v3 + 1;
        v5 = v0[v7];
        v5 = v5 & 255;
        v4 |= v5;
        v0 += v4;
        v3 = v3 + 2;
        goto L_0048;
        v3 = v9 & 1;
        if (v3 == null) goto L_008e;
        v3 = v1 + -1;
        v3 = v0[v7];
        v3 = v3 & 255;
        v3 = v3 << 8;
        v0 += v3;
        v3 = v0 >> 16;
        if (v3 == null) goto L_00a6;
        v3 = v0 & v2;
        v4 = v0 >> 16;
        v0 = v3 + v4;
        goto L_008e;
        v3 = ~v0;
        v2 &= v3;
        v2 = (short) v2;
        return v2;
    }

     void method_45681() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = 0;
        v1 = v10 >>> 16;
        v2 = 65535;
        v1 &= v2;
        v0 += v1;
        v1 = v10 & v2;
        v0 += v1;
        v1 = v11 >>> 16;
        v1 &= v2;
        v0 += v1;
        v1 = v11 & v2;
        v0 += v1;
        v0 = v0 + 17;
        v0 += v9;
        v1 = v8 + v9;
        v3 = v8;
        v4 = v3 + 1;
        if (v4 >= v1) goto L_0074;
        v4 = v0[v7];
        v4 = v4 & 255;
        v4 = v4 << 8;
        v5 = v3 + 1;
        v5 = v0[v7];
        v5 = v5 & 255;
        v4 |= v5;
        v0 += v4;
        v3 = v3 + 2;
        goto L_0048;
        v3 = v9 & 1;
        if (v3 == null) goto L_008e;
        v3 = v1 + -1;
        v3 = v0[v7];
        v3 = v3 & 255;
        v3 = v3 << 8;
        v0 += v3;
        v3 = v0 >> 16;
        if (v3 == null) goto L_00a6;
        v3 = v0 & v2;
        v4 = v0 >> 16;
        v0 = v3 + v4;
        goto L_008e;
        v3 = ~v0;
        v2 &= v3;
        if (v2 != null) goto L_00b4;
        v2 = 65535;
        v3 = (short) v2;
        return v3;
    }

     void method_45683() {
        v1 = this;
        v0 = 0;
        v1.forceBlockOriginalPos = v0; // boolean
        v1.teleFinished = v0; // boolean
        v1.postTelePatchActive = v0; // boolean
        return;
    }

     void method_45684() {
        v6 = this;
        com.hihidev.dev.MyVpnService.stopPayloadThread(v6);
        v0 = 1;
        v1 = 0;
        v2 = v6.tcpSessionMap; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.values -> java.util.Collection
        result = java.util.concurrent.ConcurrentHashMap.values(v2);
        v2 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_006c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (com.hihidev.dev.MyVpnService$TcpSession) v0;
        if (v3 == null) goto L_0068;
        v3.closed = v0; // boolean
        v4 = v3.outQueue; // java.util.concurrent.LinkedBlockingQueue
        v5 = new byte[v1];
        // virtual: java.util.concurrent.LinkedBlockingQueue.offer -> boolean
        result = java.util.concurrent.LinkedBlockingQueue.offer(v4, v5);
        v4 = v3.channel; // java.nio.channels.SocketChannel
        if (v4 == null) goto L_0068;
        v4 = v3.channel; // java.nio.channels.SocketChannel
        java.nio.channels.SocketChannel.close(v4);
        goto L_0068;
        v4 = exception;
        goto L_0022;
        v3 = v6.tcpSessionMap; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v3);
        goto L_007c;
        v2 = exception;
        v6.run = v1; // boolean
        v6.active = v1; // boolean
        com.hihidev.dev.MyVpnService.isVpnRunning = v1; // static boolean
        com.hihidev.dev.EspOverlayManager.stopCapture();
        com.hihidev.dev.EspOverlayManager.reset();
        v2 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        com.hihidev.dev.EspEntityStore.reset(v2);
        com.hihidev.dev.NativeBridge.clearEntitiesSafe();
        v2 = 0;
        v6.tunOutChannel = v2; // java.nio.channels.FileChannel
        v3 = v6.tun; // android.os.ParcelFileDescriptor
        if (v3 == null) goto L_00c0;
        android.os.ParcelFileDescriptor.close(v3);
        goto L_00c0;
        v3 = exception;
        v6.tun = v2; // android.os.ParcelFileDescriptor
        v3 = v6.th; // java.lang.Thread
        if (v3 == null) goto L_00d6;
        java.lang.Thread.interrupt(v3);
        v6.th = v2; // java.lang.Thread
        v2 = "cfg";
        // virtual: com.hihidev.dev.MyVpnService.getSharedPreferences -> android.content.SharedPreferences
        result = com.hihidev.dev.MyVpnService.getSharedPreferences(v6, v2, v1);
        v1 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v1);
        v1 = result;
        v2 = "_xt";
        // interface: android.content.SharedPreferences$Editor.remove -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.remove(v1, v2);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        v1 = v6.pool; // java.util.concurrent.ExecutorService
        if (v1 == null) goto L_011a;
        // interface: java.util.concurrent.ExecutorService.shutdownNow -> java.util.List
        result = java.util.concurrent.ExecutorService.shutdownNow(v1);
        // static: java.util.concurrent.Executors.newCachedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newCachedThreadPool();
        v1 = result;
        v6.pool = v1; // java.util.concurrent.ExecutorService
        v1 = v6.tcpExecutor; // java.util.concurrent.ExecutorService
        if (v1 == null) goto L_0134;
        // interface: java.util.concurrent.ExecutorService.shutdownNow -> java.util.List
        result = java.util.concurrent.ExecutorService.shutdownNow(v1);
        // static: java.util.concurrent.Executors.newCachedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newCachedThreadPool();
        v1 = result;
        v6.tcpExecutor = v1; // java.util.concurrent.ExecutorService
        v1 = v6.icmpExecutor; // java.util.concurrent.ExecutorService
        if (v1 == null) goto L_0150;
        // interface: java.util.concurrent.ExecutorService.shutdownNow -> java.util.List
        result = java.util.concurrent.ExecutorService.shutdownNow(v1);
        v1 = 4;
        // static: java.util.concurrent.Executors.newFixedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newFixedThreadPool(v1);
        v1 = result;
        v6.icmpExecutor = v1; // java.util.concurrent.ExecutorService
        com.hihidev.dev.MyVpnService.closeSocks(v6);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 24;
        if (v1 < v2) goto L_016c;
        com.hihidev.dev.MyVpnService.stopForeground(v6, v0);
        goto L_0178;
        com.hihidev.dev.MyVpnService.stopForeground(v6, v0);
        goto L_0178;
        v0 = exception;
        com.hihidev.dev.MyVpnService.stopSelf(v6);
        return;
    }

     void method_45686() {
        v7 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = "Optimizing network";
        v2 = "System";
        v3 = "vpn_ch";
        v4 = 26;
        if (v0 < v4) goto L_0050;
        v0 = "notification";
        // virtual: com.hihidev.dev.MyVpnService.getSystemService -> java.lang.Object
        result = com.hihidev.dev.MyVpnService.getSystemService(v7, v0);
        v0 = result;
        v0 = (android.app.NotificationManager) v0;
        if (v0 == null) goto L_0050;
        v5 = new android.app.NotificationChannel();
        v6 = 2;
        v5 = /* new android.app.NotificationChannel(v3, v2, v6); */ android.app.NotificationChannel.<init>(v5, v3, v2, v6);
        android.app.NotificationChannel.setDescription(v5, v1);
        android.app.NotificationManager.createNotificationChannel(v0, v5);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 < v4) goto L_0066;
        v0 = new android.app.Notification$Builder();
        v0 = /* new android.app.Notification$Builder(v7, v3); */ android.app.Notification$Builder.<init>(v0, v7, v3);
        goto L_0070;
        v0 = new android.app.Notification$Builder();
        v0 = /* new android.app.Notification$Builder(v7); */ android.app.Notification$Builder.<init>(v0, v7);
        // virtual: android.app.Notification$Builder.setContentTitle -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentTitle(v0, v2);
        v2 = result;
        // virtual: android.app.Notification$Builder.setContentText -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentText(v2, v1);
        v1 = result;
        v2 = 17301641;
        // virtual: android.app.Notification$Builder.setSmallIcon -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSmallIcon(v1, v2);
        v1 = result;
        v2 = 1;
        // virtual: android.app.Notification$Builder.setOngoing -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setOngoing(v1, v2);
        v1 = 1001;
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v0);
        v2 = result;
        com.hihidev.dev.MyVpnService.startForeground(v7, v1, v2);
        goto L_00ae;
        v0 = exception;
        return;
    }

     void method_45688() {
        v0 = this;
        v1 = v6;
        return v1;
    }

     void method_45689() {
        v0 = 980;
        noxid.fox.sckit.VMPPBridge.i_LIIIIIILZZ_V(v0, this, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11);
        return;
    }

     void method_45690() {
        v7 = this;
        v8 = v0;
        v10 = v21;
        v11 = v22;
        v12 = v23;
        v13 = v24;
        v14 = v25;
        v0 = v7;
        v1 = v8;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v14;
        result = com.hihidev.dev.MyVpnService.getSE(v0, v1, v2, v3, v4, v5, v6); // com.hihidev.dev.MyVpnService$SE
        v0 = result;
        return v0;
    }

     void method_45691() {
        v0 = 981;
        result = noxid.fox.sckit.VMPPBridge.i_JIIIL_L(v0, this, v2, v3, v4, v5, v6, v7); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.MyVpnService$SE) v0;
        return v0;
    }

     void method_45694() {
        v0 = 993;
        noxid.fox.sckit.VMPPBridge.i_LIL_V(v0, this, v2, v3, v4);
        return;
    }

     void method_45695() {
        v0 = 1002;
        noxid.fox.sckit.VMPPBridge.i_LIIL_V(v0, this, v2, v3, v4, v5);
        return;
    }

     void method_45696() {
        v0 = 1003;
        noxid.fox.sckit.VMPPBridge.i_LIL_V(v0, this, v2, v3, v4);
        return;
    }

     void method_45699() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

     void method_45705() {
        v18 = this;
        v1 = v18;
        v0 = new java.io.FileInputStream();
        v2 = v1.tun; // android.os.ParcelFileDescriptor
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v2);
        v2 = result;
        v0 = /* new java.io.FileInputStream(v2); */ java.io.FileInputStream.<init>(v0, v2);
        v2 = v0;
        v0 = new java.io.FileOutputStream();
        v3 = v1.tun; // android.os.ParcelFileDescriptor
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v3);
        v3 = result;
        v0 = /* new java.io.FileOutputStream(v3); */ java.io.FileOutputStream.<init>(v0, v3);
        v3 = v0;
        // virtual: java.io.FileInputStream.getChannel -> java.nio.channels.FileChannel
        result = java.io.FileInputStream.getChannel(v2);
        v4 = result;
        // virtual: java.io.FileOutputStream.getChannel -> java.nio.channels.FileChannel
        result = java.io.FileOutputStream.getChannel(v3);
        v5 = result;
        v1.tunOutChannel = v5; // java.nio.channels.FileChannel
        v0 = 9.183549615799121e-41f; // 0x00010000
        // static: java.nio.ByteBuffer.allocateDirect -> java.nio.ByteBuffer
        result = java.nio.ByteBuffer.allocateDirect(v0);
        v6 = result;
        v7 = new byte[v0];
        com.hihidev.dev.MyVpnService.applyRuntimeOptimizations(v18);
        com.hihidev.dev.EspOverlayManager.reset();
        com.hihidev.dev.EspPacketParser.reset();
        v0 = com.hihidev.dev.GameProtocolEngine.INSTANCE; // static com.hihidev.dev.GameProtocolEngine
        com.hihidev.dev.GameProtocolEngine.reset(v0);
        v0 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        com.hihidev.dev.EspEntityStore.reset(v0);
        com.hihidev.dev.EspOverlayManager.startCapture(v18);
        goto L_008e;
        v0 = exception;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v8 = result;
        v0 = v1.run; // boolean
        if (v0 == null) goto L_01e8;
        v0 = v1.active; // boolean
        if (v0 == null) goto L_01e8;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v10 = result;
        v12 = v10 - v8;
        v14 = 5000L;
        v16 = v2;
        v2 = "MyVpnService";
        v17 = v3;
        v3 = 0;
        v0 = cmp-long(v12, v14);
        if (v0 <= 0) goto L_0110;
        v8 = v10;
        // static: com.hihidev.dev.security.SessionManager.get -> com.hihidev.dev.security.SessionManager
        result = com.hihidev.dev.security.SessionManager.get();
        v0 = result;
        // virtual: com.hihidev.dev.security.SessionManager.isValid -> boolean
        result = com.hihidev.dev.security.SessionManager.isValid(v0);
        v0 = result;
        if (v0 != null) goto L_010a;
        v12 = "Session expired, stopping VPN gracefully.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v12);
        v12 = 1;
        v1.userStopped = v12; // boolean
        v1.run = v3; // boolean
        v1.active = v3; // boolean
        com.hihidev.dev.MyVpnService.doStop(v18);
        goto L_01f0;
        goto L_0110;
        v0 = exception;
        // virtual: java.nio.ByteBuffer.clear -> java.nio.Buffer
        result = java.nio.ByteBuffer.clear(v6);
        // virtual: java.nio.channels.FileChannel.read -> int
        result = java.nio.channels.FileChannel.read(v4, v6);
        v0 = result;
        v12 = v0;
        if (v12 > 0) goto L_012a;
        goto L_01d2;
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v0 = result;
        if (v0 == null) goto L_0158;
        // static: com.hihidev.dev.NativeBridge.nativeFastShouldDrop -> boolean
        result = com.hihidev.dev.NativeBridge.nativeFastShouldDrop(v6, v12);
        v0 = result;
        if (v0 == null) goto L_0158;
        v0 = v1.drop; // java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v0);
        goto L_01d2;
        v0 = exception;
        goto L_0158;
        v0 = exception;
        // virtual: java.nio.ByteBuffer.flip -> java.nio.Buffer
        result = java.nio.ByteBuffer.flip(v6);
        // virtual: java.nio.ByteBuffer.get -> java.nio.ByteBuffer
        result = java.nio.ByteBuffer.get(v6, v7, v3, v12);
        v0 = v1.bi; // java.util.concurrent.atomic.AtomicLong
        v13 = (long) v12;
        // virtual: java.util.concurrent.atomic.AtomicLong.addAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.addAndGet(v0, v13, v14);
        v0 = v0[v7];
        v3 = 4;
        v0 >>= v3;
        v13 = v0 & 15;
        if (v13 != v3) goto L_01d0;
        v0 = 20;
        if (v12 >= v0) goto L_018e;
        goto L_01d2;
        com.hihidev.dev.MyVpnService.handleIPv4Packet(v1, v7, v12, v5);
        goto L_01d0;
        v0 = exception;
        v3 = v0;
        v0 = v3;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v14 = "Error handling packet: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v14);
        // virtual: java.lang.Exception.getMessage -> java.lang.String
        result = java.lang.Exception.getMessage(v0);
        v14 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v14);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3);
        v2 = v16;
        v3 = v17;
        goto L_0098;
        v0 = exception;
        v2 = v0;
        v0 = v2;
        goto L_01f0;
        v16 = v2;
        v17 = v3;
        return;
    }

     void method_45706() {
        v0 = 1012;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

     void method_45707() {
        v19 = this;
        v20 = v30;
        v21 = v31;
        v22 = v32;
        v23 = v33;
        v24 = v34;
        v25 = v35;
        v6 = v19;
        v7 = v20;
        v8 = v22;
        v9 = v23;
        v10 = v24;
        v11 = v25;
        v12 = v8 + 28;
        v13 = new byte[v12];
        v0 = 69;
        v1 = 0;
        v0[v13] = v0;
        v0 = 1;
        v0[v13] = v1;
        v0 = v12 >> 8;
        v0 = (byte) v0;
        v2 = 2;
        v0[v13] = v0;
        v0 = v12 & 255;
        v0 = (byte) v0;
        v2 = 3;
        v0[v13] = v0;
        v0 = 4;
        v2 = v0[v7];
        v0[v13] = v2;
        v0 = 5;
        v2 = v0[v7];
        v0[v13] = v2;
        v0 = 6;
        v2 = 64;
        v0[v13] = v2;
        v0 = 7;
        v0[v13] = v1;
        v0 = 8;
        v2 = v0[v7];
        v0[v13] = v2;
        v2 = 9;
        v3 = 17;
        v0[v13] = v3;
        v2 = 10;
        v0[v13] = v1;
        v4 = 11;
        v0[v13] = v1;
        v5 = v9 >> 24;
        v5 = (byte) v5;
        v14 = 12;
        v0[v13] = v5;
        v5 = v9 >> 16;
        v5 = (byte) v5;
        v14 = 13;
        v0[v13] = v5;
        v5 = v9 >> 8;
        v5 = (byte) v5;
        v14 = 14;
        v0[v13] = v5;
        v5 = (byte) v9;
        v14 = 15;
        v0[v13] = v5;
        v5 = v6.tip; // int
        v14 = 24;
        v5 >>= v14;
        v5 = (byte) v5;
        v15 = 16;
        v0[v13] = v5;
        v5 = v6.tip; // int
        v5 >>= v15;
        v5 = (byte) v5;
        v0[v13] = v5;
        v3 = v6.tip; // int
        v0 = v3 >> 8;
        v0 = (byte) v0;
        v3 = 18;
        v0[v13] = v0;
        v0 = v6.tip; // int
        v0 = (byte) v0;
        v3 = 19;
        v0[v13] = v0;
        v0 = 20;
        // virtual: com.hihidev.dev.MyVpnService.checksumRfc791 -> short
        result = com.hihidev.dev.MyVpnService.checksumRfc791(v6, v13, v1, v0);
        v15 = result;
        v3 = v15 >> 8;
        v3 = (byte) v3;
        v0[v13] = v3;
        v2 = v15 & 255;
        v2 = (byte) v2;
        v0[v13] = v2;
        v2 = v10 >> 8;
        v2 = (byte) v2;
        v0[v13] = v2;
        v0 = v10 & 255;
        v0 = (byte) v0;
        v2 = 21;
        v0[v13] = v0;
        v0 = v11 >> 8;
        v0 = (byte) v0;
        v2 = 22;
        v0[v13] = v0;
        v0 = v11 & 255;
        v0 = (byte) v0;
        v2 = 23;
        v0[v13] = v0;
        v5 = v8 + 8;
        v0 = v5 >> 8;
        v0 = (byte) v0;
        v0[v13] = v0;
        v0 = v5 & 255;
        v0 = (byte) v0;
        v2 = 25;
        v0[v13] = v0;
        v14 = 26;
        v0[v13] = v1;
        v16 = 27;
        v0[v13] = v1;
        v0 = 28;
        v4 = v21;
        java.lang.System.arraycopy(v7, v4, v13, v0, v8);
        v3 = v6.tip; // int
        v2 = 20;
        v0 = v19;
        v1 = v13;
        v17 = v3;
        v3 = v5;
        v4 = v23;
        v18 = v5;
        v5 = v17;
        result = com.hihidev.dev.MyVpnService.computeUdpChecksumRfc768(v0, v1, v2, v3, v4, v5); // short
        v0 = result;
        v1 = v0 >> 8;
        v1 = (byte) v1;
        v0[v13] = v1;
        v1 = v0 & 255;
        v1 = (byte) v1;
        v0[v13] = v1;
        return v13;
    }

     void method_45708() {
        v1 = this;
        v2 = v13;
        v3 = v14;
        v4 = v15;
        v5 = v16;
        v6 = v17;
        v7 = v18;
        v8 = v19;
        result = com.hihidev.dev.MyVpnService.mkPkt(v1, v2, v3, v4, v5, v6, v7); // byte[]
        v0 = result;
        return v0;
    }

     void method_45710() {
        v2 = this;
        v0 = v2.rng; // java.util.Random
        v1 = 65535;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v0, v1);
        v0 = result;
        v0 &= v1;
        return v0;
    }

    public void method_45711() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_45712() {
        v0 = this;
        android.net.VpnService.onCreate(v0);
        com.hihidev.dev.MyVpnService.sInstance = v0; // static com.hihidev.dev.MyVpnService
        return;
    }

    public void method_45713() {
        v1 = this;
        v0 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        if (v0 != v1) goto L_0012;
        v0 = 0;
        com.hihidev.dev.MyVpnService.sInstance = v0; // static com.hihidev.dev.MyVpnService
        com.hihidev.dev.MyVpnService.doStop(v1);
        android.net.VpnService.onDestroy(v1);
        return;
    }

    public void method_45714() {
        v0 = 1014;
        result = noxid.fox.sckit.VMPPBridge.i_LII_I(v0, this, v2, v3, v4); // int
        v0 = result;
        return v0;
    }

     void method_45715() {
        v8 = this;
        v9 = v14;
        v0 = -0.0f; // 0x80000000
        if (v9 != null) goto L_0012;
        return v0;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v9);
        v1 = result;
        v2 = "\\.";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v1, v2);
        v2 = result;
        v3 = v2.length;
        v4 = 4;
        if (v3 == v4) goto L_0032;
        return v0;
        v3 = 0;
        v3 = v0[v2];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v3);
        v3 = result;
        v4 = 1;
        v4 = v0[v2];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v4);
        v4 = result;
        v5 = 2;
        v5 = v0[v2];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v5);
        v5 = result;
        v6 = 3;
        v6 = v0[v2];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v6);
        v6 = result;
        if (v3 < 0) goto L_00a6;
        v7 = 255;
        if (v3 > v7) goto L_00a6;
        if (v4 < 0) goto L_00a6;
        if (v4 > v7) goto L_00a6;
        if (v5 < 0) goto L_00a6;
        if (v5 > v7) goto L_00a6;
        if (v6 < 0) goto L_00a6;
        if (v6 <= v7) goto L_0092;
        goto L_00a6;
        v0 = v3 << 24;
        v7 = v4 << 16;
        v0 |= v7;
        v7 = v5 << 8;
        v0 |= v7;
        v0 |= v6;
        return v0;
        return v0;
        v3 = exception;
        return v0;
    }

    public void method_45719() {
        v0 = 1029;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    public void method_45721() {
        v3 = this;
        v4 = v9;
        v0 = v3.freeze; // boolean
        v3.freeze = v4; // boolean
        com.hihidev.dev.FreezeController.setManualFreeze(v4);
        if (v0 == null) goto L_003a;
        if (v4 != null) goto L_003a;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v1 = result;
        v3.unfreeze = v1; // long
        com.hihidev.dev.PoseFreezeEngine.clearHeld();
        com.hihidev.dev.MyVpnService._flushFreezeBuffer(v3);
        goto L_0058;
        if (v4 == null) goto L_0058;
        com.hihidev.dev.PoseFreezeEngine.clearHeld();
        v1 = v3._freezeBuf; // java.util.concurrent.ConcurrentLinkedQueue
        java.util.concurrent.ConcurrentLinkedQueue.clear(v1);
        v1 = v3._freezeOutBuf; // java.util.concurrent.ConcurrentLinkedQueue
        java.util.concurrent.ConcurrentLinkedQueue.clear(v1);
        com.hihidev.dev.MyVpnService.m_bcs(v3);
        return;
    }

     void method_45722() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // static: com.hihidev.dev.NativeBridge.nativeShouldFreezeDropSafe -> boolean
        result = com.hihidev.dev.NativeBridge.nativeShouldFreezeDropSafe(v2, v0);
        v0 = result;
        return v0;
    }

     void method_45723() {
        v1 = this;
        v2 = v7;
        v0 = 55;
        if (v2 < v0) goto L_001e;
        v0 = 205;
        if (v2 > v0) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

     void method_45726() {
        v0 = 1028;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    public void method_45733() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v0 = v4.freeze; // boolean
        v1 = 0;
        if (v0 != null) goto L_0034;
        // static: com.hihidev.dev.FreezeController.isFreezeActive -> boolean
        result = com.hihidev.dev.FreezeController.isFreezeActive();
        v0 = result;
        if (v0 == null) goto L_002e;
        goto L_0034;
        v0 = 0;
        goto L_0036;
        v0 = 1;
        v2 = 0;
        if (v0 != null) goto L_003e;
        return v2;
        if (v6 == null) goto L_007e;
        if (v8 > 0) goto L_004a;
        goto L_007e;
        if (v7 != null) goto L_005a;
        v3 = v6.length;
        if (v8 != v3) goto L_005a;
        v1 = v6;
        goto L_0066;
        v3 = new byte[v8];
        java.lang.System.arraycopy(v6, v7, v3, v1, v8);
        v1 = v3;
        // static: com.hihidev.dev.PoseFreezeEngine.transformDownlink -> byte[]
        result = com.hihidev.dev.PoseFreezeEngine.transformDownlink(v5, v1);
        v3 = result;
        if (v3 == null) goto L_007c;
        if (v3 != v1) goto L_007a;
        goto L_007c;
        return v3;
        return v2;
        return v2;
    }

    public void method_45734() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        // virtual: com.hihidev.dev.MyVpnService.transformDownlink -> byte[]
        result = com.hihidev.dev.MyVpnService.transformDownlink(v1, v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

     void method_45735() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 == null) goto L_0070;
        // virtual: java.nio.channels.FileChannel.isOpen -> boolean
        result = java.nio.channels.FileChannel.isOpen(v3);
        v0 = result;
        if (v0 == null) goto L_0070;
        if (v4 == null) goto L_0070;
        v0 = v4.length;
        if (v0 != null) goto L_0032;
        goto L_0070;
        // static: java.nio.ByteBuffer.wrap -> java.nio.ByteBuffer
        result = java.nio.ByteBuffer.wrap(v4);
        v0 = result;
        synchronized (v3) {
        // virtual: java.nio.ByteBuffer.hasRemaining -> boolean
        result = java.nio.ByteBuffer.hasRemaining(v0);
        v1 = result;
        if (v1 == null) goto L_005e;
        // virtual: java.nio.channels.FileChannel.isOpen -> boolean
        result = java.nio.channels.FileChannel.isOpen(v3);
        v1 = result;
        if (v1 == null) goto L_005e;
        // virtual: java.nio.channels.FileChannel.write -> int
        result = java.nio.channels.FileChannel.write(v3, v0);
        goto L_003c;
        } // end synchronized v3
        goto L_006c;
        v1 = exception;
        } // end synchronized v3
        throw v1;
        v0 = exception;
        return;
        return;
    }

}
