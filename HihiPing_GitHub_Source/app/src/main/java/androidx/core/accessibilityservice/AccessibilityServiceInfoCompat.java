package androidx.core.accessibilityservice;

// Decompiled from: Landroidx/core/accessibilityservice/AccessibilityServiceInfoCompat;
public final class AccessibilityServiceInfoCompat {

    // --- Static Fields ---
    public static final int CAPABILITY_CAN_FILTER_KEY_EVENTS;
    public static final int CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY;
    public static final int CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION;
    public static final int CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT;
    public static final int FEEDBACK_ALL_MASK;
    public static final int FEEDBACK_BRAILLE;
    public static final int FLAG_INCLUDE_NOT_IMPORTANT_VIEWS;
    public static final int FLAG_REPORT_VIEW_IDS;
    public static final int FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY;
    public static final int FLAG_REQUEST_FILTER_KEY_EVENTS;
    public static final int FLAG_REQUEST_TOUCH_EXPLORATION_MODE;

    private void AccessibilityServiceInfoCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.lang.String capabilityToString(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = "UNKNOWN";
        return v0;
        v0 = "CAPABILITY_CAN_FILTER_KEY_EVENTS";
        return v0;
        v0 = "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
        return v0;
        v0 = "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION";
        return v0;
        v0 = "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = 0;
        return v0;
        v0 = result;
        v0 = v0;
    }

    public static java.lang.String feedbackTypeToString(int p0) {
        v4 = p0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "[";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        if (v4 <= 0) goto L_0098;
        // static: java.lang.Integer.numberOfTrailingZeros -> int
        result = java.lang.Integer.numberOfTrailingZeros(v4);
        v1 = result;
        v2 = 1;
        v1 = v2 << v1;
        v3 = ~v1;
        v4 &= v3;
        // virtual: java.lang.StringBuilder.length -> int
        result = java.lang.StringBuilder.length(v0);
        v3 = result;
        if (v3 <= v2) goto L_0048;
        v2 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0096;
        v2 = "FEEDBACK_GENERIC";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_0096;
        v2 = "FEEDBACK_VISUAL";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_0096;
        v2 = "FEEDBACK_AUDIBLE";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_0096;
        v2 = "FEEDBACK_HAPTIC";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_0096;
        v2 = "FEEDBACK_SPOKEN";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_001a;
        v1 = "]";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = 0L;
        v0 = 0;
        v0 = result;
        v0 = v0;
    }

    public static java.lang.String flagToString(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = 0;
        return v0;
        v0 = "FLAG_REQUEST_FILTER_KEY_EVENTS";
        return v0;
        v0 = "FLAG_REPORT_VIEW_IDS";
        return v0;
        v0 = "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
        return v0;
        v0 = "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
        return v0;
        v0 = "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
        return v0;
        v0 = "DEFAULT";
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = 0L;
        v0 = 0.0f; // 0x00000000
        return v0;
        v0 = exception;
        v0 = p0;
    }

    public static int getCapabilities(android.accessibilityservice.AccessibilityServiceInfo p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        // virtual: android.accessibilityservice.AccessibilityServiceInfo.getCapabilities -> int
        result = android.accessibilityservice.AccessibilityServiceInfo.getCapabilities(v2);
        v0 = result;
        return v0;
        // virtual: android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent -> boolean
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent(v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.String loadDescription(android.accessibilityservice.AccessibilityServiceInfo p0, android.content.pm.PackageManager p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        // virtual: android.accessibilityservice.AccessibilityServiceInfo.loadDescription -> java.lang.String
        result = android.accessibilityservice.AccessibilityServiceInfo.loadDescription(v2, v3);
        v0 = result;
        return v0;
        // virtual: android.accessibilityservice.AccessibilityServiceInfo.getDescription -> java.lang.String
        result = android.accessibilityservice.AccessibilityServiceInfo.getDescription(v2);
        v0 = result;
        return v0;
    }

}
