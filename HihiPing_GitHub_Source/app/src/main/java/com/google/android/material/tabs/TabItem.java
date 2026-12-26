package com.google.android.material.tabs;

// Decompiled from: Lcom/google/android/material/tabs/TabItem;
public class TabItem extends android.view.View {


    // --- Instance Fields ---
    public final int customLayout;
    public final android.graphics.drawable.Drawable icon;
    public final java.lang.CharSequence text;

    public void TabItem(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.tabs.TabItem(v2, v0); */ com.google.android.material.tabs.TabItem.<init>(v1, v2, v0);
        return;
    }

    public void TabItem(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new android.view.View(v4, v5); */ android.view.View.<init>(v3, v4, v5);
        v0 = com.google.android.material.R$styleable.TabItem; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v4, v5, v0);
        v0 = result;
        v1 = com.google.android.material.R$styleable.TabItem_android_text; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v0, v1);
        v1 = result;
        v3.text = v1; // java.lang.CharSequence
        v1 = com.google.android.material.R$styleable.TabItem_android_icon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v1);
        v1 = result;
        v3.icon = v1; // android.graphics.drawable.Drawable
        v1 = com.google.android.material.R$styleable.TabItem_android_layout; // static int
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v1, v2);
        v1 = result;
        v3.customLayout = v1; // int
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

}
