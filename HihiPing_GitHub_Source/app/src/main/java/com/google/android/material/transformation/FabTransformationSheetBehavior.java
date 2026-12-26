package com.google.android.material.transformation;

// Decompiled from: Lcom/google/android/material/transformation/FabTransformationSheetBehavior;
public class FabTransformationSheetBehavior extends com.google.android.material.transformation.FabTransformationBehavior {


    // --- Instance Fields ---
    private java.util.Map importantForAccessibilityMap;

    public void FabTransformationSheetBehavior() {
        v0 = this;
        v0 = /* new com.google.android.material.transformation.FabTransformationBehavior(); */ com.google.android.material.transformation.FabTransformationBehavior.<init>(v0);
        return;
    }

    public void FabTransformationSheetBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new com.google.android.material.transformation.FabTransformationBehavior(v1, v2); */ com.google.android.material.transformation.FabTransformationBehavior.<init>(v0, v1, v2);
        return;
    }

    private void updateImportantForAccessibility(android.view.View p0, boolean p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v10);
        v0 = result;
        v1 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout) ? 1 : 0;
        if (v1 != null) goto L_001e;
        return;
        v1 = v0;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v1);
        v2 = result;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_004a;
        if (v11 == null) goto L_004a;
        v3 = new java.util.HashMap();
        v3 = /* new java.util.HashMap(v2); */ java.util.HashMap.<init>(v3, v2);
        v9.importantForAccessibilityMap = v3; // java.util.Map
        v3 = 0;
        if (v3 >= v2) goto L_0106;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v1, v3);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (v6 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) ? 1 : 0;
        if (v6 == null) goto L_008c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v6);
        v6 = result;
        v6 = (v6 instanceof com.google.android.material.transformation.FabTransformationScrimBehavior) ? 1 : 0;
        if (v6 == null) goto L_008c;
        v6 = 1;
        goto L_008e;
        v6 = 0;
        if (v5 == v10) goto L_00fe;
        if (v6 == null) goto L_009a;
        goto L_00fe;
        if (v11 != null) goto L_00d4;
        v7 = v9.importantForAccessibilityMap; // java.util.Map
        if (v7 == null) goto L_00fe;
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v7, v5);
        v7 = result;
        if (v7 == null) goto L_00fe;
        v7 = v9.importantForAccessibilityMap; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v7, v5);
        v7 = result;
        v7 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v7);
        v7 = result;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v5, v7);
        goto L_00fe;
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v4) goto L_00f6;
        v7 = v9.importantForAccessibilityMap; // java.util.Map
        // virtual: android.view.View.getImportantForAccessibility -> int
        result = android.view.View.getImportantForAccessibility(v5);
        v8 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v8 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v7, v5, v8);
        v7 = 4;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v5, v7);
        v3 = v3 + 1;
        goto L_004c;
        if (v11 != null) goto L_0110;
        v3 = 0;
        v9.importantForAccessibilityMap = v3; // java.util.Map
        return;
    }

    protected void method_43198() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        if (v7 == null) goto L_0018;
        v0 = com.google.android.material.R$animator.mtrl_fab_transformation_sheet_expand_spec; // static int
        goto L_001c;
        v0 = com.google.android.material.R$animator.mtrl_fab_transformation_sheet_collapse_spec; // static int
        v1 = new com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec();
        v1 = /* new com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec(); */ com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec.<init>(v1);
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v6, v0);
        v2 = result;
        v1.timings = v2; // com.google.android.material.animation.MotionSpec
        v2 = new com.google.android.material.animation.Positioning();
        v3 = 17;
        v4 = 0;
        v2 = /* new com.google.android.material.animation.Positioning(v3, v4, v4); */ com.google.android.material.animation.Positioning.<init>(v2, v3, v4, v4);
        v1.positioning = v2; // com.google.android.material.animation.Positioning
        return v1;
    }

    protected void method_43199() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        com.google.android.material.transformation.FabTransformationSheetBehavior.updateImportantForAccessibility(v1, v3, v4);
        // super: com.google.android.material.transformation.FabTransformationBehavior.onExpandedStateChange -> boolean
        result = com.google.android.material.transformation.FabTransformationBehavior.onExpandedStateChange(v1, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

}
