package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/BaseWrapper;
 class BaseWrapper {


    // --- Instance Fields ---
    final java.lang.Object mWrappedObject;

     void BaseWrapper(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        if (v3 == null) goto L_0018;
        v2.mWrappedObject = v3; // java.lang.Object
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Wrapped Object can not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem$OnMenuItemClickListener p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        return v0;
    }

}
