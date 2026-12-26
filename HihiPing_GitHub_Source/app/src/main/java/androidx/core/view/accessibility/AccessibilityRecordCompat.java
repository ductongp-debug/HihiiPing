package androidx.core.view.accessibility;

// Decompiled from: Landroidx/core/view/accessibility/AccessibilityRecordCompat;
public class AccessibilityRecordCompat {


    // --- Instance Fields ---
    private final android.view.accessibility.AccessibilityRecord mRecord;

    public void AccessibilityRecordCompat(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = v2;
        v0 = (android.view.accessibility.AccessibilityRecord) v0;
        v1.mRecord = v0; // android.view.accessibility.AccessibilityRecord
        return;
    }

    public static int getMaxScrollX(android.view.accessibility.AccessibilityRecord p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.accessibility.AccessibilityRecord.getMaxScrollX -> int
        result = android.view.accessibility.AccessibilityRecord.getMaxScrollX(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getMaxScrollY(android.view.accessibility.AccessibilityRecord p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.accessibility.AccessibilityRecord.getMaxScrollY -> int
        result = android.view.accessibility.AccessibilityRecord.getMaxScrollY(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityRecordCompat obtain() {
        v0 = new androidx.core.view.accessibility.AccessibilityRecordCompat();
        // static: android.view.accessibility.AccessibilityRecord.obtain -> android.view.accessibility.AccessibilityRecord
        result = android.view.accessibility.AccessibilityRecord.obtain();
        v1 = result;
        v0 = /* new androidx.core.view.accessibility.AccessibilityRecordCompat(v1); */ androidx.core.view.accessibility.AccessibilityRecordCompat.<init>(v0, v1);
        return v0;
    }

    public static androidx.core.view.accessibility.AccessibilityRecordCompat obtain(androidx.core.view.accessibility.AccessibilityRecordCompat p0) {
        v2 = p0;
        v0 = new androidx.core.view.accessibility.AccessibilityRecordCompat();
        v1 = v2.mRecord; // android.view.accessibility.AccessibilityRecord
        // static: android.view.accessibility.AccessibilityRecord.obtain -> android.view.accessibility.AccessibilityRecord
        result = android.view.accessibility.AccessibilityRecord.obtain(v1);
        v1 = result;
        v0 = /* new androidx.core.view.accessibility.AccessibilityRecordCompat(v1); */ androidx.core.view.accessibility.AccessibilityRecordCompat.<init>(v0, v1);
        return v0;
    }

    public static void setMaxScrollX(android.view.accessibility.AccessibilityRecord p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_001a;
        android.view.accessibility.AccessibilityRecord.setMaxScrollX(v2, v3);
        return;
    }

    public static void setMaxScrollY(android.view.accessibility.AccessibilityRecord p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_001a;
        android.view.accessibility.AccessibilityRecord.setMaxScrollY(v2, v3);
        return;
    }

    public static void setSource(android.view.accessibility.AccessibilityRecord p0, android.view.View p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        android.view.accessibility.AccessibilityRecord.setSource(v2, v3, v4);
        return;
    }

    public int highestOneBit(int p0) {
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
        v2 = (androidx.core.view.accessibility.AccessibilityRecordCompat) v0;
        v3 = v5.mRecord; // android.view.accessibility.AccessibilityRecord
        if (v3 != null) goto L_0046;
        v3 = v2.mRecord; // android.view.accessibility.AccessibilityRecord
        if (v3 == null) goto L_0058;
        return v1;
        v4 = v2.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v4);
        v3 = result;
        if (v3 != null) goto L_0058;
        return v1;
        return v0;
    }

    public int intValue() {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getAddedCount -> int
        result = android.view.accessibility.AccessibilityRecord.getAddedCount(v0);
        v0 = result;
        return v0;
    }

    public int numberOfTrailingZeros(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getBeforeText -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityRecord.getBeforeText(v0);
        v0 = result;
        return v0;
    }

    public int parseInt(java.lang.String p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getClassName -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityRecord.getClassName(v0);
        v0 = result;
        return v0;
    }

    public int parseInt(java.lang.String p0, int p1) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getContentDescription -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityRecord.getContentDescription(v0);
        v0 = result;
        return v0;
    }

    public int reverseBytes(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getCurrentItemIndex -> int
        result = android.view.accessibility.AccessibilityRecord.getCurrentItemIndex(v0);
        v0 = result;
        return v0;
    }

    public int signum(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getFromIndex -> int
        result = android.view.accessibility.AccessibilityRecord.getFromIndex(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String toBinaryString(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        return v0;
    }

    public java.lang.String toHexString(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getItemCount -> int
        result = android.view.accessibility.AccessibilityRecord.getItemCount(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String toString(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // static: androidx.core.view.accessibility.AccessibilityRecordCompat.getMaxScrollX -> int
        result = androidx.core.view.accessibility.AccessibilityRecordCompat.getMaxScrollX(v0);
        v0 = result;
        return v0;
    }

    public void AccessibilityRecordCompat(java.lang.String p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // static: androidx.core.view.accessibility.AccessibilityRecordCompat.getMaxScrollY -> int
        result = androidx.core.view.accessibility.AccessibilityRecordCompat.getMaxScrollY(v0);
        v0 = result;
        return v0;
    }

    public int bitCount(long p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getParcelableData -> android.os.Parcelable
        result = android.view.accessibility.AccessibilityRecord.getParcelableData(v0);
        v0 = result;
        return v0;
    }

    public long longValue() {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getRemovedCount -> int
        result = android.view.accessibility.AccessibilityRecord.getRemovedCount(v0);
        v0 = result;
        return v0;
    }

    public long parseLong(java.lang.String p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getScrollX -> int
        result = android.view.accessibility.AccessibilityRecord.getScrollX(v0);
        v0 = result;
        return v0;
    }

    public long rotateRight(long p0, int p1) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getScrollY -> int
        result = android.view.accessibility.AccessibilityRecord.getScrollY(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String toBinaryString(long p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getSource -> android.view.accessibility.AccessibilityNodeInfo
        result = android.view.accessibility.AccessibilityRecord.getSource(v0);
        v0 = result;
        // static: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance -> androidx.core.view.accessibility.AccessibilityNodeInfoCompat
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String toHexString(long p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getText -> java.util.List
        result = android.view.accessibility.AccessibilityRecord.getText(v0);
        v0 = result;
        return v0;
    }

    public java.lang.Long valueOf(long p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getToIndex -> int
        result = android.view.accessibility.AccessibilityRecord.getToIndex(v0);
        v0 = result;
        return v0;
    }

    public double abs(double p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.getWindowId -> int
        result = android.view.accessibility.AccessibilityRecord.getWindowId(v0);
        v0 = result;
        return v0;
    }

    public float abs(float p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        return v0;
    }

    public int abs(int p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.isChecked -> boolean
        result = android.view.accessibility.AccessibilityRecord.isChecked(v0);
        v0 = result;
        return v0;
    }

    public long abs(long p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityRecord.isEnabled(v0);
        v0 = result;
        return v0;
    }

    public double acos(double p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.isFullScreen -> boolean
        result = android.view.accessibility.AccessibilityRecord.isFullScreen(v0);
        v0 = result;
        return v0;
    }

    public double asin(double p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.isPassword -> boolean
        result = android.view.accessibility.AccessibilityRecord.isPassword(v0);
        v0 = result;
        return v0;
    }

    public double atan(double p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        // virtual: android.view.accessibility.AccessibilityRecord.isScrollable -> boolean
        result = android.view.accessibility.AccessibilityRecord.isScrollable(v0);
        v0 = result;
        return v0;
    }

    public double cos(double p0) {
        v1 = this;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.recycle(v0);
        return;
    }

    public double exp(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setAddedCount(v0, v2);
        return;
    }

    public double floor(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setBeforeText(v0, v2);
        return;
    }

    public double hypot(double p0, double p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setChecked(v0, v2);
        return;
    }

    public double max(double p0, double p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setClassName(v0, v2);
        return;
    }

    public float max(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setContentDescription(v0, v2);
        return;
    }

    public int max(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setCurrentItemIndex(v0, v2);
        return;
    }

    public long max(long p0, long p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setEnabled(v0, v2);
        return;
    }

    public double min(double p0, double p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setFromIndex(v0, v2);
        return;
    }

    public float min(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setFullScreen(v0, v2);
        return;
    }

    public int min(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setItemCount(v0, v2);
        return;
    }

    public long min(long p0, long p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollX(v0, v2);
        return;
    }

    public double random() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollY(v0, v2);
        return;
    }

    public long round(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setParcelableData(v0, v2);
        return;
    }

    public float signum(float p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setPassword(v0, v2);
        return;
    }

    public double sin(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setRemovedCount(v0, v2);
        return;
    }

    public double sqrt(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setScrollX(v0, v2);
        return;
    }

    public double tan(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setScrollY(v0, v2);
        return;
    }

    public double toDegrees(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setScrollable(v0, v2);
        return;
    }

    public double toRadians(double p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setSource(v0, v2);
        return;
    }

    public void AccessibilityRecordCompat(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        androidx.core.view.accessibility.AccessibilityRecordCompat.setSource(v0, v2, v3);
        return;
    }

    public void AccessibilityRecordCompat(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRecord; // android.view.accessibility.AccessibilityRecord
        android.view.accessibility.AccessibilityRecord.setToIndex(v0, v2);
        return;
    }

}
