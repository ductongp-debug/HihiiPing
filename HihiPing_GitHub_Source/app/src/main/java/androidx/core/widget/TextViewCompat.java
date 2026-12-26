package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/TextViewCompat;
public final class TextViewCompat {

    // --- Static Fields ---
    public static final int AUTO_SIZE_TEXT_TYPE_NONE;
    public static final int AUTO_SIZE_TEXT_TYPE_UNIFORM;
    private static final int LINES;
    private static java.lang.String LOG_TAG;
    private static java.lang.reflect.Field sMaxModeField;
    private static boolean sMaxModeFieldFetched;
    private static java.lang.reflect.Field sMaximumField;
    private static boolean sMaximumFieldFetched;
    private static java.lang.reflect.Field sMinModeField;
    private static boolean sMinModeFieldFetched;
    private static java.lang.reflect.Field sMinimumField;
    private static boolean sMinimumFieldFetched;

    static {
        v0 = "TextViewCompat";
        androidx.core.widget.TextViewCompat.LOG_TAG = v0; // static java.lang.String
        return;
    }

    private void TextViewCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getAutoSizeMaxTextSize(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getAutoSizeMaxTextSize -> int
        result = android.widget.TextView.getAutoSizeMaxTextSize(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        // interface: androidx.core.widget.AutoSizeableTextView.getAutoSizeMaxTextSize -> int
        result = androidx.core.widget.AutoSizeableTextView.getAutoSizeMaxTextSize(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public static int getAutoSizeMinTextSize(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getAutoSizeMinTextSize -> int
        result = android.widget.TextView.getAutoSizeMinTextSize(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        // interface: androidx.core.widget.AutoSizeableTextView.getAutoSizeMinTextSize -> int
        result = androidx.core.widget.AutoSizeableTextView.getAutoSizeMinTextSize(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public static int getAutoSizeStepGranularity(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getAutoSizeStepGranularity -> int
        result = android.widget.TextView.getAutoSizeStepGranularity(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        // interface: androidx.core.widget.AutoSizeableTextView.getAutoSizeStepGranularity -> int
        result = androidx.core.widget.AutoSizeableTextView.getAutoSizeStepGranularity(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public static int[] getAutoSizeTextAvailableSizes(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getAutoSizeTextAvailableSizes -> int[]
        result = android.widget.TextView.getAutoSizeTextAvailableSizes(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        // interface: androidx.core.widget.AutoSizeableTextView.getAutoSizeTextAvailableSizes -> int[]
        result = androidx.core.widget.AutoSizeableTextView.getAutoSizeTextAvailableSizes(v0);
        v0 = result;
        return v0;
        v0 = 0;
        v0 = new int[v0];
        return v0;
    }

    public static int getAutoSizeTextType(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getAutoSizeTextType -> int
        result = android.widget.TextView.getAutoSizeTextType(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        // interface: androidx.core.widget.AutoSizeableTextView.getAutoSizeTextType -> int
        result = androidx.core.widget.AutoSizeableTextView.getAutoSizeTextType(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.graphics.drawable.Drawable[] getCompoundDrawablesRelative(android.widget.TextView p0) {
        v6 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getCompoundDrawablesRelative -> android.graphics.drawable.Drawable[]
        result = android.widget.TextView.getCompoundDrawablesRelative(v6);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_005c;
        // virtual: android.widget.TextView.getLayoutDirection -> int
        result = android.widget.TextView.getLayoutDirection(v6);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 != v1) goto L_0038;
        goto L_003a;
        v1 = 0;
        v0 = v1;
        // virtual: android.widget.TextView.getCompoundDrawables -> android.graphics.drawable.Drawable[]
        result = android.widget.TextView.getCompoundDrawables(v6);
        v1 = result;
        if (v0 == null) goto L_005a;
        v3 = 2;
        v4 = v0[v1];
        v5 = v0[v1];
        v0[v1] = v4;
        v0[v1] = v5;
        return v1;
        // virtual: android.widget.TextView.getCompoundDrawables -> android.graphics.drawable.Drawable[]
        result = android.widget.TextView.getCompoundDrawables(v6);
        v0 = result;
        return v0;
    }

    public static int getFirstBaselineToTopHeight(android.widget.TextView p0) {
        v2 = p0;
        // virtual: android.widget.TextView.getPaddingTop -> int
        result = android.widget.TextView.getPaddingTop(v2);
        v0 = result;
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v2);
        v1 = result;
        // virtual: android.text.TextPaint.getFontMetricsInt -> android.graphics.Paint$FontMetricsInt
        result = android.text.TextPaint.getFontMetricsInt(v1);
        v1 = result;
        v1 = v1.top; // int
        v0 -= v1;
        return v0;
    }

    public static int getLastBaselineToBottomHeight(android.widget.TextView p0) {
        v2 = p0;
        // virtual: android.widget.TextView.getPaddingBottom -> int
        result = android.widget.TextView.getPaddingBottom(v2);
        v0 = result;
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v2);
        v1 = result;
        // virtual: android.text.TextPaint.getFontMetricsInt -> android.graphics.Paint$FontMetricsInt
        result = android.text.TextPaint.getFontMetricsInt(v1);
        v1 = result;
        v1 = v1.bottom; // int
        v0 += v1;
        return v0;
    }

    public static int getMaxLines(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getMaxLines -> int
        result = android.widget.TextView.getMaxLines(v2);
        v0 = result;
        return v0;
        v0 = androidx.core.widget.TextViewCompat.sMaxModeFieldFetched; // static boolean
        v1 = 1;
        if (v0 != null) goto L_003a;
        v0 = "mMaxMode";
        // static: androidx.core.widget.TextViewCompat.retrieveField -> java.lang.reflect.Field
        result = androidx.core.widget.TextViewCompat.retrieveField(v0);
        v0 = result;
        androidx.core.widget.TextViewCompat.sMaxModeField = v0; // static java.lang.reflect.Field
        androidx.core.widget.TextViewCompat.sMaxModeFieldFetched = v1; // static boolean
        v0 = androidx.core.widget.TextViewCompat.sMaxModeField; // static java.lang.reflect.Field
        if (v0 == null) goto L_007e;
        // static: androidx.core.widget.TextViewCompat.retrieveIntFromField -> int
        result = androidx.core.widget.TextViewCompat.retrieveIntFromField(v0, v2);
        v0 = result;
        if (v0 != v1) goto L_007e;
        v0 = androidx.core.widget.TextViewCompat.sMaximumFieldFetched; // static boolean
        if (v0 != null) goto L_006c;
        v0 = "mMaximum";
        // static: androidx.core.widget.TextViewCompat.retrieveField -> java.lang.reflect.Field
        result = androidx.core.widget.TextViewCompat.retrieveField(v0);
        v0 = result;
        androidx.core.widget.TextViewCompat.sMaximumField = v0; // static java.lang.reflect.Field
        androidx.core.widget.TextViewCompat.sMaximumFieldFetched = v1; // static boolean
        v0 = androidx.core.widget.TextViewCompat.sMaximumField; // static java.lang.reflect.Field
        if (v0 == null) goto L_007e;
        // static: androidx.core.widget.TextViewCompat.retrieveIntFromField -> int
        result = androidx.core.widget.TextViewCompat.retrieveIntFromField(v0, v2);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public static int getMinLines(android.widget.TextView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.TextView.getMinLines -> int
        result = android.widget.TextView.getMinLines(v2);
        v0 = result;
        return v0;
        v0 = androidx.core.widget.TextViewCompat.sMinModeFieldFetched; // static boolean
        v1 = 1;
        if (v0 != null) goto L_003a;
        v0 = "mMinMode";
        // static: androidx.core.widget.TextViewCompat.retrieveField -> java.lang.reflect.Field
        result = androidx.core.widget.TextViewCompat.retrieveField(v0);
        v0 = result;
        androidx.core.widget.TextViewCompat.sMinModeField = v0; // static java.lang.reflect.Field
        androidx.core.widget.TextViewCompat.sMinModeFieldFetched = v1; // static boolean
        v0 = androidx.core.widget.TextViewCompat.sMinModeField; // static java.lang.reflect.Field
        if (v0 == null) goto L_007e;
        // static: androidx.core.widget.TextViewCompat.retrieveIntFromField -> int
        result = androidx.core.widget.TextViewCompat.retrieveIntFromField(v0, v2);
        v0 = result;
        if (v0 != v1) goto L_007e;
        v0 = androidx.core.widget.TextViewCompat.sMinimumFieldFetched; // static boolean
        if (v0 != null) goto L_006c;
        v0 = "mMinimum";
        // static: androidx.core.widget.TextViewCompat.retrieveField -> java.lang.reflect.Field
        result = androidx.core.widget.TextViewCompat.retrieveField(v0);
        v0 = result;
        androidx.core.widget.TextViewCompat.sMinimumField = v0; // static java.lang.reflect.Field
        androidx.core.widget.TextViewCompat.sMinimumFieldFetched = v1; // static boolean
        v0 = androidx.core.widget.TextViewCompat.sMinimumField; // static java.lang.reflect.Field
        if (v0 == null) goto L_007e;
        // static: androidx.core.widget.TextViewCompat.retrieveIntFromField -> int
        result = androidx.core.widget.TextViewCompat.retrieveIntFromField(v0, v2);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    private static int getTextDirection(android.text.TextDirectionHeuristic p0) {
        v2 = p0;
        v0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL; // static android.text.TextDirectionHeuristic
        v1 = 1;
        if (v2 != v0) goto L_0010;
        return v1;
        v0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_001a;
        return v1;
        v0 = android.text.TextDirectionHeuristics.ANYRTL_LTR; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_0026;
        v0 = 2;
        return v0;
        v0 = android.text.TextDirectionHeuristics.LTR; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_0032;
        v0 = 3;
        return v0;
        v0 = android.text.TextDirectionHeuristics.RTL; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_003e;
        v0 = 4;
        return v0;
        v0 = android.text.TextDirectionHeuristics.LOCALE; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_004a;
        v0 = 5;
        return v0;
        v0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_0056;
        v0 = 6;
        return v0;
        v0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL; // static android.text.TextDirectionHeuristic
        if (v2 != v0) goto L_0062;
        v0 = 7;
        return v0;
        return v1;
    }

    private static android.text.TextDirectionHeuristic getTextDirectionHeuristic(android.widget.TextView p0) {
        v5 = p0;
        // virtual: android.widget.TextView.getTransformationMethod -> android.text.method.TransformationMethod
        result = android.widget.TextView.getTransformationMethod(v5);
        v0 = result;
        v0 = (v0 instanceof android.text.method.PasswordTransformationMethod) ? 1 : 0;
        if (v0 == null) goto L_001a;
        v0 = android.text.TextDirectionHeuristics.LTR; // static android.text.TextDirectionHeuristic
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        v2 = 0;
        v3 = 1;
        if (v0 < v1) goto L_0082;
        // virtual: android.widget.TextView.getInputType -> int
        result = android.widget.TextView.getInputType(v5);
        v0 = result;
        v0 = v0 & 15;
        v1 = 3;
        if (v0 != v1) goto L_0082;
        // virtual: android.widget.TextView.getTextLocale -> java.util.Locale
        result = android.widget.TextView.getTextLocale(v5);
        v0 = result;
        // static: android.icu.text.DecimalFormatSymbols.getInstance -> android.icu.text.DecimalFormatSymbols
        result = android.icu.text.DecimalFormatSymbols.getInstance(v0);
        v0 = result;
        // virtual: android.icu.text.DecimalFormatSymbols.getDigitStrings -> java.lang.String[]
        result = android.icu.text.DecimalFormatSymbols.getDigitStrings(v0);
        v1 = result;
        v1 = v0[v1];
        // virtual: java.lang.String.codePointAt -> int
        result = java.lang.String.codePointAt(v1, v2);
        v2 = result;
        // static: java.lang.Character.getDirectionality -> byte
        result = java.lang.Character.getDirectionality(v2);
        v4 = result;
        if (v4 == v3) goto L_007c;
        v3 = 2;
        if (v4 != v3) goto L_0076;
        goto L_007c;
        v3 = android.text.TextDirectionHeuristics.LTR; // static android.text.TextDirectionHeuristic
        return v3;
        v3 = android.text.TextDirectionHeuristics.RTL; // static android.text.TextDirectionHeuristic
        return v3;
        // virtual: android.widget.TextView.getLayoutDirection -> int
        result = android.widget.TextView.getLayoutDirection(v5);
        v0 = result;
        if (v0 != v3) goto L_0090;
        v2 = 1;
        v0 = v2;
        // virtual: android.widget.TextView.getTextDirection -> int
        result = android.widget.TextView.getTextDirection(v5);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        if (v0 == null) goto L_00ce;
        v1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL; // static android.text.TextDirectionHeuristic
        goto L_00d2;
        v1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL; // static android.text.TextDirectionHeuristic
        return v1;
        v1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR; // static android.text.TextDirectionHeuristic
        return v1;
        v1 = android.text.TextDirectionHeuristics.LOCALE; // static android.text.TextDirectionHeuristic
        return v1;
        v1 = android.text.TextDirectionHeuristics.RTL; // static android.text.TextDirectionHeuristic
        return v1;
        v1 = android.text.TextDirectionHeuristics.LTR; // static android.text.TextDirectionHeuristic
        return v1;
        v1 = android.text.TextDirectionHeuristics.ANYRTL_LTR; // static android.text.TextDirectionHeuristic
        return v1;
        v1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR; // static android.text.TextDirectionHeuristic
        return v1;
        v0 = v0;
        v0 = 1310720L;
        return v0;
        return;
        v0 = result;
        v0 = v0;
    }

    public static androidx.core.text.PrecomputedTextCompat$Params getTextMetricsParams(android.widget.TextView p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0024;
        v0 = new androidx.core.text.PrecomputedTextCompat$Params();
        // virtual: android.widget.TextView.getTextMetricsParams -> android.text.PrecomputedText$Params
        result = android.widget.TextView.getTextMetricsParams(v3);
        v1 = result;
        v0 = /* new androidx.core.text.PrecomputedTextCompat$Params(v1); */ androidx.core.text.PrecomputedTextCompat$Params.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.text.PrecomputedTextCompat$Params$Builder();
        v1 = new android.text.TextPaint();
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v3);
        v2 = result;
        v1 = /* new android.text.TextPaint(v2); */ android.text.TextPaint.<init>(v1, v2);
        v0 = /* new androidx.core.text.PrecomputedTextCompat$Params$Builder(v1); */ androidx.core.text.PrecomputedTextCompat$Params$Builder.<init>(v0, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 23;
        if (v1 < v2) goto L_0068;
        // virtual: android.widget.TextView.getBreakStrategy -> int
        result = android.widget.TextView.getBreakStrategy(v3);
        v1 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params$Builder.setBreakStrategy -> androidx.core.text.PrecomputedTextCompat$Params$Builder
        result = androidx.core.text.PrecomputedTextCompat$Params$Builder.setBreakStrategy(v0, v1);
        // virtual: android.widget.TextView.getHyphenationFrequency -> int
        result = android.widget.TextView.getHyphenationFrequency(v3);
        v1 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params$Builder.setHyphenationFrequency -> androidx.core.text.PrecomputedTextCompat$Params$Builder
        result = androidx.core.text.PrecomputedTextCompat$Params$Builder.setHyphenationFrequency(v0, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        if (v1 < v2) goto L_0082;
        // static: androidx.core.widget.TextViewCompat.getTextDirectionHeuristic -> android.text.TextDirectionHeuristic
        result = androidx.core.widget.TextViewCompat.getTextDirectionHeuristic(v3);
        v1 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params$Builder.setTextDirection -> androidx.core.text.PrecomputedTextCompat$Params$Builder
        result = androidx.core.text.PrecomputedTextCompat$Params$Builder.setTextDirection(v0, v1);
        // virtual: androidx.core.text.PrecomputedTextCompat$Params$Builder.build -> androidx.core.text.PrecomputedTextCompat$Params
        result = androidx.core.text.PrecomputedTextCompat$Params$Builder.build(v0);
        v1 = result;
        return v1;
    }

    private static java.lang.reflect.Field retrieveField(java.lang.String p0) {
        v4 = p0;
        v0 = 0;
        v1 = android.widget.TextView.class;
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v1, v4);
        v1 = result;
        v0 = v1;
        v1 = 1;
        java.lang.reflect.Field.setAccessible(v0, v1);
        goto L_005c;
        v1 = exception;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Could not retrieve ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v3 = " field.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v3 = "TextViewCompat";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v2);
        return v0;
    }

    private static int retrieveIntFromField(java.lang.reflect.Field p0, android.widget.TextView p1) {
        v3 = p0;
        v4 = p1;
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v3, v4);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Could not retrieve value of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.reflect.Field.getName -> java.lang.String
        result = java.lang.reflect.Field.getName(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " field.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "TextViewCompat";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v2, v1);
        v0 = -1;
        return v0;
    }

    public static void setAutoSizeTextTypeUniformWithConfiguration(android.widget.TextView p0, int p1, int p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_0028;
        android.widget.TextView.setAutoSizeTextTypeUniformWithConfiguration(v2, v3, v4, v5, v6);
        goto L_003c;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        androidx.core.widget.AutoSizeableTextView.setAutoSizeTextTypeUniformWithConfiguration(v0, v3, v4, v5, v6);
        return;
    }

    public static void setAutoSizeTextTypeUniformWithPresetSizes(android.widget.TextView p0, int[] p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_0020;
        android.widget.TextView.setAutoSizeTextTypeUniformWithPresetSizes(v2, v3, v4);
        goto L_0034;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0034;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        androidx.core.widget.AutoSizeableTextView.setAutoSizeTextTypeUniformWithPresetSizes(v0, v3, v4);
        return;
    }

    public static void setAutoSizeTextTypeWithDefaults(android.widget.TextView p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_001c;
        android.widget.TextView.setAutoSizeTextTypeWithDefaults(v2, v3);
        goto L_0030;
        v0 = (v2 instanceof androidx.core.widget.AutoSizeableTextView) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v2;
        v0 = (androidx.core.widget.AutoSizeableTextView) v0;
        androidx.core.widget.AutoSizeableTextView.setAutoSizeTextTypeWithDefaults(v0, v3);
        return;
    }

    public static void setCompoundDrawablesRelative(android.widget.TextView p0, android.graphics.drawable.Drawable p1, android.graphics.drawable.Drawable p2, android.graphics.drawable.Drawable p3, android.graphics.drawable.Drawable p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0028;
        android.widget.TextView.setCompoundDrawablesRelative(v3, v4, v5, v6, v7);
        goto L_006a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0064;
        // virtual: android.widget.TextView.getLayoutDirection -> int
        result = android.widget.TextView.getLayoutDirection(v3);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0044;
        goto L_0046;
        v1 = 0;
        v0 = v1;
        if (v0 == null) goto L_0050;
        v1 = v6;
        goto L_0052;
        v1 = v4;
        if (v0 == null) goto L_005a;
        v2 = v4;
        goto L_005c;
        v2 = v6;
        android.widget.TextView.setCompoundDrawables(v3, v1, v5, v2, v7);
        goto L_006a;
        android.widget.TextView.setCompoundDrawables(v3, v4, v5, v6, v7);
        return;
    }

    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(android.widget.TextView p0, int p1, int p2, int p3, int p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0028;
        android.widget.TextView.setCompoundDrawablesRelativeWithIntrinsicBounds(v3, v4, v5, v6, v7);
        goto L_006a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0064;
        // virtual: android.widget.TextView.getLayoutDirection -> int
        result = android.widget.TextView.getLayoutDirection(v3);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0044;
        goto L_0046;
        v1 = 0;
        v0 = v1;
        if (v0 == null) goto L_0050;
        v1 = v6;
        goto L_0052;
        v1 = v4;
        if (v0 == null) goto L_005a;
        v2 = v4;
        goto L_005c;
        v2 = v6;
        android.widget.TextView.setCompoundDrawablesWithIntrinsicBounds(v3, v1, v5, v2, v7);
        goto L_006a;
        android.widget.TextView.setCompoundDrawablesWithIntrinsicBounds(v3, v4, v5, v6, v7);
        return;
    }

    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(android.widget.TextView p0, android.graphics.drawable.Drawable p1, android.graphics.drawable.Drawable p2, android.graphics.drawable.Drawable p3, android.graphics.drawable.Drawable p4) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0028;
        android.widget.TextView.setCompoundDrawablesRelativeWithIntrinsicBounds(v3, v4, v5, v6, v7);
        goto L_006a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0064;
        // virtual: android.widget.TextView.getLayoutDirection -> int
        result = android.widget.TextView.getLayoutDirection(v3);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0044;
        goto L_0046;
        v1 = 0;
        v0 = v1;
        if (v0 == null) goto L_0050;
        v1 = v6;
        goto L_0052;
        v1 = v4;
        if (v0 == null) goto L_005a;
        v2 = v4;
        goto L_005c;
        v2 = v6;
        android.widget.TextView.setCompoundDrawablesWithIntrinsicBounds(v3, v1, v5, v2, v7);
        goto L_006a;
        android.widget.TextView.setCompoundDrawablesWithIntrinsicBounds(v3, v4, v5, v6, v7);
        return;
    }

    public static void setCustomSelectionActionModeCallback(android.widget.TextView p0, android.view.ActionMode$Callback p1) {
        v1 = p0;
        v2 = p1;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.TextView.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

    public static void setFirstBaselineToTopHeight(android.widget.TextView p0, int p1) {
        v6 = p0;
        v7 = p1;
        // static: androidx.core.util.Preconditions.checkArgumentNonnegative -> int
        result = androidx.core.util.Preconditions.checkArgumentNonnegative(v7);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0022;
        android.widget.TextView.setFirstBaselineToTopHeight(v6, v7);
        return;
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v6);
        v0 = result;
        // virtual: android.text.TextPaint.getFontMetricsInt -> android.graphics.Paint$FontMetricsInt
        result = android.text.TextPaint.getFontMetricsInt(v0);
        v0 = result;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_0052;
        // virtual: android.widget.TextView.getIncludeFontPadding -> boolean
        result = android.widget.TextView.getIncludeFontPadding(v6);
        v1 = result;
        if (v1 == null) goto L_004c;
        goto L_0052;
        v1 = v0.ascent; // int
        goto L_0056;
        v1 = v0.top; // int
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v2 = result;
        if (v7 <= v2) goto L_0086;
        v2 = -v1;
        v2 = v7 - v2;
        // virtual: android.widget.TextView.getPaddingLeft -> int
        result = android.widget.TextView.getPaddingLeft(v6);
        v3 = result;
        // virtual: android.widget.TextView.getPaddingRight -> int
        result = android.widget.TextView.getPaddingRight(v6);
        v4 = result;
        // virtual: android.widget.TextView.getPaddingBottom -> int
        result = android.widget.TextView.getPaddingBottom(v6);
        v5 = result;
        android.widget.TextView.setPadding(v6, v3, v2, v4, v5);
        return;
    }

    public static void setLastBaselineToBottomHeight(android.widget.TextView p0, int p1) {
        v6 = p0;
        v7 = p1;
        // static: androidx.core.util.Preconditions.checkArgumentNonnegative -> int
        result = androidx.core.util.Preconditions.checkArgumentNonnegative(v7);
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v6);
        v0 = result;
        // virtual: android.text.TextPaint.getFontMetricsInt -> android.graphics.Paint$FontMetricsInt
        result = android.text.TextPaint.getFontMetricsInt(v0);
        v0 = result;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_003e;
        // virtual: android.widget.TextView.getIncludeFontPadding -> boolean
        result = android.widget.TextView.getIncludeFontPadding(v6);
        v1 = result;
        if (v1 == null) goto L_0038;
        goto L_003e;
        v1 = v0.descent; // int
        goto L_0042;
        v1 = v0.bottom; // int
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v2 = result;
        if (v7 <= v2) goto L_0070;
        v2 = v7 - v1;
        // virtual: android.widget.TextView.getPaddingLeft -> int
        result = android.widget.TextView.getPaddingLeft(v6);
        v3 = result;
        // virtual: android.widget.TextView.getPaddingTop -> int
        result = android.widget.TextView.getPaddingTop(v6);
        v4 = result;
        // virtual: android.widget.TextView.getPaddingRight -> int
        result = android.widget.TextView.getPaddingRight(v6);
        v5 = result;
        android.widget.TextView.setPadding(v6, v3, v4, v5, v2);
        return;
    }

    public static void setLineHeight(android.widget.TextView p0, int p1) {
        v3 = p0;
        v4 = p1;
        // static: androidx.core.util.Preconditions.checkArgumentNonnegative -> int
        result = androidx.core.util.Preconditions.checkArgumentNonnegative(v4);
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v3);
        v0 = result;
        v1 = 0;
        // virtual: android.text.TextPaint.getFontMetricsInt -> int
        result = android.text.TextPaint.getFontMetricsInt(v0, v1);
        v0 = result;
        if (v4 == v0) goto L_0034;
        v1 = v4 - v0;
        v1 = (float) v1;
        v2 = 1.0f; // 0x3f800000
        android.widget.TextView.setLineSpacing(v3, v1, v2);
        return;
    }

    public static void setPrecomputedText(android.widget.TextView p0, androidx.core.text.PrecomputedTextCompat p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0024;
        // virtual: androidx.core.text.PrecomputedTextCompat.getPrecomputedText -> android.text.PrecomputedText
        result = androidx.core.text.PrecomputedTextCompat.getPrecomputedText(v4);
        v0 = result;
        android.widget.TextView.setText(v3, v0);
        goto L_0046;
        // static: androidx.core.widget.TextViewCompat.getTextMetricsParams -> androidx.core.text.PrecomputedTextCompat$Params
        result = androidx.core.widget.TextViewCompat.getTextMetricsParams(v3);
        v0 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat.getParams -> androidx.core.text.PrecomputedTextCompat$Params
        result = androidx.core.text.PrecomputedTextCompat.getParams(v4);
        v1 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.equals -> boolean
        result = androidx.core.text.PrecomputedTextCompat$Params.equals(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0048;
        android.widget.TextView.setText(v3, v4);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "Given text can not be applied to TextView.";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public static void setTextAppearance(android.widget.TextView p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001c;
        android.widget.TextView.setTextAppearance(v2, v3);
        goto L_002a;
        // virtual: android.widget.TextView.getContext -> android.content.Context
        result = android.widget.TextView.getContext(v2);
        v0 = result;
        android.widget.TextView.setTextAppearance(v2, v0, v3);
        return;
    }

    public static void setTextMetricsParams(android.widget.TextView p0, androidx.core.text.PrecomputedTextCompat$Params p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_002a;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextDirection -> android.text.TextDirectionHeuristic
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextDirection(v4);
        v0 = result;
        // static: androidx.core.widget.TextViewCompat.getTextDirection -> int
        result = androidx.core.widget.TextViewCompat.getTextDirection(v0);
        v0 = result;
        android.widget.TextView.setTextDirection(v3, v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 >= v1) goto L_0088;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextPaint -> android.text.TextPaint
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextPaint(v4);
        v0 = result;
        // virtual: android.text.TextPaint.getTextScaleX -> float
        result = android.text.TextPaint.getTextScaleX(v0);
        v0 = result;
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v3);
        v1 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextPaint -> android.text.TextPaint
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextPaint(v4);
        v2 = result;
        android.text.TextPaint.set(v1, v2);
        // virtual: android.widget.TextView.getTextScaleX -> float
        result = android.widget.TextView.getTextScaleX(v3);
        v1 = result;
        v1 = cmpl-float(v0, v1);
        if (v1 != null) goto L_0080;
        v1 = 2.0f; // 0x40000000
        v1 = v0 / v1;
        v2 = 1.0f; // 0x3f800000
        v1 += v2;
        android.widget.TextView.setTextScaleX(v3, v1);
        android.widget.TextView.setTextScaleX(v3, v0);
        goto L_00ba;
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v3);
        v0 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextPaint -> android.text.TextPaint
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextPaint(v4);
        v1 = result;
        android.text.TextPaint.set(v0, v1);
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getBreakStrategy -> int
        result = androidx.core.text.PrecomputedTextCompat$Params.getBreakStrategy(v4);
        v0 = result;
        android.widget.TextView.setBreakStrategy(v3, v0);
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getHyphenationFrequency -> int
        result = androidx.core.text.PrecomputedTextCompat$Params.getHyphenationFrequency(v4);
        v0 = result;
        android.widget.TextView.setHyphenationFrequency(v3, v0);
        return;
    }

    public static android.view.ActionMode$Callback wrapCustomSelectionActionModeCallback(android.widget.TextView p0, android.view.ActionMode$Callback p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0036;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 > v1) goto L_0036;
        v0 = (v3 instanceof androidx.core.widget.TextViewCompat$OreoCallback) ? 1 : 0;
        if (v0 == null) goto L_002a;
        goto L_0036;
        v0 = new androidx.core.widget.TextViewCompat$OreoCallback();
        v0 = /* new androidx.core.widget.TextViewCompat$OreoCallback(v3, v2); */ androidx.core.widget.TextViewCompat$OreoCallback.<init>(v0, v3, v2);
        return v0;
        return v3;
    }

}
