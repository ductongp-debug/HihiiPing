package androidx.transition;

// Decompiled from: Landroidx/transition/Scene;
public class Scene {


    // --- Instance Fields ---
    private android.content.Context mContext;
    private java.lang.Runnable mEnterAction;
    private java.lang.Runnable mExitAction;
    private android.view.View mLayout;
    private int mLayoutId;
    private android.view.ViewGroup mSceneRoot;

    public void Scene(android.view.ViewGroup p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mLayoutId = v0; // int
        v1.mSceneRoot = v2; // android.view.ViewGroup
        return;
    }

    private void Scene(android.view.ViewGroup p0, int p1, android.content.Context p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mLayoutId = v0; // int
        v1.mContext = v4; // android.content.Context
        v1.mSceneRoot = v2; // android.view.ViewGroup
        v1.mLayoutId = v3; // int
        return;
    }

    public void Scene(android.view.ViewGroup p0, android.view.View p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mLayoutId = v0; // int
        v1.mSceneRoot = v2; // android.view.ViewGroup
        v1.mLayout = v3; // android.view.View
        return;
    }

    static androidx.transition.Scene getCurrentScene(android.view.View p0) {
        v1 = p0;
        v0 = androidx.transition.R$id.transition_current_scene; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v1, v0);
        v0 = result;
        v0 = (androidx.transition.Scene) v0;
        return v0;
    }

    public static androidx.transition.Scene getSceneForLayout(android.view.ViewGroup p0, int p1, android.content.Context p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = androidx.transition.R$id.transition_scene_layoutid_cache; // static int
        // virtual: android.view.ViewGroup.getTag -> java.lang.Object
        result = android.view.ViewGroup.getTag(v3, v0);
        v0 = result;
        v0 = (android.util.SparseArray) v0;
        if (v0 != null) goto L_0036;
        v1 = new android.util.SparseArray();
        v1 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v1);
        v0 = v1;
        v1 = androidx.transition.R$id.transition_scene_layoutid_cache; // static int
        android.view.ViewGroup.setTag(v3, v1, v0);
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v4);
        v1 = result;
        v1 = (androidx.transition.Scene) v0;
        if (v1 == null) goto L_0048;
        return v1;
        v2 = new androidx.transition.Scene();
        v2 = /* new androidx.transition.Scene(v3, v4, v5); */ androidx.transition.Scene.<init>(v2, v3, v4, v5);
        v1 = v2;
        android.util.SparseArray.put(v0, v4, v1);
        return v1;
    }

    static void setCurrentScene(android.view.View p0, androidx.transition.Scene p1) {
        v1 = p0;
        v2 = p1;
        v0 = androidx.transition.R$id.transition_current_scene; // static int
        android.view.View.setTag(v1, v0, v2);
        return;
    }

    public void method_34288() {
        v3 = this;
        v0 = v3.mLayoutId; // int
        if (v0 > 0) goto L_0014;
        v0 = v3.mLayout; // android.view.View
        if (v0 == null) goto L_0054;
        // virtual: androidx.transition.Scene.getSceneRoot -> android.view.ViewGroup
        result = androidx.transition.Scene.getSceneRoot(v3);
        v0 = result;
        android.view.ViewGroup.removeAllViews(v0);
        v0 = v3.mLayoutId; // int
        if (v0 <= 0) goto L_0046;
        v0 = v3.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v1 = v3.mLayoutId; // int
        v2 = v3.mSceneRoot; // android.view.ViewGroup
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v2);
        goto L_0054;
        v0 = v3.mSceneRoot; // android.view.ViewGroup
        v1 = v3.mLayout; // android.view.View
        android.view.ViewGroup.addView(v0, v1);
        v0 = v3.mEnterAction; // java.lang.Runnable
        if (v0 == null) goto L_0062;
        java.lang.Runnable.run(v0);
        v0 = v3.mSceneRoot; // android.view.ViewGroup
        androidx.transition.Scene.setCurrentScene(v0, v3);
        return;
    }

    public void method_34289() {
        v1 = this;
        v0 = v1.mSceneRoot; // android.view.ViewGroup
        // static: androidx.transition.Scene.getCurrentScene -> androidx.transition.Scene
        result = androidx.transition.Scene.getCurrentScene(v0);
        v0 = result;
        if (v0 != v1) goto L_0022;
        v0 = v1.mExitAction; // java.lang.Runnable
        if (v0 == null) goto L_0022;
        java.lang.Runnable.run(v0);
        return;
    }

    public void method_34292() {
        v1 = this;
        v0 = v1.mSceneRoot; // android.view.ViewGroup
        return v0;
    }

     void method_34293() {
        v1 = this;
        v0 = v1.mLayoutId; // int
        if (v0 <= 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void method_34295() {
        v0 = this;
        v1 = v6;
        v0.mEnterAction = v1; // java.lang.Runnable
        return;
    }

    public void method_34296() {
        v0 = this;
        v1 = v6;
        v0.mExitAction = v1; // java.lang.Runnable
        return;
    }

}
