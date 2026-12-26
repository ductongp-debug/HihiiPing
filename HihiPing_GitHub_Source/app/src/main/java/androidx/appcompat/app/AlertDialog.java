package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AlertDialog;
public class AlertDialog extends androidx.appcompat.app.AppCompatDialog implements android.content.DialogInterface {

    // --- Static Fields ---
    static final int LAYOUT_HINT_NONE;
    static final int LAYOUT_HINT_SIDE;

    // --- Instance Fields ---
    final androidx.appcompat.app.AlertController mAlert;

    protected void AlertDialog(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.app.AlertDialog(v2, v0); */ androidx.appcompat.app.AlertDialog.<init>(v1, v2, v0);
        return;
    }

    protected void AlertDialog(android.content.Context p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // static: androidx.appcompat.app.AlertDialog.resolveDialogTheme -> int
        result = androidx.appcompat.app.AlertDialog.resolveDialogTheme(v4, v5);
        v0 = result;
        v3 = /* new androidx.appcompat.app.AppCompatDialog(v4, v0); */ androidx.appcompat.app.AppCompatDialog.<init>(v3, v4, v0);
        v0 = new androidx.appcompat.app.AlertController();
        // virtual: androidx.appcompat.app.AlertDialog.getContext -> android.content.Context
        result = androidx.appcompat.app.AlertDialog.getContext(v3);
        v1 = result;
        // virtual: androidx.appcompat.app.AlertDialog.getWindow -> android.view.Window
        result = androidx.appcompat.app.AlertDialog.getWindow(v3);
        v2 = result;
        v0 = /* new androidx.appcompat.app.AlertController(v1, v3, v2); */ androidx.appcompat.app.AlertController.<init>(v0, v1, v3, v2);
        v3.mAlert = v0; // androidx.appcompat.app.AlertController
        return;
    }

    protected void AlertDialog(android.content.Context p0, boolean p1, android.content.DialogInterface$OnCancelListener p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 0;
        v1 = /* new androidx.appcompat.app.AlertDialog(v2, v0); */ androidx.appcompat.app.AlertDialog.<init>(v1, v2, v0);
        androidx.appcompat.app.AlertDialog.setCancelable(v1, v3);
        androidx.appcompat.app.AlertDialog.setOnCancelListener(v1, v4);
        return;
    }

    static int resolveDialogTheme(android.content.Context p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = v5 >>> 24;
        v0 = v0 & 255;
        v1 = 1;
        if (v0 < v1) goto L_0018;
        return v5;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v4);
        v2 = result;
        v3 = androidx.appcompat.R$attr.alertDialogTheme; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v2, v3, v0, v1);
        v1 = v0.resourceId; // int
        return v1;
    }

    public void addSystemView(android.view.View p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        // virtual: androidx.appcompat.app.AlertController.getButton -> android.widget.Button
        result = androidx.appcompat.app.AlertController.getButton(v0, v2);
        v0 = result;
        return v0;
    }

    public void addView(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        // virtual: androidx.appcompat.app.AlertController.getListView -> android.widget.ListView
        result = androidx.appcompat.app.AlertController.getListView(v0);
        v0 = result;
        return v0;
    }

    protected void addView(android.view.View p0, android.view.ViewGroup$LayoutParams p1) {
        v0 = 1264;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    public boolean canShowOverflowMenu() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        // virtual: androidx.appcompat.app.AlertController.onKeyDown -> boolean
        result = androidx.appcompat.app.AlertController.onKeyDown(v0, v2, v3);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        return v0;
        // super: androidx.appcompat.app.AppCompatDialog.onKeyDown -> boolean
        result = androidx.appcompat.app.AppCompatDialog.onKeyDown(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public boolean checkLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        // virtual: androidx.appcompat.app.AlertController.onKeyUp -> boolean
        result = androidx.appcompat.app.AlertController.onKeyUp(v0, v2, v3);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        return v0;
        // super: androidx.appcompat.app.AppCompatDialog.onKeyUp -> boolean
        result = androidx.appcompat.app.AppCompatDialog.onKeyUp(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void dismissPopupMenus() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v6.mAlert; // androidx.appcompat.app.AlertController
        v4 = 0;
        v5 = 0;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        androidx.appcompat.app.AlertController.setButton(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void ensureCollapseButtonView() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v0 = v6.mAlert; // androidx.appcompat.app.AlertController
        v4 = 0;
        v1 = v7;
        v2 = v8;
        v3 = v10;
        v5 = v9;
        androidx.appcompat.app.AlertController.setButton(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void ensureContentInsets() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v6.mAlert; // androidx.appcompat.app.AlertController
        v3 = 0;
        v5 = 0;
        v1 = v7;
        v2 = v8;
        v4 = v9;
        androidx.appcompat.app.AlertController.setButton(v0, v1, v2, v3, v4, v5);
        return;
    }

     void ensureLogoView() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setButtonPanelLayoutHint(v0, v2);
        return;
    }

    public void ensureNavButtonView() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setCustomTitle(v0, v2);
        return;
    }

    public android.view.ViewGroup$LayoutParams generateDefaultLayoutParams() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setIcon(v0, v2);
        return;
    }

    public androidx.appcompat.widget.Toolbar$LayoutParams generateDefaultLayoutParams() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setIcon(v0, v2);
        return;
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.util.AttributeSet p0) {
        v3 = this;
        v4 = p0;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: androidx.appcompat.app.AlertDialog.getContext -> android.content.Context
        result = androidx.appcompat.app.AlertDialog.getContext(v3);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        v2 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v4, v0, v2);
        v1 = v3.mAlert; // androidx.appcompat.app.AlertController
        v2 = v0.resourceId; // int
        androidx.appcompat.app.AlertController.setIcon(v1, v2);
        return;
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setMessage(v0, v2);
        return;
    }

    public int getChildCount() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.app.AppCompatDialog.setTitle(v1, v2);
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setTitle(v0, v2);
        return;
    }

    public int getChildHorizontalGravity(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mAlert; // androidx.appcompat.app.AlertController
        androidx.appcompat.app.AlertController.setView(v0, v2);
        return;
    }

    public int getChildMeasureSpec(int p0, int p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = v19;
        v11 = v20;
        v0 = v6.mAlert; // androidx.appcompat.app.AlertController
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        androidx.appcompat.app.AlertController.setView(v0, v1, v2, v3, v4, v5);
        return;
    }

}
