package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/ActionMenuItemView;
public class ActionMenuItemView extends androidx.appcompat.widget.AppCompatTextView implements androidx.appcompat.view.menu.MenuView$ItemView, android.view.View$OnClickListener, androidx.appcompat.widget.ActionMenuView$ActionMenuChildView {

    // --- Static Fields ---
    private static final int MAX_ICON_SIZE;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private boolean mAllowTextWithIcon;
    private boolean mExpandedFormat;
    private androidx.appcompat.widget.ForwardingListener mForwardingListener;
    private android.graphics.drawable.Drawable mIcon;
     androidx.appcompat.view.menu.MenuItemImpl mItemData;
     androidx.appcompat.view.menu.MenuBuilder$ItemInvoker mItemInvoker;
    private int mMaxIconSize;
    private int mMinWidth;
     androidx.appcompat.view.menu.ActionMenuItemView$PopupCallback mPopupCallback;
    private int mSavedPaddingLeft;
    private java.lang.CharSequence mTitle;

    static {
        v0 = "ActionMenuItemView";
        androidx.appcompat.view.menu.ActionMenuItemView.TAG = v0; // static java.lang.String
        return;
    }

    public void ActionMenuItemView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.view.menu.ActionMenuItemView(v2, v0); */ androidx.appcompat.view.menu.ActionMenuItemView.<init>(v1, v2, v0);
        return;
    }

    public void ActionMenuItemView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.view.menu.ActionMenuItemView(v2, v3, v0); */ androidx.appcompat.view.menu.ActionMenuItemView.<init>(v1, v2, v3, v0);
        return;
    }

    public void ActionMenuItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v6 = /* new androidx.appcompat.widget.AppCompatTextView(v7, v8, v9); */ androidx.appcompat.widget.AppCompatTextView.<init>(v6, v7, v8, v9);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v7);
        v0 = result;
        // direct: androidx.appcompat.view.menu.ActionMenuItemView.shouldAllowTextWithIcon -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.shouldAllowTextWithIcon(v6);
        v1 = result;
        v6.mAllowTextWithIcon = v1; // boolean
        v1 = androidx.appcompat.R$styleable.ActionMenuItemView; // static int[]
        v2 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v1, v9, v2);
        v1 = result;
        v3 = androidx.appcompat.R$styleable.ActionMenuItemView_android_minWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v3, v2);
        v3 = result;
        v6.mMinWidth = v3; // int
        android.content.res.TypedArray.recycle(v1);
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v3 = result;
        v3 = v3.density; // float
        v4 = 32.0f; // 0x42000000
        v4 = v4 * v3;
        v5 = 0.5f; // 0x3f000000
        v4 += v5;
        v4 = (int) v4;
        v6.mMaxIconSize = v4; // int
        androidx.appcompat.view.menu.ActionMenuItemView.setOnClickListener(v6, v6);
        v4 = -1;
        v6.mSavedPaddingLeft = v4; // int
        androidx.appcompat.view.menu.ActionMenuItemView.setSaveEnabled(v6, v2);
        return;
    }

    private boolean shouldAllowTextWithIcon() {
        v5 = this;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.ActionMenuItemView.getContext(v5);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v0 = result;
        v1 = v0.screenWidthDp; // int
        v2 = v0.screenHeightDp; // int
        v3 = 480;
        if (v1 >= v3) goto L_0048;
        v4 = 640;
        if (v1 < v4) goto L_0038;
        if (v2 >= v3) goto L_0048;
        v3 = v0.orientation; // int
        v4 = 2;
        if (v3 != v4) goto L_0044;
        goto L_0048;
        v3 = 0;
        goto L_004a;
        v3 = 1;
        return v3;
    }

    private void updateTextButtonVisibility() {
        v5 = this;
        v0 = v5.mTitle; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        v1 = 1;
        v0 ^= v1;
        v2 = v5.mIcon; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0042;
        v2 = v5.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.showsTextAsAction -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.showsTextAsAction(v2);
        v2 = result;
        if (v2 == null) goto L_003e;
        v2 = v5.mAllowTextWithIcon; // boolean
        if (v2 != null) goto L_003c;
        v2 = v5.mExpandedFormat; // boolean
        if (v2 == null) goto L_003e;
        goto L_0042;
        v1 = 0;
        goto L_0044;
        v0 &= v1;
        v1 = 0;
        if (v0 == null) goto L_0052;
        v2 = v5.mTitle; // java.lang.CharSequence
        goto L_0054;
        v2 = v1;
        androidx.appcompat.view.menu.ActionMenuItemView.setText(v5, v2);
        v2 = v5.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getContentDescription(v2);
        v2 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v3 = result;
        if (v3 == null) goto L_008e;
        if (v0 == null) goto L_007a;
        v3 = v1;
        goto L_0086;
        v3 = v5.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v3);
        v3 = result;
        androidx.appcompat.view.menu.ActionMenuItemView.setContentDescription(v5, v3);
        goto L_0094;
        androidx.appcompat.view.menu.ActionMenuItemView.setContentDescription(v5, v2);
        v3 = v5.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTooltipText -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTooltipText(v3);
        v3 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v4 = result;
        if (v4 == null) goto L_00c6;
        if (v0 == null) goto L_00b2;
        goto L_00be;
        v1 = v5.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v1);
        v1 = result;
        androidx.appcompat.widget.TooltipCompat.setTooltipText(v5, v1);
        goto L_00cc;
        androidx.appcompat.widget.TooltipCompat.setTooltipText(v5, v3);
        return;
    }

    public void onAuthenticationFailed() {
        v1 = this;
        v0 = v1.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    public void ActionMenuItemView(javax.crypto.Cipher p0) {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getText -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.ActionMenuItemView.getText(v1);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        v0 = v0 ^ 1;
        return v0;
    }

    public void ActionMenuItemView(javax.crypto.Mac p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v1.mItemData = v2; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v2);
        v0 = result;
        androidx.appcompat.view.menu.ActionMenuItemView.setIcon(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitleForItemView -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitleForItemView(v2, v1);
        v0 = result;
        androidx.appcompat.view.menu.ActionMenuItemView.setTitle(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getItemId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getItemId(v2);
        v0 = result;
        androidx.appcompat.view.menu.ActionMenuItemView.setId(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isVisible -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isVisible(v2);
        v0 = result;
        if (v0 == null) goto L_004a;
        v0 = 0;
        goto L_004e;
        v0 = 8;
        androidx.appcompat.view.menu.ActionMenuItemView.setVisibility(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isEnabled(v2);
        v0 = result;
        androidx.appcompat.view.menu.ActionMenuItemView.setEnabled(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v2);
        v0 = result;
        if (v0 == null) goto L_0084;
        v0 = v1.mForwardingListener; // androidx.appcompat.widget.ForwardingListener
        if (v0 != null) goto L_0084;
        v0 = new androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener();
        v0 = /* new androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener(v1); */ androidx.appcompat.view.menu.ActionMenuItemView$ActionMenuItemForwardingListener.<init>(v0, v1);
        v1.mForwardingListener = v0; // androidx.appcompat.widget.ForwardingListener
        return;
    }

    public javax.crypto.Cipher getCipher() {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.hasText -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.hasText(v1);
        v0 = result;
        return v0;
    }

    public javax.crypto.Mac getMac() {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.hasText -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.hasText(v1);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = v1.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v0);
        v0 = result;
        if (v0 != null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public java.security.Signature getSignature() {
        v2 = this;
        v3 = v8;
        v0 = v2.mItemInvoker; // androidx.appcompat.view.menu.MenuBuilder$ItemInvoker
        if (v0 == null) goto L_001a;
        v1 = v2.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // interface: androidx.appcompat.view.menu.MenuBuilder$ItemInvoker.invokeItem -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder$ItemInvoker.invokeItem(v0, v1);
        return;
    }

    public void ActionMenuItemView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.AppCompatTextView.onConfigurationChanged(v1, v2);
        // direct: androidx.appcompat.view.menu.ActionMenuItemView.shouldAllowTextWithIcon -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.shouldAllowTextWithIcon(v1);
        v0 = result;
        v1.mAllowTextWithIcon = v0; // boolean
        androidx.appcompat.view.menu.ActionMenuItemView.updateTextButtonVisibility(v1);
        return;
    }

    protected void authenticate(androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject p0, int p1, androidx.core.os.CancellationSignal p2, androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback p3, android.os.Handler p4) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.hasText -> boolean
        result = androidx.appcompat.view.menu.ActionMenuItemView.hasText(v11);
        v0 = result;
        if (v0 == null) goto L_003e;
        v1 = v11.mSavedPaddingLeft; // int
        if (v1 < 0) goto L_003e;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getPaddingTop -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getPaddingTop(v11);
        v2 = result;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getPaddingRight -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getPaddingRight(v11);
        v3 = result;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getPaddingBottom -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getPaddingBottom(v11);
        v4 = result;
        androidx.appcompat.widget.AppCompatTextView.setPadding(v11, v1, v2, v3, v4);
        androidx.appcompat.widget.AppCompatTextView.onMeasure(v11, v12, v13);
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v12);
        v1 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v12);
        v2 = result;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getMeasuredWidth -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getMeasuredWidth(v11);
        v3 = result;
        v4 = -0.0f; // 0x80000000
        if (v1 != v4) goto L_0072;
        v4 = v11.mMinWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v4);
        v4 = result;
        goto L_0076;
        v4 = v11.mMinWidth; // int
        v5 = 2.0f; // 0x40000000
        if (v1 == v5) goto L_0098;
        v6 = v11.mMinWidth; // int
        if (v6 <= 0) goto L_0098;
        if (v3 >= v4) goto L_0098;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v5);
        v5 = result;
        androidx.appcompat.widget.AppCompatTextView.onMeasure(v11, v5, v13);
        if (v0 != null) goto L_00e6;
        v5 = v11.mIcon; // android.graphics.drawable.Drawable
        if (v5 == null) goto L_00e6;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getMeasuredWidth -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getMeasuredWidth(v11);
        v5 = result;
        v6 = v11.mIcon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v6);
        v6 = result;
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v6);
        v6 = result;
        v7 = v5 - v6;
        v7 = v7 / 2;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getPaddingTop -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getPaddingTop(v11);
        v8 = result;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getPaddingRight -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getPaddingRight(v11);
        v9 = result;
        // virtual: androidx.appcompat.view.menu.ActionMenuItemView.getPaddingBottom -> int
        result = androidx.appcompat.view.menu.ActionMenuItemView.getPaddingBottom(v11);
        v10 = result;
        androidx.appcompat.widget.AppCompatTextView.setPadding(v11, v7, v8, v9, v10);
        return;
    }

    public androidx.core.hardware.fingerprint.FingerprintManagerCompat from(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        androidx.appcompat.widget.AppCompatTextView.onRestoreInstanceState(v1, v0);
        return;
    }

    public android.hardware.fingerprint.FingerprintManager getFingerprintManagerOrNull(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v1.mForwardingListener; // androidx.appcompat.widget.ForwardingListener
        if (v0 == null) goto L_0030;
        // virtual: androidx.appcompat.widget.ForwardingListener.onTouch -> boolean
        result = androidx.appcompat.widget.ForwardingListener.onTouch(v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = 1;
        return v0;
        // super: androidx.appcompat.widget.AppCompatTextView.onTouchEvent -> boolean
        result = androidx.appcompat.widget.AppCompatTextView.onTouchEvent(v1, v2);
        v0 = result;
        return v0;
    }

    public boolean hasEnrolledFingerprints() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public boolean isHardwareDetected() {
        v0 = this;
        v1 = v6;
        return;
    }

    public androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject unwrapCryptoObject(android.hardware.fingerprint.FingerprintManager$CryptoObject p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public android.view.MenuItem add(int p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mExpandedFormat; // boolean
        if (v0 == v2) goto L_0022;
        v1.mExpandedFormat = v2; // boolean
        v0 = v1.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0022;
        androidx.appcompat.view.menu.MenuItemImpl.actionFormatChanged(v0);
        return;
    }

    public android.view.MenuItem add(int p0, int p1, int p2, java.lang.CharSequence p3) {
        v5 = this;
        v6 = p0;
        v5.mIcon = v6; // android.graphics.drawable.Drawable
        if (v6 == null) goto L_0058;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v6);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v6);
        v1 = result;
        v2 = v5.mMaxIconSize; // int
        if (v0 <= v2) goto L_003a;
        v3 = (float) v2;
        v4 = (float) v0;
        v3 /= v4;
        v0 = v5.mMaxIconSize; // int
        v4 = (float) v1;
        v4 = v4 * v3;
        v1 = (int) v4;
        if (v1 <= v2) goto L_0050;
        v2 = (float) v2;
        v3 = (float) v1;
        v2 /= v3;
        v1 = v5.mMaxIconSize; // int
        v3 = (float) v0;
        v3 = v3 * v2;
        v0 = (int) v3;
        v2 = 0;
        android.graphics.drawable.Drawable.setBounds(v6, v2, v2, v0, v1);
        v0 = 0;
        androidx.appcompat.view.menu.ActionMenuItemView.setCompoundDrawables(v5, v6, v0, v0, v0);
        androidx.appcompat.view.menu.ActionMenuItemView.updateTextButtonVisibility(v5);
        return;
    }

    public int addIntentOptions(int p0, int p1, int p2, android.content.ComponentName p3, android.content.Intent[] p4, android.content.Intent p5, int p6, android.view.MenuItem[] p7) {
        v0 = this;
        v1 = p0;
        v0.mItemInvoker = v1; // androidx.appcompat.view.menu.MenuBuilder$ItemInvoker
        return;
    }

    public android.view.SubMenu addSubMenu(int p0, int p1, int p2, int p3) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0.mSavedPaddingLeft = v1; // int
        androidx.appcompat.widget.AppCompatTextView.setPadding(v0, v1, v2, v3, v4);
        return;
    }

    public android.view.SubMenu addSubMenu(int p0, int p1, int p2, java.lang.CharSequence p3) {
        v0 = this;
        v1 = p0;
        v0.mPopupCallback = v1; // androidx.appcompat.view.menu.ActionMenuItemView$PopupCallback
        return;
    }

    public void clear() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public android.view.MenuItem findItem(int p0) {
        v0 = this;
        v1 = p0;
        v0.mTitle = v1; // java.lang.CharSequence
        androidx.appcompat.view.menu.ActionMenuItemView.updateTextButtonVisibility(v0);
        return;
    }

    public boolean isShortcutKey(int p0, android.view.KeyEvent p1) {
        v1 = this;
        v0 = 1;
        return v0;
    }

}
