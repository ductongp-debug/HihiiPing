package com.google.android.material.bottomsheet;

// Decompiled from: Lcom/google/android/material/bottomsheet/BottomSheetDialog;
public class BottomSheetDialog extends androidx.appcompat.app.AppCompatDialog {


    // --- Instance Fields ---
    private com.google.android.material.bottomsheet.BottomSheetBehavior behavior;
    private com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback bottomSheetCallback;
     boolean cancelable;
    private boolean canceledOnTouchOutside;
    private boolean canceledOnTouchOutsideSet;

    public void BottomSheetDialog(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.bottomsheet.BottomSheetDialog(v2, v0); */ com.google.android.material.bottomsheet.BottomSheetDialog.<init>(v1, v2, v0);
        return;
    }

    public void BottomSheetDialog(android.content.Context p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // static: com.google.android.material.bottomsheet.BottomSheetDialog.getThemeResId -> int
        result = com.google.android.material.bottomsheet.BottomSheetDialog.getThemeResId(v3, v4);
        v0 = result;
        v2 = /* new androidx.appcompat.app.AppCompatDialog(v3, v0); */ androidx.appcompat.app.AppCompatDialog.<init>(v2, v3, v0);
        v0 = 1;
        v2.cancelable = v0; // boolean
        v2.canceledOnTouchOutside = v0; // boolean
        v1 = new com.google.android.material.bottomsheet.BottomSheetDialog$4();
        v1 = /* new com.google.android.material.bottomsheet.BottomSheetDialog$4(v2); */ com.google.android.material.bottomsheet.BottomSheetDialog$4.<init>(v1, v2);
        v2.bottomSheetCallback = v1; // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialog.supportRequestWindowFeature -> boolean
        result = com.google.android.material.bottomsheet.BottomSheetDialog.supportRequestWindowFeature(v2, v0);
        return;
    }

    protected void BottomSheetDialog(android.content.Context p0, boolean p1, android.content.DialogInterface$OnCancelListener p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new androidx.appcompat.app.AppCompatDialog(v3, v4, v5); */ androidx.appcompat.app.AppCompatDialog.<init>(v2, v3, v4, v5);
        v0 = 1;
        v2.cancelable = v0; // boolean
        v2.canceledOnTouchOutside = v0; // boolean
        v1 = new com.google.android.material.bottomsheet.BottomSheetDialog$4();
        v1 = /* new com.google.android.material.bottomsheet.BottomSheetDialog$4(v2); */ com.google.android.material.bottomsheet.BottomSheetDialog$4.<init>(v1, v2);
        v2.bottomSheetCallback = v1; // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialog.supportRequestWindowFeature -> boolean
        result = com.google.android.material.bottomsheet.BottomSheetDialog.supportRequestWindowFeature(v2, v0);
        v2.cancelable = v4; // boolean
        return;
    }

    private static int getThemeResId(android.content.Context p0, int p1) {
        v4 = p0;
        v5 = p1;
        if (v5 != null) goto L_003c;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v4);
        v1 = result;
        v2 = com.google.android.material.R$attr.bottomSheetDialogTheme; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v1 = result;
        if (v1 == null) goto L_0038;
        v5 = v0.resourceId; // int
        goto L_003c;
        v5 = com.google.android.material.R$style.Theme_Design_Light_BottomSheetDialog; // static int
        return v5;
    }

    private android.view.View wrapInBottomSheet(int p0, android.view.View p1, android.view.ViewGroup$LayoutParams p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialog.getContext -> android.content.Context
        result = com.google.android.material.bottomsheet.BottomSheetDialog.getContext(v5);
        v0 = result;
        v1 = com.google.android.material.R$layout.design_bottom_sheet_dialog; // static int
        v2 = 0;
        // static: android.view.View.inflate -> android.view.View
        result = android.view.View.inflate(v0, v1, v2);
        v0 = result;
        v0 = (android.widget.FrameLayout) v0;
        v1 = com.google.android.material.R$id.coordinator; // static int
        // virtual: android.widget.FrameLayout.findViewById -> android.view.View
        result = android.widget.FrameLayout.findViewById(v0, v1);
        v1 = result;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) v0;
        if (v6 == null) goto L_0056;
        if (v7 != null) goto L_0056;
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialog.getLayoutInflater -> android.view.LayoutInflater
        result = com.google.android.material.bottomsheet.BottomSheetDialog.getLayoutInflater(v5);
        v2 = result;
        v3 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v2, v6, v1, v3);
        v7 = result;
        v2 = com.google.android.material.R$id.design_bottom_sheet; // static int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.findViewById -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.findViewById(v1, v2);
        v2 = result;
        v2 = (android.widget.FrameLayout) v0;
        // static: com.google.android.material.bottomsheet.BottomSheetBehavior.from -> com.google.android.material.bottomsheet.BottomSheetBehavior
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.from(v2);
        v3 = result;
        v5.behavior = v3; // com.google.android.material.bottomsheet.BottomSheetBehavior
        v4 = v5.bottomSheetCallback; // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
        com.google.android.material.bottomsheet.BottomSheetBehavior.setBottomSheetCallback(v3, v4);
        v3 = v5.behavior; // com.google.android.material.bottomsheet.BottomSheetBehavior
        v4 = v5.cancelable; // boolean
        com.google.android.material.bottomsheet.BottomSheetBehavior.setHideable(v3, v4);
        if (v8 != null) goto L_0098;
        android.widget.FrameLayout.addView(v2, v7);
        goto L_009e;
        android.widget.FrameLayout.addView(v2, v7, v8);
        v3 = com.google.android.material.R$id.touch_outside; // static int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.findViewById -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.findViewById(v1, v3);
        v3 = result;
        v4 = new com.google.android.material.bottomsheet.BottomSheetDialog$1();
        v4 = /* new com.google.android.material.bottomsheet.BottomSheetDialog$1(v5); */ com.google.android.material.bottomsheet.BottomSheetDialog$1.<init>(v4, v5);
        android.view.View.setOnClickListener(v3, v4);
        v3 = new com.google.android.material.bottomsheet.BottomSheetDialog$2();
        v3 = /* new com.google.android.material.bottomsheet.BottomSheetDialog$2(v5); */ com.google.android.material.bottomsheet.BottomSheetDialog$2.<init>(v3, v5);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v2, v3);
        v3 = new com.google.android.material.bottomsheet.BottomSheetDialog$3();
        v3 = /* new com.google.android.material.bottomsheet.BottomSheetDialog$3(v5); */ com.google.android.material.bottomsheet.BottomSheetDialog$3.<init>(v3, v5);
        android.widget.FrameLayout.setOnTouchListener(v2, v3);
        return v0;
    }

    protected void method_38583() {
        v0 = 1281;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        return;
    }

    protected void method_38584() {
        v2 = this;
        androidx.appcompat.app.AppCompatDialog.onStart(v2);
        v0 = v2.behavior; // com.google.android.material.bottomsheet.BottomSheetBehavior
        if (v0 == null) goto L_002c;
        // virtual: com.google.android.material.bottomsheet.BottomSheetBehavior.getState -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getState(v0);
        v0 = result;
        v1 = 5;
        if (v0 != v1) goto L_002c;
        v0 = v2.behavior; // com.google.android.material.bottomsheet.BottomSheetBehavior
        v1 = 4;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setState(v0, v1);
        return;
    }

    public void method_38585() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.app.AppCompatDialog.setCancelable(v1, v2);
        v0 = v1.cancelable; // boolean
        if (v0 == v2) goto L_0028;
        v1.cancelable = v2; // boolean
        v0 = v1.behavior; // com.google.android.material.bottomsheet.BottomSheetBehavior
        if (v0 == null) goto L_0028;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setHideable(v0, v2);
        return;
    }

    public void method_38586() {
        v2 = this;
        v3 = v8;
        androidx.appcompat.app.AppCompatDialog.setCanceledOnTouchOutside(v2, v3);
        v0 = 1;
        if (v3 == null) goto L_0020;
        v1 = v2.cancelable; // boolean
        if (v1 != null) goto L_0020;
        v2.cancelable = v0; // boolean
        v2.canceledOnTouchOutside = v3; // boolean
        v2.canceledOnTouchOutsideSet = v0; // boolean
        return;
    }

    public void method_38587() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // direct: com.google.android.material.bottomsheet.BottomSheetDialog.wrapInBottomSheet -> android.view.View
        result = com.google.android.material.bottomsheet.BottomSheetDialog.wrapInBottomSheet(v1, v2, v0, v0);
        v0 = result;
        androidx.appcompat.app.AppCompatDialog.setContentView(v1, v0);
        return;
    }

    public void method_38588() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = 0;
        // direct: com.google.android.material.bottomsheet.BottomSheetDialog.wrapInBottomSheet -> android.view.View
        result = com.google.android.material.bottomsheet.BottomSheetDialog.wrapInBottomSheet(v2, v0, v3, v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDialog.setContentView(v2, v0);
        return;
    }

    public void method_38589() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        // direct: com.google.android.material.bottomsheet.BottomSheetDialog.wrapInBottomSheet -> android.view.View
        result = com.google.android.material.bottomsheet.BottomSheetDialog.wrapInBottomSheet(v1, v0, v2, v3);
        v0 = result;
        androidx.appcompat.app.AppCompatDialog.setContentView(v1, v0);
        return;
    }

     void method_38590() {
        v5 = this;
        v0 = v5.canceledOnTouchOutsideSet; // boolean
        if (v0 != null) goto L_0046;
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialog.getContext -> android.content.Context
        result = com.google.android.material.bottomsheet.BottomSheetDialog.getContext(v5);
        v0 = result;
        v1 = 1;
        v2 = new int[v1];
        v3 = 16843611;
        v4 = 0;
        v0[v2] = v3;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v2);
        v0 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v4, v1);
        v2 = result;
        v5.canceledOnTouchOutside = v2; // boolean
        android.content.res.TypedArray.recycle(v0);
        v5.canceledOnTouchOutsideSet = v1; // boolean
        v0 = v5.canceledOnTouchOutside; // boolean
        return v0;
    }

}
