package androidx.core.view;

// Decompiled from: Landroidx/core/view/NestedScrollingParentHelper;
public class NestedScrollingParentHelper {


    // --- Instance Fields ---
    private int mNestedScrollAxes;
    private final android.view.ViewGroup mViewGroup;

    public void NestedScrollingParentHelper(android.view.ViewGroup p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mViewGroup = v1; // android.view.ViewGroup
        return;
    }

    public void run() {
        v1 = this;
        v0 = v1.mNestedScrollAxes; // int
        return v0;
    }

    public void NestedScrollingParentHelper(com.hihidev.dev.MainActivity p0, android.view.View$OnClickListener p1, android.widget.LinearLayout p2, android.view.View p3, java.lang.String p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 0;
        androidx.core.view.NestedScrollingParentHelper.onNestedScrollAccepted(v1, v2, v3, v4, v0);
        return;
    }

    public void onClick(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.mNestedScrollAxes = v3; // int
        return;
    }

    public void NestedScrollingParentHelper(com.hihidev.dev.MainActivity p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        androidx.core.view.NestedScrollingParentHelper.onStopNestedScroll(v1, v2, v0);
        return;
    }

    public void onClick(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = 0;
        v1.mNestedScrollAxes = v0; // int
        return;
    }

}
