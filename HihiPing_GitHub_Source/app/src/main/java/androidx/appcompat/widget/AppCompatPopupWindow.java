package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatPopupWindow;
 class AppCompatPopupWindow extends android.widget.PopupWindow {

    // --- Static Fields ---
    private static final boolean COMPAT_OVERLAP_ANCHOR;

    // --- Instance Fields ---
    private boolean mOverlapAnchor;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR = v0; // static boolean
        return;
    }

    public void AppCompatPopupWindow(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.widget.PopupWindow(v2, v3, v4); */ android.widget.PopupWindow.<init>(v1, v2, v3, v4);
        v0 = 0;
        androidx.appcompat.widget.AppCompatPopupWindow.init(v1, v2, v3, v4, v0);
        return;
    }

    public void AppCompatPopupWindow(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = /* new android.widget.PopupWindow(v1, v2, v3, v4); */ android.widget.PopupWindow.<init>(v0, v1, v2, v3, v4);
        androidx.appcompat.widget.AppCompatPopupWindow.init(v0, v1, v2, v3, v4);
        return;
    }

    private void init(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = androidx.appcompat.R$styleable.PopupWindow; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v4, v5, v0, v6, v7);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.PopupWindow_overlapAnchor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0044;
        v1 = androidx.appcompat.R$styleable.PopupWindow_overlapAnchor; // static int
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        androidx.appcompat.widget.AppCompatPopupWindow.setSupportOverlapAnchor(v3, v1);
        v1 = androidx.appcompat.R$styleable.PopupWindow_android_popupBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v1);
        v1 = result;
        androidx.appcompat.widget.AppCompatPopupWindow.setBackgroundDrawable(v3, v1);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

    private void setSupportOverlapAnchor(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR; // static boolean
        if (v0 == null) goto L_0016;
        v1.mOverlapAnchor = v2; // boolean
        goto L_001c;
        androidx.core.widget.PopupWindowCompat.setOverlapAnchor(v1, v2);
        return;
    }

    public void makeInactive(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR; // static boolean
        if (v0 == null) goto L_002a;
        v0 = v1.mOverlapAnchor; // boolean
        if (v0 == null) goto L_002a;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v0 = result;
        v4 -= v0;
        android.widget.PopupWindow.showAsDropDown(v1, v2, v3, v4);
        return;
    }

    public androidx.fragment.app.FragmentManagerImpl$AnimationOrAnimator makeOpenCloseAnimation(android.content.Context p0, float p1, float p2, float p3, float p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR; // static boolean
        if (v0 == null) goto L_002e;
        v0 = v1.mOverlapAnchor; // boolean
        if (v0 == null) goto L_002e;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v0 = result;
        v4 -= v0;
        android.widget.PopupWindow.showAsDropDown(v1, v2, v3, v4, v5);
        return;
    }

    public void makeRemovedFragmentsInvisible(androidx.collection.ArraySet p0) {
        v6 = this;
        v7 = p0;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR; // static boolean
        if (v0 == null) goto L_0032;
        v0 = v6.mOverlapAnchor; // boolean
        if (v0 == null) goto L_0032;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v7);
        v0 = result;
        v9 -= v0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        android.widget.PopupWindow.update(v0, v1, v2, v3, v4, v5);
        return;
    }

}
