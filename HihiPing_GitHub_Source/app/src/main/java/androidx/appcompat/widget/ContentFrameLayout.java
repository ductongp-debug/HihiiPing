package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ContentFrameLayout;
public class ContentFrameLayout extends android.widget.FrameLayout {


    // --- Instance Fields ---
    private androidx.appcompat.widget.ContentFrameLayout$OnAttachListener mAttachListener;
    private final android.graphics.Rect mDecorPadding;
    private android.util.TypedValue mFixedHeightMajor;
    private android.util.TypedValue mFixedHeightMinor;
    private android.util.TypedValue mFixedWidthMajor;
    private android.util.TypedValue mFixedWidthMinor;
    private android.util.TypedValue mMinWidthMajor;
    private android.util.TypedValue mMinWidthMinor;

    public void ContentFrameLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ContentFrameLayout(v2, v0); */ androidx.appcompat.widget.ContentFrameLayout.<init>(v1, v2, v0);
        return;
    }

    public void ContentFrameLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ContentFrameLayout(v2, v3, v0); */ androidx.appcompat.widget.ContentFrameLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void ContentFrameLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.widget.FrameLayout(v2, v3, v4); */ android.widget.FrameLayout.<init>(v1, v2, v3, v4);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mDecorPadding = v0; // android.graphics.Rect
        return;
    }

    public void ContentFrameLayout() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.widget.ContentFrameLayout.fitSystemWindows -> boolean
        result = androidx.appcompat.widget.ContentFrameLayout.fitSystemWindows(v0, v1);
        return;
    }

    public void removeObserver(androidx.lifecycle.Observer p0) {
        v1 = this;
        v0 = v1.mFixedHeightMajor; // android.util.TypedValue
        if (v0 != null) goto L_001a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1.mFixedHeightMajor = v0; // android.util.TypedValue
        v0 = v1.mFixedHeightMajor; // android.util.TypedValue
        return v0;
    }

    public void setValue(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mFixedHeightMinor; // android.util.TypedValue
        if (v0 != null) goto L_001a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1.mFixedHeightMinor = v0; // android.util.TypedValue
        v0 = v1.mFixedHeightMinor; // android.util.TypedValue
        return v0;
    }

    public void onChanged(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mFixedWidthMajor; // android.util.TypedValue
        if (v0 != null) goto L_001a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1.mFixedWidthMajor = v0; // android.util.TypedValue
        v0 = v1.mFixedWidthMajor; // android.util.TypedValue
        return v0;
    }

    public androidx.lifecycle.Lifecycle$Event value() {
        v1 = this;
        v0 = v1.mFixedWidthMinor; // android.util.TypedValue
        if (v0 != null) goto L_001a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1.mFixedWidthMinor = v0; // android.util.TypedValue
        v0 = v1.mFixedWidthMinor; // android.util.TypedValue
        return v0;
    }

    public void onResume() {
        v1 = this;
        v0 = v1.mMinWidthMajor; // android.util.TypedValue
        if (v0 != null) goto L_001a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1.mMinWidthMajor = v0; // android.util.TypedValue
        v0 = v1.mMinWidthMajor; // android.util.TypedValue
        return v0;
    }

    public void onStart() {
        v1 = this;
        v0 = v1.mMinWidthMinor; // android.util.TypedValue
        if (v0 != null) goto L_001a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1.mMinWidthMinor = v0; // android.util.TypedValue
        v0 = v1.mMinWidthMinor; // android.util.TypedValue
        return v0;
    }

    static {
        v1 = v5;
        android.widget.FrameLayout.onAttachedToWindow(v1);
        v0 = v1.mAttachListener; // androidx.appcompat.widget.ContentFrameLayout$OnAttachListener
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.ContentFrameLayout$OnAttachListener.onAttachedFromWindow(v0);
        return;
    }

    protected void ContentFrameLayout() {
        v1 = this;
        android.widget.FrameLayout.onDetachedFromWindow(v1);
        v0 = v1.mAttachListener; // androidx.appcompat.widget.ContentFrameLayout$OnAttachListener
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.ContentFrameLayout$OnAttachListener.onDetachedFromWindow(v0);
        return;
    }

    protected void dispatchCreate(androidx.lifecycle.ReportFragment$ActivityInitializationListener p0) {
        v13 = this;
        v14 = p0;
        v15 = v21;
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getContext -> android.content.Context
        result = androidx.appcompat.widget.ContentFrameLayout.getContext(v13);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v1 = v0.widthPixels; // int
        v2 = v0.heightPixels; // int
        if (v1 >= v2) goto L_0034;
        v1 = 1;
        goto L_0036;
        v1 = 0;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v14);
        v2 = result;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v15);
        v3 = result;
        v4 = 0;
        v5 = 6;
        v6 = 5;
        v7 = -0.0f; // 0x80000000
        v8 = 2.0f; // 0x40000000
        if (v2 != v7) goto L_00da;
        if (v1 == null) goto L_0062;
        v9 = v13.mFixedWidthMinor; // android.util.TypedValue
        goto L_0066;
        v9 = v13.mFixedWidthMajor; // android.util.TypedValue
        if (v9 == null) goto L_00da;
        v10 = v9.type; // int
        if (v10 == null) goto L_00da;
        v10 = 0;
        v11 = v9.type; // int
        if (v11 != v6) goto L_0088;
        // virtual: android.util.TypedValue.getDimension -> float
        result = android.util.TypedValue.getDimension(v9, v0);
        v11 = result;
        v10 = (int) v11;
        goto L_00a6;
        v11 = v9.type; // int
        if (v11 != v5) goto L_00a6;
        v11 = v0.widthPixels; // int
        v11 = (float) v11;
        v12 = v0.widthPixels; // int
        v12 = (float) v12;
        // virtual: android.util.TypedValue.getFraction -> float
        result = android.util.TypedValue.getFraction(v9, v11, v12);
        v11 = result;
        v10 = (int) v11;
        if (v10 <= 0) goto L_00da;
        v11 = v13.mDecorPadding; // android.graphics.Rect
        v11 = v11.left; // int
        v12 = v13.mDecorPadding; // android.graphics.Rect
        v12 = v12.right; // int
        v11 += v12;
        v10 -= v11;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v14);
        v11 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v10, v11);
        v12 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v12, v8);
        v14 = result;
        v4 = 1;
        if (v3 != v7) goto L_015e;
        if (v1 == null) goto L_00e8;
        v9 = v13.mFixedHeightMajor; // android.util.TypedValue
        goto L_00ec;
        v9 = v13.mFixedHeightMinor; // android.util.TypedValue
        if (v9 == null) goto L_015e;
        v10 = v9.type; // int
        if (v10 == null) goto L_015e;
        v10 = 0;
        v11 = v9.type; // int
        if (v11 != v6) goto L_010e;
        // virtual: android.util.TypedValue.getDimension -> float
        result = android.util.TypedValue.getDimension(v9, v0);
        v11 = result;
        v10 = (int) v11;
        goto L_012c;
        v11 = v9.type; // int
        if (v11 != v5) goto L_012c;
        v11 = v0.heightPixels; // int
        v11 = (float) v11;
        v12 = v0.heightPixels; // int
        v12 = (float) v12;
        // virtual: android.util.TypedValue.getFraction -> float
        result = android.util.TypedValue.getFraction(v9, v11, v12);
        v11 = result;
        v10 = (int) v11;
        if (v10 <= 0) goto L_015e;
        v11 = v13.mDecorPadding; // android.graphics.Rect
        v11 = v11.top; // int
        v12 = v13.mDecorPadding; // android.graphics.Rect
        v12 = v12.bottom; // int
        v11 += v12;
        v10 -= v11;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v15);
        v11 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v10, v11);
        v12 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v12, v8);
        v15 = result;
        android.widget.FrameLayout.onMeasure(v13, v14, v15);
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ContentFrameLayout.getMeasuredWidth(v13);
        v9 = result;
        v10 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v9, v8);
        v14 = result;
        if (v4 != null) goto L_01f2;
        if (v2 != v7) goto L_01f2;
        if (v1 == null) goto L_0188;
        v7 = v13.mMinWidthMinor; // android.util.TypedValue
        goto L_018c;
        v7 = v13.mMinWidthMajor; // android.util.TypedValue
        if (v7 == null) goto L_01f2;
        v11 = v7.type; // int
        if (v11 == null) goto L_01f2;
        v11 = 0;
        v12 = v7.type; // int
        if (v12 != v6) goto L_01ae;
        // virtual: android.util.TypedValue.getDimension -> float
        result = android.util.TypedValue.getDimension(v7, v0);
        v5 = result;
        v11 = (int) v5;
        goto L_01cc;
        v6 = v7.type; // int
        if (v6 != v5) goto L_01cc;
        v5 = v0.widthPixels; // int
        v5 = (float) v5;
        v6 = v0.widthPixels; // int
        v6 = (float) v6;
        // virtual: android.util.TypedValue.getFraction -> float
        result = android.util.TypedValue.getFraction(v7, v5, v6);
        v5 = result;
        v11 = (int) v5;
        if (v11 <= 0) goto L_01e4;
        v5 = v13.mDecorPadding; // android.graphics.Rect
        v5 = v5.left; // int
        v6 = v13.mDecorPadding; // android.graphics.Rect
        v6 = v6.right; // int
        v5 += v6;
        v11 -= v5;
        if (v9 >= v11) goto L_01f2;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v11, v8);
        v14 = result;
        v10 = 1;
        if (v10 == null) goto L_01fc;
        android.widget.FrameLayout.onMeasure(v13, v14, v15);
        return;
    }

    public void dispatchStart(androidx.lifecycle.ReportFragment$ActivityInitializationListener p0) {
        v0 = this;
        v1 = p0;
        v0.mAttachListener = v1; // androidx.appcompat.widget.ContentFrameLayout$OnAttachListener
        return;
    }

    public androidx.lifecycle.ReportFragment get(android.app.Activity p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mDecorPadding; // android.graphics.Rect
        android.graphics.Rect.set(v0, v2, v3, v4, v5);
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v1);
        v0 = result;
        if (v0 == null) goto L_0030;
        androidx.appcompat.widget.ContentFrameLayout.requestLayout(v1);
        return;
    }

}
