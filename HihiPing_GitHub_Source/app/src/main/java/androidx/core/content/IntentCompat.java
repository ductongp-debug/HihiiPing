package androidx.core.content;

// Decompiled from: Landroidx/core/content/IntentCompat;
public final class IntentCompat {

    // --- Static Fields ---
    public static java.lang.String CATEGORY_LEANBACK_LAUNCHER;
    public static java.lang.String EXTRA_HTML_TEXT;
    public static java.lang.String EXTRA_START_PLAYBACK;

    static {
        v0 = "android.intent.category.LEANBACK_LAUNCHER";
        androidx.core.content.IntentCompat.CATEGORY_LEANBACK_LAUNCHER = v0; // static java.lang.String
        v0 = "android.intent.extra.HTML_TEXT";
        androidx.core.content.IntentCompat.EXTRA_HTML_TEXT = v0; // static java.lang.String
        v0 = "android.intent.extra.START_PLAYBACK";
        androidx.core.content.IntentCompat.EXTRA_START_PLAYBACK = v0; // static java.lang.String
        return;
    }

    private void IntentCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.Intent makeMainSelectorActivity(java.lang.String p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        if (v0 < v1) goto L_001e;
        // static: android.content.Intent.makeMainSelectorActivity -> android.content.Intent
        result = android.content.Intent.makeMainSelectorActivity(v2, v3);
        v0 = result;
        return v0;
        v0 = new android.content.Intent();
        v0 = /* new android.content.Intent(v2); */ android.content.Intent.<init>(v0, v2);
        // virtual: android.content.Intent.addCategory -> android.content.Intent
        result = android.content.Intent.addCategory(v0, v3);
        return v0;
    }

}
