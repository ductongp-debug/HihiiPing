package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/PopupWindowCompat;
public final class PopupWindowCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sGetWindowLayoutTypeMethod;
    private static boolean sGetWindowLayoutTypeMethodAttempted;
    private static java.lang.reflect.Field sOverlapAnchorField;
    private static boolean sOverlapAnchorFieldAttempted;
    private static java.lang.reflect.Method sSetWindowLayoutTypeMethod;
    private static boolean sSetWindowLayoutTypeMethodAttempted;

    static {
        v0 = "PopupWindowCompatApi21";
        androidx.core.widget.PopupWindowCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void PopupWindowCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean getOverlapAnchor(android.widget.PopupWindow p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.PopupWindow.getOverlapAnchor -> boolean
        result = android.widget.PopupWindow.getOverlapAnchor(v4);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0092;
        v0 = androidx.core.widget.PopupWindowCompat.sOverlapAnchorFieldAttempted; // static boolean
        v1 = "PopupWindowCompatApi21";
        if (v0 != null) goto L_0066;
        v0 = 1;
        v2 = android.widget.PopupWindow.class;
        v3 = "mOverlapAnchor";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v3);
        v2 = result;
        androidx.core.widget.PopupWindowCompat.sOverlapAnchorField = v2; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v2, v0);
        goto L_0062;
        v2 = exception;
        v3 = "Could not fetch mOverlapAnchor field from PopupWindow";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3, v2);
        androidx.core.widget.PopupWindowCompat.sOverlapAnchorFieldAttempted = v0; // static boolean
        v0 = androidx.core.widget.PopupWindowCompat.sOverlapAnchorField; // static java.lang.reflect.Field
        if (v0 == null) goto L_0092;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v4);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v2 = "Could not get overlap anchor field in PopupWindow";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2, v0);
        v0 = 0;
        return v0;
    }

    public static int getWindowLayoutType(android.widget.PopupWindow p0) {
        v5 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.PopupWindow.getWindowLayoutType -> int
        result = android.widget.PopupWindow.getWindowLayoutType(v5);
        v0 = result;
        return v0;
        v0 = androidx.core.widget.PopupWindowCompat.sGetWindowLayoutTypeMethodAttempted; // static boolean
        v1 = 0;
        if (v0 != null) goto L_004e;
        v0 = 1;
        v2 = android.widget.PopupWindow.class;
        v3 = "getWindowLayoutType";
        v4 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v2, v3, v4);
        v2 = result;
        androidx.core.widget.PopupWindowCompat.sGetWindowLayoutTypeMethod = v2; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v2, v0);
        goto L_004a;
        v2 = exception;
        androidx.core.widget.PopupWindowCompat.sGetWindowLayoutTypeMethodAttempted = v0; // static boolean
        v0 = androidx.core.widget.PopupWindowCompat.sGetWindowLayoutTypeMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0072;
        v2 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v5, v2);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        return v1;
    }

    public static void setOverlapAnchor(android.widget.PopupWindow p0, boolean p1) {
        v4 = p0;
        v5 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001c;
        android.widget.PopupWindow.setOverlapAnchor(v4, v5);
        goto L_008e;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_008e;
        v0 = androidx.core.widget.PopupWindowCompat.sOverlapAnchorFieldAttempted; // static boolean
        v1 = "PopupWindowCompatApi21";
        if (v0 != null) goto L_0068;
        v0 = 1;
        v2 = android.widget.PopupWindow.class;
        v3 = "mOverlapAnchor";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v3);
        v2 = result;
        androidx.core.widget.PopupWindowCompat.sOverlapAnchorField = v2; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v2, v0);
        goto L_0064;
        v2 = exception;
        v3 = "Could not fetch mOverlapAnchor field from PopupWindow";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3, v2);
        androidx.core.widget.PopupWindowCompat.sOverlapAnchorFieldAttempted = v0; // static boolean
        v0 = androidx.core.widget.PopupWindowCompat.sOverlapAnchorField; // static java.lang.reflect.Field
        if (v0 == null) goto L_008e;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v5);
        v2 = result;
        java.lang.reflect.Field.set(v0, v4, v2);
        goto L_008e;
        v0 = exception;
        v2 = "Could not set overlap anchor field in PopupWindow";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2, v0);
        return;
    }

    public static void setWindowLayoutType(android.widget.PopupWindow p0, int p1) {
        v6 = p0;
        v7 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001c;
        android.widget.PopupWindow.setWindowLayoutType(v6, v7);
        return;
        v0 = androidx.core.widget.PopupWindowCompat.sSetWindowLayoutTypeMethodAttempted; // static boolean
        v1 = 0;
        v2 = 1;
        if (v0 != null) goto L_0058;
        v0 = android.widget.PopupWindow.class;
        v3 = "setWindowLayoutType";
        v4 = new java.lang.Class[v2];
        v5 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v4] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v3, v4);
        v0 = result;
        androidx.core.widget.PopupWindowCompat.sSetWindowLayoutTypeMethod = v0; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v0, v2);
        goto L_0054;
        v0 = exception;
        androidx.core.widget.PopupWindowCompat.sSetWindowLayoutTypeMethodAttempted = v2; // static boolean
        v0 = androidx.core.widget.PopupWindowCompat.sSetWindowLayoutTypeMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_007a;
        v2 = new java.lang.Object[v2];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v3 = result;
        v0[v2] = v3;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v6, v2);
        goto L_007a;
        v0 = exception;
        return;
    }

    public static void showAsDropDown(android.widget.PopupWindow p0, android.view.View p1, int p2, int p3, int p4) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0028;
        android.widget.PopupWindow.showAsDropDown(v4, v5, v6, v7, v8);
        goto L_0060;
        v0 = v6;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v5);
        v1 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v8, v1);
        v1 = result;
        v1 = v1 & 7;
        v2 = 5;
        if (v1 != v2) goto L_005a;
        // virtual: android.widget.PopupWindow.getWidth -> int
        result = android.widget.PopupWindow.getWidth(v4);
        v2 = result;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v3 = result;
        v2 -= v3;
        v0 -= v2;
        android.widget.PopupWindow.showAsDropDown(v4, v5, v0, v7);
        return;
    }

}
