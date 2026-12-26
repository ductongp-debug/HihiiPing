package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AlertDialogLayout;
public class AlertDialogLayout extends androidx.appcompat.widget.LinearLayoutCompat {


    public void AlertDialogLayout(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat(v1); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v0, v1);
        return;
    }

    public void AlertDialogLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat(v1, v2); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v0, v1, v2);
        return;
    }

    private void forceUniformWidth(int p0, int p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.getMeasuredWidth -> int
        result = androidx.appcompat.widget.AlertDialogLayout.getMeasuredWidth(v11);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v1);
        v0 = result;
        v1 = 0;
        if (v1 >= v12) goto L_0084;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.AlertDialogLayout.getChildAt(v11, v1);
        v8 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v2 = result;
        v3 = 8;
        if (v2 == v3) goto L_007e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v2 = result;
        v9 = v2;
        v9 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v2 = v9.width; // int
        v3 = -1;
        if (v2 != v3) goto L_007e;
        v10 = v9.height; // int
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v8);
        v2 = result;
        v9.height = v2; // int
        v5 = 0;
        v7 = 0;
        v2 = v11;
        v3 = v8;
        v4 = v0;
        v6 = v13;
        androidx.appcompat.widget.AlertDialogLayout.measureChildWithMargins(v2, v3, v4, v5, v6, v7);
        v9.height = v10; // int
        v1 = v1 + 1;
        goto L_0024;
        return;
    }

    private static int resolveMinimumHeight(android.view.View p0) {
        v5 = p0;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v5);
        v0 = result;
        if (v0 <= 0) goto L_0012;
        return v0;
        v1 = (v5 instanceof android.view.ViewGroup) ? 1 : 0;
        v2 = 0;
        if (v1 == null) goto L_0042;
        v1 = v5;
        v1 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v1);
        v3 = result;
        v4 = 1;
        if (v3 != v4) goto L_0042;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v2);
        v2 = result;
        // static: androidx.appcompat.widget.AlertDialogLayout.resolveMinimumHeight -> int
        result = androidx.appcompat.widget.AlertDialogLayout.resolveMinimumHeight(v2);
        v2 = result;
        return v2;
        return v2;
    }

    private void setChildFrame(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = v4 + v6;
        v1 = v5 + v7;
        android.view.View.layout(v3, v4, v5, v0, v1);
        return;
    }

    private boolean tryOnMeasure(int p0, int p1) {
        v24 = this;
        v25 = p0;
        v26 = p1;
        v0 = v24;
        v1 = v25;
        v2 = v26;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        result = androidx.appcompat.widget.AlertDialogLayout.getChildCount(v24); // int
        v6 = result;
        v7 = 0;
        v8 = 8;
        v9 = 0;
        if (v7 >= v6) goto L_008a;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.AlertDialogLayout.getChildAt(v0, v7);
        v10 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v10);
        v11 = result;
        if (v11 != v8) goto L_0048;
        goto L_0084;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v10);
        v8 = result;
        v11 = androidx.appcompat.R$id.topPanel; // static int
        if (v8 != v11) goto L_005c;
        v3 = v10;
        goto L_0084;
        v11 = androidx.appcompat.R$id.buttonPanel; // static int
        if (v8 != v11) goto L_0068;
        v4 = v10;
        goto L_0084;
        v11 = androidx.appcompat.R$id.contentPanel; // static int
        if (v8 == v11) goto L_007c;
        v11 = androidx.appcompat.R$id.customPanel; // static int
        if (v8 != v11) goto L_007a;
        goto L_007c;
        return v9;
        if (v5 == null) goto L_0082;
        return v9;
        v5 = v10;
        v7 = v7 + 1;
        goto L_0028;
        result = android.view.View$MeasureSpec.getMode(v26); // int
        v7 = result;
        result = android.view.View$MeasureSpec.getSize(v26); // int
        v10 = result;
        result = android.view.View$MeasureSpec.getMode(v25); // int
        v11 = result;
        v12 = 0;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingTop(v24); // int
        v13 = result;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingBottom(v24); // int
        v14 = result;
        v13 += v14;
        if (v3 == null) goto L_00da;
        android.view.View.measure(v3, v1, v9);
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v3);
        v14 = result;
        v13 += v14;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v3);
        v14 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v14);
        v12 = result;
        v14 = 0;
        v15 = 0;
        if (v4 == null) goto L_010e;
        android.view.View.measure(v4, v1, v9);
        // static: androidx.appcompat.widget.AlertDialogLayout.resolveMinimumHeight -> int
        result = androidx.appcompat.widget.AlertDialogLayout.resolveMinimumHeight(v4);
        v14 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v4);
        v16 = result;
        v15 = v16 - v14;
        v13 += v14;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v4);
        v8 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v8);
        v12 = result;
        v8 = 0;
        if (v5 == null) goto L_0164;
        if (v7 != null) goto L_012a;
        v17 = 0;
        v23 = v17;
        v17 = v3;
        v3 = v23;
        goto L_0142;
        v17 = v3;
        v3 = v10 - v13;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v3);
        v3 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v7);
        v3 = result;
        android.view.View.measure(v5, v1, v3);
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v5);
        v8 = result;
        v13 += v8;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v5);
        v9 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v9);
        v12 = result;
        goto L_0168;
        v17 = v3;
        v3 = v10 - v13;
        v9 = 2.0f; // 0x40000000
        if (v4 == null) goto L_01bc;
        v13 -= v14;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v15);
        v18 = result;
        if (v18 <= 0) goto L_018a;
        v3 = v3 - v18;
        v14 = v14 + v18;
        v19 = v3;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v14, v9);
        v3 = result;
        android.view.View.measure(v4, v1, v3);
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v4);
        v20 = result;
        v13 = v13 + v20;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v4);
        v9 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v9);
        v12 = result;
        v3 = v19;
        if (v5 == null) goto L_0202;
        if (v3 <= 0) goto L_0202;
        v13 -= v8;
        v9 = v3;
        v3 -= v9;
        v8 += v9;
        v18 = v3;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v7);
        v3 = result;
        android.view.View.measure(v5, v1, v3);
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v5);
        v19 = result;
        v13 = v13 + v19;
        v19 = v3;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v5);
        v3 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v3);
        v12 = result;
        v3 = v18;
        v9 = 0;
        v18 = 0;
        v23 = v18;
        v18 = v3;
        v3 = v23;
        if (v3 >= v6) goto L_0258;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.AlertDialogLayout.getChildAt(v0, v3);
        v19 = result;
        v21 = v4;
        result = android.view.View.getVisibility(v19); // int
        v4 = result;
        v22 = v5;
        v5 = 8;
        if (v4 == v5) goto L_024a;
        result = android.view.View.getMeasuredWidth(v19); // int
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v4);
        v4 = result;
        v9 = v4;
        v3 = v3 + 1;
        v4 = v21;
        v5 = v22;
        goto L_0214;
        v21 = v4;
        v22 = v5;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingLeft(v24); // int
        v3 = result;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingRight(v24); // int
        v4 = result;
        v3 += v4;
        v9 += v3;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v9, v1, v12);
        v3 = result;
        v4 = 0;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v13, v2, v4);
        v4 = result;
        androidx.appcompat.widget.AlertDialogLayout.setMeasuredDimension(v0, v3, v4);
        v5 = 2.0f; // 0x40000000
        if (v11 == v5) goto L_029a;
        androidx.appcompat.widget.AlertDialogLayout.forceUniformWidth(v0, v6, v2);
        v5 = 1;
        return v5;
    }

    protected void setStyle(int p0, int p1) {
        v27 = this;
        v28 = p0;
        v29 = p1;
        v30 = v39;
        v31 = v40;
        v32 = v41;
        v6 = v27;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingLeft(v27); // int
        v7 = result;
        v8 = v31 - v29;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingRight(v27); // int
        v0 = result;
        v9 = v8 - v0;
        v0 = v8 - v7;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingRight(v27); // int
        v1 = result;
        v10 = v0 - v1;
        result = androidx.appcompat.widget.AlertDialogLayout.getMeasuredHeight(v27); // int
        v11 = result;
        result = androidx.appcompat.widget.AlertDialogLayout.getChildCount(v27); // int
        v12 = result;
        result = androidx.appcompat.widget.AlertDialogLayout.getGravity(v27); // int
        v13 = result;
        v14 = v13 & 112;
        v0 = 8388615;
        v15 = v13 & v0;
        switch (v14) { /* packed/sparse-switch */ }
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingTop(v27); // int
        v0 = result;
        goto L_00a4;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingTop(v27); // int
        v0 = result;
        v0 = v0 + v32;
        v0 = v0 - v30;
        v0 -= v11;
        goto L_00a4;
        result = androidx.appcompat.widget.AlertDialogLayout.getPaddingTop(v27); // int
        v0 = result;
        v1 = v32 - v30;
        v1 -= v11;
        v1 = v1 / 2;
        v0 += v1;
        result = androidx.appcompat.widget.AlertDialogLayout.getDividerDrawable(v27); // android.graphics.drawable.Drawable
        v16 = result;
        if (v16 != null) goto L_00b4;
        v1 = 0;
        goto L_00bc;
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v16); // int
        v1 = result;
        v17 = v1;
        v1 = 0;
        v5 = v1;
        if (v5 >= v12) goto L_01d2;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.AlertDialogLayout.getChildAt(v6, v5);
        v18 = result;
        if (v18 == null) goto L_01c2;
        result = android.view.View.getVisibility(v18); // int
        v1 = result;
        v2 = 8;
        if (v1 == v2) goto L_01c2;
        result = android.view.View.getMeasuredWidth(v18); // int
        v19 = result;
        result = android.view.View.getMeasuredHeight(v18); // int
        v20 = result;
        result = android.view.View.getLayoutParams(v18); // android.view.ViewGroup$LayoutParams
        v1 = result;
        v4 = v1;
        v4 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = v4.gravity; // int
        if (v1 >= 0) goto L_0112;
        v1 = v15;
        v3 = v1;
        goto L_0114;
        v3 = v1;
        result = androidx.core.view.ViewCompat.getLayoutDirection(v27); // int
        v2 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v3, v2);
        v21 = result;
        v1 = v21 & 7;
        switch (v1) { /* packed/sparse-switch */ }
        v22 = v2;
        v1 = v4.leftMargin; // int
        v1 += v7;
        v23 = v1;
        goto L_0170;
        v1 = v9 - v19;
        v22 = v2;
        v2 = v4.rightMargin; // int
        v1 -= v2;
        v23 = v1;
        goto L_0170;
        v22 = v2;
        v1 = v10 - v19;
        v1 = v1 / 2;
        v1 += v7;
        v2 = v4.leftMargin; // int
        v1 += v2;
        v2 = v4.rightMargin; // int
        v1 -= v2;
        v23 = v1;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.AlertDialogLayout.hasDividerBeforeChildAt(v6, v5);
        v1 = result;
        if (v1 == null) goto L_0180;
        v0 = v0 + v17;
        v1 = v4.topMargin; // int
        v24 = v0 + v1;
        v0 = v27;
        v1 = v18;
        v2 = v23;
        v25 = v3;
        v3 = v24;
        v6 = v4;
        v4 = v19;
        v26 = v5;
        v5 = v20;
        androidx.appcompat.widget.AlertDialogLayout.setChildFrame(v0, v1, v2, v3, v4, v5);
        v0 = v6.bottomMargin; // int
        v0 = v20 + v0;
        v24 = v24 + v0;
        v0 = v24;
        goto L_01c6;
        v26 = v5;
        v5 = v26 + 1;
        v6 = v27;
        goto L_00c4;
        return;
        v0 = v16;
        v0[v0] = v0;
        v0 = 0;
        v0 = v0;
        v0 = v1;
        v0 = v0;
        v0 = 0.0f; // 0x00000000
        v0 = result;
    }

    protected void setupDialog(android.app.Dialog p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // direct: androidx.appcompat.widget.AlertDialogLayout.tryOnMeasure -> boolean
        result = androidx.appcompat.widget.AlertDialogLayout.tryOnMeasure(v1, v2, v3);
        v0 = result;
        if (v0 != null) goto L_001e;
        androidx.appcompat.widget.LinearLayoutCompat.onMeasure(v1, v2, v3);
        return;
    }

}
