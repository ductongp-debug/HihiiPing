package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatMultiAutoCompleteTextView;
public class AppCompatMultiAutoCompleteTextView extends android.widget.MultiAutoCompleteTextView implements androidx.core.view.TintableBackgroundView {

    // --- Static Fields ---
    private static final int[] TINT_ATTRS;

    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
    private final androidx.appcompat.widget.AppCompatTextHelper mTextHelper;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843126;
        v0[v0] = v2;
        androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.TINT_ATTRS = v0; // static int[]
        return;
    }

    public void AppCompatMultiAutoCompleteTextView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView(v2, v0); */ androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatMultiAutoCompleteTextView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.autoCompleteTextViewStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView(v2, v3, v0); */ androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatMultiAutoCompleteTextView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v4);
        v0 = result;
        v3 = /* new android.widget.MultiAutoCompleteTextView(v0, v5, v6); */ android.widget.MultiAutoCompleteTextView.<init>(v3, v0, v5, v6);
        // virtual: androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.getContext(v3);
        v0 = result;
        v1 = androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.TINT_ATTRS; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v5, v1, v6, v2);
        v0 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v2);
        v1 = result;
        if (v1 == null) goto L_004e;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v2);
        v1 = result;
        androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.setDropDownBackgroundDrawable(v3, v1);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        v1 = new androidx.appcompat.widget.AppCompatBackgroundHelper();
        v1 = /* new androidx.appcompat.widget.AppCompatBackgroundHelper(v3); */ androidx.appcompat.widget.AppCompatBackgroundHelper.<init>(v1, v3);
        v3.mBackgroundTintHelper = v1; // androidx.appcompat.widget.AppCompatBackgroundHelper
        androidx.appcompat.widget.AppCompatBackgroundHelper.loadFromAttributes(v1, v5, v6);
        v1 = new androidx.appcompat.widget.AppCompatTextHelper();
        v1 = /* new androidx.appcompat.widget.AppCompatTextHelper(v3); */ androidx.appcompat.widget.AppCompatTextHelper.<init>(v1, v3);
        v3.mTextHelper = v1; // androidx.appcompat.widget.AppCompatTextHelper
        androidx.appcompat.widget.AppCompatTextHelper.loadFromAttributes(v1, v5, v6);
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v1);
        return;
    }

    protected void dispatchStop() {
        v1 = this;
        android.widget.MultiAutoCompleteTextView.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        return;
    }

    public void dump(java.lang.String p0, java.io.FileDescriptor p1, java.io.PrintWriter p2, java.lang.String[] p3) {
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

    public void endAnimatingAwayFragments() {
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

    public void enqueueAction(androidx.fragment.app.FragmentManagerImpl$OpGenerator p0, boolean p1) {
        v1 = this;
        v2 = p0;
        // super: android.widget.MultiAutoCompleteTextView.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = android.widget.MultiAutoCompleteTextView.onCreateInputConnection(v1, v2);
        v0 = result;
        // static: androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(v0, v2, v1);
        v0 = result;
        return v0;
    }

    public void ensureExecReady(boolean p0) {
        v1 = this;
        v2 = p0;
        android.widget.MultiAutoCompleteTextView.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public void ensureInflatedFragmentView(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        android.widget.MultiAutoCompleteTextView.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public void execSingleAction(androidx.fragment.app.FragmentManagerImpl$OpGenerator p0, boolean p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.setDropDownBackgroundDrawable(v1, v0);
        return;
    }

    public void executeOps(java.util.ArrayList p0, java.util.ArrayList p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public void executeOpsTogether(java.util.ArrayList p0, java.util.ArrayList p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

    public boolean executePendingTransactions() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        android.widget.MultiAutoCompleteTextView.setTextAppearance(v1, v2, v3);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.AppCompatTextHelper.onSetTextAppearance(v0, v2, v3);
        return;
    }

}
