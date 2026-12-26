package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/MotionSpec;
public class MotionSpec {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final androidx.collection.SimpleArrayMap timings;

    static {
        v0 = "MotionSpec";
        com.google.android.material.animation.MotionSpec.TAG = v0; // static java.lang.String
        return;
    }

    public void MotionSpec() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.collection.SimpleArrayMap();
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        v1.timings = v0; // androidx.collection.SimpleArrayMap
        return;
    }

    private static void addTimingFromAnimator(com.google.android.material.animation.MotionSpec p0, android.animation.Animator p1) {
        v3 = p0;
        v4 = p1;
        v0 = (v4 instanceof android.animation.ObjectAnimator) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v4;
        v0 = (android.animation.ObjectAnimator) v0;
        // virtual: android.animation.ObjectAnimator.getPropertyName -> java.lang.String
        result = android.animation.ObjectAnimator.getPropertyName(v0);
        v1 = result;
        // static: com.google.android.material.animation.MotionTiming.createFromAnimator -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionTiming.createFromAnimator(v0);
        v2 = result;
        com.google.android.material.animation.MotionSpec.setTiming(v3, v1, v2);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Animator must be an ObjectAnimator: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static com.google.android.material.animation.MotionSpec createFromAttribute(android.content.Context p0, android.content.res.TypedArray p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v4, v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v2, v0);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    public static com.google.android.material.animation.MotionSpec createFromResource(android.content.Context p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        // static: android.animation.AnimatorInflater.loadAnimator -> android.animation.Animator
        result = android.animation.AnimatorInflater.loadAnimator(v4, v5);
        v1 = result;
        v2 = (v1 instanceof android.animation.AnimatorSet) ? 1 : 0;
        if (v2 == null) goto L_0032;
        v2 = v1;
        v2 = (android.animation.AnimatorSet) v0;
        // virtual: android.animation.AnimatorSet.getChildAnimations -> java.util.ArrayList
        result = android.animation.AnimatorSet.getChildAnimations(v2);
        v3 = result;
        // static: com.google.android.material.animation.MotionSpec.createSpecFromAnimators -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createSpecFromAnimators(v3);
        v0 = result;
        return v0;
        if (v1 == null) goto L_0050;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v1);
        // static: com.google.android.material.animation.MotionSpec.createSpecFromAnimators -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createSpecFromAnimators(v2);
        v0 = result;
        return v0;
        return v0;
        v1 = exception;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Can't load animation resource ID #0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v3 = "MotionSpec";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v2, v1);
        return v0;
    }

    private static com.google.android.material.animation.MotionSpec createSpecFromAnimators(java.util.List p0) {
        v4 = p0;
        v0 = new com.google.android.material.animation.MotionSpec();
        v0 = /* new com.google.android.material.animation.MotionSpec(); */ com.google.android.material.animation.MotionSpec.<init>(v0);
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v2 = result;
        if (v1 >= v2) goto L_0036;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v1);
        v3 = result;
        v3 = (android.animation.Animator) v0;
        com.google.android.material.animation.MotionSpec.addTimingFromAnimator(v0, v3);
        v1 = v1 + 1;
        goto L_0018;
        return v0;
    }

    public void method_37011() {
        v3 = this;
        v4 = v9;
        if (v3 != v4) goto L_0010;
        v0 = 1;
        return v0;
        if (v4 == null) goto L_0044;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v1 = result;
        if (v0 == v1) goto L_002c;
        goto L_0044;
        v0 = v4;
        v0 = (com.google.android.material.animation.MotionSpec) v0;
        v1 = v3.timings; // androidx.collection.SimpleArrayMap
        v2 = v0.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.equals -> boolean
        result = androidx.collection.SimpleArrayMap.equals(v1, v2);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    public void method_37012() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.animation.MotionSpec.hasTiming -> boolean
        result = com.google.android.material.animation.MotionSpec.hasTiming(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v1.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v2);
        v0 = result;
        v0 = (com.google.android.material.animation.MotionTiming) v0;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
    }

    public void method_37013() {
        v9 = this;
        v0 = 0L;
        v2 = 0;
        v3 = v9.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v3);
        v3 = result;
        if (v2 >= v3) goto L_004c;
        v4 = v9.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v4, v2);
        v4 = result;
        v4 = (com.google.android.material.animation.MotionTiming) v0;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v4);
        v5 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v4);
        v7 = result;
        v5 += v7;
        // static: java.lang.Math.max -> long
        result = java.lang.Math.max(v0, v1, v5, v6);
        v0 = result;
        v2 = v2 + 1;
        goto L_0016;
        return v0;
    }

    public void method_37014() {
        v1 = this;
        v2 = v7;
        v0 = v1.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public void method_37015() {
        v1 = this;
        v0 = v1.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.hashCode -> int
        result = androidx.collection.SimpleArrayMap.hashCode(v0);
        v0 = result;
        return v0;
    }

    public void method_37016() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.timings; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v0, v2, v3);
        return;
    }

    public void method_37017() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = 10;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v1 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 123;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v2);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " timings: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.timings; // androidx.collection.SimpleArrayMap
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

}
