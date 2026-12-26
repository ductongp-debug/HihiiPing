package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ButtonBarLayout;
public class ButtonBarLayout extends android.widget.LinearLayout {

    // --- Static Fields ---
    private static final int PEEK_BUTTON_DP;

    // --- Instance Fields ---
    private boolean mAllowStacking;
    private int mLastWidthSize;
    private int mMinimumHeight;

    public void ButtonBarLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new android.widget.LinearLayout(v4, v5); */ android.widget.LinearLayout.<init>(v3, v4, v5);
        v0 = -1;
        v3.mLastWidthSize = v0; // int
        v0 = 0;
        v3.mMinimumHeight = v0; // int
        v0 = androidx.appcompat.R$styleable.ButtonBarLayout; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v5, v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.ButtonBarLayout_allowStacking; // static int
        v2 = 1;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        v3.mAllowStacking = v1; // boolean
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    private int getNextVisibleChildIndex(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v4;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getChildCount -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getChildCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_0032;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ButtonBarLayout.getChildAt(v3, v0);
        v2 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v2 = result;
        if (v2 != null) goto L_002c;
        return v0;
        v0 = v0 + 1;
        goto L_0012;
        v0 = -1;
        return v0;
    }

    private boolean isStacked() {
        v2 = this;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getOrientation -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getOrientation(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0014;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    private void setStacked(boolean p0) {
        v4 = this;
        v5 = p0;
        androidx.appcompat.widget.ButtonBarLayout.setOrientation(v4, v5);
        if (v5 == null) goto L_0016;
        v0 = 5;
        goto L_001a;
        v0 = 80;
        androidx.appcompat.widget.ButtonBarLayout.setGravity(v4, v0);
        v0 = androidx.appcompat.R$id.spacer; // static int
        // virtual: androidx.appcompat.widget.ButtonBarLayout.findViewById -> android.view.View
        result = androidx.appcompat.widget.ButtonBarLayout.findViewById(v4, v0);
        v0 = result;
        if (v0 == null) goto L_0042;
        if (v5 == null) goto L_003a;
        v1 = 8;
        goto L_003c;
        v1 = 4;
        android.view.View.setVisibility(v0, v1);
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getChildCount -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getChildCount(v4);
        v1 = result;
        v2 = v1 + -2;
        if (v2 < 0) goto L_0066;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ButtonBarLayout.getChildAt(v4, v2);
        v3 = result;
        androidx.appcompat.widget.ButtonBarLayout.bringChildToFront(v4, v3);
        v2 = v2 + -1;
        goto L_004e;
        return;
    }

    public void considerNotify(androidx.lifecycle.LiveData$ObserverWrapper p0) {
        v2 = this;
        v0 = v2.mMinimumHeight; // int
        // super: android.widget.LinearLayout.getMinimumHeight -> int
        result = android.widget.LinearLayout.getMinimumHeight(v2);
        v1 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        return v0;
    }

    protected void observeForever(androidx.lifecycle.Observer p0) {
        v11 = this;
        v12 = p0;
        v13 = v19;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v12);
        v0 = result;
        v1 = v11.mAllowStacking; // boolean
        v2 = 0;
        if (v1 == null) goto L_003c;
        v1 = v11.mLastWidthSize; // int
        if (v0 <= v1) goto L_0038;
        // direct: androidx.appcompat.widget.ButtonBarLayout.isStacked -> boolean
        result = androidx.appcompat.widget.ButtonBarLayout.isStacked(v11);
        v1 = result;
        if (v1 == null) goto L_0038;
        androidx.appcompat.widget.ButtonBarLayout.setStacked(v11, v2);
        v11.mLastWidthSize = v0; // int
        v1 = 0;
        // direct: androidx.appcompat.widget.ButtonBarLayout.isStacked -> boolean
        result = androidx.appcompat.widget.ButtonBarLayout.isStacked(v11);
        v3 = result;
        if (v3 != null) goto L_006a;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v12);
        v3 = result;
        v4 = 2.0f; // 0x40000000
        if (v3 != v4) goto L_006a;
        v3 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v3);
        v3 = result;
        v1 = 1;
        goto L_006c;
        v3 = v12;
        android.widget.LinearLayout.onMeasure(v11, v3, v13);
        v4 = v11.mAllowStacking; // boolean
        if (v4 == null) goto L_00b0;
        // direct: androidx.appcompat.widget.ButtonBarLayout.isStacked -> boolean
        result = androidx.appcompat.widget.ButtonBarLayout.isStacked(v11);
        v4 = result;
        if (v4 != null) goto L_00b0;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getMeasuredWidthAndState -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getMeasuredWidthAndState(v11);
        v4 = result;
        v5 = -1.7014118346046923e+38f; // 0xff000000
        v5 &= v4;
        v6 = 2.350988701644575e-38f; // 0x01000000
        v7 = 1;
        if (v5 != v6) goto L_00a2;
        v6 = 1;
        goto L_00a4;
        v6 = 0;
        if (v6 == null) goto L_00b0;
        androidx.appcompat.widget.ButtonBarLayout.setStacked(v11, v7);
        v1 = 1;
        if (v1 == null) goto L_00ba;
        android.widget.LinearLayout.onMeasure(v11, v12, v13);
        v4 = 0;
        // direct: androidx.appcompat.widget.ButtonBarLayout.getNextVisibleChildIndex -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getNextVisibleChildIndex(v11, v2);
        v2 = result;
        if (v2 < 0) goto L_0156;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ButtonBarLayout.getChildAt(v11, v2);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (android.widget.LinearLayout$LayoutParams) v0;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getPaddingTop -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getPaddingTop(v11);
        v7 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v5);
        v8 = result;
        v7 += v8;
        v8 = v6.topMargin; // int
        v7 += v8;
        v8 = v6.bottomMargin; // int
        v7 += v8;
        v4 += v7;
        // direct: androidx.appcompat.widget.ButtonBarLayout.isStacked -> boolean
        result = androidx.appcompat.widget.ButtonBarLayout.isStacked(v11);
        v7 = result;
        if (v7 == null) goto L_014c;
        v7 = v2 + 1;
        // direct: androidx.appcompat.widget.ButtonBarLayout.getNextVisibleChildIndex -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getNextVisibleChildIndex(v11, v7);
        v7 = result;
        if (v7 < 0) goto L_014a;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ButtonBarLayout.getChildAt(v11, v7);
        v8 = result;
        // virtual: android.view.View.getPaddingTop -> int
        result = android.view.View.getPaddingTop(v8);
        v8 = result;
        v9 = 16.0f; // 0x41800000
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getResources -> android.content.res.Resources
        result = androidx.appcompat.widget.ButtonBarLayout.getResources(v11);
        v10 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v10);
        v10 = result;
        v10 = v10.density; // float
        v10 = v10 * v9;
        v9 = (int) v10;
        v8 += v9;
        v4 += v8;
        goto L_0156;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getPaddingBottom -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getPaddingBottom(v11);
        v7 = result;
        v4 += v7;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v11);
        v5 = result;
        if (v5 == v4) goto L_0168;
        androidx.appcompat.widget.ButtonBarLayout.setMinimumHeight(v11, v4);
        return;
    }

    public void onInactive() {
        v2 = this;
        v3 = v8;
        v0 = v2.mAllowStacking; // boolean
        if (v0 == v3) goto L_0034;
        v2.mAllowStacking = v3; // boolean
        if (v3 != null) goto L_002e;
        // virtual: androidx.appcompat.widget.ButtonBarLayout.getOrientation -> int
        result = androidx.appcompat.widget.ButtonBarLayout.getOrientation(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_002e;
        v0 = 0;
        androidx.appcompat.widget.ButtonBarLayout.setStacked(v2, v0);
        androidx.appcompat.widget.ButtonBarLayout.requestLayout(v2);
        return;
    }

}
