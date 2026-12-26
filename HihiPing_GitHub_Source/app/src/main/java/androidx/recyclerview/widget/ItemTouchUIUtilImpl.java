package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ItemTouchUIUtilImpl;
 class ItemTouchUIUtilImpl implements androidx.recyclerview.widget.ItemTouchUIUtil {

    // --- Static Fields ---
    static final androidx.recyclerview.widget.ItemTouchUIUtil INSTANCE;

    static {
        v0 = new androidx.recyclerview.widget.ItemTouchUIUtilImpl();
        v0 = /* new androidx.recyclerview.widget.ItemTouchUIUtilImpl(); */ androidx.recyclerview.widget.ItemTouchUIUtilImpl.<init>(v0);
        androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE = v0; // static androidx.recyclerview.widget.ItemTouchUIUtil
        return;
    }

     void ItemTouchUIUtilImpl() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static float findMaxElevation(androidx.recyclerview.widget.RecyclerView p0, android.view.View p1) {
        v6 = p0;
        v7 = p1;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView.getChildCount(v6);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_003e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.getChildAt(v6, v2);
        v3 = result;
        if (v3 != v7) goto L_0026;
        goto L_0038;
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v3);
        v4 = result;
        v5 = cmpl-float(v4, v1);
        if (v5 <= 0) goto L_0038;
        v1 = v4;
        v2 = v2 + 1;
        goto L_0014;
        return v1;
    }

    public void method_29729() {
        v3 = this;
        v4 = v9;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_004c;
        v0 = androidx.recyclerview.R$id.item_touch_helper_previous_elevation; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v4, v0);
        v0 = result;
        if (v0 == null) goto L_0040;
        v1 = (v0 instanceof java.lang.Float) ? 1 : 0;
        if (v1 == null) goto L_0040;
        v1 = v0;
        v1 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v1);
        v1 = result;
        androidx.core.view.ViewCompat.setElevation(v4, v1);
        v1 = androidx.recyclerview.R$id.item_touch_helper_previous_elevation; // static int
        v2 = 0;
        android.view.View.setTag(v4, v1, v2);
        v0 = 0;
        android.view.View.setTranslationX(v4, v0);
        android.view.View.setTranslationY(v4, v0);
        return;
    }

    public void method_29731() {
        v3 = this;
        v4 = v15;
        v5 = v16;
        v6 = v17;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        v10 = v21;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_006e;
        if (v10 == null) goto L_006e;
        v0 = androidx.recyclerview.R$id.item_touch_helper_previous_elevation; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v6, v0);
        v0 = result;
        if (v0 != null) goto L_006e;
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v6);
        v1 = result;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v1);
        v0 = result;
        v1 = 1.0f; // 0x3f800000
        // static: androidx.recyclerview.widget.ItemTouchUIUtilImpl.findMaxElevation -> float
        result = androidx.recyclerview.widget.ItemTouchUIUtilImpl.findMaxElevation(v5, v6);
        v2 = result;
        v2 += v1;
        androidx.core.view.ViewCompat.setElevation(v6, v2);
        v1 = androidx.recyclerview.R$id.item_touch_helper_previous_elevation; // static int
        android.view.View.setTag(v6, v1, v0);
        android.view.View.setTranslationX(v6, v7);
        android.view.View.setTranslationY(v6, v8);
        return;
    }

    public void method_29732() {
        v0 = this;
        v1 = v12;
        v2 = v13;
        v3 = v14;
        v4 = v15;
        v5 = v16;
        v6 = v17;
        v7 = v18;
        return;
    }

    public void method_29733() {
        v0 = this;
        v1 = v6;
        return;
    }

}
