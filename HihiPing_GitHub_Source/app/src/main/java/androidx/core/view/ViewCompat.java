package androidx.core.view;

// Decompiled from: Landroidx/core/view/ViewCompat;
public class ViewCompat {

    // --- Static Fields ---
    public static final int ACCESSIBILITY_LIVE_REGION_ASSERTIVE;
    public static final int ACCESSIBILITY_LIVE_REGION_NONE;
    public static final int ACCESSIBILITY_LIVE_REGION_POLITE;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_AUTO;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_YES;
    public static final int LAYER_TYPE_HARDWARE;
    public static final int LAYER_TYPE_NONE;
    public static final int LAYER_TYPE_SOFTWARE;
    public static final int LAYOUT_DIRECTION_INHERIT;
    public static final int LAYOUT_DIRECTION_LOCALE;
    public static final int LAYOUT_DIRECTION_LTR;
    public static final int LAYOUT_DIRECTION_RTL;
    public static final int MEASURED_HEIGHT_STATE_SHIFT;
    public static final int MEASURED_SIZE_MASK;
    public static final int MEASURED_STATE_MASK;
    public static final int MEASURED_STATE_TOO_SMALL;
    public static final int OVER_SCROLL_ALWAYS;
    public static final int OVER_SCROLL_IF_CONTENT_SCROLLS;
    public static final int OVER_SCROLL_NEVER;
    public static final int SCROLL_AXIS_HORIZONTAL;
    public static final int SCROLL_AXIS_NONE;
    public static final int SCROLL_AXIS_VERTICAL;
    public static final int SCROLL_INDICATOR_BOTTOM;
    public static final int SCROLL_INDICATOR_END;
    public static final int SCROLL_INDICATOR_LEFT;
    public static final int SCROLL_INDICATOR_RIGHT;
    public static final int SCROLL_INDICATOR_START;
    public static final int SCROLL_INDICATOR_TOP;
    private static java.lang.String TAG;
    public static final int TYPE_NON_TOUCH;
    public static final int TYPE_TOUCH;
    private static boolean sAccessibilityDelegateCheckFailed;
    private static java.lang.reflect.Field sAccessibilityDelegateField;
    private static java.lang.reflect.Method sChildrenDrawingOrderMethod;
    private static java.lang.reflect.Method sDispatchFinishTemporaryDetach;
    private static java.lang.reflect.Method sDispatchStartTemporaryDetach;
    private static java.lang.reflect.Field sMinHeightField;
    private static boolean sMinHeightFieldFetched;
    private static java.lang.reflect.Field sMinWidthField;
    private static boolean sMinWidthFieldFetched;
    private static final java.util.concurrent.atomic.AtomicInteger sNextGeneratedId;
    private static boolean sTempDetachBound;
    private static java.lang.ThreadLocal sThreadLocalRect;
    private static java.util.WeakHashMap sTransitionNameMap;
    private static java.util.WeakHashMap sViewPropertyAnimatorMap;

    static {
        v0 = "ViewCompat";
        androidx.core.view.ViewCompat.TAG = v0; // static java.lang.String
        v0 = new java.util.concurrent.atomic.AtomicInteger();
        v1 = 1;
        v0 = /* new java.util.concurrent.atomic.AtomicInteger(v1); */ java.util.concurrent.atomic.AtomicInteger.<init>(v0, v1);
        androidx.core.view.ViewCompat.sNextGeneratedId = v0; // static java.util.concurrent.atomic.AtomicInteger
        v0 = 0;
        androidx.core.view.ViewCompat.sViewPropertyAnimatorMap = v0; // static java.util.WeakHashMap
        v0 = 0;
        androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed = v0; // static boolean
        return;
    }

    protected void ViewCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void addKeyboardNavigationClusters(android.view.View p0, java.util.Collection p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        android.view.View.addKeyboardNavigationClusters(v2, v3, v4);
        return;
    }

    public static void addOnUnhandledKeyEventListener(android.view.View p0, androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0056;
        v0 = androidx.core.R$id.tag_unhandled_key_listeners; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v3, v0);
        v0 = result;
        v0 = (java.util.Map) v0;
        if (v0 != null) goto L_003e;
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        v0 = v1;
        v1 = androidx.core.R$id.tag_unhandled_key_listeners; // static int
        android.view.View.setTag(v3, v1, v0);
        v1 = new androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerWrapper();
        v1 = /* new androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerWrapper(v4); */ androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerWrapper.<init>(v1, v4);
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v0, v4, v1);
        android.view.View.addOnUnhandledKeyEventListener(v3, v1);
        return;
        v0 = androidx.core.R$id.tag_unhandled_key_listeners; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v3, v0);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 != null) goto L_0080;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v0 = v1;
        v1 = androidx.core.R$id.tag_unhandled_key_listeners; // static int
        android.view.View.setTag(v3, v1, v0);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v2 = 1;
        if (v1 != v2) goto L_009a;
        androidx.core.view.ViewCompat$UnhandledKeyEventManager.registerListeningView(v3);
        return;
    }

    public static androidx.core.view.ViewPropertyAnimatorCompat animate(android.view.View p0) {
        v2 = p0;
        v0 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap; // static java.util.WeakHashMap
        if (v0 != null) goto L_001a;
        v0 = new java.util.WeakHashMap();
        v0 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v0);
        androidx.core.view.ViewCompat.sViewPropertyAnimatorMap = v0; // static java.util.WeakHashMap
        v0 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap; // static java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v2);
        v0 = result;
        v0 = (androidx.core.view.ViewPropertyAnimatorCompat) v0;
        if (v0 != null) goto L_0044;
        v1 = new androidx.core.view.ViewPropertyAnimatorCompat();
        v1 = /* new androidx.core.view.ViewPropertyAnimatorCompat(v2); */ androidx.core.view.ViewPropertyAnimatorCompat.<init>(v1, v2);
        v0 = v1;
        v1 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap; // static java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v1, v2, v0);
        return v0;
    }

    private static void bindTempDetach() {
        v0 = android.view.View.class;
        v1 = "dispatchStartTemporaryDetach";
        v2 = 0;
        v3 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v3);
        v0 = result;
        androidx.core.view.ViewCompat.sDispatchStartTemporaryDetach = v0; // static java.lang.reflect.Method
        v0 = android.view.View.class;
        v1 = "dispatchFinishTemporaryDetach";
        v2 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v2);
        v0 = result;
        androidx.core.view.ViewCompat.sDispatchFinishTemporaryDetach = v0; // static java.lang.reflect.Method
        goto L_004c;
        v0 = exception;
        v1 = "ViewCompat";
        v2 = "Couldn't find method";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        v0 = 1;
        androidx.core.view.ViewCompat.sTempDetachBound = v0; // static boolean
        return;
    }

    public static boolean canScrollHorizontally(android.view.View p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.View.canScrollHorizontally -> boolean
        result = android.view.View.canScrollHorizontally(v1, v2);
        v0 = result;
        return v0;
    }

    public static boolean canScrollVertically(android.view.View p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.View.canScrollVertically -> boolean
        result = android.view.View.canScrollVertically(v1, v2);
        v0 = result;
        return v0;
    }

    public static void cancelDragAndDrop(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0016;
        android.view.View.cancelDragAndDrop(v2);
        return;
    }

    public static int combineMeasuredStates(int p0, int p1) {
        v1 = p0;
        v2 = p1;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v1, v2);
        v0 = result;
        return v0;
    }

    private static void compatOffsetLeftAndRight(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        android.view.View.offsetLeftAndRight(v2, v3);
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v0 = result;
        if (v0 != null) goto L_003c;
        androidx.core.view.ViewCompat.tickleInvalidationFlag(v2);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_003c;
        v1 = v0;
        v1 = (android.view.View) v0;
        androidx.core.view.ViewCompat.tickleInvalidationFlag(v1);
        return;
    }

    private static void compatOffsetTopAndBottom(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        android.view.View.offsetTopAndBottom(v2, v3);
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v0 = result;
        if (v0 != null) goto L_003c;
        androidx.core.view.ViewCompat.tickleInvalidationFlag(v2);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_003c;
        v1 = v0;
        v1 = (android.view.View) v0;
        androidx.core.view.ViewCompat.tickleInvalidationFlag(v1);
        return;
    }

    public static androidx.core.view.WindowInsetsCompat dispatchApplyWindowInsets(android.view.View p0, androidx.core.view.WindowInsetsCompat p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0042;
        // static: androidx.core.view.WindowInsetsCompat.unwrap -> java.lang.Object
        result = androidx.core.view.WindowInsetsCompat.unwrap(v4);
        v0 = result;
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.View.dispatchApplyWindowInsets -> android.view.WindowInsets
        result = android.view.View.dispatchApplyWindowInsets(v3, v0);
        v1 = result;
        if (v1 == v0) goto L_0038;
        v2 = new android.view.WindowInsets();
        v2 = /* new android.view.WindowInsets(v1); */ android.view.WindowInsets.<init>(v2, v1);
        v0 = v2;
        // static: androidx.core.view.WindowInsetsCompat.wrap -> androidx.core.view.WindowInsetsCompat
        result = androidx.core.view.WindowInsetsCompat.wrap(v0);
        v2 = result;
        return v2;
        return v4;
    }

    public static void dispatchFinishTemporaryDetach(android.view.View p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0018;
        android.view.View.dispatchFinishTemporaryDetach(v3);
        goto L_0058;
        v0 = androidx.core.view.ViewCompat.sTempDetachBound; // static boolean
        if (v0 != null) goto L_0026;
        androidx.core.view.ViewCompat.bindTempDetach();
        v0 = androidx.core.view.ViewCompat.sDispatchFinishTemporaryDetach; // static java.lang.reflect.Method
        if (v0 == null) goto L_0052;
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v1);
        goto L_0050;
        v0 = exception;
        v1 = "ViewCompat";
        v2 = "Error calling dispatchFinishTemporaryDetach";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2, v0);
        goto L_0058;
        android.view.View.onFinishTemporaryDetach(v3);
        return;
    }

    public static boolean dispatchNestedFling(android.view.View p0, float p1, float p2, boolean p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        // virtual: android.view.View.dispatchNestedFling -> boolean
        result = android.view.View.dispatchNestedFling(v2, v3, v4, v5);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_003e;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        // interface: androidx.core.view.NestedScrollingChild.dispatchNestedFling -> boolean
        result = androidx.core.view.NestedScrollingChild.dispatchNestedFling(v0, v3, v4, v5);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean dispatchNestedPreFling(android.view.View p0, float p1, float p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        // virtual: android.view.View.dispatchNestedPreFling -> boolean
        result = android.view.View.dispatchNestedPreFling(v2, v3, v4);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_003a;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        // interface: androidx.core.view.NestedScrollingChild.dispatchNestedPreFling -> boolean
        result = androidx.core.view.NestedScrollingChild.dispatchNestedPreFling(v0, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean dispatchNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3, int[] p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002a;
        // virtual: android.view.View.dispatchNestedPreScroll -> boolean
        result = android.view.View.dispatchNestedPreScroll(v2, v3, v4, v5, v6);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_0042;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        // interface: androidx.core.view.NestedScrollingChild.dispatchNestedPreScroll -> boolean
        result = androidx.core.view.NestedScrollingChild.dispatchNestedPreScroll(v0, v3, v4, v5, v6);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean dispatchNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3, int[] p4, int p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v0 = (v7 instanceof androidx.core.view.NestedScrollingChild2) ? 1 : 0;
        if (v0 == null) goto L_003a;
        v1 = v7;
        v1 = (androidx.core.view.NestedScrollingChild2) v0;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        v6 = v12;
        result = androidx.core.view.NestedScrollingChild2.dispatchNestedPreScroll(v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
        if (v12 != null) goto L_0048;
        // static: androidx.core.view.ViewCompat.dispatchNestedPreScroll -> boolean
        result = androidx.core.view.ViewCompat.dispatchNestedPreScroll(v7, v8, v9, v10, v11);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean dispatchNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4, int[] p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002e;
        result = android.view.View.dispatchNestedScroll(v7, v8, v9, v10, v11, v12); // boolean
        v0 = result;
        return v0;
        v0 = (v7 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_0050;
        v1 = v7;
        v1 = (androidx.core.view.NestedScrollingChild) v0;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        v6 = v12;
        result = androidx.core.view.NestedScrollingChild.dispatchNestedScroll(v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean dispatchNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4, int[] p5, int p6) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v14 = p6;
        v0 = (v8 instanceof androidx.core.view.NestedScrollingChild2) ? 1 : 0;
        if (v0 == null) goto L_0040;
        v1 = v8;
        v1 = (androidx.core.view.NestedScrollingChild2) v0;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        result = androidx.core.view.NestedScrollingChild2.dispatchNestedScroll(v1, v2, v3, v4, v5, v6, v7); // boolean
        v0 = result;
        return v0;
        if (v14 != null) goto L_004e;
        result = androidx.core.view.ViewCompat.dispatchNestedScroll(v8, v9, v10, v11, v12, v13); // boolean
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void dispatchStartTemporaryDetach(android.view.View p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0018;
        android.view.View.dispatchStartTemporaryDetach(v3);
        goto L_0058;
        v0 = androidx.core.view.ViewCompat.sTempDetachBound; // static boolean
        if (v0 != null) goto L_0026;
        androidx.core.view.ViewCompat.bindTempDetach();
        v0 = androidx.core.view.ViewCompat.sDispatchStartTemporaryDetach; // static java.lang.reflect.Method
        if (v0 == null) goto L_0052;
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v1);
        goto L_0050;
        v0 = exception;
        v1 = "ViewCompat";
        v2 = "Error calling dispatchStartTemporaryDetach";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2, v0);
        goto L_0058;
        android.view.View.onStartTemporaryDetach(v3);
        return;
    }

    static boolean dispatchUnhandledKeyEventBeforeCallback(android.view.View p0, android.view.KeyEvent p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0018;
        v0 = 0;
        return v0;
        // static: androidx.core.view.ViewCompat$UnhandledKeyEventManager.at -> androidx.core.view.ViewCompat$UnhandledKeyEventManager
        result = androidx.core.view.ViewCompat$UnhandledKeyEventManager.at(v2);
        v0 = result;
        // virtual: androidx.core.view.ViewCompat$UnhandledKeyEventManager.dispatch -> boolean
        result = androidx.core.view.ViewCompat$UnhandledKeyEventManager.dispatch(v0, v2, v3);
        v0 = result;
        return v0;
    }

    static boolean dispatchUnhandledKeyEventBeforeHierarchy(android.view.View p0, android.view.KeyEvent p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0018;
        v0 = 0;
        return v0;
        // static: androidx.core.view.ViewCompat$UnhandledKeyEventManager.at -> androidx.core.view.ViewCompat$UnhandledKeyEventManager
        result = androidx.core.view.ViewCompat$UnhandledKeyEventManager.at(v2);
        v0 = result;
        // virtual: androidx.core.view.ViewCompat$UnhandledKeyEventManager.preDispatch -> boolean
        result = androidx.core.view.ViewCompat$UnhandledKeyEventManager.preDispatch(v0, v3);
        v0 = result;
        return v0;
    }

    public static int generateViewId() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0016;
        // static: android.view.View.generateViewId -> int
        result = android.view.View.generateViewId();
        v0 = result;
        return v0;
        v0 = androidx.core.view.ViewCompat.sNextGeneratedId; // static java.util.concurrent.atomic.AtomicInteger
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v0);
        v1 = result;
        v2 = v1 + 1;
        v3 = 16777215;
        if (v2 <= v3) goto L_0032;
        v2 = 1;
        // virtual: java.util.concurrent.atomic.AtomicInteger.compareAndSet -> boolean
        result = java.util.concurrent.atomic.AtomicInteger.compareAndSet(v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0040;
        return v1;
        goto L_0016;
    }

    public static int getAccessibilityLiveRegion(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getAccessibilityLiveRegion -> int
        result = android.view.View.getAccessibilityLiveRegion(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeProviderCompat getAccessibilityNodeProvider(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0028;
        // virtual: android.view.View.getAccessibilityNodeProvider -> android.view.accessibility.AccessibilityNodeProvider
        result = android.view.View.getAccessibilityNodeProvider(v2);
        v0 = result;
        if (v0 == null) goto L_0028;
        v1 = new androidx.core.view.accessibility.AccessibilityNodeProviderCompat();
        v1 = /* new androidx.core.view.accessibility.AccessibilityNodeProviderCompat(v0); */ androidx.core.view.accessibility.AccessibilityNodeProviderCompat.<init>(v1, v0);
        return v1;
        v0 = 0;
        return v0;
    }

    public static float getAlpha(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v1);
        v0 = result;
        return v0;
    }

    public static android.content.res.ColorStateList getBackgroundTintList(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getBackgroundTintList -> android.content.res.ColorStateList
        result = android.view.View.getBackgroundTintList(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.TintableBackgroundView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.view.TintableBackgroundView) v0;
        // interface: androidx.core.view.TintableBackgroundView.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.core.view.TintableBackgroundView.getSupportBackgroundTintList(v0);
        v0 = result;
        goto L_0034;
        v0 = 0;
        return v0;
    }

    public static android.graphics.PorterDuff$Mode getBackgroundTintMode(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = android.view.View.getBackgroundTintMode(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.TintableBackgroundView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.view.TintableBackgroundView) v0;
        // interface: androidx.core.view.TintableBackgroundView.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.view.TintableBackgroundView.getSupportBackgroundTintMode(v0);
        v0 = result;
        goto L_0034;
        v0 = 0;
        return v0;
    }

    public static android.graphics.Rect getClipBounds(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getClipBounds -> android.graphics.Rect
        result = android.view.View.getClipBounds(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.view.Display getDisplay(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getDisplay -> android.view.Display
        result = android.view.View.getDisplay(v2);
        v0 = result;
        return v0;
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v2);
        v0 = result;
        if (v0 == null) goto L_004a;
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v2);
        v0 = result;
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        // interface: android.view.WindowManager.getDefaultDisplay -> android.view.Display
        result = android.view.WindowManager.getDefaultDisplay(v0);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    public static float getElevation(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getElevation -> float
        result = android.view.View.getElevation(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    private static android.graphics.Rect getEmptyTempRect() {
        v0 = androidx.core.view.ViewCompat.sThreadLocalRect; // static java.lang.ThreadLocal
        if (v0 != null) goto L_0016;
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.core.view.ViewCompat.sThreadLocalRect = v0; // static java.lang.ThreadLocal
        v0 = androidx.core.view.ViewCompat.sThreadLocalRect; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v0 = result;
        v0 = (android.graphics.Rect) v0;
        if (v0 != null) goto L_0040;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v0 = v1;
        v1 = androidx.core.view.ViewCompat.sThreadLocalRect; // static java.lang.ThreadLocal
        java.lang.ThreadLocal.set(v1, v0);
        android.graphics.Rect.setEmpty(v0);
        return v0;
    }

    public static boolean getFitsSystemWindows(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getFitsSystemWindows -> boolean
        result = android.view.View.getFitsSystemWindows(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getImportantForAccessibility(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getImportantForAccessibility -> int
        result = android.view.View.getImportantForAccessibility(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getImportantForAutofill(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getImportantForAutofill -> int
        result = android.view.View.getImportantForAutofill(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getLabelFor(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getLabelFor -> int
        result = android.view.View.getLabelFor(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getLayerType(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getLayerType -> int
        result = android.view.View.getLayerType(v1);
        v0 = result;
        return v0;
    }

    public static int getLayoutDirection(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getLayoutDirection -> int
        result = android.view.View.getLayoutDirection(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.graphics.Matrix getMatrix(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getMatrix -> android.graphics.Matrix
        result = android.view.View.getMatrix(v1);
        v0 = result;
        return v0;
    }

    public static int getMeasuredHeightAndState(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getMeasuredHeightAndState -> int
        result = android.view.View.getMeasuredHeightAndState(v1);
        v0 = result;
        return v0;
    }

    public static int getMeasuredState(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v1);
        v0 = result;
        return v0;
    }

    public static int getMeasuredWidthAndState(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getMeasuredWidthAndState -> int
        result = android.view.View.getMeasuredWidthAndState(v1);
        v0 = result;
        return v0;
    }

    public static int getMinimumHeight(android.view.View p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getMinimumHeight -> int
        result = android.view.View.getMinimumHeight(v3);
        v0 = result;
        return v0;
        v0 = androidx.core.view.ViewCompat.sMinHeightFieldFetched; // static boolean
        if (v0 != null) goto L_0048;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "mMinHeight";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v1, v2);
        v1 = result;
        androidx.core.view.ViewCompat.sMinHeightField = v1; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v1, v0);
        goto L_0044;
        v1 = exception;
        androidx.core.view.ViewCompat.sMinHeightFieldFetched = v0; // static boolean
        v0 = androidx.core.view.ViewCompat.sMinHeightField; // static java.lang.reflect.Field
        if (v0 == null) goto L_0068;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v3);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v0 = 0;
        return v0;
    }

    public static int getMinimumWidth(android.view.View p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getMinimumWidth -> int
        result = android.view.View.getMinimumWidth(v3);
        v0 = result;
        return v0;
        v0 = androidx.core.view.ViewCompat.sMinWidthFieldFetched; // static boolean
        if (v0 != null) goto L_0048;
        v0 = 1;
        v1 = android.view.View.class;
        v2 = "mMinWidth";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v1, v2);
        v1 = result;
        androidx.core.view.ViewCompat.sMinWidthField = v1; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v1, v0);
        goto L_0044;
        v1 = exception;
        androidx.core.view.ViewCompat.sMinWidthFieldFetched = v0; // static boolean
        v0 = androidx.core.view.ViewCompat.sMinWidthField; // static java.lang.reflect.Field
        if (v0 == null) goto L_0068;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v3);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v0 = 0;
        return v0;
    }

    public static int getNextClusterForwardId(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getNextClusterForwardId -> int
        result = android.view.View.getNextClusterForwardId(v2);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public static int getOverScrollMode(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getOverScrollMode -> int
        result = android.view.View.getOverScrollMode(v1);
        v0 = result;
        return v0;
    }

    public static int getPaddingEnd(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getPaddingEnd -> int
        result = android.view.View.getPaddingEnd(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.getPaddingRight -> int
        result = android.view.View.getPaddingRight(v2);
        v0 = result;
        return v0;
    }

    public static int getPaddingStart(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getPaddingStart -> int
        result = android.view.View.getPaddingStart(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.getPaddingLeft -> int
        result = android.view.View.getPaddingLeft(v2);
        v0 = result;
        return v0;
    }

    public static android.view.ViewParent getParentForAccessibility(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getParentForAccessibility -> android.view.ViewParent
        result = android.view.View.getParentForAccessibility(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v0 = result;
        return v0;
    }

    public static float getPivotX(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getPivotX -> float
        result = android.view.View.getPivotX(v1);
        v0 = result;
        return v0;
    }

    public static float getPivotY(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getPivotY -> float
        result = android.view.View.getPivotY(v1);
        v0 = result;
        return v0;
    }

    public static float getRotation(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getRotation -> float
        result = android.view.View.getRotation(v1);
        v0 = result;
        return v0;
    }

    public static float getRotationX(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getRotationX -> float
        result = android.view.View.getRotationX(v1);
        v0 = result;
        return v0;
    }

    public static float getRotationY(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getRotationY -> float
        result = android.view.View.getRotationY(v1);
        v0 = result;
        return v0;
    }

    public static float getScaleX(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getScaleX -> float
        result = android.view.View.getScaleX(v1);
        v0 = result;
        return v0;
    }

    public static float getScaleY(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getScaleY -> float
        result = android.view.View.getScaleY(v1);
        v0 = result;
        return v0;
    }

    public static int getScrollIndicators(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getScrollIndicators -> int
        result = android.view.View.getScrollIndicators(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.String getTransitionName(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getTransitionName -> java.lang.String
        result = android.view.View.getTransitionName(v2);
        v0 = result;
        return v0;
        v0 = androidx.core.view.ViewCompat.sTransitionNameMap; // static java.util.WeakHashMap
        if (v0 != null) goto L_0026;
        v0 = 0;
        return v0;
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v2);
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    public static float getTranslationX(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v1);
        v0 = result;
        return v0;
    }

    public static float getTranslationY(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v1);
        v0 = result;
        return v0;
    }

    public static float getTranslationZ(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getTranslationZ -> float
        result = android.view.View.getTranslationZ(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getWindowSystemUiVisibility(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getWindowSystemUiVisibility -> int
        result = android.view.View.getWindowSystemUiVisibility(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static float getX(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getX -> float
        result = android.view.View.getX(v1);
        v0 = result;
        return v0;
    }

    public static float getY(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getY -> float
        result = android.view.View.getY(v1);
        v0 = result;
        return v0;
    }

    public static float getZ(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.getZ -> float
        result = android.view.View.getZ(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean hasAccessibilityDelegate(android.view.View p0) {
        v4 = p0;
        v0 = androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed; // static boolean
        v1 = 0;
        if (v0 == null) goto L_0010;
        return v1;
        v0 = androidx.core.view.ViewCompat.sAccessibilityDelegateField; // static java.lang.reflect.Field
        v2 = 1;
        if (v0 != null) goto L_0040;
        v0 = android.view.View.class;
        v3 = "mAccessibilityDelegate";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v3);
        v0 = result;
        androidx.core.view.ViewCompat.sAccessibilityDelegateField = v0; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v0, v2);
        goto L_0040;
        v0 = exception;
        androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed = v2; // static boolean
        return v1;
        v0 = androidx.core.view.ViewCompat.sAccessibilityDelegateField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v4);
        v0 = result;
        if (v0 == null) goto L_0052;
        v1 = 1;
        return v1;
        v0 = exception;
        androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed = v2; // static boolean
        return v1;
    }

    public static boolean hasExplicitFocusable(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.hasExplicitFocusable -> boolean
        result = android.view.View.hasExplicitFocusable(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v2);
        v0 = result;
        return v0;
    }

    public static boolean hasNestedScrollingParent(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.hasNestedScrollingParent -> boolean
        result = android.view.View.hasNestedScrollingParent(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        // interface: androidx.core.view.NestedScrollingChild.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChild.hasNestedScrollingParent(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean hasNestedScrollingParent(android.view.View p0, int p1) {
        v1 = p0;
        v2 = p1;
        v0 = (v1 instanceof androidx.core.view.NestedScrollingChild2) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v1;
        v0 = (androidx.core.view.NestedScrollingChild2) v0;
        // interface: androidx.core.view.NestedScrollingChild2.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChild2.hasNestedScrollingParent(v0, v2);
        goto L_002c;
        if (v2 != null) goto L_002c;
        // static: androidx.core.view.ViewCompat.hasNestedScrollingParent -> boolean
        result = androidx.core.view.ViewCompat.hasNestedScrollingParent(v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean hasOnClickListeners(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.hasOnClickListeners -> boolean
        result = android.view.View.hasOnClickListeners(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean hasOverlappingRendering(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.hasOverlappingRendering -> boolean
        result = android.view.View.hasOverlappingRendering(v2);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public static boolean hasTransientState(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.hasTransientState -> boolean
        result = android.view.View.hasTransientState(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isAttachedToWindow(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isAttachedToWindow -> boolean
        result = android.view.View.isAttachedToWindow(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.getWindowToken -> android.os.IBinder
        result = android.view.View.getWindowToken(v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    public static boolean isFocusedByDefault(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isFocusedByDefault -> boolean
        result = android.view.View.isFocusedByDefault(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isImportantForAccessibility(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isImportantForAccessibility -> boolean
        result = android.view.View.isImportantForAccessibility(v2);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public static boolean isImportantForAutofill(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isImportantForAutofill -> boolean
        result = android.view.View.isImportantForAutofill(v2);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public static boolean isInLayout(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isInLayout -> boolean
        result = android.view.View.isInLayout(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isKeyboardNavigationCluster(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isKeyboardNavigationCluster -> boolean
        result = android.view.View.isKeyboardNavigationCluster(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isLaidOut(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isLaidOut -> boolean
        result = android.view.View.isLaidOut(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v0 = result;
        if (v0 <= 0) goto L_0036;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v0 = result;
        if (v0 <= 0) goto L_0036;
        v0 = 1;
        goto L_0038;
        v0 = 0;
        return v0;
    }

    public static boolean isLayoutDirectionResolved(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isLayoutDirectionResolved -> boolean
        result = android.view.View.isLayoutDirectionResolved(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isNestedScrollingEnabled(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isNestedScrollingEnabled -> boolean
        result = android.view.View.isNestedScrollingEnabled(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        // interface: androidx.core.view.NestedScrollingChild.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChild.isNestedScrollingEnabled(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isOpaque(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.isOpaque -> boolean
        result = android.view.View.isOpaque(v1);
        v0 = result;
        return v0;
    }

    public static boolean isPaddingRelative(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.isPaddingRelative -> boolean
        result = android.view.View.isPaddingRelative(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void jumpDrawablesToCurrentState(android.view.View p0) {
        v0 = p0;
        android.view.View.jumpDrawablesToCurrentState(v0);
        return;
    }

    public static android.view.View keyboardNavigationClusterSearch(android.view.View p0, android.view.View p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0022;
        // virtual: android.view.View.keyboardNavigationClusterSearch -> android.view.View
        result = android.view.View.keyboardNavigationClusterSearch(v2, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void offsetLeftAndRight(android.view.View p0, int p1) {
        v8 = p0;
        v9 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001c;
        android.view.View.offsetLeftAndRight(v8, v9);
        goto L_00e6;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_00e0;
        // static: androidx.core.view.ViewCompat.getEmptyTempRect -> android.graphics.Rect
        result = androidx.core.view.ViewCompat.getEmptyTempRect();
        v0 = result;
        v1 = 0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v8);
        v2 = result;
        v3 = (v2 instanceof android.view.View) ? 1 : 0;
        if (v3 == null) goto L_009c;
        v3 = v2;
        v3 = (android.view.View) v0;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v3);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v3);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v3);
        v7 = result;
        android.graphics.Rect.set(v0, v4, v5, v6, v7);
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v8);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v8);
        v7 = result;
        // virtual: android.graphics.Rect.intersects -> boolean
        result = android.graphics.Rect.intersects(v0, v4, v5, v6, v7);
        v4 = result;
        v4 = v4 ^ 1;
        v1 = v4;
        androidx.core.view.ViewCompat.compatOffsetLeftAndRight(v8, v9);
        if (v1 == null) goto L_00de;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v3 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v4 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v8);
        v5 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v8);
        v6 = result;
        // virtual: android.graphics.Rect.intersect -> boolean
        result = android.graphics.Rect.intersect(v0, v3, v4, v5, v6);
        v3 = result;
        if (v3 == null) goto L_00de;
        v3 = v2;
        v3 = (android.view.View) v0;
        android.view.View.invalidate(v3, v0);
        goto L_00e6;
        androidx.core.view.ViewCompat.compatOffsetLeftAndRight(v8, v9);
        return;
    }

    public static void offsetTopAndBottom(android.view.View p0, int p1) {
        v8 = p0;
        v9 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001c;
        android.view.View.offsetTopAndBottom(v8, v9);
        goto L_00e6;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_00e0;
        // static: androidx.core.view.ViewCompat.getEmptyTempRect -> android.graphics.Rect
        result = androidx.core.view.ViewCompat.getEmptyTempRect();
        v0 = result;
        v1 = 0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v8);
        v2 = result;
        v3 = (v2 instanceof android.view.View) ? 1 : 0;
        if (v3 == null) goto L_009c;
        v3 = v2;
        v3 = (android.view.View) v0;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v3);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v3);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v3);
        v7 = result;
        android.graphics.Rect.set(v0, v4, v5, v6, v7);
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v8);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v8);
        v7 = result;
        // virtual: android.graphics.Rect.intersects -> boolean
        result = android.graphics.Rect.intersects(v0, v4, v5, v6, v7);
        v4 = result;
        v4 = v4 ^ 1;
        v1 = v4;
        androidx.core.view.ViewCompat.compatOffsetTopAndBottom(v8, v9);
        if (v1 == null) goto L_00de;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v8);
        v3 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v4 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v8);
        v5 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v8);
        v6 = result;
        // virtual: android.graphics.Rect.intersect -> boolean
        result = android.graphics.Rect.intersect(v0, v3, v4, v5, v6);
        v3 = result;
        if (v3 == null) goto L_00de;
        v3 = v2;
        v3 = (android.view.View) v0;
        android.view.View.invalidate(v3, v0);
        goto L_00e6;
        androidx.core.view.ViewCompat.compatOffsetTopAndBottom(v8, v9);
        return;
    }

    public static androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View p0, androidx.core.view.WindowInsetsCompat p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0042;
        // static: androidx.core.view.WindowInsetsCompat.unwrap -> java.lang.Object
        result = androidx.core.view.WindowInsetsCompat.unwrap(v4);
        v0 = result;
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.View.onApplyWindowInsets -> android.view.WindowInsets
        result = android.view.View.onApplyWindowInsets(v3, v0);
        v1 = result;
        if (v1 == v0) goto L_0038;
        v2 = new android.view.WindowInsets();
        v2 = /* new android.view.WindowInsets(v1); */ android.view.WindowInsets.<init>(v2, v1);
        v0 = v2;
        // static: androidx.core.view.WindowInsetsCompat.wrap -> androidx.core.view.WindowInsetsCompat
        result = androidx.core.view.WindowInsetsCompat.wrap(v0);
        v2 = result;
        return v2;
        return v4;
    }

    public static void onInitializeAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.onInitializeAccessibilityEvent(v0, v1);
        return;
    }

    public static void onInitializeAccessibilityNodeInfo(android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1) {
        v1 = p0;
        v2 = p1;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.unwrap -> android.view.accessibility.AccessibilityNodeInfo
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.unwrap(v2);
        v0 = result;
        android.view.View.onInitializeAccessibilityNodeInfo(v1, v0);
        return;
    }

    public static void onPopulateAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.onPopulateAccessibilityEvent(v0, v1);
        return;
    }

    public static boolean performAccessibilityAction(android.view.View p0, int p1, android.os.Bundle p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0022;
        // virtual: android.view.View.performAccessibilityAction -> boolean
        result = android.view.View.performAccessibilityAction(v2, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void postInvalidateOnAnimation(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0018;
        android.view.View.postInvalidateOnAnimation(v2);
        goto L_001e;
        android.view.View.postInvalidate(v2);
        return;
    }

    public static void postInvalidateOnAnimation(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0028;
        android.view.View.postInvalidateOnAnimation(v2, v3, v4, v5, v6);
        goto L_002e;
        android.view.View.postInvalidate(v2, v3, v4, v5, v6);
        return;
    }

    public static void postOnAnimation(android.view.View p0, java.lang.Runnable p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001c;
        android.view.View.postOnAnimation(v2, v3);
        goto L_002a;
        // static: android.animation.ValueAnimator.getFrameDelay -> long
        result = android.animation.ValueAnimator.getFrameDelay();
        v0 = result;
        // virtual: android.view.View.postDelayed -> boolean
        result = android.view.View.postDelayed(v2, v3, v0, v1);
        return;
    }

    public static void postOnAnimationDelayed(android.view.View p0, java.lang.Runnable p1, long p2) {
        v2 = p0;
        v3 = p1;
        v4 = v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0020;
        android.view.View.postOnAnimationDelayed(v2, v3, v4, v5);
        goto L_0030;
        // static: android.animation.ValueAnimator.getFrameDelay -> long
        result = android.animation.ValueAnimator.getFrameDelay();
        v0 = result;
        v0 += v4;
        // virtual: android.view.View.postDelayed -> boolean
        result = android.view.View.postDelayed(v2, v3, v0, v1);
        return;
    }

    public static void removeOnUnhandledKeyEventListener(android.view.View p0, androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0042;
        v0 = androidx.core.R$id.tag_unhandled_key_listeners; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v2, v0);
        v0 = result;
        v0 = (java.util.Map) v0;
        if (v0 != null) goto L_002a;
        return;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v3);
        v1 = result;
        v1 = (android.view.View$OnUnhandledKeyEventListener) v0;
        if (v1 == null) goto L_0040;
        android.view.View.removeOnUnhandledKeyEventListener(v2, v1);
        return;
        v0 = androidx.core.R$id.tag_unhandled_key_listeners; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v2, v0);
        v0 = result;
        v0 = (java.util.ArrayList) v0;
        if (v0 == null) goto L_006e;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v3);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        if (v1 != null) goto L_006e;
        androidx.core.view.ViewCompat$UnhandledKeyEventManager.unregisterListeningView(v2);
        return;
    }

    public static void requestApplyInsets(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0018;
        android.view.View.requestApplyInsets(v2);
        goto L_002a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        android.view.View.requestFitSystemWindows(v2);
        return;
    }

    public static android.view.View requireViewById(android.view.View p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        // virtual: android.view.View.requireViewById -> android.view.View
        result = android.view.View.requireViewById(v3, v4);
        v0 = result;
        return v0;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v3, v4);
        v0 = result;
        if (v0 == null) goto L_002c;
        return v0;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "ID does not reference a View inside this View";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public static int resolveSizeAndState(int p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public static boolean restoreDefaultFocus(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.View.restoreDefaultFocus -> boolean
        result = android.view.View.restoreDefaultFocus(v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v2);
        v0 = result;
        return v0;
    }

    public static void setAccessibilityDelegate(android.view.View p0, androidx.core.view.AccessibilityDelegateCompat p1) {
        v1 = p0;
        v2 = p1;
        if (v2 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: androidx.core.view.AccessibilityDelegateCompat.getBridge -> android.view.View$AccessibilityDelegate
        result = androidx.core.view.AccessibilityDelegateCompat.getBridge(v2);
        v0 = result;
        android.view.View.setAccessibilityDelegate(v1, v0);
        return;
    }

    public static void setAccessibilityLiveRegion(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        android.view.View.setAccessibilityLiveRegion(v2, v3);
        return;
    }

    public static void setActivated(android.view.View p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setActivated(v0, v1);
        return;
    }

    public static void setAlpha(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setAlpha(v0, v1);
        return;
    }

    public static void setAutofillHints(android.view.View p0, java.lang.String[] p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        android.view.View.setAutofillHints(v2, v3);
        return;
    }

    public static void setBackground(android.view.View p0, android.graphics.drawable.Drawable p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001c;
        android.view.View.setBackground(v2, v3);
        goto L_0022;
        android.view.View.setBackgroundDrawable(v2, v3);
        return;
    }

    public static void setBackgroundTintList(android.view.View p0, android.content.res.ColorStateList p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0074;
        android.view.View.setBackgroundTintList(v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 != v1) goto L_0088;
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v3);
        v0 = result;
        // virtual: android.view.View.getBackgroundTintList -> android.content.res.ColorStateList
        result = android.view.View.getBackgroundTintList(v3);
        v1 = result;
        if (v1 != null) goto L_0048;
        // virtual: android.view.View.getBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = android.view.View.getBackgroundTintMode(v3);
        v1 = result;
        if (v1 == null) goto L_0044;
        goto L_0048;
        v1 = 0;
        goto L_004a;
        v1 = 1;
        if (v0 == null) goto L_0072;
        if (v1 == null) goto L_0072;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v2 = result;
        if (v2 == null) goto L_006c;
        // virtual: android.view.View.getDrawableState -> int[]
        result = android.view.View.getDrawableState(v3);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        android.view.View.setBackground(v3, v0);
        goto L_0088;
        v0 = (v3 instanceof androidx.core.view.TintableBackgroundView) ? 1 : 0;
        if (v0 == null) goto L_0088;
        v0 = v3;
        v0 = (androidx.core.view.TintableBackgroundView) v0;
        androidx.core.view.TintableBackgroundView.setSupportBackgroundTintList(v0, v4);
        return;
    }

    public static void setBackgroundTintMode(android.view.View p0, android.graphics.PorterDuff$Mode p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0074;
        android.view.View.setBackgroundTintMode(v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 != v1) goto L_0088;
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v3);
        v0 = result;
        // virtual: android.view.View.getBackgroundTintList -> android.content.res.ColorStateList
        result = android.view.View.getBackgroundTintList(v3);
        v1 = result;
        if (v1 != null) goto L_0048;
        // virtual: android.view.View.getBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = android.view.View.getBackgroundTintMode(v3);
        v1 = result;
        if (v1 == null) goto L_0044;
        goto L_0048;
        v1 = 0;
        goto L_004a;
        v1 = 1;
        if (v0 == null) goto L_0072;
        if (v1 == null) goto L_0072;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v2 = result;
        if (v2 == null) goto L_006c;
        // virtual: android.view.View.getDrawableState -> int[]
        result = android.view.View.getDrawableState(v3);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        android.view.View.setBackground(v3, v0);
        goto L_0088;
        v0 = (v3 instanceof androidx.core.view.TintableBackgroundView) ? 1 : 0;
        if (v0 == null) goto L_0088;
        v0 = v3;
        v0 = (androidx.core.view.TintableBackgroundView) v0;
        androidx.core.view.TintableBackgroundView.setSupportBackgroundTintMode(v0, v4);
        return;
    }

    public static void setChildrenDrawingOrderEnabled(android.view.ViewGroup p0, boolean p1) {
        v8 = p0;
        v9 = p1;
        v0 = "Unable to invoke childrenDrawingOrderEnabled";
        v1 = androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod; // static java.lang.reflect.Method
        v2 = 0;
        v3 = 1;
        v4 = "ViewCompat";
        if (v1 != null) goto L_005c;
        v1 = android.view.ViewGroup.class;
        v5 = "setChildrenDrawingOrderEnabled";
        v6 = new java.lang.Class[v3];
        v7 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v6] = v7;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v5, v6);
        v1 = result;
        androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod = v1; // static java.lang.reflect.Method
        goto L_0052;
        v1 = exception;
        v5 = "Unable to find childrenDrawingOrderEnabled";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v5, v1);
        v1 = androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod; // static java.lang.reflect.Method
        java.lang.reflect.Method.setAccessible(v1, v3);
        v1 = androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod; // static java.lang.reflect.Method
        v3 = new java.lang.Object[v3];
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v9);
        v5 = result;
        v0[v3] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v1, v8, v3);
        goto L_0094;
        v1 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v0, v1);
        goto L_0096;
        v1 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v0, v1);
        goto L_0094;
        v1 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v0, v1);
        return;
    }

    public static void setClipBounds(android.view.View p0, android.graphics.Rect p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        android.view.View.setClipBounds(v2, v3);
        return;
    }

    public static void setElevation(android.view.View p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        android.view.View.setElevation(v2, v3);
        return;
    }

    public static void setFitsSystemWindows(android.view.View p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setFitsSystemWindows(v0, v1);
        return;
    }

    public static void setFocusedByDefault(android.view.View p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        android.view.View.setFocusedByDefault(v2, v3);
        return;
    }

    public static void setHasTransientState(android.view.View p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        android.view.View.setHasTransientState(v2, v3);
        return;
    }

    public static void setImportantForAccessibility(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001c;
        android.view.View.setImportantForAccessibility(v2, v3);
        goto L_0036;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0036;
        v0 = 4;
        if (v3 != v0) goto L_0030;
        v3 = 2;
        android.view.View.setImportantForAccessibility(v2, v3);
        return;
    }

    public static void setImportantForAutofill(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        android.view.View.setImportantForAutofill(v2, v3);
        return;
    }

    public static void setKeyboardNavigationCluster(android.view.View p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        android.view.View.setKeyboardNavigationCluster(v2, v3);
        return;
    }

    public static void setLabelFor(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        android.view.View.setLabelFor(v2, v3);
        return;
    }

    public static void setLayerPaint(android.view.View p0, android.graphics.Paint p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001c;
        android.view.View.setLayerPaint(v2, v3);
        goto L_0030;
        // virtual: android.view.View.getLayerType -> int
        result = android.view.View.getLayerType(v2);
        v0 = result;
        android.view.View.setLayerType(v2, v0, v3);
        android.view.View.invalidate(v2);
        return;
    }

    public static void setLayerType(android.view.View p0, int p1, android.graphics.Paint p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        android.view.View.setLayerType(v0, v1, v2);
        return;
    }

    public static void setLayoutDirection(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        android.view.View.setLayoutDirection(v2, v3);
        return;
    }

    public static void setNestedScrollingEnabled(android.view.View p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.view.View.setNestedScrollingEnabled(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        androidx.core.view.NestedScrollingChild.setNestedScrollingEnabled(v0, v3);
        return;
    }

    public static void setNextClusterForwardId(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        android.view.View.setNextClusterForwardId(v2, v3);
        return;
    }

    public static void setOnApplyWindowInsetsListener(android.view.View p0, androidx.core.view.OnApplyWindowInsetsListener p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0032;
        if (v3 != null) goto L_0022;
        v0 = 0;
        android.view.View.setOnApplyWindowInsetsListener(v2, v0);
        return;
        v0 = new androidx.core.view.ViewCompat$1();
        v0 = /* new androidx.core.view.ViewCompat$1(v3); */ androidx.core.view.ViewCompat$1.<init>(v0, v3);
        android.view.View.setOnApplyWindowInsetsListener(v2, v0);
        return;
    }

    public static void setOverScrollMode(android.view.View p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setOverScrollMode(v0, v1);
        return;
    }

    public static void setPaddingRelative(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0028;
        android.view.View.setPaddingRelative(v2, v3, v4, v5, v6);
        goto L_002e;
        android.view.View.setPadding(v2, v3, v4, v5, v6);
        return;
    }

    public static void setPivotX(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setPivotX(v0, v1);
        return;
    }

    public static void setPivotY(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setPivotY(v0, v1);
        return;
    }

    public static void setPointerIcon(android.view.View p0, androidx.core.view.PointerIconCompat p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0032;
        if (v3 == null) goto L_0022;
        // virtual: androidx.core.view.PointerIconCompat.getPointerIcon -> java.lang.Object
        result = androidx.core.view.PointerIconCompat.getPointerIcon(v3);
        v0 = result;
        goto L_0024;
        v0 = 0;
        v0 = (android.view.PointerIcon) v0;
        v0 = (android.view.PointerIcon) v0;
        android.view.View.setPointerIcon(v2, v0);
        return;
    }

    public static void setRotation(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setRotation(v0, v1);
        return;
    }

    public static void setRotationX(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setRotationX(v0, v1);
        return;
    }

    public static void setRotationY(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setRotationY(v0, v1);
        return;
    }

    public static void setSaveFromParentEnabled(android.view.View p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setSaveFromParentEnabled(v0, v1);
        return;
    }

    public static void setScaleX(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setScaleX(v0, v1);
        return;
    }

    public static void setScaleY(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setScaleY(v0, v1);
        return;
    }

    public static void setScrollIndicators(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        android.view.View.setScrollIndicators(v2, v3);
        return;
    }

    public static void setScrollIndicators(android.view.View p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        android.view.View.setScrollIndicators(v2, v3, v4);
        return;
    }

    public static void setTooltipText(android.view.View p0, java.lang.CharSequence p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        android.view.View.setTooltipText(v2, v3);
        return;
    }

    public static void setTransitionName(android.view.View p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001c;
        android.view.View.setTransitionName(v2, v3);
        goto L_003c;
        v0 = androidx.core.view.ViewCompat.sTransitionNameMap; // static java.util.WeakHashMap
        if (v0 != null) goto L_0032;
        v0 = new java.util.WeakHashMap();
        v0 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v0);
        androidx.core.view.ViewCompat.sTransitionNameMap = v0; // static java.util.WeakHashMap
        v0 = androidx.core.view.ViewCompat.sTransitionNameMap; // static java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v0, v2, v3);
        return;
    }

    public static void setTranslationX(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setTranslationX(v0, v1);
        return;
    }

    public static void setTranslationY(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setTranslationY(v0, v1);
        return;
    }

    public static void setTranslationZ(android.view.View p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        android.view.View.setTranslationZ(v2, v3);
        return;
    }

    public static void setX(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setX(v0, v1);
        return;
    }

    public static void setY(android.view.View p0, float p1) {
        v0 = p0;
        v1 = p1;
        android.view.View.setY(v0, v1);
        return;
    }

    public static void setZ(android.view.View p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        android.view.View.setZ(v2, v3);
        return;
    }

    public static boolean startDragAndDrop(android.view.View p0, android.content.ClipData p1, android.view.View$DragShadowBuilder p2, java.lang.Object p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002a;
        // virtual: android.view.View.startDragAndDrop -> boolean
        result = android.view.View.startDragAndDrop(v2, v3, v4, v5, v6);
        v0 = result;
        return v0;
        // virtual: android.view.View.startDrag -> boolean
        result = android.view.View.startDrag(v2, v3, v4, v5, v6);
        v0 = result;
        return v0;
    }

    public static boolean startNestedScroll(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        // virtual: android.view.View.startNestedScroll -> boolean
        result = android.view.View.startNestedScroll(v2, v3);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_0036;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        // interface: androidx.core.view.NestedScrollingChild.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChild.startNestedScroll(v0, v3);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean startNestedScroll(android.view.View p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = (v1 instanceof androidx.core.view.NestedScrollingChild2) ? 1 : 0;
        if (v0 == null) goto L_0024;
        v0 = v1;
        v0 = (androidx.core.view.NestedScrollingChild2) v0;
        // interface: androidx.core.view.NestedScrollingChild2.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChild2.startNestedScroll(v0, v2, v3);
        v0 = result;
        return v0;
        if (v3 != null) goto L_0032;
        // static: androidx.core.view.ViewCompat.startNestedScroll -> boolean
        result = androidx.core.view.ViewCompat.startNestedScroll(v1, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void stopNestedScroll(android.view.View p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0018;
        android.view.View.stopNestedScroll(v2);
        goto L_002c;
        v0 = (v2 instanceof androidx.core.view.NestedScrollingChild) ? 1 : 0;
        if (v0 == null) goto L_002c;
        v0 = v2;
        v0 = (androidx.core.view.NestedScrollingChild) v0;
        androidx.core.view.NestedScrollingChild.stopNestedScroll(v0);
        return;
    }

    public static void stopNestedScroll(android.view.View p0, int p1) {
        v1 = p0;
        v2 = p1;
        v0 = (v1 instanceof androidx.core.view.NestedScrollingChild2) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v1;
        v0 = (androidx.core.view.NestedScrollingChild2) v0;
        androidx.core.view.NestedScrollingChild2.stopNestedScroll(v0, v2);
        goto L_0028;
        if (v2 != null) goto L_0028;
        androidx.core.view.ViewCompat.stopNestedScroll(v1);
        return;
    }

    private static void tickleInvalidationFlag(android.view.View p0) {
        v2 = p0;
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v2);
        v0 = result;
        v1 = 1.0f; // 0x3f800000
        v1 += v0;
        android.view.View.setTranslationY(v2, v1);
        android.view.View.setTranslationY(v2, v0);
        return;
    }

    public static void updateDragShadow(android.view.View p0, android.view.View$DragShadowBuilder p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001a;
        android.view.View.updateDragShadow(v2, v3);
        return;
    }

}
