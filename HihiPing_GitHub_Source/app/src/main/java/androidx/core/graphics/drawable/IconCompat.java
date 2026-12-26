package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/IconCompat;
public class IconCompat extends androidx.versionedparcelable.CustomVersionedParcelable {

    // --- Static Fields ---
    private static final float ADAPTIVE_ICON_INSET_FACTOR;
    private static final int AMBIENT_SHADOW_ALPHA;
    private static final float BLUR_FACTOR;
    static final android.graphics.PorterDuff$Mode DEFAULT_TINT_MODE;
    private static final float DEFAULT_VIEW_PORT_SCALE;
    private static java.lang.String EXTRA_INT1;
    private static java.lang.String EXTRA_INT2;
    private static java.lang.String EXTRA_OBJ;
    private static java.lang.String EXTRA_TINT_LIST;
    private static java.lang.String EXTRA_TINT_MODE;
    private static java.lang.String EXTRA_TYPE;
    private static final float ICON_DIAMETER_FACTOR;
    private static final int KEY_SHADOW_ALPHA;
    private static final float KEY_SHADOW_OFFSET_FACTOR;
    private static java.lang.String TAG;
    public static final int TYPE_UNKNOWN;

    // --- Instance Fields ---
    public byte[] mData;
    public int mInt1;
    public int mInt2;
     java.lang.Object mObj1;
    public android.os.Parcelable mParcelable;
    public android.content.res.ColorStateList mTintList;
     android.graphics.PorterDuff$Mode mTintMode;
    public java.lang.String mTintModeStr;
    public int mType;

    static {
        v0 = "int1";
        androidx.core.graphics.drawable.IconCompat.EXTRA_INT1 = v0; // static java.lang.String
        v0 = "int2";
        androidx.core.graphics.drawable.IconCompat.EXTRA_INT2 = v0; // static java.lang.String
        v0 = "obj";
        androidx.core.graphics.drawable.IconCompat.EXTRA_OBJ = v0; // static java.lang.String
        v0 = "tint_list";
        androidx.core.graphics.drawable.IconCompat.EXTRA_TINT_LIST = v0; // static java.lang.String
        v0 = "tint_mode";
        androidx.core.graphics.drawable.IconCompat.EXTRA_TINT_MODE = v0; // static java.lang.String
        v0 = "type";
        androidx.core.graphics.drawable.IconCompat.EXTRA_TYPE = v0; // static java.lang.String
        v0 = "IconCompat";
        androidx.core.graphics.drawable.IconCompat.TAG = v0; // static java.lang.String
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE = v0; // static android.graphics.PorterDuff$Mode
        return;
    }

    public void IconCompat() {
        v1 = this;
        v1 = /* new androidx.versionedparcelable.CustomVersionedParcelable(); */ androidx.versionedparcelable.CustomVersionedParcelable.<init>(v1);
        v0 = 0;
        v1.mTintList = v0; // android.content.res.ColorStateList
        v0 = androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE; // static android.graphics.PorterDuff$Mode
        v1.mTintMode = v0; // android.graphics.PorterDuff$Mode
        return;
    }

    private void IconCompat(int p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.versionedparcelable.CustomVersionedParcelable(); */ androidx.versionedparcelable.CustomVersionedParcelable.<init>(v1);
        v0 = 0;
        v1.mTintList = v0; // android.content.res.ColorStateList
        v0 = androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE; // static android.graphics.PorterDuff$Mode
        v1.mTintMode = v0; // android.graphics.PorterDuff$Mode
        v1.mType = v2; // int
        return;
    }

    public static androidx.core.graphics.drawable.IconCompat createFromBundle(android.os.Bundle p0) {
        v4 = p0;
        v0 = "type";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v4, v0);
        v0 = result;
        v1 = new androidx.core.graphics.drawable.IconCompat();
        v1 = /* new androidx.core.graphics.drawable.IconCompat(v0); */ androidx.core.graphics.drawable.IconCompat.<init>(v1, v0);
        v2 = "int1";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v4, v2);
        v2 = result;
        v1.mInt1 = v2; // int
        v2 = "int2";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v4, v2);
        v2 = result;
        v1.mInt2 = v2; // int
        v2 = "tint_list";
        // virtual: android.os.Bundle.containsKey -> boolean
        result = android.os.Bundle.containsKey(v4, v2);
        v3 = result;
        if (v3 == null) goto L_0062;
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v4, v2);
        v2 = result;
        v2 = (android.content.res.ColorStateList) v0;
        v1.mTintList = v2; // android.content.res.ColorStateList
        v2 = "tint_mode";
        // virtual: android.os.Bundle.containsKey -> boolean
        result = android.os.Bundle.containsKey(v4, v2);
        v3 = result;
        if (v3 == null) goto L_008a;
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v4, v2);
        v2 = result;
        // static: android.graphics.PorterDuff$Mode.valueOf -> android.graphics.PorterDuff$Mode
        result = android.graphics.PorterDuff$Mode.valueOf(v2);
        v2 = result;
        v1.mTintMode = v2; // android.graphics.PorterDuff$Mode
        v2 = "obj";
        switch (v0) { /* packed/sparse-switch */ }
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Unknown type ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v3 = "IconCompat";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v2);
        v2 = 0;
        return v2;
        // virtual: android.os.Bundle.getByteArray -> byte[]
        result = android.os.Bundle.getByteArray(v4, v2);
        v2 = result;
        v1.mObj1 = v2; // java.lang.Object
        goto L_00f4;
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v4, v2);
        v2 = result;
        v1.mObj1 = v2; // java.lang.Object
        goto L_00f4;
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v4, v2);
        v2 = result;
        v1.mObj1 = v2; // java.lang.Object
        return v1;
        v0 = v0;
        // op_0xff
        // op_0xff
        switch (v0) { /* packed/sparse-switch */ }
        switch (v0) { /* packed/sparse-switch */ }
        synchronized (v0) {
        // filled-new-array byte()
    }

    public static androidx.core.graphics.drawable.IconCompat createFromIcon(android.content.Context p0, android.graphics.drawable.Icon p1) {
        v4 = p0;
        v5 = p1;
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v5);
        // static: androidx.core.graphics.drawable.IconCompat.getType -> int
        result = androidx.core.graphics.drawable.IconCompat.getType(v5);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = -1;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mObj1 = v5; // java.lang.Object
        return v0;
        // static: androidx.core.graphics.drawable.IconCompat.getUri -> android.net.Uri
        result = androidx.core.graphics.drawable.IconCompat.getUri(v5);
        v0 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createWithContentUri -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createWithContentUri(v0);
        v0 = result;
        return v0;
        // static: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v5);
        v0 = result;
        // static: androidx.core.graphics.drawable.IconCompat.getResources -> android.content.res.Resources
        result = androidx.core.graphics.drawable.IconCompat.getResources(v4, v0);
        v1 = result;
        // static: androidx.core.graphics.drawable.IconCompat.getResId -> int
        result = androidx.core.graphics.drawable.IconCompat.getResId(v5);
        v2 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createWithResource -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createWithResource(v1, v0, v2);
        v1 = result;
        return v1;
        v1 = exception;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "Icon resource cannot be found";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v2 = v0;
        v0 = 0.0f; // 0x00000000
        v0 = v12;
    }

    public static androidx.core.graphics.drawable.IconCompat createFromIcon(android.graphics.drawable.Icon p0) {
        v3 = p0;
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v3);
        // static: androidx.core.graphics.drawable.IconCompat.getType -> int
        result = androidx.core.graphics.drawable.IconCompat.getType(v3);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = -1;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mObj1 = v3; // java.lang.Object
        return v0;
        // static: androidx.core.graphics.drawable.IconCompat.getUri -> android.net.Uri
        result = androidx.core.graphics.drawable.IconCompat.getUri(v3);
        v0 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createWithContentUri -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createWithContentUri(v0);
        v0 = result;
        return v0;
        v0 = 0;
        // static: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v3);
        v1 = result;
        // static: androidx.core.graphics.drawable.IconCompat.getResId -> int
        result = androidx.core.graphics.drawable.IconCompat.getResId(v3);
        v2 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createWithResource -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createWithResource(v0, v1, v2);
        v0 = result;
        return v0;
        v2 = v0;
        v0 = 0.0f; // 0x00000000
        v0 = v12;
    }

    static android.graphics.Bitmap createLegacyIconFromAdaptiveIcon(android.graphics.Bitmap p0, boolean p1) {
        v10 = p0;
        v11 = p1;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v10);
        v0 = result;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v10);
        v1 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        v0 = (float) v0;
        v1 = 1059760811;
        v0 = v0 * v1;
        v0 = (int) v0;
        v1 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v0, v0, v1);
        v1 = result;
        v2 = new android.graphics.Canvas();
        v2 = /* new android.graphics.Canvas(v1); */ android.graphics.Canvas.<init>(v2, v1);
        v3 = new android.graphics.Paint();
        v4 = 3;
        v3 = /* new android.graphics.Paint(v4); */ android.graphics.Paint.<init>(v3, v4);
        v4 = (float) v0;
        v5 = 0.5f; // 0x3f000000
        v4 = v4 * v5;
        v5 = 1063955115;
        v5 = v5 * v4;
        if (v11 == null) goto L_00b0;
        v6 = 1009429163;
        v7 = (float) v0;
        v7 = v7 * v6;
        v6 = 0;
        android.graphics.Paint.setColor(v3, v6);
        v6 = 1017817771;
        v8 = (float) v0;
        v8 = v8 * v6;
        v6 = 0.03125f; // 0x3d000000
        v9 = 0;
        android.graphics.Paint.setShadowLayer(v3, v7, v9, v8, v6);
        android.graphics.Canvas.drawCircle(v2, v4, v4, v5, v3);
        v6 = 6.776263578034403e-21f; // 0x1e000000
        android.graphics.Paint.setShadowLayer(v3, v7, v9, v9, v6);
        android.graphics.Canvas.drawCircle(v2, v4, v4, v5, v3);
        android.graphics.Paint.clearShadowLayer(v3);
        v6 = -1.7014118346046923e+38f; // 0xff000000
        android.graphics.Paint.setColor(v3, v6);
        v6 = new android.graphics.BitmapShader();
        v7 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v8 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v6 = /* new android.graphics.BitmapShader(v10, v7, v8); */ android.graphics.BitmapShader.<init>(v6, v10, v7, v8);
        v7 = new android.graphics.Matrix();
        v7 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v7);
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v10);
        v8 = result;
        v8 -= v0;
        v8 = -v8;
        v8 = v8 / 2;
        v8 = (float) v8;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v10);
        v9 = result;
        v9 -= v0;
        v9 = -v9;
        v9 = v9 / 2;
        v9 = (float) v9;
        android.graphics.Matrix.setTranslate(v7, v8, v9);
        android.graphics.BitmapShader.setLocalMatrix(v6, v7);
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v3, v6);
        android.graphics.Canvas.drawCircle(v2, v4, v4, v5, v3);
        v8 = 0;
        android.graphics.Canvas.setBitmap(v2, v8);
        return v1;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithAdaptiveBitmap(android.graphics.Bitmap p0) {
        v2 = p0;
        if (v2 == null) goto L_001a;
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = 5;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mObj1 = v2; // java.lang.Object
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Bitmap must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithBitmap(android.graphics.Bitmap p0) {
        v2 = p0;
        if (v2 == null) goto L_001a;
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = 1;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mObj1 = v2; // java.lang.Object
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Bitmap must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithContentUri(android.net.Uri p0) {
        v2 = p0;
        if (v2 == null) goto L_001a;
        // virtual: android.net.Uri.toString -> java.lang.String
        result = android.net.Uri.toString(v2);
        v0 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createWithContentUri -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createWithContentUri(v0);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Uri must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithContentUri(java.lang.String p0) {
        v2 = p0;
        if (v2 == null) goto L_001a;
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = 4;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mObj1 = v2; // java.lang.Object
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Uri must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithData(byte[] p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        if (v2 == null) goto L_002a;
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = 3;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mObj1 = v2; // java.lang.Object
        v0.mInt1 = v3; // int
        v0.mInt2 = v4; // int
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Data must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithResource(android.content.Context p0, int p1) {
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_0026;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v2);
        v1 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createWithResource -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createWithResource(v0, v1, v3);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Context must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static androidx.core.graphics.drawable.IconCompat createWithResource(android.content.res.Resources p0, java.lang.String p1, int p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        if (v5 == null) goto L_0062;
        if (v6 == null) goto L_0050;
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v1 = 2;
        v0 = /* new androidx.core.graphics.drawable.IconCompat(v1); */ androidx.core.graphics.drawable.IconCompat.<init>(v0, v1);
        v0.mInt1 = v6; // int
        if (v4 == null) goto L_004a;
        // virtual: android.content.res.Resources.getResourceName -> java.lang.String
        result = android.content.res.Resources.getResourceName(v4, v6);
        v1 = result;
        v0.mObj1 = v1; // java.lang.Object
        goto L_004e;
        v1 = exception;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "Icon resource cannot be found";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v0.mObj1 = v5; // java.lang.Object
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Drawable resource ID must not be 0";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Package must not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private static int getResId(android.graphics.drawable.Icon p0) {
        v6 = p0;
        v0 = "Unable to get icon resource";
        v1 = "IconCompat";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 28;
        if (v2 < v3) goto L_0026;
        // virtual: android.graphics.drawable.Icon.getResId -> int
        result = android.graphics.drawable.Icon.getResId(v6);
        v0 = result;
        return v0;
        v2 = 0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v3 = result;
        v4 = "getResId";
        v5 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v3, v4, v5);
        v3 = result;
        v4 = new java.lang.Object[v2];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v6, v4);
        v3 = result;
        v3 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v0 = result;
        return v0;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
    }

    private static java.lang.String getResPackage(android.graphics.drawable.Icon p0) {
        v7 = p0;
        v0 = "Unable to get icon package";
        v1 = "IconCompat";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 28;
        if (v2 < v3) goto L_0026;
        // virtual: android.graphics.drawable.Icon.getResPackage -> java.lang.String
        result = android.graphics.drawable.Icon.getResPackage(v7);
        v0 = result;
        return v0;
        v2 = 0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v7);
        v3 = result;
        v4 = "getResPackage";
        v5 = 0;
        v6 = new java.lang.Class[v5];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v3, v4, v6);
        v3 = result;
        v4 = new java.lang.Object[v5];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v7, v4);
        v3 = result;
        v3 = (java.lang.String) v0;
        return v3;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
    }

    private static android.content.res.Resources getResources(android.content.Context p0, java.lang.String p1) {
        v5 = p0;
        v6 = p1;
        v0 = "android";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v6);
        v0 = result;
        if (v0 == null) goto L_0024;
        // static: android.content.res.Resources.getSystem -> android.content.res.Resources
        result = android.content.res.Resources.getSystem();
        v0 = result;
        return v0;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v5);
        v0 = result;
        v1 = 8192;
        v2 = 0;
        // virtual: android.content.pm.PackageManager.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.pm.PackageManager.getApplicationInfo(v0, v6, v1);
        v1 = result;
        if (v1 == null) goto L_0048;
        // virtual: android.content.pm.PackageManager.getResourcesForApplication -> android.content.res.Resources
        result = android.content.pm.PackageManager.getResourcesForApplication(v0, v1);
        v2 = result;
        return v2;
        return v2;
        v1 = exception;
        v3 = 1;
        v3 = new java.lang.Object[v3];
        v4 = 0;
        v0[v3] = v6;
        v4 = "Unable to find pkg=%s for icon";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v4, v3);
        v3 = result;
        v4 = "IconCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v3, v1);
        return v2;
    }

    private static int getType(android.graphics.drawable.Icon p0) {
        v7 = p0;
        v0 = "Unable to get icon type ";
        v1 = "IconCompat";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 28;
        if (v2 < v3) goto L_0026;
        // virtual: android.graphics.drawable.Icon.getType -> int
        result = android.graphics.drawable.Icon.getType(v7);
        v0 = result;
        return v0;
        v2 = -1;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v7);
        v3 = result;
        v4 = "getType";
        v5 = 0;
        v6 = new java.lang.Class[v5];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v3, v4, v6);
        v3 = result;
        v4 = new java.lang.Object[v5];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v7, v4);
        v3 = result;
        v3 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v0 = result;
        return v0;
        v3 = exception;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
    }

    private static android.net.Uri getUri(android.graphics.drawable.Icon p0) {
        v7 = p0;
        v0 = "Unable to get icon uri";
        v1 = "IconCompat";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 28;
        if (v2 < v3) goto L_0026;
        // virtual: android.graphics.drawable.Icon.getUri -> android.net.Uri
        result = android.graphics.drawable.Icon.getUri(v7);
        v0 = result;
        return v0;
        v2 = 0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v7);
        v3 = result;
        v4 = "getUri";
        v5 = 0;
        v6 = new java.lang.Class[v5];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v3, v4, v6);
        v3 = result;
        v4 = new java.lang.Object[v5];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v7, v4);
        v3 = result;
        v3 = (android.net.Uri) v0;
        return v3;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        return v2;
    }

    private android.graphics.drawable.Drawable loadDrawableInner(android.content.Context p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mType; // int
        v1 = 0;
        v2 = "IconCompat";
        switch (v0) { /* packed/sparse-switch */ }
        goto L_01f0;
        v0 = new android.graphics.drawable.BitmapDrawable();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v2 = result;
        v3 = v7.mObj1; // java.lang.Object
        v3 = (android.graphics.Bitmap) v0;
        // static: androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon -> android.graphics.Bitmap
        result = androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon(v3, v1);
        v1 = result;
        v0 = /* new android.graphics.drawable.BitmapDrawable(v2, v1); */ android.graphics.drawable.BitmapDrawable.<init>(v0, v2, v1);
        return v0;
        v0 = v7.mObj1; // java.lang.Object
        v0 = (java.lang.String) v0;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v0);
        v0 = result;
        // virtual: android.net.Uri.getScheme -> java.lang.String
        result = android.net.Uri.getScheme(v0);
        v1 = result;
        v3 = 0;
        v4 = "content";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v1);
        v4 = result;
        if (v4 != null) goto L_00d0;
        v4 = "file";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v1);
        v4 = result;
        if (v4 == null) goto L_0082;
        goto L_00d0;
        v4 = new java.io.FileInputStream();
        v5 = new java.io.File();
        v6 = v7.mObj1; // java.lang.Object
        v6 = (java.lang.String) v0;
        v5 = /* new java.io.File(v6); */ java.io.File.<init>(v5, v6);
        v4 = /* new java.io.FileInputStream(v5); */ java.io.FileInputStream.<init>(v4, v5);
        v3 = v4;
        goto L_0112;
        v4 = exception;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Unable to load image from path: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v5, v4);
        goto L_0112;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v8);
        v4 = result;
        // virtual: android.content.ContentResolver.openInputStream -> java.io.InputStream
        result = android.content.ContentResolver.openInputStream(v4, v0);
        v2 = result;
        v3 = v2;
        goto L_0112;
        v4 = exception;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Unable to load image from URI: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v5, v4);
        goto L_00e2;
        if (v3 == null) goto L_01f0;
        v2 = new android.graphics.drawable.BitmapDrawable();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v4 = result;
        // static: android.graphics.BitmapFactory.decodeStream -> android.graphics.Bitmap
        result = android.graphics.BitmapFactory.decodeStream(v3);
        v5 = result;
        v2 = /* new android.graphics.drawable.BitmapDrawable(v4, v5); */ android.graphics.drawable.BitmapDrawable.<init>(v2, v4, v5);
        return v2;
        v0 = new android.graphics.drawable.BitmapDrawable();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v1 = result;
        v2 = v7.mObj1; // java.lang.Object
        v2 = (byte[]) v0;
        v2 = (byte[]) v0;
        v3 = v7.mInt1; // int
        v4 = v7.mInt2; // int
        // static: android.graphics.BitmapFactory.decodeByteArray -> android.graphics.Bitmap
        result = android.graphics.BitmapFactory.decodeByteArray(v2, v3, v4);
        v2 = result;
        v0 = /* new android.graphics.drawable.BitmapDrawable(v1, v2); */ android.graphics.drawable.BitmapDrawable.<init>(v0, v1, v2);
        return v0;
        // virtual: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v7);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v3 = result;
        if (v3 == null) goto L_017e;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v8);
        v0 = result;
        // static: androidx.core.graphics.drawable.IconCompat.getResources -> android.content.res.Resources
        result = androidx.core.graphics.drawable.IconCompat.getResources(v8, v0);
        v3 = result;
        v4 = v7.mInt1; // int
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v8);
        v5 = result;
        // static: androidx.core.content.res.ResourcesCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.res.ResourcesCompat.getDrawable(v3, v4, v5);
        v1 = result;
        return v1;
        v4 = exception;
        v5 = 2;
        v5 = new java.lang.Object[v5];
        v6 = v7.mInt1; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v6 = result;
        v0[v5] = v6;
        v1 = 1;
        v6 = v7.mObj1; // java.lang.Object
        v0[v5] = v6;
        v1 = "Unable to load resource 0x%08x from pkg=%s";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v1, v5);
        v1 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v4);
        goto L_01f0;
        v0 = new android.graphics.drawable.BitmapDrawable();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v1 = result;
        v2 = v7.mObj1; // java.lang.Object
        v2 = (android.graphics.Bitmap) v0;
        v0 = /* new android.graphics.drawable.BitmapDrawable(v1, v2); */ android.graphics.drawable.BitmapDrawable.<init>(v0, v1, v2);
        return v0;
        v0 = 0;
        return v0;
        v0 = v0;
        v0 = v0 << 0;
        v0 = v0 - v0;
        v0 = (short) v0;
        v0 = 327680L;
    }

    private static java.lang.String typeToString(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = "UNKNOWN";
        return v0;
        v0 = "BITMAP_MASKABLE";
        return v0;
        v0 = "URI";
        return v0;
        v0 = "DATA";
        return v0;
        v0 = "RESOURCE";
        return v0;
        v0 = "BITMAP";
        return v0;
        v0 = v0;
        v0 = 1245184L;
        return v0;
        v0 = result;
        v0 = v0;
    }

    public void onViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v6 = this;
        v7 = p0;
        v8 = v15;
        v9 = v16;
        androidx.core.graphics.drawable.IconCompat.checkResource(v6, v9);
        v0 = v6.mType; // int
        v1 = 1;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Icon type not supported for intent shortcuts";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v6.mObj1; // java.lang.Object
        v0 = (android.graphics.Bitmap) v0;
        // static: androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon -> android.graphics.Bitmap
        result = androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon(v0, v1);
        v0 = result;
        goto L_0162;
        // virtual: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v6);
        v0 = result;
        v1 = 0;
        // virtual: android.content.Context.createPackageContext -> android.content.Context
        result = android.content.Context.createPackageContext(v9, v0, v1);
        v0 = result;
        if (v8 != null) goto L_0078;
        v1 = "android.intent.extra.shortcut.ICON_RESOURCE";
        v2 = v6.mInt1; // int
        // static: android.content.Intent$ShortcutIconResource.fromContext -> android.content.Intent$ShortcutIconResource
        result = android.content.Intent$ShortcutIconResource.fromContext(v0, v2);
        v2 = result;
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v7, v1, v2);
        return;
        v2 = v6.mInt1; // int
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v2);
        v3 = result;
        if (v3 <= 0) goto L_00bc;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v2);
        v3 = result;
        if (v3 > 0) goto L_009e;
        goto L_00bc;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v2);
        v3 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v2);
        v4 = result;
        v5 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v3, v4, v5);
        v3 = result;
        goto L_00e6;
        v3 = "activity";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v3);
        v3 = result;
        v3 = (android.app.ActivityManager) v0;
        // virtual: android.app.ActivityManager.getLauncherLargeIconSize -> int
        result = android.app.ActivityManager.getLauncherLargeIconSize(v3);
        v3 = result;
        v4 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v3, v3, v4);
        v4 = result;
        v3 = v4;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v3);
        v4 = result;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v3);
        v5 = result;
        android.graphics.drawable.Drawable.setBounds(v2, v1, v1, v4, v5);
        v1 = new android.graphics.Canvas();
        v1 = /* new android.graphics.Canvas(v3); */ android.graphics.Canvas.<init>(v1, v3);
        android.graphics.drawable.Drawable.draw(v2, v1);
        v0 = v3;
        goto L_0162;
        v0 = exception;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Can't find package ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v6.mObj1; // java.lang.Object
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2, v0); */ java.lang.IllegalArgumentException.<init>(v1, v2, v0);
        throw v1;
        v0 = v6.mObj1; // java.lang.Object
        v0 = (android.graphics.Bitmap) v0;
        if (v8 == null) goto L_0162;
        // virtual: android.graphics.Bitmap.getConfig -> android.graphics.Bitmap$Config
        result = android.graphics.Bitmap.getConfig(v0);
        v2 = result;
        // virtual: android.graphics.Bitmap.copy -> android.graphics.Bitmap
        result = android.graphics.Bitmap.copy(v0, v2, v1);
        v0 = result;
        if (v8 == null) goto L_0194;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v0);
        v1 = result;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v0);
        v2 = result;
        v3 = v1 / 2;
        v4 = v2 / 2;
        android.graphics.drawable.Drawable.setBounds(v8, v3, v4, v1, v2);
        v3 = new android.graphics.Canvas();
        v3 = /* new android.graphics.Canvas(v0); */ android.graphics.Canvas.<init>(v3, v0);
        android.graphics.drawable.Drawable.draw(v8, v3);
        v1 = "android.intent.extra.shortcut.ICON";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v7, v1, v0);
        return;
        v0 = v0;
        v0 = v0 & v0;
        v0 = 0L;
        v0 = v3;
        v0 = result;
    }

    public void onViewRecycled(com.google.android.material.internal.NavigationMenuPresenter$ViewHolder p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mType; // int
        v1 = 2;
        if (v0 != v1) goto L_00c2;
        v0 = v9.mObj1; // java.lang.Object
        v0 = (java.lang.String) v0;
        v1 = ":";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v0, v1);
        v2 = result;
        if (v2 != null) goto L_002e;
        return;
        v2 = -1;
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v0, v1, v2);
        v3 = result;
        v4 = 1;
        v3 = v0[v3];
        v5 = "/";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v3, v5, v2);
        v6 = result;
        v7 = 0;
        v6 = v0[v6];
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v3, v5, v2);
        v8 = result;
        v3 = v0[v8];
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v0, v1, v2);
        v1 = result;
        v0 = v0[v1];
        // static: androidx.core.graphics.drawable.IconCompat.getResources -> android.content.res.Resources
        result = androidx.core.graphics.drawable.IconCompat.getResources(v10, v0);
        v1 = result;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v1, v3, v6, v0);
        v2 = result;
        v4 = v9.mInt1; // int
        if (v4 == v2) goto L_00c2;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v7 = "Id has changed for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v5 = "IconCompat";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v5, v4);
        v9.mInt1 = v2; // int
        return;
    }

    public void IconCompat(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.view.View$OnClickListener p2) {
        v3 = this;
        v0 = v3.mType; // int
        v1 = -1;
        if (v0 != v1) goto L_002c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_002c;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (android.graphics.drawable.Icon) v0;
        // static: androidx.core.graphics.drawable.IconCompat.getResId -> int
        result = androidx.core.graphics.drawable.IconCompat.getResId(v0);
        v0 = result;
        return v0;
        v0 = v3.mType; // int
        v1 = 2;
        if (v0 != v1) goto L_003c;
        v0 = v3.mInt1; // int
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "called getResId() on ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void IconCompat(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        v3 = this;
        v0 = v3.mType; // int
        v1 = -1;
        if (v0 != v1) goto L_002c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 23;
        if (v0 < v2) goto L_002c;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (android.graphics.drawable.Icon) v0;
        // static: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v0);
        v0 = result;
        return v0;
        v0 = v3.mType; // int
        v2 = 2;
        if (v0 != v2) goto L_0054;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (java.lang.String) v0;
        v2 = ":";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v0, v2, v1);
        v0 = result;
        v1 = 0;
        v0 = v0[v0];
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "called getResPackage() on ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void IconCompat() {
        v2 = this;
        v0 = v2.mType; // int
        v1 = -1;
        if (v0 != v1) goto L_002c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_002c;
        v0 = v2.mObj1; // java.lang.Object
        v0 = (android.graphics.drawable.Icon) v0;
        // static: androidx.core.graphics.drawable.IconCompat.getType -> int
        result = androidx.core.graphics.drawable.IconCompat.getType(v0);
        v0 = result;
        return v0;
        v0 = v2.mType; // int
        return v0;
    }

    public boolean collapseItemActionView(androidx.appcompat.view.menu.MenuBuilder p0, androidx.appcompat.view.menu.MenuItemImpl p1) {
        v2 = this;
        v0 = v2.mType; // int
        v1 = -1;
        if (v0 != v1) goto L_002c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_002c;
        v0 = v2.mObj1; // java.lang.Object
        v0 = (android.graphics.drawable.Icon) v0;
        // static: androidx.core.graphics.drawable.IconCompat.getUri -> android.net.Uri
        result = androidx.core.graphics.drawable.IconCompat.getUri(v0);
        v0 = result;
        return v0;
        v0 = v2.mObj1; // java.lang.Object
        v0 = (java.lang.String) v0;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v0);
        v0 = result;
        return v0;
    }

    public boolean expandItemActionView(androidx.appcompat.view.menu.MenuBuilder p0, androidx.appcompat.view.menu.MenuItemImpl p1) {
        v3 = this;
        v4 = p0;
        androidx.core.graphics.drawable.IconCompat.checkResource(v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_002c;
        // virtual: androidx.core.graphics.drawable.IconCompat.toIcon -> android.graphics.drawable.Icon
        result = androidx.core.graphics.drawable.IconCompat.toIcon(v3);
        v0 = result;
        // virtual: android.graphics.drawable.Icon.loadDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Icon.loadDrawable(v0, v4);
        v0 = result;
        return v0;
        // direct: androidx.core.graphics.drawable.IconCompat.loadDrawableInner -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.IconCompat.loadDrawableInner(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0066;
        v1 = v3.mTintList; // android.content.res.ColorStateList
        if (v1 != null) goto L_004c;
        v1 = v3.mTintMode; // android.graphics.PorterDuff$Mode
        v2 = androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE; // static android.graphics.PorterDuff$Mode
        if (v1 == v2) goto L_0066;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v1 = v3.mTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v1 = v3.mTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        return v0;
    }

    public androidx.appcompat.view.menu.MenuItemImpl getCheckedItem() {
        v3 = this;
        v0 = v3.mTintModeStr; // java.lang.String
        // static: android.graphics.PorterDuff$Mode.valueOf -> android.graphics.PorterDuff$Mode
        result = android.graphics.PorterDuff$Mode.valueOf(v0);
        v0 = result;
        v3.mTintMode = v0; // android.graphics.PorterDuff$Mode
        v0 = v3.mType; // int
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0096;
        v0 = v3.mData; // byte[]
        v3.mObj1 = v0; // java.lang.Object
        goto L_0096;
        v0 = new java.lang.String();
        v1 = v3.mData; // byte[]
        v2 = "UTF-16";
        // static: java.nio.charset.Charset.forName -> java.nio.charset.Charset
        result = java.nio.charset.Charset.forName(v2);
        v2 = result;
        v0 = /* new java.lang.String(v1, v2); */ java.lang.String.<init>(v0, v1, v2);
        v3.mObj1 = v0; // java.lang.Object
        goto L_0096;
        v0 = v3.mParcelable; // android.os.Parcelable
        if (v0 == null) goto L_005a;
        v3.mObj1 = v0; // java.lang.Object
        goto L_0096;
        v0 = v3.mData; // byte[]
        v3.mObj1 = v0; // java.lang.Object
        v1 = 3;
        v3.mType = v1; // int
        v1 = 0;
        v3.mInt1 = v1; // int
        v0 = v0.length;
        v3.mInt2 = v0; // int
        goto L_0096;
        v0 = v3.mParcelable; // android.os.Parcelable
        if (v0 == null) goto L_0084;
        v3.mObj1 = v0; // java.lang.Object
        goto L_0096;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Invalid icon";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        return;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0 = cmpl-double(v0, v0);
        v0 = v26;
        v0 = v4;
        v0 = v26;
    }

    public int getHeaderCount() {
        v4 = this;
        v5 = v10;
        v0 = v4.mTintMode; // android.graphics.PorterDuff$Mode
        // virtual: android.graphics.PorterDuff$Mode.name -> java.lang.String
        result = android.graphics.PorterDuff$Mode.name(v0);
        v0 = result;
        v4.mTintModeStr = v0; // java.lang.String
        v0 = v4.mType; // int
        v1 = "UTF-16";
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00e0;
        v0 = v4.mObj1; // java.lang.Object
        // virtual: java.lang.Object.toString -> java.lang.String
        result = java.lang.Object.toString(v0);
        v0 = result;
        // static: java.nio.charset.Charset.forName -> java.nio.charset.Charset
        result = java.nio.charset.Charset.forName(v1);
        v1 = result;
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v0, v1);
        v0 = result;
        v4.mData = v0; // byte[]
        goto L_00e0;
        v0 = v4.mObj1; // java.lang.Object
        v0 = (byte[]) v0;
        v0 = (byte[]) v0;
        v4.mData = v0; // byte[]
        goto L_00e0;
        v0 = v4.mObj1; // java.lang.Object
        v0 = (java.lang.String) v0;
        // static: java.nio.charset.Charset.forName -> java.nio.charset.Charset
        result = java.nio.charset.Charset.forName(v1);
        v1 = result;
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v0, v1);
        v0 = result;
        v4.mData = v0; // byte[]
        goto L_00e0;
        if (v5 == null) goto L_00ae;
        v0 = v4.mObj1; // java.lang.Object
        v0 = (android.graphics.Bitmap) v0;
        v1 = new java.io.ByteArrayOutputStream();
        v1 = /* new java.io.ByteArrayOutputStream(); */ java.io.ByteArrayOutputStream.<init>(v1);
        v2 = android.graphics.Bitmap$CompressFormat.PNG; // static android.graphics.Bitmap$CompressFormat
        v3 = 90;
        // virtual: android.graphics.Bitmap.compress -> boolean
        result = android.graphics.Bitmap.compress(v0, v2, v3, v1);
        // virtual: java.io.ByteArrayOutputStream.toByteArray -> byte[]
        result = java.io.ByteArrayOutputStream.toByteArray(v1);
        v2 = result;
        v4.mData = v2; // byte[]
        goto L_00e0;
        v0 = v4.mObj1; // java.lang.Object
        v0 = (android.os.Parcelable) v0;
        v4.mParcelable = v0; // android.os.Parcelable
        goto L_00e0;
        if (v5 != null) goto L_00ce;
        v0 = v4.mObj1; // java.lang.Object
        v0 = (android.os.Parcelable) v0;
        v4.mParcelable = v0; // android.os.Parcelable
        goto L_00e0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Can't serialize Icon created with IconCompat#createFromIcon";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        return;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0[v0] = v0;
        v0 = v45;
        } // end synchronized v0
        v0 = 0.0f; // 0x00000000
        v0 = v0;
        v0 = cmpl-float(v0, v0);
    }

    public android.view.View getHeaderView(int p0) {
        v1 = this;
        v2 = p0;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        // virtual: androidx.core.graphics.drawable.IconCompat.setTintList -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.setTintList(v1, v0);
        v0 = result;
        return v0;
    }

    public int getId() {
        v0 = this;
        v1 = v6;
        v0.mTintList = v1; // android.content.res.ColorStateList
        return v0;
    }

    public android.graphics.drawable.Drawable getItemBackground() {
        v0 = this;
        v1 = v6;
        v0.mTintMode = v1; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public int getItemHorizontalPadding() {
        v3 = this;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        v1 = v3.mType; // int
        v2 = "obj";
        switch (v1) { /* packed/sparse-switch */ }
        v1 = new java.lang.IllegalArgumentException();
        v2 = "Invalid icon";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        v1 = v3.mObj1; // java.lang.Object
        v1 = (byte[]) v0;
        v1 = (byte[]) v0;
        android.os.Bundle.putByteArray(v0, v2, v1);
        goto L_0074;
        v1 = v3.mObj1; // java.lang.Object
        v1 = (java.lang.String) v0;
        android.os.Bundle.putString(v0, v2, v1);
        goto L_0074;
        v1 = v3.mObj1; // java.lang.Object
        v1 = (android.graphics.Bitmap) v0;
        android.os.Bundle.putParcelable(v0, v2, v1);
        goto L_0074;
        v1 = v3.mObj1; // java.lang.Object
        v1 = (android.os.Parcelable) v0;
        android.os.Bundle.putParcelable(v0, v2, v1);
        v1 = v3.mType; // int
        v2 = "type";
        android.os.Bundle.putInt(v0, v2, v1);
        v1 = v3.mInt1; // int
        v2 = "int1";
        android.os.Bundle.putInt(v0, v2, v1);
        v1 = v3.mInt2; // int
        v2 = "int2";
        android.os.Bundle.putInt(v0, v2, v1);
        v1 = v3.mTintList; // android.content.res.ColorStateList
        if (v1 == null) goto L_00b8;
        v2 = "tint_list";
        android.os.Bundle.putParcelable(v0, v2, v1);
        v1 = v3.mTintMode; // android.graphics.PorterDuff$Mode
        v2 = androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE; // static android.graphics.PorterDuff$Mode
        if (v1 == v2) goto L_00d8;
        // virtual: android.graphics.PorterDuff$Mode.name -> java.lang.String
        result = android.graphics.PorterDuff$Mode.name(v1);
        v1 = result;
        v2 = "tint_mode";
        android.os.Bundle.putString(v0, v2, v1);
        return v0;
        v0 = v0;
        // op_0xff
        // op_0xff
        // fill-array-data v0
        } // end synchronized v0
        v0 = 0L;
        v0 = result;
        v0 = 0L;
        } // end synchronized v0
    }

    public int getItemIconPadding() {
        v3 = this;
        v0 = v3.mType; // int
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Unknown type";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_003e;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (android.graphics.Bitmap) v0;
        // static: android.graphics.drawable.Icon.createWithAdaptiveBitmap -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.createWithAdaptiveBitmap(v0);
        v0 = result;
        goto L_00b2;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (android.graphics.Bitmap) v0;
        v1 = 0;
        // static: androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon -> android.graphics.Bitmap
        result = androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon(v0, v1);
        v0 = result;
        // static: android.graphics.drawable.Icon.createWithBitmap -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.createWithBitmap(v0);
        v0 = result;
        goto L_00b2;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (java.lang.String) v0;
        // static: android.graphics.drawable.Icon.createWithContentUri -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.createWithContentUri(v0);
        v0 = result;
        goto L_00b2;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (byte[]) v0;
        v0 = (byte[]) v0;
        v1 = v3.mInt1; // int
        v2 = v3.mInt2; // int
        // static: android.graphics.drawable.Icon.createWithData -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.createWithData(v0, v1, v2);
        v0 = result;
        goto L_00b2;
        // virtual: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v3);
        v0 = result;
        v1 = v3.mInt1; // int
        // static: android.graphics.drawable.Icon.createWithResource -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.createWithResource(v0, v1);
        v0 = result;
        goto L_00b2;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (android.graphics.Bitmap) v0;
        // static: android.graphics.drawable.Icon.createWithBitmap -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.createWithBitmap(v0);
        v0 = result;
        v1 = v3.mTintList; // android.content.res.ColorStateList
        if (v1 == null) goto L_00c0;
        // virtual: android.graphics.drawable.Icon.setTintList -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.setTintList(v0, v1);
        v1 = v3.mTintMode; // android.graphics.PorterDuff$Mode
        v2 = androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE; // static android.graphics.PorterDuff$Mode
        if (v1 == v2) goto L_00d2;
        // virtual: android.graphics.drawable.Icon.setTintMode -> android.graphics.drawable.Icon
        result = android.graphics.drawable.Icon.setTintMode(v0, v1);
        return v0;
        v0 = v3.mObj1; // java.lang.Object
        v0 = (android.graphics.drawable.Icon) v0;
        return v0;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0 = v76;
        // op_0x41
        if (v0 == v0) goto L_00f8;
        goto L_00fc;
        v0 = result;
    }

    public android.content.res.ColorStateList getItemTextColor() {
        v4 = this;
        v0 = v4.mType; // int
        v1 = -1;
        if (v0 != v1) goto L_001c;
        v0 = v4.mObj1; // java.lang.Object
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v0);
        v0 = result;
        return v0;
        v0 = new java.lang.StringBuilder();
        v1 = "Icon(typ=";
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = v4.mType; // int
        // static: androidx.core.graphics.drawable.IconCompat.typeToString -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.typeToString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = v4.mType; // int
        switch (v1) { /* packed/sparse-switch */ }
        goto L_013c;
        v1 = " uri=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mObj1; // java.lang.Object
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        goto L_013c;
        v1 = " len=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mInt1; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mInt2; // int
        if (v1 == null) goto L_013c;
        v1 = " off=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mInt2; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        goto L_013c;
        v1 = " pkg=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.core.graphics.drawable.IconCompat.getResPackage -> java.lang.String
        result = androidx.core.graphics.drawable.IconCompat.getResPackage(v4);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " id=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        // virtual: androidx.core.graphics.drawable.IconCompat.getResId -> int
        result = androidx.core.graphics.drawable.IconCompat.getResId(v4);
        v3 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v3 = result;
        v0[v1] = v3;
        v2 = "0x%08x";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v2, v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        goto L_013c;
        v1 = " size=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mObj1; // java.lang.Object
        v1 = (android.graphics.Bitmap) v0;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mObj1; // java.lang.Object
        v1 = (android.graphics.Bitmap) v0;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mTintList; // android.content.res.ColorStateList
        if (v1 == null) goto L_015a;
        v1 = " tint=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mTintList; // android.content.res.ColorStateList
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mTintMode; // android.graphics.PorterDuff$Mode
        v2 = androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE; // static android.graphics.PorterDuff$Mode
        if (v1 == v2) goto L_017c;
        v1 = " mode=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4.mTintMode; // android.graphics.PorterDuff$Mode
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
        v0 = v0;
        v0.availMem = v0; // long
        v0 = cmpl-float(v0, v0);
        v0 = 0;
        v0 = v0;
        v0.availMem = v0; // long
    }

}
