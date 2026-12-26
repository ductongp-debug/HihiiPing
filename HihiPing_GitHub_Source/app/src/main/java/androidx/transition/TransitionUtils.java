package androidx.transition;

// Decompiled from: Landroidx/transition/TransitionUtils;
 class TransitionUtils {

    // --- Static Fields ---
    private static final boolean HAS_IS_ATTACHED_TO_WINDOW;
    private static final boolean HAS_OVERLAY;
    private static final boolean HAS_PICTURE_BITMAP;
    private static final int MAX_IMAGE_SIZE;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 1;
        v2 = 0;
        v3 = 19;
        if (v0 < v3) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        androidx.transition.TransitionUtils.HAS_IS_ATTACHED_TO_WINDOW = v0; // static boolean
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 18;
        if (v0 < v3) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        androidx.transition.TransitionUtils.HAS_OVERLAY = v0; // static boolean
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 28;
        if (v0 < v3) goto L_003e;
        goto L_0040;
        v1 = 0;
        androidx.transition.TransitionUtils.HAS_PICTURE_BITMAP = v1; // static boolean
        return;
    }

    private void TransitionUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static android.view.View copyViewImage(android.view.ViewGroup p0, android.view.View p1, android.view.View p2) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v13);
        v1 = result;
        v1 = -v1;
        v1 = (float) v1;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v13);
        v2 = result;
        v2 = -v2;
        v2 = (float) v2;
        android.graphics.Matrix.setTranslate(v0, v1, v2);
        androidx.transition.ViewUtils.transformMatrixToGlobal(v12, v0);
        androidx.transition.ViewUtils.transformMatrixToLocal(v11, v0);
        v1 = new android.graphics.RectF();
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v12);
        v2 = result;
        v2 = (float) v2;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v12);
        v3 = result;
        v3 = (float) v3;
        v4 = 0;
        v1 = /* new android.graphics.RectF(v4, v4, v2, v3); */ android.graphics.RectF.<init>(v1, v4, v4, v2, v3);
        // virtual: android.graphics.Matrix.mapRect -> boolean
        result = android.graphics.Matrix.mapRect(v0, v1);
        v2 = v1.left; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v3 = v1.top; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        v4 = v1.right; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v4);
        v4 = result;
        v5 = v1.bottom; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v5);
        v5 = result;
        v6 = new android.widget.ImageView();
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v12);
        v7 = result;
        v6 = /* new android.widget.ImageView(v7); */ android.widget.ImageView.<init>(v6, v7);
        v7 = android.widget.ImageView$ScaleType.CENTER_CROP; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v6, v7);
        // static: androidx.transition.TransitionUtils.createViewBitmap -> android.graphics.Bitmap
        result = androidx.transition.TransitionUtils.createViewBitmap(v12, v0, v1, v11);
        v7 = result;
        if (v7 == null) goto L_00c4;
        android.widget.ImageView.setImageBitmap(v6, v7);
        v8 = v4 - v2;
        v9 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v9);
        v8 = result;
        v10 = v5 - v3;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v10, v9);
        v9 = result;
        android.widget.ImageView.measure(v6, v8, v9);
        android.widget.ImageView.layout(v6, v2, v3, v4, v5);
        return v6;
    }

    private static android.graphics.Bitmap createViewBitmap(android.view.View p0, android.graphics.Matrix p1, android.graphics.RectF p2, android.view.ViewGroup p3) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v0 = androidx.transition.TransitionUtils.HAS_IS_ATTACHED_TO_WINDOW; // static boolean
        if (v0 == null) goto L_0036;
        // virtual: android.view.View.isAttachedToWindow -> boolean
        result = android.view.View.isAttachedToWindow(v11);
        v0 = result;
        v0 = v0 ^ 1;
        if (v14 != null) goto L_002c;
        v1 = 0;
        goto L_0034;
        // virtual: android.view.ViewGroup.isAttachedToWindow -> boolean
        result = android.view.ViewGroup.isAttachedToWindow(v14);
        v1 = result;
        goto L_003a;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = androidx.transition.TransitionUtils.HAS_OVERLAY; // static boolean
        if (v4 == null) goto L_0076;
        if (v0 == null) goto L_0076;
        if (v1 != null) goto L_0052;
        v4 = 0;
        return v4;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v11);
        v5 = result;
        v2 = v5;
        v2 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.indexOfChild -> int
        result = android.view.ViewGroup.indexOfChild(v2, v11);
        v3 = result;
        // virtual: android.view.ViewGroup.getOverlay -> android.view.ViewGroupOverlay
        result = android.view.ViewGroup.getOverlay(v14);
        v5 = result;
        android.view.ViewGroupOverlay.add(v5, v11);
        v5 = 0;
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v13);
        v6 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v6 = result;
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v13);
        v7 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v7);
        v7 = result;
        if (v6 <= 0) goto L_0144;
        if (v7 <= 0) goto L_0144;
        v8 = 1.0f; // 0x3f800000
        v9 = 1048576.0f; // 0x49800000
        v10 = v6 * v7;
        v10 = (float) v10;
        v9 /= v10;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v8, v9);
        v8 = result;
        v9 = (float) v6;
        v9 = v9 * v8;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v9);
        v6 = result;
        v9 = (float) v7;
        v9 = v9 * v8;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v9);
        v7 = result;
        v9 = v13.left; // float
        v9 = -v9;
        v10 = v13.top; // float
        v10 = -v10;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v12, v9, v10);
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v12, v8, v8);
        v9 = androidx.transition.TransitionUtils.HAS_PICTURE_BITMAP; // static boolean
        if (v9 == null) goto L_0122;
        v9 = new android.graphics.Picture();
        v9 = /* new android.graphics.Picture(); */ android.graphics.Picture.<init>(v9);
        // virtual: android.graphics.Picture.beginRecording -> android.graphics.Canvas
        result = android.graphics.Picture.beginRecording(v9, v6, v7);
        v10 = result;
        android.graphics.Canvas.concat(v10, v12);
        android.view.View.draw(v11, v10);
        android.graphics.Picture.endRecording(v9);
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v9);
        v5 = result;
        goto L_0144;
        v9 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v6, v7, v9);
        v5 = result;
        v9 = new android.graphics.Canvas();
        v9 = /* new android.graphics.Canvas(v5); */ android.graphics.Canvas.<init>(v9, v5);
        android.graphics.Canvas.concat(v9, v12);
        android.view.View.draw(v11, v9);
        if (v4 == null) goto L_0160;
        if (v0 == null) goto L_0160;
        // virtual: android.view.ViewGroup.getOverlay -> android.view.ViewGroupOverlay
        result = android.view.ViewGroup.getOverlay(v14);
        v4 = result;
        android.view.ViewGroupOverlay.remove(v4, v11);
        android.view.ViewGroup.addView(v2, v11, v3);
        return v5;
    }

    static android.animation.Animator mergeAnimators(android.animation.Animator p0, android.animation.Animator p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return v4;
        if (v4 != null) goto L_0014;
        return v3;
        v0 = new android.animation.AnimatorSet();
        v0 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v0);
        v1 = 2;
        v1 = new android.animation.Animator[v1];
        v2 = 0;
        v0[v1] = v3;
        v2 = 1;
        v0[v1] = v4;
        android.animation.AnimatorSet.playTogether(v0, v1);
        return v0;
    }

}
