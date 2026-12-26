package com.google.android.material.circularreveal;

// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealWidget;
public interface CircularRevealWidget extends com.google.android.material.circularreveal.CircularRevealHelper$Delegate {


    public abstract void buildCircularRevealCache();

    public abstract void destroyCircularRevealCache();

    public abstract void draw(android.graphics.Canvas p0);

    public abstract android.graphics.drawable.Drawable getCircularRevealOverlayDrawable();

    public abstract int getCircularRevealScrimColor();

    public abstract com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo getRevealInfo();

    public abstract boolean isOpaque();

    public abstract void setCircularRevealOverlayDrawable(android.graphics.drawable.Drawable p0);

    public abstract void setCircularRevealScrimColor(int p0);

    public abstract void setRevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo p0);

}

// --- Inner/Anonymous class: CircularRevealWidget$1 ---
// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealWidget$1;
 class CircularRevealWidget$1 {

}

// --- Inner/Anonymous class: CircularRevealWidget$CircularRevealEvaluator ---
// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealWidget$CircularRevealEvaluator;
public class CircularRevealWidget$CircularRevealEvaluator implements android.animation.TypeEvaluator {

    // --- Static Fields ---
    public static final android.animation.TypeEvaluator CIRCULAR_REVEAL;

    // --- Instance Fields ---
    private final com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo;

    static {
        v0 = new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator(); */ com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.<init>(v0);
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.CIRCULAR_REVEAL = v0; // static android.animation.TypeEvaluator
        return;
    }

    public void CircularRevealEvaluator() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v1 = 0;
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v1); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v0, v1);
        v2.revealInfo = v0; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        return;
    }

    public void method_39897() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        v1 = v7.centerX; // float
        v2 = v8.centerX; // float
        // static: com.google.android.material.math.MathUtils.lerp -> float
        result = com.google.android.material.math.MathUtils.lerp(v1, v2, v6);
        v1 = result;
        v2 = v7.centerY; // float
        v3 = v8.centerY; // float
        // static: com.google.android.material.math.MathUtils.lerp -> float
        result = com.google.android.material.math.MathUtils.lerp(v2, v3, v6);
        v2 = result;
        v3 = v7.radius; // float
        v4 = v8.radius; // float
        // static: com.google.android.material.math.MathUtils.lerp -> float
        result = com.google.android.material.math.MathUtils.lerp(v3, v4, v6);
        v3 = result;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.set(v0, v1, v2, v3);
        v0 = v5.revealInfo; // com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        return v0;
    }

    public void method_39898() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v2 = (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) v0;
        v3 = (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) v0;
        // virtual: com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.evaluate -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.evaluate(v0, v1, v2, v3);
        v1 = result;
        return v1;
    }

}

// --- Inner/Anonymous class: CircularRevealWidget$CircularRevealProperty ---
// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealWidget$CircularRevealProperty;
public class CircularRevealWidget$CircularRevealProperty extends android.util.Property {

    // --- Static Fields ---
    public static final android.util.Property CIRCULAR_REVEAL;

    static {
        v0 = new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty();
        v1 = "circularReveal";
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty(v1); */ com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.<init>(v0, v1);
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.CIRCULAR_REVEAL = v0; // static android.util.Property
        return;
    }

    private void CircularRevealProperty(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.class;
        v1 = /* new android.util.Property(v0, v2); */ android.util.Property.<init>(v1, v0, v2);
        return;
    }

    public void method_39905() {
        v1 = this;
        v2 = v7;
        // interface: com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo(v2);
        v0 = result;
        return v0;
    }

    public void method_39906() {
        v0 = this;
        v1 = v6;
        v1 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        // virtual: com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.get -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.get(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_39907() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        com.google.android.material.circularreveal.CircularRevealWidget.setRevealInfo(v1, v2);
        return;
    }

    public void method_39908() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v1 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        v2 = (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) v0;
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.set(v0, v1, v2);
        return;
    }

}

// --- Inner/Anonymous class: CircularRevealWidget$CircularRevealScrimColorProperty ---
// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealWidget$CircularRevealScrimColorProperty;
public class CircularRevealWidget$CircularRevealScrimColorProperty extends android.util.Property {

    // --- Static Fields ---
    public static final android.util.Property CIRCULAR_REVEAL_SCRIM_COLOR;

    static {
        v0 = new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty();
        v1 = "circularRevealScrimColor";
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty(v1); */ com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.<init>(v0, v1);
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR = v0; // static android.util.Property
        return;
    }

    private void CircularRevealScrimColorProperty(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = java.lang.Integer.class;
        v1 = /* new android.util.Property(v0, v2); */ android.util.Property.<init>(v1, v0, v2);
        return;
    }

    public void method_39917() {
        v1 = this;
        v2 = v7;
        // interface: com.google.android.material.circularreveal.CircularRevealWidget.getCircularRevealScrimColor -> int
        result = com.google.android.material.circularreveal.CircularRevealWidget.getCircularRevealScrimColor(v2);
        v0 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v0 = result;
        return v0;
    }

    public void method_39918() {
        v0 = this;
        v1 = v6;
        v1 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        // virtual: com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.get -> java.lang.Integer
        result = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.get(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_39919() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v0 = result;
        com.google.android.material.circularreveal.CircularRevealWidget.setCircularRevealScrimColor(v2, v0);
        return;
    }

    public void method_39920() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v1 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        v2 = (java.lang.Integer) v0;
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.set(v0, v1, v2);
        return;
    }

}

// --- Inner/Anonymous class: CircularRevealWidget$RevealInfo ---
// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealWidget$RevealInfo;
public class CircularRevealWidget$RevealInfo {

    // --- Static Fields ---
    public static final float INVALID_RADIUS;

    // --- Instance Fields ---
    public float centerX;
    public float centerY;
    public float radius;

    private void RevealInfo() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void RevealInfo(float p0, float p1, float p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.centerX = v1; // float
        v0.centerY = v2; // float
        v0.radius = v3; // float
        return;
    }

     void RevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$1 p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v0);
        return;
    }

    public void RevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo p0) {
        v3 = this;
        v4 = p0;
        v0 = v4.centerX; // float
        v1 = v4.centerY; // float
        v2 = v4.radius; // float
        v3 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v0, v1, v2); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v3, v0, v1, v2);
        return;
    }

    public void method_39933() {
        v2 = this;
        v0 = v2.radius; // float
        v1 = 2139095039;
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void method_39934() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v0.centerX = v1; // float
        v0.centerY = v2; // float
        v0.radius = v3; // float
        return;
    }

    public void method_39935() {
        v3 = this;
        v4 = v9;
        v0 = v4.centerX; // float
        v1 = v4.centerY; // float
        v2 = v4.radius; // float
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.set(v3, v0, v1, v2);
        return;
    }

}
