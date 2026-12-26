package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatRadioButton;
public class AppCompatRadioButton extends android.widget.RadioButton implements androidx.core.widget.TintableCompoundButton {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatCompoundButtonHelper mCompoundButtonHelper;
    private final androidx.appcompat.widget.AppCompatTextHelper mTextHelper;

    public void AppCompatRadioButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatRadioButton(v2, v0); */ androidx.appcompat.widget.AppCompatRadioButton.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatRadioButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.radioButtonStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatRadioButton(v2, v3, v0); */ androidx.appcompat.widget.AppCompatRadioButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatRadioButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.RadioButton(v0, v3, v4); */ android.widget.RadioButton.<init>(v1, v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatCompoundButtonHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatCompoundButtonHelper(v1); */ androidx.appcompat.widget.AppCompatCompoundButtonHelper.<init>(v0, v1);
        v1.mCompoundButtonHelper = v0; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.loadFromAttributes(v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatTextHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatTextHelper(v1); */ androidx.appcompat.widget.AppCompatTextHelper.<init>(v0, v1);
        v1.mTextHelper = v0; // androidx.appcompat.widget.AppCompatTextHelper
        androidx.appcompat.widget.AppCompatTextHelper.loadFromAttributes(v0, v3, v4);
        return;
    }

    public void removeRedundantOperationsAndExecute(java.util.ArrayList p0, java.util.ArrayList p1) {
        v2 = this;
        // super: android.widget.RadioButton.getCompoundPaddingLeft -> int
        result = android.widget.RadioButton.getCompoundPaddingLeft(v2);
        v0 = result;
        v1 = v2.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v1 == null) goto L_001e;
        // virtual: androidx.appcompat.widget.AppCompatCompoundButtonHelper.getCompoundPaddingLeft -> int
        result = androidx.appcompat.widget.AppCompatCompoundButtonHelper.getCompoundPaddingLeft(v1, v0);
        v1 = result;
        goto L_0020;
        v1 = v0;
        return v1;
    }

    public void restoreAllState(android.os.Parcelable p0, androidx.fragment.app.FragmentManagerNonConfig p1) {
        v1 = this;
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatCompoundButtonHelper.getSupportButtonTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatCompoundButtonHelper.getSupportButtonTintList(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public androidx.fragment.app.FragmentManagerNonConfig retainNonConfig() {
        v1 = this;
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatCompoundButtonHelper.getSupportButtonTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatCompoundButtonHelper.getSupportButtonTintMode(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int reverseTransit(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.AppCompatRadioButton.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatRadioButton.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.AppCompatRadioButton.setButtonDrawable(v1, v0);
        return;
    }

    public android.os.Parcelable saveAllState() {
        v1 = this;
        v2 = v7;
        android.widget.RadioButton.setButtonDrawable(v1, v2);
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.onSetButtonDrawable(v0);
        return;
    }

    public android.os.Bundle saveFragmentBasicState(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.setSupportButtonTintList(v0, v2);
        return;
    }

    public androidx.fragment.app.Fragment$SavedState saveFragmentInstanceState(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.setSupportButtonTintMode(v0, v2);
        return;
    }

}
