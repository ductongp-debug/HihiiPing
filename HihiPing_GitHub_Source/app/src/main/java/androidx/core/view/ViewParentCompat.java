package androidx.core.view;

// Decompiled from: Landroidx/core/view/ViewParentCompat;
public final class ViewParentCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;

    static {
        v0 = "ViewParentCompat";
        androidx.core.view.ViewParentCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void ViewParentCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void notifySubtreeAccessibilityStateChanged(android.view.ViewParent p0, android.view.View p1, android.view.View p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0022;
        android.view.ViewParent.notifySubtreeAccessibilityStateChanged(v2, v3, v4, v5);
        return;
    }

    public static boolean onNestedFling(android.view.ViewParent p0, android.view.View p1, float p2, float p3, boolean p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0076;
        // interface: android.view.ViewParent.onNestedFling -> boolean
        result = android.view.ViewParent.onNestedFling(v3, v4, v5, v6, v7);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onNestedFling";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_008e;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_008e;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        // interface: androidx.core.view.NestedScrollingParent.onNestedFling -> boolean
        result = androidx.core.view.NestedScrollingParent.onNestedFling(v0, v4, v5, v6, v7);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean onNestedPreFling(android.view.ViewParent p0, android.view.View p1, float p2, float p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0072;
        // interface: android.view.ViewParent.onNestedPreFling -> boolean
        result = android.view.ViewParent.onNestedPreFling(v3, v4, v5, v6);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onNestedPreFling";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_008a;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_008a;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        // interface: androidx.core.view.NestedScrollingParent.onNestedPreFling -> boolean
        result = androidx.core.view.NestedScrollingParent.onNestedPreFling(v0, v4, v5, v6);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void onNestedPreScroll(android.view.ViewParent p0, android.view.View p1, int p2, int p3, int[] p4) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        androidx.core.view.ViewParentCompat.onNestedPreScroll(v0, v1, v2, v3, v4, v5);
        return;
    }

    public static void onNestedPreScroll(android.view.ViewParent p0, android.view.View p1, int p2, int p3, int[] p4, int p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v0 = (v7 instanceof androidx.core.view.NestedScrollingParent2) ? 1 : 0;
        if (v0 == null) goto L_0038;
        v1 = v7;
        v1 = (androidx.core.view.NestedScrollingParent2) v0;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        v6 = v12;
        androidx.core.view.NestedScrollingParent2.onNestedPreScroll(v1, v2, v3, v4, v5, v6);
        goto L_00b0;
        if (v12 != null) goto L_00b0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_009c;
        android.view.ViewParent.onNestedPreScroll(v7, v8, v9, v10, v11);
        goto L_00b0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onNestedPreScroll";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_004e;
        v0 = (v7 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_00b0;
        v0 = v7;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        androidx.core.view.NestedScrollingParent.onNestedPreScroll(v0, v8, v9, v10, v11);
        return;
    }

    public static void onNestedScroll(android.view.ViewParent p0, android.view.View p1, int p2, int p3, int p4, int p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.core.view.ViewParentCompat.onNestedScroll(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public static void onNestedScroll(android.view.ViewParent p0, android.view.View p1, int p2, int p3, int p4, int p5, int p6) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v14 = p6;
        v0 = (v8 instanceof androidx.core.view.NestedScrollingParent2) ? 1 : 0;
        if (v0 == null) goto L_003e;
        v1 = v8;
        v1 = (androidx.core.view.NestedScrollingParent2) v0;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        androidx.core.view.NestedScrollingParent2.onNestedScroll(v1, v2, v3, v4, v5, v6, v7);
        goto L_00c0;
        if (v14 != null) goto L_00c0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_00a2;
        android.view.ViewParent.onNestedScroll(v8, v9, v10, v11, v12, v13);
        goto L_00c0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onNestedScroll";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_0054;
        v0 = (v8 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_00c0;
        v1 = v8;
        v1 = (androidx.core.view.NestedScrollingParent) v0;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        androidx.core.view.NestedScrollingParent.onNestedScroll(v1, v2, v3, v4, v5, v6);
        return;
    }

    public static void onNestedScrollAccepted(android.view.ViewParent p0, android.view.View p1, android.view.View p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = 0;
        androidx.core.view.ViewParentCompat.onNestedScrollAccepted(v1, v2, v3, v4, v0);
        return;
    }

    public static void onNestedScrollAccepted(android.view.ViewParent p0, android.view.View p1, android.view.View p2, int p3, int p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent2) ? 1 : 0;
        if (v0 == null) goto L_002a;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent2) v0;
        androidx.core.view.NestedScrollingParent2.onNestedScrollAccepted(v0, v4, v5, v6, v7);
        goto L_00a2;
        if (v7 != null) goto L_00a2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_008e;
        android.view.ViewParent.onNestedScrollAccepted(v3, v4, v5, v6);
        goto L_00a2;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onNestedScrollAccepted";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_0040;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_00a2;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        androidx.core.view.NestedScrollingParent.onNestedScrollAccepted(v0, v4, v5, v6);
        return;
    }

    public static boolean onStartNestedScroll(android.view.ViewParent p0, android.view.View p1, android.view.View p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = 0;
        // static: androidx.core.view.ViewParentCompat.onStartNestedScroll -> boolean
        result = androidx.core.view.ViewParentCompat.onStartNestedScroll(v1, v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

    public static boolean onStartNestedScroll(android.view.ViewParent p0, android.view.View p1, android.view.View p2, int p3, int p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent2) ? 1 : 0;
        if (v0 == null) goto L_002c;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent2) v0;
        // interface: androidx.core.view.NestedScrollingParent2.onStartNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingParent2.onStartNestedScroll(v0, v4, v5, v6, v7);
        v0 = result;
        return v0;
        if (v7 != null) goto L_00aa;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0092;
        // interface: android.view.ViewParent.onStartNestedScroll -> boolean
        result = android.view.ViewParent.onStartNestedScroll(v3, v4, v5, v6);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onStartNestedScroll";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_00aa;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_00aa;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        // interface: androidx.core.view.NestedScrollingParent.onStartNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingParent.onStartNestedScroll(v0, v4, v5, v6);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void onStopNestedScroll(android.view.ViewParent p0, android.view.View p1) {
        v1 = p0;
        v2 = p1;
        v0 = 0;
        androidx.core.view.ViewParentCompat.onStopNestedScroll(v1, v2, v0);
        return;
    }

    public static void onStopNestedScroll(android.view.ViewParent p0, android.view.View p1, int p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent2) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent2) v0;
        androidx.core.view.NestedScrollingParent2.onStopNestedScroll(v0, v4, v5);
        goto L_009a;
        if (v5 != null) goto L_009a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0086;
        android.view.ViewParent.onStopNestedScroll(v3, v4);
        goto L_009a;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ViewParent ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " does not implement interface ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "method onStopNestedScroll";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ViewParentCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        goto L_0038;
        v0 = (v3 instanceof androidx.core.view.NestedScrollingParent) ? 1 : 0;
        if (v0 == null) goto L_009a;
        v0 = v3;
        v0 = (androidx.core.view.NestedScrollingParent) v0;
        androidx.core.view.NestedScrollingParent.onStopNestedScroll(v0, v4);
        return;
    }

    public static boolean requestSendAccessibilityEvent(android.view.ViewParent p0, android.view.View p1, android.view.accessibility.AccessibilityEvent p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // interface: android.view.ViewParent.requestSendAccessibilityEvent -> boolean
        result = android.view.ViewParent.requestSendAccessibilityEvent(v1, v2, v3);
        v0 = result;
        return v0;
    }

}
