package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/SimpleItemAnimator;
public abstract class SimpleItemAnimator extends androidx.recyclerview.widget.RecyclerView$ItemAnimator {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
     boolean mSupportsChangeAnimations;

    static {
        v0 = "SimpleItemAnimator";
        androidx.recyclerview.widget.SimpleItemAnimator.TAG = v0; // static java.lang.String
        return;
    }

    public void SimpleItemAnimator() {
        v1 = this;
        v1 = /* new androidx.recyclerview.widget.RecyclerView$ItemAnimator(); */ androidx.recyclerview.widget.RecyclerView$ItemAnimator.<init>(v1);
        v0 = 1;
        v1.mSupportsChangeAnimations = v0; // boolean
        return;
    }

    public abstract void method_32005();

    public void method_32006() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        if (v10 == null) goto L_004a;
        v0 = v10.left; // int
        v1 = v11.left; // int
        if (v0 != v1) goto L_002c;
        v0 = v10.top; // int
        v1 = v11.top; // int
        if (v0 == v1) goto L_004a;
        v4 = v10.left; // int
        v5 = v10.top; // int
        v6 = v11.left; // int
        v7 = v11.top; // int
        v2 = v8;
        v3 = v9;
        result = androidx.recyclerview.widget.SimpleItemAnimator.animateMove(v2, v3, v4, v5, v6, v7); // boolean
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.SimpleItemAnimator.animateAdd -> boolean
        result = androidx.recyclerview.widget.SimpleItemAnimator.animateAdd(v8, v9);
        v0 = result;
        return v0;
    }

    public abstract void method_32007();

    public void method_32008() {
        v11 = this;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        v7 = v14.left; // int
        v8 = v14.top; // int
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v13);
        v0 = result;
        if (v0 == null) goto L_0036;
        v0 = v14.left; // int
        v1 = v14.top; // int
        v9 = v0;
        v10 = v1;
        goto L_0042;
        v0 = v15.left; // int
        v1 = v15.top; // int
        v9 = v0;
        v10 = v1;
        v0 = v11;
        v1 = v12;
        v2 = v13;
        v3 = v7;
        v4 = v8;
        v5 = v9;
        v6 = v10;
        result = androidx.recyclerview.widget.SimpleItemAnimator.animateChange(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public void method_32009() {
        v11 = this;
        v12 = v19;
        v13 = v20;
        v14 = v21;
        v6 = v13.left; // int
        v7 = v13.top; // int
        v8 = v12.itemView; // android.view.View
        if (v14 != null) goto L_002a;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v0 = result;
        goto L_002e;
        v0 = v14.left; // int
        v9 = v0;
        if (v14 != null) goto L_003e;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v0 = result;
        goto L_0042;
        v0 = v14.top; // int
        v10 = v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v12);
        v0 = result;
        if (v0 != null) goto L_008a;
        if (v6 != v9) goto L_0058;
        if (v7 == v10) goto L_008a;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v8);
        v0 = result;
        v0 += v9;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v8);
        v1 = result;
        v1 += v10;
        android.view.View.layout(v8, v9, v10, v0, v1);
        v0 = v11;
        v1 = v12;
        v2 = v6;
        v3 = v7;
        v4 = v9;
        v5 = v10;
        result = androidx.recyclerview.widget.SimpleItemAnimator.animateMove(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.SimpleItemAnimator.animateRemove -> boolean
        result = androidx.recyclerview.widget.SimpleItemAnimator.animateRemove(v11, v12);
        v0 = result;
        return v0;
    }

    public abstract void method_32010();

    public void method_32011() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v9.left; // int
        v1 = v10.left; // int
        if (v0 != v1) goto L_0034;
        v0 = v9.top; // int
        v1 = v10.top; // int
        if (v0 == v1) goto L_002a;
        goto L_0034;
        androidx.recyclerview.widget.SimpleItemAnimator.dispatchMoveFinished(v7, v8);
        v0 = 0;
        return v0;
        v3 = v9.left; // int
        v4 = v9.top; // int
        v5 = v10.left; // int
        v6 = v10.top; // int
        v1 = v7;
        v2 = v8;
        result = androidx.recyclerview.widget.SimpleItemAnimator.animateMove(v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public abstract void method_32012();

    public void method_32013() {
        v1 = this;
        v2 = v7;
        v0 = v1.mSupportsChangeAnimations; // boolean
        if (v0 == null) goto L_0022;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        goto L_0022;
        v0 = 0;
        goto L_0024;
        v0 = 1;
        return v0;
    }

    public final void method_32015() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.SimpleItemAnimator.onAddFinished(v0, v1);
        androidx.recyclerview.widget.SimpleItemAnimator.dispatchAnimationFinished(v0, v1);
        return;
    }

    public final void method_32016() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.SimpleItemAnimator.onAddStarting(v0, v1);
        return;
    }

    public final void method_32018() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.recyclerview.widget.SimpleItemAnimator.onChangeFinished(v0, v1, v2);
        androidx.recyclerview.widget.SimpleItemAnimator.dispatchAnimationFinished(v0, v1);
        return;
    }

    public final void method_32019() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.recyclerview.widget.SimpleItemAnimator.onChangeStarting(v0, v1, v2);
        return;
    }

    public final void method_32020() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.SimpleItemAnimator.onMoveFinished(v0, v1);
        androidx.recyclerview.widget.SimpleItemAnimator.dispatchAnimationFinished(v0, v1);
        return;
    }

    public final void method_32021() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.SimpleItemAnimator.onMoveStarting(v0, v1);
        return;
    }

    public final void method_32022() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.SimpleItemAnimator.onRemoveFinished(v0, v1);
        androidx.recyclerview.widget.SimpleItemAnimator.dispatchAnimationFinished(v0, v1);
        return;
    }

    public final void method_32023() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.SimpleItemAnimator.onRemoveStarting(v0, v1);
        return;
    }

    public void method_32024() {
        v1 = this;
        v0 = v1.mSupportsChangeAnimations; // boolean
        return v0;
    }

    public void method_32025() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_32026() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_32027() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_32028() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_32029() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_32030() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_32031() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_32032() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_32033() {
        v0 = this;
        v1 = v6;
        v0.mSupportsChangeAnimations = v1; // boolean
        return;
    }

}
