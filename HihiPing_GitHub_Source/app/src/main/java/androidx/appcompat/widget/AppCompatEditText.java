package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatEditText;
public class AppCompatEditText extends android.widget.EditText implements androidx.core.view.TintableBackgroundView {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
    private final androidx.appcompat.widget.AppCompatTextHelper mTextHelper;

    public void AppCompatEditText(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatEditText(v2, v0); */ androidx.appcompat.widget.AppCompatEditText.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatEditText(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.editTextStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatEditText(v2, v3, v0); */ androidx.appcompat.widget.AppCompatEditText.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatEditText(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.EditText(v0, v3, v4); */ android.widget.EditText.<init>(v1, v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatBackgroundHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatBackgroundHelper(v1); */ androidx.appcompat.widget.AppCompatBackgroundHelper.<init>(v0, v1);
        v1.mBackgroundTintHelper = v0; // androidx.appcompat.widget.AppCompatBackgroundHelper
        androidx.appcompat.widget.AppCompatBackgroundHelper.loadFromAttributes(v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatTextHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatTextHelper(v1); */ androidx.appcompat.widget.AppCompatTextHelper.<init>(v0, v1);
        v1.mTextHelper = v0; // androidx.appcompat.widget.AppCompatTextHelper
        androidx.appcompat.widget.AppCompatTextHelper.loadFromAttributes(v0, v3, v4);
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        return;
    }

    protected void onRequestPermissionsFromFragment(androidx.fragment.app.Fragment p0, java.lang.String[] p1, int p2) {
        v1 = this;
        android.widget.EditText.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        return;
    }

    public boolean onShouldShowRequestPermissionRationale(java.lang.String p0) {
        v1 = this;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void onStartActivityFromFragment(androidx.fragment.app.Fragment p0, android.content.Intent p1, int p2) {
        v1 = this;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintMode(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void onStartActivityFromFragment(androidx.fragment.app.Fragment p0, android.content.Intent p1, int p2, android.os.Bundle p3) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        // super: android.widget.EditText.getText -> android.text.Editable
        result = android.widget.EditText.getText(v2);
        v0 = result;
        return v0;
        // super: android.widget.EditText.getEditableText -> android.text.Editable
        result = android.widget.EditText.getEditableText(v2);
        v0 = result;
        return v0;
    }

    public void onStartIntentSenderFromFragment(androidx.fragment.app.Fragment p0, android.content.IntentSender p1, int p2, android.content.Intent p3, int p4, int p5, int p6, android.os.Bundle p7) {
        v1 = this;
        // virtual: androidx.appcompat.widget.AppCompatEditText.getText -> android.text.Editable
        result = androidx.appcompat.widget.AppCompatEditText.getText(v1);
        v0 = result;
        return v0;
    }

    public void onSupportInvalidateOptionsMenu() {
        v1 = this;
        v2 = v7;
        // super: android.widget.EditText.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = android.widget.EditText.onCreateInputConnection(v1, v2);
        v0 = result;
        // static: androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(v0, v2, v1);
        v0 = result;
        return v0;
    }

    public java.lang.CharSequence getBreadCrumbShortTitle() {
        v1 = this;
        v2 = v7;
        android.widget.EditText.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public int getBreadCrumbShortTitleRes() {
        v1 = this;
        v2 = v7;
        android.widget.EditText.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public java.lang.CharSequence getBreadCrumbTitle() {
        v1 = this;
        v2 = v7;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.EditText.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

    public int getBreadCrumbTitleRes() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public int getId() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

    public java.lang.String getName() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        android.widget.EditText.setTextAppearance(v1, v2, v3);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.AppCompatTextHelper.onSetTextAppearance(v0, v2, v3);
        return;
    }

}
