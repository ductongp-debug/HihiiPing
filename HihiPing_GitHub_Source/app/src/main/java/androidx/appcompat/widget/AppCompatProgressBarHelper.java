package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatProgressBarHelper;
 class AppCompatProgressBarHelper {

    // --- Static Fields ---
    private static final int[] TINT_ATTRS;

    // --- Instance Fields ---
    private android.graphics.Bitmap mSampleTile;
    private final android.widget.ProgressBar mView;

    static {
        v0 = 2;
        v0 = new int[v0];
        // fill-array-data v0
        androidx.appcompat.widget.AppCompatProgressBarHelper.TINT_ATTRS = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        if (v1 >= 0) goto L_021e;
        if (v1 > 0) goto L_0222;
    }

     void AppCompatProgressBarHelper(android.widget.ProgressBar p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mView = v1; // android.widget.ProgressBar
        return;
    }

    private android.graphics.drawable.shapes.Shape getDrawableShape() {
        v3 = this;
        v0 = 8;
        v0 = new float[v0];
        // fill-array-data v0
        v1 = new android.graphics.drawable.shapes.RoundRectShape();
        v2 = 0;
        v1 = /* new android.graphics.drawable.shapes.RoundRectShape(v0, v2, v2); */ android.graphics.drawable.shapes.RoundRectShape.<init>(v1, v0, v2, v2);
        return v1;
        v0 = v0;
        v0 = v0;
        v64 = v0 & v0;
        v64 = v0 & v0;
        v64 = v0 & v0;
        v64 = v0 & v0;
        v64 = v0 & v0;
        v64 = v0 & v0;
        v64 = v0 & v0;
        v64 = v17 & v0;
    }

    private android.graphics.drawable.Drawable tileify(android.graphics.drawable.Drawable p0, boolean p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = (v9 instanceof androidx.core.graphics.drawable.WrappedDrawable) ? 1 : 0;
        if (v0 == null) goto L_003e;
        v0 = v9;
        v0 = (androidx.core.graphics.drawable.WrappedDrawable) v0;
        // interface: androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable(v0);
        v0 = result;
        if (v0 == null) goto L_003a;
        // direct: androidx.appcompat.widget.AppCompatProgressBarHelper.tileify -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.tileify(v8, v0, v10);
        v0 = result;
        v1 = v9;
        v1 = (androidx.core.graphics.drawable.WrappedDrawable) v0;
        androidx.core.graphics.drawable.WrappedDrawable.setWrappedDrawable(v1, v0);
        goto L_014c;
        v0 = (v9 instanceof android.graphics.drawable.LayerDrawable) ? 1 : 0;
        v1 = 1;
        if (v0 == null) goto L_00c4;
        v0 = v9;
        v0 = (android.graphics.drawable.LayerDrawable) v0;
        // virtual: android.graphics.drawable.LayerDrawable.getNumberOfLayers -> int
        result = android.graphics.drawable.LayerDrawable.getNumberOfLayers(v0);
        v2 = result;
        v3 = new android.graphics.drawable.Drawable[v2];
        v4 = 0;
        if (v4 >= v2) goto L_009e;
        // virtual: android.graphics.drawable.LayerDrawable.getId -> int
        result = android.graphics.drawable.LayerDrawable.getId(v0, v4);
        v5 = result;
        // virtual: android.graphics.drawable.LayerDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.getDrawable(v0, v4);
        v6 = result;
        v7 = 16908301;
        if (v5 == v7) goto L_008a;
        v7 = 16908303;
        if (v5 != v7) goto L_0086;
        goto L_008a;
        v7 = 0;
        goto L_008c;
        v7 = 1;
        // direct: androidx.appcompat.widget.AppCompatProgressBarHelper.tileify -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.tileify(v8, v6, v7);
        v6 = result;
        v0[v3] = v6;
        v4 = v4 + 1;
        goto L_005c;
        v1 = new android.graphics.drawable.LayerDrawable();
        v1 = /* new android.graphics.drawable.LayerDrawable(v3); */ android.graphics.drawable.LayerDrawable.<init>(v1, v3);
        v4 = 0;
        if (v4 >= v2) goto L_00c2;
        // virtual: android.graphics.drawable.LayerDrawable.getId -> int
        result = android.graphics.drawable.LayerDrawable.getId(v0, v4);
        v5 = result;
        android.graphics.drawable.LayerDrawable.setId(v1, v4, v5);
        v4 = v4 + 1;
        goto L_00aa;
        return v1;
        v0 = (v9 instanceof android.graphics.drawable.BitmapDrawable) ? 1 : 0;
        if (v0 == null) goto L_014c;
        v0 = v9;
        v0 = (android.graphics.drawable.BitmapDrawable) v0;
        // virtual: android.graphics.drawable.BitmapDrawable.getBitmap -> android.graphics.Bitmap
        result = android.graphics.drawable.BitmapDrawable.getBitmap(v0);
        v2 = result;
        v3 = v8.mSampleTile; // android.graphics.Bitmap
        if (v3 != null) goto L_00e6;
        v8.mSampleTile = v2; // android.graphics.Bitmap
        v3 = new android.graphics.drawable.ShapeDrawable();
        // direct: androidx.appcompat.widget.AppCompatProgressBarHelper.getDrawableShape -> android.graphics.drawable.shapes.Shape
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.getDrawableShape(v8);
        v4 = result;
        v3 = /* new android.graphics.drawable.ShapeDrawable(v4); */ android.graphics.drawable.ShapeDrawable.<init>(v3, v4);
        v4 = new android.graphics.BitmapShader();
        v5 = android.graphics.Shader$TileMode.REPEAT; // static android.graphics.Shader$TileMode
        v6 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v4 = /* new android.graphics.BitmapShader(v2, v5, v6); */ android.graphics.BitmapShader.<init>(v4, v2, v5, v6);
        // virtual: android.graphics.drawable.ShapeDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.ShapeDrawable.getPaint(v3);
        v5 = result;
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v5, v4);
        // virtual: android.graphics.drawable.ShapeDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.ShapeDrawable.getPaint(v3);
        v5 = result;
        // virtual: android.graphics.drawable.BitmapDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.BitmapDrawable.getPaint(v0);
        v6 = result;
        // virtual: android.graphics.Paint.getColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.getColorFilter(v6);
        v6 = result;
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v5, v6);
        if (v10 == null) goto L_0148;
        v5 = new android.graphics.drawable.ClipDrawable();
        v6 = 3;
        v5 = /* new android.graphics.drawable.ClipDrawable(v3, v6, v1); */ android.graphics.drawable.ClipDrawable.<init>(v5, v3, v6, v1);
        goto L_014a;
        v5 = v3;
        return v5;
        return v9;
    }

    private android.graphics.drawable.Drawable tileifyIndeterminate(android.graphics.drawable.Drawable p0) {
        v7 = this;
        v8 = p0;
        v0 = (v8 instanceof android.graphics.drawable.AnimationDrawable) ? 1 : 0;
        if (v0 == null) goto L_0074;
        v0 = v8;
        v0 = (android.graphics.drawable.AnimationDrawable) v0;
        // virtual: android.graphics.drawable.AnimationDrawable.getNumberOfFrames -> int
        result = android.graphics.drawable.AnimationDrawable.getNumberOfFrames(v0);
        v1 = result;
        v2 = new android.graphics.drawable.AnimationDrawable();
        v2 = /* new android.graphics.drawable.AnimationDrawable(); */ android.graphics.drawable.AnimationDrawable.<init>(v2);
        // virtual: android.graphics.drawable.AnimationDrawable.isOneShot -> boolean
        result = android.graphics.drawable.AnimationDrawable.isOneShot(v0);
        v3 = result;
        android.graphics.drawable.AnimationDrawable.setOneShot(v2, v3);
        v3 = 0;
        v4 = 10000;
        if (v3 >= v1) goto L_006c;
        // virtual: android.graphics.drawable.AnimationDrawable.getFrame -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.AnimationDrawable.getFrame(v0, v3);
        v5 = result;
        v6 = 1;
        // direct: androidx.appcompat.widget.AppCompatProgressBarHelper.tileify -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.tileify(v7, v5, v6);
        v5 = result;
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v5, v4);
        // virtual: android.graphics.drawable.AnimationDrawable.getDuration -> int
        result = android.graphics.drawable.AnimationDrawable.getDuration(v0, v3);
        v4 = result;
        android.graphics.drawable.AnimationDrawable.addFrame(v2, v5, v4);
        v3 = v3 + 1;
        goto L_0038;
        // virtual: android.graphics.drawable.AnimationDrawable.setLevel -> boolean
        result = android.graphics.drawable.AnimationDrawable.setLevel(v2, v4);
        v8 = v2;
        return v8;
    }

     boolean popBackStackImmediate() {
        v1 = this;
        v0 = v1.mSampleTile; // android.graphics.Bitmap
        return v0;
    }

     boolean popBackStackImmediate(int p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mView; // android.widget.ProgressBar
        // virtual: android.widget.ProgressBar.getContext -> android.content.Context
        result = android.widget.ProgressBar.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.widget.AppCompatProgressBarHelper.TINT_ATTRS; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v6, v1, v7, v2);
        v0 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown(v0, v2);
        v1 = result;
        if (v1 == null) goto L_0044;
        v3 = v5.mView; // android.widget.ProgressBar
        // direct: androidx.appcompat.widget.AppCompatProgressBarHelper.tileifyIndeterminate -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.tileifyIndeterminate(v5, v1);
        v4 = result;
        android.widget.ProgressBar.setIndeterminateDrawable(v3, v4);
        v3 = 1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown(v0, v3);
        v1 = result;
        if (v1 == null) goto L_0064;
        v3 = v5.mView; // android.widget.ProgressBar
        // direct: androidx.appcompat.widget.AppCompatProgressBarHelper.tileify -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.tileify(v5, v1, v2);
        v2 = result;
        android.widget.ProgressBar.setProgressDrawable(v3, v2);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

}
