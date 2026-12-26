package androidx.core.text;

// Decompiled from: Landroidx/core/text/HtmlCompat;
public final class HtmlCompat {

    // --- Static Fields ---
    public static final int FROM_HTML_MODE_COMPACT;
    public static final int FROM_HTML_MODE_LEGACY;
    public static final int FROM_HTML_OPTION_USE_CSS_COLORS;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_BLOCKQUOTE;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_DIV;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_HEADING;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_LIST;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_LIST_ITEM;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_PARAGRAPH;
    public static final int TO_HTML_PARAGRAPH_LINES_CONSECUTIVE;
    public static final int TO_HTML_PARAGRAPH_LINES_INDIVIDUAL;

    private void HtmlCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.text.Spanned fromHtml(java.lang.String p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        // static: android.text.Html.fromHtml -> android.text.Spanned
        result = android.text.Html.fromHtml(v2, v3);
        v0 = result;
        return v0;
        // static: android.text.Html.fromHtml -> android.text.Spanned
        result = android.text.Html.fromHtml(v2);
        v0 = result;
        return v0;
    }

    public static android.text.Spanned fromHtml(java.lang.String p0, int p1, android.text.Html$ImageGetter p2, android.text.Html$TagHandler p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0026;
        // static: android.text.Html.fromHtml -> android.text.Spanned
        result = android.text.Html.fromHtml(v2, v3, v4, v5);
        v0 = result;
        return v0;
        // static: android.text.Html.fromHtml -> android.text.Spanned
        result = android.text.Html.fromHtml(v2, v4, v5);
        v0 = result;
        return v0;
    }

    public static java.lang.String toHtml(android.text.Spanned p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        // static: android.text.Html.toHtml -> java.lang.String
        result = android.text.Html.toHtml(v2, v3);
        v0 = result;
        return v0;
        // static: android.text.Html.toHtml -> java.lang.String
        result = android.text.Html.toHtml(v2);
        v0 = result;
        return v0;
    }

}
