package androidx.appcompat.graphics.drawable;

// Decompiled from: Landroidx/appcompat/graphics/drawable/StateListDrawable;
 class StateListDrawable extends androidx.appcompat.graphics.drawable.DrawableContainer {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private boolean mMutated;
    private androidx.appcompat.graphics.drawable.StateListDrawable$StateListState mStateListState;

    static {
        v0 = "StateListDrawable";
        androidx.appcompat.graphics.drawable.StateListDrawable.TAG = v0; // static java.lang.String
        return;
    }

     void StateListDrawable() {
        v1 = this;
        v0 = 0;
        v1 = /* new androidx.appcompat.graphics.drawable.StateListDrawable(v0, v0); */ androidx.appcompat.graphics.drawable.StateListDrawable.<init>(v1, v0, v0);
        return;
    }

     void StateListDrawable(androidx.appcompat.graphics.drawable.StateListDrawable$StateListState p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.appcompat.graphics.drawable.DrawableContainer(); */ androidx.appcompat.graphics.drawable.DrawableContainer.<init>(v0);
        if (v1 == null) goto L_0018;
        androidx.appcompat.graphics.drawable.StateListDrawable.setConstantState(v0, v1);
        return;
    }

     void StateListDrawable(androidx.appcompat.graphics.drawable.StateListDrawable$StateListState p0, android.content.res.Resources p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new androidx.appcompat.graphics.drawable.DrawableContainer(); */ androidx.appcompat.graphics.drawable.DrawableContainer.<init>(v2);
        v0 = new androidx.appcompat.graphics.drawable.StateListDrawable$StateListState();
        v0 = /* new androidx.appcompat.graphics.drawable.StateListDrawable$StateListState(v3, v2, v4); */ androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.<init>(v0, v3, v2, v4);
        androidx.appcompat.graphics.drawable.StateListDrawable.setConstantState(v2, v0);
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.getState -> int[]
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getState(v2);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange(v2, v1);
        return;
    }

    private void inflateChildElements(android.content.Context p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v21 = p4;
        v0 = v16;
        v1 = v20;
        v2 = v0.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        result = org.xmlpull.v1.XmlPullParser.getDepth(v19); // int
        v3 = result;
        v4 = 1;
        v3 += v4;
        result = org.xmlpull.v1.XmlPullParser.next(v19); // int
        v5 = result;
        v6 = v5;
        if (v5 == v4) goto L_0172;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v19); // int
        v5 = result;
        v7 = v5;
        if (v5 >= v3) goto L_0064;
        v5 = 3;
        if (v6 == v5) goto L_0054;
        goto L_0064;
        v13 = v17;
        v9 = v18;
        v10 = v21;
        goto L_017e;
        v5 = 2;
        if (v6 == v5) goto L_006c;
        goto L_0030;
        if (v7 > v3) goto L_0160;
        result = org.xmlpull.v1.XmlPullParser.getName(v19); // java.lang.String
        v8 = result;
        v9 = "item";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v9);
        v8 = result;
        if (v8 != null) goto L_008c;
        goto L_0030;
        v8 = androidx.appcompat.R$styleable.StateListDrawableItem; // static int[]
        v9 = v18;
        v10 = v21;
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v9, v10, v1, v8);
        v8 = result;
        v11 = 0;
        v12 = androidx.appcompat.R$styleable.StateListDrawableItem_android_drawable; // static int
        v13 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v8, v12, v13);
        v12 = result;
        if (v12 <= 0) goto L_00c2;
        v13 = v17;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v13, v12);
        v11 = result;
        goto L_00c6;
        v13 = v17;
        android.content.res.TypedArray.recycle(v8);
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.extractStateSet -> int[]
        result = androidx.appcompat.graphics.drawable.StateListDrawable.extractStateSet(v0, v1);
        v14 = result;
        if (v11 != null) goto L_0154;
        result = org.xmlpull.v1.XmlPullParser.next(v19); // int
        v15 = result;
        v6 = v15;
        v4 = 4;
        if (v15 != v4) goto L_00ec;
        v4 = 1;
        goto L_00d8;
        if (v6 != v5) goto L_0110;
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 21;
        if (v4 < v5) goto L_0106;
        result = android.graphics.drawable.Drawable.createFromXmlInner(v18, v19, v20, v21); // android.graphics.drawable.Drawable
        v11 = result;
        goto L_0154;
        result = android.graphics.drawable.Drawable.createFromXmlInner(v18, v19, v20); // android.graphics.drawable.Drawable
        v11 = result;
        goto L_0154;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v19); // java.lang.String
        v15 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v15);
        v15 = ": <item> tag requires a 'drawable' attribute or ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v15);
        v15 = "child tag defining a drawable";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v15);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.addStateSet -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.addStateSet(v2, v14, v11);
        v4 = 1;
        goto L_0030;
        v13 = v17;
        v9 = v18;
        v10 = v21;
        v4 = 1;
        goto L_0030;
        v13 = v17;
        v9 = v18;
        v10 = v21;
        return;
    }

    private void updateStateFromTypedArray(android.content.res.TypedArray p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_002a;
        v1 = v0.mChangingConfigurations; // int
        // virtual: android.content.res.TypedArray.getChangingConfigurations -> int
        result = android.content.res.TypedArray.getChangingConfigurations(v4);
        v2 = result;
        v1 |= v2;
        v0.mChangingConfigurations = v1; // int
        v1 = androidx.appcompat.R$styleable.StateListDrawable_android_variablePadding; // static int
        v2 = v0.mVariablePadding; // boolean
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v1, v2);
        v1 = result;
        v0.mVariablePadding = v1; // boolean
        v1 = androidx.appcompat.R$styleable.StateListDrawable_android_constantSize; // static int
        v2 = v0.mConstantSize; // boolean
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v1, v2);
        v1 = result;
        v0.mConstantSize = v1; // boolean
        v1 = androidx.appcompat.R$styleable.StateListDrawable_android_enterFadeDuration; // static int
        v2 = v0.mEnterFadeDuration; // int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v1, v2);
        v1 = result;
        v0.mEnterFadeDuration = v1; // int
        v1 = androidx.appcompat.R$styleable.StateListDrawable_android_exitFadeDuration; // static int
        v2 = v0.mExitFadeDuration; // int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v1, v2);
        v1 = result;
        v0.mExitFadeDuration = v1; // int
        v1 = androidx.appcompat.R$styleable.StateListDrawable_android_dither; // static int
        v2 = v0.mDither; // boolean
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v1, v2);
        v1 = result;
        v0.mDither = v1; // boolean
        return;
    }

    public java.io.File createFilesDir(java.io.File p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        if (v3 == null) goto L_0028;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.addStateSet -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.addStateSet(v0, v2, v3);
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.getState -> int[]
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getState(v1);
        v0 = result;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange(v1, v0);
        return;
    }

    public java.io.File getCodeCacheDir(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.graphics.drawable.DrawableContainer.applyTheme(v1, v2);
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.getState -> int[]
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getState(v1);
        v0 = result;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange(v1, v0);
        return;
    }

     android.content.res.ColorStateList getColorStateList(android.content.Context p0, int p1) {
        v1 = this;
        androidx.appcompat.graphics.drawable.DrawableContainer.clearMutated(v1);
        v0 = 0;
        v1.mMutated = v0; // boolean
        return;
    }

     java.io.File getDataDir(android.content.Context p0) {
        v1 = this;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.cloneConstantState -> androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        result = androidx.appcompat.graphics.drawable.StateListDrawable.cloneConstantState(v1);
        v0 = result;
        return v0;
    }

     android.graphics.drawable.Drawable getDrawable(android.content.Context p0, int p1) {
        v3 = this;
        v0 = new androidx.appcompat.graphics.drawable.StateListDrawable$StateListState();
        v1 = v3.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        v2 = 0;
        v0 = /* new androidx.appcompat.graphics.drawable.StateListDrawable$StateListState(v1, v3, v2); */ androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.<init>(v0, v1, v3, v2);
        return v0;
    }

     java.io.File[] getExternalFilesDirs(android.content.Context p0, java.lang.String p1) {
        v7 = this;
        v8 = p0;
        v0 = 0;
        // interface: android.util.AttributeSet.getAttributeCount -> int
        result = android.util.AttributeSet.getAttributeCount(v8);
        v1 = result;
        v2 = new int[v1];
        v3 = 0;
        if (v3 >= v1) goto L_0052;
        // interface: android.util.AttributeSet.getAttributeNameResource -> int
        result = android.util.AttributeSet.getAttributeNameResource(v8, v3);
        v4 = result;
        switch (v4) { /* packed/sparse-switch */ }
        v5 = v0 + 1;
        v6 = 0;
        // interface: android.util.AttributeSet.getAttributeBooleanValue -> boolean
        result = android.util.AttributeSet.getAttributeBooleanValue(v8, v3, v6);
        v6 = result;
        if (v6 == null) goto L_0044;
        v6 = v4;
        goto L_0046;
        goto L_004c;
        goto L_004c;
        v6 = -v4;
        v0[v2] = v6;
        v0 = v5;
        v3 = v3 + 1;
        goto L_0018;
        // static: android.util.StateSet.trimStateSet -> int[]
        result = android.util.StateSet.trimStateSet(v2, v0);
        v2 = result;
        return v2;
        v0 = v0;
        v0 = v0 + 257;
        v1 = v1 >> v1;
        return v0;
        return;
        return;
    }

     void addRoot(java.lang.String p0, java.io.File p1) {
        v1 = this;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.getChildCount -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.getChildCount(v0);
        v0 = result;
        return v0;
    }

     java.io.File getFileForUri(android.net.Uri p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.getChild -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.getChild(v0, v2);
        v0 = result;
        return v0;
    }

     android.net.Uri getUriForFile(java.io.File p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.indexOfStateSet -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.indexOfStateSet(v0, v2);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        return v0;
    }

     void StateListDrawable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        v0 = v0.mStateSets; // int[][]
        v0 = v0[v0];
        return v0;
    }

    public void attachInfo(android.content.Context p0, android.content.pm.ProviderInfo p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v0 = androidx.appcompat.R$styleable.StateListDrawable; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v5, v8, v7, v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.StateListDrawable_android_visible; // static int
        v2 = 1;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.setVisible -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.setVisible(v3, v1, v2);
        androidx.appcompat.graphics.drawable.StateListDrawable.updateStateFromTypedArray(v3, v0);
        androidx.appcompat.graphics.drawable.StateListDrawable.updateDensity(v3, v5);
        android.content.res.TypedArray.recycle(v0);
        androidx.appcompat.graphics.drawable.StateListDrawable.inflateChildElements(v3, v4, v5, v6, v7, v8);
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.getState -> int[]
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getState(v3);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.onStateChange(v3, v1);
        return;
    }

    public int delete(android.net.Uri p0, java.lang.String p1, java.lang.String[] p2) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public java.lang.String getType(android.net.Uri p0) {
        v1 = this;
        v0 = v1.mMutated; // boolean
        if (v0 != null) goto L_0028;
        // super: androidx.appcompat.graphics.drawable.DrawableContainer.mutate -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.DrawableContainer.mutate(v1);
        v0 = result;
        if (v0 != v1) goto L_0028;
        v0 = v1.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.mutate(v0);
        v0 = 1;
        v1.mMutated = v0; // boolean
        return v1;
    }

    protected android.net.Uri insert(android.net.Uri p0, android.content.ContentValues p1) {
        v4 = this;
        v5 = p0;
        // super: androidx.appcompat.graphics.drawable.DrawableContainer.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.DrawableContainer.onStateChange(v4, v5);
        v0 = result;
        v1 = v4.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.indexOfStateSet -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.indexOfStateSet(v1, v5);
        v1 = result;
        if (v1 >= 0) goto L_0030;
        v2 = v4.mStateListState; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        v3 = android.util.StateSet.WILD_CARD; // static int[]
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.indexOfStateSet -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable$StateListState.indexOfStateSet(v2, v3);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.StateListDrawable.selectDrawable -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.selectDrawable(v4, v1);
        v2 = result;
        if (v2 != null) goto L_0046;
        if (v0 == null) goto L_0042;
        goto L_0046;
        v2 = 0;
        goto L_0048;
        v2 = 1;
        return v2;
    }

    protected int update(android.net.Uri p0, android.content.ContentValues p1, java.lang.String p2, java.lang.String[] p3) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.graphics.drawable.DrawableContainer.setConstantState(v1, v2);
        v0 = (v2 instanceof androidx.appcompat.graphics.drawable.StateListDrawable$StateListState) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v2;
        v0 = (androidx.appcompat.graphics.drawable.StateListDrawable$StateListState) v0;
        v1.mStateListState = v0; // androidx.appcompat.graphics.drawable.StateListDrawable$StateListState
        return;
    }

}
