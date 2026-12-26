package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AppCompatActivity;
public class AppCompatActivity extends androidx.fragment.app.FragmentActivity implements androidx.appcompat.app.AppCompatCallback, androidx.core.app.TaskStackBuilder$SupportParentable, androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider {


    // --- Instance Fields ---
    private androidx.appcompat.app.AppCompatDelegate mDelegate;
    private android.content.res.Resources mResources;
    private int mThemeId;

    public void AppCompatActivity() {
        v1 = this;
        v1 = /* new androidx.fragment.app.FragmentActivity(); */ androidx.fragment.app.FragmentActivity.<init>(v1);
        v0 = 0;
        v1.mThemeId = v0; // int
        return;
    }

    private boolean performMenuItemShortcut(int p0, android.view.KeyEvent p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 >= v1) goto L_0088;
        // virtual: android.view.KeyEvent.isCtrlPressed -> boolean
        result = android.view.KeyEvent.isCtrlPressed(v5);
        v0 = result;
        if (v0 != null) goto L_0088;
        // virtual: android.view.KeyEvent.getMetaState -> int
        result = android.view.KeyEvent.getMetaState(v5);
        v0 = result;
        // static: android.view.KeyEvent.metaStateHasNoModifiers -> boolean
        result = android.view.KeyEvent.metaStateHasNoModifiers(v0);
        v0 = result;
        if (v0 != null) goto L_0088;
        // virtual: android.view.KeyEvent.getRepeatCount -> int
        result = android.view.KeyEvent.getRepeatCount(v5);
        v0 = result;
        if (v0 != null) goto L_0088;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v5);
        v0 = result;
        // static: android.view.KeyEvent.isModifierKey -> boolean
        result = android.view.KeyEvent.isModifierKey(v0);
        v0 = result;
        if (v0 != null) goto L_0088;
        // virtual: androidx.appcompat.app.AppCompatActivity.getWindow -> android.view.Window
        result = androidx.appcompat.app.AppCompatActivity.getWindow(v3);
        v0 = result;
        if (v0 == null) goto L_0088;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v1 = result;
        if (v1 == null) goto L_0088;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v1 = result;
        // virtual: android.view.View.dispatchKeyShortcutEvent -> boolean
        result = android.view.View.dispatchKeyShortcutEvent(v1, v5);
        v2 = result;
        if (v2 == null) goto L_0088;
        v2 = 1;
        return v2;
        v0 = 0;
        return v0;
    }

    public void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.addContentView(v0, v2, v3);
        return;
    }

    public void onMeasure(int p0, int p1) {
        v3 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatActivity.getSupportActionBar(v3);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatActivity.getWindow -> android.view.Window
        result = androidx.appcompat.app.AppCompatActivity.getWindow(v3);
        v1 = result;
        v2 = 0;
        // virtual: android.view.Window.hasFeature -> boolean
        result = android.view.Window.hasFeature(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0038;
        if (v0 == null) goto L_0032;
        // virtual: androidx.appcompat.app.ActionBar.closeOptionsMenu -> boolean
        result = androidx.appcompat.app.ActionBar.closeOptionsMenu(v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        androidx.fragment.app.FragmentActivity.closeOptionsMenu(v3);
        return;
    }

    public void onRestoreInstanceState(android.os.Parcelable p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v4);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatActivity.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatActivity.getSupportActionBar(v3);
        v1 = result;
        v2 = 82;
        if (v0 != v2) goto L_0034;
        if (v1 == null) goto L_0034;
        // virtual: androidx.appcompat.app.ActionBar.onMenuKeyEvent -> boolean
        result = androidx.appcompat.app.ActionBar.onMenuKeyEvent(v1, v4);
        v2 = result;
        if (v2 == null) goto L_0034;
        v2 = 1;
        return v2;
        // super: androidx.fragment.app.FragmentActivity.dispatchKeyEvent -> boolean
        result = androidx.fragment.app.FragmentActivity.dispatchKeyEvent(v3, v4);
        v2 = result;
        return v2;
    }

    public void onRtlPropertiesChanged(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.findViewById -> android.view.View
        result = androidx.appcompat.app.AppCompatDelegate.findViewById(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        v1 = this;
        v0 = v1.mDelegate; // androidx.appcompat.app.AppCompatDelegate
        if (v0 != null) goto L_0018;
        // static: androidx.appcompat.app.AppCompatDelegate.create -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatDelegate.create(v1, v1);
        v0 = result;
        v1.mDelegate = v0; // androidx.appcompat.app.AppCompatDelegate
        v0 = v1.mDelegate; // androidx.appcompat.app.AppCompatDelegate
        return v0;
    }

    public boolean post(java.lang.Runnable p0) {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.getDrawerToggleDelegate -> androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        result = androidx.appcompat.app.AppCompatDelegate.getDrawerToggleDelegate(v0);
        v0 = result;
        return v0;
    }

    public void postShowOverflowMenu() {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.getMenuInflater -> android.view.MenuInflater
        result = androidx.appcompat.app.AppCompatDelegate.getMenuInflater(v0);
        v0 = result;
        return v0;
    }

    public boolean removeCallbacks(java.lang.Runnable p0) {
        v2 = this;
        v0 = v2.mResources; // android.content.res.Resources
        if (v0 != null) goto L_002e;
        // static: androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed -> boolean
        result = androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
        v0 = result;
        if (v0 == null) goto L_002e;
        v0 = new androidx.appcompat.widget.VectorEnabledTintResources();
        // super: androidx.fragment.app.FragmentActivity.getResources -> android.content.res.Resources
        result = androidx.fragment.app.FragmentActivity.getResources(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.VectorEnabledTintResources(v2, v1); */ androidx.appcompat.widget.VectorEnabledTintResources.<init>(v0, v2, v1);
        v2.mResources = v0; // android.content.res.Resources
        v0 = v2.mResources; // android.content.res.Resources
        if (v0 != null) goto L_003e;
        // super: androidx.fragment.app.FragmentActivity.getResources -> android.content.res.Resources
        result = androidx.fragment.app.FragmentActivity.getResources(v2);
        v0 = result;
        return v0;
    }

    public void removeChildrenForExpandedActionView() {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegate.getSupportActionBar(v0);
        v0 = result;
        return v0;
    }

    public void removeView(android.view.View p0) {
        v1 = this;
        // static: androidx.core.app.NavUtils.getParentActivityIntent -> android.content.Intent
        result = androidx.core.app.NavUtils.getParentActivityIntent(v1);
        v0 = result;
        return v0;
    }

    public void requestLayout() {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.invalidateOptionsMenu(v0);
        return;
    }

    public void restoreHierarchyState(android.util.SparseArray p0) {
        v2 = this;
        v3 = p0;
        androidx.fragment.app.FragmentActivity.onConfigurationChanged(v2, v3);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v2);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onConfigurationChanged(v0, v3);
        v0 = v2.mResources; // android.content.res.Resources
        if (v0 == null) goto L_003e;
        // super: androidx.fragment.app.FragmentActivity.getResources -> android.content.res.Resources
        result = androidx.fragment.app.FragmentActivity.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v1 = v2.mResources; // android.content.res.Resources
        android.content.res.Resources.updateConfiguration(v1, v3, v0);
        return;
    }

    public void saveHierarchyState(android.util.SparseArray p0) {
        v0 = this;
        androidx.appcompat.app.AppCompatActivity.onSupportContentChanged(v0);
        return;
    }

    protected void setCollapsible(boolean p0) {
        v0 = 1284;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    public void setContentInsetEndWithActions(int p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.core.app.TaskStackBuilder.addParentStack -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.addParentStack(v1, v0);
        return;
    }

    protected void setContentInsetStartWithNavigation(int p0) {
        v1 = this;
        androidx.fragment.app.FragmentActivity.onDestroy(v1);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onDestroy(v0);
        return;
    }

    public void setContentInsetsAbsolute(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // direct: androidx.appcompat.app.AppCompatActivity.performMenuItemShortcut -> boolean
        result = androidx.appcompat.app.AppCompatActivity.performMenuItemShortcut(v1, v2, v3);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        return v0;
        // super: androidx.fragment.app.FragmentActivity.onKeyDown -> boolean
        result = androidx.fragment.app.FragmentActivity.onKeyDown(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public final void setContentInsetsRelative(int p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // super: androidx.fragment.app.FragmentActivity.onMenuItemSelected -> boolean
        result = androidx.fragment.app.FragmentActivity.onMenuItemSelected(v3, v4, v5);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        return v0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatActivity.getSupportActionBar(v3);
        v0 = result;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v5);
        v1 = result;
        v2 = 16908332;
        if (v1 != v2) goto L_0054;
        if (v0 == null) goto L_0054;
        // virtual: androidx.appcompat.app.ActionBar.getDisplayOptions -> int
        result = androidx.appcompat.app.ActionBar.getDisplayOptions(v0);
        v1 = result;
        v1 = v1 & 4;
        if (v1 == null) goto L_0054;
        // virtual: androidx.appcompat.app.AppCompatActivity.onSupportNavigateUp -> boolean
        result = androidx.appcompat.app.AppCompatActivity.onSupportNavigateUp(v3);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public void setLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // super: androidx.fragment.app.FragmentActivity.onMenuOpened -> boolean
        result = androidx.fragment.app.FragmentActivity.onMenuOpened(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void setLogo(int p0) {
        v0 = this;
        v1 = p0;
        v2 = v8;
        androidx.fragment.app.FragmentActivity.onPanelClosed(v0, v1, v2);
        return;
    }

    protected void setLogo(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        androidx.fragment.app.FragmentActivity.onPostCreate(v1, v2);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onPostCreate(v0, v2);
        return;
    }

    protected void setLogoDescription(int p0) {
        v1 = this;
        androidx.fragment.app.FragmentActivity.onPostResume(v1);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onPostResume(v0);
        return;
    }

    public void setLogoDescription(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    protected void setMeasuredDimension(int p0, int p1) {
        v1 = this;
        v2 = p0;
        androidx.fragment.app.FragmentActivity.onSaveInstanceState(v1, v2);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onSaveInstanceState(v0, v2);
        return;
    }

    protected void setMenu(androidx.appcompat.view.menu.MenuBuilder p0, androidx.appcompat.widget.ActionMenuPresenter p1) {
        v1 = this;
        androidx.fragment.app.FragmentActivity.onStart(v1);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onStart(v0);
        return;
    }

    protected void setMenuCallbacks(androidx.appcompat.view.menu.MenuPresenter$Callback p0, androidx.appcompat.view.menu.MenuBuilder$Callback p1) {
        v1 = this;
        androidx.fragment.app.FragmentActivity.onStop(v1);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.onStop(v0);
        return;
    }

    public void setNavigationContentDescription(int p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setNavigationContentDescription(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setNavigationIcon(int p0) {
        v0 = this;
        return;
    }

    public void setNavigationIcon(android.graphics.drawable.Drawable p0) {
        v3 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getSupportParentActivityIntent -> android.content.Intent
        result = androidx.appcompat.app.AppCompatActivity.getSupportParentActivityIntent(v3);
        v0 = result;
        if (v0 == null) goto L_0052;
        // virtual: androidx.appcompat.app.AppCompatActivity.supportShouldUpRecreateTask -> boolean
        result = androidx.appcompat.app.AppCompatActivity.supportShouldUpRecreateTask(v3, v0);
        v1 = result;
        if (v1 == null) goto L_0048;
        // static: androidx.core.app.TaskStackBuilder.create -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.create(v3);
        v1 = result;
        androidx.appcompat.app.AppCompatActivity.onCreateSupportNavigateUpTaskStack(v3, v1);
        androidx.appcompat.app.AppCompatActivity.onPrepareSupportNavigateUpTaskStack(v3, v1);
        androidx.core.app.TaskStackBuilder.startActivities(v1);
        androidx.core.app.ActivityCompat.finishAffinity(v3);
        goto L_0046;
        v2 = exception;
        androidx.appcompat.app.AppCompatActivity.finish(v3);
        goto L_004e;
        androidx.appcompat.app.AppCompatActivity.supportNavigateUpTo(v3, v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    protected void setNavigationOnClickListener(android.view.View$OnClickListener p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        androidx.fragment.app.FragmentActivity.onTitleChanged(v1, v2, v3);
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setTitle(v0, v2);
        return;
    }

    public void setOnMenuItemClickListener(androidx.appcompat.widget.Toolbar$OnMenuItemClickListener p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    public void setOverflowIcon(android.graphics.drawable.Drawable p0) {
        v3 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatActivity.getSupportActionBar(v3);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatActivity.getWindow -> android.view.Window
        result = androidx.appcompat.app.AppCompatActivity.getWindow(v3);
        v1 = result;
        v2 = 0;
        // virtual: android.view.Window.hasFeature -> boolean
        result = android.view.Window.hasFeature(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0038;
        if (v0 == null) goto L_0032;
        // virtual: androidx.appcompat.app.ActionBar.openOptionsMenu -> boolean
        result = androidx.appcompat.app.ActionBar.openOptionsMenu(v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        androidx.fragment.app.FragmentActivity.openOptionsMenu(v3);
        return;
    }

    public void setSubtitle(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setContentView(v0, v2);
        return;
    }

    public void setSubtitle(java.lang.CharSequence p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setContentView(v0, v2);
        return;
    }

    public void setSubtitleTextAppearance(android.content.Context p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setContentView(v0, v2, v3);
        return;
    }

    public void setSubtitleTextColor(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.setSupportActionBar(v0, v2);
        return;
    }

    public void setTitle(int p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setTitle(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setTitleMargin(int p0, int p1, int p2, int p3) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setTitleMarginBottom(int p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setTitleMarginEnd(int p0) {
        v0 = this;
        v1 = p0;
        androidx.fragment.app.FragmentActivity.setTheme(v0, v1);
        v0.mThemeId = v1; // int
        return;
    }

    public void setTitleMarginStart(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.startSupportActionMode -> androidx.appcompat.view.ActionMode
        result = androidx.appcompat.app.AppCompatDelegate.startSupportActionMode(v0, v2);
        v0 = result;
        return v0;
    }

    public void setTitleMarginTop(int p0) {
        v1 = this;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegate.invalidateOptionsMenu(v0);
        return;
    }

    public void setTitleTextAppearance(android.content.Context p0, int p1) {
        v0 = this;
        v1 = p0;
        androidx.core.app.NavUtils.navigateUpTo(v0, v1);
        return;
    }

    public void setTitleTextColor(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.app.AppCompatActivity.getDelegate -> androidx.appcompat.app.AppCompatDelegate
        result = androidx.appcompat.app.AppCompatActivity.getDelegate(v1);
        v0 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegate.requestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDelegate.requestWindowFeature(v0, v2);
        v0 = result;
        return v0;
    }

    public void setVisibility(int p0) {
        v1 = this;
        v2 = p0;
        // static: androidx.core.app.NavUtils.shouldUpRecreateTask -> boolean
        result = androidx.core.app.NavUtils.shouldUpRecreateTask(v1, v2);
        v0 = result;
        return v0;
    }

}
