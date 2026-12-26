package com.google.android.material.chip;

// Decompiled from: Lcom/google/android/material/chip/ChipGroup;
public class ChipGroup extends com.google.android.material.internal.FlowLayout {


    // --- Instance Fields ---
    private int checkedId;
    private final com.google.android.material.chip.ChipGroup$CheckedStateTracker checkedStateTracker;
    private int chipSpacingHorizontal;
    private int chipSpacingVertical;
    private com.google.android.material.chip.ChipGroup$OnCheckedChangeListener onCheckedChangeListener;
    private com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener passThroughListener;
    private boolean protectFromCheckedChange;
    private boolean singleSelection;

    public void ChipGroup(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.chip.ChipGroup(v2, v0); */ com.google.android.material.chip.ChipGroup.<init>(v1, v2, v0);
        return;
    }

    public void ChipGroup(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.chipGroupStyle; // static int
        v1 = /* new com.google.android.material.chip.ChipGroup(v2, v3, v0); */ com.google.android.material.chip.ChipGroup.<init>(v1, v2, v3, v0);
        return;
    }

    public void ChipGroup(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v8 = /* new com.google.android.material.internal.FlowLayout(v9, v10, v11); */ com.google.android.material.internal.FlowLayout.<init>(v8, v9, v10, v11);
        v0 = new com.google.android.material.chip.ChipGroup$CheckedStateTracker();
        v1 = 0;
        v0 = /* new com.google.android.material.chip.ChipGroup$CheckedStateTracker(v8, v1); */ com.google.android.material.chip.ChipGroup$CheckedStateTracker.<init>(v0, v8, v1);
        v8.checkedStateTracker = v0; // com.google.android.material.chip.ChipGroup$CheckedStateTracker
        v0 = new com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener();
        v0 = /* new com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener(v8, v1); */ com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener.<init>(v0, v8, v1);
        v8.passThroughListener = v0; // com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener
        v0 = -1;
        v8.checkedId = v0; // int
        v1 = 0;
        v8.protectFromCheckedChange = v1; // boolean
        v4 = com.google.android.material.R$styleable.ChipGroup; // static int[]
        v6 = com.google.android.material.R$style.Widget_MaterialComponents_ChipGroup; // static int
        v7 = new int[v1];
        v2 = v9;
        v3 = v10;
        v5 = v11;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v2, v3, v4, v5, v6, v7); // android.content.res.TypedArray
        v2 = result;
        v3 = com.google.android.material.R$styleable.ChipGroup_chipSpacing; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v3, v1);
        v3 = result;
        v4 = com.google.android.material.R$styleable.ChipGroup_chipSpacingHorizontal; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v4, v3);
        v4 = result;
        com.google.android.material.chip.ChipGroup.setChipSpacingHorizontal(v8, v4);
        v4 = com.google.android.material.R$styleable.ChipGroup_chipSpacingVertical; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v4, v3);
        v4 = result;
        com.google.android.material.chip.ChipGroup.setChipSpacingVertical(v8, v4);
        v4 = com.google.android.material.R$styleable.ChipGroup_singleLine; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v4, v1);
        v4 = result;
        com.google.android.material.chip.ChipGroup.setSingleLine(v8, v4);
        v4 = com.google.android.material.R$styleable.ChipGroup_singleSelection; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v4, v1);
        v1 = result;
        com.google.android.material.chip.ChipGroup.setSingleSelection(v8, v1);
        v1 = com.google.android.material.R$styleable.ChipGroup_checkedChip; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v2, v1, v0);
        v1 = result;
        if (v1 == v0) goto L_00c2;
        v8.checkedId = v1; // int
        android.content.res.TypedArray.recycle(v2);
        v0 = v8.passThroughListener; // com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener
        com.google.android.material.internal.FlowLayout.setOnHierarchyChangeListener(v8, v0);
        return;
    }

    static boolean access$300(com.google.android.material.chip.ChipGroup p0) {
        v1 = p0;
        v0 = v1.protectFromCheckedChange; // boolean
        return v0;
    }

    static int access$400(com.google.android.material.chip.ChipGroup p0) {
        v1 = p0;
        v0 = v1.checkedId; // int
        return v0;
    }

    static boolean access$500(com.google.android.material.chip.ChipGroup p0) {
        v1 = p0;
        v0 = v1.singleSelection; // boolean
        return v0;
    }

    static void access$600(com.google.android.material.chip.ChipGroup p0, int p1, boolean p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.google.android.material.chip.ChipGroup.setCheckedStateForView(v0, v1, v2);
        return;
    }

    static void access$700(com.google.android.material.chip.ChipGroup p0, int p1) {
        v0 = p0;
        v1 = p1;
        com.google.android.material.chip.ChipGroup.setCheckedId(v0, v1);
        return;
    }

    static com.google.android.material.chip.ChipGroup$CheckedStateTracker access$800(com.google.android.material.chip.ChipGroup p0) {
        v1 = p0;
        v0 = v1.checkedStateTracker; // com.google.android.material.chip.ChipGroup$CheckedStateTracker
        return v0;
    }

    private void setCheckedId(int p0) {
        v2 = this;
        v3 = p0;
        v2.checkedId = v3; // int
        v0 = v2.onCheckedChangeListener; // com.google.android.material.chip.ChipGroup$OnCheckedChangeListener
        if (v0 == null) goto L_0022;
        v1 = v2.singleSelection; // boolean
        if (v1 == null) goto L_0022;
        com.google.android.material.chip.ChipGroup$OnCheckedChangeListener.onCheckedChanged(v0, v2, v3);
        return;
    }

    private void setCheckedStateForView(int p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: com.google.android.material.chip.ChipGroup.findViewById -> android.view.View
        result = com.google.android.material.chip.ChipGroup.findViewById(v2, v3);
        v0 = result;
        v1 = (v0 instanceof com.google.android.material.chip.Chip) ? 1 : 0;
        if (v1 == null) goto L_0034;
        v1 = 1;
        v2.protectFromCheckedChange = v1; // boolean
        v1 = v0;
        v1 = (com.google.android.material.chip.Chip) v0;
        com.google.android.material.chip.Chip.setChecked(v1, v4);
        v1 = 0;
        v2.protectFromCheckedChange = v1; // boolean
        return;
    }

    public void method_39665() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = (v4 instanceof com.google.android.material.chip.Chip) ? 1 : 0;
        if (v0 == null) goto L_0052;
        v0 = v4;
        v0 = (com.google.android.material.chip.Chip) v0;
        // virtual: com.google.android.material.chip.Chip.isChecked -> boolean
        result = com.google.android.material.chip.Chip.isChecked(v0);
        v1 = result;
        if (v1 == null) goto L_0052;
        v1 = v3.checkedId; // int
        v2 = -1;
        if (v1 == v2) goto L_0044;
        v2 = v3.singleSelection; // boolean
        if (v2 == null) goto L_0044;
        v2 = 0;
        com.google.android.material.chip.ChipGroup.setCheckedStateForView(v3, v1, v2);
        // virtual: com.google.android.material.chip.Chip.getId -> int
        result = com.google.android.material.chip.Chip.getId(v0);
        v1 = result;
        com.google.android.material.chip.ChipGroup.setCheckedId(v3, v1);
        com.google.android.material.internal.FlowLayout.addView(v3, v4, v5, v6);
        return;
    }

    public void method_39666() {
        v3 = this;
        v4 = v9;
        v0 = v3.checkedId; // int
        if (v4 != v0) goto L_0012;
        return;
        v1 = -1;
        if (v0 == v1) goto L_0028;
        v2 = v3.singleSelection; // boolean
        if (v2 == null) goto L_0028;
        v2 = 0;
        com.google.android.material.chip.ChipGroup.setCheckedStateForView(v3, v0, v2);
        if (v4 == v1) goto L_0034;
        v0 = 1;
        com.google.android.material.chip.ChipGroup.setCheckedStateForView(v3, v4, v0);
        com.google.android.material.chip.ChipGroup.setCheckedId(v3, v4);
        return;
    }

    protected void method_39667() {
        v1 = this;
        v2 = v7;
        // super: com.google.android.material.internal.FlowLayout.checkLayoutParams -> boolean
        result = com.google.android.material.internal.FlowLayout.checkLayoutParams(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = (v2 instanceof com.google.android.material.chip.ChipGroup$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    public void method_39668() {
        v4 = this;
        v0 = 1;
        v4.protectFromCheckedChange = v0; // boolean
        v0 = 0;
        // virtual: com.google.android.material.chip.ChipGroup.getChildCount -> int
        result = com.google.android.material.chip.ChipGroup.getChildCount(v4);
        v1 = result;
        v2 = 0;
        if (v0 >= v1) goto L_003e;
        // virtual: com.google.android.material.chip.ChipGroup.getChildAt -> android.view.View
        result = com.google.android.material.chip.ChipGroup.getChildAt(v4, v0);
        v1 = result;
        v3 = (v1 instanceof com.google.android.material.chip.Chip) ? 1 : 0;
        if (v3 == null) goto L_0036;
        v3 = v1;
        v3 = (com.google.android.material.chip.Chip) v0;
        com.google.android.material.chip.Chip.setChecked(v3, v2);
        v0 = v0 + 1;
        goto L_000c;
        v4.protectFromCheckedChange = v2; // boolean
        v0 = -1;
        com.google.android.material.chip.ChipGroup.setCheckedId(v4, v0);
        return;
    }

    protected void method_39670() {
        v2 = this;
        v0 = new com.google.android.material.chip.ChipGroup$LayoutParams();
        v1 = -2;
        v0 = /* new com.google.android.material.chip.ChipGroup$LayoutParams(v1, v1); */ com.google.android.material.chip.ChipGroup$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    public void method_39671() {
        v2 = this;
        v3 = v8;
        v0 = new com.google.android.material.chip.ChipGroup$LayoutParams();
        // virtual: com.google.android.material.chip.ChipGroup.getContext -> android.content.Context
        result = com.google.android.material.chip.ChipGroup.getContext(v2);
        v1 = result;
        v0 = /* new com.google.android.material.chip.ChipGroup$LayoutParams(v1, v3); */ com.google.android.material.chip.ChipGroup$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected void method_39672() {
        v1 = this;
        v2 = v7;
        v0 = new com.google.android.material.chip.ChipGroup$LayoutParams();
        v0 = /* new com.google.android.material.chip.ChipGroup$LayoutParams(v2); */ com.google.android.material.chip.ChipGroup$LayoutParams.<init>(v0, v2);
        return v0;
    }

    public void method_39673() {
        v1 = this;
        v0 = v1.singleSelection; // boolean
        if (v0 == null) goto L_0014;
        v0 = v1.checkedId; // int
        goto L_0016;
        v0 = -1;
        return v0;
    }

    public void method_39676() {
        v1 = this;
        v0 = v1.chipSpacingHorizontal; // int
        return v0;
    }

    public void method_39677() {
        v1 = this;
        v0 = v1.chipSpacingVertical; // int
        return v0;
    }

    public void method_39680() {
        v1 = this;
        v0 = v1.singleSelection; // boolean
        return v0;
    }

    protected void method_39681() {
        v2 = this;
        com.google.android.material.internal.FlowLayout.onFinishInflate(v2);
        v0 = v2.checkedId; // int
        v1 = -1;
        if (v0 == v1) goto L_0026;
        v1 = 1;
        com.google.android.material.chip.ChipGroup.setCheckedStateForView(v2, v0, v1);
        v0 = v2.checkedId; // int
        com.google.android.material.chip.ChipGroup.setCheckedId(v2, v0);
        return;
    }

    public void method_39685() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.ChipGroup.setChipSpacingHorizontal(v0, v1);
        com.google.android.material.chip.ChipGroup.setChipSpacingVertical(v0, v1);
        return;
    }

    public void method_39686() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipSpacingHorizontal; // int
        if (v0 == v2) goto L_0020;
        v1.chipSpacingHorizontal = v2; // int
        com.google.android.material.chip.ChipGroup.setItemSpacing(v1, v2);
        com.google.android.material.chip.ChipGroup.requestLayout(v1);
        return;
    }

    public void method_39687() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipGroup.getResources -> android.content.res.Resources
        result = com.google.android.material.chip.ChipGroup.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipGroup.setChipSpacingHorizontal(v1, v0);
        return;
    }

    public void method_39688() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipGroup.getResources -> android.content.res.Resources
        result = com.google.android.material.chip.ChipGroup.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipGroup.setChipSpacing(v1, v0);
        return;
    }

    public void method_39689() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipSpacingVertical; // int
        if (v0 == v2) goto L_0020;
        v1.chipSpacingVertical = v2; // int
        com.google.android.material.chip.ChipGroup.setLineSpacing(v1, v2);
        com.google.android.material.chip.ChipGroup.requestLayout(v1);
        return;
    }

    public void method_39690() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipGroup.getResources -> android.content.res.Resources
        result = com.google.android.material.chip.ChipGroup.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipGroup.setChipSpacingVertical(v1, v0);
        return;
    }

    public void method_39691() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39692() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39693() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39696() {
        v0 = this;
        v1 = v6;
        v0.onCheckedChangeListener = v1; // com.google.android.material.chip.ChipGroup$OnCheckedChangeListener
        return;
    }

    public void method_39697() {
        v1 = this;
        v2 = v7;
        v0 = v1.passThroughListener; // com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener
        // static: com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener.access$202 -> android.view.ViewGroup$OnHierarchyChangeListener
        result = com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener.access$202(v0, v2);
        return;
    }

    public void method_39698() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39699() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39700() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipGroup.getResources -> android.content.res.Resources
        result = com.google.android.material.chip.ChipGroup.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipGroup.setSingleLine(v1, v0);
        return;
    }

    public void method_39702() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipGroup.getResources -> android.content.res.Resources
        result = com.google.android.material.chip.ChipGroup.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipGroup.setSingleSelection(v1, v0);
        return;
    }

    public void method_39703() {
        v1 = this;
        v2 = v7;
        v0 = v1.singleSelection; // boolean
        if (v0 == v2) goto L_001a;
        v1.singleSelection = v2; // boolean
        com.google.android.material.chip.ChipGroup.clearCheck(v1);
        return;
    }

}
