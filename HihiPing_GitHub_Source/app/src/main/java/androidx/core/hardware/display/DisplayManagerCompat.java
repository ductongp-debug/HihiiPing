package androidx.core.hardware.display;

// Decompiled from: Landroidx/core/hardware/display/DisplayManagerCompat;
public final class DisplayManagerCompat {

    // --- Static Fields ---
    public static java.lang.String DISPLAY_CATEGORY_PRESENTATION;
    private static final java.util.WeakHashMap sInstances;

    // --- Instance Fields ---
    private final android.content.Context mContext;

    static {
        v0 = "android.hardware.display.category.PRESENTATION";
        androidx.core.hardware.display.DisplayManagerCompat.DISPLAY_CATEGORY_PRESENTATION = v0; // static java.lang.String
        v0 = new java.util.WeakHashMap();
        v0 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v0);
        androidx.core.hardware.display.DisplayManagerCompat.sInstances = v0; // static java.util.WeakHashMap
        return;
    }

    private void DisplayManagerCompat(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mContext = v1; // android.content.Context
        return;
    }

    public static androidx.core.hardware.display.DisplayManagerCompat getInstance(android.content.Context p0) {
        v3 = p0;
        v0 = androidx.core.hardware.display.DisplayManagerCompat.sInstances; // static java.util.WeakHashMap
        synchronized (v0) {
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v3);
        v1 = result;
        v1 = (androidx.core.hardware.display.DisplayManagerCompat) v0;
        if (v1 != null) goto L_002c;
        v2 = new androidx.core.hardware.display.DisplayManagerCompat();
        v2 = /* new androidx.core.hardware.display.DisplayManagerCompat(v3); */ androidx.core.hardware.display.DisplayManagerCompat.<init>(v2, v3);
        v1 = v2;
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v0, v3, v1);
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void draw(android.graphics.Canvas p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0034;
        v0 = v2.mContext; // android.content.Context
        v1 = "display";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.hardware.display.DisplayManager) v0;
        // virtual: android.hardware.display.DisplayManager.getDisplay -> android.view.Display
        result = android.hardware.display.DisplayManager.getDisplay(v0, v3);
        v0 = result;
        return v0;
        v0 = v2.mContext; // android.content.Context
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        // interface: android.view.WindowManager.getDefaultDisplay -> android.view.Display
        result = android.view.WindowManager.getDefaultDisplay(v0);
        v0 = result;
        // virtual: android.view.Display.getDisplayId -> int
        result = android.view.Display.getDisplayId(v0);
        v1 = result;
        if (v1 != v3) goto L_0060;
        return v0;
        v1 = 0;
        return v1;
    }

    public android.graphics.Rect getBounds() {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0030;
        v0 = v3.mContext; // android.content.Context
        v1 = "display";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.hardware.display.DisplayManager) v0;
        // virtual: android.hardware.display.DisplayManager.getDisplays -> android.view.Display[]
        result = android.hardware.display.DisplayManager.getDisplays(v0);
        v0 = result;
        return v0;
        v0 = v3.mContext; // android.content.Context
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        // interface: android.view.WindowManager.getDefaultDisplay -> android.view.Display
        result = android.view.WindowManager.getDefaultDisplay(v0);
        v0 = result;
        v1 = 1;
        v1 = new android.view.Display[v1];
        v2 = 0;
        v0[v1] = v0;
        return v1;
    }

    public void getCoordinatesOfCorner(int p0, int p1, int p2, android.graphics.PointF p3) {
        v3 = this;
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0034;
        v0 = v3.mContext; // android.content.Context
        v1 = "display";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.hardware.display.DisplayManager) v0;
        // virtual: android.hardware.display.DisplayManager.getDisplays -> android.view.Display[]
        result = android.hardware.display.DisplayManager.getDisplays(v0, v4);
        v0 = result;
        return v0;
        v0 = 0;
        if (v4 != null) goto L_0040;
        v0 = new android.view.Display[v0];
        return v0;
        v1 = v3.mContext; // android.content.Context
        v2 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v1, v2);
        v1 = result;
        v1 = (android.view.WindowManager) v0;
        // interface: android.view.WindowManager.getDefaultDisplay -> android.view.Display
        result = android.view.WindowManager.getDefaultDisplay(v1);
        v1 = result;
        v2 = 1;
        v2 = new android.view.Display[v2];
        v0[v2] = v1;
        return v2;
    }

}
