package androidx.transition;

// Decompiled from: Landroidx/transition/ImageViewUtils;
 class ImageViewUtils {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sAnimateTransformMethod;
    private static boolean sAnimateTransformMethodFetched;

    static {
        v0 = "ImageViewUtils";
        androidx.transition.ImageViewUtils.TAG = v0; // static java.lang.String
        return;
    }

    private void ImageViewUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static void animateTransform(android.widget.ImageView p0, android.graphics.Matrix p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_001c;
        android.widget.ImageView.setImageMatrix(v3, v4);
        goto L_0056;
        androidx.transition.ImageViewUtils.fetchAnimateTransformMethod();
        v0 = androidx.transition.ImageViewUtils.sAnimateTransformMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0056;
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v1);
        goto L_0056;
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

    private static void fetchAnimateTransformMethod() {
        v0 = androidx.transition.ImageViewUtils.sAnimateTransformMethodFetched; // static boolean
        if (v0 != null) goto L_004e;
        v0 = 1;
        v1 = android.widget.ImageView.class;
        v2 = "animateTransform";
        v3 = new java.lang.Class[v0];
        v4 = 0;
        v5 = android.graphics.Matrix.class;
        v0[v3] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v2, v3);
        v1 = result;
        androidx.transition.ImageViewUtils.sAnimateTransformMethod = v1; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v0);
        goto L_004a;
        v1 = exception;
        v2 = "ImageViewUtils";
        v3 = "Failed to retrieve animateTransform method";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3, v1);
        androidx.transition.ImageViewUtils.sAnimateTransformMethodFetched = v0; // static boolean
        return;
    }

    static void reserveEndAnimateTransform(android.widget.ImageView p0, android.animation.Animator p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_0024;
        v0 = new androidx.transition.ImageViewUtils$1();
        v0 = /* new androidx.transition.ImageViewUtils$1(v2); */ androidx.transition.ImageViewUtils$1.<init>(v0, v2);
        android.animation.Animator.addListener(v3, v0);
        return;
    }

    static void startAnimateTransform(android.widget.ImageView p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_0052;
        // virtual: android.widget.ImageView.getScaleType -> android.widget.ImageView$ScaleType
        result = android.widget.ImageView.getScaleType(v3);
        v0 = result;
        v1 = androidx.transition.R$id.save_scale_type; // static int
        android.widget.ImageView.setTag(v3, v1, v0);
        v1 = android.widget.ImageView$ScaleType.MATRIX; // static android.widget.ImageView$ScaleType
        if (v0 != v1) goto L_003e;
        v1 = androidx.transition.R$id.save_image_matrix; // static int
        // virtual: android.widget.ImageView.getImageMatrix -> android.graphics.Matrix
        result = android.widget.ImageView.getImageMatrix(v3);
        v2 = result;
        android.widget.ImageView.setTag(v3, v1, v2);
        goto L_0048;
        v1 = android.widget.ImageView$ScaleType.MATRIX; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v3, v1);
        v1 = androidx.transition.MatrixUtils.IDENTITY_MATRIX; // static android.graphics.Matrix
        android.widget.ImageView.setImageMatrix(v3, v1);
        return;
    }

}
