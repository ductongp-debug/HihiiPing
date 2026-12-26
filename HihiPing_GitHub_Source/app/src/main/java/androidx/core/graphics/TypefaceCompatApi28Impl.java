package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompatApi28Impl;
public class TypefaceCompatApi28Impl extends androidx.core.graphics.TypefaceCompatApi26Impl {

    // --- Static Fields ---
    private static java.lang.String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD;
    private static java.lang.String DEFAULT_FAMILY;
    private static final int RESOLVE_BY_FONT_TABLE;
    private static java.lang.String TAG;

    static {
        v0 = "createFromFamiliesWithDefault";
        androidx.core.graphics.TypefaceCompatApi28Impl.CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = v0; // static java.lang.String
        v0 = "sans-serif";
        androidx.core.graphics.TypefaceCompatApi28Impl.DEFAULT_FAMILY = v0; // static java.lang.String
        v0 = "TypefaceCompatApi28Impl";
        androidx.core.graphics.TypefaceCompatApi28Impl.TAG = v0; // static java.lang.String
        return;
    }

    public void TypefaceCompatApi28Impl() {
        v0 = this;
        v0 = /* new androidx.core.graphics.TypefaceCompatApi26Impl(); */ androidx.core.graphics.TypefaceCompatApi26Impl.<init>(v0);
        return;
    }

    protected void setCollapsedTextColor(android.content.res.ColorStateList p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mFontFamily; // java.lang.Class
        v1 = 1;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v2 = 0;
        java.lang.reflect.Array.set(v0, v2, v8);
        v3 = v7.mCreateFromFamiliesWithDefault; // java.lang.reflect.Method
        v4 = 0;
        v5 = 4;
        v5 = new java.lang.Object[v5];
        v0[v5] = v0;
        v2 = "sans-serif";
        v0[v5] = v2;
        v1 = 2;
        v2 = -1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v6 = result;
        v0[v5] = v6;
        v1 = 3;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v2 = result;
        v0[v5] = v2;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v4, v5);
        v1 = result;
        v1 = (android.graphics.Typeface) v0;
        return v1;
        v0 = exception;
        goto L_006a;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    protected void setCollapsedTextGravity(int p0) {
        v6 = this;
        v7 = p0;
        v0 = 1;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v7, v0);
        v1 = result;
        v2 = android.graphics.Typeface.class;
        v3 = 4;
        v3 = new java.lang.Class[v3];
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v1);
        v4 = result;
        v5 = 0;
        v0[v3] = v4;
        v4 = java.lang.String.class;
        v0[v3] = v4;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v5 = 2;
        v0[v3] = v4;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v5 = 3;
        v0[v3] = v4;
        v4 = "createFromFamiliesWithDefault";
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v2, v4, v3);
        v2 = result;
        java.lang.reflect.Method.setAccessible(v2, v0);
        return v2;
    }

}
