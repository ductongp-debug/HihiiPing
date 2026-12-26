package com.google.android.material.textfield;

// Decompiled from: Lcom/google/android/material/textfield/TextInputEditText;
public class TextInputEditText extends androidx.appcompat.widget.AppCompatEditText {


    public void TextInputEditText(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.textfield.TextInputEditText(v2, v0); */ com.google.android.material.textfield.TextInputEditText.<init>(v1, v2, v0);
        return;
    }

    public void TextInputEditText(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.editTextStyle; // static int
        v1 = /* new com.google.android.material.textfield.TextInputEditText(v2, v3, v0); */ com.google.android.material.textfield.TextInputEditText.<init>(v1, v2, v3, v0);
        return;
    }

    public void TextInputEditText(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new androidx.appcompat.widget.AppCompatEditText(v1, v2, v3); */ androidx.appcompat.widget.AppCompatEditText.<init>(v0, v1, v2, v3);
        return;
    }

    private java.lang.CharSequence getHintFromLayout() {
        v2 = this;
        // direct: com.google.android.material.textfield.TextInputEditText.getTextInputLayout -> com.google.android.material.textfield.TextInputLayout
        result = com.google.android.material.textfield.TextInputEditText.getTextInputLayout(v2);
        v0 = result;
        if (v0 == null) goto L_001c;
        // virtual: com.google.android.material.textfield.TextInputLayout.getHint -> java.lang.CharSequence
        result = com.google.android.material.textfield.TextInputLayout.getHint(v0);
        v1 = result;
        goto L_001e;
        v1 = 0;
        return v1;
    }

    private com.google.android.material.textfield.TextInputLayout getTextInputLayout() {
        v2 = this;
        // virtual: com.google.android.material.textfield.TextInputEditText.getParent -> android.view.ViewParent
        result = com.google.android.material.textfield.TextInputEditText.getParent(v2);
        v0 = result;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_0030;
        v1 = (v0 instanceof com.google.android.material.textfield.TextInputLayout) ? 1 : 0;
        if (v1 == null) goto L_0024;
        v1 = v0;
        v1 = (com.google.android.material.textfield.TextInputLayout) v0;
        return v1;
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v0);
        v0 = result;
        goto L_000c;
        v1 = 0;
        return v1;
    }

    public void method_42753() {
        v2 = this;
        // direct: com.google.android.material.textfield.TextInputEditText.getTextInputLayout -> com.google.android.material.textfield.TextInputLayout
        result = com.google.android.material.textfield.TextInputEditText.getTextInputLayout(v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        // virtual: com.google.android.material.textfield.TextInputLayout.isProvidingHint -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isProvidingHint(v0);
        v1 = result;
        if (v1 == null) goto L_0026;
        // virtual: com.google.android.material.textfield.TextInputLayout.getHint -> java.lang.CharSequence
        result = com.google.android.material.textfield.TextInputLayout.getHint(v0);
        v1 = result;
        return v1;
        // super: androidx.appcompat.widget.AppCompatEditText.getHint -> java.lang.CharSequence
        result = androidx.appcompat.widget.AppCompatEditText.getHint(v2);
        v1 = result;
        return v1;
    }

    public void method_42757() {
        v2 = this;
        v3 = v8;
        // super: androidx.appcompat.widget.AppCompatEditText.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = androidx.appcompat.widget.AppCompatEditText.onCreateInputConnection(v2, v3);
        v0 = result;
        if (v0 == null) goto L_0028;
        v1 = v3.hintText; // java.lang.CharSequence
        if (v1 != null) goto L_0028;
        // direct: com.google.android.material.textfield.TextInputEditText.getHintFromLayout -> java.lang.CharSequence
        result = com.google.android.material.textfield.TextInputEditText.getHintFromLayout(v2);
        v1 = result;
        v3.hintText = v1; // java.lang.CharSequence
        return v0;
    }

}
