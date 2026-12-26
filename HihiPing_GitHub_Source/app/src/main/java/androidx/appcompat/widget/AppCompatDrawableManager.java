package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatDrawableManager;
public final class AppCompatDrawableManager {

    // --- Static Fields ---
    private static final int[] COLORFILTER_COLOR_BACKGROUND_MULTIPLY;
    private static final int[] COLORFILTER_COLOR_CONTROL_ACTIVATED;
    private static final int[] COLORFILTER_TINT_COLOR_CONTROL_NORMAL;
    private static final androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache COLOR_FILTER_CACHE;
    private static final boolean DEBUG;
    private static final android.graphics.PorterDuff$Mode DEFAULT_MODE;
    private static androidx.appcompat.widget.AppCompatDrawableManager INSTANCE;
    private static java.lang.String PLATFORM_VD_CLAZZ;
    private static java.lang.String SKIP_DRAWABLE_TAG;
    private static java.lang.String TAG;
    private static final int[] TINT_CHECKABLE_BUTTON_LIST;
    private static final int[] TINT_COLOR_CONTROL_NORMAL;
    private static final int[] TINT_COLOR_CONTROL_STATE_LIST;

    // --- Instance Fields ---
    private androidx.collection.ArrayMap mDelegates;
    private final java.util.WeakHashMap mDrawableCaches;
    private boolean mHasCheckedVectorDrawableSetup;
    private androidx.collection.SparseArrayCompat mKnownDrawableIdTags;
    private java.util.WeakHashMap mTintLists;
    private android.util.TypedValue mTypedValue;

    static {
        v0 = "android.graphics.drawable.VectorDrawable";
        androidx.appcompat.widget.AppCompatDrawableManager.PLATFORM_VD_CLAZZ = v0; // static java.lang.String
        v0 = "appcompat_skip_skip";
        androidx.appcompat.widget.AppCompatDrawableManager.SKIP_DRAWABLE_TAG = v0; // static java.lang.String
        v0 = "AppCompatDrawableManag";
        androidx.appcompat.widget.AppCompatDrawableManager.TAG = v0; // static java.lang.String
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE = v0; // static android.graphics.PorterDuff$Mode
        v0 = new androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache();
        v1 = 6;
        v0 = /* new androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache(v1); */ androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache.<init>(v0, v1);
        androidx.appcompat.widget.AppCompatDrawableManager.COLOR_FILTER_CACHE = v0; // static androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache
        v0 = 3;
        v2 = new int[v0];
        v3 = androidx.appcompat.R$drawable.abc_textfield_search_default_mtrl_alpha; // static int
        v4 = 0;
        v0[v2] = v3;
        v3 = androidx.appcompat.R$drawable.abc_textfield_default_mtrl_alpha; // static int
        v5 = 1;
        v0[v2] = v3;
        v3 = androidx.appcompat.R$drawable.abc_ab_share_pack_mtrl_alpha; // static int
        v6 = 2;
        v0[v2] = v3;
        androidx.appcompat.widget.AppCompatDrawableManager.COLORFILTER_TINT_COLOR_CONTROL_NORMAL = v2; // static int[]
        v2 = 7;
        v3 = new int[v2];
        v7 = androidx.appcompat.R$drawable.abc_ic_commit_search_api_mtrl_alpha; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_seekbar_tick_mark_material; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_ic_menu_share_mtrl_alpha; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_ic_menu_copy_mtrl_am_alpha; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_ic_menu_cut_mtrl_alpha; // static int
        v8 = 4;
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_ic_menu_selectall_mtrl_alpha; // static int
        v9 = 5;
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_ic_menu_paste_mtrl_am_alpha; // static int
        v0[v3] = v7;
        androidx.appcompat.widget.AppCompatDrawableManager.TINT_COLOR_CONTROL_NORMAL = v3; // static int[]
        v3 = 10;
        v3 = new int[v3];
        v7 = androidx.appcompat.R$drawable.abc_textfield_activated_mtrl_alpha; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_textfield_search_activated_mtrl_alpha; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_cab_background_top_mtrl_alpha; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_text_cursor_material; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_text_select_handle_left_mtrl_dark; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_text_select_handle_middle_mtrl_dark; // static int
        v0[v3] = v7;
        v7 = androidx.appcompat.R$drawable.abc_text_select_handle_right_mtrl_dark; // static int
        v0[v3] = v7;
        v1 = androidx.appcompat.R$drawable.abc_text_select_handle_left_mtrl_light; // static int
        v0[v3] = v1;
        v1 = androidx.appcompat.R$drawable.abc_text_select_handle_middle_mtrl_light; // static int
        v2 = 8;
        v0[v3] = v1;
        v1 = androidx.appcompat.R$drawable.abc_text_select_handle_right_mtrl_light; // static int
        v2 = 9;
        v0[v3] = v1;
        androidx.appcompat.widget.AppCompatDrawableManager.COLORFILTER_COLOR_CONTROL_ACTIVATED = v3; // static int[]
        v0 = new int[v0];
        v1 = androidx.appcompat.R$drawable.abc_popup_background_mtrl_mult; // static int
        v0[v0] = v1;
        v1 = androidx.appcompat.R$drawable.abc_cab_background_internal_bg; // static int
        v0[v0] = v1;
        v1 = androidx.appcompat.R$drawable.abc_menu_hardkey_panel_mtrl_mult; // static int
        v0[v0] = v1;
        androidx.appcompat.widget.AppCompatDrawableManager.COLORFILTER_COLOR_BACKGROUND_MULTIPLY = v0; // static int[]
        v0 = new int[v6];
        v1 = androidx.appcompat.R$drawable.abc_tab_indicator_material; // static int
        v0[v0] = v1;
        v1 = androidx.appcompat.R$drawable.abc_textfield_search_material; // static int
        v0[v0] = v1;
        androidx.appcompat.widget.AppCompatDrawableManager.TINT_COLOR_CONTROL_STATE_LIST = v0; // static int[]
        v0 = new int[v6];
        v1 = androidx.appcompat.R$drawable.abc_btn_check_material; // static int
        v0[v0] = v1;
        v1 = androidx.appcompat.R$drawable.abc_btn_radio_material; // static int
        v0[v0] = v1;
        androidx.appcompat.widget.AppCompatDrawableManager.TINT_CHECKABLE_BUTTON_LIST = v0; // static int[]
        return;
    }

    public void AppCompatDrawableManager() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new java.util.WeakHashMap();
        v1 = 0;
        v0 = /* new java.util.WeakHashMap(v1); */ java.util.WeakHashMap.<init>(v0, v1);
        v2.mDrawableCaches = v0; // java.util.WeakHashMap
        return;
    }

    private void addDelegate(java.lang.String p0, androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mDelegates; // androidx.collection.ArrayMap
        if (v0 != null) goto L_0022;
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1.mDelegates = v0; // androidx.collection.ArrayMap
        v0 = v1.mDelegates; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v0, v2, v3);
        return;
    }

    private boolean addDrawableToCache(android.content.Context p0, long p1, android.graphics.drawable.Drawable p2) {
        v3 = this;
        v4 = p0;
        v5 = v0;
        v7 = p2;
        synchronized (v3) {
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v7);
        v0 = result;
        if (v0 == null) goto L_005e;
        v1 = v3.mDrawableCaches; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v1, v4);
        v1 = result;
        v1 = (androidx.collection.LongSparseArray) v0;
        if (v1 != null) goto L_0048;
        v2 = new androidx.collection.LongSparseArray();
        v2 = /* new androidx.collection.LongSparseArray(); */ androidx.collection.LongSparseArray.<init>(v2);
        v1 = v2;
        v2 = v3.mDrawableCaches; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v2, v4, v1);
        v2 = new java.lang.ref.WeakReference();
        v2 = /* new java.lang.ref.WeakReference(v0); */ java.lang.ref.WeakReference.<init>(v2, v0);
        androidx.collection.LongSparseArray.put(v1, v5, v6, v2);
        v2 = 1;
        } // end synchronized v3
        return v2;
        v1 = 0;
        } // end synchronized v3
        return v1;
        v4 = exception;
        } // end synchronized v3
        throw v4;
    }

    private void addTintListToCache(android.content.Context p0, int p1, android.content.res.ColorStateList p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = v2.mTintLists; // java.util.WeakHashMap
        if (v0 != null) goto L_0026;
        v0 = new java.util.WeakHashMap();
        v0 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v0);
        v2.mTintLists = v0; // java.util.WeakHashMap
        v0 = v2.mTintLists; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.collection.SparseArrayCompat) v0;
        if (v0 != null) goto L_0050;
        v1 = new androidx.collection.SparseArrayCompat();
        v1 = /* new androidx.collection.SparseArrayCompat(); */ androidx.collection.SparseArrayCompat.<init>(v1);
        v0 = v1;
        v1 = v2.mTintLists; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v1, v3, v0);
        androidx.collection.SparseArrayCompat.append(v0, v4, v5);
        return;
    }

    private static boolean arrayContains(int[] p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = v4.length;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_0024;
        v3 = v0[v4];
        if (v3 != v5) goto L_001e;
        v0 = 1;
        return v0;
        v2 = v2 + 1;
        goto L_000e;
        return v1;
    }

    private void checkVectorDrawableSetup(android.content.Context p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mHasCheckedVectorDrawableSetup; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = 1;
        v3.mHasCheckedVectorDrawableSetup = v0; // boolean
        v0 = androidx.appcompat.R$drawable.abc_vector_test; // static int
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getDrawable(v3, v4, v0);
        v0 = result;
        if (v0 == null) goto L_0036;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.isVectorDrawable -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.isVectorDrawable(v0);
        v1 = result;
        if (v1 == null) goto L_0036;
        return;
        v1 = 0;
        v3.mHasCheckedVectorDrawableSetup = v1; // boolean
        v1 = new java.lang.IllegalStateException();
        v2 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    private android.content.res.ColorStateList createBorderlessButtonColorStateList(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createButtonColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createButtonColorStateList(v1, v2, v0);
        v0 = result;
        return v0;
    }

    private android.content.res.ColorStateList createButtonColorStateList(android.content.Context p0, int p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = 4;
        v1 = new int[v0];
        v0 = new int[v0];
        v2 = 0;
        v3 = androidx.appcompat.R$attr.colorControlHighlight; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v7, v3);
        v3 = result;
        v4 = androidx.appcompat.R$attr.colorButtonNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(v7, v4);
        v4 = result;
        v5 = androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET; // static int[]
        v0[v1] = v5;
        v0[v0] = v4;
        v2 = v2 + 1;
        v5 = androidx.appcompat.widget.ThemeUtils.PRESSED_STATE_SET; // static int[]
        v0[v1] = v5;
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v8);
        v5 = result;
        v0[v0] = v5;
        v2 = v2 + 1;
        v5 = androidx.appcompat.widget.ThemeUtils.FOCUSED_STATE_SET; // static int[]
        v0[v1] = v5;
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v8);
        v5 = result;
        v0[v0] = v5;
        v2 = v2 + 1;
        v5 = androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET; // static int[]
        v0[v1] = v5;
        v0[v0] = v8;
        v2 = v2 + 1;
        v5 = new android.content.res.ColorStateList();
        v5 = /* new android.content.res.ColorStateList(v1, v0); */ android.content.res.ColorStateList.<init>(v5, v1, v0);
        return v5;
    }

    private static long createCacheKey(android.util.TypedValue p0) {
        v4 = p0;
        v0 = v4.assetCookie; // int
        v0 = (long) v0;
        v2 = 32;
        v0 <<= v2;
        v2 = v4.data; // int
        v2 = (long) v2;
        v0 |= v2;
        return v0;
    }

    private android.content.res.ColorStateList createColoredButtonColorStateList(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = androidx.appcompat.R$attr.colorAccent; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v2, v0);
        v0 = result;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createButtonColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createButtonColorStateList(v1, v2, v0);
        v0 = result;
        return v0;
    }

    private android.content.res.ColorStateList createDefaultButtonColorStateList(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = androidx.appcompat.R$attr.colorButtonNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v2, v0);
        v0 = result;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createButtonColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createButtonColorStateList(v1, v2, v0);
        v0 = result;
        return v0;
    }

    private android.graphics.drawable.Drawable createDrawableIfNeeded(android.content.Context p0, int p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v0 = v9.mTypedValue; // android.util.TypedValue
        if (v0 != null) goto L_0022;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v9.mTypedValue = v0; // android.util.TypedValue
        v0 = v9.mTypedValue; // android.util.TypedValue
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v10);
        v1 = result;
        v2 = 1;
        android.content.res.Resources.getValue(v1, v11, v0, v2);
        // static: androidx.appcompat.widget.AppCompatDrawableManager.createCacheKey -> long
        result = androidx.appcompat.widget.AppCompatDrawableManager.createCacheKey(v0);
        v3 = result;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.getCachedDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getCachedDrawable(v9, v10, v3, v4);
        v1 = result;
        if (v1 == null) goto L_004c;
        return v1;
        v5 = androidx.appcompat.R$drawable.abc_cab_background_top_material; // static int
        if (v11 != v5) goto L_0088;
        v5 = new android.graphics.drawable.LayerDrawable();
        v6 = 2;
        v6 = new android.graphics.drawable.Drawable[v6];
        v7 = 0;
        v8 = androidx.appcompat.R$drawable.abc_cab_background_internal_bg; // static int
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getDrawable(v9, v10, v8);
        v8 = result;
        v0[v6] = v8;
        v7 = androidx.appcompat.R$drawable.abc_cab_background_top_mtrl_alpha; // static int
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getDrawable(v9, v10, v7);
        v7 = result;
        v0[v6] = v7;
        v5 = /* new android.graphics.drawable.LayerDrawable(v6); */ android.graphics.drawable.LayerDrawable.<init>(v5, v6);
        v1 = v5;
        if (v1 == null) goto L_009c;
        v2 = v0.changingConfigurations; // int
        android.graphics.drawable.Drawable.setChangingConfigurations(v1, v2);
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.addDrawableToCache -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.addDrawableToCache(v9, v10, v3, v4, v1);
        return v1;
    }

    private android.content.res.ColorStateList createSwitchThumbColorStateList(android.content.Context p0) {
        v6 = this;
        v7 = p0;
        v0 = 3;
        v1 = new int[v0];
        v0 = new int[v0];
        v2 = 0;
        v3 = androidx.appcompat.R$attr.colorSwitchThumbNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList(v7, v3);
        v3 = result;
        if (v3 == null) goto L_0084;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v3);
        v4 = result;
        if (v4 == null) goto L_0084;
        v4 = androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = v0[v1];
        v5 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v3, v4, v5);
        v4 = result;
        v0[v0] = v4;
        v2 = v2 + 1;
        v4 = androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = androidx.appcompat.R$attr.colorControlActivated; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v7, v4);
        v4 = result;
        v0[v0] = v4;
        v2 = v2 + 1;
        v4 = androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET; // static int[]
        v0[v1] = v4;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v3);
        v4 = result;
        v0[v0] = v4;
        v2 = v2 + 1;
        goto L_00d8;
        v4 = androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = androidx.appcompat.R$attr.colorSwitchThumbNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(v7, v4);
        v4 = result;
        v0[v0] = v4;
        v2 = v2 + 1;
        v4 = androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = androidx.appcompat.R$attr.colorControlActivated; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v7, v4);
        v4 = result;
        v0[v0] = v4;
        v2 = v2 + 1;
        v4 = androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = androidx.appcompat.R$attr.colorSwitchThumbNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v7, v4);
        v4 = result;
        v0[v0] = v4;
        v2 = v2 + 1;
        v4 = new android.content.res.ColorStateList();
        v4 = /* new android.content.res.ColorStateList(v1, v0); */ android.content.res.ColorStateList.<init>(v4, v1, v0);
        return v4;
    }

    private static android.graphics.PorterDuffColorFilter createTintFilter(android.content.res.ColorStateList p0, android.graphics.PorterDuff$Mode p1, int[] p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        if (v2 == null) goto L_002a;
        if (v3 != null) goto L_0016;
        goto L_002a;
        v0 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v2, v4, v0);
        v0 = result;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(v0, v3);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    public static androidx.appcompat.widget.AppCompatDrawableManager get() {
        v0 = androidx.appcompat.widget.AppCompatDrawableManager.class;
        synchronized (v0) {
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE; // static androidx.appcompat.widget.AppCompatDrawableManager
        if (v1 != null) goto L_0022;
        v1 = new androidx.appcompat.widget.AppCompatDrawableManager();
        v1 = /* new androidx.appcompat.widget.AppCompatDrawableManager(); */ androidx.appcompat.widget.AppCompatDrawableManager.<init>(v1);
        androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE = v1; // static androidx.appcompat.widget.AppCompatDrawableManager
        androidx.appcompat.widget.AppCompatDrawableManager.installDefaultInflateDelegates(v1);
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE; // static androidx.appcompat.widget.AppCompatDrawableManager
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private android.graphics.drawable.Drawable getCachedDrawable(android.content.Context p0, long p1) {
        v4 = this;
        v5 = p0;
        v6 = v0;
        synchronized (v4) {
        v0 = v4.mDrawableCaches; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v5);
        v0 = result;
        v0 = (androidx.collection.LongSparseArray) v0;
        v1 = 0;
        if (v0 != null) goto L_0028;
        } // end synchronized v4
        return v1;
        // virtual: androidx.collection.LongSparseArray.get -> java.lang.Object
        result = androidx.collection.LongSparseArray.get(v0, v6, v7);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        if (v2 == null) goto L_0062;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (android.graphics.drawable.Drawable$ConstantState) v0;
        if (v3 == null) goto L_005c;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v3, v1);
        v1 = result;
        } // end synchronized v4
        return v1;
        androidx.collection.LongSparseArray.delete(v0, v6, v7);
        } // end synchronized v4
        return v1;
        v5 = exception;
        } // end synchronized v4
        throw v5;
    }

    public static android.graphics.PorterDuffColorFilter getPorterDuffColorFilter(int p0, android.graphics.PorterDuff$Mode p1) {
        v4 = p0;
        v5 = p1;
        v0 = androidx.appcompat.widget.AppCompatDrawableManager.class;
        synchronized (v0) {
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.COLOR_FILTER_CACHE; // static androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache.get -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache.get(v1, v4, v5);
        v2 = result;
        if (v2 != null) goto L_0030;
        v3 = new android.graphics.PorterDuffColorFilter();
        v3 = /* new android.graphics.PorterDuffColorFilter(v4, v5); */ android.graphics.PorterDuffColorFilter.<init>(v3, v4, v5);
        v2 = v3;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache.put -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager$ColorFilterLruCache.put(v1, v4, v5, v2);
        } // end synchronized v0
        return v2;
        v4 = exception;
        } // end synchronized v0
        throw v4;
    }

    private android.content.res.ColorStateList getTintListFromCache(android.content.Context p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mTintLists; // java.util.WeakHashMap
        v1 = 0;
        if (v0 == null) goto L_0034;
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.collection.SparseArrayCompat) v0;
        if (v0 == null) goto L_0032;
        // virtual: androidx.collection.SparseArrayCompat.get -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.get(v0, v4);
        v1 = result;
        v1 = (android.content.res.ColorStateList) v0;
        return v1;
        return v1;
    }

    static android.graphics.PorterDuff$Mode getTintMode(int p0) {
        v2 = p0;
        v0 = 0;
        v1 = androidx.appcompat.R$drawable.abc_switch_thumb_material; // static int
        if (v2 != v1) goto L_0012;
        v0 = android.graphics.PorterDuff$Mode.MULTIPLY; // static android.graphics.PorterDuff$Mode
        return v0;
    }

    private static void installDefaultInflateDelegates(androidx.appcompat.widget.AppCompatDrawableManager p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 >= v1) goto L_0052;
        v0 = new androidx.appcompat.widget.AppCompatDrawableManager$VdcInflateDelegate();
        v0 = /* new androidx.appcompat.widget.AppCompatDrawableManager$VdcInflateDelegate(); */ androidx.appcompat.widget.AppCompatDrawableManager$VdcInflateDelegate.<init>(v0);
        v1 = "vector";
        androidx.appcompat.widget.AppCompatDrawableManager.addDelegate(v2, v1, v0);
        v0 = new androidx.appcompat.widget.AppCompatDrawableManager$AvdcInflateDelegate();
        v0 = /* new androidx.appcompat.widget.AppCompatDrawableManager$AvdcInflateDelegate(); */ androidx.appcompat.widget.AppCompatDrawableManager$AvdcInflateDelegate.<init>(v0);
        v1 = "animated-vector";
        androidx.appcompat.widget.AppCompatDrawableManager.addDelegate(v2, v1, v0);
        v0 = new androidx.appcompat.widget.AppCompatDrawableManager$AsldcInflateDelegate();
        v0 = /* new androidx.appcompat.widget.AppCompatDrawableManager$AsldcInflateDelegate(); */ androidx.appcompat.widget.AppCompatDrawableManager$AsldcInflateDelegate.<init>(v0);
        v1 = "animated-selector";
        androidx.appcompat.widget.AppCompatDrawableManager.addDelegate(v2, v1, v0);
        return;
    }

    private static boolean isVectorDrawable(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) ? 1 : 0;
        if (v0 != null) goto L_0034;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        v1 = "android.graphics.drawable.VectorDrawable";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        goto L_0034;
        v0 = 0;
        goto L_0036;
        v0 = 1;
        return v0;
    }

    private android.graphics.drawable.Drawable loadDrawableFromDelegates(android.content.Context p0, int p1) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v0 = v12.mDelegates; // androidx.collection.ArrayMap
        v1 = 0;
        if (v0 == null) goto L_0186;
        // virtual: androidx.collection.ArrayMap.isEmpty -> boolean
        result = androidx.collection.ArrayMap.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0186;
        v0 = v12.mKnownDrawableIdTags; // androidx.collection.SparseArrayCompat
        v2 = "appcompat_skip_skip";
        if (v0 == null) goto L_0062;
        // virtual: androidx.collection.SparseArrayCompat.get -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.get(v0, v14);
        v0 = result;
        v0 = (java.lang.String) v0;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v0);
        v3 = result;
        if (v3 != null) goto L_0060;
        if (v0 == null) goto L_005e;
        v3 = v12.mDelegates; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v3, v0);
        v3 = result;
        if (v3 != null) goto L_005e;
        goto L_0060;
        goto L_0070;
        return v1;
        v0 = new androidx.collection.SparseArrayCompat();
        v0 = /* new androidx.collection.SparseArrayCompat(); */ androidx.collection.SparseArrayCompat.<init>(v0);
        v12.mKnownDrawableIdTags = v0; // androidx.collection.SparseArrayCompat
        v0 = v12.mTypedValue; // android.util.TypedValue
        if (v0 != null) goto L_0086;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v12.mTypedValue = v0; // android.util.TypedValue
        v0 = v12.mTypedValue; // android.util.TypedValue
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v13);
        v1 = result;
        v3 = 1;
        android.content.res.Resources.getValue(v1, v14, v0, v3);
        // static: androidx.appcompat.widget.AppCompatDrawableManager.createCacheKey -> long
        result = androidx.appcompat.widget.AppCompatDrawableManager.createCacheKey(v0);
        v4 = result;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.getCachedDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getCachedDrawable(v12, v13, v4, v5);
        v6 = result;
        if (v6 == null) goto L_00b0;
        return v6;
        v7 = v0.string; // java.lang.CharSequence
        if (v7 == null) goto L_0176;
        v7 = v0.string; // java.lang.CharSequence
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v7);
        v7 = result;
        v8 = ".xml";
        // virtual: java.lang.String.endsWith -> boolean
        result = java.lang.String.endsWith(v7, v8);
        v7 = result;
        if (v7 == null) goto L_0176;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v1, v14);
        v7 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v7);
        v8 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v7);
        v9 = result;
        v10 = v9;
        v11 = 2;
        if (v9 == v11) goto L_00fc;
        if (v10 == v3) goto L_00fc;
        goto L_00e6;
        if (v10 != v11) goto L_0150;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v7);
        v3 = result;
        v9 = v12.mKnownDrawableIdTags; // androidx.collection.SparseArrayCompat
        androidx.collection.SparseArrayCompat.append(v9, v14, v3);
        v9 = v12.mDelegates; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v9, v3);
        v9 = result;
        v9 = (androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate) v0;
        if (v9 == null) goto L_013a;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v13);
        v11 = result;
        // interface: androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate.createFromXmlInner -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate.createFromXmlInner(v9, v13, v7, v8, v11);
        v11 = result;
        v6 = v11;
        if (v6 == null) goto L_014e;
        v11 = v0.changingConfigurations; // int
        android.graphics.drawable.Drawable.setChangingConfigurations(v6, v11);
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.addDrawableToCache -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.addDrawableToCache(v12, v13, v4, v5, v6);
        goto L_0176;
        v3 = new org.xmlpull.v1.XmlPullParserException();
        v9 = "No start tag found";
        v3 = /* new org.xmlpull.v1.XmlPullParserException(v9); */ org.xmlpull.v1.XmlPullParserException.<init>(v3, v9);
        throw v3;
        v3 = exception;
        v7 = "AppCompatDrawableManag";
        v8 = "Exception while inflating drawable";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v7, v8, v3);
        if (v6 != null) goto L_0184;
        v3 = v12.mKnownDrawableIdTags; // androidx.collection.SparseArrayCompat
        androidx.collection.SparseArrayCompat.append(v3, v14, v2);
        return v6;
        return v1;
    }

    private void removeDelegate(java.lang.String p0, androidx.appcompat.widget.AppCompatDrawableManager$InflateDelegate p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mDelegates; // androidx.collection.ArrayMap
        if (v0 == null) goto L_002a;
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v2);
        v0 = result;
        if (v0 != v3) goto L_002a;
        v0 = v1.mDelegates; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v0, v2);
        return;
    }

    private static void setPorterDuffColorFilter(android.graphics.drawable.Drawable p0, int p1, android.graphics.PorterDuff$Mode p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v1);
        v1 = result;
        if (v3 != null) goto L_002a;
        v0 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE; // static android.graphics.PorterDuff$Mode
        goto L_002c;
        v0 = v3;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(v2, v0);
        v0 = result;
        android.graphics.drawable.Drawable.setColorFilter(v1, v0);
        return;
    }

    private android.graphics.drawable.Drawable tintDrawable(android.content.Context p0, int p1, boolean p2, android.graphics.drawable.Drawable p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.getTintList(v7, v8, v9);
        v0 = result;
        if (v0 == null) goto L_0058;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v11);
        v1 = result;
        if (v1 == null) goto L_0034;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v11);
        v11 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v11);
        v11 = result;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v11, v0);
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatDrawableManager.getTintMode(v9);
        v1 = result;
        if (v1 == null) goto L_0054;
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v11, v1);
        goto L_0152;
        v1 = androidx.appcompat.R$drawable.abc_seekbar_track_material; // static int
        v2 = 16908301;
        v3 = 16908303;
        v4 = 2.3877229001077715e-38f; // 0x01020000
        if (v9 != v1) goto L_00ca;
        v1 = v11;
        v1 = (android.graphics.drawable.LayerDrawable) v0;
        // virtual: android.graphics.drawable.LayerDrawable.findDrawableByLayerId -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.findDrawableByLayerId(v1, v4);
        v4 = result;
        v5 = androidx.appcompat.R$attr.colorControlNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v8, v5);
        v5 = result;
        v6 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE; // static android.graphics.PorterDuff$Mode
        androidx.appcompat.widget.AppCompatDrawableManager.setPorterDuffColorFilter(v4, v5, v6);
        // virtual: android.graphics.drawable.LayerDrawable.findDrawableByLayerId -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.findDrawableByLayerId(v1, v3);
        v3 = result;
        v4 = androidx.appcompat.R$attr.colorControlNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v8, v4);
        v4 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.setPorterDuffColorFilter(v3, v4, v6);
        // virtual: android.graphics.drawable.LayerDrawable.findDrawableByLayerId -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.findDrawableByLayerId(v1, v2);
        v2 = result;
        v3 = androidx.appcompat.R$attr.colorControlActivated; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v8, v3);
        v3 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.setPorterDuffColorFilter(v2, v3, v6);
        goto L_0152;
        v1 = androidx.appcompat.R$drawable.abc_ratingbar_material; // static int
        if (v9 == v1) goto L_00f8;
        v1 = androidx.appcompat.R$drawable.abc_ratingbar_indicator_material; // static int
        if (v9 == v1) goto L_00f8;
        v1 = androidx.appcompat.R$drawable.abc_ratingbar_small_material; // static int
        if (v9 != v1) goto L_00e4;
        goto L_00f8;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.tintDrawableUsingColorFilter -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.tintDrawableUsingColorFilter(v8, v9, v11);
        v1 = result;
        if (v1 != null) goto L_0152;
        if (v10 == null) goto L_0152;
        v11 = 0;
        goto L_0152;
        v1 = v11;
        v1 = (android.graphics.drawable.LayerDrawable) v0;
        // virtual: android.graphics.drawable.LayerDrawable.findDrawableByLayerId -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.findDrawableByLayerId(v1, v4);
        v4 = result;
        v5 = androidx.appcompat.R$attr.colorControlNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(v8, v5);
        v5 = result;
        v6 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE; // static android.graphics.PorterDuff$Mode
        androidx.appcompat.widget.AppCompatDrawableManager.setPorterDuffColorFilter(v4, v5, v6);
        // virtual: android.graphics.drawable.LayerDrawable.findDrawableByLayerId -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.findDrawableByLayerId(v1, v3);
        v3 = result;
        v4 = androidx.appcompat.R$attr.colorControlActivated; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v8, v4);
        v4 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.setPorterDuffColorFilter(v3, v4, v6);
        // virtual: android.graphics.drawable.LayerDrawable.findDrawableByLayerId -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.findDrawableByLayerId(v1, v2);
        v2 = result;
        v3 = androidx.appcompat.R$attr.colorControlActivated; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v8, v3);
        v3 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.setPorterDuffColorFilter(v2, v3, v6);
        return v11;
    }

    static void tintDrawable(android.graphics.drawable.Drawable p0, androidx.appcompat.widget.TintInfo p1, int[] p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v2);
        v0 = result;
        if (v0 == null) goto L_0038;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v0 = result;
        if (v0 == v2) goto L_0038;
        v0 = "AppCompatDrawableManag";
        v1 = "Mutated drawable is not the same instance as the input.";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v1);
        return;
        v0 = v3.mHasTintList; // boolean
        if (v0 != null) goto L_0052;
        v0 = v3.mHasTintMode; // boolean
        if (v0 == null) goto L_004a;
        goto L_0052;
        android.graphics.drawable.Drawable.clearColorFilter(v2);
        goto L_0082;
        v0 = v3.mHasTintList; // boolean
        if (v0 == null) goto L_0060;
        v0 = v3.mTintList; // android.content.res.ColorStateList
        goto L_0062;
        v0 = 0;
        v1 = v3.mHasTintMode; // boolean
        if (v1 == null) goto L_0070;
        v1 = v3.mTintMode; // android.graphics.PorterDuff$Mode
        goto L_0074;
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE; // static android.graphics.PorterDuff$Mode
        // static: androidx.appcompat.widget.AppCompatDrawableManager.createTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.createTintFilter(v0, v1, v4);
        v0 = result;
        android.graphics.drawable.Drawable.setColorFilter(v2, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 > v1) goto L_0094;
        android.graphics.drawable.Drawable.invalidateSelf(v2);
        return;
    }

    static boolean tintDrawableUsingColorFilter(android.content.Context p0, int p1, android.graphics.drawable.Drawable p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE; // static android.graphics.PorterDuff$Mode
        v1 = 0;
        v2 = 0;
        v3 = -1;
        v4 = androidx.appcompat.widget.AppCompatDrawableManager.COLORFILTER_TINT_COLOR_CONTROL_NORMAL; // static int[]
        // static: androidx.appcompat.widget.AppCompatDrawableManager.arrayContains -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.arrayContains(v4, v7);
        v4 = result;
        if (v4 == null) goto L_002e;
        v2 = androidx.appcompat.R$attr.colorControlNormal; // static int
        v1 = 1;
        goto L_0094;
        v4 = androidx.appcompat.widget.AppCompatDrawableManager.COLORFILTER_COLOR_CONTROL_ACTIVATED; // static int[]
        // static: androidx.appcompat.widget.AppCompatDrawableManager.arrayContains -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.arrayContains(v4, v7);
        v4 = result;
        if (v4 == null) goto L_0046;
        v2 = androidx.appcompat.R$attr.colorControlActivated; // static int
        v1 = 1;
        goto L_0094;
        v4 = androidx.appcompat.widget.AppCompatDrawableManager.COLORFILTER_COLOR_BACKGROUND_MULTIPLY; // static int[]
        // static: androidx.appcompat.widget.AppCompatDrawableManager.arrayContains -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.arrayContains(v4, v7);
        v4 = result;
        if (v4 == null) goto L_0064;
        v2 = 16842801;
        v1 = 1;
        v0 = android.graphics.PorterDuff$Mode.MULTIPLY; // static android.graphics.PorterDuff$Mode
        goto L_0094;
        v4 = androidx.appcompat.R$drawable.abc_list_divider_mtrl_alpha; // static int
        if (v7 != v4) goto L_0084;
        v2 = 16842800;
        v1 = 1;
        v4 = 1109603123;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v4);
        v3 = result;
        goto L_0094;
        v4 = androidx.appcompat.R$drawable.abc_dialog_material_background; // static int
        if (v7 != v4) goto L_0094;
        v2 = 16842801;
        v1 = 1;
        if (v1 == null) goto L_00d2;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v8);
        v4 = result;
        if (v4 == null) goto L_00ac;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v8);
        v8 = result;
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v6, v2);
        v4 = result;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(v4, v0);
        v5 = result;
        android.graphics.drawable.Drawable.setColorFilter(v8, v5);
        v5 = -1;
        if (v3 == v5) goto L_00ce;
        android.graphics.drawable.Drawable.setAlpha(v8, v3);
        v5 = 1;
        return v5;
        v4 = 0;
        return v4;
    }

    public void restoreAllState(android.os.Parcelable p0, java.util.List p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        synchronized (v1) {
        v0 = 0;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getDrawable(v1, v2, v3, v0);
        v0 = result;
        } // end synchronized v1
        return v0;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

     void restoreLoaderNonConfig(androidx.collection.SimpleArrayMap p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        synchronized (v2) {
        androidx.appcompat.widget.AppCompatDrawableManager.checkVectorDrawableSetup(v2, v3);
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.loadDrawableFromDelegates -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.loadDrawableFromDelegates(v2, v3, v4);
        v0 = result;
        if (v0 != null) goto L_002e;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createDrawableIfNeeded -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.createDrawableIfNeeded(v2, v3, v4);
        v1 = result;
        v0 = v1;
        if (v0 != null) goto L_003c;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v3, v4);
        v1 = result;
        v0 = v1;
        if (v0 == null) goto L_004a;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v2, v3, v4, v5, v0);
        v1 = result;
        v0 = v1;
        if (v0 == null) goto L_0054;
        androidx.appcompat.widget.DrawableUtils.fixDrawable(v0);
        } // end synchronized v2
        return v0;
        v3 = exception;
        } // end synchronized v2
        throw v3;
    }

     androidx.fragment.app.FragmentManagerNonConfig retainNestedNonConfig() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        synchronized (v2) {
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.getTintListFromCache -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.getTintListFromCache(v2, v3, v4);
        v0 = result;
        if (v0 != null) goto L_0144;
        v1 = androidx.appcompat.R$drawable.abc_edit_text_material; // static int
        if (v4 != v1) goto L_0034;
        v1 = androidx.appcompat.R$color.abc_tint_edittext; // static int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_switch_track_mtrl_alpha; // static int
        if (v4 != v1) goto L_004e;
        v1 = androidx.appcompat.R$color.abc_tint_switch_track; // static int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_switch_thumb_material; // static int
        if (v4 != v1) goto L_0064;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createSwitchThumbColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createSwitchThumbColorStateList(v2, v3);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_btn_default_mtrl_shape; // static int
        if (v4 != v1) goto L_007a;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createDefaultButtonColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createDefaultButtonColorStateList(v2, v3);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_btn_borderless_material; // static int
        if (v4 != v1) goto L_008e;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createBorderlessButtonColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createBorderlessButtonColorStateList(v2, v3);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_btn_colored_material; // static int
        if (v4 != v1) goto L_00a2;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.createColoredButtonColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.createColoredButtonColorStateList(v2, v3);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_spinner_mtrl_am_alpha; // static int
        if (v4 == v1) goto L_012c;
        v1 = androidx.appcompat.R$drawable.abc_spinner_textfield_background_material; // static int
        if (v4 != v1) goto L_00b4;
        goto L_012c;
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.TINT_COLOR_CONTROL_NORMAL; // static int[]
        // static: androidx.appcompat.widget.AppCompatDrawableManager.arrayContains -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.arrayContains(v1, v4);
        v1 = result;
        if (v1 == null) goto L_00d4;
        v1 = androidx.appcompat.R$attr.colorControlNormal; // static int
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.TINT_COLOR_CONTROL_STATE_LIST; // static int[]
        // static: androidx.appcompat.widget.AppCompatDrawableManager.arrayContains -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.arrayContains(v1, v4);
        v1 = result;
        if (v1 == null) goto L_00f4;
        v1 = androidx.appcompat.R$color.abc_tint_default; // static int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.widget.AppCompatDrawableManager.TINT_CHECKABLE_BUTTON_LIST; // static int[]
        // static: androidx.appcompat.widget.AppCompatDrawableManager.arrayContains -> boolean
        result = androidx.appcompat.widget.AppCompatDrawableManager.arrayContains(v1, v4);
        v1 = result;
        if (v1 == null) goto L_0114;
        v1 = androidx.appcompat.R$color.abc_tint_btn_checkable; // static int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$drawable.abc_seekbar_thumb_material; // static int
        if (v4 != v1) goto L_013a;
        v1 = androidx.appcompat.R$color.abc_tint_seek_thumb; // static int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        goto L_013a;
        v1 = androidx.appcompat.R$color.abc_tint_spinner; // static int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v3, v1);
        v1 = result;
        v0 = v1;
        if (v0 == null) goto L_0144;
        androidx.appcompat.widget.AppCompatDrawableManager.addTintListToCache(v2, v3, v4, v0);
        } // end synchronized v2
        return v0;
        v3 = exception;
        } // end synchronized v2
        throw v3;
    }

    public android.app.Activity getActivity() {
        v1 = this;
        v2 = v7;
        synchronized (v1) {
        v0 = v1.mDrawableCaches; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v2);
        v0 = result;
        v0 = (androidx.collection.LongSparseArray) v0;
        if (v0 == null) goto L_0024;
        androidx.collection.LongSparseArray.clear(v0);
        } // end synchronized v1
        return;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

     android.content.Context getContext() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        synchronized (v2) {
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.loadDrawableFromDelegates -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.loadDrawableFromDelegates(v2, v3, v5);
        v0 = result;
        if (v0 != null) goto L_0028;
        // virtual: androidx.appcompat.widget.VectorEnabledTintResources.superGetDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.VectorEnabledTintResources.superGetDrawable(v4, v5);
        v1 = result;
        v0 = v1;
        if (v0 == null) goto L_003a;
        v1 = 0;
        // direct: androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v2, v3, v5, v1, v0);
        v1 = result;
        } // end synchronized v2
        return v1;
        v1 = 0;
        } // end synchronized v2
        return v1;
        v3 = exception;
        } // end synchronized v2
        throw v3;
    }

}
