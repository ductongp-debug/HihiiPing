package androidx.transition;

// Decompiled from: Landroidx/transition/Transition;
public abstract class Transition implements java.lang.Cloneable {

    // --- Static Fields ---
    static final boolean DBG;
    private static final int[] DEFAULT_MATCH_ORDER;
    private static java.lang.String LOG_TAG;
    private static final int MATCH_FIRST;
    public static final int MATCH_ID;
    private static java.lang.String MATCH_ID_STR;
    public static final int MATCH_INSTANCE;
    private static java.lang.String MATCH_INSTANCE_STR;
    public static final int MATCH_ITEM_ID;
    private static java.lang.String MATCH_ITEM_ID_STR;
    private static final int MATCH_LAST;
    public static final int MATCH_NAME;
    private static java.lang.String MATCH_NAME_STR;
    private static final androidx.transition.PathMotion STRAIGHT_PATH_MOTION;
    private static java.lang.ThreadLocal sRunningAnimators;

    // --- Instance Fields ---
    private java.util.ArrayList mAnimators;
     boolean mCanRemoveViews;
     java.util.ArrayList mCurrentAnimators;
     long mDuration;
    private androidx.transition.TransitionValuesMaps mEndValues;
    private java.util.ArrayList mEndValuesList;
    private boolean mEnded;
    private androidx.transition.Transition$EpicenterCallback mEpicenterCallback;
    private android.animation.TimeInterpolator mInterpolator;
    private java.util.ArrayList mListeners;
    private int[] mMatchOrder;
    private java.lang.String mName;
    private androidx.collection.ArrayMap mNameOverrides;
    private int mNumInstances;
     androidx.transition.TransitionSet mParent;
    private androidx.transition.PathMotion mPathMotion;
    private boolean mPaused;
     androidx.transition.TransitionPropagation mPropagation;
    private android.view.ViewGroup mSceneRoot;
    private long mStartDelay;
    private androidx.transition.TransitionValuesMaps mStartValues;
    private java.util.ArrayList mStartValuesList;
    private java.util.ArrayList mTargetChildExcludes;
    private java.util.ArrayList mTargetExcludes;
    private java.util.ArrayList mTargetIdChildExcludes;
    private java.util.ArrayList mTargetIdExcludes;
     java.util.ArrayList mTargetIds;
    private java.util.ArrayList mTargetNameExcludes;
    private java.util.ArrayList mTargetNames;
    private java.util.ArrayList mTargetTypeChildExcludes;
    private java.util.ArrayList mTargetTypeExcludes;
    private java.util.ArrayList mTargetTypes;
     java.util.ArrayList mTargets;

    static {
        v0 = "Transition";
        androidx.transition.Transition.LOG_TAG = v0; // static java.lang.String
        v0 = "id";
        androidx.transition.Transition.MATCH_ID_STR = v0; // static java.lang.String
        v0 = "instance";
        androidx.transition.Transition.MATCH_INSTANCE_STR = v0; // static java.lang.String
        v0 = "itemId";
        androidx.transition.Transition.MATCH_ITEM_ID_STR = v0; // static java.lang.String
        v0 = "name";
        androidx.transition.Transition.MATCH_NAME_STR = v0; // static java.lang.String
        v0 = 4;
        v0 = new int[v0];
        // fill-array-data v0
        androidx.transition.Transition.DEFAULT_MATCH_ORDER = v0; // static int[]
        v0 = new androidx.transition.Transition$1();
        v0 = /* new androidx.transition.Transition$1(); */ androidx.transition.Transition$1.<init>(v0);
        androidx.transition.Transition.STRAIGHT_PATH_MOTION = v0; // static androidx.transition.PathMotion
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.transition.Transition.sRunningAnimators = v0; // static java.lang.ThreadLocal
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v4;
    }

    public void Transition() {
        v3 = this;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        v3.mName = v0; // java.lang.String
        v0 = -1L;
        v3.mStartDelay = v0; // long
        v3.mDuration = v0; // long
        v0 = 0;
        v3.mInterpolator = v0; // android.animation.TimeInterpolator
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v3.mTargetIds = v1; // java.util.ArrayList
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v3.mTargets = v1; // java.util.ArrayList
        v3.mTargetNames = v0; // java.util.ArrayList
        v3.mTargetTypes = v0; // java.util.ArrayList
        v3.mTargetIdExcludes = v0; // java.util.ArrayList
        v3.mTargetExcludes = v0; // java.util.ArrayList
        v3.mTargetTypeExcludes = v0; // java.util.ArrayList
        v3.mTargetNameExcludes = v0; // java.util.ArrayList
        v3.mTargetIdChildExcludes = v0; // java.util.ArrayList
        v3.mTargetChildExcludes = v0; // java.util.ArrayList
        v3.mTargetTypeChildExcludes = v0; // java.util.ArrayList
        v1 = new androidx.transition.TransitionValuesMaps();
        v1 = /* new androidx.transition.TransitionValuesMaps(); */ androidx.transition.TransitionValuesMaps.<init>(v1);
        v3.mStartValues = v1; // androidx.transition.TransitionValuesMaps
        v1 = new androidx.transition.TransitionValuesMaps();
        v1 = /* new androidx.transition.TransitionValuesMaps(); */ androidx.transition.TransitionValuesMaps.<init>(v1);
        v3.mEndValues = v1; // androidx.transition.TransitionValuesMaps
        v3.mParent = v0; // androidx.transition.TransitionSet
        v1 = androidx.transition.Transition.DEFAULT_MATCH_ORDER; // static int[]
        v3.mMatchOrder = v1; // int[]
        v3.mSceneRoot = v0; // android.view.ViewGroup
        v1 = 0;
        v3.mCanRemoveViews = v1; // boolean
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v3.mCurrentAnimators = v2; // java.util.ArrayList
        v3.mNumInstances = v1; // int
        v3.mPaused = v1; // boolean
        v3.mEnded = v1; // boolean
        v3.mListeners = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mAnimators = v0; // java.util.ArrayList
        v0 = androidx.transition.Transition.STRAIGHT_PATH_MOTION; // static androidx.transition.PathMotion
        v3.mPathMotion = v0; // androidx.transition.PathMotion
        return;
    }

    public void Transition(android.content.Context p0, android.util.AttributeSet p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v10 = /* new java.lang.Object(); */ java.lang.Object.<init>(v10);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v10);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        v10.mName = v0; // java.lang.String
        v0 = -1L;
        v10.mStartDelay = v0; // long
        v10.mDuration = v0; // long
        v0 = 0;
        v10.mInterpolator = v0; // android.animation.TimeInterpolator
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v10.mTargetIds = v1; // java.util.ArrayList
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v10.mTargets = v1; // java.util.ArrayList
        v10.mTargetNames = v0; // java.util.ArrayList
        v10.mTargetTypes = v0; // java.util.ArrayList
        v10.mTargetIdExcludes = v0; // java.util.ArrayList
        v10.mTargetExcludes = v0; // java.util.ArrayList
        v10.mTargetTypeExcludes = v0; // java.util.ArrayList
        v10.mTargetNameExcludes = v0; // java.util.ArrayList
        v10.mTargetIdChildExcludes = v0; // java.util.ArrayList
        v10.mTargetChildExcludes = v0; // java.util.ArrayList
        v10.mTargetTypeChildExcludes = v0; // java.util.ArrayList
        v1 = new androidx.transition.TransitionValuesMaps();
        v1 = /* new androidx.transition.TransitionValuesMaps(); */ androidx.transition.TransitionValuesMaps.<init>(v1);
        v10.mStartValues = v1; // androidx.transition.TransitionValuesMaps
        v1 = new androidx.transition.TransitionValuesMaps();
        v1 = /* new androidx.transition.TransitionValuesMaps(); */ androidx.transition.TransitionValuesMaps.<init>(v1);
        v10.mEndValues = v1; // androidx.transition.TransitionValuesMaps
        v10.mParent = v0; // androidx.transition.TransitionSet
        v1 = androidx.transition.Transition.DEFAULT_MATCH_ORDER; // static int[]
        v10.mMatchOrder = v1; // int[]
        v10.mSceneRoot = v0; // android.view.ViewGroup
        v1 = 0;
        v10.mCanRemoveViews = v1; // boolean
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v10.mCurrentAnimators = v2; // java.util.ArrayList
        v10.mNumInstances = v1; // int
        v10.mPaused = v1; // boolean
        v10.mEnded = v1; // boolean
        v10.mListeners = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v10.mAnimators = v0; // java.util.ArrayList
        v0 = androidx.transition.Transition.STRAIGHT_PATH_MOTION; // static androidx.transition.PathMotion
        v10.mPathMotion = v0; // androidx.transition.PathMotion
        v0 = androidx.transition.Styleable.TRANSITION; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v11, v12, v0);
        v0 = result;
        v2 = v12;
        v2 = (android.content.res.XmlResourceParser) v0;
        v3 = "duration";
        v4 = 1;
        v5 = -1;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v0, v2, v3, v4, v5);
        v3 = result;
        v3 = (long) v3;
        v6 = 0L;
        v8 = cmp-long(v3, v6);
        if (v8 < 0) goto L_0116;
        // virtual: androidx.transition.Transition.setDuration -> androidx.transition.Transition
        result = androidx.transition.Transition.setDuration(v10, v3, v4);
        v8 = 2;
        v9 = "startDelay";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v0, v2, v9, v8, v5);
        v5 = result;
        v8 = (long) v5;
        v5 = cmp-long(v8, v6);
        if (v5 <= 0) goto L_0136;
        // virtual: androidx.transition.Transition.setStartDelay -> androidx.transition.Transition
        result = androidx.transition.Transition.setStartDelay(v10, v8, v9);
        v5 = "interpolator";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v0, v2, v5, v1, v1);
        v1 = result;
        if (v1 <= 0) goto L_0156;
        // static: android.view.animation.AnimationUtils.loadInterpolator -> android.view.animation.Interpolator
        result = android.view.animation.AnimationUtils.loadInterpolator(v11, v1);
        v5 = result;
        // virtual: androidx.transition.Transition.setInterpolator -> androidx.transition.Transition
        result = androidx.transition.Transition.setInterpolator(v10, v5);
        v5 = 3;
        v6 = "matchOrder";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v0, v2, v6, v5);
        v5 = result;
        if (v5 == null) goto L_0178;
        // static: androidx.transition.Transition.parseMatchOrder -> int[]
        result = androidx.transition.Transition.parseMatchOrder(v5);
        v6 = result;
        androidx.transition.Transition.setMatchOrder(v10, v6);
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    private void addUnmatched(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = 0;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v5);
        v1 = result;
        v2 = 0;
        if (v0 >= v1) goto L_0052;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v5, v0);
        v1 = result;
        v1 = (androidx.transition.TransitionValues) v0;
        v3 = v1.view; // android.view.View
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v4, v3);
        v3 = result;
        if (v3 == null) goto L_004c;
        v3 = v4.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v1);
        v3 = v4.mEndValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v2);
        v0 = v0 + 1;
        goto L_000e;
        v0 = 0;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v6);
        v1 = result;
        if (v0 >= v1) goto L_0096;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v6, v0);
        v1 = result;
        v1 = (androidx.transition.TransitionValues) v0;
        v3 = v1.view; // android.view.View
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v4, v3);
        v3 = result;
        if (v3 == null) goto L_0090;
        v3 = v4.mEndValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v1);
        v3 = v4.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v2);
        v0 = v0 + 1;
        goto L_0054;
        return;
    }

    private static void addViewValues(androidx.transition.TransitionValuesMaps p0, android.view.View p1, androidx.transition.TransitionValues p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = v9.mViewValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v0, v10, v11);
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v10);
        v0 = result;
        v1 = 0;
        if (v0 < 0) goto L_004a;
        v2 = v9.mIdValues; // android.util.SparseArray
        // virtual: android.util.SparseArray.indexOfKey -> int
        result = android.util.SparseArray.indexOfKey(v2, v0);
        v2 = result;
        if (v2 < 0) goto L_0040;
        v2 = v9.mIdValues; // android.util.SparseArray
        android.util.SparseArray.put(v2, v0, v1);
        goto L_004a;
        v2 = v9.mIdValues; // android.util.SparseArray
        android.util.SparseArray.put(v2, v0, v10);
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v10);
        v2 = result;
        if (v2 == null) goto L_007c;
        v3 = v9.mNameValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.containsKey -> boolean
        result = androidx.collection.ArrayMap.containsKey(v3, v2);
        v3 = result;
        if (v3 == null) goto L_0072;
        v3 = v9.mNameValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v3, v2, v1);
        goto L_007c;
        v3 = v9.mNameValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v3, v2, v10);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v10);
        v3 = result;
        v3 = (v3 instanceof android.widget.ListView) ? 1 : 0;
        if (v3 == null) goto L_0106;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v10);
        v3 = result;
        v3 = (android.widget.ListView) v0;
        // virtual: android.widget.ListView.getAdapter -> android.widget.ListAdapter
        result = android.widget.ListView.getAdapter(v3);
        v4 = result;
        // interface: android.widget.ListAdapter.hasStableIds -> boolean
        result = android.widget.ListAdapter.hasStableIds(v4);
        v4 = result;
        if (v4 == null) goto L_0106;
        // virtual: android.widget.ListView.getPositionForView -> int
        result = android.widget.ListView.getPositionForView(v3, v10);
        v4 = result;
        // virtual: android.widget.ListView.getItemIdAtPosition -> long
        result = android.widget.ListView.getItemIdAtPosition(v3, v4);
        v5 = result;
        v7 = v9.mItemIdValues; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.indexOfKey -> int
        result = androidx.collection.LongSparseArray.indexOfKey(v7, v5, v6);
        v7 = result;
        if (v7 < 0) goto L_00f4;
        v7 = v9.mItemIdValues; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.get -> java.lang.Object
        result = androidx.collection.LongSparseArray.get(v7, v5, v6);
        v7 = result;
        v7 = (android.view.View) v0;
        if (v7 == null) goto L_00f2;
        v8 = 0;
        androidx.core.view.ViewCompat.setHasTransientState(v7, v8);
        v8 = v9.mItemIdValues; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.put(v8, v5, v6, v1);
        goto L_0106;
        v1 = 1;
        androidx.core.view.ViewCompat.setHasTransientState(v10, v1);
        v1 = v9.mItemIdValues; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.put(v1, v5, v6, v10);
        return;
    }

    private static boolean alreadyContains(int[] p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = v0[v3];
        v1 = 0;
        if (v1 >= v4) goto L_0024;
        v2 = v0[v3];
        if (v2 != v0) goto L_001e;
        v2 = 1;
        return v2;
        v1 = v1 + 1;
        goto L_000e;
        v1 = 0;
        return v1;
    }

    private void captureHierarchy(android.view.View p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        if (v5 != null) goto L_0012;
        return;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v5);
        v0 = result;
        v1 = v4.mTargetIdExcludes; // java.util.ArrayList
        if (v1 == null) goto L_0038;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v2 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0038;
        return;
        v1 = v4.mTargetExcludes; // java.util.ArrayList
        if (v1 == null) goto L_004e;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v5);
        v1 = result;
        if (v1 == null) goto L_004e;
        return;
        v1 = v4.mTargetTypeExcludes; // java.util.ArrayList
        if (v1 == null) goto L_0088;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0088;
        v3 = v4.mTargetTypeExcludes; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (java.lang.Class) v0;
        // virtual: java.lang.Class.isInstance -> boolean
        result = java.lang.Class.isInstance(v3, v5);
        v3 = result;
        if (v3 == null) goto L_0082;
        return;
        v2 = v2 + 1;
        goto L_0060;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v5);
        v1 = result;
        v1 = (v1 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_00e2;
        v1 = new androidx.transition.TransitionValues();
        v1 = /* new androidx.transition.TransitionValues(); */ androidx.transition.TransitionValues.<init>(v1);
        v1.view = v5; // android.view.View
        if (v6 == null) goto L_00b2;
        androidx.transition.Transition.captureStartValues(v4, v1);
        goto L_00b8;
        androidx.transition.Transition.captureEndValues(v4, v1);
        v2 = v1.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v4);
        androidx.transition.Transition.capturePropagationValues(v4, v1);
        if (v6 == null) goto L_00d8;
        v2 = v4.mStartValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.addViewValues(v2, v5, v1);
        goto L_00e2;
        v2 = v4.mEndValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.addViewValues(v2, v5, v1);
        v1 = (v5 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_0180;
        v1 = v4.mTargetIdChildExcludes; // java.util.ArrayList
        if (v1 == null) goto L_0108;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v2 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0108;
        return;
        v1 = v4.mTargetChildExcludes; // java.util.ArrayList
        if (v1 == null) goto L_011e;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v5);
        v1 = result;
        if (v1 == null) goto L_011e;
        return;
        v1 = v4.mTargetTypeChildExcludes; // java.util.ArrayList
        if (v1 == null) goto L_0158;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0158;
        v3 = v4.mTargetTypeChildExcludes; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (java.lang.Class) v0;
        // virtual: java.lang.Class.isInstance -> boolean
        result = java.lang.Class.isInstance(v3, v5);
        v3 = result;
        if (v3 == null) goto L_0152;
        return;
        v2 = v2 + 1;
        goto L_0130;
        v1 = v5;
        v1 = (android.view.ViewGroup) v0;
        v2 = 0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v1);
        v3 = result;
        if (v2 >= v3) goto L_0180;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v2);
        v3 = result;
        androidx.transition.Transition.captureHierarchy(v4, v3, v6);
        v2 = v2 + 1;
        goto L_0160;
        return;
    }

    private java.util.ArrayList excludeId(java.util.ArrayList p0, int p1, boolean p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        if (v3 <= 0) goto L_003a;
        if (v4 == null) goto L_002a;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v0 = result;
        // static: androidx.transition.Transition$ArrayListManager.add -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.add(v2, v0);
        v2 = result;
        goto L_003a;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v0 = result;
        // static: androidx.transition.Transition$ArrayListManager.remove -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.remove(v2, v0);
        v2 = result;
        return v2;
    }

    private static java.util.ArrayList excludeObject(java.util.ArrayList p0, java.lang.Object p1, boolean p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        if (v1 == null) goto L_0026;
        if (v2 == null) goto L_001e;
        // static: androidx.transition.Transition$ArrayListManager.add -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.add(v0, v1);
        v0 = result;
        goto L_0026;
        // static: androidx.transition.Transition$ArrayListManager.remove -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.remove(v0, v1);
        v0 = result;
        return v0;
    }

    private java.util.ArrayList excludeType(java.util.ArrayList p0, java.lang.Class p1, boolean p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v2 == null) goto L_002a;
        if (v3 == null) goto L_0022;
        // static: androidx.transition.Transition$ArrayListManager.add -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.add(v1, v2);
        v1 = result;
        goto L_002a;
        // static: androidx.transition.Transition$ArrayListManager.remove -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.remove(v1, v2);
        v1 = result;
        return v1;
    }

    private java.util.ArrayList excludeView(java.util.ArrayList p0, android.view.View p1, boolean p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v2 == null) goto L_002a;
        if (v3 == null) goto L_0022;
        // static: androidx.transition.Transition$ArrayListManager.add -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.add(v1, v2);
        v1 = result;
        goto L_002a;
        // static: androidx.transition.Transition$ArrayListManager.remove -> java.util.ArrayList
        result = androidx.transition.Transition$ArrayListManager.remove(v1, v2);
        v1 = result;
        return v1;
    }

    private static androidx.collection.ArrayMap getRunningAnimators() {
        v0 = androidx.transition.Transition.sRunningAnimators; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v0 = result;
        v0 = (androidx.collection.ArrayMap) v0;
        if (v0 != null) goto L_002a;
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        v0 = v1;
        v1 = androidx.transition.Transition.sRunningAnimators; // static java.lang.ThreadLocal
        java.lang.ThreadLocal.set(v1, v0);
        return v0;
    }

    private static boolean isValidMatch(int p0) {
        v2 = p0;
        v0 = 1;
        if (v2 < v0) goto L_0012;
        v1 = 4;
        if (v2 > v1) goto L_0012;
        goto L_0014;
        v0 = 0;
        return v0;
    }

    private static boolean isValueChanged(androidx.transition.TransitionValues p0, androidx.transition.TransitionValues p1, java.lang.String p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = v3.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v5);
        v0 = result;
        v1 = v4.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v5);
        v1 = result;
        if (v0 != null) goto L_0030;
        if (v1 != null) goto L_0030;
        v2 = 0;
        goto L_004a;
        if (v0 == null) goto L_0048;
        if (v1 != null) goto L_003a;
        goto L_0048;
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v0, v1);
        v2 = result;
        v2 = v2 ^ 1;
        goto L_004a;
        v2 = 1;
        return v2;
    }

    private void matchIds(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1, android.util.SparseArray p2, android.util.SparseArray p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v10);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_00a8;
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v10, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        if (v2 == null) goto L_00a2;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v7, v2);
        v3 = result;
        if (v3 == null) goto L_00a2;
        // virtual: android.util.SparseArray.keyAt -> int
        result = android.util.SparseArray.keyAt(v10, v1);
        v3 = result;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v11, v3);
        v3 = result;
        v3 = (android.view.View) v0;
        if (v3 == null) goto L_00a2;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v7, v3);
        v4 = result;
        if (v4 == null) goto L_00a2;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v8, v2);
        v4 = result;
        v4 = (androidx.transition.TransitionValues) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v9, v3);
        v5 = result;
        v5 = (androidx.transition.TransitionValues) v0;
        if (v4 == null) goto L_00a2;
        if (v5 == null) goto L_00a2;
        v6 = v7.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v4);
        v6 = v7.mEndValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v8, v2);
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v9, v3);
        v1 = v1 + 1;
        goto L_001e;
        return;
    }

    private void matchInstances(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v6);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0086;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v6, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        if (v1 == null) goto L_0080;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v5, v1);
        v2 = result;
        if (v2 == null) goto L_0080;
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v7, v1);
        v2 = result;
        v2 = (androidx.transition.TransitionValues) v0;
        if (v2 == null) goto L_0080;
        v3 = v2.view; // android.view.View
        if (v3 == null) goto L_0080;
        v3 = v2.view; // android.view.View
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v5, v3);
        v3 = result;
        if (v3 == null) goto L_0080;
        // virtual: androidx.collection.ArrayMap.removeAt -> java.lang.Object
        result = androidx.collection.ArrayMap.removeAt(v6, v0);
        v3 = result;
        v3 = (androidx.transition.TransitionValues) v0;
        v4 = v5.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v3);
        v4 = v5.mEndValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v2);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private void matchItemIds(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1, androidx.collection.LongSparseArray p2, androidx.collection.LongSparseArray p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v10);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_00a8;
        // virtual: androidx.collection.LongSparseArray.valueAt -> java.lang.Object
        result = androidx.collection.LongSparseArray.valueAt(v10, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        if (v2 == null) goto L_00a2;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v7, v2);
        v3 = result;
        if (v3 == null) goto L_00a2;
        // virtual: androidx.collection.LongSparseArray.keyAt -> long
        result = androidx.collection.LongSparseArray.keyAt(v10, v1);
        v3 = result;
        // virtual: androidx.collection.LongSparseArray.get -> java.lang.Object
        result = androidx.collection.LongSparseArray.get(v11, v3, v4);
        v3 = result;
        v3 = (android.view.View) v0;
        if (v3 == null) goto L_00a2;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v7, v3);
        v4 = result;
        if (v4 == null) goto L_00a2;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v8, v2);
        v4 = result;
        v4 = (androidx.transition.TransitionValues) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v9, v3);
        v5 = result;
        v5 = (androidx.transition.TransitionValues) v0;
        if (v4 == null) goto L_00a2;
        if (v5 == null) goto L_00a2;
        v6 = v7.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v4);
        v6 = v7.mEndValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v8, v2);
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v9, v3);
        v1 = v1 + 1;
        goto L_001e;
        return;
    }

    private void matchNames(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1, androidx.collection.ArrayMap p2, androidx.collection.ArrayMap p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v10);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_00a8;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v10, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        if (v2 == null) goto L_00a2;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v7, v2);
        v3 = result;
        if (v3 == null) goto L_00a2;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v10, v1);
        v3 = result;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v11, v3);
        v3 = result;
        v3 = (android.view.View) v0;
        if (v3 == null) goto L_00a2;
        // virtual: androidx.transition.Transition.isValidTarget -> boolean
        result = androidx.transition.Transition.isValidTarget(v7, v3);
        v4 = result;
        if (v4 == null) goto L_00a2;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v8, v2);
        v4 = result;
        v4 = (androidx.transition.TransitionValues) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v9, v3);
        v5 = result;
        v5 = (androidx.transition.TransitionValues) v0;
        if (v4 == null) goto L_00a2;
        if (v5 == null) goto L_00a2;
        v6 = v7.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v4);
        v6 = v7.mEndValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v8, v2);
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v9, v3);
        v1 = v1 + 1;
        goto L_001e;
        return;
    }

    private void matchStartAndEnd(androidx.transition.TransitionValuesMaps p0, androidx.transition.TransitionValuesMaps p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = new androidx.collection.ArrayMap();
        v1 = v6.mViewValues; // androidx.collection.ArrayMap
        v0 = /* new androidx.collection.ArrayMap(v1); */ androidx.collection.ArrayMap.<init>(v0, v1);
        v1 = new androidx.collection.ArrayMap();
        v2 = v7.mViewValues; // androidx.collection.ArrayMap
        v1 = /* new androidx.collection.ArrayMap(v2); */ androidx.collection.ArrayMap.<init>(v1, v2);
        v2 = 0;
        v3 = v5.mMatchOrder; // int[]
        v4 = v3.length;
        if (v2 >= v4) goto L_007e;
        v3 = v0[v3];
        switch (v3) { /* packed/sparse-switch */ }
        goto L_0078;
        v3 = v6.mItemIdValues; // androidx.collection.LongSparseArray
        v4 = v7.mItemIdValues; // androidx.collection.LongSparseArray
        androidx.transition.Transition.matchItemIds(v5, v0, v1, v3, v4);
        goto L_0078;
        v3 = v6.mIdValues; // android.util.SparseArray
        v4 = v7.mIdValues; // android.util.SparseArray
        androidx.transition.Transition.matchIds(v5, v0, v1, v3, v4);
        goto L_0078;
        v3 = v6.mNameValues; // androidx.collection.ArrayMap
        v4 = v7.mNameValues; // androidx.collection.ArrayMap
        androidx.transition.Transition.matchNames(v5, v0, v1, v3, v4);
        goto L_0078;
        androidx.transition.Transition.matchInstances(v5, v0, v1);
        v2 = v2 + 1;
        goto L_002a;
        androidx.transition.Transition.addUnmatched(v5, v0, v1);
        return;
        v0 = v0;
        v0 = v0;
        v0 = byte.class;
        v0 = 786432;
        v0 = v0;
    }

    private static int[] parseMatchOrder(java.lang.String p0) {
        v7 = p0;
        v0 = new java.util.StringTokenizer();
        v1 = ",";
        v0 = /* new java.util.StringTokenizer(v7, v1); */ java.util.StringTokenizer.<init>(v0, v7, v1);
        // virtual: java.util.StringTokenizer.countTokens -> int
        result = java.util.StringTokenizer.countTokens(v0);
        v1 = result;
        v1 = new int[v1];
        v2 = 0;
        // virtual: java.util.StringTokenizer.hasMoreTokens -> boolean
        result = java.util.StringTokenizer.hasMoreTokens(v0);
        v3 = result;
        if (v3 == null) goto L_010e;
        // virtual: java.util.StringTokenizer.nextToken -> java.lang.String
        result = java.util.StringTokenizer.nextToken(v0);
        v3 = result;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v3);
        v3 = result;
        v4 = "id";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v4, v3);
        v4 = result;
        v5 = 1;
        if (v4 == null) goto L_005a;
        v4 = 3;
        v0[v1] = v4;
        goto L_00cc;
        v4 = "instance";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v4, v3);
        v4 = result;
        if (v4 == null) goto L_0072;
        v0[v1] = v5;
        goto L_00cc;
        v4 = "name";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v4, v3);
        v4 = result;
        if (v4 == null) goto L_008c;
        v4 = 2;
        v0[v1] = v4;
        goto L_00cc;
        v4 = "itemId";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v4, v3);
        v4 = result;
        if (v4 == null) goto L_00a6;
        v4 = 4;
        v0[v1] = v4;
        goto L_00cc;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v3);
        v4 = result;
        if (v4 == null) goto L_00d2;
        v4 = v1.length;
        v4 -= v5;
        v4 = new int[v4];
        v6 = 0;
        java.lang.System.arraycopy(v1, v6, v4, v6, v2);
        v1 = v4;
        v2 = v2 + -1;
        v2 += v5;
        goto L_0022;
        v4 = new android.view.InflateException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Unknown match type in matchOrder: '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v6 = "'";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new android.view.InflateException(v5); */ android.view.InflateException.<init>(v4, v5);
        throw v4;
        return v1;
    }

    private void runAnimator(android.animation.Animator p0, androidx.collection.ArrayMap p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_0026;
        v0 = new androidx.transition.Transition$2();
        v0 = /* new androidx.transition.Transition$2(v1, v3); */ androidx.transition.Transition$2.<init>(v0, v1, v3);
        android.animation.Animator.addListener(v2, v0);
        androidx.transition.Transition.animate(v1, v2);
        return;
    }

    public void method_34495() {
        v1 = this;
        v2 = v7;
        v0 = v1.mListeners; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mListeners = v0; // java.util.ArrayList
        v0 = v1.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return v1;
    }

    public void method_34496() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_001e;
        v0 = v2.mTargetIds; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v1);
        return v2;
    }

    public void method_34497() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return v1;
    }

    public void method_34498() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargetTypes; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTargetTypes = v0; // java.util.ArrayList
        v0 = v1.mTargetTypes; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return v1;
    }

    public void method_34499() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargetNames; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTargetNames = v0; // java.util.ArrayList
        v0 = v1.mTargetNames; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return v1;
    }

    protected void method_34503() {
        v5 = this;
        v6 = v11;
        if (v6 != null) goto L_0014;
        androidx.transition.Transition.end(v5);
        goto L_0084;
        // virtual: androidx.transition.Transition.getDuration -> long
        result = androidx.transition.Transition.getDuration(v5);
        v0 = result;
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 < 0) goto L_0036;
        // virtual: androidx.transition.Transition.getDuration -> long
        result = androidx.transition.Transition.getDuration(v5);
        v0 = result;
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v6, v0, v1);
        // virtual: androidx.transition.Transition.getStartDelay -> long
        result = androidx.transition.Transition.getStartDelay(v5);
        v0 = result;
        v4 = cmp-long(v0, v2);
        if (v4 < 0) goto L_0054;
        // virtual: androidx.transition.Transition.getStartDelay -> long
        result = androidx.transition.Transition.getStartDelay(v5);
        v0 = result;
        android.animation.Animator.setStartDelay(v6, v0, v1);
        // virtual: androidx.transition.Transition.getInterpolator -> android.animation.TimeInterpolator
        result = androidx.transition.Transition.getInterpolator(v5);
        v0 = result;
        if (v0 == null) goto L_006e;
        // virtual: androidx.transition.Transition.getInterpolator -> android.animation.TimeInterpolator
        result = androidx.transition.Transition.getInterpolator(v5);
        v0 = result;
        android.animation.Animator.setInterpolator(v6, v0);
        v0 = new androidx.transition.Transition$3();
        v0 = /* new androidx.transition.Transition$3(v5); */ androidx.transition.Transition$3.<init>(v0, v5);
        android.animation.Animator.addListener(v6, v0);
        android.animation.Animator.start(v6);
        return;
    }

    protected void method_34504() {
        v5 = this;
        v0 = v5.mCurrentAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0034;
        v2 = v5.mCurrentAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (android.animation.Animator) v0;
        android.animation.Animator.cancel(v2);
        v1 = v1 + -1;
        goto L_0014;
        v1 = v5.mListeners; // java.util.ArrayList
        if (v1 == null) goto L_007e;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_007e;
        v1 = v5.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.clone -> java.lang.Object
        result = java.util.ArrayList.clone(v1);
        v1 = result;
        v1 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_007e;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v3);
        v4 = result;
        v4 = (androidx.transition.Transition$TransitionListener) v0;
        androidx.transition.Transition$TransitionListener.onTransitionCancel(v4, v5);
        v3 = v3 + 1;
        goto L_0062;
        return;
    }

    public abstract void method_34505();

     void method_34507() {
        v5 = this;
        v6 = v11;
        v0 = v5.mPropagation; // androidx.transition.TransitionPropagation
        if (v0 == null) goto L_0068;
        v0 = v6.values; // java.util.Map
        // interface: java.util.Map.isEmpty -> boolean
        result = java.util.Map.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0068;
        v0 = v5.mPropagation; // androidx.transition.TransitionPropagation
        // virtual: androidx.transition.TransitionPropagation.getPropagationProperties -> java.lang.String[]
        result = androidx.transition.TransitionPropagation.getPropagationProperties(v0);
        v0 = result;
        if (v0 != null) goto L_0032;
        return;
        v1 = 1;
        v2 = 0;
        v3 = v0.length;
        if (v2 >= v3) goto L_005a;
        v3 = v6.values; // java.util.Map
        v4 = v0[v0];
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v3, v4);
        v3 = result;
        if (v3 != null) goto L_0054;
        v1 = 0;
        goto L_005a;
        v2 = v2 + 1;
        goto L_0036;
        if (v1 != null) goto L_0068;
        v2 = v5.mPropagation; // androidx.transition.TransitionPropagation
        androidx.transition.TransitionPropagation.captureValues(v2, v6);
        return;
    }

    public abstract void method_34508();

     void method_34509() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        androidx.transition.Transition.clearValues(v6, v8);
        v0 = v6.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 > 0) goto L_0032;
        v0 = v6.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_005c;
        v0 = v6.mTargetNames; // java.util.ArrayList
        if (v0 == null) goto L_0046;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_005c;
        v0 = v6.mTargetTypes; // java.util.ArrayList
        if (v0 == null) goto L_0066;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_005c;
        goto L_0066;
        androidx.transition.Transition.captureHierarchy(v6, v7, v8);
        goto L_015e;
        v0 = 0;
        v1 = v6.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_00ec;
        v1 = v6.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v1 = result;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v7, v1);
        v2 = result;
        if (v2 == null) goto L_00e6;
        v3 = new androidx.transition.TransitionValues();
        v3 = /* new androidx.transition.TransitionValues(); */ androidx.transition.TransitionValues.<init>(v3);
        v3.view = v2; // android.view.View
        if (v8 == null) goto L_00b6;
        androidx.transition.Transition.captureStartValues(v6, v3);
        goto L_00bc;
        androidx.transition.Transition.captureEndValues(v6, v3);
        v4 = v3.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v6);
        androidx.transition.Transition.capturePropagationValues(v6, v3);
        if (v8 == null) goto L_00dc;
        v4 = v6.mStartValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.addViewValues(v4, v2, v3);
        goto L_00e6;
        v4 = v6.mEndValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.addViewValues(v4, v2, v3);
        v0 = v0 + 1;
        goto L_0068;
        v0 = 0;
        v1 = v6.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_015e;
        v1 = v6.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        v2 = new androidx.transition.TransitionValues();
        v2 = /* new androidx.transition.TransitionValues(); */ androidx.transition.TransitionValues.<init>(v2);
        v2.view = v1; // android.view.View
        if (v8 == null) goto L_0128;
        androidx.transition.Transition.captureStartValues(v6, v2);
        goto L_012e;
        androidx.transition.Transition.captureEndValues(v6, v2);
        v3 = v2.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v6);
        androidx.transition.Transition.capturePropagationValues(v6, v2);
        if (v8 == null) goto L_014e;
        v3 = v6.mStartValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.addViewValues(v3, v1, v2);
        goto L_0158;
        v3 = v6.mEndValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.addViewValues(v3, v1, v2);
        v0 = v0 + 1;
        goto L_00ee;
        if (v8 != null) goto L_01e8;
        v0 = v6.mNameOverrides; // androidx.collection.ArrayMap
        if (v0 == null) goto L_01e8;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v0);
        v0 = result;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v1, v0);
        v2 = 0;
        if (v2 >= v0) goto L_01ae;
        v3 = v6.mNameOverrides; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v3, v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        v4 = v6.mStartValues; // androidx.transition.TransitionValuesMaps
        v4 = v4.mNameValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v4, v3);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v4);
        v2 = v2 + 1;
        goto L_017e;
        v2 = 0;
        if (v2 >= v0) goto L_01e8;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v2);
        v3 = result;
        v3 = (android.view.View) v0;
        if (v3 == null) goto L_01e2;
        v4 = v6.mNameOverrides; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v4, v2);
        v4 = result;
        v4 = (java.lang.String) v0;
        v5 = v6.mStartValues; // androidx.transition.TransitionValuesMaps
        v5 = v5.mNameValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v5, v4, v3);
        v2 = v2 + 1;
        goto L_01b0;
        return;
    }

     void method_34510() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_0038;
        v0 = v1.mStartValues; // androidx.transition.TransitionValuesMaps
        v0 = v0.mViewValues; // androidx.collection.ArrayMap
        androidx.collection.ArrayMap.clear(v0);
        v0 = v1.mStartValues; // androidx.transition.TransitionValuesMaps
        v0 = v0.mIdValues; // android.util.SparseArray
        android.util.SparseArray.clear(v0);
        v0 = v1.mStartValues; // androidx.transition.TransitionValuesMaps
        v0 = v0.mItemIdValues; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.clear(v0);
        goto L_0062;
        v0 = v1.mEndValues; // androidx.transition.TransitionValuesMaps
        v0 = v0.mViewValues; // androidx.collection.ArrayMap
        androidx.collection.ArrayMap.clear(v0);
        v0 = v1.mEndValues; // androidx.transition.TransitionValuesMaps
        v0 = v0.mIdValues; // android.util.SparseArray
        android.util.SparseArray.clear(v0);
        v0 = v1.mEndValues; // androidx.transition.TransitionValuesMaps
        v0 = v0.mItemIdValues; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.clear(v0);
        return;
    }

    public void method_34511() {
        v3 = this;
        v0 = 0;
        // super: java.lang.Object.clone -> java.lang.Object
        result = java.lang.Object.clone(v3);
        v1 = result;
        v1 = (androidx.transition.Transition) v0;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v1.mAnimators = v2; // java.util.ArrayList
        v2 = new androidx.transition.TransitionValuesMaps();
        v2 = /* new androidx.transition.TransitionValuesMaps(); */ androidx.transition.TransitionValuesMaps.<init>(v2);
        v1.mStartValues = v2; // androidx.transition.TransitionValuesMaps
        v2 = new androidx.transition.TransitionValuesMaps();
        v2 = /* new androidx.transition.TransitionValuesMaps(); */ androidx.transition.TransitionValuesMaps.<init>(v2);
        v1.mEndValues = v2; // androidx.transition.TransitionValuesMaps
        v1.mStartValuesList = v0; // java.util.ArrayList
        v1.mEndValuesList = v0; // java.util.ArrayList
        return v1;
        v1 = exception;
        return v0;
    }

    public void method_34512() {
        v1 = this;
        // virtual: androidx.transition.Transition.clone -> androidx.transition.Transition
        result = androidx.transition.Transition.clone(v1);
        v0 = result;
        return v0;
    }

    public void method_34513() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

    protected void method_34514() {
        v23 = this;
        v24 = v33;
        v25 = v34;
        v26 = v35;
        v27 = v36;
        v28 = v37;
        v6 = v23;
        v7 = v24;
        // static: androidx.transition.Transition.getRunningAnimators -> androidx.collection.ArrayMap
        result = androidx.transition.Transition.getRunningAnimators();
        v8 = result;
        v0 = 9223372036854775807L;
        v2 = new android.util.SparseIntArray();
        v2 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v2);
        v9 = v2;
        result = java.util.ArrayList.size(v27); // int
        v10 = result;
        v2 = 0;
        v11 = v2;
        if (v11 >= v10) goto L_02ee;
        v12 = v27;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v11);
        v2 = result;
        v2 = (androidx.transition.TransitionValues) v0;
        v13 = v28;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v13, v11);
        v3 = result;
        v3 = (androidx.transition.TransitionValues) v0;
        if (v2 == null) goto L_0088;
        v4 = v2.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v4, v6);
        v4 = result;
        if (v4 != null) goto L_0088;
        v2 = 0;
        v14 = v2;
        goto L_008a;
        v14 = v2;
        if (v3 == null) goto L_00a4;
        v2 = v3.mTargetedTransitions; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v2, v6);
        v2 = result;
        if (v2 != null) goto L_00a4;
        v3 = 0;
        v15 = v3;
        goto L_00a6;
        v15 = v3;
        if (v14 != null) goto L_00ba;
        if (v15 != null) goto L_00ba;
        v18 = v10;
        v19 = v11;
        goto L_02e2;
        if (v14 == null) goto L_00d4;
        if (v15 == null) goto L_00d4;
        // virtual: androidx.transition.Transition.isTransitionRequired -> boolean
        result = androidx.transition.Transition.isTransitionRequired(v6, v14, v15);
        v2 = result;
        if (v2 == null) goto L_00d0;
        goto L_00d4;
        v2 = 0;
        goto L_00d6;
        v2 = 1;
        v16 = v2;
        if (v16 == null) goto L_02da;
        // virtual: androidx.transition.Transition.createAnimator -> android.animation.Animator
        result = androidx.transition.Transition.createAnimator(v6, v7, v14, v15);
        v2 = result;
        if (v2 == null) goto L_02cc;
        v3 = 0;
        if (v15 == null) goto L_0240;
        v4 = v15.view; // android.view.View
        result = androidx.transition.Transition.getTransitionProperties(v23); // java.lang.String[]
        v5 = result;
        if (v4 == null) goto L_0228;
        if (v5 == null) goto L_0228;
        v17 = v2;
        v2 = v5.length;
        if (v2 <= 0) goto L_021e;
        v2 = new androidx.transition.TransitionValues();
        v2 = /* new androidx.transition.TransitionValues(); */ androidx.transition.TransitionValues.<init>(v2);
        v2.view = v4; // android.view.View
        v3 = v26;
        v18 = v10;
        v10 = v3.mViewValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v10, v4);
        v10 = result;
        v10 = (androidx.transition.TransitionValues) v0;
        if (v10 == null) goto L_018c;
        v19 = 0;
        v3 = v19;
        v12 = v5.length;
        if (v3 >= v12) goto L_0182;
        v12 = v2.values; // java.util.Map
        v13 = v0[v5];
        v19 = v11;
        v11 = v10.values; // java.util.Map
        v20 = v10;
        v10 = v0[v5];
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v11, v10);
        v10 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v12, v13, v10);
        v3 = v3 + 1;
        v12 = v27;
        v13 = v28;
        v11 = v19;
        v10 = v20;
        goto L_0140;
        v20 = v10;
        v19 = v11;
        goto L_0194;
        v20 = v10;
        v19 = v11;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v8);
        v3 = result;
        v10 = 0;
        if (v10 >= v3) goto L_0212;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v8, v10);
        v11 = result;
        v11 = (android.animation.Animator) v0;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v8, v11);
        v12 = result;
        v12 = (androidx.transition.Transition$AnimationInfo) v0;
        v13 = v12.mValues; // androidx.transition.TransitionValues
        if (v13 == null) goto L_0204;
        v13 = v12.mView; // android.view.View
        if (v13 != v4) goto L_0204;
        v13 = v12.mName; // java.lang.String
        v21 = v3;
        result = androidx.transition.Transition.getName(v23); // java.lang.String
        v3 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v13, v3);
        v3 = result;
        if (v3 == null) goto L_0208;
        v3 = v12.mValues; // androidx.transition.TransitionValues
        // virtual: androidx.transition.TransitionValues.equals -> boolean
        result = androidx.transition.TransitionValues.equals(v3, v2);
        v3 = result;
        if (v3 == null) goto L_0208;
        v3 = 0;
        v22 = v3;
        v3 = v2;
        v2 = v22;
        goto L_0238;
        v21 = v3;
        v10 = v10 + 1;
        v3 = v21;
        goto L_019e;
        v21 = v3;
        v3 = v2;
        v2 = v17;
        goto L_0238;
        v18 = v10;
        v19 = v11;
        goto L_0234;
        v17 = v2;
        v18 = v10;
        v19 = v11;
        v2 = v17;
        v10 = v2;
        v11 = v3;
        v12 = v4;
        goto L_0258;
        v17 = v2;
        v18 = v10;
        v19 = v11;
        v4 = v14.view; // android.view.View
        v11 = v3;
        v12 = v4;
        v10 = v17;
        if (v10 == null) goto L_02e2;
        v2 = v6.mPropagation; // androidx.transition.TransitionPropagation
        if (v2 == null) goto L_028e;
        // virtual: androidx.transition.TransitionPropagation.getStartDelay -> long
        result = androidx.transition.TransitionPropagation.getStartDelay(v2, v7, v6, v14, v15);
        v2 = result;
        v4 = v6.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        v5 = (int) v2;
        android.util.SparseIntArray.put(v9, v4, v5);
        // static: java.lang.Math.min -> long
        result = java.lang.Math.min(v2, v3, v0, v1);
        v0 = result;
        v4 = v1;
        goto L_0292;
        v4 = v1;
        v13 = new androidx.transition.Transition$AnimationInfo();
        result = androidx.transition.Transition.getName(v23); // java.lang.String
        v2 = result;
        result = androidx.transition.ViewUtils.getWindowId(v24); // androidx.transition.WindowIdImpl
        v4 = result;
        v0 = v13;
        v1 = v12;
        v3 = v23;
        v5 = v11;
        androidx.transition.Transition$AnimationInfo.<init>(v0, v1, v2, v3, v4, v5);
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v8, v10, v0);
        v1 = v6.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v10);
        v0 = v0;
        goto L_02e2;
        v17 = v2;
        v18 = v10;
        v19 = v11;
        goto L_02e2;
        v18 = v10;
        v19 = v11;
        v11 = v19 + 1;
        v10 = v18;
        goto L_004a;
        v18 = v10;
        v19 = v11;
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 == null) goto L_034a;
        v2 = 0;
        // virtual: android.util.SparseIntArray.size -> int
        result = android.util.SparseIntArray.size(v9);
        v3 = result;
        if (v2 >= v3) goto L_034a;
        // virtual: android.util.SparseIntArray.keyAt -> int
        result = android.util.SparseIntArray.keyAt(v9, v2);
        v3 = result;
        v4 = v6.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (android.animation.Animator) v0;
        // virtual: android.util.SparseIntArray.valueAt -> int
        result = android.util.SparseIntArray.valueAt(v9, v2);
        v5 = result;
        v10 = (long) v5;
        v10 -= v0;
        // virtual: android.animation.Animator.getStartDelay -> long
        result = android.animation.Animator.getStartDelay(v4);
        v12 = result;
        v10 += v12;
        android.animation.Animator.setStartDelay(v4, v10, v11);
        v2 = v2 + 1;
        goto L_0304;
        return;
    }

    protected void method_34515() {
        v5 = this;
        v0 = v5.mNumInstances; // int
        v1 = 1;
        v0 -= v1;
        v5.mNumInstances = v0; // int
        if (v0 != null) goto L_00d8;
        v0 = v5.mListeners; // java.util.ArrayList
        if (v0 == null) goto L_005e;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_005e;
        v0 = v5.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.clone -> java.lang.Object
        result = java.util.ArrayList.clone(v0);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_005e;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v4 = result;
        v4 = (androidx.transition.Transition$TransitionListener) v0;
        androidx.transition.Transition$TransitionListener.onTransitionEnd(v4, v5);
        v3 = v3 + 1;
        goto L_0042;
        v0 = 0;
        v2 = v5.mStartValues; // androidx.transition.TransitionValuesMaps
        v2 = v2.mItemIdValues; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v2);
        v2 = result;
        v3 = 0;
        if (v0 >= v2) goto L_009a;
        v2 = v5.mStartValues; // androidx.transition.TransitionValuesMaps
        v2 = v2.mItemIdValues; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.valueAt -> java.lang.Object
        result = androidx.collection.LongSparseArray.valueAt(v2, v0);
        v2 = result;
        v2 = (android.view.View) v0;
        if (v2 == null) goto L_0094;
        androidx.core.view.ViewCompat.setHasTransientState(v2, v3);
        v0 = v0 + 1;
        goto L_0060;
        v0 = 0;
        v2 = v5.mEndValues; // androidx.transition.TransitionValuesMaps
        v2 = v2.mItemIdValues; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v2);
        v2 = result;
        if (v0 >= v2) goto L_00d4;
        v2 = v5.mEndValues; // androidx.transition.TransitionValuesMaps
        v2 = v2.mItemIdValues; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.valueAt -> java.lang.Object
        result = androidx.collection.LongSparseArray.valueAt(v2, v0);
        v2 = result;
        v2 = (android.view.View) v0;
        if (v2 == null) goto L_00ce;
        androidx.core.view.ViewCompat.setHasTransientState(v2, v3);
        v0 = v0 + 1;
        goto L_009c;
        v5.mEnded = v1; // boolean
        return;
    }

    public void method_34516() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetIdChildExcludes; // java.util.ArrayList
        // direct: androidx.transition.Transition.excludeId -> java.util.ArrayList
        result = androidx.transition.Transition.excludeId(v1, v0, v2, v3);
        v0 = result;
        v1.mTargetIdChildExcludes = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34517() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetChildExcludes; // java.util.ArrayList
        // direct: androidx.transition.Transition.excludeView -> java.util.ArrayList
        result = androidx.transition.Transition.excludeView(v1, v0, v2, v3);
        v0 = result;
        v1.mTargetChildExcludes = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34518() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetTypeChildExcludes; // java.util.ArrayList
        // direct: androidx.transition.Transition.excludeType -> java.util.ArrayList
        result = androidx.transition.Transition.excludeType(v1, v0, v2, v3);
        v0 = result;
        v1.mTargetTypeChildExcludes = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34521() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetIdExcludes; // java.util.ArrayList
        // direct: androidx.transition.Transition.excludeId -> java.util.ArrayList
        result = androidx.transition.Transition.excludeId(v1, v0, v2, v3);
        v0 = result;
        v1.mTargetIdExcludes = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34522() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetExcludes; // java.util.ArrayList
        // direct: androidx.transition.Transition.excludeView -> java.util.ArrayList
        result = androidx.transition.Transition.excludeView(v1, v0, v2, v3);
        v0 = result;
        v1.mTargetExcludes = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34523() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetTypeExcludes; // java.util.ArrayList
        // direct: androidx.transition.Transition.excludeType -> java.util.ArrayList
        result = androidx.transition.Transition.excludeType(v1, v0, v2, v3);
        v0 = result;
        v1.mTargetTypeExcludes = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34524() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTargetNameExcludes; // java.util.ArrayList
        // static: androidx.transition.Transition.excludeObject -> java.util.ArrayList
        result = androidx.transition.Transition.excludeObject(v0, v2, v3);
        v0 = result;
        v1.mTargetNameExcludes = v0; // java.util.ArrayList
        return v1;
    }

     void method_34527() {
        v6 = this;
        v7 = v12;
        // static: androidx.transition.Transition.getRunningAnimators -> androidx.collection.ArrayMap
        result = androidx.transition.Transition.getRunningAnimators();
        v0 = result;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v0);
        v1 = result;
        if (v7 == null) goto L_006c;
        // static: androidx.transition.ViewUtils.getWindowId -> androidx.transition.WindowIdImpl
        result = androidx.transition.ViewUtils.getWindowId(v7);
        v2 = result;
        v3 = v1 + -1;
        if (v3 < 0) goto L_006c;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v0, v3);
        v4 = result;
        v4 = (androidx.transition.Transition$AnimationInfo) v0;
        v5 = v4.mView; // android.view.View
        if (v5 == null) goto L_0066;
        if (v2 == null) goto L_0066;
        v5 = v4.mWindowId; // androidx.transition.WindowIdImpl
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v2, v5);
        v5 = result;
        if (v5 == null) goto L_0066;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v0, v3);
        v5 = result;
        v5 = (android.animation.Animator) v0;
        android.animation.Animator.end(v5);
        v3 = v3 + -1;
        goto L_0028;
        return;
    }

    public void method_34528() {
        v2 = this;
        v0 = v2.mDuration; // long
        return v0;
    }

    public void method_34529() {
        v1 = this;
        v0 = v1.mEpicenterCallback; // androidx.transition.Transition$EpicenterCallback
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        // virtual: androidx.transition.Transition$EpicenterCallback.onGetEpicenter -> android.graphics.Rect
        result = androidx.transition.Transition$EpicenterCallback.onGetEpicenter(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_34530() {
        v1 = this;
        v0 = v1.mEpicenterCallback; // androidx.transition.Transition$EpicenterCallback
        return v0;
    }

    public void method_34531() {
        v1 = this;
        v0 = v1.mInterpolator; // android.animation.TimeInterpolator
        return v0;
    }

     void method_34532() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        v0 = v7.mParent; // androidx.transition.TransitionSet
        if (v0 == null) goto L_001e;
        // virtual: androidx.transition.TransitionSet.getMatchedTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.TransitionSet.getMatchedTransitionValues(v0, v8, v9);
        v0 = result;
        return v0;
        if (v9 == null) goto L_0028;
        v0 = v7.mStartValuesList; // java.util.ArrayList
        goto L_002c;
        v0 = v7.mEndValuesList; // java.util.ArrayList
        v1 = 0;
        if (v0 != null) goto L_0034;
        return v1;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        v3 = -1;
        v4 = 0;
        if (v4 >= v2) goto L_0068;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v4);
        v5 = result;
        v5 = (androidx.transition.TransitionValues) v0;
        if (v5 != null) goto L_0056;
        return v1;
        v6 = v5.view; // android.view.View
        if (v6 != v8) goto L_0062;
        v3 = v4;
        goto L_0068;
        v4 = v4 + 1;
        goto L_0040;
        v1 = 0;
        if (v3 < 0) goto L_008a;
        if (v9 == null) goto L_0078;
        v4 = v7.mEndValuesList; // java.util.ArrayList
        goto L_007c;
        v4 = v7.mStartValuesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v5 = result;
        v1 = v5;
        v1 = (androidx.transition.TransitionValues) v0;
        return v1;
    }

    public void method_34533() {
        v1 = this;
        v0 = v1.mName; // java.lang.String
        return v0;
    }

    public void method_34534() {
        v1 = this;
        v0 = v1.mPathMotion; // androidx.transition.PathMotion
        return v0;
    }

    public void method_34535() {
        v1 = this;
        v0 = v1.mPropagation; // androidx.transition.TransitionPropagation
        return v0;
    }

    public void method_34537() {
        v2 = this;
        v0 = v2.mStartDelay; // long
        return v0;
    }

    public void method_34538() {
        v1 = this;
        v0 = v1.mTargetIds; // java.util.ArrayList
        return v0;
    }

    public void method_34539() {
        v1 = this;
        v0 = v1.mTargetNames; // java.util.ArrayList
        return v0;
    }

    public void method_34540() {
        v1 = this;
        v0 = v1.mTargetTypes; // java.util.ArrayList
        return v0;
    }

    public void method_34541() {
        v1 = this;
        v0 = v1.mTargets; // java.util.ArrayList
        return v0;
    }

    public void method_34542() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_34543() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mParent; // androidx.transition.TransitionSet
        if (v0 == null) goto L_001e;
        // virtual: androidx.transition.TransitionSet.getTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.TransitionSet.getTransitionValues(v0, v3, v4);
        v0 = result;
        return v0;
        if (v4 == null) goto L_0028;
        v0 = v2.mStartValues; // androidx.transition.TransitionValuesMaps
        goto L_002c;
        v0 = v2.mEndValues; // androidx.transition.TransitionValuesMaps
        v1 = v0.mViewValues; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v1, v3);
        v1 = result;
        v1 = (androidx.transition.TransitionValues) v0;
        return v1;
    }

    public void method_34544() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = 0;
        if (v7 == null) goto L_0084;
        if (v8 == null) goto L_0084;
        // virtual: androidx.transition.Transition.getTransitionProperties -> java.lang.String[]
        result = androidx.transition.Transition.getTransitionProperties(v6);
        v1 = result;
        if (v1 == null) goto L_0046;
        v2 = v1.length;
        v3 = 0;
        if (v3 >= v2) goto L_0044;
        v4 = v0[v1];
        // static: androidx.transition.Transition.isValueChanged -> boolean
        result = androidx.transition.Transition.isValueChanged(v7, v8, v4);
        v5 = result;
        if (v5 == null) goto L_003e;
        v0 = 1;
        goto L_0044;
        v3 = v3 + 1;
        goto L_0026;
        goto L_0084;
        v2 = v7.values; // java.util.Map
        // interface: java.util.Map.keySet -> java.util.Set
        result = java.util.Map.keySet(v2);
        v2 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0084;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        // static: androidx.transition.Transition.isValueChanged -> boolean
        result = androidx.transition.Transition.isValueChanged(v7, v8, v3);
        v4 = result;
        if (v4 == null) goto L_0082;
        v0 = 1;
        goto L_0084;
        goto L_005a;
        return v0;
    }

     void method_34546() {
        v6 = this;
        v7 = v12;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v7);
        v0 = result;
        v1 = v6.mTargetIdExcludes; // java.util.ArrayList
        v2 = 0;
        if (v1 == null) goto L_0030;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v3 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v3);
        v1 = result;
        if (v1 == null) goto L_0030;
        return v2;
        v1 = v6.mTargetExcludes; // java.util.ArrayList
        if (v1 == null) goto L_0046;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v7);
        v1 = result;
        if (v1 == null) goto L_0046;
        return v2;
        v1 = v6.mTargetTypeExcludes; // java.util.ArrayList
        if (v1 == null) goto L_0080;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v3 = 0;
        if (v3 >= v1) goto L_0080;
        v4 = v6.mTargetTypeExcludes; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (java.lang.Class) v0;
        // virtual: java.lang.Class.isInstance -> boolean
        result = java.lang.Class.isInstance(v4, v7);
        v5 = result;
        if (v5 == null) goto L_007a;
        return v2;
        v3 = v3 + 1;
        goto L_0058;
        v1 = v6.mTargetNameExcludes; // java.util.ArrayList
        if (v1 == null) goto L_00ae;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v7);
        v1 = result;
        if (v1 == null) goto L_00ae;
        v1 = v6.mTargetNameExcludes; // java.util.ArrayList
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v7);
        v3 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v3);
        v1 = result;
        if (v1 == null) goto L_00ae;
        return v2;
        v1 = v6.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v3 = 1;
        if (v1 != null) goto L_00fa;
        v1 = v6.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 != null) goto L_00fa;
        v1 = v6.mTargetTypes; // java.util.ArrayList
        if (v1 == null) goto L_00e4;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_00fa;
        v1 = v6.mTargetNames; // java.util.ArrayList
        if (v1 == null) goto L_00f8;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_00fa;
        return v3;
        v1 = v6.mTargetIds; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v4 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v4);
        v1 = result;
        if (v1 != null) goto L_0182;
        v1 = v6.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v7);
        v1 = result;
        if (v1 == null) goto L_0124;
        goto L_0182;
        v1 = v6.mTargetNames; // java.util.ArrayList
        if (v1 == null) goto L_0142;
        // static: androidx.core.view.ViewCompat.getTransitionName -> java.lang.String
        result = androidx.core.view.ViewCompat.getTransitionName(v7);
        v4 = result;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v4);
        v1 = result;
        if (v1 == null) goto L_0142;
        return v3;
        v1 = v6.mTargetTypes; // java.util.ArrayList
        if (v1 == null) goto L_0180;
        v1 = 0;
        v4 = v6.mTargetTypes; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v1 >= v4) goto L_0180;
        v4 = v6.mTargetTypes; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (java.lang.Class) v0;
        // virtual: java.lang.Class.isInstance -> boolean
        result = java.lang.Class.isInstance(v4, v7);
        v4 = result;
        if (v4 == null) goto L_017a;
        return v3;
        v1 = v1 + 1;
        goto L_014c;
        return v2;
        return v3;
    }

    public void method_34554() {
        v7 = this;
        v8 = v13;
        v0 = v7.mEnded; // boolean
        if (v0 != null) goto L_00bc;
        // static: androidx.transition.Transition.getRunningAnimators -> androidx.collection.ArrayMap
        result = androidx.transition.Transition.getRunningAnimators();
        v0 = result;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v0);
        v1 = result;
        // static: androidx.transition.ViewUtils.getWindowId -> androidx.transition.WindowIdImpl
        result = androidx.transition.ViewUtils.getWindowId(v8);
        v2 = result;
        v3 = v1 + -1;
        if (v3 < 0) goto L_006c;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v0, v3);
        v4 = result;
        v4 = (androidx.transition.Transition$AnimationInfo) v0;
        v5 = v4.mView; // android.view.View
        if (v5 == null) goto L_0066;
        v5 = v4.mWindowId; // androidx.transition.WindowIdImpl
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v2, v5);
        v5 = result;
        if (v5 == null) goto L_0066;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v0, v3);
        v5 = result;
        v5 = (android.animation.Animator) v0;
        androidx.transition.AnimatorUtils.pause(v5);
        v3 = v3 + -1;
        goto L_002c;
        v3 = v7.mListeners; // java.util.ArrayList
        if (v3 == null) goto L_00b6;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v3 <= 0) goto L_00b6;
        v3 = v7.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.clone -> java.lang.Object
        result = java.util.ArrayList.clone(v3);
        v3 = result;
        v3 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_00b6;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v5);
        v6 = result;
        v6 = (androidx.transition.Transition$TransitionListener) v0;
        androidx.transition.Transition$TransitionListener.onTransitionPause(v6, v7);
        v5 = v5 + 1;
        goto L_009a;
        v3 = 1;
        v7.mPaused = v3; // boolean
        return;
    }

     void method_34555() {
        v12 = this;
        v13 = v18;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v12.mStartValuesList = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v12.mEndValuesList = v0; // java.util.ArrayList
        v0 = v12.mStartValues; // androidx.transition.TransitionValuesMaps
        v1 = v12.mEndValues; // androidx.transition.TransitionValuesMaps
        androidx.transition.Transition.matchStartAndEnd(v12, v0, v1);
        // static: androidx.transition.Transition.getRunningAnimators -> androidx.collection.ArrayMap
        result = androidx.transition.Transition.getRunningAnimators();
        v0 = result;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v0);
        v1 = result;
        // static: androidx.transition.ViewUtils.getWindowId -> androidx.transition.WindowIdImpl
        result = androidx.transition.ViewUtils.getWindowId(v13);
        v2 = result;
        v3 = v1 + -1;
        if (v3 < 0) goto L_00f2;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v0, v3);
        v4 = result;
        v4 = (android.animation.Animator) v0;
        if (v4 == null) goto L_00ec;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v4);
        v5 = result;
        v5 = (androidx.transition.Transition$AnimationInfo) v0;
        if (v5 == null) goto L_00ec;
        v6 = v5.mView; // android.view.View
        if (v6 == null) goto L_00ec;
        v6 = v5.mWindowId; // androidx.transition.WindowIdImpl
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v2, v6);
        v6 = result;
        if (v6 == null) goto L_00ec;
        v6 = v5.mValues; // androidx.transition.TransitionValues
        v7 = v5.mView; // android.view.View
        v8 = 1;
        // virtual: androidx.transition.Transition.getTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.Transition.getTransitionValues(v12, v7, v8);
        v9 = result;
        // virtual: androidx.transition.Transition.getMatchedTransitionValues -> androidx.transition.TransitionValues
        result = androidx.transition.Transition.getMatchedTransitionValues(v12, v7, v8);
        v10 = result;
        if (v9 != null) goto L_00ac;
        if (v10 == null) goto L_00be;
        v11 = v5.mTransition; // androidx.transition.Transition
        // virtual: androidx.transition.Transition.isTransitionRequired -> boolean
        result = androidx.transition.Transition.isTransitionRequired(v11, v6, v10);
        v11 = result;
        if (v11 == null) goto L_00be;
        goto L_00c0;
        v8 = 0;
        if (v8 == null) goto L_00ec;
        // virtual: android.animation.Animator.isRunning -> boolean
        result = android.animation.Animator.isRunning(v4);
        v11 = result;
        if (v11 != null) goto L_00e6;
        // virtual: android.animation.Animator.isStarted -> boolean
        result = android.animation.Animator.isStarted(v4);
        v11 = result;
        if (v11 == null) goto L_00de;
        goto L_00e6;
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v0, v4);
        goto L_00ec;
        android.animation.Animator.cancel(v4);
        v3 = v3 + -1;
        goto L_004e;
        v6 = v12.mStartValues; // androidx.transition.TransitionValuesMaps
        v7 = v12.mEndValues; // androidx.transition.TransitionValuesMaps
        v8 = v12.mStartValuesList; // java.util.ArrayList
        v9 = v12.mEndValuesList; // java.util.ArrayList
        v4 = v12;
        v5 = v13;
        androidx.transition.Transition.createAnimators(v4, v5, v6, v7, v8, v9);
        androidx.transition.Transition.runAnimators(v12);
        return;
    }

    public void method_34556() {
        v1 = this;
        v2 = v7;
        v0 = v1.mListeners; // java.util.ArrayList
        if (v0 != null) goto L_0012;
        return v1;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        v0 = v1.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = 0;
        v1.mListeners = v0; // java.util.ArrayList
        return v1;
    }

    public void method_34557() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_001e;
        v0 = v2.mTargetIds; // java.util.ArrayList
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v1 = result;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v1);
        return v2;
    }

    public void method_34558() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return v1;
    }

    public void method_34559() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargetTypes; // java.util.ArrayList
        if (v0 == null) goto L_0016;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return v1;
    }

    public void method_34560() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargetNames; // java.util.ArrayList
        if (v0 == null) goto L_0016;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return v1;
    }

    public void method_34561() {
        v7 = this;
        v8 = v13;
        v0 = v7.mPaused; // boolean
        if (v0 == null) goto L_00c4;
        v0 = v7.mEnded; // boolean
        if (v0 != null) goto L_00be;
        // static: androidx.transition.Transition.getRunningAnimators -> androidx.collection.ArrayMap
        result = androidx.transition.Transition.getRunningAnimators();
        v0 = result;
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v0);
        v1 = result;
        // static: androidx.transition.ViewUtils.getWindowId -> androidx.transition.WindowIdImpl
        result = androidx.transition.ViewUtils.getWindowId(v8);
        v2 = result;
        v3 = v1 + -1;
        if (v3 < 0) goto L_0074;
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v0, v3);
        v4 = result;
        v4 = (androidx.transition.Transition$AnimationInfo) v0;
        v5 = v4.mView; // android.view.View
        if (v5 == null) goto L_006e;
        v5 = v4.mWindowId; // androidx.transition.WindowIdImpl
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v2, v5);
        v5 = result;
        if (v5 == null) goto L_006e;
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v0, v3);
        v5 = result;
        v5 = (android.animation.Animator) v0;
        androidx.transition.AnimatorUtils.resume(v5);
        v3 = v3 + -1;
        goto L_0034;
        v3 = v7.mListeners; // java.util.ArrayList
        if (v3 == null) goto L_00be;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v3 <= 0) goto L_00be;
        v3 = v7.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.clone -> java.lang.Object
        result = java.util.ArrayList.clone(v3);
        v3 = result;
        v3 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_00be;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v5);
        v6 = result;
        v6 = (androidx.transition.Transition$TransitionListener) v0;
        androidx.transition.Transition$TransitionListener.onTransitionResume(v6, v7);
        v5 = v5 + 1;
        goto L_00a2;
        v0 = 0;
        v7.mPaused = v0; // boolean
        return;
    }

    protected void method_34563() {
        v4 = this;
        androidx.transition.Transition.start(v4);
        // static: androidx.transition.Transition.getRunningAnimators -> androidx.collection.ArrayMap
        result = androidx.transition.Transition.getRunningAnimators();
        v0 = result;
        v1 = v4.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0050;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (android.animation.Animator) v0;
        // virtual: androidx.collection.ArrayMap.containsKey -> boolean
        result = androidx.collection.ArrayMap.containsKey(v0, v2);
        v3 = result;
        if (v3 == null) goto L_004e;
        androidx.transition.Transition.start(v4);
        androidx.transition.Transition.runAnimator(v4, v2, v0);
        goto L_001e;
        v1 = v4.mAnimators; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        androidx.transition.Transition.end(v4);
        return;
    }

     void method_34564() {
        v0 = this;
        v1 = v6;
        v0.mCanRemoveViews = v1; // boolean
        return;
    }

    public void method_34565() {
        v0 = this;
        v1 = v0;
        v0.mDuration = v1; // long
        return v0;
    }

    public void method_34566() {
        v0 = this;
        v1 = v6;
        v0.mEpicenterCallback = v1; // androidx.transition.Transition$EpicenterCallback
        return;
    }

    public void method_34567() {
        v0 = this;
        v1 = v6;
        v0.mInterpolator = v1; // android.animation.TimeInterpolator
        return v0;
    }

    public void method_34568() {
        v4 = this;
        v5 = v10;
        if (v5 == null) goto L_0074;
        v0 = v5.length;
        if (v0 != null) goto L_0014;
        goto L_0074;
        v0 = 0;
        v1 = v5.length;
        if (v0 >= v1) goto L_0062;
        v1 = v0[v5];
        // static: androidx.transition.Transition.isValidMatch -> boolean
        result = androidx.transition.Transition.isValidMatch(v1);
        v2 = result;
        if (v2 == null) goto L_0050;
        // static: androidx.transition.Transition.alreadyContains -> boolean
        result = androidx.transition.Transition.alreadyContains(v5, v0);
        v2 = result;
        if (v2 != null) goto L_003e;
        v0 = v0 + 1;
        goto L_0016;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "matches contains a duplicate value";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "matches contains invalid value";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        // virtual: int[].clone -> java.lang.Object
        result = int[].clone(v5);
        v0 = result;
        v0 = (int[]) v0;
        v4.mMatchOrder = v0; // int[]
        goto L_007c;
        v0 = androidx.transition.Transition.DEFAULT_MATCH_ORDER; // static int[]
        v4.mMatchOrder = v0; // int[]
        return;
    }

    public void method_34569() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_0016;
        v0 = androidx.transition.Transition.STRAIGHT_PATH_MOTION; // static androidx.transition.PathMotion
        v1.mPathMotion = v0; // androidx.transition.PathMotion
        goto L_001a;
        v1.mPathMotion = v2; // androidx.transition.PathMotion
        return;
    }

    public void method_34570() {
        v0 = this;
        v1 = v6;
        v0.mPropagation = v1; // androidx.transition.TransitionPropagation
        return;
    }

     void method_34571() {
        v0 = this;
        v1 = v6;
        v0.mSceneRoot = v1; // android.view.ViewGroup
        return v0;
    }

    public void method_34572() {
        v0 = this;
        v1 = v0;
        v0.mStartDelay = v1; // long
        return v0;
    }

    protected void method_34573() {
        v4 = this;
        v0 = v4.mNumInstances; // int
        if (v0 != null) goto L_005c;
        v0 = v4.mListeners; // java.util.ArrayList
        if (v0 == null) goto L_0056;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_0056;
        v0 = v4.mListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.clone -> java.lang.Object
        result = java.util.ArrayList.clone(v0);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0056;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v3 = result;
        v3 = (androidx.transition.Transition$TransitionListener) v0;
        androidx.transition.Transition$TransitionListener.onTransitionStart(v3, v4);
        v2 = v2 + 1;
        goto L_003a;
        v0 = 0;
        v4.mEnded = v0; // boolean
        v0 = v4.mNumInstances; // int
        v0 = v0 + 1;
        v4.mNumInstances = v0; // int
        return;
    }

    public void method_34574() {
        v1 = this;
        v0 = "";
        // virtual: androidx.transition.Transition.toString -> java.lang.String
        result = androidx.transition.Transition.toString(v1, v0);
        v0 = result;
        return v0;
    }

     void method_34575() {
        v8 = this;
        v9 = v14;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v9);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v8);
        v1 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "@";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v8);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = v8.mDuration; // long
        v3 = -1L;
        v5 = ") ";
        v6 = cmp-long(v1, v3);
        if (v6 == null) goto L_00ae;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = "dur(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v6 = v8.mDuration; // long
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = v8.mStartDelay; // long
        v6 = cmp-long(v1, v3);
        if (v6 == null) goto L_00ee;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = "dly(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v8.mStartDelay; // long
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = v8.mInterpolator; // android.animation.TimeInterpolator
        if (v1 == null) goto L_012a;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = "interp(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v8.mInterpolator; // android.animation.TimeInterpolator
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = v8.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 > 0) goto L_014a;
        v1 = v8.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_0280;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = "tgts(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = v8.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = ", ";
        if (v1 <= 0) goto L_01e8;
        v1 = 0;
        v3 = v8.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v1 >= v3) goto L_01e8;
        if (v1 <= 0) goto L_01b8;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        v4 = v8.mTargetIds; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v1 = v1 + 1;
        goto L_0186;
        v1 = v8.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_025c;
        v1 = 0;
        v3 = v8.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v1 >= v3) goto L_025c;
        if (v1 <= 0) goto L_022c;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        v4 = v8.mTargets; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v1 = v1 + 1;
        goto L_01fa;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: Transition$TransitionListener ---
// Decompiled from: Landroidx/transition/Transition$TransitionListener;
public interface Transition$TransitionListener {


    public abstract void onTransitionCancel(androidx.transition.Transition p0);

    public abstract void onTransitionEnd(androidx.transition.Transition p0);

    public abstract void onTransitionPause(androidx.transition.Transition p0);

    public abstract void onTransitionResume(androidx.transition.Transition p0);

    public abstract void onTransitionStart(androidx.transition.Transition p0);

}

// --- Inner/Anonymous class: Transition$EpicenterCallback ---
// Decompiled from: Landroidx/transition/Transition$EpicenterCallback;
public abstract class Transition$EpicenterCallback {


    public void EpicenterCallback() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public abstract void method_34409();

}

// --- Inner/Anonymous class: Transition$1 ---
// Decompiled from: Landroidx/transition/Transition$1;
final class Transition$1 extends androidx.transition.PathMotion {


     void 1() {
        v0 = this;
        v0 = /* new androidx.transition.PathMotion(); */ androidx.transition.PathMotion.<init>(v0);
        return;
    }

    public void method_34387() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        android.graphics.Path.moveTo(v0, v2, v3);
        android.graphics.Path.lineTo(v0, v4, v5);
        return v0;
    }

}

// --- Inner/Anonymous class: Transition$2 ---
// Decompiled from: Landroidx/transition/Transition$2;
 class Transition$2 extends android.animation.AnimatorListenerAdapter {


    // --- Instance Fields ---
    final androidx.transition.Transition this$0;
    final androidx.collection.ArrayMap val$runningAnimators;

     void 2(androidx.transition.Transition p0, androidx.collection.ArrayMap p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.transition.Transition
        v0.val$runningAnimators = v2; // androidx.collection.ArrayMap
        v0 = /* new android.animation.AnimatorListenerAdapter(); */ android.animation.AnimatorListenerAdapter.<init>(v0);
        return;
    }

    public void method_34391() {
        v1 = this;
        v2 = v7;
        v0 = v1.val$runningAnimators; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v0, v2);
        v0 = v1.this$0; // androidx.transition.Transition
        v0 = v0.mCurrentAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

    public void method_34392() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.transition.Transition
        v0 = v0.mCurrentAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

}

// --- Inner/Anonymous class: Transition$3 ---
// Decompiled from: Landroidx/transition/Transition$3;
 class Transition$3 extends android.animation.AnimatorListenerAdapter {


    // --- Instance Fields ---
    final androidx.transition.Transition this$0;

     void 3(androidx.transition.Transition p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.transition.Transition
        v0 = /* new android.animation.AnimatorListenerAdapter(); */ android.animation.AnimatorListenerAdapter.<init>(v0);
        return;
    }

    public void method_34397() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.transition.Transition
        androidx.transition.Transition.end(v0);
        android.animation.Animator.removeListener(v2, v1);
        return;
    }

}

// --- Inner/Anonymous class: Transition$AnimationInfo ---
// Decompiled from: Landroidx/transition/Transition$AnimationInfo;
 class Transition$AnimationInfo {


    // --- Instance Fields ---
     java.lang.String mName;
     androidx.transition.Transition mTransition;
     androidx.transition.TransitionValues mValues;
     android.view.View mView;
     androidx.transition.WindowIdImpl mWindowId;

     void AnimationInfo(android.view.View p0, java.lang.String p1, androidx.transition.Transition p2, androidx.transition.WindowIdImpl p3, androidx.transition.TransitionValues p4) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mView = v1; // android.view.View
        v0.mName = v2; // java.lang.String
        v0.mValues = v5; // androidx.transition.TransitionValues
        v0.mWindowId = v4; // androidx.transition.WindowIdImpl
        v0.mTransition = v3; // androidx.transition.Transition
        return;
    }

}

// --- Inner/Anonymous class: Transition$ArrayListManager ---
// Decompiled from: Landroidx/transition/Transition$ArrayListManager;
 class Transition$ArrayListManager {


    private void ArrayListManager() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static java.util.ArrayList add(java.util.ArrayList p0, java.lang.Object p1) {
        v1 = p0;
        v2 = p1;
        if (v1 != null) goto L_0018;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = v0;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v1, v2);
        v0 = result;
        if (v0 != null) goto L_002a;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        return v1;
    }

    static java.util.ArrayList remove(java.util.ArrayList p0, java.lang.Object p1) {
        v1 = p0;
        v2 = p1;
        if (v1 == null) goto L_0020;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v2);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        v1 = 0;
        return v1;
    }

}

// --- Inner/Anonymous class: Transition$MatchOrder ---
// Decompiled from: Landroidx/transition/Transition$MatchOrder;
public interface Transition$MatchOrder extends java.lang.annotation.Annotation {

}
