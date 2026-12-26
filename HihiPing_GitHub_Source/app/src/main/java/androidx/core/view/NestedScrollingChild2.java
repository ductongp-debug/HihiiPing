package androidx.core.view;

// Decompiled from: Landroidx/core/view/NestedScrollingChild2;
public interface NestedScrollingChild2 extends androidx.core.view.NestedScrollingChild {


    public abstract boolean dispatchNestedPreScroll(int p0, int p1, int[] p2, int[] p3, int p4);

    public abstract boolean dispatchNestedScroll(int p0, int p1, int p2, int p3, int[] p4, int p5);

    public abstract boolean hasNestedScrollingParent(int p0);

    public abstract boolean startNestedScroll(int p0, int p1);

    public abstract void stopNestedScroll(int p0);

}
