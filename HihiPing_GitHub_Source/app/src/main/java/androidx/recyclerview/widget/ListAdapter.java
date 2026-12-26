package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ListAdapter;
public abstract class ListAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {


    // --- Instance Fields ---
    private final androidx.recyclerview.widget.AsyncListDiffer mHelper;

    protected void ListAdapter(androidx.recyclerview.widget.AsyncDifferConfig p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new androidx.recyclerview.widget.RecyclerView$Adapter(); */ androidx.recyclerview.widget.RecyclerView$Adapter.<init>(v2);
        v0 = new androidx.recyclerview.widget.AsyncListDiffer();
        v1 = new androidx.recyclerview.widget.AdapterListUpdateCallback();
        v1 = /* new androidx.recyclerview.widget.AdapterListUpdateCallback(v2); */ androidx.recyclerview.widget.AdapterListUpdateCallback.<init>(v1, v2);
        v0 = /* new androidx.recyclerview.widget.AsyncListDiffer(v1, v3); */ androidx.recyclerview.widget.AsyncListDiffer.<init>(v0, v1, v3);
        v2.mHelper = v0; // androidx.recyclerview.widget.AsyncListDiffer
        return;
    }

    protected void ListAdapter(androidx.recyclerview.widget.DiffUtil$ItemCallback p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new androidx.recyclerview.widget.RecyclerView$Adapter(); */ androidx.recyclerview.widget.RecyclerView$Adapter.<init>(v3);
        v0 = new androidx.recyclerview.widget.AsyncListDiffer();
        v1 = new androidx.recyclerview.widget.AdapterListUpdateCallback();
        v1 = /* new androidx.recyclerview.widget.AdapterListUpdateCallback(v3); */ androidx.recyclerview.widget.AdapterListUpdateCallback.<init>(v1, v3);
        v2 = new androidx.recyclerview.widget.AsyncDifferConfig$Builder();
        v2 = /* new androidx.recyclerview.widget.AsyncDifferConfig$Builder(v4); */ androidx.recyclerview.widget.AsyncDifferConfig$Builder.<init>(v2, v4);
        // virtual: androidx.recyclerview.widget.AsyncDifferConfig$Builder.build -> androidx.recyclerview.widget.AsyncDifferConfig
        result = androidx.recyclerview.widget.AsyncDifferConfig$Builder.build(v2);
        v2 = result;
        v0 = /* new androidx.recyclerview.widget.AsyncListDiffer(v1, v2); */ androidx.recyclerview.widget.AsyncListDiffer.<init>(v0, v1, v2);
        v3.mHelper = v0; // androidx.recyclerview.widget.AsyncListDiffer
        return;
    }

    protected void method_30127() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHelper; // androidx.recyclerview.widget.AsyncListDiffer
        // virtual: androidx.recyclerview.widget.AsyncListDiffer.getCurrentList -> java.util.List
        result = androidx.recyclerview.widget.AsyncListDiffer.getCurrentList(v0);
        v0 = result;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_30128() {
        v1 = this;
        v0 = v1.mHelper; // androidx.recyclerview.widget.AsyncListDiffer
        // virtual: androidx.recyclerview.widget.AsyncListDiffer.getCurrentList -> java.util.List
        result = androidx.recyclerview.widget.AsyncListDiffer.getCurrentList(v0);
        v0 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        return v0;
    }

    public void method_30129() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHelper; // androidx.recyclerview.widget.AsyncListDiffer
        androidx.recyclerview.widget.AsyncListDiffer.submitList(v0, v2);
        return;
    }

}
