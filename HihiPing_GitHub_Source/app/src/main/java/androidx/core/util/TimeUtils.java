package androidx.core.util;

// Decompiled from: Landroidx/core/util/TimeUtils;
public final class TimeUtils {

    // --- Static Fields ---
    public static final int HUNDRED_DAY_FIELD_LEN;
    private static final int SECONDS_PER_DAY;
    private static final int SECONDS_PER_HOUR;
    private static final int SECONDS_PER_MINUTE;
    private static char[] sFormatStr;
    private static final java.lang.Object sFormatSync;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.util.TimeUtils.sFormatSync = v0; // static java.lang.Object
        v0 = 24;
        v0 = new char[v0];
        androidx.core.util.TimeUtils.sFormatStr = v0; // static char[]
        return;
    }

    private void TimeUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static int accumField(int p0, int p1, boolean p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = 99;
        if (v1 > v0) goto L_0052;
        if (v3 == null) goto L_0024;
        v0 = 3;
        if (v4 < v0) goto L_0024;
        goto L_0052;
        v0 = 9;
        if (v1 > v0) goto L_004c;
        if (v3 == null) goto L_0038;
        v0 = 2;
        if (v4 < v0) goto L_0038;
        goto L_004c;
        if (v3 != null) goto L_0046;
        if (v1 <= 0) goto L_0042;
        goto L_0046;
        v0 = 0;
        return v0;
        v0 = v2 + 1;
        return v0;
        v0 = v2 + 2;
        return v0;
        v0 = v2 + 3;
        return v0;
    }

    public static void formatDuration(long p0, long p1, java.io.PrintWriter p2) {
        v3 = v0;
        v5 = v0;
        v7 = p2;
        v0 = 0L;
        v2 = cmp-long(v3, v0);
        if (v2 != null) goto L_0026;
        v0 = "--";
        java.io.PrintWriter.print(v7, v0);
        return;
        v0 = v3 - v5;
        v2 = 0;
        androidx.core.util.TimeUtils.formatDuration(v0, v1, v7, v2);
        return;
    }

    public static void formatDuration(long p0, java.io.PrintWriter p1) {
        v1 = v0;
        v3 = p1;
        v0 = 0;
        androidx.core.util.TimeUtils.formatDuration(v1, v2, v3, v0);
        return;
    }

    public static void formatDuration(long p0, java.io.PrintWriter p1, int p2) {
        v5 = v0;
        v7 = p1;
        v8 = p2;
        v0 = androidx.core.util.TimeUtils.sFormatSync; // static java.lang.Object
        synchronized (v0) {
        // static: androidx.core.util.TimeUtils.formatDurationLocked -> int
        result = androidx.core.util.TimeUtils.formatDurationLocked(v5, v6, v8);
        v1 = result;
        v2 = new java.lang.String();
        v3 = androidx.core.util.TimeUtils.sFormatStr; // static char[]
        v4 = 0;
        v2 = /* new java.lang.String(v3, v4, v1); */ java.lang.String.<init>(v2, v3, v4, v1);
        java.io.PrintWriter.print(v7, v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void formatDuration(long p0, java.lang.StringBuilder p1) {
        v4 = v0;
        v6 = p1;
        v0 = androidx.core.util.TimeUtils.sFormatSync; // static java.lang.Object
        synchronized (v0) {
        v1 = 0;
        // static: androidx.core.util.TimeUtils.formatDurationLocked -> int
        result = androidx.core.util.TimeUtils.formatDurationLocked(v4, v5, v1);
        v2 = result;
        v3 = androidx.core.util.TimeUtils.sFormatStr; // static char[]
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v3, v1, v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private static int formatDurationLocked(long p0, int p1) {
        v11 = v1;
        v29 = p1;
        v0 = v0;
        v2 = v29;
        v3 = androidx.core.util.TimeUtils.sFormatStr; // static char[]
        v3 = v3.length;
        if (v3 >= v2) goto L_0022;
        v3 = new char[v2];
        androidx.core.util.TimeUtils.sFormatStr = v3; // static char[]
        v3 = androidx.core.util.TimeUtils.sFormatStr; // static char[]
        v4 = 32;
        v5 = 0L;
        v7 = cmp-long(v0, v5);
        if (v7 != null) goto L_0054;
        v5 = 0;
        v2 = v2 + -1;
        if (v5 >= v2) goto L_0046;
        v0[v3] = v4;
        goto L_003c;
        v4 = 48;
        v0[v3] = v4;
        v4 = v5 + 1;
        return v4;
        v7 = cmp-long(v0, v5);
        if (v7 <= 0) goto L_0064;
        v5 = 43;
        v10 = v5;
        goto L_006c;
        v5 = 45;
        v0 = -v0;
        v10 = v5;
        v5 = 1000L;
        v7 = v0 % v5;
        v11 = (int) v7;
        v5 = v0 / v5;
        v5 = (double) v5;
        // static: java.lang.Math.floor -> double
        result = java.lang.Math.floor(v5, v6);
        v5 = result;
        v5 = (int) v5;
        v6 = 0;
        v7 = 0;
        v8 = 0;
        v9 = 86400;
        if (v5 <= v9) goto L_00a4;
        v6 = v5 / v9;
        v9 = v9 * v6;
        v5 -= v9;
        v12 = v6;
        goto L_00a6;
        v12 = v6;
        v6 = 3600;
        if (v5 <= v6) goto L_00bc;
        v7 = v5 / 3600;
        v6 = v7 * 3600;
        v5 -= v6;
        v13 = v7;
        goto L_00be;
        v13 = v7;
        v6 = 60;
        if (v5 <= v6) goto L_00d6;
        v8 = v5 / 60;
        v6 = v8 * 60;
        v5 -= v6;
        v14 = v5;
        v15 = v8;
        goto L_00da;
        v14 = v5;
        v15 = v8;
        v5 = 0;
        v16 = 3;
        v9 = 2;
        v8 = 0;
        v7 = 1;
        if (v2 == null) goto L_0152;
        // static: androidx.core.util.TimeUtils.accumField -> int
        result = androidx.core.util.TimeUtils.accumField(v12, v7, v8, v8);
        v6 = result;
        if (v6 <= 0) goto L_00f8;
        v8 = 1;
        // static: androidx.core.util.TimeUtils.accumField -> int
        result = androidx.core.util.TimeUtils.accumField(v13, v7, v8, v9);
        v8 = result;
        v6 += v8;
        if (v6 <= 0) goto L_010a;
        v8 = 1;
        goto L_010c;
        v8 = 0;
        // static: androidx.core.util.TimeUtils.accumField -> int
        result = androidx.core.util.TimeUtils.accumField(v15, v7, v8, v9);
        v8 = result;
        v6 += v8;
        if (v6 <= 0) goto L_011e;
        v8 = 1;
        goto L_0120;
        v8 = 0;
        // static: androidx.core.util.TimeUtils.accumField -> int
        result = androidx.core.util.TimeUtils.accumField(v14, v7, v8, v9);
        v8 = result;
        v6 += v8;
        if (v6 <= 0) goto L_0132;
        v8 = 3;
        goto L_0134;
        v8 = 0;
        // static: androidx.core.util.TimeUtils.accumField -> int
        result = androidx.core.util.TimeUtils.accumField(v11, v9, v7, v8);
        v8 = result;
        v8 += v7;
        v6 += v8;
        if (v6 >= v2) goto L_0152;
        v0[v3] = v4;
        v5 = v5 + 1;
        v6 = v6 + 1;
        goto L_0140;
        v0[v3] = v10;
        v17 = v5 + 1;
        v8 = v17;
        if (v2 == null) goto L_0166;
        v4 = 1;
        goto L_0168;
        v4 = 0;
        v18 = v4;
        v6 = 100;
        v19 = 0;
        v20 = 0;
        v4 = v3;
        v5 = v12;
        v21 = 1;
        v7 = v17;
        v22 = v8;
        v23 = 0;
        v8 = v19;
        v19 = 2;
        v9 = v20;
        result = androidx.core.util.TimeUtils.printField(v4, v5, v6, v7, v8, v9); // int
        v9 = result;
        v6 = 104;
        v8 = v22;
        if (v9 == v8) goto L_01b2;
        v17 = 1;
        goto L_01b6;
        v17 = 0;
        if (v18 == null) goto L_01c0;
        v20 = 2;
        goto L_01c4;
        v20 = 0;
        v4 = v3;
        v5 = v13;
        v7 = v9;
        v24 = v8;
        v8 = v17;
        v17 = v9;
        v9 = v20;
        result = androidx.core.util.TimeUtils.printField(v4, v5, v6, v7, v8, v9); // int
        v9 = result;
        v6 = 109;
        v8 = v24;
        if (v9 == v8) goto L_01f4;
        v17 = 1;
        goto L_01f8;
        v17 = 0;
        if (v18 == null) goto L_0202;
        v20 = 2;
        goto L_0206;
        v20 = 0;
        v4 = v3;
        v5 = v15;
        v7 = v9;
        v25 = v8;
        v8 = v17;
        v17 = v9;
        v9 = v20;
        result = androidx.core.util.TimeUtils.printField(v4, v5, v6, v7, v8, v9); // int
        v9 = result;
        v6 = 115;
        v8 = v25;
        if (v9 == v8) goto L_0232;
        goto L_0236;
        v21 = 0;
        if (v18 == null) goto L_023c;
        goto L_0240;
        v19 = 0;
        v4 = v3;
        v5 = v14;
        v7 = v9;
        v26 = v8;
        v8 = v21;
        v17 = v9;
        v9 = v19;
        result = androidx.core.util.TimeUtils.printField(v4, v5, v6, v7, v8, v9); // int
        v9 = result;
        v6 = 109;
        v8 = 1;
        if (v18 == null) goto L_0272;
        v7 = v26;
        if (v9 == v7) goto L_0276;
        goto L_027a;
        v7 = v26;
        v16 = 0;
        v4 = v3;
        v5 = v11;
        v17 = v7;
        v7 = v9;
        v19 = v9;
        v9 = v16;
        result = androidx.core.util.TimeUtils.printField(v4, v5, v6, v7, v8, v9); // int
        v4 = result;
        v5 = 115;
        v0[v3] = v5;
        v5 = v4 + 1;
        return v5;
    }

    private static int printField(char[] p0, int p1, char p2, int p3, boolean p4, int p5) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        if (v7 != null) goto L_0020;
        if (v4 <= 0) goto L_0090;
        v0 = v6;
        if (v7 == null) goto L_002c;
        v1 = 3;
        if (v8 >= v1) goto L_0034;
        v1 = 99;
        if (v4 <= v1) goto L_004c;
        v1 = v4 / 100;
        v2 = v1 + 48;
        v2 = (char) v2;
        v0[v3] = v2;
        v6 = v6 + 1;
        v2 = v1 * 100;
        v4 -= v2;
        if (v7 == null) goto L_0056;
        v1 = 2;
        if (v8 >= v1) goto L_0062;
        v1 = 9;
        if (v4 > v1) goto L_0062;
        if (v0 == v6) goto L_007a;
        v1 = v4 / 10;
        v2 = v1 + 48;
        v2 = (char) v2;
        v0[v3] = v2;
        v6 = v6 + 1;
        v2 = v1 * 10;
        v4 -= v2;
        v1 = v4 + 48;
        v1 = (char) v1;
        v0[v3] = v1;
        v6 = v6 + 1;
        v0[v3] = v5;
        v6 = v6 + 1;
        return v6;
    }

}
