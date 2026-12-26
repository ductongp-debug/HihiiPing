package androidx.core.view.inputmethod;

// Decompiled from: Landroidx/core/view/inputmethod/EditorInfoCompat;
public final class EditorInfoCompat {

    // --- Static Fields ---
    private static java.lang.String CONTENT_MIME_TYPES_KEY;
    private static final java.lang.String[] EMPTY_STRING_ARRAY;
    public static final int IME_FLAG_FORCE_ASCII;
    public static final int IME_FLAG_NO_PERSONALIZED_LEARNING;

    static {
        v0 = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
        androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES_KEY = v0; // static java.lang.String
        v0 = 0;
        v0 = new java.lang.String[v0];
        androidx.core.view.inputmethod.EditorInfoCompat.EMPTY_STRING_ARRAY = v0; // static java.lang.String[]
        return;
    }

    public void EditorInfoCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.lang.String[] getContentMimeTypes(android.view.inputmethod.EditorInfo p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        if (v0 < v1) goto L_0022;
        v0 = v2.contentMimeTypes; // java.lang.String[]
        if (v0 == null) goto L_001c;
        v1 = v0;
        goto L_0020;
        v1 = androidx.core.view.inputmethod.EditorInfoCompat.EMPTY_STRING_ARRAY; // static java.lang.String[]
        return v1;
        v0 = v2.extras; // android.os.Bundle
        if (v0 != null) goto L_0030;
        v0 = androidx.core.view.inputmethod.EditorInfoCompat.EMPTY_STRING_ARRAY; // static java.lang.String[]
        return v0;
        v0 = v2.extras; // android.os.Bundle
        v1 = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
        // virtual: android.os.Bundle.getStringArray -> java.lang.String[]
        result = android.os.Bundle.getStringArray(v0, v1);
        v0 = result;
        if (v0 == null) goto L_004a;
        v1 = v0;
        goto L_004e;
        v1 = androidx.core.view.inputmethod.EditorInfoCompat.EMPTY_STRING_ARRAY; // static java.lang.String[]
        return v1;
    }

    public static void setContentMimeTypes(android.view.inputmethod.EditorInfo p0, java.lang.String[] p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        if (v0 < v1) goto L_001a;
        v2.contentMimeTypes = v3; // java.lang.String[]
        goto L_0040;
        v0 = v2.extras; // android.os.Bundle
        if (v0 != null) goto L_0030;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        v2.extras = v0; // android.os.Bundle
        v0 = v2.extras; // android.os.Bundle
        v1 = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
        android.os.Bundle.putStringArray(v0, v1, v3);
        return;
    }

}
