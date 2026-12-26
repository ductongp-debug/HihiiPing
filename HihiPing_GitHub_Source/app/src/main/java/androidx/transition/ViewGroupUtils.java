package androidx.transition;

// Decompiled from: Landroidx/transition/ViewGroupUtils;
 class ViewGroupUtils {


    private void ViewGroupUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static androidx.transition.ViewGroupOverlayImpl getOverlay(android.view.ViewGroup p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001c;
        v0 = new androidx.transition.ViewGroupOverlayApi18();
        v0 = /* new androidx.transition.ViewGroupOverlayApi18(v2); */ androidx.transition.ViewGroupOverlayApi18.<init>(v0, v2);
        return v0;
        // static: androidx.transition.ViewGroupOverlayApi14.createFrom -> androidx.transition.ViewGroupOverlayApi14
        result = androidx.transition.ViewGroupOverlayApi14.createFrom(v2);
        v0 = result;
        return v0;
    }

    static void suppressLayout(android.view.ViewGroup p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001c;
        androidx.transition.ViewGroupUtilsApi18.suppressLayout(v2, v3);
        goto L_0022;
        androidx.transition.ViewGroupUtilsApi14.suppressLayout(v2, v3);
        return;
    }

}
