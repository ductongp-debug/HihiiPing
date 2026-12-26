package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatImageButton;
public class AppCompatImageButton extends android.widget.ImageButton implements androidx.core.view.TintableBackgroundView, androidx.core.widget.TintableImageSourceView {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
    private final androidx.appcompat.widget.AppCompatImageHelper mImageHelper;

    public void AppCompatImageButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatImageButton(v2, v0); */ androidx.appcompat.widget.AppCompatImageButton.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatImageButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.imageButtonStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatImageButton(v2, v3, v0); */ androidx.appcompat.widget.AppCompatImageButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatImageButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.ImageButton(v0, v3, v4); */ android.widget.ImageButton.<init>(v1, v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatBackgroundHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatBackgroundHelper(v1); */ androidx.appcompat.widget.AppCompatBackgroundHelper.<init>(v0, v1);
        v1.mBackgroundTintHelper = v0; // androidx.appcompat.widget.AppCompatBackgroundHelper
        androidx.appcompat.widget.AppCompatBackgroundHelper.loadFromAttributes(v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatImageHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatImageHelper(v1); */ androidx.appcompat.widget.AppCompatImageHelper.<init>(v0, v1);
        v1.mImageHelper = v0; // androidx.appcompat.widget.AppCompatImageHelper
        androidx.appcompat.widget.AppCompatImageHelper.loadFromAttributes(v0, v3, v4);
        return;
    }

    protected androidx.fragment.app.Fragment findFragmentByTag(java.lang.String p0) {
        v1 = this;
        android.widget.ImageButton.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public androidx.fragment.app.FragmentManager$BackStackEntry getBackStackEntryAt(int p0) {
        v1 = this;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int getBackStackEntryCount() {
        v1 = this;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintMode(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public androidx.fragment.app.Fragment getFragment(android.os.Bundle p0, java.lang.String p1) {
        v1 = this;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatImageHelper.getSupportImageTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatImageHelper.getSupportImageTintList(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public java.util.List getFragments() {
        v1 = this;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatImageHelper.getSupportImageTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatImageHelper.getSupportImageTintMode(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public androidx.fragment.app.Fragment getPrimaryNavigationFragment() {
        v1 = this;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        // virtual: androidx.appcompat.widget.AppCompatImageHelper.hasOverlappingRendering -> boolean
        result = androidx.appcompat.widget.AppCompatImageHelper.hasOverlappingRendering(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        // super: android.widget.ImageButton.hasOverlappingRendering -> boolean
        result = android.widget.ImageButton.hasOverlappingRendering(v1);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public boolean isStateSaved() {
        v1 = this;
        v2 = v7;
        android.widget.ImageButton.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public androidx.fragment.app.FragmentTransaction openTransaction() {
        v1 = this;
        v2 = v7;
        android.widget.ImageButton.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public void popBackStack() {
        v1 = this;
        v2 = v7;
        android.widget.ImageButton.setImageBitmap(v1, v2);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public void popBackStack(int p0, int p1) {
        v1 = this;
        v2 = p0;
        android.widget.ImageButton.setImageDrawable(v1, v2);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public void popBackStack(java.lang.String p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        androidx.appcompat.widget.AppCompatImageHelper.setImageResource(v0, v2);
        return;
    }

    public boolean popBackStackImmediate() {
        v1 = this;
        v2 = v7;
        android.widget.ImageButton.setImageURI(v1, v2);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public boolean popBackStackImmediate(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public boolean popBackStackImmediate(java.lang.String p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

    public void putFragment(android.os.Bundle p0, java.lang.String p1, androidx.fragment.app.Fragment p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatImageHelper.setSupportImageTintList(v0, v2);
        return;
    }

    public void registerFragmentLifecycleCallbacks(androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatImageHelper.setSupportImageTintMode(v0, v2);
        return;
    }

}
