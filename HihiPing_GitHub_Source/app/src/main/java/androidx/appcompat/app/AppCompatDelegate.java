package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AppCompatDelegate;
public abstract class AppCompatDelegate {

    // --- Static Fields ---
    public static final int FEATURE_ACTION_MODE_OVERLAY;
    public static final int FEATURE_SUPPORT_ACTION_BAR;
    public static final int FEATURE_SUPPORT_ACTION_BAR_OVERLAY;
    public static final int MODE_NIGHT_AUTO;
    public static final int MODE_NIGHT_FOLLOW_SYSTEM;
    public static final int MODE_NIGHT_NO;
    static final int MODE_NIGHT_UNSPECIFIED;
    public static final int MODE_NIGHT_YES;
    static java.lang.String TAG;
    private static int sDefaultNightMode;

    static {
        v0 = "AppCompatDelegate";
        androidx.appcompat.app.AppCompatDelegate.TAG = v0; // static java.lang.String
        v0 = -1;
        androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode = v0; // static int
        return;
    }

     void AppCompatDelegate() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.appcompat.app.AppCompatDelegate create(android.app.Activity p0, androidx.appcompat.app.AppCompatCallback p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl();
        // virtual: android.app.Activity.getWindow -> android.view.Window
        result = android.app.Activity.getWindow(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl(v2, v1, v3); */ androidx.appcompat.app.AppCompatDelegateImpl.<init>(v0, v2, v1, v3);
        return v0;
    }

    public static androidx.appcompat.app.AppCompatDelegate create(android.app.Dialog p0, androidx.appcompat.app.AppCompatCallback p1) {
        v3 = p0;
        v4 = p1;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl();
        // virtual: android.app.Dialog.getContext -> android.content.Context
        result = android.app.Dialog.getContext(v3);
        v1 = result;
        // virtual: android.app.Dialog.getWindow -> android.view.Window
        result = android.app.Dialog.getWindow(v3);
        v2 = result;
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl(v1, v2, v4); */ androidx.appcompat.app.AppCompatDelegateImpl.<init>(v0, v1, v2, v4);
        return v0;
    }

    public static androidx.appcompat.app.AppCompatDelegate create(android.content.Context p0, android.view.Window p1, androidx.appcompat.app.AppCompatCallback p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl();
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl(v1, v2, v3); */ androidx.appcompat.app.AppCompatDelegateImpl.<init>(v0, v1, v2, v3);
        return v0;
    }

    public static int getDefaultNightMode() {
        v0 = androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode; // static int
        return v0;
    }

    public static boolean isCompatVectorFromResourcesEnabled() {
        // static: androidx.appcompat.widget.VectorEnabledTintResources.isCompatVectorFromResourcesEnabled -> boolean
        result = androidx.appcompat.widget.VectorEnabledTintResources.isCompatVectorFromResourcesEnabled();
        v0 = result;
        return v0;
    }

    public static void setCompatVectorFromResourcesEnabled(boolean p0) {
        v0 = p0;
        androidx.appcompat.widget.VectorEnabledTintResources.setCompatVectorFromResourcesEnabled(v0);
        return;
    }

    public static void setDefaultNightMode(int p0) {
        v2 = p0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = "AppCompatDelegate";
        v1 = "setDefaultNightMode() called with an unknown mode";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v1);
        goto L_0024;
        androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode = v2; // static int
        return;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0 = exception;
        v0 = exception;
        v0 = exception;
        v0 = exception;
    }

    public abstract void setLogo(int p0);

    public abstract void setLogo(android.graphics.drawable.Drawable p0);

    public abstract void setNavigationContentDescription(int p0);

    public abstract void setNavigationContentDescription(java.lang.CharSequence p0);

    public abstract void setNavigationIcon(android.graphics.drawable.Drawable p0);

    public abstract void setNavigationMode(int p0);

    public abstract void setSubtitle(java.lang.CharSequence p0);

    public abstract void setTitle(java.lang.CharSequence p0);

    public abstract void setTitleInt(java.lang.CharSequence p0);

    public abstract void setVisibility(int p0);

    public abstract void setWindowTitle(java.lang.CharSequence p0);

    public abstract androidx.core.view.ViewPropertyAnimatorCompat setupAnimatorToVisibility(int p0, long p1);

    public abstract boolean showOverflowMenu();

    public abstract void updateHomeAccessibility();

    public abstract void updateNavigationIcon();

    public abstract void updateToolbarLogo();

    public abstract void AppCompatDelegate();

    public abstract void setTooltipText(android.view.View p0, java.lang.CharSequence p1);

    public abstract void AppCompatDelegate(androidx.appcompat.widget.TooltipCompatHandler p0);

    public abstract void run();

    public abstract void run();

    static {
    }

    public abstract void AppCompatDelegate(android.view.View p0, java.lang.CharSequence p1);

    public abstract void clearAnchorPos();

    public abstract void hide();

    public abstract boolean onHover(android.view.View p0, android.view.MotionEvent p1);

    public abstract boolean onLongClick(android.view.View p0);

    public abstract void onViewAttachedToWindow(android.view.View p0);

}
