package androidx.core.text;

// Decompiled from: Landroidx/core/text/BidiFormatter;
public final class BidiFormatter {

    // --- Static Fields ---
    private static final int DEFAULT_FLAGS;
    static final androidx.core.text.BidiFormatter DEFAULT_LTR_INSTANCE;
    static final androidx.core.text.BidiFormatter DEFAULT_RTL_INSTANCE;
    static final androidx.core.text.TextDirectionHeuristicCompat DEFAULT_TEXT_DIRECTION_HEURISTIC;
    private static final int DIR_LTR;
    private static final int DIR_RTL;
    private static final int DIR_UNKNOWN;
    private static java.lang.String EMPTY_STRING;
    private static final int FLAG_STEREO_RESET;
    private static final char LRE;
    private static final char LRM;
    private static final java.lang.String LRM_STRING;
    private static final char PDF;
    private static final char RLE;
    private static final char RLM;
    private static final java.lang.String RLM_STRING;

    // --- Instance Fields ---
    private final androidx.core.text.TextDirectionHeuristicCompat mDefaultTextDirectionHeuristicCompat;
    private final int mFlags;
    private final boolean mIsRtlContext;

    static {
        v0 = "";
        androidx.core.text.BidiFormatter.EMPTY_STRING = v0; // static java.lang.String
        v0 = androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR; // static androidx.core.text.TextDirectionHeuristicCompat
        androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        v1 = 8206;
        // static: java.lang.Character.toString -> java.lang.String
        result = java.lang.Character.toString(v1);
        v1 = result;
        androidx.core.text.BidiFormatter.LRM_STRING = v1; // static java.lang.String
        v1 = 8207;
        // static: java.lang.Character.toString -> java.lang.String
        result = java.lang.Character.toString(v1);
        v1 = result;
        androidx.core.text.BidiFormatter.RLM_STRING = v1; // static java.lang.String
        v1 = new androidx.core.text.BidiFormatter();
        v2 = 0;
        v3 = 2;
        v1 = /* new androidx.core.text.BidiFormatter(v2, v3, v0); */ androidx.core.text.BidiFormatter.<init>(v1, v2, v3, v0);
        androidx.core.text.BidiFormatter.DEFAULT_LTR_INSTANCE = v1; // static androidx.core.text.BidiFormatter
        v1 = new androidx.core.text.BidiFormatter();
        v2 = 1;
        v1 = /* new androidx.core.text.BidiFormatter(v2, v3, v0); */ androidx.core.text.BidiFormatter.<init>(v1, v2, v3, v0);
        androidx.core.text.BidiFormatter.DEFAULT_RTL_INSTANCE = v1; // static androidx.core.text.BidiFormatter
        return;
    }

     void BidiFormatter(boolean p0, int p1, androidx.core.text.TextDirectionHeuristicCompat p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mIsRtlContext = v1; // boolean
        v0.mFlags = v2; // int
        v0.mDefaultTextDirectionHeuristicCompat = v3; // androidx.core.text.TextDirectionHeuristicCompat
        return;
    }

    private static int getEntryDir(java.lang.CharSequence p0) {
        v2 = p0;
        v0 = new androidx.core.text.BidiFormatter$DirectionalityEstimator();
        v1 = 0;
        v0 = /* new androidx.core.text.BidiFormatter$DirectionalityEstimator(v2, v1); */ androidx.core.text.BidiFormatter$DirectionalityEstimator.<init>(v0, v2, v1);
        // virtual: androidx.core.text.BidiFormatter$DirectionalityEstimator.getEntryDir -> int
        result = androidx.core.text.BidiFormatter$DirectionalityEstimator.getEntryDir(v0);
        v0 = result;
        return v0;
    }

    private static int getExitDir(java.lang.CharSequence p0) {
        v2 = p0;
        v0 = new androidx.core.text.BidiFormatter$DirectionalityEstimator();
        v1 = 0;
        v0 = /* new androidx.core.text.BidiFormatter$DirectionalityEstimator(v2, v1); */ androidx.core.text.BidiFormatter$DirectionalityEstimator.<init>(v0, v2, v1);
        // virtual: androidx.core.text.BidiFormatter$DirectionalityEstimator.getExitDir -> int
        result = androidx.core.text.BidiFormatter$DirectionalityEstimator.getExitDir(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.text.BidiFormatter getInstance() {
        v0 = new androidx.core.text.BidiFormatter$Builder();
        v0 = /* new androidx.core.text.BidiFormatter$Builder(); */ androidx.core.text.BidiFormatter$Builder.<init>(v0);
        // virtual: androidx.core.text.BidiFormatter$Builder.build -> androidx.core.text.BidiFormatter
        result = androidx.core.text.BidiFormatter$Builder.build(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.text.BidiFormatter getInstance(java.util.Locale p0) {
        v1 = p0;
        v0 = new androidx.core.text.BidiFormatter$Builder();
        v0 = /* new androidx.core.text.BidiFormatter$Builder(v1); */ androidx.core.text.BidiFormatter$Builder.<init>(v0, v1);
        // virtual: androidx.core.text.BidiFormatter$Builder.build -> androidx.core.text.BidiFormatter
        result = androidx.core.text.BidiFormatter$Builder.build(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.text.BidiFormatter getInstance(boolean p0) {
        v1 = p0;
        v0 = new androidx.core.text.BidiFormatter$Builder();
        v0 = /* new androidx.core.text.BidiFormatter$Builder(v1); */ androidx.core.text.BidiFormatter$Builder.<init>(v0, v1);
        // virtual: androidx.core.text.BidiFormatter$Builder.build -> androidx.core.text.BidiFormatter
        result = androidx.core.text.BidiFormatter$Builder.build(v0);
        v0 = result;
        return v0;
    }

    static boolean isRtlLocale(java.util.Locale p0) {
        v2 = p0;
        // static: androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale -> int
        result = androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0014;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    private java.lang.String markAfter(java.lang.CharSequence p0, androidx.core.text.TextDirectionHeuristicCompat p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v4);
        v0 = result;
        v1 = 0;
        // interface: androidx.core.text.TextDirectionHeuristicCompat.isRtl -> boolean
        result = androidx.core.text.TextDirectionHeuristicCompat.isRtl(v5, v4, v1, v0);
        v0 = result;
        v1 = v3.mIsRtlContext; // boolean
        if (v1 != null) goto L_003e;
        if (v0 != null) goto L_0038;
        // static: androidx.core.text.BidiFormatter.getExitDir -> int
        result = androidx.core.text.BidiFormatter.getExitDir(v4);
        v1 = result;
        v2 = 1;
        if (v1 != v2) goto L_003e;
        v1 = androidx.core.text.BidiFormatter.LRM_STRING; // static java.lang.String
        return v1;
        v1 = v3.mIsRtlContext; // boolean
        if (v1 == null) goto L_005e;
        if (v0 == null) goto L_0058;
        // static: androidx.core.text.BidiFormatter.getExitDir -> int
        result = androidx.core.text.BidiFormatter.getExitDir(v4);
        v1 = result;
        v2 = -1;
        if (v1 != v2) goto L_005e;
        v1 = androidx.core.text.BidiFormatter.RLM_STRING; // static java.lang.String
        return v1;
        v1 = "";
        return v1;
    }

    private java.lang.String markBefore(java.lang.CharSequence p0, androidx.core.text.TextDirectionHeuristicCompat p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v4);
        v0 = result;
        v1 = 0;
        // interface: androidx.core.text.TextDirectionHeuristicCompat.isRtl -> boolean
        result = androidx.core.text.TextDirectionHeuristicCompat.isRtl(v5, v4, v1, v0);
        v0 = result;
        v1 = v3.mIsRtlContext; // boolean
        if (v1 != null) goto L_003e;
        if (v0 != null) goto L_0038;
        // static: androidx.core.text.BidiFormatter.getEntryDir -> int
        result = androidx.core.text.BidiFormatter.getEntryDir(v4);
        v1 = result;
        v2 = 1;
        if (v1 != v2) goto L_003e;
        v1 = androidx.core.text.BidiFormatter.LRM_STRING; // static java.lang.String
        return v1;
        v1 = v3.mIsRtlContext; // boolean
        if (v1 == null) goto L_005e;
        if (v0 == null) goto L_0058;
        // static: androidx.core.text.BidiFormatter.getEntryDir -> int
        result = androidx.core.text.BidiFormatter.getEntryDir(v4);
        v1 = result;
        v2 = -1;
        if (v1 != v2) goto L_005e;
        v1 = androidx.core.text.BidiFormatter.RLM_STRING; // static java.lang.String
        return v1;
        v1 = "";
        return v1;
    }

    public void BidiFormatter(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v0 = v1.mFlags; // int
        v0 = v0 & 2;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void BidiFormatter(android.content.Context p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mDefaultTextDirectionHeuristicCompat; // androidx.core.text.TextDirectionHeuristicCompat
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v4);
        v1 = result;
        v2 = 0;
        // interface: androidx.core.text.TextDirectionHeuristicCompat.isRtl -> boolean
        result = androidx.core.text.TextDirectionHeuristicCompat.isRtl(v0, v4, v2, v1);
        v0 = result;
        return v0;
    }

    public void BidiFormatter(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.text.BidiFormatter.isRtl -> boolean
        result = androidx.core.text.BidiFormatter.isRtl(v1, v2);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mIsRtlContext; // boolean
        return v0;
    }

    public boolean isSecurityBootstrapOk() {
        v2 = this;
        v3 = v8;
        v0 = v2.mDefaultTextDirectionHeuristicCompat; // androidx.core.text.TextDirectionHeuristicCompat
        v1 = 1;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v2, v3, v0, v1);
        v0 = result;
        return v0;
    }

    public void onCreate() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 1;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v1, v2, v3, v0);
        v0 = result;
        return v0;
    }

    public void runDeferredStartup() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        if (v4 != null) goto L_0018;
        v0 = 0;
        return v0;
        v0 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v4);
        v1 = result;
        // interface: androidx.core.text.TextDirectionHeuristicCompat.isRtl -> boolean
        result = androidx.core.text.TextDirectionHeuristicCompat.isRtl(v5, v4, v0, v1);
        v0 = result;
        v1 = new android.text.SpannableStringBuilder();
        v1 = /* new android.text.SpannableStringBuilder(); */ android.text.SpannableStringBuilder.<init>(v1);
        // virtual: androidx.core.text.BidiFormatter.getStereoReset -> boolean
        result = androidx.core.text.BidiFormatter.getStereoReset(v3);
        v2 = result;
        if (v2 == null) goto L_0060;
        if (v6 == null) goto L_0060;
        if (v0 == null) goto L_004e;
        v2 = androidx.core.text.TextDirectionHeuristicsCompat.RTL; // static androidx.core.text.TextDirectionHeuristicCompat
        goto L_0052;
        v2 = androidx.core.text.TextDirectionHeuristicsCompat.LTR; // static androidx.core.text.TextDirectionHeuristicCompat
        // direct: androidx.core.text.BidiFormatter.markBefore -> java.lang.String
        result = androidx.core.text.BidiFormatter.markBefore(v3, v4, v2);
        v2 = result;
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v2);
        v2 = v3.mIsRtlContext; // boolean
        if (v0 == v2) goto L_008e;
        if (v0 == null) goto L_0072;
        v2 = 8235;
        goto L_0076;
        v2 = 8234;
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v2);
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v4);
        v2 = 8236;
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v2);
        goto L_0094;
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v4);
        if (v6 == null) goto L_00b4;
        if (v0 == null) goto L_00a2;
        v2 = androidx.core.text.TextDirectionHeuristicsCompat.RTL; // static androidx.core.text.TextDirectionHeuristicCompat
        goto L_00a6;
        v2 = androidx.core.text.TextDirectionHeuristicsCompat.LTR; // static androidx.core.text.TextDirectionHeuristicCompat
        // direct: androidx.core.text.BidiFormatter.markAfter -> java.lang.String
        result = androidx.core.text.BidiFormatter.markAfter(v3, v4, v2);
        v2 = result;
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v2);
        return v1;
    }

    public void setSecurityBootstrapOk(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mDefaultTextDirectionHeuristicCompat; // androidx.core.text.TextDirectionHeuristicCompat
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v1, v2, v0, v3);
        v0 = result;
        return v0;
    }

    static {
        v2 = v7;
        v3 = v8;
        v0 = v2.mDefaultTextDirectionHeuristicCompat; // androidx.core.text.TextDirectionHeuristicCompat
        v1 = 1;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.String
        result = androidx.core.text.BidiFormatter.unicodeWrap(v2, v3, v0, v1);
        v0 = result;
        return v0;
    }

    public void BidiFormatter() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 1;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.String
        result = androidx.core.text.BidiFormatter.unicodeWrap(v1, v2, v3, v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        if (v2 != null) goto L_0018;
        v0 = 0;
        return v0;
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.CharSequence
        result = androidx.core.text.BidiFormatter.unicodeWrap(v1, v2, v3, v4);
        v0 = result;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v0);
        v0 = result;
        return v0;
    }

    public void BidiFormatter() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mDefaultTextDirectionHeuristicCompat; // androidx.core.text.TextDirectionHeuristicCompat
        // virtual: androidx.core.text.BidiFormatter.unicodeWrap -> java.lang.String
        result = androidx.core.text.BidiFormatter.unicodeWrap(v1, v2, v0, v3);
        v0 = result;
        return v0;
    }

}
