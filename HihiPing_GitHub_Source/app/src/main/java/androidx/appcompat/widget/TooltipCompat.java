package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TooltipCompat;
public class TooltipCompat {


    private void TooltipCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void setTooltipText(android.view.View p0, java.lang.CharSequence p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001c;
        android.view.View.setTooltipText(v2, v3);
        goto L_0022;
        androidx.appcompat.widget.TooltipCompatHandler.setTooltipText(v2, v3);
        return;
    }

}
