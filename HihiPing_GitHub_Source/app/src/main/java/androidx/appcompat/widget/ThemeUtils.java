package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ThemeUtils;
 class ThemeUtils {

    // --- Static Fields ---
    static final int[] ACTIVATED_STATE_SET;
    static final int[] CHECKED_STATE_SET;
    static final int[] DISABLED_STATE_SET;
    static final int[] EMPTY_STATE_SET;
    static final int[] FOCUSED_STATE_SET;
    static final int[] NOT_PRESSED_OR_FOCUSED_STATE_SET;
    static final int[] PRESSED_STATE_SET;
    static final int[] SELECTED_STATE_SET;
    private static final int[] TEMP_ARRAY;
    private static final java.lang.ThreadLocal TL_TYPED_VALUE;

    static {
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.appcompat.widget.ThemeUtils.TL_TYPED_VALUE = v0; // static java.lang.ThreadLocal
        v0 = 1;
        v1 = new int[v0];
        v2 = -16842910;
        v3 = 0;
        v0[v1] = v2;
        androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET = v1; // static int[]
        v1 = new int[v0];
        v2 = 16842908;
        v0[v1] = v2;
        androidx.appcompat.widget.ThemeUtils.FOCUSED_STATE_SET = v1; // static int[]
        v1 = new int[v0];
        v2 = 16843518;
        v0[v1] = v2;
        androidx.appcompat.widget.ThemeUtils.ACTIVATED_STATE_SET = v1; // static int[]
        v1 = new int[v0];
        v2 = 16842919;
        v0[v1] = v2;
        androidx.appcompat.widget.ThemeUtils.PRESSED_STATE_SET = v1; // static int[]
        v1 = new int[v0];
        v2 = 16842912;
        v0[v1] = v2;
        androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET = v1; // static int[]
        v1 = new int[v0];
        v2 = 16842913;
        v0[v1] = v2;
        androidx.appcompat.widget.ThemeUtils.SELECTED_STATE_SET = v1; // static int[]
        v1 = 2;
        v1 = new int[v1];
        // fill-array-data v1
        androidx.appcompat.widget.ThemeUtils.NOT_PRESSED_OR_FOCUSED_STATE_SET = v1; // static int[]
        v1 = new int[v3];
        androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET = v1; // static int[]
        v0 = new int[v0];
        androidx.appcompat.widget.ThemeUtils.TEMP_ARRAY = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        v15.field_65278 = v15; // Object
        v255 = Unknown.field_65278; // static Object
    }

    private void ThemeUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.res.ColorStateList createDisabledStateList(int p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = 2;
        v1 = new int[v0];
        v0 = new int[v0];
        v2 = 0;
        v3 = androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET; // static int[]
        v0[v1] = v3;
        v0[v0] = v5;
        v2 = v2 + 1;
        v3 = androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET; // static int[]
        v0[v1] = v3;
        v0[v0] = v4;
        v2 = v2 + 1;
        v3 = new android.content.res.ColorStateList();
        v3 = /* new android.content.res.ColorStateList(v1, v0); */ android.content.res.ColorStateList.<init>(v3, v1, v0);
        return v3;
    }

    public static int getDisabledThemeAttrColor(android.content.Context p0, int p1) {
        v5 = p0;
        v6 = p1;
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList(v5, v6);
        v0 = result;
        if (v0 == null) goto L_0036;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v1 = result;
        if (v1 == null) goto L_0036;
        v1 = androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET; // static int[]
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v2 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v1, v2);
        v1 = result;
        return v1;
        // static: androidx.appcompat.widget.ThemeUtils.getTypedValue -> android.util.TypedValue
        result = androidx.appcompat.widget.ThemeUtils.getTypedValue();
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v5);
        v2 = result;
        v3 = 16842803;
        v4 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v2, v3, v1, v4);
        // virtual: android.util.TypedValue.getFloat -> float
        result = android.util.TypedValue.getFloat(v1);
        v2 = result;
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v5, v6, v2);
        v3 = result;
        return v3;
    }

    public static int getThemeAttrColor(android.content.Context p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = androidx.appcompat.widget.ThemeUtils.TEMP_ARRAY; // static int[]
        v1 = 0;
        v0[v0] = v4;
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v2, v0);
        v0 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.getColor -> int
        result = androidx.appcompat.widget.TintTypedArray.getColor(v0, v1, v1);
        v1 = result;
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return v1;
        v1 = exception;
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        throw v1;
    }

    static int getThemeAttrColor(android.content.Context p0, int p1, float p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // static: androidx.appcompat.widget.ThemeUtils.getThemeAttrColor -> int
        result = androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(v3, v4);
        v0 = result;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v0);
        v1 = result;
        v2 = (float) v1;
        v2 = v2 * v5;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v0, v2);
        v2 = result;
        return v2;
    }

    public static android.content.res.ColorStateList getThemeAttrColorStateList(android.content.Context p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = androidx.appcompat.widget.ThemeUtils.TEMP_ARRAY; // static int[]
        v1 = 0;
        v0[v0] = v4;
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v2, v0);
        v0 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v1);
        v1 = result;
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return v1;
        v1 = exception;
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        throw v1;
    }

    private static android.util.TypedValue getTypedValue() {
        v0 = androidx.appcompat.widget.ThemeUtils.TL_TYPED_VALUE; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v1 = result;
        v1 = (android.util.TypedValue) v0;
        if (v1 != null) goto L_0026;
        v2 = new android.util.TypedValue();
        v2 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v2);
        v1 = v2;
        java.lang.ThreadLocal.set(v0, v1);
        return v1;
    }

}
