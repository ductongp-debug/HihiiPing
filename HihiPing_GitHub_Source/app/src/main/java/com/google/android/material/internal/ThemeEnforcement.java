package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/ThemeEnforcement;
public final class ThemeEnforcement {

    // --- Static Fields ---
    private static final int[] APPCOMPAT_CHECK_ATTRS;
    private static java.lang.String APPCOMPAT_THEME_NAME;
    private static final int[] MATERIAL_CHECK_ATTRS;
    private static java.lang.String MATERIAL_THEME_NAME;

    static {
        v0 = "Theme.AppCompat";
        com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_THEME_NAME = v0; // static java.lang.String
        v0 = "Theme.MaterialComponents";
        com.google.android.material.internal.ThemeEnforcement.MATERIAL_THEME_NAME = v0; // static java.lang.String
        v0 = 1;
        v1 = new int[v0];
        v2 = com.google.android.material.R$attr.colorPrimary; // static int
        v3 = 0;
        v0[v1] = v2;
        com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_CHECK_ATTRS = v1; // static int[]
        v0 = new int[v0];
        v1 = com.google.android.material.R$attr.colorSecondary; // static int
        v0[v0] = v1;
        com.google.android.material.internal.ThemeEnforcement.MATERIAL_CHECK_ATTRS = v0; // static int[]
        return;
    }

    private void ThemeEnforcement() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void checkAppCompatTheme(android.content.Context p0) {
        v2 = p0;
        v0 = com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_CHECK_ATTRS; // static int[]
        v1 = "Theme.AppCompat";
        com.google.android.material.internal.ThemeEnforcement.checkTheme(v2, v0, v1);
        return;
    }

    private static void checkCompatibleTheme(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = com.google.android.material.R$styleable.ThemeEnforcement; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v3, v4, v0, v5, v6);
        v0 = result;
        v1 = com.google.android.material.R$styleable.ThemeEnforcement_enforceMaterialTheme; // static int
        v2 = 0;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        if (v1 == null) goto L_003a;
        com.google.android.material.internal.ThemeEnforcement.checkMaterialTheme(v3);
        com.google.android.material.internal.ThemeEnforcement.checkAppCompatTheme(v3);
        return;
    }

    public static void checkMaterialTheme(android.content.Context p0) {
        v2 = p0;
        v0 = com.google.android.material.internal.ThemeEnforcement.MATERIAL_CHECK_ATTRS; // static int[]
        v1 = "Theme.MaterialComponents";
        com.google.android.material.internal.ThemeEnforcement.checkTheme(v2, v0, v1);
        return;
    }

    private static void checkTextAppearance(android.content.Context p0, android.util.AttributeSet p1, int[] p2, int p3, int p4, int[] p5) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v10 = p5;
        v0 = com.google.android.material.R$styleable.ThemeEnforcement; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v0, v8, v9);
        v0 = result;
        v1 = com.google.android.material.R$styleable.ThemeEnforcement_enforceTextAppearance; // static int
        v2 = 0;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        if (v1 != null) goto L_003e;
        android.content.res.TypedArray.recycle(v0);
        return;
        if (v10 == null) goto L_005a;
        v3 = v10.length;
        if (v3 != null) goto L_004c;
        goto L_005a;
        result = com.google.android.material.internal.ThemeEnforcement.isCustomTextAppearanceValid(v5, v6, v7, v8, v9, v10); // boolean
        v2 = result;
        goto L_006e;
        v3 = com.google.android.material.R$styleable.ThemeEnforcement_android_textAppearance; // static int
        v4 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v4);
        v3 = result;
        if (v3 == v4) goto L_006e;
        v2 = 1;
        android.content.res.TypedArray.recycle(v0);
        if (v2 == null) goto L_007a;
        return;
        v3 = new java.lang.IllegalArgumentException();
        v4 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).";
        v3 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v3, v4);
        throw v3;
    }

    private static void checkTheme(android.content.Context p0, int[] p1, java.lang.String p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // static: com.google.android.material.internal.ThemeEnforcement.isTheme -> boolean
        result = com.google.android.material.internal.ThemeEnforcement.isTheme(v3, v4);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "The style on this component requires your app theme to be ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = " (or a descendant).";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static boolean isAppCompatTheme(android.content.Context p0) {
        v1 = p0;
        v0 = com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_CHECK_ATTRS; // static int[]
        // static: com.google.android.material.internal.ThemeEnforcement.isTheme -> boolean
        result = com.google.android.material.internal.ThemeEnforcement.isTheme(v1, v0);
        v0 = result;
        return v0;
    }

    private static boolean isCustomTextAppearanceValid(android.content.Context p0, android.util.AttributeSet p1, int[] p2, int p3, int p4, int[] p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v9, v10, v11);
        v0 = result;
        v1 = v12.length;
        v2 = 0;
        v3 = 0;
        if (v3 >= v1) goto L_004e;
        v4 = v0[v12];
        v5 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v4, v5);
        v6 = result;
        if (v6 != v5) goto L_0046;
        android.content.res.TypedArray.recycle(v0);
        return v2;
        v3 = v3 + 1;
        goto L_0028;
        android.content.res.TypedArray.recycle(v0);
        v1 = 1;
        return v1;
    }

    public static boolean isMaterialTheme(android.content.Context p0) {
        v1 = p0;
        v0 = com.google.android.material.internal.ThemeEnforcement.MATERIAL_CHECK_ATTRS; // static int[]
        // static: com.google.android.material.internal.ThemeEnforcement.isTheme -> boolean
        result = com.google.android.material.internal.ThemeEnforcement.isTheme(v1, v0);
        v0 = result;
        return v0;
    }

    private static boolean isTheme(android.content.Context p0, int[] p1) {
        v2 = p0;
        v3 = p1;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v2, v3);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v1);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        return v1;
    }

    public static android.content.res.TypedArray obtainStyledAttributes(android.content.Context p0, android.util.AttributeSet p1, int[] p2, int p3, int p4, int[] p5) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v6 = p5;
        com.google.android.material.internal.ThemeEnforcement.checkCompatibleTheme(v1, v2, v4, v5);
        com.google.android.material.internal.ThemeEnforcement.checkTextAppearance(v1, v2, v3, v4, v5, v6);
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v1, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public static androidx.appcompat.widget.TintTypedArray obtainTintedStyledAttributes(android.content.Context p0, android.util.AttributeSet p1, int[] p2, int p3, int p4, int[] p5) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v6 = p5;
        com.google.android.material.internal.ThemeEnforcement.checkCompatibleTheme(v1, v2, v4, v5);
        com.google.android.material.internal.ThemeEnforcement.checkTextAppearance(v1, v2, v3, v4, v5, v6);
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v1, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

}
