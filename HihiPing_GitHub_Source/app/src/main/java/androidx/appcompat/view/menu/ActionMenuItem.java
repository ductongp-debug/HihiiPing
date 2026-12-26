package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/ActionMenuItem;
public class ActionMenuItem implements androidx.core.internal.view.SupportMenuItem {

    // --- Static Fields ---
    private static final int CHECKABLE;
    private static final int CHECKED;
    private static final int ENABLED;
    private static final int EXCLUSIVE;
    private static final int HIDDEN;
    private static final int NO_ICON;

    // --- Instance Fields ---
    private final int mCategoryOrder;
    private android.view.MenuItem$OnMenuItemClickListener mClickListener;
    private java.lang.CharSequence mContentDescription;
    private android.content.Context mContext;
    private int mFlags;
    private final int mGroup;
    private boolean mHasIconTint;
    private boolean mHasIconTintMode;
    private android.graphics.drawable.Drawable mIconDrawable;
    private int mIconResId;
    private android.content.res.ColorStateList mIconTintList;
    private android.graphics.PorterDuff$Mode mIconTintMode;
    private final int mId;
    private android.content.Intent mIntent;
    private final int mOrdering;
    private char mShortcutAlphabeticChar;
    private int mShortcutAlphabeticModifiers;
    private char mShortcutNumericChar;
    private int mShortcutNumericModifiers;
    private java.lang.CharSequence mTitle;
    private java.lang.CharSequence mTitleCondensed;
    private java.lang.CharSequence mTooltipText;

    public void ActionMenuItem(android.content.Context p0, int p1, int p2, int p3, int p4, java.lang.CharSequence p5) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 4096;
        v2.mShortcutNumericModifiers = v0; // int
        v2.mShortcutAlphabeticModifiers = v0; // int
        v0 = 0;
        v2.mIconResId = v0; // int
        v1 = 0;
        v2.mIconTintList = v1; // android.content.res.ColorStateList
        v2.mIconTintMode = v1; // android.graphics.PorterDuff$Mode
        v2.mHasIconTint = v0; // boolean
        v2.mHasIconTintMode = v0; // boolean
        v0 = 16;
        v2.mFlags = v0; // int
        v2.mContext = v3; // android.content.Context
        v2.mId = v5; // int
        v2.mGroup = v4; // int
        v2.mCategoryOrder = v6; // int
        v2.mOrdering = v7; // int
        v2.mTitle = v8; // java.lang.CharSequence
        return;
    }

    private void applyIconTint() {
        v2 = this;
        v0 = v2.mIconDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_005c;
        v1 = v2.mHasIconTint; // boolean
        if (v1 != null) goto L_001c;
        v1 = v2.mHasIconTintMode; // boolean
        if (v1 == null) goto L_005c;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        v2.mIconDrawable = v0; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v2.mIconDrawable = v0; // android.graphics.drawable.Drawable
        v1 = v2.mHasIconTint; // boolean
        if (v1 == null) goto L_0046;
        v1 = v2.mIconTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v2.mHasIconTintMode; // boolean
        if (v0 == null) goto L_005c;
        v0 = v2.mIconDrawable; // android.graphics.drawable.Drawable
        v1 = v2.mIconTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        return;
    }

    static {
        v1 = v5;
        v0 = 0;
        return v0;
    }

    public void ActionMenuItem() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void ActionMenuItem(int p0) {
        v1 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void addToShortcutIntent(android.content.Intent p0, android.graphics.drawable.Drawable p1, android.content.Context p2) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void checkResource(android.content.Context p0) {
        v1 = this;
        v0 = v1.mShortcutAlphabeticModifiers; // int
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createFromBundle(android.os.Bundle p0) {
        v1 = this;
        v0 = v1.mShortcutAlphabeticChar; // char
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createFromIcon(android.content.Context p0, android.graphics.drawable.Icon p1) {
        v1 = this;
        v0 = v1.mContentDescription; // java.lang.CharSequence
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createFromIcon(android.graphics.drawable.Icon p0) {
        v1 = this;
        v0 = v1.mGroup; // int
        return v0;
    }

    public android.graphics.Bitmap createLegacyIconFromAdaptiveIcon(android.graphics.Bitmap p0, boolean p1) {
        v1 = this;
        v0 = v1.mIconDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithAdaptiveBitmap(android.graphics.Bitmap p0) {
        v1 = this;
        v0 = v1.mIconTintList; // android.content.res.ColorStateList
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithBitmap(android.graphics.Bitmap p0) {
        v1 = this;
        v0 = v1.mIconTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithContentUri(android.net.Uri p0) {
        v1 = this;
        v0 = v1.mIntent; // android.content.Intent
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithContentUri(java.lang.String p0) {
        v1 = this;
        v0 = v1.mId; // int
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithData(byte[] p0, int p1, int p2) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithResource(android.content.Context p0, int p1) {
        v1 = this;
        v0 = v1.mShortcutNumericModifiers; // int
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat createWithResource(android.content.res.Resources p0, java.lang.String p1, int p2) {
        v1 = this;
        v0 = v1.mShortcutNumericChar; // char
        return v0;
    }

    public int getResId() {
        v1 = this;
        v0 = v1.mOrdering; // int
        return v0;
    }

    public int getResId(android.graphics.drawable.Icon p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public java.lang.String getResPackage() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public java.lang.String getResPackage(android.graphics.drawable.Icon p0) {
        v1 = this;
        v0 = v1.mTitle; // java.lang.CharSequence
        return v0;
    }

    public android.content.res.Resources getResources(android.content.Context p0, java.lang.String p1) {
        v1 = this;
        v0 = v1.mTitleCondensed; // java.lang.CharSequence
        if (v0 == null) goto L_000e;
        goto L_0012;
        v0 = v1.mTitle; // java.lang.CharSequence
        return v0;
    }

    public int getType() {
        v1 = this;
        v0 = v1.mTooltipText; // java.lang.CharSequence
        return v0;
    }

    public int getType(android.graphics.drawable.Icon p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public android.net.Uri getUri() {
        v3 = this;
        v0 = v3.mClickListener; // android.view.MenuItem$OnMenuItemClickListener
        v1 = 1;
        if (v0 == null) goto L_001c;
        // interface: android.view.MenuItem$OnMenuItemClickListener.onMenuItemClick -> boolean
        result = android.view.MenuItem$OnMenuItemClickListener.onMenuItemClick(v0, v3);
        v0 = result;
        if (v0 == null) goto L_001c;
        return v1;
        v0 = v3.mIntent; // android.content.Intent
        if (v0 == null) goto L_0030;
        v2 = v3.mContext; // android.content.Context
        android.content.Context.startActivity(v2, v0);
        return v1;
        v0 = 0;
        return v0;
    }

    public android.net.Uri getUri(android.graphics.drawable.Icon p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public android.graphics.drawable.Drawable loadDrawable(android.content.Context p0) {
        v2 = this;
        v0 = v2.mFlags; // int
        v1 = 1;
        v0 &= v1;
        if (v0 == null) goto L_0012;
        goto L_0014;
        v1 = 0;
        return v1;
    }

    public android.graphics.drawable.Drawable loadDrawableInner(android.content.Context p0) {
        v1 = this;
        v0 = v1.mFlags; // int
        v0 = v0 & 2;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void onPostParceling() {
        v1 = this;
        v0 = v1.mFlags; // int
        v0 = v0 & 16;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void onPreParceling(boolean p0) {
        v1 = this;
        v0 = v1.mFlags; // int
        v0 = v0 & 8;
        if (v0 != null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public androidx.core.graphics.drawable.IconCompat setTint(int p0) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public androidx.core.graphics.drawable.IconCompat setTintList(android.content.res.ColorStateList p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.ActionMenuItem.setActionView -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.ActionMenuItem.setActionView(v0, v1);
        v1 = result;
        return v1;
    }

    public androidx.core.graphics.drawable.IconCompat setTintMode(android.graphics.PorterDuff$Mode p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.ActionMenuItem.setActionView -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.ActionMenuItem.setActionView(v0, v1);
        v1 = result;
        return v1;
    }

    public android.os.Bundle toBundle() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public android.graphics.drawable.Icon toIcon() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public java.lang.String toString() {
        v1 = this;
        v2 = v7;
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v2);
        v0 = result;
        v1.mShortcutAlphabeticChar = v0; // char
        return v1;
    }

    public java.lang.String typeToString(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v2);
        v0 = result;
        v1.mShortcutAlphabeticChar = v0; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v3);
        v0 = result;
        v1.mShortcutAlphabeticModifiers = v0; // int
        return v1;
    }

    public void ActionMenuItem() {
        v1 = this;
        v2 = v7;
        v0 = v1.mFlags; // int
        v0 = v0 & -2;
        v0 |= v2;
        v1.mFlags = v0; // int
        return v1;
    }

    public androidx.core.graphics.drawable.IconCompat read(androidx.versionedparcelable.VersionedParcel p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mFlags; // int
        v0 = v0 & -3;
        if (v3 == null) goto L_0018;
        v1 = 2;
        goto L_001a;
        v1 = 0;
        v0 |= v1;
        v2.mFlags = v0; // int
        return v2;
    }

    public void write(androidx.core.graphics.drawable.IconCompat p0, androidx.versionedparcelable.VersionedParcel p1) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.ActionMenuItem.setContentDescription -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.ActionMenuItem.setContentDescription(v0, v1);
        v1 = result;
        return v1;
    }

    public void ActionMenuItem(android.content.res.Resources p0, android.graphics.Bitmap p1) {
        v0 = this;
        v1 = p0;
        v0.mContentDescription = v1; // java.lang.CharSequence
        return v0;
    }

    public float getCornerRadius() {
        v2 = this;
        v3 = v8;
        v0 = v2.mFlags; // int
        v0 = v0 & -17;
        if (v3 == null) goto L_001a;
        v1 = 16;
        goto L_001c;
        v1 = 0;
        v0 |= v1;
        v2.mFlags = v0; // int
        return v2;
    }

    public void getOutline(android.graphics.Outline p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mFlags; // int
        v0 = v0 & -5;
        if (v3 == null) goto L_0018;
        v1 = 4;
        goto L_001a;
        v1 = 0;
        v0 |= v1;
        v2.mFlags = v0; // int
        return v2;
    }

    public void gravityCompatApply(int p0, int p1, int p2, android.graphics.Rect p3, android.graphics.Rect p4) {
        v1 = this;
        v2 = p0;
        v1.mIconResId = v2; // int
        v0 = v1.mContext; // android.content.Context
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        v1.mIconDrawable = v0; // android.graphics.drawable.Drawable
        androidx.appcompat.view.menu.ActionMenuItem.applyIconTint(v1);
        return v1;
    }

    public boolean hasMipMap() {
        v1 = this;
        v2 = v7;
        v1.mIconDrawable = v2; // android.graphics.drawable.Drawable
        v0 = 0;
        v1.mIconResId = v0; // int
        androidx.appcompat.view.menu.ActionMenuItem.applyIconTint(v1);
        return v1;
    }

    public void invalidateSelf() {
        v1 = this;
        v2 = v7;
        v1.mIconTintList = v2; // android.content.res.ColorStateList
        v0 = 1;
        v1.mHasIconTint = v0; // boolean
        androidx.appcompat.view.menu.ActionMenuItem.applyIconTint(v1);
        return v1;
    }

    public void setMipMap(boolean p0) {
        v1 = this;
        v2 = p0;
        v1.mIconTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v1.mHasIconTintMode = v0; // boolean
        androidx.appcompat.view.menu.ActionMenuItem.applyIconTint(v1);
        return v1;
    }

    public void updateDstRect() {
        v0 = this;
        v1 = v6;
        v0.mIntent = v1; // android.content.Intent
        return v0;
    }

    public void ActionMenuItem(android.content.res.Resources p0, android.graphics.Bitmap p1) {
        v0 = this;
        v1 = p0;
        v0.mShortcutNumericChar = v1; // char
        return v0;
    }

    public void computeBitmapSize() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mShortcutNumericChar = v2; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v3);
        v0 = result;
        v1.mShortcutNumericModifiers = v0; // int
        return v1;
    }

    public void draw(android.graphics.Canvas p0) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public int getAlpha() {
        v0 = this;
        v1 = v6;
        v0.mClickListener = v1; // android.view.MenuItem$OnMenuItemClickListener
        return v0;
    }

    public android.graphics.Bitmap getBitmap() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mShortcutNumericChar = v2; // char
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v3);
        v0 = result;
        v1.mShortcutAlphabeticChar = v0; // char
        return v1;
    }

    public android.graphics.Rect getBounds() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v1.mShortcutNumericChar = v2; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v4);
        v0 = result;
        v1.mShortcutNumericModifiers = v0; // int
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v3);
        v0 = result;
        v1.mShortcutAlphabeticChar = v0; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v5);
        v0 = result;
        v1.mShortcutAlphabeticModifiers = v0; // int
        return v1;
    }

    public android.graphics.ColorFilter getColorFilter() {
        v0 = this;
        v1 = v6;
        return;
    }

    public float getCornerRadius() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.view.menu.ActionMenuItem.setShowAsActionFlags -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.ActionMenuItem.setShowAsActionFlags(v0, v1);
        v1 = result;
        return v1;
    }

    public int getGravity() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.view.menu.ActionMenuItem.setShowAsAction(v0, v1);
        return v0;
    }

    public int getIntrinsicHeight() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public int getIntrinsicWidth() {
        v1 = this;
        v2 = v7;
        v0 = v1.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2);
        v0 = result;
        v1.mTitle = v0; // java.lang.CharSequence
        return v1;
    }

    public int getOpacity() {
        v0 = this;
        v1 = v6;
        v0.mTitle = v1; // java.lang.CharSequence
        return v0;
    }

    public android.graphics.Paint getPaint() {
        v0 = this;
        v1 = v6;
        v0.mTitleCondensed = v1; // java.lang.CharSequence
        return v0;
    }

    public void gravityCompatApply(int p0, int p1, int p2, android.graphics.Rect p3, android.graphics.Rect p4) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.ActionMenuItem.setTooltipText -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.ActionMenuItem.setTooltipText(v0, v1);
        v1 = result;
        return v1;
    }

    public boolean hasAntiAlias() {
        v0 = this;
        v1 = v6;
        v0.mTooltipText = v1; // java.lang.CharSequence
        return v0;
    }

    public boolean hasMipMap() {
        v2 = this;
        v3 = v8;
        v0 = v2.mFlags; // int
        v1 = 8;
        v0 &= v1;
        if (v3 == null) goto L_0018;
        v1 = 0;
        v0 |= v1;
        v2.mFlags = v0; // int
        return v2;
    }

}
