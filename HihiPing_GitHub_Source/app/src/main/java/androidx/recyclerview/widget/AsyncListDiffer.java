package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/AsyncListDiffer;
public class AsyncListDiffer {

    // --- Static Fields ---
    private static final java.util.concurrent.Executor sMainThreadExecutor;

    // --- Instance Fields ---
    final androidx.recyclerview.widget.AsyncDifferConfig mConfig;
    private java.util.List mList;
    final java.util.concurrent.Executor mMainThreadExecutor;
     int mMaxScheduledGeneration;
    private java.util.List mReadOnlyList;
    private final androidx.recyclerview.widget.ListUpdateCallback mUpdateCallback;

    static {
        v0 = new androidx.recyclerview.widget.AsyncListDiffer$MainThreadExecutor();
        v0 = /* new androidx.recyclerview.widget.AsyncListDiffer$MainThreadExecutor(); */ androidx.recyclerview.widget.AsyncListDiffer$MainThreadExecutor.<init>(v0);
        androidx.recyclerview.widget.AsyncListDiffer.sMainThreadExecutor = v0; // static java.util.concurrent.Executor
        return;
    }

    public void AsyncListDiffer(androidx.recyclerview.widget.ListUpdateCallback p0, androidx.recyclerview.widget.AsyncDifferConfig p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v0 = result;
        v1.mReadOnlyList = v0; // java.util.List
        v1.mUpdateCallback = v2; // androidx.recyclerview.widget.ListUpdateCallback
        v1.mConfig = v3; // androidx.recyclerview.widget.AsyncDifferConfig
        // virtual: androidx.recyclerview.widget.AsyncDifferConfig.getMainThreadExecutor -> java.util.concurrent.Executor
        result = androidx.recyclerview.widget.AsyncDifferConfig.getMainThreadExecutor(v3);
        v0 = result;
        if (v0 == null) goto L_0042;
        // virtual: androidx.recyclerview.widget.AsyncDifferConfig.getMainThreadExecutor -> java.util.concurrent.Executor
        result = androidx.recyclerview.widget.AsyncDifferConfig.getMainThreadExecutor(v3);
        v0 = result;
        v1.mMainThreadExecutor = v0; // java.util.concurrent.Executor
        goto L_004a;
        v0 = androidx.recyclerview.widget.AsyncListDiffer.sMainThreadExecutor; // static java.util.concurrent.Executor
        v1.mMainThreadExecutor = v0; // java.util.concurrent.Executor
        return;
    }

    public void AsyncListDiffer(androidx.recyclerview.widget.RecyclerView$Adapter p0, androidx.recyclerview.widget.DiffUtil$ItemCallback p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = new androidx.recyclerview.widget.AdapterListUpdateCallback();
        v0 = /* new androidx.recyclerview.widget.AdapterListUpdateCallback(v3); */ androidx.recyclerview.widget.AdapterListUpdateCallback.<init>(v0, v3);
        v1 = new androidx.recyclerview.widget.AsyncDifferConfig$Builder();
        v1 = /* new androidx.recyclerview.widget.AsyncDifferConfig$Builder(v4); */ androidx.recyclerview.widget.AsyncDifferConfig$Builder.<init>(v1, v4);
        // virtual: androidx.recyclerview.widget.AsyncDifferConfig$Builder.build -> androidx.recyclerview.widget.AsyncDifferConfig
        result = androidx.recyclerview.widget.AsyncDifferConfig$Builder.build(v1);
        v1 = result;
        v2 = /* new androidx.recyclerview.widget.AsyncListDiffer(v0, v1); */ androidx.recyclerview.widget.AsyncListDiffer.<init>(v2, v0, v1);
        return;
    }

    public void method_28775() {
        v1 = this;
        v0 = v1.mReadOnlyList; // java.util.List
        return v0;
    }

     void method_28776() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mList = v2; // java.util.List
        // static: java.util.Collections.unmodifiableList -> java.util.List
        result = java.util.Collections.unmodifiableList(v2);
        v0 = result;
        v1.mReadOnlyList = v0; // java.util.List
        v0 = v1.mUpdateCallback; // androidx.recyclerview.widget.ListUpdateCallback
        androidx.recyclerview.widget.DiffUtil$DiffResult.dispatchUpdatesTo(v3, v0);
        return;
    }

    public void method_28777() {
        v4 = this;
        v5 = v10;
        v0 = v4.mMaxScheduledGeneration; // int
        v0 = v0 + 1;
        v4.mMaxScheduledGeneration = v0; // int
        v1 = v4.mList; // java.util.List
        if (v5 != v1) goto L_001e;
        return;
        v2 = 0;
        if (v5 != null) goto L_004a;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v3 = 0;
        v4.mList = v3; // java.util.List
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v3 = result;
        v4.mReadOnlyList = v3; // java.util.List
        v3 = v4.mUpdateCallback; // androidx.recyclerview.widget.ListUpdateCallback
        androidx.recyclerview.widget.ListUpdateCallback.onRemoved(v3, v2, v1);
        return;
        if (v1 != null) goto L_0072;
        v4.mList = v5; // java.util.List
        // static: java.util.Collections.unmodifiableList -> java.util.List
        result = java.util.Collections.unmodifiableList(v5);
        v1 = result;
        v4.mReadOnlyList = v1; // java.util.List
        v1 = v4.mUpdateCallback; // androidx.recyclerview.widget.ListUpdateCallback
        // interface: java.util.List.size -> int
        result = java.util.List.size(v5);
        v3 = result;
        androidx.recyclerview.widget.ListUpdateCallback.onInserted(v1, v2, v3);
        return;
        v1 = v4.mList; // java.util.List
        v2 = v4.mConfig; // androidx.recyclerview.widget.AsyncDifferConfig
        // virtual: androidx.recyclerview.widget.AsyncDifferConfig.getBackgroundThreadExecutor -> java.util.concurrent.Executor
        result = androidx.recyclerview.widget.AsyncDifferConfig.getBackgroundThreadExecutor(v2);
        v2 = result;
        v3 = new androidx.recyclerview.widget.AsyncListDiffer$1();
        v3 = /* new androidx.recyclerview.widget.AsyncListDiffer$1(v4, v1, v5, v0); */ androidx.recyclerview.widget.AsyncListDiffer$1.<init>(v3, v4, v1, v5, v0);
        java.util.concurrent.Executor.execute(v2, v3);
        return;
    }

}
