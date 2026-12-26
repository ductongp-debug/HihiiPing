package androidx.transition;

// Decompiled from: Landroidx/transition/PathProperty;
 class PathProperty extends android.util.Property {


    // --- Instance Fields ---
    private float mCurrentFraction;
    private final float mPathLength;
    private final android.graphics.PathMeasure mPathMeasure;
    private final android.graphics.PointF mPointF;
    private final float[] mPosition;
    private final android.util.Property mProperty;

     void PathProperty(android.util.Property p0, android.graphics.Path p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = java.lang.Float.class;
        // virtual: android.util.Property.getName -> java.lang.String
        result = android.util.Property.getName(v3);
        v1 = result;
        v2 = /* new android.util.Property(v0, v1); */ android.util.Property.<init>(v2, v0, v1);
        v0 = 2;
        v0 = new float[v0];
        v2.mPosition = v0; // float[]
        v0 = new android.graphics.PointF();
        v0 = /* new android.graphics.PointF(); */ android.graphics.PointF.<init>(v0);
        v2.mPointF = v0; // android.graphics.PointF
        v2.mProperty = v3; // android.util.Property
        v0 = new android.graphics.PathMeasure();
        v1 = 0;
        v0 = /* new android.graphics.PathMeasure(v4, v1); */ android.graphics.PathMeasure.<init>(v0, v4, v1);
        v2.mPathMeasure = v0; // android.graphics.PathMeasure
        // virtual: android.graphics.PathMeasure.getLength -> float
        result = android.graphics.PathMeasure.getLength(v0);
        v0 = result;
        v2.mPathLength = v0; // float
        return;
    }

    public void method_34217() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCurrentFraction; // float
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v0);
        v0 = result;
        return v0;
    }

    public void method_34218() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.PathProperty.get -> java.lang.Float
        result = androidx.transition.PathProperty.get(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34219() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v6);
        v0 = result;
        v4.mCurrentFraction = v0; // float
        v0 = v4.mPathMeasure; // android.graphics.PathMeasure
        v1 = v4.mPathLength; // float
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v6);
        v2 = result;
        v1 = v1 * v2;
        v2 = v4.mPosition; // float[]
        v3 = 0;
        // virtual: android.graphics.PathMeasure.getPosTan -> boolean
        result = android.graphics.PathMeasure.getPosTan(v0, v1, v2, v3);
        v0 = v4.mPointF; // android.graphics.PointF
        v1 = v4.mPosition; // float[]
        v2 = 0;
        v1 = v0[v1];
        v0.x = v1; // float
        v0 = v4.mPointF; // android.graphics.PointF
        v1 = v4.mPosition; // float[]
        v2 = 1;
        v1 = v0[v1];
        v0.y = v1; // float
        v0 = v4.mProperty; // android.util.Property
        v1 = v4.mPointF; // android.graphics.PointF
        android.util.Property.set(v0, v5, v1);
        return;
    }

    public void method_34220() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v2 = (java.lang.Float) v0;
        androidx.transition.PathProperty.set(v0, v1, v2);
        return;
    }

}
