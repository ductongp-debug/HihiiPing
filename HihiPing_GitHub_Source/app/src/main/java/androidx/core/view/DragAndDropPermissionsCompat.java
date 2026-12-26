package androidx.core.view;

// Decompiled from: Landroidx/core/view/DragAndDropPermissionsCompat;
public final class DragAndDropPermissionsCompat {


    // --- Instance Fields ---
    private java.lang.Object mDragAndDropPermissions;

    private void DragAndDropPermissionsCompat(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mDragAndDropPermissions = v1; // java.lang.Object
        return;
    }

    public static androidx.core.view.DragAndDropPermissionsCompat request(android.app.Activity p0, android.view.DragEvent p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002e;
        // virtual: android.app.Activity.requestDragAndDropPermissions -> android.view.DragAndDropPermissions
        result = android.app.Activity.requestDragAndDropPermissions(v2, v3);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = new androidx.core.view.DragAndDropPermissionsCompat();
        v1 = /* new androidx.core.view.DragAndDropPermissionsCompat(v0); */ androidx.core.view.DragAndDropPermissionsCompat.<init>(v1, v0);
        return v1;
        v0 = 0;
        return v0;
    }

    public void onClick(android.view.View p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v2.mDragAndDropPermissions; // java.lang.Object
        v0 = (android.view.DragAndDropPermissions) v0;
        android.view.DragAndDropPermissions.release(v0);
        return;
    }

}
