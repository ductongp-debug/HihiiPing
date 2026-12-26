package androidx.core.view;

// Decompiled from: Landroidx/core/view/NestedScrollingParent;
public interface NestedScrollingParent {


    public abstract int getNestedScrollAxes();

    public abstract boolean onNestedFling(android.view.View p0, float p1, float p2, boolean p3);

    public abstract boolean onNestedPreFling(android.view.View p0, float p1, float p2);

    public abstract void onNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3);

    public abstract void onNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4);

    public abstract void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2);

    public abstract boolean onStartNestedScroll(android.view.View p0, android.view.View p1, int p2);

    public abstract void onStopNestedScroll(android.view.View p0);

}
