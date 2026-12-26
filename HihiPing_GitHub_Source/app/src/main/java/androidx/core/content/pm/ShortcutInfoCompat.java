package androidx.core.content.pm;

// Decompiled from: Landroidx/core/content/pm/ShortcutInfoCompat;
public class ShortcutInfoCompat {


    // --- Instance Fields ---
     android.content.ComponentName mActivity;
     android.content.Context mContext;
     java.lang.CharSequence mDisabledMessage;
     androidx.core.graphics.drawable.IconCompat mIcon;
     java.lang.String mId;
     android.content.Intent[] mIntents;
     boolean mIsAlwaysBadged;
     java.lang.CharSequence mLabel;
     java.lang.CharSequence mLongLabel;

     void ShortcutInfoCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

     void setCircularRevealScrimColor(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mIntents; // android.content.Intent[]
        v1 = v0.length;
        v1 = v1 + -1;
        v0 = v0[v0];
        v1 = "android.intent.extra.shortcut.INTENT";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v1, v0);
        v0 = result;
        v1 = v3.mLabel; // java.lang.CharSequence
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v1);
        v1 = result;
        v2 = "android.intent.extra.shortcut.NAME";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v2, v1);
        v0 = v3.mIcon; // androidx.core.graphics.drawable.IconCompat
        if (v0 == null) goto L_0096;
        v0 = 0;
        v1 = v3.mIsAlwaysBadged; // boolean
        if (v1 == null) goto L_0088;
        v1 = v3.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v1);
        v1 = result;
        v2 = v3.mActivity; // android.content.ComponentName
        if (v2 == null) goto L_0070;
        // virtual: android.content.pm.PackageManager.getActivityIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.PackageManager.getActivityIcon(v1, v2);
        v2 = result;
        v0 = v2;
        goto L_0070;
        v2 = exception;
        if (v0 != null) goto L_0088;
        v2 = v3.mContext; // android.content.Context
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v2);
        v2 = result;
        // virtual: android.content.pm.ApplicationInfo.loadIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.ApplicationInfo.loadIcon(v2, v1);
        v0 = result;
        v1 = v3.mIcon; // androidx.core.graphics.drawable.IconCompat
        v2 = v3.mContext; // android.content.Context
        androidx.core.graphics.drawable.IconCompat.addToShortcutIntent(v1, v4, v0, v2);
        return v4;
    }

    public void setRevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo p0) {
        v1 = this;
        v0 = v1.mActivity; // android.content.ComponentName
        return v0;
    }

    public void ShortcutInfoCompat(android.content.Context p0) {
        v1 = this;
        v0 = v1.mDisabledMessage; // java.lang.CharSequence
        return v0;
    }

    public void ShortcutInfoCompat(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v0 = v1.mId; // java.lang.String
        return v0;
    }

    public void actualDraw(android.graphics.Canvas p0) {
        v2 = this;
        v0 = v2.mIntents; // android.content.Intent[]
        v1 = v0.length;
        v1 = v1 + -1;
        v0 = v0[v0];
        return v0;
    }

    public boolean actualIsOpaque() {
        v2 = this;
        v0 = v2.mIntents; // android.content.Intent[]
        v1 = v0.length;
        // static: java.util.Arrays.copyOf -> java.lang.Object[]
        result = java.util.Arrays.copyOf(v0, v1);
        v0 = result;
        v0 = (android.content.Intent[]) v0;
        return v0;
    }

    public void buildCircularRevealCache() {
        v1 = this;
        v0 = v1.mLongLabel; // java.lang.CharSequence
        return v0;
    }

    public void destroyCircularRevealCache() {
        v1 = this;
        v0 = v1.mLabel; // java.lang.CharSequence
        return v0;
    }

    public void draw(android.graphics.Canvas p0) {
        v3 = this;
        v0 = new android.content.pm.ShortcutInfo$Builder();
        v1 = v3.mContext; // android.content.Context
        v2 = v3.mId; // java.lang.String
        v0 = /* new android.content.pm.ShortcutInfo$Builder(v1, v2); */ android.content.pm.ShortcutInfo$Builder.<init>(v0, v1, v2);
        v1 = v3.mLabel; // java.lang.CharSequence
        // virtual: android.content.pm.ShortcutInfo$Builder.setShortLabel -> android.content.pm.ShortcutInfo$Builder
        result = android.content.pm.ShortcutInfo$Builder.setShortLabel(v0, v1);
        v0 = result;
        v1 = v3.mIntents; // android.content.Intent[]
        // virtual: android.content.pm.ShortcutInfo$Builder.setIntents -> android.content.pm.ShortcutInfo$Builder
        result = android.content.pm.ShortcutInfo$Builder.setIntents(v0, v1);
        v0 = result;
        v1 = v3.mIcon; // androidx.core.graphics.drawable.IconCompat
        if (v1 == null) goto L_0044;
        // virtual: androidx.core.graphics.drawable.IconCompat.toIcon -> android.graphics.drawable.Icon
        result = androidx.core.graphics.drawable.IconCompat.toIcon(v1);
        v1 = result;
        // virtual: android.content.pm.ShortcutInfo$Builder.setIcon -> android.content.pm.ShortcutInfo$Builder
        result = android.content.pm.ShortcutInfo$Builder.setIcon(v0, v1);
        v1 = v3.mLongLabel; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_005e;
        v1 = v3.mLongLabel; // java.lang.CharSequence
        // virtual: android.content.pm.ShortcutInfo$Builder.setLongLabel -> android.content.pm.ShortcutInfo$Builder
        result = android.content.pm.ShortcutInfo$Builder.setLongLabel(v0, v1);
        v1 = v3.mDisabledMessage; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0078;
        v1 = v3.mDisabledMessage; // java.lang.CharSequence
        // virtual: android.content.pm.ShortcutInfo$Builder.setDisabledMessage -> android.content.pm.ShortcutInfo$Builder
        result = android.content.pm.ShortcutInfo$Builder.setDisabledMessage(v0, v1);
        v1 = v3.mActivity; // android.content.ComponentName
        if (v1 == null) goto L_0086;
        // virtual: android.content.pm.ShortcutInfo$Builder.setActivity -> android.content.pm.ShortcutInfo$Builder
        result = android.content.pm.ShortcutInfo$Builder.setActivity(v0, v1);
        // virtual: android.content.pm.ShortcutInfo$Builder.build -> android.content.pm.ShortcutInfo
        result = android.content.pm.ShortcutInfo$Builder.build(v0);
        v1 = result;
        return v1;
    }

}
