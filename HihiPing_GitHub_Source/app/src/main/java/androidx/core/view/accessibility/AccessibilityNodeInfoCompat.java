package androidx.core.view.accessibility;

// Decompiled from: Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;
public class AccessibilityNodeInfoCompat {

    // --- Static Fields ---
    public static final int ACTION_ACCESSIBILITY_FOCUS;
    public static java.lang.String ACTION_ARGUMENT_COLUMN_INT;
    public static java.lang.String ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN;
    public static java.lang.String ACTION_ARGUMENT_HTML_ELEMENT_STRING;
    public static java.lang.String ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT;
    public static java.lang.String ACTION_ARGUMENT_MOVE_WINDOW_X;
    public static java.lang.String ACTION_ARGUMENT_MOVE_WINDOW_Y;
    public static java.lang.String ACTION_ARGUMENT_PROGRESS_VALUE;
    public static java.lang.String ACTION_ARGUMENT_ROW_INT;
    public static java.lang.String ACTION_ARGUMENT_SELECTION_END_INT;
    public static java.lang.String ACTION_ARGUMENT_SELECTION_START_INT;
    public static java.lang.String ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE;
    public static final int ACTION_CLEAR_ACCESSIBILITY_FOCUS;
    public static final int ACTION_CLEAR_FOCUS;
    public static final int ACTION_CLEAR_SELECTION;
    public static final int ACTION_CLICK;
    public static final int ACTION_COLLAPSE;
    public static final int ACTION_COPY;
    public static final int ACTION_CUT;
    public static final int ACTION_DISMISS;
    public static final int ACTION_EXPAND;
    public static final int ACTION_FOCUS;
    public static final int ACTION_LONG_CLICK;
    public static final int ACTION_NEXT_AT_MOVEMENT_GRANULARITY;
    public static final int ACTION_NEXT_HTML_ELEMENT;
    public static final int ACTION_PASTE;
    public static final int ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY;
    public static final int ACTION_PREVIOUS_HTML_ELEMENT;
    public static final int ACTION_SCROLL_BACKWARD;
    public static final int ACTION_SCROLL_FORWARD;
    public static final int ACTION_SELECT;
    public static final int ACTION_SET_SELECTION;
    public static final int ACTION_SET_TEXT;
    private static final int BOOLEAN_PROPERTY_IS_HEADING;
    private static final int BOOLEAN_PROPERTY_IS_SHOWING_HINT;
    private static java.lang.String BOOLEAN_PROPERTY_KEY;
    private static final int BOOLEAN_PROPERTY_SCREEN_READER_FOCUSABLE;
    public static final int FOCUS_ACCESSIBILITY;
    public static final int FOCUS_INPUT;
    private static java.lang.String HINT_TEXT_KEY;
    public static final int MOVEMENT_GRANULARITY_CHARACTER;
    public static final int MOVEMENT_GRANULARITY_LINE;
    public static final int MOVEMENT_GRANULARITY_PAGE;
    public static final int MOVEMENT_GRANULARITY_PARAGRAPH;
    public static final int MOVEMENT_GRANULARITY_WORD;
    private static java.lang.String PANE_TITLE_KEY;
    private static java.lang.String ROLE_DESCRIPTION_KEY;
    private static java.lang.String TOOLTIP_TEXT_KEY;

    // --- Instance Fields ---
    private final android.view.accessibility.AccessibilityNodeInfo mInfo;
    public int mParentVirtualDescendantId;

    static {
        v0 = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_COLUMN_INT = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_HTML_ELEMENT_STRING = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_MOVE_WINDOW_X";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_MOVE_WINDOW_X = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_MOVE_WINDOW_Y = v0; // static java.lang.String
        v0 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_PROGRESS_VALUE = v0; // static java.lang.String
        v0 = "android.view.accessibility.action.ARGUMENT_ROW_INT";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_ROW_INT = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_SELECTION_END_INT";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SELECTION_END_INT = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_SELECTION_START_INT";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SELECTION_START_INT = v0; // static java.lang.String
        v0 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE = v0; // static java.lang.String
        v0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY = v0; // static java.lang.String
        v0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY = v0; // static java.lang.String
        v0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY = v0; // static java.lang.String
        v0 = "AccessibilityNodeInfo.roleDescription";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.ROLE_DESCRIPTION_KEY = v0; // static java.lang.String
        v0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY = v0; // static java.lang.String
        return;
    }

    private void AccessibilityNodeInfoCompat(android.view.accessibility.AccessibilityNodeInfo p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mParentVirtualDescendantId = v0; // int
        v1.mInfo = v2; // android.view.accessibility.AccessibilityNodeInfo
        return;
    }

    public void AccessibilityNodeInfoCompat(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mParentVirtualDescendantId = v0; // int
        v0 = v2;
        v0 = (android.view.accessibility.AccessibilityNodeInfo) v0;
        v1.mInfo = v0; // android.view.accessibility.AccessibilityNodeInfo
        return;
    }

    private static java.lang.String getActionSymbolicName(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = "ACTION_UNKNOWN";
        return v0;
        v0 = "ACTION_SET_SELECTION";
        return v0;
        v0 = "ACTION_CUT";
        return v0;
        v0 = "ACTION_PASTE";
        return v0;
        v0 = "ACTION_COPY";
        return v0;
        v0 = "ACTION_SCROLL_BACKWARD";
        return v0;
        v0 = "ACTION_SCROLL_FORWARD";
        return v0;
        v0 = "ACTION_PREVIOUS_HTML_ELEMENT";
        return v0;
        v0 = "ACTION_NEXT_HTML_ELEMENT";
        return v0;
        v0 = "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
        return v0;
        v0 = "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
        return v0;
        v0 = "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
        return v0;
        v0 = "ACTION_ACCESSIBILITY_FOCUS";
        return v0;
        v0 = "ACTION_LONG_CLICK";
        return v0;
        v0 = "ACTION_CLICK";
        return v0;
        v0 = "ACTION_CLEAR_SELECTION";
        return v0;
        v0 = "ACTION_SELECT";
        return v0;
        v0 = "ACTION_CLEAR_FOCUS";
        return v0;
        v0 = "ACTION_FOCUS";
        return v0;
        v0 = 0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = (v0 instanceof byte) ? 1 : 0;
        // op_0x40
        v0 = -v0;
        v0 = v0;
        v0 = v75;
        v0 = v0[v0];
        // op_0x43
        // op_0x3f
        if (v0 >= 0) goto L_0100;
        if (v0 <= v0) goto L_0104;
        if (v0 != v0) goto L_0108;
        v0 = cmpl-double(v0, v0);
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new byte[v0];
        v0 = (byte) v0;
        v0 = "str_1507328";
        v0 = 0;
        return v0;
        v0 = result;
        v0 = v0;
    }

    private boolean getBooleanProperty(int p0) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getExtras -> android.os.Bundle
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getExtras(v3);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        v2 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v0, v2, v1);
        v2 = result;
        v2 &= v4;
        if (v2 != v4) goto L_002e;
        v1 = 1;
        return v1;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat obtain() {
        // static: android.view.accessibility.AccessibilityNodeInfo.obtain -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.obtain();
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat obtain(android.view.View p0) {
        v1 = p0;
        // static: android.view.accessibility.AccessibilityNodeInfo.obtain -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.obtain(v1);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat obtain(android.view.View p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0028;
        // static: android.view.accessibility.AccessibilityNodeInfo.obtain -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.obtain(v2, v3);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat obtain(androidx.core.view.accessibility.AccessibilityNodeInfoCompat p0) {
        v1 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // static: android.view.accessibility.AccessibilityNodeInfo.obtain -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.obtain(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(v0);
        v0 = result;
        return v0;
    }

    private void setBooleanProperty(int p0, boolean p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getExtras -> android.os.Bundle
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getExtras(v5);
        v0 = result;
        if (v0 == null) goto L_003a;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
        v2 = 0;
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v0, v1, v2);
        v3 = result;
        v4 = ~v6;
        v3 &= v4;
        if (v7 == null) goto L_0032;
        v2 = v6;
        v2 |= v3;
        android.os.Bundle.putInt(v0, v1, v2);
        return;
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat wrap(android.view.accessibility.AccessibilityNodeInfo p0) {
        v1 = p0;
        v0 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat();
        v0 = /* new androidx.core.view.accessibility.AccessibilityNodeInfoCompat(v1); */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat.<init>(v0, v1);
        return v0;
    }

    static androidx.core.view.accessibility.AccessibilityNodeInfoCompat wrapNonNullInstance(java.lang.Object p0) {
        v1 = p0;
        if (v1 == null) goto L_0014;
        v0 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat();
        v0 = /* new androidx.core.view.accessibility.AccessibilityNodeInfoCompat(v1); */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public void stopReverify() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.addAction(v0, v2);
        return;
    }

    public java.lang.String toString() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        v1 = v3.mAction; // java.lang.Object
        v1 = (android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction) v0;
        android.view.accessibility.AccessibilityNodeInfo.addAction(v0, v1);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.addChild(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.addChild(v0, v3, v4);
        return;
    }

    public java.lang.String get(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.canOpenPopup -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.canOpenPopup(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat() {
        v5 = this;
        v6 = v11;
        v0 = 1;
        if (v5 != v6) goto L_0010;
        return v0;
        v1 = 0;
        if (v6 != null) goto L_0018;
        return v1;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v5);
        v2 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v3 = result;
        if (v2 == v3) goto L_002e;
        return v1;
        v2 = v6;
        v2 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) v0;
        v3 = v5.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        if (v3 != null) goto L_0046;
        v3 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        if (v3 == null) goto L_0058;
        return v1;
        v4 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.equals -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.equals(v3, v4);
        v3 = result;
        if (v3 != null) goto L_0058;
        return v1;
        return v0;
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] p0, java.lang.String p1) {
        v6 = this;
        v7 = p0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = v6.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.findAccessibilityNodeInfosByText -> java.util.List
        result = android.view.accessibility.AccessibilityNodeInfo.findAccessibilityNodeInfosByText(v1, v7);
        v1 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_004c;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v3);
        v4 = result;
        v4 = (android.view.accessibility.AccessibilityNodeInfo) v0;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(v4);
        v5 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v5);
        v3 = v3 + 1;
        goto L_0028;
        return v0;
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] p0, java.lang.String p1) {
        v5 = this;
        v6 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_005c;
        v0 = v5.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.findAccessibilityNodeInfosByViewId -> java.util.List
        result = android.view.accessibility.AccessibilityNodeInfo.findAccessibilityNodeInfosByViewId(v0, v6);
        v0 = result;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_005a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (android.view.accessibility.AccessibilityNodeInfo) v0;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(v3);
        v4 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v4);
        goto L_0032;
        return v1;
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v0 = result;
        return v0;
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.findFocus -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.findFocus(v0, v3);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.net.URL p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.focusSearch -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.focusSearch(v0, v3);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean verify(java.lang.String p0, javax.net.ssl.SSLSession p1) {
        v6 = this;
        v0 = 0;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_001e;
        v1 = v6.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getActionList -> java.util.List
        result = android.view.accessibility.AccessibilityNodeInfo.getActionList(v1);
        v0 = result;
        if (v0 == null) goto L_005a;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0058;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v3);
        v4 = result;
        v5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat();
        v5 = /* new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat(v4); */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.<init>(v5, v4);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v5);
        v3 = v3 + 1;
        goto L_0036;
        return v1;
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v1 = result;
        return v1;
    }

    public void AccessibilityNodeInfoCompat(boolean p0, int p1, java.lang.String p2, java.lang.String p3, com.hihidev.dev.security.TlsPinnedClient$1 p4) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getActions -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getActions(v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityNodeInfoCompat() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.getBoundsInParent(v0, v2);
        return;
    }

    public java.lang.String access$000() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.getBoundsInScreen(v0, v2);
        return;
    }

    public java.lang.String access$100() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getChild -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getChild(v0, v2);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String access$200(java.security.cert.X509Certificate p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getChildCount -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getChildCount(v0);
        v0 = result;
        return v0;
    }

    public boolean commitNativePin() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getClassName -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getClassName(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String computeAuthHeader(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002c;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getCollectionInfo -> android.view.accessibility.AccessibilityNodeInfo$CollectionInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getCollectionInfo(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v1 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat();
        v1 = /* new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat(v0); */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.<init>(v1, v0);
        return v1;
        v0 = 0;
        return v0;
    }

    public com.hihidev.dev.security.TlsPinnedClient$Response error(java.lang.String p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002c;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getCollectionItemInfo -> android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getCollectionItemInfo(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v1 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat();
        v1 = /* new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat(v0); */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.<init>(v1, v0);
        return v1;
        v0 = 0;
        return v0;
    }

    public com.hihidev.dev.security.TlsPinnedClient$Response get(java.lang.String p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getContentDescription -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getContentDescription(v0);
        v0 = result;
        return v0;
    }

    public javax.net.ssl.SSLSocketFactory getPinnedSocketFactory() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getDrawingOrder -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getDrawingOrder(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public byte[] hkdfDerive(byte[] p0, java.lang.String p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getError -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getError(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public byte[] hmacSha256(byte[] p0, byte[] p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        return v0;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        return v0;
    }

    public com.hihidev.dev.security.TlsPinnedClient$Response post(java.lang.String p0, java.lang.String p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getHintText -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getHintText(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0046;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v0, v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public com.hihidev.dev.security.TlsPinnedClient$Response post(java.lang.String p0, java.lang.String p1, java.util.Map p2) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        return v0;
    }

    public java.lang.String readStream(java.io.InputStream p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getInputType -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getInputType(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public com.hihidev.dev.security.TlsPinnedClient$Response request(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.util.Map p3) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getLabelFor -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getLabelFor(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.String spkiSha256(java.security.cert.X509Certificate p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getLabeledBy -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getLabeledBy(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.String urlPath(java.lang.String p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getLiveRegion -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getLiveRegion(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean verifyPin(javax.net.ssl.HttpsURLConnection p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getMaxTextLength -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getMaxTextLength(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public dalvik.system.DexFile loadDex(java.lang.String p0, java.lang.String p1, int p2) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getMovementGranularities -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getMovementGranularities(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.io.OutputStream p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getPackageName -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getPackageName(v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.io.Reader p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getPaneTitle -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getPaneTitle(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0046;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v0, v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void close() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getParent -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getParent(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String readLine() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002c;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getRangeInfo -> android.view.accessibility.AccessibilityNodeInfo$RangeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getRangeInfo(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v1 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat();
        v1 = /* new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat(v0); */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat.<init>(v1, v0);
        return v1;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(byte[] p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002c;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "AccessibilityNodeInfo.roleDescription";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v0, v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getText -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getText(v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getTextSelectionEnd -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getTextSelectionEnd(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public void close() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getTextSelectionStart -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getTextSelectionStart(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public int size() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getTooltipText -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getTooltipText(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0046;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v0, v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public byte[] toByteArray() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getTraversalAfter -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getTraversalAfter(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void write(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getTraversalBefore -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getTraversalBefore(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void write(byte[] p0, int p1, int p2) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getViewIdResourceName -> java.lang.String
        result = android.view.accessibility.AccessibilityNodeInfo.getViewIdResourceName(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void writeTo(java.io.OutputStream p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getWindow -> android.view.accessibility.AccessibilityWindowInfo
        result = android.view.accessibility.AccessibilityNodeInfo.getWindow(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityWindowInfoCompat
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void close() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getWindowId -> int
        result = android.view.accessibility.AccessibilityNodeInfo.getWindowId(v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.io.InputStream p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: android.view.accessibility.AccessibilityNodeInfo.hashCode -> int
        result = android.view.accessibility.AccessibilityNodeInfo.hashCode(v0);
        v0 = result;
        return v0;
    }

    public boolean readBoolean() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isAccessibilityFocused -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isAccessibilityFocused(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public double readDouble() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isCheckable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isCheckable(v0);
        v0 = result;
        return v0;
    }

    public float readFloat() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isChecked -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isChecked(v0);
        v0 = result;
        return v0;
    }

    public void readFully(byte[] p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isClickable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isClickable(v0);
        v0 = result;
        return v0;
    }

    public int readInt() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isContentInvalid -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isContentInvalid(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public long readLong() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isContextClickable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isContextClickable(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.io.OutputStream p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isDismissable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isDismissable(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void flush() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isEditable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isEditable(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void write(byte[] p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isEnabled(v0);
        v0 = result;
        return v0;
    }

    public void write(byte[] p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isFocusable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isFocusable(v0);
        v0 = result;
        return v0;
    }

    public void writeBoolean(boolean p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isFocused -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isFocused(v0);
        v0 = result;
        return v0;
    }

    public void writeDouble(double p0) {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        v0 = v3.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isHeading -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isHeading(v0);
        v0 = result;
        return v0;
        v0 = 2;
        // direct: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBooleanProperty -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBooleanProperty(v3, v0);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0030;
        return v1;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getCollectionItemInfo -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getCollectionItemInfo(v3);
        v0 = result;
        if (v0 == null) goto L_004a;
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.isHeading -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.isHeading(v0);
        v2 = result;
        if (v2 == null) goto L_004a;
        goto L_004c;
        v1 = 0;
        return v1;
    }

    public void writeFloat(float p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isImportantForAccessibility -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isImportantForAccessibility(v0);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public void writeInt(int p0) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isLongClickable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isLongClickable(v0);
        v0 = result;
        return v0;
    }

    public void writeLong(long p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isMultiLine -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isMultiLine(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.io.File p0, java.lang.String p1) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isPassword -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isPassword(v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.lang.String p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isScreenReaderFocusable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isScreenReaderFocusable(v0);
        v0 = result;
        return v0;
        v0 = 1;
        // direct: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBooleanProperty -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBooleanProperty(v2, v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityNodeInfoCompat(java.lang.String p0, java.lang.String p1) {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isScrollable -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isScrollable(v0);
        v0 = result;
        return v0;
    }

    public boolean canRead() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isSelected -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isSelected(v0);
        v0 = result;
        return v0;
    }

    public boolean canWrite() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isShowingHintText -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isShowingHintText(v0);
        v0 = result;
        return v0;
        v0 = 4;
        // direct: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBooleanProperty -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBooleanProperty(v2, v0);
        v0 = result;
        return v0;
    }

    public boolean createNewFile() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.isVisibleToUser -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.isVisibleToUser(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.io.File getCanonicalFile() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.performAction -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.performAction(v0, v2);
        v0 = result;
        return v0;
    }

    public java.lang.String getCanonicalPath() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.performAction -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.performAction(v0, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.String getName() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.recycle(v0);
        return;
    }

    public java.io.File getParentFile() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.refresh -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.refresh(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.String getPath() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        v1 = v3.mAction; // java.lang.Object
        v1 = (android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction) v0;
        // virtual: android.view.accessibility.AccessibilityNodeInfo.removeAction -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.removeAction(v0, v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean isDirectory() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.removeChild -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.removeChild(v0, v3);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean isFile() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.removeChild -> boolean
        result = android.view.accessibility.AccessibilityNodeInfo.removeChild(v0, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public long lastModified() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setAccessibilityFocused(v0, v3);
        return;
    }

    public java.io.File[] listFiles() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setBoundsInParent(v0, v2);
        return;
    }

    public java.io.File[] listFiles(java.io.FileFilter p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setBoundsInScreen(v0, v2);
        return;
    }

    public boolean mkdir() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setCanOpenPopup(v0, v3);
        return;
    }

    public boolean mkdirs() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setCheckable(v0, v2);
        return;
    }

    public boolean renameTo(java.io.File p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setChecked(v0, v2);
        return;
    }

    public boolean setReadOnly() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setClassName(v0, v2);
        return;
    }

    public void sync() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setClickable(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.File p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0034;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        if (v3 != null) goto L_0020;
        v1 = 0;
        goto L_002e;
        v1 = v3;
        v1 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat) v0;
        v1 = v1.mInfo; // java.lang.Object
        v1 = (android.view.accessibility.AccessibilityNodeInfo$CollectionInfo) v0;
        android.view.accessibility.AccessibilityNodeInfo.setCollectionInfo(v0, v1);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.FileDescriptor p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0034;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        if (v3 != null) goto L_0020;
        v1 = 0;
        goto L_002e;
        v1 = v3;
        v1 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) v0;
        v1 = v1.mInfo; // java.lang.Object
        v1 = (android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo) v0;
        android.view.accessibility.AccessibilityNodeInfo.setCollectionItemInfo(v0, v1);
        return;
    }

    public int available() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setContentDescription(v0, v2);
        return;
    }

    public void close() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setContentInvalid(v0, v3);
        return;
    }

    public java.nio.channels.FileChannel getChannel() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setContextClickable(v0, v3);
        return;
    }

    public int read(byte[] p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setDismissable(v0, v3);
        return;
    }

    public int read(byte[] p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setDrawingOrder(v0, v3);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setEditable(v0, v3);
        return;
    }

    public java.lang.String getMessage() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setEnabled(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.File p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setError(v0, v3);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.File p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setFocusable(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.FileDescriptor p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setFocused(v0, v2);
        return;
    }

    public void close() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0020;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setHeading(v0, v3);
        goto L_0028;
        v0 = 2;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBooleanProperty(v2, v0, v3);
        return;
    }

    public void flush() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0020;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setHintText(v0, v3);
        goto L_0044;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0044;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
        android.os.Bundle.putCharSequence(v0, v1, v3);
        return;
    }

    public java.nio.channels.FileChannel getChannel() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setImportantForAccessibility(v0, v3);
        return;
    }

    public java.io.FileDescriptor getFD() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setInputType(v0, v3);
        return;
    }

    public void write(byte[] p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setLabelFor(v0, v3);
        return;
    }

    public void write(byte[] p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setLabelFor(v0, v3, v4);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.File p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setLabeledBy(v0, v3);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setLabeledBy(v0, v3, v4);
        return;
    }

    public java.lang.String getMessage() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setLiveRegion(v0, v3);
        return;
    }

    public java.lang.Throwable initCause(java.lang.Throwable p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setLongClickable(v0, v2);
        return;
    }

    public void close() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setMaxTextLength(v0, v3);
        return;
    }

    public int read(byte[] p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setMovementGranularities(v0, v3);
        return;
    }

    public int read(byte[] p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setMultiLine(v0, v3);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.InputStream p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setPackageName(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.InputStream p0, java.nio.charset.Charset p1) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0020;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setPaneTitle(v0, v3);
        goto L_0044;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0044;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
        android.os.Bundle.putCharSequence(v0, v1, v3);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.InputStream p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setParent(v0, v2);
        return;
    }

    public java.lang.Object readObject() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v2.mParentVirtualDescendantId = v4; // int
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setParent(v0, v3, v4);
        return;
    }

    public java.lang.Class resolveClass(java.io.ObjectStreamClass p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setPassword(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.OutputStream p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0026;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        v1 = v3.mInfo; // java.lang.Object
        v1 = (android.view.accessibility.AccessibilityNodeInfo$RangeInfo) v0;
        android.view.accessibility.AccessibilityNodeInfo.setRangeInfo(v0, v1);
        return;
    }

    public void close() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002c;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "AccessibilityNodeInfo.roleDescription";
        android.os.Bundle.putCharSequence(v0, v1, v3);
        return;
    }

    public void writeObject(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0020;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setScreenReaderFocusable(v0, v3);
        goto L_0028;
        v0 = 1;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBooleanProperty(v2, v0, v3);
        return;
    }

    public java.lang.String getName() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setScrollable(v0, v2);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.Writer p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setSelected(v0, v2);
        return;
    }

    public void close() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0020;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setShowingHintText(v0, v3);
        goto L_0028;
        v0 = 4;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setBooleanProperty(v2, v0, v3);
        return;
    }

    public void flush() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setSource(v0, v2);
        return;
    }

    public void print(int p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setSource(v0, v3, v4);
        return;
    }

    public void print(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setText(v0, v2);
        return;
    }

    public void print(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setTextSelection(v0, v3, v4);
        return;
    }

    public void print(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0020;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setTooltipText(v0, v3);
        goto L_0044;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0044;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getExtras -> android.os.Bundle
        result = android.view.accessibility.AccessibilityNodeInfo.getExtras(v0);
        v0 = result;
        v1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
        android.os.Bundle.putCharSequence(v0, v1, v3);
        return;
    }

    public void println() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setTraversalAfter(v0, v3);
        return;
    }

    public void println(int p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setTraversalAfter(v0, v3, v4);
        return;
    }

    public void println(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setTraversalBefore(v0, v3);
        return;
    }

    public void println(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setTraversalBefore(v0, v3, v4);
        return;
    }

    public void println(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setViewIdResourceName(v0, v3);
        return;
    }

    public void AccessibilityNodeInfoCompat(java.io.File p0, java.lang.String p1) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        android.view.accessibility.AccessibilityNodeInfo.setVisibleToUser(v0, v3);
        return;
    }

    public void close() {
        v5 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // super: java.lang.Object.toString -> java.lang.String
        result = java.lang.Object.toString(v5);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInParent(v5, v1);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "; boundsInParent: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getBoundsInScreen(v5, v1);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "; boundsInScreen: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; packageName: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getPackageName -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getPackageName(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; className: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getClassName -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getClassName(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; text: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getText -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getText(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; contentDescription: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getContentDescription -> java.lang.CharSequence
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getContentDescription(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; viewId: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getViewIdResourceName -> java.lang.String
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getViewIdResourceName(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; checkable: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isCheckable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isCheckable(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; checked: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isChecked -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isChecked(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; focusable: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isFocusable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isFocusable(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; focused: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isFocused -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isFocused(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; selected: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isSelected -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isSelected(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; clickable: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isClickable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isClickable(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; longClickable: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isLongClickable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isLongClickable(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; enabled: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isEnabled -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isEnabled(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; password: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isPassword -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isPassword(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "; scrollable: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isScrollable -> boolean
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.isScrollable(v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "; [";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActions -> int
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActions(v5);
        v2 = result;
        if (v2 == null) goto L_026c;
        v3 = 1;
        // static: java.lang.Integer.numberOfTrailingZeros -> int
        result = java.lang.Integer.numberOfTrailingZeros(v2);
        v4 = result;
        v3 <<= v4;
        v4 = ~v3;
        v2 &= v4;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActionSymbolicName -> java.lang.String
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActionSymbolicName(v3);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        if (v2 == null) goto L_026a;
        v4 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        goto L_0238;
        v2 = "]";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v2 = result;
        return v2;
    }

    public java.nio.channels.FileChannel getChannel() {
        v1 = this;
        v0 = v1.mInfo; // android.view.accessibility.AccessibilityNodeInfo
        return v0;
    }

}
