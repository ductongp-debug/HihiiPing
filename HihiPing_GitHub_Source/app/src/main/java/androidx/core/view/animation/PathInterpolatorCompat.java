package androidx.core.view.animation;

// Decompiled from: Landroidx/core/view/animation/PathInterpolatorCompat;
public final class PathInterpolatorCompat {


    private void PathInterpolatorCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.view.animation.Interpolator create(float p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        v0 = new android.view.animation.PathInterpolator();
        v0 = /* new android.view.animation.PathInterpolator(v2, v3); */ android.view.animation.PathInterpolator.<init>(v0, v2, v3);
        return v0;
        v0 = new androidx.core.view.animation.PathInterpolatorApi14();
        v0 = /* new androidx.core.view.animation.PathInterpolatorApi14(v2, v3); */ androidx.core.view.animation.PathInterpolatorApi14.<init>(v0, v2, v3);
        return v0;
    }

    public static android.view.animation.Interpolator create(float p0, float p1, float p2, float p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0028;
        v0 = new android.view.animation.PathInterpolator();
        v0 = /* new android.view.animation.PathInterpolator(v2, v3, v4, v5); */ android.view.animation.PathInterpolator.<init>(v0, v2, v3, v4, v5);
        return v0;
        v0 = new androidx.core.view.animation.PathInterpolatorApi14();
        v0 = /* new androidx.core.view.animation.PathInterpolatorApi14(v2, v3, v4, v5); */ androidx.core.view.animation.PathInterpolatorApi14.<init>(v0, v2, v3, v4, v5);
        return v0;
    }

    public static android.view.animation.Interpolator create(android.graphics.Path p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        v0 = new android.view.animation.PathInterpolator();
        v0 = /* new android.view.animation.PathInterpolator(v2); */ android.view.animation.PathInterpolator.<init>(v0, v2);
        return v0;
        v0 = new androidx.core.view.animation.PathInterpolatorApi14();
        v0 = /* new androidx.core.view.animation.PathInterpolatorApi14(v2); */ androidx.core.view.animation.PathInterpolatorApi14.<init>(v0, v2);
        return v0;
    }

}
