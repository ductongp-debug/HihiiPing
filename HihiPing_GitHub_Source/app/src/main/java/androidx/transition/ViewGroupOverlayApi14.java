package androidx.transition;

// Decompiled from: Landroidx/transition/ViewGroupOverlayApi14;
 class ViewGroupOverlayApi14 extends androidx.transition.ViewOverlayApi14 implements androidx.transition.ViewGroupOverlayImpl {


     void ViewGroupOverlayApi14(android.content.Context p0, android.view.ViewGroup p1, android.view.View p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new androidx.transition.ViewOverlayApi14(v1, v2, v3); */ androidx.transition.ViewOverlayApi14.<init>(v0, v1, v2, v3);
        return;
    }

    static androidx.transition.ViewGroupOverlayApi14 createFrom(android.view.ViewGroup p0) {
        v1 = p0;
        // static: androidx.transition.ViewOverlayApi14.createFrom -> androidx.transition.ViewOverlayApi14
        result = androidx.transition.ViewOverlayApi14.createFrom(v1);
        v0 = result;
        v0 = (androidx.transition.ViewGroupOverlayApi14) v0;
        return v0;
    }

    public void method_34863() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.add(v0, v2);
        return;
    }

    public void method_34865() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.remove(v0, v2);
        return;
    }

}
