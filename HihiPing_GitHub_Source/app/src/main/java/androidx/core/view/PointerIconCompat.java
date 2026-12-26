package androidx.core.view;

// Decompiled from: Landroidx/core/view/PointerIconCompat;
public final class PointerIconCompat {

    // --- Static Fields ---
    public static final int TYPE_ALIAS;
    public static final int TYPE_ALL_SCROLL;
    public static final int TYPE_ARROW;
    public static final int TYPE_CELL;
    public static final int TYPE_CONTEXT_MENU;
    public static final int TYPE_COPY;
    public static final int TYPE_CROSSHAIR;
    public static final int TYPE_DEFAULT;
    public static final int TYPE_GRAB;
    public static final int TYPE_GRABBING;
    public static final int TYPE_HAND;
    public static final int TYPE_HELP;
    public static final int TYPE_HORIZONTAL_DOUBLE_ARROW;
    public static final int TYPE_NO_DROP;
    public static final int TYPE_NULL;
    public static final int TYPE_TEXT;
    public static final int TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW;
    public static final int TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW;
    public static final int TYPE_VERTICAL_DOUBLE_ARROW;
    public static final int TYPE_VERTICAL_TEXT;
    public static final int TYPE_WAIT;
    public static final int TYPE_ZOOM_IN;
    public static final int TYPE_ZOOM_OUT;

    // --- Instance Fields ---
    private java.lang.Object mPointerIcon;

    private void PointerIconCompat(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mPointerIcon = v1; // java.lang.Object
        return;
    }

    public static androidx.core.view.PointerIconCompat create(android.graphics.Bitmap p0, float p1, float p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002c;
        v0 = new androidx.core.view.PointerIconCompat();
        // static: android.view.PointerIcon.create -> android.view.PointerIcon
        result = android.view.PointerIcon.create(v2, v3, v4);
        v1 = result;
        v0 = /* new androidx.core.view.PointerIconCompat(v1); */ androidx.core.view.PointerIconCompat.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.view.PointerIconCompat();
        v1 = 0;
        v0 = /* new androidx.core.view.PointerIconCompat(v1); */ androidx.core.view.PointerIconCompat.<init>(v0, v1);
        return v0;
    }

    public static androidx.core.view.PointerIconCompat getSystemIcon(android.content.Context p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0028;
        v0 = new androidx.core.view.PointerIconCompat();
        // static: android.view.PointerIcon.getSystemIcon -> android.view.PointerIcon
        result = android.view.PointerIcon.getSystemIcon(v2, v3);
        v1 = result;
        v0 = /* new androidx.core.view.PointerIconCompat(v1); */ androidx.core.view.PointerIconCompat.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.view.PointerIconCompat();
        v1 = 0;
        v0 = /* new androidx.core.view.PointerIconCompat(v1); */ androidx.core.view.PointerIconCompat.<init>(v0, v1);
        return v0;
    }

    public static androidx.core.view.PointerIconCompat load(android.content.res.Resources p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0028;
        v0 = new androidx.core.view.PointerIconCompat();
        // static: android.view.PointerIcon.load -> android.view.PointerIcon
        result = android.view.PointerIcon.load(v2, v3);
        v1 = result;
        v0 = /* new androidx.core.view.PointerIconCompat(v1); */ androidx.core.view.PointerIconCompat.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.view.PointerIconCompat();
        v1 = 0;
        v0 = /* new androidx.core.view.PointerIconCompat(v1); */ androidx.core.view.PointerIconCompat.<init>(v0, v1);
        return v0;
    }

    public void PointerIconCompat(com.hihidev.dev.MainActivity p0, android.widget.TextView p1, int p2) {
        v1 = this;
        v0 = v1.mPointerIcon; // java.lang.Object
        return v0;
    }

}
