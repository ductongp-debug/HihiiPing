package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/ActionMode;
public abstract class ActionMode {


    // --- Instance Fields ---
    private java.lang.Object mTag;
    private boolean mTitleOptionalHint;

    public void ActionMode() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public abstract android.content.pm.ShortcutInfo toShortcutInfo();

    public abstract void ActionMode(android.content.IntentSender p0);

    public abstract void onReceive(android.content.Context p0, android.content.Intent p1);

    static {
    }

    public abstract void ActionMode();

    public android.content.Intent createShortcutResultIntent(android.content.Context p0, androidx.core.content.pm.ShortcutInfoCompat p1) {
        v1 = this;
        v0 = v1.mTag; // java.lang.Object
        return v0;
    }

    public abstract boolean isRequestPinShortcutSupported(android.content.Context p0);

    public boolean requestPinShortcut(android.content.Context p0, androidx.core.content.pm.ShortcutInfoCompat p1, android.content.IntentSender p2) {
        v1 = this;
        v0 = v1.mTitleOptionalHint; // boolean
        return v0;
    }

    public abstract void ActionMode();

    public android.content.res.ColorStateList createFromXml(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.content.res.Resources$Theme p2) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public android.content.res.ColorStateList createFromXmlInner(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public abstract android.content.res.ColorStateList inflate(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3);

    public abstract int modulateColorAlpha(int p0, float p1);

    public abstract android.content.res.TypedArray obtainAttributes(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, int[] p3);

    static {
        v0 = v5;
        v1 = v6;
        v0.mTag = v1; // java.lang.Object
        return;
    }

    public abstract void ActionMode(android.graphics.Shader p0, android.content.res.ColorStateList p1, int p2);

    public abstract androidx.core.content.res.ComplexColorCompat createFromXml(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2);

    public androidx.core.content.res.ComplexColorCompat from(int p0) {
        v0 = this;
        v1 = p0;
        v0.mTitleOptionalHint = v1; // boolean
        return;
    }

}
