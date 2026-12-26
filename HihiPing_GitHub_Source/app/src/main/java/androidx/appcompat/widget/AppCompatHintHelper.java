package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatHintHelper;
 class AppCompatHintHelper {


    private void AppCompatHintHelper() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.InputConnection p0, android.view.inputmethod.EditorInfo p1, android.view.View p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        if (v2 == null) goto L_004e;
        v0 = v3.hintText; // java.lang.CharSequence
        if (v0 != null) goto L_004e;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_004e;
        v1 = (v0 instanceof androidx.appcompat.widget.WithHint) ? 1 : 0;
        if (v1 == null) goto L_0044;
        v1 = v0;
        v1 = (androidx.appcompat.widget.WithHint) v0;
        // interface: androidx.appcompat.widget.WithHint.getHint -> java.lang.CharSequence
        result = androidx.appcompat.widget.WithHint.getHint(v1);
        v1 = result;
        v3.hintText = v1; // java.lang.CharSequence
        goto L_004e;
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v0);
        v0 = result;
        goto L_0020;
        return v2;
    }

}
