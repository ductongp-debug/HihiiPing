package androidx.core.view.accessibility;

// Decompiled from: Landroidx/core/view/accessibility/AccessibilityManagerCompat;
public final class AccessibilityManagerCompat {


    private void AccessibilityManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean addAccessibilityStateChangeListener(android.view.accessibility.AccessibilityManager p0, androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener p1) {
        v1 = p0;
        v2 = p1;
        if (v2 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = new androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper();
        v0 = /* new androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper(v2); */ androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper.<init>(v0, v2);
        // virtual: android.view.accessibility.AccessibilityManager.addAccessibilityStateChangeListener -> boolean
        result = android.view.accessibility.AccessibilityManager.addAccessibilityStateChangeListener(v1, v0);
        v0 = result;
        return v0;
    }

    public static boolean addTouchExplorationStateChangeListener(android.view.accessibility.AccessibilityManager p0, androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 19;
        if (v0 < v2) goto L_0030;
        if (v4 != null) goto L_001c;
        return v1;
        v0 = new androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper();
        v0 = /* new androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper(v4); */ androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper.<init>(v0, v4);
        // virtual: android.view.accessibility.AccessibilityManager.addTouchExplorationStateChangeListener -> boolean
        result = android.view.accessibility.AccessibilityManager.addTouchExplorationStateChangeListener(v3, v0);
        v0 = result;
        return v0;
        return v1;
    }

    public static java.util.List getEnabledAccessibilityServiceList(android.view.accessibility.AccessibilityManager p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.accessibility.AccessibilityManager.getEnabledAccessibilityServiceList -> java.util.List
        result = android.view.accessibility.AccessibilityManager.getEnabledAccessibilityServiceList(v1, v2);
        v0 = result;
        return v0;
    }

    public static java.util.List getInstalledAccessibilityServiceList(android.view.accessibility.AccessibilityManager p0) {
        v1 = p0;
        // virtual: android.view.accessibility.AccessibilityManager.getInstalledAccessibilityServiceList -> java.util.List
        result = android.view.accessibility.AccessibilityManager.getInstalledAccessibilityServiceList(v1);
        v0 = result;
        return v0;
    }

    public static boolean isTouchExplorationEnabled(android.view.accessibility.AccessibilityManager p0) {
        v1 = p0;
        // virtual: android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled(v1);
        v0 = result;
        return v0;
    }

    public static boolean removeAccessibilityStateChangeListener(android.view.accessibility.AccessibilityManager p0, androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener p1) {
        v1 = p0;
        v2 = p1;
        if (v2 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = new androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper();
        v0 = /* new androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper(v2); */ androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper.<init>(v0, v2);
        // virtual: android.view.accessibility.AccessibilityManager.removeAccessibilityStateChangeListener -> boolean
        result = android.view.accessibility.AccessibilityManager.removeAccessibilityStateChangeListener(v1, v0);
        v0 = result;
        return v0;
    }

    public static boolean removeTouchExplorationStateChangeListener(android.view.accessibility.AccessibilityManager p0, androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 19;
        if (v0 < v2) goto L_0030;
        if (v4 != null) goto L_001c;
        return v1;
        v0 = new androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper();
        v0 = /* new androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper(v4); */ androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper.<init>(v0, v4);
        // virtual: android.view.accessibility.AccessibilityManager.removeTouchExplorationStateChangeListener -> boolean
        result = android.view.accessibility.AccessibilityManager.removeTouchExplorationStateChangeListener(v3, v0);
        v0 = result;
        return v0;
        return v1;
    }

}
