package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentTransitionImpl;
public abstract class FragmentTransitionImpl {


    public void FragmentTransitionImpl() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    protected static void bfsAddViewChildren(java.util.List p0, android.view.View p1) {
        v8 = p0;
        v9 = p1;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v8);
        v0 = result;
        // static: androidx.fragment.app.FragmentTransitionImpl.containedBeforeIndex -> boolean
        result = androidx.fragment.app.FragmentTransitionImpl.containedBeforeIndex(v8, v9, v0);
        v1 = result;
        if (v1 == null) goto L_001e;
        return;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v8, v9);
        v1 = v0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v8);
        v2 = result;
        if (v1 >= v2) goto L_0080;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v8, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        v3 = (v2 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v3 == null) goto L_007a;
        v3 = v2;
        v3 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v3);
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_007a;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v3, v5);
        v6 = result;
        // static: androidx.fragment.app.FragmentTransitionImpl.containedBeforeIndex -> boolean
        result = androidx.fragment.app.FragmentTransitionImpl.containedBeforeIndex(v8, v6, v0);
        v7 = result;
        if (v7 != null) goto L_0074;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v8, v6);
        v5 = v5 + 1;
        goto L_0056;
        v1 = v1 + 1;
        goto L_0026;
        return;
    }

    private static boolean containedBeforeIndex(java.util.List p0, android.view.View p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 0;
        if (v0 >= v4) goto L_0028;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v0);
        v1 = result;
        if (v1 != v3) goto L_0022;
        v1 = 1;
        return v1;
        v0 = v0 + 1;
        goto L_000e;
        v0 = 0;
        return v0;
    }

    static java.lang.String findKeyForValue(java.util.Map p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // interface: java.util.Map.entrySet -> java.util.Set
        result = java.util.Map.entrySet(v3);
        v0 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0054;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v2 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v2);
        v2 = result;
        if (v2 == null) goto L_0052;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v1);
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    protected static boolean isNullOrEmpty(java.util.List p0) {
        v1 = p0;
        if (v1 == null) goto L_001a;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v1);
        v0 = result;
        if (v0 == null) goto L_0016;
        goto L_001a;
        v0 = 0;
        goto L_001c;
        v0 = 1;
        return v0;
    }

    public abstract void method_27265();

    public abstract void method_27266();

    public abstract void method_27267();

    public abstract void method_27269();

     void method_27270() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v0 = result;
        if (v0 != null) goto L_0064;
        v0 = (v6 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v0 == null) goto L_005e;
        v0 = v6;
        v0 = (android.view.ViewGroup) v0;
        // static: androidx.core.view.ViewGroupCompat.isTransitionGroup -> boolean
        result = androidx.core.view.ViewGroupCompat.isTransitionGroup(v0);
        v1 = result;
        if (v1 == null) goto L_003a;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v5, v0);
        goto L_005c;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_005c;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v2);
        v3 = result;
        androidx.fragment.app.FragmentTransitionImpl.captureTransitioningViews(v4, v5, v3);
        v2 = v2 + 1;
        goto L_0044;
        goto L_0064;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v5, v6);
        return;
    }

    public abstract void method_27271();

     void method_27274() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v0 = result;
        if (v0 != null) goto L_005a;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v7);
        v0 = result;
        if (v0 == null) goto L_002a;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v6, v0, v7);
        v1 = (v7 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_005a;
        v1 = v7;
        v1 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_005a;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v3);
        v4 = result;
        androidx.fragment.app.FragmentTransitionImpl.findNamedViews(v5, v6, v4);
        v3 = v3 + 1;
        goto L_0042;
        return;
    }

    protected void method_27275() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = 2;
        v0 = new int[v0];
        android.view.View.getLocationOnScreen(v7, v0);
        v1 = 0;
        v2 = v0[v0];
        v3 = 1;
        v4 = v0[v0];
        v1 = v0[v0];
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v7);
        v5 = result;
        v1 += v5;
        v3 = v0[v0];
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v7);
        v5 = result;
        v3 += v5;
        android.graphics.Rect.set(v8, v2, v4, v1, v3);
        return;
    }

    public abstract void method_27277();

    public abstract void method_27278();

     void method_27279() {
        v5 = this;
        v6 = v11;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v6);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0048;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v6, v2);
        v3 = result;
        v3 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v3);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        v4 = 0;
        androidx.core.view.ViewCompat.setTransitionName(v3, v4);
        v2 = v2 + 1;
        goto L_001c;
        return v0;
    }

    public abstract void method_27280();

    public abstract void method_27281();

    public abstract void method_27282();

     void method_27283() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = new androidx.fragment.app.FragmentTransitionImpl$3();
        v0 = /* new androidx.fragment.app.FragmentTransitionImpl$3(v1, v3, v4); */ androidx.fragment.app.FragmentTransitionImpl$3.<init>(v0, v1, v3, v4);
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v2, v0);
        return;
    }

    public abstract void method_27284();

    public abstract void method_27285();

    public abstract void method_27286();

     void method_27287() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = new androidx.fragment.app.FragmentTransitionImpl$2();
        v0 = /* new androidx.fragment.app.FragmentTransitionImpl$2(v1, v3, v4); */ androidx.fragment.app.FragmentTransitionImpl$2.<init>(v0, v1, v3, v4);
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v2, v0);
        return;
    }

     void method_27288() {
        v10 = this;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        v15 = v24;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v13);
        v7 = result;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v8 = v0;
        v0 = 0;
        if (v0 >= v7) goto L_00a0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v1);
        v2 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v8, v2);
        if (v2 != null) goto L_0052;
        goto L_009a;
        v3 = 0;
        androidx.core.view.ViewCompat.setTransitionName(v1, v3);
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v15, v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        v4 = 0;
        if (v4 >= v7) goto L_009a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v14, v4);
        v5 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v5);
        v5 = result;
        if (v5 == null) goto L_0094;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v13, v4);
        v5 = result;
        v5 = (android.view.View) v0;
        androidx.core.view.ViewCompat.setTransitionName(v5, v2);
        goto L_009a;
        v4 = v4 + 1;
        goto L_0068;
        v0 = v0 + 1;
        goto L_002e;
        v9 = new androidx.fragment.app.FragmentTransitionImpl$1();
        v0 = v9;
        v1 = v10;
        v2 = v7;
        v3 = v13;
        v4 = v14;
        v5 = v12;
        v6 = v8;
        androidx.fragment.app.FragmentTransitionImpl$1.<init>(v0, v1, v2, v3, v4, v5, v6);
        // static: androidx.fragment.app.OneShotPreDrawListener.add -> androidx.fragment.app.OneShotPreDrawListener
        result = androidx.fragment.app.OneShotPreDrawListener.add(v11, v9);
        return;
    }

    public abstract void method_27289();

    public abstract void method_27290();

    public abstract void method_27291();

}

// --- Inner/Anonymous class: FragmentTransitionImpl$1 ---
// Decompiled from: Landroidx/fragment/app/FragmentTransitionImpl$1;
 class FragmentTransitionImpl$1 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.fragment.app.FragmentTransitionImpl this$0;
    final java.util.ArrayList val$inNames;
    final int val$numSharedElements;
    final java.util.ArrayList val$outNames;
    final java.util.ArrayList val$sharedElementsIn;
    final java.util.ArrayList val$sharedElementsOut;

     void 1(androidx.fragment.app.FragmentTransitionImpl p0, int p1, java.util.ArrayList p2, java.util.ArrayList p3, java.util.ArrayList p4, java.util.ArrayList p5) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v6 = p5;
        v0.this$0 = v1; // androidx.fragment.app.FragmentTransitionImpl
        v0.val$numSharedElements = v2; // int
        v0.val$sharedElementsIn = v3; // java.util.ArrayList
        v0.val$inNames = v4; // java.util.ArrayList
        v0.val$sharedElementsOut = v5; // java.util.ArrayList
        v0.val$outNames = v6; // java.util.ArrayList
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_27241() {
        v3 = this;
        v0 = 0;
        v1 = v3.val$numSharedElements; // int
        if (v0 >= v1) goto L_0060;
        v1 = v3.val$sharedElementsIn; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        v2 = v3.val$inNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (java.lang.String) v0;
        androidx.core.view.ViewCompat.setTransitionName(v1, v2);
        v1 = v3.val$sharedElementsOut; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        v2 = v3.val$outNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (java.lang.String) v0;
        androidx.core.view.ViewCompat.setTransitionName(v1, v2);
        v0 = v0 + 1;
        goto L_0006;
        return;
    }

}

// --- Inner/Anonymous class: FragmentTransitionImpl$2 ---
// Decompiled from: Landroidx/fragment/app/FragmentTransitionImpl$2;
 class FragmentTransitionImpl$2 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.fragment.app.FragmentTransitionImpl this$0;
    final java.util.Map val$nameOverrides;
    final java.util.ArrayList val$sharedElementsIn;

     void 2(androidx.fragment.app.FragmentTransitionImpl p0, java.util.ArrayList p1, java.util.Map p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0.this$0 = v1; // androidx.fragment.app.FragmentTransitionImpl
        v0.val$sharedElementsIn = v2; // java.util.ArrayList
        v0.val$nameOverrides = v3; // java.util.Map
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_27245() {
        v5 = this;
        v0 = v5.val$sharedElementsIn; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004a;
        v2 = v5.val$sharedElementsIn; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v2);
        v3 = result;
        if (v3 == null) goto L_0044;
        v4 = v5.val$nameOverrides; // java.util.Map
        // static: androidx.fragment.app.FragmentTransitionImpl.findKeyForValue -> java.lang.String
        result = androidx.fragment.app.FragmentTransitionImpl.findKeyForValue(v4, v3);
        v4 = result;
        androidx.core.view.ViewCompat.setTransitionName(v2, v4);
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

}

// --- Inner/Anonymous class: FragmentTransitionImpl$3 ---
// Decompiled from: Landroidx/fragment/app/FragmentTransitionImpl$3;
 class FragmentTransitionImpl$3 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.fragment.app.FragmentTransitionImpl this$0;
    final java.util.Map val$nameOverrides;
    final java.util.ArrayList val$sharedElementsIn;

     void 3(androidx.fragment.app.FragmentTransitionImpl p0, java.util.ArrayList p1, java.util.Map p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0.this$0 = v1; // androidx.fragment.app.FragmentTransitionImpl
        v0.val$sharedElementsIn = v2; // java.util.ArrayList
        v0.val$nameOverrides = v3; // java.util.Map
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_27249() {
        v5 = this;
        v0 = v5.val$sharedElementsIn; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004a;
        v2 = v5.val$sharedElementsIn; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v2);
        v3 = result;
        v4 = v5.val$nameOverrides; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v4, v3);
        v4 = result;
        v4 = (java.lang.String) v0;
        androidx.core.view.ViewCompat.setTransitionName(v2, v4);
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

}
