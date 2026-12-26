package androidx.core.view;

// Decompiled from: Landroidx/core/view/WindowCompat;
public final class WindowCompat {

    // --- Static Fields ---
    public static final int FEATURE_ACTION_BAR;
    public static final int FEATURE_ACTION_BAR_OVERLAY;
    public static final int FEATURE_ACTION_MODE_OVERLAY;

    private void WindowCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.view.View requireViewById(android.view.Window p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        // virtual: android.view.Window.requireViewById -> android.view.View
        result = android.view.Window.requireViewById(v3, v4);
        v0 = result;
        return v0;
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v3, v4);
        v0 = result;
        if (v0 == null) goto L_002c;
        return v0;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "ID does not reference a View inside this Window";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

}
