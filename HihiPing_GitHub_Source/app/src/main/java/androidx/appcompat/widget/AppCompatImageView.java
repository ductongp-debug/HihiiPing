package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatImageView;
public class AppCompatImageView extends android.widget.ImageView implements androidx.core.view.TintableBackgroundView, androidx.core.widget.TintableImageSourceView {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
    private final androidx.appcompat.widget.AppCompatImageHelper mImageHelper;

    public void AppCompatImageView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatImageView(v2, v0); */ androidx.appcompat.widget.AppCompatImageView.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatImageView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatImageView(v2, v3, v0); */ androidx.appcompat.widget.AppCompatImageView.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatImageView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.ImageView(v0, v3, v4); */ android.widget.ImageView.<init>(v1, v0, v3, v4);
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

    protected void addFragment(androidx.fragment.app.Fragment p0, boolean p1) {
        v1 = this;
        android.widget.ImageView.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public void addOnBackStackChangedListener(androidx.fragment.app.FragmentManager$OnBackStackChangedListener p0) {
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

    public int allocBackStackIndex(androidx.fragment.app.BackStackRecord p0) {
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

    public void animateRemoveFragment(androidx.fragment.app.Fragment p0, androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator p1, int p2) {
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

    public void attachController(androidx.fragment.app.FragmentHostCallback p0, androidx.fragment.app.FragmentContainer p1, androidx.fragment.app.Fragment p2) {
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

    public void attachFragment(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        // virtual: androidx.appcompat.widget.AppCompatImageHelper.hasOverlappingRendering -> boolean
        result = androidx.appcompat.widget.AppCompatImageHelper.hasOverlappingRendering(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        // super: android.widget.ImageView.hasOverlappingRendering -> boolean
        result = android.widget.ImageView.hasOverlappingRendering(v1);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void burpActive() {
        v1 = this;
        v2 = v7;
        android.widget.ImageView.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public void checkStateLoss() {
        v1 = this;
        v2 = v7;
        android.widget.ImageView.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public void completeExecute(androidx.fragment.app.BackStackRecord p0, boolean p1, boolean p2, boolean p3) {
        v1 = this;
        v2 = p0;
        android.widget.ImageView.setImageBitmap(v1, v2);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public void completeShowHideFragment(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        android.widget.ImageView.setImageDrawable(v1, v2);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public void detachFragment(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatImageHelper.setImageResource(v0, v2);
        return;
    }

    public void dispatchActivityCreated() {
        v1 = this;
        v2 = v7;
        android.widget.ImageView.setImageURI(v1, v2);
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatImageHelper.applySupportImageTint(v0);
        return;
    }

    public void dispatchConfigurationChanged(android.content.res.Configuration p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public boolean dispatchContextItemSelected(android.view.MenuItem p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

    public void dispatchCreate() {
        v1 = this;
        v2 = v7;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatImageHelper.setSupportImageTintList(v0, v2);
        return;
    }

    public boolean dispatchCreateOptionsMenu(android.view.Menu p0, android.view.MenuInflater p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatImageHelper.setSupportImageTintMode(v0, v2);
        return;
    }

}
