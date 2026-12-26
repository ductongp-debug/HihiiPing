package androidx.core.app;

// Decompiled from: Landroidx/core/app/ShareCompat;
public final class ShareCompat {

    // --- Static Fields ---
    public static java.lang.String EXTRA_CALLING_ACTIVITY;
    public static java.lang.String EXTRA_CALLING_PACKAGE;
    private static java.lang.String HISTORY_FILENAME_PREFIX;

    static {
        v0 = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
        androidx.core.app.ShareCompat.EXTRA_CALLING_ACTIVITY = v0; // static java.lang.String
        v0 = "androidx.core.app.EXTRA_CALLING_PACKAGE";
        androidx.core.app.ShareCompat.EXTRA_CALLING_PACKAGE = v0; // static java.lang.String
        v0 = ".sharecompat_";
        androidx.core.app.ShareCompat.HISTORY_FILENAME_PREFIX = v0; // static java.lang.String
        return;
    }

    private void ShareCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void configureMenuItem(android.view.Menu p0, int p1, androidx.core.app.ShareCompat$IntentBuilder p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // interface: android.view.Menu.findItem -> android.view.MenuItem
        result = android.view.Menu.findItem(v4, v5);
        v0 = result;
        if (v0 == null) goto L_0020;
        androidx.core.app.ShareCompat.configureMenuItem(v0, v6);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Could not find menu item with id ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = " in the supplied menu";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public static void configureMenuItem(android.view.MenuItem p0, androidx.core.app.ShareCompat$IntentBuilder p1) {
        v4 = p0;
        v5 = p1;
        // interface: android.view.MenuItem.getActionProvider -> android.view.ActionProvider
        result = android.view.MenuItem.getActionProvider(v4);
        v0 = result;
        v1 = (v0 instanceof android.widget.ShareActionProvider) ? 1 : 0;
        if (v1 != null) goto L_002c;
        v1 = new android.widget.ShareActionProvider();
        // virtual: androidx.core.app.ShareCompat$IntentBuilder.getActivity -> android.app.Activity
        result = androidx.core.app.ShareCompat$IntentBuilder.getActivity(v5);
        v2 = result;
        v1 = /* new android.widget.ShareActionProvider(v2); */ android.widget.ShareActionProvider.<init>(v1, v2);
        goto L_0032;
        v1 = v0;
        v1 = (android.widget.ShareActionProvider) v0;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = ".sharecompat_";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: androidx.core.app.ShareCompat$IntentBuilder.getActivity -> android.app.Activity
        result = androidx.core.app.ShareCompat$IntentBuilder.getActivity(v5);
        v3 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v3 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        android.widget.ShareActionProvider.setShareHistoryFileName(v1, v2);
        // virtual: androidx.core.app.ShareCompat$IntentBuilder.getIntent -> android.content.Intent
        result = androidx.core.app.ShareCompat$IntentBuilder.getIntent(v5);
        v2 = result;
        android.widget.ShareActionProvider.setShareIntent(v1, v2);
        // interface: android.view.MenuItem.setActionProvider -> android.view.MenuItem
        result = android.view.MenuItem.setActionProvider(v4, v1);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v2 >= v3) goto L_00ae;
        // interface: android.view.MenuItem.hasSubMenu -> boolean
        result = android.view.MenuItem.hasSubMenu(v4);
        v2 = result;
        if (v2 != null) goto L_00ae;
        // virtual: androidx.core.app.ShareCompat$IntentBuilder.createChooserIntent -> android.content.Intent
        result = androidx.core.app.ShareCompat$IntentBuilder.createChooserIntent(v5);
        v2 = result;
        // interface: android.view.MenuItem.setIntent -> android.view.MenuItem
        result = android.view.MenuItem.setIntent(v4, v2);
        return;
    }

    public static android.content.ComponentName getCallingActivity(android.app.Activity p0) {
        v3 = p0;
        // virtual: android.app.Activity.getCallingActivity -> android.content.ComponentName
        result = android.app.Activity.getCallingActivity(v3);
        v0 = result;
        if (v0 != null) goto L_002c;
        // virtual: android.app.Activity.getIntent -> android.content.Intent
        result = android.app.Activity.getIntent(v3);
        v1 = result;
        v2 = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
        // virtual: android.content.Intent.getParcelableExtra -> android.os.Parcelable
        result = android.content.Intent.getParcelableExtra(v1, v2);
        v1 = result;
        v0 = v1;
        v0 = (android.content.ComponentName) v0;
        return v0;
    }

    public static java.lang.String getCallingPackage(android.app.Activity p0) {
        v3 = p0;
        // virtual: android.app.Activity.getCallingPackage -> java.lang.String
        result = android.app.Activity.getCallingPackage(v3);
        v0 = result;
        if (v0 != null) goto L_0026;
        // virtual: android.app.Activity.getIntent -> android.content.Intent
        result = android.app.Activity.getIntent(v3);
        v1 = result;
        v2 = "androidx.core.app.EXTRA_CALLING_PACKAGE";
        // virtual: android.content.Intent.getStringExtra -> java.lang.String
        result = android.content.Intent.getStringExtra(v1, v2);
        v0 = result;
        return v0;
    }

}
