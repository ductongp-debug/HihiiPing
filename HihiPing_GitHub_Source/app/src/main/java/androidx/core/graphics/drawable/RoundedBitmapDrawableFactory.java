package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/RoundedBitmapDrawableFactory;
public final class RoundedBitmapDrawableFactory {

    // --- Static Fields ---
    private static java.lang.String TAG;

    static {
        v0 = "RoundedBitmapDrawableFa";
        androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.TAG = v0; // static java.lang.String
        return;
    }

    private void RoundedBitmapDrawableFactory() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.core.graphics.drawable.RoundedBitmapDrawable create(android.content.res.Resources p0, android.graphics.Bitmap p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        v0 = new androidx.core.graphics.drawable.RoundedBitmapDrawable21();
        v0 = /* new androidx.core.graphics.drawable.RoundedBitmapDrawable21(v2, v3); */ androidx.core.graphics.drawable.RoundedBitmapDrawable21.<init>(v0, v2, v3);
        return v0;
        v0 = new androidx.core.graphics.drawable.RoundedBitmapDrawableFactory$DefaultRoundedBitmapDrawable();
        v0 = /* new androidx.core.graphics.drawable.RoundedBitmapDrawableFactory$DefaultRoundedBitmapDrawable(v2, v3); */ androidx.core.graphics.drawable.RoundedBitmapDrawableFactory$DefaultRoundedBitmapDrawable.<init>(v0, v2, v3);
        return v0;
    }

    public static androidx.core.graphics.drawable.RoundedBitmapDrawable create(android.content.res.Resources p0, java.io.InputStream p1) {
        v3 = p0;
        v4 = p1;
        // static: android.graphics.BitmapFactory.decodeStream -> android.graphics.Bitmap
        result = android.graphics.BitmapFactory.decodeStream(v4);
        v0 = result;
        // static: androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create -> androidx.core.graphics.drawable.RoundedBitmapDrawable
        result = androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create(v3, v0);
        v0 = result;
        // virtual: androidx.core.graphics.drawable.RoundedBitmapDrawable.getBitmap -> android.graphics.Bitmap
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable.getBitmap(v0);
        v1 = result;
        if (v1 != null) goto L_0054;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "RoundedBitmapDrawable cannot decode ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "RoundedBitmapDrawableFa";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v1);
        return v0;
    }

    public static androidx.core.graphics.drawable.RoundedBitmapDrawable create(android.content.res.Resources p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // static: android.graphics.BitmapFactory.decodeFile -> android.graphics.Bitmap
        result = android.graphics.BitmapFactory.decodeFile(v4);
        v0 = result;
        // static: androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create -> androidx.core.graphics.drawable.RoundedBitmapDrawable
        result = androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create(v3, v0);
        v0 = result;
        // virtual: androidx.core.graphics.drawable.RoundedBitmapDrawable.getBitmap -> android.graphics.Bitmap
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable.getBitmap(v0);
        v1 = result;
        if (v1 != null) goto L_0054;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "RoundedBitmapDrawable cannot decode ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "RoundedBitmapDrawableFa";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v1);
        return v0;
    }

}
