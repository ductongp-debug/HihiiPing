package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/PopupMenuCompat;
public final class PopupMenuCompat {


    private void PopupMenuCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.view.View$OnTouchListener getDragToOpenListener(java.lang.Object p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0020;
        v0 = v2;
        v0 = (android.widget.PopupMenu) v0;
        // virtual: android.widget.PopupMenu.getDragToOpenListener -> android.view.View$OnTouchListener
        result = android.widget.PopupMenu.getDragToOpenListener(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

}
