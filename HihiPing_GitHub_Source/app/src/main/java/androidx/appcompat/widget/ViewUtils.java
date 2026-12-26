package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ViewUtils;
public class ViewUtils {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sComputeFitSystemWindowsMethod;

    static {
        v0 = "ViewUtils";
        androidx.appcompat.widget.ViewUtils.TAG = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0072;
        v0 = android.view.View.class;
        v1 = "computeFitSystemWindows";
        v2 = 2;
        v2 = new java.lang.Class[v2];
        v3 = 0;
        v4 = android.graphics.Rect.class;
        v0[v2] = v4;
        v3 = android.graphics.Rect.class;
        v4 = 1;
        v0[v2] = v3;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v2);
        v0 = result;
        androidx.appcompat.widget.ViewUtils.sComputeFitSystemWindowsMethod = v0; // static java.lang.reflect.Method
        // virtual: java.lang.reflect.Method.isAccessible -> boolean
        result = java.lang.reflect.Method.isAccessible(v0);
        v0 = result;
        if (v0 != null) goto L_005c;
        v0 = androidx.appcompat.widget.ViewUtils.sComputeFitSystemWindowsMethod; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v0, v4);
        goto L_0072;
        v0 = exception;
        v1 = "ViewUtils";
        v2 = "Could not find method computeFitSystemWindows. Oh well.";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2);
        return;
    }

    private void ViewUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void computeFitSystemWindows(android.view.View p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = androidx.appcompat.widget.ViewUtils.sComputeFitSystemWindowsMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0042;
        v1 = 2;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v4;
        v2 = 1;
        v0[v1] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v1);
        goto L_0042;
        v0 = exception;
        v1 = "ViewUtils";
        v2 = "Could not invoke computeFitSystemWindows";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2, v0);
        return;
    }

    public static boolean isLayoutRtl(android.view.View p0) {
        v2 = p0;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0014;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    public static void makeOptionalFitsSystemWindows(android.view.View p0) {
        v6 = p0;
        v0 = "Could not invoke makeOptionalFitsSystemWindows";
        v1 = "ViewUtils";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v2 < v3) goto L_007c;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v2 = result;
        v3 = "makeOptionalFitsSystemWindows";
        v4 = 0;
        v5 = new java.lang.Class[v4];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v2, v3, v5);
        v2 = result;
        // virtual: java.lang.reflect.Method.isAccessible -> boolean
        result = java.lang.reflect.Method.isAccessible(v2);
        v3 = result;
        if (v3 != null) goto L_004c;
        v3 = 1;
        java.lang.reflect.Method.setAccessible(v2, v3);
        v3 = new java.lang.Object[v4];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v6, v3);
        goto L_007c;
        v2 = exception;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v0, v2);
        goto L_007c;
        v2 = exception;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v0, v2);
        goto L_007c;
        v0 = exception;
        v2 = "Could not find method makeOptionalFitsSystemWindows. Oh well...";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2);
        return;
    }

}
