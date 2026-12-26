package com.google.android.material.expandable;

// Decompiled from: Lcom/google/android/material/expandable/ExpandableWidgetHelper;
public final class ExpandableWidgetHelper {


    // --- Instance Fields ---
    private boolean expanded;
    private int expandedComponentIdHint;
    private final android.view.View widget;

    public void ExpandableWidgetHelper(com.google.android.material.expandable.ExpandableWidget p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.expanded = v0; // boolean
        v1.expandedComponentIdHint = v0; // int
        v0 = v2;
        v0 = (android.view.View) v0;
        v1.widget = v0; // android.view.View
        return;
    }

    private void dispatchExpandedStateChanged() {
        v3 = this;
        v0 = v3.widget; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout) ? 1 : 0;
        if (v1 == null) goto L_0028;
        v1 = v0;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) v0;
        v2 = v3.widget; // android.view.View
        androidx.coordinatorlayout.widget.CoordinatorLayout.dispatchDependentViewsChanged(v1, v2);
        return;
    }

    public void method_40031() {
        v1 = this;
        v0 = v1.expandedComponentIdHint; // int
        return v0;
    }

    public void method_40032() {
        v1 = this;
        v0 = v1.expanded; // boolean
        return v0;
    }

    public void method_40033() {
        v2 = this;
        v3 = v8;
        v0 = "expanded";
        v1 = 0;
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v3, v0, v1);
        v0 = result;
        v2.expanded = v0; // boolean
        v0 = "expandedComponentIdHint";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v3, v0, v1);
        v0 = result;
        v2.expandedComponentIdHint = v0; // int
        v0 = v2.expanded; // boolean
        if (v0 == null) goto L_003c;
        com.google.android.material.expandable.ExpandableWidgetHelper.dispatchExpandedStateChanged(v2);
        return;
    }

    public void method_40034() {
        v3 = this;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        v1 = v3.expanded; // boolean
        v2 = "expanded";
        android.os.Bundle.putBoolean(v0, v2, v1);
        v1 = v3.expandedComponentIdHint; // int
        v2 = "expandedComponentIdHint";
        android.os.Bundle.putInt(v0, v2, v1);
        return v0;
    }

    public void method_40035() {
        v1 = this;
        v2 = v7;
        v0 = v1.expanded; // boolean
        if (v0 == v2) goto L_001e;
        v1.expanded = v2; // boolean
        com.google.android.material.expandable.ExpandableWidgetHelper.dispatchExpandedStateChanged(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_40036() {
        v0 = this;
        v1 = v6;
        v0.expandedComponentIdHint = v1; // int
        return;
    }

}
