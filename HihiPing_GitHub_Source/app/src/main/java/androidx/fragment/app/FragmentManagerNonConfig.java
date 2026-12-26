package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentManagerNonConfig;
public class FragmentManagerNonConfig {


    // --- Instance Fields ---
    private final java.util.List mChildNonConfigs;
    private final java.util.List mFragments;
    private final java.util.List mViewModelStores;

     void FragmentManagerNonConfig(java.util.List p0, java.util.List p1, java.util.List p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mFragments = v1; // java.util.List
        v0.mChildNonConfigs = v2; // java.util.List
        v0.mViewModelStores = v3; // java.util.List
        return;
    }

     void method_26847() {
        v1 = this;
        v0 = v1.mChildNonConfigs; // java.util.List
        return v0;
    }

     void method_26848() {
        v1 = this;
        v0 = v1.mFragments; // java.util.List
        return v0;
    }

     void method_26849() {
        v1 = this;
        v0 = v1.mViewModelStores; // java.util.List
        return v0;
    }

}
