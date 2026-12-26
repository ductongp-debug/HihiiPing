package androidx.core.view;

// Decompiled from: Landroidx/core/view/ViewConfigurationCompat;
public final class ViewConfigurationCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sGetScaledScrollFactorMethod;

    static {
        v0 = "ViewConfigCompat";
        androidx.core.view.ViewConfigurationCompat.TAG = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        if (v0 != v1) goto L_0048;
        v0 = android.view.ViewConfiguration.class;
        v1 = "getScaledScrollFactor";
        v2 = 0;
        v2 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v2);
        v0 = result;
        androidx.core.view.ViewConfigurationCompat.sGetScaledScrollFactorMethod = v0; // static java.lang.reflect.Method
        goto L_0048;
        v0 = exception;
        v1 = "ViewConfigCompat";
        v2 = "Could not find method getScaledScrollFactor() on ViewConfiguration";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
    }

    private void ViewConfigurationCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static float getLegacyScrollFactor(android.view.ViewConfiguration p0, android.content.Context p1) {
        v4 = p0;
        v5 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        if (v0 < v1) goto L_004e;
        v0 = androidx.core.view.ViewConfigurationCompat.sGetScaledScrollFactorMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_004e;
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v4, v1);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        v0 = (float) v0;
        return v0;
        v0 = exception;
        v1 = "ViewConfigCompat";
        v2 = "Could not find method getScaledScrollFactor() on ViewConfiguration";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v5);
        v1 = result;
        v2 = 16842829;
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v1 = result;
        if (v1 == null) goto L_008e;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        // virtual: android.util.TypedValue.getDimension -> float
        result = android.util.TypedValue.getDimension(v0, v1);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public static float getScaledHorizontalScrollFactor(android.view.ViewConfiguration p0, android.content.Context p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        // virtual: android.view.ViewConfiguration.getScaledHorizontalScrollFactor -> float
        result = android.view.ViewConfiguration.getScaledHorizontalScrollFactor(v2);
        v0 = result;
        return v0;
        // static: androidx.core.view.ViewConfigurationCompat.getLegacyScrollFactor -> float
        result = androidx.core.view.ViewConfigurationCompat.getLegacyScrollFactor(v2, v3);
        v0 = result;
        return v0;
    }

    public static int getScaledHoverSlop(android.view.ViewConfiguration p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewConfiguration.getScaledHoverSlop -> int
        result = android.view.ViewConfiguration.getScaledHoverSlop(v2);
        v0 = result;
        return v0;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v2);
        v0 = result;
        v0 = v0 / 2;
        return v0;
    }

    public static int getScaledPagingTouchSlop(android.view.ViewConfiguration p0) {
        v1 = p0;
        // virtual: android.view.ViewConfiguration.getScaledPagingTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledPagingTouchSlop(v1);
        v0 = result;
        return v0;
    }

    public static float getScaledVerticalScrollFactor(android.view.ViewConfiguration p0, android.content.Context p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        // virtual: android.view.ViewConfiguration.getScaledVerticalScrollFactor -> float
        result = android.view.ViewConfiguration.getScaledVerticalScrollFactor(v2);
        v0 = result;
        return v0;
        // static: androidx.core.view.ViewConfigurationCompat.getLegacyScrollFactor -> float
        result = androidx.core.view.ViewConfigurationCompat.getLegacyScrollFactor(v2, v3);
        v0 = result;
        return v0;
    }

    public static boolean hasPermanentMenuKey(android.view.ViewConfiguration p0) {
        v1 = p0;
        // virtual: android.view.ViewConfiguration.hasPermanentMenuKey -> boolean
        result = android.view.ViewConfiguration.hasPermanentMenuKey(v1);
        v0 = result;
        return v0;
    }

    public static boolean shouldShowMenuShortcutsWhenKeyboardPresent(android.view.ViewConfiguration p0, android.content.Context p1) {
        v4 = p0;
        v5 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        // virtual: android.view.ViewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent -> boolean
        result = android.view.ViewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent(v4);
        v0 = result;
        return v0;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v0 = result;
        v1 = "config_showMenuShortcutsWhenKeyboardPresent";
        v2 = "bool";
        v3 = "android";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v0, v1, v2, v3);
        v1 = result;
        if (v1 == null) goto L_0054;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v1);
        v2 = result;
        if (v2 == null) goto L_0054;
        v2 = 1;
        goto L_0056;
        v2 = 0;
        return v2;
    }

}
