package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/PopupMenu;
public class PopupMenu {


    // --- Instance Fields ---
    private final android.view.View mAnchor;
    private final android.content.Context mContext;
    private android.view.View$OnTouchListener mDragListener;
    private final androidx.appcompat.view.menu.MenuBuilder mMenu;
     androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener mMenuItemClickListener;
     androidx.appcompat.widget.PopupMenu$OnDismissListener mOnDismissListener;
    final androidx.appcompat.view.menu.MenuPopupHelper mPopup;

    public void PopupMenu(android.content.Context p0, android.view.View p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.PopupMenu(v2, v3, v0); */ androidx.appcompat.widget.PopupMenu.<init>(v1, v2, v3, v0);
        return;
    }

    public void PopupMenu(android.content.Context p0, android.view.View p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v4 = androidx.appcompat.R$attr.popupMenuStyle; // static int
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        androidx.appcompat.widget.PopupMenu.<init>(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void PopupMenu(android.content.Context p0, android.view.View p1, int p2, int p3, int p4) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v8 = /* new java.lang.Object(); */ java.lang.Object.<init>(v8);
        v8.mContext = v9; // android.content.Context
        v8.mAnchor = v10; // android.view.View
        v2 = new androidx.appcompat.view.menu.MenuBuilder();
        v2 = /* new androidx.appcompat.view.menu.MenuBuilder(v9); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v2, v9);
        v8.mMenu = v2; // androidx.appcompat.view.menu.MenuBuilder
        v0 = new androidx.appcompat.widget.PopupMenu$1();
        v0 = /* new androidx.appcompat.widget.PopupMenu$1(v8); */ androidx.appcompat.widget.PopupMenu$1.<init>(v0, v8);
        androidx.appcompat.view.menu.MenuBuilder.setCallback(v2, v0);
        v7 = new androidx.appcompat.view.menu.MenuPopupHelper();
        v4 = 0;
        v0 = v7;
        v1 = v9;
        v3 = v10;
        v5 = v12;
        v6 = v13;
        androidx.appcompat.view.menu.MenuPopupHelper.<init>(v0, v1, v2, v3, v4, v5, v6);
        v8.mPopup = v7; // androidx.appcompat.view.menu.MenuPopupHelper
        androidx.appcompat.view.menu.MenuPopupHelper.setGravity(v7, v11);
        v0 = new androidx.appcompat.widget.PopupMenu$2();
        v0 = /* new androidx.appcompat.widget.PopupMenu$2(v8); */ androidx.appcompat.widget.PopupMenu$2.<init>(v0, v8);
        androidx.appcompat.view.menu.MenuPopupHelper.setOnDismissListener(v7, v0);
        return;
    }

    public void onSelected(android.view.View p0) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopupHelper
        androidx.appcompat.view.menu.MenuPopupHelper.dismiss(v0);
        return;
    }

    static {
        v2 = v6;
        v0 = v2.mDragListener; // android.view.View$OnTouchListener
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.widget.PopupMenu$3();
        v1 = v2.mAnchor; // android.view.View
        v0 = /* new androidx.appcompat.widget.PopupMenu$3(v2, v1); */ androidx.appcompat.widget.PopupMenu$3.<init>(v0, v2, v1);
        v2.mDragListener = v0; // android.view.View$OnTouchListener
        v0 = v2.mDragListener; // android.view.View$OnTouchListener
        return v0;
    }

    public void PopupMenu() {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopupHelper
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.getGravity -> int
        result = androidx.appcompat.view.menu.MenuPopupHelper.getGravity(v0);
        v0 = result;
        return v0;
    }

    public void clearView(android.view.View p0) {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public float findMaxElevation(androidx.recyclerview.widget.RecyclerView p0, android.view.View p1) {
        v2 = this;
        v0 = new androidx.appcompat.view.SupportMenuInflater();
        v1 = v2.mContext; // android.content.Context
        v0 = /* new androidx.appcompat.view.SupportMenuInflater(v1); */ androidx.appcompat.view.SupportMenuInflater.<init>(v0, v1);
        return v0;
    }

     void onDraw(android.graphics.Canvas p0, androidx.recyclerview.widget.RecyclerView p1, android.view.View p2, float p3, float p4, int p5, boolean p6) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopupHelper
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.isShowing -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.isShowing(v0);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopupHelper
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.MenuPopupHelper.getListView(v0);
        v0 = result;
        return v0;
    }

    public void onDrawOver(android.graphics.Canvas p0, androidx.recyclerview.widget.RecyclerView p1, android.view.View p2, float p3, float p4, int p5, boolean p6) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.appcompat.widget.PopupMenu.getMenuInflater -> android.view.MenuInflater
        result = androidx.appcompat.widget.PopupMenu.getMenuInflater(v2);
        v0 = result;
        v1 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        android.view.MenuInflater.inflate(v0, v3, v1);
        return;
    }

    public void onSelected(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopupHelper
        androidx.appcompat.view.menu.MenuPopupHelper.setGravity(v0, v2);
        return;
    }

    static {
        v0 = v5;
        v1 = v6;
        v0.mOnDismissListener = v1; // androidx.appcompat.widget.PopupMenu$OnDismissListener
        return;
    }

    public void PopupMenu() {
        v0 = this;
        v1 = v6;
        v0.mMenuItemClickListener = v1; // androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener
        return;
    }

    public boolean hasMore(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopupHelper
        androidx.appcompat.view.menu.MenuPopupHelper.show(v0);
        return;
    }

}
