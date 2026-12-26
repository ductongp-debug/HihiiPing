package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/OrientationHelper;
public abstract class OrientationHelper {

    // --- Static Fields ---
    public static final int HORIZONTAL;
    private static final int INVALID_SIZE;
    public static final int VERTICAL;

    // --- Instance Fields ---
    private int mLastTotalSpace;
    protected final androidx.recyclerview.widget.RecyclerView$LayoutManager mLayoutManager;
    final android.graphics.Rect mTmpRect;

    private void OrientationHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -0.0f; // 0x80000000
        v1.mLastTotalSpace = v0; // int
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mTmpRect = v0; // android.graphics.Rect
        v1.mLayoutManager = v2; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        return;
    }

     void OrientationHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, androidx.recyclerview.widget.OrientationHelper$1 p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.recyclerview.widget.OrientationHelper(v1); */ androidx.recyclerview.widget.OrientationHelper.<init>(v0, v1);
        return;
    }

    public static androidx.recyclerview.widget.OrientationHelper createHorizontalHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = p0;
        v0 = new androidx.recyclerview.widget.OrientationHelper$1();
        v0 = /* new androidx.recyclerview.widget.OrientationHelper$1(v1); */ androidx.recyclerview.widget.OrientationHelper$1.<init>(v0, v1);
        return v0;
    }

    public static androidx.recyclerview.widget.OrientationHelper createOrientationHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, int p1) {
        v2 = p0;
        v3 = p1;
        switch (v3) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "invalid orientation";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        // static: androidx.recyclerview.widget.OrientationHelper.createVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createVerticalHelper(v2);
        v0 = result;
        return v0;
        // static: androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper(v2);
        v0 = result;
        return v0;
        v0 = v0;
        return v0;
        v0 = result;
    }

    public static androidx.recyclerview.widget.OrientationHelper createVerticalHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = p0;
        v0 = new androidx.recyclerview.widget.OrientationHelper$2();
        v0 = /* new androidx.recyclerview.widget.OrientationHelper$2(v1); */ androidx.recyclerview.widget.OrientationHelper$2.<init>(v0, v1);
        return v0;
    }

    public abstract void method_30295();

    public abstract void method_30296();

    public abstract void method_30297();

    public abstract void method_30298();

    public abstract void method_30299();

    public abstract void method_30300();

    public abstract void method_30301();

    public void method_30302() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        return v0;
    }

    public abstract void method_30303();

    public abstract void method_30304();

    public abstract void method_30305();

    public abstract void method_30306();

    public void method_30307() {
        v2 = this;
        v0 = v2.mLastTotalSpace; // int
        v1 = -0.0f; // 0x80000000
        if (v1 != v0) goto L_0014;
        v0 = 0;
        goto L_0022;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v2);
        v0 = result;
        v1 = v2.mLastTotalSpace; // int
        v0 -= v1;
        return v0;
    }

    public abstract void method_30308();

    public abstract void method_30309();

    public abstract void method_30310();

    public abstract void method_30311();

    public void method_30312() {
        v1 = this;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v1);
        v0 = result;
        v1.mLastTotalSpace = v0; // int
        return;
    }

}

// --- Inner/Anonymous class: OrientationHelper$1 ---
// Decompiled from: Landroidx/recyclerview/widget/OrientationHelper$1;
final class OrientationHelper$1 extends androidx.recyclerview.widget.OrientationHelper {


     void 1(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.recyclerview.widget.OrientationHelper(v2, v0); */ androidx.recyclerview.widget.OrientationHelper.<init>(v1, v2, v0);
        return;
    }

    public void method_30223() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedRight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedRight(v1, v4);
        v1 = result;
        v2 = v0.rightMargin; // int
        v1 += v2;
        return v1;
    }

    public void method_30224() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredWidth(v1, v4);
        v1 = result;
        v2 = v0.leftMargin; // int
        v1 += v2;
        v2 = v0.rightMargin; // int
        v1 += v2;
        return v1;
    }

    public void method_30225() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredHeight(v1, v4);
        v1 = result;
        v2 = v0.topMargin; // int
        v1 += v2;
        v2 = v0.bottomMargin; // int
        v1 += v2;
        return v1;
    }

    public void method_30226() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedLeft -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedLeft(v1, v4);
        v1 = result;
        v2 = v0.leftMargin; // int
        v1 -= v2;
        return v1;
    }

    public void method_30227() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth(v0);
        v0 = result;
        return v0;
    }

    public void method_30228() {
        v2 = this;
        v0 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth(v0);
        v0 = result;
        v1 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    public void method_30229() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight(v0);
        v0 = result;
        return v0;
    }

    public void method_30230() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidthMode(v0);
        v0 = result;
        return v0;
    }

    public void method_30231() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeightMode(v0);
        v0 = result;
        return v0;
    }

    public void method_30232() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingLeft(v0);
        v0 = result;
        return v0;
    }

    public void method_30233() {
        v2 = this;
        v0 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth(v0);
        v0 = result;
        v1 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingLeft(v1);
        v1 = result;
        v0 -= v1;
        v1 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    public void method_30234() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mTmpRect; // android.graphics.Rect
        v2 = 1;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.getTransformedBoundingBox(v0, v4, v2, v1);
        v0 = v3.mTmpRect; // android.graphics.Rect
        v0 = v0.right; // int
        return v0;
    }

    public void method_30235() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mTmpRect; // android.graphics.Rect
        v2 = 1;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.getTransformedBoundingBox(v0, v4, v2, v1);
        v0 = v3.mTmpRect; // android.graphics.Rect
        v0 = v0.left; // int
        return v0;
    }

    public void method_30236() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        android.view.View.offsetLeftAndRight(v1, v2);
        return;
    }

    public void method_30237() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.offsetChildrenHorizontal(v0, v2);
        return;
    }

}

// --- Inner/Anonymous class: OrientationHelper$2 ---
// Decompiled from: Landroidx/recyclerview/widget/OrientationHelper$2;
final class OrientationHelper$2 extends androidx.recyclerview.widget.OrientationHelper {


     void 2(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.recyclerview.widget.OrientationHelper(v2, v0); */ androidx.recyclerview.widget.OrientationHelper.<init>(v1, v2, v0);
        return;
    }

    public void method_30255() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedBottom -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedBottom(v1, v4);
        v1 = result;
        v2 = v0.bottomMargin; // int
        v1 += v2;
        return v1;
    }

    public void method_30256() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredHeight(v1, v4);
        v1 = result;
        v2 = v0.topMargin; // int
        v1 += v2;
        v2 = v0.bottomMargin; // int
        v1 += v2;
        return v1;
    }

    public void method_30257() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedMeasuredWidth(v1, v4);
        v1 = result;
        v2 = v0.leftMargin; // int
        v1 += v2;
        v2 = v0.rightMargin; // int
        v1 += v2;
        return v1;
    }

    public void method_30258() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedTop -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedTop(v1, v4);
        v1 = result;
        v2 = v0.topMargin; // int
        v1 -= v2;
        return v1;
    }

    public void method_30259() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight(v0);
        v0 = result;
        return v0;
    }

    public void method_30260() {
        v2 = this;
        v0 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight(v0);
        v0 = result;
        v1 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    public void method_30261() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom(v0);
        v0 = result;
        return v0;
    }

    public void method_30262() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeightMode(v0);
        v0 = result;
        return v0;
    }

    public void method_30263() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidthMode(v0);
        v0 = result;
        return v0;
    }

    public void method_30264() {
        v1 = this;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingTop(v0);
        v0 = result;
        return v0;
    }

    public void method_30265() {
        v2 = this;
        v0 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight(v0);
        v0 = result;
        v1 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingTop(v1);
        v1 = result;
        v0 -= v1;
        v1 = v2.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    public void method_30266() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mTmpRect; // android.graphics.Rect
        v2 = 1;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.getTransformedBoundingBox(v0, v4, v2, v1);
        v0 = v3.mTmpRect; // android.graphics.Rect
        v0 = v0.bottom; // int
        return v0;
    }

    public void method_30267() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mTmpRect; // android.graphics.Rect
        v2 = 1;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.getTransformedBoundingBox(v0, v4, v2, v1);
        v0 = v3.mTmpRect; // android.graphics.Rect
        v0 = v0.top; // int
        return v0;
    }

    public void method_30268() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        android.view.View.offsetTopAndBottom(v1, v2);
        return;
    }

    public void method_30269() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.offsetChildrenVertical(v0, v2);
        return;
    }

}
