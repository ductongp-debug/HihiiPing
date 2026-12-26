package com.google.android.material.card;

// Decompiled from: Lcom/google/android/material/card/MaterialCardViewHelper;
 class MaterialCardViewHelper {

    // --- Static Fields ---
    private static final int DEFAULT_STROKE_VALUE;

    // --- Instance Fields ---
    private final com.google.android.material.card.MaterialCardView materialCardView;
    private int strokeColor;
    private int strokeWidth;

    public void MaterialCardViewHelper(com.google.android.material.card.MaterialCardView p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.materialCardView = v1; // com.google.android.material.card.MaterialCardView
        return;
    }

    private void adjustContentPadding() {
        v5 = this;
        v0 = v5.materialCardView; // com.google.android.material.card.MaterialCardView
        // virtual: com.google.android.material.card.MaterialCardView.getContentPaddingLeft -> int
        result = com.google.android.material.card.MaterialCardView.getContentPaddingLeft(v0);
        v0 = result;
        v1 = v5.strokeWidth; // int
        v0 += v1;
        v1 = v5.materialCardView; // com.google.android.material.card.MaterialCardView
        // virtual: com.google.android.material.card.MaterialCardView.getContentPaddingTop -> int
        result = com.google.android.material.card.MaterialCardView.getContentPaddingTop(v1);
        v1 = result;
        v2 = v5.strokeWidth; // int
        v1 += v2;
        v2 = v5.materialCardView; // com.google.android.material.card.MaterialCardView
        // virtual: com.google.android.material.card.MaterialCardView.getContentPaddingRight -> int
        result = com.google.android.material.card.MaterialCardView.getContentPaddingRight(v2);
        v2 = result;
        v3 = v5.strokeWidth; // int
        v2 += v3;
        v3 = v5.materialCardView; // com.google.android.material.card.MaterialCardView
        // virtual: com.google.android.material.card.MaterialCardView.getContentPaddingBottom -> int
        result = com.google.android.material.card.MaterialCardView.getContentPaddingBottom(v3);
        v3 = result;
        v4 = v5.strokeWidth; // int
        v3 += v4;
        v4 = v5.materialCardView; // com.google.android.material.card.MaterialCardView
        com.google.android.material.card.MaterialCardView.setContentPadding(v4, v0, v1, v2, v3);
        return;
    }

    private android.graphics.drawable.Drawable createForegroundDrawable() {
        v3 = this;
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v1 = v3.materialCardView; // com.google.android.material.card.MaterialCardView
        // virtual: com.google.android.material.card.MaterialCardView.getRadius -> float
        result = com.google.android.material.card.MaterialCardView.getRadius(v1);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v1);
        v1 = v3.strokeColor; // int
        v2 = -1;
        if (v1 == v2) goto L_0034;
        v2 = v3.strokeWidth; // int
        android.graphics.drawable.GradientDrawable.setStroke(v0, v2, v1);
        return v0;
    }

     void method_38823() {
        v1 = this;
        v0 = v1.strokeColor; // int
        return v0;
    }

     void method_38824() {
        v1 = this;
        v0 = v1.strokeWidth; // int
        return v0;
    }

    public void method_38825() {
        v2 = this;
        v3 = v8;
        v0 = com.google.android.material.R$styleable.MaterialCardView_strokeColor; // static int
        v1 = -1;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v3, v0, v1);
        v0 = result;
        v2.strokeColor = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialCardView_strokeWidth; // static int
        v1 = 0;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v0, v1);
        v0 = result;
        v2.strokeWidth = v0; // int
        com.google.android.material.card.MaterialCardViewHelper.updateForeground(v2);
        com.google.android.material.card.MaterialCardViewHelper.adjustContentPadding(v2);
        return;
    }

     void method_38826() {
        v0 = this;
        v1 = v6;
        v0.strokeColor = v1; // int
        com.google.android.material.card.MaterialCardViewHelper.updateForeground(v0);
        return;
    }

     void method_38827() {
        v0 = this;
        v1 = v6;
        v0.strokeWidth = v1; // int
        com.google.android.material.card.MaterialCardViewHelper.updateForeground(v0);
        com.google.android.material.card.MaterialCardViewHelper.adjustContentPadding(v0);
        return;
    }

     void method_38828() {
        v2 = this;
        v0 = v2.materialCardView; // com.google.android.material.card.MaterialCardView
        // direct: com.google.android.material.card.MaterialCardViewHelper.createForegroundDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.card.MaterialCardViewHelper.createForegroundDrawable(v2);
        v1 = result;
        com.google.android.material.card.MaterialCardView.setForeground(v0, v1);
        return;
    }

}
