package androidx.transition;

// Decompiled from: Landroidx/transition/ObjectAnimatorUtils;
 class ObjectAnimatorUtils {


    private void ObjectAnimatorUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static android.animation.ObjectAnimator ofPointF(java.lang.Object p0, android.util.Property p1, android.graphics.Path p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0024;
        v0 = 0;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v2, v3, v0, v4);
        v0 = result;
        return v0;
        v0 = new androidx.transition.PathProperty();
        v0 = /* new androidx.transition.PathProperty(v3, v4); */ androidx.transition.PathProperty.<init>(v0, v3, v4);
        v1 = 2;
        v1 = new float[v1];
        // fill-array-data v1
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v2, v0, v1);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
    }

}
