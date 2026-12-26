package androidx.core.app;

// Decompiled from: Landroidx/core/app/ComponentActivity;
public class ComponentActivity extends android.app.Activity implements androidx.lifecycle.LifecycleOwner, androidx.core.view.KeyEventDispatcher$Component {


    // --- Instance Fields ---
    private androidx.collection.SimpleArrayMap mExtraDataMap;
    private androidx.lifecycle.LifecycleRegistry mLifecycleRegistry;

    public void ComponentActivity() {
        v1 = this;
        v1 = /* new android.app.Activity(); */ android.app.Activity.<init>(v1);
        v0 = new androidx.collection.SimpleArrayMap();
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        v1.mExtraDataMap = v0; // androidx.collection.SimpleArrayMap
        v0 = new androidx.lifecycle.LifecycleRegistry();
        v0 = /* new androidx.lifecycle.LifecycleRegistry(v1); */ androidx.lifecycle.LifecycleRegistry.<init>(v0, v1);
        v1.mLifecycleRegistry = v0; // androidx.lifecycle.LifecycleRegistry
        return;
    }

    public void setPageMargin(int p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.core.app.ComponentActivity.getWindow -> android.view.Window
        result = androidx.core.app.ComponentActivity.getWindow(v2);
        v0 = result;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        // static: androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy -> boolean
        result = androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(v0, v3);
        v1 = result;
        if (v1 == null) goto L_002c;
        v1 = 1;
        return v1;
        // static: androidx.core.view.KeyEventDispatcher.dispatchKeyEvent -> boolean
        result = androidx.core.view.KeyEventDispatcher.dispatchKeyEvent(v2, v0, v2, v3);
        v1 = result;
        return v1;
    }

    public void setPageMarginDrawable(int p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.core.app.ComponentActivity.getWindow -> android.view.Window
        result = androidx.core.app.ComponentActivity.getWindow(v2);
        v0 = result;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        // static: androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy -> boolean
        result = androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(v0, v3);
        v1 = result;
        if (v1 == null) goto L_002c;
        v1 = 1;
        return v1;
        // super: android.app.Activity.dispatchKeyShortcutEvent -> boolean
        result = android.app.Activity.dispatchKeyShortcutEvent(v2, v3);
        v1 = result;
        return v1;
    }

    public void setPageTransformer(boolean p0, androidx.viewpager.widget.ViewPager$PageTransformer p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mExtraDataMap; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v0, v2);
        v0 = result;
        v0 = (androidx.core.app.ComponentActivity$ExtraData) v0;
        return v0;
    }

    public void setPageTransformer(boolean p0, androidx.viewpager.widget.ViewPager$PageTransformer p1, int p2) {
        v1 = this;
        v0 = v1.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        return v0;
    }

    protected void smoothScrollTo(int p0, int p1, int p2) {
        v0 = 1258;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    protected void ComponentActivity() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLifecycleRegistry; // androidx.lifecycle.LifecycleRegistry
        v1 = androidx.lifecycle.Lifecycle$State.CREATED; // static androidx.lifecycle.Lifecycle$State
        androidx.lifecycle.LifecycleRegistry.markState(v0, v1);
        android.app.Activity.onSaveInstanceState(v2, v3);
        return;
    }

    public void ComponentActivity() {
        v2 = this;
        v3 = v8;
        v0 = v2.mExtraDataMap; // androidx.collection.SimpleArrayMap
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v1 = result;
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v0, v1, v3);
        return;
    }

    public void ComponentActivity() {
        v1 = this;
        v2 = v7;
        // super: android.app.Activity.dispatchKeyEvent -> boolean
        result = android.app.Activity.dispatchKeyEvent(v1, v2);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: ComponentActivity$ExtraData ---
// Decompiled from: Landroidx/core/app/ComponentActivity$ExtraData;
public class ComponentActivity$ExtraData {


    public void ExtraData() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

}
