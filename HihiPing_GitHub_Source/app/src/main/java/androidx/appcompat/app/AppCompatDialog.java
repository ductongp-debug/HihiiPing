package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AppCompatDialog;
public class AppCompatDialog extends android.app.Dialog implements androidx.appcompat.app.AppCompatCallback {


    // --- Instance Fields ---
    private androidx.appcompat.app.AppCompatDelegate mDelegate;
    private final androidx.core.view.KeyEventDispatcher$Component mKeyDispatcher;

    public void AppCompatDialog(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.app.AppCompatDialog(v2, v0); */ androidx.appcompat.app.AppCompatDialog.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatDialog(android.content.Context p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // static: androidx.appcompat.app.AppCompatDialog.getThemeResId -> int
        result = androidx.appcompat.app.AppCompatDialog.getThemeResId(v3, v4);
        v0 = result;
        v2 = /* new android.app.Dialog(v3, v0); */ android.app.Dialog.<init>(v2, v3, v0);
        v0 = new androidx.appcompat.app.AppCompatDialog$1();
        v0 = /* new androidx.appcompat.app.AppCompatDialog$1(v2); */ androidx.appcompat.app.AppCompatDialog$1.<init>(v0, v2);
        v2.mKeyDispatcher = v0; // androidx.core.view.KeyEventDispatcher$Component
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v2);
        v0 = result;
        v1 = 0;
        androidx.appcompat.app.AppCompatDelegate.onCreate(v0, v1);
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v2);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.applyDayNight -> boolean
        result = androidx.appcompat.app.AppCompatDelegate.applyDayNight(v0);
        return;
    }

    protected void AppCompatDialog(android.content.Context p0, boolean p1, android.content.DialogInterface$OnCancelListener p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.app.Dialog(v2, v3, v4); */ android.app.Dialog.<init>(v1, v2, v3, v4);
        v0 = new androidx.appcompat.app.AppCompatDialog$1();
        v0 = /* new androidx.appcompat.app.AppCompatDialog$1(v1); */ androidx.appcompat.app.AppCompatDialog$1.<init>(v0, v1);
        v1.mKeyDispatcher = v0; // androidx.core.view.KeyEventDispatcher$Component
        return;
    }

    private static int getThemeResId(android.content.Context p0, int p1) {
        v4 = p0;
        v5 = p1;
        if (v5 != null) goto L_002e;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v4);
        v1 = result;
        v2 = androidx.appcompat.R$attr.dialogTheme; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v5 = v0.resourceId; // int
        return v5;
    }

    public java.util.Collection values() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.addContentView(v0, v2, v3);
        return;
    }

    public void colClear() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.appcompat.app.AppCompatDialog.getWindow -> android.view.Window
        result = androidx.appcompat.app.AppCompatDialog.getWindow(v2);
        v0 = result;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        v1 = v2.mKeyDispatcher; // androidx.core.view.KeyEventDispatcher$Component
        // static: androidx.core.view.KeyEventDispatcher.dispatchKeyEvent -> boolean
        result = androidx.core.view.KeyEventDispatcher.dispatchKeyEvent(v1, v0, v2, v3);
        v1 = result;
        return v1;
    }

    public java.lang.Object colGetEntry(int p0, int p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.findViewById -> android.view.View
        result = androidx.appcompat.app.AppCompatDelegate.findViewById(v0, v2);
        v0 = result;
        return v0;
    }

    public int colGetSize() {
        v1 = this;
        v0 = v1.mDelegate; // androidx.appcompat.app.AppCompatDelegate
        if (v0 != null) goto L_0018;
        // static: androidx.appcompat.app.AppCompatDelegate.create -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDelegate.create(v1, v1);
        v0 = result;
        v1.mDelegate = v0; // androidx.appcompat.app.AppCompatDelegate
        v0 = v1.mDelegate; // androidx.appcompat.app.AppCompatDelegate
        return v0;
    }

    public int colIndexOfKey(java.lang.Object p0) {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegate.getSupportActionBar(v0);
        v0 = result;
        return v0;
    }

    public void colRemoveAt(int p0) {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.invalidateOptionsMenu(v0);
        return;
    }

    protected java.lang.Object colSetValue(int p0, java.lang.Object p1) {
        v0 = 1253;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    protected void AppCompatDialog(androidx.collection.ArraySet p0) {
        v1 = this;
        android.app.Dialog.onStop(v1);
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onStop(v0);
        return;
    }

    public void AppCompatDialog(java.util.Collection p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public boolean add(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void addAll(androidx.collection.ArraySet p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    public void append(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setContentView(v0, v2);
        return;
    }

    public void clear() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setContentView(v0, v2);
        return;
    }

    public boolean contains(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setContentView(v0, v2, v3);
        return;
    }

    public boolean containsAll(java.util.Collection p0) {
        v2 = this;
        v3 = p0;
        android.app.Dialog.setTitle(v2, v3);
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v2);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDialog.getContext -> android.content.Context
        result = androidx.appcompat.app.AppCompatDialog.getContext(v2);
        v1 = result;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v1, v3);
        v1 = result;
        androidx.appcompat.app.AppCompatDelegate.setTitle(v0, v1);
        return;
    }

    public void ensureCapacity(int p0) {
        v1 = this;
        v2 = p0;
        android.app.Dialog.setTitle(v1, v2);
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setTitle(v0, v2);
        return;
    }

     boolean equals(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        // super: android.app.Dialog.dispatchKeyEvent -> boolean
        result = android.app.Dialog.dispatchKeyEvent(v1, v2);
        v0 = result;
        return v0;
    }

    public void freeArrays(int[] p0, java.lang.Object[] p1, int p2) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatDialog.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDialog.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.requestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDelegate.requestWindowFeature(v0, v2);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: AppCompatDialog$1 ---
// Decompiled from: Landroidx/appcompat/app/AppCompatDialog$1;
 class AppCompatDialog$1 implements androidx.core.view.KeyEventDispatcher$Component {


    // --- Instance Fields ---
    final androidx.appcompat.app.AppCompatDialog this$0;

     void 1(androidx.appcompat.app.AppCompatDialog p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.app.AppCompatDialog
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public java.lang.Object get(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.this$0; // androidx.appcompat.app.AppCompatDialog
        // virtual: androidx.appcompat.app.AppCompatDialog.superDispatchKeyEvent -> boolean
        result = androidx.appcompat.app.AppCompatDialog.superDispatchKeyEvent(v0, v2);
        v0 = result;
        return v0;
    }

}
