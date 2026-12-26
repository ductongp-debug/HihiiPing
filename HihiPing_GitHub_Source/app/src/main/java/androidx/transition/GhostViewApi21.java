package androidx.transition;

// Decompiled from: Landroidx/transition/GhostViewApi21;
 class GhostViewApi21 implements androidx.transition.GhostViewImpl {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sAddGhostMethod;
    private static boolean sAddGhostMethodFetched;
    private static java.lang.Class sGhostViewClass;
    private static boolean sGhostViewClassFetched;
    private static java.lang.reflect.Method sRemoveGhostMethod;
    private static boolean sRemoveGhostMethodFetched;

    // --- Instance Fields ---
    private final android.view.View mGhostView;

    static {
        v0 = "GhostViewApi21";
        androidx.transition.GhostViewApi21.TAG = v0; // static java.lang.String
        return;
    }

    private void GhostViewApi21(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mGhostView = v1; // android.view.View
        return;
    }

    static androidx.transition.GhostViewImpl addGhost(android.view.View p0, android.view.ViewGroup p1, android.graphics.Matrix p2) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        androidx.transition.GhostViewApi21.fetchAddGhostMethod();
        v0 = androidx.transition.GhostViewApi21.sAddGhostMethod; // static java.lang.reflect.Method
        v1 = 0;
        if (v0 == null) goto L_0064;
        v2 = new androidx.transition.GhostViewApi21();
        v3 = 3;
        v3 = new java.lang.Object[v3];
        v4 = 0;
        v0[v3] = v5;
        v4 = 1;
        v0[v3] = v6;
        v4 = 2;
        v0[v3] = v7;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v1, v3);
        v0 = result;
        v0 = (android.view.View) v0;
        v2 = /* new androidx.transition.GhostViewApi21(v0); */ androidx.transition.GhostViewApi21.<init>(v2, v0);
        return v2;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v0 = exception;
        return v1;
    }

    private static void fetchAddGhostMethod() {
        v0 = androidx.transition.GhostViewApi21.sAddGhostMethodFetched; // static boolean
        if (v0 != null) goto L_0068;
        v0 = 1;
        androidx.transition.GhostViewApi21.fetchGhostViewClass();
        v1 = androidx.transition.GhostViewApi21.sGhostViewClass; // static java.lang.Class
        v2 = "addGhost";
        v3 = 3;
        v3 = new java.lang.Class[v3];
        v4 = 0;
        v5 = android.view.View.class;
        v0[v3] = v5;
        v4 = android.view.ViewGroup.class;
        v0[v3] = v4;
        v4 = 2;
        v5 = android.graphics.Matrix.class;
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.GhostViewApi21.sAddGhostMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_0064;
        v1 = exception;
        v2 = "GhostViewApi21";
        v3 = "Failed to retrieve addGhost method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.GhostViewApi21.sAddGhostMethodFetched = v0; // static boolean
        return;
    }

    private static void fetchGhostViewClass() {
        v0 = androidx.transition.GhostViewApi21.sGhostViewClassFetched; // static boolean
        if (v0 != null) goto L_0036;
        v0 = "android.view.GhostView";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v0);
        v0 = result;
        androidx.transition.GhostViewApi21.sGhostViewClass = v0; // static java.lang.Class
        goto L_0030;
        v0 = exception;
        v1 = "GhostViewApi21";
        v2 = "Failed to retrieve GhostView class";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2, v0);
        v0 = 1;
        androidx.transition.GhostViewApi21.sGhostViewClassFetched = v0; // static boolean
        return;
    }

    private static void fetchRemoveGhostMethod() {
        v0 = androidx.transition.GhostViewApi21.sRemoveGhostMethodFetched; // static boolean
        if (v0 != null) goto L_0054;
        v0 = 1;
        androidx.transition.GhostViewApi21.fetchGhostViewClass();
        v1 = androidx.transition.GhostViewApi21.sGhostViewClass; // static java.lang.Class
        v2 = "removeGhost";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = android.view.View.class;
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.GhostViewApi21.sRemoveGhostMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_0050;
        v1 = exception;
        v2 = "GhostViewApi21";
        v3 = "Failed to retrieve removeGhost method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.GhostViewApi21.sRemoveGhostMethodFetched = v0; // static boolean
        return;
    }

    static void removeGhost(android.view.View p0) {
        v4 = p0;
        androidx.transition.GhostViewApi21.fetchRemoveGhostMethod();
        v0 = androidx.transition.GhostViewApi21.sRemoveGhostMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0040;
        v1 = 0;
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v1, v2);
        goto L_0040;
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

    public void method_34105() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_34106() {
        v1 = this;
        v2 = v7;
        v0 = v1.mGhostView; // android.view.View
        android.view.View.setVisibility(v0, v2);
        return;
    }

}
