package com.google.android.material.resources;

// Decompiled from: Lcom/google/android/material/resources/TextAppearanceConfig;
public class TextAppearanceConfig {

    // --- Static Fields ---
    private static boolean shouldLoadFontSynchronously;

    public void TextAppearanceConfig() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void setShouldLoadFontSynchronously(boolean p0) {
        v0 = p0;
        com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously = v0; // static boolean
        return;
    }

    public static boolean shouldLoadFontSynchronously() {
        v0 = com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously; // static boolean
        return v0;
    }

}
