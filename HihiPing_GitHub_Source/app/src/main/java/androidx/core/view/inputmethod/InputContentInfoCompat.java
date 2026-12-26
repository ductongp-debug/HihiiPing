package androidx.core.view.inputmethod;

// Decompiled from: Landroidx/core/view/inputmethod/InputContentInfoCompat;
public final class InputContentInfoCompat {


    // --- Instance Fields ---
    private final androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl mImpl;

    public void InputContentInfoCompat(android.net.Uri p0, android.content.ClipDescription p1, android.net.Uri p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        if (v0 < v1) goto L_0032;
        v0 = new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl();
        v0 = /* new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl(v3, v4, v5); */ androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl.<init>(v0, v3, v4, v5);
        v2.mImpl = v0; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        goto L_0040;
        v0 = new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatBaseImpl();
        v0 = /* new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatBaseImpl(v3, v4, v5); */ androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatBaseImpl.<init>(v0, v3, v4, v5);
        v2.mImpl = v0; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        return;
    }

    private void InputContentInfoCompat(androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mImpl = v1; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        return;
    }

    public static androidx.core.view.inputmethod.InputContentInfoCompat wrap(java.lang.Object p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 25;
        if (v1 >= v2) goto L_001a;
        return v0;
        v0 = new androidx.core.view.inputmethod.InputContentInfoCompat();
        v1 = new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl();
        v1 = /* new androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl(v3); */ androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatApi25Impl.<init>(v1, v3);
        v0 = /* new androidx.core.view.inputmethod.InputContentInfoCompat(v1); */ androidx.core.view.inputmethod.InputContentInfoCompat.<init>(v0, v1);
        return v0;
    }

    public java.lang.String getQuery() {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        // interface: androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getContentUri -> android.net.Uri
        result = androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getContentUri(v0);
        v0 = result;
        return v0;
    }

    public java.lang.String encode(java.lang.String p0, java.lang.String p1) {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        // interface: androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getDescription -> android.content.ClipDescription
        result = androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getDescription(v0);
        v0 = result;
        return v0;
    }

    public java.nio.ByteBuffer allocate(int p0) {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        // interface: androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getLinkUri -> android.net.Uri
        result = androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getLinkUri(v0);
        v0 = result;
        return v0;
    }

    public java.nio.ByteBuffer allocateDirect(int p0) {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.releasePermission(v0);
        return;
    }

    public java.nio.Buffer clear() {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.requestPermission(v0);
        return;
    }

    public java.nio.Buffer flip() {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
        // interface: androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getInputContentInfo -> java.lang.Object
        result = androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl.getInputContentInfo(v0);
        v0 = result;
        return v0;
    }

}
