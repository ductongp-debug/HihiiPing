package com.google.android.material.card;

// Decompiled from: Lcom/google/android/material/card/MaterialCardView;
public class MaterialCardView extends androidx.cardview.widget.CardView {


    // --- Instance Fields ---
    private final com.google.android.material.card.MaterialCardViewHelper cardViewHelper;

    public void MaterialCardView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.card.MaterialCardView(v2, v0); */ com.google.android.material.card.MaterialCardView.<init>(v1, v2, v0);
        return;
    }

    public void MaterialCardView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.materialCardViewStyle; // static int
        v1 = /* new com.google.android.material.card.MaterialCardView(v2, v3, v0); */ com.google.android.material.card.MaterialCardView.<init>(v1, v2, v3, v0);
        return;
    }

    public void MaterialCardView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v6 = /* new androidx.cardview.widget.CardView(v7, v8, v9); */ androidx.cardview.widget.CardView.<init>(v6, v7, v8, v9);
        v2 = com.google.android.material.R$styleable.MaterialCardView; // static int[]
        v4 = com.google.android.material.R$style.Widget_MaterialComponents_CardView; // static int
        v0 = 0;
        v5 = new int[v0];
        v0 = v7;
        v1 = v8;
        v3 = v9;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v0, v1, v2, v3, v4, v5); // android.content.res.TypedArray
        v0 = result;
        v1 = new com.google.android.material.card.MaterialCardViewHelper();
        v1 = /* new com.google.android.material.card.MaterialCardViewHelper(v6); */ com.google.android.material.card.MaterialCardViewHelper.<init>(v1, v6);
        v6.cardViewHelper = v1; // com.google.android.material.card.MaterialCardViewHelper
        com.google.android.material.card.MaterialCardViewHelper.loadFromAttributes(v1, v0);
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    public void method_38798() {
        v1 = this;
        v0 = v1.cardViewHelper; // com.google.android.material.card.MaterialCardViewHelper
        // virtual: com.google.android.material.card.MaterialCardViewHelper.getStrokeColor -> int
        result = com.google.android.material.card.MaterialCardViewHelper.getStrokeColor(v0);
        v0 = result;
        return v0;
    }

    public void method_38799() {
        v1 = this;
        v0 = v1.cardViewHelper; // com.google.android.material.card.MaterialCardViewHelper
        // virtual: com.google.android.material.card.MaterialCardViewHelper.getStrokeWidth -> int
        result = com.google.android.material.card.MaterialCardViewHelper.getStrokeWidth(v0);
        v0 = result;
        return v0;
    }

    public void method_38802() {
        v1 = this;
        v2 = v7;
        androidx.cardview.widget.CardView.setRadius(v1, v2);
        v0 = v1.cardViewHelper; // com.google.android.material.card.MaterialCardViewHelper
        com.google.android.material.card.MaterialCardViewHelper.updateForeground(v0);
        return;
    }

    public void method_38803() {
        v1 = this;
        v2 = v7;
        v0 = v1.cardViewHelper; // com.google.android.material.card.MaterialCardViewHelper
        com.google.android.material.card.MaterialCardViewHelper.setStrokeColor(v0, v2);
        return;
    }

    public void method_38804() {
        v1 = this;
        v2 = v7;
        v0 = v1.cardViewHelper; // com.google.android.material.card.MaterialCardViewHelper
        com.google.android.material.card.MaterialCardViewHelper.setStrokeWidth(v0, v2);
        return;
    }

}
