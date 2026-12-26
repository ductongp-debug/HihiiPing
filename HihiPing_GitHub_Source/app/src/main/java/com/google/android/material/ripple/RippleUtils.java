package com.google.android.material.ripple;

// Decompiled from: Lcom/google/android/material/ripple/RippleUtils;
public class RippleUtils {

    // --- Static Fields ---
    private static final int[] FOCUSED_STATE_SET;
    private static final int[] HOVERED_FOCUSED_STATE_SET;
    private static final int[] HOVERED_STATE_SET;
    private static final int[] PRESSED_STATE_SET;
    private static final int[] SELECTED_FOCUSED_STATE_SET;
    private static final int[] SELECTED_HOVERED_FOCUSED_STATE_SET;
    private static final int[] SELECTED_HOVERED_STATE_SET;
    private static final int[] SELECTED_PRESSED_STATE_SET;
    private static final int[] SELECTED_STATE_SET;
    public static final boolean USE_FRAMEWORK_RIPPLE;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 1;
        v2 = 0;
        v3 = 21;
        if (v0 < v3) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE = v0; // static boolean
        v0 = new int[v1];
        v3 = 16842919;
        v0[v0] = v3;
        com.google.android.material.ripple.RippleUtils.PRESSED_STATE_SET = v0; // static int[]
        v0 = 2;
        v3 = new int[v0];
        // fill-array-data v3
        com.google.android.material.ripple.RippleUtils.HOVERED_FOCUSED_STATE_SET = v3; // static int[]
        v3 = new int[v1];
        v4 = 16842908;
        v0[v3] = v4;
        com.google.android.material.ripple.RippleUtils.FOCUSED_STATE_SET = v3; // static int[]
        v3 = new int[v1];
        v4 = 16843623;
        v0[v3] = v4;
        com.google.android.material.ripple.RippleUtils.HOVERED_STATE_SET = v3; // static int[]
        v3 = new int[v0];
        // fill-array-data v3
        com.google.android.material.ripple.RippleUtils.SELECTED_PRESSED_STATE_SET = v3; // static int[]
        v3 = 3;
        v3 = new int[v3];
        // fill-array-data v3
        com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_FOCUSED_STATE_SET = v3; // static int[]
        v3 = new int[v0];
        // fill-array-data v3
        com.google.android.material.ripple.RippleUtils.SELECTED_FOCUSED_STATE_SET = v3; // static int[]
        v0 = new int[v0];
        // fill-array-data v0
        com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_STATE_SET = v0; // static int[]
        v0 = new int[v1];
        v1 = 16842913;
        v0[v0] = v1;
        com.google.android.material.ripple.RippleUtils.SELECTED_STATE_SET = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        androidx.annotation.VisibleForTesting.PACKAGE_PRIVATE = v3; // static int
        v0 = v1 - v1;
        v0 = v0;
        v0 = v0;
        v0 = v1 | v1;
        v0 = v1 - v1;
        v0 = v0;
        v0 = v161;
        v1 = v0;
        androidx.annotation.VisibleForTesting.PACKAGE_PRIVATE = v3; // static int
        v0 = v1 - v1;
        v0 = v0;
        v0 = v0;
        v0 = v1 | v1;
        v0 = v1 - v1;
        v0 = v0;
        v0 = v0;
        v0 = v1 | v1;
        androidx.annotation.VisibleForTesting.PACKAGE_PRIVATE = v3; // static int
    }

    private void RippleUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.res.ColorStateList convertToRippleDrawableColor(android.content.res.ColorStateList p0) {
        v6 = p0;
        v0 = com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE; // static boolean
        if (v0 == null) goto L_005c;
        v0 = 2;
        v1 = new int[v0];
        v2 = new int[v0];
        v3 = 0;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_PRESSED_STATE_SET; // static int[]
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v4);
        v4 = result;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = android.util.StateSet.NOTHING; // static int[]
        v0[v1] = v4;
        v4 = com.google.android.material.ripple.RippleUtils.PRESSED_STATE_SET; // static int[]
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v4);
        v4 = result;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = new android.content.res.ColorStateList();
        v4 = /* new android.content.res.ColorStateList(v1, v2); */ android.content.res.ColorStateList.<init>(v4, v1, v2);
        return v4;
        v0 = 10;
        v1 = new int[v0];
        v2 = new int[v0];
        v3 = 0;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_PRESSED_STATE_SET; // static int[]
        v0[v1] = v4;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v4);
        v4 = result;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_FOCUSED_STATE_SET; // static int[]
        v0[v1] = v4;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v4);
        v4 = result;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_FOCUSED_STATE_SET; // static int[]
        v0[v1] = v4;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v4);
        v4 = result;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_STATE_SET; // static int[]
        v0[v1] = v4;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v4);
        v4 = result;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = com.google.android.material.ripple.RippleUtils.SELECTED_STATE_SET; // static int[]
        v0[v1] = v4;
        v4 = 0;
        v0[v2] = v4;
        v3 = v3 + 1;
        v5 = com.google.android.material.ripple.RippleUtils.PRESSED_STATE_SET; // static int[]
        v0[v1] = v5;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v5);
        v5 = result;
        v0[v2] = v5;
        v3 = v3 + 1;
        v5 = com.google.android.material.ripple.RippleUtils.HOVERED_FOCUSED_STATE_SET; // static int[]
        v0[v1] = v5;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v5);
        v5 = result;
        v0[v2] = v5;
        v3 = v3 + 1;
        v5 = com.google.android.material.ripple.RippleUtils.FOCUSED_STATE_SET; // static int[]
        v0[v1] = v5;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v5);
        v5 = result;
        v0[v2] = v5;
        v3 = v3 + 1;
        v5 = com.google.android.material.ripple.RippleUtils.HOVERED_STATE_SET; // static int[]
        v0[v1] = v5;
        // static: com.google.android.material.ripple.RippleUtils.getColorForState -> int
        result = com.google.android.material.ripple.RippleUtils.getColorForState(v6, v5);
        v5 = result;
        v0[v2] = v5;
        v3 = v3 + 1;
        v5 = android.util.StateSet.NOTHING; // static int[]
        v0[v1] = v5;
        v0[v2] = v4;
        v3 = v3 + 1;
        v4 = new android.content.res.ColorStateList();
        v4 = /* new android.content.res.ColorStateList(v1, v2); */ android.content.res.ColorStateList.<init>(v4, v1, v2);
        return v4;
    }

    private static int doubleAlpha(int p0) {
        v2 = p0;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v2);
        v0 = result;
        v0 = v0 * 2;
        v1 = 255;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v2, v0);
        v1 = result;
        return v1;
    }

    private static int getColorForState(android.content.res.ColorStateList p0, int[] p1) {
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_0020;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v2);
        v0 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v2, v3, v0);
        v0 = result;
        goto L_0022;
        v0 = 0;
        v1 = com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE; // static boolean
        if (v1 == null) goto L_0036;
        // static: com.google.android.material.ripple.RippleUtils.doubleAlpha -> int
        result = com.google.android.material.ripple.RippleUtils.doubleAlpha(v0);
        v1 = result;
        goto L_0038;
        v1 = v0;
        return v1;
    }

}
