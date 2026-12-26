package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompatBaseImpl;
 class TypefaceCompatBaseImpl {

    // --- Static Fields ---
    private static java.lang.String CACHE_FILE_PREFIX;
    private static java.lang.String TAG;

    static {
        v0 = "cached_font_";
        androidx.core.graphics.TypefaceCompatBaseImpl.CACHE_FILE_PREFIX = v0; // static java.lang.String
        v0 = "TypefaceCompatBaseImpl";
        androidx.core.graphics.TypefaceCompatBaseImpl.TAG = v0; // static java.lang.String
        return;
    }

     void TypefaceCompatBaseImpl() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry findBestEntry(androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries -> androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[]
        result = androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries(v3);
        v0 = result;
        v1 = new androidx.core.graphics.TypefaceCompatBaseImpl$2();
        v1 = /* new androidx.core.graphics.TypefaceCompatBaseImpl$2(v2); */ androidx.core.graphics.TypefaceCompatBaseImpl$2.<init>(v1, v2);
        // static: androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont -> java.lang.Object
        result = androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(v0, v4, v1);
        v0 = result;
        v0 = (androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) v0;
        return v0;
    }

    private static java.lang.Object findBestFont(java.lang.Object[] p0, int p1, androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor p2) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = v12 & 1;
        if (v0 != null) goto L_001a;
        v0 = 400;
        goto L_001e;
        v0 = 700;
        v1 = v12 & 2;
        v2 = 0;
        v3 = 1;
        if (v1 == null) goto L_002e;
        v1 = 1;
        goto L_0030;
        v1 = 0;
        v4 = 0;
        v5 = 2147483647;
        v6 = v11.length;
        v7 = 0;
        if (v7 >= v6) goto L_0080;
        v8 = v0[v11];
        // interface: androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor.getWeight -> int
        result = androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor.getWeight(v13, v8);
        v9 = result;
        v9 -= v0;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v9);
        v9 = result;
        v9 = v9 * 2;
        // interface: androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor.isItalic -> boolean
        result = androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor.isItalic(v13, v8);
        v10 = result;
        if (v10 != v1) goto L_006a;
        v10 = 0;
        goto L_006c;
        v10 = 1;
        v9 += v10;
        if (v4 == null) goto L_0076;
        if (v5 <= v9) goto L_007a;
        v4 = v8;
        v5 = v9;
        v7 = v7 + 1;
        goto L_003c;
        return v4;
    }

    public int getPaddingLeft() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        // direct: androidx.core.graphics.TypefaceCompatBaseImpl.findBestEntry -> androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry
        result = androidx.core.graphics.TypefaceCompatBaseImpl.findBestEntry(v3, v5, v7);
        v0 = result;
        if (v0 != null) goto L_0024;
        v1 = 0;
        return v1;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getResourceId -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getResourceId(v0);
        v1 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getFileName -> java.lang.String
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getFileName(v0);
        v2 = result;
        // static: androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(v4, v6, v1, v2, v7);
        v1 = result;
        return v1;
    }

    public int getPaddingRight() {
        v5 = this;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v0 = v8.length;
        v1 = 0;
        v2 = 1;
        if (v0 >= v2) goto L_0020;
        return v1;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl.findBestInfo -> androidx.core.provider.FontsContractCompat$FontInfo
        result = androidx.core.graphics.TypefaceCompatBaseImpl.findBestInfo(v5, v8, v9);
        v0 = result;
        v2 = 0;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v6);
        v3 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getUri -> android.net.Uri
        result = androidx.core.provider.FontsContractCompat$FontInfo.getUri(v0);
        v4 = result;
        // virtual: android.content.ContentResolver.openInputStream -> java.io.InputStream
        result = android.content.ContentResolver.openInputStream(v3, v4);
        v3 = result;
        v2 = v3;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl.createFromInputStream -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatBaseImpl.createFromInputStream(v5, v6, v2);
        v1 = result;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v2);
        return v1;
        v1 = exception;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v2);
        throw v1;
        v3 = exception;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v2);
        return v1;
    }

    protected int getPaddingTop() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // static: androidx.core.graphics.TypefaceCompatUtil.getTempFile -> java.io.File
        result = androidx.core.graphics.TypefaceCompatUtil.getTempFile(v4);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_001c;
        return v1;
        // static: androidx.core.graphics.TypefaceCompatUtil.copyToFile -> boolean
        result = androidx.core.graphics.TypefaceCompatUtil.copyToFile(v0, v5);
        v2 = result;
        if (v2 != null) goto L_0032;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v2 = result;
        // static: android.graphics.Typeface.createFromFile -> android.graphics.Typeface
        result = android.graphics.Typeface.createFromFile(v2);
        v1 = result;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
        v1 = exception;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        throw v1;
        v2 = exception;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
    }

    public boolean isSingleLine() {
        v3 = this;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        // static: androidx.core.graphics.TypefaceCompatUtil.getTempFile -> java.io.File
        result = androidx.core.graphics.TypefaceCompatUtil.getTempFile(v4);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0028;
        return v1;
        // static: androidx.core.graphics.TypefaceCompatUtil.copyToFile -> boolean
        result = androidx.core.graphics.TypefaceCompatUtil.copyToFile(v0, v5, v6);
        v2 = result;
        if (v2 != null) goto L_003e;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v2 = result;
        // static: android.graphics.Typeface.createFromFile -> android.graphics.Typeface
        result = android.graphics.Typeface.createFromFile(v2);
        v1 = result;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
        v1 = exception;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        throw v1;
        v2 = exception;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
    }

    protected void onFinishInflate() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.core.graphics.TypefaceCompatBaseImpl$1();
        v0 = /* new androidx.core.graphics.TypefaceCompatBaseImpl$1(v1); */ androidx.core.graphics.TypefaceCompatBaseImpl$1.<init>(v0, v1);
        // static: androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont -> java.lang.Object
        result = androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(v2, v3, v0);
        v0 = result;
        v0 = (androidx.core.provider.FontsContractCompat$FontInfo) v0;
        return v0;
    }

}

// --- Inner/Anonymous class: TypefaceCompatBaseImpl$StyleExtractor ---
// Decompiled from: Landroidx/core/graphics/TypefaceCompatBaseImpl$StyleExtractor;
 interface TypefaceCompatBaseImpl$StyleExtractor {


    public abstract int getWeight(java.lang.Object p0);

    public abstract boolean isItalic(java.lang.Object p0);

}

// --- Inner/Anonymous class: TypefaceCompatBaseImpl$1 ---
// Decompiled from: Landroidx/core/graphics/TypefaceCompatBaseImpl$1;
 class TypefaceCompatBaseImpl$1 implements androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor {


    // --- Instance Fields ---
    final androidx.core.graphics.TypefaceCompatBaseImpl this$0;

     void 1(androidx.core.graphics.TypefaceCompatBaseImpl p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.core.graphics.TypefaceCompatBaseImpl
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void setExpandedTextColor(android.content.res.ColorStateList p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getWeight -> int
        result = androidx.core.provider.FontsContractCompat$FontInfo.getWeight(v2);
        v0 = result;
        return v0;
    }

    public void setExpandedTextGravity(int p0) {
        v0 = this;
        v1 = p0;
        v1 = (androidx.core.provider.FontsContractCompat$FontInfo) v0;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl$1.getWeight -> int
        result = androidx.core.graphics.TypefaceCompatBaseImpl$1.getWeight(v0, v1);
        v1 = result;
        return v1;
    }

    public void setExpandedTextSize(float p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.isItalic -> boolean
        result = androidx.core.provider.FontsContractCompat$FontInfo.isItalic(v2);
        v0 = result;
        return v0;
    }

    public void setExpandedTypeface(android.graphics.Typeface p0) {
        v0 = this;
        v1 = p0;
        v1 = (androidx.core.provider.FontsContractCompat$FontInfo) v0;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl$1.isItalic -> boolean
        result = androidx.core.graphics.TypefaceCompatBaseImpl$1.isItalic(v0, v1);
        v1 = result;
        return v1;
    }

}

// --- Inner/Anonymous class: TypefaceCompatBaseImpl$2 ---
// Decompiled from: Landroidx/core/graphics/TypefaceCompatBaseImpl$2;
 class TypefaceCompatBaseImpl$2 implements androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor {


    // --- Instance Fields ---
    final androidx.core.graphics.TypefaceCompatBaseImpl this$0;

     void 2(androidx.core.graphics.TypefaceCompatBaseImpl p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.core.graphics.TypefaceCompatBaseImpl
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void setTypefaces(android.graphics.Typeface p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getWeight -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getWeight(v2);
        v0 = result;
        return v0;
    }

    static {
        v0 = v5;
        v1 = v6;
        v1 = (androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) v0;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl$2.getWeight -> int
        result = androidx.core.graphics.TypefaceCompatBaseImpl$2.getWeight(v0, v1);
        v1 = result;
        return v1;
    }

    public void 2() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.isItalic -> boolean
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.isItalic(v2);
        v0 = result;
        return v0;
    }

    public void getDescendantRect(android.view.ViewGroup p0, android.view.View p1, android.graphics.Rect p2) {
        v0 = this;
        v1 = p0;
        v1 = (androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) v0;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl$2.isItalic -> boolean
        result = androidx.core.graphics.TypefaceCompatBaseImpl$2.isItalic(v0, v1);
        v1 = result;
        return v1;
    }

}
