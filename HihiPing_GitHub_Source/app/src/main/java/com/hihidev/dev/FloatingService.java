package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/FloatingService;
public class FloatingService extends android.app.Service {

    // --- Static Fields ---
    private static java.lang.String ACTION_APPLY_FLOAT_APPEARANCE;
    private static java.lang.String CH_ID;
    private static final int FLOAT_BUTTON_OFF_FILL;
    private static final int FLOAT_BUTTON_OFF_STROKE;
    private static final int FLOAT_BUTTON_ON_FILL;
    private static final int FLOAT_BUTTON_ON_STROKE;
    private static final int NOTIF_ID;
    private static final java.util.Map PATH_CACHE;
    private static java.lang.String PATH_EYE;
    private static java.lang.String PATH_FREEZE;
    private static java.lang.String PATH_GHOST;
    private static java.lang.String PATH_TELEPORT;
    private static java.lang.String PREFS;
    public static volatile boolean isFloatingRunning;

    // --- Instance Fields ---
    private boolean addedF;
    private boolean addedG;
    private boolean addedTS;
    private int alpha1;
    private int alpha2;
    private int alpha3;
    private android.widget.TextView btnFreeze;
    private android.widget.TextView btnGhost;
    private android.widget.TextView btnTeleSpeed;
    private android.view.WindowManager$LayoutParams censorBarParams;
    private android.view.View censorBarView;
    private android.view.WindowManager$LayoutParams configPopupParams;
    private android.view.View configPopupView;
    private long endTime1;
    private long endTime2;
    private long endTime3;
    private android.graphics.Typeface floatingButtonFont;
    private volatile boolean floatingDestroyed;
    private android.view.WindowManager$LayoutParams freezeParams;
    private android.view.WindowManager$LayoutParams ghostParams;
    private boolean isLocked1;
    private boolean isLocked2;
    private boolean isLocked3;
    private int labelFontSize;
    private long lastClickTime;
    private boolean onFreeze;
    private boolean onGhost;
    private boolean onStandby;
    private boolean onTeleSpeed;
    private int popupIconIdForLock;
    private int posX1;
    private int posX2;
    private int posX3;
    private int posY1;
    private int posY2;
    private int posY3;
    private android.content.BroadcastReceiver rcv;
    private int size1;
    private int size2;
    private int size3;
    private boolean snd1;
    private boolean snd2;
    private boolean snd3;
    private int soundOffId;
    private int soundOnId;
    private android.media.SoundPool soundPool;
    private android.view.WindowManager$LayoutParams teleSpeedParams;
    private android.os.Handler timerHandler;
    private int timerMode1;
    private int timerMode2;
    private int timerMode3;
    private java.lang.Runnable timerRunnable1;
    private java.lang.Runnable timerRunnable2;
    private java.lang.Runnable timerRunnable3;
    private boolean vis1;
    private boolean vis2;
    private boolean vis3;
    private android.view.WindowManager wm;

    static {
        v0 = "com.hihidev.dev.APPLY_FLOAT_APPEARANCE";
        com.hihidev.dev.FloatingService.ACTION_APPLY_FLOAT_APPEARANCE = v0; // static java.lang.String
        v0 = "gbf";
        com.hihidev.dev.FloatingService.CH_ID = v0; // static java.lang.String
        v0 = "M607.5,587.5Q660,535 660,460Q660,385 607.5,332.5Q555,280 480,280Q405,280 352.5,332.5Q300,385 300,460Q300,535 352.5,587.5Q405,640 480,640Q555,640 607.5,587.5ZM403.5,536.5Q372,505 372,460Q372,415 403.5,383.5Q435,352 480,352Q525,352 556.5,383.5Q588,415 588,460Q588,505 556.5,536.5Q525,568 480,568Q435,568 403.5,536.5ZM214,678.5Q94,597 40,460Q94,323 214,241.5Q334,160 480,160Q626,160 746,241.5Q866,323 920,460Q866,597 746,678.5Q626,760 480,760Q334,760 214,678.5ZM480,460Z M687.5,620.5Q782,561 832,460Q782,359 687.5,299.5Q593,240 480,240Q367,240 272.5,299.5Q178,359 128,460Q178,561 272.5,620.5Q367,680 480,680Q593,680 687.5,620.5Z";
        com.hihidev.dev.FloatingService.PATH_EYE = v0; // static java.lang.String
        v0 = "M278,598L194,514Q218,491 245.5,472.5Q273,454 302,440L192,363Q169,377 149,393.5Q129,410 109,429L24,344Q39,330 55,316.5Q71,303 88,290L30,249L87,168L873,718L816,800L424,525Q383,533 346,551Q309,569 278,598ZM425,283L290,188Q336,174 383.5,167Q431,160 480,160Q608,160 726,207.5Q844,255 936,344L851,429Q776,357 680,318.5Q584,280 480,280Q466,280 452.5,280.5Q439,281 425,283ZM480,800Q447,800 423.5,776.5Q400,753 400,720Q400,687 423.5,663.5Q447,640 480,640Q513,640 536.5,663.5Q560,687 560,720Q560,753 536.5,776.5Q513,800 480,800Z";
        com.hihidev.dev.FloatingService.PATH_FREEZE = v0; // static java.lang.String
        v0 = "M217,34.8a15.94,15.94 0,0 0,-14.82 -1.71C188.15,38.55 159.82,47.71 128,47.71S67.84,38.55 53.79,33.09A16,16 0,0 0,32 48v55.77c0,35.84 9.65,69.65 27.18,95.18 18.16,26.46 42.6,41 68.82,41s50.66,-14.57 68.82,-41C214.35,173.44 224,139.63 224,103.79L224,48A16,16 0,0 0,217 34.8ZM78,133.33A8,8 0,1 1,66 122.66C71.75,116.28 82.18,112 92,112s20.25,4.28 26,10.66A8,8 0,1 1,106 133.33c-2.68,-3 -8.85,-5.33 -14,-5.33S80.64,130.34 78,133.33ZM168.49,181.19a52.9,52.9 0,0 1,-80.9 0A8,8 0,1 1,99.72 170.8a36.89,36.89 0,0 0,56.56 0,8 8,0 0,1 12.17,10.39ZM189.34,134a8,8 0,0 1,-11.3 -0.63c-2.68,-3 -8.85,-5.33 -14,-5.33s-11.36,2.34 -14,5.33A8,8 0,1 1,138 122.66c5.71,-6.38 16.14,-10.66 26,-10.66s20.25,4.28 26,10.66A8,8 0,0 1,189.34 134Z";
        com.hihidev.dev.FloatingService.PATH_GHOST = v0; // static java.lang.String
        v0 = "M312,720Q261,720 214.5,702Q168,684 131,649Q83,604 61.5,542.5Q40,481 40,415Q40,337 78,288.5Q116,240 189,240Q203,240 215.5,242.5Q228,245 241,250L480,339L719,250Q732,245 744.5,242.5Q757,240 771,240Q844,240 882,288.5Q920,337 920,415Q920,481 898.5,542.5Q877,604 829,649Q792,684 745.5,702Q699,720 648,720Q582,720 536,690Q490,660 490,660L470,660Q470,660 424,690Q378,720 312,720ZM312,640Q349,640 381,622.5Q413,605 440,580L520,580Q547,605 579,622.5Q611,640 648,640Q684,640 717.5,627.5Q751,615 777,589Q811,555 825.5,509Q840,463 840,415Q840,374 823,346.5Q806,319 769,320Q766,320 747,324L480,424L213,324Q208,322 202.5,321Q197,320 191,320Q154,320 137,347Q120,374 120,415Q120,464 134.5,510Q149,556 184,590Q210,615 243,627.5Q276,640 312,640ZM361,580Q398,580 419,563.5Q440,547 440,518Q440,469 375.5,424.5Q311,380 239,380Q202,380 181,396.5Q160,413 160,442Q160,491 224.5,535.5Q289,580 361,580ZM355,520Q317,520 272.5,495Q228,470 220,444Q225,442 231.5,440.5Q238,439 245,439Q283,439 327.5,464.5Q372,490 380,516Q375,518 368.5,519Q362,520 355,520ZM599,581Q671,581 735.5,536Q800,491 800,442Q800,413 779.5,396Q759,379 721,379Q649,379 584.5,424Q520,469 520,518Q520,547 541,564Q562,581 599,581ZM605,520Q598,520 592,519Q586,518 581,516Q589,490 633.5,465Q678,440 716,440Q723,440 729,441Q735,442 740,444Q732,470 687.5,495Q643,520 605,520Z";
        com.hihidev.dev.FloatingService.PATH_TELEPORT = v0; // static java.lang.String
        v0 = "DelayxPrefs";
        com.hihidev.dev.FloatingService.PREFS = v0; // static java.lang.String
        v0 = 0;
        com.hihidev.dev.FloatingService.isFloatingRunning = v0; // static boolean
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        com.hihidev.dev.FloatingService.PATH_CACHE = v0; // static java.util.Map
        return;
    }

    public void FloatingService() {
        v4 = this;
        v4 = /* new android.app.Service(); */ android.app.Service.<init>(v4);
        v0 = 1;
        v4.onStandby = v0; // boolean
        v1 = 0;
        v4.onFreeze = v1; // boolean
        v4.onGhost = v1; // boolean
        v4.onTeleSpeed = v1; // boolean
        v4.addedF = v1; // boolean
        v4.addedG = v1; // boolean
        v4.addedTS = v1; // boolean
        v4.isLocked1 = v1; // boolean
        v4.isLocked2 = v1; // boolean
        v4.isLocked3 = v1; // boolean
        v4.timerMode1 = v1; // int
        v4.timerMode2 = v1; // int
        v4.timerMode3 = v1; // int
        v2 = 0L;
        v4.endTime1 = v2; // long
        v4.endTime2 = v2; // long
        v4.endTime3 = v2; // long
        v4.lastClickTime = v2; // long
        v2 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v3 = result;
        v2 = /* new android.os.Handler(v3); */ android.os.Handler.<init>(v2, v3);
        v4.timerHandler = v2; // android.os.Handler
        v4.soundOnId = v1; // int
        v4.soundOffId = v1; // int
        v2 = 75;
        v4.size1 = v2; // int
        v4.size2 = v2; // int
        v4.size3 = v2; // int
        v2 = 13;
        v4.labelFontSize = v2; // int
        v2 = 100;
        v4.alpha1 = v2; // int
        v4.alpha2 = v2; // int
        v4.alpha3 = v2; // int
        v4.vis1 = v0; // boolean
        v4.vis2 = v0; // boolean
        v4.vis3 = v1; // boolean
        v4.snd1 = v1; // boolean
        v4.snd2 = v1; // boolean
        v4.snd3 = v1; // boolean
        v0 = 160;
        v4.posX1 = v0; // int
        v2 = 300;
        v4.posY1 = v2; // int
        v3 = 60;
        v4.posX2 = v3; // int
        v4.posY2 = v2; // int
        v4.posX3 = v0; // int
        v0 = 400;
        v4.posY3 = v0; // int
        v0 = 0;
        v4.censorBarView = v0; // android.view.View
        v4.censorBarParams = v0; // android.view.WindowManager$LayoutParams
        v4.configPopupView = v0; // android.view.View
        v2 = -1;
        v4.popupIconIdForLock = v2; // int
        v4.configPopupParams = v0; // android.view.WindowManager$LayoutParams
        v4.floatingDestroyed = v1; // boolean
        return;
    }

    static boolean access$000(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        // direct: com.hihidev.dev.FloatingService.authenticatedServiceGate -> boolean
        result = com.hihidev.dev.FloatingService.authenticatedServiceGate(v1);
        v0 = result;
        return v0;
    }

    static boolean access$100(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.floatingDestroyed; // boolean
        return v0;
    }

    static java.lang.Runnable access$1000(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerRunnable2; // java.lang.Runnable
        return v0;
    }

    static boolean access$102(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.floatingDestroyed = v1; // boolean
        return v1;
    }

    static java.lang.Runnable access$1100(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerRunnable3; // java.lang.Runnable
        return v0;
    }

    static android.widget.TextView access$1200(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.btnFreeze; // android.widget.TextView
        return v0;
    }

    static int access$1300(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.alpha1; // int
        return v0;
    }

    static int access$1400(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.labelFontSize; // int
        return v0;
    }

    static void access$1500(com.hihidev.dev.FloatingService p0, android.widget.TextView p1, java.lang.String p2, boolean p3, int p4, int p5) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        v4 = p4;
        v5 = p5;
        com.hihidev.dev.FloatingService.paintBtn(v0, v1, v2, v3, v4, v5);
        return;
    }

    static android.widget.TextView access$1600(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.btnGhost; // android.widget.TextView
        return v0;
    }

    static int access$1700(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.alpha2; // int
        return v0;
    }

    static android.widget.TextView access$1800(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.btnTeleSpeed; // android.widget.TextView
        return v0;
    }

    static int access$1900(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.alpha3; // int
        return v0;
    }

    static void access$200(com.hihidev.dev.FloatingService p0, android.content.Intent p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.FloatingService.applyAppearanceIntent(v0, v1);
        return;
    }

    static boolean access$2000(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.snd1; // boolean
        return v0;
    }

    static void access$2100(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.FloatingService.playSound(v0, v1);
        return;
    }

    static android.graphics.Path access$2200(java.lang.String p0) {
        v1 = p0;
        // static: com.hihidev.dev.FloatingService.parseVectorPath -> android.graphics.Path
        result = com.hihidev.dev.FloatingService.parseVectorPath(v1);
        v0 = result;
        return v0;
    }

    static long access$2300(com.hihidev.dev.FloatingService p0) {
        v2 = p0;
        v0 = v2.endTime1; // long
        return v0;
    }

    static void access$2400(com.hihidev.dev.FloatingService p0, int p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.FloatingService.click(v0, v1);
        return;
    }

    static long access$2500(com.hihidev.dev.FloatingService p0) {
        v2 = p0;
        v0 = v2.endTime2; // long
        return v0;
    }

    static long access$2600(com.hihidev.dev.FloatingService p0) {
        v2 = p0;
        v0 = v2.endTime3; // long
        return v0;
    }

    static int access$2700(com.hihidev.dev.FloatingService p0, int p1) {
        v1 = p0;
        v2 = p1;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v1, v2);
        v0 = result;
        return v0;
    }

    static android.view.WindowManager access$2800(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.wm; // android.view.WindowManager
        return v0;
    }

    static boolean access$2900(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.isLocked1; // boolean
        return v0;
    }

    static boolean access$2902(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.isLocked1 = v1; // boolean
        return v1;
    }

    static boolean access$300(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.onStandby; // boolean
        return v0;
    }

    static boolean access$3000(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.isLocked2; // boolean
        return v0;
    }

    static boolean access$3002(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.isLocked2 = v1; // boolean
        return v1;
    }

    static boolean access$302(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.onStandby = v1; // boolean
        return v1;
    }

    static boolean access$3100(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.isLocked3; // boolean
        return v0;
    }

    static boolean access$3102(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.isLocked3 = v1; // boolean
        return v1;
    }

    static void access$3200(com.hihidev.dev.FloatingService p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.hihidev.dev.FloatingService.updateTimerSetting(v0, v1, v2);
        return;
    }

    static int access$3300(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerMode1; // int
        return v0;
    }

    static int access$3400(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerMode2; // int
        return v0;
    }

    static int access$3500(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerMode3; // int
        return v0;
    }

    static void access$3600(com.hihidev.dev.FloatingService p0) {
        v0 = p0;
        com.hihidev.dev.FloatingService.closeConfigPopup(v0);
        return;
    }

    static void access$3800(com.hihidev.dev.FloatingService p0, int p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.FloatingService.showConfigPopup(v0, v1);
        return;
    }

    static boolean access$400(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.onFreeze; // boolean
        return v0;
    }

    static boolean access$402(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.onFreeze = v1; // boolean
        return v1;
    }

    static boolean access$500(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.onGhost; // boolean
        return v0;
    }

    static boolean access$502(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.onGhost = v1; // boolean
        return v1;
    }

    static boolean access$600(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.onTeleSpeed; // boolean
        return v0;
    }

    static boolean access$602(com.hihidev.dev.FloatingService p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.onTeleSpeed = v1; // boolean
        return v1;
    }

    static void access$700(com.hihidev.dev.FloatingService p0) {
        v0 = p0;
        com.hihidev.dev.FloatingService.saveAllStates(v0);
        return;
    }

    static java.lang.Runnable access$800(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerRunnable1; // java.lang.Runnable
        return v0;
    }

    static android.os.Handler access$900(com.hihidev.dev.FloatingService p0) {
        v1 = p0;
        v0 = v1.timerHandler; // android.os.Handler
        return v0;
    }

    private void applyAppearanceIntent(android.content.Intent p0) {
        v7 = this;
        v8 = p0;
        if (v8 != null) goto L_000e;
        return;
        v0 = v7.size1; // int
        v1 = "size1";
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v8, v1, v0);
        v0 = result;
        v7.size1 = v0; // int
        v0 = v7.size2; // int
        v1 = "size2";
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v8, v1, v0);
        v0 = result;
        v7.size2 = v0; // int
        v0 = v7.size3; // int
        v1 = "size3";
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v8, v1, v0);
        v0 = result;
        v7.size3 = v0; // int
        v0 = v7.alpha1; // int
        v1 = "alpha1";
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v8, v1, v0);
        v0 = result;
        v7.alpha1 = v0; // int
        v0 = v7.alpha2; // int
        v1 = "alpha2";
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v8, v1, v0);
        v0 = result;
        v7.alpha2 = v0; // int
        v0 = v7.alpha3; // int
        v1 = "alpha3";
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v8, v1, v0);
        v0 = result;
        v7.alpha3 = v0; // int
        v0 = v7.vis1; // boolean
        v1 = "vis1";
        // virtual: android.content.Intent.getBooleanExtra -> boolean
        result = android.content.Intent.getBooleanExtra(v8, v1, v0);
        v0 = result;
        v7.vis1 = v0; // boolean
        v0 = v7.vis2; // boolean
        v1 = "vis2";
        // virtual: android.content.Intent.getBooleanExtra -> boolean
        result = android.content.Intent.getBooleanExtra(v8, v1, v0);
        v0 = result;
        v7.vis2 = v0; // boolean
        v0 = v7.vis3; // boolean
        v1 = "vis3";
        // virtual: android.content.Intent.getBooleanExtra -> boolean
        result = android.content.Intent.getBooleanExtra(v8, v1, v0);
        v0 = result;
        v7.vis3 = v0; // boolean
        v0 = v7.snd1; // boolean
        v1 = "snd1";
        // virtual: android.content.Intent.getBooleanExtra -> boolean
        result = android.content.Intent.getBooleanExtra(v8, v1, v0);
        v0 = result;
        v7.snd1 = v0; // boolean
        v0 = v7.snd2; // boolean
        v1 = "snd2";
        // virtual: android.content.Intent.getBooleanExtra -> boolean
        result = android.content.Intent.getBooleanExtra(v8, v1, v0);
        v0 = result;
        v7.snd2 = v0; // boolean
        v0 = v7.snd3; // boolean
        v1 = "snd3";
        // virtual: android.content.Intent.getBooleanExtra -> boolean
        result = android.content.Intent.getBooleanExtra(v8, v1, v0);
        v0 = result;
        v7.snd3 = v0; // boolean
        com.hihidev.dev.FloatingService.syncFloatingButtonVisibility(v7);
        v1 = v7.btnFreeze; // android.widget.TextView
        v2 = v7.freezeParams; // android.view.WindowManager$LayoutParams
        v3 = 2;
        v4 = v7.onFreeze; // boolean
        v5 = v7.size1; // int
        v6 = v7.alpha1; // int
        v0 = v7;
        com.hihidev.dev.FloatingService.updateButtonLayout(v0, v1, v2, v3, v4, v5, v6);
        v1 = v7.btnGhost; // android.widget.TextView
        v2 = v7.ghostParams; // android.view.WindowManager$LayoutParams
        v3 = 3;
        v4 = v7.onGhost; // boolean
        v5 = v7.size2; // int
        v6 = v7.alpha2; // int
        com.hihidev.dev.FloatingService.updateButtonLayout(v0, v1, v2, v3, v4, v5, v6);
        v1 = v7.btnTeleSpeed; // android.widget.TextView
        v2 = v7.teleSpeedParams; // android.view.WindowManager$LayoutParams
        v3 = 7;
        v4 = v7.onTeleSpeed; // boolean
        v5 = v7.size3; // int
        v6 = v7.alpha3; // int
        com.hihidev.dev.FloatingService.updateButtonLayout(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    private boolean authenticatedServiceGate() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    private boolean canDispatchVpnAction() {
        v2 = this;
        v0 = 0;
        // direct: com.hihidev.dev.FloatingService.authenticatedServiceGate -> boolean
        result = com.hihidev.dev.FloatingService.authenticatedServiceGate(v2);
        v1 = result;
        if (v1 == null) goto L_0026;
        v1 = "start";
        // static: com.hihidev.dev.NativeBridge.safeVpnCommand -> boolean
        result = com.hihidev.dev.NativeBridge.safeVpnCommand(v1);
        v1 = result;
        if (v1 == null) goto L_0026;
        v0 = 1;
        return v0;
        v1 = exception;
        return v0;
    }

    private void click(int p0) {
        v0 = 257;
        noxid.fox.sckit.VMPPBridge.i_I_V(v0, this, p0);
        return;
    }

    private void closeConfigPopup() {
        v3 = this;
        v0 = v3.configPopupView; // android.view.View
        if (v0 == null) goto L_005c;
        v0 = "input_method";
        // virtual: com.hihidev.dev.FloatingService.getSystemService -> java.lang.Object
        result = com.hihidev.dev.FloatingService.getSystemService(v3, v0);
        v0 = result;
        v0 = (android.view.inputmethod.InputMethodManager) v0;
        if (v0 == null) goto L_0036;
        v1 = v3.configPopupView; // android.view.View
        // virtual: android.view.View.getWindowToken -> android.os.IBinder
        result = android.view.View.getWindowToken(v1);
        v1 = result;
        v2 = 0;
        // virtual: android.view.inputmethod.InputMethodManager.hideSoftInputFromWindow -> boolean
        result = android.view.inputmethod.InputMethodManager.hideSoftInputFromWindow(v0, v1, v2);
        v1 = v3.wm; // android.view.WindowManager
        v2 = v3.configPopupView; // android.view.View
        android.view.WindowManager.removeView(v1, v2);
        goto L_004a;
        v0 = exception;
        v0 = 0;
        v3.configPopupView = v0; // android.view.View
        v3.configPopupParams = v0; // android.view.WindowManager$LayoutParams
        v0 = -1;
        v3.popupIconIdForLock = v0; // int
        return;
    }

    private void createCensorBar() {
        v9 = this;
        v0 = v9.censorBarView; // android.view.View
        if (v0 != null) goto L_017a;
        v0 = v9.wm; // android.view.WindowManager
        if (v0 != null) goto L_0018;
        goto L_017a;
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v9); */ android.widget.TextView.<init>(v0, v9);
        v1 = "Crack By : Bố là TuanAnh";
        android.widget.TextView.setText(v0, v1);
        v1 = -1;
        android.widget.TextView.setTextColor(v0, v1);
        v1 = 2;
        v2 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v0, v1, v2);
        v1 = v9.floatingButtonFont; // android.graphics.Typeface
        if (v1 == null) goto L_004e;
        goto L_0052;
        v1 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        v2 = 1;
        android.widget.TextView.setTypeface(v0, v1, v2);
        v1 = 17;
        android.widget.TextView.setGravity(v0, v1);
        v1 = 14;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v1);
        v3 = result;
        v4 = 4;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v4);
        v5 = result;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v1);
        v1 = result;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v4);
        v4 = result;
        android.widget.TextView.setPadding(v0, v3, v5, v1, v4);
        android.widget.TextView.setSingleLine(v0, v2);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        v2 = "#090913";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v2);
        v2 = 8;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v2);
        v2 = result;
        v2 = (float) v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v2);
        v2 = 1067030938;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v2);
        v2 = result;
        v3 = "#353B4D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v1, v2, v3);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v2 < v3) goto L_0100;
        android.widget.TextView.setBackground(v0, v1);
        goto L_0106;
        android.widget.TextView.setBackgroundDrawable(v0, v1);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 26;
        if (v2 < v3) goto L_011e;
        v2 = 2038;
        v6 = 2038;
        goto L_0126;
        v2 = 2002;
        v6 = 2002;
        v2 = new android.view.WindowManager$LayoutParams();
        v4 = -2;
        v5 = -2;
        v7 = 536;
        v8 = -3;
        v3 = v2;
        android.view.WindowManager$LayoutParams.<init>(v3, v4, v5, v6, v7, v8);
        v9.censorBarParams = v2; // android.view.WindowManager$LayoutParams
        v3 = 83;
        v2.gravity = v3; // int
        v2 = v9.censorBarParams; // android.view.WindowManager$LayoutParams
        v3 = 0;
        v2.x = v3; // int
        v2 = v9.censorBarParams; // android.view.WindowManager$LayoutParams
        v2.y = v3; // int
        v2 = v9.wm; // android.view.WindowManager
        v3 = v9.censorBarParams; // android.view.WindowManager$LayoutParams
        android.view.WindowManager.addView(v2, v0, v3);
        v9.censorBarView = v0; // android.view.View
        goto L_0178;
        v0 = exception;
        v1 = 0;
        v9.censorBarView = v1; // android.view.View
        return;
        return;
    }

    private void doForeground() {
        v9 = this;
        v0 = 2;
        v1 = 17301561;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 26;
        v4 = "FloatingService Đang Ch�";
        v5 = "Hihi Ping Vip";
        if (v2 < v3) goto L_0094;
        v2 = "notification";
        // virtual: com.hihidev.dev.FloatingService.getSystemService -> java.lang.Object
        result = com.hihidev.dev.FloatingService.getSystemService(v9, v2);
        v2 = result;
        v2 = (android.app.NotificationManager) v0;
        v3 = "gbf";
        if (v2 == null) goto L_0060;
        v6 = new android.app.NotificationChannel();
        v7 = "FloatingService";
        v8 = 1;
        v6 = /* new android.app.NotificationChannel(v3, v7, v8); */ android.app.NotificationChannel.<init>(v6, v3, v7, v8);
        v7 = 0;
        android.app.NotificationChannel.setSound(v6, v7, v7);
        android.app.NotificationManager.createNotificationChannel(v2, v6);
        v6 = new android.app.Notification$Builder();
        v6 = /* new android.app.Notification$Builder(v9, v3); */ android.app.Notification$Builder.<init>(v6, v9, v3);
        // virtual: android.app.Notification$Builder.setContentTitle -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentTitle(v6, v5);
        v3 = result;
        // virtual: android.app.Notification$Builder.setContentText -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentText(v3, v4);
        v3 = result;
        // virtual: android.app.Notification$Builder.setSmallIcon -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSmallIcon(v3, v1);
        v3 = result;
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v3);
        v3 = result;
        com.hihidev.dev.FloatingService.startForeground(v9, v0, v3);
        goto L_00c4;
        v2 = new android.app.Notification$Builder();
        v2 = /* new android.app.Notification$Builder(v9); */ android.app.Notification$Builder.<init>(v2, v9);
        // virtual: android.app.Notification$Builder.setContentTitle -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentTitle(v2, v5);
        v2 = result;
        // virtual: android.app.Notification$Builder.setContentText -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentText(v2, v4);
        v2 = result;
        // virtual: android.app.Notification$Builder.setSmallIcon -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSmallIcon(v2, v1);
        v2 = result;
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v2);
        v2 = result;
        com.hihidev.dev.FloatingService.startForeground(v9, v0, v2);
        goto L_00e6;
        v2 = exception;
        v3 = new android.app.Notification();
        v3 = /* new android.app.Notification(); */ android.app.Notification.<init>(v3);
        v3.icon = v1; // int
        com.hihidev.dev.FloatingService.startForeground(v9, v0, v3);
        goto L_00e4;
        v0 = exception;
        return;
    }

    private void doRegister() {
        v3 = this;
        v0 = new com.hihidev.dev.FloatingService$2();
        v0 = /* new com.hihidev.dev.FloatingService$2(v3); */ com.hihidev.dev.FloatingService$2.<init>(v0, v3);
        v3.rcv = v0; // android.content.BroadcastReceiver
        v0 = new android.content.IntentFilter();
        v0 = /* new android.content.IntentFilter(); */ android.content.IntentFilter.<init>(v0);
        v1 = "com.hihidev.dev.md.SYNC";
        android.content.IntentFilter.addAction(v0, v1);
        v1 = "com.hihidev.dev.APPLY_FLOAT_APPEARANCE";
        android.content.IntentFilter.addAction(v0, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 33;
        if (v1 < v2) goto L_0050;
        v1 = v3.rcv; // android.content.BroadcastReceiver
        v2 = 4;
        // virtual: com.hihidev.dev.FloatingService.registerReceiver -> android.content.Intent
        result = com.hihidev.dev.FloatingService.registerReceiver(v3, v1, v0, v2);
        goto L_0060;
        v1 = v3.rcv; // android.content.BroadcastReceiver
        // virtual: com.hihidev.dev.FloatingService.registerReceiver -> android.content.Intent
        result = com.hihidev.dev.FloatingService.registerReceiver(v3, v1, v0);
        goto L_0060;
        v0 = exception;
        return;
    }

    private int dpToPx(float p0) {
        v3 = this;
        v4 = p0;
        // virtual: com.hihidev.dev.FloatingService.getResources -> android.content.res.Resources
        result = com.hihidev.dev.FloatingService.getResources(v3);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v1 = v4 * v0;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v2 = 1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v1 = result;
        return v1;
    }

    private int dpToPx(int p0) {
        v3 = this;
        v4 = p0;
        // virtual: com.hihidev.dev.FloatingService.getResources -> android.content.res.Resources
        result = com.hihidev.dev.FloatingService.getResources(v3);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v1 = (float) v4;
        v1 = v1 * v0;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v2 = 1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v1 = result;
        return v1;
    }

    private java.lang.String getButtonLabel(int p0) {
        v3 = this;
        v4 = p0;
        v0 = "DelayxPrefs";
        v1 = 0;
        // virtual: com.hihidev.dev.FloatingService.getSharedPreferences -> android.content.SharedPreferences
        result = com.hihidev.dev.FloatingService.getSharedPreferences(v3, v0, v1);
        v0 = result;
        v2 = 2;
        if (v4 != v2) goto L_0026;
        v1 = "Freeze";
        return v1;
        v2 = 3;
        if (v4 != v2) goto L_0050;
        v2 = "ghostMode";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v2, v1);
        v1 = result;
        v2 = 1;
        if (v1 != v2) goto L_0048;
        v2 = "Ghost lag";
        return v2;
        v2 = "Ghost";
        return v2;
        v1 = 7;
        if (v4 != v1) goto L_005e;
        v1 = "Teleport";
        return v1;
        v1 = "";
        return v1;
    }

    private android.graphics.drawable.Drawable getButtonStyle(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v1 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v0, v1);
        if (v4 == null) goto L_0056;
        v1 = "#E60A1628";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        v1 = 2.5f; // 0x40200000
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v3, v1);
        v1 = result;
        v2 = "#00F2FE";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v0, v1, v2);
        goto L_008c;
        v1 = "#E6111827";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        v1 = 1072064102;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v3, v1);
        v1 = result;
        v2 = "#475569";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v0, v1, v2);
        return v0;
    }

    private android.graphics.drawable.Drawable getIconDrawable(int p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = "M607.5,587.5Q660,535 660,460Q660,385 607.5,332.5Q555,280 480,280Q405,280 352.5,332.5Q300,385 300,460Q300,535 352.5,587.5Q405,640 480,640Q555,640 607.5,587.5ZM403.5,536.5Q372,505 372,460Q372,415 403.5,383.5Q435,352 480,352Q525,352 556.5,383.5Q588,415 588,460Q588,505 556.5,536.5Q525,568 480,568Q435,568 403.5,536.5ZM214,678.5Q94,597 40,460Q94,323 214,241.5Q334,160 480,160Q626,160 746,241.5Q866,323 920,460Q866,597 746,678.5Q626,760 480,760Q334,760 214,678.5ZM480,460Z M687.5,620.5Q782,561 832,460Q782,359 687.5,299.5Q593,240 480,240Q367,240 272.5,299.5Q178,359 128,460Q178,561 272.5,620.5Q367,680 480,680Q593,680 687.5,620.5Z";
        v1 = -1;
        v2 = 960.0f; // 0x44700000
        if (v6 == null) goto L_0028;
        v3 = new com.hihidev.dev.FloatingService$VectorIconDrawable();
        v3 = /* new com.hihidev.dev.FloatingService$VectorIconDrawable(v0, v2, v2, v1); */ com.hihidev.dev.FloatingService$VectorIconDrawable.<init>(v3, v0, v2, v2, v1);
        return v3;
        v3 = 2;
        if (v5 != v3) goto L_0040;
        v0 = new com.hihidev.dev.FloatingService$VectorIconDrawable();
        v3 = "M278,598L194,514Q218,491 245.5,472.5Q273,454 302,440L192,363Q169,377 149,393.5Q129,410 109,429L24,344Q39,330 55,316.5Q71,303 88,290L30,249L87,168L873,718L816,800L424,525Q383,533 346,551Q309,569 278,598ZM425,283L290,188Q336,174 383.5,167Q431,160 480,160Q608,160 726,207.5Q844,255 936,344L851,429Q776,357 680,318.5Q584,280 480,280Q466,280 452.5,280.5Q439,281 425,283ZM480,800Q447,800 423.5,776.5Q400,753 400,720Q400,687 423.5,663.5Q447,640 480,640Q513,640 536.5,663.5Q560,687 560,720Q560,753 536.5,776.5Q513,800 480,800Z";
        v0 = /* new com.hihidev.dev.FloatingService$VectorIconDrawable(v3, v2, v2, v1); */ com.hihidev.dev.FloatingService$VectorIconDrawable.<init>(v0, v3, v2, v2, v1);
        return v0;
        v3 = 3;
        if (v5 != v3) goto L_0058;
        v0 = new com.hihidev.dev.FloatingService$VectorIconDrawable();
        v3 = "M312,720Q261,720 214.5,702Q168,684 131,649Q83,604 61.5,542.5Q40,481 40,415Q40,337 78,288.5Q116,240 189,240Q203,240 215.5,242.5Q228,245 241,250L480,339L719,250Q732,245 744.5,242.5Q757,240 771,240Q844,240 882,288.5Q920,337 920,415Q920,481 898.5,542.5Q877,604 829,649Q792,684 745.5,702Q699,720 648,720Q582,720 536,690Q490,660 490,660L470,660Q470,660 424,690Q378,720 312,720ZM312,640Q349,640 381,622.5Q413,605 440,580L520,580Q547,605 579,622.5Q611,640 648,640Q684,640 717.5,627.5Q751,615 777,589Q811,555 825.5,509Q840,463 840,415Q840,374 823,346.5Q806,319 769,320Q766,320 747,324L480,424L213,324Q208,322 202.5,321Q197,320 191,320Q154,320 137,347Q120,374 120,415Q120,464 134.5,510Q149,556 184,590Q210,615 243,627.5Q276,640 312,640ZM361,580Q398,580 419,563.5Q440,547 440,518Q440,469 375.5,424.5Q311,380 239,380Q202,380 181,396.5Q160,413 160,442Q160,491 224.5,535.5Q289,580 361,580ZM355,520Q317,520 272.5,495Q228,470 220,444Q225,442 231.5,440.5Q238,439 245,439Q283,439 327.5,464.5Q372,490 380,516Q375,518 368.5,519Q362,520 355,520ZM599,581Q671,581 735.5,536Q800,491 800,442Q800,413 779.5,396Q759,379 721,379Q649,379 584.5,424Q520,469 520,518Q520,547 541,564Q562,581 599,581ZM605,520Q598,520 592,519Q586,518 581,516Q589,490 633.5,465Q678,440 716,440Q723,440 729,441Q735,442 740,444Q732,470 687.5,495Q643,520 605,520Z";
        v0 = /* new com.hihidev.dev.FloatingService$VectorIconDrawable(v3, v2, v2, v1); */ com.hihidev.dev.FloatingService$VectorIconDrawable.<init>(v0, v3, v2, v2, v1);
        return v0;
        v3 = 7;
        if (v5 != v3) goto L_0074;
        v0 = new com.hihidev.dev.FloatingService$VectorIconDrawable();
        v2 = "M217,34.8a15.94,15.94 0,0 0,-14.82 -1.71C188.15,38.55 159.82,47.71 128,47.71S67.84,38.55 53.79,33.09A16,16 0,0 0,32 48v55.77c0,35.84 9.65,69.65 27.18,95.18 18.16,26.46 42.6,41 68.82,41s50.66,-14.57 68.82,-41C214.35,173.44 224,139.63 224,103.79L224,48A16,16 0,0 0,217 34.8ZM78,133.33A8,8 0,1 1,66 122.66C71.75,116.28 82.18,112 92,112s20.25,4.28 26,10.66A8,8 0,1 1,106 133.33c-2.68,-3 -8.85,-5.33 -14,-5.33S80.64,130.34 78,133.33ZM168.49,181.19a52.9,52.9 0,0 1,-80.9 0A8,8 0,1 1,99.72 170.8a36.89,36.89 0,0 0,56.56 0,8 8,0 0,1 12.17,10.39ZM189.34,134a8,8 0,0 1,-11.3 -0.63c-2.68,-3 -8.85,-5.33 -14,-5.33s-11.36,2.34 -14,5.33A8,8 0,1 1,138 122.66c5.71,-6.38 16.14,-10.66 26,-10.66s20.25,4.28 26,10.66A8,8 0,0 1,189.34 134Z";
        v3 = 256.0f; // 0x43800000
        v0 = /* new com.hihidev.dev.FloatingService$VectorIconDrawable(v2, v3, v3, v1); */ com.hihidev.dev.FloatingService$VectorIconDrawable.<init>(v0, v2, v3, v3, v1);
        return v0;
        v3 = new com.hihidev.dev.FloatingService$VectorIconDrawable();
        v3 = /* new com.hihidev.dev.FloatingService$VectorIconDrawable(v0, v2, v2, v1); */ com.hihidev.dev.FloatingService$VectorIconDrawable.<init>(v3, v0, v2, v2, v1);
        return v3;
    }

    private int getIdFromViewOrLabel(android.widget.TextView p0, java.lang.String p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.btnFreeze; // android.widget.TextView
        v1 = 2;
        if (v5 != v0) goto L_0018;
        return v1;
        v0 = v4.btnGhost; // android.widget.TextView
        v2 = 3;
        if (v5 != v0) goto L_0024;
        return v2;
        v0 = v4.btnTeleSpeed; // android.widget.TextView
        v3 = 7;
        if (v5 != v0) goto L_0030;
        return v3;
        v0 = "Freeze";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v0, v6);
        v0 = result;
        if (v0 == null) goto L_0044;
        return v1;
        v0 = "Ghost";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v0, v6);
        v0 = result;
        if (v0 == null) goto L_0058;
        return v2;
        v0 = "Teleport";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v0, v6);
        v0 = result;
        if (v0 == null) goto L_006c;
        return v3;
        v0 = 0;
        return v0;
    }

    private void initSound() {
        v7 = this;
        v0 = "raw";
        v1 = 0;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 21;
        v4 = 1;
        v5 = 3;
        if (v2 < v3) goto L_006a;
        v2 = new android.media.AudioAttributes$Builder();
        v2 = /* new android.media.AudioAttributes$Builder(); */ android.media.AudioAttributes$Builder.<init>(v2);
        // virtual: android.media.AudioAttributes$Builder.setUsage -> android.media.AudioAttributes$Builder
        result = android.media.AudioAttributes$Builder.setUsage(v2, v4);
        v2 = result;
        v3 = 4;
        // virtual: android.media.AudioAttributes$Builder.setContentType -> android.media.AudioAttributes$Builder
        result = android.media.AudioAttributes$Builder.setContentType(v2, v3);
        v2 = result;
        // virtual: android.media.AudioAttributes$Builder.build -> android.media.AudioAttributes
        result = android.media.AudioAttributes$Builder.build(v2);
        v2 = result;
        v3 = new android.media.SoundPool$Builder();
        v3 = /* new android.media.SoundPool$Builder(); */ android.media.SoundPool$Builder.<init>(v3);
        // virtual: android.media.SoundPool$Builder.setMaxStreams -> android.media.SoundPool$Builder
        result = android.media.SoundPool$Builder.setMaxStreams(v3, v5);
        v3 = result;
        // virtual: android.media.SoundPool$Builder.setAudioAttributes -> android.media.SoundPool$Builder
        result = android.media.SoundPool$Builder.setAudioAttributes(v3, v2);
        v3 = result;
        // virtual: android.media.SoundPool$Builder.build -> android.media.SoundPool
        result = android.media.SoundPool$Builder.build(v3);
        v3 = result;
        v7.soundPool = v3; // android.media.SoundPool
        goto L_0078;
        v2 = new android.media.SoundPool();
        v2 = /* new android.media.SoundPool(v5, v5, v1); */ android.media.SoundPool.<init>(v2, v5, v5, v1);
        v7.soundPool = v2; // android.media.SoundPool
        v2 = v7.soundPool; // android.media.SoundPool
        // virtual: com.hihidev.dev.FloatingService.getResources -> android.content.res.Resources
        result = com.hihidev.dev.FloatingService.getResources(v7);
        v3 = result;
        v5 = "sound_on";
        // virtual: com.hihidev.dev.FloatingService.getPackageName -> java.lang.String
        result = com.hihidev.dev.FloatingService.getPackageName(v7);
        v6 = result;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v3, v5, v0, v6);
        v3 = result;
        // virtual: android.media.SoundPool.load -> int
        result = android.media.SoundPool.load(v2, v7, v3, v4);
        v2 = result;
        v7.soundOnId = v2; // int
        v2 = v7.soundPool; // android.media.SoundPool
        // virtual: com.hihidev.dev.FloatingService.getResources -> android.content.res.Resources
        result = com.hihidev.dev.FloatingService.getResources(v7);
        v3 = result;
        v5 = "sound_off";
        // virtual: com.hihidev.dev.FloatingService.getPackageName -> java.lang.String
        result = com.hihidev.dev.FloatingService.getPackageName(v7);
        v6 = result;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v3, v5, v0, v6);
        v0 = result;
        // virtual: android.media.SoundPool.load -> int
        result = android.media.SoundPool.load(v2, v7, v0, v4);
        v0 = result;
        v7.soundOffId = v0; // int
        goto L_00e8;
        v0 = exception;
        v2 = 0;
        v7.soundPool = v2; // android.media.SoundPool
        v7.soundOnId = v1; // int
        v7.soundOffId = v1; // int
        return;
    }

    private android.widget.TextView makeBtn(java.lang.String p0, int p1, int p2, int p3, int p4, int p5) {
        v17 = this;
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v21 = p3;
        v22 = p4;
        v23 = p5;
        v7 = v17;
        v8 = v21;
        v9 = v22;
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v7); */ android.widget.TextView.<init>(v0, v7);
        v10 = v0;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v7, v9);
        v11 = result;
        v0 = v9 / 8;
        v1 = 15;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v0);
        v0 = result;
        v1 = 10;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v12 = result;
        v0 = v7.floatingButtonFont; // android.graphics.Typeface
        if (v0 == null) goto L_0064;
        goto L_0068;
        v0 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        v13 = 1;
        android.widget.TextView.setTypeface(v10, v0, v13);
        v0 = 17;
        android.widget.TextView.setGravity(v10, v0);
        android.widget.TextView.setSingleLine(v10, v13);
        android.widget.TextView.setMaxLines(v10, v13);
        android.widget.TextView.setClickable(v10, v13);
        android.widget.TextView.setLongClickable(v10, v13);
        v0 = 0;
        android.widget.TextView.setAllCaps(v10, v0);
        android.widget.TextView.setIncludeFontPadding(v10, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        v2 = 4;
        if (v0 < v1) goto L_00be;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v7, v2);
        v0 = result;
        v0 = (float) v0;
        android.widget.TextView.setElevation(v10, v0);
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v7, v2);
        v14 = result;
        android.widget.TextView.setPadding(v10, v14, v14, v14, v14);
        v0 = 0;
        v15 = 7;
        v6 = 3;
        v5 = 2;
        if (v8 != v5) goto L_00e4;
        v0 = v7.onFreeze; // boolean
        v16 = v0;
        goto L_0100;
        if (v8 != v6) goto L_00f4;
        v0 = v7.onGhost; // boolean
        v16 = v0;
        goto L_0100;
        if (v8 != v15) goto L_00fc;
        v0 = v7.onTeleSpeed; // boolean
        v16 = v0;
        // direct: com.hihidev.dev.FloatingService.getButtonLabel -> java.lang.String
        result = com.hihidev.dev.FloatingService.getButtonLabel(v7, v8);
        v3 = result;
        v1 = v17;
        v2 = v10;
        v4 = v16;
        v0 = 2;
        v5 = v23;
        v15 = 3;
        v6 = v12;
        com.hihidev.dev.FloatingService.paintBtn(v1, v2, v3, v4, v5, v6);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 26;
        if (v1 < v2) goto L_013a;
        v1 = 2038;
        v3 = 2038;
        goto L_0142;
        v1 = 2002;
        v3 = 2002;
        v6 = new android.view.WindowManager$LayoutParams();
        v4 = 25428008;
        v5 = -3;
        v2 = 2;
        v0 = v6;
        v1 = v11;
        v15 = 2;
        v2 = v11;
        android.view.WindowManager$LayoutParams.<init>(v0, v1, v2, v3, v4, v5);
        v1 = v6;
        v0 = 51;
        v1.gravity = v0; // int
        v2 = v19;
        v1.x = v2; // int
        v4 = v20;
        v1.y = v4; // int
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 11;
        if (v0 < v5) goto L_018c;
        v0 = 0;
        android.widget.TextView.setLayerType(v10, v15, v0);
        v0 = v7.wm; // android.view.WindowManager
        android.view.WindowManager.addView(v0, v10, v1);
        if (v8 != v15) goto L_01aa;
        v7.addedF = v13; // boolean
        v7.freezeParams = v1; // android.view.WindowManager$LayoutParams
        v7.btnFreeze = v10; // android.widget.TextView
        goto L_01d2;
        v0 = 3;
        if (v8 != v0) goto L_01c0;
        v7.addedG = v13; // boolean
        v7.ghostParams = v1; // android.view.WindowManager$LayoutParams
        v7.btnGhost = v10; // android.widget.TextView
        goto L_01d2;
        v0 = 7;
        if (v8 != v0) goto L_01d2;
        v7.addedTS = v13; // boolean
        v7.teleSpeedParams = v1; // android.view.WindowManager$LayoutParams
        v7.btnTeleSpeed = v10; // android.widget.TextView
        v0 = new com.hihidev.dev.FloatingService$SrcVipButtonTouchListener();
        v0 = /* new com.hihidev.dev.FloatingService$SrcVipButtonTouchListener(v7, v1, v10, v8); */ com.hihidev.dev.FloatingService$SrcVipButtonTouchListener.<init>(v0, v7, v1, v10, v8);
        android.widget.TextView.setOnTouchListener(v10, v0);
        return v10;
        v0 = exception;
        return v10;
    }

    private void paintBtn(android.widget.TextView p0, java.lang.String p1, boolean p2, int p3, int p4) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v19 = p3;
        v20 = p4;
        v1 = v15;
        v2 = v16;
        v3 = v18;
        if (v2 != null) goto L_0028;
        return;
        result = com.hihidev.dev.FloatingService.getIdFromViewOrLabel(v15, v16, v17); // int
        v4 = result;
        // direct: com.hihidev.dev.FloatingService.getButtonLabel -> java.lang.String
        result = com.hihidev.dev.FloatingService.getButtonLabel(v15, v4);
        v5 = result;
        v6 = v19;
        v0 = (float) v6;
        v7 = 100.0f; // 0x42c80000
        v0 /= v7;
        android.widget.TextView.setAlpha(v2, v0);
        android.widget.TextView.setText(v2, v5);
        v0 = 17;
        android.widget.TextView.setGravity(v2, v0);
        v7 = 0;
        android.widget.TextView.setIncludeFontPadding(v2, v7);
        v8 = 1;
        android.widget.TextView.setSingleLine(v2, v8);
        v9 = v1.floatingButtonFont; // android.graphics.Typeface
        if (v9 == null) goto L_0076;
        goto L_007a;
        v9 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v9, v8);
        v9 = new android.graphics.drawable.GradientDrawable();
        v9 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v9);
        android.graphics.drawable.GradientDrawable.setShape(v9, v8);
        v10 = -1;
        v11 = 0;
        if (v3 == null) goto L_00e8;
        v12 = "#F2451A8A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.graphics.drawable.GradientDrawable.setColor(v9, v12);
        v12 = 2.5f; // 0x40200000
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v15, v12);
        v12 = result;
        v13 = "#C084FC";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v14 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v9, v12, v14);
        android.widget.TextView.setTextColor(v2, v10);
        v10 = 10.0f; // 0x41200000
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v12 = result;
        android.widget.TextView.setShadowLayer(v2, v10, v11, v11, v12);
        goto L_0128;
        v12 = "#E62B1055";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.graphics.drawable.GradientDrawable.setColor(v9, v12);
        v12 = 2.0f; // 0x40000000
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v15, v12);
        v12 = result;
        v13 = "#7B40BD";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v9, v12, v13);
        android.widget.TextView.setTextColor(v2, v10);
        android.widget.TextView.setShadowLayer(v2, v11, v11, v11, v7);
        android.widget.TextView.setBackground(v2, v9);
        v10 = v20;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v5);
        v11 = result;
        v12 = 8;
        if (v11 < v12) goto L_0156;
        v11 = 9;
        v12 = v20 + -3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v12);
        v10 = result;
        goto L_0174;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v5);
        v11 = result;
        v12 = 6;
        if (v11 < v12) goto L_0174;
        v11 = 10;
        v12 = v20 + -2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v12);
        v10 = result;
        v11 = (float) v10;
        v12 = 2;
        android.widget.TextView.setTextSize(v2, v12, v11);
        android.widget.TextView.setGravity(v2, v0);
        android.widget.TextView.setIncludeFontPadding(v2, v7);
        v0 = v1.floatingButtonFont; // android.graphics.Typeface
        if (v0 == null) goto L_0196;
        goto L_019a;
        v0 = android.graphics.Typeface.DEFAULT_BOLD; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v0, v8);
        result = android.widget.TextView.getTag(v16); // java.lang.Object
        v0 = result;
        v0 = (v0 instanceof java.lang.Boolean) ? 1 : 0;
        if (v0 == null) goto L_01c0;
        result = android.widget.TextView.getTag(v16); // java.lang.Object
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        goto L_01c2;
        v0 = 0;
        result = java.lang.Boolean.valueOf(v18); // java.lang.Boolean
        v7 = result;
        android.widget.TextView.setTag(v2, v7);
        if (v0 == null) goto L_01e2;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v7 = result;
        if (v7 != v3) goto L_01e2;
        return;
        result = android.widget.TextView.animate(v16); // android.view.ViewPropertyAnimator
        v7 = result;
        android.view.ViewPropertyAnimator.cancel(v7);
        v7 = 50L;
        v11 = 1.0f; // 0x3f800000
        if (v3 == null) goto L_024a;
        v12 = 1064011039;
        android.widget.TextView.setScaleX(v2, v12);
        android.widget.TextView.setScaleY(v2, v12);
        result = android.widget.TextView.animate(v16); // android.view.ViewPropertyAnimator
        v12 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleX(v12, v11);
        v12 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleY(v12, v11);
        v11 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v11, v7, v8);
        v7 = result;
        v8 = new android.view.animation.DecelerateInterpolator();
        v8 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v8);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v7, v8);
        v7 = result;
        android.view.ViewPropertyAnimator.start(v7);
        goto L_0288;
        result = android.widget.TextView.animate(v16); // android.view.ViewPropertyAnimator
        v12 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleX(v12, v11);
        v12 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleY(v12, v11);
        v11 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v11, v7, v8);
        v7 = result;
        v8 = new android.view.animation.DecelerateInterpolator();
        v8 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v8);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v7, v8);
        v7 = result;
        android.view.ViewPropertyAnimator.start(v7);
        goto L_0288;
        v0 = exception;
        return;
    }

    private static android.graphics.Path parseVectorPath(java.lang.String p0) {
        v9 = p0;
        v0 = "createPathFromPathData";
        if (v9 == null) goto L_00f8;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v9);
        v1 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_0026;
        goto L_00f8;
        v1 = com.hihidev.dev.FloatingService.PATH_CACHE; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v9);
        v2 = result;
        v2 = (android.graphics.Path) v0;
        if (v2 == null) goto L_003c;
        return v2;
        v3 = 0;
        v4 = 0;
        v5 = 1;
        v6 = "androidx.core.graphics.PathParser";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v6);
        v6 = result;
        v7 = new java.lang.Class[v5];
        v8 = java.lang.String.class;
        v0[v7] = v8;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v6, v0, v7);
        v7 = result;
        java.lang.reflect.Method.setAccessible(v7, v5);
        v8 = new java.lang.Object[v5];
        v0[v8] = v9;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v7, v3, v8);
        v8 = result;
        v8 = (android.graphics.Path) v0;
        if (v8 == null) goto L_008a;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v9, v8);
        return v8;
        goto L_00de;
        v1 = exception;
        v6 = "android.util.PathParser";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v6);
        v6 = result;
        v7 = new java.lang.Class[v5];
        v8 = java.lang.String.class;
        v0[v7] = v8;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v6, v0, v7);
        v0 = result;
        java.lang.reflect.Method.setAccessible(v0, v5);
        v5 = new java.lang.Object[v5];
        v0[v5] = v9;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v5);
        v3 = result;
        v3 = (android.graphics.Path) v0;
        if (v3 == null) goto L_00dc;
        v4 = com.hihidev.dev.FloatingService.PATH_CACHE; // static java.util.Map
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v4, v9, v3);
        return v3;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        return v0;
        v0 = exception;
        v3 = new android.graphics.Path();
        v3 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v3);
        return v3;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        return v0;
    }

    private void playSound(boolean p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.soundPool; // android.media.SoundPool
        if (v0 != null) goto L_0012;
        return;
        if (v9 == null) goto L_001e;
        v1 = v8.soundOnId; // int
        goto L_0022;
        v1 = v8.soundOffId; // int
        v7 = v1;
        if (v7 != null) goto L_002a;
        return;
        v2 = 1.0f; // 0x3f800000
        v3 = 1.0f; // 0x3f800000
        v4 = 1;
        v5 = 0;
        v6 = 1.0f; // 0x3f800000
        v1 = v7;
        result = android.media.SoundPool.play(v0, v1, v2, v3, v4, v5, v6); // int
        goto L_0048;
        v0 = exception;
        return;
    }

    private void removeCensorBar() {
        v2 = this;
        v0 = v2.censorBarView; // android.view.View
        if (v0 == null) goto L_002c;
        v1 = v2.wm; // android.view.WindowManager
        if (v1 == null) goto L_002c;
        android.view.WindowManager.removeView(v1, v0);
        goto L_0020;
        v0 = exception;
        v0 = 0;
        v2.censorBarView = v0; // android.view.View
        v2.censorBarParams = v0; // android.view.WindowManager$LayoutParams
        return;
    }

    private void rm(android.view.View p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v3 == null) goto L_002a;
        if (v2 != null) goto L_0018;
        goto L_002a;
        v0 = v1.wm; // android.view.WindowManager
        android.view.WindowManager.removeView(v0, v2);
        goto L_0028;
        v0 = exception;
        return;
        return;
    }

    private void saveAllStates() {
        v4 = this;
        v0 = "DelayxPrefs";
        v1 = 0;
        // virtual: com.hihidev.dev.FloatingService.getSharedPreferences -> android.content.SharedPreferences
        result = com.hihidev.dev.FloatingService.getSharedPreferences(v4, v0, v1);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = v4.freezeParams; // android.view.WindowManager$LayoutParams
        if (v2 == null) goto L_0048;
        v2 = v2.x; // int
        v3 = "iconPosX1";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.freezeParams; // android.view.WindowManager$LayoutParams
        v2 = v2.y; // int
        v3 = "iconPosY1";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.ghostParams; // android.view.WindowManager$LayoutParams
        if (v2 == null) goto L_0074;
        v2 = v2.x; // int
        v3 = "iconPosX2";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.ghostParams; // android.view.WindowManager$LayoutParams
        v2 = v2.y; // int
        v3 = "iconPosY2";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.teleSpeedParams; // android.view.WindowManager$LayoutParams
        if (v2 == null) goto L_00a0;
        v2 = v2.x; // int
        v3 = "iconPosX3";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.teleSpeedParams; // android.view.WindowManager$LayoutParams
        v2 = v2.y; // int
        v3 = "iconPosY3";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.onFreeze; // boolean
        v3 = "stateFreeze";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v3, v2);
        v2 = v4.onGhost; // boolean
        v3 = "stateGhost";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v3, v2);
        v2 = v4.onTeleSpeed; // boolean
        v3 = "stateTeleSpeed";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v3, v2);
        v2 = v4.isLocked1; // boolean
        v3 = "isLocked1";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v3, v2);
        v2 = v4.isLocked2; // boolean
        v3 = "isLocked2";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v3, v2);
        v2 = v4.isLocked3; // boolean
        v3 = "isLocked3";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v3, v2);
        v2 = v4.timerMode1; // int
        v3 = "timerMode1";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.timerMode2; // int
        v3 = "timerMode2";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        v2 = v4.timerMode3; // int
        v3 = "timerMode3";
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v3, v2);
        android.content.SharedPreferences$Editor.apply(v1);
        return;
    }

    private void scheduleFloatingIntegrityCheck() {
        v3 = this;
        v0 = new java.lang.Thread();
        v1 = new com.hihidev.dev.FloatingService$6();
        v1 = /* new com.hihidev.dev.FloatingService$6(v3); */ com.hihidev.dev.FloatingService$6.<init>(v1, v3);
        v2 = "floating-action-integrity";
        v0 = /* new java.lang.Thread(v1, v2); */ java.lang.Thread.<init>(v0, v1, v2);
        java.lang.Thread.start(v0);
        return;
    }

    private void sendToMyVpn(java.lang.String p0, boolean p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = "DelayxPrefs";
        v1 = 0;
        // virtual: com.hihidev.dev.FloatingService.getSharedPreferences -> android.content.SharedPreferences
        result = com.hihidev.dev.FloatingService.getSharedPreferences(v8, v0, v1);
        v0 = result;
        v2 = "teleMode";
        v3 = 1;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v2, v3);
        v2 = result;
        v3 = "freezeMode";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v3, v1);
        v4 = result;
        v5 = "ghostMode";
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v0, v5, v1);
        v1 = result;
        v6 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        if (v6 == null) goto L_00dc;
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        v3.teleMode = v2; // int
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        v3.freezeMode = v4; // int
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        v3.ghostMode = v1; // int
        v3 = "com.hihidev.dev.md.f1";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v9);
        v3 = result;
        if (v3 == null) goto L_008e;
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        com.hihidev.dev.MyVpnService.setFreezeState(v3, v10);
        com.hihidev.dev.NativeBridge.setFreezeEnabledSafe(v10);
        goto L_00da;
        v3 = "com.hihidev.dev.md.g1";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v9);
        v3 = result;
        if (v3 == null) goto L_00ac;
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        v3.ghost = v10; // boolean
        goto L_00da;
        v3 = "com.hihidev.dev.md.tk";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v9);
        v3 = result;
        if (v3 == null) goto L_00da;
        if (v10 == null) goto L_00d0;
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        com.hihidev.dev.MyVpnService._enableTele(v3, v2);
        goto L_00da;
        v3 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        com.hihidev.dev.MyVpnService._disableTele(v3);
        return;
        v6 = new android.content.Intent();
        v7 = com.hihidev.dev.MyVpnService.class;
        v6 = /* new android.content.Intent(v8, v7); */ android.content.Intent.<init>(v6, v8, v7);
        // virtual: android.content.Intent.setAction -> android.content.Intent
        result = android.content.Intent.setAction(v6, v9);
        v7 = "enabled";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v6, v7, v10);
        v7 = "MODE";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v6, v7, v2);
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v6, v3, v4);
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v6, v5, v1);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 26;
        if (v3 < v5) goto L_012a;
        // virtual: com.hihidev.dev.FloatingService.startForegroundService -> android.content.ComponentName
        result = com.hihidev.dev.FloatingService.startForegroundService(v8, v6);
        goto L_0136;
        // virtual: com.hihidev.dev.FloatingService.startService -> android.content.ComponentName
        result = com.hihidev.dev.FloatingService.startService(v8, v6);
        goto L_0136;
        v3 = exception;
        return;
    }

    private void showConfigPopup(int p0) {
        v42 = this;
        v43 = p0;
        v13 = v42;
        v14 = v43;
        com.hihidev.dev.FloatingService.closeConfigPopup(v42);
        v13.popupIconIdForLock = v14; // int
        v0 = 3;
        v1 = 2;
        if (v14 != v1) goto L_002a;
        v2 = v13.timerMode1; // int
        goto L_003a;
        if (v14 != v0) goto L_0036;
        v2 = v13.timerMode2; // int
        goto L_003a;
        v2 = v13.timerMode3; // int
        v15 = v2;
        if (v15 <= 0) goto L_0046;
        v3 = v15;
        goto L_004e;
        v2 = 300;
        v3 = 300;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 26;
        if (v2 < v4) goto L_0066;
        v2 = 2038;
        v19 = 2038;
        goto L_006e;
        v2 = 2002;
        v19 = 2002;
        v2 = new android.view.WindowManager$LayoutParams();
        v4 = 220;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v4);
        v17 = result;
        v18 = -2;
        v20 = 17039392;
        v21 = -3;
        v16 = v2;
        android.view.WindowManager$LayoutParams.<init>(v16, v17, v18, v19, v20, v21);
        v13.configPopupParams = v2; // android.view.WindowManager$LayoutParams
        v4 = 17;
        v2.gravity = v4; // int
        v2 = new com.hihidev.dev.FloatingService$DraggableLayout();
        v2 = /* new com.hihidev.dev.FloatingService$DraggableLayout(v13, v13); */ com.hihidev.dev.FloatingService$DraggableLayout.<init>(v2, v13, v13);
        v12 = v2;
        v2 = v13.configPopupParams; // android.view.WindowManager$LayoutParams
        com.hihidev.dev.FloatingService$DraggableLayout.setParams(v12, v2);
        v2 = 1;
        com.hihidev.dev.FloatingService$DraggableLayout.setOrientation(v12, v2);
        com.hihidev.dev.FloatingService$DraggableLayout.setFocusableInTouchMode(v12, v2);
        v5 = 1.8367099231598242e-40f; // 0x00020000
        com.hihidev.dev.FloatingService$DraggableLayout.setDescendantFocusability(v12, v5);
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        v10 = v5;
        v5 = -15394776;
        android.graphics.drawable.GradientDrawable.setColor(v10, v5);
        v5 = 16;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v5);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v10, v6);
        v6 = -13680705;
        android.graphics.drawable.GradientDrawable.setStroke(v10, v1, v6);
        com.hihidev.dev.FloatingService$DraggableLayout.setBackground(v12, v10);
        v6 = 12;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v7 = result;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v8 = result;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v9 = result;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v6 = result;
        com.hihidev.dev.FloatingService$DraggableLayout.setPadding(v12, v7, v8, v9, v6);
        v6 = new android.widget.RelativeLayout();
        v6 = /* new android.widget.RelativeLayout(v13); */ android.widget.RelativeLayout.<init>(v6, v13);
        v9 = v6;
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v6, v13);
        v8 = v6;
        v6 = "Chế độ";
        android.widget.TextView.setText(v8, v6);
        v6 = -6577459;
        android.widget.TextView.setTextColor(v8, v6);
        v7 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v8, v1, v7);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v11, v13);
        v0 = "�";
        android.widget.TextView.setText(v11, v0);
        v0 = -1618884;
        android.widget.TextView.setTextColor(v11, v0);
        v0 = 14.0f; // 0x41600000
        android.widget.TextView.setTextSize(v11, v1, v0);
        v0 = 10;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v0);
        v6 = result;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v0);
        v5 = result;
        v0 = 0;
        android.widget.TextView.setPadding(v11, v6, v0, v5, v0);
        v5 = new android.widget.RelativeLayout$LayoutParams();
        v6 = -2;
        v5 = /* new android.widget.RelativeLayout$LayoutParams(v6, v6); */ android.widget.RelativeLayout$LayoutParams.<init>(v5, v6, v6);
        v2 = 9;
        android.widget.RelativeLayout$LayoutParams.addRule(v5, v2);
        v2 = 15;
        android.widget.RelativeLayout$LayoutParams.addRule(v5, v2);
        v1 = new android.widget.RelativeLayout$LayoutParams();
        v1 = /* new android.widget.RelativeLayout$LayoutParams(v6, v6); */ android.widget.RelativeLayout$LayoutParams.<init>(v1, v6, v6);
        v6 = 11;
        android.widget.RelativeLayout$LayoutParams.addRule(v1, v6);
        android.widget.RelativeLayout$LayoutParams.addRule(v1, v2);
        android.widget.RelativeLayout.addView(v9, v8, v5);
        android.widget.RelativeLayout.addView(v9, v11, v1);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v13); */ android.widget.LinearLayout.<init>(v6, v13);
        android.widget.LinearLayout.setOrientation(v6, v0);
        v2 = 2.0f; // 0x40000000
        android.widget.LinearLayout.setWeightSum(v6, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v7 = 32;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v7);
        v7 = result;
        v4 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v4, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v4, v7);
        v7 = v2;
        v2 = 6;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v2);
        v4 = result;
        v28 = v1;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v2);
        v1 = result;
        android.widget.LinearLayout$LayoutParams.setMargins(v7, v0, v4, v0, v1);
        android.widget.LinearLayout.setLayoutParams(v6, v7);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v1, v13);
        v4 = v1;
        v1 = "Thư�";
        android.widget.TextView.setText(v4, v1);
        android.widget.TextView.setAllCaps(v4, v0);
        v1 = 17;
        android.widget.TextView.setGravity(v4, v1);
        v1 = 12.0f; // 0x41400000
        v2 = 2;
        android.widget.TextView.setTextSize(v4, v2, v1);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v2 = 1.0f; // 0x3f800000
        v30 = v5;
        v5 = -1;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v0, v5, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v0, v5, v2);
        v5 = v1;
        v1 = 6;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v1);
        v1 = result;
        android.widget.LinearLayout$LayoutParams.setMargins(v5, v0, v0, v1, v0);
        android.widget.TextView.setLayoutParams(v4, v5);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v1, v13);
        v2 = "Hẹn g";
        android.widget.TextView.setText(v1, v2);
        android.widget.TextView.setAllCaps(v1, v0);
        v2 = 17;
        android.widget.TextView.setGravity(v1, v2);
        v0 = 2;
        v2 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v1, v0, v2);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v31 = v5;
        v32 = v7;
        v2 = 1.0f; // 0x3f800000
        v5 = -1;
        v7 = 0;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v7, v5, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v7, v5, v2);
        v7 = v0;
        android.widget.TextView.setLayoutParams(v1, v7);
        android.widget.LinearLayout.addView(v6, v4);
        android.widget.LinearLayout.addView(v6, v1);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v5 = v0;
        v0 = -13408513;
        android.graphics.drawable.GradientDrawable.setColor(v5, v0);
        v2 = 8;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v2);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v0);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v2 = -14276288;
        android.graphics.drawable.GradientDrawable.setColor(v0, v2);
        v36 = v1;
        v2 = 8;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v2);
        v1 = result;
        v1 = (float) v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v1);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v13); */ android.widget.LinearLayout.<init>(v1, v13);
        v2 = v1;
        v1 = 1;
        android.widget.LinearLayout.setOrientation(v2, v1);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v13); */ android.widget.LinearLayout.<init>(v1, v13);
        v37 = v0;
        v0 = 0;
        android.widget.LinearLayout.setOrientation(v1, v0);
        v0 = 16;
        android.widget.LinearLayout.setGravity(v1, v0);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v38 = v2;
        v39 = v4;
        v2 = -1;
        v4 = -2;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v4);
        v4 = v0;
        v0 = 8;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v0);
        v0 = result;
        v34 = v5;
        v2 = 2;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v2);
        v5 = result;
        v2 = 0;
        android.widget.LinearLayout$LayoutParams.setMargins(v4, v2, v0, v2, v5);
        android.widget.LinearLayout.setLayoutParams(v1, v4);
        v0 = new android.widget.TextView();
        v0 = /* new android.widget.TextView(v13); */ android.widget.TextView.<init>(v0, v13);
        v5 = v0;
        v0 = "Khóa vị ";
        android.widget.TextView.setText(v5, v0);
        v0 = -6577459;
        android.widget.TextView.setTextColor(v5, v0);
        v0 = 12.0f; // 0x41400000
        v2 = 2;
        android.widget.TextView.setTextSize(v5, v2, v0);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v17 = v4;
        v23 = v6;
        v2 = 1.0f; // 0x3f800000
        v4 = -2;
        v6 = 0;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v6, v4, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v6, v4, v2);
        v6 = v0;
        android.widget.TextView.setLayoutParams(v5, v6);
        v0 = new android.widget.RelativeLayout();
        v0 = /* new android.widget.RelativeLayout(v13); */ android.widget.RelativeLayout.<init>(v0, v13);
        v4 = v0;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v2 = 36;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v2);
        v2 = result;
        v25 = v6;
        v6 = 20;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v6 = result;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v6);
        v6 = v0;
        android.widget.RelativeLayout.setLayoutParams(v4, v6);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v2 = v0;
        v0 = 10;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v0);
        v0 = result;
        v0 = (float) v0;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v0);
        v0 = 0;
        v20 = v0;
        v0 = 2;
        if (v14 != v0) goto L_04a8;
        v0 = v13.isLocked1; // boolean
        v20 = v0;
        goto L_04c8;
        v0 = 3;
        if (v14 != v0) goto L_04ba;
        v0 = v13.isLocked2; // boolean
        v20 = v0;
        goto L_04c8;
        v0 = 7;
        if (v14 != v0) goto L_04c8;
        v0 = v13.isLocked3; // boolean
        v20 = v0;
        if (v20 == null) goto L_04d6;
        v0 = -13408513;
        goto L_04dc;
        v0 = -14276288;
        android.graphics.drawable.GradientDrawable.setColor(v2, v0);
        android.widget.RelativeLayout.setBackground(v4, v2);
        v0 = new android.view.View();
        v0 = /* new android.view.View(v13); */ android.view.View.<init>(v0, v13);
        v16 = v6;
        v6 = new android.widget.RelativeLayout$LayoutParams();
        v26 = v7;
        v29 = v8;
        v7 = 16;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v7);
        v8 = result;
        v33 = v9;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v7);
        v9 = result;
        v6 = /* new android.widget.RelativeLayout$LayoutParams(v8, v9); */ android.widget.RelativeLayout$LayoutParams.<init>(v6, v8, v9);
        v9 = v6;
        v6 = 15;
        android.widget.RelativeLayout$LayoutParams.addRule(v9, v6);
        v6 = 2;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v6 = result;
        v9.leftMargin = v6; // int
        android.view.View.setLayoutParams(v0, v9);
        v6 = new android.graphics.drawable.GradientDrawable();
        v6 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v6);
        v8 = v6;
        v6 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v8, v6);
        v6 = -1;
        android.graphics.drawable.GradientDrawable.setColor(v8, v6);
        android.view.View.setBackground(v0, v8);
        if (v20 == null) goto L_057a;
        v6 = 16;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v13, v6);
        v6 = result;
        v6 = (float) v6;
        android.view.View.setTranslationX(v0, v6);
        android.widget.RelativeLayout.addView(v4, v0);
        v6 = new com.hihidev.dev.FloatingService$8();
        v6 = /* new com.hihidev.dev.FloatingService$8(v13, v14, v2, v0); */ com.hihidev.dev.FloatingService$8.<init>(v6, v13, v14, v2, v0);
        android.widget.RelativeLayout.setOnClickListener(v4, v6);
        android.widget.LinearLayout.addView(v1, v5);
        android.widget.LinearLayout.addView(v1, v4);
        v6 = new com.hihidev.dev.FloatingService$9();
        v21 = v0;
        v18 = v37;
        v0 = v6;
        v24 = v15;
        v22 = v28;
        v7 = v36;
        v15 = v1;
        v1 = v42;
        v28 = v2;
        v27 = v38;
        v2 = v27;
        v36 = v4;
        v35 = v39;
        v4 = v43;
        v37 = v5;
        v5 = v35;
        com.hihidev.dev.FloatingService$9.<init>(v0, v1, v2, v3, v4, v5);
        v0 = v11;
        v11 = v6;
        v1 = new com.hihidev.dev.FloatingService$10();
        v4 = v1;
        v5 = v42;
        v2 = v23;
        v23 = v16;
        v16 = v25;
        v6 = v43;
        v25 = v32;
        v32 = v26;
        v26 = v7;
        v7 = v35;
        v38 = v8;
        v8 = v18;
        v39 = v3;
        v3 = v33;
        v33 = v9;
        v9 = v26;
        v40 = v10;
        v10 = v34;
        v41 = v15;
        v15 = v12;
        v12 = v27;
        com.hihidev.dev.FloatingService$10.<init>(v4, v5, v6, v7, v8, v9, v10, v11, v12);
        v4 = new com.hihidev.dev.FloatingService$11();
        v4 = /* new com.hihidev.dev.FloatingService$11(v13, v14, v1); */ com.hihidev.dev.FloatingService$11.<init>(v4, v13, v14, v1);
        v5 = v35;
        android.widget.TextView.setOnClickListener(v5, v4);
        v4 = new com.hihidev.dev.FloatingService$12();
        v4 = /* new com.hihidev.dev.FloatingService$12(v13, v14, v1); */ com.hihidev.dev.FloatingService$12.<init>(v4, v13, v14, v1);
        v6 = v26;
        android.widget.TextView.setOnClickListener(v6, v4);
        v4 = new com.hihidev.dev.FloatingService$13();
        v4 = /* new com.hihidev.dev.FloatingService$13(v13); */ com.hihidev.dev.FloatingService$13.<init>(v4, v13);
        android.widget.TextView.setOnClickListener(v0, v4);
        com.hihidev.dev.FloatingService$DraggableLayout.addView(v15, v3);
        com.hihidev.dev.FloatingService$DraggableLayout.addView(v15, v2);
        v4 = v27;
        com.hihidev.dev.FloatingService$DraggableLayout.addView(v15, v4);
        v7 = v41;
        com.hihidev.dev.FloatingService$DraggableLayout.addView(v15, v7);
        java.lang.Runnable.run(v1);
        v13.configPopupView = v15; // android.view.View
        v8 = v13.wm; // android.view.WindowManager
        v9 = v13.configPopupParams; // android.view.WindowManager$LayoutParams
        android.view.WindowManager.addView(v8, v15, v9);
        return;
    }

    private void startTimerAutoOff(int p0) {
        v0 = 262;
        noxid.fox.sckit.VMPPBridge.i_I_V(v0, this, p0);
        return;
    }

    private void syncFloatingButtonVisibility() {
        v0 = 269;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void triggerCustomVibration(int p0, boolean p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = "DelayxPrefs";
        v1 = 0;
        // virtual: com.hihidev.dev.FloatingService.getSharedPreferences -> android.content.SharedPreferences
        result = com.hihidev.dev.FloatingService.getSharedPreferences(v5, v0, v1);
        v0 = result;
        v1 = 1;
        v2 = "btn_";
        if (v7 == null) goto L_005e;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v6);
        v2 = "_vibrate_start";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        goto L_0090;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v6);
        v2 = "_vibrate_end";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        if (v1 == null) goto L_00bc;
        v2 = "vibrator";
        // virtual: com.hihidev.dev.FloatingService.getSystemService -> java.lang.Object
        result = com.hihidev.dev.FloatingService.getSystemService(v5, v2);
        v2 = result;
        v2 = (android.os.Vibrator) v0;
        if (v2 == null) goto L_00bc;
        v3 = 35L;
        android.os.Vibrator.vibrate(v2, v3, v4);
        goto L_00bc;
        v0 = exception;
        return;
    }

    private void updateButtonLayout(android.widget.TextView p0, android.view.WindowManager$LayoutParams p1, int p2, boolean p3, int p4, int p5) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        v14 = p4;
        v15 = p5;
        if (v10 == null) goto L_0082;
        if (v11 != null) goto L_0028;
        goto L_0082;
        v0 = 75;
        // direct: com.hihidev.dev.FloatingService.dpToPx -> int
        result = com.hihidev.dev.FloatingService.dpToPx(v9, v0);
        v1 = result;
        v11.width = v1; // int
        v11.height = v1; // int
        v8 = 13;
        v2 = 2;
        v3 = (float) v8;
        android.widget.TextView.setTextSize(v10, v2, v3);
        v2 = (float) v15;
        v3 = 100.0f; // 0x42c80000
        v2 /= v3;
        android.widget.TextView.setAlpha(v10, v2);
        v2 = v9.wm; // android.view.WindowManager
        android.view.WindowManager.updateViewLayout(v2, v10, v11);
        goto L_0068;
        v2 = exception;
        // direct: com.hihidev.dev.FloatingService.getButtonLabel -> java.lang.String
        result = com.hihidev.dev.FloatingService.getButtonLabel(v9, v12);
        v4 = result;
        v2 = v9;
        v3 = v10;
        v5 = v13;
        v6 = v15;
        v7 = v8;
        com.hihidev.dev.FloatingService.paintBtn(v2, v3, v4, v5, v6, v7);
        return;
        return;
    }

    private void updateTimerSetting(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 2;
        if (v2 != v0) goto L_001a;
        v1.timerMode1 = v3; // int
        goto L_0032;
        v0 = 3;
        if (v2 != v0) goto L_0028;
        v1.timerMode2 = v3; // int
        goto L_0032;
        v0 = 7;
        if (v2 != v0) goto L_0032;
        v1.timerMode3 = v3; // int
        com.hihidev.dev.FloatingService.saveAllStates(v1);
        return;
    }

    private void verifyNativeStateInBackground() {
        v3 = this;
        v0 = new java.lang.Thread();
        v1 = new com.hihidev.dev.FloatingService$1();
        v1 = /* new com.hihidev.dev.FloatingService$1(v3); */ com.hihidev.dev.FloatingService$1.<init>(v1, v3);
        v2 = "floating-native-gate";
        v0 = /* new java.lang.Thread(v1, v2); */ java.lang.Thread.<init>(v0, v1, v2);
        java.lang.Thread.start(v0);
        return;
    }

    public void method_43901() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_43902() {
        v0 = 274;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    public void method_43903() {
        v0 = 297;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    public void method_43904() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // direct: com.hihidev.dev.FloatingService.authenticatedServiceGate -> boolean
        result = com.hihidev.dev.FloatingService.authenticatedServiceGate(v1);
        v0 = result;
        if (v0 != null) goto L_0026;
        com.hihidev.dev.FloatingService.stopSelf(v1, v4);
        v0 = 2;
        return v0;
        if (v2 == null) goto L_0030;
        com.hihidev.dev.FloatingService.applyAppearanceIntent(v1, v2);
        com.hihidev.dev.FloatingService.syncFloatingButtonVisibility(v1);
        v0 = 1;
        return v0;
    }

}
