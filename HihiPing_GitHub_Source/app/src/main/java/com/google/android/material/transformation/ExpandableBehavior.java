package com.google.android.material.transformation;

// Decompiled from: Lcom/google/android/material/transformation/ExpandableBehavior;
public abstract class ExpandableBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {

    // --- Static Fields ---
    private static final int STATE_COLLAPSED;
    private static final int STATE_EXPANDED;
    private static final int STATE_UNINITIALIZED;

    // --- Instance Fields ---
    private int currentState;

    public void ExpandableBehavior() {
        v1 = this;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1);
        v0 = 0;
        v1.currentState = v0; // int
        return;
    }

    public void ExpandableBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(v2, v3); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1, v2, v3);
        v0 = 0;
        v1.currentState = v0; // int
        return;
    }

    static int access$000(com.google.android.material.transformation.ExpandableBehavior p0) {
        v1 = p0;
        v0 = v1.currentState; // int
        return v0;
    }

    private boolean didStateChange(boolean p0) {
        v4 = this;
        v5 = p0;
        v0 = 0;
        v1 = 1;
        if (v5 == null) goto L_0022;
        v2 = v4.currentState; // int
        if (v2 == null) goto L_001e;
        v3 = 2;
        if (v2 != v3) goto L_0020;
        v0 = 1;
        return v0;
        v2 = v4.currentState; // int
        if (v2 != v1) goto L_002c;
        v0 = 1;
        return v0;
    }

    public static com.google.android.material.transformation.ExpandableBehavior from(android.view.View p0, java.lang.Class p1) {
        v4 = p0;
        v5 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v1 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) ? 1 : 0;
        if (v1 == null) goto L_004e;
        v1 = v0;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v1);
        v1 = result;
        v2 = (v1 instanceof com.google.android.material.transformation.ExpandableBehavior) ? 1 : 0;
        if (v2 == null) goto L_003c;
        // virtual: java.lang.Class.cast -> java.lang.Object
        result = java.lang.Class.cast(v5, v1);
        v2 = result;
        v2 = (com.google.android.material.transformation.ExpandableBehavior) v0;
        return v2;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "The view is not associated with ExpandableBehavior";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "The view is not a child of CoordinatorLayout";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    protected void method_43075() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getDependencies -> java.util.List
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getDependencies(v6, v7);
        v0 = result;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v2 = result;
        if (v1 >= v2) goto L_004a;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v3 = result;
        v3 = (android.view.View) v0;
        // virtual: com.google.android.material.transformation.ExpandableBehavior.layoutDependsOn -> boolean
        result = com.google.android.material.transformation.ExpandableBehavior.layoutDependsOn(v5, v6, v7, v3);
        v4 = result;
        if (v4 == null) goto L_0042;
        v4 = v3;
        v4 = (com.google.android.material.expandable.ExpandableWidget) v0;
        return v4;
        v1 = v1 + 1;
        goto L_001e;
        v1 = 0;
        return v1;
    }

    public abstract void method_43077();

    public void method_43078() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v8;
        v0 = (com.google.android.material.expandable.ExpandableWidget) v0;
        // interface: com.google.android.material.expandable.ExpandableWidget.isExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidget.isExpanded(v0);
        v1 = result;
        // direct: com.google.android.material.transformation.ExpandableBehavior.didStateChange -> boolean
        result = com.google.android.material.transformation.ExpandableBehavior.didStateChange(v5, v1);
        v2 = result;
        if (v2 == null) goto L_005c;
        // interface: com.google.android.material.expandable.ExpandableWidget.isExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidget.isExpanded(v0);
        v2 = result;
        v3 = 1;
        if (v2 == null) goto L_003e;
        v2 = 1;
        goto L_0040;
        v2 = 2;
        v5.currentState = v2; // int
        v2 = v0;
        v2 = (android.view.View) v0;
        // interface: com.google.android.material.expandable.ExpandableWidget.isExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidget.isExpanded(v0);
        v4 = result;
        // virtual: com.google.android.material.transformation.ExpandableBehavior.onExpandedStateChange -> boolean
        result = com.google.android.material.transformation.ExpandableBehavior.onExpandedStateChange(v5, v2, v7, v4, v3);
        v2 = result;
        return v2;
        v2 = 0;
        return v2;
    }

    protected abstract void method_43079();

    public void method_43080() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v6);
        v0 = result;
        if (v0 != null) goto L_0072;
        // virtual: com.google.android.material.transformation.ExpandableBehavior.findExpandableWidget -> com.google.android.material.expandable.ExpandableWidget
        result = com.google.android.material.transformation.ExpandableBehavior.findExpandableWidget(v4, v5, v6);
        v0 = result;
        if (v0 == null) goto L_0072;
        // interface: com.google.android.material.expandable.ExpandableWidget.isExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidget.isExpanded(v0);
        v1 = result;
        // direct: com.google.android.material.transformation.ExpandableBehavior.didStateChange -> boolean
        result = com.google.android.material.transformation.ExpandableBehavior.didStateChange(v4, v1);
        v1 = result;
        if (v1 == null) goto L_0072;
        // interface: com.google.android.material.expandable.ExpandableWidget.isExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidget.isExpanded(v0);
        v1 = result;
        if (v1 == null) goto L_004e;
        v1 = 1;
        goto L_0050;
        v1 = 2;
        v4.currentState = v1; // int
        v1 = v4.currentState; // int
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v6);
        v2 = result;
        v3 = new com.google.android.material.transformation.ExpandableBehavior$1();
        v3 = /* new com.google.android.material.transformation.ExpandableBehavior$1(v4, v6, v1, v0); */ com.google.android.material.transformation.ExpandableBehavior$1.<init>(v3, v4, v6, v1, v0);
        android.view.ViewTreeObserver.addOnPreDrawListener(v2, v3);
        v0 = 0;
        return v0;
    }

}
