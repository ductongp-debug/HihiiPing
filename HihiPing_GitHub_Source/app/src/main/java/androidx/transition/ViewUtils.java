package androidx.transition;

// Decompiled from: Landroidx/transition/ViewUtils;
 class ViewUtils {

    // --- Static Fields ---
    static final android.util.Property CLIP_BOUNDS;
    private static final androidx.transition.ViewUtilsBase IMPL;
    private static java.lang.String TAG;
    static final android.util.Property TRANSITION_ALPHA;
    private static final int VISIBILITY_MASK;
    private static java.lang.reflect.Field sViewFlagsField;
    private static boolean sViewFlagsFieldFetched;

    static {
        v0 = "ViewUtils";
        androidx.transition.ViewUtils.TAG = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_0026;
        v0 = new androidx.transition.ViewUtilsApi22();
        v0 = /* new androidx.transition.ViewUtilsApi22(); */ androidx.transition.ViewUtilsApi22.<init>(v0);
        androidx.transition.ViewUtils.IMPL = v0; // static androidx.transition.ViewUtilsBase
        goto L_006c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0042;
        v0 = new androidx.transition.ViewUtilsApi21();
        v0 = /* new androidx.transition.ViewUtilsApi21(); */ androidx.transition.ViewUtilsApi21.<init>(v0);
        androidx.transition.ViewUtils.IMPL = v0; // static androidx.transition.ViewUtilsBase
        goto L_006c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_005e;
        v0 = new androidx.transition.ViewUtilsApi19();
        v0 = /* new androidx.transition.ViewUtilsApi19(); */ androidx.transition.ViewUtilsApi19.<init>(v0);
        androidx.transition.ViewUtils.IMPL = v0; // static androidx.transition.ViewUtilsBase
        goto L_006c;
        v0 = new androidx.transition.ViewUtilsBase();
        v0 = /* new androidx.transition.ViewUtilsBase(); */ androidx.transition.ViewUtilsBase.<init>(v0);
        androidx.transition.ViewUtils.IMPL = v0; // static androidx.transition.ViewUtilsBase
        v0 = new androidx.transition.ViewUtils$1();
        v1 = java.lang.Float.class;
        v2 = "translationAlpha";
        v0 = /* new androidx.transition.ViewUtils$1(v1, v2); */ androidx.transition.ViewUtils$1.<init>(v0, v1, v2);
        androidx.transition.ViewUtils.TRANSITION_ALPHA = v0; // static android.util.Property
        v0 = new androidx.transition.ViewUtils$2();
        v1 = android.graphics.Rect.class;
        v2 = "clipBounds";
        v0 = /* new androidx.transition.ViewUtils$2(v1, v2); */ androidx.transition.ViewUtils$2.<init>(v0, v1, v2);
        androidx.transition.ViewUtils.CLIP_BOUNDS = v0; // static android.util.Property
        return;
    }

    private void ViewUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static void clearNonTransitionAlpha(android.view.View p0) {
        v1 = p0;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        androidx.transition.ViewUtilsBase.clearNonTransitionAlpha(v0, v1);
        return;
    }

    private static void fetchViewFlagsField() {
        v0 = androidx.transition.ViewUtils.sViewFlagsFieldFetched; // static boolean
        if (v0 != null) goto L_0040;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "mViewFlags";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v1, v2);
        v1 = result;
        androidx.transition.ViewUtils.sViewFlagsField = v1; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v1, v0);
        goto L_003c;
        v1 = exception;
        v2 = "ViewUtils";
        v3 = "fetchViewFlagsField: ";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3);
        androidx.transition.ViewUtils.sViewFlagsFieldFetched = v0; // static boolean
        return;
    }

    static androidx.transition.ViewOverlayImpl getOverlay(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001c;
        v0 = new androidx.transition.ViewOverlayApi18();
        v0 = /* new androidx.transition.ViewOverlayApi18(v2); */ androidx.transition.ViewOverlayApi18.<init>(v0, v2);
        return v0;
        // static: androidx.transition.ViewOverlayApi14.createFrom -> androidx.transition.ViewOverlayApi14
        result = androidx.transition.ViewOverlayApi14.createFrom(v2);
        v0 = result;
        return v0;
    }

    static float getTransitionAlpha(android.view.View p0) {
        v1 = p0;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        // virtual: androidx.transition.ViewUtilsBase.getTransitionAlpha -> float
        result = androidx.transition.ViewUtilsBase.getTransitionAlpha(v0, v1);
        v0 = result;
        return v0;
    }

    static androidx.transition.WindowIdImpl getWindowId(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001c;
        v0 = new androidx.transition.WindowIdApi18();
        v0 = /* new androidx.transition.WindowIdApi18(v2); */ androidx.transition.WindowIdApi18.<init>(v0, v2);
        return v0;
        v0 = new androidx.transition.WindowIdApi14();
        // virtual: android.view.View.getWindowToken -> android.os.IBinder
        result = android.view.View.getWindowToken(v2);
        v1 = result;
        v0 = /* new androidx.transition.WindowIdApi14(v1); */ androidx.transition.WindowIdApi14.<init>(v0, v1);
        return v0;
    }

    static void saveNonTransitionAlpha(android.view.View p0) {
        v1 = p0;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        androidx.transition.ViewUtilsBase.saveNonTransitionAlpha(v0, v1);
        return;
    }

    static void setAnimationMatrix(android.view.View p0, android.graphics.Matrix p1) {
        v1 = p0;
        v2 = p1;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        androidx.transition.ViewUtilsBase.setAnimationMatrix(v0, v1, v2);
        return;
    }

    static void setLeftTopRightBottom(android.view.View p0, int p1, int p2, int p3, int p4) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        v1 = v6;
        v2 = v7;
        v3 = v8;
        v4 = v9;
        v5 = v10;
        androidx.transition.ViewUtilsBase.setLeftTopRightBottom(v0, v1, v2, v3, v4, v5);
        return;
    }

    static void setTransitionAlpha(android.view.View p0, float p1) {
        v1 = p0;
        v2 = p1;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        androidx.transition.ViewUtilsBase.setTransitionAlpha(v0, v1, v2);
        return;
    }

    static void setTransitionVisibility(android.view.View p0, int p1) {
        v3 = p0;
        v4 = p1;
        androidx.transition.ViewUtils.fetchViewFlagsField();
        v0 = androidx.transition.ViewUtils.sViewFlagsField; // static java.lang.reflect.Field
        if (v0 == null) goto L_0032;
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v0, v3);
        v0 = result;
        v1 = androidx.transition.ViewUtils.sViewFlagsField; // static java.lang.reflect.Field
        v2 = v0 & -13;
        v2 |= v4;
        java.lang.reflect.Field.setInt(v1, v3, v2);
        goto L_0032;
        v0 = exception;
        return;
    }

    static void transformMatrixToGlobal(android.view.View p0, android.graphics.Matrix p1) {
        v1 = p0;
        v2 = p1;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        androidx.transition.ViewUtilsBase.transformMatrixToGlobal(v0, v1, v2);
        return;
    }

    static void transformMatrixToLocal(android.view.View p0, android.graphics.Matrix p1) {
        v1 = p0;
        v2 = p1;
        v0 = androidx.transition.ViewUtils.IMPL; // static androidx.transition.ViewUtilsBase
        androidx.transition.ViewUtilsBase.transformMatrixToLocal(v0, v1, v2);
        return;
    }

}
