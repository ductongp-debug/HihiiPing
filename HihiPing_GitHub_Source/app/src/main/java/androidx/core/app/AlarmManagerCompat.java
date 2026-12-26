package androidx.core.app;

// Decompiled from: Landroidx/core/app/AlarmManagerCompat;
public final class AlarmManagerCompat {


    private void AlarmManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void setAlarmClock(android.app.AlarmManager p0, long p1, android.app.PendingIntent p2, android.app.PendingIntent p3) {
        v2 = p0;
        v3 = v0;
        v5 = p2;
        v6 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002e;
        v0 = new android.app.AlarmManager$AlarmClockInfo();
        v0 = /* new android.app.AlarmManager$AlarmClockInfo(v3, v4, v5); */ android.app.AlarmManager$AlarmClockInfo.<init>(v0, v3, v4, v5);
        android.app.AlarmManager.setAlarmClock(v2, v0, v6);
        goto L_0036;
        v0 = 0;
        androidx.core.app.AlarmManagerCompat.setExact(v2, v0, v3, v4, v6);
        return;
    }

    public static void setAndAllowWhileIdle(android.app.AlarmManager p0, int p1, long p2, android.app.PendingIntent p3) {
        v2 = p0;
        v3 = p1;
        v4 = v0;
        v6 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0024;
        android.app.AlarmManager.setAndAllowWhileIdle(v2, v3, v4, v5, v6);
        goto L_002a;
        android.app.AlarmManager.set(v2, v3, v4, v5, v6);
        return;
    }

    public static void setExact(android.app.AlarmManager p0, int p1, long p2, android.app.PendingIntent p3) {
        v2 = p0;
        v3 = p1;
        v4 = v0;
        v6 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0024;
        android.app.AlarmManager.setExact(v2, v3, v4, v5, v6);
        goto L_002a;
        android.app.AlarmManager.set(v2, v3, v4, v5, v6);
        return;
    }

    public static void setExactAndAllowWhileIdle(android.app.AlarmManager p0, int p1, long p2, android.app.PendingIntent p3) {
        v2 = p0;
        v3 = p1;
        v4 = v0;
        v6 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0024;
        android.app.AlarmManager.setExactAndAllowWhileIdle(v2, v3, v4, v5, v6);
        goto L_002a;
        androidx.core.app.AlarmManagerCompat.setExact(v2, v3, v4, v5, v6);
        return;
    }

}
