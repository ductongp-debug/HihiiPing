package androidx.core.view;

// Decompiled from: Landroidx/core/view/NestedScrollingChild;
public interface NestedScrollingChild {


    public abstract boolean dispatchNestedFling(float p0, float p1, boolean p2);

    public abstract boolean dispatchNestedPreFling(float p0, float p1);

    public abstract boolean dispatchNestedPreScroll(int p0, int p1, int[] p2, int[] p3);

    public abstract boolean dispatchNestedScroll(int p0, int p1, int p2, int p3, int[] p4);

    public abstract boolean hasNestedScrollingParent();

    public abstract boolean isNestedScrollingEnabled();

    public abstract void setNestedScrollingEnabled(boolean p0);

    public abstract boolean startNestedScroll(int p0);

    public abstract void stopNestedScroll();

}
