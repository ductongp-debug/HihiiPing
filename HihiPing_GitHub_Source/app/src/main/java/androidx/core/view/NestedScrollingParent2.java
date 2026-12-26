package androidx.core.view;

// Decompiled from: Landroidx/core/view/NestedScrollingParent2;
public interface NestedScrollingParent2 extends androidx.core.view.NestedScrollingParent {


    public abstract void onNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3, int p4);

    public abstract void onNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4, int p5);

    public abstract void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2, int p3);

    public abstract boolean onStartNestedScroll(android.view.View p0, android.view.View p1, int p2, int p3);

    public abstract void onStopNestedScroll(android.view.View p0, int p1);

}
