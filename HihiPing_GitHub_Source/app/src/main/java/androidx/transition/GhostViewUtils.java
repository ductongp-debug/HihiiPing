package androidx.transition;

// Decompiled from: Landroidx/transition/GhostViewUtils;
 class GhostViewUtils {


    private void GhostViewUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static androidx.transition.GhostViewImpl addGhost(android.view.View p0, android.view.ViewGroup p1, android.graphics.Matrix p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        // static: androidx.transition.GhostViewApi21.addGhost -> androidx.transition.GhostViewImpl
        result = androidx.transition.GhostViewApi21.addGhost(v2, v3, v4);
        v0 = result;
        return v0;
        // static: androidx.transition.GhostViewApi14.addGhost -> androidx.transition.GhostViewImpl
        result = androidx.transition.GhostViewApi14.addGhost(v2, v3);
        v0 = result;
        return v0;
    }

    static void removeGhost(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0018;
        androidx.transition.GhostViewApi21.removeGhost(v2);
        goto L_001e;
        androidx.transition.GhostViewApi14.removeGhost(v2);
        return;
    }

}
