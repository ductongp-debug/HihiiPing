package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/VectorDrawableCommon;
 abstract class VectorDrawableCommon extends android.graphics.drawable.Drawable implements androidx.core.graphics.drawable.TintAwareDrawable {


    // --- Instance Fields ---
     android.graphics.drawable.Drawable mDelegateDrawable;

     void VectorDrawableCommon() {
        v0 = this;
        v0 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v0);
        return;
    }

    public void method_35485() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        androidx.core.graphics.drawable.DrawableCompat.applyTheme(v0, v2);
        return;
        return;
    }

    public void method_35486() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0014;
        android.graphics.drawable.Drawable.clearColorFilter(v0);
        return;
        android.graphics.drawable.Drawable.clearColorFilter(v1);
        return;
    }

    public void method_35488() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // static: androidx.core.graphics.drawable.DrawableCompat.getColorFilter -> android.graphics.ColorFilter
        result = androidx.core.graphics.drawable.DrawableCompat.getColorFilter(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_35489() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // virtual: android.graphics.drawable.Drawable.getCurrent -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.getCurrent(v0);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.getCurrent -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.getCurrent(v1);
        v0 = result;
        return v0;
    }

    public void method_35490() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // virtual: android.graphics.drawable.Drawable.getMinimumHeight -> int
        result = android.graphics.drawable.Drawable.getMinimumHeight(v0);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.getMinimumHeight -> int
        result = android.graphics.drawable.Drawable.getMinimumHeight(v1);
        v0 = result;
        return v0;
    }

    public void method_35491() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // virtual: android.graphics.drawable.Drawable.getMinimumWidth -> int
        result = android.graphics.drawable.Drawable.getMinimumWidth(v0);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.getMinimumWidth -> int
        result = android.graphics.drawable.Drawable.getMinimumWidth(v1);
        v0 = result;
        return v0;
    }

    public void method_35492() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v0, v2);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_35493() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v0);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v1);
        v0 = result;
        return v0;
    }

    public void method_35494() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // virtual: android.graphics.drawable.Drawable.getTransparentRegion -> android.graphics.Region
        result = android.graphics.drawable.Drawable.getTransparentRegion(v0);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.getTransparentRegion -> android.graphics.Region
        result = android.graphics.drawable.Drawable.getTransparentRegion(v1);
        v0 = result;
        return v0;
    }

    public void method_35497() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0014;
        androidx.core.graphics.drawable.DrawableCompat.jumpToCurrentState(v0);
        return;
        return;
    }

    protected void method_35499() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        return;
        android.graphics.drawable.Drawable.onBoundsChange(v1, v2);
        return;
    }

    protected void method_35500() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v0, v2);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.onLevelChange -> boolean
        result = android.graphics.drawable.Drawable.onLevelChange(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_35502() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.setChangingConfigurations(v0, v2);
        return;
        android.graphics.drawable.Drawable.setChangingConfigurations(v1, v2);
        return;
    }

    public void method_35503() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        android.graphics.drawable.Drawable.setColorFilter(v0, v2, v3);
        return;
        android.graphics.drawable.Drawable.setColorFilter(v1, v2, v3);
        return;
    }

    public void method_35504() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.setFilterBitmap(v0, v2);
        return;
        return;
    }

    public void method_35505() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v2, v3);
        return;
    }

    public void method_35506() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0024;
        androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(v0, v2, v3, v4, v5);
        return;
        return;
    }

    public void method_35507() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        v0 = result;
        return v0;
        // super: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v1, v2);
        v0 = result;
        return v0;
    }

}
