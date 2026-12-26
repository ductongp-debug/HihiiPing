package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/CompoundButtonCompat;
public final class CompoundButtonCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Field sButtonDrawableField;
    private static boolean sButtonDrawableFieldFetched;

    static {
        v0 = "CompoundButtonCompat";
        androidx.core.widget.CompoundButtonCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void CompoundButtonCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.graphics.drawable.Drawable getButtonDrawable(android.widget.CompoundButton p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.CompoundButton.getButtonDrawable -> android.graphics.drawable.Drawable
        result = android.widget.CompoundButton.getButtonDrawable(v4);
        v0 = result;
        return v0;
        v0 = androidx.core.widget.CompoundButtonCompat.sButtonDrawableFieldFetched; // static boolean
        v1 = "CompoundButtonCompat";
        if (v0 != null) goto L_005a;
        v0 = 1;
        v2 = android.widget.CompoundButton.class;
        v3 = "mButtonDrawable";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v3);
        v2 = result;
        androidx.core.widget.CompoundButtonCompat.sButtonDrawableField = v2; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v2, v0);
        goto L_0056;
        v2 = exception;
        v3 = "Failed to retrieve mButtonDrawable field";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3, v2);
        androidx.core.widget.CompoundButtonCompat.sButtonDrawableFieldFetched = v0; // static boolean
        v0 = androidx.core.widget.CompoundButtonCompat.sButtonDrawableField; // static java.lang.reflect.Field
        v2 = 0;
        if (v0 == null) goto L_0084;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v4);
        v0 = result;
        v0 = (android.graphics.drawable.Drawable) v0;
        return v0;
        v0 = exception;
        v3 = "Failed to get button drawable via reflection";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3, v0);
        androidx.core.widget.CompoundButtonCompat.sButtonDrawableField = v2; // static java.lang.reflect.Field
        return v2;
    }

    public static android.content.res.ColorStateList getButtonTintList(android.widget.CompoundButton p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.CompoundButton.getButtonTintList -> android.content.res.ColorStateList
        result = android.widget.CompoundButton.getButtonTintList(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.TintableCompoundButton) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.TintableCompoundButton) v0;
        // interface: androidx.core.widget.TintableCompoundButton.getSupportButtonTintList -> android.content.res.ColorStateList
        result = androidx.core.widget.TintableCompoundButton.getSupportButtonTintList(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.graphics.PorterDuff$Mode getButtonTintMode(android.widget.CompoundButton p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.CompoundButton.getButtonTintMode -> android.graphics.PorterDuff$Mode
        result = android.widget.CompoundButton.getButtonTintMode(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.TintableCompoundButton) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.TintableCompoundButton) v0;
        // interface: androidx.core.widget.TintableCompoundButton.getSupportButtonTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.widget.TintableCompoundButton.getSupportButtonTintMode(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void setButtonTintList(android.widget.CompoundButton p0, android.content.res.ColorStateList p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.widget.CompoundButton.setButtonTintList(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.widget.TintableCompoundButton) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.widget.TintableCompoundButton) v0;
        androidx.core.widget.TintableCompoundButton.setSupportButtonTintList(v0, v3);
        return;
    }

    public static void setButtonTintMode(android.widget.CompoundButton p0, android.graphics.PorterDuff$Mode p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.widget.CompoundButton.setButtonTintMode(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.widget.TintableCompoundButton) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.widget.TintableCompoundButton) v0;
        androidx.core.widget.TintableCompoundButton.setSupportButtonTintMode(v0, v3);
        return;
    }

}
