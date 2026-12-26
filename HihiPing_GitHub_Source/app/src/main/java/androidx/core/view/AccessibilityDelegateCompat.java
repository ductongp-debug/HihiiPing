package androidx.core.view;

// Decompiled from: Landroidx/core/view/AccessibilityDelegateCompat;
public class AccessibilityDelegateCompat {

    // --- Static Fields ---
    private static final android.view.View$AccessibilityDelegate DEFAULT_DELEGATE;

    // --- Instance Fields ---
    private final android.view.View$AccessibilityDelegate mBridge;

    static {
        v0 = new android.view.View$AccessibilityDelegate();
        v0 = /* new android.view.View$AccessibilityDelegate(); */ android.view.View$AccessibilityDelegate.<init>(v0);
        androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE = v0; // static android.view.View$AccessibilityDelegate
        return;
    }

    public void AccessibilityDelegateCompat() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter();
        v0 = /* new androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter(v1); */ androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter.<init>(v0, v1);
        v1.mBridge = v0; // android.view.View$AccessibilityDelegate
        return;
    }

    public void AccessibilityDelegateCompat() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        // virtual: android.view.View$AccessibilityDelegate.dispatchPopulateAccessibilityEvent -> boolean
        result = android.view.View$AccessibilityDelegate.dispatchPopulateAccessibilityEvent(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void addKey(byte[] p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0030;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        // virtual: android.view.View$AccessibilityDelegate.getAccessibilityNodeProvider -> android.view.accessibility.AccessibilityNodeProvider
        result = android.view.View$AccessibilityDelegate.getAccessibilityNodeProvider(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0030;
        v1 = new androidx.core.view.accessibility.AccessibilityNodeProviderCompat();
        v1 = /* new androidx.core.view.accessibility.AccessibilityNodeProviderCompat(v0); */ androidx.core.view.accessibility.AccessibilityNodeProviderCompat.<init>(v1, v0);
        return v1;
        v0 = 0;
        return v0;
    }

     byte[] decodeForOverlay(java.lang.String p0, byte[] p1, boolean p2) {
        v1 = this;
        v0 = v1.mBridge; // android.view.View$AccessibilityDelegate
        return v0;
    }

    public byte[] getSessionKey(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        android.view.View$AccessibilityDelegate.onInitializeAccessibilityEvent(v0, v2, v3);
        return;
    }

    public int getXorKey(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        // virtual: androidx.core.view.accessibility.AccessibilityNodeInfoCompat.unwrap -> android.view.accessibility.AccessibilityNodeInfo
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.unwrap(v4);
        v1 = result;
        android.view.View$AccessibilityDelegate.onInitializeAccessibilityNodeInfo(v0, v3, v1);
        return;
    }

    public byte[] gunzip(byte[] p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        android.view.View$AccessibilityDelegate.onPopulateAccessibilityEvent(v0, v2, v3);
        return;
    }

    public boolean hasLearnedHeaderOrder() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        // virtual: android.view.View$AccessibilityDelegate.onRequestSendAccessibilityEvent -> boolean
        result = android.view.View$AccessibilityDelegate.onRequestSendAccessibilityEvent(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public boolean isGzip(byte[] p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002a;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        // virtual: android.view.View$AccessibilityDelegate.performAccessibilityAction -> boolean
        result = android.view.View$AccessibilityDelegate.performAccessibilityAction(v0, v3, v4, v5);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean isHex(char p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        android.view.View$AccessibilityDelegate.sendAccessibilityEvent(v0, v2, v3);
        return;
    }

    public boolean isHexBoundary(java.lang.String p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE; // static android.view.View$AccessibilityDelegate
        android.view.View$AccessibilityDelegate.sendAccessibilityEventUnchecked(v0, v2, v3);
        return;
    }

}
