package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatImageHelper;
public class AppCompatImageHelper {


    // --- Instance Fields ---
    private androidx.appcompat.widget.TintInfo mImageTint;
    private androidx.appcompat.widget.TintInfo mInternalImageTint;
    private androidx.appcompat.widget.TintInfo mTmpInfo;
    private final android.widget.ImageView mView;

    public void AppCompatImageHelper(android.widget.ImageView p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mView = v1; // android.widget.ImageView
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
        v1 = v5.mView; // android.widget.ImageView
        // static: androidx.core.widget.ImageViewCompat.getImageTintList -> android.content.res.ColorStateList
        result = androidx.core.widget.ImageViewCompat.getImageTintList(v1);
        v1 = result;
        v2 = 1;
        if (v1 == null) goto L_0042;
        v0.mHasTintList = v2; // boolean
        v0.mTintList = v1; // android.content.res.ColorStateList
        v3 = v5.mView; // android.widget.ImageView
        // static: androidx.core.widget.ImageViewCompat.getImageTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.widget.ImageViewCompat.getImageTintMode(v3);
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
        v4 = v5.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawableState -> int[]
        result = android.widget.ImageView.getDrawableState(v4);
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
        v3 = v4.mInternalImageTint; // androidx.appcompat.widget.TintInfo
        if (v3 == null) goto L_001e;
        goto L_0020;
        v1 = 0;
        return v1;
        if (v0 != v3) goto L_0028;
        return v1;
        return v2;
    }

     void AppCompatImageHelper(androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks p0, boolean p1) {
        v3 = this;
        v0 = v3.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        androidx.appcompat.widget.DrawableUtils.fixDrawable(v0);
        if (v0 == null) goto L_006e;
        // direct: androidx.appcompat.widget.AppCompatImageHelper.shouldApplyFrameworkTintUsingColorFilter -> boolean
        result = androidx.appcompat.widget.AppCompatImageHelper.shouldApplyFrameworkTintUsingColorFilter(v3);
        v1 = result;
        if (v1 == null) goto L_0038;
        // direct: androidx.appcompat.widget.AppCompatImageHelper.applyFrameworkTintUsingColorFilter -> boolean
        result = androidx.appcompat.widget.AppCompatImageHelper.applyFrameworkTintUsingColorFilter(v3, v0);
        v1 = result;
        if (v1 == null) goto L_0038;
        return;
        v1 = v3.mImageTint; // androidx.appcompat.widget.TintInfo
        if (v1 == null) goto L_0054;
        v2 = v3.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawableState -> int[]
        result = android.widget.ImageView.getDrawableState(v2);
        v2 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v0, v1, v2);
        goto L_006e;
        v1 = v3.mInternalImageTint; // androidx.appcompat.widget.TintInfo
        if (v1 == null) goto L_006e;
        v2 = v3.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawableState -> int[]
        result = android.widget.ImageView.getDrawableState(v2);
        v2 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v0, v1, v2);
        return;
    }

    static {
        v1 = v5;
        v0 = v1.mImageTint; // androidx.appcompat.widget.TintInfo
        if (v0 == null) goto L_0012;
        v0 = v0.mTintList; // android.content.res.ColorStateList
        goto L_0014;
        v0 = 0;
        return v0;
    }

     void AppCompatImageHelper() {
        v1 = this;
        v0 = v1.mImageTint; // androidx.appcompat.widget.TintInfo
        if (v0 == null) goto L_0012;
        v0 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        goto L_0014;
        v0 = 0;
        return v0;
    }

     boolean generateOps(java.util.ArrayList p0, java.util.ArrayList p1) {
        v3 = this;
        v0 = v3.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getBackground(v0);
        v0 = result;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_0028;
        v1 = (v0 instanceof android.graphics.drawable.RippleDrawable) ? 1 : 0;
        if (v1 == null) goto L_0028;
        v1 = 0;
        return v1;
        v1 = 1;
        return v1;
    }

    public void AppCompatImageHelper(androidx.fragment.app.FragmentManagerImpl p0, java.lang.String p1, int p2, int p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getContext -> android.content.Context
        result = android.widget.ImageView.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.AppCompatImageView; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v6, v1, v7, v2);
        v0 = result;
        v1 = v5.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v1);
        v1 = result;
        v2 = -1;
        if (v1 != null) goto L_006c;
        v3 = androidx.appcompat.R$styleable.AppCompatImageView_srcCompat; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v3, v2);
        v3 = result;
        if (v3 == v2) goto L_006c;
        v4 = v5.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getContext -> android.content.Context
        result = android.widget.ImageView.getContext(v4);
        v4 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v4, v3);
        v4 = result;
        v1 = v4;
        if (v1 == null) goto L_006c;
        v4 = v5.mView; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v4, v1);
        if (v1 == null) goto L_0076;
        androidx.appcompat.widget.DrawableUtils.fixDrawable(v1);
        v3 = androidx.appcompat.R$styleable.AppCompatImageView_tint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v3);
        v3 = result;
        if (v3 == null) goto L_009c;
        v3 = v5.mView; // android.widget.ImageView
        v4 = androidx.appcompat.R$styleable.AppCompatImageView_tint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v4);
        v4 = result;
        androidx.core.widget.ImageViewCompat.setImageTintList(v3, v4);
        v3 = androidx.appcompat.R$styleable.AppCompatImageView_tintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v3);
        v3 = result;
        if (v3 == null) goto L_00cc;
        v3 = v5.mView; // android.widget.ImageView
        v4 = androidx.appcompat.R$styleable.AppCompatImageView_tintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v4, v2);
        v2 = result;
        v4 = 0;
        // static: androidx.appcompat.widget.DrawableUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.DrawableUtils.parseTintMode(v2, v4);
        v2 = result;
        androidx.core.widget.ImageViewCompat.setImageTintMode(v3, v2);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
        v1 = exception;
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        throw v1;
    }

    public boolean generateOps(java.util.ArrayList p0, java.util.ArrayList p1) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0036;
        v0 = v2.mView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getContext -> android.content.Context
        result = android.widget.ImageView.getContext(v0);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        androidx.appcompat.widget.DrawableUtils.fixDrawable(v0);
        v1 = v2.mView; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v1, v0);
        goto L_0042;
        v0 = v2.mView; // android.widget.ImageView
        v1 = 0;
        android.widget.ImageView.setImageDrawable(v0, v1);
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v2);
        return;
    }

     void AppCompatImageHelper(androidx.fragment.app.BackStackRecord p0, boolean p1) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0036;
        v0 = v2.mInternalImageTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_0022;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v2.mInternalImageTint = v0; // androidx.appcompat.widget.TintInfo
        v0 = v2.mInternalImageTint; // androidx.appcompat.widget.TintInfo
        v0.mTintList = v3; // android.content.res.ColorStateList
        v0 = v2.mInternalImageTint; // androidx.appcompat.widget.TintInfo
        v1 = 1;
        v0.mHasTintList = v1; // boolean
        goto L_003c;
        v0 = 0;
        v2.mInternalImageTint = v0; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v2);
        return;
    }

     void cancelTransaction() {
        v2 = this;
        v3 = v8;
        v0 = v2.mImageTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v2.mImageTint = v0; // androidx.appcompat.widget.TintInfo
        v0 = v2.mImageTint; // androidx.appcompat.widget.TintInfo
        v0.mTintList = v3; // android.content.res.ColorStateList
        v0 = v2.mImageTint; // androidx.appcompat.widget.TintInfo
        v1 = 1;
        v0.mHasTintList = v1; // boolean
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v2);
        return;
    }

     void completeTransaction() {
        v2 = this;
        v3 = v8;
        v0 = v2.mImageTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_001e;
        v0 = new androidx.appcompat.widget.TintInfo();
        v0 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v0);
        v2.mImageTint = v0; // androidx.appcompat.widget.TintInfo
        v0 = v2.mImageTint; // androidx.appcompat.widget.TintInfo
        v0.mTintMode = v3; // android.graphics.PorterDuff$Mode
        v0 = v2.mImageTint; // androidx.appcompat.widget.TintInfo
        v1 = 1;
        v0.mHasTintMode = v1; // boolean
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v2);
        return;
    }

}
