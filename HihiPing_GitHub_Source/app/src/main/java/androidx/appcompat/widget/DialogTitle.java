package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/DialogTitle;
public class DialogTitle extends android.widget.TextView {


    public void DialogTitle(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new android.widget.TextView(v1); */ android.widget.TextView.<init>(v0, v1);
        return;
    }

    public void DialogTitle(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new android.widget.TextView(v1, v2); */ android.widget.TextView.<init>(v0, v1, v2);
        return;
    }

    public void DialogTitle(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new android.widget.TextView(v1, v2, v3); */ android.widget.TextView.<init>(v0, v1, v2, v3);
        return;
    }

    protected void commitContentChanged() {
        v9 = this;
        v10 = v16;
        v11 = v17;
        android.widget.TextView.onMeasure(v9, v10, v11);
        // virtual: androidx.appcompat.widget.DialogTitle.getLayout -> android.text.Layout
        result = androidx.appcompat.widget.DialogTitle.getLayout(v9);
        v0 = result;
        if (v0 == null) goto L_0090;
        // virtual: android.text.Layout.getLineCount -> int
        result = android.text.Layout.getLineCount(v0);
        v1 = result;
        if (v1 <= 0) goto L_0090;
        v2 = v1 + -1;
        // virtual: android.text.Layout.getEllipsisCount -> int
        result = android.text.Layout.getEllipsisCount(v0, v2);
        v2 = result;
        if (v2 <= 0) goto L_0090;
        v3 = 0;
        androidx.appcompat.widget.DialogTitle.setSingleLine(v9, v3);
        v4 = 2;
        androidx.appcompat.widget.DialogTitle.setMaxLines(v9, v4);
        // virtual: androidx.appcompat.widget.DialogTitle.getContext -> android.content.Context
        result = androidx.appcompat.widget.DialogTitle.getContext(v9);
        v4 = result;
        v5 = 0;
        v6 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        v7 = 16842817;
        v8 = 16973892;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v5, v6, v7, v8);
        v4 = result;
        v5 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v5, v3);
        v5 = result;
        if (v5 == null) goto L_0084;
        v6 = (float) v5;
        androidx.appcompat.widget.DialogTitle.setTextSize(v9, v3, v6);
        android.content.res.TypedArray.recycle(v4);
        android.widget.TextView.onMeasure(v9, v10, v11);
        return;
    }

    public java.lang.String dataToString(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.TextView.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

}
