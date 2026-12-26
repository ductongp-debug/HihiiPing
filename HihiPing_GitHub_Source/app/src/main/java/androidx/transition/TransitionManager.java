package androidx.transition;

// Decompiled from: Landroidx/transition/TransitionManager;
public class TransitionManager {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;
    private static androidx.transition.Transition sDefaultTransition;
    static java.util.ArrayList sPendingTransitions;
    private static java.lang.ThreadLocal sRunningTransitions;

    // --- Instance Fields ---
    private androidx.collection.ArrayMap mScenePairTransitions;
    private androidx.collection.ArrayMap mSceneTransitions;

    static {
        v0 = "TransitionManager";
        androidx.transition.TransitionManager.LOG_TAG = v0; // static java.lang.String
        v0 = new androidx.transition.AutoTransition();
        v0 = /* new androidx.transition.AutoTransition(); */ androidx.transition.AutoTransition.<init>(v0);
        androidx.transition.TransitionManager.sDefaultTransition = v0; // static androidx.transition.Transition
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.transition.TransitionManager.sRunningTransitions = v0; // static java.lang.ThreadLocal
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        androidx.transition.TransitionManager.sPendingTransitions = v0; // static java.util.ArrayList
        return;
    }

    public void TransitionManager() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1.mSceneTransitions = v0; // androidx.collection.ArrayMap
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1.mScenePairTransitions = v0; // androidx.collection.ArrayMap
        return;
    }

    public static void beginDelayedTransition(android.view.ViewGroup p0) {
        v1 = p0;
        v0 = 0;
        androidx.transition.TransitionManager.beginDelayedTransition(v1, v0);
        return;
    }

    public static void beginDelayedTransition(android.view.ViewGroup p0, androidx.transition.Transition p1) {
        v2 = p0;
        v3 = p1;
        v0 = androidx.transition.TransitionManager.sPendingTransitions; // static java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v2);
        v0 = result;
        if (v0 != null) goto L_0052;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v2);
        v0 = result;
        if (v0 == null) goto L_0052;
        v0 = androidx.transition.TransitionManager.sPendingTransitions; // static java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        if (v3 != null) goto L_0036;
        v3 = androidx.transition.TransitionManager.sDefaultTransition; // static androidx.transition.Transition
        // virtual: androidx.transition.Transition.clone -> androidx.transition.Transition
        result = androidx.transition.Transition.clone(v3);
        v0 = result;
        androidx.transition.TransitionManager.sceneChangeSetup(v2, v0);
        v1 = 0;
        androidx.transition.Scene.setCurrentScene(v2, v1);
        androidx.transition.TransitionManager.sceneChangeRunTransition(v2, v0);
        return;
    }

    private static void changeScene(androidx.transition.Scene p0, androidx.transition.Transition p1) {
        v4 = p0;
        v5 = p1;
        // virtual: androidx.transition.Scene.getSceneRoot -> android.view.ViewGroup
        result = androidx.transition.Scene.getSceneRoot(v4);
        v0 = result;
        v1 = androidx.transition.TransitionManager.sPendingTransitions; // static java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v0);
        v1 = result;
        if (v1 != null) goto L_0076;
        if (v5 != null) goto L_002c;
        androidx.transition.Scene.enter(v4);
        goto L_0076;
        v1 = androidx.transition.TransitionManager.sPendingTransitions; // static java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v0);
        // virtual: androidx.transition.Transition.clone -> androidx.transition.Transition
        result = androidx.transition.Transition.clone(v5);
        v1 = result;
        // virtual: androidx.transition.Transition.setSceneRoot -> androidx.transition.Transition
        result = androidx.transition.Transition.setSceneRoot(v1, v0);
        // static: androidx.transition.Scene.getCurrentScene -> androidx.transition.Scene
        result = androidx.transition.Scene.getCurrentScene(v0);
        v2 = result;
        if (v2 == null) goto L_0064;
        // virtual: androidx.transition.Scene.isCreatedFromLayoutResource -> boolean
        result = androidx.transition.Scene.isCreatedFromLayoutResource(v2);
        v3 = result;
        if (v3 == null) goto L_0064;
        v3 = 1;
        androidx.transition.Transition.setCanRemoveViews(v1, v3);
        androidx.transition.TransitionManager.sceneChangeSetup(v0, v1);
        androidx.transition.Scene.enter(v4);
        androidx.transition.TransitionManager.sceneChangeRunTransition(v0, v1);
        return;
    }

    public static void endTransitions(android.view.ViewGroup p0) {
        v4 = p0;
        v0 = androidx.transition.TransitionManager.sPendingTransitions; // static java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v4);
        // static: androidx.transition.TransitionManager.getRunningTransitions -> androidx.collection.ArrayMap
        result = androidx.transition.TransitionManager.getRunningTransitions();
        v0 = result;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v4);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 == null) goto L_0064;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_0064;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v1, v0);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v2 = result;
        v2 = v2 + -1;
        if (v2 < 0) goto L_0064;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v2);
        v3 = result;
        v3 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.forceToEnd(v3, v4);
        v2 = v2 + -1;
        goto L_0048;
        return;
    }

    static androidx.collection.ArrayMap getRunningTransitions() {
        v0 = androidx.transition.TransitionManager.sRunningTransitions; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v0 = result;
        v0 = (java.lang.ref.WeakReference) v0;
        if (v0 == null) goto L_0026;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v1 = result;
        v1 = (androidx.collection.ArrayMap) v0;
        if (v1 == null) goto L_0026;
        return v1;
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        v2 = new java.lang.ref.WeakReference();
        v2 = /* new java.lang.ref.WeakReference(v1); */ java.lang.ref.WeakReference.<init>(v2, v1);
        v0 = v2;
        v2 = androidx.transition.TransitionManager.sRunningTransitions; // static java.lang.ThreadLocal
        java.lang.ThreadLocal.set(v2, v0);
        return v1;
    }

    private androidx.transition.Transition getTransition(androidx.transition.Scene p0) {
        v4 = this;
        v5 = p0;
        // virtual: androidx.transition.Scene.getSceneRoot -> android.view.ViewGroup
        result = androidx.transition.Scene.getSceneRoot(v5);
        v0 = result;
        if (v0 == null) goto L_0046;
        // static: androidx.transition.Scene.getCurrentScene -> androidx.transition.Scene
        result = androidx.transition.Scene.getCurrentScene(v0);
        v1 = result;
        if (v1 == null) goto L_0046;
        v2 = v4.mScenePairTransitions; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v2, v5);
        v2 = result;
        v2 = (androidx.collection.ArrayMap) v0;
        if (v2 == null) goto L_0046;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v2, v1);
        v3 = result;
        v3 = (androidx.transition.Transition) v0;
        if (v3 == null) goto L_0046;
        return v3;
        v1 = v4.mSceneTransitions; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v1, v5);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        if (v1 == null) goto L_005e;
        v2 = v1;
        goto L_0062;
        v2 = androidx.transition.TransitionManager.sDefaultTransition; // static androidx.transition.Transition
        return v2;
    }

    public static void go(androidx.transition.Scene p0) {
        v1 = p0;
        v0 = androidx.transition.TransitionManager.sDefaultTransition; // static androidx.transition.Transition
        androidx.transition.TransitionManager.changeScene(v1, v0);
        return;
    }

    public static void go(androidx.transition.Scene p0, androidx.transition.Transition p1) {
        v0 = p0;
        v1 = p1;
        androidx.transition.TransitionManager.changeScene(v0, v1);
        return;
    }

    private static void sceneChangeRunTransition(android.view.ViewGroup p0, androidx.transition.Transition p1) {
        v2 = p0;
        v3 = p1;
        if (v3 == null) goto L_002e;
        if (v2 == null) goto L_002e;
        v0 = new androidx.transition.TransitionManager$MultiListener();
        v0 = /* new androidx.transition.TransitionManager$MultiListener(v3, v2); */ androidx.transition.TransitionManager$MultiListener.<init>(v0, v3, v2);
        android.view.ViewGroup.addOnAttachStateChangeListener(v2, v0);
        // virtual: android.view.ViewGroup.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.ViewGroup.getViewTreeObserver(v2);
        v1 = result;
        android.view.ViewTreeObserver.addOnPreDrawListener(v1, v0);
        return;
    }

    private static void sceneChangeSetup(android.view.ViewGroup p0, androidx.transition.Transition p1) {
        v3 = p0;
        v4 = p1;
        // static: androidx.transition.TransitionManager.getRunningTransitions -> androidx.collection.ArrayMap
        result = androidx.transition.TransitionManager.getRunningTransitions();
        v0 = result;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 == null) goto L_0054;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        if (v1 <= 0) goto L_0054;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0054;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.pause(v2, v3);
        goto L_0034;
        if (v4 == null) goto L_0060;
        v1 = 1;
        androidx.transition.Transition.captureValues(v4, v3, v1);
        // static: androidx.transition.Scene.getCurrentScene -> androidx.transition.Scene
        result = androidx.transition.Scene.getCurrentScene(v3);
        v1 = result;
        if (v1 == null) goto L_0072;
        androidx.transition.Scene.exit(v1);
        return;
    }

    public void method_34659() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mScenePairTransitions; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v4);
        v0 = result;
        v0 = (androidx.collection.ArrayMap) v0;
        if (v0 != null) goto L_003a;
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        v0 = v1;
        v1 = v2.mScenePairTransitions; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v4, v0);
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v0, v3, v5);
        return;
    }

    public void method_34660() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mSceneTransitions; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v0, v2, v3);
        return;
    }

    public void method_34661() {
        v1 = this;
        v2 = v7;
        // direct: androidx.transition.TransitionManager.getTransition -> androidx.transition.Transition
        result = androidx.transition.TransitionManager.getTransition(v1, v2);
        v0 = result;
        androidx.transition.TransitionManager.changeScene(v2, v0);
        return;
    }

}
