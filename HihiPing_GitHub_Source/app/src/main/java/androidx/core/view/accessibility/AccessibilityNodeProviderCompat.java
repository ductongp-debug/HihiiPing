package androidx.core.view.accessibility;

// Decompiled from: Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;
public class AccessibilityNodeProviderCompat {

    // --- Static Fields ---
    public static final int HOST_VIEW_ID;

    // --- Instance Fields ---
    private final java.lang.Object mProvider;

    public void AccessibilityNodeProviderCompat() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0026;
        v0 = new androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19();
        v0 = /* new androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19(v2); */ androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19.<init>(v0, v2);
        v2.mProvider = v0; // java.lang.Object
        goto L_0048;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0042;
        v0 = new androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi16();
        v0 = /* new androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi16(v2); */ androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi16.<init>(v0, v2);
        v2.mProvider = v0; // java.lang.Object
        goto L_0048;
        v0 = 0;
        v2.mProvider = v0; // java.lang.Object
        return;
    }

    public void AccessibilityNodeProviderCompat(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mProvider = v1; // java.lang.Object
        return;
    }

    public java.lang.String toString() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public int charCount(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public int codePointAt(java.lang.CharSequence p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    public int codePointBefore(java.lang.CharSequence p0, int p1) {
        v1 = this;
        v0 = v1.mProvider; // java.lang.Object
        return v0;
    }

    public byte getDirectionality(char p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

}
