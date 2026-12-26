package androidx.transition;

// Decompiled from: Landroidx/transition/FragmentTransitionSupport;
public class FragmentTransitionSupport extends androidx.fragment.app.FragmentTransitionImpl {


    public void FragmentTransitionSupport() {
        v0 = this;
        v0 = /* new androidx.fragment.app.FragmentTransitionImpl(); */ androidx.fragment.app.FragmentTransitionImpl.<init>(v0);
        return;
    }

    private static boolean hasSimpleTarget(androidx.transition.Transition p0) {
        v1 = p0;
        // virtual: androidx.transition.Transition.getTargetIds -> java.util.List
        result = androidx.transition.Transition.getTargetIds(v1);
        v0 = result;
        // static: androidx.transition.FragmentTransitionSupport.isNullOrEmpty -> boolean
        result = androidx.transition.FragmentTransitionSupport.isNullOrEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        // virtual: androidx.transition.Transition.getTargetNames -> java.util.List
        result = androidx.transition.Transition.getTargetNames(v1);
        v0 = result;
        // static: androidx.transition.FragmentTransitionSupport.isNullOrEmpty -> boolean
        result = androidx.transition.FragmentTransitionSupport.isNullOrEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        // virtual: androidx.transition.Transition.getTargetTypes -> java.util.List
        result = androidx.transition.Transition.getTargetTypes(v1);
        v0 = result;
        // static: androidx.transition.FragmentTransitionSupport.isNullOrEmpty -> boolean
        result = androidx.transition.FragmentTransitionSupport.isNullOrEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0042;
        goto L_0046;
        v0 = 0;
        goto L_0048;
        v0 = 1;
        return v0;
    }

    public void method_34027() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        if (v2 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v0, v3);
        return;
    }

    public void method_34028() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v6;
        v0 = (androidx.transition.Transition) v0;
        if (v0 != null) goto L_0018;
        return;
        v1 = (v0 instanceof androidx.transition.TransitionSet) ? 1 : 0;
        if (v1 == null) goto L_004a;
        v1 = v0;
        v1 = (androidx.transition.TransitionSet) v0;
        // virtual: androidx.transition.TransitionSet.getTransitionCount -> int
        result = androidx.transition.TransitionSet.getTransitionCount(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0048;
        // virtual: androidx.transition.TransitionSet.getTransitionAt -> androidx.transition.Transition
        result = androidx.transition.TransitionSet.getTransitionAt(v1, v3);
        v4 = result;
        androidx.transition.FragmentTransitionSupport.addTargets(v5, v4, v7);
        v3 = v3 + 1;
        goto L_0030;
        goto L_0090;
        // static: androidx.transition.FragmentTransitionSupport.hasSimpleTarget -> boolean
        result = androidx.transition.FragmentTransitionSupport.hasSimpleTarget(v0);
        v1 = result;
        if (v1 != null) goto L_0090;
        // virtual: androidx.transition.Transition.getTargets -> java.util.List
        result = androidx.transition.Transition.getTargets(v0);
        v1 = result;
        // static: androidx.transition.FragmentTransitionSupport.isNullOrEmpty -> boolean
        result = androidx.transition.FragmentTransitionSupport.isNullOrEmpty(v1);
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
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v0, v4);
        v3 = v3 + 1;
        goto L_0074;
        return;
    }

    public void method_34029() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v3;
        v0 = (androidx.transition.Transition) v0;
        androidx.transition.TransitionManager.beginDelayedTransition(v2, v0);
        return;
    }

    public void method_34031() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.transition.Transition) ? 1 : 0;
        return v0;
    }

    public void method_34032() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 == null) goto L_001c;
        v1 = v3;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.clone -> androidx.transition.Transition
        result = androidx.transition.Transition.clone(v1);
        v0 = result;
        return v0;
    }

    public void method_34036() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = 0;
        v1 = v7;
        v1 = (androidx.transition.Transition) v0;
        v2 = v8;
        v2 = (androidx.transition.Transition) v0;
        v3 = v9;
        v3 = (androidx.transition.Transition) v0;
        if (v1 == null) goto L_0052;
        if (v2 == null) goto L_0052;
        v4 = new androidx.transition.TransitionSet();
        v4 = /* new androidx.transition.TransitionSet(); */ androidx.transition.TransitionSet.<init>(v4);
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v4, v1);
        v4 = result;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v4, v2);
        v4 = result;
        v5 = 1;
        // virtual: androidx.transition.TransitionSet.setOrdering -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setOrdering(v4, v5);
        v0 = result;
        goto L_0060;
        if (v1 == null) goto L_005a;
        v0 = v1;
        goto L_0060;
        if (v2 == null) goto L_0060;
        v0 = v2;
        if (v3 == null) goto L_0080;
        v4 = new androidx.transition.TransitionSet();
        v4 = /* new androidx.transition.TransitionSet(); */ androidx.transition.TransitionSet.<init>(v4);
        if (v0 == null) goto L_0078;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v4, v0);
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v4, v3);
        return v4;
        return v0;
    }

    public void method_34037() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = new androidx.transition.TransitionSet();
        v0 = /* new androidx.transition.TransitionSet(); */ androidx.transition.TransitionSet.<init>(v0);
        if (v3 == null) goto L_002a;
        v1 = v3;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v0, v1);
        if (v4 == null) goto L_003a;
        v1 = v4;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v0, v1);
        if (v5 == null) goto L_004a;
        v1 = v5;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v0, v1);
        return v0;
    }

    public void method_34038() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        if (v2 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v0, v3);
        return;
    }

    public void method_34039() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v6;
        v0 = (androidx.transition.Transition) v0;
        v1 = (v0 instanceof androidx.transition.TransitionSet) ? 1 : 0;
        if (v1 == null) goto L_0048;
        v1 = v0;
        v1 = (androidx.transition.TransitionSet) v0;
        // virtual: androidx.transition.TransitionSet.getTransitionCount -> int
        result = androidx.transition.TransitionSet.getTransitionCount(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0046;
        // virtual: androidx.transition.TransitionSet.getTransitionAt -> androidx.transition.Transition
        result = androidx.transition.TransitionSet.getTransitionAt(v1, v3);
        v4 = result;
        androidx.transition.FragmentTransitionSupport.replaceTargets(v5, v4, v7, v8);
        v3 = v3 + 1;
        goto L_002e;
        goto L_00d2;
        // static: androidx.transition.FragmentTransitionSupport.hasSimpleTarget -> boolean
        result = androidx.transition.FragmentTransitionSupport.hasSimpleTarget(v0);
        v1 = result;
        if (v1 != null) goto L_00d2;
        // virtual: androidx.transition.Transition.getTargets -> java.util.List
        result = androidx.transition.Transition.getTargets(v0);
        v1 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v2 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v3 = result;
        if (v2 != v3) goto L_00d4;
        // interface: java.util.List.containsAll -> boolean
        result = java.util.List.containsAll(v1, v7);
        v2 = result;
        if (v2 == null) goto L_00d4;
        if (v8 != null) goto L_0084;
        v2 = 0;
        goto L_008c;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00aa;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v0, v4);
        v3 = v3 + 1;
        goto L_008e;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v3 = result;
        v3 = v3 + -1;
        if (v3 < 0) goto L_00d4;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v3);
        v4 = result;
        v4 = (android.view.View) v0;
        // virtual: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v0, v4);
        v3 = v3 + -1;
        goto L_00b6;
        return;
    }

    public void method_34040() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v3;
        v0 = (androidx.transition.Transition) v0;
        v1 = new androidx.transition.FragmentTransitionSupport$2();
        v1 = /* new androidx.transition.FragmentTransitionSupport$2(v2, v4, v5); */ androidx.transition.FragmentTransitionSupport$2.<init>(v1, v2, v4, v5);
        // virtual: androidx.transition.Transition.addListener -> androidx.transition.Transition
        result = androidx.transition.Transition.addListener(v0, v1);
        return;
    }

    public void method_34041() {
        v10 = this;
        v11 = v22;
        v12 = v23;
        v13 = v24;
        v14 = v25;
        v15 = v26;
        v16 = v27;
        v17 = v28;
        v0 = v11;
        v0 = (androidx.transition.Transition) v0;
        v9 = new androidx.transition.FragmentTransitionSupport$3();
        v1 = v9;
        v2 = v10;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        androidx.transition.FragmentTransitionSupport$3.<init>(v1, v2, v3, v4, v5, v6, v7, v8);
        // virtual: androidx.transition.Transition.addListener -> androidx.transition.Transition
        result = androidx.transition.Transition.addListener(v0, v9);
        return;
    }

    public void method_34042() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v3 == null) goto L_0026;
        v0 = v3;
        v0 = (androidx.transition.Transition) v0;
        v1 = new androidx.transition.FragmentTransitionSupport$4();
        v1 = /* new androidx.transition.FragmentTransitionSupport$4(v2, v4); */ androidx.transition.FragmentTransitionSupport$4.<init>(v1, v2, v4);
        androidx.transition.Transition.setEpicenterCallback(v0, v1);
        return;
    }

    public void method_34043() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v5 == null) goto L_0036;
        v0 = v4;
        v0 = (androidx.transition.Transition) v0;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        androidx.transition.FragmentTransitionSupport.getBoundsOnScreen(v3, v5, v1);
        v2 = new androidx.transition.FragmentTransitionSupport$1();
        v2 = /* new androidx.transition.FragmentTransitionSupport$1(v3, v1); */ androidx.transition.FragmentTransitionSupport$1.<init>(v2, v3, v1);
        androidx.transition.Transition.setEpicenterCallback(v0, v2);
        return;
    }

    public void method_34044() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v6;
        v0 = (androidx.transition.TransitionSet) v0;
        // virtual: androidx.transition.TransitionSet.getTargets -> java.util.List
        result = androidx.transition.TransitionSet.getTargets(v0);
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
        androidx.transition.FragmentTransitionSupport.bfsAddViewChildren(v1, v4);
        v3 = v3 + 1;
        goto L_002e;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v7);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v8, v7);
        androidx.transition.FragmentTransitionSupport.addTargets(v5, v0, v8);
        return;
    }

    public void method_34045() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v3;
        v0 = (androidx.transition.TransitionSet) v0;
        if (v0 == null) goto L_003c;
        // virtual: androidx.transition.TransitionSet.getTargets -> java.util.List
        result = androidx.transition.TransitionSet.getTargets(v0);
        v1 = result;
        java.util.List.clear(v1);
        // virtual: androidx.transition.TransitionSet.getTargets -> java.util.List
        result = androidx.transition.TransitionSet.getTargets(v0);
        v1 = result;
        // interface: java.util.List.addAll -> boolean
        result = java.util.List.addAll(v1, v5);
        androidx.transition.FragmentTransitionSupport.replaceTargets(v2, v0, v4, v5);
        return;
    }

    public void method_34046() {
        v2 = this;
        v3 = v8;
        if (v3 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = new androidx.transition.TransitionSet();
        v0 = /* new androidx.transition.TransitionSet(); */ androidx.transition.TransitionSet.<init>(v0);
        v1 = v3;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v0, v1);
        return v0;
    }

}
