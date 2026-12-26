package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TintInfo;
 class TintInfo {


    // --- Instance Fields ---
    public boolean mHasTintList;
    public boolean mHasTintMode;
    public android.content.res.ColorStateList mTintList;
    public android.graphics.PorterDuff$Mode mTintMode;

     void TintInfo() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

     void onChildDetachedFromWindow(android.view.View p0) {
        v2 = this;
        v0 = 0;
        v2.mTintList = v0; // android.content.res.ColorStateList
        v1 = 0;
        v2.mHasTintList = v1; // boolean
        v2.mTintMode = v0; // android.graphics.PorterDuff$Mode
        v2.mHasTintMode = v1; // boolean
        return;
    }

}
