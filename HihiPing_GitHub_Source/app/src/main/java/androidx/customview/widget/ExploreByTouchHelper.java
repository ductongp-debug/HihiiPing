package androidx.customview.widget;

// Decompiled from: Landroidx/customview/widget/ExploreByTouchHelper;
public abstract class ExploreByTouchHelper extends androidx.core.view.AccessibilityDelegateCompat {

    // --- Static Fields ---
    private static java.lang.String DEFAULT_CLASS_NAME;
    public static final int HOST_ID;
    public static final int INVALID_ID;
    private static final android.graphics.Rect INVALID_PARENT_BOUNDS;
    private static final androidx.customview.widget.FocusStrategy$BoundsAdapter NODE_ADAPTER;
    private static final androidx.customview.widget.FocusStrategy$CollectionAdapter SPARSE_VALUES_ADAPTER;

    // --- Instance Fields ---
     int mAccessibilityFocusedVirtualViewId;
    private final android.view.View mHost;
    private int mHoveredVirtualViewId;
     int mKeyboardFocusedVirtualViewId;
    private final android.view.accessibility.AccessibilityManager mManager;
    private androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider mNodeProvider;
    private final int[] mTempGlobalRect;
    private final android.graphics.Rect mTempParentRect;
    private final android.graphics.Rect mTempScreenRect;
    private final android.graphics.Rect mTempVisibleRect;

    static {
        v0 = "android.view.View";
        androidx.customview.widget.ExploreByTouchHelper.DEFAULT_CLASS_NAME = v0; // static java.lang.String
        v0 = new android.graphics.Rect();
        v1 = 2147483647;
        v2 = -0.0f; // 0x80000000
        v0 = /* new android.graphics.Rect(v1, v1, v2, v2); */ android.graphics.Rect.<init>(v0, v1, v1, v2, v2);
        androidx.customview.widget.ExploreByTouchHelper.INVALID_PARENT_BOUNDS = v0; // static android.graphics.Rect
        v0 = new androidx.customview.widget.ExploreByTouchHelper$1();
        v0 = /* new androidx.customview.widget.ExploreByTouchHelper$1(); */ androidx.customview.widget.ExploreByTouchHelper$1.<init>(v0);
        androidx.customview.widget.ExploreByTouchHelper.NODE_ADAPTER = v0; // static androidx.customview.widget.FocusStrategy$BoundsAdapter
        v0 = new androidx.customview.widget.ExploreByTouchHelper$2();
        v0 = /* new androidx.customview.widget.ExploreByTouchHelper$2(); */ androidx.customview.widget.ExploreByTouchHelper$2.<init>(v0);
        androidx.customview.widget.ExploreByTouchHelper.SPARSE_VALUES_ADAPTER = v0; // static androidx.customview.widget.FocusStrategy$CollectionAdapter
        return;
    }

    public void ExploreByTouchHelper(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new androidx.core.view.AccessibilityDelegateCompat(); */ androidx.core.view.AccessibilityDelegateCompat.<init>(v3);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mTempScreenRect = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mTempParentRect = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mTempVisibleRect = v0; // android.graphics.Rect
        v0 = 2;
        v0 = new int[v0];
        v3.mTempGlobalRect = v0; // int[]
        v0 = -0.0f; // 0x80000000
        v3.mAccessibilityFocusedVirtualViewId = v0; // int
        v3.mKeyboardFocusedVirtualViewId = v0; // int
        v3.mHoveredVirtualViewId = v0; // int
        if (v4 == null) goto L_0094;
        v3.mHost = v4; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v4);
        v0 = result;
        v1 = "accessibility";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v1 = result;
        v1 = (android.view.accessibility.AccessibilityManager) v0;
        v3.mManager = v1; // android.view.accessibility.AccessibilityManager
        v1 = 1;
        android.view.View.setFocusable(v4, v1);
        // static: androidx.core.view.ViewCompat.getImportantForAccessibility -> int
        result = androidx.core.view.ViewCompat.getImportantForAccessibility(v4);
        v2 = result;
        if (v2 != null) goto L_0092;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v4, v1);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "View may not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private boolean clearAccessibilityFocus(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mAccessibilityFocusedVirtualViewId; // int
        if (v0 != v2) goto L_0030;
        v0 = -0.0f; // 0x80000000
        v1.mAccessibilityFocusedVirtualViewId = v0; // int
        v0 = v1.mHost; // android.view.View
        android.view.View.invalidate(v0);
        v0 = 9.183549615799121e-41f; // 0x00010000
        // virtual: androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView(v1, v2, v0);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    private boolean clickKeyboardFocusedVirtualView() {
        v3 = this;
        v0 = v3.mKeyboardFocusedVirtualViewId; // int
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0026;
        v1 = 16;
        v2 = 0;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.onPerformActionForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.onPerformActionForVirtualView(v3, v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = 1;
        goto L_0028;
        v0 = 0;
        return v0;
    }

    private android.view.accessibility.AccessibilityEvent createEvent(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        switch (v2) { /* packed/sparse-switch */ }
        // direct: androidx.customview.widget.ExploreByTouchHelper.createEventForChild -> android.view.accessibility.AccessibilityEvent
        result = androidx.customview.widget.ExploreByTouchHelper.createEventForChild(v1, v2, v3);
        v0 = result;
        return v0;
        // direct: androidx.customview.widget.ExploreByTouchHelper.createEventForHost -> android.view.accessibility.AccessibilityEvent
        result = androidx.customview.widget.ExploreByTouchHelper.createEventForHost(v1, v3);
        v0 = result;
        return v0;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0 = v0;
    }

    private android.view.accessibility.AccessibilityEvent createEventForChild(int p0, int p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // static: android.view.accessibility.AccessibilityEvent.obtain -> android.view.accessibility.AccessibilityEvent
        result = android.view.accessibility.AccessibilityEvent.obtain(v6);
        v0 = result;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.obtainAccessibilityNodeInfo -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.customview.widget.ExploreByTouchHelper.obtainAccessibilityNodeInfo(v4, v5);
        v1 = result;
        // virtual: android.view.accessibility.AccessibilityEvent.getText -> java.util.List
        result = android.view.accessibility.AccessibilityEvent.getText(v0);
        v2 = result;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getText -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getText(v1);
        v3 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v3);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getContentDescription -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getContentDescription(v1);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setContentDescription(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isScrollable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isScrollable(v1);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setScrollable(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isPassword -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isPassword(v1);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setPassword(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isEnabled -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isEnabled(v1);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setEnabled(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isChecked -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isChecked(v1);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setChecked(v0, v2);
        androidx.customview.widget.ExploreByTouchHelper.onPopulateEventForVirtualView(v4, v5, v0);
        // virtual: android.view.accessibility.AccessibilityEvent.getText -> java.util.List
        result = android.view.accessibility.AccessibilityEvent.getText(v0);
        v2 = result;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v2);
        v2 = result;
        if (v2 == null) goto L_00b2;
        // virtual: android.view.accessibility.AccessibilityEvent.getContentDescription -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityEvent.getContentDescription(v0);
        v2 = result;
        if (v2 == null) goto L_00a0;
        goto L_00b2;
        v2 = new java.lang.RuntimeException();
        v3 = "Callbacks must add text or a content description in populateEventForVirtualViewId()";
        v2 = /* new java.lang.RuntimeException(v3); */ java.lang.RuntimeException.<init>(v2, v3);
        throw v2;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getClassName -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getClassName(v1);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setClassName(v0, v2);
        v2 = v4.mHost; // android.view.View
        androidx.core.view.accessibility.AccessibilityRecordCompat.setSource(v0, v2, v5);
        v2 = v4.mHost; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v2);
        v2 = result;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v2);
        v2 = result;
        android.view.accessibility.AccessibilityEvent.setPackageName(v0, v2);
        return v0;
    }

    private android.view.accessibility.AccessibilityEvent createEventForHost(int p0) {
        v2 = this;
        v3 = p0;
        // static: android.view.accessibility.AccessibilityEvent.obtain -> android.view.accessibility.AccessibilityEvent
        result = android.view.accessibility.AccessibilityEvent.obtain(v3);
        v0 = result;
        v1 = v2.mHost; // android.view.View
        android.view.View.onInitializeAccessibilityEvent(v1, v0);
        return v0;
    }

    private androidx.core.view.accessibility.AccessibilityNodeInfoCompat createNodeForChild(int p0) {
        v11 = this;
        v12 = p0;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain();
        v0 = result;
        v1 = 1;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setEnabled(v0, v1);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setFocusable(v0, v1);
        v2 = "android.view.View";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setClassName(v0, v2);
        v2 = androidx.customview.widget.ExploreByTouchHelper.INVALID_PARENT_BOUNDS; // static android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBoundsInParent(v0, v2);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBoundsInScreen(v0, v2);
        v3 = v11.mHost; // android.view.View
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setParent(v0, v3);
        androidx.customview.widget.ExploreByTouchHelper.onPopulateNodeForVirtualView(v11, v12, v0);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getText -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getText(v0);
        v3 = result;
        if (v3 != null) goto L_0076;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getContentDescription -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getContentDescription(v0);
        v3 = result;
        if (v3 == null) goto L_0064;
        goto L_0076;
        v1 = new java.lang.RuntimeException();
        v2 = "Callbacks must add text or a content description in populateNodeForVirtualViewId()";
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v3 = v11.mTempParentRect; // android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInParent(v0, v3);
        v3 = v11.mTempParentRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v3, v2);
        v3 = result;
        if (v3 != null) goto L_029c;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActions -> int
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActions(v0);
        v3 = result;
        v4 = v3 & 64;
        if (v4 != null) goto L_028a;
        v4 = v3 & 128;
        if (v4 != null) goto L_0278;
        v4 = v11.mHost; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v4);
        v4 = result;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v4);
        v4 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setPackageName(v0, v4);
        v4 = v11.mHost; // android.view.View
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setSource(v0, v4, v12);
        v4 = v11.mAccessibilityFocusedVirtualViewId; // int
        v5 = 0;
        if (v4 != v12) goto L_00e8;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setAccessibilityFocused(v0, v1);
        v4 = 128;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.addAction(v0, v4);
        goto L_00f8;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setAccessibilityFocused(v0, v5);
        v4 = 64;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.addAction(v0, v4);
        v4 = v11.mKeyboardFocusedVirtualViewId; // int
        if (v4 != v12) goto L_0104;
        v4 = 1;
        goto L_0106;
        v4 = 0;
        if (v4 == null) goto L_0114;
        v6 = 2;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.addAction(v0, v6);
        goto L_0126;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isFocusable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isFocusable(v0);
        v6 = result;
        if (v6 == null) goto L_0126;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.addAction(v0, v1);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setFocused(v0, v4);
        v6 = v11.mHost; // android.view.View
        v7 = v11.mTempGlobalRect; // int[]
        android.view.View.getLocationOnScreen(v6, v7);
        v6 = v11.mTempScreenRect; // android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInScreen(v0, v6);
        v6 = v11.mTempScreenRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v6, v2);
        v2 = result;
        if (v2 == null) goto L_01f8;
        v2 = v11.mTempScreenRect; // android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInParent(v0, v2);
        v2 = v0.mParentVirtualDescendantId; // int
        v6 = -1;
        if (v2 == v6) goto L_01c2;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain();
        v2 = result;
        v7 = v0.mParentVirtualDescendantId; // int
        if (v7 == v6) goto L_01bc;
        v8 = v11.mHost; // android.view.View
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setParent(v2, v8, v6);
        v8 = androidx.customview.widget.ExploreByTouchHelper.INVALID_PARENT_BOUNDS; // static android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBoundsInParent(v2, v8);
        androidx.customview.widget.ExploreByTouchHelper.onPopulateNodeForVirtualView(v11, v7, v2);
        v8 = v11.mTempParentRect; // android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInParent(v2, v8);
        v8 = v11.mTempScreenRect; // android.graphics.Rect
        v9 = v11.mTempParentRect; // android.graphics.Rect
        v9 = v9.left; // int
        v10 = v11.mTempParentRect; // android.graphics.Rect
        v10 = v10.top; // int
        android.graphics.Rect.offset(v8, v9, v10);
        v7 = v2.mParentVirtualDescendantId; // int
        goto L_0174;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.recycle(v2);
        v2 = v11.mTempScreenRect; // android.graphics.Rect
        v6 = v11.mTempGlobalRect; // int[]
        v6 = v0[v6];
        v7 = v11.mHost; // android.view.View
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v7);
        v7 = result;
        v6 -= v7;
        v7 = v11.mTempGlobalRect; // int[]
        v7 = v0[v7];
        v8 = v11.mHost; // android.view.View
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v8);
        v8 = result;
        v7 -= v8;
        android.graphics.Rect.offset(v2, v6, v7);
        v2 = v11.mHost; // android.view.View
        v6 = v11.mTempVisibleRect; // android.graphics.Rect
        // virtual: android.view.View.getLocalVisibleRect -> boolean
        result = android.view.View.getLocalVisibleRect(v2, v6);
        v2 = result;
        if (v2 == null) goto L_0276;
        v2 = v11.mTempVisibleRect; // android.graphics.Rect
        v6 = v11.mTempGlobalRect; // int[]
        v5 = v0[v6];
        v6 = v11.mHost; // android.view.View
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v6);
        v6 = result;
        v5 -= v6;
        v6 = v11.mTempGlobalRect; // int[]
        v6 = v0[v6];
        v7 = v11.mHost; // android.view.View
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v7);
        v7 = result;
        v6 -= v7;
        android.graphics.Rect.offset(v2, v5, v6);
        v2 = v11.mTempScreenRect; // android.graphics.Rect
        v5 = v11.mTempVisibleRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.intersect -> boolean
        result = android.graphics.Rect.intersect(v2, v5);
        v2 = result;
        if (v2 == null) goto L_0276;
        v5 = v11.mTempScreenRect; // android.graphics.Rect
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBoundsInScreen(v0, v5);
        v5 = v11.mTempScreenRect; // android.graphics.Rect
        // direct: androidx.customview.widget.ExploreByTouchHelper.isVisibleToUser -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.isVisibleToUser(v11, v5);
        v5 = result;
        if (v5 == null) goto L_0276;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setVisibleToUser(v0, v1);
        return v0;
        v1 = new java.lang.RuntimeException();
        v2 = "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()";
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v1 = new java.lang.RuntimeException();
        v2 = "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()";
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v1 = new java.lang.RuntimeException();
        v2 = "Callbacks must set parent bounds in populateNodeForVirtualViewId()";
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
    }

    private androidx.core.view.accessibility.AccessibilityNodeInfoCompat createNodeForHost() {
        v7 = this;
        v0 = v7.mHost; // android.view.View
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain(v0);
        v0 = result;
        v1 = v7.mHost; // android.view.View
        androidx.core.view.ViewCompat.onInitializeAccessibilityNodeInfo(v1, v0);
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        androidx.customview.widget.ExploreByTouchHelper.getVisibleVirtualViews(v7, v1);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getChildCount -> int
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getChildCount(v0);
        v2 = result;
        if (v2 <= 0) goto L_0056;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v3 = result;
        if (v3 > 0) goto L_0044;
        goto L_0056;
        v3 = new java.lang.RuntimeException();
        v4 = "Views cannot have both real and virtual children";
        v3 = /* new java.lang.RuntimeException(v4); */ java.lang.RuntimeException.<init>(v3, v4);
        throw v3;
        v3 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v4 = result;
        if (v3 >= v4) goto L_0088;
        v5 = v7.mHost; // android.view.View
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v3);
        v6 = result;
        v6 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v6);
        v6 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.addChild(v0, v5, v6);
        v3 = v3 + 1;
        goto L_0060;
        return v0;
    }

    private androidx.collection.SparseArrayCompat getAllNodes() {
        v4 = this;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        androidx.customview.widget.ExploreByTouchHelper.getVisibleVirtualViews(v4, v0);
        v1 = new androidx.collection.SparseArrayCompat();
        v1 = /* new androidx.collection.SparseArrayCompat(); */ androidx.collection.SparseArrayCompat.<init>(v1);
        v2 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v3 = result;
        if (v2 >= v3) goto L_0040;
        // direct: androidx.customview.widget.ExploreByTouchHelper.createNodeForChild -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.customview.widget.ExploreByTouchHelper.createNodeForChild(v4, v2);
        v3 = result;
        androidx.collection.SparseArrayCompat.put(v1, v2, v3);
        v2 = v2 + 1;
        goto L_0020;
        return v1;
    }

    private void getBoundsInParent(int p0, android.graphics.Rect p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.obtainAccessibilityNodeInfo -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.customview.widget.ExploreByTouchHelper.obtainAccessibilityNodeInfo(v1, v2);
        v0 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInParent(v0, v3);
        return;
    }

    private static android.graphics.Rect guessPreviouslyFocusedRect(android.view.View p0, int p1, android.graphics.Rect p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v4);
        v0 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v1 = result;
        v2 = -1;
        v3 = 0;
        switch (v5) { /* packed/sparse-switch */ }
        v2 = new java.lang.IllegalArgumentException();
        v3 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        android.graphics.Rect.set(v6, v3, v2, v0, v2);
        goto L_0058;
        android.graphics.Rect.set(v6, v2, v3, v2, v1);
        goto L_0058;
        android.graphics.Rect.set(v6, v3, v1, v0, v1);
        goto L_0058;
        android.graphics.Rect.set(v6, v0, v3, v0, v1);
        return v6;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        v0 = 4503599628681216L;
        v0 = result;
    }

    private boolean isVisibleToUser(android.graphics.Rect p0) {
        v5 = this;
        v6 = p0;
        v0 = 0;
        if (v6 == null) goto L_007c;
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v6);
        v1 = result;
        if (v1 == null) goto L_001c;
        goto L_007c;
        v1 = v5.mHost; // android.view.View
        // virtual: android.view.View.getWindowVisibility -> int
        result = android.view.View.getWindowVisibility(v1);
        v1 = result;
        if (v1 == null) goto L_002e;
        return v0;
        v1 = v5.mHost; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v1);
        v1 = result;
        v2 = (v1 instanceof android.view.View) ? 1 : 0;
        if (v2 == null) goto L_0074;
        v2 = v1;
        v2 = (android.view.View) v0;
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v2);
        v3 = result;
        v4 = 0;
        v3 = cmpg-float(v3, v4);
        if (v3 <= 0) goto L_0072;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v3 = result;
        if (v3 == null) goto L_0068;
        goto L_0072;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v1 = result;
        goto L_003a;
        return v0;
        if (v1 == null) goto L_007a;
        v0 = 1;
        return v0;
        return v0;
    }

    private static int keyToDirection(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = 130;
        return v0;
        v0 = 66;
        return v0;
        v0 = 17;
        return v0;
        v0 = 33;
        return v0;
        v0 = v0;
        v0 = 0;
        v0 = result;
        v0 = v9;
        v0 = v0;
    }

    private boolean moveFocus(int p0, android.graphics.Rect p1) {
        v13 = this;
        v14 = p0;
        v15 = p1;
        // direct: androidx.customview.widget.ExploreByTouchHelper.getAllNodes -> androidx.collection.SparseArrayCompat
        result = androidx.customview.widget.ExploreByTouchHelper.getAllNodes(v13);
        v11 = result;
        v12 = v13.mKeyboardFocusedVirtualViewId; // int
        v0 = -0.0f; // 0x80000000
        if (v12 != v0) goto L_0026;
        v1 = 0;
        v3 = v1;
        goto L_0034;
        // virtual: androidx.collection.SparseArrayCompat.get -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.get(v11, v12);
        v1 = result;
        v1 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) v0;
        v3 = v1;
        switch (v14) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v6 = v1;
        v1 = v13.mKeyboardFocusedVirtualViewId; // int
        if (v1 == v0) goto L_006a;
        androidx.customview.widget.ExploreByTouchHelper.getBoundsInParent(v13, v1, v6);
        goto L_0080;
        if (v15 == null) goto L_0076;
        android.graphics.Rect.set(v6, v15);
        goto L_0080;
        v0 = v13.mHost; // android.view.View
        // static: androidx.customview.widget.ExploreByTouchHelper.guessPreviouslyFocusedRect -> android.graphics.Rect
        result = androidx.customview.widget.ExploreByTouchHelper.guessPreviouslyFocusedRect(v0, v14, v6);
        v1 = androidx.customview.widget.ExploreByTouchHelper.SPARSE_VALUES_ADAPTER; // static androidx.customview.widget.FocusStrategy$CollectionAdapter
        v2 = androidx.customview.widget.ExploreByTouchHelper.NODE_ADAPTER; // static androidx.customview.widget.FocusStrategy$BoundsAdapter
        v0 = v11;
        v4 = v6;
        v5 = v14;
        result = androidx.customview.widget.FocusStrategy.findNextFocusInAbsoluteDirection(v0, v1, v2, v3, v4, v5); // java.lang.Object
        v0 = result;
        v0 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) v0;
        goto L_00d4;
        v0 = v13.mHost; // android.view.View
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v0);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_00b2;
        v9 = 1;
        goto L_00b6;
        v0 = 0;
        v9 = 0;
        v5 = androidx.customview.widget.ExploreByTouchHelper.SPARSE_VALUES_ADAPTER; // static androidx.customview.widget.FocusStrategy$CollectionAdapter
        v6 = androidx.customview.widget.ExploreByTouchHelper.NODE_ADAPTER; // static androidx.customview.widget.FocusStrategy$BoundsAdapter
        v10 = 0;
        v4 = v11;
        v7 = v3;
        v8 = v14;
        result = androidx.customview.widget.FocusStrategy.findNextFocusInRelativeDirection(v4, v5, v6, v7, v8, v9, v10); // java.lang.Object
        v0 = result;
        v0 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) v0;
        if (v0 != null) goto L_00de;
        v1 = -0.0f; // 0x80000000
        goto L_00f0;
        // virtual: androidx.collection.SparseArrayCompat.indexOfValue -> int
        result = androidx.collection.SparseArrayCompat.indexOfValue(v11, v0);
        v1 = result;
        // virtual: androidx.collection.SparseArrayCompat.keyAt -> int
        result = androidx.collection.SparseArrayCompat.keyAt(v11, v1);
        v2 = result;
        v1 = v2;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.requestKeyboardFocusForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.requestKeyboardFocusForVirtualView(v13, v1);
        v2 = result;
        return v2;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        if (v0 != v0) goto L_0118;
        if (v0 != v0) goto L_011c;
        v0 = result;
        v0 = result;
        v0 = result;
        v0 = result;
    }

    private boolean performActionForChild(int p0, int p1, android.os.Bundle p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        switch (v3) { /* packed/sparse-switch */ }
        // virtual: androidx.customview.widget.ExploreByTouchHelper.onPerformActionForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.onPerformActionForVirtualView(v1, v2, v3, v4);
        v0 = result;
        return v0;
        // direct: androidx.customview.widget.ExploreByTouchHelper.clearAccessibilityFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.clearAccessibilityFocus(v1, v2);
        v0 = result;
        return v0;
        // direct: androidx.customview.widget.ExploreByTouchHelper.requestAccessibilityFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.requestAccessibilityFocus(v1, v2);
        v0 = result;
        return v0;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.clearKeyboardFocusForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.clearKeyboardFocusForVirtualView(v1, v2);
        v0 = result;
        return v0;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.requestKeyboardFocusForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.requestKeyboardFocusForVirtualView(v1, v2);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        // op_0x40
        v0 = -v0;
        v0 = 1179648L;
        v0 = exception;
        v0 = v0;
    }

    private boolean performActionForHost(int p0, android.os.Bundle p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mHost; // android.view.View
        // static: androidx.core.view.ViewCompat.performAccessibilityAction -> boolean
        result = androidx.core.view.ViewCompat.performAccessibilityAction(v0, v2, v3);
        v0 = result;
        return v0;
    }

    private boolean requestAccessibilityFocus(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isEnabled(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0062;
        v0 = v2.mManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled(v0);
        v0 = result;
        if (v0 != null) goto L_002c;
        goto L_0062;
        v0 = v2.mAccessibilityFocusedVirtualViewId; // int
        if (v0 == v3) goto L_0060;
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0042;
        // direct: androidx.customview.widget.ExploreByTouchHelper.clearAccessibilityFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.clearAccessibilityFocus(v2, v0);
        v2.mAccessibilityFocusedVirtualViewId = v3; // int
        v0 = v2.mHost; // android.view.View
        android.view.View.invalidate(v0);
        v0 = 32768;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView(v2, v3, v0);
        v0 = 1;
        return v0;
        return v1;
        return v1;
    }

    private void updateHoveredVirtualView(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mHoveredVirtualViewId; // int
        if (v0 != v3) goto L_0012;
        return;
        v0 = v2.mHoveredVirtualViewId; // int
        v2.mHoveredVirtualViewId = v3; // int
        v1 = 128;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView(v2, v3, v1);
        v1 = 256;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView(v2, v0, v1);
        return;
    }

    public final void method_24680() {
        v2 = this;
        v3 = v8;
        v0 = v2.mKeyboardFocusedVirtualViewId; // int
        v1 = 0;
        if (v0 == v3) goto L_0014;
        return v1;
        v0 = -0.0f; // 0x80000000
        v2.mKeyboardFocusedVirtualViewId = v0; // int
        androidx.customview.widget.ExploreByTouchHelper.onVirtualViewKeyboardFocusChanged(v2, v3, v1);
        v0 = 8;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView(v2, v3, v0);
        v0 = 1;
        return v0;
    }

    public final void method_24687() {
        v5 = this;
        v6 = v11;
        v0 = v5.mManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isEnabled(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_007a;
        v0 = v5.mManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled(v0);
        v0 = result;
        if (v0 != null) goto L_002c;
        goto L_007a;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v6);
        v0 = result;
        v2 = 1;
        v3 = -0.0f; // 0x80000000
        switch (v0) { /* packed/sparse-switch */ }
        return v1;
        v0 = v5.mHoveredVirtualViewId; // int
        if (v0 == v3) goto L_0052;
        androidx.customview.widget.ExploreByTouchHelper.updateHoveredVirtualView(v5, v3);
        return v2;
        return v1;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v6);
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v6);
        v4 = result;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.getVirtualViewAt -> int
        result = androidx.customview.widget.ExploreByTouchHelper.getVirtualViewAt(v5, v0, v4);
        v0 = result;
        androidx.customview.widget.ExploreByTouchHelper.updateHoveredVirtualView(v5, v0);
        if (v0 == v3) goto L_0078;
        v1 = 1;
        return v1;
        return v1;
        v0 = v0;
        v0 = v0;
        v0 = exception;
        v0 = v13;
        v0 = v0;
    }

    public final void method_24688() {
        v8 = this;
        v9 = v14;
        v0 = 0;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v9);
        v1 = result;
        v2 = 1;
        if (v1 == v2) goto L_00b2;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v9);
        v3 = result;
        v4 = 0;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_00b2;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v9);
        v5 = result;
        if (v5 == null) goto L_0042;
        v2 = 2;
        // direct: androidx.customview.widget.ExploreByTouchHelper.moveFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.moveFocus(v8, v2, v4);
        v0 = result;
        goto L_00b2;
        // virtual: android.view.KeyEvent.hasModifiers -> boolean
        result = android.view.KeyEvent.hasModifiers(v9, v2);
        v5 = result;
        if (v5 == null) goto L_00b2;
        // direct: androidx.customview.widget.ExploreByTouchHelper.moveFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.moveFocus(v8, v2, v4);
        v0 = result;
        goto L_00b2;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v9);
        v2 = result;
        if (v2 == null) goto L_00b2;
        // virtual: android.view.KeyEvent.getRepeatCount -> int
        result = android.view.KeyEvent.getRepeatCount(v9);
        v2 = result;
        if (v2 != null) goto L_00b2;
        // direct: androidx.customview.widget.ExploreByTouchHelper.clickKeyboardFocusedVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.clickKeyboardFocusedVirtualView(v8);
        v0 = 1;
        goto L_00b2;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v9);
        v5 = result;
        if (v5 == null) goto L_00b2;
        // static: androidx.customview.widget.ExploreByTouchHelper.keyToDirection -> int
        result = androidx.customview.widget.ExploreByTouchHelper.keyToDirection(v3);
        v5 = result;
        // virtual: android.view.KeyEvent.getRepeatCount -> int
        result = android.view.KeyEvent.getRepeatCount(v9);
        v6 = result;
        v6 += v2;
        v2 = 0;
        if (v2 >= v6) goto L_00b2;
        // direct: androidx.customview.widget.ExploreByTouchHelper.moveFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.moveFocus(v8, v5, v4);
        v7 = result;
        if (v7 == null) goto L_00b2;
        v0 = 1;
        v2 = v2 + 1;
        goto L_009a;
        return v0;
        v0 = v0;
        v0 = 0;
        v0 = 1376256;
        v0 = 0L;
        v0 = 3997696L;
        // op_0x42
        switch (v0) { /* packed/sparse-switch */ }
        switch (v0) { /* packed/sparse-switch */ }
        v0 = "str_262144";
        v0 = "str_393216";
    }

    public final void method_24689() {
        v1 = this;
        v0 = v1.mAccessibilityFocusedVirtualViewId; // int
        return v0;
    }

    public void method_24690() {
        v1 = this;
        v2 = v7;
        v0 = v1.mNodeProvider; // androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider
        if (v0 != null) goto L_001e;
        v0 = new androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider();
        v0 = /* new androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider(v1); */ androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider.<init>(v0, v1);
        v1.mNodeProvider = v0; // androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider
        v0 = v1.mNodeProvider; // androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider
        return v0;
    }

    public void method_24693() {
        v1 = this;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.getAccessibilityFocusedVirtualViewId -> int
        result = androidx.customview.widget.ExploreByTouchHelper.getAccessibilityFocusedVirtualViewId(v1);
        v0 = result;
        return v0;
    }

    public final void method_24694() {
        v1 = this;
        v0 = v1.mKeyboardFocusedVirtualViewId; // int
        return v0;
    }

    protected abstract void method_24695();

    protected abstract void method_24696();

    public final void method_24698() {
        v2 = this;
        v0 = -1;
        v1 = 1;
        androidx.customview.widget.ExploreByTouchHelper.invalidateVirtualView(v2, v0, v1);
        return;
    }

    public final void method_24699() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.customview.widget.ExploreByTouchHelper.invalidateVirtualView(v1, v2, v0);
        return;
    }

    public final void method_24700() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = -0.0f; // 0x80000000
        if (v4 == v0) goto L_0050;
        v0 = v3.mManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0050;
        v0 = v3.mHost; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        if (v0 == null) goto L_0050;
        v1 = 2048;
        // direct: androidx.customview.widget.ExploreByTouchHelper.createEvent -> android.view.accessibility.AccessibilityEvent
        result = androidx.customview.widget.ExploreByTouchHelper.createEvent(v3, v4, v1);
        v1 = result;
        androidx.core.view.accessibility.AccessibilityEventCompat.setContentChangeTypes(v1, v5);
        v2 = v3.mHost; // android.view.View
        // static: androidx.core.view.ViewParentCompat.requestSendAccessibilityEvent -> boolean
        result = androidx.core.view.ViewParentCompat.requestSendAccessibilityEvent(v0, v2, v1);
        return;
    }

     void method_24704() {
        v1 = this;
        v2 = v7;
        v0 = -1;
        if (v2 != v0) goto L_0018;
        // direct: androidx.customview.widget.ExploreByTouchHelper.createNodeForHost -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.customview.widget.ExploreByTouchHelper.createNodeForHost(v1);
        v0 = result;
        return v0;
        // direct: androidx.customview.widget.ExploreByTouchHelper.createNodeForChild -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.customview.widget.ExploreByTouchHelper.createNodeForChild(v1, v2);
        v0 = result;
        return v0;
    }

    public final void method_24705() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mKeyboardFocusedVirtualViewId; // int
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0022;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.clearKeyboardFocusForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.clearKeyboardFocusForVirtualView(v2, v0);
        if (v3 == null) goto L_002c;
        // direct: androidx.customview.widget.ExploreByTouchHelper.moveFocus -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.moveFocus(v2, v4, v5);
        return;
    }

    public void method_24706() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.core.view.AccessibilityDelegateCompat.onInitializeAccessibilityEvent(v0, v1, v2);
        androidx.customview.widget.ExploreByTouchHelper.onPopulateEventForHost(v0, v2);
        return;
    }

    public void method_24707() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.core.view.AccessibilityDelegateCompat.onInitializeAccessibilityNodeInfo(v0, v1, v2);
        androidx.customview.widget.ExploreByTouchHelper.onPopulateNodeForHost(v0, v2);
        return;
    }

    protected abstract void method_24708();

    protected void method_24709() {
        v0 = this;
        v1 = v6;
        return;
    }

    protected void method_24710() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    protected void method_24711() {
        v0 = this;
        v1 = v6;
        return;
    }

    protected abstract void method_24712();

    protected void method_24713() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

     void method_24714() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        switch (v2) { /* packed/sparse-switch */ }
        // direct: androidx.customview.widget.ExploreByTouchHelper.performActionForChild -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.performActionForChild(v1, v2, v3, v4);
        v0 = result;
        return v0;
        // direct: androidx.customview.widget.ExploreByTouchHelper.performActionForHost -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.performActionForHost(v1, v3, v4);
        v0 = result;
        return v0;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0 = v0;
    }

    public final void method_24718() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHost; // android.view.View
        // virtual: android.view.View.isFocused -> boolean
        result = android.view.View.isFocused(v0);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_002c;
        v0 = v2.mHost; // android.view.View
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v0);
        v0 = result;
        if (v0 != null) goto L_002c;
        return v1;
        v0 = v2.mKeyboardFocusedVirtualViewId; // int
        if (v0 != v3) goto L_0036;
        return v1;
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0044;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.clearKeyboardFocusForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.clearKeyboardFocusForVirtualView(v2, v0);
        v2.mKeyboardFocusedVirtualViewId = v3; // int
        v0 = 1;
        androidx.customview.widget.ExploreByTouchHelper.onVirtualViewKeyboardFocusChanged(v2, v3, v0);
        v1 = 8;
        // virtual: androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView -> boolean
        result = androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView(v2, v3, v1);
        return v0;
    }

    public final void method_24719() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 0;
        v1 = -0.0f; // 0x80000000
        if (v4 == v1) goto L_0050;
        v1 = v3.mManager; // android.view.accessibility.AccessibilityManager
        // virtual: android.view.accessibility.AccessibilityManager.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isEnabled(v1);
        v1 = result;
        if (v1 != null) goto L_0028;
        goto L_0050;
        v1 = v3.mHost; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v1);
        v1 = result;
        if (v1 != null) goto L_003a;
        return v0;
        // direct: androidx.customview.widget.ExploreByTouchHelper.createEvent -> android.view.accessibility.AccessibilityEvent
        result = androidx.customview.widget.ExploreByTouchHelper.createEvent(v3, v4, v5);
        v0 = result;
        v2 = v3.mHost; // android.view.View
        // static: androidx.core.view.ViewParentCompat.requestSendAccessibilityEvent -> boolean
        result = androidx.core.view.ViewParentCompat.requestSendAccessibilityEvent(v1, v2, v0);
        v2 = result;
        return v2;
        return v0;
    }

}
