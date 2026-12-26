package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/ListPopupWindowCompat;
public final class ListPopupWindowCompat {


    private void ListPopupWindowCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.view.View$OnTouchListener createDragToOpenListener(android.widget.ListPopupWindow p0, android.view.View p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        // virtual: android.widget.ListPopupWindow.createDragToOpenListener -> android.view.View$OnTouchListener
        result = android.widget.ListPopupWindow.createDragToOpenListener(v2, v3);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.view.View$OnTouchListener createDragToOpenListener(java.lang.Object p0, android.view.View p1) {
        v1 = p0;
        v2 = p1;
        v0 = v1;
        v0 = (android.widget.ListPopupWindow) v0;
        // static: androidx.core.widget.ListPopupWindowCompat.createDragToOpenListener -> android.view.View$OnTouchListener
        result = androidx.core.widget.ListPopupWindowCompat.createDragToOpenListener(v0, v2);
        v0 = result;
        return v0;
    }

}
