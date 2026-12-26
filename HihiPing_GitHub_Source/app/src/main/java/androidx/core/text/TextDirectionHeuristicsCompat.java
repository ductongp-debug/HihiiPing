package androidx.core.text;

// Decompiled from: Landroidx/core/text/TextDirectionHeuristicsCompat;
public final class TextDirectionHeuristicsCompat {

    // --- Static Fields ---
    public static final androidx.core.text.TextDirectionHeuristicCompat ANYRTL_LTR;
    public static final androidx.core.text.TextDirectionHeuristicCompat FIRSTSTRONG_LTR;
    public static final androidx.core.text.TextDirectionHeuristicCompat FIRSTSTRONG_RTL;
    public static final androidx.core.text.TextDirectionHeuristicCompat LOCALE;
    public static final androidx.core.text.TextDirectionHeuristicCompat LTR;
    public static final androidx.core.text.TextDirectionHeuristicCompat RTL;
    private static final int STATE_FALSE;
    private static final int STATE_TRUE;
    private static final int STATE_UNKNOWN;

    static {
        v0 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal();
        v1 = 0;
        v2 = 0;
        v0 = /* new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal(v1, v2); */ androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal.<init>(v0, v1, v2);
        androidx.core.text.TextDirectionHeuristicsCompat.LTR = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        v0 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal();
        v3 = 1;
        v0 = /* new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal(v1, v3); */ androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal.<init>(v0, v1, v3);
        androidx.core.text.TextDirectionHeuristicsCompat.RTL = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        v0 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal();
        v1 = androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong.INSTANCE; // static androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong
        v0 = /* new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal(v1, v2); */ androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal.<init>(v0, v1, v2);
        androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        v0 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal();
        v1 = androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong.INSTANCE; // static androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong
        v0 = /* new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal(v1, v3); */ androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal.<init>(v0, v1, v3);
        androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        v0 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal();
        v1 = androidx.core.text.TextDirectionHeuristicsCompat$AnyStrong.INSTANCE_RTL; // static androidx.core.text.TextDirectionHeuristicsCompat$AnyStrong
        v0 = /* new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal(v1, v2); */ androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal.<init>(v0, v1, v2);
        androidx.core.text.TextDirectionHeuristicsCompat.ANYRTL_LTR = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        v0 = androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale.INSTANCE; // static androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale
        androidx.core.text.TextDirectionHeuristicsCompat.LOCALE = v0; // static androidx.core.text.TextDirectionHeuristicCompat
        return;
    }

    private void TextDirectionHeuristicsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static int isRtlText(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = 2;
        return v0;
        v0 = 0;
        return v0;
        v0 = 1;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    static int isRtlTextOrFormat(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = 2;
        return v0;
        v0 = 0;
        return v0;
        v0 = 1;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        return;
        return v0;
        return v0;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

}
