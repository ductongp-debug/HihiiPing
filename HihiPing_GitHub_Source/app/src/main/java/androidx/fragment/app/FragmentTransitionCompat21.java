package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentTransitionCompat21;
 class FragmentTransitionCompat21 extends androidx.fragment.app.FragmentTransitionImpl {


     void FragmentTransitionCompat21() {
        v0 = this;
        v0 = /* new androidx.fragment.app.FragmentTransitionImpl(); */ androidx.fragment.app.FragmentTransitionImpl.<init>(v0);
        return;
    }

    private static boolean hasSimpleTarget(android.transition.Transition p0) {
        v1 = p0;
        // virtual: android.transition.Transition.getTargetIds -> java.util.List
        result = android.transition.Transition.getTargetIds(v1);
        v0 = result;
        // static: androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty -> boolean
        result = androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        // virtual: android.transition.Transition.getTargetNames -> java.util.List
        result = android.transition.Transition.getTargetNames(v1);
        v0 = result;
        // static: androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty -> boolean
        result = androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        // virtual: android.transition.Transition.getTargetTypes -> java.util.List
        result = android.transition.Transition.getTargetTypes(v1);
        v0 = result;
        // static: androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty -> boolean
        result = androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0042;
        goto L_0046;
        v0 = 0;
        goto L_0048;
        v0 = 1;
        return v0;
    }

    public void method_27207() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        if (v2 == null) goto L_001c;
        v0 = v2;
        v0 = (android.transition.Transition) v0;
        // virtual: android.transition.Transition.addTarget -> android.transition.Transition
        result = android.transition.Transition.addTarget(v0, v3);
        return;
    }

    public void method_27208() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v6;
        v0 = (android.transition.Transition) v0;
        if (v0 != null) goto L_0018;
        return;
        v1 = (v0 instanceof android.transition.TransitionSet) ? 1 : 0;
        if (v1 == null) goto L_004a;
        v1 = v0;
        v1 = (android.transition.TransitionSet) v0;
        // virtual: android.transition.TransitionSet.getTransitionCount -> int
        result = android.transition.TransitionSet.getTransitionCount(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0048;
        // virtual: android.transition.TransitionSet.getTransitionAt -> android.transition.Transition
        result = android.transition.TransitionSet.getTransitionAt(v1, v3);
        v4 = result;
        androidx.fragment.app.FragmentTransitionCompat21.addTargets(v5, v4, v7);
        v3 = v3 + 1;
        goto L_0030;
        goto L_0090;
        // static: androidx.fragment.app.FragmentTransitionCompat21.hasSimpleTarget -> boolean
        result = androidx.fragment.app.FragmentTransitionCompat21.hasSimpleTarget(v0);
        v1 = result;
        if (v1 != null) goto L_0090;
        // virtual: android.transition.Transition.getTargets -> java.util.List
        result = android.transition.Transition.getTargets(v0);
        v1 = result;
        // static: androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty -> boolean
        result = androidx.fragment.app.FragmentTransitionCompat21.isNullOrEmpty(v1);
        v2 = result;
        if (v2 == null) goto L_0092;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0092;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        // virtual: android.transition.Transition.addTarget -> android.transition.Transition
        result = android.transition.Transition.addTarget(v0, v4);
        v3 = v3 + 1;
        goto L_0074;
        return;
    }

    public void method_27209() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v3;
        v0 = (android.transition.Transition) v0;
        android.transition.TransitionManager.beginDelayedTransition(v2, v0);
        return;
    }

    public void method_27211() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof android.transition.Transition) ? 1 : 0;
        return v0;
    }

    public void method_27212() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 == null) goto L_001c;
        v1 = v3;
        v1 = (android.transition.Transition) v0;
        // virtual: android.transition.Transition.clone -> android.transition.Transition
        result = android.transition.Transition.clone(v1);
        v0 = result;
        return v0;
    }

    public void method_27216() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = 0;
        v1 = v7;
        v1 = (android.transition.Transition) v0;
        v2 = v8;
        v2 = (android.transition.Transition) v0;
        v3 = v9;
        v3 = (android.transition.Transition) v0;
        if (v1 == null) goto L_0052;
        if (v2 == null) goto L_0052;
        v4 = new android.transition.TransitionSet();
        v4 = /* new android.transition.TransitionSet(); */ android.transition.TransitionSet.<init>(v4);
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v4, v1);
        v4 = result;
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v4, v2);
        v4 = result;
        v5 = 1;
        // virtual: android.transition.TransitionSet.setOrdering -> android.transition.TransitionSet
        result = android.transition.TransitionSet.setOrdering(v4, v5);
        v0 = result;
        goto L_0060;
        if (v1 == null) goto L_005a;
        v0 = v1;
        goto L_0060;
        if (v2 == null) goto L_0060;
        v0 = v2;
        if (v3 == null) goto L_0080;
        v4 = new android.transition.TransitionSet();
        v4 = /* new android.transition.TransitionSet(); */ android.transition.TransitionSet.<init>(v4);
        if (v0 == null) goto L_0078;
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v4, v0);
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v4, v3);
        return v4;
        return v0;
    }

    public void method_27217() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = new android.transition.TransitionSet();
        v0 = /* new android.transition.TransitionSet(); */ android.transition.TransitionSet.<init>(v0);
        if (v3 == null) goto L_002a;
        v1 = v3;
        v1 = (android.transition.Transition) v0;
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v0, v1);
        if (v4 == null) goto L_003a;
        v1 = v4;
        v1 = (android.transition.Transition) v0;
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v0, v1);
        if (v5 == null) goto L_004a;
        v1 = v5;
        v1 = (android.transition.Transition) v0;
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v0, v1);
        return v0;
    }

    public void method_27218() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        if (v2 == null) goto L_001c;
        v0 = v2;
        v0 = (android.transition.Transition) v0;
        // virtual: android.transition.Transition.removeTarget -> android.transition.Transition
        result = android.transition.Transition.removeTarget(v0, v3);
        return;
    }

    public void method_27219() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v6;
        v0 = (android.transition.Transition) v0;
        v1 = (v0 instanceof android.transition.TransitionSet) ? 1 : 0;
        if (v1 == null) goto L_0048;
        v1 = v0;
        v1 = (android.transition.TransitionSet) v0;
        // virtual: android.transition.TransitionSet.getTransitionCount -> int
        result = android.transition.TransitionSet.getTransitionCount(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0046;
        // virtual: android.transition.TransitionSet.getTransitionAt -> android.transition.Transition
        result = android.transition.TransitionSet.getTransitionAt(v1, v3);
        v4 = result;
        androidx.fragment.app.FragmentTransitionCompat21.replaceTargets(v5, v4, v7, v8);
        v3 = v3 + 1;
        goto L_002e;
        goto L_00d6;
        // static: androidx.fragment.app.FragmentTransitionCompat21.hasSimpleTarget -> boolean
        result = androidx.fragment.app.FragmentTransitionCompat21.hasSimpleTarget(v0);
        v1 = result;
        if (v1 != null) goto L_00d6;
        // virtual: android.transition.Transition.getTargets -> java.util.List
        result = android.transition.Transition.getTargets(v0);
        v1 = result;
        if (v1 == null) goto L_00d8;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v2 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v3 = result;
        if (v2 != v3) goto L_00d8;
        // interface: java.util.List.containsAll -> boolean
        result = java.util.List.containsAll(v1, v7);
        v2 = result;
        if (v2 == null) goto L_00d8;
        if (v8 != null) goto L_0088;
        v2 = 0;
        goto L_0090;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00ae;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        // virtual: android.transition.Transition.addTarget -> android.transition.Transition
        result = android.transition.Transition.addTarget(v0, v4);
        v3 = v3 + 1;
        goto L_0092;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v3 = result;
        v3 = v3 + -1;
        if (v3 < 0) goto L_00d8;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        // virtual: android.transition.Transition.removeTarget -> android.transition.Transition
        result = android.transition.Transition.removeTarget(v0, v4);
        v3 = v3 + -1;
        goto L_00ba;
        return;
    }

    public void method_27220() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v3;
        v0 = (android.transition.Transition) v0;
        v1 = new androidx.fragment.app.FragmentTransitionCompat21$2();
        v1 = /* new androidx.fragment.app.FragmentTransitionCompat21$2(v2, v4, v5); */ androidx.fragment.app.FragmentTransitionCompat21$2.<init>(v1, v2, v4, v5);
        // virtual: android.transition.Transition.addListener -> android.transition.Transition
        result = android.transition.Transition.addListener(v0, v1);
        return;
    }

    public void method_27221() {
        v10 = this;
        v11 = v22;
        v12 = v23;
        v13 = v24;
        v14 = v25;
        v15 = v26;
        v16 = v27;
        v17 = v28;
        v0 = v11;
        v0 = (android.transition.Transition) v0;
        v9 = new androidx.fragment.app.FragmentTransitionCompat21$3();
        v1 = v9;
        v2 = v10;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        androidx.fragment.app.FragmentTransitionCompat21$3.<init>(v1, v2, v3, v4, v5, v6, v7, v8);
        // virtual: android.transition.Transition.addListener -> android.transition.Transition
        result = android.transition.Transition.addListener(v0, v9);
        return;
    }

    public void method_27222() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v3 == null) goto L_0026;
        v0 = v3;
        v0 = (android.transition.Transition) v0;
        v1 = new androidx.fragment.app.FragmentTransitionCompat21$4();
        v1 = /* new androidx.fragment.app.FragmentTransitionCompat21$4(v2, v4); */ androidx.fragment.app.FragmentTransitionCompat21$4.<init>(v1, v2, v4);
        android.transition.Transition.setEpicenterCallback(v0, v1);
        return;
    }

    public void method_27223() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v5 == null) goto L_0036;
        v0 = v4;
        v0 = (android.transition.Transition) v0;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        androidx.fragment.app.FragmentTransitionCompat21.getBoundsOnScreen(v3, v5, v1);
        v2 = new androidx.fragment.app.FragmentTransitionCompat21$1();
        v2 = /* new androidx.fragment.app.FragmentTransitionCompat21$1(v3, v1); */ androidx.fragment.app.FragmentTransitionCompat21$1.<init>(v2, v3, v1);
        android.transition.Transition.setEpicenterCallback(v0, v2);
        return;
    }

    public void method_27224() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v6;
        v0 = (android.transition.TransitionSet) v0;
        // virtual: android.transition.TransitionSet.getTargets -> java.util.List
        result = android.transition.TransitionSet.getTargets(v0);
        v1 = result;
        java.util.List.clear(v1);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_004a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        androidx.fragment.app.FragmentTransitionCompat21.bfsAddViewChildren(v1, v4);
        v3 = v3 + 1;
        goto L_002e;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v7);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v8, v7);
        androidx.fragment.app.FragmentTransitionCompat21.addTargets(v5, v0, v8);
        return;
    }

    public void method_27225() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v3;
        v0 = (android.transition.TransitionSet) v0;
        if (v0 == null) goto L_003c;
        // virtual: android.transition.TransitionSet.getTargets -> java.util.List
        result = android.transition.TransitionSet.getTargets(v0);
        v1 = result;
        java.util.List.clear(v1);
        // virtual: android.transition.TransitionSet.getTargets -> java.util.List
        result = android.transition.TransitionSet.getTargets(v0);
        v1 = result;
        // interface: java.util.List.addAll -> boolean
        result = java.util.List.addAll(v1, v5);
        androidx.fragment.app.FragmentTransitionCompat21.replaceTargets(v2, v0, v4, v5);
        return;
    }

    public void method_27226() {
        v2 = this;
        v3 = v8;
        if (v3 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = new android.transition.TransitionSet();
        v0 = /* new android.transition.TransitionSet(); */ android.transition.TransitionSet.<init>(v0);
        v1 = v3;
        v1 = (android.transition.Transition) v0;
        // virtual: android.transition.TransitionSet.addTransition -> android.transition.TransitionSet
        result = android.transition.TransitionSet.addTransition(v0, v1);
        return v0;
    }

}
