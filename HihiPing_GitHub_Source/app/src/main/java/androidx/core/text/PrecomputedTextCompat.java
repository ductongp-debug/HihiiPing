package androidx.core.text;

// Decompiled from: Landroidx/core/text/PrecomputedTextCompat;
public class PrecomputedTextCompat implements android.text.Spannable {

    // --- Static Fields ---
    private static final char LINE_FEED;
    private static java.util.concurrent.Executor sExecutor;
    private static final java.lang.Object sLock;

    // --- Instance Fields ---
    private final int[] mParagraphEnds;
    private final androidx.core.text.PrecomputedTextCompat$Params mParams;
    private final android.text.Spannable mText;
    private final android.text.PrecomputedText mWrapped;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.text.PrecomputedTextCompat.sLock = v0; // static java.lang.Object
        v0 = 0;
        androidx.core.text.PrecomputedTextCompat.sExecutor = v0; // static java.util.concurrent.Executor
        return;
    }

    private void PrecomputedTextCompat(android.text.PrecomputedText p0, androidx.core.text.PrecomputedTextCompat$Params p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mText = v2; // android.text.Spannable
        v1.mParams = v3; // androidx.core.text.PrecomputedTextCompat$Params
        v0 = 0;
        v1.mParagraphEnds = v0; // int[]
        v1.mWrapped = v2; // android.text.PrecomputedText
        return;
    }

    private void PrecomputedTextCompat(java.lang.CharSequence p0, androidx.core.text.PrecomputedTextCompat$Params p1, int[] p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new android.text.SpannableString();
        v0 = /* new android.text.SpannableString(v2); */ android.text.SpannableString.<init>(v0, v2);
        v1.mText = v0; // android.text.Spannable
        v1.mParams = v3; // androidx.core.text.PrecomputedTextCompat$Params
        v1.mParagraphEnds = v4; // int[]
        v0 = 0;
        v1.mWrapped = v0; // android.text.PrecomputedText
        return;
    }

    public static androidx.core.text.PrecomputedTextCompat create(java.lang.CharSequence p0, androidx.core.text.PrecomputedTextCompat$Params p1) {
        v14 = p0;
        v15 = p1;
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v14);
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v15);
        v0 = "PrecomputedText";
        androidx.core.os.TraceCompat.beginSection(v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0052;
        v0 = v15.mWrapped; // android.text.PrecomputedText$Params
        if (v0 == null) goto L_0052;
        v0 = new androidx.core.text.PrecomputedTextCompat();
        v1 = v15.mWrapped; // android.text.PrecomputedText$Params
        // static: android.text.PrecomputedText.create -> android.text.PrecomputedText
        result = android.text.PrecomputedText.create(v14, v1);
        v1 = result;
        v0 = /* new androidx.core.text.PrecomputedTextCompat(v1, v15); */ androidx.core.text.PrecomputedTextCompat.<init>(v0, v1, v15);
        androidx.core.os.TraceCompat.endSection();
        return v0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v14);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0098;
        v4 = 10;
        // static: android.text.TextUtils.indexOf -> int
        result = android.text.TextUtils.indexOf(v14, v4, v3, v2);
        v4 = result;
        v1 = v4;
        if (v1 >= 0) goto L_0082;
        v1 = v2;
        goto L_0086;
        v1 = v1 + 1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v1);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        v3 = v1;
        goto L_0068;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v3 = result;
        v3 = new int[v3];
        v4 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v5 = result;
        if (v4 >= v5) goto L_00d0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v4);
        v5 = result;
        v5 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v5);
        v5 = result;
        v0[v3] = v5;
        v4 = v4 + 1;
        goto L_00a6;
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 23;
        if (v4 < v5) goto L_0134;
        v4 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v14);
        v5 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextPaint -> android.text.TextPaint
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextPaint(v15);
        v6 = result;
        v7 = 2147483647;
        // static: android.text.StaticLayout$Builder.obtain -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.obtain(v14, v4, v5, v6, v7);
        v4 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getBreakStrategy -> int
        result = androidx.core.text.PrecomputedTextCompat$Params.getBreakStrategy(v15);
        v5 = result;
        // virtual: android.text.StaticLayout$Builder.setBreakStrategy -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setBreakStrategy(v4, v5);
        v4 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getHyphenationFrequency -> int
        result = androidx.core.text.PrecomputedTextCompat$Params.getHyphenationFrequency(v15);
        v5 = result;
        // virtual: android.text.StaticLayout$Builder.setHyphenationFrequency -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setHyphenationFrequency(v4, v5);
        v4 = result;
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextDirection -> android.text.TextDirectionHeuristic
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextDirection(v15);
        v5 = result;
        // virtual: android.text.StaticLayout$Builder.setTextDirection -> android.text.StaticLayout$Builder
        result = android.text.StaticLayout$Builder.setTextDirection(v4, v5);
        v4 = result;
        // virtual: android.text.StaticLayout$Builder.build -> android.text.StaticLayout
        result = android.text.StaticLayout$Builder.build(v4);
        goto L_0166;
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 21;
        if (v4 < v5) goto L_0166;
        v6 = new android.text.StaticLayout();
        // virtual: androidx.core.text.PrecomputedTextCompat$Params.getTextPaint -> android.text.TextPaint
        result = androidx.core.text.PrecomputedTextCompat$Params.getTextPaint(v15);
        v8 = result;
        v9 = 2147483647;
        v10 = android.text.Layout$Alignment.ALIGN_NORMAL; // static android.text.Layout$Alignment
        v11 = 1.0f; // 0x3f800000
        v12 = 0;
        v13 = 0;
        v7 = v14;
        android.text.StaticLayout.<init>(v6, v7, v8, v9, v10, v11, v12, v13);
        v4 = new androidx.core.text.PrecomputedTextCompat();
        v4 = /* new androidx.core.text.PrecomputedTextCompat(v14, v15, v3); */ androidx.core.text.PrecomputedTextCompat.<init>(v4, v14, v15, v3);
        androidx.core.os.TraceCompat.endSection();
        return v4;
        v0 = exception;
        androidx.core.os.TraceCompat.endSection();
        throw v0;
    }

    private int findParaIndex(int p0) {
        v4 = this;
        v5 = p0;
        v0 = 0;
        v1 = v4.mParagraphEnds; // int[]
        v2 = v1.length;
        if (v0 >= v2) goto L_0024;
        v1 = v0[v1];
        if (v5 >= v1) goto L_001e;
        return v0;
        v0 = v0 + 1;
        goto L_000a;
        v0 = new java.lang.IndexOutOfBoundsException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "pos must be less than ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.mParagraphEnds; // int[]
        v3 = v2.length;
        v3 = v3 + -1;
        v2 = v0[v2];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", gave ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IndexOutOfBoundsException(v1); */ java.lang.IndexOutOfBoundsException.<init>(v0, v1);
        throw v0;
    }

    public static java.util.concurrent.Future getTextFuture(java.lang.CharSequence p0, androidx.core.text.PrecomputedTextCompat$Params p1, java.util.concurrent.Executor p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = new androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask();
        v0 = /* new androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask(v4, v3); */ androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask.<init>(v0, v4, v3);
        if (v5 != null) goto L_0046;
        v1 = androidx.core.text.PrecomputedTextCompat.sLock; // static java.lang.Object
        synchronized (v1) {
        v2 = androidx.core.text.PrecomputedTextCompat.sExecutor; // static java.util.concurrent.Executor
        if (v2 != null) goto L_0036;
        v2 = 1;
        // static: java.util.concurrent.Executors.newFixedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newFixedThreadPool(v2);
        v2 = result;
        androidx.core.text.PrecomputedTextCompat.sExecutor = v2; // static java.util.concurrent.Executor
        v2 = androidx.core.text.PrecomputedTextCompat.sExecutor; // static java.util.concurrent.Executor
        v5 = v2;
        } // end synchronized v1
        goto L_0046;
        v2 = exception;
        } // end synchronized v1
        throw v2;
        java.util.concurrent.Executor.execute(v5, v0);
        return v0;
    }

    public void PrecomputedTextCompat(com.hihidev.dev.EspEntityStore p0, long p1, int p2, float p3, float p4, float p5) {
        v1 = this;
        v2 = p0;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.charAt -> char
        result = android.text.Spannable.charAt(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean test(java.lang.Object p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001e;
        v0 = v2.mWrapped; // android.text.PrecomputedText
        // virtual: android.text.PrecomputedText.getParagraphCount -> int
        result = android.text.PrecomputedText.getParagraphCount(v0);
        v0 = result;
        return v0;
        v0 = v2.mParagraphEnds; // int[]
        v0 = v0.length;
        return v0;
    }

    public void PrecomputedTextCompat(com.hihidev.dev.EspEntityStore p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.core.text.PrecomputedTextCompat.getParagraphCount -> int
        result = androidx.core.text.PrecomputedTextCompat.getParagraphCount(v3);
        v0 = result;
        v1 = 0;
        v2 = "paraIndex";
        // static: androidx.core.util.Preconditions.checkArgumentInRange -> int
        result = androidx.core.util.Preconditions.checkArgumentInRange(v4, v1, v0, v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0038;
        v0 = v3.mWrapped; // android.text.PrecomputedText
        // virtual: android.text.PrecomputedText.getParagraphEnd -> int
        result = android.text.PrecomputedText.getParagraphEnd(v0, v4);
        v0 = result;
        return v0;
        v0 = v3.mParagraphEnds; // int[]
        v0 = v0[v0];
        return v0;
    }

    public java.lang.Object apply(java.lang.Object p0, java.lang.Object p1) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.core.text.PrecomputedTextCompat.getParagraphCount -> int
        result = androidx.core.text.PrecomputedTextCompat.getParagraphCount(v3);
        v0 = result;
        v1 = 0;
        v2 = "paraIndex";
        // static: androidx.core.util.Preconditions.checkArgumentInRange -> int
        result = androidx.core.util.Preconditions.checkArgumentInRange(v4, v1, v0, v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 28;
        if (v0 < v2) goto L_0038;
        v0 = v3.mWrapped; // android.text.PrecomputedText
        // virtual: android.text.PrecomputedText.getParagraphStart -> int
        result = android.text.PrecomputedText.getParagraphStart(v0, v4);
        v0 = result;
        return v0;
        if (v4 != null) goto L_003e;
        goto L_004a;
        v0 = v3.mParagraphEnds; // int[]
        v1 = v4 + -1;
        v1 = v0[v0];
        return v1;
    }

    public void PrecomputedTextCompat(com.hihidev.dev.EspEntityStore p0, int p1) {
        v1 = this;
        v0 = v1.mParams; // androidx.core.text.PrecomputedTextCompat$Params
        return v0;
    }

    public java.lang.Object apply(java.lang.Object p0, java.lang.Object p1) {
        v2 = this;
        v0 = v2.mText; // android.text.Spannable
        v1 = (v0 instanceof android.text.PrecomputedText) ? 1 : 0;
        if (v1 == null) goto L_0016;
        v0 = (android.text.PrecomputedText) v0;
        return v0;
        v0 = 0;
        return v0;
    }

    public void PrecomputedTextCompat(int p0, float p1, float p2, float p3, float p4, float p5, float p6, long p7, java.lang.String p8) {
        v1 = this;
        v2 = p0;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.getSpanEnd -> int
        result = android.text.Spannable.getSpanEnd(v0, v2);
        v0 = result;
        return v0;
    }

    public void PrecomputedTextCompat(int p0, float p1, float p2, float p3, float p4, float p5, float p6, long p7, java.lang.String p8, int p9, int p10, boolean p11) {
        v1 = this;
        v2 = p0;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.getSpanFlags -> int
        result = android.text.Spannable.getSpanFlags(v0, v2);
        v0 = result;
        return v0;
    }

    public com.hihidev.dev.EspEntityStore$Entity predict(long p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.getSpanStart -> int
        result = android.text.Spannable.getSpanStart(v0, v2);
        v0 = result;
        return v0;
    }

    public void PrecomputedTextCompat(com.hihidev.dev.EspEntityStore$Entity p0, java.util.List p1, float p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_002a;
        v0 = v2.mWrapped; // android.text.PrecomputedText
        // virtual: android.text.PrecomputedText.getSpans -> java.lang.Object[]
        result = android.text.PrecomputedText.getSpans(v0, v3, v4, v5);
        v0 = result;
        return v0;
        v0 = v2.mText; // android.text.Spannable
        // interface: android.text.Spannable.getSpans -> java.lang.Object[]
        result = android.text.Spannable.getSpans(v0, v3, v4, v5);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.length -> int
        result = android.text.Spannable.length(v0);
        v0 = result;
        return v0;
    }

    public void PrecomputedTextCompat() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.nextSpanTransition -> int
        result = android.text.Spannable.nextSpanTransition(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void applyDamage(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v0 = (v3 instanceof android.text.style.MetricAffectingSpan) ? 1 : 0;
        if (v0 != null) goto L_0034;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0028;
        v0 = v2.mWrapped; // android.text.PrecomputedText
        android.text.PrecomputedText.removeSpan(v0, v3);
        goto L_0032;
        v0 = v2.mText; // android.text.Spannable
        android.text.Spannable.removeSpan(v0, v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "MetricAffectingSpan can not be removed from PrecomputedText.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public float[] directionVector() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = (v3 instanceof android.text.style.MetricAffectingSpan) ? 1 : 0;
        if (v0 != null) goto L_0040;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0034;
        v0 = v2.mWrapped; // android.text.PrecomputedText
        android.text.PrecomputedText.setSpan(v0, v3, v4, v5, v6);
        goto L_003e;
        v0 = v2.mText; // android.text.Spannable
        android.text.Spannable.setSpan(v0, v3, v4, v5, v6);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "MetricAffectingSpan can not be set to PrecomputedText.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public int entityCount() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mText; // android.text.Spannable
        // interface: android.text.Spannable.subSequence -> java.lang.CharSequence
        result = android.text.Spannable.subSequence(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public com.hihidev.dev.EspEntityStore$Snapshot fromNativeSnapshot(float[] p0) {
        v1 = this;
        v0 = v1.mText; // android.text.Spannable
        // virtual: java.lang.Object.toString -> java.lang.String
        result = java.lang.Object.toString(v0);
        v0 = result;
        return v0;
    }

}
