package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatButton;
public class AppCompatButton extends android.widget.Button implements androidx.core.view.TintableBackgroundView, androidx.core.widget.AutoSizeableTextView {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
    private final androidx.appcompat.widget.AppCompatTextHelper mTextHelper;

    public void AppCompatButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatButton(v2, v0); */ androidx.appcompat.widget.AppCompatButton.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.buttonStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatButton(v2, v3, v0); */ androidx.appcompat.widget.AppCompatButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.Button(v0, v3, v4); */ android.widget.Button.<init>(v1, v0, v3, v4);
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

    protected void instantiateChildFragmentManager() {
        v1 = this;
        android.widget.Button.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        return;
    }

    public boolean isAdded() {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.Button.getAutoSizeMaxTextSize -> int
        result = android.widget.Button.getAutoSizeMaxTextSize(v1);
        v0 = result;
        return v0;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeMaxTextSize -> int
        result = androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeMaxTextSize(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public boolean isDetached() {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.Button.getAutoSizeMinTextSize -> int
        result = android.widget.Button.getAutoSizeMinTextSize(v1);
        v0 = result;
        return v0;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeMinTextSize -> int
        result = androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeMinTextSize(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public boolean isHidden() {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.Button.getAutoSizeStepGranularity -> int
        result = android.widget.Button.getAutoSizeStepGranularity(v1);
        v0 = result;
        return v0;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeStepGranularity -> int
        result = androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeStepGranularity(v0);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public boolean isHideReplaced() {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.Button.getAutoSizeTextAvailableSizes -> int[]
        result = android.widget.Button.getAutoSizeTextAvailableSizes(v1);
        v0 = result;
        return v0;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeTextAvailableSizes -> int[]
        result = androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeTextAvailableSizes(v0);
        v0 = result;
        return v0;
        v0 = 0;
        v0 = new int[v0];
        return v0;
    }

    public boolean isInBackStack() {
        v3 = this;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        v1 = 0;
        if (v0 == null) goto L_0020;
        // super: android.widget.Button.getAutoSizeTextType -> int
        result = android.widget.Button.getAutoSizeTextType(v3);
        v0 = result;
        v2 = 1;
        if (v0 != v2) goto L_001e;
        v1 = 1;
        return v1;
        v0 = v3.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0032;
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeTextType -> int
        result = androidx.appcompat.widget.AppCompatTextHelper.getAutoSizeTextType(v0);
        v0 = result;
        return v0;
        return v1;
    }

    public boolean isInLayout() {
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

    public boolean isMenuVisible() {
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

    public boolean isRemoving() {
        v1 = this;
        v2 = v7;
        android.widget.Button.onInitializeAccessibilityEvent(v1, v2);
        v0 = android.widget.Button.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setClassName(v2, v0);
        return;
    }

    public boolean isResumed() {
        v1 = this;
        v2 = v7;
        android.widget.Button.onInitializeAccessibilityNodeInfo(v1, v2);
        v0 = android.widget.Button.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityNodeInfo.setClassName(v2, v0);
        return;
    }

    protected boolean isStateSaved() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        android.widget.Button.onLayout(v6, v7, v8, v9, v10, v11);
        v0 = v6.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0036;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        androidx.appcompat.widget.AppCompatTextHelper.onLayout(v0, v1, v2, v3, v4, v5);
        return;
    }

    protected boolean isVisible() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        android.widget.Button.onTextChanged(v1, v2, v3, v4, v5);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0044;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 != null) goto L_0044;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        // virtual: androidx.appcompat.widget.AppCompatTextHelper.isAutoSizeEnabled -> boolean
        result = androidx.appcompat.widget.AppCompatTextHelper.isAutoSizeEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        androidx.appcompat.widget.AppCompatTextHelper.autoSizeText(v0);
        return;
    }

    public void noteStateNotSaved() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0024;
        android.widget.Button.setAutoSizeTextTypeUniformWithConfiguration(v1, v2, v3, v4, v5);
        goto L_0032;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0032;
        androidx.appcompat.widget.AppCompatTextHelper.setAutoSizeTextTypeUniformWithConfiguration(v0, v2, v3, v4, v5);
        return;
    }

    public void onActivityCreated(android.os.Bundle p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_001c;
        android.widget.Button.setAutoSizeTextTypeUniformWithPresetSizes(v1, v2, v3);
        goto L_002a;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_002a;
        androidx.appcompat.widget.AppCompatTextHelper.setAutoSizeTextTypeUniformWithPresetSizes(v0, v2, v3);
        return;
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        v1 = this;
        v2 = p0;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0018;
        android.widget.Button.setAutoSizeTextTypeWithDefaults(v1, v2);
        goto L_0026;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.setAutoSizeTextTypeWithDefaults(v0, v2);
        return;
    }

    public void onAttach(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        android.widget.Button.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public void onAttachFragment(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        android.widget.Button.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public void onConfigurationChanged(android.content.res.Configuration p0) {
        v1 = this;
        v2 = p0;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.Button.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

    public boolean onContextItemSelected(android.view.MenuItem p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatTextHelper.setAllCaps(v0, v2);
        return;
    }

    public void onCreate(android.os.Bundle p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public android.view.animation.Animation onCreateAnimation(int p0, boolean p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

    public android.animation.Animator onCreateAnimator(int p0, boolean p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        android.widget.Button.setTextAppearance(v1, v2, v3);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.AppCompatTextHelper.onSetTextAppearance(v0, v2, v3);
        return;
    }

    public void onCreateContextMenu(android.view.ContextMenu p0, android.view.View p1, android.view.ContextMenu$ContextMenuInfo p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.widget.AppCompatButton.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_001c;
        android.widget.Button.setTextSize(v1, v2, v3);
        goto L_002a;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_002a;
        androidx.appcompat.widget.AppCompatTextHelper.setTextSize(v0, v2, v3);
        return;
    }

}
