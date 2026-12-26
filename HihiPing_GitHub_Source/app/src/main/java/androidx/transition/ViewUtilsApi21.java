package androidx.transition;

// Decompiled from: Landroidx/transition/ViewUtilsApi21;
 class ViewUtilsApi21 extends androidx.transition.ViewUtilsApi19 {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sSetAnimationMatrixMethod;
    private static boolean sSetAnimationMatrixMethodFetched;
    private static java.lang.reflect.Method sTransformMatrixToGlobalMethod;
    private static boolean sTransformMatrixToGlobalMethodFetched;
    private static java.lang.reflect.Method sTransformMatrixToLocalMethod;
    private static boolean sTransformMatrixToLocalMethodFetched;

    static {
        v0 = "ViewUtilsApi21";
        androidx.transition.ViewUtilsApi21.TAG = v0; // static java.lang.String
        return;
    }

     void ViewUtilsApi21() {
        v0 = this;
        v0 = /* new androidx.transition.ViewUtilsApi19(); */ androidx.transition.ViewUtilsApi19.<init>(v0);
        return;
    }

    private void fetchSetAnimationMatrix() {
        v6 = this;
        v0 = androidx.transition.ViewUtilsApi21.sSetAnimationMatrixMethodFetched; // static boolean
        if (v0 != null) goto L_0052;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "setAnimationMatrix";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = android.graphics.Matrix.class;
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewUtilsApi21.sSetAnimationMatrixMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_004e;
        v1 = exception;
        v2 = "ViewUtilsApi21";
        v3 = "Failed to retrieve setAnimationMatrix method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewUtilsApi21.sSetAnimationMatrixMethodFetched = v0; // static boolean
        return;
    }

    private void fetchTransformMatrixToGlobalMethod() {
        v6 = this;
        v0 = androidx.transition.ViewUtilsApi21.sTransformMatrixToGlobalMethodFetched; // static boolean
        if (v0 != null) goto L_0052;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "transformMatrixToGlobal";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = android.graphics.Matrix.class;
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewUtilsApi21.sTransformMatrixToGlobalMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_004e;
        v1 = exception;
        v2 = "ViewUtilsApi21";
        v3 = "Failed to retrieve transformMatrixToGlobal method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewUtilsApi21.sTransformMatrixToGlobalMethodFetched = v0; // static boolean
        return;
    }

    private void fetchTransformMatrixToLocalMethod() {
        v6 = this;
        v0 = androidx.transition.ViewUtilsApi21.sTransformMatrixToLocalMethodFetched; // static boolean
        if (v0 != null) goto L_0052;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "transformMatrixToLocal";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = android.graphics.Matrix.class;
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ViewUtilsApi21.sTransformMatrixToLocalMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_004e;
        v1 = exception;
        v2 = "ViewUtilsApi21";
        v3 = "Failed to retrieve transformMatrixToLocal method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ViewUtilsApi21.sTransformMatrixToLocalMethodFetched = v0; // static boolean
        return;
    }

    public void method_35061() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.transition.ViewUtilsApi21.fetchSetAnimationMatrix(v3);
        v0 = androidx.transition.ViewUtilsApi21.sSetAnimationMatrixMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0046;
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v4, v1);
        goto L_0046;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        // virtual: java.lang.IllegalAccessException.getCause -> java.lang.Throwable
        result = java.lang.IllegalAccessException.getCause(v0);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v0 = exception;
        return;
    }

    public void method_35062() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.transition.ViewUtilsApi21.fetchTransformMatrixToGlobalMethod(v3);
        v0 = androidx.transition.ViewUtilsApi21.sTransformMatrixToGlobalMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0046;
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v4, v1);
        goto L_0046;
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

    public void method_35063() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.transition.ViewUtilsApi21.fetchTransformMatrixToLocalMethod(v3);
        v0 = androidx.transition.ViewUtilsApi21.sTransformMatrixToLocalMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0046;
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v4, v1);
        goto L_0046;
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
