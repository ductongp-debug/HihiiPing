package androidx.core.view;

// Decompiled from: Landroidx/core/view/ViewGroupCompat;
public final class ViewGroupCompat {

    // --- Static Fields ---
    public static final int LAYOUT_MODE_CLIP_BOUNDS;
    public static final int LAYOUT_MODE_OPTICAL_BOUNDS;

    private void ViewGroupCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getLayoutMode(android.view.ViewGroup p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup.getLayoutMode -> int
        result = android.view.ViewGroup.getLayoutMode(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getNestedScrollAxes(android.view.ViewGroup p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup.getNestedScrollAxes -> int
        result = android.view.ViewGroup.getNestedScrollAxes(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        // interface: androidx.core.view.NestedScrollingParent.getNestedScrollAxes -> int
        result = androidx.core.view.NestedScrollingParent.getNestedScrollAxes(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isTransitionGroup(android.view.ViewGroup p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup.isTransitionGroup -> boolean
        result = android.view.ViewGroup.isTransitionGroup(v2);
        v0 = result;
        return v0;
        v0 = androidx.core.R$id.tag_transition_group; // static int
        // virtual: android.view.ViewGroup.getTag -> java.lang.Object
        result = android.view.ViewGroup.getTag(v2, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        if (v0 == null) goto L_003a;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v1 = result;
        if (v1 != null) goto L_0058;
        // virtual: android.view.ViewGroup.getBackground -> android.graphics.drawable.Drawable
        result = android.view.ViewGroup.getBackground(v2);
        v1 = result;
        if (v1 != null) goto L_0058;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v2);
        v1 = result;
        if (v1 == null) goto L_0054;
        goto L_0058;
        v1 = 0;
        goto L_005a;
        v1 = 1;
        return v1;
    }

    public static boolean onRequestSendAccessibilityEvent(android.view.ViewGroup p0, android.view.View p1, android.view.accessibility.AccessibilityEvent p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.view.ViewGroup.onRequestSendAccessibilityEvent -> boolean
        result = android.view.ViewGroup.onRequestSendAccessibilityEvent(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public static void setLayoutMode(android.view.ViewGroup p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        android.view.ViewGroup.setLayoutMode(v2, v3);
        return;
    }

    public static void setMotionEventSplittingEnabled(android.view.ViewGroup p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        android.view.ViewGroup.setMotionEventSplittingEnabled(v0, v1);
        return;
    }

    public static void setTransitionGroup(android.view.ViewGroup p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.view.ViewGroup.setTransitionGroup(v2, v3);
        goto L_002e;
        v0 = androidx.core.R$id.tag_transition_group; // static int
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v3);
        v1 = result;
        android.view.ViewGroup.setTag(v2, v0, v1);
        return;
    }

}
