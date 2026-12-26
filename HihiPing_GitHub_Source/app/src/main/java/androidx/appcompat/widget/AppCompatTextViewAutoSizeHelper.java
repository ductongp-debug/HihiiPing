package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatTextViewAutoSizeHelper;
 class AppCompatTextViewAutoSizeHelper {

    // --- Static Fields ---
    private static final int DEFAULT_AUTO_SIZE_GRANULARITY_IN_PX;
    private static final int DEFAULT_AUTO_SIZE_MAX_TEXT_SIZE_IN_SP;
    private static final int DEFAULT_AUTO_SIZE_MIN_TEXT_SIZE_IN_SP;
    private static java.lang.String TAG;
    private static final android.graphics.RectF TEMP_RECTF;
    static final float UNSET_AUTO_SIZE_UNIFORM_CONFIGURATION_VALUE;
    private static final int VERY_WIDE;
    private static java.util.concurrent.ConcurrentHashMap sTextViewMethodByNameCache;

    // --- Instance Fields ---
    private float mAutoSizeMaxTextSizeInPx;
    private float mAutoSizeMinTextSizeInPx;
    private float mAutoSizeStepGranularityInPx;
    private int[] mAutoSizeTextSizesInPx;
    private int mAutoSizeTextType;
    private final android.content.Context mContext;
    private boolean mHasPresetAutoSizeValues;
    private boolean mNeedsAutoSizeText;
    private android.text.TextPaint mTempTextPaint;
    private final android.widget.TextView mTextView;

    static {
        v0 = "ACTVAutoSizeHelper";
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.TAG = v0; // static java.lang.String
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.TEMP_RECTF = v0; // static android.graphics.RectF
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.sTextViewMethodByNameCache = v0; // static java.util.concurrent.ConcurrentHashMap
        return;
    }

     void AppCompatTextViewAutoSizeHelper(android.widget.TextView p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mAutoSizeTextType = v0; // int
        v2.mNeedsAutoSizeText = v0; // boolean
        v1 = -1.0f; // 0xbf800000
        v2.mAutoSizeStepGranularityInPx = v1; // float
        v2.mAutoSizeMinTextSizeInPx = v1; // float
        v2.mAutoSizeMaxTextSizeInPx = v1; // float
        v1 = new int[v0];
        v2.mAutoSizeTextSizesInPx = v1; // int[]
        v2.mHasPresetAutoSizeValues = v0; // boolean
        v2.mTextView = v3; // android.widget.TextView
        // virtual: android.widget.TextView.getContext -> android.content.Context
        result = android.widget.TextView.getContext(v3);
        v0 = result;
        v2.mContext = v0; // android.content.Context
        return;
    }

    private int[] cleanupAutoSizePresetSizes(int[] p0) {
        v6 = this;
        v7 = p0;
        v0 = v7.length;
        if (v0 != null) goto L_0010;
        return v7;
        java.util.Arrays.sort(v7);
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2 = 0;
        if (v2 >= v0) goto L_0056;
        v3 = v0[v7];
        if (v3 <= 0) goto L_0050;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v4 = result;
        // static: java.util.Collections.binarySearch -> int
        result = java.util.Collections.binarySearch(v1, v4);
        v4 = result;
        if (v4 >= 0) goto L_0050;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v4 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v4);
        v2 = v2 + 1;
        goto L_0022;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v2 = result;
        if (v0 != v2) goto L_0064;
        return v7;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v2 = result;
        v3 = new int[v2];
        v4 = 0;
        if (v4 >= v2) goto L_0094;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v4);
        v5 = result;
        v5 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v5);
        v5 = result;
        v0[v3] = v5;
        v4 = v4 + 1;
        goto L_0072;
        return v3;
    }

    private void clearAutoSizeConfiguration() {
        v2 = this;
        v0 = 0;
        v2.mAutoSizeTextType = v0; // int
        v1 = -1.0f; // 0xbf800000
        v2.mAutoSizeMinTextSizeInPx = v1; // float
        v2.mAutoSizeMaxTextSizeInPx = v1; // float
        v2.mAutoSizeStepGranularityInPx = v1; // float
        v1 = new int[v0];
        v2.mAutoSizeTextSizesInPx = v1; // int[]
        v2.mNeedsAutoSizeText = v0; // boolean
        return;
    }

    private android.text.StaticLayout createStaticLayoutForMeasuring(java.lang.CharSequence p0, android.text.Layout$Alignment p1, int p2, int p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = v5.mTextView; // android.widget.TextView
        v1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR; // static android.text.TextDirectionHeuristic
        v2 = "getTextDirectionHeuristic";
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault -> java.lang.Object
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(v5, v0, v2, v1);
        v0 = result;
        v0 = (android.text.TextDirectionHeuristic) v0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v6);
        v1 = result;
        v2 = v5.mTempTextPaint; // android.text.TextPaint
        v3 = 0;
        // static: android.text.StaticLayout$Builder.obtain -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.obtain(v6, v3, v1, v2, v8);
        v1 = result;
        // virtual: android.text.StaticLayout$Builder.setAlignment -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setAlignment(v1, v7);
        v2 = result;
        v3 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLineSpacingExtra -> float
        result = android.widget.TextView.getLineSpacingExtra(v3);
        v3 = result;
        v4 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLineSpacingMultiplier -> float
        result = android.widget.TextView.getLineSpacingMultiplier(v4);
        v4 = result;
        // virtual: android.text.StaticLayout$Builder.setLineSpacing -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setLineSpacing(v2, v3, v4);
        v2 = result;
        v3 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getIncludeFontPadding -> boolean
        result = android.widget.TextView.getIncludeFontPadding(v3);
        v3 = result;
        // virtual: android.text.StaticLayout$Builder.setIncludePad -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setIncludePad(v2, v3);
        v2 = result;
        v3 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getBreakStrategy -> int
        result = android.widget.TextView.getBreakStrategy(v3);
        v3 = result;
        // virtual: android.text.StaticLayout$Builder.setBreakStrategy -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setBreakStrategy(v2, v3);
        v2 = result;
        v3 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getHyphenationFrequency -> int
        result = android.widget.TextView.getHyphenationFrequency(v3);
        v3 = result;
        // virtual: android.text.StaticLayout$Builder.setHyphenationFrequency -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setHyphenationFrequency(v2, v3);
        v2 = result;
        v3 = -1;
        if (v9 != v3) goto L_00b8;
        v3 = 2147483647;
        goto L_00ba;
        v3 = v9;
        // virtual: android.text.StaticLayout$Builder.setMaxLines -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setMaxLines(v2, v3);
        v2 = result;
        // virtual: android.text.StaticLayout$Builder.setTextDirection -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setTextDirection(v2, v0);
        v2 = result;
        // virtual: android.text.StaticLayout$Builder.build -> android.text.StaticLayout
        result = android.text.StaticLayout$Builder.build(v2);
        v2 = result;
        return v2;
    }

    private android.text.StaticLayout createStaticLayoutForMeasuringPre23(java.lang.CharSequence p0, android.text.Layout$Alignment p1, int p2) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = p2;
        v0 = 1.0f; // 0x3f800000
        v1 = 0;
        v2 = 1;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_004a;
        v3 = v12.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLineSpacingMultiplier -> float
        result = android.widget.TextView.getLineSpacingMultiplier(v3);
        v0 = result;
        v3 = v12.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLineSpacingExtra -> float
        result = android.widget.TextView.getLineSpacingExtra(v3);
        v1 = result;
        v3 = v12.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getIncludeFontPadding -> boolean
        result = android.widget.TextView.getIncludeFontPadding(v3);
        v2 = result;
        goto L_00bc;
        v3 = v12.mTextView; // android.widget.TextView
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v0);
        v4 = result;
        v5 = "getLineSpacingMultiplier";
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault -> java.lang.Object
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(v12, v3, v5, v4);
        v3 = result;
        v3 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v3);
        v0 = result;
        v3 = v12.mTextView; // android.widget.TextView
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v1);
        v4 = result;
        v5 = "getLineSpacingExtra";
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault -> java.lang.Object
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(v12, v3, v5, v4);
        v3 = result;
        v3 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v3);
        v1 = result;
        v3 = v12.mTextView; // android.widget.TextView
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v4 = result;
        v5 = "getIncludeFontPadding";
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault -> java.lang.Object
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(v12, v3, v5, v4);
        v3 = result;
        v3 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v3);
        v2 = result;
        v11 = new android.text.StaticLayout();
        v5 = v12.mTempTextPaint; // android.text.TextPaint
        v3 = v11;
        v4 = v13;
        v6 = v15;
        v7 = v14;
        v8 = v0;
        v9 = v1;
        v10 = v2;
        android.text.StaticLayout.<init>(v3, v4, v5, v6, v7, v8, v9, v10);
        return v11;
    }

    private int findLargestTextSizeWhichFits(android.graphics.RectF p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mAutoSizeTextSizesInPx; // int[]
        v0 = v0.length;
        if (v0 == null) goto L_0056;
        v1 = 0;
        v2 = v1 + 1;
        v3 = v0 + -1;
        if (v2 > v3) goto L_004c;
        v4 = v2 + v3;
        v4 = v4 / 2;
        v5 = v6.mAutoSizeTextSizesInPx; // int[]
        v5 = v0[v5];
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.suggestedSizeFitsInSpace -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.suggestedSizeFitsInSpace(v6, v5, v7);
        v5 = result;
        if (v5 == null) goto L_0044;
        v1 = v2;
        v2 = v4 + 1;
        goto L_001c;
        v3 = v4 + -1;
        v1 = v3;
        goto L_001c;
        v4 = v6.mAutoSizeTextSizesInPx; // int[]
        v4 = v0[v4];
        return v4;
        v1 = new java.lang.IllegalStateException();
        v2 = "No available text sizes to choose from.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    private java.lang.reflect.Method getTextViewMethod(java.lang.String p0) {
        v3 = this;
        v4 = p0;
        v0 = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.sTextViewMethodByNameCache; // static java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v0, v4);
        v0 = result;
        v0 = (java.lang.reflect.Method) v0;
        if (v0 != null) goto L_0046;
        v1 = android.widget.TextView.class;
        v2 = 0;
        v2 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v4, v2);
        v1 = result;
        v0 = v1;
        if (v0 == null) goto L_0046;
        v1 = 1;
        java.lang.reflect.Method.setAccessible(v0, v1);
        v1 = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.sTextViewMethodByNameCache; // static java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.put -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.put(v1, v4, v0);
        return v0;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Failed to retrieve TextView#";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = "() method";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "ACTVAutoSizeHelper";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v1, v0);
        v1 = 0;
        return v1;
    }

    private java.lang.Object invokeAndReturnWithDefault(java.lang.Object p0, java.lang.String p1, java.lang.Object p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = 0;
        v1 = 0;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getTextViewMethod -> java.lang.reflect.Method
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getTextViewMethod(v6, v8);
        v2 = result;
        v3 = 0;
        v3 = new java.lang.Object[v3];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v7, v3);
        v3 = result;
        v0 = v3;
        if (v0 != null) goto L_0088;
        if (v1 == null) goto L_0088;
        v0 = v9;
        goto L_0088;
        v2 = exception;
        goto L_008a;
        v2 = exception;
        v1 = 1;
        v3 = "ACTVAutoSizeHelper";
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Failed to invoke TextView#";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v8);
        v5 = "() method";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v4, v2);
        if (v0 != null) goto L_0088;
        if (v1 == null) goto L_0088;
        goto L_0034;
        return v0;
        if (v0 != null) goto L_0094;
        if (v1 == null) goto L_0094;
        v0 = v9;
        throw v2;
    }

    private void setRawTextSize(float p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v0);
        v0 = result;
        // virtual: android.text.TextPaint.getTextSize -> float
        result = android.text.TextPaint.getTextSize(v0);
        v0 = result;
        v0 = cmpl-float(v6, v0);
        if (v0 == null) goto L_00c6;
        v0 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v0);
        v0 = result;
        android.text.TextPaint.setTextSize(v0, v6);
        v0 = 0;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        if (v1 < v2) goto L_0050;
        v1 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.isInLayout -> boolean
        result = android.widget.TextView.isInLayout(v1);
        v0 = result;
        v1 = v5.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayout -> android.text.Layout
        result = android.widget.TextView.getLayout(v1);
        v1 = result;
        if (v1 == null) goto L_00c6;
        v1 = 0;
        v5.mNeedsAutoSizeText = v1; // boolean
        v2 = "nullLayouts";
        v3 = "nullLayouts";
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getTextViewMethod -> java.lang.reflect.Method
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getTextViewMethod(v5, v3);
        v3 = result;
        if (v3 == null) goto L_008c;
        v4 = v5.mTextView; // android.widget.TextView
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v4, v1);
        goto L_00a2;
        v1 = exception;
        v3 = "ACTVAutoSizeHelper";
        v4 = "Failed to invoke TextView#nullLayouts() method";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v4, v1);
        if (v0 != null) goto L_00b2;
        v1 = v5.mTextView; // android.widget.TextView
        android.widget.TextView.requestLayout(v1);
        goto L_00bc;
        v1 = v5.mTextView; // android.widget.TextView
        android.widget.TextView.forceLayout(v1);
        v1 = v5.mTextView; // android.widget.TextView
        android.widget.TextView.invalidate(v1);
        return;
    }

    private boolean setupAutoSizeText() {
        v7 = this;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText(v7);
        v0 = result;
        if (v0 == null) goto L_009e;
        v0 = v7.mAutoSizeTextType; // int
        v1 = 1;
        if (v0 != v1) goto L_009e;
        v0 = v7.mHasPresetAutoSizeValues; // boolean
        if (v0 == null) goto L_002c;
        v0 = v7.mAutoSizeTextSizesInPx; // int[]
        v0 = v0.length;
        if (v0 != null) goto L_0098;
        v0 = 1;
        v2 = v7.mAutoSizeMinTextSizeInPx; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v2 = (float) v2;
        v3 = v7.mAutoSizeStepGranularityInPx; // float
        v3 += v2;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        v4 = v7.mAutoSizeMaxTextSizeInPx; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v4);
        v4 = result;
        if (v3 > v4) goto L_0066;
        v0 = v0 + 1;
        v3 = v7.mAutoSizeStepGranularityInPx; // float
        v2 += v3;
        goto L_003c;
        v3 = new int[v0];
        v4 = v7.mAutoSizeMinTextSizeInPx; // float
        v5 = 0;
        if (v5 >= v0) goto L_008c;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v4);
        v6 = result;
        v0[v3] = v6;
        v6 = v7.mAutoSizeStepGranularityInPx; // float
        v4 += v6;
        v5 = v5 + 1;
        goto L_0070;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.cleanupAutoSizePresetSizes -> int[]
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.cleanupAutoSizePresetSizes(v7, v3);
        v5 = result;
        v7.mAutoSizeTextSizesInPx = v5; // int[]
        v7.mNeedsAutoSizeText = v1; // boolean
        goto L_00a4;
        v0 = 0;
        v7.mNeedsAutoSizeText = v0; // boolean
        v0 = v7.mNeedsAutoSizeText; // boolean
        return v0;
    }

    private void setupAutoSizeUniformPresetSizes(android.content.res.TypedArray p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.content.res.TypedArray.length -> int
        result = android.content.res.TypedArray.length(v5);
        v0 = result;
        v1 = new int[v0];
        if (v0 <= 0) goto L_0044;
        v2 = 0;
        if (v2 >= v0) goto L_0032;
        v3 = -1;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v5, v2, v3);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.cleanupAutoSizePresetSizes -> int[]
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.cleanupAutoSizePresetSizes(v4, v1);
        v2 = result;
        v4.mAutoSizeTextSizesInPx = v2; // int[]
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeUniformPresetSizesConfiguration -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeUniformPresetSizesConfiguration(v4);
        return;
    }

    private boolean setupAutoSizeUniformPresetSizesConfiguration() {
        v5 = this;
        v0 = v5.mAutoSizeTextSizesInPx; // int[]
        v1 = v0.length;
        v2 = 0;
        v3 = 1;
        if (v1 <= 0) goto L_0016;
        v4 = 1;
        goto L_0018;
        v4 = 0;
        v5.mHasPresetAutoSizeValues = v4; // boolean
        if (v4 == null) goto L_0044;
        v5.mAutoSizeTextType = v3; // int
        v2 = v0[v0];
        v2 = (float) v2;
        v5.mAutoSizeMinTextSizeInPx = v2; // float
        v2 = v1 + -1;
        v0 = v0[v0];
        v0 = (float) v0;
        v5.mAutoSizeMaxTextSizeInPx = v0; // float
        v0 = -1.0f; // 0xbf800000
        v5.mAutoSizeStepGranularityInPx = v0; // float
        return v4;
    }

    private boolean suggestedSizeFitsInSpace(int p0, android.graphics.RectF p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v0 = v9.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getText -> java.lang.CharSequence
        result = android.widget.TextView.getText(v0);
        v0 = result;
        v1 = v9.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getTransformationMethod -> android.text.method.TransformationMethod
        result = android.widget.TextView.getTransformationMethod(v1);
        v1 = result;
        if (v1 == null) goto L_003a;
        v2 = v9.mTextView; // android.widget.TextView
        // interface: android.text.method.TransformationMethod.getTransformation -> java.lang.CharSequence
        result = android.text.method.TransformationMethod.getTransformation(v1, v0, v2);
        v2 = result;
        if (v2 == null) goto L_003a;
        v0 = v2;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        v4 = -1;
        if (v2 < v3) goto L_0056;
        v2 = v9.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMaxLines -> int
        result = android.widget.TextView.getMaxLines(v2);
        v2 = result;
        goto L_0058;
        v2 = -1;
        v3 = v9.mTempTextPaint; // android.text.TextPaint
        if (v3 != null) goto L_0070;
        v3 = new android.text.TextPaint();
        v3 = /* new android.text.TextPaint(); */ android.text.TextPaint.<init>(v3);
        v9.mTempTextPaint = v3; // android.text.TextPaint
        goto L_0076;
        android.text.TextPaint.reset(v3);
        v3 = v9.mTempTextPaint; // android.text.TextPaint
        v5 = v9.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getPaint -> android.text.TextPaint
        result = android.widget.TextView.getPaint(v5);
        v5 = result;
        android.text.TextPaint.set(v3, v5);
        v3 = v9.mTempTextPaint; // android.text.TextPaint
        v5 = (float) v10;
        android.text.TextPaint.setTextSize(v3, v5);
        v3 = v9.mTextView; // android.widget.TextView
        v5 = android.text.Layout$Alignment.ALIGN_NORMAL; // static android.text.Layout$Alignment
        v6 = "getLayoutAlignment";
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault -> java.lang.Object
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(v9, v3, v6, v5);
        v3 = result;
        v3 = (android.text.Layout$Alignment) v0;
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 23;
        if (v5 < v6) goto L_00d4;
        v5 = v11.right; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v5);
        v5 = result;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.createStaticLayoutForMeasuring -> android.text.StaticLayout
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.createStaticLayoutForMeasuring(v9, v0, v3, v5, v2);
        v5 = result;
        goto L_00e8;
        v5 = v11.right; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v5);
        v5 = result;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.createStaticLayoutForMeasuringPre23 -> android.text.StaticLayout
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.createStaticLayoutForMeasuringPre23(v9, v0, v3, v5);
        v5 = result;
        v6 = 0;
        v7 = 1;
        if (v2 == v4) goto L_011e;
        // virtual: android.text.StaticLayout.getLineCount -> int
        result = android.text.StaticLayout.getLineCount(v5);
        v4 = result;
        if (v4 > v2) goto L_011c;
        // virtual: android.text.StaticLayout.getLineCount -> int
        result = android.text.StaticLayout.getLineCount(v5);
        v4 = result;
        v4 -= v7;
        // virtual: android.text.StaticLayout.getLineEnd -> int
        result = android.text.StaticLayout.getLineEnd(v5, v4);
        v4 = result;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v0);
        v8 = result;
        if (v4 == v8) goto L_011e;
        return v6;
        // virtual: android.text.StaticLayout.getHeight -> int
        result = android.text.StaticLayout.getHeight(v5);
        v4 = result;
        v4 = (float) v4;
        v8 = v11.bottom; // float
        v4 = cmpl-float(v4, v8);
        if (v4 <= 0) goto L_0136;
        return v6;
        return v7;
    }

    private boolean supportsAutoSizeText() {
        v1 = this;
        v0 = v1.mTextView; // android.widget.TextView
        v0 = (v0 instanceof androidx.appcompat.widget.AppCompatEditText) ? 1 : 0;
        v0 = v0 ^ 1;
        return v0;
    }

    private void validateAndSetAutoSizeTextTypeUniformConfiguration(float p0, float p1, float p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = "px) is less or equal to (0px)";
        v1 = 0;
        v2 = cmpg-float(v5, v1);
        if (v2 <= 0) goto L_00da;
        v2 = cmpg-float(v6, v5);
        if (v2 <= 0) goto L_0080;
        v1 = cmpg-float(v7, v1);
        if (v1 <= 0) goto L_004a;
        v0 = 1;
        v4.mAutoSizeTextType = v0; // int
        v4.mAutoSizeMinTextSizeInPx = v5; // float
        v4.mAutoSizeMaxTextSizeInPx = v6; // float
        v4.mAutoSizeStepGranularityInPx = v7; // float
        v0 = 0;
        v4.mHasPresetAutoSizeValues = v0; // boolean
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "The auto-size step granularity (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v1, v0);
        throw v1;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Maximum auto-size text size (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        v2 = "px) is less or equal to minimum auto-size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "text size (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = "px)";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Minimum auto-size text size (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v1, v0);
        throw v1;
    }

    static {
        v7 = v11;
        // virtual: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.isAutoSizeEnabled -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.isAutoSizeEnabled(v7);
        v0 = result;
        if (v0 != null) goto L_0012;
        return;
        v0 = v7.mNeedsAutoSizeText; // boolean
        if (v0 == null) goto L_0114;
        v0 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v0);
        v0 = result;
        if (v0 <= 0) goto L_0112;
        v0 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v0);
        v0 = result;
        if (v0 > 0) goto L_003c;
        goto L_0112;
        v0 = v7.mTextView; // android.widget.TextView
        v1 = "getHorizontallyScrolling";
        v2 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v3 = result;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault -> java.lang.Object
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(v7, v0, v1, v3);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        if (v0 == null) goto L_006e;
        v1 = 1.4693679385278594e-39f; // 0x00100000
        goto L_0096;
        v1 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v1);
        v1 = result;
        v3 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getTotalPaddingLeft -> int
        result = android.widget.TextView.getTotalPaddingLeft(v3);
        v3 = result;
        v1 -= v3;
        v3 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getTotalPaddingRight -> int
        result = android.widget.TextView.getTotalPaddingRight(v3);
        v3 = result;
        v1 -= v3;
        v3 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getHeight -> int
        result = android.widget.TextView.getHeight(v3);
        v3 = result;
        v4 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getCompoundPaddingBottom -> int
        result = android.widget.TextView.getCompoundPaddingBottom(v4);
        v4 = result;
        v3 -= v4;
        v4 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getCompoundPaddingTop -> int
        result = android.widget.TextView.getCompoundPaddingTop(v4);
        v4 = result;
        v3 -= v4;
        if (v1 <= 0) goto L_0110;
        if (v3 > 0) goto L_00ca;
        goto L_0110;
        v4 = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.TEMP_RECTF; // static android.graphics.RectF
        synchronized (v4) {
        android.graphics.RectF.setEmpty(v4);
        v5 = (float) v1;
        v4.right = v5; // float
        v5 = (float) v3;
        v4.bottom = v5; // float
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.findLargestTextSizeWhichFits -> int
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.findLargestTextSizeWhichFits(v7, v4);
        v5 = result;
        v5 = (float) v5;
        v6 = v7.mTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v6);
        v6 = result;
        v6 = cmpl-float(v5, v6);
        if (v6 == null) goto L_0106;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setTextSizeInternal(v7, v2, v5);
        } // end synchronized v4
        goto L_0114;
        v2 = exception;
        } // end synchronized v4
        throw v2;
        return;
        return;
        v0 = 1;
        v7.mNeedsAutoSizeText = v0; // boolean
        return;
    }

     void backwardPass(androidx.lifecycle.LifecycleOwner p0) {
        v1 = this;
        v0 = v1.mAutoSizeMaxTextSizeInPx; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        return v0;
    }

     androidx.lifecycle.Lifecycle$State calculateTargetState(androidx.lifecycle.LifecycleObserver p0) {
        v1 = this;
        v0 = v1.mAutoSizeMinTextSizeInPx; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        return v0;
    }

     androidx.lifecycle.Lifecycle$Event downEvent(androidx.lifecycle.Lifecycle$State p0) {
        v1 = this;
        v0 = v1.mAutoSizeStepGranularityInPx; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        return v0;
    }

     void forwardPass(androidx.lifecycle.LifecycleOwner p0) {
        v1 = this;
        v0 = v1.mAutoSizeTextSizesInPx; // int[]
        return v0;
    }

     androidx.lifecycle.Lifecycle$State getCurrentState() {
        v1 = this;
        v0 = v1.mAutoSizeTextType; // int
        return v0;
    }

     void handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event p0) {
        v1 = this;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = v1.mAutoSizeTextType; // int
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

     boolean isSynced() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        v0 = -1.0f; // 0xbf800000
        v1 = -1.0f; // 0xbf800000
        v2 = -1.0f; // 0xbf800000
        v3 = v8.mContext; // android.content.Context
        v4 = androidx.appcompat.R$styleable.AppCompatTextView; // static int[]
        v5 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v3, v9, v4, v10, v5);
        v3 = result;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeTextType; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v4 = result;
        if (v4 == null) goto L_004a;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeTextType; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v4, v5);
        v4 = result;
        v8.mAutoSizeTextType = v4; // int
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeStepGranularity; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v4 = result;
        v6 = -1.0f; // 0xbf800000
        if (v4 == null) goto L_006a;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeStepGranularity; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v3, v4, v6);
        v2 = result;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMinTextSize; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v4 = result;
        if (v4 == null) goto L_0086;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMinTextSize; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v3, v4, v6);
        v0 = result;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMaxTextSize; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v4 = result;
        if (v4 == null) goto L_00a2;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMaxTextSize; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v3, v4, v6);
        v1 = result;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizePresetSizes; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v4);
        v4 = result;
        if (v4 == null) goto L_00de;
        v4 = androidx.appcompat.R$styleable.AppCompatTextView_autoSizePresetSizes; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v4, v5);
        v4 = result;
        if (v4 <= 0) goto L_00de;
        // virtual: android.content.res.TypedArray.getResources -> android.content.res.Resources
        result = android.content.res.TypedArray.getResources(v3);
        v7 = result;
        // virtual: android.content.res.Resources.obtainTypedArray -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainTypedArray(v7, v4);
        v7 = result;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeUniformPresetSizes(v8, v7);
        android.content.res.TypedArray.recycle(v7);
        android.content.res.TypedArray.recycle(v3);
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText(v8);
        v4 = result;
        if (v4 == null) goto L_015a;
        v4 = v8.mAutoSizeTextType; // int
        v5 = 1;
        if (v4 != v5) goto L_015e;
        v4 = v8.mHasPresetAutoSizeValues; // boolean
        if (v4 != null) goto L_0152;
        v4 = v8.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v4 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v4 = result;
        v5 = 2;
        v7 = cmpl-float(v0, v6);
        if (v7 != null) goto L_012c;
        v7 = 12.0f; // 0x41400000
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v5, v7, v4);
        v0 = result;
        v7 = cmpl-float(v1, v6);
        if (v7 != null) goto L_0140;
        v7 = 112.0f; // 0x42e00000
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v5, v7, v4);
        v1 = result;
        v5 = cmpl-float(v2, v6);
        if (v5 != null) goto L_014c;
        v2 = 1.0f; // 0x3f800000
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.validateAndSetAutoSizeTextTypeUniformConfiguration(v8, v0, v1, v2);
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText(v8);
        goto L_015e;
        v8.mAutoSizeTextType = v5; // int
        return;
    }

     void markState(androidx.lifecycle.Lifecycle$State p0) {
        v5 = this;
        v6 = p0;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText(v5);
        v0 = result;
        if (v0 == null) goto L_006a;
        v0 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v1 = (float) v6;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v9, v1, v0);
        v1 = result;
        v2 = (float) v7;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v9, v2, v0);
        v2 = result;
        v3 = (float) v8;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v9, v3, v0);
        v3 = result;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.validateAndSetAutoSizeTextTypeUniformConfiguration(v5, v1, v2, v3);
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText(v5);
        v4 = result;
        if (v4 == null) goto L_006a;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.autoSizeText(v5);
        return;
    }

     androidx.lifecycle.Lifecycle$State min(androidx.lifecycle.Lifecycle$State p0, androidx.lifecycle.Lifecycle$State p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText(v5);
        v0 = result;
        if (v0 == null) goto L_00d4;
        v0 = v6.length;
        if (v0 <= 0) goto L_00bc;
        v1 = new int[v0];
        if (v7 != null) goto L_0030;
        // static: java.util.Arrays.copyOf -> int[]
        result = java.util.Arrays.copyOf(v6, v0);
        v1 = result;
        goto L_006a;
        v2 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v3 = 0;
        if (v3 >= v0) goto L_006a;
        v4 = v0[v6];
        v4 = (float) v4;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v7, v4, v2);
        v4 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v4);
        v4 = result;
        v0[v1] = v4;
        v3 = v3 + 1;
        goto L_0046;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.cleanupAutoSizePresetSizes -> int[]
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.cleanupAutoSizePresetSizes(v5, v1);
        v2 = result;
        v5.mAutoSizeTextSizesInPx = v2; // int[]
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeUniformPresetSizesConfiguration -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeUniformPresetSizesConfiguration(v5);
        v2 = result;
        if (v2 == null) goto L_0084;
        goto L_00c2;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "None of the preset sizes is valid: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // static: java.util.Arrays.toString -> java.lang.String
        result = java.util.Arrays.toString(v6);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v1 = 0;
        v5.mHasPresetAutoSizeValues = v1; // boolean
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText(v5);
        v1 = result;
        if (v1 == null) goto L_00d4;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.autoSizeText(v5);
        return;
    }

     void moveToState(androidx.lifecycle.Lifecycle$State p0) {
        v4 = this;
        v5 = p0;
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.supportsAutoSizeText(v4);
        v0 = result;
        if (v0 == null) goto L_009c;
        switch (v5) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unknown auto-size text type: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v4.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v1 = 12.0f; // 0x41400000
        v2 = 2;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v2, v1, v0);
        v1 = result;
        v3 = 112.0f; // 0x42e00000
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v2, v3, v0);
        v2 = result;
        v3 = 1.0f; // 0x3f800000
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.validateAndSetAutoSizeTextTypeUniformConfiguration(v4, v1, v2, v3);
        // direct: androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText -> boolean
        result = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setupAutoSizeText(v4);
        v3 = result;
        if (v3 == null) goto L_009c;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.autoSizeText(v4);
        goto L_009c;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.clearAutoSizeConfiguration(v4);
        return;
        v0 = v0;
        // op_0x41
        v0 = "str_720896";
    }

     void pushParentState(androidx.lifecycle.Lifecycle$State p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mContext; // android.content.Context
        if (v0 != null) goto L_001e;
        // static: android.content.res.Resources.getSystem -> android.content.res.Resources
        result = android.content.res.Resources.getSystem();
        v0 = result;
        goto L_0028;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v1 = result;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v3, v4, v1);
        v1 = result;
        androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.setRawTextSize(v2, v1);
        return;
    }

}
