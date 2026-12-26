package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/ViewModelStore;
public class ViewModelStore {


    // --- Instance Fields ---
    private final java.util.HashMap mMap;

    public void ViewModelStore() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1.mMap = v0; // java.util.HashMap
        return;
    }

    public final void method_27905() {
        v2 = this;
        v0 = v2.mMap; // java.util.HashMap
        // virtual: java.util.HashMap.values -> java.util.Collection
        result = java.util.HashMap.values(v0);
        v0 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0038;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.lifecycle.ViewModel) v0;
        androidx.lifecycle.ViewModel.onCleared(v1);
        goto L_0018;
        v0 = v2.mMap; // java.util.HashMap
        java.util.HashMap.clear(v0);
        return;
    }

    final void method_27906() {
        v1 = this;
        v2 = v7;
        v0 = v1.mMap; // java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v0, v2);
        v0 = result;
        v0 = (androidx.lifecycle.ViewModel) v0;
        return v0;
    }

    final void method_27907() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mMap; // java.util.HashMap
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v2, v3);
        v0 = result;
        v0 = (androidx.lifecycle.ViewModel) v0;
        if (v0 == null) goto L_0026;
        androidx.lifecycle.ViewModel.onCleared(v0);
        return;
    }

}
