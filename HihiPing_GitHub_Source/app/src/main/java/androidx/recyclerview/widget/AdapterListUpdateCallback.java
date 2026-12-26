package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/AdapterListUpdateCallback;
public final class AdapterListUpdateCallback implements androidx.recyclerview.widget.ListUpdateCallback {


    // --- Instance Fields ---
    private final androidx.recyclerview.widget.RecyclerView$Adapter mAdapter;

    public void AdapterListUpdateCallback(androidx.recyclerview.widget.RecyclerView$Adapter p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mAdapter = v1; // androidx.recyclerview.widget.RecyclerView$Adapter
        return;
    }

    public void method_28719() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$Adapter.notifyItemRangeChanged(v0, v2, v3, v4);
        return;
    }

    public void method_28720() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$Adapter.notifyItemRangeInserted(v0, v2, v3);
        return;
    }

    public void method_28721() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$Adapter.notifyItemMoved(v0, v2, v3);
        return;
    }

    public void method_28722() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$Adapter.notifyItemRangeRemoved(v0, v2, v3);
        return;
    }

}
