package androidx.swiperefreshlayout.widget;

// Decompiled from: Landroidx/swiperefreshlayout/widget/CircleImageView;
 class CircleImageView extends android.widget.ImageView {

    // --- Static Fields ---
    private static final int FILL_SHADOW_COLOR;
    private static final int KEY_SHADOW_COLOR;
    private static final int SHADOW_ELEVATION;
    private static final float SHADOW_RADIUS;
    private static final float X_OFFSET;
    private static final float Y_OFFSET;

    // --- Instance Fields ---
    private android.view.animation.Animation$AnimationListener mListener;
     int mShadowRadius;

     void CircleImageView(android.content.Context p0, int p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v10 = /* new android.widget.ImageView(v11); */ android.widget.ImageView.<init>(v10, v11);
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getContext -> android.content.Context
        result = androidx.swiperefreshlayout.widget.CircleImageView.getContext(v10);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v1 = 1.75f; // 0x3fe00000
        v1 = v1 * v0;
        v1 = (int) v1;
        v2 = 0;
        v2 = v2 * v0;
        v2 = (int) v2;
        v3 = 3.5f; // 0x40600000
        v3 = v3 * v0;
        v3 = (int) v3;
        v10.mShadowRadius = v3; // int
        // direct: androidx.swiperefreshlayout.widget.CircleImageView.elevationSupported -> boolean
        result = androidx.swiperefreshlayout.widget.CircleImageView.elevationSupported(v10);
        v3 = result;
        if (v3 == null) goto L_007e;
        v3 = new android.graphics.drawable.ShapeDrawable();
        v4 = new android.graphics.drawable.shapes.OvalShape();
        v4 = /* new android.graphics.drawable.shapes.OvalShape(); */ android.graphics.drawable.shapes.OvalShape.<init>(v4);
        v3 = /* new android.graphics.drawable.ShapeDrawable(v4); */ android.graphics.drawable.ShapeDrawable.<init>(v3, v4);
        v4 = 4.0f; // 0x40800000
        v4 = v4 * v0;
        androidx.core.view.ViewCompat.setElevation(v10, v4);
        goto L_00ce;
        v3 = new androidx.swiperefreshlayout.widget.CircleImageView$OvalShadow();
        v4 = v10.mShadowRadius; // int
        v3 = /* new androidx.swiperefreshlayout.widget.CircleImageView$OvalShadow(v10, v4); */ androidx.swiperefreshlayout.widget.CircleImageView$OvalShadow.<init>(v3, v10, v4);
        v4 = new android.graphics.drawable.ShapeDrawable();
        v4 = /* new android.graphics.drawable.ShapeDrawable(v3); */ android.graphics.drawable.ShapeDrawable.<init>(v4, v3);
        v5 = 1;
        // virtual: android.graphics.drawable.ShapeDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.ShapeDrawable.getPaint(v4);
        v6 = result;
        androidx.swiperefreshlayout.widget.CircleImageView.setLayerType(v10, v5, v6);
        // virtual: android.graphics.drawable.ShapeDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.ShapeDrawable.getPaint(v4);
        v5 = result;
        v6 = v10.mShadowRadius; // int
        v6 = (float) v6;
        v7 = (float) v2;
        v8 = (float) v1;
        v9 = 6.776263578034403e-21f; // 0x1e000000
        android.graphics.Paint.setShadowLayer(v5, v6, v7, v8, v9);
        v5 = v10.mShadowRadius; // int
        androidx.swiperefreshlayout.widget.CircleImageView.setPadding(v10, v5, v5, v5, v5);
        v3 = v4;
        // virtual: android.graphics.drawable.ShapeDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.ShapeDrawable.getPaint(v3);
        v4 = result;
        android.graphics.Paint.setColor(v4, v12);
        androidx.core.view.ViewCompat.setBackground(v10, v3);
        return;
    }

    private boolean elevationSupported() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void method_33134() {
        v2 = this;
        android.widget.ImageView.onAnimationEnd(v2);
        v0 = v2.mListener; // android.view.animation.Animation$AnimationListener
        if (v0 == null) goto L_0020;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getAnimation -> android.view.animation.Animation
        result = androidx.swiperefreshlayout.widget.CircleImageView.getAnimation(v2);
        v1 = result;
        android.view.animation.Animation$AnimationListener.onAnimationEnd(v0, v1);
        return;
    }

    public void method_33135() {
        v2 = this;
        android.widget.ImageView.onAnimationStart(v2);
        v0 = v2.mListener; // android.view.animation.Animation$AnimationListener
        if (v0 == null) goto L_0020;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getAnimation -> android.view.animation.Animation
        result = androidx.swiperefreshlayout.widget.CircleImageView.getAnimation(v2);
        v1 = result;
        android.view.animation.Animation$AnimationListener.onAnimationStart(v0, v1);
        return;
    }

    protected void method_33136() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        android.widget.ImageView.onMeasure(v3, v4, v5);
        // direct: androidx.swiperefreshlayout.widget.CircleImageView.elevationSupported -> boolean
        result = androidx.swiperefreshlayout.widget.CircleImageView.elevationSupported(v3);
        v0 = result;
        if (v0 != null) goto L_0048;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredWidth -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredWidth(v3);
        v0 = result;
        v1 = v3.mShadowRadius; // int
        v1 = v1 * 2;
        v0 += v1;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredHeight -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredHeight(v3);
        v1 = result;
        v2 = v3.mShadowRadius; // int
        v2 = v2 * 2;
        v1 += v2;
        androidx.swiperefreshlayout.widget.CircleImageView.setMeasuredDimension(v3, v0, v1);
        return;
    }

    public void method_33137() {
        v0 = this;
        v1 = v6;
        v0.mListener = v1; // android.view.animation.Animation$AnimationListener
        return;
    }

    public void method_33138() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getBackground -> android.graphics.drawable.Drawable
        result = androidx.swiperefreshlayout.widget.CircleImageView.getBackground(v1);
        v0 = result;
        v0 = (v0 instanceof android.graphics.drawable.ShapeDrawable) ? 1 : 0;
        if (v0 == null) goto L_0032;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getBackground -> android.graphics.drawable.Drawable
        result = androidx.swiperefreshlayout.widget.CircleImageView.getBackground(v1);
        v0 = result;
        v0 = (android.graphics.drawable.ShapeDrawable) v0;
        // virtual: android.graphics.drawable.ShapeDrawable.getPaint -> android.graphics.Paint
        result = android.graphics.drawable.ShapeDrawable.getPaint(v0);
        v0 = result;
        android.graphics.Paint.setColor(v0, v2);
        return;
    }

    public void method_33139() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getContext -> android.content.Context
        result = androidx.swiperefreshlayout.widget.CircleImageView.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v2);
        v0 = result;
        androidx.swiperefreshlayout.widget.CircleImageView.setBackgroundColor(v1, v0);
        return;
    }

}
