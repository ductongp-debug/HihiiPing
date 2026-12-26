package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TintResources;
 class TintResources extends androidx.appcompat.widget.ResourcesWrapper {


    // --- Instance Fields ---
    private final java.lang.ref.WeakReference mContextRef;

    public void TintResources(android.content.Context p0, android.content.res.Resources p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.appcompat.widget.ResourcesWrapper(v3); */ androidx.appcompat.widget.ResourcesWrapper.<init>(v1, v3);
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v2); */ java.lang.ref.WeakReference.<init>(v0, v2);
        v1.mContextRef = v0; // java.lang.ref.WeakReference
        return;
    }

    public void onExitLayoutOrScroll() {
        v2 = this;
        v3 = v8;
        // super: androidx.appcompat.widget.ResourcesWrapper.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.ResourcesWrapper.getDrawable(v2, v3);
        v0 = result;
        v1 = v2.mContextRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v1);
        v1 = result;
        v1 = (android.content.Context) v0;
        if (v0 == null) goto L_0034;
        if (v1 == null) goto L_0034;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        // static: androidx.appcompat.widget.AppCompatDrawableManager.tintDrawableUsingColorFilter -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.tintDrawableUsingColorFilter(v1, v3, v0);
        return v0;
    }

}
