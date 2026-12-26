package com.google.android.material.snackbar;

// Decompiled from: Lcom/google/android/material/snackbar/Snackbar;
public final class Snackbar extends com.google.android.material.snackbar.BaseTransientBottomBar {

    // --- Static Fields ---
    public static final int LENGTH_INDEFINITE;
    public static final int LENGTH_LONG;
    public static final int LENGTH_SHORT;
    private static final int[] SNACKBAR_BUTTON_STYLE_ATTR;

    // --- Instance Fields ---
    private final android.view.accessibility.AccessibilityManager accessibilityManager;
    private com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback callback;
    private boolean hasAction;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = com.google.android.material.R$attr.snackbarButtonStyle; // static int
        v2 = 0;
        v0[v0] = v1;
        com.google.android.material.snackbar.Snackbar.SNACKBAR_BUTTON_STYLE_ATTR = v0; // static int[]
        return;
    }

    private void Snackbar(android.view.ViewGroup p0, android.view.View p1, com.google.android.material.snackbar.ContentViewCallback p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new com.google.android.material.snackbar.BaseTransientBottomBar(v3, v4, v5); */ com.google.android.material.snackbar.BaseTransientBottomBar.<init>(v2, v3, v4, v5);
        // virtual: android.view.ViewGroup.getContext -> android.content.Context
        result = android.view.ViewGroup.getContext(v3);
        v0 = result;
        v1 = "accessibility";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.accessibility.AccessibilityManager) v0;
        v2.accessibilityManager = v0; // android.view.accessibility.AccessibilityManager
        return;
    }

    private static android.view.ViewGroup findSuitableParent(android.view.View p0) {
        v3 = p0;
        v0 = 0;
        v1 = (v3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout) ? 1 : 0;
        if (v1 == null) goto L_0016;
        v1 = v3;
        v1 = (android.view.ViewGroup) v0;
        return v1;
        v1 = (v3 instanceof android.widget.FrameLayout) ? 1 : 0;
        if (v1 == null) goto L_003e;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v3);
        v1 = result;
        v2 = 16908290;
        if (v1 != v2) goto L_0038;
        v1 = v3;
        v1 = (android.view.ViewGroup) v0;
        return v1;
        v0 = v3;
        v0 = (android.view.ViewGroup) v0;
        if (v3 == null) goto L_0060;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v1 = result;
        v2 = (v1 instanceof android.view.View) ? 1 : 0;
        if (v2 == null) goto L_005c;
        v2 = v1;
        v2 = (android.view.View) v0;
        goto L_005e;
        v2 = 0;
        v3 = v2;
        if (v3 != null) goto L_0066;
        return v0;
        goto L_0006;
    }

    protected static boolean hasSnackbarButtonStyleAttr(android.content.Context p0) {
        v4 = p0;
        v0 = com.google.android.material.snackbar.Snackbar.SNACKBAR_BUTTON_STYLE_ATTR; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v0);
        v0 = result;
        v1 = 0;
        v2 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v1, v2);
        v3 = result;
        android.content.res.TypedArray.recycle(v0);
        if (v3 == v2) goto L_0028;
        v1 = 1;
        return v1;
    }

    public static com.google.android.material.snackbar.Snackbar make(android.view.View p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.view.View.getResources -> android.content.res.Resources
        result = android.view.View.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getText -> java.lang.CharSequence
        result = android.content.res.Resources.getText(v0, v2);
        v0 = result;
        // static: com.google.android.material.snackbar.Snackbar.make -> com.google.android.material.snackbar.Snackbar
        result = com.google.android.material.snackbar.Snackbar.make(v1, v0, v3);
        v0 = result;
        return v0;
    }

    public static com.google.android.material.snackbar.Snackbar make(android.view.View p0, java.lang.CharSequence p1, int p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // static: com.google.android.material.snackbar.Snackbar.findSuitableParent -> android.view.ViewGroup
        result = com.google.android.material.snackbar.Snackbar.findSuitableParent(v4);
        v0 = result;
        if (v0 == null) goto L_0070;
        // virtual: android.view.ViewGroup.getContext -> android.content.Context
        result = android.view.ViewGroup.getContext(v0);
        v1 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v1);
        v1 = result;
        // virtual: android.view.ViewGroup.getContext -> android.content.Context
        result = android.view.ViewGroup.getContext(v0);
        v2 = result;
        // static: com.google.android.material.snackbar.Snackbar.hasSnackbarButtonStyleAttr -> boolean
        result = com.google.android.material.snackbar.Snackbar.hasSnackbarButtonStyleAttr(v2);
        v2 = result;
        if (v2 == null) goto L_0046;
        v2 = com.google.android.material.R$layout.mtrl_layout_snackbar_include; // static int
        goto L_004a;
        v2 = com.google.android.material.R$layout.design_layout_snackbar_include; // static int
        v3 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v2, v0, v3);
        v2 = result;
        v2 = (com.google.android.material.snackbar.SnackbarContentLayout) v0;
        v3 = new com.google.android.material.snackbar.Snackbar();
        v3 = /* new com.google.android.material.snackbar.Snackbar(v0, v2, v2); */ com.google.android.material.snackbar.Snackbar.<init>(v3, v0, v2, v2);
        // virtual: com.google.android.material.snackbar.Snackbar.setText -> com.google.android.material.snackbar.Snackbar
        result = com.google.android.material.snackbar.Snackbar.setText(v3, v5);
        // virtual: com.google.android.material.snackbar.Snackbar.setDuration -> com.google.android.material.snackbar.BaseTransientBottomBar
        result = com.google.android.material.snackbar.Snackbar.setDuration(v3, v6);
        return v3;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "No suitable parent found from the given view. Please provide a valid view.";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public void method_42026() {
        v0 = this;
        com.google.android.material.snackbar.BaseTransientBottomBar.dismiss(v0);
        return;
    }

    public void method_42030() {
        v1 = this;
        v0 = v1.hasAction; // boolean
        if (v0 == null) goto L_0022;
        v0 = v1.accessibilityManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = -2;
        goto L_002a;
        // super: com.google.android.material.snackbar.BaseTransientBottomBar.getDuration -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar.getDuration(v1);
        v0 = result;
        return v0;
    }

    public void method_42032() {
        v1 = this;
        // super: com.google.android.material.snackbar.BaseTransientBottomBar.isShown -> boolean
        result = com.google.android.material.snackbar.BaseTransientBottomBar.isShown(v1);
        v0 = result;
        return v0;
    }

    public void method_42036() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: com.google.android.material.snackbar.Snackbar.getContext -> android.content.Context
        result = com.google.android.material.snackbar.Snackbar.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v2);
        v0 = result;
        // virtual: com.google.android.material.snackbar.Snackbar.setAction -> com.google.android.material.snackbar.Snackbar
        result = com.google.android.material.snackbar.Snackbar.setAction(v1, v0, v3);
        v0 = result;
        return v0;
    }

    public void method_42037() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v1 = 0;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt -> android.view.View
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt(v0, v1);
        v0 = result;
        v0 = (com.google.android.material.snackbar.SnackbarContentLayout) v0;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getActionView -> android.widget.Button
        result = com.google.android.material.snackbar.SnackbarContentLayout.getActionView(v0);
        v2 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v5);
        v3 = result;
        if (v3 != null) goto L_0060;
        if (v6 != null) goto L_003a;
        goto L_0060;
        v3 = 1;
        v4.hasAction = v3; // boolean
        android.widget.TextView.setVisibility(v2, v1);
        android.widget.TextView.setText(v2, v5);
        v1 = new com.google.android.material.snackbar.Snackbar$1();
        v1 = /* new com.google.android.material.snackbar.Snackbar$1(v4, v6); */ com.google.android.material.snackbar.Snackbar$1.<init>(v1, v4, v6);
        android.widget.TextView.setOnClickListener(v2, v1);
        goto L_0076;
        v3 = 8;
        android.widget.TextView.setVisibility(v2, v3);
        v3 = 0;
        android.widget.TextView.setOnClickListener(v2, v3);
        v4.hasAction = v1; // boolean
        return v4;
    }

    public void method_42038() {
        v2 = this;
        v3 = v8;
        v0 = v2.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v1 = 0;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt -> android.view.View
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt(v0, v1);
        v0 = result;
        v0 = (com.google.android.material.snackbar.SnackbarContentLayout) v0;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getActionView -> android.widget.Button
        result = com.google.android.material.snackbar.SnackbarContentLayout.getActionView(v0);
        v1 = result;
        android.widget.TextView.setTextColor(v1, v3);
        return v2;
    }

    public void method_42039() {
        v2 = this;
        v3 = v8;
        v0 = v2.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v1 = 0;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt -> android.view.View
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt(v0, v1);
        v0 = result;
        v0 = (com.google.android.material.snackbar.SnackbarContentLayout) v0;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getActionView -> android.widget.Button
        result = com.google.android.material.snackbar.SnackbarContentLayout.getActionView(v0);
        v1 = result;
        android.widget.TextView.setTextColor(v1, v3);
        return v2;
    }

    public void method_42040() {
        v1 = this;
        v2 = v7;
        v0 = v1.callback; // com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback
        if (v0 == null) goto L_0016;
        // virtual: com.google.android.material.snackbar.Snackbar.removeCallback -> com.google.android.material.snackbar.BaseTransientBottomBar
        result = com.google.android.material.snackbar.Snackbar.removeCallback(v1, v0);
        if (v2 == null) goto L_0020;
        // virtual: com.google.android.material.snackbar.Snackbar.addCallback -> com.google.android.material.snackbar.BaseTransientBottomBar
        result = com.google.android.material.snackbar.Snackbar.addCallback(v1, v2);
        v1.callback = v2; // com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback
        return v1;
    }

    public void method_42042() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.snackbar.Snackbar.getContext -> android.content.Context
        result = com.google.android.material.snackbar.Snackbar.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v2);
        v0 = result;
        // virtual: com.google.android.material.snackbar.Snackbar.setText -> com.google.android.material.snackbar.Snackbar
        result = com.google.android.material.snackbar.Snackbar.setText(v1, v0);
        v0 = result;
        return v0;
    }

    public void method_42043() {
        v2 = this;
        v3 = v8;
        v0 = v2.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v1 = 0;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt -> android.view.View
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getChildAt(v0, v1);
        v0 = result;
        v0 = (com.google.android.material.snackbar.SnackbarContentLayout) v0;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getMessageView -> android.widget.TextView
        result = com.google.android.material.snackbar.SnackbarContentLayout.getMessageView(v0);
        v1 = result;
        android.widget.TextView.setText(v1, v3);
        return v2;
    }

    public void method_42044() {
        v0 = this;
        com.google.android.material.snackbar.BaseTransientBottomBar.show(v0);
        return;
    }

}
