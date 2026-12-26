package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatCheckBox;
public class AppCompatCheckBox extends android.widget.CheckBox implements androidx.core.widget.TintableCompoundButton {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatCompoundButtonHelper mCompoundButtonHelper;

    public void AppCompatCheckBox(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatCheckBox(v2, v0); */ androidx.appcompat.widget.AppCompatCheckBox.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatCheckBox(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.checkboxStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatCheckBox(v2, v3, v0); */ androidx.appcompat.widget.AppCompatCheckBox.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatCheckBox(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.CheckBox(v0, v3, v4); */ android.widget.CheckBox.<init>(v1, v0, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatCompoundButtonHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatCompoundButtonHelper(v1); */ androidx.appcompat.widget.AppCompatCompoundButtonHelper.<init>(v0, v1);
        v1.mCompoundButtonHelper = v0; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.loadFromAttributes(v0, v3, v4);
        return;
    }

    public void performLowMemory() {
        v2 = this;
        // super: android.widget.CheckBox.getCompoundPaddingLeft -> int
        result = android.widget.CheckBox.getCompoundPaddingLeft(v2);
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

    public void performOptionsMenuClosed(android.view.Menu p0) {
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

    public void performPause() {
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

    public void requestPermissions(java.lang.String[] p0, int p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.AppCompatCheckBox.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatCheckBox.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.AppCompatCheckBox.setButtonDrawable(v1, v0);
        return;
    }

    public androidx.fragment.app.FragmentActivity requireActivity() {
        v1 = this;
        v2 = v7;
        android.widget.CheckBox.setButtonDrawable(v1, v2);
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.onSetButtonDrawable(v0);
        return;
    }

    public void setHasOptionsMenu(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.setSupportButtonTintList(v0, v2);
        return;
    }

    public void setHideReplaced(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCompoundButtonHelper; // androidx.appcompat.widget.AppCompatCompoundButtonHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.setSupportButtonTintMode(v0, v2);
        return;
    }

}
