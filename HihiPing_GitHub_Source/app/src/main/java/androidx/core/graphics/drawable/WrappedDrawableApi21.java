package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/WrappedDrawableApi21;
 class WrappedDrawableApi21 extends androidx.core.graphics.drawable.WrappedDrawableApi14 {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sIsProjectedDrawableMethod;

    static {
        v0 = "WrappedDrawableApi21";
        androidx.core.graphics.drawable.WrappedDrawableApi21.TAG = v0; // static java.lang.String
        return;
    }

     void WrappedDrawableApi21(android.graphics.drawable.Drawable p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.core.graphics.drawable.WrappedDrawableApi14(v1); */ androidx.core.graphics.drawable.WrappedDrawableApi14.<init>(v0, v1);
        androidx.core.graphics.drawable.WrappedDrawableApi21.findAndCacheIsProjectedDrawableMethod(v0);
        return;
    }

     void WrappedDrawableApi21(androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState p0, android.content.res.Resources p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.core.graphics.drawable.WrappedDrawableApi14(v1, v2); */ androidx.core.graphics.drawable.WrappedDrawableApi14.<init>(v0, v1, v2);
        androidx.core.graphics.drawable.WrappedDrawableApi21.findAndCacheIsProjectedDrawableMethod(v0);
        return;
    }

    private void findAndCacheIsProjectedDrawableMethod() {
        v3 = this;
        v0 = androidx.core.graphics.drawable.WrappedDrawableApi21.sIsProjectedDrawableMethod; // static java.lang.reflect.Method
        if (v0 != null) goto L_003e;
        v0 = android.graphics.drawable.Drawable.class;
        v1 = "isProjected";
        v2 = 0;
        v2 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v2);
        v0 = result;
        androidx.core.graphics.drawable.WrappedDrawableApi21.sIsProjectedDrawableMethod = v0; // static java.lang.reflect.Method
        goto L_003e;
        v0 = exception;
        v1 = "WrappedDrawableApi21";
        v2 = "Failed to retrieve Drawable#isProjected() method";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

    public void setAddPaddingForCorners(boolean p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getDirtyBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getDirtyBounds(v0);
        v0 = result;
        return v0;
    }

    public void setAlpha(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.getOutline(v0, v2);
        return;
    }

    protected void setMaxShadowSize(float p0) {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 21;
        if (v0 != v2) goto L_003a;
        v0 = v3.mDrawable; // android.graphics.drawable.Drawable
        v2 = (v0 instanceof android.graphics.drawable.GradientDrawable) ? 1 : 0;
        if (v2 != null) goto L_0036;
        v2 = (v0 instanceof android.graphics.drawable.DrawableContainer) ? 1 : 0;
        if (v2 != null) goto L_0036;
        v2 = (v0 instanceof android.graphics.drawable.InsetDrawable) ? 1 : 0;
        if (v2 != null) goto L_0036;
        v2 = (v0 instanceof android.graphics.drawable.RippleDrawable) ? 1 : 0;
        if (v2 == null) goto L_0038;
        v1 = 1;
        return v1;
        return v1;
    }

    public void setRotation(float p0) {
        v4 = this;
        v0 = v4.mDrawable; // android.graphics.drawable.Drawable
        v1 = 0;
        if (v0 == null) goto L_0048;
        v0 = androidx.core.graphics.drawable.WrappedDrawableApi21.sIsProjectedDrawableMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0048;
        v2 = v4.mDrawable; // android.graphics.drawable.Drawable
        v3 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v2, v3);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v2 = "WrappedDrawableApi21";
        v3 = "Error calling Drawable#isProjected() method";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v3, v0);
        return v1;
    }

     void setShadowSize(float p0) {
        v3 = this;
        v0 = new androidx.core.graphics.drawable.WrappedDrawableApi21$DrawableWrapperStateLollipop();
        v1 = v3.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v2 = 0;
        v0 = /* new androidx.core.graphics.drawable.WrappedDrawableApi21$DrawableWrapperStateLollipop(v1, v2); */ androidx.core.graphics.drawable.WrappedDrawableApi21$DrawableWrapperStateLollipop.<init>(v0, v1, v2);
        return v0;
    }

    public void setShadowSize(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setHotspot(v0, v2, v3);
        return;
    }

    public int toEven(float p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setHotspotBounds(v0, v2, v3, v4, v5);
        return;
    }

    public float getRadius() {
        v1 = this;
        v2 = v7;
        // super: androidx.core.graphics.drawable.WrappedDrawableApi14.setState -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.setState(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        androidx.core.graphics.drawable.WrappedDrawableApi21.invalidateSelf(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean isCompatPaddingEnabled() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi21.isCompatTintEnabled -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi21.isCompatTintEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setTint(v1, v2);
        goto L_0026;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setTint(v0, v2);
        return;
    }

    public void setBackgroundDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi21.isCompatTintEnabled -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi21.isCompatTintEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setTintList(v1, v2);
        goto L_0026;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setTintList(v0, v2);
        return;
    }

    public void setShadowPadding(int p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi21.isCompatTintEnabled -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi21.isCompatTintEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setTintMode(v1, v2);
        goto L_0026;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setTintMode(v0, v2);
        return;
    }

}
