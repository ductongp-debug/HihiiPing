package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/DrawableCompat;
public final class DrawableCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sGetLayoutDirectionMethod;
    private static boolean sGetLayoutDirectionMethodFetched;
    private static java.lang.reflect.Method sSetLayoutDirectionMethod;
    private static boolean sSetLayoutDirectionMethodFetched;

    static {
        v0 = "DrawableCompat";
        androidx.core.graphics.drawable.DrawableCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void DrawableCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void applyTheme(android.graphics.drawable.Drawable p0, android.content.res.Resources$Theme p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        android.graphics.drawable.Drawable.applyTheme(v2, v3);
        return;
    }

    public static boolean canApplyTheme(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.canApplyTheme -> boolean
        result = android.graphics.drawable.Drawable.canApplyTheme(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void clearColorFilter(android.graphics.drawable.Drawable p0) {
        v5 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0018;
        android.graphics.drawable.Drawable.clearColorFilter(v5);
        goto L_00b6;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_00b0;
        android.graphics.drawable.Drawable.clearColorFilter(v5);
        v0 = (v5 instanceof android.graphics.drawable.InsetDrawable) ? 1 : 0;
        if (v0 == null) goto L_0048;
        v0 = v5;
        v0 = (android.graphics.drawable.InsetDrawable) v0;
        // virtual: android.graphics.drawable.InsetDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.InsetDrawable.getDrawable(v0);
        v0 = result;
        androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(v0);
        goto L_00b6;
        v0 = (v5 instanceof androidx.core.graphics.drawable.WrappedDrawable) ? 1 : 0;
        if (v0 == null) goto L_0066;
        v0 = v5;
        v0 = (androidx.core.graphics.drawable.WrappedDrawable) v0;
        // interface: androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable(v0);
        v0 = result;
        androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(v0);
        goto L_00b6;
        v0 = (v5 instanceof android.graphics.drawable.DrawableContainer) ? 1 : 0;
        if (v0 == null) goto L_00b6;
        v0 = v5;
        v0 = (android.graphics.drawable.DrawableContainer) v0;
        // virtual: android.graphics.drawable.DrawableContainer.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.DrawableContainer.getConstantState(v0);
        v1 = result;
        v1 = (android.graphics.drawable.DrawableContainer$DrawableContainerState) v0;
        if (v1 == null) goto L_00ae;
        v2 = 0;
        // virtual: android.graphics.drawable.DrawableContainer$DrawableContainerState.getChildCount -> int
        result = android.graphics.drawable.DrawableContainer$DrawableContainerState.getChildCount(v1);
        v3 = result;
        if (v2 >= v3) goto L_00ae;
        // virtual: android.graphics.drawable.DrawableContainer$DrawableContainerState.getChild -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.DrawableContainer$DrawableContainerState.getChild(v1, v2);
        v4 = result;
        if (v4 == null) goto L_00a6;
        androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(v4);
        v2 = v2 + 1;
        goto L_0090;
        goto L_00b6;
        android.graphics.drawable.Drawable.clearColorFilter(v5);
        return;
    }

    public static int getAlpha(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.getAlpha -> int
        result = android.graphics.drawable.Drawable.getAlpha(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.graphics.ColorFilter getColorFilter(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.getColorFilter -> android.graphics.ColorFilter
        result = android.graphics.drawable.Drawable.getColorFilter(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getLayoutDirection(android.graphics.drawable.Drawable p0) {
        v6 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.getLayoutDirection -> int
        result = android.graphics.drawable.Drawable.getLayoutDirection(v6);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        v2 = 0;
        if (v0 < v1) goto L_00a4;
        v0 = androidx.core.graphics.drawable.DrawableCompat.sGetLayoutDirectionMethodFetched; // static boolean
        v1 = "DrawableCompat";
        if (v0 != null) goto L_006c;
        v0 = 1;
        v3 = android.graphics.drawable.Drawable.class;
        v4 = "getLayoutDirection";
        v5 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v3, v4, v5);
        v3 = result;
        androidx.core.graphics.drawable.DrawableCompat.sGetLayoutDirectionMethod = v3; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v3, v0);
        goto L_0068;
        v3 = exception;
        v4 = "Failed to retrieve getLayoutDirection() method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v4, v3);
        androidx.core.graphics.drawable.DrawableCompat.sGetLayoutDirectionMethodFetched = v0; // static boolean
        v0 = androidx.core.graphics.drawable.DrawableCompat.sGetLayoutDirectionMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_00a2;
        v3 = new java.lang.Object[v2];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v6, v3);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v3 = "Failed to invoke getLayoutDirection() via reflection";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3, v0);
        v1 = 0;
        androidx.core.graphics.drawable.DrawableCompat.sGetLayoutDirectionMethod = v1; // static java.lang.reflect.Method
        return v2;
        return v2;
    }

    public static void inflate(android.graphics.drawable.Drawable p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0028;
        android.graphics.drawable.Drawable.inflate(v2, v3, v4, v5, v6);
        goto L_002e;
        android.graphics.drawable.Drawable.inflate(v2, v3, v4, v5);
        return;
    }

    public static boolean isAutoMirrored(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.isAutoMirrored -> boolean
        result = android.graphics.drawable.Drawable.isAutoMirrored(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void jumpToCurrentState(android.graphics.drawable.Drawable p0) {
        v0 = p0;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        return;
    }

    public static void setAutoMirrored(android.graphics.drawable.Drawable p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        android.graphics.drawable.Drawable.setAutoMirrored(v2, v3);
        return;
    }

    public static void setHotspot(android.graphics.drawable.Drawable p0, float p1, float p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        android.graphics.drawable.Drawable.setHotspot(v2, v3, v4);
        return;
    }

    public static void setHotspotBounds(android.graphics.drawable.Drawable p0, int p1, int p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        android.graphics.drawable.Drawable.setHotspotBounds(v2, v3, v4, v5, v6);
        return;
    }

    public static boolean setLayoutDirection(android.graphics.drawable.Drawable p0, int p1) {
        v7 = p0;
        v8 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.graphics.drawable.Drawable.setLayoutDirection -> boolean
        result = android.graphics.drawable.Drawable.setLayoutDirection(v7, v8);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        v2 = 0;
        if (v0 < v1) goto L_00ae;
        v0 = androidx.core.graphics.drawable.DrawableCompat.sSetLayoutDirectionMethodFetched; // static boolean
        v1 = "DrawableCompat";
        v3 = 1;
        if (v0 != null) goto L_0078;
        v0 = android.graphics.drawable.Drawable.class;
        v4 = "setLayoutDirection";
        v5 = new java.lang.Class[v3];
        v6 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v5] = v6;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v4, v5);
        v0 = result;
        androidx.core.graphics.drawable.DrawableCompat.sSetLayoutDirectionMethod = v0; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v0, v3);
        goto L_0074;
        v0 = exception;
        v4 = "Failed to retrieve setLayoutDirection(int) method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v4, v0);
        androidx.core.graphics.drawable.DrawableCompat.sSetLayoutDirectionMethodFetched = v3; // static boolean
        v0 = androidx.core.graphics.drawable.DrawableCompat.sSetLayoutDirectionMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_00ac;
        v4 = new java.lang.Object[v3];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v5 = result;
        v0[v4] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v7, v4);
        return v3;
        v0 = exception;
        v3 = "Failed to invoke setLayoutDirection(int) via reflection";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3, v0);
        v1 = 0;
        androidx.core.graphics.drawable.DrawableCompat.sSetLayoutDirectionMethod = v1; // static java.lang.reflect.Method
        return v2;
        return v2;
    }

    public static void setTint(android.graphics.drawable.Drawable p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.graphics.drawable.Drawable.setTint(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.graphics.drawable.TintAwareDrawable) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.graphics.drawable.TintAwareDrawable) v0;
        androidx.core.graphics.drawable.TintAwareDrawable.setTint(v0, v3);
        return;
    }

    public static void setTintList(android.graphics.drawable.Drawable p0, android.content.res.ColorStateList p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.graphics.drawable.Drawable.setTintList(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.graphics.drawable.TintAwareDrawable) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.graphics.drawable.TintAwareDrawable) v0;
        androidx.core.graphics.drawable.TintAwareDrawable.setTintList(v0, v3);
        return;
    }

    public static void setTintMode(android.graphics.drawable.Drawable p0, android.graphics.PorterDuff$Mode p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.graphics.drawable.Drawable.setTintMode(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.graphics.drawable.TintAwareDrawable) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.graphics.drawable.TintAwareDrawable) v0;
        androidx.core.graphics.drawable.TintAwareDrawable.setTintMode(v0, v3);
        return;
    }

    public static android.graphics.drawable.Drawable unwrap(android.graphics.drawable.Drawable p0) {
        v1 = p0;
        v0 = (v1 instanceof androidx.core.graphics.drawable.WrappedDrawable) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v1;
        v0 = (androidx.core.graphics.drawable.WrappedDrawable) v0;
        // interface: androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable(v0);
        v0 = result;
        return v0;
        return v1;
    }

    public static android.graphics.drawable.Drawable wrap(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0012;
        return v2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0034;
        v0 = (v2 instanceof androidx.core.graphics.drawable.TintAwareDrawable) ? 1 : 0;
        if (v0 != null) goto L_0032;
        v0 = new androidx.core.graphics.drawable.WrappedDrawableApi21();
        v0 = /* new androidx.core.graphics.drawable.WrappedDrawableApi21(v2); */ androidx.core.graphics.drawable.WrappedDrawableApi21.<init>(v0, v2);
        return v0;
        return v2;
        v0 = (v2 instanceof androidx.core.graphics.drawable.TintAwareDrawable) ? 1 : 0;
        if (v0 != null) goto L_0048;
        v0 = new androidx.core.graphics.drawable.WrappedDrawableApi14();
        v0 = /* new androidx.core.graphics.drawable.WrappedDrawableApi14(v2); */ androidx.core.graphics.drawable.WrappedDrawableApi14.<init>(v0, v2);
        return v0;
        return v2;
    }

}
