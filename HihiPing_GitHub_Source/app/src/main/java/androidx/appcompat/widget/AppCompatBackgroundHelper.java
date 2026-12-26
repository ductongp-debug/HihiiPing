package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatBackgroundHelper;
 class AppCompatBackgroundHelper {


    // --- Instance Fields ---
    private int mBackgroundResId;
    private androidx.appcompat.widget.TintInfo mBackgroundTint;
    private final androidx.appcompat.widget.AppCompatDrawableManager mDrawableManager;
    private androidx.appcompat.widget.TintInfo mInternalBackgroundTint;
    private androidx.appcompat.widget.TintInfo mTmpInfo;
    private final android.view.View mView;

     void AppCompatBackgroundHelper(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = -1;
        v1.mBackgroundResId = v0; // int
        v1.mView = v2; // android.view.View
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        v0 = result;
        v1.mDrawableManager = v0; // androidx.appcompat.widget.AppCompatDrawableManager
        return;
    }

    private boolean applyFrameworkTintUsingColorFilter(android.graphics.drawable.Drawable p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mTmpInfo; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v5.mTmpInfo = v0; // androidx.appcompat.widget.TintInfo
        v0 = v5.mTmpInfo; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.TintInfo.clear(v0);
        v1 = v5.mView; // android.view.View
        // static: androidx.core.view.ViewCompat.getBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.core.view.ViewCompat.getBackgroundTintList(v1);
        v1 = result;
        v2 = 1;
        if (v1 == null) goto L_0042;
        v0.mHasTintList = v2; // boolean
        v0.mTintList = v1; // android.content.res.ColorStateList
        v3 = v5.mView; // android.view.View
        // static: androidx.core.view.ViewCompat.getBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.view.ViewCompat.getBackgroundTintMode(v3);
        v3 = result;
        if (v3 == null) goto L_005a;
        v0.mHasTintMode = v2; // boolean
        v0.mTintMode = v3; // android.graphics.PorterDuff$Mode
        v4 = v0.mHasTintList; // boolean
        if (v4 != null) goto L_0070;
        v4 = v0.mHasTintMode; // boolean
        if (v4 == null) goto L_006c;
        goto L_0070;
        v2 = 0;
        return v2;
        v4 = v5.mView; // android.view.View
        // virtual: android.view.View.getDrawableState -> int[]
        result = android.view.View.getDrawableState(v4);
        v4 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v6, v0, v4);
        return v2;
    }

    private boolean shouldApplyFrameworkTintUsingColorFilter() {
        v4 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 1;
        v2 = 0;
        v3 = 21;
        if (v0 <= v3) goto L_0022;
        v3 = v4.mInternalBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v3 == null) goto L_001e;
        goto L_0020;
        v1 = 0;
        return v1;
        if (v0 != v3) goto L_0028;
        return v1;
        return v2;
    }

     java.lang.String getString(int p0) {
        v3 = this;
        v0 = v3.mView; // android.view.View
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v0);
        v0 = result;
        if (v0 == null) goto L_0064;
        // direct: androidx.appcompat.widget.AppCompatBackgroundHelper.shouldApplyFrameworkTintUsingColorFilter -> boolean
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.shouldApplyFrameworkTintUsingColorFilter(v3);
        v1 = result;
        if (v1 == null) goto L_002e;
        // direct: androidx.appcompat.widget.AppCompatBackgroundHelper.applyFrameworkTintUsingColorFilter -> boolean
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.applyFrameworkTintUsingColorFilter(v3, v0);
        v1 = result;
        if (v1 == null) goto L_002e;
        return;
        v1 = v3.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v1 == null) goto L_004a;
        v2 = v3.mView; // android.view.View
        // virtual: android.view.View.getDrawableState -> int[]
        result = android.view.View.getDrawableState(v2);
        v2 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v0, v1, v2);
        goto L_0064;
        v1 = v3.mInternalBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v1 == null) goto L_0064;
        v2 = v3.mView; // android.view.View
        // virtual: android.view.View.getDrawableState -> int[]
        result = android.view.View.getDrawableState(v2);
        v2 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v0, v1, v2);
        return;
    }

     java.lang.String getString(int p0, java.lang.Object[] p1) {
        v1 = this;
        v0 = v1.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v0 == null) goto L_0012;
        v0 = v0.mTintList; // android.content.res.ColorStateList
        goto L_0014;
        v0 = 0;
        return v0;
    }

     java.lang.String getTag() {
        v1 = this;
        v0 = v1.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v0 == null) goto L_0012;
        v0 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        goto L_0014;
        v0 = 0;
        return v0;
    }

     androidx.fragment.app.Fragment getTargetFragment() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mView; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.ViewBackgroundHelper; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v6, v1, v7, v2);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.ViewBackgroundHelper_android_background; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        v2 = -1;
        if (v1 == null) goto L_006e;
        v1 = androidx.appcompat.R$styleable.ViewBackgroundHelper_android_background; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v1, v2);
        v1 = result;
        v5.mBackgroundResId = v1; // int
        v1 = v5.mDrawableManager; // androidx.appcompat.widget.AppCompatDrawableManager
        v3 = v5.mView; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v3);
        v3 = result;
        v4 = v5.mBackgroundResId; // int
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.getTintList(v1, v3, v4);
        v1 = result;
        if (v1 == null) goto L_006e;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setInternalBackgroundTint(v5, v1);
        v1 = androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0094;
        v1 = v5.mView; // android.view.View
        v3 = androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v3);
        v3 = result;
        androidx.core.view.ViewCompat.setBackgroundTintList(v1, v3);
        v1 = androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_00c4;
        v1 = v5.mView; // android.view.View
        v3 = androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v3, v2);
        v2 = result;
        v3 = 0;
        // static: androidx.appcompat.widget.DrawableUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.DrawableUtils.parseTintMode(v2, v3);
        v2 = result;
        androidx.core.view.ViewCompat.setBackgroundTintMode(v1, v2);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
        v1 = exception;
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        throw v1;
    }

     int getTargetRequestCode() {
        v1 = this;
        v2 = v7;
        v0 = -1;
        v1.mBackgroundResId = v0; // int
        v0 = 0;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setInternalBackgroundTint(v1, v0);
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v1);
        return;
    }

     java.lang.CharSequence getText(int p0) {
        v2 = this;
        v3 = p0;
        v2.mBackgroundResId = v3; // int
        v0 = v2.mDrawableManager; // androidx.appcompat.widget.AppCompatDrawableManager
        if (v0 == null) goto L_002a;
        v1 = v2.mView; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v1);
        v1 = result;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.getTintList(v0, v1, v3);
        v0 = result;
        goto L_002c;
        v0 = 0;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setInternalBackgroundTint(v2, v0);
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v2);
        return;
    }

     boolean getUserVisibleHint() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0036;
        v0 = v2.mInternalBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_0022;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v2.mInternalBackgroundTint = v0; // androidx.appcompat.widget.TintInfo
        v0 = v2.mInternalBackgroundTint; // androidx.appcompat.widget.TintInfo
        v0.mTintList = v3; // android.content.res.ColorStateList
        v0 = v2.mInternalBackgroundTint; // androidx.appcompat.widget.TintInfo
        v1 = 1;
        v0.mHasTintList = v1; // boolean
        goto L_003c;
        v0 = 0;
        v2.mInternalBackgroundTint = v0; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v2);
        return;
    }

     android.view.View getView() {
        v2 = this;
        v3 = v8;
        v0 = v2.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v2.mBackgroundTint = v0; // androidx.appcompat.widget.TintInfo
        v0 = v2.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        v0.mTintList = v3; // android.content.res.ColorStateList
        v0 = v2.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        v1 = 1;
        v0.mHasTintList = v1; // boolean
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v2);
        return;
    }

     androidx.lifecycle.LifecycleOwner getViewLifecycleOwner() {
        v2 = this;
        v3 = v8;
        v0 = v2.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v2.mBackgroundTint = v0; // androidx.appcompat.widget.TintInfo
        v0 = v2.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        v0.mTintMode = v3; // android.graphics.PorterDuff$Mode
        v0 = v2.mBackgroundTint; // androidx.appcompat.widget.TintInfo
        v1 = 1;
        v0.mHasTintMode = v1; // boolean
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v2);
        return;
    }

}
