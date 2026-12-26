package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/WindowCallbackWrapper;
public class WindowCallbackWrapper implements android.view.Window$Callback {


    // --- Instance Fields ---
    final android.view.Window$Callback mWrapped;

    public void WindowCallbackWrapper(android.view.Window$Callback p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        if (v3 == null) goto L_0018;
        v2.mWrapped = v3; // android.view.Window$Callback
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Window callback may not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchGenericMotionEvent -> boolean
        result = android.view.Window$Callback.dispatchGenericMotionEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public void WindowCallbackWrapper() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchKeyEvent -> boolean
        result = android.view.Window$Callback.dispatchKeyEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public android.graphics.Typeface createFromFamiliesWithDefault(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchKeyShortcutEvent -> boolean
        result = android.view.Window$Callback.dispatchKeyShortcutEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public java.lang.reflect.Method obtainCreateFromFamiliesWithDefaultMethod(java.lang.Class p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchPopulateAccessibilityEvent -> boolean
        result = android.view.Window$Callback.dispatchPopulateAccessibilityEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public void WindowCallbackWrapper(androidx.core.graphics.TypefaceCompatBaseImpl p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchTouchEvent -> boolean
        result = android.view.Window$Callback.dispatchTouchEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public int getWeight(androidx.core.provider.FontsContractCompat$FontInfo p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchTrackballEvent -> boolean
        result = android.view.Window$Callback.dispatchTrackballEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public int getWeight(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onActionModeFinished(v0, v2);
        return;
    }

    public boolean isItalic(androidx.core.provider.FontsContractCompat$FontInfo p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onActionModeStarted(v0, v2);
        return;
    }

    public boolean isItalic(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onAttachedToWindow(v0);
        return;
    }

    public void WindowCallbackWrapper(androidx.core.graphics.TypefaceCompatBaseImpl p0) {
        v1 = this;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onContentChanged(v0);
        return;
    }

    public int getWeight(androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onCreatePanelMenu -> boolean
        result = android.view.Window$Callback.onCreatePanelMenu(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public int getWeight(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onCreatePanelView -> android.view.View
        result = android.view.Window$Callback.onCreatePanelView(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean isItalic(androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry p0) {
        v1 = this;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onDetachedFromWindow(v0);
        return;
    }

    public boolean isItalic(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onMenuItemSelected -> boolean
        result = android.view.Window$Callback.onMenuItemSelected(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public int getWeight(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onMenuOpened -> boolean
        result = android.view.Window$Callback.onMenuOpened(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public boolean isItalic(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onPanelClosed(v0, v2, v3);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onPointerCaptureChanged(v0, v2);
        return;
    }

    public void WindowCallbackWrapper() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onPreparePanel -> boolean
        result = android.view.Window$Callback.onPreparePanel(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context p0, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry p1, android.content.res.Resources p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onProvideKeyboardShortcuts(v0, v2, v3, v4);
        return;
    }

    public android.graphics.Typeface createFromFontInfo(android.content.Context p0, android.os.CancellationSignal p1, androidx.core.provider.FontsContractCompat$FontInfo[] p2, int p3) {
        v1 = this;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onSearchRequested -> boolean
        result = android.view.Window$Callback.onSearchRequested(v0);
        v0 = result;
        return v0;
    }

    public android.graphics.Typeface createFromInputStream(android.content.Context p0, java.io.InputStream p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onSearchRequested -> boolean
        result = android.view.Window$Callback.onSearchRequested(v0, v2);
        v0 = result;
        return v0;
    }

    public android.graphics.Typeface createFromResourcesFontFile(android.content.Context p0, android.content.res.Resources p1, int p2, java.lang.String p3, int p4) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onWindowAttributesChanged(v0, v2);
        return;
    }

    public androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry findBestEntry(androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        android.view.Window$Callback.onWindowFocusChanged(v0, v2);
        return;
    }

    public java.lang.Object findBestFont(java.lang.Object[] p0, int p1, androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onWindowStartingActionMode -> android.view.ActionMode
        result = android.view.Window$Callback.onWindowStartingActionMode(v0, v2);
        v0 = result;
        return v0;
    }

    public androidx.core.provider.FontsContractCompat$FontInfo findBestInfo(androidx.core.provider.FontsContractCompat$FontInfo[] p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mWrapped; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onWindowStartingActionMode -> android.view.ActionMode
        result = android.view.Window$Callback.onWindowStartingActionMode(v0, v2, v3);
        v0 = result;
        return v0;
    }

}
