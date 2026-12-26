package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ViewBoundsCheck;
 class ViewBoundsCheck {

    // --- Static Fields ---
    static final int CVE_PVE_POS;
    static final int CVE_PVS_POS;
    static final int CVS_PVE_POS;
    static final int CVS_PVS_POS;
    static final int EQ;
    static final int FLAG_CVE_EQ_PVE;
    static final int FLAG_CVE_EQ_PVS;
    static final int FLAG_CVE_GT_PVE;
    static final int FLAG_CVE_GT_PVS;
    static final int FLAG_CVE_LT_PVE;
    static final int FLAG_CVE_LT_PVS;
    static final int FLAG_CVS_EQ_PVE;
    static final int FLAG_CVS_EQ_PVS;
    static final int FLAG_CVS_GT_PVE;
    static final int FLAG_CVS_GT_PVS;
    static final int FLAG_CVS_LT_PVE;
    static final int FLAG_CVS_LT_PVS;
    static final int GT;
    static final int LT;
    static final int MASK;

    // --- Instance Fields ---
     androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags mBoundFlags;
    final androidx.recyclerview.widget.ViewBoundsCheck$Callback mCallback;

     void ViewBoundsCheck(androidx.recyclerview.widget.ViewBoundsCheck$Callback p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mCallback = v2; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        v0 = new androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags();
        v0 = /* new androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags(); */ androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.<init>(v0);
        v1.mBoundFlags = v0; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        return;
    }

     void method_32761() {
        v9 = this;
        v10 = v18;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v0 = v9.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentStart -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentStart(v0);
        v0 = result;
        v1 = v9.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentEnd -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentEnd(v1);
        v1 = result;
        if (v11 <= v10) goto L_0034;
        v2 = 1;
        goto L_0036;
        v2 = -1;
        v3 = 0;
        v4 = v10;
        if (v4 == v11) goto L_00c4;
        v5 = v9.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildAt(v5, v4);
        v5 = result;
        v6 = v9.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildStart -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildStart(v6, v5);
        v6 = result;
        v7 = v9.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildEnd -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildEnd(v7, v5);
        v7 = result;
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.setBounds(v8, v0, v1, v6, v7);
        if (v12 == null) goto L_0096;
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.resetFlags(v8);
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.addFlags(v8, v12);
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.boundsMatch -> boolean
        result = androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.boundsMatch(v8);
        v8 = result;
        if (v8 == null) goto L_0096;
        return v5;
        if (v13 == null) goto L_00c0;
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.resetFlags(v8);
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.addFlags(v8, v13);
        v8 = v9.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.boundsMatch -> boolean
        result = androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.boundsMatch(v8);
        v8 = result;
        if (v8 == null) goto L_00c0;
        v3 = v5;
        v4 += v2;
        goto L_003a;
        return v3;
    }

     void method_32762() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        v1 = v5.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentStart -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentStart(v1);
        v1 = result;
        v2 = v5.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentEnd -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getParentEnd(v2);
        v2 = result;
        v3 = v5.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildStart -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildStart(v3, v6);
        v3 = result;
        v4 = v5.mCallback; // androidx.recyclerview.widget.ViewBoundsCheck$Callback
        // interface: androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildEnd -> int
        result = androidx.recyclerview.widget.ViewBoundsCheck$Callback.getChildEnd(v4, v6);
        v4 = result;
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.setBounds(v0, v1, v2, v3, v4);
        if (v7 == null) goto L_006c;
        v0 = v5.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.resetFlags(v0);
        v0 = v5.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.addFlags(v0, v7);
        v0 = v5.mBoundFlags; // androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.boundsMatch -> boolean
        result = androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.boundsMatch(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

}
