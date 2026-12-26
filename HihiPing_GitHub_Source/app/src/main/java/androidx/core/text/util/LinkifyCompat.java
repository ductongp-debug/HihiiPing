package androidx.core.text.util;

// Decompiled from: Landroidx/core/text/util/LinkifyCompat;
public final class LinkifyCompat {

    // --- Static Fields ---
    private static final java.util.Comparator COMPARATOR;
    private static final java.lang.String[] EMPTY_STRING;

    static {
        v0 = 0;
        v0 = new java.lang.String[v0];
        androidx.core.text.util.LinkifyCompat.EMPTY_STRING = v0; // static java.lang.String[]
        v0 = new androidx.core.text.util.LinkifyCompat$1();
        v0 = /* new androidx.core.text.util.LinkifyCompat$1(); */ androidx.core.text.util.LinkifyCompat$1.<init>(v0);
        androidx.core.text.util.LinkifyCompat.COMPARATOR = v0; // static java.util.Comparator
        return;
    }

    private void LinkifyCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void addLinkMovementMethod(android.widget.TextView p0) {
        v2 = p0;
        // virtual: android.widget.TextView.getMovementMethod -> android.text.method.MovementMethod
        result = android.widget.TextView.getMovementMethod(v2);
        v0 = result;
        if (v0 == null) goto L_0018;
        v1 = (v0 instanceof android.text.method.LinkMovementMethod) ? 1 : 0;
        if (v1 != null) goto L_0032;
        // virtual: android.widget.TextView.getLinksClickable -> boolean
        result = android.widget.TextView.getLinksClickable(v2);
        v1 = result;
        if (v1 == null) goto L_0032;
        // static: android.text.method.LinkMovementMethod.getInstance -> android.text.method.MovementMethod
        result = android.text.method.LinkMovementMethod.getInstance();
        v1 = result;
        android.widget.TextView.setMovementMethod(v2, v1);
        return;
    }

    public static void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_0020;
        android.text.util.Linkify.addLinks(v7, v8, v9);
        return;
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        androidx.core.text.util.LinkifyCompat.addLinks(v1, v2, v3, v4, v5, v6);
        return;
    }

    public static void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2, android.text.util.Linkify$MatchFilter p3, android.text.util.Linkify$TransformFilter p4) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_0028;
        android.text.util.Linkify.addLinks(v7, v8, v9, v10, v11);
        return;
        v4 = 0;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v5 = v10;
        v6 = v11;
        androidx.core.text.util.LinkifyCompat.addLinks(v1, v2, v3, v4, v5, v6);
        return;
    }

    public static void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2, java.lang.String[] p3, android.text.util.Linkify$MatchFilter p4, android.text.util.Linkify$TransformFilter p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_002c;
        android.text.util.Linkify.addLinks(v7, v8, v9, v10, v11, v12);
        return;
        // virtual: android.widget.TextView.getText -> java.lang.CharSequence
        result = android.widget.TextView.getText(v7);
        v0 = result;
        // static: android.text.SpannableString.valueOf -> android.text.SpannableString
        result = android.text.SpannableString.valueOf(v0);
        v0 = result;
        v1 = v0;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        v6 = v12;
        result = androidx.core.text.util.LinkifyCompat.addLinks(v1, v2, v3, v4, v5, v6); // boolean
        v1 = result;
        if (v1 == null) goto L_0060;
        android.widget.TextView.setText(v7, v0);
        androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(v7);
        return;
    }

    public static boolean addLinks(android.text.Spannable p0, int p1) {
        v10 = p0;
        v11 = p1;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_001e;
        // static: android.text.util.Linkify.addLinks -> boolean
        result = android.text.util.Linkify.addLinks(v10, v11);
        v0 = result;
        return v0;
        v0 = 0;
        if (v11 != null) goto L_0026;
        return v0;
        // interface: android.text.Spannable.length -> int
        result = android.text.Spannable.length(v10);
        v1 = result;
        v2 = android.text.style.URLSpan.class;
        // interface: android.text.Spannable.getSpans -> java.lang.Object[]
        result = android.text.Spannable.getSpans(v10, v0, v1, v2);
        v1 = result;
        v1 = (android.text.style.URLSpan[]) v0;
        v2 = v1.length;
        v3 = 1;
        v2 -= v3;
        if (v2 < 0) goto L_0058;
        v4 = v0[v1];
        android.text.Spannable.removeSpan(v10, v4);
        v2 = v2 + -1;
        goto L_0044;
        v2 = v11 & 4;
        if (v2 == null) goto L_0068;
        v2 = 4;
        // static: android.text.util.Linkify.addLinks -> boolean
        result = android.text.util.Linkify.addLinks(v10, v2);
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v4 = v11 & 1;
        if (v4 == null) goto L_00a8;
        v6 = androidx.core.util.PatternsCompat.AUTOLINK_WEB_URL; // static java.util.regex.Pattern
        v4 = "http://";
        v5 = "https://";
        v7 = "rtsp://";
        // filled-new-array java.lang.String[](v4, v5, v7)
        v7 = result;
        v8 = android.text.util.Linkify.sUrlMatchFilter; // static android.text.util.Linkify$MatchFilter
        v9 = 0;
        v4 = v2;
        v5 = v10;
        androidx.core.text.util.LinkifyCompat.gatherLinks(v4, v5, v6, v7, v8, v9);
        v4 = v11 & 2;
        if (v4 == null) goto L_00d0;
        v6 = androidx.core.util.PatternsCompat.AUTOLINK_EMAIL_ADDRESS; // static java.util.regex.Pattern
        v4 = "mailto:";
        // filled-new-array java.lang.String[](v4)
        v7 = result;
        v8 = 0;
        v9 = 0;
        v4 = v2;
        v5 = v10;
        androidx.core.text.util.LinkifyCompat.gatherLinks(v4, v5, v6, v7, v8, v9);
        v4 = v11 & 8;
        if (v4 == null) goto L_00de;
        androidx.core.text.util.LinkifyCompat.gatherMapLinks(v2, v10);
        androidx.core.text.util.LinkifyCompat.pruneOverlaps(v2, v10);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v4 = result;
        if (v4 != null) goto L_00f2;
        return v0;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v2);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v4 = result;
        if (v4 == null) goto L_012e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v4 = result;
        v4 = (androidx.core.text.util.LinkifyCompat$LinkSpec) v0;
        v5 = v4.frameworkAddedSpan; // android.text.style.URLSpan
        if (v5 != null) goto L_012c;
        v5 = v4.url; // java.lang.String
        v6 = v4.start; // int
        v7 = v4.end; // int
        androidx.core.text.util.LinkifyCompat.applyLink(v5, v6, v7, v10);
        goto L_00fa;
        return v3;
    }

    public static boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_0022;
        // static: android.text.util.Linkify.addLinks -> boolean
        result = android.text.util.Linkify.addLinks(v7, v8, v9);
        v0 = result;
        return v0;
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        result = androidx.core.text.util.LinkifyCompat.addLinks(v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public static boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2, android.text.util.Linkify$MatchFilter p3, android.text.util.Linkify$TransformFilter p4) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_002a;
        // static: android.text.util.Linkify.addLinks -> boolean
        result = android.text.util.Linkify.addLinks(v7, v8, v9, v10, v11);
        v0 = result;
        return v0;
        v4 = 0;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v5 = v10;
        v6 = v11;
        result = androidx.core.text.util.LinkifyCompat.addLinks(v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public static boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2, java.lang.String[] p3, android.text.util.Linkify$MatchFilter p4, android.text.util.Linkify$TransformFilter p5) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_002e;
        result = android.text.util.Linkify.addLinks(v8, v9, v10, v11, v12, v13); // boolean
        v0 = result;
        return v0;
        if (v10 != null) goto L_0036;
        v10 = "";
        v0 = 1;
        if (v11 == null) goto L_0042;
        v1 = v11.length;
        if (v1 >= v0) goto L_0046;
        v11 = androidx.core.text.util.LinkifyCompat.EMPTY_STRING; // static java.lang.String[]
        v1 = v11.length;
        v1 += v0;
        v0 = new java.lang.String[v1];
        v1 = java.util.Locale.ROOT; // static java.util.Locale
        // virtual: java.lang.String.toLowerCase -> java.lang.String
        result = java.lang.String.toLowerCase(v10, v1);
        v1 = result;
        v2 = 0;
        v0[v0] = v1;
        v1 = 0;
        v3 = v11.length;
        if (v1 >= v3) goto L_0090;
        v3 = v0[v11];
        v4 = v1 + 1;
        if (v3 != null) goto L_007a;
        v5 = "";
        goto L_0086;
        v5 = java.util.Locale.ROOT; // static java.util.Locale
        // virtual: java.lang.String.toLowerCase -> java.lang.String
        result = java.lang.String.toLowerCase(v3, v5);
        v5 = result;
        v0[v0] = v5;
        v1 = v1 + 1;
        goto L_0062;
        v1 = 0;
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v9, v8);
        v3 = result;
        // virtual: java.util.regex.Matcher.find -> boolean
        result = java.util.regex.Matcher.find(v3);
        v4 = result;
        if (v4 == null) goto L_00e2;
        // virtual: java.util.regex.Matcher.start -> int
        result = java.util.regex.Matcher.start(v3);
        v4 = result;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v3);
        v5 = result;
        v6 = 1;
        if (v12 == null) goto L_00c4;
        // interface: android.text.util.Linkify$MatchFilter.acceptMatch -> boolean
        result = android.text.util.Linkify$MatchFilter.acceptMatch(v12, v8, v4, v5);
        v6 = result;
        if (v6 == null) goto L_00e0;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v3, v2);
        v7 = result;
        // static: androidx.core.text.util.LinkifyCompat.makeUrl -> java.lang.String
        result = androidx.core.text.util.LinkifyCompat.makeUrl(v7, v0, v3, v13);
        v7 = result;
        androidx.core.text.util.LinkifyCompat.applyLink(v7, v4, v5, v8);
        v1 = 1;
        goto L_009a;
        return v1;
    }

    public static boolean addLinks(android.widget.TextView p0, int p1) {
        v5 = p0;
        v6 = p1;
        // static: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework -> boolean
        result = androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
        v0 = result;
        if (v0 == null) goto L_001e;
        // static: android.text.util.Linkify.addLinks -> boolean
        result = android.text.util.Linkify.addLinks(v5, v6);
        v0 = result;
        return v0;
        v0 = 0;
        if (v6 != null) goto L_0026;
        return v0;
        // virtual: android.widget.TextView.getText -> java.lang.CharSequence
        result = android.widget.TextView.getText(v5);
        v1 = result;
        v2 = (v1 instanceof android.text.Spannable) ? 1 : 0;
        v3 = 1;
        if (v2 == null) goto L_0054;
        v2 = v1;
        v2 = (android.text.Spannable) v0;
        // static: androidx.core.text.util.LinkifyCompat.addLinks -> boolean
        result = androidx.core.text.util.LinkifyCompat.addLinks(v2, v6);
        v2 = result;
        if (v2 == null) goto L_0052;
        androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(v5);
        return v3;
        return v0;
        // static: android.text.SpannableString.valueOf -> android.text.SpannableString
        result = android.text.SpannableString.valueOf(v1);
        v2 = result;
        // static: androidx.core.text.util.LinkifyCompat.addLinks -> boolean
        result = androidx.core.text.util.LinkifyCompat.addLinks(v2, v6);
        v4 = result;
        if (v4 == null) goto L_0076;
        androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(v5);
        android.widget.TextView.setText(v5, v2);
        return v3;
        return v0;
    }

    private static void applyLink(java.lang.String p0, int p1, int p2, android.text.Spannable p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = new android.text.style.URLSpan();
        v0 = /* new android.text.style.URLSpan(v2); */ android.text.style.URLSpan.<init>(v0, v2);
        v1 = 33;
        android.text.Spannable.setSpan(v5, v0, v3, v4, v1);
        return;
    }

    private static java.lang.String findAddress(java.lang.String p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        // static: android.webkit.WebView.findAddress -> java.lang.String
        result = android.webkit.WebView.findAddress(v2);
        v0 = result;
        return v0;
        // static: androidx.core.text.util.FindAddress.findAddress -> java.lang.String
        result = androidx.core.text.util.FindAddress.findAddress(v2);
        v0 = result;
        return v0;
    }

    private static void gatherLinks(java.util.ArrayList p0, android.text.Spannable p1, java.util.regex.Pattern p2, java.lang.String[] p3, android.text.util.Linkify$MatchFilter p4, android.text.util.Linkify$TransformFilter p5) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v10 = p5;
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v7, v6);
        v0 = result;
        // virtual: java.util.regex.Matcher.find -> boolean
        result = java.util.regex.Matcher.find(v0);
        v1 = result;
        if (v1 == null) goto L_007c;
        // virtual: java.util.regex.Matcher.start -> int
        result = java.util.regex.Matcher.start(v0);
        v1 = result;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v0);
        v2 = result;
        if (v9 == null) goto L_004c;
        // interface: android.text.util.Linkify$MatchFilter.acceptMatch -> boolean
        result = android.text.util.Linkify$MatchFilter.acceptMatch(v9, v6, v1, v2);
        v3 = result;
        if (v3 == null) goto L_007a;
        v3 = new androidx.core.text.util.LinkifyCompat$LinkSpec();
        v3 = /* new androidx.core.text.util.LinkifyCompat$LinkSpec(); */ androidx.core.text.util.LinkifyCompat$LinkSpec.<init>(v3);
        v4 = 0;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v0, v4);
        v4 = result;
        // static: androidx.core.text.util.LinkifyCompat.makeUrl -> java.lang.String
        result = androidx.core.text.util.LinkifyCompat.makeUrl(v4, v8, v0, v10);
        v4 = result;
        v3.url = v4; // java.lang.String
        v3.start = v1; // int
        v3.end = v2; // int
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v5, v3);
        goto L_0020;
        return;
    }

    private static void gatherMapLinks(java.util.ArrayList p0, android.text.Spannable p1) {
        v10 = p0;
        v11 = p1;
        // virtual: java.lang.Object.toString -> java.lang.String
        result = java.lang.Object.toString(v11);
        v0 = result;
        v1 = 0;
        // static: androidx.core.text.util.LinkifyCompat.findAddress -> java.lang.String
        result = androidx.core.text.util.LinkifyCompat.findAddress(v0);
        v2 = result;
        v3 = v2;
        if (v2 == null) goto L_00aa;
        // virtual: java.lang.String.indexOf -> int
        result = java.lang.String.indexOf(v0, v3);
        v2 = result;
        if (v2 >= 0) goto L_002e;
        goto L_00aa;
        v4 = new androidx.core.text.util.LinkifyCompat$LinkSpec();
        v4 = /* new androidx.core.text.util.LinkifyCompat$LinkSpec(); */ androidx.core.text.util.LinkifyCompat$LinkSpec.<init>(v4);
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v5 = result;
        v6 = v2 + v5;
        v7 = v1 + v2;
        v4.start = v7; // int
        v7 = v1 + v6;
        v4.end = v7; // int
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v0, v6);
        v7 = result;
        v0 = v7;
        v1 += v6;
        v7 = 0;
        v8 = "UTF-8";
        // static: java.net.URLEncoder.encode -> java.lang.String
        result = java.net.URLEncoder.encode(v3, v8);
        v8 = result;
        v7 = v8;
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "geo:0,0?q=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        v4.url = v8; // java.lang.String
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v10, v4);
        goto L_0012;
        v8 = exception;
        goto L_0012;
        return;
        v2 = exception;
        return;
    }

    private static java.lang.String makeUrl(java.lang.String p0, java.lang.String[] p1, java.util.regex.Matcher p2, android.text.util.Linkify$TransformFilter p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        if (v11 == null) goto L_001c;
        // interface: android.text.util.Linkify$TransformFilter.transformUrl -> java.lang.String
        result = android.text.util.Linkify$TransformFilter.transformUrl(v11, v10, v8);
        v8 = result;
        v6 = 0;
        v0 = 0;
        v7 = v0;
        v0 = v9.length;
        if (v7 >= v0) goto L_00b0;
        v1 = 1;
        v2 = 0;
        v3 = v0[v9];
        v4 = 0;
        v0 = v0[v9];
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v0);
        v5 = result;
        v0 = v8;
        result = java.lang.String.regionMatches(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        if (v0 == null) goto L_00aa;
        v6 = 1;
        v1 = 0;
        v2 = 0;
        v3 = v0[v9];
        v4 = 0;
        v0 = v0[v9];
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v0);
        v5 = result;
        v0 = v8;
        result = java.lang.String.regionMatches(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        if (v0 != null) goto L_00b0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = v0[v9];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v0[v9];
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v1);
        v1 = result;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v8, v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v8 = result;
        goto L_00b0;
        v7 = v7 + 1;
        goto L_0022;
        if (v6 != null) goto L_00de;
        v0 = v9.length;
        if (v0 <= 0) goto L_00de;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = 0;
        v1 = v0[v9];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v8 = result;
        return v8;
    }

    private static void pruneOverlaps(java.util.ArrayList p0, android.text.Spannable p1) {
        v9 = p0;
        v10 = p1;
        // interface: android.text.Spannable.length -> int
        result = android.text.Spannable.length(v10);
        v0 = result;
        v1 = android.text.style.URLSpan.class;
        v2 = 0;
        // interface: android.text.Spannable.getSpans -> java.lang.Object[]
        result = android.text.Spannable.getSpans(v10, v2, v0, v1);
        v0 = result;
        v0 = (android.text.style.URLSpan[]) v0;
        v1 = 0;
        v2 = v0.length;
        if (v1 >= v2) goto L_0068;
        v2 = new androidx.core.text.util.LinkifyCompat$LinkSpec();
        v2 = /* new androidx.core.text.util.LinkifyCompat$LinkSpec(); */ androidx.core.text.util.LinkifyCompat$LinkSpec.<init>(v2);
        v3 = v0[v0];
        v2.frameworkAddedSpan = v3; // android.text.style.URLSpan
        v3 = v0[v0];
        // interface: android.text.Spannable.getSpanStart -> int
        result = android.text.Spannable.getSpanStart(v10, v3);
        v3 = result;
        v2.start = v3; // int
        v3 = v0[v0];
        // interface: android.text.Spannable.getSpanEnd -> int
        result = android.text.Spannable.getSpanEnd(v10, v3);
        v3 = result;
        v2.end = v3; // int
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v9, v2);
        v1 = v1 + 1;
        goto L_0024;
        v1 = androidx.core.text.util.LinkifyCompat.COMPARATOR; // static java.util.Comparator
        java.util.Collections.sort(v9, v1);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v9);
        v1 = result;
        v2 = 0;
        v3 = v1 + -1;
        if (v2 >= v3) goto L_0138;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v2);
        v3 = result;
        v3 = (androidx.core.text.util.LinkifyCompat$LinkSpec) v0;
        v4 = v2 + 1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v4);
        v4 = result;
        v4 = (androidx.core.text.util.LinkifyCompat$LinkSpec) v0;
        v5 = -1;
        v6 = v3.start; // int
        v7 = v4.start; // int
        if (v6 > v7) goto L_0130;
        v6 = v3.end; // int
        v7 = v4.start; // int
        if (v6 <= v7) goto L_0130;
        v6 = v4.end; // int
        v7 = v3.end; // int
        if (v6 > v7) goto L_00cc;
        v5 = v2 + 1;
        goto L_0104;
        v6 = v3.end; // int
        v7 = v3.start; // int
        v6 -= v7;
        v7 = v4.end; // int
        v8 = v4.start; // int
        v7 -= v8;
        if (v6 <= v7) goto L_00ea;
        v5 = v2 + 1;
        goto L_0104;
        v6 = v3.end; // int
        v7 = v3.start; // int
        v6 -= v7;
        v7 = v4.end; // int
        v8 = v4.start; // int
        v7 -= v8;
        if (v6 >= v7) goto L_0104;
        v5 = v2;
        v6 = -1;
        if (v5 == v6) goto L_0130;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v5);
        v6 = result;
        v6 = (androidx.core.text.util.LinkifyCompat$LinkSpec) v0;
        v6 = v6.frameworkAddedSpan; // android.text.style.URLSpan
        if (v6 == null) goto L_0124;
        android.text.Spannable.removeSpan(v10, v6);
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v9, v5);
        v1 = v1 + -1;
        goto L_007c;
        v2 = v2 + 1;
        goto L_007c;
        return;
    }

    private static boolean shouldAddLinksFallbackToFramework() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

}
