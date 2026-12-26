package androidx.core.app;

// Decompiled from: Landroidx/core/app/ActivityCompat;
public class ActivityCompat extends androidx.core.content.ContextCompat {

    // --- Static Fields ---
    private static androidx.core.app.ActivityCompat$PermissionCompatDelegate sDelegate;

    protected void ActivityCompat() {
        v0 = this;
        v0 = /* new androidx.core.content.ContextCompat(); */ androidx.core.content.ContextCompat.<init>(v0);
        return;
    }

    public static void finishAffinity(android.app.Activity p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0018;
        android.app.Activity.finishAffinity(v2);
        goto L_001e;
        android.app.Activity.finish(v2);
        return;
    }

    public static void finishAfterTransition(android.app.Activity p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0018;
        android.app.Activity.finishAfterTransition(v2);
        goto L_001e;
        android.app.Activity.finish(v2);
        return;
    }

    public static androidx.core.app.ActivityCompat$PermissionCompatDelegate getPermissionCompatDelegate() {
        v0 = androidx.core.app.ActivityCompat.sDelegate; // static androidx.core.app.ActivityCompat$PermissionCompatDelegate
        return v0;
    }

    public static android.net.Uri getReferrer(android.app.Activity p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 22;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Activity.getReferrer -> android.net.Uri
        result = android.app.Activity.getReferrer(v4);
        v0 = result;
        return v0;
        // virtual: android.app.Activity.getIntent -> android.content.Intent
        result = android.app.Activity.getIntent(v4);
        v0 = result;
        v1 = "android.intent.extra.REFERRER";
        // virtual: android.content.Intent.getParcelableExtra -> android.os.Parcelable
        result = android.content.Intent.getParcelableExtra(v0, v1);
        v1 = result;
        v1 = (android.net.Uri) v0;
        if (v1 == null) goto L_003a;
        return v1;
        v2 = "android.intent.extra.REFERRER_NAME";
        // virtual: android.content.Intent.getStringExtra -> java.lang.String
        result = android.content.Intent.getStringExtra(v0, v2);
        v2 = result;
        if (v2 == null) goto L_0056;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v2);
        v3 = result;
        return v3;
        v3 = 0;
        return v3;
    }

    public static boolean invalidateOptionsMenu(android.app.Activity p0) {
        v1 = p0;
        android.app.Activity.invalidateOptionsMenu(v1);
        v0 = 1;
        return v0;
    }

    public static void postponeEnterTransition(android.app.Activity p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0016;
        android.app.Activity.postponeEnterTransition(v2);
        return;
    }

    public static androidx.core.view.DragAndDropPermissionsCompat requestDragAndDropPermissions(android.app.Activity p0, android.view.DragEvent p1) {
        v1 = p0;
        v2 = p1;
        // static: androidx.core.view.DragAndDropPermissionsCompat.request -> androidx.core.view.DragAndDropPermissionsCompat
        result = androidx.core.view.DragAndDropPermissionsCompat.request(v1, v2);
        v0 = result;
        return v0;
    }

    public static void requestPermissions(android.app.Activity p0, java.lang.String[] p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = androidx.core.app.ActivityCompat.sDelegate; // static androidx.core.app.ActivityCompat$PermissionCompatDelegate
        if (v0 == null) goto L_0022;
        // interface: androidx.core.app.ActivityCompat$PermissionCompatDelegate.requestPermissions -> boolean
        result = androidx.core.app.ActivityCompat$PermissionCompatDelegate.requestPermissions(v0, v2, v3, v4);
        v0 = result;
        if (v0 == null) goto L_0022;
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_004a;
        v0 = (v2 instanceof androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator) ? 1 : 0;
        if (v0 == null) goto L_0042;
        v0 = v2;
        v0 = (androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator) v0;
        androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator.validateRequestPermissionsRequestCode(v0, v4);
        android.app.Activity.requestPermissions(v2, v3, v4);
        goto L_0074;
        v0 = (v2 instanceof androidx.core.app.ActivityCompat$OnRequestPermissionsResultCallback) ? 1 : 0;
        if (v0 == null) goto L_0074;
        v0 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v1 = result;
        v0 = /* new android.os.Handler(v1); */ android.os.Handler.<init>(v0, v1);
        v1 = new androidx.core.app.ActivityCompat$1();
        v1 = /* new androidx.core.app.ActivityCompat$1(v3, v2, v4); */ androidx.core.app.ActivityCompat$1.<init>(v1, v3, v2, v4);
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v0, v1);
        return;
    }

    public static android.view.View requireViewById(android.app.Activity p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        // virtual: android.app.Activity.requireViewById -> android.view.View
        result = android.app.Activity.requireViewById(v3, v4);
        v0 = result;
        return v0;
        // virtual: android.app.Activity.findViewById -> android.view.View
        result = android.app.Activity.findViewById(v3, v4);
        v0 = result;
        if (v0 == null) goto L_002c;
        return v0;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "ID does not reference a View inside this Activity";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public static void setEnterSharedElementCallback(android.app.Activity p0, androidx.core.app.SharedElementCallback p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002c;
        if (v3 == null) goto L_0024;
        v0 = new androidx.core.app.ActivityCompat$SharedElementCallback21Impl();
        v0 = /* new androidx.core.app.ActivityCompat$SharedElementCallback21Impl(v3); */ androidx.core.app.ActivityCompat$SharedElementCallback21Impl.<init>(v0, v3);
        goto L_0026;
        v0 = 0;
        android.app.Activity.setEnterSharedElementCallback(v2, v0);
        return;
    }

    public static void setExitSharedElementCallback(android.app.Activity p0, androidx.core.app.SharedElementCallback p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002c;
        if (v3 == null) goto L_0024;
        v0 = new androidx.core.app.ActivityCompat$SharedElementCallback21Impl();
        v0 = /* new androidx.core.app.ActivityCompat$SharedElementCallback21Impl(v3); */ androidx.core.app.ActivityCompat$SharedElementCallback21Impl.<init>(v0, v3);
        goto L_0026;
        v0 = 0;
        android.app.Activity.setExitSharedElementCallback(v2, v0);
        return;
    }

    public static void setPermissionCompatDelegate(androidx.core.app.ActivityCompat$PermissionCompatDelegate p0) {
        v0 = p0;
        androidx.core.app.ActivityCompat.sDelegate = v0; // static androidx.core.app.ActivityCompat$PermissionCompatDelegate
        return;
    }

    public static boolean shouldShowRequestPermissionRationale(android.app.Activity p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.app.Activity.shouldShowRequestPermissionRationale -> boolean
        result = android.app.Activity.shouldShowRequestPermissionRationale(v2, v3);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void startActivityForResult(android.app.Activity p0, android.content.Intent p1, int p2, android.os.Bundle p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0024;
        android.app.Activity.startActivityForResult(v2, v3, v4, v5);
        goto L_002a;
        android.app.Activity.startActivityForResult(v2, v3, v4);
        return;
    }

    public static void startIntentSenderForResult(android.app.Activity p0, android.content.IntentSender p1, int p2, android.content.Intent p3, int p4, int p5, int p6, android.os.Bundle p7) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v8 = p6;
        v9 = p7;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0034;
        android.app.Activity.startIntentSenderForResult(v2, v3, v4, v5, v6, v7, v8, v9);
        goto L_003a;
        android.app.Activity.startIntentSenderForResult(v2, v3, v4, v5, v6, v7, v8);
        return;
    }

    public static void startPostponedEnterTransition(android.app.Activity p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0016;
        android.app.Activity.startPostponedEnterTransition(v2);
        return;
    }

}
