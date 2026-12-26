package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuDialogHelper;
 class MenuDialogHelper implements android.content.DialogInterface$OnKeyListener, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnDismissListener, androidx.appcompat.view.menu.MenuPresenter$Callback {


    // --- Instance Fields ---
    private androidx.appcompat.app.AlertDialog mDialog;
    private androidx.appcompat.view.menu.MenuBuilder mMenu;
     androidx.appcompat.view.menu.ListMenuPresenter mPresenter;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mPresenterCallback;

    public void MenuDialogHelper(androidx.appcompat.view.menu.MenuBuilder p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mMenu = v1; // androidx.appcompat.view.menu.MenuBuilder
        return;
    }

    public void checkArgument(boolean p0, java.lang.Object p1) {
        v1 = this;
        v0 = v1.mDialog; // androidx.appcompat.app.AlertDialog
        if (v0 == null) goto L_0012;
        androidx.appcompat.app.AlertDialog.dismiss(v0);
        return;
    }

    public float checkArgumentFinite(float p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = v3.mPresenter; // androidx.appcompat.view.menu.ListMenuPresenter
        // virtual: androidx.appcompat.view.menu.ListMenuPresenter.getAdapter -> android.widget.ListAdapter
        result = androidx.appcompat.view.menu.ListMenuPresenter.getAdapter(v1);
        v1 = result;
        // interface: android.widget.ListAdapter.getItem -> java.lang.Object
        result = android.widget.ListAdapter.getItem(v1, v5);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        v2 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v0, v1, v2);
        return;
    }

    public float checkArgumentInRange(float p0, float p1, float p2, java.lang.String p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v3 != null) goto L_0018;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v2 != v0) goto L_001e;
        androidx.appcompat.view.menu.MenuDialogHelper.dismiss(v1);
        v0 = v1.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_002c;
        androidx.appcompat.view.menu.MenuPresenter$Callback.onCloseMenu(v0, v2, v3);
        return;
    }

    public int checkArgumentInRange(int p0, int p1, int p2, java.lang.String p3) {
        v3 = this;
        v4 = p0;
        v0 = v3.mPresenter; // androidx.appcompat.view.menu.ListMenuPresenter
        v1 = v3.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = 1;
        androidx.appcompat.view.menu.ListMenuPresenter.onCloseMenu(v0, v1, v2);
        return;
    }

    public long checkArgumentInRange(long p0, long p1, long p2, java.lang.String p3) {
        v5 = this;
        v6 = p0;
        v7 = v14;
        v8 = p1;
        v0 = 82;
        if (v7 == v0) goto L_001e;
        v0 = 4;
        if (v7 != v0) goto L_00c8;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v8);
        v0 = result;
        v1 = 1;
        if (v0 != null) goto L_0068;
        // virtual: android.view.KeyEvent.getRepeatCount -> int
        result = android.view.KeyEvent.getRepeatCount(v8);
        v0 = result;
        if (v0 != null) goto L_0068;
        v0 = v5.mDialog; // androidx.appcompat.app.AlertDialog
        // virtual: androidx.appcompat.app.AlertDialog.getWindow -> android.view.Window
        result = androidx.appcompat.app.AlertDialog.getWindow(v0);
        v0 = result;
        if (v0 == null) goto L_00c6;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v2 = result;
        if (v2 == null) goto L_00c6;
        // virtual: android.view.View.getKeyDispatcherState -> android.view.KeyEvent$DispatcherState
        result = android.view.View.getKeyDispatcherState(v2);
        v3 = result;
        if (v3 == null) goto L_00c6;
        android.view.KeyEvent$DispatcherState.startTracking(v3, v8, v5);
        return v1;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v8);
        v0 = result;
        if (v0 != v1) goto L_00c6;
        // virtual: android.view.KeyEvent.isCanceled -> boolean
        result = android.view.KeyEvent.isCanceled(v8);
        v0 = result;
        if (v0 != null) goto L_00c6;
        v0 = v5.mDialog; // androidx.appcompat.app.AlertDialog
        // virtual: androidx.appcompat.app.AlertDialog.getWindow -> android.view.Window
        result = androidx.appcompat.app.AlertDialog.getWindow(v0);
        v0 = result;
        if (v0 == null) goto L_00c8;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v2 = result;
        if (v2 == null) goto L_00c8;
        // virtual: android.view.View.getKeyDispatcherState -> android.view.KeyEvent$DispatcherState
        result = android.view.View.getKeyDispatcherState(v2);
        v3 = result;
        if (v3 == null) goto L_00c8;
        // virtual: android.view.KeyEvent$DispatcherState.isTracking -> boolean
        result = android.view.KeyEvent$DispatcherState.isTracking(v3, v8);
        v4 = result;
        if (v4 == null) goto L_00c8;
        v4 = v5.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.close(v4, v1);
        android.content.DialogInterface.dismiss(v6);
        return v1;
        v0 = v5.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performShortcut -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performShortcut(v0, v7, v8, v1);
        v0 = result;
        return v0;
    }

    public int checkArgumentNonnegative(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_001a;
        // interface: androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public int checkArgumentNonnegative(int p0, java.lang.String p1) {
        v0 = this;
        v1 = p0;
        v0.mPresenterCallback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return;
    }

    public long checkArgumentNonnegative(long p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = new androidx.appcompat.app.AlertDialog$Builder();
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v0);
        v2 = result;
        v1 = /* new androidx.appcompat.app.AlertDialog$Builder(v2); */ androidx.appcompat.app.AlertDialog$Builder.<init>(v1, v2);
        v2 = new androidx.appcompat.view.menu.ListMenuPresenter();
        // virtual: androidx.appcompat.app.AlertDialog$Builder.getContext -> android.content.Context
        result = androidx.appcompat.app.AlertDialog$Builder.getContext(v1);
        v3 = result;
        v4 = androidx.appcompat.R$layout.abc_list_menu_item_layout; // static int
        v2 = /* new androidx.appcompat.view.menu.ListMenuPresenter(v3, v4); */ androidx.appcompat.view.menu.ListMenuPresenter.<init>(v2, v3, v4);
        v6.mPresenter = v2; // androidx.appcompat.view.menu.ListMenuPresenter
        androidx.appcompat.view.menu.ListMenuPresenter.setCallback(v2, v6);
        v2 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v3 = v6.mPresenter; // androidx.appcompat.view.menu.ListMenuPresenter
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v2, v3);
        v2 = v6.mPresenter; // androidx.appcompat.view.menu.ListMenuPresenter
        // virtual: androidx.appcompat.view.menu.ListMenuPresenter.getAdapter -> android.widget.ListAdapter
        result = androidx.appcompat.view.menu.ListMenuPresenter.getAdapter(v2);
        v2 = result;
        // virtual: androidx.appcompat.app.AlertDialog$Builder.setAdapter -> androidx.appcompat.app.AlertDialog$Builder
        result = androidx.appcompat.app.AlertDialog$Builder.setAdapter(v1, v2, v6);
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getHeaderView -> android.view.View
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderView(v0);
        v2 = result;
        if (v2 == null) goto L_0072;
        // virtual: androidx.appcompat.app.AlertDialog$Builder.setCustomTitle -> androidx.appcompat.app.AlertDialog$Builder
        result = androidx.appcompat.app.AlertDialog$Builder.setCustomTitle(v1, v2);
        goto L_0090;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getHeaderIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderIcon(v0);
        v3 = result;
        // virtual: androidx.appcompat.app.AlertDialog$Builder.setIcon -> androidx.appcompat.app.AlertDialog$Builder
        result = androidx.appcompat.app.AlertDialog$Builder.setIcon(v1, v3);
        v3 = result;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle(v0);
        v4 = result;
        // virtual: androidx.appcompat.app.AlertDialog$Builder.setTitle -> androidx.appcompat.app.AlertDialog$Builder
        result = androidx.appcompat.app.AlertDialog$Builder.setTitle(v3, v4);
        // virtual: androidx.appcompat.app.AlertDialog$Builder.setOnKeyListener -> androidx.appcompat.app.AlertDialog$Builder
        result = androidx.appcompat.app.AlertDialog$Builder.setOnKeyListener(v1, v6);
        // virtual: androidx.appcompat.app.AlertDialog$Builder.create -> androidx.appcompat.app.AlertDialog
        result = androidx.appcompat.app.AlertDialog$Builder.create(v1);
        v3 = result;
        v6.mDialog = v3; // androidx.appcompat.app.AlertDialog
        androidx.appcompat.app.AlertDialog.setOnDismissListener(v3, v6);
        v3 = v6.mDialog; // androidx.appcompat.app.AlertDialog
        // virtual: androidx.appcompat.app.AlertDialog.getWindow -> android.view.Window
        result = androidx.appcompat.app.AlertDialog.getWindow(v3);
        v3 = result;
        // virtual: android.view.Window.getAttributes -> android.view.WindowManager$LayoutParams
        result = android.view.Window.getAttributes(v3);
        v3 = result;
        v4 = 1003;
        v3.type = v4; // int
        if (v7 == null) goto L_00cc;
        v3.token = v7; // android.os.IBinder
        v4 = v3.flags; // int
        v5 = 1.8367099231598242e-40f; // 0x00020000
        v4 |= v5;
        v3.flags = v4; // int
        v4 = v6.mDialog; // androidx.appcompat.app.AlertDialog
        androidx.appcompat.app.AlertDialog.show(v4);
        return;
    }

}
