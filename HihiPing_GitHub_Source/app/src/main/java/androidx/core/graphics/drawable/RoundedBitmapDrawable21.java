package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/RoundedBitmapDrawable21;
 class RoundedBitmapDrawable21 extends androidx.core.graphics.drawable.RoundedBitmapDrawable {


    protected void RoundedBitmapDrawable21(android.content.res.Resources p0, android.graphics.Bitmap p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.core.graphics.drawable.RoundedBitmapDrawable(v1, v2); */ androidx.core.graphics.drawable.RoundedBitmapDrawable.<init>(v0, v1, v2);
        return;
    }

    public void setCheckedItem(androidx.appcompat.view.menu.MenuItemImpl p0) {
        v2 = this;
        v3 = p0;
        androidx.core.graphics.drawable.RoundedBitmapDrawable21.updateDstRect(v2);
        v0 = v2.mDstRect; // android.graphics.Rect
        // virtual: androidx.core.graphics.drawable.RoundedBitmapDrawable21.getCornerRadius -> float
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable21.getCornerRadius(v2);
        v1 = result;
        android.graphics.Outline.setRoundRect(v3, v0, v1);
        return;
    }

     void setId(int p0) {
        v6 = this;
        v7 = p0;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v5 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        android.view.Gravity.apply(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void setItemBackground(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v0 = v1.mBitmap; // android.graphics.Bitmap
        if (v0 == null) goto L_0020;
        v0 = v1.mBitmap; // android.graphics.Bitmap
        // virtual: android.graphics.Bitmap.hasMipMap -> boolean
        result = android.graphics.Bitmap.hasMipMap(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void setItemIconPadding(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBitmap; // android.graphics.Bitmap
        if (v0 == null) goto L_0020;
        v0 = v1.mBitmap; // android.graphics.Bitmap
        android.graphics.Bitmap.setHasMipMap(v0, v2);
        androidx.core.graphics.drawable.RoundedBitmapDrawable21.invalidateSelf(v1);
        return;
    }

}
