package com.google.android.material.chip;

// Decompiled from: Lcom/google/android/material/chip/Chip;
public class Chip extends androidx.appcompat.widget.AppCompatCheckBox implements com.google.android.material.chip.ChipDrawable$Delegate {

    // --- Static Fields ---
    private static final int CLOSE_ICON_VIRTUAL_ID;
    private static final android.graphics.Rect EMPTY_BOUNDS;
    private static java.lang.String NAMESPACE_ANDROID;
    private static final int[] SELECTED_STATE;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private com.google.android.material.chip.ChipDrawable chipDrawable;
    private boolean closeIconFocused;
    private boolean closeIconHovered;
    private boolean closeIconPressed;
    private boolean deferredCheckedValue;
    private int focusedVirtualView;
    private final androidx.core.content.res.ResourcesCompat$FontCallback fontCallback;
    private android.widget.CompoundButton$OnCheckedChangeListener onCheckedChangeListenerInternal;
    private android.view.View$OnClickListener onCloseIconClickListener;
    private final android.graphics.Rect rect;
    private final android.graphics.RectF rectF;
    private android.graphics.drawable.RippleDrawable ripple;
    private final com.google.android.material.chip.Chip$ChipTouchHelper touchHelper;

    static {
        v0 = "http://schemas.android.com/apk/res/android";
        com.google.android.material.chip.Chip.NAMESPACE_ANDROID = v0; // static java.lang.String
        v0 = "Chip";
        com.google.android.material.chip.Chip.TAG = v0; // static java.lang.String
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        com.google.android.material.chip.Chip.EMPTY_BOUNDS = v0; // static android.graphics.Rect
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842913;
        v0[v0] = v2;
        com.google.android.material.chip.Chip.SELECTED_STATE = v0; // static int[]
        return;
    }

    public void Chip(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.chip.Chip(v2, v0); */ com.google.android.material.chip.Chip.<init>(v1, v2, v0);
        return;
    }

    public void Chip(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.chipStyle; // static int
        v1 = /* new com.google.android.material.chip.Chip(v2, v3, v0); */ com.google.android.material.chip.Chip.<init>(v1, v2, v3, v0);
        return;
    }

    public void Chip(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v3 = /* new androidx.appcompat.widget.AppCompatCheckBox(v4, v5, v6); */ androidx.appcompat.widget.AppCompatCheckBox.<init>(v3, v4, v5, v6);
        v0 = -0.0f; // 0x80000000
        v3.focusedVirtualView = v0; // int
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.rect = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v3.rectF = v0; // android.graphics.RectF
        v0 = new com.google.android.material.chip.Chip$1();
        v0 = /* new com.google.android.material.chip.Chip$1(v3); */ com.google.android.material.chip.Chip$1.<init>(v0, v3);
        v3.fontCallback = v0; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.chip.Chip.validateAttributes(v3, v5);
        v0 = com.google.android.material.R$style.Widget_MaterialComponents_Chip_Action; // static int
        // static: com.google.android.material.chip.ChipDrawable.createFromAttributes -> com.google.android.material.chip.ChipDrawable
        result = com.google.android.material.chip.ChipDrawable.createFromAttributes(v4, v5, v6, v0);
        v0 = result;
        com.google.android.material.chip.Chip.setChipDrawable(v3, v0);
        v1 = new com.google.android.material.chip.Chip$ChipTouchHelper();
        v1 = /* new com.google.android.material.chip.Chip$ChipTouchHelper(v3, v3); */ com.google.android.material.chip.Chip$ChipTouchHelper.<init>(v1, v3, v3);
        v3.touchHelper = v1; // com.google.android.material.chip.Chip$ChipTouchHelper
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v3, v1);
        com.google.android.material.chip.Chip.initOutlineProvider(v3);
        v1 = v3.deferredCheckedValue; // boolean
        com.google.android.material.chip.Chip.setChecked(v3, v1);
        v1 = 0;
        com.google.android.material.chip.ChipDrawable.setShouldDrawText(v0, v1);
        // virtual: com.google.android.material.chip.ChipDrawable.getText -> java.lang.CharSequence
        result = com.google.android.material.chip.ChipDrawable.getText(v0);
        v2 = result;
        com.google.android.material.chip.Chip.setText(v3, v2);
        // virtual: com.google.android.material.chip.ChipDrawable.getEllipsize -> android.text.TextUtils$TruncateAt
        result = com.google.android.material.chip.ChipDrawable.getEllipsize(v0);
        v2 = result;
        com.google.android.material.chip.Chip.setEllipsize(v3, v2);
        com.google.android.material.chip.Chip.setIncludeFontPadding(v3, v1);
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v3);
        v1 = result;
        if (v1 == null) goto L_00c8;
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v3);
        v1 = result;
        com.google.android.material.chip.Chip.updateTextPaintDrawState(v3, v1);
        com.google.android.material.chip.Chip.setSingleLine(v3);
        v1 = 8388627;
        com.google.android.material.chip.Chip.setGravity(v3, v1);
        com.google.android.material.chip.Chip.updatePaddingInternal(v3);
        return;
    }

    static com.google.android.material.chip.ChipDrawable access$000(com.google.android.material.chip.Chip p0) {
        v1 = p0;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        return v0;
    }

    static boolean access$100(com.google.android.material.chip.Chip p0) {
        v1 = p0;
        // direct: com.google.android.material.chip.Chip.hasCloseIcon -> boolean
        result = com.google.android.material.chip.Chip.hasCloseIcon(v1);
        v0 = result;
        return v0;
    }

    static android.graphics.RectF access$200(com.google.android.material.chip.Chip p0) {
        v1 = p0;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBounds -> android.graphics.RectF
        result = com.google.android.material.chip.Chip.getCloseIconTouchBounds(v1);
        v0 = result;
        return v0;
    }

    static android.graphics.Rect access$300(com.google.android.material.chip.Chip p0) {
        v1 = p0;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBoundsInt -> android.graphics.Rect
        result = com.google.android.material.chip.Chip.getCloseIconTouchBoundsInt(v1);
        v0 = result;
        return v0;
    }

    static android.graphics.Rect access$400() {
        v0 = com.google.android.material.chip.Chip.EMPTY_BOUNDS; // static android.graphics.Rect
        return v0;
    }

    private void applyChipDrawable(com.google.android.material.chip.ChipDrawable p0) {
        v0 = this;
        v1 = p0;
        com.google.android.material.chip.ChipDrawable.setDelegate(v1, v0);
        return;
    }

    private float calculateTextOffsetFromStart(com.google.android.material.chip.ChipDrawable p0) {
        v2 = this;
        v3 = p0;
        // virtual: com.google.android.material.chip.Chip.getChipStartPadding -> float
        result = com.google.android.material.chip.Chip.getChipStartPadding(v2);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v1 = result;
        v0 += v1;
        // virtual: com.google.android.material.chip.Chip.getTextStartPadding -> float
        result = com.google.android.material.chip.Chip.getTextStartPadding(v2);
        v1 = result;
        v0 += v1;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v1 = result;
        if (v1 != null) goto L_0034;
        return v0;
        v1 = -v0;
        return v1;
    }

    private int[] createCloseIconDrawableState() {
        v4 = this;
        v0 = 0;
        // virtual: com.google.android.material.chip.Chip.isEnabled -> boolean
        result = com.google.android.material.chip.Chip.isEnabled(v4);
        v1 = result;
        if (v1 == null) goto L_0016;
        v0 = v0 + 1;
        v1 = v4.closeIconFocused; // boolean
        if (v1 == null) goto L_0022;
        v0 = v0 + 1;
        v1 = v4.closeIconHovered; // boolean
        if (v1 == null) goto L_002e;
        v0 = v0 + 1;
        v1 = v4.closeIconPressed; // boolean
        if (v1 == null) goto L_003a;
        v0 = v0 + 1;
        // virtual: com.google.android.material.chip.Chip.isChecked -> boolean
        result = com.google.android.material.chip.Chip.isChecked(v4);
        v1 = result;
        if (v1 == null) goto L_004a;
        v0 = v0 + 1;
        v1 = new int[v0];
        v2 = 0;
        // virtual: com.google.android.material.chip.Chip.isEnabled -> boolean
        result = com.google.android.material.chip.Chip.isEnabled(v4);
        v3 = result;
        if (v3 == null) goto L_006a;
        v3 = 16842910;
        v0[v1] = v3;
        v2 = v2 + 1;
        v3 = v4.closeIconFocused; // boolean
        if (v3 == null) goto L_0080;
        v3 = 16842908;
        v0[v1] = v3;
        v2 = v2 + 1;
        v3 = v4.closeIconHovered; // boolean
        if (v3 == null) goto L_0096;
        v3 = 16843623;
        v0[v1] = v3;
        v2 = v2 + 1;
        v3 = v4.closeIconPressed; // boolean
        if (v3 == null) goto L_00ac;
        v3 = 16842919;
        v0[v1] = v3;
        v2 = v2 + 1;
        // virtual: com.google.android.material.chip.Chip.isChecked -> boolean
        result = com.google.android.material.chip.Chip.isChecked(v4);
        v3 = result;
        if (v3 == null) goto L_00c6;
        v3 = 16842913;
        v0[v1] = v3;
        v2 = v2 + 1;
        return v1;
    }

    private void ensureFocus() {
        v2 = this;
        v0 = v2.focusedVirtualView; // int
        v1 = -0.0f; // 0x80000000
        if (v0 != v1) goto L_0018;
        v0 = -1;
        com.google.android.material.chip.Chip.setFocusedVirtualView(v2, v0);
        return;
    }

    private android.graphics.RectF getCloseIconTouchBounds() {
        v2 = this;
        v0 = v2.rectF; // android.graphics.RectF
        android.graphics.RectF.setEmpty(v0);
        // direct: com.google.android.material.chip.Chip.hasCloseIcon -> boolean
        result = com.google.android.material.chip.Chip.hasCloseIcon(v2);
        v0 = result;
        if (v0 == null) goto L_0028;
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        v1 = v2.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.getCloseIconTouchBounds(v0, v1);
        v0 = v2.rectF; // android.graphics.RectF
        return v0;
    }

    private android.graphics.Rect getCloseIconTouchBoundsInt() {
        v6 = this;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBounds -> android.graphics.RectF
        result = com.google.android.material.chip.Chip.getCloseIconTouchBounds(v6);
        v0 = result;
        v1 = v6.rect; // android.graphics.Rect
        v2 = v0.left; // float
        v2 = (int) v2;
        v3 = v0.top; // float
        v3 = (int) v3;
        v4 = v0.right; // float
        v4 = (int) v4;
        v5 = v0.bottom; // float
        v5 = (int) v5;
        android.graphics.Rect.set(v1, v2, v3, v4, v5);
        v1 = v6.rect; // android.graphics.Rect
        return v1;
    }

    private com.google.android.material.resources.TextAppearance getTextAppearance() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.ChipDrawable.getTextAppearance(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    private boolean handleAccessibilityExit(android.view.MotionEvent p0) {
        v11 = this;
        v12 = p0;
        v0 = "Unable to send Accessibility Exit event";
        v1 = "Chip";
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v12);
        v2 = result;
        v3 = 0;
        v4 = 10;
        if (v2 != v4) goto L_00d0;
        v2 = androidx.customview.widget.ExploreByTouchHelper.class;
        v4 = "mHoveredVirtualViewId";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v4);
        v2 = result;
        v4 = 1;
        java.lang.reflect.Field.setAccessible(v2, v4);
        v5 = v11.touchHelper; // com.google.android.material.chip.Chip$ChipTouchHelper
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v2, v5);
        v5 = result;
        v5 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v5);
        v5 = result;
        v6 = -0.0f; // 0x80000000
        if (v5 == v6) goto L_00a0;
        v7 = androidx.customview.widget.ExploreByTouchHelper.class;
        v8 = "updateHoveredVirtualView";
        v9 = new java.lang.Class[v4];
        v10 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v9] = v10;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v7, v8, v9);
        v7 = result;
        java.lang.reflect.Method.setAccessible(v7, v4);
        v8 = v11.touchHelper; // com.google.android.material.chip.Chip$ChipTouchHelper
        v9 = new java.lang.Object[v4];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v6 = result;
        v0[v9] = v6;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v7, v8, v9);
        return v4;
        goto L_00d0;
        v2 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v2);
        goto L_00d0;
        v2 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v2);
        goto L_00d0;
        v2 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v2);
        goto L_00d0;
        v2 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v2);
        return v3;
    }

    private boolean hasCloseIcon() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getCloseIcon(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    private void initOutlineProvider() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        v0 = new com.google.android.material.chip.Chip$2();
        v0 = /* new com.google.android.material.chip.Chip$2(v2); */ com.google.android.material.chip.Chip$2.<init>(v0, v2);
        com.google.android.material.chip.Chip.setOutlineProvider(v2, v0);
        return;
    }

    private boolean moveFocus(boolean p0) {
        v3 = this;
        v4 = p0;
        com.google.android.material.chip.Chip.ensureFocus(v3);
        v0 = 0;
        v1 = -1;
        if (v4 == null) goto L_002c;
        v2 = v3.focusedVirtualView; // int
        if (v2 != v1) goto L_003c;
        v1 = 0;
        com.google.android.material.chip.Chip.setFocusedVirtualView(v3, v1);
        v0 = 1;
        goto L_003c;
        v2 = v3.focusedVirtualView; // int
        if (v2 != null) goto L_003c;
        com.google.android.material.chip.Chip.setFocusedVirtualView(v3, v1);
        v0 = 1;
        return v0;
    }

    private void setCloseIconFocused(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.closeIconFocused; // boolean
        if (v0 == v2) goto L_001a;
        v1.closeIconFocused = v2; // boolean
        com.google.android.material.chip.Chip.refreshDrawableState(v1);
        return;
    }

    private void setCloseIconHovered(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.closeIconHovered; // boolean
        if (v0 == v2) goto L_001a;
        v1.closeIconHovered = v2; // boolean
        com.google.android.material.chip.Chip.refreshDrawableState(v1);
        return;
    }

    private void setCloseIconPressed(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.closeIconPressed; // boolean
        if (v0 == v2) goto L_001a;
        v1.closeIconPressed = v2; // boolean
        com.google.android.material.chip.Chip.refreshDrawableState(v1);
        return;
    }

    private void setFocusedVirtualView(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.focusedVirtualView; // int
        if (v0 == v2) goto L_002c;
        if (v0 != null) goto L_001c;
        v0 = 0;
        com.google.android.material.chip.Chip.setCloseIconFocused(v1, v0);
        v1.focusedVirtualView = v2; // int
        if (v2 != null) goto L_002c;
        v0 = 1;
        com.google.android.material.chip.Chip.setCloseIconFocused(v1, v0);
        return;
    }

    private void unapplyChipDrawable(com.google.android.material.chip.ChipDrawable p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_0014;
        v0 = 0;
        com.google.android.material.chip.ChipDrawable.setDelegate(v2, v0);
        return;
    }

    private void updatePaddingInternal() {
        v5 = this;
        // virtual: com.google.android.material.chip.Chip.getText -> java.lang.CharSequence
        result = com.google.android.material.chip.Chip.getText(v5);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_014e;
        v0 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 != null) goto L_0024;
        goto L_014e;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getChipStartPadding(v0);
        v0 = result;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getChipEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getChipEndPadding(v1);
        v1 = result;
        v0 += v1;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getTextStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getTextStartPadding(v1);
        v1 = result;
        v0 += v1;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getTextEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getTextEndPadding(v1);
        v1 = result;
        v0 += v1;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.isChipIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isChipIconVisible(v1);
        v1 = result;
        if (v1 == null) goto L_0078;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getChipIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getChipIcon(v1);
        v1 = result;
        if (v1 != null) goto L_00a4;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getCheckedIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getCheckedIcon(v1);
        v1 = result;
        if (v1 == null) goto L_00ce;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.isCheckedIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCheckedIconVisible(v1);
        v1 = result;
        if (v1 == null) goto L_00ce;
        // virtual: com.google.android.material.chip.Chip.isChecked -> boolean
        result = com.google.android.material.chip.Chip.isChecked(v5);
        v1 = result;
        if (v1 == null) goto L_00ce;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getIconStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getIconStartPadding(v1);
        v1 = result;
        v2 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getIconEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getIconEndPadding(v2);
        v2 = result;
        v1 += v2;
        v2 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getChipIconSize -> float
        result = com.google.android.material.chip.ChipDrawable.getChipIconSize(v2);
        v2 = result;
        v1 += v2;
        v0 += v1;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.isCloseIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCloseIconVisible(v1);
        v1 = result;
        if (v1 == null) goto L_0118;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getCloseIcon(v1);
        v1 = result;
        if (v1 == null) goto L_0118;
        v1 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getCloseIconStartPadding(v1);
        v1 = result;
        v2 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getCloseIconEndPadding(v2);
        v2 = result;
        v1 += v2;
        v2 = v5.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconSize -> float
        result = com.google.android.material.chip.ChipDrawable.getCloseIconSize(v2);
        v2 = result;
        v1 += v2;
        v0 += v1;
        // static: androidx.core.view.ViewCompat.getPaddingEnd -> int
        result = androidx.core.view.ViewCompat.getPaddingEnd(v5);
        v1 = result;
        v1 = (float) v1;
        v1 = cmpl-float(v1, v0);
        if (v1 == null) goto L_014c;
        // static: androidx.core.view.ViewCompat.getPaddingStart -> int
        result = androidx.core.view.ViewCompat.getPaddingStart(v5);
        v1 = result;
        // virtual: com.google.android.material.chip.Chip.getPaddingTop -> int
        result = com.google.android.material.chip.Chip.getPaddingTop(v5);
        v2 = result;
        v3 = (int) v0;
        // virtual: com.google.android.material.chip.Chip.getPaddingBottom -> int
        result = com.google.android.material.chip.Chip.getPaddingBottom(v5);
        v4 = result;
        androidx.core.view.ViewCompat.setPaddingRelative(v5, v1, v2, v3, v4);
        return;
        return;
    }

    private void updateTextPaintDrawState(com.google.android.material.resources.TextAppearance p0) {
        v3 = this;
        v4 = p0;
        // virtual: com.google.android.material.chip.Chip.getPaint -> android.text.TextPaint
        result = com.google.android.material.chip.Chip.getPaint(v3);
        v0 = result;
        v1 = v3.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v1 = result;
        v0.drawableState = v1; // int[]
        // virtual: com.google.android.material.chip.Chip.getContext -> android.content.Context
        result = com.google.android.material.chip.Chip.getContext(v3);
        v1 = result;
        v2 = v3.fontCallback; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.resources.TextAppearance.updateDrawState(v4, v1, v0, v2);
        return;
    }

    private void validateAttributes(android.util.AttributeSet p0) {
        v3 = this;
        v4 = p0;
        if (v4 != null) goto L_000e;
        return;
        v0 = "http://schemas.android.com/apk/res/android";
        v1 = "background";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v4, v0, v1);
        v1 = result;
        if (v1 != null) goto L_0138;
        v1 = "drawableLeft";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v4, v0, v1);
        v1 = result;
        if (v1 != null) goto L_0126;
        v1 = "drawableStart";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v4, v0, v1);
        v1 = result;
        if (v1 != null) goto L_0114;
        v1 = "drawableEnd";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v4, v0, v1);
        v1 = result;
        v2 = "Please set end drawable using R.attr#closeIcon.";
        if (v1 != null) goto L_0108;
        v1 = "drawableRight";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v4, v0, v1);
        v1 = result;
        if (v1 != null) goto L_00fc;
        v1 = "singleLine";
        v2 = 1;
        // interface: android.util.AttributeSet.getAttributeBooleanValue -> boolean
        result = android.util.AttributeSet.getAttributeBooleanValue(v4, v0, v1, v2);
        v1 = result;
        if (v1 == null) goto L_00ea;
        v1 = "lines";
        // interface: android.util.AttributeSet.getAttributeIntValue -> int
        result = android.util.AttributeSet.getAttributeIntValue(v4, v0, v1, v2);
        v1 = result;
        if (v1 != v2) goto L_00ea;
        v1 = "minLines";
        // interface: android.util.AttributeSet.getAttributeIntValue -> int
        result = android.util.AttributeSet.getAttributeIntValue(v4, v0, v1, v2);
        v1 = result;
        if (v1 != v2) goto L_00ea;
        v1 = "maxLines";
        // interface: android.util.AttributeSet.getAttributeIntValue -> int
        result = android.util.AttributeSet.getAttributeIntValue(v4, v0, v1, v2);
        v1 = result;
        if (v1 != v2) goto L_00ea;
        v1 = "gravity";
        v2 = 8388627;
        // interface: android.util.AttributeSet.getAttributeIntValue -> int
        result = android.util.AttributeSet.getAttributeIntValue(v4, v0, v1, v2);
        v0 = result;
        if (v0 == v2) goto L_00e8;
        v0 = "Chip";
        v1 = "Chip text must be vertically center and start aligned";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Chip does not support multi-line text";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(v2); */ java.lang.UnsupportedOperationException.<init>(v0, v2);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(v2); */ java.lang.UnsupportedOperationException.<init>(v0, v2);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set start drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set left drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    protected void method_39064() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.chip.Chip.handleAccessibilityExit -> boolean
        result = com.google.android.material.chip.Chip.handleAccessibilityExit(v1, v2);
        v0 = result;
        if (v0 != null) goto L_003a;
        v0 = v1.touchHelper; // com.google.android.material.chip.Chip$ChipTouchHelper
        // virtual: com.google.android.material.chip.Chip$ChipTouchHelper.dispatchHoverEvent -> boolean
        result = com.google.android.material.chip.Chip$ChipTouchHelper.dispatchHoverEvent(v0, v2);
        v0 = result;
        if (v0 != null) goto L_003a;
        // super: androidx.appcompat.widget.AppCompatCheckBox.dispatchHoverEvent -> boolean
        result = androidx.appcompat.widget.AppCompatCheckBox.dispatchHoverEvent(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0034;
        goto L_003a;
        v0 = 0;
        goto L_003c;
        v0 = 1;
        return v0;
    }

    public void method_39065() {
        v1 = this;
        v2 = v7;
        v0 = v1.touchHelper; // com.google.android.material.chip.Chip$ChipTouchHelper
        // virtual: com.google.android.material.chip.Chip$ChipTouchHelper.dispatchKeyEvent -> boolean
        result = com.google.android.material.chip.Chip$ChipTouchHelper.dispatchKeyEvent(v0, v2);
        v0 = result;
        if (v0 != null) goto L_002e;
        // super: androidx.appcompat.widget.AppCompatCheckBox.dispatchKeyEvent -> boolean
        result = androidx.appcompat.widget.AppCompatCheckBox.dispatchKeyEvent(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0028;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

    protected void method_39066() {
        v3 = this;
        androidx.appcompat.widget.AppCompatCheckBox.drawableStateChanged(v3);
        v0 = 0;
        v1 = v3.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v1 == null) goto L_0034;
        // virtual: com.google.android.material.chip.ChipDrawable.isCloseIconStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCloseIconStateful(v1);
        v1 = result;
        if (v1 == null) goto L_0034;
        v1 = v3.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // direct: com.google.android.material.chip.Chip.createCloseIconDrawableState -> int[]
        result = com.google.android.material.chip.Chip.createCloseIconDrawableState(v3);
        v2 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.setCloseIconState -> boolean
        result = com.google.android.material.chip.ChipDrawable.setCloseIconState(v1, v2);
        v0 = result;
        if (v0 == null) goto L_003e;
        com.google.android.material.chip.Chip.invalidate(v3);
        return;
    }

    public void method_39068() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCheckedIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getCheckedIcon(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39069() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipBackgroundColor -> android.content.res.ColorStateList
        result = com.google.android.material.chip.ChipDrawable.getChipBackgroundColor(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39070() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipCornerRadius -> float
        result = com.google.android.material.chip.ChipDrawable.getChipCornerRadius(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39071() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        return v0;
    }

    public void method_39072() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getChipEndPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39073() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getChipIcon(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39074() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipIconSize -> float
        result = com.google.android.material.chip.ChipDrawable.getChipIconSize(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39075() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipIconTint -> android.content.res.ColorStateList
        result = com.google.android.material.chip.ChipDrawable.getChipIconTint(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39076() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipMinHeight -> float
        result = com.google.android.material.chip.ChipDrawable.getChipMinHeight(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39077() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getChipStartPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39078() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipStrokeColor -> android.content.res.ColorStateList
        result = com.google.android.material.chip.ChipDrawable.getChipStrokeColor(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39079() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipStrokeWidth -> float
        result = com.google.android.material.chip.ChipDrawable.getChipStrokeWidth(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39080() {
        v1 = this;
        // virtual: com.google.android.material.chip.Chip.getText -> java.lang.CharSequence
        result = com.google.android.material.chip.Chip.getText(v1);
        v0 = result;
        return v0;
    }

    public void method_39081() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getCloseIcon(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39082() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconContentDescription -> java.lang.CharSequence
        result = com.google.android.material.chip.ChipDrawable.getCloseIconContentDescription(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39083() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getCloseIconEndPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39084() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconSize -> float
        result = com.google.android.material.chip.ChipDrawable.getCloseIconSize(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39085() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getCloseIconStartPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39086() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconTint -> android.content.res.ColorStateList
        result = com.google.android.material.chip.ChipDrawable.getCloseIconTint(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39090() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getEllipsize -> android.text.TextUtils$TruncateAt
        result = com.google.android.material.chip.ChipDrawable.getEllipsize(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39091() {
        v1 = this;
        v2 = v7;
        v0 = v1.focusedVirtualView; // int
        if (v0 != null) goto L_0022;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBoundsInt -> android.graphics.Rect
        result = com.google.android.material.chip.Chip.getCloseIconTouchBoundsInt(v1);
        v0 = result;
        android.graphics.Rect.set(v2, v0);
        goto L_0028;
        androidx.appcompat.widget.AppCompatCheckBox.getFocusedRect(v1, v2);
        return;
    }

    public void method_39092() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getHideMotionSpec -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.chip.ChipDrawable.getHideMotionSpec(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39093() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getIconEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getIconEndPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39094() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getIconStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getIconStartPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39101() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getRippleColor -> android.content.res.ColorStateList
        result = com.google.android.material.chip.ChipDrawable.getRippleColor(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39102() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getShowMotionSpec -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.chip.ChipDrawable.getShowMotionSpec(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39103() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getText -> java.lang.CharSequence
        result = com.google.android.material.chip.ChipDrawable.getText(v0);
        v0 = result;
        goto L_001c;
        v0 = "";
        return v0;
    }

    public void method_39105() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getTextEndPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getTextEndPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39106() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.chip.ChipDrawable.getTextStartPadding -> float
        result = com.google.android.material.chip.ChipDrawable.getTextStartPadding(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39112() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.chip.ChipDrawable.isCheckable -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCheckable(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public void method_39114() {
        v1 = this;
        // virtual: com.google.android.material.chip.Chip.isCheckedIconVisible -> boolean
        result = com.google.android.material.chip.Chip.isCheckedIconVisible(v1);
        v0 = result;
        return v0;
    }

    public void method_39115() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.chip.ChipDrawable.isCheckedIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCheckedIconVisible(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public void method_39116() {
        v1 = this;
        // virtual: com.google.android.material.chip.Chip.isChipIconVisible -> boolean
        result = com.google.android.material.chip.Chip.isChipIconVisible(v1);
        v0 = result;
        return v0;
    }

    public void method_39117() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.chip.ChipDrawable.isChipIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isChipIconVisible(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public void method_39118() {
        v1 = this;
        // virtual: com.google.android.material.chip.Chip.isCloseIconVisible -> boolean
        result = com.google.android.material.chip.Chip.isCloseIconVisible(v1);
        v0 = result;
        return v0;
    }

    public void method_39119() {
        v1 = this;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.chip.ChipDrawable.isCloseIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCloseIconVisible(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public void method_39123() {
        v2 = this;
        com.google.android.material.chip.Chip.updatePaddingInternal(v2);
        com.google.android.material.chip.Chip.requestLayout(v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        com.google.android.material.chip.Chip.invalidateOutline(v2);
        return;
    }

    protected void method_39124() {
        v2 = this;
        v3 = v8;
        v0 = v3 + 1;
        // super: androidx.appcompat.widget.AppCompatCheckBox.onCreateDrawableState -> int[]
        result = androidx.appcompat.widget.AppCompatCheckBox.onCreateDrawableState(v2, v0);
        v0 = result;
        // virtual: com.google.android.material.chip.Chip.isChecked -> boolean
        result = com.google.android.material.chip.Chip.isChecked(v2);
        v1 = result;
        if (v1 == null) goto L_002a;
        v1 = com.google.android.material.chip.Chip.SELECTED_STATE; // static int[]
        // static: com.google.android.material.chip.Chip.mergeDrawableStates -> int[]
        result = com.google.android.material.chip.Chip.mergeDrawableStates(v0, v1);
        return v0;
    }

    protected void method_39125() {
        v3 = this;
        v4 = v9;
        // virtual: com.google.android.material.chip.Chip.getText -> java.lang.CharSequence
        result = com.google.android.material.chip.Chip.getText(v3);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_005e;
        v0 = v3.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_005e;
        // virtual: com.google.android.material.chip.ChipDrawable.shouldDrawText -> boolean
        result = com.google.android.material.chip.ChipDrawable.shouldDrawText(v0);
        v0 = result;
        if (v0 == null) goto L_0034;
        goto L_005e;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v4);
        v0 = result;
        v1 = v3.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // direct: com.google.android.material.chip.Chip.calculateTextOffsetFromStart -> float
        result = com.google.android.material.chip.Chip.calculateTextOffsetFromStart(v3, v1);
        v1 = result;
        v2 = 0;
        android.graphics.Canvas.translate(v4, v1, v2);
        androidx.appcompat.widget.AppCompatCheckBox.onDraw(v3, v4);
        android.graphics.Canvas.restoreToCount(v4, v0);
        return;
        androidx.appcompat.widget.AppCompatCheckBox.onDraw(v3, v4);
        return;
    }

    protected void method_39126() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        if (v2 == null) goto L_0020;
        v0 = -1;
        com.google.android.material.chip.Chip.setFocusedVirtualView(v1, v0);
        goto L_002a;
        v0 = -0.0f; // 0x80000000
        com.google.android.material.chip.Chip.setFocusedVirtualView(v1, v0);
        com.google.android.material.chip.Chip.invalidate(v1);
        androidx.appcompat.widget.AppCompatCheckBox.onFocusChanged(v1, v2, v3, v4);
        v0 = v1.touchHelper; // com.google.android.material.chip.Chip$ChipTouchHelper
        com.google.android.material.chip.Chip$ChipTouchHelper.onFocusChanged(v0, v2, v3, v4);
        return;
    }

    public void method_39127() {
        v4 = this;
        v5 = v10;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v5);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_004e;
        v1 = 0;
        com.google.android.material.chip.Chip.setCloseIconHovered(v4, v1);
        goto L_004e;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBounds -> android.graphics.RectF
        result = com.google.android.material.chip.Chip.getCloseIconTouchBounds(v4);
        v1 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v5);
        v2 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v5);
        v3 = result;
        // virtual: android.graphics.RectF.contains -> boolean
        result = android.graphics.RectF.contains(v1, v2, v3);
        v1 = result;
        com.google.android.material.chip.Chip.setCloseIconHovered(v4, v1);
        // super: androidx.appcompat.widget.AppCompatCheckBox.onHoverEvent -> boolean
        result = androidx.appcompat.widget.AppCompatCheckBox.onHoverEvent(v4, v5);
        v1 = result;
        return v1;
        v0 = v7;
        v0 = result;
        v0 = result;
        v0 = v0;
    }

    public void method_39128() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = 0;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v8);
        v1 = result;
        v2 = 1;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_00da;
        v1 = 0;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v8);
        v3 = result;
        if (v3 == null) goto L_0036;
        v1 = 2;
        goto L_0044;
        // virtual: android.view.KeyEvent.hasModifiers -> boolean
        result = android.view.KeyEvent.hasModifiers(v8, v2);
        v3 = result;
        if (v3 == null) goto L_0044;
        v1 = 1;
        if (v1 == null) goto L_00da;
        // virtual: com.google.android.material.chip.Chip.getParent -> android.view.ViewParent
        result = com.google.android.material.chip.Chip.getParent(v6);
        v3 = result;
        v4 = v6;
        // virtual: android.view.View.focusSearch -> android.view.View
        result = android.view.View.focusSearch(v4, v1);
        v4 = result;
        if (v4 == null) goto L_006e;
        if (v4 == v6) goto L_006e;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v5 = result;
        if (v5 == v3) goto L_0052;
        if (v4 == null) goto L_007a;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v4);
        return v2;
        goto L_00da;
        v1 = v6.focusedVirtualView; // int
        switch (v1) { /* packed/sparse-switch */ }
        goto L_00da;
        // virtual: com.google.android.material.chip.Chip.performCloseIconClick -> boolean
        result = com.google.android.material.chip.Chip.performCloseIconClick(v6);
        return v2;
        // virtual: com.google.android.material.chip.Chip.performClick -> boolean
        result = com.google.android.material.chip.Chip.performClick(v6);
        return v2;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v8);
        v1 = result;
        if (v1 == null) goto L_00da;
        // static: com.google.android.material.internal.ViewUtils.isLayoutRtl -> boolean
        result = com.google.android.material.internal.ViewUtils.isLayoutRtl(v6);
        v1 = result;
        v1 ^= v2;
        // direct: com.google.android.material.chip.Chip.moveFocus -> boolean
        result = com.google.android.material.chip.Chip.moveFocus(v6, v1);
        v0 = result;
        goto L_00da;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v8);
        v1 = result;
        if (v1 == null) goto L_00da;
        // static: com.google.android.material.internal.ViewUtils.isLayoutRtl -> boolean
        result = com.google.android.material.internal.ViewUtils.isLayoutRtl(v6);
        v1 = result;
        // direct: com.google.android.material.chip.Chip.moveFocus -> boolean
        result = com.google.android.material.chip.Chip.moveFocus(v6, v1);
        v0 = result;
        if (v0 == null) goto L_00e6;
        com.google.android.material.chip.Chip.invalidate(v6);
        return v2;
        // super: androidx.appcompat.widget.AppCompatCheckBox.onKeyDown -> boolean
        result = androidx.appcompat.widget.AppCompatCheckBox.onKeyDown(v6, v7, v8);
        v1 = result;
        return v1;
        v0 = v0;
        v0 = 0L;
        v0 = 3997696L;
        // op_0x42
        v0 = v0.availMem; // long
        // op_0x42
        if (v0 != v0) goto L_011c;
        v0 = v0;
        if (v0 != v0) goto L_0124;
        v0 = v65535;
        // op_0xff
        v0 = v5;
    }

    public void method_39129() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBounds -> android.graphics.RectF
        result = com.google.android.material.chip.Chip.getCloseIconTouchBounds(v3);
        v0 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v4);
        v1 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v4);
        v2 = result;
        // virtual: android.graphics.RectF.contains -> boolean
        result = android.graphics.RectF.contains(v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0052;
        // virtual: com.google.android.material.chip.Chip.isEnabled -> boolean
        result = com.google.android.material.chip.Chip.isEnabled(v3);
        v0 = result;
        if (v0 == null) goto L_0052;
        // virtual: com.google.android.material.chip.Chip.getContext -> android.content.Context
        result = com.google.android.material.chip.Chip.getContext(v3);
        v0 = result;
        v1 = 1002;
        // static: android.view.PointerIcon.getSystemIcon -> android.view.PointerIcon
        result = android.view.PointerIcon.getSystemIcon(v0, v1);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_39130() {
        v6 = this;
        v7 = v12;
        v0 = 0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v7);
        v1 = result;
        // direct: com.google.android.material.chip.Chip.getCloseIconTouchBounds -> android.graphics.RectF
        result = com.google.android.material.chip.Chip.getCloseIconTouchBounds(v6);
        v2 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v4 = result;
        // virtual: android.graphics.RectF.contains -> boolean
        result = android.graphics.RectF.contains(v2, v3, v4);
        v2 = result;
        v3 = 1;
        v4 = 0;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_007e;
        v5 = v6.closeIconPressed; // boolean
        if (v5 == null) goto L_007e;
        if (v2 != null) goto L_0052;
        com.google.android.material.chip.Chip.setCloseIconPressed(v6, v4);
        v0 = 1;
        goto L_007e;
        v5 = v6.closeIconPressed; // boolean
        if (v5 == null) goto L_0068;
        // virtual: com.google.android.material.chip.Chip.performCloseIconClick -> boolean
        result = com.google.android.material.chip.Chip.performCloseIconClick(v6);
        v0 = 1;
        com.google.android.material.chip.Chip.setCloseIconPressed(v6, v4);
        goto L_007e;
        if (v2 == null) goto L_007e;
        com.google.android.material.chip.Chip.setCloseIconPressed(v6, v3);
        v0 = 1;
        if (v0 != null) goto L_0094;
        // super: androidx.appcompat.widget.AppCompatCheckBox.onTouchEvent -> boolean
        result = androidx.appcompat.widget.AppCompatCheckBox.onTouchEvent(v6, v7);
        v5 = result;
        if (v5 == null) goto L_0092;
        goto L_0094;
        v3 = 0;
        return v3;
        v0 = v0;
        } // end synchronized v0
        return v0;
        v0 = v0;
        v0 = 0L;
    }

    public void method_39132() {
        v4 = this;
        v0 = 0;
        com.google.android.material.chip.Chip.playSoundEffect(v4, v0);
        v1 = v4.onCloseIconClickListener; // android.view.View$OnClickListener
        if (v1 == null) goto L_0020;
        android.view.View$OnClickListener.onClick(v1, v4);
        v1 = 1;
        goto L_0022;
        v1 = 0;
        v2 = v4.touchHelper; // com.google.android.material.chip.Chip$ChipTouchHelper
        v3 = 1;
        // virtual: com.google.android.material.chip.Chip$ChipTouchHelper.sendEventForVirtualView -> boolean
        result = com.google.android.material.chip.Chip$ChipTouchHelper.sendEventForVirtualView(v2, v0, v3);
        return v1;
    }

    public void method_39136() {
        v2 = this;
        v3 = v8;
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v3 == v0) goto L_002e;
        v0 = v2.ripple; // android.graphics.drawable.RippleDrawable
        if (v3 != v0) goto L_001c;
        goto L_002e;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        androidx.appcompat.widget.AppCompatCheckBox.setBackground(v2, v3);
        return;
    }

    public void method_39137() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background color; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39138() {
        v2 = this;
        v3 = v8;
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v3 == v0) goto L_002e;
        v0 = v2.ripple; // android.graphics.drawable.RippleDrawable
        if (v3 != v0) goto L_001c;
        goto L_002e;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background drawable; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        androidx.appcompat.widget.AppCompatCheckBox.setBackgroundDrawable(v2, v3);
        return;
    }

    public void method_39139() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background resource; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39140() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background tint list; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39141() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Do not set the background tint mode; Chip manages its own background drawable.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39142() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCheckable(v0, v2);
        return;
    }

    public void method_39143() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCheckableResource(v0, v2);
        return;
    }

    public void method_39144() {
        v2 = this;
        v3 = v8;
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 != null) goto L_0018;
        v2.deferredCheckedValue = v3; // boolean
        goto L_0044;
        // virtual: com.google.android.material.chip.ChipDrawable.isCheckable -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCheckable(v0);
        v0 = result;
        if (v0 == null) goto L_0044;
        // virtual: com.google.android.material.chip.Chip.isChecked -> boolean
        result = com.google.android.material.chip.Chip.isChecked(v2);
        v0 = result;
        androidx.appcompat.widget.AppCompatCheckBox.setChecked(v2, v3);
        if (v0 == v3) goto L_0044;
        v1 = v2.onCheckedChangeListenerInternal; // android.widget.CompoundButton$OnCheckedChangeListener
        if (v1 == null) goto L_0044;
        android.widget.CompoundButton$OnCheckedChangeListener.onCheckedChanged(v1, v2, v3);
        return;
    }

    public void method_39145() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCheckedIcon(v0, v2);
        return;
    }

    public void method_39146() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setCheckedIconVisible(v0, v1);
        return;
    }

    public void method_39147() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setCheckedIconVisible(v0, v1);
        return;
    }

    public void method_39148() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCheckedIconResource(v0, v2);
        return;
    }

    public void method_39149() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v0, v2);
        return;
    }

    public void method_39150() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v0, v2);
        return;
    }

    public void method_39151() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipBackgroundColor(v0, v2);
        return;
    }

    public void method_39152() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipBackgroundColorResource(v0, v2);
        return;
    }

    public void method_39153() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipCornerRadius(v0, v2);
        return;
    }

    public void method_39154() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipCornerRadiusResource(v0, v2);
        return;
    }

    public void method_39155() {
        v4 = this;
        v5 = v10;
        v0 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == v5) goto L_0080;
        com.google.android.material.chip.Chip.unapplyChipDrawable(v4, v0);
        v4.chipDrawable = v5; // com.google.android.material.chip.ChipDrawable
        com.google.android.material.chip.Chip.applyChipDrawable(v4, v5);
        v0 = com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE; // static boolean
        if (v0 == null) goto L_006a;
        v0 = new android.graphics.drawable.RippleDrawable();
        v1 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.getRippleColor -> android.content.res.ColorStateList
        result = com.google.android.material.chip.ChipDrawable.getRippleColor(v1);
        v1 = result;
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v1);
        v1 = result;
        v2 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        v3 = 0;
        v0 = /* new android.graphics.drawable.RippleDrawable(v1, v2, v3); */ android.graphics.drawable.RippleDrawable.<init>(v0, v1, v2, v3);
        v4.ripple = v0; // android.graphics.drawable.RippleDrawable
        v0 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        v1 = 0;
        com.google.android.material.chip.ChipDrawable.setUseCompatRipple(v0, v1);
        v0 = v4.ripple; // android.graphics.drawable.RippleDrawable
        androidx.core.view.ViewCompat.setBackground(v4, v0);
        goto L_0080;
        v0 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        v1 = 1;
        com.google.android.material.chip.ChipDrawable.setUseCompatRipple(v0, v1);
        v0 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        androidx.core.view.ViewCompat.setBackground(v4, v0);
        return;
    }

    public void method_39156() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipEndPadding(v0, v2);
        return;
    }

    public void method_39157() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipEndPaddingResource(v0, v2);
        return;
    }

    public void method_39158() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIcon(v0, v2);
        return;
    }

    public void method_39159() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setChipIconVisible(v0, v1);
        return;
    }

    public void method_39160() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setChipIconVisible(v0, v1);
        return;
    }

    public void method_39161() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconResource(v0, v2);
        return;
    }

    public void method_39162() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconSize(v0, v2);
        return;
    }

    public void method_39163() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconSizeResource(v0, v2);
        return;
    }

    public void method_39164() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconTint(v0, v2);
        return;
    }

    public void method_39165() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconTintResource(v0, v2);
        return;
    }

    public void method_39166() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v0, v2);
        return;
    }

    public void method_39167() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v0, v2);
        return;
    }

    public void method_39168() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipMinHeight(v0, v2);
        return;
    }

    public void method_39169() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipMinHeightResource(v0, v2);
        return;
    }

    public void method_39170() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipStartPadding(v0, v2);
        return;
    }

    public void method_39171() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipStartPaddingResource(v0, v2);
        return;
    }

    public void method_39172() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipStrokeColor(v0, v2);
        return;
    }

    public void method_39173() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipStrokeColorResource(v0, v2);
        return;
    }

    public void method_39174() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipStrokeWidth(v0, v2);
        return;
    }

    public void method_39175() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setChipStrokeWidthResource(v0, v2);
        return;
    }

    public void method_39176() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setText(v0, v1);
        return;
    }

    public void method_39177() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.Chip.getResources -> android.content.res.Resources
        result = com.google.android.material.chip.Chip.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2);
        v0 = result;
        com.google.android.material.chip.Chip.setText(v1, v0);
        return;
    }

    public void method_39178() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIcon(v0, v2);
        return;
    }

    public void method_39179() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconContentDescription(v0, v2);
        return;
    }

    public void method_39180() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setCloseIconVisible(v0, v1);
        return;
    }

    public void method_39181() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.Chip.setCloseIconVisible(v0, v1);
        return;
    }

    public void method_39182() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconEndPadding(v0, v2);
        return;
    }

    public void method_39183() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconEndPaddingResource(v0, v2);
        return;
    }

    public void method_39187() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconResource(v0, v2);
        return;
    }

    public void method_39188() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconSize(v0, v2);
        return;
    }

    public void method_39189() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconSizeResource(v0, v2);
        return;
    }

    public void method_39190() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconStartPadding(v0, v2);
        return;
    }

    public void method_39191() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconStartPaddingResource(v0, v2);
        return;
    }

    public void method_39192() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconTint(v0, v2);
        return;
    }

    public void method_39193() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconTintResource(v0, v2);
        return;
    }

    public void method_39194() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v0, v2);
        return;
    }

    public void method_39195() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v0, v2);
        return;
    }

    public void method_39196() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 != null) goto L_0036;
        if (v5 != null) goto L_0024;
        androidx.appcompat.widget.AppCompatCheckBox.setCompoundDrawables(v2, v3, v4, v5, v6);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set end drawable using R.attr#closeIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set start drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39197() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 != null) goto L_0036;
        if (v5 != null) goto L_0024;
        androidx.appcompat.widget.AppCompatCheckBox.setCompoundDrawablesRelative(v2, v3, v4, v5, v6);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set end drawable using R.attr#closeIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set start drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39198() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 != null) goto L_0036;
        if (v5 != null) goto L_0024;
        androidx.appcompat.widget.AppCompatCheckBox.setCompoundDrawablesRelativeWithIntrinsicBounds(v2, v3, v4, v5, v6);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set end drawable using R.attr#closeIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set start drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39199() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 != null) goto L_0036;
        if (v5 != null) goto L_0024;
        androidx.appcompat.widget.AppCompatCheckBox.setCompoundDrawablesRelativeWithIntrinsicBounds(v2, v3, v4, v5, v6);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set end drawable using R.attr#closeIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set start drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39200() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 != null) goto L_0036;
        if (v5 != null) goto L_0024;
        androidx.appcompat.widget.AppCompatCheckBox.setCompoundDrawablesWithIntrinsicBounds(v2, v3, v4, v5, v6);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set end drawable using R.attr#closeIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set start drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39201() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v3 != null) goto L_0036;
        if (v5 != null) goto L_0024;
        androidx.appcompat.widget.AppCompatCheckBox.setCompoundDrawablesWithIntrinsicBounds(v2, v3, v4, v5, v6);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set right drawable using R.attr#closeIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Please set left drawable using R.attr#chipIcon.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39202() {
        v2 = this;
        v3 = v8;
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 != null) goto L_0012;
        return;
        v0 = android.text.TextUtils$TruncateAt.MARQUEE; // static android.text.TextUtils$TruncateAt
        if (v3 == v0) goto L_0030;
        androidx.appcompat.widget.AppCompatCheckBox.setEllipsize(v2, v3);
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_002e;
        com.google.android.material.chip.ChipDrawable.setEllipsize(v0, v3);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Text within a chip are not allowed to scroll.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39204() {
        v2 = this;
        v3 = v8;
        v0 = 8388627;
        if (v3 == v0) goto L_0028;
        v0 = "Chip";
        v1 = "Chip text must be vertically center and start aligned";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        goto L_002e;
        androidx.appcompat.widget.AppCompatCheckBox.setGravity(v2, v3);
        return;
    }

    public void method_39205() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setHideMotionSpec(v0, v2);
        return;
    }

    public void method_39206() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setHideMotionSpecResource(v0, v2);
        return;
    }

    public void method_39207() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setIconEndPadding(v0, v2);
        return;
    }

    public void method_39208() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setIconEndPaddingResource(v0, v2);
        return;
    }

    public void method_39209() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setIconStartPadding(v0, v2);
        return;
    }

    public void method_39210() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setIconStartPaddingResource(v0, v2);
        return;
    }

    public void method_39212() {
        v2 = this;
        v3 = v8;
        v0 = 1;
        if (v3 > v0) goto L_0016;
        androidx.appcompat.widget.AppCompatCheckBox.setLines(v2, v3);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Chip does not support multi-line text";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39213() {
        v2 = this;
        v3 = v8;
        v0 = 1;
        if (v3 > v0) goto L_0016;
        androidx.appcompat.widget.AppCompatCheckBox.setMaxLines(v2, v3);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Chip does not support multi-line text";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39214() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.widget.AppCompatCheckBox.setMaxWidth(v1, v2);
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001c;
        com.google.android.material.chip.ChipDrawable.setMaxWidth(v0, v2);
        return;
    }

    public void method_39215() {
        v2 = this;
        v3 = v8;
        v0 = 1;
        if (v3 > v0) goto L_0016;
        androidx.appcompat.widget.AppCompatCheckBox.setMinLines(v2, v3);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Chip does not support multi-line text";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

     void method_39216() {
        v0 = this;
        v1 = v6;
        v0.onCheckedChangeListenerInternal = v1; // android.widget.CompoundButton$OnCheckedChangeListener
        return;
    }

    public void method_39217() {
        v0 = this;
        v1 = v6;
        v0.onCloseIconClickListener = v1; // android.view.View$OnClickListener
        return;
    }

    public void method_39219() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setRippleColor(v0, v2);
        return;
    }

    public void method_39220() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setRippleColorResource(v0, v2);
        return;
    }

    public void method_39221() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setShowMotionSpec(v0, v2);
        return;
    }

    public void method_39222() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setShowMotionSpecResource(v0, v2);
        return;
    }

    public void method_39224() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0014;
        androidx.appcompat.widget.AppCompatCheckBox.setSingleLine(v2, v3);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Chip does not support multi-line text";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_39226() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 != null) goto L_0016;
        return;
        if (v3 != null) goto L_001e;
        v3 = "";
        // static: androidx.core.text.BidiFormatter.getInstance -> androidx.core.text.BidiFormatter
        result = androidx.core.text.BidiFormatter.getInstance();
        v0 = result;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v0, v3);
        v0 = result;
        v1 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        // virtual: com.google.android.material.chip.ChipDrawable.shouldDrawText -> boolean
        result = com.google.android.material.chip.ChipDrawable.shouldDrawText(v1);
        v1 = result;
        if (v1 == null) goto L_0044;
        v1 = 0;
        goto L_0046;
        v1 = v0;
        androidx.appcompat.widget.AppCompatCheckBox.setText(v2, v1, v4);
        v1 = v2.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v1 == null) goto L_005a;
        com.google.android.material.chip.ChipDrawable.setText(v1, v3);
        return;
    }

    public void method_39227() {
        v4 = this;
        v5 = v10;
        androidx.appcompat.widget.AppCompatCheckBox.setTextAppearance(v4, v5);
        v0 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_001c;
        com.google.android.material.chip.ChipDrawable.setTextAppearanceResource(v0, v5);
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v4);
        v0 = result;
        if (v0 == null) goto L_0058;
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v4);
        v0 = result;
        // virtual: com.google.android.material.chip.Chip.getContext -> android.content.Context
        result = com.google.android.material.chip.Chip.getContext(v4);
        v1 = result;
        // virtual: com.google.android.material.chip.Chip.getPaint -> android.text.TextPaint
        result = com.google.android.material.chip.Chip.getPaint(v4);
        v2 = result;
        v3 = v4.fontCallback; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.resources.TextAppearance.updateMeasureState(v0, v1, v2, v3);
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v4);
        v0 = result;
        com.google.android.material.chip.Chip.updateTextPaintDrawState(v4, v0);
        return;
    }

    public void method_39228() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.appcompat.widget.AppCompatCheckBox.setTextAppearance(v3, v4, v5);
        v0 = v3.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0020;
        com.google.android.material.chip.ChipDrawable.setTextAppearanceResource(v0, v5);
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v3);
        v0 = result;
        if (v0 == null) goto L_0054;
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v3);
        v0 = result;
        // virtual: com.google.android.material.chip.Chip.getPaint -> android.text.TextPaint
        result = com.google.android.material.chip.Chip.getPaint(v3);
        v1 = result;
        v2 = v3.fontCallback; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.resources.TextAppearance.updateMeasureState(v0, v4, v1, v2);
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v3);
        v0 = result;
        com.google.android.material.chip.Chip.updateTextPaintDrawState(v3, v0);
        return;
    }

    public void method_39229() {
        v4 = this;
        v5 = v10;
        v0 = v4.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setTextAppearance(v0, v5);
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v4);
        v0 = result;
        if (v0 == null) goto L_004a;
        // direct: com.google.android.material.chip.Chip.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.chip.Chip.getTextAppearance(v4);
        v0 = result;
        // virtual: com.google.android.material.chip.Chip.getContext -> android.content.Context
        result = com.google.android.material.chip.Chip.getContext(v4);
        v1 = result;
        // virtual: com.google.android.material.chip.Chip.getPaint -> android.text.TextPaint
        result = com.google.android.material.chip.Chip.getPaint(v4);
        v2 = result;
        v3 = v4.fontCallback; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.resources.TextAppearance.updateMeasureState(v0, v1, v2, v3);
        com.google.android.material.chip.Chip.updateTextPaintDrawState(v4, v5);
        return;
    }

    public void method_39230() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setTextAppearanceResource(v0, v2);
        // virtual: com.google.android.material.chip.Chip.getContext -> android.content.Context
        result = com.google.android.material.chip.Chip.getContext(v1);
        v0 = result;
        com.google.android.material.chip.Chip.setTextAppearance(v1, v0, v2);
        return;
    }

    public void method_39231() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setTextEndPadding(v0, v2);
        return;
    }

    public void method_39232() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setTextEndPaddingResource(v0, v2);
        return;
    }

    public void method_39233() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setTextStartPadding(v0, v2);
        return;
    }

    public void method_39234() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipDrawable; // com.google.android.material.chip.ChipDrawable
        if (v0 == null) goto L_0016;
        com.google.android.material.chip.ChipDrawable.setTextStartPaddingResource(v0, v2);
        return;
    }

}
