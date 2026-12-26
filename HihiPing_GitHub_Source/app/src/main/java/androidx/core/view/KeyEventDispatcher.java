package androidx.core.view;

// Decompiled from: Landroidx/core/view/KeyEventDispatcher;
public class KeyEventDispatcher {

    // --- Static Fields ---
    private static boolean sActionBarFieldsFetched;
    private static java.lang.reflect.Method sActionBarOnMenuKeyMethod;
    private static boolean sDialogFieldsFetched;
    private static java.lang.reflect.Field sDialogKeyListenerField;

    static {
        v0 = 0;
        androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched = v0; // static boolean
        v1 = 0;
        androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod = v1; // static java.lang.reflect.Method
        androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched = v0; // static boolean
        androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField = v1; // static java.lang.reflect.Field
        return;
    }

    private void KeyEventDispatcher() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static boolean actionBarOnMenuKeyEventPre28(android.app.ActionBar p0, android.view.KeyEvent p1) {
        v6 = p0;
        v7 = p1;
        v0 = androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched; // static boolean
        v1 = 1;
        v2 = 0;
        if (v0 != null) goto L_0044;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v0 = result;
        v3 = "onMenuKeyEvent";
        v4 = new java.lang.Class[v1];
        v5 = android.view.KeyEvent.class;
        v0[v4] = v5;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v0, v3, v4);
        v0 = result;
        androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod = v0; // static java.lang.reflect.Method
        goto L_0040;
        v0 = exception;
        androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched = v1; // static boolean
        v0 = androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_0070;
        v1 = new java.lang.Object[v1];
        v0[v1] = v7;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v6, v1);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
        v0 = exception;
        goto L_0070;
        v0 = exception;
        return v2;
    }

    private static boolean activitySuperDispatchKeyEventPre28(android.app.Activity p0, android.view.KeyEvent p1) {
        v5 = p0;
        v6 = p1;
        android.app.Activity.onUserInteraction(v5);
        // virtual: android.app.Activity.getWindow -> android.view.Window
        result = android.app.Activity.getWindow(v5);
        v0 = result;
        v1 = 8;
        // virtual: android.view.Window.hasFeature -> boolean
        result = android.view.Window.hasFeature(v0, v1);
        v1 = result;
        v2 = 1;
        if (v1 == null) goto L_0052;
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v5);
        v1 = result;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v6);
        v3 = result;
        v4 = 82;
        if (v3 != v4) goto L_0052;
        if (v1 == null) goto L_0052;
        // static: androidx.core.view.KeyEventDispatcher.actionBarOnMenuKeyEventPre28 -> boolean
        result = androidx.core.view.KeyEventDispatcher.actionBarOnMenuKeyEventPre28(v1, v6);
        v4 = result;
        if (v4 == null) goto L_0052;
        return v2;
        // virtual: android.view.Window.superDispatchKeyEvent -> boolean
        result = android.view.Window.superDispatchKeyEvent(v0, v6);
        v1 = result;
        if (v1 == null) goto L_0060;
        return v2;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v1 = result;
        // static: androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback -> boolean
        result = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(v1, v6);
        v3 = result;
        if (v3 == null) goto L_0076;
        return v2;
        if (v1 == null) goto L_0084;
        // virtual: android.view.View.getKeyDispatcherState -> android.view.KeyEvent$DispatcherState
        result = android.view.View.getKeyDispatcherState(v1);
        v2 = result;
        goto L_0086;
        v2 = 0;
        // virtual: android.view.KeyEvent.dispatch -> boolean
        result = android.view.KeyEvent.dispatch(v6, v5, v2, v5);
        v2 = result;
        return v2;
    }

    private static boolean dialogSuperDispatchKeyEventPre28(android.app.Dialog p0, android.view.KeyEvent p1) {
        v5 = p0;
        v6 = p1;
        // static: androidx.core.view.KeyEventDispatcher.getDialogKeyListenerPre28 -> android.content.DialogInterface$OnKeyListener
        result = androidx.core.view.KeyEventDispatcher.getDialogKeyListenerPre28(v5);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_002c;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v6);
        v2 = result;
        // interface: android.content.DialogInterface$OnKeyListener.onKey -> boolean
        result = android.content.DialogInterface$OnKeyListener.onKey(v0, v5, v2, v6);
        v2 = result;
        if (v2 == null) goto L_002c;
        return v1;
        // virtual: android.app.Dialog.getWindow -> android.view.Window
        result = android.app.Dialog.getWindow(v5);
        v2 = result;
        // virtual: android.view.Window.superDispatchKeyEvent -> boolean
        result = android.view.Window.superDispatchKeyEvent(v2, v6);
        v3 = result;
        if (v3 == null) goto L_0042;
        return v1;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v2);
        v3 = result;
        // static: androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback -> boolean
        result = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(v3, v6);
        v4 = result;
        if (v4 == null) goto L_0058;
        return v1;
        if (v3 == null) goto L_0066;
        // virtual: android.view.View.getKeyDispatcherState -> android.view.KeyEvent$DispatcherState
        result = android.view.View.getKeyDispatcherState(v3);
        v1 = result;
        goto L_0068;
        v1 = 0;
        // virtual: android.view.KeyEvent.dispatch -> boolean
        result = android.view.KeyEvent.dispatch(v6, v5, v1, v5);
        v1 = result;
        return v1;
    }

    public static boolean dispatchBeforeHierarchy(android.view.View p0, android.view.KeyEvent p1) {
        v1 = p0;
        v2 = p1;
        // static: androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy -> boolean
        result = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(v1, v2);
        v0 = result;
        return v0;
    }

    public static boolean dispatchKeyEvent(androidx.core.view.KeyEventDispatcher$Component p0, android.view.View p1, android.view.Window$Callback p2, android.view.KeyEvent p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = 0;
        if (v3 != null) goto L_0018;
        return v0;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 28;
        if (v1 < v2) goto L_002e;
        // interface: androidx.core.view.KeyEventDispatcher$Component.superDispatchKeyEvent -> boolean
        result = androidx.core.view.KeyEventDispatcher$Component.superDispatchKeyEvent(v3, v6);
        v0 = result;
        return v0;
        v1 = (v5 instanceof android.app.Activity) ? 1 : 0;
        if (v1 == null) goto L_0046;
        v0 = v5;
        v0 = (android.app.Activity) v0;
        // static: androidx.core.view.KeyEventDispatcher.activitySuperDispatchKeyEventPre28 -> boolean
        result = androidx.core.view.KeyEventDispatcher.activitySuperDispatchKeyEventPre28(v0, v6);
        v0 = result;
        return v0;
        v1 = (v5 instanceof android.app.Dialog) ? 1 : 0;
        if (v1 == null) goto L_005e;
        v0 = v5;
        v0 = (android.app.Dialog) v0;
        // static: androidx.core.view.KeyEventDispatcher.dialogSuperDispatchKeyEventPre28 -> boolean
        result = androidx.core.view.KeyEventDispatcher.dialogSuperDispatchKeyEventPre28(v0, v6);
        v0 = result;
        return v0;
        if (v4 == null) goto L_006e;
        // static: androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback -> boolean
        result = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(v4, v6);
        v1 = result;
        if (v1 != null) goto L_007a;
        // interface: androidx.core.view.KeyEventDispatcher$Component.superDispatchKeyEvent -> boolean
        result = androidx.core.view.KeyEventDispatcher$Component.superDispatchKeyEvent(v3, v6);
        v1 = result;
        if (v1 == null) goto L_007c;
        v0 = 1;
        return v0;
    }

    private static android.content.DialogInterface$OnKeyListener getDialogKeyListenerPre28(android.app.Dialog p0) {
        v3 = p0;
        v0 = androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched; // static boolean
        if (v0 != null) goto L_0032;
        v0 = 1;
        v1 = android.app.Dialog.class;
        v2 = "mOnKeyListener";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v1, v2);
        v1 = result;
        androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField = v1; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v1, v0);
        goto L_002e;
        v1 = exception;
        androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched = v0; // static boolean
        v0 = androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField; // static java.lang.reflect.Field
        if (v0 == null) goto L_004a;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v3);
        v0 = result;
        v0 = (android.content.DialogInterface$OnKeyListener) v0;
        return v0;
        v0 = exception;
        v0 = 0;
        return v0;
    }

}
