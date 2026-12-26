package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/ViewOffsetBehavior;
 class ViewOffsetBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {


    // --- Instance Fields ---
    private int tempLeftRightOffset;
    private int tempTopBottomOffset;
    private com.google.android.material.appbar.ViewOffsetHelper viewOffsetHelper;

    public void ViewOffsetBehavior() {
        v1 = this;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1);
        v0 = 0;
        v1.tempTopBottomOffset = v0; // int
        v1.tempLeftRightOffset = v0; // int
        return;
    }

    public void ViewOffsetBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(v2, v3); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1, v2, v3);
        v0 = 0;
        v1.tempTopBottomOffset = v0; // int
        v1.tempLeftRightOffset = v0; // int
        return;
    }

    public void method_37701() {
        v1 = this;
        v0 = v1.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.getLeftAndRightOffset -> int
        result = com.google.android.material.appbar.ViewOffsetHelper.getLeftAndRightOffset(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_37702() {
        v1 = this;
        v0 = v1.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.getTopAndBottomOffset -> int
        result = com.google.android.material.appbar.ViewOffsetHelper.getTopAndBottomOffset(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    protected void method_37703() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onLayoutChild(v1, v2, v3);
        return;
    }

    public void method_37704() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        com.google.android.material.appbar.ViewOffsetBehavior.layoutChild(v3, v4, v5, v6);
        v0 = v3.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        if (v0 != null) goto L_002c;
        v0 = new com.google.android.material.appbar.ViewOffsetHelper();
        v0 = /* new com.google.android.material.appbar.ViewOffsetHelper(v5); */ com.google.android.material.appbar.ViewOffsetHelper.<init>(v0, v5);
        v3.viewOffsetHelper = v0; // com.google.android.material.appbar.ViewOffsetHelper
        v0 = v3.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        com.google.android.material.appbar.ViewOffsetHelper.onViewLayout(v0);
        v0 = v3.tempTopBottomOffset; // int
        v1 = 0;
        if (v0 == null) goto L_004e;
        v2 = v3.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.setTopAndBottomOffset -> boolean
        result = com.google.android.material.appbar.ViewOffsetHelper.setTopAndBottomOffset(v2, v0);
        v3.tempTopBottomOffset = v1; // int
        v0 = v3.tempLeftRightOffset; // int
        if (v0 == null) goto L_0064;
        v2 = v3.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.setLeftAndRightOffset -> boolean
        result = com.google.android.material.appbar.ViewOffsetHelper.setLeftAndRightOffset(v2, v0);
        v3.tempLeftRightOffset = v1; // int
        v0 = 1;
        return v0;
    }

    public void method_37705() {
        v1 = this;
        v2 = v7;
        v0 = v1.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        if (v0 == null) goto L_001a;
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.setLeftAndRightOffset -> boolean
        result = com.google.android.material.appbar.ViewOffsetHelper.setLeftAndRightOffset(v0, v2);
        v0 = result;
        return v0;
        v1.tempLeftRightOffset = v2; // int
        v0 = 0;
        return v0;
    }

    public void method_37706() {
        v1 = this;
        v2 = v7;
        v0 = v1.viewOffsetHelper; // com.google.android.material.appbar.ViewOffsetHelper
        if (v0 == null) goto L_001a;
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.setTopAndBottomOffset -> boolean
        result = com.google.android.material.appbar.ViewOffsetHelper.setTopAndBottomOffset(v0, v2);
        v0 = result;
        return v0;
        v1.tempTopBottomOffset = v2; // int
        v0 = 0;
        return v0;
    }

}
