package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/FitWindowsLinearLayout;
public class FitWindowsLinearLayout extends android.widget.LinearLayout implements androidx.appcompat.widget.FitWindowsViewGroup {


    // --- Instance Fields ---
    private androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener mListener;

    public void FitWindowsLinearLayout(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new android.widget.LinearLayout(v1); */ android.widget.LinearLayout.<init>(v0, v1);
        return;
    }

    public void FitWindowsLinearLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new android.widget.LinearLayout(v1, v2); */ android.widget.LinearLayout.<init>(v0, v1, v2);
        return;
    }

    protected void FitWindowsLinearLayout() {
        v1 = this;
        v2 = v7;
        v0 = v1.mListener; // androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener.onFitSystemWindows(v0, v2);
        // super: android.widget.LinearLayout.fitSystemWindows -> boolean
        result = android.widget.LinearLayout.fitSystemWindows(v1, v2);
        v0 = result;
        return v0;
    }

    public void FitWindowsLinearLayout() {
        v0 = this;
        v1 = v6;
        v0.mListener = v1; // androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener
        return;
    }

}
