package androidx.core.app;

// Decompiled from: Landroidx/core/app/SharedElementCallback;
public abstract class SharedElementCallback {

    // --- Static Fields ---
    private static java.lang.String BUNDLE_SNAPSHOT_BITMAP;
    private static java.lang.String BUNDLE_SNAPSHOT_IMAGE_MATRIX;
    private static java.lang.String BUNDLE_SNAPSHOT_IMAGE_SCALETYPE;
    private static final int MAX_IMAGE_SIZE;

    // --- Instance Fields ---
    private android.graphics.Matrix mTempMatrix;

    static {
        v0 = "sharedElement:snapshot:bitmap";
        androidx.core.app.SharedElementCallback.BUNDLE_SNAPSHOT_BITMAP = v0; // static java.lang.String
        v0 = "sharedElement:snapshot:imageMatrix";
        androidx.core.app.SharedElementCallback.BUNDLE_SNAPSHOT_IMAGE_MATRIX = v0; // static java.lang.String
        v0 = "sharedElement:snapshot:imageScaleType";
        androidx.core.app.SharedElementCallback.BUNDLE_SNAPSHOT_IMAGE_SCALETYPE = v0; // static java.lang.String
        return;
    }

    public void SharedElementCallback() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static android.graphics.Bitmap createDrawableBitmap(android.graphics.drawable.Drawable p0) {
        v13 = p0;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v13);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v13);
        v1 = result;
        if (v0 <= 0) goto L_00aa;
        if (v1 > 0) goto L_001e;
        goto L_00aa;
        v2 = 1048576.0f; // 0x49800000
        v3 = v0 * v1;
        v3 = (float) v3;
        v2 /= v3;
        v3 = 1.0f; // 0x3f800000
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v2);
        v2 = result;
        v4 = (v13 instanceof android.graphics.drawable.BitmapDrawable) ? 1 : 0;
        if (v4 == null) goto L_0056;
        v3 = cmpl-float(v2, v3);
        if (v3 != null) goto L_0056;
        v3 = v13;
        v3 = (android.graphics.drawable.BitmapDrawable) v0;
        // virtual: android.graphics.drawable.BitmapDrawable.getBitmap -> android.graphics.Bitmap
        result = android.graphics.drawable.BitmapDrawable.getBitmap(v3);
        v3 = result;
        return v3;
        v3 = (float) v0;
        v3 = v3 * v2;
        v3 = (int) v3;
        v4 = (float) v1;
        v4 = v4 * v2;
        v4 = (int) v4;
        v5 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v3, v4, v5);
        v5 = result;
        v6 = new android.graphics.Canvas();
        v6 = /* new android.graphics.Canvas(v5); */ android.graphics.Canvas.<init>(v6, v5);
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v13);
        v7 = result;
        v8 = v7.left; // int
        v9 = v7.top; // int
        v10 = v7.right; // int
        v11 = v7.bottom; // int
        v12 = 0;
        android.graphics.drawable.Drawable.setBounds(v13, v12, v12, v3, v4);
        android.graphics.drawable.Drawable.draw(v13, v6);
        android.graphics.drawable.Drawable.setBounds(v13, v8, v9, v10, v11);
        return v5;
        v2 = 0;
        return v2;
    }

    public android.graphics.drawable.Drawable getChipIcon() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        v0 = (v9 instanceof android.widget.ImageView) ? 1 : 0;
        if (v0 == null) goto L_00aa;
        v0 = v9;
        v0 = (android.widget.ImageView) v0;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v0);
        v1 = result;
        // virtual: android.widget.ImageView.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getBackground(v0);
        v2 = result;
        if (v1 == null) goto L_00aa;
        if (v2 != null) goto L_00aa;
        // static: androidx.core.app.SharedElementCallback.createDrawableBitmap -> android.graphics.Bitmap
        result = androidx.core.app.SharedElementCallback.createDrawableBitmap(v1);
        v3 = result;
        if (v3 == null) goto L_00aa;
        v4 = new android.os.Bundle();
        v4 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v4);
        v5 = "sharedElement:snapshot:bitmap";
        android.os.Bundle.putParcelable(v4, v5, v3);
        // virtual: android.widget.ImageView.getScaleType -> android.widget.ImageView$ScaleType
        result = android.widget.ImageView.getScaleType(v0);
        v5 = result;
        // virtual: android.widget.ImageView$ScaleType.toString -> java.lang.String
        result = android.widget.ImageView$ScaleType.toString(v5);
        v5 = result;
        v6 = "sharedElement:snapshot:imageScaleType";
        android.os.Bundle.putString(v4, v6, v5);
        // virtual: android.widget.ImageView.getScaleType -> android.widget.ImageView$ScaleType
        result = android.widget.ImageView.getScaleType(v0);
        v5 = result;
        v6 = android.widget.ImageView$ScaleType.MATRIX; // static android.widget.ImageView$ScaleType
        if (v5 != v6) goto L_00a8;
        // virtual: android.widget.ImageView.getImageMatrix -> android.graphics.Matrix
        result = android.widget.ImageView.getImageMatrix(v0);
        v5 = result;
        v6 = 9;
        v6 = new float[v6];
        android.graphics.Matrix.getValues(v5, v6);
        v7 = "sharedElement:snapshot:imageMatrix";
        android.os.Bundle.putFloatArray(v4, v7, v6);
        return v4;
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v11);
        v0 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v11);
        v1 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v2 = 0;
        if (v0 <= 0) goto L_0162;
        if (v1 <= 0) goto L_0162;
        v3 = 1.0f; // 0x3f800000
        v4 = 1048576.0f; // 0x49800000
        v5 = v0 * v1;
        v5 = (float) v5;
        v4 /= v5;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        v4 = (float) v0;
        v4 = v4 * v3;
        v0 = (int) v4;
        v4 = (float) v1;
        v4 = v4 * v3;
        v1 = (int) v4;
        v4 = v8.mTempMatrix; // android.graphics.Matrix
        if (v4 != null) goto L_0112;
        v4 = new android.graphics.Matrix();
        v4 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v4);
        v8.mTempMatrix = v4; // android.graphics.Matrix
        v4 = v8.mTempMatrix; // android.graphics.Matrix
        android.graphics.Matrix.set(v4, v10);
        v4 = v8.mTempMatrix; // android.graphics.Matrix
        v5 = v11.left; // float
        v5 = -v5;
        v6 = v11.top; // float
        v6 = -v6;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v4, v5, v6);
        v4 = v8.mTempMatrix; // android.graphics.Matrix
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v4, v3, v3);
        v4 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v0, v1, v4);
        v2 = result;
        v4 = new android.graphics.Canvas();
        v4 = /* new android.graphics.Canvas(v2); */ android.graphics.Canvas.<init>(v4, v2);
        v5 = v8.mTempMatrix; // android.graphics.Matrix
        android.graphics.Canvas.concat(v4, v5);
        android.view.View.draw(v9, v4);
        return v2;
    }

    public float getChipIconSize() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = 0;
        v1 = (v8 instanceof android.os.Bundle) ? 1 : 0;
        if (v1 == null) goto L_009c;
        v1 = v8;
        v1 = (android.os.Bundle) v0;
        v2 = "sharedElement:snapshot:bitmap";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v1, v2);
        v2 = result;
        v2 = (android.graphics.Bitmap) v0;
        if (v2 != null) goto L_0036;
        v3 = 0;
        return v3;
        v3 = new android.widget.ImageView();
        v3 = /* new android.widget.ImageView(v7); */ android.widget.ImageView.<init>(v3, v7);
        v0 = v3;
        android.widget.ImageView.setImageBitmap(v3, v2);
        v4 = "sharedElement:snapshot:imageScaleType";
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v1, v4);
        v4 = result;
        // static: android.widget.ImageView$ScaleType.valueOf -> android.widget.ImageView$ScaleType
        result = android.widget.ImageView$ScaleType.valueOf(v4);
        v4 = result;
        android.widget.ImageView.setScaleType(v3, v4);
        // virtual: android.widget.ImageView.getScaleType -> android.widget.ImageView$ScaleType
        result = android.widget.ImageView.getScaleType(v3);
        v4 = result;
        v5 = android.widget.ImageView$ScaleType.MATRIX; // static android.widget.ImageView$ScaleType
        if (v4 != v5) goto L_00be;
        v4 = "sharedElement:snapshot:imageMatrix";
        // virtual: android.os.Bundle.getFloatArray -> float[]
        result = android.os.Bundle.getFloatArray(v1, v4);
        v4 = result;
        v5 = new android.graphics.Matrix();
        v5 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v5);
        android.graphics.Matrix.setValues(v5, v4);
        android.widget.ImageView.setImageMatrix(v3, v5);
        goto L_00be;
        v1 = (v8 instanceof android.graphics.Bitmap) ? 1 : 0;
        if (v1 == null) goto L_00be;
        v1 = v8;
        v1 = (android.graphics.Bitmap) v0;
        v2 = new android.widget.ImageView();
        v2 = /* new android.widget.ImageView(v7); */ android.widget.ImageView.<init>(v2, v7);
        v0 = v2;
        android.widget.ImageView.setImageBitmap(v0, v1);
        goto L_00c0;
        return v0;
    }

    public android.content.res.ColorStateList getChipIconTint() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public float getChipMinHeight() {
        v0 = this;
        v1 = v6;
        return;
    }

    public float getChipStartPadding() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        return;
    }

    public android.content.res.ColorStateList getChipStrokeColor() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        return;
    }

    public float getChipStrokeWidth() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        androidx.core.app.SharedElementCallback$OnSharedElementsReadyListener.onSharedElementsReady(v3);
        return;
    }

}
