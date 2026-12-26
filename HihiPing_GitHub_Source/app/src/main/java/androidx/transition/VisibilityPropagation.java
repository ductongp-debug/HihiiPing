package androidx.transition;

// Decompiled from: Landroidx/transition/VisibilityPropagation;
public abstract class VisibilityPropagation extends androidx.transition.TransitionPropagation {

    // --- Static Fields ---
    private static java.lang.String PROPNAME_VIEW_CENTER;
    private static java.lang.String PROPNAME_VISIBILITY;
    private static final java.lang.String[] VISIBILITY_PROPAGATION_VALUES;

    static {
        v0 = "android:visibilityPropagation:center";
        androidx.transition.VisibilityPropagation.PROPNAME_VIEW_CENTER = v0; // static java.lang.String
        v0 = "android:visibilityPropagation:visibility";
        androidx.transition.VisibilityPropagation.PROPNAME_VISIBILITY = v0; // static java.lang.String
        v0 = "android:visibilityPropagation:visibility";
        v1 = "android:visibilityPropagation:center";
        // filled-new-array java.lang.String[](v0, v1)
        v0 = result;
        androidx.transition.VisibilityPropagation.VISIBILITY_PROPAGATION_VALUES = v0; // static java.lang.String[]
        return;
    }

    public void VisibilityPropagation() {
        v0 = this;
        v0 = /* new androidx.transition.TransitionPropagation(); */ androidx.transition.TransitionPropagation.<init>(v0);
        return;
    }

    private static int getViewCoordinate(androidx.transition.TransitionValues p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = -1;
        if (v3 != null) goto L_0010;
        return v0;
        v1 = v3.values; // java.util.Map
        v2 = "android:visibilityPropagation:center";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (int[]) v0;
        v1 = (int[]) v0;
        if (v1 != null) goto L_0030;
        return v0;
        v0 = v0[v1];
        return v0;
    }

    public void method_35174() {
        v7 = this;
        v8 = v13;
        v0 = v8.view; // android.view.View
        v1 = v8.values; // java.util.Map
        v2 = "android:visibility:visibility";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        if (v1 != null) goto L_0036;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v2 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v1 = result;
        v2 = v8.values; // java.util.Map
        v3 = "android:visibilityPropagation:visibility";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v3, v1);
        v2 = 2;
        v3 = new int[v2];
        android.view.View.getLocationOnScreen(v0, v3);
        v4 = 0;
        v5 = v0[v3];
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v0);
        v6 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v6 = result;
        v5 += v6;
        v0[v3] = v5;
        v5 = v0[v3];
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v6 = result;
        v6 /= v2;
        v5 += v6;
        v0[v3] = v5;
        v4 = 1;
        v5 = v0[v3];
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v0);
        v6 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v6 = result;
        v5 += v6;
        v0[v3] = v5;
        v5 = v0[v3];
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v6 = result;
        v6 /= v2;
        v5 += v6;
        v0[v3] = v5;
        v2 = v8.values; // java.util.Map
        v4 = "android:visibilityPropagation:center";
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v4, v3);
        return;
    }

    public void method_35175() {
        v1 = this;
        v0 = androidx.transition.VisibilityPropagation.VISIBILITY_PROPAGATION_VALUES; // static java.lang.String[]
        return v0;
    }

    public void method_35177() {
        v3 = this;
        v4 = v9;
        v0 = 8;
        if (v4 != null) goto L_0012;
        return v0;
        v1 = v4.values; // java.util.Map
        v2 = "android:visibilityPropagation:visibility";
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v2);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        if (v1 != null) goto L_002e;
        return v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v0 = result;
        return v0;
    }

    public void method_35178() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // static: androidx.transition.VisibilityPropagation.getViewCoordinate -> int
        result = androidx.transition.VisibilityPropagation.getViewCoordinate(v2, v0);
        v0 = result;
        return v0;
    }

    public void method_35179() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        // static: androidx.transition.VisibilityPropagation.getViewCoordinate -> int
        result = androidx.transition.VisibilityPropagation.getViewCoordinate(v2, v0);
        v0 = result;
        return v0;
    }

}
