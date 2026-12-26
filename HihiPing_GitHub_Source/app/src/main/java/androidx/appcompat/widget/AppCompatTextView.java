package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatTextView;
public class AppCompatTextView extends android.widget.TextView implements androidx.core.view.TintableBackgroundView, androidx.core.widget.AutoSizeableTextView {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatBackgroundHelper mBackgroundTintHelper;
    private java.util.concurrent.Future mPrecomputedTextFuture;
    private final androidx.appcompat.widget.AppCompatTextHelper mTextHelper;

    public void AppCompatTextView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v2, v0); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatTextView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 16842884;
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v2, v3, v0); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatTextView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v2);
        v0 = result;
        v1 = /* new android.widget.TextView(v0, v3, v4); */ android.widget.TextView.<init>(v1, v0, v3, v4);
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

    private void consumeTextFutureAndSetBlocking() {
        v2 = this;
        v0 = v2.mPrecomputedTextFuture; // java.util.concurrent.Future
        if (v0 == null) goto L_002e;
        v1 = 0;
        v2.mPrecomputedTextFuture = v1; // java.util.concurrent.Future
        // interface: java.util.concurrent.Future.get -> java.lang.Object
        result = java.util.concurrent.Future.get(v0);
        v1 = result;
        v1 = (androidx.core.text.PrecomputedTextCompat) v0;
        androidx.core.widget.TextViewCompat.setPrecomputedText(v2, v1);
        goto L_002e;
        v0 = exception;
        goto L_002e;
        v0 = exception;
        return;
    }

    protected void onDrawerStateChanged(int p0) {
        v1 = this;
        android.widget.TextView.drawableStateChanged(v1);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.AppCompatBackgroundHelper.applySupportBackgroundTint(v0);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.applyCompoundDrawablesTints(v0);
        return;
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p0) {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.TextView.getAutoSizeMaxTextSize -> int
        result = android.widget.TextView.getAutoSizeMaxTextSize(v1);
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

    public void setActionBarDescription(int p0) {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.TextView.getAutoSizeMinTextSize -> int
        result = android.widget.TextView.getAutoSizeMinTextSize(v1);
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

    public void setActionBarUpIndicator(android.graphics.drawable.Drawable p0, int p1) {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.TextView.getAutoSizeStepGranularity -> int
        result = android.widget.TextView.getAutoSizeStepGranularity(v1);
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

    public void setDrawerIndicatorEnabled(boolean p0) {
        v1 = this;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0016;
        // super: android.widget.TextView.getAutoSizeTextAvailableSizes -> int[]
        result = android.widget.TextView.getAutoSizeTextAvailableSizes(v1);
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

    public void setHomeAsUpIndicator(int p0) {
        v3 = this;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        v1 = 0;
        if (v0 == null) goto L_0020;
        // super: android.widget.TextView.getAutoSizeTextType -> int
        result = android.widget.TextView.getAutoSizeTextType(v3);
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

    public void setHomeAsUpIndicator(android.graphics.drawable.Drawable p0) {
        v1 = this;
        // static: androidx.core.widget.TextViewCompat.getFirstBaselineToTopHeight -> int
        result = androidx.core.widget.TextViewCompat.getFirstBaselineToTopHeight(v1);
        v0 = result;
        return v0;
    }

    public void syncState() {
        v1 = this;
        // static: androidx.core.widget.TextViewCompat.getLastBaselineToBottomHeight -> int
        result = androidx.core.widget.TextViewCompat.getLastBaselineToBottomHeight(v1);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatBackgroundHelper.getSupportBackgroundTintList(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void AppCompatTextView() {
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

    public boolean completeWakefulIntent(android.content.Intent p0) {
        v1 = this;
        androidx.appcompat.widget.AppCompatTextView.consumeTextFutureAndSetBlocking(v1);
        // super: android.widget.TextView.getText -> java.lang.CharSequence
        result = android.widget.TextView.getText(v1);
        v0 = result;
        return v0;
    }

    public android.content.ComponentName startWakefulService(android.content.Context p0, android.content.Intent p1) {
        v1 = this;
        // static: androidx.core.widget.TextViewCompat.getTextMetricsParams -> androidx.core.text.PrecomputedTextCompat$Params
        result = androidx.core.widget.TextViewCompat.getTextMetricsParams(v1);
        v0 = result;
        return v0;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        // super: android.widget.TextView.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = android.widget.TextView.onCreateInputConnection(v1, v2);
        v0 = result;
        // static: androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection -> android.view.inputmethod.InputConnection
        result = androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(v0, v2, v1);
        v0 = result;
        return v0;
    }

    protected void AppCompatTextView() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        android.widget.TextView.onLayout(v6, v7, v8, v9, v10, v11);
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

    protected void AppCompatTextView() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.appcompat.widget.AppCompatTextView.consumeTextFutureAndSetBlocking(v0);
        android.widget.TextView.onMeasure(v0, v1, v2);
        return;
    }

    protected void AppCompatTextView() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        android.widget.TextView.onTextChanged(v1, v2, v3, v4, v5);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0044;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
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

    public void AppCompatTextView() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0024;
        android.widget.TextView.setAutoSizeTextTypeUniformWithConfiguration(v1, v2, v3, v4, v5);
        goto L_0032;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0032;
        androidx.appcompat.widget.AppCompatTextHelper.setAutoSizeTextTypeUniformWithConfiguration(v0, v2, v3, v4, v5);
        return;
    }

    static {
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_001c;
        android.widget.TextView.setAutoSizeTextTypeUniformWithPresetSizes(v1, v2, v3);
        goto L_002a;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_002a;
        androidx.appcompat.widget.AppCompatTextHelper.setAutoSizeTextTypeUniformWithPresetSizes(v0, v2, v3);
        return;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_0018;
        android.widget.TextView.setAutoSizeTextTypeWithDefaults(v1, v2);
        goto L_0026;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.AppCompatTextHelper.setAutoSizeTextTypeWithDefaults(v0, v2);
        return;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        android.widget.TextView.setBackgroundDrawable(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundDrawable(v0, v2);
        return;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        android.widget.TextView.setBackgroundResource(v1, v2);
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.AppCompatBackgroundHelper.onSetBackgroundResource(v0, v2);
        return;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.TextView.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

    public void AppCompatTextView() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001c;
        android.widget.TextView.setFirstBaselineToTopHeight(v2, v3);
        goto L_0022;
        androidx.core.widget.TextViewCompat.setFirstBaselineToTopHeight(v2, v3);
        return;
    }

    public void AppCompatTextView() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001c;
        android.widget.TextView.setLastBaselineToBottomHeight(v2, v3);
        goto L_0022;
        androidx.core.widget.TextViewCompat.setLastBaselineToBottomHeight(v2, v3);
        return;
    }

    public void AppCompatTextView() {
        v0 = this;
        v1 = v6;
        androidx.core.widget.TextViewCompat.setLineHeight(v0, v1);
        return;
    }

    public void AppCompatTextView() {
        v0 = this;
        v1 = v6;
        androidx.core.widget.TextViewCompat.setPrecomputedText(v0, v1);
        return;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintList(v0, v2);
        return;
    }

    public void AppCompatTextView() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBackgroundTintHelper; // androidx.appcompat.widget.AppCompatBackgroundHelper
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.AppCompatBackgroundHelper.setSupportBackgroundTintMode(v0, v2);
        return;
    }

    static {
        v1 = v7;
        v2 = v8;
        v3 = v9;
        android.widget.TextView.setTextAppearance(v1, v2, v3);
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.AppCompatTextHelper.onSetTextAppearance(v0, v2, v3);
        return;
    }

    public void AppCompatTextView() {
        v0 = this;
        v1 = v6;
        v0.mPrecomputedTextFuture = v1; // java.util.concurrent.Future
        androidx.appcompat.widget.AppCompatTextView.requestLayout(v0);
        return;
    }

    public void AppCompatTextView() {
        v0 = this;
        v1 = v6;
        androidx.core.widget.TextViewCompat.setTextMetricsParams(v0, v1);
        return;
    }

    public void AppCompatTextView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = androidx.appcompat.widget.AppCompatTextView.PLATFORM_SUPPORTS_AUTOSIZE; // static boolean
        if (v0 == null) goto L_001c;
        android.widget.TextView.setTextSize(v1, v2, v3);
        goto L_002a;
        v0 = v1.mTextHelper; // androidx.appcompat.widget.AppCompatTextHelper
        if (v0 == null) goto L_002a;
        androidx.appcompat.widget.AppCompatTextHelper.setTextSize(v0, v2, v3);
        return;
    }

}
