package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActionMenuView;
public class ActionMenuView extends androidx.appcompat.widget.LinearLayoutCompat implements androidx.appcompat.view.menu.MenuBuilder$ItemInvoker, androidx.appcompat.view.menu.MenuView {

    // --- Static Fields ---
    static final int GENERATED_ITEM_PADDING;
    static final int MIN_CELL_SIZE;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private androidx.appcompat.view.menu.MenuPresenter$Callback mActionMenuPresenterCallback;
    private boolean mFormatItems;
    private int mFormatItemsWidth;
    private int mGeneratedItemPadding;
    private androidx.appcompat.view.menu.MenuBuilder mMenu;
     androidx.appcompat.view.menu.MenuBuilder$Callback mMenuBuilderCallback;
    private int mMinCellSize;
     androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener mOnMenuItemClickListener;
    private android.content.Context mPopupContext;
    private int mPopupTheme;
    private androidx.appcompat.widget.ActionMenuPresenter mPresenter;
    private boolean mReserveOverflow;

    static {
        v0 = "ActionMenuView";
        androidx.appcompat.widget.ActionMenuView.TAG = v0; // static java.lang.String
        return;
    }

    public void ActionMenuView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ActionMenuView(v2, v0); */ androidx.appcompat.widget.ActionMenuView.<init>(v1, v2, v0);
        return;
    }

    public void ActionMenuView(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new androidx.appcompat.widget.LinearLayoutCompat(v4, v5); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v3, v4, v5);
        v0 = 0;
        androidx.appcompat.widget.ActionMenuView.setBaselineAligned(v3, v0);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v1 = v1.density; // float
        v2 = 56.0f; // 0x42600000
        v2 = v2 * v1;
        v2 = (int) v2;
        v3.mMinCellSize = v2; // int
        v2 = 4.0f; // 0x40800000
        v2 = v2 * v1;
        v2 = (int) v2;
        v3.mGeneratedItemPadding = v2; // int
        v3.mPopupContext = v4; // android.content.Context
        v3.mPopupTheme = v0; // int
        return;
    }

    static int measureChildForCells(android.view.View p0, int p1, int p2, int p3, int p4) {
        v15 = p0;
        v16 = p1;
        v17 = p2;
        v18 = p3;
        v19 = p4;
        v0 = v15;
        v1 = v17;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v15);
        v2 = result;
        v2 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        result = android.view.View$MeasureSpec.getSize(v18); // int
        v3 = result;
        v3 = v3 - v19;
        result = android.view.View$MeasureSpec.getMode(v18); // int
        v4 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v4);
        v5 = result;
        v6 = (v0 instanceof androidx.appcompat.view.menu.ActionMenuItemView) ? 1 : 0;
        if (v6 == null) goto L_0052;
        v6 = v0;
        v6 = (androidx.appcompat.view.menu.ActionMenuItemView) v0;
        goto L_0054;
        v6 = 0;
        v7 = 0;
        v8 = 1;
        if (v6 == null) goto L_006c;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.hasText -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.hasText(v6);
        v9 = result;
        if (v9 == null) goto L_006c;
        v9 = 1;
        goto L_006e;
        v9 = 0;
        v10 = 0;
        if (v1 <= 0) goto L_00b6;
        v11 = 2;
        if (v9 == null) goto L_007e;
        if (v1 < v11) goto L_00b6;
        v12 = v16 * v1;
        v13 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v12, v13);
        v12 = result;
        android.view.View.measure(v15, v12, v5);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v15);
        v13 = result;
        v10 = v13 / v16;
        v14 = v13 % v16;
        if (v14 == null) goto L_00ac;
        v10 = v10 + 1;
        if (v9 == null) goto L_00b6;
        if (v10 >= v11) goto L_00b6;
        v10 = 2;
        v11 = v2.isOverflowButton; // boolean
        if (v11 != null) goto L_00c4;
        if (v9 == null) goto L_00c4;
        v7 = 1;
        v2.expandable = v7; // boolean
        v2.cellsUsed = v10; // int
        v8 = v10 * v16;
        v11 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v11);
        v11 = result;
        android.view.View.measure(v15, v11, v5);
        return v10;
    }

    private void onMeasureExactFormat(int p0, int p1) {
        v40 = this;
        v41 = p0;
        v42 = p1;
        v0 = v40;
        result = android.view.View$MeasureSpec.getMode(v42); // int
        v1 = result;
        result = android.view.View$MeasureSpec.getSize(v41); // int
        v2 = result;
        result = android.view.View$MeasureSpec.getSize(v42); // int
        v3 = result;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingLeft(v40); // int
        v4 = result;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingRight(v40); // int
        v5 = result;
        v4 += v5;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingTop(v40); // int
        v5 = result;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingBottom(v40); // int
        v6 = result;
        v5 += v6;
        v6 = -2;
        v7 = v42;
        // static: androidx.appcompat.widget.ActionMenuView.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.ActionMenuView.getChildMeasureSpec(v7, v5, v6);
        v6 = result;
        v2 -= v4;
        v8 = v0.mMinCellSize; // int
        v9 = v2 / v8;
        v10 = v2 % v8;
        v11 = 0;
        if (v9 != null) goto L_0076;
        androidx.appcompat.widget.ActionMenuView.setMeasuredDimension(v0, v2, v11);
        return;
        v12 = v10 / v9;
        v8 += v12;
        v12 = v9;
        v13 = 0;
        v14 = 0;
        v15 = 0;
        v16 = 0;
        v17 = 0;
        v18 = 0L;
        result = androidx.appcompat.widget.ActionMenuView.getChildCount(v40); // int
        v11 = result;
        v21 = 0;
        v38 = v16;
        v16 = v3;
        v3 = v38;
        v39 = v21;
        v21 = v4;
        v4 = v39;
        if (v4 >= v11) goto L_01d8;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v4);
        v7 = result;
        v23 = v9;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v9 = result;
        v24 = v10;
        v10 = 8;
        if (v9 != v10) goto L_00dc;
        goto L_01c4;
        v9 = (v7 instanceof androidx.appcompat.view.menu.ActionMenuItemView) ? 1 : 0;
        v3 = v3 + 1;
        if (v9 == null) goto L_00fa;
        v10 = v0.mGeneratedItemPadding; // int
        v25 = v3;
        v3 = 0;
        android.view.View.setPadding(v7, v10, v3, v10, v3);
        goto L_0100;
        v25 = v3;
        v3 = 0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v10 = result;
        v10 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v10.expanded = v3; // boolean
        v10.extraPixels = v3; // int
        v10.cellsUsed = v3; // int
        v10.expandable = v3; // boolean
        v10.leftMargin = v3; // int
        v10.rightMargin = v3; // int
        if (v9 == null) goto L_013e;
        v3 = v7;
        v3 = (androidx.appcompat.view.menu.ActionMenuItemView) v0;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.hasText -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.hasText(v3);
        v3 = result;
        if (v3 == null) goto L_013e;
        v3 = 1;
        goto L_0140;
        v3 = 0;
        v10.preventEdgeOffset = v3; // boolean
        v3 = v10.isOverflowButton; // boolean
        if (v3 == null) goto L_0150;
        v3 = 1;
        goto L_0152;
        v3 = v12;
        v26 = v9;
        // static: androidx.appcompat.widget.ActionMenuView.measureChildForCells -> int
        result = androidx.appcompat.widget.ActionMenuView.measureChildForCells(v7, v8, v3, v6, v5);
        v9 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v14, v9);
        v14 = result;
        v27 = v3;
        v3 = v10.expandable; // boolean
        if (v3 == null) goto L_0176;
        v15 = v15 + 1;
        v3 = v10.isOverflowButton; // boolean
        if (v3 == null) goto L_0182;
        v17 = 1;
        v12 -= v9;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v13, v3);
        v3 = result;
        v13 = 1;
        if (v9 != v13) goto L_01b6;
        v13 <<= v4;
        v28 = v9;
        v22 = v10;
        v9 = (long) v13;
        v9 = v18 | v9;
        v13 = v3;
        v2 = v1;
        v3 = v25;
        goto L_01c4;
        v28 = v9;
        v22 = v10;
        v13 = v3;
        v3 = v25;
        v4 = v4 + 1;
        v7 = v42;
        v9 = v23;
        v10 = v24;
        goto L_00b4;
        v23 = v9;
        v24 = v10;
        v4 = 2;
        if (v17 == null) goto L_01ee;
        if (v3 != v4) goto L_01ee;
        v7 = 1;
        goto L_01f0;
        v7 = 0;
        v9 = 0;
        v25 = 1L;
        v27 = 0L;
        if (v15 <= 0) goto L_035c;
        if (v12 <= 0) goto L_035c;
        v10 = 2147483647;
        v29 = 0L;
        v31 = 0;
        v32 = 0;
        v4 = v31;
        v38 = v32;
        v32 = v5;
        v5 = v38;
        if (v5 >= v11) goto L_0288;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v5);
        v33 = result;
        result = android.view.View.getLayoutParams(v33); // android.view.ViewGroup$LayoutParams
        v34 = result;
        v35 = v9;
        v9 = v34;
        v9 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v34 = v15;
        v15 = v9.expandable; // boolean
        if (v15 != null) goto L_0252;
        goto L_027a;
        v15 = v9.cellsUsed; // int
        if (v15 >= v10) goto L_0266;
        v10 = v9.cellsUsed; // int
        v29 = v25 << v5;
        v4 = 1;
        goto L_027a;
        v15 = v9.cellsUsed; // int
        if (v15 != v10) goto L_027a;
        v36 = v25 << v5;
        v29 = v29 | v36;
        v4 = v4 + 1;
        v5 = v5 + 1;
        v15 = v34;
        v9 = v35;
        goto L_0224;
        v35 = v9;
        v34 = v15;
        v18 = v18 | v29;
        if (v4 <= v12) goto L_02a4;
        v36 = v1;
        v37 = v2;
        goto L_0370;
        v10 = v10 + 1;
        v5 = 0;
        if (v5 >= v11) goto L_0340;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v5);
        v9 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v15 = result;
        v15 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v33 = v4;
        v22 = 1;
        v4 = v22 << v5;
        v36 = v1;
        v37 = v2;
        v1 = (long) v4;
        v1 = v29 & v1;
        v4 = cmp-long(v1, v27);
        if (v4 != null) goto L_02f8;
        v1 = v15.cellsUsed; // int
        if (v1 != v10) goto L_032e;
        v1 = v22 << v5;
        v1 = (long) v1;
        v18 = v18 | v1;
        goto L_032e;
        if (v7 == null) goto L_031a;
        v1 = v15.preventEdgeOffset; // boolean
        if (v1 == null) goto L_031a;
        v1 = 1;
        if (v12 != v1) goto L_031a;
        v1 = v0.mGeneratedItemPadding; // int
        v2 = v1 + v8;
        v4 = 0;
        android.view.View.setPadding(v9, v2, v4, v1, v4);
        v1 = v15.cellsUsed; // int
        v2 = 1;
        v1 += v2;
        v15.cellsUsed = v1; // int
        v15.expanded = v2; // boolean
        v12 = v12 + -1;
        v5 = v5 + 1;
        v4 = v33;
        v1 = v36;
        v2 = v37;
        goto L_02aa;
        v36 = v1;
        v37 = v2;
        v33 = v4;
        v9 = 1;
        v5 = v32;
        v15 = v34;
        v4 = 2;
        goto L_01f2;
        v36 = v1;
        v37 = v2;
        v32 = v5;
        v35 = v9;
        v34 = v15;
        if (v17 != null) goto L_037e;
        v1 = 1;
        if (v3 != v1) goto L_037e;
        v1 = 1;
        goto L_0380;
        v1 = 0;
        if (v12 <= 0) goto L_0510;
        v2 = cmp-long(v18, v27);
        if (v2 == null) goto L_0510;
        v2 = v3 + -1;
        if (v12 < v2) goto L_03a6;
        if (v1 != null) goto L_03a6;
        v2 = 1;
        if (v14 <= v2) goto L_03a0;
        goto L_03a6;
        v10 = v1;
        goto L_0512;
        result = java.lang.Long.bitCount(v18, v19); // int
        v2 = result;
        v2 = (float) v2;
        if (v1 != null) goto L_0422;
        v4 = v18 & v25;
        v9 = 0.5f; // 0x3f000000
        v10 = cmp-long(v4, v27);
        if (v10 == null) goto L_03e6;
        v4 = 0;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v4);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v5 = result;
        v5 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v10 = v5.preventEdgeOffset; // boolean
        if (v10 != null) goto L_03e8;
        v2 -= v9;
        goto L_03e8;
        v4 = 0;
        v5 = v11 + -1;
        v10 = 1;
        v5 = v10 << v5;
        v4 = (long) v5;
        v4 = v18 & v4;
        v10 = cmp-long(v4, v27);
        if (v10 == null) goto L_0422;
        v4 = v11 + -1;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v4);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v4 = result;
        v4 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v5 = v4.preventEdgeOffset; // boolean
        if (v5 != null) goto L_0422;
        v2 -= v9;
        v4 = 0;
        v4 = cmpl-float(v2, v4);
        if (v4 <= 0) goto L_043c;
        v4 = v12 * v8;
        v4 = (float) v4;
        v4 /= v2;
        v4 = (int) v4;
        v20 = v4;
        goto L_0440;
        v20 = 0;
        v4 = v20;
        v5 = 0;
        v9 = v35;
        if (v5 >= v11) goto L_0506;
        v10 = 1;
        v15 = v10 << v5;
        v10 = v1;
        v20 = v2;
        v1 = (long) v15;
        v1 = v18 & v1;
        v15 = cmp-long(v1, v27);
        if (v15 != null) goto L_046e;
        v25 = 2;
        goto L_04fa;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v5);
        v1 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v2 = result;
        v2 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v15 = (v1 instanceof androidx.appcompat.view.menu.ActionMenuItemView) ? 1 : 0;
        if (v15 == null) goto L_04b6;
        v2.extraPixels = v4; // int
        v15 = 1;
        v2.expanded = v15; // boolean
        if (v5 != null) goto L_04ae;
        v15 = v2.preventEdgeOffset; // boolean
        if (v15 != null) goto L_04ae;
        v15 = -v4;
        v25 = 2;
        v15 = v15 / 2;
        v2.leftMargin = v15; // int
        v9 = 1;
        v25 = 2;
        goto L_04fa;
        v15 = v2.isOverflowButton; // boolean
        if (v15 == null) goto L_04da;
        v2.extraPixels = v4; // int
        v15 = 1;
        v2.expanded = v15; // boolean
        v15 = -v4;
        v25 = 2;
        v15 = v15 / 2;
        v2.rightMargin = v15; // int
        v9 = 1;
        goto L_04fa;
        v25 = 2;
        if (v5 == null) goto L_04ea;
        v15 = v4 / 2;
        v2.leftMargin = v15; // int
        v15 = v11 + -1;
        if (v5 == v15) goto L_04fa;
        v15 = v4 / 2;
        v2.rightMargin = v15; // int
        v5 = v5 + 1;
        v1 = v10;
        v2 = v20;
        goto L_044a;
        v10 = v1;
        v20 = v2;
        v12 = 0;
        goto L_0516;
        v10 = v1;
        v9 = v35;
        if (v9 == null) goto L_0576;
        v2 = 0;
        if (v2 >= v11) goto L_0570;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v2);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v15 = v5.expanded; // boolean
        if (v15 != null) goto L_0542;
        v22 = v3;
        goto L_0566;
        v15 = v5.cellsUsed; // int
        v15 = v15 * v8;
        v1 = v5.extraPixels; // int
        v15 += v1;
        v22 = v3;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v15, v1);
        v3 = result;
        android.view.View.measure(v4, v3, v6);
        v2 = v2 + 1;
        v3 = v22;
        goto L_051c;
        v22 = v3;
        goto L_057a;
        v22 = v3;
        v1 = v36;
        v2 = 2.0f; // 0x40000000
        if (v1 == v2) goto L_058a;
        v3 = v13;
        goto L_058e;
        v3 = v16;
        v2 = v37;
        androidx.appcompat.widget.ActionMenuView.setMeasuredDimension(v0, v2, v3);
        return;
    }

    protected void ActionMenuView(androidx.documentfile.provider.DocumentFile p0, java.io.File p1) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_0018;
        v0 = (v2 instanceof androidx.appcompat.widget.ActionMenuView$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public boolean canRead() {
        v1 = this;
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0012;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus(v0);
        return;
    }

    public boolean canWrite() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    protected androidx.documentfile.provider.DocumentFile createDirectory(java.lang.String p0) {
        v1 = this;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected androidx.documentfile.provider.DocumentFile createFile(java.lang.String p0, java.lang.String p1) {
        v2 = this;
        v0 = new androidx.appcompat.widget.ActionMenuView$LayoutParams();
        v1 = -2;
        v0 = /* new androidx.appcompat.widget.ActionMenuView$LayoutParams(v1, v1); */ androidx.appcompat.widget.ActionMenuView$LayoutParams.<init>(v0, v1, v1);
        v1 = 16;
        v0.gravity = v1; // int
        return v0;
    }

    protected boolean delete() {
        v1 = this;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    public boolean deleteContents(java.io.File p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected boolean exists() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public java.lang.String getName() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.appcompat.widget.ActionMenuView$LayoutParams();
        // virtual: androidx.appcompat.widget.ActionMenuView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionMenuView.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.ActionMenuView$LayoutParams(v1, v3); */ androidx.appcompat.widget.ActionMenuView$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected java.lang.String getType() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0042;
        v0 = (v3 instanceof androidx.appcompat.widget.ActionMenuView$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0026;
        v0 = new androidx.appcompat.widget.ActionMenuView$LayoutParams();
        v1 = v3;
        v1 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v0 = /* new androidx.appcompat.widget.ActionMenuView$LayoutParams(v1); */ androidx.appcompat.widget.ActionMenuView$LayoutParams.<init>(v0, v1);
        goto L_0030;
        v0 = new androidx.appcompat.widget.ActionMenuView$LayoutParams();
        v0 = /* new androidx.appcompat.widget.ActionMenuView$LayoutParams(v3); */ androidx.appcompat.widget.ActionMenuView$LayoutParams.<init>(v0, v3);
        v1 = v0.gravity; // int
        if (v1 > 0) goto L_0040;
        v1 = 16;
        v0.gravity = v1; // int
        return v0;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams(v2);
        v0 = result;
        return v0;
    }

    public java.lang.String getTypeForName(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected android.net.Uri getUri() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public boolean isDirectory() {
        v2 = this;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateDefaultLayoutParams(v2);
        v0 = result;
        v1 = 1;
        v0.isOverflowButton = v1; // boolean
        return v0;
    }

    public androidx.documentfile.provider.DocumentFile createFile(java.lang.String p0, java.lang.String p1) {
        v4 = this;
        v0 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 != null) goto L_0082;
        // virtual: androidx.appcompat.widget.ActionMenuView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionMenuView.getContext(v4);
        v0 = result;
        v1 = new androidx.appcompat.view.menu.MenuBuilder();
        v1 = /* new androidx.appcompat.view.menu.MenuBuilder(v0); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v1, v0);
        v4.mMenu = v1; // androidx.appcompat.view.menu.MenuBuilder
        v2 = new androidx.appcompat.widget.ActionMenuView$MenuBuilderCallback();
        v2 = /* new androidx.appcompat.widget.ActionMenuView$MenuBuilderCallback(v4); */ androidx.appcompat.widget.ActionMenuView$MenuBuilderCallback.<init>(v2, v4);
        androidx.appcompat.view.menu.MenuBuilder.setCallback(v1, v2);
        v1 = new androidx.appcompat.widget.ActionMenuPresenter();
        v1 = /* new androidx.appcompat.widget.ActionMenuPresenter(v0); */ androidx.appcompat.widget.ActionMenuPresenter.<init>(v1, v0);
        v4.mPresenter = v1; // androidx.appcompat.widget.ActionMenuPresenter
        v2 = 1;
        androidx.appcompat.widget.ActionMenuPresenter.setReserveOverflow(v1, v2);
        v1 = v4.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        v2 = v4.mActionMenuPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v2 == null) goto L_0056;
        goto L_0060;
        v2 = new androidx.appcompat.widget.ActionMenuView$ActionMenuPresenterCallback();
        v2 = /* new androidx.appcompat.widget.ActionMenuView$ActionMenuPresenterCallback(); */ androidx.appcompat.widget.ActionMenuView$ActionMenuPresenterCallback.<init>(v2);
        androidx.appcompat.widget.ActionMenuPresenter.setCallback(v1, v2);
        v1 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = v4.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        v3 = v4.mPopupContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v1, v2, v3);
        v1 = v4.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.widget.ActionMenuPresenter.setMenuView(v1, v4);
        v0 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public boolean delete() {
        v1 = this;
        // virtual: androidx.appcompat.widget.ActionMenuView.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.ActionMenuView.getMenu(v1);
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.getOverflowIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.ActionMenuPresenter.getOverflowIcon(v0);
        v0 = result;
        return v0;
    }

    public boolean isFile() {
        v1 = this;
        v0 = v1.mPopupTheme; // int
        return v0;
    }

    public long length() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    protected androidx.documentfile.provider.DocumentFile[] listFiles() {
        v4 = this;
        v5 = v10;
        if (v5 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v5 + -1;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v4, v0);
        v0 = result;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v4, v5);
        v1 = result;
        v2 = 0;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildCount -> int
        result = androidx.appcompat.widget.ActionMenuView.getChildCount(v4);
        v3 = result;
        if (v5 >= v3) goto L_004a;
        v3 = (v0 instanceof androidx.appcompat.widget.ActionMenuView$ActionMenuChildView) ? 1 : 0;
        if (v3 == null) goto L_004a;
        v3 = v0;
        v3 = (androidx.appcompat.widget.ActionMenuView$ActionMenuChildView) v0;
        // interface: androidx.appcompat.widget.ActionMenuView$ActionMenuChildView.needsDividerAfter -> boolean
        result = androidx.appcompat.widget.ActionMenuView$ActionMenuChildView.needsDividerAfter(v3);
        v3 = result;
        v2 |= v3;
        if (v5 <= 0) goto L_0066;
        v3 = (v1 instanceof androidx.appcompat.widget.ActionMenuView$ActionMenuChildView) ? 1 : 0;
        if (v3 == null) goto L_0066;
        v3 = v1;
        v3 = (androidx.appcompat.widget.ActionMenuView$ActionMenuChildView) v0;
        // interface: androidx.appcompat.widget.ActionMenuView$ActionMenuChildView.needsDividerBefore -> boolean
        result = androidx.appcompat.widget.ActionMenuView$ActionMenuChildView.needsDividerBefore(v3);
        v3 = result;
        v2 |= v3;
        return v2;
    }

    public boolean renameTo(java.lang.String p0) {
        v1 = this;
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void ActionMenuView(androidx.documentfile.provider.DocumentFile p0, android.content.Context p1, android.net.Uri p2) {
        v0 = this;
        v1 = p0;
        v0.mMenu = v1; // androidx.appcompat.view.menu.MenuBuilder
        return;
    }

    public boolean canRead() {
        v2 = this;
        v3 = v8;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v0, v3, v1);
        v0 = result;
        return v0;
    }

    public boolean canWrite() {
        v1 = this;
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowPending(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void closeQuietly(java.lang.AutoCloseable p0) {
        v1 = this;
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public androidx.documentfile.provider.DocumentFile createDirectory(java.lang.String p0) {
        v1 = this;
        v0 = v1.mReserveOverflow; // boolean
        return v0;
    }

    public androidx.documentfile.provider.DocumentFile createFile(java.lang.String p0, java.lang.String p1) {
        v2 = this;
        v3 = p0;
        androidx.appcompat.widget.LinearLayoutCompat.onConfigurationChanged(v2, v3);
        v0 = v2.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0042;
        v1 = 0;
        androidx.appcompat.widget.ActionMenuPresenter.updateMenuView(v0, v1);
        v0 = v2.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing(v0);
        v0 = result;
        if (v0 == null) goto L_0042;
        v0 = v2.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu(v0);
        v0 = v2.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu(v0);
        return;
    }

    public boolean delete() {
        v0 = this;
        androidx.appcompat.widget.LinearLayoutCompat.onDetachedFromWindow(v0);
        androidx.appcompat.widget.ActionMenuView.dismissPopupMenus(v0);
        return;
    }

    protected boolean exists() {
        v21 = this;
        v22 = v31;
        v23 = v32;
        v24 = v33;
        v25 = v34;
        v26 = v35;
        v0 = v21;
        v1 = v0.mFormatItems; // boolean
        if (v1 != null) goto L_002c;
        androidx.appcompat.widget.LinearLayoutCompat.onLayout(v21, v22, v23, v24, v25, v26);
        return;
        result = androidx.appcompat.widget.ActionMenuView.getChildCount(v21); // int
        v1 = result;
        v2 = v26 - v24;
        v2 = v2 / 2;
        result = androidx.appcompat.widget.ActionMenuView.getDividerWidth(v21); // int
        v3 = result;
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v7 = v25 - v23;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingRight(v21); // int
        v8 = result;
        v7 -= v8;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingLeft(v21); // int
        v8 = result;
        v7 -= v8;
        v8 = 0;
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v21); // boolean
        v9 = result;
        v10 = 0;
        v11 = 8;
        if (v10 >= v1) goto L_015e;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v10);
        v12 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v12);
        v13 = result;
        if (v13 != v11) goto L_0094;
        v16 = v2;
        v17 = v9;
        goto L_0150;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v11 = result;
        v11 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v13 = v11.isOverflowButton; // boolean
        if (v13 == null) goto L_011e;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v4 = result;
        // virtual: androidx.appcompat.widget.ActionMenuView.hasSupportDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.ActionMenuView.hasSupportDividerBeforeChildAt(v0, v10);
        v13 = result;
        if (v13 == null) goto L_00be;
        v4 += v3;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v13 = result;
        if (v9 == null) goto L_00de;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingLeft(v21); // int
        v14 = result;
        v15 = v11.leftMargin; // int
        v14 += v15;
        v15 = v14 + v4;
        goto L_00fc;
        result = androidx.appcompat.widget.ActionMenuView.getWidth(v21); // int
        v14 = result;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingRight(v21); // int
        v15 = result;
        v14 -= v15;
        v15 = v11.rightMargin; // int
        v15 = v14 - v15;
        v14 = v15 - v4;
        v16 = v13 / 2;
        v17 = v9;
        v9 = v2 - v16;
        v16 = v2;
        v2 = v9 + v13;
        android.view.View.layout(v12, v14, v9, v15, v2);
        v7 -= v4;
        v2 = 1;
        v8 = v2;
        goto L_0150;
        v16 = v2;
        v17 = v9;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v2 = result;
        v9 = v11.leftMargin; // int
        v2 += v9;
        v9 = v11.rightMargin; // int
        v2 += v9;
        v5 += v2;
        v7 -= v2;
        // virtual: androidx.appcompat.widget.ActionMenuView.hasSupportDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.ActionMenuView.hasSupportDividerBeforeChildAt(v0, v10);
        v9 = result;
        if (v9 == null) goto L_014c;
        v5 += v3;
        v6 = v6 + 1;
        v10 = v10 + 1;
        v2 = v16;
        v9 = v17;
        goto L_006e;
        v16 = v2;
        v17 = v9;
        v2 = 0;
        v9 = 1;
        if (v1 != v9) goto L_01b2;
        if (v8 != null) goto L_01b2;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v2);
        v2 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v2);
        v9 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v2);
        v10 = result;
        v11 = v25 - v23;
        v11 = v11 / 2;
        v12 = v9 / 2;
        v12 = v11 - v12;
        v13 = v10 / 2;
        v13 = v16 - v13;
        v14 = v12 + v9;
        v15 = v13 + v10;
        android.view.View.layout(v2, v12, v13, v14, v15);
        return;
        v9 = v8 ^ 1;
        v9 = v6 - v9;
        if (v9 <= 0) goto L_01c4;
        v10 = v7 / v9;
        goto L_01c6;
        v10 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v10);
        v2 = result;
        if (v17 == null) goto L_0280;
        result = androidx.appcompat.widget.ActionMenuView.getWidth(v21); // int
        v10 = result;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingRight(v21); // int
        v12 = result;
        v10 -= v12;
        v12 = 0;
        if (v12 >= v1) goto L_0276;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v12);
        v13 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v14 = result;
        v14 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v13);
        v15 = result;
        if (v15 == v11) goto L_025c;
        v15 = v14.isOverflowButton; // boolean
        if (v15 == null) goto L_021c;
        v19 = v3;
        v20 = v4;
        goto L_0264;
        v15 = v14.rightMargin; // int
        v10 -= v15;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v13);
        v15 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v13);
        v18 = result;
        v19 = v18 / 2;
        v11 = v16 - v19;
        v19 = v3;
        v3 = v10 - v15;
        v20 = v4;
        v4 = v11 + v18;
        android.view.View.layout(v13, v3, v11, v10, v4);
        v3 = v14.leftMargin; // int
        v3 += v15;
        v3 += v2;
        v10 -= v3;
        goto L_0264;
        v19 = v3;
        v20 = v4;
        v12 = v12 + 1;
        v3 = v19;
        v4 = v20;
        v11 = 8;
        goto L_01e6;
        v19 = v3;
        v20 = v4;
        goto L_0304;
        v19 = v3;
        v20 = v4;
        result = androidx.appcompat.widget.ActionMenuView.getPaddingLeft(v21); // int
        v3 = result;
        v4 = 0;
        if (v4 >= v1) goto L_0304;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v0, v4);
        v10 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v11 = result;
        v11 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v10);
        v12 = result;
        v13 = 8;
        if (v12 == v13) goto L_02fa;
        v12 = v11.isOverflowButton; // boolean
        if (v12 == null) goto L_02c4;
        goto L_02fa;
        v12 = v11.leftMargin; // int
        v3 += v12;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v10);
        v12 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v10);
        v14 = result;
        v15 = v14 / 2;
        v15 = v16 - v15;
        v13 = v3 + v12;
        v0 = v15 + v14;
        android.view.View.layout(v10, v3, v15, v13, v0);
        v0 = v11.rightMargin; // int
        v0 += v12;
        v0 += v2;
        v3 += v0;
        v4 = v4 + 1;
        v0 = v21;
        goto L_0292;
        return;
    }

    protected java.lang.String getName() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        v0 = v7.mFormatItems; // boolean
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v8);
        v1 = result;
        v2 = 1;
        v3 = 0;
        v4 = 2.0f; // 0x40000000
        if (v1 != v4) goto L_0028;
        v1 = 1;
        goto L_002a;
        v1 = 0;
        v7.mFormatItems = v1; // boolean
        if (v0 == v1) goto L_0036;
        v7.mFormatItemsWidth = v3; // int
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v8);
        v1 = result;
        v4 = v7.mFormatItems; // boolean
        if (v4 == null) goto L_0060;
        v4 = v7.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v4 == null) goto L_0060;
        v5 = v7.mFormatItemsWidth; // int
        if (v1 == v5) goto L_0060;
        v7.mFormatItemsWidth = v1; // int
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v4, v2);
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildCount -> int
        result = androidx.appcompat.widget.ActionMenuView.getChildCount(v7);
        v2 = result;
        v4 = v7.mFormatItems; // boolean
        if (v4 == null) goto L_007c;
        if (v2 <= 0) goto L_007c;
        androidx.appcompat.widget.ActionMenuView.onMeasureExactFormat(v7, v8, v9);
        goto L_00aa;
        v4 = 0;
        if (v4 >= v2) goto L_00a4;
        // virtual: androidx.appcompat.widget.ActionMenuView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionMenuView.getChildAt(v7, v4);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (androidx.appcompat.widget.ActionMenuView$LayoutParams) v0;
        v6.rightMargin = v3; // int
        v6.leftMargin = v3; // int
        v4 = v4 + 1;
        goto L_007e;
        androidx.appcompat.widget.LinearLayoutCompat.onMeasure(v7, v8, v9);
        return;
    }

    public android.net.Uri getUri() {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public boolean isVirtual() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.widget.ActionMenuPresenter.setExpandedActionViewsExclusive(v0, v2);
        return;
    }

    public androidx.documentfile.provider.DocumentFile[] listFiles() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v0.mActionMenuPresenterCallback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        v0.mMenuBuilderCallback = v2; // androidx.appcompat.view.menu.MenuBuilder$Callback
        return;
    }

    public boolean renameTo(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        v0.mOnMenuItemClickListener = v1; // androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener
        return;
    }

    public void ActionMenuView() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.appcompat.widget.ActionMenuView.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.ActionMenuView.getMenu(v1);
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.widget.ActionMenuPresenter.setOverflowIcon(v0, v2);
        return;
    }

    public void ActionMenuView() {
        v0 = this;
        v1 = v6;
        v0.mReserveOverflow = v1; // boolean
        return;
    }

    public void ActionMenuView() {
        v2 = this;
        v3 = v8;
        v0 = v2.mPopupTheme; // int
        if (v0 == v3) goto L_003c;
        v2.mPopupTheme = v3; // int
        if (v3 != null) goto L_0026;
        // virtual: androidx.appcompat.widget.ActionMenuView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionMenuView.getContext(v2);
        v0 = result;
        v2.mPopupContext = v0; // android.content.Context
        goto L_003c;
        v0 = new android.view.ContextThemeWrapper();
        // virtual: androidx.appcompat.widget.ActionMenuView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionMenuView.getContext(v2);
        v1 = result;
        v0 = /* new android.view.ContextThemeWrapper(v1, v3); */ android.view.ContextThemeWrapper.<init>(v0, v1, v3);
        v2.mPopupContext = v0; // android.content.Context
        return;
    }

    public void ActionMenuView() {
        v0 = this;
        v1 = v6;
        v0.mPresenter = v1; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.widget.ActionMenuPresenter.setMenuView(v1, v0);
        return;
    }

    public void ActionMenuView() {
        v1 = this;
        v0 = v1.mPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

}
