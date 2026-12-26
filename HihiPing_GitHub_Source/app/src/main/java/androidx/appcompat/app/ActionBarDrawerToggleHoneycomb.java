package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/ActionBarDrawerToggleHoneycomb;
 class ActionBarDrawerToggleHoneycomb {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static final int[] THEME_ATTRS;

    static {
        v0 = "ActionBarDrawerToggleHC";
        androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.TAG = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843531;
        v0[v0] = v2;
        androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.THEME_ATTRS = v0; // static int[]
        return;
    }

    private void ActionBarDrawerToggleHoneycomb() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.graphics.drawable.Drawable getThemeUpIndicator(android.app.Activity p0) {
        v2 = p0;
        v0 = androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.THEME_ATTRS; // static int[]
        // virtual: android.app.Activity.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.app.Activity.obtainStyledAttributes(v2, v0);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v0, v1);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        return v1;
    }

    public static androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo setActionBarDescription(androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo p0, android.app.Activity p1, int p2) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        if (v5 != null) goto L_001c;
        v0 = new androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo();
        v0 = /* new androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo(v6); */ androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo.<init>(v0, v6);
        v5 = v0;
        v0 = v5.setHomeAsUpIndicator; // java.lang.reflect.Method
        if (v0 == null) goto L_007a;
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v6);
        v0 = result;
        v1 = v5.setHomeActionContentDescription; // java.lang.reflect.Method
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v1, v0, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v1 > v2) goto L_0064;
        // virtual: android.app.ActionBar.getSubtitle -> java.lang.CharSequence
        result = android.app.ActionBar.getSubtitle(v0);
        v1 = result;
        android.app.ActionBar.setSubtitle(v0, v1);
        goto L_007a;
        v0 = exception;
        v1 = "ActionBarDrawerToggleHC";
        v2 = "Couldn't set content description via JB-MR2 API";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return v5;
    }

    public static androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo setActionBarUpIndicator(androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo p0, android.app.Activity p1, android.graphics.drawable.Drawable p2, int p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = new androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo();
        v0 = /* new androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo(v7); */ androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo.<init>(v0, v7);
        v6 = v0;
        v0 = v6.setHomeAsUpIndicator; // java.lang.reflect.Method
        v1 = "ActionBarDrawerToggleHC";
        if (v0 == null) goto L_0076;
        // virtual: android.app.Activity.getActionBar -> android.app.ActionBar
        result = android.app.Activity.getActionBar(v7);
        v0 = result;
        v2 = v6.setHomeAsUpIndicator; // java.lang.reflect.Method
        v3 = 1;
        v4 = new java.lang.Object[v3];
        v5 = 0;
        v0[v4] = v8;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v0, v4);
        v2 = v6.setHomeActionContentDescription; // java.lang.reflect.Method
        v3 = new java.lang.Object[v3];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v4 = result;
        v0[v3] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v0, v3);
        goto L_0096;
        v0 = exception;
        v2 = "Couldn't set home-as-up indicator via JB-MR2 API";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        goto L_0096;
        v0 = v6.upIndicatorView; // android.widget.ImageView
        if (v0 == null) goto L_008a;
        v0 = v6.upIndicatorView; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v0, v8);
        goto L_0096;
        v0 = "Couldn't set home-as-up indicator";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        return v6;
    }

}
