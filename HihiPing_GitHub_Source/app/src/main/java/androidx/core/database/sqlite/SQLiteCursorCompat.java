package androidx.core.database.sqlite;

// Decompiled from: Landroidx/core/database/sqlite/SQLiteCursorCompat;
public final class SQLiteCursorCompat {


    private void SQLiteCursorCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void setFillWindowForwardOnly(android.database.sqlite.SQLiteCursor p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        android.database.sqlite.SQLiteCursor.setFillWindowForwardOnly(v2, v3);
        return;
    }

}
