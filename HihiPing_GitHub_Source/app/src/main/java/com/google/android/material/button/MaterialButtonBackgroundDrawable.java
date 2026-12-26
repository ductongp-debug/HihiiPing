package com.google.android.material.button;

// Decompiled from: Lcom/google/android/material/button/MaterialButtonBackgroundDrawable;
 class MaterialButtonBackgroundDrawable extends android.graphics.drawable.RippleDrawable {


     void MaterialButtonBackgroundDrawable(android.content.res.ColorStateList p0, android.graphics.drawable.InsetDrawable p1, android.graphics.drawable.Drawable p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new android.graphics.drawable.RippleDrawable(v1, v2, v3); */ android.graphics.drawable.RippleDrawable.<init>(v0, v1, v2, v3);
        return;
    }

    public void method_38724() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        // virtual: com.google.android.material.button.MaterialButtonBackgroundDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButtonBackgroundDrawable.getDrawable(v3, v0);
        v1 = result;
        if (v1 == null) goto L_0040;
        // virtual: com.google.android.material.button.MaterialButtonBackgroundDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButtonBackgroundDrawable.getDrawable(v3, v0);
        v1 = result;
        v1 = (android.graphics.drawable.InsetDrawable) v0;
        // virtual: android.graphics.drawable.InsetDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.InsetDrawable.getDrawable(v1);
        v2 = result;
        v2 = (android.graphics.drawable.LayerDrawable) v0;
        // virtual: android.graphics.drawable.LayerDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.getDrawable(v2, v0);
        v0 = result;
        v0 = (android.graphics.drawable.GradientDrawable) v0;
        android.graphics.drawable.GradientDrawable.setColorFilter(v0, v4);
        return;
    }

}
