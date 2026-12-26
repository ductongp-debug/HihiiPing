package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/DividerItemDecoration;
public class DividerItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {

    // --- Static Fields ---
    private static final int[] ATTRS;
    public static final int HORIZONTAL;
    private static java.lang.String TAG;
    public static final int VERTICAL;

    // --- Instance Fields ---
    private final android.graphics.Rect mBounds;
    private android.graphics.drawable.Drawable mDivider;
    private int mOrientation;

    static {
        v0 = "DividerItem";
        androidx.recyclerview.widget.DividerItemDecoration.TAG = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843284;
        v0[v0] = v2;
        androidx.recyclerview.widget.DividerItemDecoration.ATTRS = v0; // static int[]
        return;
    }

    public void DividerItemDecoration(android.content.Context p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new androidx.recyclerview.widget.RecyclerView$ItemDecoration(); */ androidx.recyclerview.widget.RecyclerView$ItemDecoration.<init>(v3);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mBounds = v0; // android.graphics.Rect
        v0 = androidx.recyclerview.widget.DividerItemDecoration.ATTRS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v0);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v0, v1);
        v1 = result;
        v3.mDivider = v1; // android.graphics.drawable.Drawable
        if (v1 != null) goto L_0050;
        v1 = "DividerItem";
        v2 = "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        android.content.res.TypedArray.recycle(v0);
        androidx.recyclerview.widget.DividerItemDecoration.setOrientation(v3, v5);
        return;
    }

    private void drawHorizontal(android.graphics.Canvas p0, androidx.recyclerview.widget.RecyclerView p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v9);
        // virtual: androidx.recyclerview.widget.RecyclerView.getClipToPadding -> boolean
        result = androidx.recyclerview.widget.RecyclerView.getClipToPadding(v10);
        v0 = result;
        if (v0 == null) goto L_005a;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v10);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v10);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v10);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v10);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v10);
        v3 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v10);
        v4 = result;
        v3 -= v4;
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v9, v2, v0, v3, v1);
        goto L_0064;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v10);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView.getChildCount(v10);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00d0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.getChildAt(v10, v3);
        v4 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v10);
        v5 = result;
        v6 = v8.mBounds; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedBoundsWithMargins(v5, v4, v6);
        v5 = v8.mBounds; // android.graphics.Rect
        v5 = v5.right; // int
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v4);
        v6 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v6 = result;
        v5 += v6;
        v6 = v8.mDivider; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v6);
        v6 = result;
        v6 = v5 - v6;
        v7 = v8.mDivider; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v7, v6, v0, v5, v1);
        v7 = v8.mDivider; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v7, v9);
        v3 = v3 + 1;
        goto L_006e;
        android.graphics.Canvas.restore(v9);
        return;
    }

    private void drawVertical(android.graphics.Canvas p0, androidx.recyclerview.widget.RecyclerView p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v9);
        // virtual: androidx.recyclerview.widget.RecyclerView.getClipToPadding -> boolean
        result = androidx.recyclerview.widget.RecyclerView.getClipToPadding(v10);
        v0 = result;
        if (v0 == null) goto L_005a;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v10);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v10);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v10);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v10);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v10);
        v3 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v10);
        v4 = result;
        v3 -= v4;
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v9, v0, v2, v1, v3);
        goto L_0064;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v10);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView.getChildCount(v10);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00c8;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.getChildAt(v10, v3);
        v4 = result;
        v5 = v8.mBounds; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView.getDecoratedBoundsWithMargins(v10, v4, v5);
        v5 = v8.mBounds; // android.graphics.Rect
        v5 = v5.bottom; // int
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v4);
        v6 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v6 = result;
        v5 += v6;
        v6 = v8.mDivider; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v6);
        v6 = result;
        v6 = v5 - v6;
        v7 = v8.mDivider; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v7, v0, v6, v1, v5);
        v7 = v8.mDivider; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v7, v9);
        v3 = v3 + 1;
        goto L_006e;
        android.graphics.Canvas.restore(v9);
        return;
    }

    public void method_29157() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v0 = v4.mDivider; // android.graphics.drawable.Drawable
        v1 = 0;
        if (v0 != null) goto L_0026;
        android.graphics.Rect.set(v5, v1, v1, v1, v1);
        return;
        v2 = v4.mOrientation; // int
        v3 = 1;
        if (v2 != v3) goto L_0040;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v0 = result;
        android.graphics.Rect.set(v5, v1, v1, v1, v0);
        goto L_004e;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        android.graphics.Rect.set(v5, v1, v1, v0, v1);
        return;
    }

    public void method_29158() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v4);
        v0 = result;
        if (v0 == null) goto L_0040;
        v0 = v2.mDivider; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_0026;
        goto L_0040;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_0038;
        androidx.recyclerview.widget.DividerItemDecoration.drawVertical(v2, v3, v4);
        goto L_003e;
        androidx.recyclerview.widget.DividerItemDecoration.drawHorizontal(v2, v3, v4);
        return;
        return;
    }

    public void method_29159() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0012;
        v2.mDivider = v3; // android.graphics.drawable.Drawable
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Drawable cannot be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_29160() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0026;
        v0 = 1;
        if (v3 != v0) goto L_0014;
        goto L_0026;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Invalid orientation. It should be either HORIZONTAL or VERTICAL";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2.mOrientation = v3; // int
        return;
    }

}
