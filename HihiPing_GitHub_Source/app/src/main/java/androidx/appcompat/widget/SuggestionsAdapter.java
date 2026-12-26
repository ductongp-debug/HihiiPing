package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/SuggestionsAdapter;
 class SuggestionsAdapter extends androidx.cursoradapter.widget.ResourceCursorAdapter implements android.view.View$OnClickListener {

    // --- Static Fields ---
    private static final boolean DBG;
    static final int INVALID_INDEX;
    private static java.lang.String LOG_TAG;
    private static final int QUERY_LIMIT;
    static final int REFINE_ALL;
    static final int REFINE_BY_ENTRY;
    static final int REFINE_NONE;

    // --- Instance Fields ---
    private boolean mClosed;
    private final int mCommitIconResId;
    private int mFlagsCol;
    private int mIconName1Col;
    private int mIconName2Col;
    private final java.util.WeakHashMap mOutsideDrawablesCache;
    private final android.content.Context mProviderContext;
    private int mQueryRefinement;
    private final android.app.SearchManager mSearchManager;
    private final androidx.appcompat.widget.SearchView mSearchView;
    private final android.app.SearchableInfo mSearchable;
    private int mText1Col;
    private int mText2Col;
    private int mText2UrlCol;
    private android.content.res.ColorStateList mUrlColor;

    static {
        v0 = "SuggestionsAdapter";
        androidx.appcompat.widget.SuggestionsAdapter.LOG_TAG = v0; // static java.lang.String
        return;
    }

    public void SuggestionsAdapter(android.content.Context p0, androidx.appcompat.widget.SearchView p1, android.app.SearchableInfo p2, java.util.WeakHashMap p3) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        // virtual: androidx.appcompat.widget.SearchView.getSuggestionRowLayout -> int
        result = androidx.appcompat.widget.SearchView.getSuggestionRowLayout(v5);
        v0 = result;
        v1 = 0;
        v2 = 1;
        v3 = /* new androidx.cursoradapter.widget.ResourceCursorAdapter(v4, v0, v1, v2); */ androidx.cursoradapter.widget.ResourceCursorAdapter.<init>(v3, v4, v0, v1, v2);
        v0 = 0;
        v3.mClosed = v0; // boolean
        v3.mQueryRefinement = v2; // int
        v0 = -1;
        v3.mText1Col = v0; // int
        v3.mText2Col = v0; // int
        v3.mText2UrlCol = v0; // int
        v3.mIconName1Col = v0; // int
        v3.mIconName2Col = v0; // int
        v3.mFlagsCol = v0; // int
        v0 = v3.mContext; // android.content.Context
        v1 = "search";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.app.SearchManager) v0;
        v3.mSearchManager = v0; // android.app.SearchManager
        v3.mSearchView = v5; // androidx.appcompat.widget.SearchView
        v3.mSearchable = v6; // android.app.SearchableInfo
        // virtual: androidx.appcompat.widget.SearchView.getSuggestionCommitIconResId -> int
        result = androidx.appcompat.widget.SearchView.getSuggestionCommitIconResId(v5);
        v0 = result;
        v3.mCommitIconResId = v0; // int
        v3.mProviderContext = v4; // android.content.Context
        v3.mOutsideDrawablesCache = v7; // java.util.WeakHashMap
        return;
    }

    private android.graphics.drawable.Drawable checkIconCache(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mOutsideDrawablesCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v0, v3);
        v0 = result;
        v0 = (android.graphics.drawable.Drawable$ConstantState) v0;
        if (v0 != null) goto L_0020;
        v1 = 0;
        return v1;
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v0);
        v1 = result;
        return v1;
    }

    private java.lang.CharSequence formatUrl(java.lang.CharSequence p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.mUrlColor; // android.content.res.ColorStateList
        if (v0 != null) goto L_004e;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1 = v8.mContext; // android.content.Context
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        v2 = androidx.appcompat.R$attr.textColorSearchUrl; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v1 = v8.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v1);
        v1 = result;
        v2 = v0.resourceId; // int
        // virtual: android.content.res.Resources.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.Resources.getColorStateList(v1, v2);
        v1 = result;
        v8.mUrlColor = v1; // android.content.res.ColorStateList
        v0 = new android.text.SpannableString();
        v0 = /* new android.text.SpannableString(v9); */ android.text.SpannableString.<init>(v0, v9);
        v7 = new android.text.style.TextAppearanceSpan();
        v2 = 0;
        v3 = 0;
        v4 = 0;
        v5 = v8.mUrlColor; // android.content.res.ColorStateList
        v6 = 0;
        v1 = v7;
        android.text.style.TextAppearanceSpan.<init>(v1, v2, v3, v4, v5, v6);
        v1 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v9);
        v2 = result;
        v3 = 33;
        android.text.SpannableString.setSpan(v0, v7, v1, v2, v3);
        return v0;
    }

    private android.graphics.drawable.Drawable getActivityIcon(android.content.ComponentName p0) {
        v9 = this;
        v10 = p0;
        v0 = "SuggestionsAdapter";
        v1 = v9.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v1);
        v1 = result;
        v2 = 128;
        v3 = 0;
        // virtual: android.content.pm.PackageManager.getActivityInfo -> android.content.pm.ActivityInfo
        result = android.content.pm.PackageManager.getActivityInfo(v1, v10, v2);
        v2 = result;
        // virtual: android.content.pm.ActivityInfo.getIconResource -> int
        result = android.content.pm.ActivityInfo.getIconResource(v2);
        v4 = result;
        if (v4 != null) goto L_0038;
        return v3;
        // virtual: android.content.ComponentName.getPackageName -> java.lang.String
        result = android.content.ComponentName.getPackageName(v10);
        v5 = result;
        v6 = v2.applicationInfo; // android.content.pm.ApplicationInfo
        // virtual: android.content.pm.PackageManager.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.pm.PackageManager.getDrawable(v1, v5, v4, v6);
        v6 = result;
        if (v6 != null) goto L_0096;
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        v8 = "Invalid icon resource ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v4);
        v8 = " for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: android.content.ComponentName.flattenToShortString -> java.lang.String
        result = android.content.ComponentName.flattenToShortString(v10);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v7);
        return v3;
        return v6;
        v2 = exception;
        // virtual: android.content.pm.PackageManager$NameNotFoundException.toString -> java.lang.String
        result = android.content.pm.PackageManager$NameNotFoundException.toString(v2);
        v4 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v4);
        return v3;
    }

    private android.graphics.drawable.Drawable getActivityIconWithCache(android.content.ComponentName p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.content.ComponentName.flattenToShortString -> java.lang.String
        result = android.content.ComponentName.flattenToShortString(v5);
        v0 = result;
        v1 = v4.mOutsideDrawablesCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.containsKey -> boolean
        result = java.util.WeakHashMap.containsKey(v1, v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_004e;
        v1 = v4.mOutsideDrawablesCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v1, v0);
        v1 = result;
        v1 = (android.graphics.drawable.Drawable$ConstantState) v0;
        if (v1 != null) goto L_0038;
        goto L_004c;
        v2 = v4.mProviderContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v1, v2);
        v2 = result;
        return v2;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getActivityIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getActivityIcon(v4, v5);
        v1 = result;
        if (v1 != null) goto L_005c;
        goto L_0064;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v1);
        v2 = result;
        v3 = v4.mOutsideDrawablesCache; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v3, v0, v2);
        return v1;
    }

    public static java.lang.String getColumnString(android.database.Cursor p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v2, v3);
        v0 = result;
        // static: androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(v2, v0);
        v1 = result;
        return v1;
    }

    private android.graphics.drawable.Drawable getDefaultIcon1(android.database.Cursor p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSearchActivity -> android.content.ComponentName
        result = android.app.SearchableInfo.getSearchActivity(v0);
        v0 = result;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getActivityIconWithCache -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getActivityIconWithCache(v2, v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        return v0;
        v1 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v1);
        v1 = result;
        // virtual: android.content.pm.PackageManager.getDefaultActivityIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.PackageManager.getDefaultActivityIcon(v1);
        v1 = result;
        return v1;
    }

    private android.graphics.drawable.Drawable getDrawable(android.net.Uri p0) {
        v8 = this;
        v9 = p0;
        v0 = "Error closing icon stream for ";
        v1 = "SuggestionsAdapter";
        v2 = 0;
        // virtual: android.net.Uri.getScheme -> java.lang.String
        result = android.net.Uri.getScheme(v9);
        v3 = result;
        v4 = "android.resource";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v3);
        v4 = result;
        if (v4 == null) goto L_006c;
        // virtual: androidx.appcompat.widget.SuggestionsAdapter.getDrawableFromResourceUri -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getDrawableFromResourceUri(v8, v9);
        v0 = result;
        return v0;
        v0 = exception;
        v4 = new java.io.FileNotFoundException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Resource does not exist: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new java.io.FileNotFoundException(v5); */ java.io.FileNotFoundException.<init>(v4, v5);
        throw v4;
        v4 = v8.mProviderContext; // android.content.Context
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v4);
        v4 = result;
        // virtual: android.content.ContentResolver.openInputStream -> java.io.InputStream
        result = android.content.ContentResolver.openInputStream(v4, v9);
        v4 = result;
        if (v4 == null) goto L_00f0;
        // static: android.graphics.drawable.Drawable.createFromStream -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.createFromStream(v4, v2);
        v5 = result;
        java.io.InputStream.close(v4);
        goto L_00ba;
        v6 = exception;
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v6);
        return v5;
        v5 = exception;
        java.io.InputStream.close(v4);
        goto L_00ec;
        v6 = exception;
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v6);
        throw v5;
        v0 = new java.io.FileNotFoundException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Failed to open ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v0 = /* new java.io.FileNotFoundException(v5); */ java.io.FileNotFoundException.<init>(v0, v5);
        throw v0;
        v0 = exception;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Icon not found: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v9);
        v4 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.io.FileNotFoundException.getMessage -> java.lang.String
        result = java.io.FileNotFoundException.getMessage(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v3);
        return v2;
    }

    private android.graphics.drawable.Drawable getDrawableFromResourceValue(java.lang.String p0) {
        v5 = this;
        v6 = p0;
        v0 = 0;
        if (v6 == null) goto L_00fa;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v6);
        v1 = result;
        if (v1 != null) goto L_00fa;
        v1 = "0";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v6);
        v1 = result;
        if (v1 == null) goto L_0030;
        goto L_00fa;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v6);
        v1 = result;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "android.resource://";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v5.mProviderContext; // android.content.Context
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = "/";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.checkIconCache -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.checkIconCache(v5, v2);
        v3 = result;
        if (v3 == null) goto L_0088;
        return v3;
        v4 = v5.mProviderContext; // android.content.Context
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v4, v1);
        v4 = result;
        v3 = v4;
        androidx.appcompat.widget.SuggestionsAdapter.storeInIconCache(v5, v2, v3);
        return v3;
        v1 = exception;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Icon resource not found: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v3 = "SuggestionsAdapter";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v2);
        return v0;
        v0 = exception;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.checkIconCache -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.checkIconCache(v5, v6);
        v1 = result;
        if (v1 == null) goto L_00e2;
        return v1;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v6);
        v2 = result;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getDrawable(v5, v2);
        v1 = result;
        androidx.appcompat.widget.SuggestionsAdapter.storeInIconCache(v5, v6, v1);
        return v1;
        return v0;
    }

    private android.graphics.drawable.Drawable getIcon1(android.database.Cursor p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mIconName1Col; // int
        v1 = -1;
        if (v0 != v1) goto L_0016;
        v0 = 0;
        return v0;
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v4, v0);
        v0 = result;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getDrawableFromResourceValue -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getDrawableFromResourceValue(v3, v0);
        v1 = result;
        if (v1 == null) goto L_002c;
        return v1;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getDefaultIcon1 -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getDefaultIcon1(v3, v4);
        v2 = result;
        return v2;
    }

    private android.graphics.drawable.Drawable getIcon2(android.database.Cursor p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mIconName2Col; // int
        v1 = -1;
        if (v0 != v1) goto L_0016;
        v0 = 0;
        return v0;
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v3, v0);
        v0 = result;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getDrawableFromResourceValue -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getDrawableFromResourceValue(v2, v0);
        v1 = result;
        return v1;
    }

    private static java.lang.String getStringOrNull(android.database.Cursor p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        v1 = -1;
        if (v5 != v1) goto L_0012;
        return v0;
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v4, v5);
        v0 = result;
        return v0;
        v1 = exception;
        v2 = "SuggestionsAdapter";
        v3 = "unexpected error retrieving valid column from cursor, did the remote process die?";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v1);
        return v0;
    }

    private void setViewDrawable(android.widget.ImageView p0, android.graphics.drawable.Drawable p1, int p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        android.widget.ImageView.setImageDrawable(v3, v4);
        if (v4 != null) goto L_0022;
        android.widget.ImageView.setVisibility(v3, v5);
        goto L_0038;
        v0 = 0;
        android.widget.ImageView.setVisibility(v3, v0);
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v4, v0, v0);
        v1 = 1;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v4, v1, v0);
        return;
    }

    private void setViewText(android.widget.TextView p0, java.lang.CharSequence p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        android.widget.TextView.setText(v2, v3);
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 8;
        android.widget.TextView.setVisibility(v2, v0);
        goto L_0032;
        v0 = 0;
        android.widget.TextView.setVisibility(v2, v0);
        return;
    }

    private void storeInIconCache(java.lang.String p0, android.graphics.drawable.Drawable p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        if (v4 == null) goto L_0022;
        v0 = v2.mOutsideDrawablesCache; // java.util.WeakHashMap
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v4);
        v1 = result;
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v0, v3, v1);
        return;
    }

    private void updateSpinnerState(android.database.Cursor p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0016;
        // interface: android.database.Cursor.getExtras -> android.os.Bundle
        result = android.database.Cursor.getExtras(v3);
        v0 = result;
        goto L_0018;
        v0 = 0;
        if (v0 == null) goto L_002a;
        v1 = "in_progress";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v0, v1);
        return;
        return;
    }

    public void SuggestionsAdapter() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v9);
        v0 = result;
        v0 = (androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) v0;
        v1 = 0;
        v2 = v8.mFlagsCol; // int
        v3 = -1;
        if (v2 == v3) goto L_0030;
        // interface: android.database.Cursor.getInt -> int
        result = android.database.Cursor.getInt(v11, v2);
        v1 = result;
        v2 = v0.mText1; // android.widget.TextView
        if (v2 == null) goto L_004e;
        v2 = v8.mText1Col; // int
        // static: androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(v11, v2);
        v2 = result;
        v3 = v0.mText1; // android.widget.TextView
        androidx.appcompat.widget.SuggestionsAdapter.setViewText(v8, v3, v2);
        v2 = v0.mText2; // android.widget.TextView
        v3 = 0;
        v4 = 2;
        v5 = 1;
        if (v2 == null) goto L_00d2;
        v2 = v8.mText2UrlCol; // int
        // static: androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(v11, v2);
        v2 = result;
        if (v2 == null) goto L_0076;
        // direct: androidx.appcompat.widget.SuggestionsAdapter.formatUrl -> java.lang.CharSequence
        result = androidx.appcompat.widget.SuggestionsAdapter.formatUrl(v8, v2);
        v2 = result;
        goto L_0082;
        v6 = v8.mText2Col; // int
        // static: androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getStringOrNull(v11, v6);
        v2 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v6 = result;
        if (v6 == null) goto L_00ac;
        v6 = v0.mText1; // android.widget.TextView
        if (v6 == null) goto L_00c8;
        v6 = v0.mText1; // android.widget.TextView
        android.widget.TextView.setSingleLine(v6, v3);
        v6 = v0.mText1; // android.widget.TextView
        android.widget.TextView.setMaxLines(v6, v4);
        goto L_00c8;
        v6 = v0.mText1; // android.widget.TextView
        if (v6 == null) goto L_00c8;
        v6 = v0.mText1; // android.widget.TextView
        android.widget.TextView.setSingleLine(v6, v5);
        v6 = v0.mText1; // android.widget.TextView
        android.widget.TextView.setMaxLines(v6, v5);
        v6 = v0.mText2; // android.widget.TextView
        androidx.appcompat.widget.SuggestionsAdapter.setViewText(v8, v6, v2);
        v2 = v0.mIcon1; // android.widget.ImageView
        if (v2 == null) goto L_00ee;
        v2 = v0.mIcon1; // android.widget.ImageView
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getIcon1 -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getIcon1(v8, v11);
        v6 = result;
        v7 = 4;
        androidx.appcompat.widget.SuggestionsAdapter.setViewDrawable(v8, v2, v6, v7);
        v2 = v0.mIcon2; // android.widget.ImageView
        v6 = 8;
        if (v2 == null) goto L_010c;
        v2 = v0.mIcon2; // android.widget.ImageView
        // direct: androidx.appcompat.widget.SuggestionsAdapter.getIcon2 -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SuggestionsAdapter.getIcon2(v8, v11);
        v7 = result;
        androidx.appcompat.widget.SuggestionsAdapter.setViewDrawable(v8, v2, v7, v6);
        v2 = v8.mQueryRefinement; // int
        if (v2 == v4) goto L_012e;
        if (v2 != v5) goto L_0122;
        v2 = v1 & 1;
        if (v2 == null) goto L_0122;
        goto L_012e;
        v2 = v0.mIconRefine; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v2, v6);
        goto L_0158;
        v2 = v0.mIconRefine; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v2, v3);
        v2 = v0.mIconRefine; // android.widget.ImageView
        v3 = v0.mText1; // android.widget.TextView
        // virtual: android.widget.TextView.getText -> java.lang.CharSequence
        result = android.widget.TextView.getText(v3);
        v3 = result;
        android.widget.ImageView.setTag(v2, v3);
        v2 = v0.mIconRefine; // android.widget.ImageView
        android.widget.ImageView.setOnClickListener(v2, v8);
        return;
    }

    public android.graphics.PointF computeScrollVectorForPosition(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mClosed; // boolean
        v1 = "SuggestionsAdapter";
        if (v0 == null) goto L_002e;
        v0 = "Tried to change cursor after adapter was closed.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        if (v4 == null) goto L_002c;
        android.database.Cursor.close(v4);
        return;
        androidx.cursoradapter.widget.ResourceCursorAdapter.changeCursor(v3, v4);
        if (v4 == null) goto L_00a4;
        v0 = "suggest_text_1";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v4, v0);
        v0 = result;
        v3.mText1Col = v0; // int
        v0 = "suggest_text_2";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v4, v0);
        v0 = result;
        v3.mText2Col = v0; // int
        v0 = "suggest_text_2_url";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v4, v0);
        v0 = result;
        v3.mText2UrlCol = v0; // int
        v0 = "suggest_icon_1";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v4, v0);
        v0 = result;
        v3.mIconName1Col = v0; // int
        v0 = "suggest_icon_2";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v4, v0);
        v0 = result;
        v3.mIconName2Col = v0; // int
        v0 = "suggest_flags";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v4, v0);
        v0 = result;
        v3.mFlagsCol = v0; // int
        goto L_00b4;
        v0 = exception;
        v2 = "error changing cursor and caching columns";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        return;
    }

    public int getChildCount() {
        v1 = this;
        v0 = 0;
        androidx.appcompat.widget.SuggestionsAdapter.changeCursor(v1, v0);
        v0 = 1;
        v1.mClosed = v0; // boolean
        return;
    }

    public int getChildPosition(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        if (v4 != null) goto L_0010;
        return v0;
        v1 = "suggest_intent_query";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v4, v1);
        v1 = result;
        if (v1 == null) goto L_0024;
        return v1;
        v2 = v3.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.shouldRewriteQueryFromData -> boolean
        result = android.app.SearchableInfo.shouldRewriteQueryFromData(v2);
        v2 = result;
        if (v2 == null) goto L_0048;
        v2 = "suggest_intent_data";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v4, v2);
        v2 = result;
        if (v2 == null) goto L_0048;
        return v2;
        v2 = v3.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.shouldRewriteQueryFromText -> boolean
        result = android.app.SearchableInfo.shouldRewriteQueryFromText(v2);
        v2 = result;
        if (v2 == null) goto L_006c;
        v2 = "suggest_text_1";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v4, v2);
        v2 = result;
        if (v2 == null) goto L_006c;
        return v2;
        return v0;
    }

     void onChildAttachedToWindow(android.view.View p0) {
        v8 = this;
        v9 = p0;
        // virtual: android.net.Uri.getAuthority -> java.lang.String
        result = android.net.Uri.getAuthority(v9);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_018c;
        v1 = v8.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v1);
        v1 = result;
        // virtual: android.content.pm.PackageManager.getResourcesForApplication -> android.content.res.Resources
        result = android.content.pm.PackageManager.getResourcesForApplication(v1, v0);
        v1 = result;
        // virtual: android.net.Uri.getPathSegments -> java.util.List
        result = android.net.Uri.getPathSegments(v9);
        v2 = result;
        if (v2 == null) goto L_012a;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v3 = result;
        v4 = 0;
        v5 = 1;
        if (v3 != v5) goto L_0096;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v4);
        v4 = result;
        v4 = (java.lang.String) v0;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v4);
        v4 = result;
        goto L_00bc;
        v4 = exception;
        v5 = new java.io.FileNotFoundException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Single path segment is not a resource ID: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v5 = /* new java.io.FileNotFoundException(v6); */ java.io.FileNotFoundException.<init>(v5, v6);
        throw v5;
        v6 = 2;
        if (v3 != v6) goto L_00fa;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v5);
        v5 = result;
        v5 = (java.lang.String) v0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v4);
        v4 = result;
        v4 = (java.lang.String) v0;
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v1, v5, v4, v0);
        v4 = result;
        if (v4 == null) goto L_00ca;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v1, v4);
        v5 = result;
        return v5;
        v5 = new java.io.FileNotFoundException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "No resource found for: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v5 = /* new java.io.FileNotFoundException(v6); */ java.io.FileNotFoundException.<init>(v5, v6);
        throw v5;
        v4 = new java.io.FileNotFoundException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "More than two path segments: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new java.io.FileNotFoundException(v5); */ java.io.FileNotFoundException.<init>(v4, v5);
        throw v4;
        v3 = new java.io.FileNotFoundException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "No path: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.io.FileNotFoundException(v4); */ java.io.FileNotFoundException.<init>(v3, v4);
        throw v3;
        v1 = exception;
        v2 = new java.io.FileNotFoundException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "No package found for authority: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.io.FileNotFoundException(v3); */ java.io.FileNotFoundException.<init>(v2, v3);
        throw v2;
        v1 = new java.io.FileNotFoundException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "No authority: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.io.FileNotFoundException(v2); */ java.io.FileNotFoundException.<init>(v1, v2);
        throw v1;
    }

    public void onStart() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        // super: androidx.cursoradapter.widget.ResourceCursorAdapter.getDropDownView -> android.view.View
        result = androidx.cursoradapter.widget.ResourceCursorAdapter.getDropDownView(v5, v6, v7, v8);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = "SuggestionsAdapter";
        v2 = "Search suggestions cursor threw exception.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        v1 = v5.mContext; // android.content.Context
        v2 = v5.mCursor; // android.database.Cursor
        // virtual: androidx.appcompat.widget.SuggestionsAdapter.newDropDownView -> android.view.View
        result = androidx.appcompat.widget.SuggestionsAdapter.newDropDownView(v5, v1, v2, v8);
        v1 = result;
        if (v1 == null) goto L_0060;
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v1);
        v2 = result;
        v2 = (androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) v0;
        v3 = v2.mText1; // android.widget.TextView
        // virtual: java.lang.RuntimeException.toString -> java.lang.String
        result = java.lang.RuntimeException.toString(v0);
        v4 = result;
        android.widget.TextView.setText(v3, v4);
        return v1;
    }

    public void setTargetPosition(int p0) {
        v1 = this;
        v0 = v1.mQueryRefinement; // int
        return v0;
    }

     void start(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$LayoutManager p1) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = v22;
        v0 = 0;
        if (v13 != null) goto L_0018;
        return v0;
        // virtual: android.app.SearchableInfo.getSuggestAuthority -> java.lang.String
        result = android.app.SearchableInfo.getSuggestAuthority(v13);
        v1 = result;
        if (v1 != null) goto L_0026;
        return v0;
        v0 = new android.net.Uri$Builder();
        v0 = /* new android.net.Uri$Builder(); */ android.net.Uri$Builder.<init>(v0);
        v2 = "content";
        // virtual: android.net.Uri$Builder.scheme -> android.net.Uri$Builder
        result = android.net.Uri$Builder.scheme(v0, v2);
        v0 = result;
        // virtual: android.net.Uri$Builder.authority -> android.net.Uri$Builder
        result = android.net.Uri$Builder.authority(v0, v1);
        v0 = result;
        v2 = "";
        // virtual: android.net.Uri$Builder.query -> android.net.Uri$Builder
        result = android.net.Uri$Builder.query(v0, v2);
        v0 = result;
        // virtual: android.net.Uri$Builder.fragment -> android.net.Uri$Builder
        result = android.net.Uri$Builder.fragment(v0, v2);
        v0 = result;
        // virtual: android.app.SearchableInfo.getSuggestPath -> java.lang.String
        result = android.app.SearchableInfo.getSuggestPath(v13);
        v2 = result;
        if (v2 == null) goto L_006c;
        // virtual: android.net.Uri$Builder.appendEncodedPath -> android.net.Uri$Builder
        result = android.net.Uri$Builder.appendEncodedPath(v0, v2);
        v3 = "search_suggest_query";
        // virtual: android.net.Uri$Builder.appendPath -> android.net.Uri$Builder
        result = android.net.Uri$Builder.appendPath(v0, v3);
        // virtual: android.app.SearchableInfo.getSuggestSelection -> java.lang.String
        result = android.app.SearchableInfo.getSuggestSelection(v13);
        v3 = result;
        v4 = 0;
        if (v3 == null) goto L_0098;
        v5 = 1;
        v5 = new java.lang.String[v5];
        v6 = 0;
        v0[v5] = v14;
        v4 = v5;
        v10 = v4;
        goto L_00a0;
        // virtual: android.net.Uri$Builder.appendPath -> android.net.Uri$Builder
        result = android.net.Uri$Builder.appendPath(v0, v14);
        v10 = v4;
        if (v15 <= 0) goto L_00b8;
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v15);
        v4 = result;
        v5 = "limit";
        // virtual: android.net.Uri$Builder.appendQueryParameter -> android.net.Uri$Builder
        result = android.net.Uri$Builder.appendQueryParameter(v0, v5, v4);
        // virtual: android.net.Uri$Builder.build -> android.net.Uri
        result = android.net.Uri$Builder.build(v0);
        v11 = result;
        v4 = v12.mContext; // android.content.Context
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v4);
        v4 = result;
        v6 = 0;
        v9 = 0;
        v5 = v11;
        v7 = v3;
        v8 = v10;
        result = android.content.ContentResolver.query(v4, v5, v6, v7, v8, v9); // android.database.Cursor
        v4 = result;
        return v4;
    }

    public void SuggestionsAdapter() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        // super: androidx.cursoradapter.widget.ResourceCursorAdapter.getView -> android.view.View
        result = androidx.cursoradapter.widget.ResourceCursorAdapter.getView(v5, v6, v7, v8);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = "SuggestionsAdapter";
        v2 = "Search suggestions cursor threw exception.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        v1 = v5.mContext; // android.content.Context
        v2 = v5.mCursor; // android.database.Cursor
        // virtual: androidx.appcompat.widget.SuggestionsAdapter.newView -> android.view.View
        result = androidx.appcompat.widget.SuggestionsAdapter.newView(v5, v1, v2, v8);
        v1 = result;
        if (v1 == null) goto L_0060;
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v1);
        v2 = result;
        v2 = (androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache) v0;
        v3 = v2.mText1; // android.widget.TextView
        // virtual: java.lang.RuntimeException.toString -> java.lang.String
        result = java.lang.RuntimeException.toString(v0);
        v4 = result;
        android.widget.TextView.setText(v3, v4);
        return v1;
    }

    public void assertLayoutStep(int p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public java.lang.Object get(int p0) {
        v3 = this;
        v4 = p0;
        v5 = v12;
        v6 = v13;
        // super: androidx.cursoradapter.widget.ResourceCursorAdapter.newView -> android.view.View
        result = androidx.cursoradapter.widget.ResourceCursorAdapter.newView(v3, v4, v5, v6);
        v0 = result;
        v1 = new androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache();
        v1 = /* new androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache(v0); */ androidx.appcompat.widget.SuggestionsAdapter$ChildViewCache.<init>(v1, v0);
        android.view.View.setTag(v0, v1);
        v1 = androidx.appcompat.R$id.edit_query; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v1 = result;
        v1 = (android.widget.ImageView) v0;
        v2 = v3.mCommitIconResId; // int
        android.widget.ImageView.setImageResource(v1, v2);
        return v0;
    }

    public int getItemCount() {
        v1 = this;
        androidx.cursoradapter.widget.ResourceCursorAdapter.notifyDataSetChanged(v1);
        // virtual: androidx.appcompat.widget.SuggestionsAdapter.getCursor -> android.database.Cursor
        result = androidx.appcompat.widget.SuggestionsAdapter.getCursor(v1);
        v0 = result;
        androidx.appcompat.widget.SuggestionsAdapter.updateSpinnerState(v1, v0);
        return;
    }

    public int getRemainingScrollHorizontal() {
        v1 = this;
        androidx.cursoradapter.widget.ResourceCursorAdapter.notifyDataSetInvalidated(v1);
        // virtual: androidx.appcompat.widget.SuggestionsAdapter.getCursor -> android.database.Cursor
        result = androidx.appcompat.widget.SuggestionsAdapter.getCursor(v1);
        v0 = result;
        androidx.appcompat.widget.SuggestionsAdapter.updateSpinnerState(v1, v0);
        return;
    }

    public int getRemainingScrollVertical() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v4);
        v0 = result;
        v1 = (v0 instanceof java.lang.CharSequence) ? 1 : 0;
        if (v1 == null) goto L_0028;
        v1 = v3.mSearchView; // androidx.appcompat.widget.SearchView
        v2 = v0;
        v2 = (java.lang.CharSequence) v0;
        androidx.appcompat.widget.SearchView.onQueryRefine(v1, v2);
        return;
    }

    public int getTargetScrollPosition() {
        v6 = this;
        v7 = v12;
        if (v7 != null) goto L_0012;
        v0 = "";
        goto L_001a;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v7);
        v0 = result;
        v1 = 0;
        v2 = v6.mSearchView; // androidx.appcompat.widget.SearchView
        // virtual: androidx.appcompat.widget.SearchView.getVisibility -> int
        result = androidx.appcompat.widget.SearchView.getVisibility(v2);
        v2 = result;
        v3 = 0;
        if (v2 != null) goto L_0076;
        v2 = v6.mSearchView; // androidx.appcompat.widget.SearchView
        // virtual: androidx.appcompat.widget.SearchView.getWindowVisibility -> int
        result = androidx.appcompat.widget.SearchView.getWindowVisibility(v2);
        v2 = result;
        if (v2 == null) goto L_0040;
        goto L_0076;
        v2 = v6.mSearchable; // android.app.SearchableInfo
        v4 = 50;
        // virtual: androidx.appcompat.widget.SuggestionsAdapter.getSearchManagerSuggestions -> android.database.Cursor
        result = androidx.appcompat.widget.SuggestionsAdapter.getSearchManagerSuggestions(v6, v2, v0, v4);
        v2 = result;
        v1 = v2;
        if (v1 == null) goto L_005e;
        // interface: android.database.Cursor.getCount -> int
        result = android.database.Cursor.getCount(v1);
        return v1;
        goto L_0074;
        v2 = exception;
        v4 = "SuggestionsAdapter";
        v5 = "Search suggestions query threw an exception.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v4, v5, v2);
        return v3;
        return v3;
    }

    public boolean hasTargetScrollPosition() {
        v0 = this;
        v1 = v6;
        v0.mQueryRefinement = v1; // int
        return;
    }

}
