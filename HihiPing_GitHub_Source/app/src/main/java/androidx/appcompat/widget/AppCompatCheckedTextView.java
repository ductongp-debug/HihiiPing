package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatCheckedTextView;
public class AppCompatCheckedTextView extends android.widget.CheckedTextView {

    // --- Static Fields ---
    private static final int[] TINT_ATTRS;

    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatTextHelper mTextHelper;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843016;
        v0[v0] = v2;
        androidx.appcompat.widget.AppCompatCheckedTextView.TINT_ATTRS = v0; // static int[]
        return;
    }

    public void AppCompatCheckedTextView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatCheckedTextView(v2, v0); */ androidx.appcompat.widget.AppCompatCheckedTextView.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatCheckedTextView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 16843720;
        v1 = /* new androidx.appcompat.widget.AppCompatCheckedTextView(v2, v3, v0); */ androidx.appcompat.widget.AppCompatCheckedTextView.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatCheckedTextView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v4);
        v0 = result;
        v3 = /* new android.widget.CheckedTextView(v0, v5, v6); */ android.widget.CheckedTextView.<init>(v3, v0, v5, v6);
        v0 = new androidx.appcompat.widget.AppCompatTextHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatTextHelper(v3); */ androidx.appcompat.widget.AppCompatTextHelper.<init>(v0, v3);
        v3.mTextHelper = v0; // androidx.appcompat.widget.AppCompatTextHelper
        androidx.appcompat.widget.AppCompatTextHelper.loadFromAttributes(v0, v5, v6);
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        // virtual: androidx.appcompat.widget.AppCompatCheckedTextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatCheckedTextView.getContext(v3);
        v0 = result;
        v1 = androidx.appcompat.widget.AppCompatCheckedTextView.TINT_ATTRS; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v5, v1, v6, v2);
        v0 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v2);
        v1 = result;
        androidx.appcompat.widget.AppCompatCheckedTextView.setCheckMarkDrawable(v3, v1);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

    protected android.view.View dispatchFragmentsOnCreateView(android.view.View p0, java.lang.String p1, android.content.Context p2, android.util.AttributeSet p3) {
        v1 = this;
        android.widget.CheckedTextView.drawableStateChanged(v1);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        return;
    }

    public void dump(java.lang.String p0, java.io.FileDescriptor p1, java.io.PrintWriter p2, java.lang.String[] p3) {
        v1 = this;
        v2 = p0;
        // super: android.widget.CheckedTextView.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = android.widget.CheckedTextView.onCreateInputConnection(v1, v2);
        v0 = result;
        // static: androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(v0, v2, v1);
        v0 = result;
        return v0;
    }

    public android.view.View findViewById(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.AppCompatCheckedTextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatCheckedTextView.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.AppCompatCheckedTextView.setCheckMarkDrawable(v1, v0);
        return;
    }

    public java.lang.Object getLastCustomNonConfigurationInstance() {
        v1 = this;
        v2 = v7;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.CheckedTextView.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

    public java.lang.Object getLastNonConfigurationInstance() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        android.widget.CheckedTextView.setTextAppearance(v1, v2, v3);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.AppCompatTextHelper.onSetTextAppearance(v0, v2, v3);
        return;
    }

}
