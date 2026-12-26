package androidx.legacy.app;

// Decompiled from: Landroidx/legacy/app/ActionBarDrawerToggle;
public class ActionBarDrawerToggle implements androidx.drawerlayout.widget.DrawerLayout$DrawerListener {

    // --- Static Fields ---
    private static final int ID_HOME;
    private static java.lang.String TAG;
    private static final int[] THEME_ATTRS;
    private static final float TOGGLE_DRAWABLE_OFFSET;

    // --- Instance Fields ---
    final android.app.Activity mActivity;
    private final androidx.legacy.app.ActionBarDrawerToggle$Delegate mActivityImpl;
    private final int mCloseDrawerContentDescRes;
    private android.graphics.drawable.Drawable mDrawerImage;
    private final int mDrawerImageResource;
    private boolean mDrawerIndicatorEnabled;
    private final androidx.drawerlayout.widget.DrawerLayout mDrawerLayout;
    private boolean mHasCustomUpIndicator;
    private android.graphics.drawable.Drawable mHomeAsUpIndicator;
    private final int mOpenDrawerContentDescRes;
    private androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo mSetIndicatorInfo;
    private androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable mSlider;

    static {
        v0 = "ActionBarDrawerToggle";
        androidx.legacy.app.ActionBarDrawerToggle.TAG = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843531;
        v0[v0] = v2;
        androidx.legacy.app.ActionBarDrawerToggle.THEME_ATTRS = v0; // static int[]
        return;
    }

    public void ActionBarDrawerToggle(android.app.Activity p0, androidx.drawerlayout.widget.DrawerLayout p1, int p2, int p3, int p4) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        // static: androidx.legacy.app.ActionBarDrawerToggle.assumeMaterial -> boolean
        result = androidx.legacy.app.ActionBarDrawerToggle.assumeMaterial(v9);
        v0 = result;
        v4 = v0 ^ 1;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v5 = v11;
        v6 = v12;
        v7 = v13;
        androidx.legacy.app.ActionBarDrawerToggle.<init>(v1, v2, v3, v4, v5, v6, v7);
        return;
    }

    public void ActionBarDrawerToggle(android.app.Activity p0, androidx.drawerlayout.widget.DrawerLayout p1, boolean p2, int p3, int p4, int p5) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 1;
        v2.mDrawerIndicatorEnabled = v0; // boolean
        v2.mActivity = v3; // android.app.Activity
        v0 = (v3 instanceof androidx.legacy.app.ActionBarDrawerToggle$DelegateProvider) ? 1 : 0;
        if (v0 == null) goto L_0048;
        v0 = v3;
        v0 = (androidx.legacy.app.ActionBarDrawerToggle$DelegateProvider) v0;
        // interface: androidx.legacy.app.ActionBarDrawerToggle$DelegateProvider.getDrawerToggleDelegate -> androidx.legacy.app.ActionBarDrawerToggle$Delegate
        result = androidx.legacy.app.ActionBarDrawerToggle$DelegateProvider.getDrawerToggleDelegate(v0);
        v0 = result;
        v2.mActivityImpl = v0; // androidx.legacy.app.ActionBarDrawerToggle$Delegate
        goto L_004e;
        v0 = 0;
        v2.mActivityImpl = v0; // androidx.legacy.app.ActionBarDrawerToggle$Delegate
        v2.mDrawerLayout = v4; // androidx.drawerlayout.widget.DrawerLayout
        v2.mDrawerImageResource = v6; // int
        v2.mOpenDrawerContentDescRes = v7; // int
        v2.mCloseDrawerContentDescRes = v8; // int
        // direct: androidx.legacy.app.ActionBarDrawerToggle.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.legacy.app.ActionBarDrawerToggle.getThemeUpIndicator(v2);
        v0 = result;
        v2.mHomeAsUpIndicator = v0; // android.graphics.drawable.Drawable
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v3, v6);
        v0 = result;
        v2.mDrawerImage = v0; // android.graphics.drawable.Drawable
        v0 = new androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable();
        v1 = v2.mDrawerImage; // android.graphics.drawable.Drawable
        v0 = /* new androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable(v2, v1); */ androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.<init>(v0, v2, v1);
        v2.mSlider = v0; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        if (v5 == null) goto L_0094;
        v1 = 1051372203;
        goto L_0096;
        v1 = 0;
        androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.setOffset(v0, v1);
        return;
    }

    private static boolean assumeMaterial(android.content.Context p0) {
        v2 = p0;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v2);
        v0 = result;
        v0 = v0.targetSdkVersion; // int
        v1 = 21;
        if (v0 < v1) goto L_0024;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 < v1) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    private android.graphics.drawable.Drawable getThemeUpIndicator() {
        v6 = this;
        v0 = v6.mActivityImpl; // androidx.legacy.app.ActionBarDrawerToggle$Delegate
        if (v0 == null) goto L_0016;
        // interface: androidx.legacy.app.ActionBarDrawerToggle$Delegate.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.legacy.app.ActionBarDrawerToggle$Delegate.getThemeUpIndicator(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        v2 = 0;
        if (v0 < v1) goto L_0066;
        v0 = v6.mActivity; // android.app.Activity
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v0);
        v0 = result;
        if (v0 == null) goto L_003e;
        // virtual: android.app.ActionBar.getThemedContext -> android.content.Context
        result = android.app.ActionBar.getThemedContext(v0);
        v1 = result;
        goto L_0042;
        v1 = v6.mActivity; // android.app.Activity
        v3 = 0;
        v4 = androidx.legacy.app.ActionBarDrawerToggle.THEME_ATTRS; // static int[]
        v5 = 16843470;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v1, v3, v4, v5, v2);
        v3 = result;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v3, v2);
        v2 = result;
        android.content.res.TypedArray.recycle(v3);
        return v2;
        v0 = v6.mActivity; // android.app.Activity
        v1 = androidx.legacy.app.ActionBarDrawerToggle.THEME_ATTRS; // static int[]
        // virtual: android.app.Activity.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.app.Activity.obtainStyledAttributes(v0, v1);
        v0 = result;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v0, v2);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        return v1;
    }

    private void setActionBarDescription(int p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mActivityImpl; // androidx.legacy.app.ActionBarDrawerToggle$Delegate
        if (v0 == null) goto L_0018;
        androidx.legacy.app.ActionBarDrawerToggle$Delegate.setActionBarDescription(v0, v6);
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_003c;
        v0 = v5.mActivity; // android.app.Activity
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v0);
        v0 = result;
        if (v0 == null) goto L_003a;
        android.app.ActionBar.setHomeActionContentDescription(v0, v6);
        goto L_00b4;
        v0 = v5.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        if (v0 != null) goto L_0056;
        v0 = new androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo();
        v1 = v5.mActivity; // android.app.Activity
        v0 = /* new androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo(v1); */ androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo.<init>(v0, v1);
        v5.mSetIndicatorInfo = v0; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v0 = v5.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v0 = v0.mSetHomeAsUpIndicator; // java.lang.reflect.Method
        if (v0 == null) goto L_00b4;
        v0 = v5.mActivity; // android.app.Activity
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v0);
        v0 = result;
        v1 = v5.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v1 = v1.mSetHomeActionContentDescription; // java.lang.reflect.Method
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v1, v0, v2);
        // virtual: android.app.ActionBar.getSubtitle -> java.lang.CharSequence
        result = android.app.ActionBar.getSubtitle(v0);
        v1 = result;
        android.app.ActionBar.setSubtitle(v0, v1);
        goto L_00b4;
        v0 = exception;
        v1 = "ActionBarDrawerToggle";
        v2 = "Couldn't set content description via JB-MR2 API";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

    private void setActionBarUpIndicator(android.graphics.drawable.Drawable p0, int p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = v6.mActivityImpl; // androidx.legacy.app.ActionBarDrawerToggle$Delegate
        if (v0 == null) goto L_001c;
        androidx.legacy.app.ActionBarDrawerToggle$Delegate.setActionBarUpIndicator(v0, v7, v8);
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0046;
        v0 = v6.mActivity; // android.app.Activity
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v0);
        v0 = result;
        if (v0 == null) goto L_0044;
        android.app.ActionBar.setHomeAsUpIndicator(v0, v7);
        android.app.ActionBar.setHomeActionContentDescription(v0, v8);
        goto L_00f2;
        v0 = v6.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        if (v0 != null) goto L_0060;
        v0 = new androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo();
        v1 = v6.mActivity; // android.app.Activity
        v0 = /* new androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo(v1); */ androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo.<init>(v0, v1);
        v6.mSetIndicatorInfo = v0; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v0 = v6.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v0 = v0.mSetHomeAsUpIndicator; // java.lang.reflect.Method
        v1 = "ActionBarDrawerToggle";
        if (v0 == null) goto L_00ca;
        v0 = v6.mActivity; // android.app.Activity
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v0);
        v0 = result;
        v2 = v6.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v2 = v2.mSetHomeAsUpIndicator; // java.lang.reflect.Method
        v3 = 1;
        v4 = new java.lang.Object[v3];
        v5 = 0;
        v0[v4] = v7;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v0, v4);
        v2 = v6.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v2 = v2.mSetHomeActionContentDescription; // java.lang.reflect.Method
        v3 = new java.lang.Object[v3];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v4 = result;
        v0[v3] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v0, v3);
        goto L_00f2;
        v0 = exception;
        v2 = "Couldn't set home-as-up indicator via JB-MR2 API";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        goto L_00f2;
        v0 = v6.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v0 = v0.mUpIndicatorView; // android.widget.ImageView
        if (v0 == null) goto L_00e6;
        v0 = v6.mSetIndicatorInfo; // androidx.legacy.app.ActionBarDrawerToggle$SetIndicatorInfo
        v0 = v0.mUpIndicatorView; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v0, v7);
        goto L_00f2;
        v0 = "Couldn't set home-as-up indicator";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        return;
    }

    public void method_27432() {
        v1 = this;
        v0 = v1.mDrawerIndicatorEnabled; // boolean
        return v0;
    }

    public void method_27433() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHasCustomUpIndicator; // boolean
        if (v0 != null) goto L_001c;
        // direct: androidx.legacy.app.ActionBarDrawerToggle.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.legacy.app.ActionBarDrawerToggle.getThemeUpIndicator(v2);
        v0 = result;
        v2.mHomeAsUpIndicator = v0; // android.graphics.drawable.Drawable
        v0 = v2.mActivity; // android.app.Activity
        v1 = v2.mDrawerImageResource; // int
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v1);
        v0 = result;
        v2.mDrawerImage = v0; // android.graphics.drawable.Drawable
        androidx.legacy.app.ActionBarDrawerToggle.syncState(v2);
        return;
    }

    public void method_27434() {
        v2 = this;
        v3 = v8;
        v0 = v2.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        v1 = 0;
        androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.setPosition(v0, v1);
        v0 = v2.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0026;
        v0 = v2.mOpenDrawerContentDescRes; // int
        androidx.legacy.app.ActionBarDrawerToggle.setActionBarDescription(v2, v0);
        return;
    }

    public void method_27435() {
        v2 = this;
        v3 = v8;
        v0 = v2.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        v1 = 1.0f; // 0x3f800000
        androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.setPosition(v0, v1);
        v0 = v2.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0028;
        v0 = v2.mCloseDrawerContentDescRes; // int
        androidx.legacy.app.ActionBarDrawerToggle.setActionBarDescription(v2, v0);
        return;
    }

    public void method_27436() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        // virtual: androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.getPosition -> float
        result = androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.getPosition(v0);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v2 = 0.5f; // 0x3f000000
        v3 = cmpl-float(v6, v2);
        if (v3 <= 0) goto L_0044;
        v3 = 0;
        v2 = v6 - v2;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v3, v2);
        v2 = result;
        v2 = v2 * v1;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v2);
        v0 = result;
        goto L_0050;
        v1 = v1 * v6;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        v1 = v4.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.setPosition(v1, v0);
        return;
    }

    public void method_27437() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_27438() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0056;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v3);
        v0 = result;
        v1 = 16908332;
        if (v0 != v1) goto L_0056;
        v0 = v2.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0056;
        v0 = v2.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        v1 = 8388611;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerVisible(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0048;
        v0 = v2.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        androidx.drawerlayout.widget.DrawerLayout.closeDrawer(v0, v1);
        goto L_0052;
        v0 = v2.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        androidx.drawerlayout.widget.DrawerLayout.openDrawer(v0, v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_27441() {
        v3 = this;
        v4 = v9;
        v0 = v3.mDrawerIndicatorEnabled; // boolean
        if (v4 == v0) goto L_0050;
        if (v4 == null) goto L_0040;
        v0 = v3.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        v1 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        v2 = 8388611;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0034;
        v1 = v3.mCloseDrawerContentDescRes; // int
        goto L_0038;
        v1 = v3.mOpenDrawerContentDescRes; // int
        androidx.legacy.app.ActionBarDrawerToggle.setActionBarUpIndicator(v3, v0, v1);
        goto L_004c;
        v0 = v3.mHomeAsUpIndicator; // android.graphics.drawable.Drawable
        v1 = 0;
        androidx.legacy.app.ActionBarDrawerToggle.setActionBarUpIndicator(v3, v0, v1);
        v3.mDrawerIndicatorEnabled = v4; // boolean
        return;
    }

    public void method_27442() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 == null) goto L_001a;
        v1 = v2.mActivity; // android.app.Activity
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v1, v3);
        v0 = result;
        androidx.legacy.app.ActionBarDrawerToggle.setHomeAsUpIndicator(v2, v0);
        return;
    }

    public void method_27443() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 != null) goto L_0020;
        // direct: androidx.legacy.app.ActionBarDrawerToggle.getThemeUpIndicator -> android.graphics.drawable.Drawable
        result = androidx.legacy.app.ActionBarDrawerToggle.getThemeUpIndicator(v2);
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
        androidx.legacy.app.ActionBarDrawerToggle.setActionBarUpIndicator(v2, v1, v0);
        return;
    }

    public void method_27444() {
        v3 = this;
        v0 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        v1 = 8388611;
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v0, v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v3.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        v2 = 1.0f; // 0x3f800000
        androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.setPosition(v0, v2);
        goto L_0036;
        v0 = v3.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        v2 = 0;
        androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable.setPosition(v0, v2);
        v0 = v3.mDrawerIndicatorEnabled; // boolean
        if (v0 == null) goto L_0062;
        v0 = v3.mSlider; // androidx.legacy.app.ActionBarDrawerToggle$SlideDrawable
        v2 = v3.mDrawerLayout; // androidx.drawerlayout.widget.DrawerLayout
        // virtual: androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen -> boolean
        result = androidx.drawerlayout.widget.DrawerLayout.isDrawerOpen(v2, v1);
        v1 = result;
        if (v1 == null) goto L_0058;
        v1 = v3.mCloseDrawerContentDescRes; // int
        goto L_005c;
        v1 = v3.mOpenDrawerContentDescRes; // int
        androidx.legacy.app.ActionBarDrawerToggle.setActionBarUpIndicator(v3, v0, v1);
        return;
    }

}
