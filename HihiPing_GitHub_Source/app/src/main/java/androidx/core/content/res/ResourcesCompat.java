package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/ResourcesCompat;
public final class ResourcesCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;

    static {
        v0 = "ResourcesCompat";
        androidx.core.content.res.ResourcesCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void ResourcesCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getColor(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0022;
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v2, v3, v4);
        v0 = result;
        return v0;
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v2, v3);
        v0 = result;
        return v0;
    }

    public static android.content.res.ColorStateList getColorStateList(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0022;
        // virtual: android.content.res.Resources.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.Resources.getColorStateList(v2, v3, v4);
        v0 = result;
        return v0;
        // virtual: android.content.res.Resources.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.Resources.getColorStateList(v2, v3);
        v0 = result;
        return v0;
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v2, v3, v4);
        v0 = result;
        return v0;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v2, v3);
        v0 = result;
        return v0;
    }

    public static android.graphics.drawable.Drawable getDrawableForDensity(android.content.res.Resources p0, int p1, int p2, android.content.res.Resources$Theme p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        // virtual: android.content.res.Resources.getDrawableForDensity -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawableForDensity(v2, v3, v4, v5);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_003c;
        // virtual: android.content.res.Resources.getDrawableForDensity -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawableForDensity(v2, v3, v4);
        v0 = result;
        return v0;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v2, v3);
        v0 = result;
        return v0;
    }

    public static android.graphics.Typeface getFont(android.content.Context p0, int p1) {
        v8 = p0;
        v9 = p1;
        // virtual: android.content.Context.isRestricted -> boolean
        result = android.content.Context.isRestricted(v8);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 0;
        return v0;
        v3 = new android.util.TypedValue();
        v3 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v3);
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v7 = 0;
        v1 = v8;
        v2 = v9;
        result = androidx.core.content.res.ResourcesCompat.loadFont(v1, v2, v3, v4, v5, v6, v7); // android.graphics.Typeface
        v0 = result;
        return v0;
    }

    public static android.graphics.Typeface getFont(android.content.Context p0, int p1, android.util.TypedValue p2, int p3, androidx.core.content.res.ResourcesCompat$FontCallback p4) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        // virtual: android.content.Context.isRestricted -> boolean
        result = android.content.Context.isRestricted(v8);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 0;
        return v0;
        v6 = 0;
        v7 = 1;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        result = androidx.core.content.res.ResourcesCompat.loadFont(v1, v2, v3, v4, v5, v6, v7); // android.graphics.Typeface
        v0 = result;
        return v0;
    }

    public static void getFont(android.content.Context p0, int p1, androidx.core.content.res.ResourcesCompat$FontCallback p2, android.os.Handler p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v10);
        // virtual: android.content.Context.isRestricted -> boolean
        result = android.content.Context.isRestricted(v8);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = -4;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v10, v0, v11);
        return;
        v3 = new android.util.TypedValue();
        v3 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v3);
        v4 = 0;
        v7 = 0;
        v1 = v8;
        v2 = v9;
        v5 = v10;
        v6 = v11;
        result = androidx.core.content.res.ResourcesCompat.loadFont(v1, v2, v3, v4, v5, v6, v7); // android.graphics.Typeface
        return;
    }

    private static android.graphics.Typeface loadFont(android.content.Context p0, int p1, android.util.TypedValue p2, int p3, androidx.core.content.res.ResourcesCompat$FontCallback p4, android.os.Handler p5, boolean p6) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v14 = p5;
        v15 = p6;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v9);
        v8 = result;
        v0 = 1;
        android.content.res.Resources.getValue(v8, v10, v11, v0);
        v0 = v9;
        v1 = v8;
        v2 = v11;
        v3 = v10;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        result = androidx.core.content.res.ResourcesCompat.loadFont(v0, v1, v2, v3, v4, v5, v6, v7); // android.graphics.Typeface
        v0 = result;
        if (v0 != null) goto L_0092;
        if (v13 == null) goto L_004e;
        goto L_0092;
        v1 = new android.content.res.Resources$NotFoundException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Font resource ID #0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v10);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " could not be retrieved.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new android.content.res.Resources$NotFoundException(v2); */ android.content.res.Resources$NotFoundException.<init>(v1, v2);
        throw v1;
        return v0;
    }

    private static android.graphics.Typeface loadFont(android.content.Context p0, android.content.res.Resources p1, android.util.TypedValue p2, int p3, int p4, androidx.core.content.res.ResourcesCompat$FontCallback p5, android.os.Handler p6, boolean p7) {
        v19 = p0;
        v20 = p1;
        v21 = p2;
        v22 = p3;
        v23 = p4;
        v24 = p5;
        v25 = p6;
        v26 = p7;
        v9 = v20;
        v10 = v21;
        v11 = v22;
        v12 = v23;
        v13 = v24;
        v14 = v25;
        v15 = "ResourcesCompat";
        v0 = v10.string; // java.lang.CharSequence
        if (v0 == null) goto L_0216;
        v0 = v10.string; // java.lang.CharSequence
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v0);
        v8 = result;
        v0 = "res/";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v8, v0);
        v0 = result;
        v16 = 0;
        v7 = -3;
        if (v0 != null) goto L_0076;
        if (v13 == null) goto L_0074;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v13, v7, v14);
        return v0;
        // static: androidx.core.graphics.TypefaceCompat.findFromCache -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompat.findFromCache(v9, v11, v12);
        v6 = result;
        if (v6 == null) goto L_008e;
        if (v13 == null) goto L_008c;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackSuccessAsync(v13, v6, v14);
        return v6;
        // virtual: java.lang.String.toLowerCase -> java.lang.String
        result = java.lang.String.toLowerCase(v8);
        v0 = result;
        v1 = ".xml";
        // virtual: java.lang.String.endsWith -> boolean
        result = java.lang.String.endsWith(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0150;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v9, v11);
        v0 = result;
        // static: androidx.core.content.res.FontResourcesParserCompat.parse -> androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry
        result = androidx.core.content.res.FontResourcesParserCompat.parse(v0, v9);
        v1 = result;
        v17 = v1;
        if (v17 != null) goto L_00f2;
        v1 = "Failed to find font-family tag";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v15, v1);
        if (v13 == null) goto L_00d8;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v13, v7, v14);
        return v0;
        v0 = exception;
        v1 = v19;
        v10 = v8;
        goto L_01a4;
        v0 = exception;
        v1 = v19;
        v10 = v8;
        goto L_01dc;
        v1 = v19;
        v2 = v17;
        v3 = v20;
        v4 = v22;
        v5 = v23;
        v18 = v6;
        v6 = v24;
        v10 = -3;
        v7 = v25;
        v10 = v8;
        v8 = v26;
        result = androidx.core.graphics.TypefaceCompat.createFromResourcesFamilyXml(v1, v2, v3, v4, v5, v6, v7, v8); // android.graphics.Typeface
        v1 = result;
        return v1;
        v0 = exception;
        v1 = v19;
        goto L_018a;
        v0 = exception;
        v1 = v19;
        goto L_0192;
        v0 = exception;
        v18 = v6;
        v10 = v8;
        v1 = v19;
        goto L_01a4;
        v0 = exception;
        v18 = v6;
        v10 = v8;
        v1 = v19;
        goto L_01dc;
        v18 = v6;
        v10 = v8;
        v1 = v19;
        // static: androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(v1, v9, v11, v10, v12);
        v0 = result;
        v6 = v0;
        if (v13 == null) goto L_0186;
        if (v6 == null) goto L_0174;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackSuccessAsync(v13, v6, v14);
        goto L_0186;
        v2 = -3;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v13, v2, v14);
        goto L_0186;
        v0 = exception;
        goto L_01a4;
        v0 = exception;
        goto L_01dc;
        return v6;
        v0 = exception;
        v6 = v18;
        goto L_01a4;
        v0 = exception;
        v6 = v18;
        goto L_01dc;
        v0 = exception;
        v1 = v19;
        v18 = v6;
        v10 = v8;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed to read xml resource ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v15, v2, v0);
        goto L_0208;
        v0 = exception;
        v1 = v19;
        v18 = v6;
        v10 = v8;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed to parse xml resource ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v15, v2, v0);
        if (v13 == null) goto L_0214;
        v2 = -3;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v13, v2, v14);
        return v0;
        v1 = v19;
        v0 = new android.content.res.Resources$NotFoundException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Resource \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: android.content.res.Resources.getResourceName -> java.lang.String
        result = android.content.res.Resources.getResourceName(v9, v11);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = "\" (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        result = java.lang.Integer.toHexString(v22); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ") is not a Font: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v21;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v0 = /* new android.content.res.Resources$NotFoundException(v2); */ android.content.res.Resources$NotFoundException.<init>(v0, v2);
        throw v0;
    }

}
