package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/ViewModelProvider;
public class ViewModelProvider {

    // --- Static Fields ---
    private static java.lang.String DEFAULT_KEY;

    // --- Instance Fields ---
    private final androidx.lifecycle.ViewModelProvider$Factory mFactory;
    private final androidx.lifecycle.ViewModelStore mViewModelStore;

    static {
        v0 = "androidx.lifecycle.ViewModelProvider.DefaultKey";
        androidx.lifecycle.ViewModelProvider.DEFAULT_KEY = v0; // static java.lang.String
        return;
    }

    public void ViewModelProvider(androidx.lifecycle.ViewModelStore p0, androidx.lifecycle.ViewModelProvider$Factory p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mFactory = v2; // androidx.lifecycle.ViewModelProvider$Factory
        v0.mViewModelStore = v1; // androidx.lifecycle.ViewModelStore
        return;
    }

    public void ViewModelProvider(androidx.lifecycle.ViewModelStoreOwner p0, androidx.lifecycle.ViewModelProvider$Factory p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // interface: androidx.lifecycle.ViewModelStoreOwner.getViewModelStore -> androidx.lifecycle.ViewModelStore
        result = androidx.lifecycle.ViewModelStoreOwner.getViewModelStore(v2);
        v0 = result;
        v1 = /* new androidx.lifecycle.ViewModelProvider(v0, v3); */ androidx.lifecycle.ViewModelProvider.<init>(v1, v0, v3);
        return;
    }

    public void method_27899() {
        v3 = this;
        v4 = v9;
        // virtual: java.lang.Class.getCanonicalName -> java.lang.String
        result = java.lang.Class.getCanonicalName(v4);
        v0 = result;
        if (v0 == null) goto L_0042;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // virtual: androidx.lifecycle.ViewModelProvider.get -> androidx.lifecycle.ViewModel
        result = androidx.lifecycle.ViewModelProvider.get(v3, v1, v4);
        v1 = result;
        return v1;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "Local and anonymous classes can not be ViewModels";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public void method_27900() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        // virtual: androidx.lifecycle.ViewModelStore.get -> androidx.lifecycle.ViewModel
        result = androidx.lifecycle.ViewModelStore.get(v0, v3);
        v0 = result;
        // virtual: java.lang.Class.isInstance -> boolean
        result = java.lang.Class.isInstance(v4, v0);
        v1 = result;
        if (v1 == null) goto L_0026;
        return v0;
        v1 = v2.mFactory; // androidx.lifecycle.ViewModelProvider$Factory
        // interface: androidx.lifecycle.ViewModelProvider$Factory.create -> androidx.lifecycle.ViewModel
        result = androidx.lifecycle.ViewModelProvider$Factory.create(v1, v4);
        v0 = result;
        v1 = v2.mViewModelStore; // androidx.lifecycle.ViewModelStore
        androidx.lifecycle.ViewModelStore.put(v1, v3, v0);
        return v0;
    }

}
