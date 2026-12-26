package androidx.transition;

// Decompiled from: Landroidx/transition/ViewGroupUtilsApi14;
 class ViewGroupUtilsApi14 {

    // --- Static Fields ---
    private static final int LAYOUT_TRANSITION_CHANGING;
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sCancelMethod;
    private static boolean sCancelMethodFetched;
    private static android.animation.LayoutTransition sEmptyLayoutTransition;
    private static java.lang.reflect.Field sLayoutSuppressedField;
    private static boolean sLayoutSuppressedFieldFetched;

    static {
        v0 = "ViewGroupUtilsApi14";
        androidx.transition.ViewGroupUtilsApi14.TAG = v0; // static java.lang.String
        return;
    }

    private void ViewGroupUtilsApi14() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void cancelLayoutTransition(android.animation.LayoutTransition p0) {
        v7 = p0;
        v0 = androidx.transition.ViewGroupUtilsApi14.sCancelMethodFetched; // static boolean
        v1 = "Failed to access cancel method by reflection";
        v2 = 0;
        v3 = "ViewGroupUtilsApi14";
        if (v0 != null) goto L_004a;
        v0 = 1;
        v4 = android.animation.LayoutTransition.class;
        v5 = "cancel";
        v6 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v4, v5, v6);
        v4 = result;
        androidx.transition.ViewGroupUtilsApi14.sCancelMethod = v4; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v4, v0);
        goto L_0046;
        v4 = exception;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v1);
        androidx.transition.ViewGroupUtilsApi14.sCancelMethodFetched = v0; // static boolean
        v0 = androidx.transition.ViewGroupUtilsApi14.sCancelMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0076;
        v2 = new java.lang.Object[v2];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v7, v2);
        goto L_0076;
        v0 = exception;
        v1 = "Failed to invoke cancel method by reflection";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v1);
        goto L_0076;
        v0 = exception;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v1);
        return;
    }

    static void suppressLayout(android.view.ViewGroup p0, boolean p1) {
        v6 = p0;
        v7 = p1;
        v0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        v1 = 0;
        v2 = 1;
        v3 = 0;
        if (v0 != null) goto L_0058;
        v0 = new androidx.transition.ViewGroupUtilsApi14$1();
        v0 = /* new androidx.transition.ViewGroupUtilsApi14$1(); */ androidx.transition.ViewGroupUtilsApi14$1.<init>(v0);
        androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition = v0; // static android.animation.LayoutTransition
        v4 = 2;
        android.animation.LayoutTransition.setAnimator(v0, v4, v3);
        v0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        android.animation.LayoutTransition.setAnimator(v0, v1, v3);
        v0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        android.animation.LayoutTransition.setAnimator(v0, v2, v3);
        v0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        v4 = 3;
        android.animation.LayoutTransition.setAnimator(v0, v4, v3);
        v0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        v4 = 4;
        android.animation.LayoutTransition.setAnimator(v0, v4, v3);
        if (v7 == null) goto L_0098;
        // virtual: android.view.ViewGroup.getLayoutTransition -> android.animation.LayoutTransition
        result = android.view.ViewGroup.getLayoutTransition(v6);
        v0 = result;
        if (v0 == null) goto L_008c;
        // virtual: android.animation.LayoutTransition.isRunning -> boolean
        result = android.animation.LayoutTransition.isRunning(v0);
        v1 = result;
        if (v1 == null) goto L_007a;
        androidx.transition.ViewGroupUtilsApi14.cancelLayoutTransition(v0);
        v1 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        if (v0 == v1) goto L_008c;
        v1 = androidx.transition.R$id.transition_layout_save; // static int
        android.view.ViewGroup.setTag(v6, v1, v0);
        v1 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition; // static android.animation.LayoutTransition
        android.view.ViewGroup.setLayoutTransition(v6, v1);
        goto L_013c;
        android.view.ViewGroup.setLayoutTransition(v6, v3);
        v0 = androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedFieldFetched; // static boolean
        v4 = "ViewGroupUtilsApi14";
        if (v0 != null) goto L_00dc;
        v0 = android.view.ViewGroup.class;
        v5 = "mLayoutSuppressed";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v5);
        v0 = result;
        androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField = v0; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v0, v2);
        goto L_00d8;
        v0 = exception;
        v5 = "Failed to access mLayoutSuppressed field by reflection";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v4, v5);
        androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedFieldFetched = v2; // static boolean
        v0 = 0;
        v2 = androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField; // static java.lang.reflect.Field
        if (v2 == null) goto L_010e;
        // virtual: java.lang.reflect.Field.getBoolean -> boolean
        result = java.lang.reflect.Field.getBoolean(v2, v6);
        v2 = result;
        v0 = v2;
        if (v0 == null) goto L_00fe;
        v2 = androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField; // static java.lang.reflect.Field
        java.lang.reflect.Field.setBoolean(v2, v6, v1);
        goto L_010e;
        v1 = exception;
        v2 = "Failed to get mLayoutSuppressed field by reflection";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v4, v2);
        if (v0 == null) goto L_0118;
        android.view.ViewGroup.requestLayout(v6);
        v1 = androidx.transition.R$id.transition_layout_save; // static int
        // virtual: android.view.ViewGroup.getTag -> java.lang.Object
        result = android.view.ViewGroup.getTag(v6, v1);
        v1 = result;
        v1 = (android.animation.LayoutTransition) v0;
        if (v1 == null) goto L_013c;
        v2 = androidx.transition.R$id.transition_layout_save; // static int
        android.view.ViewGroup.setTag(v6, v2, v3);
        android.view.ViewGroup.setLayoutTransition(v6, v1);
        return;
    }

}
