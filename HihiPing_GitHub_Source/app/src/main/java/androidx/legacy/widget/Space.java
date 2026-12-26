package androidx.legacy.widget;

// Decompiled from: Landroidx/legacy/widget/Space;
public class Space extends android.view.View {


    public void Space(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.legacy.widget.Space(v2, v0); */ androidx.legacy.widget.Space.<init>(v1, v2, v0);
        return;
    }

    public void Space(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.legacy.widget.Space(v2, v3, v0); */ androidx.legacy.widget.Space.<init>(v1, v2, v3, v0);
        return;
    }

    public void Space(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.view.View(v2, v3, v4); */ android.view.View.<init>(v1, v2, v3, v4);
        // virtual: androidx.legacy.widget.Space.getVisibility -> int
        result = androidx.legacy.widget.Space.getVisibility(v1);
        v0 = result;
        if (v0 != null) goto L_002a;
        v0 = 4;
        androidx.legacy.widget.Space.setVisibility(v1, v0);
        return;
    }

    private static int getDefaultSize2(int p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = v3;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v4);
        v1 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v4);
        v2 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0034;
        v0 = v2;
        goto L_0034;
        v0 = v3;
        goto L_0034;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v2);
        v0 = result;
        return v0;
        v0 = v32768;
        v0 = v0;
        v0 = v0;
    }

    public void method_27513() {
        v0 = this;
        v1 = v6;
        return;
    }

    protected void method_27518() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // virtual: androidx.legacy.widget.Space.getSuggestedMinimumWidth -> int
        result = androidx.legacy.widget.Space.getSuggestedMinimumWidth(v2);
        v0 = result;
        // static: androidx.legacy.widget.Space.getDefaultSize2 -> int
        result = androidx.legacy.widget.Space.getDefaultSize2(v0, v3);
        v0 = result;
        // virtual: androidx.legacy.widget.Space.getSuggestedMinimumHeight -> int
        result = androidx.legacy.widget.Space.getSuggestedMinimumHeight(v2);
        v1 = result;
        // static: androidx.legacy.widget.Space.getDefaultSize2 -> int
        result = androidx.legacy.widget.Space.getDefaultSize2(v1, v4);
        v1 = result;
        androidx.legacy.widget.Space.setMeasuredDimension(v2, v0, v1);
        return;
    }

}
