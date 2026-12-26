package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/ActionBarDrawerToggle;
public class ActionBarDrawerToggle implements androidx.drawerlayout.widget.DrawerLayout$DrawerListener {


    // --- Instance Fields ---
    private final androidx.appcompat.app.ActionBarDrawerToggle$Delegate mActivityImpl;
    private final int mCloseDrawerContentDescRes;
     boolean mDrawerIndicatorEnabled;
    private final androidx.drawerlayout.widget.DrawerLayout mDrawerLayout;
    private boolean mDrawerSlideAnimationEnabled;
    private boolean mHasCustomUpIndicator;
    private android.graphics.drawable.Drawable mHomeAsUpIndicator;
    private final int mOpenDrawerContentDescRes;
    private androidx.appcompat.graphics.drawable.DrawerArrowDrawable mSlider;
     android.view.View$OnClickListener mToolbarNavigationClickListener;
    private boolean mWarnedForDisplayHomeAsUp;

     void ActionBarDrawerToggle(android.app.Activity p0, androidx.appcompat.widget.Toolbar p1, androidx.drawerlayout.widget.DrawerLayout p2, androidx.appcompat.graphics.drawable.DrawerArrowDrawable p3, int p4, int p5) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 1;
        v2.mDrawerSlideAnimationEnabled = v0; // boolean
        v2.mDrawerIndicatorEnabled = v0; // boolean
        v0 = 0;
        v2.mWarnedForDisplayHomeAsUp = v0; // boolean
        if (v4 == null) goto L_0056;
        v0 = new androidx.appcompat.app.ActionBarDrawerToggle$ToolbarCompatDelegate();
        v0 = /* new androidx.appcompat.app.ActionBarDrawerToggle$ToolbarCompatDelegate(v4); */ androidx.appcompat.app.ActionBarDrawerToggle$ToolbarCompatDelegate.<init>(v0, v4);
        v2.mActivityImpl = v0; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        v0 = new androidx.appcompat.app.ActionBarDrawerToggle$1();
        v0 = /* new androidx.appcompat.app.ActionBarDrawerToggle$1(v2); */ androidx.appcompat.app.ActionBarDrawerToggle$1.<init>(v0, v2);
        androidx.appcompat.widget.Toolbar.setNavigationOnClickListener(v4, v0);
        goto L_0080;
        v0 = (v3 instanceof androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider) ? 1 : 0;
        if (v0 == null) goto L_0072;
        v0 = v3;
        v0 = (androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider) v0;
        // interface: androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider.getDrawerToggleDelegate -> androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        result = androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider.getDrawerToggleDelegate(v0);
        v0 = result;
        v2.mActivityImpl = v0; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        goto L_0080;
        v0 = new androidx.appcompat.app.ActionBarDrawerToggle$FrameworkActionBarDelegate();
        v0 = /* new androidx.appcompat.app.ActionBarDrawerToggle$FrameworkActionBarDelegate(v3); */ androidx.appcompat.app.ActionBarDrawerToggle$FrameworkActionBarDelegate.<init>(v0, v3);
        v2.mActivityImpl = v0; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        v2.mDrawerLayout = v5; // androidx.drawerlayout.widget.DrawerLayout
        v2.mOpenDrawerContentDescRes = v7; // int
        v2.mCloseDrawerContentDescRes = v8; // int
        if (v6 != null) goto L_00ac;
        v0 = new androidx.appcompat.graphics.drawable.DrawerArrowDrawable();
        v1 = v2.mActivityImpl; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        // interface: androidx.appcompat.app.ActionBarDrawerToggle$Delegate.getActionBarThemedContext -> android.content.Context
        result = androidx.appcompat.app.ActionBarDrawerToggle$Delegate.getActionBarThemedContext(v1);
        v1 = result;
        v0 = /* new androidx.appcompat.graphics.drawable.DrawerArrowDrawable(v1); */ androidx.appcompat.graphics.drawable.DrawerArrowDrawable.<init>(v0, v1);
        v2.mSlider = v0; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        goto L_00b0;
        v2.mSlider = v6; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        // virtual: androidx.appcompat.app.ActionBarDrawerToggle.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.appcompat.app.ActionBarDrawerToggle.getThemeUpIndicator(v2);
        v0 = result;
        v2.mHomeAsUpIndicator = v0; // android.graphics.drawable.Drawable
        return;
    }

    public void ActionBarDrawerToggle(android.app.Activity p0, androidx.drawerlayout.widget.DrawerLayout p1, int p2, int p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v2 = 0;
        v4 = 0;
        v0 = v7;
        v1 = v8;
        v3 = v9;
        v5 = v10;
        v6 = v11;
        androidx.appcompat.app.ActionBarDrawerToggle.<init>(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public void ActionBarDrawerToggle(android.app.Activity p0, androidx.drawerlayout.widget.DrawerLayout p1, androidx.appcompat.widget.Toolbar p2, int p3, int p4) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v4 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v10;
        v3 = v9;
        v5 = v11;
        v6 = v12;
        androidx.appcompat.app.ActionBarDrawerToggle.<init>(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    private void setPosition(float p0) {
        v2 = this;
        v3 = p0;
        v0 = 1.0f; // 0x3f800000
        v0 = cmpl-float(v3, v0);
        if (v0 != null) goto L_0022;
        v0 = v2.mSlider; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        v1 = 1;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setVerticalMirror(v0, v1);
        goto L_0038;
        v0 = 0;
        v0 = cmpl-float(v3, v0);
        if (v0 != null) goto L_0038;
        v0 = v2.mSlider; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        v1 = 0;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setVerticalMirror(v0, v1);
        v0 = v2.mSlider; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setProgress(v0, v3);
        return;
    }

    public void setIconifiedByDefault(boolean p0) {
        v1 = this;
        v0 = v1.mSlider; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        return v0;
    }

     void setImeOptions(int p0) {
        v1 = this;
        v0 = v1.mActivityImpl; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        // interface: androidx.appcompat.app.ActionBarDrawerToggle$Delegate.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.appcompat.app.ActionBarDrawerToggle$Delegate.getThemeUpIndicator(v0);
        v0 = result;
        return v0;
    }

    public void setInputType(int p0) {
        v1 = this;
        v0 = v1.mToolbarNavigationClickListener; // android.view.View$OnClickListener
        return v0;
    }

    public void setMaxWidth(int p0) {
        v1 = this;
        v0 = v1.mDrawerIndicatorEnabled; // boolean
        return v0;
    }

    public void setOnCloseListener(androidx.appcompat.widget.SearchView$OnCloseListener p0) {
        v1 = this;
        v0 = v1.mDrawerSlideAnimationEnabled; // boolean
        return v0;
    }

    public void setOnQueryTextFocusChangeListener(android.view.View$OnFocusChangeListener p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mHasCustomUpIndicator; // boolean
        if (v0 != null) goto L_001c;
        // virtual: androidx.appcompat.app.ActionBarDrawerToggle.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.appcompat.app.ActionBarDrawerToggle.getThemeUpIndicator(v1);
        v0 = result;
        v1.mHomeAsUpIndicator = v0; // android.graphics.drawable.Drawable
        androidx.appcompat.app.ActionBarDrawerToggle.syncState(v1);
        return;
    }

    public void setOnQueryTextListener(androidx.appcompat.widget.SearchView$OnQueryTextListener p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v1, v0);
        v0 = v1.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0022;
        v0 = v1.mOpenDrawerContentDescRes; // int
        androidx.appcompat.app.ActionBarDrawerToggle.setActionBarDescription(v1, v0);
        return;
    }

    public void setOnSearchClickListener(android.view.View$OnClickListener p0) {
        v1 = this;
        v2 = p0;
        v0 = 1.0f; // 0x3f800000
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v1, v0);
        v0 = v1.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0024;
        v0 = v1.mCloseDrawerContentDescRes; // int
        androidx.appcompat.app.ActionBarDrawerToggle.setActionBarDescription(v1, v0);
        return;
    }

    public void setOnSuggestionListener(androidx.appcompat.widget.SearchView$OnSuggestionListener p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mDrawerSlideAnimationEnabled; // boolean
        v1 = 0;
        if (v0 == null) goto L_0032;
        v0 = 1.0f; // 0x3f800000
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v1, v4);
        v1 = result;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v2, v0);
        goto L_0038;
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v2, v1);
        return;
    }

    public void setQuery(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setQuery(java.lang.CharSequence p0, boolean p1) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0030;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v3);
        v0 = result;
        v1 = 16908332;
        if (v0 != v1) goto L_0030;
        v0 = v2.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0030;
        androidx.appcompat.app.ActionBarDrawerToggle.toggle(v2);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

     void setQueryHint(java.lang.CharSequence p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mActivityImpl; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        androidx.appcompat.app.ActionBarDrawerToggle$Delegate.setActionBarDescription(v0, v2);
        return;
    }

     void setQueryRefinementEnabled(boolean p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mWarnedForDisplayHomeAsUp; // boolean
        if (v0 != null) goto L_003c;
        v0 = v2.mActivityImpl; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        // interface: androidx.appcompat.app.ActionBarDrawerToggle$Delegate.isNavigationVisible -> boolean
        result = androidx.appcompat.app.ActionBarDrawerToggle$Delegate.isNavigationVisible(v0);
        v0 = result;
        if (v0 != null) goto L_003c;
        v0 = "ActionBarDrawerToggle";
        v1 = "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        v0 = 1;
        v2.mWarnedForDisplayHomeAsUp = v0; // boolean
        v0 = v2.mActivityImpl; // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        androidx.appcompat.app.ActionBarDrawerToggle$Delegate.setActionBarUpIndicator(v0, v3, v4);
        return;
    }

    public void setSearchableInfo(android.app.SearchableInfo p0) {
        v0 = this;
        v1 = p0;
        v0.mSlider = v1; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        androidx.appcompat.app.ActionBarDrawerToggle.syncState(v0);
        return;
    }

    public void setSubmitButtonEnabled(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mDrawerIndicatorEnabled; // boolean
        if (v4 == v0) goto L_0050;
        if (v4 == null) goto L_0040;
        v0 = v3.mSlider; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        v1 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        v2 = 8388611;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0034;
        v1 = v3.mCloseDrawerContentDescRes; // int
        goto L_0038;
        v1 = v3.mOpenDrawerContentDescRes; // int
        androidx.appcompat.app.ActionBarDrawerToggle.setActionBarUpIndicator(v3, v0, v1);
        goto L_004c;
        v0 = v3.mHomeAsUpIndicator; // android.graphics.drawable.Drawable
        v1 = 0;
        androidx.appcompat.app.ActionBarDrawerToggle.setActionBarUpIndicator(v3, v0, v1);
        v3.mDrawerIndicatorEnabled = v4; // boolean
        return;
    }

    public void setSuggestionsAdapter(androidx.cursoradapter.widget.CursorAdapter p0) {
        v1 = this;
        v2 = p0;
        v1.mDrawerSlideAnimationEnabled = v2; // boolean
        if (v2 != null) goto L_0018;
        v0 = 0;
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v1, v0);
        return;
    }

    public void setTouchDelegate(android.view.TouchDelegate p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        if (v3 == null) goto L_0022;
        v1 = v2.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getResources -> android.content.res.Resources
        result = androidx.drawerlayout.widget.DrawerLayout.getResources(v1);
        v1 = result;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v1, v3);
        v0 = result;
        androidx.appcompat.app.ActionBarDrawerToggle.setHomeAsUpIndicator(v2, v0);
        return;
    }

    public void updateCloseButton() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 != null) goto L_0020;
        // virtual: androidx.appcompat.app.ActionBarDrawerToggle.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.appcompat.app.ActionBarDrawerToggle.getThemeUpIndicator(v2);
        v1 = result;
        v2.mHomeAsUpIndicator = v1; // android.graphics.drawable.Drawable
        v2.mHasCustomUpIndicator = v0; // boolean
        goto L_002a;
        v2.mHomeAsUpIndicator = v3; // android.graphics.drawable.Drawable
        v1 = 1;
        v2.mHasCustomUpIndicator = v1; // boolean
        v1 = v2.mDrawerIndicatorEnabled; // boolean
        if (v1 != null) goto L_003c;
        v1 = v2.mHomeAsUpIndicator; // android.graphics.drawable.Drawable
        androidx.appcompat.app.ActionBarDrawerToggle.setActionBarUpIndicator(v2, v1, v0);
        return;
    }

    public void updateQueryHint() {
        v0 = this;
        v1 = v6;
        v0.mToolbarNavigationClickListener = v1; // android.view.View$OnClickListener
        return;
    }

    public void updateSearchAutoComplete() {
        v3 = this;
        v0 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        v1 = 8388611;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = 1.0f; // 0x3f800000
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v3, v0);
        goto L_002e;
        v0 = 0;
        androidx.appcompat.app.ActionBarDrawerToggle.setPosition(v3, v0);
        v0 = v3.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_005a;
        v0 = v3.mSlider; // androidx.appcompat.graphics.drawable.DrawerArrowDrawable
        v2 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v2, v1);
        v1 = result;
        if (v1 == null) goto L_0050;
        v1 = v3.mCloseDrawerContentDescRes; // int
        goto L_0054;
        v1 = v3.mOpenDrawerContentDescRes; // int
        androidx.appcompat.app.ActionBarDrawerToggle.setActionBarUpIndicator(v3, v0, v1);
        return;
    }

     void updateSubmitArea() {
        v3 = this;
        v0 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        v1 = 8388611;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode -> int
        result = androidx.drawerlayout.widget.DrawerLayout.getDrawerLockMode(v0, v1);
        v0 = result;
        v2 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible(v2, v1);
        v2 = result;
        if (v2 == null) goto L_0038;
        v2 = 2;
        if (v0 == v2) goto L_0038;
        v2 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        androidx.drawerlayout.widget.DrawerLayout.closeDrawer(v2, v1);
        goto L_0048;
        v2 = 1;
        if (v0 == v2) goto L_0048;
        v2 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v2, v1);
        return;
    }

}
