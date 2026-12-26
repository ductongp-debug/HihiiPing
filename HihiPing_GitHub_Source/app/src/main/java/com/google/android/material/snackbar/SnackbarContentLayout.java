package com.google.android.material.snackbar;

// Decompiled from: Lcom/google/android/material/snackbar/SnackbarContentLayout;
public class SnackbarContentLayout extends android.widget.LinearLayout implements com.google.android.material.snackbar.ContentViewCallback {


    // --- Instance Fields ---
    private android.widget.Button actionView;
    private int maxInlineActionWidth;
    private int maxWidth;
    private android.widget.TextView messageView;

    public void SnackbarContentLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.snackbar.SnackbarContentLayout(v2, v0); */ com.google.android.material.snackbar.SnackbarContentLayout.<init>(v1, v2, v0);
        return;
    }

    public void SnackbarContentLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new android.widget.LinearLayout(v4, v5); */ android.widget.LinearLayout.<init>(v3, v4, v5);
        v0 = com.google.android.material.R$styleable.SnackbarLayout; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v5, v0);
        v0 = result;
        v1 = com.google.android.material.R$styleable.SnackbarLayout_android_maxWidth; // static int
        v2 = -1;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v2);
        v1 = result;
        v3.maxWidth = v1; // int
        v1 = com.google.android.material.R$styleable.SnackbarLayout_maxActionInlineWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v2);
        v1 = result;
        v3.maxInlineActionWidth = v1; // int
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    private static void updateTopBottomPadding(android.view.View p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.core.view.ViewCompat.isPaddingRelative -> boolean
        result = androidx.core.view.ViewCompat.isPaddingRelative(v2);
        v0 = result;
        if (v0 == null) goto L_0034;
        // static: androidx.core.view.ViewCompat.getPaddingStart -> int
        result = androidx.core.view.ViewCompat.getPaddingStart(v2);
        v0 = result;
        // static: androidx.core.view.ViewCompat.getPaddingEnd -> int
        result = androidx.core.view.ViewCompat.getPaddingEnd(v2);
        v1 = result;
        androidx.core.view.ViewCompat.setPaddingRelative(v2, v0, v3, v1, v4);
        goto L_004a;
        // virtual: android.view.View.getPaddingLeft -> int
        result = android.view.View.getPaddingLeft(v2);
        v0 = result;
        // virtual: android.view.View.getPaddingRight -> int
        result = android.view.View.getPaddingRight(v2);
        v1 = result;
        android.view.View.setPadding(v2, v0, v3, v1, v4);
        return;
    }

    private boolean updateViewsWithinLayout(int p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = 0;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getOrientation -> int
        result = com.google.android.material.snackbar.SnackbarContentLayout.getOrientation(v2);
        v1 = result;
        if (v3 == v1) goto L_0026;
        com.google.android.material.snackbar.SnackbarContentLayout.setOrientation(v2, v3);
        v0 = 1;
        v1 = v2.messageView; // android.widget.TextView
        // virtual: android.widget.TextView.getPaddingTop -> int
        result = android.widget.TextView.getPaddingTop(v1);
        v1 = result;
        if (v1 != v4) goto L_0046;
        v1 = v2.messageView; // android.widget.TextView
        // virtual: android.widget.TextView.getPaddingBottom -> int
        result = android.widget.TextView.getPaddingBottom(v1);
        v1 = result;
        if (v1 == v5) goto L_0052;
        v1 = v2.messageView; // android.widget.TextView
        com.google.android.material.snackbar.SnackbarContentLayout.updateTopBottomPadding(v1, v4, v5);
        v0 = 1;
        return v0;
    }

    public void method_42072() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.messageView; // android.widget.TextView
        v1 = 0;
        android.widget.TextView.setAlpha(v0, v1);
        v0 = v5.messageView; // android.widget.TextView
        // virtual: android.widget.TextView.animate -> android.view.ViewPropertyAnimator
        result = android.widget.TextView.animate(v0);
        v0 = result;
        v2 = 1.0f; // 0x3f800000
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v2);
        v0 = result;
        v3 = (long) v7;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v3, v4);
        v0 = result;
        v3 = (long) v6;
        // virtual: android.view.ViewPropertyAnimator.setStartDelay -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setStartDelay(v0, v3, v4);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        v0 = v5.actionView; // android.widget.Button
        // virtual: android.widget.Button.getVisibility -> int
        result = android.widget.Button.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v5.actionView; // android.widget.Button
        android.widget.Button.setAlpha(v0, v1);
        v0 = v5.actionView; // android.widget.Button
        // virtual: android.widget.Button.animate -> android.view.ViewPropertyAnimator
        result = android.widget.Button.animate(v0);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v2);
        v0 = result;
        v1 = (long) v7;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = (long) v6;
        // virtual: android.view.ViewPropertyAnimator.setStartDelay -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setStartDelay(v0, v1, v2);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    public void method_42073() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.messageView; // android.widget.TextView
        v1 = 1.0f; // 0x3f800000
        android.widget.TextView.setAlpha(v0, v1);
        v0 = v5.messageView; // android.widget.TextView
        // virtual: android.widget.TextView.animate -> android.view.ViewPropertyAnimator
        result = android.widget.TextView.animate(v0);
        v0 = result;
        v2 = 0;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v2);
        v0 = result;
        v3 = (long) v7;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v3, v4);
        v0 = result;
        v3 = (long) v6;
        // virtual: android.view.ViewPropertyAnimator.setStartDelay -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setStartDelay(v0, v3, v4);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        v0 = v5.actionView; // android.widget.Button
        // virtual: android.widget.Button.getVisibility -> int
        result = android.widget.Button.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v5.actionView; // android.widget.Button
        android.widget.Button.setAlpha(v0, v1);
        v0 = v5.actionView; // android.widget.Button
        // virtual: android.widget.Button.animate -> android.view.ViewPropertyAnimator
        result = android.widget.Button.animate(v0);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v2);
        v0 = result;
        v1 = (long) v7;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = (long) v6;
        // virtual: android.view.ViewPropertyAnimator.setStartDelay -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setStartDelay(v0, v1, v2);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    public void method_42075() {
        v1 = this;
        v0 = v1.actionView; // android.widget.Button
        return v0;
    }

    public void method_42077() {
        v1 = this;
        v0 = v1.messageView; // android.widget.TextView
        return v0;
    }

    protected void method_42080() {
        v1 = this;
        android.widget.LinearLayout.onFinishInflate(v1);
        v0 = com.google.android.material.R$id.snackbar_text; // static int
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.findViewById -> android.view.View
        result = com.google.android.material.snackbar.SnackbarContentLayout.findViewById(v1, v0);
        v0 = result;
        v0 = (android.widget.TextView) v0;
        v1.messageView = v0; // android.widget.TextView
        v0 = com.google.android.material.R$id.snackbar_action; // static int
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.findViewById -> android.view.View
        result = com.google.android.material.snackbar.SnackbarContentLayout.findViewById(v1, v0);
        v0 = result;
        v0 = (android.widget.Button) v0;
        v1.actionView = v0; // android.widget.Button
        return;
    }

    protected void method_42081() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        android.widget.LinearLayout.onMeasure(v8, v9, v10);
        v0 = v8.maxWidth; // int
        if (v0 <= 0) goto L_003c;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getMeasuredWidth -> int
        result = com.google.android.material.snackbar.SnackbarContentLayout.getMeasuredWidth(v8);
        v0 = result;
        v1 = v8.maxWidth; // int
        if (v0 <= v1) goto L_003c;
        v0 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v0);
        v9 = result;
        android.widget.LinearLayout.onMeasure(v8, v9, v10);
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.snackbar.SnackbarContentLayout.getResources(v8);
        v0 = result;
        v1 = com.google.android.material.R$dimen.design_snackbar_padding_vertical_2lines; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v0 = result;
        // virtual: com.google.android.material.snackbar.SnackbarContentLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.snackbar.SnackbarContentLayout.getResources(v8);
        v1 = result;
        v2 = com.google.android.material.R$dimen.design_snackbar_padding_vertical; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v1, v2);
        v1 = result;
        v2 = v8.messageView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayout -> android.text.Layout
        result = android.widget.TextView.getLayout(v2);
        v2 = result;
        // virtual: android.text.Layout.getLineCount -> int
        result = android.text.Layout.getLineCount(v2);
        v2 = result;
        v3 = 0;
        v4 = 1;
        if (v2 <= v4) goto L_008a;
        v2 = 1;
        goto L_008c;
        v2 = 0;
        v5 = 0;
        if (v2 == null) goto L_00c4;
        v6 = v8.maxInlineActionWidth; // int
        if (v6 <= 0) goto L_00c4;
        v6 = v8.actionView; // android.widget.Button
        // virtual: android.widget.Button.getMeasuredWidth -> int
        result = android.widget.Button.getMeasuredWidth(v6);
        v6 = result;
        v7 = v8.maxInlineActionWidth; // int
        if (v6 <= v7) goto L_00c4;
        v3 = v0 - v1;
        // direct: com.google.android.material.snackbar.SnackbarContentLayout.updateViewsWithinLayout -> boolean
        result = com.google.android.material.snackbar.SnackbarContentLayout.updateViewsWithinLayout(v8, v4, v0, v3);
        v3 = result;
        if (v3 == null) goto L_00de;
        v5 = 1;
        goto L_00de;
        if (v2 == null) goto L_00ce;
        v4 = v0;
        goto L_00d0;
        v4 = v1;
        // direct: com.google.android.material.snackbar.SnackbarContentLayout.updateViewsWithinLayout -> boolean
        result = com.google.android.material.snackbar.SnackbarContentLayout.updateViewsWithinLayout(v8, v3, v4, v4);
        v3 = result;
        if (v3 == null) goto L_00de;
        v5 = 1;
        if (v5 == null) goto L_00e8;
        android.widget.LinearLayout.onMeasure(v8, v9, v10);
        return;
    }

}
