package androidx.transition;

// Decompiled from: Landroidx/transition/PropertyValuesHolderUtils;
 class PropertyValuesHolderUtils {


    private void PropertyValuesHolderUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static android.animation.PropertyValuesHolder ofPointF(android.util.Property p0, android.graphics.Path p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        v0 = 0;
        // static: android.animation.PropertyValuesHolder.ofObject -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofObject(v2, v0, v3);
        v0 = result;
        return v0;
        v0 = new androidx.transition.PathProperty();
        v0 = /* new androidx.transition.PathProperty(v2, v3); */ androidx.transition.PathProperty.<init>(v0, v2, v3);
        v1 = 2;
        v1 = new float[v1];
        // fill-array-data v1
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v0, v1);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
    }

}
