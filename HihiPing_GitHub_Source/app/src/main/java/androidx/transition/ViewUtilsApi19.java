package androidx.transition;

// Decompiled from: Landroidx/transition/ViewUtilsApi19;
 class ViewUtilsApi19 extends androidx.transition.ViewUtilsBase {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sGetTransitionAlphaMethod;
    private static boolean sGetTransitionAlphaMethodFetched;
    private static java.lang.reflect.Method sSetTransitionAlphaMethod;
    private static boolean sSetTransitionAlphaMethodFetched;

    static {
        v0 = "ViewUtilsApi19";
        androidx.transition.ViewUtilsApi19.TAG = v0; // static java.lang.String
        return;
    }

     void ViewUtilsApi19() {
        v0 = this;
        v0 = /* new androidx.transition.ViewUtilsBase(); */ androidx.transition.ViewUtilsBase.<init>(v0);
        return;
    }

    private void fetchGetTransitionAlphaMethod() {
        v4 = this;
        v0 = androidx.transition.ViewUtilsApi19.sGetTransitionAlphaMethodFetched; // static boolean
        if (v0 != null) goto L_004a;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "getTransitionAlpha";
        v3 = 0;
        v3 = new java.lang.Class[v3];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewUtilsApi19.sGetTransitionAlphaMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_0046;
        v1 = exception;
        v2 = "ViewUtilsApi19";
        v3 = "Failed to retrieve getTransitionAlpha method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewUtilsApi19.sGetTransitionAlphaMethodFetched = v0; // static boolean
        return;
    }

    private void fetchSetTransitionAlphaMethod() {
        v6 = this;
        v0 = androidx.transition.ViewUtilsApi19.sSetTransitionAlphaMethodFetched; // static boolean
        if (v0 != null) goto L_0052;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "setTransitionAlpha";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = java.lang.Float.TYPE; // static java.lang.Class
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewUtilsApi19.sSetTransitionAlphaMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_004e;
        v1 = exception;
        v2 = "ViewUtilsApi19";
        v3 = "Failed to retrieve setTransitionAlpha method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewUtilsApi19.sSetTransitionAlphaMethodFetched = v0; // static boolean
        return;
    }

    public void method_35042() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_35045() {
        v3 = this;
        v4 = v9;
        androidx.transition.ViewUtilsApi19.fetchGetTransitionAlphaMethod(v3);
        v0 = androidx.transition.ViewUtilsApi19.sGetTransitionAlphaMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_004a;
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v4, v1);
        v0 = result;
        v0 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v0 = exception;
        // super: androidx.transition.ViewUtilsBase.getTransitionAlpha -> float
        result = androidx.transition.ViewUtilsBase.getTransitionAlpha(v3, v4);
        v0 = result;
        return v0;
    }

    public void method_35046() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_35047() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        androidx.transition.ViewUtilsApi19.fetchSetTransitionAlphaMethod(v4);
        v0 = androidx.transition.ViewUtilsApi19.sSetTransitionAlphaMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0050;
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v6);
        v3 = result;
        v0[v1] = v3;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v5, v1);
        goto L_004e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v0 = exception;
        goto L_0056;
        android.view.View.setAlpha(v5, v6);
        return;
    }

}
