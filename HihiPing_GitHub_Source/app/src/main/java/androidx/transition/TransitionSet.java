package androidx.transition;

// Decompiled from: Landroidx/transition/TransitionSet;
public class TransitionSet extends androidx.transition.Transition {

    // --- Static Fields ---
    private static final int FLAG_CHANGE_EPICENTER;
    private static final int FLAG_CHANGE_INTERPOLATOR;
    private static final int FLAG_CHANGE_PATH_MOTION;
    private static final int FLAG_CHANGE_PROPAGATION;
    public static final int ORDERING_SEQUENTIAL;
    public static final int ORDERING_TOGETHER;

    // --- Instance Fields ---
    private int mChangeFlags;
     int mCurrentListeners;
    private boolean mPlayTogether;
     boolean mStarted;
    private java.util.ArrayList mTransitions;

    public void TransitionSet() {
        v1 = this;
        v1 = /* new androidx.transition.Transition(); */ androidx.transition.Transition.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTransitions = v0; // java.util.ArrayList
        v0 = 1;
        v1.mPlayTogether = v0; // boolean
        v0 = 0;
        v1.mStarted = v0; // boolean
        v1.mChangeFlags = v0; // int
        return;
    }

    public void TransitionSet(android.content.Context p0, android.util.AttributeSet p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v4 = /* new androidx.transition.Transition(v5, v6); */ androidx.transition.Transition.<init>(v4, v5, v6);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v4.mTransitions = v0; // java.util.ArrayList
        v0 = 1;
        v4.mPlayTogether = v0; // boolean
        v0 = 0;
        v4.mStarted = v0; // boolean
        v4.mChangeFlags = v0; // int
        v1 = androidx.transition.Styleable.TRANSITION_SET; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v1);
        v1 = result;
        v2 = v6;
        v2 = (android.content.res.XmlResourceParser) v0;
        v3 = "transitionOrdering";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v1, v2, v3, v0, v0);
        v0 = result;
        // virtual: androidx.transition.TransitionSet.setOrdering -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setOrdering(v4, v0);
        android.content.res.TypedArray.recycle(v1);
        return;
    }

    private void setupStartEndListeners() {
        v3 = this;
        v0 = new androidx.transition.TransitionSet$TransitionSetListener();
        v0 = /* new androidx.transition.TransitionSet$TransitionSetListener(v3); */ androidx.transition.TransitionSet$TransitionSetListener.<init>(v0, v3);
        v1 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_003a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.addListener -> androidx.transition.Transition
        result = androidx.transition.Transition.addListener(v2, v0);
        goto L_001a;
        v1 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v3.mCurrentListeners = v1; // int
        return;
    }

    public void method_34751() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.addListener -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addListener(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34752() {
        v1 = this;
        v2 = v7;
        // super: androidx.transition.Transition.addListener -> androidx.transition.Transition
        result = androidx.transition.Transition.addListener(v1, v2);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34753() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.addTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34754() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.addTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34755() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.addTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34756() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.addTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34757() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34758() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34759() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34760() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34761() {
        v5 = this;
        v6 = v11;
        v0 = v5.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v6);
        v6.mParent = v5; // androidx.transition.TransitionSet
        v0 = v5.mDuration; // long
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 < 0) goto L_0030;
        v0 = v5.mDuration; // long
        // virtual: androidx.transition.Transition.setDuration -> androidx.transition.Transition
        result = androidx.transition.Transition.setDuration(v6, v0, v1);
        v0 = v5.mChangeFlags; // int
        v0 = v0 & 1;
        if (v0 == null) goto L_004a;
        // virtual: androidx.transition.TransitionSet.getInterpolator -> android.animation.TimeInterpolator
        result = androidx.transition.TransitionSet.getInterpolator(v5);
        v0 = result;
        // virtual: androidx.transition.Transition.setInterpolator -> androidx.transition.Transition
        result = androidx.transition.Transition.setInterpolator(v6, v0);
        v0 = v5.mChangeFlags; // int
        v0 = v0 & 2;
        if (v0 == null) goto L_0064;
        // virtual: androidx.transition.TransitionSet.getPropagation -> androidx.transition.TransitionPropagation
        result = androidx.transition.TransitionSet.getPropagation(v5);
        v0 = result;
        androidx.transition.Transition.setPropagation(v6, v0);
        v0 = v5.mChangeFlags; // int
        v0 = v0 & 4;
        if (v0 == null) goto L_007e;
        // virtual: androidx.transition.TransitionSet.getPathMotion -> androidx.transition.PathMotion
        result = androidx.transition.TransitionSet.getPathMotion(v5);
        v0 = result;
        androidx.transition.Transition.setPathMotion(v6, v0);
        v0 = v5.mChangeFlags; // int
        v0 = v0 & 8;
        if (v0 == null) goto L_0098;
        // virtual: androidx.transition.TransitionSet.getEpicenterCallback -> androidx.transition.Transition$EpicenterCallback
        result = androidx.transition.TransitionSet.getEpicenterCallback(v5);
        v0 = result;
        androidx.transition.Transition.setEpicenterCallback(v6, v0);
        return v5;
    }

    protected void method_34762() {
        v3 = this;
        androidx.transition.Transition.cancel(v3);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0038;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.cancel(v2);
        v1 = v1 + 1;
        goto L_0018;
        return;
    }

    public void method_34763() {
        v3 = this;
        v4 = v9;
        v0 = v4.view; // android.view.View
        // virtual: androidx.transition.TransitionSet.isValidTarget -> boolean
        result = androidx.transition.TransitionSet.isValidTarget(v3, v0);
        v0 = result;
        if (v0 == null) goto L_005e;
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_005e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        v2 = v4.view; // android.view.View
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v1, v2);
        v2 = result;
        if (v2 == null) goto L_005c;
        androidx.transition.Transition.captureEndValues(v1, v4);
        v2 = v4.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        goto L_0024;
        return;
    }

     void method_34764() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.capturePropagationValues(v3, v4);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.capturePropagationValues(v2, v4);
        v1 = v1 + 1;
        goto L_001c;
        return;
    }

    public void method_34765() {
        v3 = this;
        v4 = v9;
        v0 = v4.view; // android.view.View
        // virtual: androidx.transition.TransitionSet.isValidTarget -> boolean
        result = androidx.transition.TransitionSet.isValidTarget(v3, v0);
        v0 = result;
        if (v0 == null) goto L_005e;
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_005e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        v2 = v4.view; // android.view.View
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v1, v2);
        v2 = result;
        if (v2 == null) goto L_005c;
        androidx.transition.Transition.captureStartValues(v1, v4);
        v2 = v4.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        goto L_0024;
        return;
    }

    public void method_34766() {
        v4 = this;
        // super: androidx.transition.Transition.clone -> androidx.transition.Transition
        result = androidx.transition.Transition.clone(v4);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v0.mTransitions = v1; // java.util.ArrayList
        v1 = v4.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0054;
        v3 = v4.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.clone -> androidx.transition.Transition
        result = androidx.transition.Transition.clone(v3);
        v3 = result;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v0, v3);
        v2 = v2 + 1;
        goto L_002c;
        return v0;
    }

    public void method_34767() {
        v1 = this;
        // virtual: androidx.transition.TransitionSet.clone -> androidx.transition.Transition
        result = androidx.transition.TransitionSet.clone(v1);
        v0 = result;
        return v0;
    }

    protected void method_34768() {
        v12 = this;
        v13 = v22;
        v14 = v23;
        v15 = v24;
        v16 = v25;
        v17 = v26;
        v0 = v12;
        // virtual: androidx.transition.TransitionSet.getStartDelay -> long
        result = androidx.transition.TransitionSet.getStartDelay(v12);
        v1 = result;
        v3 = v0.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_009a;
        v5 = v0.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (androidx.transition.Transition) v0;
        v6 = 0L;
        v8 = cmp-long(v1, v6);
        if (v8 <= 0) goto L_007e;
        v8 = v0.mPlayTogether; // boolean
        if (v8 != null) goto L_005c;
        if (v4 != null) goto L_007e;
        // virtual: androidx.transition.Transition.getStartDelay -> long
        result = androidx.transition.Transition.getStartDelay(v5);
        v8 = result;
        v10 = cmp-long(v8, v6);
        if (v10 <= 0) goto L_0078;
        v6 = v1 + v8;
        // virtual: androidx.transition.Transition.setStartDelay -> androidx.transition.Transition
        result = androidx.transition.Transition.setStartDelay(v5, v6, v7);
        goto L_007e;
        // virtual: androidx.transition.Transition.setStartDelay -> androidx.transition.Transition
        result = androidx.transition.Transition.setStartDelay(v5, v1, v2);
        v6 = v5;
        v7 = v13;
        v8 = v14;
        v9 = v15;
        v10 = v16;
        v11 = v17;
        androidx.transition.Transition.createAnimators(v6, v7, v8, v9, v10, v11);
        v4 = v4 + 1;
        goto L_0030;
        return;
    }

    public void method_34770() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v1, v3, v4);
        v0 = v0 + 1;
        goto L_000e;
        // super: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_34771() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v1, v3, v4);
        v0 = v0 + 1;
        goto L_000e;
        // super: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_34772() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v1, v3, v4);
        v0 = v0 + 1;
        goto L_000e;
        // super: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_34773() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v1, v3, v4);
        v0 = v0 + 1;
        goto L_000e;
        // super: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v2, v3, v4);
        v0 = result;
        return v0;
    }

     void method_34774() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.forceToEnd(v3, v4);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.forceToEnd(v2, v4);
        v1 = v1 + 1;
        goto L_001c;
        return;
    }

    public void method_34778() {
        v1 = this;
        v0 = v1.mPlayTogether; // boolean
        v0 = v0 ^ 1;
        return v0;
    }

    public void method_34783() {
        v1 = this;
        v2 = v7;
        if (v2 < 0) goto L_0030;
        v0 = v1.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v2 < v0) goto L_001e;
        goto L_0030;
        v0 = v1.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v0 = result;
        v0 = (androidx.transition.Transition) v0;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_34784() {
        v1 = this;
        v0 = v1.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
    }

    public void method_34787() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.pause(v3, v4);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.pause(v2, v4);
        v1 = v1 + 1;
        goto L_001c;
        return;
    }

    public void method_34788() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.removeListener -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.removeListener(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34789() {
        v1 = this;
        v2 = v7;
        // super: androidx.transition.Transition.removeListener -> androidx.transition.Transition
        result = androidx.transition.Transition.removeListener(v1, v2);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34790() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.removeTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.removeTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34791() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.removeTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.removeTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34792() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.removeTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.removeTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34793() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.removeTarget -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.removeTarget(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34794() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34795() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34796() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34797() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0036;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v1, v3);
        v0 = v0 + 1;
        goto L_000a;
        // super: androidx.transition.Transition.removeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.removeTarget(v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34798() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        v0 = 0;
        v2.mParent = v0; // androidx.transition.TransitionSet
        return v1;
    }

    public void method_34799() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.resume(v3, v4);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.resume(v2, v4);
        v1 = v1 + 1;
        goto L_001c;
        return;
    }

    protected void method_34800() {
        v4 = this;
        v0 = v4.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        androidx.transition.TransitionSet.start(v4);
        androidx.transition.TransitionSet.end(v4);
        return;
        androidx.transition.TransitionSet.setupStartEndListeners(v4);
        v0 = v4.mPlayTogether; // boolean
        if (v0 != null) goto L_009a;
        v0 = 1;
        v1 = v4.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_007c;
        v1 = v4.mTransitions; // java.util.ArrayList
        v2 = v0 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v2);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        v2 = v4.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        v3 = new androidx.transition.TransitionSet$1();
        v3 = /* new androidx.transition.TransitionSet$1(v4, v2); */ androidx.transition.TransitionSet$1.<init>(v3, v4, v2);
        // virtual: androidx.transition.Transition.addListener -> androidx.transition.Transition
        result = androidx.transition.Transition.addListener(v1, v3);
        v0 = v0 + 1;
        goto L_0032;
        v0 = v4.mTransitions; // java.util.ArrayList
        v1 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v1);
        v0 = result;
        v0 = (androidx.transition.Transition) v0;
        if (v0 == null) goto L_0098;
        androidx.transition.Transition.runAnimators(v0);
        goto L_00c6;
        v0 = v4.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_00c6;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.runAnimators(v1);
        goto L_00a6;
        return;
    }

     void method_34801() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.setCanRemoveViews(v3, v4);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.setCanRemoveViews(v2, v4);
        v1 = v1 + 1;
        goto L_001c;
        return;
    }

    public void method_34802() {
        v0 = this;
        v1 = v0;
        // virtual: androidx.transition.TransitionSet.setDuration -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setDuration(v0, v1, v2);
        v1 = result;
        return v1;
    }

    public void method_34803() {
        v5 = this;
        v6 = v0;
        // super: androidx.transition.Transition.setDuration -> androidx.transition.Transition
        result = androidx.transition.Transition.setDuration(v5, v6, v7);
        v0 = v5.mDuration; // long
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 < 0) goto L_004c;
        v0 = v5.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004c;
        v2 = v5.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.setDuration -> androidx.transition.Transition
        result = androidx.transition.Transition.setDuration(v2, v6, v7);
        v1 = v1 + 1;
        goto L_002c;
        return v5;
    }

    public void method_34804() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.setEpicenterCallback(v3, v4);
        v0 = v3.mChangeFlags; // int
        v0 = v0 | 8;
        v3.mChangeFlags = v0; // int
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0048;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.setEpicenterCallback(v2, v4);
        v1 = v1 + 1;
        goto L_0028;
        return;
    }

    public void method_34805() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.setInterpolator -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setInterpolator(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_34806() {
        v3 = this;
        v4 = v9;
        v0 = v3.mChangeFlags; // int
        v0 = v0 | 1;
        v3.mChangeFlags = v0; // int
        v0 = v3.mTransitions; // java.util.ArrayList
        if (v0 == null) goto L_0046;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0046;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.setInterpolator -> androidx.transition.Transition
        result = androidx.transition.Transition.setInterpolator(v2, v4);
        v1 = v1 + 1;
        goto L_0026;
        // super: androidx.transition.Transition.setInterpolator -> androidx.transition.Transition
        result = androidx.transition.Transition.setInterpolator(v3, v4);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

    public void method_34807() {
        v3 = this;
        v4 = v9;
        switch (v4) { /* packed/sparse-switch */ }
        v0 = new android.util.AndroidRuntimeException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Invalid parameter for TransitionSet ordering: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new android.util.AndroidRuntimeException(v1); */ android.util.AndroidRuntimeException.<init>(v0, v1);
        throw v0;
        v0 = 0;
        v3.mPlayTogether = v0; // boolean
        goto L_004e;
        v0 = 1;
        v3.mPlayTogether = v0; // boolean
        return v3;
        v0 = v0;
        v0 = (byte) v0;
        v0 = "str_589824";
    }

    public void method_34808() {
        v2 = this;
        v3 = v8;
        androidx.transition.Transition.setPathMotion(v2, v3);
        v0 = v2.mChangeFlags; // int
        v0 = v0 | 4;
        v2.mChangeFlags = v0; // int
        v0 = 0;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0048;
        v1 = v2.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.setPathMotion(v1, v3);
        v0 = v0 + 1;
        goto L_001c;
        return;
    }

    public void method_34809() {
        v3 = this;
        v4 = v9;
        androidx.transition.Transition.setPropagation(v3, v4);
        v0 = v3.mChangeFlags; // int
        v0 = v0 | 2;
        v3.mChangeFlags = v0; // int
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0048;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        androidx.transition.Transition.setPropagation(v2, v4);
        v1 = v1 + 1;
        goto L_0028;
        return;
    }

     void method_34810() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.transition.TransitionSet.setSceneRoot -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setSceneRoot(v0, v1);
        v1 = result;
        return v1;
    }

     void method_34811() {
        v3 = this;
        v4 = v9;
        // super: androidx.transition.Transition.setSceneRoot -> androidx.transition.Transition
        result = androidx.transition.Transition.setSceneRoot(v3, v4);
        v0 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003c;
        v2 = v3.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.transition.Transition) v0;
        // virtual: androidx.transition.Transition.setSceneRoot -> androidx.transition.Transition
        result = androidx.transition.Transition.setSceneRoot(v2, v4);
        v1 = v1 + 1;
        goto L_001c;
        return v3;
    }

    public void method_34812() {
        v0 = this;
        v1 = v0;
        // virtual: androidx.transition.TransitionSet.setStartDelay -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setStartDelay(v0, v1, v2);
        v1 = result;
        return v1;
    }

    public void method_34813() {
        v1 = this;
        v2 = v0;
        // super: androidx.transition.Transition.setStartDelay -> androidx.transition.Transition
        result = androidx.transition.Transition.setStartDelay(v1, v2, v3);
        v0 = result;
        v0 = (androidx.transition.TransitionSet) v0;
        return v0;
    }

     void method_34816() {
        v6 = this;
        v7 = v12;
        // super: androidx.transition.Transition.toString -> java.lang.String
        result = androidx.transition.Transition.toString(v6, v7);
        v0 = result;
        v1 = 0;
        v2 = v6.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_008e;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        v3 = "\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v6.mTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.transition.Transition) v0;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        v5 = "  ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // virtual: androidx.transition.Transition.toString -> java.lang.String
        result = androidx.transition.Transition.toString(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = v1 + 1;
        goto L_0012;
        return v0;
    }

}

// --- Inner/Anonymous class: TransitionSet$1 ---
// Decompiled from: Landroidx/transition/TransitionSet$1;
 class TransitionSet$1 extends androidx.transition.TransitionListenerAdapter {


    // --- Instance Fields ---
    final androidx.transition.TransitionSet this$0;
    final androidx.transition.Transition val$nextTransition;

     void 1(androidx.transition.TransitionSet p0, androidx.transition.Transition p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.transition.TransitionSet
        v0.val$nextTransition = v2; // androidx.transition.Transition
        v0 = /* new androidx.transition.TransitionListenerAdapter(); */ androidx.transition.TransitionListenerAdapter.<init>(v0);
        return;
    }

    public void method_34675() {
        v1 = this;
        v2 = v7;
        v0 = v1.val$nextTransition; // androidx.transition.Transition
        androidx.transition.Transition.runAnimators(v0);
        // virtual: androidx.transition.Transition.removeListener -> androidx.transition.Transition
        result = androidx.transition.Transition.removeListener(v2, v1);
        return;
    }

}

// --- Inner/Anonymous class: TransitionSet$TransitionSetListener ---
// Decompiled from: Landroidx/transition/TransitionSet$TransitionSetListener;
 class TransitionSet$TransitionSetListener extends androidx.transition.TransitionListenerAdapter {


    // --- Instance Fields ---
     androidx.transition.TransitionSet mTransitionSet;

     void TransitionSetListener(androidx.transition.TransitionSet p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.transition.TransitionListenerAdapter(); */ androidx.transition.TransitionListenerAdapter.<init>(v0);
        v0.mTransitionSet = v1; // androidx.transition.TransitionSet
        return;
    }

    public void method_34679() {
        v2 = this;
        v3 = v8;
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        v1 = v0.mCurrentListeners; // int
        v1 = v1 + -1;
        v0.mCurrentListeners = v1; // int
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        v0 = v0.mCurrentListeners; // int
        if (v0 != null) goto L_0038;
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        v1 = 0;
        v0.mStarted = v1; // boolean
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        androidx.transition.TransitionSet.end(v0);
        // virtual: androidx.transition.Transition.removeListener -> androidx.transition.Transition
        result = androidx.transition.Transition.removeListener(v3, v2);
        return;
    }

    public void method_34680() {
        v2 = this;
        v3 = v8;
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        v0 = v0.mStarted; // boolean
        if (v0 != null) goto L_0028;
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        androidx.transition.TransitionSet.start(v0);
        v0 = v2.mTransitionSet; // androidx.transition.TransitionSet
        v1 = 1;
        v0.mStarted = v1; // boolean
        return;
    }

}
