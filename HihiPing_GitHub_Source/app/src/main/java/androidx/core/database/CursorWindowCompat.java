package androidx.core.database;

// Decompiled from: Landroidx/core/database/CursorWindowCompat;
public final class CursorWindowCompat {


    private void CursorWindowCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.database.CursorWindow create(java.lang.String p0, long p1) {
        v2 = p0;
        v3 = v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0020;
        v0 = new android.database.CursorWindow();
        v0 = /* new android.database.CursorWindow(v2, v3, v4); */ android.database.CursorWindow.<init>(v0, v2, v3, v4);
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_0038;
        v0 = new android.database.CursorWindow();
        v0 = /* new android.database.CursorWindow(v2); */ android.database.CursorWindow.<init>(v0, v2);
        return v0;
        v0 = new android.database.CursorWindow();
        v1 = 0;
        v0 = /* new android.database.CursorWindow(v1); */ android.database.CursorWindow.<init>(v0, v1);
        return v0;
    }

}
