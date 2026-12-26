package com.google.android.material.resources;

// Decompiled from: Lcom/google/android/material/resources/TextAppearance;
public class TextAppearance {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static final int TYPEFACE_MONOSPACE;
    private static final int TYPEFACE_SANS;
    private static final int TYPEFACE_SERIF;

    // --- Instance Fields ---
    private android.graphics.Typeface font;
    public final java.lang.String fontFamily;
    private final int fontFamilyResourceId;
    private boolean fontResolved;
    public final android.content.res.ColorStateList shadowColor;
    public final float shadowDx;
    public final float shadowDy;
    public final float shadowRadius;
    public final boolean textAllCaps;
    public final android.content.res.ColorStateList textColor;
    public final android.content.res.ColorStateList textColorHint;
    public final android.content.res.ColorStateList textColorLink;
    public final float textSize;
    public final int textStyle;
    public final int typeface;

    static {
        v0 = "TextAppearance";
        com.google.android.material.resources.TextAppearance.TAG = v0; // static java.lang.String
        return;
    }

    public void TextAppearance(android.content.Context p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new java.lang.Object(); */ java.lang.Object.<init>(v5);
        v0 = 0;
        v5.fontResolved = v0; // boolean
        v1 = com.google.android.material.R$styleable.TextAppearance; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v1);
        v1 = result;
        v2 = com.google.android.material.R$styleable.TextAppearance_android_textSize; // static int
        v3 = 0;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v1, v2, v3);
        v2 = result;
        v5.textSize = v2; // float
        v2 = com.google.android.material.R$styleable.TextAppearance_android_textColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v6, v1, v2);
        v2 = result;
        v5.textColor = v2; // android.content.res.ColorStateList
        v2 = com.google.android.material.R$styleable.TextAppearance_android_textColorHint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v6, v1, v2);
        v2 = result;
        v5.textColorHint = v2; // android.content.res.ColorStateList
        v2 = com.google.android.material.R$styleable.TextAppearance_android_textColorLink; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v6, v1, v2);
        v2 = result;
        v5.textColorLink = v2; // android.content.res.ColorStateList
        v2 = com.google.android.material.R$styleable.TextAppearance_android_textStyle; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v2, v0);
        v2 = result;
        v5.textStyle = v2; // int
        v2 = com.google.android.material.R$styleable.TextAppearance_android_typeface; // static int
        v4 = 1;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v2, v4);
        v2 = result;
        v5.typeface = v2; // int
        v2 = com.google.android.material.R$styleable.TextAppearance_fontFamily; // static int
        v4 = com.google.android.material.R$styleable.TextAppearance_android_fontFamily; // static int
        // static: com.google.android.material.resources.MaterialResources.getIndexWithValue -> int
        result = com.google.android.material.resources.MaterialResources.getIndexWithValue(v1, v2, v4);
        v2 = result;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v4 = result;
        v5.fontFamilyResourceId = v4; // int
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v2);
        v4 = result;
        v5.fontFamily = v4; // java.lang.String
        v4 = com.google.android.material.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v4, v0);
        v0 = result;
        v5.textAllCaps = v0; // boolean
        v0 = com.google.android.material.R$styleable.TextAppearance_android_shadowColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v6, v1, v0);
        v0 = result;
        v5.shadowColor = v0; // android.content.res.ColorStateList
        v0 = com.google.android.material.R$styleable.TextAppearance_android_shadowDx; // static int
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v1, v0, v3);
        v0 = result;
        v5.shadowDx = v0; // float
        v0 = com.google.android.material.R$styleable.TextAppearance_android_shadowDy; // static int
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v1, v0, v3);
        v0 = result;
        v5.shadowDy = v0; // float
        v0 = com.google.android.material.R$styleable.TextAppearance_android_shadowRadius; // static int
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v1, v0, v3);
        v0 = result;
        v5.shadowRadius = v0; // float
        android.content.res.TypedArray.recycle(v1);
        return;
    }

    static android.graphics.Typeface access$002(com.google.android.material.resources.TextAppearance p0, android.graphics.Typeface p1) {
        v0 = p0;
        v1 = p1;
        v0.font = v1; // android.graphics.Typeface
        return v1;
    }

    static boolean access$102(com.google.android.material.resources.TextAppearance p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.fontResolved = v1; // boolean
        return v1;
    }

    static void access$200(com.google.android.material.resources.TextAppearance p0) {
        v0 = p0;
        com.google.android.material.resources.TextAppearance.createFallbackTypeface(v0);
        return;
    }

    private void createFallbackTypeface() {
        v2 = this;
        v0 = v2.font; // android.graphics.Typeface
        if (v0 != null) goto L_0020;
        v0 = v2.fontFamily; // java.lang.String
        v1 = v2.textStyle; // int
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v0, v1);
        v0 = result;
        v2.font = v0; // android.graphics.Typeface
        v0 = v2.font; // android.graphics.Typeface
        if (v0 != null) goto L_0078;
        v0 = v2.typeface; // int
        switch (v0) { /* packed/sparse-switch */ }
        v0 = android.graphics.Typeface.DEFAULT; // static android.graphics.Typeface
        v2.font = v0; // android.graphics.Typeface
        goto L_0060;
        v0 = android.graphics.Typeface.MONOSPACE; // static android.graphics.Typeface
        v2.font = v0; // android.graphics.Typeface
        goto L_0060;
        v0 = android.graphics.Typeface.SERIF; // static android.graphics.Typeface
        v2.font = v0; // android.graphics.Typeface
        goto L_0060;
        v0 = android.graphics.Typeface.SANS_SERIF; // static android.graphics.Typeface
        v2.font = v0; // android.graphics.Typeface
        v0 = v2.font; // android.graphics.Typeface
        if (v0 == null) goto L_0078;
        v1 = v2.textStyle; // int
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v0, v1);
        v0 = result;
        v2.font = v0; // android.graphics.Typeface
        return;
        v1 = v0;
        v0 = 0.0f; // 0x00000000
        return v0;
        v0 = v10;
    }

    public void method_41493() {
        v3 = this;
        v4 = v9;
        v0 = v3.fontResolved; // boolean
        if (v0 == null) goto L_0016;
        v0 = v3.font; // android.graphics.Typeface
        return v0;
        // virtual: android.content.Context.isRestricted -> boolean
        result = android.content.Context.isRestricted(v4);
        v0 = result;
        if (v0 != null) goto L_008c;
        v0 = v3.fontFamilyResourceId; // int
        // static: androidx.core.content.res.ResourcesCompat.getFont -> android.graphics.Typeface
        result = androidx.core.content.res.ResourcesCompat.getFont(v4, v0);
        v0 = result;
        v3.font = v0; // android.graphics.Typeface
        if (v0 == null) goto L_008c;
        v1 = v3.textStyle; // int
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v0, v1);
        v0 = result;
        v3.font = v0; // android.graphics.Typeface
        goto L_008c;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Error loading font ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.fontFamily; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "TextAppearance";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v2, v1, v0);
        goto L_008c;
        v0 = exception;
        goto L_008c;
        v0 = exception;
        com.google.android.material.resources.TextAppearance.createFallbackTypeface(v3);
        v0 = 1;
        v3.fontResolved = v0; // boolean
        v0 = v3.font; // android.graphics.Typeface
        return v0;
    }

    public void method_41494() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.fontResolved; // boolean
        if (v0 == null) goto L_0024;
        v0 = v3.font; // android.graphics.Typeface
        com.google.android.material.resources.TextAppearance.updateTextPaintMeasureState(v3, v5, v0);
        return;
        com.google.android.material.resources.TextAppearance.createFallbackTypeface(v3);
        // virtual: android.content.Context.isRestricted -> boolean
        result = android.content.Context.isRestricted(v4);
        v0 = result;
        if (v0 == null) goto L_0048;
        v0 = 1;
        v3.fontResolved = v0; // boolean
        v0 = v3.font; // android.graphics.Typeface
        com.google.android.material.resources.TextAppearance.updateTextPaintMeasureState(v3, v5, v0);
        return;
        v0 = v3.fontFamilyResourceId; // int
        v1 = new com.google.android.material.resources.TextAppearance$1();
        v1 = /* new com.google.android.material.resources.TextAppearance$1(v3, v5, v6); */ com.google.android.material.resources.TextAppearance$1.<init>(v1, v3, v5, v6);
        v2 = 0;
        androidx.core.content.res.ResourcesCompat.getFont(v4, v0, v1, v2);
        goto L_00a4;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Error loading font ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.fontFamily; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "TextAppearance";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v2, v1, v0);
        goto L_00a6;
        v0 = exception;
        goto L_00a4;
        v0 = exception;
        return;
    }

    public void method_41495() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        com.google.android.material.resources.TextAppearance.updateMeasureState(v6, v7, v8, v9);
        v0 = v6.textColor; // android.content.res.ColorStateList
        if (v0 == null) goto L_003a;
        v1 = v8.drawableState; // int[]
        v2 = v6.textColor; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v2);
        v2 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v1, v2);
        v0 = result;
        goto L_003e;
        v0 = -1.7014118346046923e+38f; // 0xff000000
        android.text.TextPaint.setColor(v8, v0);
        v0 = v6.shadowRadius; // float
        v1 = v6.shadowDx; // float
        v2 = v6.shadowDy; // float
        v3 = v6.shadowColor; // android.content.res.ColorStateList
        if (v3 == null) goto L_0074;
        v4 = v8.drawableState; // int[]
        v5 = v6.shadowColor; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v5);
        v5 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v3, v4, v5);
        v3 = result;
        goto L_0076;
        v3 = 0;
        android.text.TextPaint.setShadowLayer(v8, v0, v1, v2, v3);
        return;
    }

    public void method_41496() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // static: com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously -> boolean
        result = com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously();
        v0 = result;
        if (v0 == null) goto L_002e;
        // virtual: com.google.android.material.resources.TextAppearance.getFont -> android.graphics.Typeface
        result = com.google.android.material.resources.TextAppearance.getFont(v1, v2);
        v0 = result;
        com.google.android.material.resources.TextAppearance.updateTextPaintMeasureState(v1, v3, v0);
        goto L_0046;
        com.google.android.material.resources.TextAppearance.getFontAsync(v1, v2, v3, v4);
        v0 = v1.fontResolved; // boolean
        if (v0 != null) goto L_0046;
        v0 = v1.font; // android.graphics.Typeface
        com.google.android.material.resources.TextAppearance.updateTextPaintMeasureState(v1, v3, v0);
        return;
    }

    public void method_41497() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // virtual: android.text.TextPaint.setTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.setTypeface(v3, v4);
        v0 = v2.textStyle; // int
        // virtual: android.graphics.Typeface.getStyle -> int
        result = android.graphics.Typeface.getStyle(v4);
        v1 = result;
        v1 = ~v1;
        v0 &= v1;
        v1 = v0 & 1;
        if (v1 == null) goto L_0030;
        v1 = 1;
        goto L_0032;
        v1 = 0;
        android.text.TextPaint.setFakeBoldText(v3, v1);
        v1 = v0 & 2;
        if (v1 == null) goto L_0048;
        v1 = -0.25f; // 0xbe800000
        goto L_004a;
        v1 = 0;
        android.text.TextPaint.setTextSkewX(v3, v1);
        v1 = v2.textSize; // float
        android.text.TextPaint.setTextSize(v3, v1);
        return;
    }

}
