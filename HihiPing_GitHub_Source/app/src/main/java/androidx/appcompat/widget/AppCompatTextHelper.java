package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatTextHelper;
 class AppCompatTextHelper {

    // --- Static Fields ---
    private static final int MONOSPACE;
    private static final int SANS;
    private static final int SERIF;

    // --- Instance Fields ---
    private boolean mAsyncFontPending;
    private final androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper mAutoSizeTextHelper;
    private androidx.appcompat.widget.TintInfo mDrawableBottomTint;
    private androidx.appcompat.widget.TintInfo mDrawableEndTint;
    private androidx.appcompat.widget.TintInfo mDrawableLeftTint;
    private androidx.appcompat.widget.TintInfo mDrawableRightTint;
    private androidx.appcompat.widget.TintInfo mDrawableStartTint;
    private androidx.appcompat.widget.TintInfo mDrawableTopTint;
    private android.graphics.Typeface mFontTypeface;
    private int mStyle;
    private final android.widget.TextView mView;

     void AppCompatTextHelper(android.widget.TextView p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mStyle = v0; // int
        v1.mView = v2; // android.widget.TextView
        v0 = new androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper(v2); */ androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.<init>(v0, v2);
        v1.mAutoSizeTextHelper = v0; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        return;
    }

    private void applyCompoundDrawableTint(android.graphics.drawable.Drawable p0, androidx.appcompat.widget.TintInfo p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_0026;
        if (v3 == null) goto L_0026;
        v0 = v1.mView; // android.widget.TextView
        // virtual: android.widget.TextView.getDrawableState -> int[]
        result = android.widget.TextView.getDrawableState(v0);
        v0 = result;
        androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(v2, v3, v0);
        return;
    }

    private static androidx.appcompat.widget.TintInfo createTintInfo(android.content.Context p0, androidx.appcompat.widget.AppCompatDrawableManager p1, int p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatDrawableManager.getTintList(v4, v3, v5);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = new androidx.appcompat.widget.TintInfo();
        v1 = /* new androidx.appcompat.widget.TintInfo(); */ androidx.appcompat.widget.TintInfo.<init>(v1);
        v2 = 1;
        v1.mHasTintList = v2; // boolean
        v1.mTintList = v0; // android.content.res.ColorStateList
        return v1;
        v1 = 0;
        return v1;
    }

    private void setTextSizeInternal(int p0, float p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setTextSizeInternal(v0, v2, v3);
        return;
    }

    private void updateTypefaceAndStyle(android.content.Context p0, androidx.appcompat.widget.TintTypedArray p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = androidx.appcompat.R$styleable.TextAppearance_android_textStyle; // static int
        v1 = v6.mStyle; // int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v8, v0, v1);
        v0 = result;
        v6.mStyle = v0; // int
        v0 = androidx.appcompat.R$styleable.TextAppearance_android_fontFamily; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v8, v0);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 != null) goto L_008c;
        v0 = androidx.appcompat.R$styleable.TextAppearance_fontFamily; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v8, v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        goto L_008c;
        v0 = androidx.appcompat.R$styleable.TextAppearance_android_typeface; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v8, v0);
        v0 = result;
        if (v0 == null) goto L_008a;
        v6.mAsyncFontPending = v2; // boolean
        v0 = androidx.appcompat.R$styleable.TextAppearance_android_typeface; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v8, v0, v1);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_008a;
        v1 = android.graphics.Typeface.MONOSPACE; // static android.graphics.Typeface
        v6.mFontTypeface = v1; // android.graphics.Typeface
        goto L_008a;
        v1 = android.graphics.Typeface.SERIF; // static android.graphics.Typeface
        v6.mFontTypeface = v1; // android.graphics.Typeface
        goto L_008a;
        v1 = android.graphics.Typeface.SANS_SERIF; // static android.graphics.Typeface
        v6.mFontTypeface = v1; // android.graphics.Typeface
        return;
        v0 = 0;
        v6.mFontTypeface = v0; // android.graphics.Typeface
        v0 = androidx.appcompat.R$styleable.TextAppearance_fontFamily; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v8, v0);
        v0 = result;
        if (v0 == null) goto L_00a8;
        v0 = androidx.appcompat.R$styleable.TextAppearance_fontFamily; // static int
        goto L_00ac;
        v0 = androidx.appcompat.R$styleable.TextAppearance_android_fontFamily; // static int
        // virtual: android.content.Context.isRestricted -> boolean
        result = android.content.Context.isRestricted(v7);
        v3 = result;
        if (v3 != null) goto L_00f4;
        v3 = new java.lang.ref.WeakReference();
        v4 = v6.mView; // android.widget.TextView
        v3 = /* new java.lang.ref.WeakReference(v4); */ java.lang.ref.WeakReference.<init>(v3, v4);
        v4 = new androidx.appcompat.widget.AppCompatTextHelper$1();
        v4 = /* new androidx.appcompat.widget.AppCompatTextHelper$1(v6, v3); */ androidx.appcompat.widget.AppCompatTextHelper$1.<init>(v4, v6, v3);
        v5 = v6.mStyle; // int
        // virtual: androidx.appcompat.widget.TintTypedArray.getFont -> android.graphics.Typeface
        result = androidx.appcompat.widget.TintTypedArray.getFont(v8, v0, v5, v4);
        v5 = result;
        v6.mFontTypeface = v5; // android.graphics.Typeface
        if (v5 != null) goto L_00e6;
        goto L_00e8;
        v1 = 0;
        v6.mAsyncFontPending = v1; // boolean
        goto L_00f4;
        v1 = exception;
        goto L_00f4;
        v1 = exception;
        v1 = v6.mFontTypeface; // android.graphics.Typeface
        if (v1 != null) goto L_0118;
        // virtual: androidx.appcompat.widget.TintTypedArray.getString -> java.lang.String
        result = androidx.appcompat.widget.TintTypedArray.getString(v8, v0);
        v1 = result;
        if (v1 == null) goto L_0118;
        v2 = v6.mStyle; // int
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v1, v2);
        v2 = result;
        v6.mFontTypeface = v2; // android.graphics.Typeface
        return;
        v1 = v0;
        return;
        v0 = v4;
    }

     float getInterpolation(float p0) {
        v5 = this;
        v0 = v5.mDrawableLeftTint; // androidx.appcompat.widget.TintInfo
        v1 = 2;
        v2 = 0;
        if (v0 != null) goto L_0028;
        v0 = v5.mDrawableTopTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_0028;
        v0 = v5.mDrawableRightTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_0028;
        v0 = v5.mDrawableBottomTint; // androidx.appcompat.widget.TintInfo
        if (v0 == null) goto L_0070;
        v0 = v5.mView; // android.widget.TextView
        // virtual: android.widget.TextView.getCompoundDrawables -> android.graphics.drawable.Drawable[]
        result = android.widget.TextView.getCompoundDrawables(v0);
        v0 = result;
        v3 = v0[v0];
        v4 = v5.mDrawableLeftTint; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawableTint(v5, v3, v4);
        v3 = 1;
        v3 = v0[v0];
        v4 = v5.mDrawableTopTint; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawableTint(v5, v3, v4);
        v3 = v0[v0];
        v4 = v5.mDrawableRightTint; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawableTint(v5, v3, v4);
        v3 = 3;
        v3 = v0[v0];
        v4 = v5.mDrawableBottomTint; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawableTint(v5, v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 17;
        if (v0 < v3) goto L_00b4;
        v0 = v5.mDrawableStartTint; // androidx.appcompat.widget.TintInfo
        if (v0 != null) goto L_008c;
        v0 = v5.mDrawableEndTint; // androidx.appcompat.widget.TintInfo
        if (v0 == null) goto L_00b4;
        v0 = v5.mView; // android.widget.TextView
        // virtual: android.widget.TextView.getCompoundDrawablesRelative -> android.graphics.drawable.Drawable[]
        result = android.widget.TextView.getCompoundDrawablesRelative(v0);
        v0 = result;
        v2 = v0[v0];
        v3 = v5.mDrawableStartTint; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawableTint(v5, v2, v3);
        v1 = v0[v0];
        v2 = v5.mDrawableEndTint; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawableTint(v5, v1, v2);
        return;
    }

    static {
        v1 = v5;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.autoSizeText(v0);
        return;
    }

     float getInterpolation(float p0) {
        v1 = this;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMaxTextSize -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMaxTextSize(v0);
        v0 = result;
        return v0;
    }

     void AppCompatTextHelper(float[] p0) {
        v1 = this;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMinTextSize -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMinTextSize(v0);
        v0 = result;
        return v0;
    }

     float getInterpolation(float p0) {
        v1 = this;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeStepGranularity -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeStepGranularity(v0);
        v0 = result;
        return v0;
    }

     android.graphics.drawable.Drawable getThemeUpIndicator() {
        v1 = this;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextAvailableSizes -> int[]
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextAvailableSizes(v0);
        v0 = result;
        return v0;
    }

     void setActionBarDescription(int p0) {
        v1 = this;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextType -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextType(v0);
        v0 = result;
        return v0;
    }

     void setActionBarUpIndicator(android.graphics.drawable.Drawable p0, int p1) {
        v1 = this;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.isAutoSizeEnabled -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.isAutoSizeEnabled(v0);
        v0 = result;
        return v0;
    }

     androidx.legacy.app.ActionBarDrawerToggle$Delegate getDrawerToggleDelegate() {
        v18 = this;
        v19 = v25;
        v20 = v26;
        v0 = v18;
        v1 = v19;
        v2 = v20;
        v3 = v0.mView; // android.widget.TextView
        // virtual: android.widget.TextView.getContext -> android.content.Context
        result = android.widget.TextView.getContext(v3);
        v3 = result;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        v4 = result;
        v5 = androidx.appcompat.R$styleable.AppCompatTextHelper; // static int[]
        v6 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v1, v5, v2, v6);
        v5 = result;
        v7 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_textAppearance; // static int
        v8 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v7, v8);
        v7 = result;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableLeft; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v9);
        v9 = result;
        if (v9 == null) goto L_0070;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableLeft; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v6);
        v9 = result;
        // static: androidx.appcompat.widget.AppCompatTextHelper.createTintInfo -> androidx.appcompat.widget.TintInfo
        result = androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(v3, v4, v9);
        v9 = result;
        v0.mDrawableLeftTint = v9; // androidx.appcompat.widget.TintInfo
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableTop; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v9);
        v9 = result;
        if (v9 == null) goto L_0098;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableTop; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v6);
        v9 = result;
        // static: androidx.appcompat.widget.AppCompatTextHelper.createTintInfo -> androidx.appcompat.widget.TintInfo
        result = androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(v3, v4, v9);
        v9 = result;
        v0.mDrawableTopTint = v9; // androidx.appcompat.widget.TintInfo
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableRight; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v9);
        v9 = result;
        if (v9 == null) goto L_00c0;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableRight; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v6);
        v9 = result;
        // static: androidx.appcompat.widget.AppCompatTextHelper.createTintInfo -> androidx.appcompat.widget.TintInfo
        result = androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(v3, v4, v9);
        v9 = result;
        v0.mDrawableRightTint = v9; // androidx.appcompat.widget.TintInfo
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableBottom; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v9);
        v9 = result;
        if (v9 == null) goto L_00e8;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableBottom; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v6);
        v9 = result;
        // static: androidx.appcompat.widget.AppCompatTextHelper.createTintInfo -> androidx.appcompat.widget.TintInfo
        result = androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(v3, v4, v9);
        v9 = result;
        v0.mDrawableBottomTint = v9; // androidx.appcompat.widget.TintInfo
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        v10 = 17;
        if (v9 < v10) goto L_0144;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableStart; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v9);
        v9 = result;
        if (v9 == null) goto L_011c;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableStart; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v6);
        v9 = result;
        // static: androidx.appcompat.widget.AppCompatTextHelper.createTintInfo -> androidx.appcompat.widget.TintInfo
        result = androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(v3, v4, v9);
        v9 = result;
        v0.mDrawableStartTint = v9; // androidx.appcompat.widget.TintInfo
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v9);
        v9 = result;
        if (v9 == null) goto L_0144;
        v9 = androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v6);
        v9 = result;
        // static: androidx.appcompat.widget.AppCompatTextHelper.createTintInfo -> androidx.appcompat.widget.TintInfo
        result = androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(v3, v4, v9);
        v9 = result;
        v0.mDrawableEndTint = v9; // androidx.appcompat.widget.TintInfo
        androidx.appcompat.widget.TintTypedArray.recycle(v5);
        v9 = v0.mView; // android.widget.TextView
        // virtual: android.widget.TextView.getTransformationMethod -> android.text.method.TransformationMethod
        result = android.widget.TextView.getTransformationMethod(v9);
        v9 = result;
        v9 = (v9 instanceof android.text.method.PasswordTransformationMethod) ? 1 : 0;
        v10 = 0;
        v11 = 0;
        v12 = 0;
        v13 = 0;
        v14 = 0;
        v15 = 23;
        if (v7 == v8) goto L_0206;
        v8 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v7, v8);
        v5 = result;
        if (v9 != null) goto L_019c;
        v8 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_019c;
        v8 = 1;
        v11 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v5, v11, v6);
        v10 = result;
        v11 = v8;
        androidx.appcompat.widget.AppCompatTextHelper.updateTypefaceAndStyle(v0, v3, v5);
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        if (v8 >= v15) goto L_0200;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_01c6;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v5, v8);
        v12 = result;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_01e2;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v5, v8);
        v13 = result;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorLink; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_0200;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorLink; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v5, v8);
        v8 = result;
        v14 = v8;
        androidx.appcompat.widget.TintTypedArray.recycle(v5);
        v8 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v1, v8, v2, v6);
        v5 = result;
        if (v9 != null) goto L_0234;
        v8 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_0234;
        v11 = 1;
        v8 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v5, v8, v6);
        v10 = result;
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        if (v8 >= v15) goto L_0290;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_0258;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v5, v8);
        v12 = result;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_0274;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v5, v8);
        v13 = result;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorLink; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_0290;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textColorLink; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v5, v8);
        v14 = result;
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        v15 = 28;
        if (v8 < v15) goto L_02ca;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v5, v8);
        v8 = result;
        if (v8 == null) goto L_02ca;
        v8 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        v15 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v5, v8, v15);
        v8 = result;
        if (v8 != null) goto L_02ca;
        v8 = v0.mView; // android.widget.TextView
        v15 = 0;
        android.widget.TextView.setTextSize(v8, v6, v15);
        androidx.appcompat.widget.AppCompatTextHelper.updateTypefaceAndStyle(v0, v3, v5);
        androidx.appcompat.widget.TintTypedArray.recycle(v5);
        if (v12 == null) goto L_02e4;
        v8 = v0.mView; // android.widget.TextView
        android.widget.TextView.setTextColor(v8, v12);
        if (v13 == null) goto L_02f2;
        v8 = v0.mView; // android.widget.TextView
        android.widget.TextView.setHintTextColor(v8, v13);
        if (v14 == null) goto L_0300;
        v8 = v0.mView; // android.widget.TextView
        android.widget.TextView.setLinkTextColor(v8, v14);
        if (v9 != null) goto L_030e;
        if (v11 == null) goto L_030e;
        androidx.appcompat.widget.AppCompatTextHelper.setAllCaps(v0, v10);
        v8 = v0.mFontTypeface; // android.graphics.Typeface
        if (v8 == null) goto L_0324;
        v15 = v0.mView; // android.widget.TextView
        v6 = v0.mStyle; // int
        android.widget.TextView.setTypeface(v15, v8, v6);
        v6 = v0.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.loadFromAttributes(v6, v1, v2);
        v6 = androidx.core.widget.AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v6 == null) goto L_03d6;
        v6 = v0.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextType -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextType(v6);
        v6 = result;
        if (v6 == null) goto L_03cc;
        v6 = v0.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextAvailableSizes -> int[]
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeTextAvailableSizes(v6);
        v6 = result;
        v8 = v6.length;
        if (v8 <= 0) goto L_03c2;
        v8 = v0.mView; // android.widget.TextView
        // virtual: android.widget.TextView.getAutoSizeStepGranularity -> int
        result = android.widget.TextView.getAutoSizeStepGranularity(v8);
        v8 = result;
        v8 = (float) v8;
        v15 = -1.0f; // 0xbf800000
        v8 = cmpl-float(v8, v15);
        if (v8 == null) goto L_03ac;
        v8 = v0.mView; // android.widget.TextView
        v15 = v0.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMinTextSize -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMinTextSize(v15);
        v15 = result;
        v2 = v0.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMaxTextSize -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeMaxTextSize(v2);
        v2 = result;
        v16 = v4;
        v4 = v0.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeStepGranularity -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getAutoSizeStepGranularity(v4);
        v4 = result;
        v17 = v5;
        v5 = 0;
        android.widget.TextView.setAutoSizeTextTypeUniformWithConfiguration(v8, v15, v2, v4, v5);
        goto L_03de;
        v16 = v4;
        v17 = v5;
        v5 = 0;
        v2 = v0.mView; // android.widget.TextView
        android.widget.TextView.setAutoSizeTextTypeUniformWithPresetSizes(v2, v6, v5);
        goto L_03de;
        v16 = v4;
        v17 = v5;
        goto L_03de;
        v16 = v4;
        v17 = v5;
        goto L_03de;
        v16 = v4;
        v17 = v5;
        v2 = androidx.appcompat.R$styleable.AppCompatTextView; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v1, v2);
        v2 = result;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_firstBaselineToTopHeight; // static int
        v5 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v4, v5);
        v4 = result;
        v6 = androidx.appcompat.R$styleable.AppCompatTextView_lastBaselineToBottomHeight; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v6, v5);
        v6 = result;
        v8 = androidx.appcompat.R$styleable.AppCompatTextView_lineHeight; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v8, v5);
        v8 = result;
        androidx.appcompat.widget.TintTypedArray.recycle(v2);
        if (v4 == v5) goto L_0424;
        v15 = v0.mView; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setFirstBaselineToTopHeight(v15, v4);
        if (v6 == v5) goto L_0432;
        v15 = v0.mView; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setLastBaselineToBottomHeight(v15, v6);
        if (v8 == v5) goto L_0440;
        v5 = v0.mView; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setLineHeight(v5, v8);
        return;
    }

     void AppCompatTextHelper(android.app.Activity p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mAsyncFontPending; // boolean
        if (v0 == null) goto L_0032;
        v2.mFontTypeface = v4; // android.graphics.Typeface
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v3);
        v0 = result;
        v0 = (android.widget.TextView) v0;
        if (v0 == null) goto L_0032;
        v1 = v2.mStyle; // int
        android.widget.TextView.setTypeface(v0, v4, v1);
        return;
    }

     void AppCompatTextHelper(androidx.legacy.app.ActionBarDrawerToggle p0, android.graphics.drawable.Drawable p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v0 = androidx.core.widget.AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 != null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.autoSizeText(v1);
        return;
    }

     void copyBounds(android.graphics.Rect p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        v0 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v5, v6, v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_003c;
        v1 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        androidx.appcompat.widget.AppCompatTextHelper.setAllCaps(v4, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 23;
        if (v1 >= v3) goto L_0072;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0072;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0072;
        v3 = v4.mView; // android.widget.TextView
        android.widget.TextView.setTextColor(v3, v1);
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_00a0;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        v3 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v0, v1, v3);
        v1 = result;
        if (v1 != null) goto L_00a0;
        v1 = v4.mView; // android.widget.TextView
        v3 = 0;
        android.widget.TextView.setTextSize(v1, v2, v3);
        androidx.appcompat.widget.AppCompatTextHelper.updateTypefaceAndStyle(v4, v5, v0);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        v1 = v4.mFontTypeface; // android.graphics.Typeface
        if (v1 == null) goto L_00c2;
        v2 = v4.mView; // android.widget.TextView
        v3 = v4.mStyle; // int
        android.widget.TextView.setTypeface(v2, v1, v3);
        return;
    }

     void draw(android.graphics.Canvas p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mView; // android.widget.TextView
        android.widget.TextView.setAllCaps(v0, v2);
        return;
    }

     float getPosition() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setAutoSizeTextTypeUniformWithConfiguration(v0, v2, v3, v4, v5);
        return;
    }

     void invalidateSelf() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setAutoSizeTextTypeUniformWithPresetSizes(v0, v2, v3);
        return;
    }

     void setOffset(float p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mAutoSizeTextHelper; // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setAutoSizeTextTypeWithDefaults(v0, v2);
        return;
    }

     void setPosition(float p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = androidx.core.widget.AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 != null) goto L_0026;
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.isAutoSizeEnabled -> boolean
        result = androidx.appcompat.widget.AppCompatTextHelper.isAutoSizeEnabled(v1);
        v0 = result;
        if (v0 != null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.setTextSizeInternal(v1, v2, v3);
        return;
    }

}
