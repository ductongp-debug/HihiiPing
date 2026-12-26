package com.google.android.material.chip;

// Decompiled from: Lcom/google/android/material/chip/ChipDrawable;
public class ChipDrawable extends android.graphics.drawable.Drawable implements androidx.core.graphics.drawable.TintAwareDrawable, android.graphics.drawable.Drawable$Callback {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static final int[] DEFAULT_STATE;
    private static java.lang.String NAMESPACE_APP;

    // --- Instance Fields ---
    private int alpha;
    private boolean checkable;
    private android.graphics.drawable.Drawable checkedIcon;
    private boolean checkedIconVisible;
    private android.content.res.ColorStateList chipBackgroundColor;
    private float chipCornerRadius;
    private float chipEndPadding;
    private android.graphics.drawable.Drawable chipIcon;
    private float chipIconSize;
    private android.content.res.ColorStateList chipIconTint;
    private boolean chipIconVisible;
    private float chipMinHeight;
    private final android.graphics.Paint chipPaint;
    private float chipStartPadding;
    private android.content.res.ColorStateList chipStrokeColor;
    private float chipStrokeWidth;
    private android.graphics.drawable.Drawable closeIcon;
    private java.lang.CharSequence closeIconContentDescription;
    private float closeIconEndPadding;
    private float closeIconSize;
    private float closeIconStartPadding;
    private int[] closeIconStateSet;
    private android.content.res.ColorStateList closeIconTint;
    private boolean closeIconVisible;
    private android.graphics.ColorFilter colorFilter;
    private android.content.res.ColorStateList compatRippleColor;
    private final android.content.Context context;
    private boolean currentChecked;
    private int currentChipBackgroundColor;
    private int currentChipStrokeColor;
    private int currentCompatRippleColor;
    private int currentTextColor;
    private int currentTint;
    private final android.graphics.Paint debugPaint;
    private java.lang.ref.WeakReference delegate;
    private final androidx.core.content.res.ResourcesCompat$FontCallback fontCallback;
    private final android.graphics.Paint$FontMetrics fontMetrics;
    private com.google.android.material.animation.MotionSpec hideMotionSpec;
    private float iconEndPadding;
    private float iconStartPadding;
    private int maxWidth;
    private final android.graphics.PointF pointF;
    private java.lang.CharSequence rawText;
    private final android.graphics.RectF rectF;
    private android.content.res.ColorStateList rippleColor;
    private boolean shouldDrawText;
    private com.google.android.material.animation.MotionSpec showMotionSpec;
    private com.google.android.material.resources.TextAppearance textAppearance;
    private float textEndPadding;
    private final android.text.TextPaint textPaint;
    private float textStartPadding;
    private float textWidth;
    private boolean textWidthDirty;
    private android.content.res.ColorStateList tint;
    private android.graphics.PorterDuffColorFilter tintFilter;
    private android.graphics.PorterDuff$Mode tintMode;
    private android.text.TextUtils$TruncateAt truncateAt;
    private java.lang.CharSequence unicodeWrappedText;
    private boolean useCompatRipple;

    static {
        v0 = "http://schemas.android.com/apk/res-auto";
        com.google.android.material.chip.ChipDrawable.NAMESPACE_APP = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842910;
        v0[v0] = v2;
        com.google.android.material.chip.ChipDrawable.DEFAULT_STATE = v0; // static int[]
        return;
    }

    private void ChipDrawable(android.content.Context p0) {
        v4 = this;
        v5 = p0;
        v4 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v4);
        v0 = new com.google.android.material.chip.ChipDrawable$1();
        v0 = /* new com.google.android.material.chip.ChipDrawable$1(v4); */ com.google.android.material.chip.ChipDrawable$1.<init>(v0, v4);
        v4.fontCallback = v0; // androidx.core.content.res.ResourcesCompat$FontCallback
        v0 = new android.text.TextPaint();
        v1 = 1;
        v0 = /* new android.text.TextPaint(v1); */ android.text.TextPaint.<init>(v0, v1);
        v4.textPaint = v0; // android.text.TextPaint
        v2 = new android.graphics.Paint();
        v2 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v2, v1);
        v4.chipPaint = v2; // android.graphics.Paint
        v2 = new android.graphics.Paint$FontMetrics();
        v2 = /* new android.graphics.Paint$FontMetrics(); */ android.graphics.Paint$FontMetrics.<init>(v2);
        v4.fontMetrics = v2; // android.graphics.Paint$FontMetrics
        v2 = new android.graphics.RectF();
        v2 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v2);
        v4.rectF = v2; // android.graphics.RectF
        v2 = new android.graphics.PointF();
        v2 = /* new android.graphics.PointF(); */ android.graphics.PointF.<init>(v2);
        v4.pointF = v2; // android.graphics.PointF
        v2 = 255;
        v4.alpha = v2; // int
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        v4.tintMode = v2; // android.graphics.PorterDuff$Mode
        v2 = new java.lang.ref.WeakReference();
        v3 = 0;
        v2 = /* new java.lang.ref.WeakReference(v3); */ java.lang.ref.WeakReference.<init>(v2, v3);
        v4.delegate = v2; // java.lang.ref.WeakReference
        v4.textWidthDirty = v1; // boolean
        v4.context = v5; // android.content.Context
        v2 = "";
        v4.rawText = v2; // java.lang.CharSequence
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v0.density = v2; // float
        v4.debugPaint = v3; // android.graphics.Paint
        v0 = com.google.android.material.chip.ChipDrawable.DEFAULT_STATE; // static int[]
        // virtual: com.google.android.material.chip.ChipDrawable.setState -> boolean
        result = com.google.android.material.chip.ChipDrawable.setState(v4, v0);
        // virtual: com.google.android.material.chip.ChipDrawable.setCloseIconState -> boolean
        result = com.google.android.material.chip.ChipDrawable.setCloseIconState(v4, v0);
        v4.shouldDrawText = v1; // boolean
        return;
    }

    static boolean access$002(com.google.android.material.chip.ChipDrawable p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.textWidthDirty = v1; // boolean
        return v1;
    }

    private void applyChildDrawable(android.graphics.drawable.Drawable p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0088;
        android.graphics.drawable.Drawable.setCallback(v3, v2);
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v2);
        v0 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(v3, v0);
        // virtual: com.google.android.material.chip.ChipDrawable.getLevel -> int
        result = com.google.android.material.chip.ChipDrawable.getLevel(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v3, v0);
        // virtual: com.google.android.material.chip.ChipDrawable.isVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isVisible(v2);
        v0 = result;
        v1 = 0;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v3, v0, v1);
        v0 = v2.closeIcon; // android.graphics.drawable.Drawable
        if (v3 != v0) goto L_006e;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v3);
        v0 = result;
        if (v0 == null) goto L_0060;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getCloseIconState(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v3, v0);
        v0 = v2.closeIconTint; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v3, v0);
        goto L_0088;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v3);
        v0 = result;
        if (v0 == null) goto L_0088;
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v3, v0);
        return;
    }

    private void calculateChipIconBounds(android.graphics.Rect p0, android.graphics.RectF p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        android.graphics.RectF.setEmpty(v6);
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v4);
        v0 = result;
        if (v0 != null) goto L_002a;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v4);
        v0 = result;
        if (v0 == null) goto L_009e;
        v0 = v4.chipStartPadding; // float
        v1 = v4.iconStartPadding; // float
        v0 += v1;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v4);
        v1 = result;
        if (v1 != null) goto L_005e;
        v1 = v5.left; // int
        v1 = (float) v1;
        v1 += v0;
        v6.left = v1; // float
        v1 = v6.left; // float
        v2 = v4.chipIconSize; // float
        v1 += v2;
        v6.right = v1; // float
        goto L_0078;
        v1 = v5.right; // int
        v1 = (float) v1;
        v1 -= v0;
        v6.right = v1; // float
        v1 = v6.right; // float
        v2 = v4.chipIconSize; // float
        v1 -= v2;
        v6.left = v1; // float
        // virtual: android.graphics.Rect.exactCenterY -> float
        result = android.graphics.Rect.exactCenterY(v5);
        v1 = result;
        v2 = v4.chipIconSize; // float
        v3 = 2.0f; // 0x40000000
        v2 /= v3;
        v1 -= v2;
        v6.top = v1; // float
        v1 = v6.top; // float
        v2 = v4.chipIconSize; // float
        v1 += v2;
        v6.bottom = v1; // float
        return;
    }

    private void calculateChipTouchBounds(android.graphics.Rect p0, android.graphics.RectF p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        android.graphics.RectF.set(v4, v3);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v2);
        v0 = result;
        if (v0 == null) goto L_0062;
        v0 = v2.chipEndPadding; // float
        v1 = v2.closeIconEndPadding; // float
        v0 += v1;
        v1 = v2.closeIconSize; // float
        v0 += v1;
        v1 = v2.closeIconStartPadding; // float
        v0 += v1;
        v1 = v2.textEndPadding; // float
        v0 += v1;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v2);
        v1 = result;
        if (v1 != null) goto L_0056;
        v1 = v3.right; // int
        v1 = (float) v1;
        v1 -= v0;
        v4.right = v1; // float
        goto L_0062;
        v1 = v3.left; // int
        v1 = (float) v1;
        v1 += v0;
        v4.left = v1; // float
        return;
    }

    private void calculateCloseIconBounds(android.graphics.Rect p0, android.graphics.RectF p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        android.graphics.RectF.setEmpty(v6);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v4);
        v0 = result;
        if (v0 == null) goto L_0092;
        v0 = v4.chipEndPadding; // float
        v1 = v4.closeIconEndPadding; // float
        v0 += v1;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v4);
        v1 = result;
        if (v1 != null) goto L_0052;
        v1 = v5.right; // int
        v1 = (float) v1;
        v1 -= v0;
        v6.right = v1; // float
        v1 = v6.right; // float
        v2 = v4.closeIconSize; // float
        v1 -= v2;
        v6.left = v1; // float
        goto L_006c;
        v1 = v5.left; // int
        v1 = (float) v1;
        v1 += v0;
        v6.left = v1; // float
        v1 = v6.left; // float
        v2 = v4.closeIconSize; // float
        v1 += v2;
        v6.right = v1; // float
        // virtual: android.graphics.Rect.exactCenterY -> float
        result = android.graphics.Rect.exactCenterY(v5);
        v1 = result;
        v2 = v4.closeIconSize; // float
        v3 = 2.0f; // 0x40000000
        v2 /= v3;
        v1 -= v2;
        v6.top = v1; // float
        v1 = v6.top; // float
        v2 = v4.closeIconSize; // float
        v1 += v2;
        v6.bottom = v1; // float
        return;
    }

    private void calculateCloseIconTouchBounds(android.graphics.Rect p0, android.graphics.RectF p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        android.graphics.RectF.setEmpty(v4);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v2);
        v0 = result;
        if (v0 == null) goto L_0088;
        v0 = v2.chipEndPadding; // float
        v1 = v2.closeIconEndPadding; // float
        v0 += v1;
        v1 = v2.closeIconSize; // float
        v0 += v1;
        v1 = v2.closeIconStartPadding; // float
        v0 += v1;
        v1 = v2.textEndPadding; // float
        v0 += v1;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v2);
        v1 = result;
        if (v1 != null) goto L_005e;
        v1 = v3.right; // int
        v1 = (float) v1;
        v4.right = v1; // float
        v1 = v4.right; // float
        v1 -= v0;
        v4.left = v1; // float
        goto L_0074;
        v1 = v3.left; // int
        v1 = (float) v1;
        v4.left = v1; // float
        v1 = v3.left; // int
        v1 = (float) v1;
        v1 += v0;
        v4.right = v1; // float
        v1 = v3.top; // int
        v1 = (float) v1;
        v4.top = v1; // float
        v1 = v3.bottom; // int
        v1 = (float) v1;
        v4.bottom = v1; // float
        return;
    }

    private float calculateCloseIconWidth() {
        v2 = this;
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v2.closeIconStartPadding; // float
        v1 = v2.closeIconSize; // float
        v0 += v1;
        v1 = v2.closeIconEndPadding; // float
        v0 += v1;
        return v0;
        v0 = 0;
        return v0;
    }

    private void calculateTextBounds(android.graphics.Rect p0, android.graphics.RectF p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        android.graphics.RectF.setEmpty(v5);
        v0 = v3.unicodeWrappedText; // java.lang.CharSequence
        if (v0 == null) goto L_0096;
        v0 = v3.chipStartPadding; // float
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v1 = result;
        v0 += v1;
        v1 = v3.textStartPadding; // float
        v0 += v1;
        v1 = v3.chipEndPadding; // float
        // direct: com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth(v3);
        v2 = result;
        v1 += v2;
        v2 = v3.textEndPadding; // float
        v1 += v2;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v3);
        v2 = result;
        if (v2 != null) goto L_006a;
        v2 = v4.left; // int
        v2 = (float) v2;
        v2 += v0;
        v5.left = v2; // float
        v2 = v4.right; // int
        v2 = (float) v2;
        v2 -= v1;
        v5.right = v2; // float
        goto L_0082;
        v2 = v4.left; // int
        v2 = (float) v2;
        v2 += v1;
        v5.left = v2; // float
        v2 = v4.right; // int
        v2 = (float) v2;
        v2 -= v0;
        v5.right = v2; // float
        v2 = v4.top; // int
        v2 = (float) v2;
        v5.top = v2; // float
        v2 = v4.bottom; // int
        v2 = (float) v2;
        v5.bottom = v2; // float
        return;
    }

    private float calculateTextCenterFromBaseline() {
        v2 = this;
        v0 = v2.textPaint; // android.text.TextPaint
        v1 = v2.fontMetrics; // android.graphics.Paint$FontMetrics
        // virtual: android.text.TextPaint.getFontMetrics -> float
        result = android.text.TextPaint.getFontMetrics(v0, v1);
        v0 = v2.fontMetrics; // android.graphics.Paint$FontMetrics
        v0 = v0.descent; // float
        v1 = v2.fontMetrics; // android.graphics.Paint$FontMetrics
        v1 = v1.ascent; // float
        v0 += v1;
        v1 = 2.0f; // 0x40000000
        v0 /= v1;
        return v0;
    }

    private float calculateTextWidth(java.lang.CharSequence p0) {
        v3 = this;
        v4 = p0;
        if (v4 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v3.textPaint; // android.text.TextPaint
        v1 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v4);
        v2 = result;
        // virtual: android.text.TextPaint.measureText -> float
        result = android.text.TextPaint.measureText(v0, v4, v1, v2);
        v0 = result;
        return v0;
    }

    private boolean canShowCheckedIcon() {
        v1 = this;
        v0 = v1.checkedIconVisible; // boolean
        if (v0 == null) goto L_0022;
        v0 = v1.checkedIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v0 = v1.checkable; // boolean
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    public static com.google.android.material.chip.ChipDrawable createFromAttributes(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = new com.google.android.material.chip.ChipDrawable();
        v0 = /* new com.google.android.material.chip.ChipDrawable(v1); */ com.google.android.material.chip.ChipDrawable.<init>(v0, v1);
        com.google.android.material.chip.ChipDrawable.loadFromAttributes(v0, v2, v3, v4);
        return v0;
    }

    public static com.google.android.material.chip.ChipDrawable createFromResource(android.content.Context p0, int p1) {
        v5 = p0;
        v6 = p1;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v0 = result;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v0, v6);
        v0 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v0);
        v1 = result;
        v2 = 2;
        if (v1 == v2) goto L_002c;
        v3 = 1;
        if (v1 != v3) goto L_0018;
        if (v1 != v2) goto L_0084;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v0);
        v2 = result;
        v3 = "chip";
        // static: android.text.TextUtils.equals -> boolean
        result = android.text.TextUtils.equals(v2, v3);
        v2 = result;
        if (v2 == null) goto L_0072;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v0);
        v2 = result;
        // interface: android.util.AttributeSet.getStyleAttribute -> int
        result = android.util.AttributeSet.getStyleAttribute(v2);
        v3 = result;
        if (v3 != null) goto L_0064;
        v4 = com.google.android.material.R$style.Widget_MaterialComponents_Chip_Entry; // static int
        v3 = v4;
        v4 = com.google.android.material.R$attr.chipStandaloneStyle; // static int
        // static: com.google.android.material.chip.ChipDrawable.createFromAttributes -> com.google.android.material.chip.ChipDrawable
        result = com.google.android.material.chip.ChipDrawable.createFromAttributes(v5, v2, v4, v3);
        v4 = result;
        return v4;
        v2 = new org.xmlpull.v1.XmlPullParserException();
        v3 = "Must have a <chip> start tag";
        v2 = /* new org.xmlpull.v1.XmlPullParserException(v3); */ org.xmlpull.v1.XmlPullParserException.<init>(v2, v3);
        throw v2;
        v2 = new org.xmlpull.v1.XmlPullParserException();
        v3 = "No start tag found";
        v2 = /* new org.xmlpull.v1.XmlPullParserException(v3); */ org.xmlpull.v1.XmlPullParserException.<init>(v2, v3);
        throw v2;
        v0 = exception;
        goto L_009e;
        v0 = exception;
        v1 = new android.content.res.Resources$NotFoundException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Can't load chip resource ID #0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v6);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new android.content.res.Resources$NotFoundException(v2); */ android.content.res.Resources$NotFoundException.<init>(v1, v2);
        // virtual: android.content.res.Resources$NotFoundException.initCause -> java.lang.Throwable
        result = android.content.res.Resources$NotFoundException.initCause(v1, v0);
        throw v1;
    }

    private void drawCheckedIcon(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v6);
        v0 = result;
        if (v0 == null) goto L_0074;
        v0 = v6.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateChipIconBounds(v6, v8, v0);
        v0 = v6.rectF; // android.graphics.RectF
        v0 = v0.left; // float
        v1 = v6.rectF; // android.graphics.RectF
        v1 = v1.top; // float
        android.graphics.Canvas.translate(v7, v0, v1);
        v2 = v6.checkedIcon; // android.graphics.drawable.Drawable
        v3 = v6.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v3);
        v3 = result;
        v3 = (int) v3;
        v4 = v6.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v4);
        v4 = result;
        v4 = (int) v4;
        v5 = 0;
        android.graphics.drawable.Drawable.setBounds(v2, v5, v5, v3, v4);
        v2 = v6.checkedIcon; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v2, v7);
        v2 = -v0;
        v3 = -v1;
        android.graphics.Canvas.translate(v7, v2, v3);
        return;
    }

    private void drawChipBackground(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.chipPaint; // android.graphics.Paint
        v1 = v3.currentChipBackgroundColor; // int
        android.graphics.Paint.setColor(v0, v1);
        v0 = v3.chipPaint; // android.graphics.Paint
        v1 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v1);
        v0 = v3.chipPaint; // android.graphics.Paint
        // direct: com.google.android.material.chip.ChipDrawable.getTintColorFilter -> android.graphics.ColorFilter
        result = com.google.android.material.chip.ChipDrawable.getTintColorFilter(v3);
        v1 = result;
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v1);
        v0 = v3.rectF; // android.graphics.RectF
        android.graphics.RectF.set(v0, v5);
        v0 = v3.rectF; // android.graphics.RectF
        v1 = v3.chipCornerRadius; // float
        v2 = v3.chipPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRoundRect(v4, v0, v1, v1, v2);
        return;
    }

    private void drawChipIcon(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v6);
        v0 = result;
        if (v0 == null) goto L_0074;
        v0 = v6.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateChipIconBounds(v6, v8, v0);
        v0 = v6.rectF; // android.graphics.RectF
        v0 = v0.left; // float
        v1 = v6.rectF; // android.graphics.RectF
        v1 = v1.top; // float
        android.graphics.Canvas.translate(v7, v0, v1);
        v2 = v6.chipIcon; // android.graphics.drawable.Drawable
        v3 = v6.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v3);
        v3 = result;
        v3 = (int) v3;
        v4 = v6.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v4);
        v4 = result;
        v4 = (int) v4;
        v5 = 0;
        android.graphics.drawable.Drawable.setBounds(v2, v5, v5, v3, v4);
        v2 = v6.chipIcon; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v2, v7);
        v2 = -v0;
        v3 = -v1;
        android.graphics.Canvas.translate(v7, v2, v3);
        return;
    }

    private void drawChipStroke(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.chipStrokeWidth; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_00a8;
        v0 = v7.chipPaint; // android.graphics.Paint
        v1 = v7.currentChipStrokeColor; // int
        android.graphics.Paint.setColor(v0, v1);
        v0 = v7.chipPaint; // android.graphics.Paint
        v1 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v1);
        v0 = v7.chipPaint; // android.graphics.Paint
        // direct: com.google.android.material.chip.ChipDrawable.getTintColorFilter -> android.graphics.ColorFilter
        result = com.google.android.material.chip.ChipDrawable.getTintColorFilter(v7);
        v1 = result;
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v1);
        v0 = v7.rectF; // android.graphics.RectF
        v1 = v9.left; // int
        v1 = (float) v1;
        v2 = v7.chipStrokeWidth; // float
        v3 = 2.0f; // 0x40000000
        v2 /= v3;
        v1 += v2;
        v2 = v9.top; // int
        v2 = (float) v2;
        v4 = v7.chipStrokeWidth; // float
        v4 /= v3;
        v2 += v4;
        v4 = v9.right; // int
        v4 = (float) v4;
        v5 = v7.chipStrokeWidth; // float
        v5 /= v3;
        v4 -= v5;
        v5 = v9.bottom; // int
        v5 = (float) v5;
        v6 = v7.chipStrokeWidth; // float
        v6 /= v3;
        v5 -= v6;
        android.graphics.RectF.set(v0, v1, v2, v4, v5);
        v0 = v7.chipCornerRadius; // float
        v1 = v7.chipStrokeWidth; // float
        v1 /= v3;
        v0 -= v1;
        v1 = v7.rectF; // android.graphics.RectF
        v2 = v7.chipPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRoundRect(v8, v1, v0, v0, v2);
        return;
    }

    private void drawCloseIcon(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v6);
        v0 = result;
        if (v0 == null) goto L_0074;
        v0 = v6.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateCloseIconBounds(v6, v8, v0);
        v0 = v6.rectF; // android.graphics.RectF
        v0 = v0.left; // float
        v1 = v6.rectF; // android.graphics.RectF
        v1 = v1.top; // float
        android.graphics.Canvas.translate(v7, v0, v1);
        v2 = v6.closeIcon; // android.graphics.drawable.Drawable
        v3 = v6.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v3);
        v3 = result;
        v3 = (int) v3;
        v4 = v6.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v4);
        v4 = result;
        v4 = (int) v4;
        v5 = 0;
        android.graphics.drawable.Drawable.setBounds(v2, v5, v5, v3, v4);
        v2 = v6.closeIcon; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v2, v7);
        v2 = -v0;
        v3 = -v1;
        android.graphics.Canvas.translate(v7, v2, v3);
        return;
    }

    private void drawCompatRipple(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.chipPaint; // android.graphics.Paint
        v1 = v3.currentCompatRippleColor; // int
        android.graphics.Paint.setColor(v0, v1);
        v0 = v3.chipPaint; // android.graphics.Paint
        v1 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v1);
        v0 = v3.rectF; // android.graphics.RectF
        android.graphics.RectF.set(v0, v5);
        v0 = v3.rectF; // android.graphics.RectF
        v1 = v3.chipCornerRadius; // float
        v2 = v3.chipPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRoundRect(v4, v0, v1, v1, v2);
        return;
    }

    private void drawDebug(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v0 = v9.debugPaint; // android.graphics.Paint
        if (v0 == null) goto L_0116;
        v1 = -1.7014118346046923e+38f; // 0xff000000
        v2 = 127;
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v1, v2);
        v1 = result;
        android.graphics.Paint.setColor(v0, v1);
        v0 = v9.debugPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRect(v10, v11, v0);
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v9);
        v0 = result;
        if (v0 != null) goto L_004c;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v9);
        v0 = result;
        if (v0 == null) goto L_0064;
        v0 = v9.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateChipIconBounds(v9, v11, v0);
        v0 = v9.rectF; // android.graphics.RectF
        v1 = v9.debugPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRect(v10, v0, v1);
        v0 = v9.unicodeWrappedText; // java.lang.CharSequence
        if (v0 == null) goto L_0094;
        v0 = v11.left; // int
        v4 = (float) v0;
        // virtual: android.graphics.Rect.exactCenterY -> float
        result = android.graphics.Rect.exactCenterY(v11);
        v5 = result;
        v0 = v11.right; // int
        v6 = (float) v0;
        // virtual: android.graphics.Rect.exactCenterY -> float
        result = android.graphics.Rect.exactCenterY(v11);
        v7 = result;
        v8 = v9.debugPaint; // android.graphics.Paint
        v3 = v10;
        android.graphics.Canvas.drawLine(v3, v4, v5, v6, v7, v8);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v9);
        v0 = result;
        if (v0 == null) goto L_00b8;
        v0 = v9.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateCloseIconBounds(v9, v11, v0);
        v0 = v9.rectF; // android.graphics.RectF
        v1 = v9.debugPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRect(v10, v0, v1);
        v0 = v9.debugPaint; // android.graphics.Paint
        v1 = nanf; // 0xffff0000
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v1, v2);
        v1 = result;
        android.graphics.Paint.setColor(v0, v1);
        v0 = v9.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateChipTouchBounds(v9, v11, v0);
        v0 = v9.rectF; // android.graphics.RectF
        v1 = v9.debugPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRect(v10, v0, v1);
        v0 = v9.debugPaint; // android.graphics.Paint
        v1 = -16711936;
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v1, v2);
        v1 = result;
        android.graphics.Paint.setColor(v0, v1);
        v0 = v9.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateCloseIconTouchBounds(v9, v11, v0);
        v0 = v9.rectF; // android.graphics.RectF
        v1 = v9.debugPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRect(v10, v0, v1);
        return;
    }

    private void drawText(android.graphics.Canvas p0, android.graphics.Rect p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v0 = v11.unicodeWrappedText; // java.lang.CharSequence
        if (v0 == null) goto L_010c;
        v0 = v11.pointF; // android.graphics.PointF
        // virtual: com.google.android.material.chip.ChipDrawable.calculateTextOriginAndAlignment -> android.graphics.Paint$Align
        result = com.google.android.material.chip.ChipDrawable.calculateTextOriginAndAlignment(v11, v13, v0);
        v0 = result;
        v1 = v11.rectF; // android.graphics.RectF
        com.google.android.material.chip.ChipDrawable.calculateTextBounds(v11, v13, v1);
        v1 = v11.textAppearance; // com.google.android.material.resources.TextAppearance
        if (v1 == null) goto L_0058;
        v1 = v11.textPaint; // android.text.TextPaint
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v11);
        v2 = result;
        v1.drawableState = v2; // int[]
        v1 = v11.textAppearance; // com.google.android.material.resources.TextAppearance
        v2 = v11.context; // android.content.Context
        v3 = v11.textPaint; // android.text.TextPaint
        v4 = v11.fontCallback; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.resources.TextAppearance.updateDrawState(v1, v2, v3, v4);
        v1 = v11.textPaint; // android.text.TextPaint
        android.text.TextPaint.setTextAlign(v1, v0);
        // direct: com.google.android.material.chip.ChipDrawable.getTextWidth -> float
        result = com.google.android.material.chip.ChipDrawable.getTextWidth(v11);
        v1 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v2 = v11.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v2);
        v2 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        if (v1 <= v2) goto L_0090;
        v1 = 1;
        goto L_0092;
        v1 = 0;
        v2 = 0;
        if (v1 == null) goto L_00aa;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v12);
        v2 = result;
        v3 = v11.rectF; // android.graphics.RectF
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v12, v3);
        v3 = v11.unicodeWrappedText; // java.lang.CharSequence
        if (v1 == null) goto L_00da;
        v4 = v11.truncateAt; // android.text.TextUtils$TruncateAt
        if (v4 == null) goto L_00da;
        v4 = v11.unicodeWrappedText; // java.lang.CharSequence
        v5 = v11.textPaint; // android.text.TextPaint
        v6 = v11.rectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v6);
        v6 = result;
        v7 = v11.truncateAt; // android.text.TextUtils$TruncateAt
        // static: android.text.TextUtils.ellipsize -> java.lang.CharSequence
        result = android.text.TextUtils.ellipsize(v4, v5, v6, v7);
        v3 = result;
        v6 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v3);
        v7 = result;
        v4 = v11.pointF; // android.graphics.PointF
        v8 = v4.x; // float
        v4 = v11.pointF; // android.graphics.PointF
        v9 = v4.y; // float
        v10 = v11.textPaint; // android.text.TextPaint
        v4 = v12;
        v5 = v3;
        android.graphics.Canvas.drawText(v4, v5, v6, v7, v8, v9, v10);
        if (v1 == null) goto L_010c;
        android.graphics.Canvas.restoreToCount(v12, v2);
        return;
    }

    private float getTextWidth() {
        v2 = this;
        v0 = v2.textWidthDirty; // boolean
        if (v0 != null) goto L_0012;
        v0 = v2.textWidth; // float
        return v0;
        v0 = v2.unicodeWrappedText; // java.lang.CharSequence
        // direct: com.google.android.material.chip.ChipDrawable.calculateTextWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateTextWidth(v2, v0);
        v0 = result;
        v2.textWidth = v0; // float
        v1 = 0;
        v2.textWidthDirty = v1; // boolean
        return v0;
    }

    private android.graphics.ColorFilter getTintColorFilter() {
        v1 = this;
        v0 = v1.colorFilter; // android.graphics.ColorFilter
        if (v0 == null) goto L_0010;
        goto L_0014;
        v0 = v1.tintFilter; // android.graphics.PorterDuffColorFilter
        return v0;
    }

    private static boolean hasState(int[] p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        if (v4 != null) goto L_0010;
        return v0;
        v1 = v4.length;
        v2 = 0;
        if (v2 >= v1) goto L_002c;
        v3 = v0[v4];
        if (v3 != v5) goto L_0024;
        v0 = 1;
        return v0;
        v2 = v2 + 1;
        goto L_0014;
        return v0;
    }

    private static boolean isStateful(android.content.res.ColorStateList p0) {
        v1 = p0;
        if (v1 == null) goto L_001a;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    private static boolean isStateful(android.graphics.drawable.Drawable p0) {
        v1 = p0;
        if (v1 == null) goto L_001a;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    private static boolean isStateful(com.google.android.material.resources.TextAppearance p0) {
        v1 = p0;
        if (v1 == null) goto L_0026;
        v0 = v1.textColor; // android.content.res.ColorStateList
        if (v0 == null) goto L_0026;
        v0 = v1.textColor; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = 1;
        goto L_0028;
        v0 = 0;
        return v0;
    }

    private void loadFromAttributes(android.util.AttributeSet p0, int p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v0 = v7.context; // android.content.Context
        v2 = com.google.android.material.R$styleable.Chip; // static int[]
        v6 = 0;
        v5 = new int[v6];
        v1 = v8;
        v3 = v9;
        v4 = v10;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v0, v1, v2, v3, v4, v5); // android.content.res.TypedArray
        v0 = result;
        v1 = v7.context; // android.content.Context
        v2 = com.google.android.material.R$styleable.Chip_chipBackgroundColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v1, v0, v2);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setChipBackgroundColor(v7, v1);
        v1 = com.google.android.material.R$styleable.Chip_chipMinHeight; // static int
        v2 = 0;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v2);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setChipMinHeight(v7, v1);
        v1 = com.google.android.material.R$styleable.Chip_chipCornerRadius; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v2);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setChipCornerRadius(v7, v1);
        v1 = v7.context; // android.content.Context
        v3 = com.google.android.material.R$styleable.Chip_chipStrokeColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v1, v0, v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setChipStrokeColor(v7, v1);
        v1 = com.google.android.material.R$styleable.Chip_chipStrokeWidth; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v2);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setChipStrokeWidth(v7, v1);
        v1 = v7.context; // android.content.Context
        v3 = com.google.android.material.R$styleable.Chip_rippleColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v1, v0, v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setRippleColor(v7, v1);
        v1 = com.google.android.material.R$styleable.Chip_android_text; // static int
        // virtual: android.content.res.TypedArray.getText -> java.lang.CharSequence
        result = android.content.res.TypedArray.getText(v0, v1);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setText(v7, v1);
        v1 = v7.context; // android.content.Context
        v3 = com.google.android.material.R$styleable.Chip_android_textAppearance; // static int
        // static: com.google.android.material.resources.MaterialResources.getTextAppearance -> com.google.android.material.resources.TextAppearance
        result = com.google.android.material.resources.MaterialResources.getTextAppearance(v1, v0, v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.setTextAppearance(v7, v1);
        v1 = com.google.android.material.R$styleable.Chip_android_ellipsize; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v1, v6);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_010c;
        v3 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        com.google.android.material.chip.ChipDrawable.setEllipsize(v7, v3);
        goto L_010c;
        v3 = android.text.TextUtils$TruncateAt.MIDDLE; // static android.text.TextUtils$TruncateAt
        com.google.android.material.chip.ChipDrawable.setEllipsize(v7, v3);
        goto L_010c;
        v3 = android.text.TextUtils$TruncateAt.START; // static android.text.TextUtils$TruncateAt
        com.google.android.material.chip.ChipDrawable.setEllipsize(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_chipIconVisible; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v3, v6);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v7, v3);
        v3 = "http://schemas.android.com/apk/res-auto";
        if (v8 == null) goto L_015e;
        v4 = "chipIconEnabled";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v3, v4);
        v4 = result;
        if (v4 == null) goto L_015e;
        v4 = "chipIconVisible";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v3, v4);
        v4 = result;
        if (v4 != null) goto L_015e;
        v4 = com.google.android.material.R$styleable.Chip_chipIconEnabled; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v4, v6);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v7, v4);
        v4 = v7.context; // android.content.Context
        v5 = com.google.android.material.R$styleable.Chip_chipIcon; // static int
        // static: com.google.android.material.resources.MaterialResources.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.resources.MaterialResources.getDrawable(v4, v0, v5);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setChipIcon(v7, v4);
        v4 = v7.context; // android.content.Context
        v5 = com.google.android.material.R$styleable.Chip_chipIconTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v4, v0, v5);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconTint(v7, v4);
        v4 = com.google.android.material.R$styleable.Chip_chipIconSize; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v4, v2);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconSize(v7, v4);
        v4 = com.google.android.material.R$styleable.Chip_closeIconVisible; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v4, v6);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v7, v4);
        if (v8 == null) goto L_01e8;
        v4 = "closeIconEnabled";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v3, v4);
        v4 = result;
        if (v4 == null) goto L_01e8;
        v4 = "closeIconVisible";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v3, v4);
        v4 = result;
        if (v4 != null) goto L_01e8;
        v4 = com.google.android.material.R$styleable.Chip_closeIconEnabled; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v4, v6);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v7, v4);
        v4 = v7.context; // android.content.Context
        v5 = com.google.android.material.R$styleable.Chip_closeIcon; // static int
        // static: com.google.android.material.resources.MaterialResources.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.resources.MaterialResources.getDrawable(v4, v0, v5);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIcon(v7, v4);
        v4 = v7.context; // android.content.Context
        v5 = com.google.android.material.R$styleable.Chip_closeIconTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v4, v0, v5);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconTint(v7, v4);
        v4 = com.google.android.material.R$styleable.Chip_closeIconSize; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v4, v2);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconSize(v7, v4);
        v4 = com.google.android.material.R$styleable.Chip_android_checkable; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v4, v6);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCheckable(v7, v4);
        v4 = com.google.android.material.R$styleable.Chip_checkedIconVisible; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v4, v6);
        v4 = result;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v7, v4);
        if (v8 == null) goto L_0284;
        v4 = "checkedIconEnabled";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v3, v4);
        v4 = result;
        if (v4 == null) goto L_0284;
        v4 = "checkedIconVisible";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v3, v4);
        v3 = result;
        if (v3 != null) goto L_0284;
        v3 = com.google.android.material.R$styleable.Chip_checkedIconEnabled; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v3, v6);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v7, v3);
        v3 = v7.context; // android.content.Context
        v4 = com.google.android.material.R$styleable.Chip_checkedIcon; // static int
        // static: com.google.android.material.resources.MaterialResources.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.resources.MaterialResources.getDrawable(v3, v0, v4);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setCheckedIcon(v7, v3);
        v3 = v7.context; // android.content.Context
        v4 = com.google.android.material.R$styleable.Chip_showMotionSpec; // static int
        // static: com.google.android.material.animation.MotionSpec.createFromAttribute -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromAttribute(v3, v0, v4);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setShowMotionSpec(v7, v3);
        v3 = v7.context; // android.content.Context
        v4 = com.google.android.material.R$styleable.Chip_hideMotionSpec; // static int
        // static: com.google.android.material.animation.MotionSpec.createFromAttribute -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromAttribute(v3, v0, v4);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setHideMotionSpec(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_chipStartPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setChipStartPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_iconStartPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setIconStartPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_iconEndPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setIconEndPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_textStartPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setTextStartPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_textEndPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setTextEndPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_closeIconStartPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconStartPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_closeIconEndPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v3 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconEndPadding(v7, v3);
        v3 = com.google.android.material.R$styleable.Chip_chipEndPadding; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v2);
        v2 = result;
        com.google.android.material.chip.ChipDrawable.setChipEndPadding(v7, v2);
        v2 = com.google.android.material.R$styleable.Chip_android_maxWidth; // static int
        v3 = 2147483647;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v2, v3);
        v2 = result;
        com.google.android.material.chip.ChipDrawable.setMaxWidth(v7, v2);
        android.content.res.TypedArray.recycle(v0);
        return;
        v1 = v0;
        v0 = 0;
        v0 = result;
        v0 = v0;
    }

    private boolean onStateChange(int[] p0, int[] p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // super: android.graphics.drawable.Drawable.onStateChange -> boolean
        result = android.graphics.drawable.Drawable.onStateChange(v11, v12);
        v0 = result;
        v1 = 0;
        v2 = v11.chipBackgroundColor; // android.content.res.ColorStateList
        v3 = 0;
        if (v2 == null) goto L_0030;
        v4 = v11.currentChipBackgroundColor; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v2, v12, v4);
        v2 = result;
        goto L_0032;
        v2 = 0;
        v4 = v11.currentChipBackgroundColor; // int
        if (v4 == v2) goto L_0040;
        v11.currentChipBackgroundColor = v2; // int
        v0 = 1;
        v4 = v11.chipStrokeColor; // android.content.res.ColorStateList
        if (v4 == null) goto L_0058;
        v5 = v11.currentChipStrokeColor; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v4, v12, v5);
        v4 = result;
        goto L_005a;
        v4 = 0;
        v5 = v11.currentChipStrokeColor; // int
        if (v5 == v4) goto L_0068;
        v11.currentChipStrokeColor = v4; // int
        v0 = 1;
        v5 = v11.compatRippleColor; // android.content.res.ColorStateList
        if (v5 == null) goto L_0080;
        v6 = v11.currentCompatRippleColor; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v5, v12, v6);
        v5 = result;
        goto L_0082;
        v5 = 0;
        v6 = v11.currentCompatRippleColor; // int
        if (v6 == v5) goto L_0098;
        v11.currentCompatRippleColor = v5; // int
        v6 = v11.useCompatRipple; // boolean
        if (v6 == null) goto L_0098;
        v0 = 1;
        v6 = v11.textAppearance; // com.google.android.material.resources.TextAppearance
        if (v6 == null) goto L_00c0;
        v6 = v6.textColor; // android.content.res.ColorStateList
        if (v6 == null) goto L_00c0;
        v6 = v11.textAppearance; // com.google.android.material.resources.TextAppearance
        v6 = v6.textColor; // android.content.res.ColorStateList
        v7 = v11.currentTextColor; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v6, v12, v7);
        v6 = result;
        goto L_00c2;
        v6 = 0;
        v7 = v11.currentTextColor; // int
        if (v7 == v6) goto L_00d0;
        v11.currentTextColor = v6; // int
        v0 = 1;
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v11);
        v7 = result;
        v8 = 16842912;
        // static: com.google.android.material.chip.ChipDrawable.hasState -> boolean
        result = com.google.android.material.chip.ChipDrawable.hasState(v7, v8);
        v7 = result;
        if (v7 == null) goto L_00f8;
        v7 = v11.checkable; // boolean
        if (v7 == null) goto L_00f8;
        v7 = 1;
        goto L_00fa;
        v7 = 0;
        v8 = v11.currentChecked; // boolean
        if (v8 == v7) goto L_012a;
        v8 = v11.checkedIcon; // android.graphics.drawable.Drawable
        if (v8 == null) goto L_012a;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v11);
        v8 = result;
        v11.currentChecked = v7; // boolean
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v11);
        v9 = result;
        v0 = 1;
        v10 = cmpl-float(v8, v9);
        if (v10 == null) goto L_012a;
        v1 = 1;
        v8 = v11.tint; // android.content.res.ColorStateList
        if (v8 == null) goto L_013e;
        v3 = v11.currentTint; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v8, v12, v3);
        v3 = result;
        v8 = v11.currentTint; // int
        if (v8 == v3) goto L_0160;
        v11.currentTint = v3; // int
        v8 = v11.tint; // android.content.res.ColorStateList
        v9 = v11.tintMode; // android.graphics.PorterDuff$Mode
        // static: com.google.android.material.drawable.DrawableUtils.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = com.google.android.material.drawable.DrawableUtils.updateTintFilter(v11, v8, v9);
        v8 = result;
        v11.tintFilter = v8; // android.graphics.PorterDuffColorFilter
        v0 = 1;
        v8 = v11.chipIcon; // android.graphics.drawable.Drawable
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v8);
        v8 = result;
        if (v8 == null) goto L_017e;
        v8 = v11.chipIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v8, v12);
        v8 = result;
        v0 |= v8;
        v8 = v11.checkedIcon; // android.graphics.drawable.Drawable
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v8);
        v8 = result;
        if (v8 == null) goto L_019c;
        v8 = v11.checkedIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v8, v12);
        v8 = result;
        v0 |= v8;
        v8 = v11.closeIcon; // android.graphics.drawable.Drawable
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v8);
        v8 = result;
        if (v8 == null) goto L_01ba;
        v8 = v11.closeIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v8, v13);
        v8 = result;
        v0 |= v8;
        if (v0 == null) goto L_01c4;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v11);
        if (v1 == null) goto L_01ce;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v11);
        return v0;
    }

    private boolean showsCheckedIcon() {
        v1 = this;
        v0 = v1.checkedIconVisible; // boolean
        if (v0 == null) goto L_0022;
        v0 = v1.checkedIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v0 = v1.currentChecked; // boolean
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private boolean showsChipIcon() {
        v1 = this;
        v0 = v1.chipIconVisible; // boolean
        if (v0 == null) goto L_001a;
        v0 = v1.chipIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    private boolean showsCloseIcon() {
        v1 = this;
        v0 = v1.closeIconVisible; // boolean
        if (v0 == null) goto L_001a;
        v0 = v1.closeIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    private void unapplyChildDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_0014;
        v0 = 0;
        android.graphics.drawable.Drawable.setCallback(v2, v0);
        return;
    }

    private void updateCompatRippleColor() {
        v1 = this;
        v0 = v1.useCompatRipple; // boolean
        if (v0 == null) goto L_001c;
        v0 = v1.rippleColor; // android.content.res.ColorStateList
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v0);
        v0 = result;
        goto L_001e;
        v0 = 0;
        v1.compatRippleColor = v0; // android.content.res.ColorStateList
        return;
    }

     void method_39429() {
        v2 = this;
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v2);
        v0 = result;
        if (v0 != null) goto L_0024;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        goto L_0024;
        v0 = 0;
        return v0;
        v0 = v2.iconStartPadding; // float
        v1 = v2.chipIconSize; // float
        v0 += v1;
        v1 = v2.iconEndPadding; // float
        v0 += v1;
        return v0;
    }

     void method_39436() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = 0;
        android.graphics.PointF.set(v6, v0, v0);
        v0 = android.graphics.Paint$Align.LEFT; // static android.graphics.Paint$Align
        v1 = v4.unicodeWrappedText; // java.lang.CharSequence
        if (v1 == null) goto L_007c;
        v1 = v4.chipStartPadding; // float
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v4);
        v2 = result;
        v1 += v2;
        v2 = v4.textStartPadding; // float
        v1 += v2;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v4);
        v2 = result;
        if (v2 != null) goto L_0054;
        v2 = v5.left; // int
        v2 = (float) v2;
        v2 += v1;
        v6.x = v2; // float
        v0 = android.graphics.Paint$Align.LEFT; // static android.graphics.Paint$Align
        goto L_0064;
        v2 = v5.right; // int
        v2 = (float) v2;
        v2 -= v1;
        v6.x = v2; // float
        v0 = android.graphics.Paint$Align.RIGHT; // static android.graphics.Paint$Align
        // virtual: android.graphics.Rect.centerY -> int
        result = android.graphics.Rect.centerY(v5);
        v2 = result;
        v2 = (float) v2;
        // direct: com.google.android.material.chip.ChipDrawable.calculateTextCenterFromBaseline -> float
        result = com.google.android.material.chip.ChipDrawable.calculateTextCenterFromBaseline(v4);
        v3 = result;
        v2 -= v3;
        v6.y = v2; // float
        return v0;
    }

    public void method_39441() {
        v10 = this;
        v11 = v16;
        // virtual: com.google.android.material.chip.ChipDrawable.getBounds -> android.graphics.Rect
        result = com.google.android.material.chip.ChipDrawable.getBounds(v10);
        v0 = result;
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_00a8;
        // virtual: com.google.android.material.chip.ChipDrawable.getAlpha -> int
        result = com.google.android.material.chip.ChipDrawable.getAlpha(v10);
        v1 = result;
        if (v1 != null) goto L_002c;
        goto L_00a8;
        v1 = 0;
        v2 = v10.alpha; // int
        v3 = 255;
        if (v2 >= v3) goto L_0060;
        v2 = v0.left; // int
        v5 = (float) v2;
        v2 = v0.top; // int
        v6 = (float) v2;
        v2 = v0.right; // int
        v7 = (float) v2;
        v2 = v0.bottom; // int
        v8 = (float) v2;
        v9 = v10.alpha; // int
        v4 = v11;
        result = com.google.android.material.canvas.CanvasCompat.saveLayerAlpha(v4, v5, v6, v7, v8, v9); // int
        v1 = result;
        com.google.android.material.chip.ChipDrawable.drawChipBackground(v10, v11, v0);
        com.google.android.material.chip.ChipDrawable.drawChipStroke(v10, v11, v0);
        com.google.android.material.chip.ChipDrawable.drawCompatRipple(v10, v11, v0);
        com.google.android.material.chip.ChipDrawable.drawChipIcon(v10, v11, v0);
        com.google.android.material.chip.ChipDrawable.drawCheckedIcon(v10, v11, v0);
        v2 = v10.shouldDrawText; // boolean
        if (v2 == null) goto L_008c;
        com.google.android.material.chip.ChipDrawable.drawText(v10, v11, v0);
        com.google.android.material.chip.ChipDrawable.drawCloseIcon(v10, v11, v0);
        com.google.android.material.chip.ChipDrawable.drawDebug(v10, v11, v0);
        v2 = v10.alpha; // int
        if (v2 >= v3) goto L_00a6;
        android.graphics.Canvas.restoreToCount(v11, v1);
        return;
        return;
    }

    public void method_39450() {
        v1 = this;
        v0 = v1.alpha; // int
        return v0;
    }

    public void method_39453() {
        v1 = this;
        v0 = v1.checkedIcon; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_39454() {
        v1 = this;
        v0 = v1.chipBackgroundColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_39455() {
        v1 = this;
        v0 = v1.chipCornerRadius; // float
        return v0;
    }

    public void method_39456() {
        v1 = this;
        v0 = v1.chipEndPadding; // float
        return v0;
    }

    public void method_39457() {
        v1 = this;
        v0 = v1.chipIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        // static: androidx.core.graphics.drawable.DrawableCompat.unwrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.unwrap(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39458() {
        v1 = this;
        v0 = v1.chipIconSize; // float
        return v0;
    }

    public void method_39459() {
        v1 = this;
        v0 = v1.chipIconTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_39460() {
        v1 = this;
        v0 = v1.chipMinHeight; // float
        return v0;
    }

    public void method_39461() {
        v1 = this;
        v0 = v1.chipStartPadding; // float
        return v0;
    }

    public void method_39462() {
        v1 = this;
        v0 = v1.chipStrokeColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_39463() {
        v1 = this;
        v0 = v1.chipStrokeWidth; // float
        return v0;
    }

    public void method_39464() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipDrawable.getBounds -> android.graphics.Rect
        result = com.google.android.material.chip.ChipDrawable.getBounds(v1);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.calculateChipTouchBounds(v1, v0, v2);
        return;
    }

    public void method_39465() {
        v1 = this;
        v0 = v1.closeIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        // static: androidx.core.graphics.drawable.DrawableCompat.unwrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.unwrap(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_39466() {
        v1 = this;
        v0 = v1.closeIconContentDescription; // java.lang.CharSequence
        return v0;
    }

    public void method_39467() {
        v1 = this;
        v0 = v1.closeIconEndPadding; // float
        return v0;
    }

    public void method_39468() {
        v1 = this;
        v0 = v1.closeIconSize; // float
        return v0;
    }

    public void method_39469() {
        v1 = this;
        v0 = v1.closeIconStartPadding; // float
        return v0;
    }

    public void method_39470() {
        v1 = this;
        v0 = v1.closeIconStateSet; // int[]
        return v0;
    }

    public void method_39471() {
        v1 = this;
        v0 = v1.closeIconTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_39472() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipDrawable.getBounds -> android.graphics.Rect
        result = com.google.android.material.chip.ChipDrawable.getBounds(v1);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.calculateCloseIconTouchBounds(v1, v0, v2);
        return;
    }

    public void method_39473() {
        v1 = this;
        v0 = v1.colorFilter; // android.graphics.ColorFilter
        return v0;
    }

    public void method_39474() {
        v1 = this;
        v0 = v1.truncateAt; // android.text.TextUtils$TruncateAt
        return v0;
    }

    public void method_39475() {
        v1 = this;
        v0 = v1.hideMotionSpec; // com.google.android.material.animation.MotionSpec
        return v0;
    }

    public void method_39476() {
        v1 = this;
        v0 = v1.iconEndPadding; // float
        return v0;
    }

    public void method_39477() {
        v1 = this;
        v0 = v1.iconStartPadding; // float
        return v0;
    }

    public void method_39478() {
        v1 = this;
        v0 = v1.chipMinHeight; // float
        v0 = (int) v0;
        return v0;
    }

    public void method_39479() {
        v2 = this;
        v0 = v2.chipStartPadding; // float
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v2);
        v1 = result;
        v0 += v1;
        v1 = v2.textStartPadding; // float
        v0 += v1;
        // direct: com.google.android.material.chip.ChipDrawable.getTextWidth -> float
        result = com.google.android.material.chip.ChipDrawable.getTextWidth(v2);
        v1 = result;
        v0 += v1;
        v1 = v2.textEndPadding; // float
        v0 += v1;
        // direct: com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth(v2);
        v1 = result;
        v0 += v1;
        v1 = v2.chipEndPadding; // float
        v0 += v1;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        v1 = v2.maxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_39481() {
        v1 = this;
        v0 = v1.maxWidth; // int
        return v0;
    }

    public void method_39482() {
        v1 = this;
        v0 = -3;
        return v0;
    }

    public void method_39483() {
        v8 = this;
        v9 = v14;
        // virtual: com.google.android.material.chip.ChipDrawable.getBounds -> android.graphics.Rect
        result = com.google.android.material.chip.ChipDrawable.getBounds(v8);
        v0 = result;
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_002a;
        v1 = v8.chipCornerRadius; // float
        android.graphics.Outline.setRoundRect(v9, v0, v1);
        goto L_004a;
        v3 = 0;
        v4 = 0;
        // virtual: com.google.android.material.chip.ChipDrawable.getIntrinsicWidth -> int
        result = com.google.android.material.chip.ChipDrawable.getIntrinsicWidth(v8);
        v5 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.getIntrinsicHeight -> int
        result = com.google.android.material.chip.ChipDrawable.getIntrinsicHeight(v8);
        v6 = result;
        v7 = v8.chipCornerRadius; // float
        v2 = v9;
        android.graphics.Outline.setRoundRect(v2, v3, v4, v5, v6, v7);
        // virtual: com.google.android.material.chip.ChipDrawable.getAlpha -> int
        result = com.google.android.material.chip.ChipDrawable.getAlpha(v8);
        v1 = result;
        v1 = (float) v1;
        v2 = 255.0f; // 0x437f0000
        v1 /= v2;
        android.graphics.Outline.setAlpha(v9, v1);
        return;
    }

    public void method_39484() {
        v1 = this;
        v0 = v1.rippleColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_39485() {
        v1 = this;
        v0 = v1.showMotionSpec; // com.google.android.material.animation.MotionSpec
        return v0;
    }

    public void method_39487() {
        v1 = this;
        v0 = v1.rawText; // java.lang.CharSequence
        return v0;
    }

    public void method_39488() {
        v1 = this;
        v0 = v1.textAppearance; // com.google.android.material.resources.TextAppearance
        return v0;
    }

    public void method_39489() {
        v1 = this;
        v0 = v1.textEndPadding; // float
        return v0;
    }

    public void method_39490() {
        v1 = this;
        v0 = v1.textStartPadding; // float
        return v0;
    }

    public void method_39493() {
        v1 = this;
        v0 = v1.useCompatRipple; // boolean
        return v0;
    }

    public void method_39495() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipDrawable.getCallback -> android.graphics.drawable.Drawable$Callback
        result = com.google.android.material.chip.ChipDrawable.getCallback(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        android.graphics.drawable.Drawable$Callback.invalidateDrawable(v0, v1);
        return;
    }

    public void method_39497() {
        v1 = this;
        v0 = v1.checkable; // boolean
        return v0;
    }

    public void method_39498() {
        v1 = this;
        // virtual: com.google.android.material.chip.ChipDrawable.isCheckedIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCheckedIconVisible(v1);
        v0 = result;
        return v0;
    }

    public void method_39499() {
        v1 = this;
        v0 = v1.checkedIconVisible; // boolean
        return v0;
    }

    public void method_39500() {
        v1 = this;
        // virtual: com.google.android.material.chip.ChipDrawable.isChipIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isChipIconVisible(v1);
        v0 = result;
        return v0;
    }

    public void method_39501() {
        v1 = this;
        v0 = v1.chipIconVisible; // boolean
        return v0;
    }

    public void method_39502() {
        v1 = this;
        // virtual: com.google.android.material.chip.ChipDrawable.isCloseIconVisible -> boolean
        result = com.google.android.material.chip.ChipDrawable.isCloseIconVisible(v1);
        v0 = result;
        return v0;
    }

    public void method_39503() {
        v1 = this;
        v0 = v1.closeIcon; // android.graphics.drawable.Drawable
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        return v0;
    }

    public void method_39504() {
        v1 = this;
        v0 = v1.closeIconVisible; // boolean
        return v0;
    }

    public void method_39505() {
        v1 = this;
        v0 = v1.chipBackgroundColor; // android.content.res.ColorStateList
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v1.chipStrokeColor; // android.content.res.ColorStateList
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v1.useCompatRipple; // boolean
        if (v0 == null) goto L_003c;
        v0 = v1.compatRippleColor; // android.content.res.ColorStateList
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v1.textAppearance; // com.google.android.material.resources.TextAppearance
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        // direct: com.google.android.material.chip.ChipDrawable.canShowCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.canShowCheckedIcon(v1);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v1.chipIcon; // android.graphics.drawable.Drawable
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v1.checkedIcon; // android.graphics.drawable.Drawable
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0092;
        v0 = v1.tint; // android.content.res.ColorStateList
        // static: com.google.android.material.chip.ChipDrawable.isStateful -> boolean
        result = com.google.android.material.chip.ChipDrawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_008c;
        goto L_0092;
        v0 = 0;
        goto L_0094;
        v0 = 1;
        return v0;
    }

    public void method_39511() {
        v2 = this;
        v3 = v8;
        // super: android.graphics.drawable.Drawable.onLayoutDirectionChanged -> boolean
        result = android.graphics.drawable.Drawable.onLayoutDirectionChanged(v2, v3);
        v0 = result;
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v2);
        v1 = result;
        if (v1 == null) goto L_002a;
        v1 = v2.chipIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLayoutDirection -> boolean
        result = android.graphics.drawable.Drawable.setLayoutDirection(v1, v3);
        v1 = result;
        v0 |= v1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v2);
        v1 = result;
        if (v1 == null) goto L_0044;
        v1 = v2.checkedIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLayoutDirection -> boolean
        result = android.graphics.drawable.Drawable.setLayoutDirection(v1, v3);
        v1 = result;
        v0 |= v1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v2);
        v1 = result;
        if (v1 == null) goto L_005e;
        v1 = v2.closeIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLayoutDirection -> boolean
        result = android.graphics.drawable.Drawable.setLayoutDirection(v1, v3);
        v1 = result;
        v0 |= v1;
        if (v0 == null) goto L_0068;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v2);
        v1 = 1;
        return v1;
    }

    protected void method_39512() {
        v2 = this;
        v3 = v8;
        // super: android.graphics.drawable.Drawable.onLevelChange -> boolean
        result = android.graphics.drawable.Drawable.onLevelChange(v2, v3);
        v0 = result;
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v2);
        v1 = result;
        if (v1 == null) goto L_002a;
        v1 = v2.chipIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v1, v3);
        v1 = result;
        v0 |= v1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v2);
        v1 = result;
        if (v1 == null) goto L_0044;
        v1 = v2.checkedIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v1, v3);
        v1 = result;
        v0 |= v1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v2);
        v1 = result;
        if (v1 == null) goto L_005e;
        v1 = v2.closeIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v1, v3);
        v1 = result;
        v0 |= v1;
        if (v0 == null) goto L_0068;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v2);
        return v0;
    }

    protected void method_39513() {
        v1 = this;
        v0 = v1.delegate; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (com.google.android.material.chip.ChipDrawable$Delegate) v0;
        if (v0 == null) goto L_001e;
        com.google.android.material.chip.ChipDrawable$Delegate.onChipDrawableSizeChange(v0);
        return;
    }

    protected void method_39514() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIconState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getCloseIconState(v1);
        v0 = result;
        // direct: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void method_39516() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v0;
        // virtual: com.google.android.material.chip.ChipDrawable.getCallback -> android.graphics.drawable.Drawable$Callback
        result = com.google.android.material.chip.ChipDrawable.getCallback(v1);
        v0 = result;
        if (v0 == null) goto L_0022;
        android.graphics.drawable.Drawable$Callback.scheduleDrawable(v0, v1, v3, v4, v5);
        return;
    }

    public void method_39517() {
        v1 = this;
        v2 = v7;
        v0 = v1.alpha; // int
        if (v0 == v2) goto L_001a;
        v1.alpha = v2; // int
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        return;
    }

    public void method_39518() {
        v3 = this;
        v4 = v9;
        v0 = v3.checkable; // boolean
        if (v0 == v4) goto L_004a;
        v3.checkable = v4; // boolean
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v0 = result;
        if (v4 != null) goto L_002e;
        v1 = v3.currentChecked; // boolean
        if (v1 == null) goto L_002e;
        v1 = 0;
        v3.currentChecked = v1; // boolean
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v3);
        v2 = cmpl-float(v0, v1);
        if (v2 == null) goto L_004a;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v3);
        return;
    }

    public void method_39519() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCheckable(v1, v0);
        return;
    }

    public void method_39520() {
        v4 = this;
        v5 = v10;
        v0 = v4.checkedIcon; // android.graphics.drawable.Drawable
        if (v0 == v5) goto L_004c;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v4);
        v1 = result;
        v4.checkedIcon = v5; // android.graphics.drawable.Drawable
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v4);
        v2 = result;
        v3 = v4.checkedIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.unapplyChildDrawable(v4, v3);
        v3 = v4.checkedIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.applyChildDrawable(v4, v3);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v4);
        v3 = cmpl-float(v1, v2);
        if (v3 == null) goto L_004c;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v4);
        return;
    }

    public void method_39521() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v0, v1);
        return;
    }

    public void method_39522() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v1, v0);
        return;
    }

    public void method_39523() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCheckedIcon(v1, v0);
        return;
    }

    public void method_39524() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCheckedIconVisible(v1, v0);
        return;
    }

    public void method_39525() {
        v4 = this;
        v5 = v10;
        v0 = v4.checkedIconVisible; // boolean
        if (v0 == v5) goto L_005c;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v4);
        v0 = result;
        v4.checkedIconVisible = v5; // boolean
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v4);
        v1 = result;
        if (v0 == v1) goto L_002e;
        v2 = 1;
        goto L_0030;
        v2 = 0;
        if (v2 == null) goto L_005c;
        if (v1 == null) goto L_0046;
        v3 = v4.checkedIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.applyChildDrawable(v4, v3);
        goto L_0050;
        v3 = v4.checkedIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.unapplyChildDrawable(v4, v3);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v4);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v4);
        return;
    }

    public void method_39526() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipBackgroundColor; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0022;
        v1.chipBackgroundColor = v2; // android.content.res.ColorStateList
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39527() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipBackgroundColor(v1, v0);
        return;
    }

    public void method_39528() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipCornerRadius; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.chipCornerRadius = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        return;
    }

    public void method_39529() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipCornerRadius(v1, v0);
        return;
    }

    public void method_39530() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipEndPadding; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0024;
        v1.chipEndPadding = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39531() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipEndPadding(v1, v0);
        return;
    }

    public void method_39532() {
        v4 = this;
        v5 = v10;
        // virtual: com.google.android.material.chip.ChipDrawable.getChipIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getChipIcon(v4);
        v0 = result;
        if (v0 == v5) goto L_0072;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v4);
        v1 = result;
        if (v5 == null) goto L_0034;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v5);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v2 = result;
        goto L_0036;
        v2 = 0;
        v4.chipIcon = v2; // android.graphics.drawable.Drawable
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v4);
        v2 = result;
        com.google.android.material.chip.ChipDrawable.unapplyChildDrawable(v4, v0);
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v4);
        v3 = result;
        if (v3 == null) goto L_005e;
        v3 = v4.chipIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.applyChildDrawable(v4, v3);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v4);
        v3 = cmpl-float(v1, v2);
        if (v3 == null) goto L_0072;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v4);
        return;
    }

    public void method_39533() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v0, v1);
        return;
    }

    public void method_39534() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v0, v1);
        return;
    }

    public void method_39535() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipIcon(v1, v0);
        return;
    }

    public void method_39536() {
        v3 = this;
        v4 = v9;
        v0 = v3.chipIconSize; // float
        v0 = cmpl-float(v0, v4);
        if (v0 == null) goto L_003c;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v0 = result;
        v3.chipIconSize = v4; // float
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v3);
        v2 = cmpl-float(v0, v1);
        if (v2 == null) goto L_003c;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v3);
        return;
    }

    public void method_39537() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconSize(v1, v0);
        return;
    }

    public void method_39538() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipIconTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0038;
        v1.chipIconTint = v2; // android.content.res.ColorStateList
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v1.chipIcon; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39539() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconTint(v1, v0);
        return;
    }

    public void method_39540() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipIconVisible(v1, v0);
        return;
    }

    public void method_39541() {
        v4 = this;
        v5 = v10;
        v0 = v4.chipIconVisible; // boolean
        if (v0 == v5) goto L_005c;
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v4);
        v0 = result;
        v4.chipIconVisible = v5; // boolean
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v4);
        v1 = result;
        if (v0 == v1) goto L_002e;
        v2 = 1;
        goto L_0030;
        v2 = 0;
        if (v2 == null) goto L_005c;
        if (v1 == null) goto L_0046;
        v3 = v4.chipIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.applyChildDrawable(v4, v3);
        goto L_0050;
        v3 = v4.chipIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.unapplyChildDrawable(v4, v3);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v4);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v4);
        return;
    }

    public void method_39542() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipMinHeight; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0024;
        v1.chipMinHeight = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39543() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipMinHeight(v1, v0);
        return;
    }

    public void method_39544() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipStartPadding; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0024;
        v1.chipStartPadding = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39545() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipStartPadding(v1, v0);
        return;
    }

    public void method_39546() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipStrokeColor; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0022;
        v1.chipStrokeColor = v2; // android.content.res.ColorStateList
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39547() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipStrokeColor(v1, v0);
        return;
    }

    public void method_39548() {
        v1 = this;
        v2 = v7;
        v0 = v1.chipStrokeWidth; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0028;
        v1.chipStrokeWidth = v2; // float
        v0 = v1.chipPaint; // android.graphics.Paint
        android.graphics.Paint.setStrokeWidth(v0, v2);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        return;
    }

    public void method_39549() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setChipStrokeWidth(v1, v0);
        return;
    }

    public void method_39550() {
        v4 = this;
        v5 = v10;
        // virtual: com.google.android.material.chip.ChipDrawable.getCloseIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.chip.ChipDrawable.getCloseIcon(v4);
        v0 = result;
        if (v0 == v5) goto L_0072;
        // direct: com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth(v4);
        v1 = result;
        if (v5 == null) goto L_0034;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v5);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v2 = result;
        goto L_0036;
        v2 = 0;
        v4.closeIcon = v2; // android.graphics.drawable.Drawable
        // direct: com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateCloseIconWidth(v4);
        v2 = result;
        com.google.android.material.chip.ChipDrawable.unapplyChildDrawable(v4, v0);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v4);
        v3 = result;
        if (v3 == null) goto L_005e;
        v3 = v4.closeIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.applyChildDrawable(v4, v3);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v4);
        v3 = cmpl-float(v1, v2);
        if (v3 == null) goto L_0072;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v4);
        return;
    }

    public void method_39551() {
        v1 = this;
        v2 = v7;
        v0 = v1.closeIconContentDescription; // java.lang.CharSequence
        if (v0 == v2) goto L_002c;
        // static: androidx.core.text.BidiFormatter.getInstance -> androidx.core.text.BidiFormatter
        result = androidx.core.text.BidiFormatter.getInstance();
        v0 = result;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v0, v2);
        v0 = result;
        v1.closeIconContentDescription = v0; // java.lang.CharSequence
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        return;
    }

    public void method_39552() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v0, v1);
        return;
    }

    public void method_39553() {
        v0 = this;
        v1 = v6;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v0, v1);
        return;
    }

    public void method_39554() {
        v1 = this;
        v2 = v7;
        v0 = v1.closeIconEndPadding; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0030;
        v1.closeIconEndPadding = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v1);
        v0 = result;
        if (v0 == null) goto L_0030;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39555() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconEndPadding(v1, v0);
        return;
    }

    public void method_39556() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIcon(v1, v0);
        return;
    }

    public void method_39557() {
        v1 = this;
        v2 = v7;
        v0 = v1.closeIconSize; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0030;
        v1.closeIconSize = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v1);
        v0 = result;
        if (v0 == null) goto L_0030;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39558() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconSize(v1, v0);
        return;
    }

    public void method_39559() {
        v1 = this;
        v2 = v7;
        v0 = v1.closeIconStartPadding; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0030;
        v1.closeIconStartPadding = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v1);
        v0 = result;
        if (v0 == null) goto L_0030;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39560() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconStartPadding(v1, v0);
        return;
    }

    public void method_39561() {
        v1 = this;
        v2 = v7;
        v0 = v1.closeIconStateSet; // int[]
        // static: java.util.Arrays.equals -> boolean
        result = java.util.Arrays.equals(v0, v2);
        v0 = result;
        if (v0 != null) goto L_003a;
        v1.closeIconStateSet = v2; // int[]
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v1);
        v0 = result;
        if (v0 == null) goto L_003a;
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // direct: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_39562() {
        v1 = this;
        v2 = v7;
        v0 = v1.closeIconTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0038;
        v1.closeIconTint = v2; // android.content.res.ColorStateList
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v1.closeIcon; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39563() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconTint(v1, v0);
        return;
    }

    public void method_39564() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setCloseIconVisible(v1, v0);
        return;
    }

    public void method_39565() {
        v4 = this;
        v5 = v10;
        v0 = v4.closeIconVisible; // boolean
        if (v0 == v5) goto L_005c;
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v4);
        v0 = result;
        v4.closeIconVisible = v5; // boolean
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v4);
        v1 = result;
        if (v0 == v1) goto L_002e;
        v2 = 1;
        goto L_0030;
        v2 = 0;
        if (v2 == null) goto L_005c;
        if (v1 == null) goto L_0046;
        v3 = v4.closeIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.applyChildDrawable(v4, v3);
        goto L_0050;
        v3 = v4.closeIcon; // android.graphics.drawable.Drawable
        com.google.android.material.chip.ChipDrawable.unapplyChildDrawable(v4, v3);
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v4);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v4);
        return;
    }

    public void method_39566() {
        v1 = this;
        v2 = v7;
        v0 = v1.colorFilter; // android.graphics.ColorFilter
        if (v0 == v2) goto L_001a;
        v1.colorFilter = v2; // android.graphics.ColorFilter
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        return;
    }

    public void method_39567() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v2); */ java.lang.ref.WeakReference.<init>(v0, v2);
        v1.delegate = v0; // java.lang.ref.WeakReference
        return;
    }

    public void method_39568() {
        v0 = this;
        v1 = v6;
        v0.truncateAt = v1; // android.text.TextUtils$TruncateAt
        return;
    }

    public void method_39569() {
        v0 = this;
        v1 = v6;
        v0.hideMotionSpec = v1; // com.google.android.material.animation.MotionSpec
        return;
    }

    public void method_39570() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setHideMotionSpec(v1, v0);
        return;
    }

    public void method_39571() {
        v3 = this;
        v4 = v9;
        v0 = v3.iconEndPadding; // float
        v0 = cmpl-float(v0, v4);
        if (v0 == null) goto L_003c;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v0 = result;
        v3.iconEndPadding = v4; // float
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v3);
        v2 = cmpl-float(v0, v1);
        if (v2 == null) goto L_003c;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v3);
        return;
    }

    public void method_39572() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setIconEndPadding(v1, v0);
        return;
    }

    public void method_39573() {
        v3 = this;
        v4 = v9;
        v0 = v3.iconStartPadding; // float
        v0 = cmpl-float(v0, v4);
        if (v0 == null) goto L_003c;
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v0 = result;
        v3.iconStartPadding = v4; // float
        // virtual: com.google.android.material.chip.ChipDrawable.calculateChipIconWidth -> float
        result = com.google.android.material.chip.ChipDrawable.calculateChipIconWidth(v3);
        v1 = result;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v3);
        v2 = cmpl-float(v0, v1);
        if (v2 == null) goto L_003c;
        com.google.android.material.chip.ChipDrawable.onSizeChange(v3);
        return;
    }

    public void method_39574() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setIconStartPadding(v1, v0);
        return;
    }

    public void method_39575() {
        v0 = this;
        v1 = v6;
        v0.maxWidth = v1; // int
        return;
    }

    public void method_39576() {
        v1 = this;
        v2 = v7;
        v0 = v1.rippleColor; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0028;
        v1.rippleColor = v2; // android.content.res.ColorStateList
        com.google.android.material.chip.ChipDrawable.updateCompatRippleColor(v1);
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39577() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setRippleColor(v1, v0);
        return;
    }

     void method_39578() {
        v0 = this;
        v1 = v6;
        v0.shouldDrawText = v1; // boolean
        return;
    }

    public void method_39579() {
        v0 = this;
        v1 = v6;
        v0.showMotionSpec = v1; // com.google.android.material.animation.MotionSpec
        return;
    }

    public void method_39580() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setShowMotionSpec(v1, v0);
        return;
    }

    public void method_39582() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_0010;
        v2 = "";
        v0 = v1.rawText; // java.lang.CharSequence
        if (v0 == v2) goto L_0042;
        v1.rawText = v2; // java.lang.CharSequence
        // static: androidx.core.text.BidiFormatter.getInstance -> androidx.core.text.BidiFormatter
        result = androidx.core.text.BidiFormatter.getInstance();
        v0 = result;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v0, v2);
        v0 = result;
        v1.unicodeWrappedText = v0; // java.lang.CharSequence
        v0 = 1;
        v1.textWidthDirty = v0; // boolean
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39583() {
        v3 = this;
        v4 = v9;
        v0 = v3.textAppearance; // com.google.android.material.resources.TextAppearance
        if (v0 == v4) goto L_0044;
        v3.textAppearance = v4; // com.google.android.material.resources.TextAppearance
        if (v4 == null) goto L_0030;
        v0 = v3.context; // android.content.Context
        v1 = v3.textPaint; // android.text.TextPaint
        v2 = v3.fontCallback; // androidx.core.content.res.ResourcesCompat$FontCallback
        com.google.android.material.resources.TextAppearance.updateMeasureState(v4, v0, v1, v2);
        v0 = 1;
        v3.textWidthDirty = v0; // boolean
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v3);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v3, v0);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v3);
        return;
    }

    public void method_39584() {
        v2 = this;
        v3 = v8;
        v0 = new com.google.android.material.resources.TextAppearance();
        v1 = v2.context; // android.content.Context
        v0 = /* new com.google.android.material.resources.TextAppearance(v1, v3); */ com.google.android.material.resources.TextAppearance.<init>(v0, v1, v3);
        com.google.android.material.chip.ChipDrawable.setTextAppearance(v2, v0);
        return;
    }

    public void method_39585() {
        v1 = this;
        v2 = v7;
        v0 = v1.textEndPadding; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0024;
        v1.textEndPadding = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39586() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setTextEndPadding(v1, v0);
        return;
    }

    public void method_39587() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setText(v1, v0);
        return;
    }

    public void method_39588() {
        v1 = this;
        v2 = v7;
        v0 = v1.textStartPadding; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_0024;
        v1.textStartPadding = v2; // float
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        com.google.android.material.chip.ChipDrawable.onSizeChange(v1);
        return;
    }

    public void method_39589() {
        v1 = this;
        v2 = v7;
        v0 = v1.context; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.chip.ChipDrawable.setTextStartPadding(v1, v0);
        return;
    }

    public void method_39590() {
        v1 = this;
        v2 = v7;
        v0 = v1.tint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0022;
        v1.tint = v2; // android.content.res.ColorStateList
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39591() {
        v1 = this;
        v2 = v7;
        v0 = v1.tintMode; // android.graphics.PorterDuff$Mode
        if (v0 == v2) goto L_002a;
        v1.tintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = v1.tint; // android.content.res.ColorStateList
        // static: com.google.android.material.drawable.DrawableUtils.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = com.google.android.material.drawable.DrawableUtils.updateTintFilter(v1, v0, v2);
        v0 = result;
        v1.tintFilter = v0; // android.graphics.PorterDuffColorFilter
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v1);
        return;
    }

    public void method_39592() {
        v1 = this;
        v2 = v7;
        v0 = v1.useCompatRipple; // boolean
        if (v0 == v2) goto L_0028;
        v1.useCompatRipple = v2; // boolean
        com.google.android.material.chip.ChipDrawable.updateCompatRippleColor(v1);
        // virtual: com.google.android.material.chip.ChipDrawable.getState -> int[]
        result = com.google.android.material.chip.ChipDrawable.getState(v1);
        v0 = result;
        // virtual: com.google.android.material.chip.ChipDrawable.onStateChange -> boolean
        result = com.google.android.material.chip.ChipDrawable.onStateChange(v1, v0);
        return;
    }

    public void method_39593() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // super: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v3, v4);
        v0 = result;
        // direct: com.google.android.material.chip.ChipDrawable.showsChipIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsChipIcon(v2);
        v1 = result;
        if (v1 == null) goto L_002e;
        v1 = v2.chipIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v3, v4);
        v1 = result;
        v0 |= v1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCheckedIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCheckedIcon(v2);
        v1 = result;
        if (v1 == null) goto L_0048;
        v1 = v2.checkedIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v3, v4);
        v1 = result;
        v0 |= v1;
        // direct: com.google.android.material.chip.ChipDrawable.showsCloseIcon -> boolean
        result = com.google.android.material.chip.ChipDrawable.showsCloseIcon(v2);
        v1 = result;
        if (v1 == null) goto L_0062;
        v1 = v2.closeIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v3, v4);
        v1 = result;
        v0 |= v1;
        if (v0 == null) goto L_006c;
        com.google.android.material.chip.ChipDrawable.invalidateSelf(v2);
        return v0;
    }

     void method_39594() {
        v1 = this;
        v0 = v1.shouldDrawText; // boolean
        return v0;
    }

    public void method_39599() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: com.google.android.material.chip.ChipDrawable.getCallback -> android.graphics.drawable.Drawable$Callback
        result = com.google.android.material.chip.ChipDrawable.getCallback(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        android.graphics.drawable.Drawable$Callback.unscheduleDrawable(v0, v1, v3);
        return;
    }

}
