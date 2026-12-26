package androidx.core.view.accessibility;

// Decompiled from: Landroidx/core/view/accessibility/AccessibilityWindowInfoCompat;
public class AccessibilityWindowInfoCompat {

    // --- Static Fields ---
    public static final int TYPE_ACCESSIBILITY_OVERLAY;
    public static final int TYPE_APPLICATION;
    public static final int TYPE_INPUT_METHOD;
    public static final int TYPE_SPLIT_SCREEN_DIVIDER;
    public static final int TYPE_SYSTEM;
    private static final int UNDEFINED;

    // --- Instance Fields ---
    private java.lang.Object mInfo;

    private void AccessibilityWindowInfoCompat(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mInfo = v1; // java.lang.Object
        return;
    }

    public static androidx.core.view.accessibility.AccessibilityWindowInfoCompat obtain() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        // static: android.view.accessibility.AccessibilityWindowInfo.obtain -> android.view.accessibility.AccessibilityWindowInfo
        result = android.view.accessibility.AccessibilityWindowInfo.obtain();
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityWindowInfoCompat
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityWindowInfoCompat obtain(androidx.core.view.accessibility.AccessibilityWindowInfoCompat p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 21;
        if (v0 < v2) goto L_0032;
        if (v3 != null) goto L_0018;
        goto L_0030;
        v0 = v3.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // static: android.view.accessibility.AccessibilityWindowInfo.obtain -> android.view.accessibility.AccessibilityWindowInfo
        result = android.view.accessibility.AccessibilityWindowInfo.obtain(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityWindowInfoCompat
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance(v0);
        v1 = result;
        return v1;
        return v1;
    }

    private static java.lang.String typeToString(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = "<UNKNOWN>";
        return v0;
        v0 = "TYPE_ACCESSIBILITY_OVERLAY";
        return v0;
        v0 = "TYPE_SYSTEM";
        return v0;
        v0 = "TYPE_INPUT_METHOD";
        return v0;
        v0 = "TYPE_APPLICATION";
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = 0;
        return v0;
        v0 = result;
        v0 = v0;
    }

    static androidx.core.view.accessibility.AccessibilityWindowInfoCompat wrapNonNullInstance(java.lang.Object p0) {
        v1 = p0;
        if (v1 == null) goto L_0014;
        v0 = new androidx.core.view.accessibility.AccessibilityWindowInfoCompat();
        v0 = /* new androidx.core.view.accessibility.AccessibilityWindowInfoCompat(v1); */ androidx.core.view.accessibility.AccessibilityWindowInfoCompat.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityWindowInfoCompat(byte[] p0, int p1, int p2, java.nio.charset.Charset p3) {
        v5 = this;
        v6 = p0;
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
        v2 = (androidx.core.view.accessibility.AccessibilityWindowInfoCompat) v0;
        v3 = v5.mInfo; // java.lang.Object
        if (v3 != null) goto L_0046;
        v3 = v2.mInfo; // java.lang.Object
        if (v3 == null) goto L_0058;
        return v1;
        v4 = v2.mInfo; // java.lang.Object
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v4);
        v3 = result;
        if (v3 != null) goto L_0058;
        return v1;
        return v0;
    }

    public void AccessibilityWindowInfoCompat(byte[] p0, java.lang.String p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getAnchor -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityWindowInfo.getAnchor(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityWindowInfoCompat(byte[] p0, java.nio.charset.Charset p1) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        android.view.accessibility.AccessibilityWindowInfo.getBoundsInScreen(v0, v3);
        return;
    }

    public void AccessibilityWindowInfoCompat(char[] p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002e;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getChild -> android.view.accessibility.AccessibilityWindowInfo
        result = android.view.accessibility.AccessibilityWindowInfo.getChild(v0, v3);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityWindowInfoCompat
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void AccessibilityWindowInfoCompat(char[] p0, int p1, int p2) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getChildCount -> int
        result = android.view.accessibility.AccessibilityWindowInfo.getChildCount(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public char charAt(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getId -> int
        result = android.view.accessibility.AccessibilityWindowInfo.getId(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public int codePointAt(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getLayer -> int
        result = android.view.accessibility.AccessibilityWindowInfo.getLayer(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public int codePointCount(int p0, int p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getParent -> android.view.accessibility.AccessibilityWindowInfo
        result = android.view.accessibility.AccessibilityWindowInfo.getParent(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityWindowInfoCompat
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean contains(java.lang.CharSequence p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getRoot -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityWindowInfo.getRoot(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean endsWith(java.lang.String p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getTitle -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityWindowInfo.getTitle(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean equals(java.lang.Object p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.getType -> int
        result = android.view.accessibility.AccessibilityWindowInfo.getType(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public boolean equalsIgnoreCase(java.lang.String p0) {
        v1 = this;
        v0 = v1.mInfo; // java.lang.Object
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String format(java.lang.String p0, java.lang.Object[] p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.isAccessibilityFocused -> boolean
        result = android.view.accessibility.AccessibilityWindowInfo.isAccessibilityFocused(v0);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public java.lang.String format(java.util.Locale p0, java.lang.String p1, java.lang.Object[] p2) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.isActive -> boolean
        result = android.view.accessibility.AccessibilityWindowInfo.isActive(v0);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public byte[] getBytes(java.lang.String p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        // virtual: android.view.accessibility.AccessibilityWindowInfo.isFocused -> boolean
        result = android.view.accessibility.AccessibilityWindowInfo.isFocused(v0);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    public int indexOf(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        v0 = v2.mInfo; // java.lang.Object
        v0 = (android.view.accessibility.AccessibilityWindowInfo) v0;
        android.view.accessibility.AccessibilityWindowInfo.recycle(v0);
        return;
    }

    public int indexOf(int p0, int p1) {
        v5 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getBoundsInScreen(v5, v1);
        v2 = "AccessibilityWindowInfo[";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = "id=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getId -> int
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getId(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = ", type=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getType -> int
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getType(v5);
        v2 = result;
        // static: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.typeToString -> java.lang.String
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.typeToString(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = ", layer=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getLayer -> int
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getLayer(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = ", bounds=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v2 = ", focused=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.isFocused -> boolean
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.isFocused(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = ", active=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.isActive -> boolean
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.isActive(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = ", hasParent=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getParent -> androidx.core.view.accessibility.AccessibilityWindowInfoCompat
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getParent(v5);
        v2 = result;
        v3 = 1;
        v4 = 0;
        if (v2 == null) goto L_00e6;
        v2 = 1;
        goto L_00e8;
        v2 = 0;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = ", hasChildren=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getChildCount -> int
        result = androidx.core.view.accessibility.AccessibilityWindowInfoCompat.getChildCount(v5);
        v2 = result;
        if (v2 <= 0) goto L_0108;
        goto L_010a;
        v3 = 0;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v2 = 93;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v2 = result;
        return v2;
    }

}
