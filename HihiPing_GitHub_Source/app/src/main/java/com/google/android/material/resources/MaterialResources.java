package com.google.android.material.resources;

// Decompiled from: Lcom/google/android/material/resources/MaterialResources;
public class MaterialResources {


    private void MaterialResources() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.res.ColorStateList getColorStateList(android.content.Context p0, android.content.res.TypedArray p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0034;
        v0 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v4, v0);
        v0 = result;
        if (v0 == null) goto L_0034;
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v2, v0);
        v1 = result;
        if (v1 == null) goto L_0034;
        return v1;
        // virtual: android.content.res.TypedArray.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.TypedArray.getColorStateList(v3, v4);
        v0 = result;
        return v0;
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.Context p0, android.content.res.TypedArray p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0034;
        v0 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v4, v0);
        v0 = result;
        if (v0 == null) goto L_0034;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v2, v0);
        v1 = result;
        if (v1 == null) goto L_0034;
        return v1;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v3, v4);
        v0 = result;
        return v0;
    }

    static int getIndexWithValue(android.content.res.TypedArray p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001a;
        return v2;
        return v3;
    }

    public static com.google.android.material.resources.TextAppearance getTextAppearance(android.content.Context p0, android.content.res.TypedArray p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0032;
        v0 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v4, v0);
        v0 = result;
        if (v0 == null) goto L_0032;
        v1 = new com.google.android.material.resources.TextAppearance();
        v1 = /* new com.google.android.material.resources.TextAppearance(v2, v0); */ com.google.android.material.resources.TextAppearance.<init>(v1, v2, v0);
        return v1;
        v0 = 0;
        return v0;
    }

}
