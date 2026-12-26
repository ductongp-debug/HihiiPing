package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/DrawableAlphaProperty;
public class DrawableAlphaProperty extends android.util.Property {

    // --- Static Fields ---
    public static final android.util.Property DRAWABLE_ALPHA_COMPAT;

    // --- Instance Fields ---
    private final java.util.WeakHashMap alphaCache;

    static {
        v0 = new com.google.android.material.animation.DrawableAlphaProperty();
        v0 = /* new com.google.android.material.animation.DrawableAlphaProperty(); */ com.google.android.material.animation.DrawableAlphaProperty.<init>(v0);
        com.google.android.material.animation.DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT = v0; // static android.util.Property
        return;
    }

    private void DrawableAlphaProperty() {
        v2 = this;
        v0 = java.lang.Integer.class;
        v1 = "drawableAlphaCompat";
        v2 = /* new android.util.Property(v0, v1); */ android.util.Property.<init>(v2, v0, v1);
        v0 = new java.util.WeakHashMap();
        v0 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v0);
        v2.alphaCache = v0; // java.util.WeakHashMap
        return;
    }

    public void method_36975() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0026;
        // virtual: android.graphics.drawable.Drawable.getAlpha -> int
        result = android.graphics.drawable.Drawable.getAlpha(v3);
        v0 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v0 = result;
        return v0;
        v0 = v2.alphaCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.containsKey -> boolean
        result = java.util.WeakHashMap.containsKey(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0048;
        v0 = v2.alphaCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v3);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        return v0;
        v0 = 255;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v0 = result;
        return v0;
    }

    public void method_36976() {
        v0 = this;
        v1 = v6;
        v1 = (android.graphics.drawable.Drawable) v0;
        // virtual: com.google.android.material.animation.DrawableAlphaProperty.get -> java.lang.Integer
        result = com.google.android.material.animation.DrawableAlphaProperty.get(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_36977() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 >= v1) goto L_0022;
        v0 = v2.alphaCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v0, v3, v4);
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v4);
        v0 = result;
        android.graphics.drawable.Drawable.setAlpha(v3, v0);
        return;
    }

    public void method_36978() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v1 = (android.graphics.drawable.Drawable) v0;
        v2 = (java.lang.Integer) v0;
        com.google.android.material.animation.DrawableAlphaProperty.set(v0, v1, v2);
        return;
    }

}
