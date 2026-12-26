package androidx.coordinatorlayout.widget;

// Decompiled from: Landroidx/coordinatorlayout/widget/DirectedAcyclicGraph;
public final class DirectedAcyclicGraph {


    // --- Instance Fields ---
    private final androidx.collection.SimpleArrayMap mGraph;
    private final androidx.core.util.Pools$Pool mListPool;
    private final java.util.ArrayList mSortResult;
    private final java.util.HashSet mSortTmpMarked;

    public void DirectedAcyclicGraph() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new androidx.core.util.Pools$SimplePool();
        v1 = 10;
        v0 = /* new androidx.core.util.Pools$SimplePool(v1); */ androidx.core.util.Pools$SimplePool.<init>(v0, v1);
        v2.mListPool = v0; // androidx.core.util.Pools$Pool
        v0 = new androidx.collection.SimpleArrayMap();
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        v2.mGraph = v0; // androidx.collection.SimpleArrayMap
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mSortResult = v0; // java.util.ArrayList
        v0 = new java.util.HashSet();
        v0 = /* new java.util.HashSet(); */ java.util.HashSet.<init>(v0);
        v2.mSortTmpMarked = v0; // java.util.HashSet
        return;
    }

    private void dfs(java.lang.Object p0, java.util.ArrayList p1, java.util.HashSet p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v6, v5);
        v0 = result;
        if (v0 == null) goto L_001e;
        return;
        // virtual: java.util.HashSet.contains -> boolean
        result = java.util.HashSet.contains(v7, v5);
        v0 = result;
        if (v0 != null) goto L_0074;
        // virtual: java.util.HashSet.add -> boolean
        result = java.util.HashSet.add(v7, v5);
        v0 = v4.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v5);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 == null) goto L_0066;
        v1 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        if (v1 >= v2) goto L_0066;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v1);
        v3 = result;
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.dfs(v4, v3, v6, v7);
        v1 = v1 + 1;
        goto L_004e;
        // virtual: java.util.HashSet.remove -> boolean
        result = java.util.HashSet.remove(v7, v5);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        return;
        v0 = new java.lang.RuntimeException();
        v1 = "This graph contains cyclic dependencies";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    private java.util.ArrayList getEmptyList() {
        v2 = this;
        v0 = v2.mListPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.acquire -> java.lang.Object
        result = androidx.core.util.Pools$Pool.acquire(v0);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 != null) goto L_0024;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v0 = v1;
        return v0;
    }

    private void poolList(java.util.ArrayList p0) {
        v1 = this;
        v2 = p0;
        java.util.ArrayList.clear(v2);
        v0 = v1.mListPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.release -> boolean
        result = androidx.core.util.Pools$Pool.release(v0, v2);
        return;
    }

    public void DirectedAcyclicGraph(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.containsKey -> boolean
        result = androidx.collection.SimpleArrayMap.containsKey(v0, v3);
        v0 = result;
        if (v0 == null) goto L_005a;
        v0 = v2.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.containsKey -> boolean
        result = androidx.collection.SimpleArrayMap.containsKey(v0, v4);
        v0 = result;
        if (v0 == null) goto L_005a;
        v0 = v2.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v3);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 != null) goto L_0052;
        // direct: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getEmptyList -> java.util.ArrayList
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getEmptyList(v2);
        v0 = result;
        v1 = v2.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v1, v3, v0);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "All nodes must be present in the graph before being added as an edge";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void DirectedAcyclicGraph(android.content.Context p0, android.util.AttributeSet p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.containsKey -> boolean
        result = androidx.collection.SimpleArrayMap.containsKey(v0, v3);
        v0 = result;
        if (v0 != null) goto L_0024;
        v0 = v2.mGraph; // androidx.collection.SimpleArrayMap
        v1 = 0;
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v0, v3, v1);
        return;
    }

    public android.graphics.drawable.Drawable getBackground() {
        v3 = this;
        v0 = 0;
        v1 = v3.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v2 = v3.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v2, v0);
        v2 = result;
        v2 = (java.util.ArrayList) v0;
        if (v2 == null) goto L_0030;
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.poolList(v3, v2);
        v0 = v0 + 1;
        goto L_0012;
        v0 = v3.mGraph; // androidx.collection.SimpleArrayMap
        androidx.collection.SimpleArrayMap.clear(v0);
        return;
    }

    public android.content.Context getContext() {
        v1 = this;
        v2 = v7;
        v0 = v1.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.containsKey -> boolean
        result = androidx.collection.SimpleArrayMap.containsKey(v0, v2);
        v0 = result;
        return v0;
    }

    public int getMinHeight() {
        v1 = this;
        v2 = v7;
        v0 = v1.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v2);
        v0 = result;
        v0 = (java.util.List) v0;
        return v0;
    }

    public int getPaddingBottom() {
        v5 = this;
        v6 = v11;
        v0 = 0;
        v1 = 0;
        v2 = v5.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_0064;
        v3 = v5.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v3, v1);
        v3 = result;
        v3 = (java.util.ArrayList) v0;
        if (v3 == null) goto L_005e;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v3, v6);
        v4 = result;
        if (v4 == null) goto L_005e;
        if (v0 != null) goto L_004c;
        v4 = new java.util.ArrayList();
        v4 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v4);
        v0 = v4;
        v4 = v5.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v4, v1);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        v1 = v1 + 1;
        goto L_0018;
        return v0;
    }

    public int getPaddingLeft() {
        v5 = this;
        v0 = v5.mSortResult; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        v0 = v5.mSortTmpMarked; // java.util.HashSet
        java.util.HashSet.clear(v0);
        v0 = 0;
        v1 = v5.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_004a;
        v2 = v5.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v2, v0);
        v2 = result;
        v3 = v5.mSortResult; // java.util.ArrayList
        v4 = v5.mSortTmpMarked; // java.util.HashSet
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.dfs(v5, v2, v3, v4);
        v0 = v0 + 1;
        goto L_0026;
        v0 = v5.mSortResult; // java.util.ArrayList
        return v0;
    }

    public int getPaddingRight() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        v1 = v4.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0044;
        v2 = v4.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v2, v0);
        v2 = result;
        v2 = (java.util.ArrayList) v0;
        if (v2 == null) goto L_003e;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v2, v5);
        v3 = result;
        if (v3 == null) goto L_003e;
        v3 = 1;
        return v3;
        v0 = v0 + 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

     int getTabIndicatorColor() {
        v1 = this;
        v0 = v1.mGraph; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v0);
        v0 = result;
        return v0;
    }

}
