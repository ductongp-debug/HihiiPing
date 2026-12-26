package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/ImageMatrixProperty;
public class ImageMatrixProperty extends android.util.Property {


    // --- Instance Fields ---
    private final android.graphics.Matrix matrix;

    public void ImageMatrixProperty() {
        v2 = this;
        v0 = android.graphics.Matrix.class;
        v1 = "imageMatrixProperty";
        v2 = /* new android.util.Property(v0, v1); */ android.util.Property.<init>(v2, v0, v1);
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v2.matrix = v0; // android.graphics.Matrix
        return;
    }

    public void method_36985() {
        v2 = this;
        v3 = v8;
        v0 = v2.matrix; // android.graphics.Matrix
        // virtual: android.widget.ImageView.getImageMatrix -> android.graphics.Matrix
        result = android.widget.ImageView.getImageMatrix(v3);
        v1 = result;
        android.graphics.Matrix.set(v0, v1);
        v0 = v2.matrix; // android.graphics.Matrix
        return v0;
    }

    public void method_36986() {
        v0 = this;
        v1 = v6;
        v1 = (android.widget.ImageView) v0;
        // virtual: com.google.android.material.animation.ImageMatrixProperty.get -> android.graphics.Matrix
        result = com.google.android.material.animation.ImageMatrixProperty.get(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_36987() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        android.widget.ImageView.setImageMatrix(v1, v2);
        return;
    }

    public void method_36988() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v1 = (android.widget.ImageView) v0;
        v2 = (android.graphics.Matrix) v0;
        com.google.android.material.animation.ImageMatrixProperty.set(v0, v1, v2);
        return;
    }

}
