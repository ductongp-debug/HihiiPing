package androidx.core.view.accessibility;

// Decompiled from: Landroidx/core/view/accessibility/AccessibilityEventCompat;
public final class AccessibilityEventCompat {

    // --- Static Fields ---
    public static final int CONTENT_CHANGE_TYPE_CONTENT_DESCRIPTION;
    public static final int CONTENT_CHANGE_TYPE_SUBTREE;
    public static final int CONTENT_CHANGE_TYPE_TEXT;
    public static final int CONTENT_CHANGE_TYPE_UNDEFINED;
    public static final int TYPES_ALL_MASK;
    public static final int TYPE_ANNOUNCEMENT;
    public static final int TYPE_ASSIST_READING_CONTEXT;
    public static final int TYPE_GESTURE_DETECTION_END;
    public static final int TYPE_GESTURE_DETECTION_START;
    public static final int TYPE_TOUCH_EXPLORATION_GESTURE_END;
    public static final int TYPE_TOUCH_EXPLORATION_GESTURE_START;
    public static final int TYPE_TOUCH_INTERACTION_END;
    public static final int TYPE_TOUCH_INTERACTION_START;
    public static final int TYPE_VIEW_ACCESSIBILITY_FOCUSED;
    public static final int TYPE_VIEW_ACCESSIBILITY_FOCUS_CLEARED;
    public static final int TYPE_VIEW_CONTEXT_CLICKED;
    public static final int TYPE_VIEW_HOVER_ENTER;
    public static final int TYPE_VIEW_HOVER_EXIT;
    public static final int TYPE_VIEW_SCROLLED;
    public static final int TYPE_VIEW_TEXT_SELECTION_CHANGED;
    public static final int TYPE_VIEW_TEXT_TRAVERSED_AT_MOVEMENT_GRANULARITY;
    public static final int TYPE_WINDOWS_CHANGED;
    public static final int TYPE_WINDOW_CONTENT_CHANGED;

    private void AccessibilityEventCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void appendRecord(android.view.accessibility.AccessibilityEvent p0, androidx.core.view.accessibility.AccessibilityRecordCompat p1) {
        v1 = p0;
        v2 = p1;
        // virtual: androidx.core.view.accessibility.AccessibilityRecordCompat.getImpl -> java.lang.Object
        result = androidx.core.view.accessibility.AccessibilityRecordCompat.getImpl(v2);
        v0 = result;
        v0 = (android.view.accessibility.AccessibilityRecord) v0;
        android.view.accessibility.AccessibilityEvent.appendRecord(v1, v0);
        return;
    }

    public static androidx.core.view.accessibility.AccessibilityRecordCompat asRecord(android.view.accessibility.AccessibilityEvent p0) {
        v1 = p0;
        v0 = new androidx.core.view.accessibility.AccessibilityRecordCompat();
        v0 = /* new androidx.core.view.accessibility.AccessibilityRecordCompat(v1); */ androidx.core.view.accessibility.AccessibilityRecordCompat.<init>(v0, v1);
        return v0;
    }

    public static int getAction(android.view.accessibility.AccessibilityEvent p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.accessibility.AccessibilityEvent.getAction -> int
        result = android.view.accessibility.AccessibilityEvent.getAction(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getContentChangeTypes(android.view.accessibility.AccessibilityEvent p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.accessibility.AccessibilityEvent.getContentChangeTypes -> int
        result = android.view.accessibility.AccessibilityEvent.getContentChangeTypes(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getMovementGranularity(android.view.accessibility.AccessibilityEvent p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.accessibility.AccessibilityEvent.getMovementGranularity -> int
        result = android.view.accessibility.AccessibilityEvent.getMovementGranularity(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityRecordCompat getRecord(android.view.accessibility.AccessibilityEvent p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.core.view.accessibility.AccessibilityRecordCompat();
        // virtual: android.view.accessibility.AccessibilityEvent.getRecord -> android.view.accessibility.AccessibilityRecord
        result = android.view.accessibility.AccessibilityEvent.getRecord(v2, v3);
        v1 = result;
        v0 = /* new androidx.core.view.accessibility.AccessibilityRecordCompat(v1); */ androidx.core.view.accessibility.AccessibilityRecordCompat.<init>(v0, v1);
        return v0;
    }

    public static int getRecordCount(android.view.accessibility.AccessibilityEvent p0) {
        v1 = p0;
        // virtual: android.view.accessibility.AccessibilityEvent.getRecordCount -> int
        result = android.view.accessibility.AccessibilityEvent.getRecordCount(v1);
        v0 = result;
        return v0;
    }

    public static void setAction(android.view.accessibility.AccessibilityEvent p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        android.view.accessibility.AccessibilityEvent.setAction(v2, v3);
        return;
    }

    public static void setContentChangeTypes(android.view.accessibility.AccessibilityEvent p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        android.view.accessibility.AccessibilityEvent.setContentChangeTypes(v2, v3);
        return;
    }

    public static void setMovementGranularity(android.view.accessibility.AccessibilityEvent p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        android.view.accessibility.AccessibilityEvent.setMovementGranularity(v2, v3);
        return;
    }

}
