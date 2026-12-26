package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/BitmapCompat;
public final class BitmapCompat {


    private void BitmapCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getAllocationByteCount(android.graphics.Bitmap p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.Bitmap.getAllocationByteCount -> int
        result = android.graphics.Bitmap.getAllocationByteCount(v2);
        v0 = result;
        return v0;
        // virtual: android.graphics.Bitmap.getByteCount -> int
        result = android.graphics.Bitmap.getByteCount(v2);
        v0 = result;
        return v0;
    }

    public static boolean hasMipMap(android.graphics.Bitmap p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.Bitmap.hasMipMap -> boolean
        result = android.graphics.Bitmap.hasMipMap(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void setHasMipMap(android.graphics.Bitmap p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        android.graphics.Bitmap.setHasMipMap(v2, v3);
        return;
    }

}
