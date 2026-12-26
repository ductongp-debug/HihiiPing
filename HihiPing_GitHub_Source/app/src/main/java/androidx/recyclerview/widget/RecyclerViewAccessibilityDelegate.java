package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate;
public class RecyclerViewAccessibilityDelegate extends androidx.core.view.AccessibilityDelegateCompat {


    // --- Instance Fields ---
    final androidx.core.view.AccessibilityDelegateCompat mItemDelegate;
    final androidx.recyclerview.widget.RecyclerView mRecyclerView;

    public void RecyclerViewAccessibilityDelegate(androidx.recyclerview.widget.RecyclerView p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.core.view.AccessibilityDelegateCompat(); */ androidx.core.view.AccessibilityDelegateCompat.<init>(v1);
        v1.mRecyclerView = v2; // androidx.recyclerview.widget.RecyclerView
        v0 = new androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate();
        v0 = /* new androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate(v1); */ androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate.<init>(v0, v1);
        v1.mItemDelegate = v0; // androidx.core.view.AccessibilityDelegateCompat
        return;
    }

    public void method_31983() {
        v1 = this;
        v0 = v1.mItemDelegate; // androidx.core.view.AccessibilityDelegateCompat
        return v0;
    }

    public void method_31984() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        androidx.core.view.AccessibilityDelegateCompat.onInitializeAccessibilityEvent(v2, v3, v4);
        v0 = androidx.recyclerview.widget.RecyclerView.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setClassName(v4, v0);
        v0 = (v3 instanceof androidx.recyclerview.widget.RecyclerView) ? 1 : 0;
        if (v0 == null) goto L_0058;
        // virtual: androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.shouldIgnore(v2);
        v0 = result;
        if (v0 != null) goto L_0058;
        v0 = v3;
        v0 = (androidx.recyclerview.widget.RecyclerView) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v1 = result;
        if (v1 == null) goto L_0058;
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onInitializeAccessibilityEvent(v1, v4);
        return;
    }

    public void method_31985() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.core.view.AccessibilityDelegateCompat.onInitializeAccessibilityNodeInfo(v1, v2, v3);
        v0 = androidx.recyclerview.widget.RecyclerView.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setClassName(v3, v0);
        // virtual: androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.shouldIgnore(v1);
        v0 = result;
        if (v0 != null) goto L_0052;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        if (v0 == null) goto L_0052;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onInitializeAccessibilityNodeInfo(v0, v3);
        return;
    }

    public void method_31986() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // super: androidx.core.view.AccessibilityDelegateCompat.performAccessibilityAction -> boolean
        result = androidx.core.view.AccessibilityDelegateCompat.performAccessibilityAction(v1, v2, v3, v4);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.shouldIgnore(v1);
        v0 = result;
        if (v0 != null) goto L_0052;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        if (v0 == null) goto L_0052;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.performAccessibilityAction -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.performAccessibilityAction(v0, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

     void method_31987() {
        v1 = this;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.hasPendingAdapterUpdates -> boolean
        result = androidx.recyclerview.widget.RecyclerView.hasPendingAdapterUpdates(v0);
        v0 = result;
        return v0;
    }

}
