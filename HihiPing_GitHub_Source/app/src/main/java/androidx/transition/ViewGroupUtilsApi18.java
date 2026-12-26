package androidx.transition;

// Decompiled from: Landroidx/transition/ViewGroupUtilsApi18;
 class ViewGroupUtilsApi18 {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sSuppressLayoutMethod;
    private static boolean sSuppressLayoutMethodFetched;

    static {
        v0 = "ViewUtilsApi18";
        androidx.transition.ViewGroupUtilsApi18.TAG = v0; // static java.lang.String
        return;
    }

    private void ViewGroupUtilsApi18() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void fetchSuppressLayoutMethod() {
        v0 = androidx.transition.ViewGroupUtilsApi18.sSuppressLayoutMethodFetched; // static boolean
        if (v0 != null) goto L_004e;
        v0 = 1;
        v1 = android.view.ViewGroup.class;
        v2 = "suppressLayout";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewGroupUtilsApi18.sSuppressLayoutMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_004a;
        v1 = exception;
        v2 = "ViewUtilsApi18";
        v3 = "Failed to retrieve suppressLayout method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewGroupUtilsApi18.sSuppressLayoutMethodFetched = v0; // static boolean
        return;
    }

    static void suppressLayout(android.view.ViewGroup p0, boolean p1) {
        v5 = p0;
        v6 = p1;
        v0 = "ViewUtilsApi18";
        androidx.transition.ViewGroupUtilsApi18.fetchSuppressLayoutMethod();
        v1 = androidx.transition.ViewGroupUtilsApi18.sSuppressLayoutMethod; // static java.lang.reflect.Method
        if (v1 == null) goto L_0056;
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v6);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v1, v5, v2);
        goto L_0056;
        v1 = exception;
        v2 = "Error invoking suppressLayout method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v2, v1);
        goto L_0056;
        v1 = exception;
        v2 = "Failed to invoke suppressLayout method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v2, v1);
        return;
    }

}
