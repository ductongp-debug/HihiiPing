package androidx.transition;

// Decompiled from: Landroidx/transition/ViewUtilsApi22;
 class ViewUtilsApi22 extends androidx.transition.ViewUtilsApi21 {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sSetLeftTopRightBottomMethod;
    private static boolean sSetLeftTopRightBottomMethodFetched;

    static {
        v0 = "ViewUtilsApi22";
        androidx.transition.ViewUtilsApi22.TAG = v0; // static java.lang.String
        return;
    }

     void ViewUtilsApi22() {
        v0 = this;
        v0 = /* new androidx.transition.ViewUtilsApi21(); */ androidx.transition.ViewUtilsApi21.<init>(v0);
        return;
    }

    private void fetchSetLeftTopRightBottomMethod() {
        v6 = this;
        v0 = androidx.transition.ViewUtilsApi22.sSetLeftTopRightBottomMethodFetched; // static boolean
        if (v0 != null) goto L_0070;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "setLeftTopRightBottom";
        v3 = 4;
        v3 = new java.lang.Class[v3];
        v4 = 0;
        v5 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v3] = v5;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v3] = v4;
        v4 = 2;
        v5 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v3] = v5;
        v4 = 3;
        v5 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewUtilsApi22.sSetLeftTopRightBottomMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_006c;
        v1 = exception;
        v2 = "ViewUtilsApi22";
        v3 = "Failed to retrieve setLeftTopRightBottom method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewUtilsApi22.sSetLeftTopRightBottomMethodFetched = v0; // static boolean
        return;
    }

    public void method_35073() {
        v4 = this;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        androidx.transition.ViewUtilsApi22.fetchSetLeftTopRightBottomMethod(v4);
        v0 = androidx.transition.ViewUtilsApi22.sSetLeftTopRightBottomMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0084;
        v1 = 4;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v3 = result;
        v0[v1] = v3;
        v2 = 1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v3 = result;
        v0[v1] = v3;
        v2 = 2;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v3 = result;
        v0[v1] = v3;
        v2 = 3;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v3 = result;
        v0[v1] = v3;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v5, v1);
        goto L_0084;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v0 = exception;
        return;
    }

}
