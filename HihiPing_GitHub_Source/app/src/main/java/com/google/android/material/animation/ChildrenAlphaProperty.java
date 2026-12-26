package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/ChildrenAlphaProperty;
public class ChildrenAlphaProperty extends android.util.Property {

    // --- Static Fields ---
    public static final android.util.Property CHILDREN_ALPHA;

    static {
        v0 = new com.google.android.material.animation.ChildrenAlphaProperty();
        v1 = "childrenAlpha";
        v0 = /* new com.google.android.material.animation.ChildrenAlphaProperty(v1); */ com.google.android.material.animation.ChildrenAlphaProperty.<init>(v0, v1);
        com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA = v0; // static android.util.Property
        return;
    }

    private void ChildrenAlphaProperty(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = java.lang.Float.class;
        v1 = /* new android.util.Property(v0, v2); */ android.util.Property.<init>(v1, v0, v2);
        return;
    }

    public void method_36963() {
        v2 = this;
        v3 = v8;
        v0 = com.google.android.material.R$id.mtrl_internal_children_alpha_tag; // static int
        // virtual: android.view.ViewGroup.getTag -> java.lang.Object
        result = android.view.ViewGroup.getTag(v3, v0);
        v0 = result;
        v0 = (java.lang.Float) v0;
        if (v0 == null) goto L_001e;
        return v0;
        v1 = 1.0f; // 0x3f800000
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v1);
        v1 = result;
        return v1;
    }

    public void method_36964() {
        v0 = this;
        v1 = v6;
        v1 = (android.view.ViewGroup) v0;
        // virtual: com.google.android.material.animation.ChildrenAlphaProperty.get -> java.lang.Float
        result = com.google.android.material.animation.ChildrenAlphaProperty.get(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_36965() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v6);
        v0 = result;
        v1 = com.google.android.material.R$id.mtrl_internal_children_alpha_tag; // static int
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v0);
        v2 = result;
        android.view.ViewGroup.setTag(v5, v1, v2);
        v1 = 0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v5);
        v2 = result;
        if (v1 >= v2) goto L_004a;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v5, v1);
        v3 = result;
        android.view.View.setAlpha(v3, v0);
        v1 = v1 + 1;
        goto L_0030;
        return;
    }

    public void method_36966() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v1 = (android.view.ViewGroup) v0;
        v2 = (java.lang.Float) v0;
        com.google.android.material.animation.ChildrenAlphaProperty.set(v0, v1, v2);
        return;
    }

}
