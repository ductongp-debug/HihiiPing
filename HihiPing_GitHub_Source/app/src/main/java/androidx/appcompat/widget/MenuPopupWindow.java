package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/MenuPopupWindow;
public class MenuPopupWindow extends androidx.appcompat.widget.ListPopupWindow implements androidx.appcompat.widget.MenuItemHoverListener {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sSetTouchModalMethod;

    // --- Instance Fields ---
    private androidx.appcompat.widget.MenuItemHoverListener mHoverListener;

    static {
        v0 = "MenuPopupWindow";
        androidx.appcompat.widget.MenuPopupWindow.TAG = v0; // static java.lang.String
        v0 = android.widget.PopupWindow.class;
        v1 = "setTouchModal";
        v2 = 1;
        v2 = new java.lang.Class[v2];
        v3 = 0;
        v4 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v2] = v4;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v2);
        v0 = result;
        androidx.appcompat.widget.MenuPopupWindow.sSetTouchModalMethod = v0; // static java.lang.reflect.Method
        goto L_0046;
        v0 = exception;
        v1 = "MenuPopupWindow";
        v2 = "Could not find method setTouchModal() on PopupWindow. Oh well.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
    }

    public void MenuPopupWindow(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = /* new androidx.appcompat.widget.ListPopupWindow(v1, v2, v3, v4); */ androidx.appcompat.widget.ListPopupWindow.<init>(v0, v1, v2, v3, v4);
        return;
    }

     float getMoveThreshold(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView();
        v0 = /* new androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView(v2, v3); */ androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView.<init>(v0, v2, v3);
        androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView.setHoverListener(v0, v1);
        return v0;
    }

    public int interpolateOutOfBoundsScroll(androidx.recyclerview.widget.RecyclerView p0, int p1, int p2, int p3, long p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mHoverListener; // androidx.appcompat.widget.MenuItemHoverListener
        if (v0 == null) goto L_001a;
        androidx.appcompat.widget.MenuItemHoverListener.onItemHoverEnter(v0, v2, v3);
        return;
    }

    public boolean isItemViewSwipeEnabled() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mHoverListener; // androidx.appcompat.widget.MenuItemHoverListener
        if (v0 == null) goto L_001a;
        androidx.appcompat.widget.MenuItemHoverListener.onItemHoverExit(v0, v2, v3);
        return;
    }

    public void onDraw(android.graphics.Canvas p0, androidx.recyclerview.widget.RecyclerView p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2, java.util.List p3, int p4, float p5, float p6) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0024;
        v0 = v2.mPopup; // android.widget.PopupWindow
        v1 = v3;
        v1 = (android.transition.Transition) v0;
        android.widget.PopupWindow.setEnterTransition(v0, v1);
        return;
    }

    public boolean onMove(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0024;
        v0 = v2.mPopup; // android.widget.PopupWindow
        v1 = v3;
        v1 = (android.transition.Transition) v0;
        android.widget.PopupWindow.setExitTransition(v0, v1);
        return;
    }

    public void onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        v0 = this;
        v1 = p0;
        v0.mHoverListener = v1; // androidx.appcompat.widget.MenuItemHoverListener
        return;
    }

    public void MenuPopupWindow(androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation p0) {
        v5 = this;
        v6 = p0;
        v0 = androidx.appcompat.widget.MenuPopupWindow.sSetTouchModalMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0044;
        v1 = v5.mPopup; // android.widget.PopupWindow
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v6);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v1, v2);
        goto L_0044;
        v0 = exception;
        v1 = "MenuPopupWindow";
        v2 = "Could not invoke setTouchModal() on PopupWindow. Oh well.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
    }

}
