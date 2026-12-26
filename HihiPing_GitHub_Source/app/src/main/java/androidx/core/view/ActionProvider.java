package androidx.core.view;

// Decompiled from: Landroidx/core/view/ActionProvider;
public abstract class ActionProvider {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final android.content.Context mContext;
    private androidx.core.view.ActionProvider$SubUiVisibilityListener mSubUiVisibilityListener;
    private androidx.core.view.ActionProvider$VisibilityListener mVisibilityListener;

    static {
        v0 = "ActionProvider(support)";
        androidx.core.view.ActionProvider.TAG = v0; // static java.lang.String
        return;
    }

    public void ActionProvider(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mContext = v1; // android.content.Context
        return;
    }

    public void ActionProvider() {
        v1 = this;
        v0 = v1.mContext; // android.content.Context
        return v0;
    }

    public int addressSum(java.lang.String p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public int checksum(byte[] p0, int p1, int p2, long p3) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public abstract int pseudoHeaderSum(java.lang.String p0, java.lang.String p1, int p2, int p3);

    public java.lang.String readIpv4(byte[] p0, int p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.view.ActionProvider.onCreateActionView -> android.view.View
        result = androidx.core.view.ActionProvider.onCreateActionView(v1);
        v0 = result;
        return v0;
    }

    public long readUnsignedInt(byte[] p0, int p1) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public int readUnsignedShort(byte[] p0, int p1) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void writeInt(byte[] p0, int p1, long p2) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void writeIpv4(byte[] p0, int p1, java.lang.String p2) {
        v2 = this;
        v0 = v2.mVisibilityListener; // androidx.core.view.ActionProvider$VisibilityListener
        if (v0 == null) goto L_002a;
        // virtual: androidx.core.view.ActionProvider.overridesItemVisibility -> boolean
        result = androidx.core.view.ActionProvider.overridesItemVisibility(v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v2.mVisibilityListener; // androidx.core.view.ActionProvider$VisibilityListener
        // virtual: androidx.core.view.ActionProvider.isVisible -> boolean
        result = androidx.core.view.ActionProvider.isVisible(v2);
        v1 = result;
        androidx.core.view.ActionProvider$VisibilityListener.onActionProviderVisibilityChanged(v0, v1);
        return;
    }

    public void writeShort(byte[] p0, int p1, int p2) {
        v1 = this;
        v0 = 0;
        v1.mVisibilityListener = v0; // androidx.core.view.ActionProvider$VisibilityListener
        v1.mSubUiVisibilityListener = v0; // androidx.core.view.ActionProvider$SubUiVisibilityListener
        return;
    }

    public void ActionProvider(com.hihidev.dev.LogStore p0) {
        v0 = this;
        v1 = p0;
        v0.mSubUiVisibilityListener = v1; // androidx.core.view.ActionProvider$SubUiVisibilityListener
        return;
    }

    public java.lang.Object initialValue() {
        v2 = this;
        v3 = v8;
        v0 = v2.mVisibilityListener; // androidx.core.view.ActionProvider$VisibilityListener
        if (v0 == null) goto L_0060;
        if (v3 == null) goto L_0060;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v1 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " instance while it is still in use somewhere else?";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "ActionProvider(support)";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        v2.mVisibilityListener = v3; // androidx.core.view.ActionProvider$VisibilityListener
        return;
    }

    public java.text.SimpleDateFormat initialValue() {
        v1 = this;
        v2 = v7;
        v0 = v1.mSubUiVisibilityListener; // androidx.core.view.ActionProvider$SubUiVisibilityListener
        if (v0 == null) goto L_0016;
        androidx.core.view.ActionProvider$SubUiVisibilityListener.onSubUiVisibilityChanged(v0, v2);
        return;
    }

}

// --- Inner/Anonymous class: ActionProvider$SubUiVisibilityListener ---
// Decompiled from: Landroidx/core/view/ActionProvider$SubUiVisibilityListener;
public interface ActionProvider$SubUiVisibilityListener {


    public abstract void onSubUiVisibilityChanged(boolean p0);

}
