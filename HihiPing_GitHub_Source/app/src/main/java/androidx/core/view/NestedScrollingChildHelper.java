package androidx.core.view;

// Decompiled from: Landroidx/core/view/NestedScrollingChildHelper;
public class NestedScrollingChildHelper {


    // --- Instance Fields ---
    private boolean mIsNestedScrollingEnabled;
    private android.view.ViewParent mNestedScrollingParentNonTouch;
    private android.view.ViewParent mNestedScrollingParentTouch;
    private int[] mTempNestedScrollConsumed;
    private final android.view.View mView;

    public void NestedScrollingChildHelper(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mView = v1; // android.view.View
        return;
    }

    private android.view.ViewParent getNestedScrollingParentForType(int p0) {
        v1 = this;
        v2 = p0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = 0;
        return v0;
        v0 = v1.mNestedScrollingParentNonTouch; // android.view.ViewParent
        return v0;
        v0 = v1.mNestedScrollingParentTouch; // android.view.ViewParent
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    private void setNestedScrollingParentForType(int p0, android.view.ViewParent p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0020;
        v0.mNestedScrollingParentNonTouch = v2; // android.view.ViewParent
        goto L_0020;
        v0.mNestedScrollingParentTouch = v2; // android.view.ViewParent
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void onClick(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v2);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0038;
        // direct: androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType -> android.view.ViewParent
        result = androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType(v2, v1);
        v0 = result;
        if (v0 == null) goto L_0038;
        v1 = v2.mView; // android.view.View
        // static: androidx.core.view.ViewParentCompat.onNestedFling -> boolean
        result = androidx.core.view.ViewParentCompat.onNestedFling(v0, v1, v3, v4, v5);
        v1 = result;
        return v1;
        return v1;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0, java.lang.String p1, java.lang.String p2, java.util.List p3, java.util.List p4) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v2);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0034;
        // direct: androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType -> android.view.ViewParent
        result = androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType(v2, v1);
        v0 = result;
        if (v0 == null) goto L_0034;
        v1 = v2.mView; // android.view.View
        // static: androidx.core.view.ViewParentCompat.onNestedPreFling -> boolean
        result = androidx.core.view.ViewParentCompat.onNestedPreFling(v0, v1, v3, v4);
        v1 = result;
        return v1;
        return v1;
    }

    public void run() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0, com.hihidev.dev.MainActivity p1) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v0 = v15;
        v1 = v19;
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v15);
        v2 = result;
        v3 = 0;
        if (v2 == null) goto L_00f6;
        v2 = v20;
        // direct: androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType -> android.view.ViewParent
        result = androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType(v15, v2);
        v10 = result;
        if (v10 != null) goto L_003e;
        return v3;
        v11 = 1;
        if (v16 != null) goto L_0058;
        if (v17 == null) goto L_004a;
        goto L_0058;
        if (v1 == null) goto L_00fa;
        v0[v1] = v3;
        v0[v1] = v3;
        goto L_00fa;
        v4 = 0;
        v5 = 0;
        if (v1 == null) goto L_0078;
        v6 = v0.mView; // android.view.View
        android.view.View.getLocationInWindow(v6, v1);
        v4 = v0[v1];
        v5 = v0[v1];
        v12 = v4;
        v13 = v5;
        goto L_007c;
        v12 = v4;
        v13 = v5;
        if (v18 != null) goto L_009a;
        v4 = v0.mTempNestedScrollConsumed; // int[]
        if (v4 != null) goto L_0092;
        v4 = 2;
        v4 = new int[v4];
        v0.mTempNestedScrollConsumed = v4; // int[]
        v4 = v0.mTempNestedScrollConsumed; // int[]
        v14 = v4;
        goto L_009e;
        v14 = v18;
        v0[v14] = v3;
        v0[v14] = v3;
        v5 = v0.mView; // android.view.View
        v4 = v10;
        v6 = v16;
        v7 = v17;
        v8 = v14;
        v9 = v20;
        androidx.core.view.ViewParentCompat.onNestedPreScroll(v4, v5, v6, v7, v8, v9);
        if (v1 == null) goto L_00e2;
        v4 = v0.mView; // android.view.View
        android.view.View.getLocationInWindow(v4, v1);
        v4 = v0[v1];
        v4 -= v12;
        v0[v1] = v4;
        v4 = v0[v1];
        v4 -= v13;
        v0[v1] = v4;
        v4 = v0[v14];
        if (v4 != null) goto L_00f2;
        v4 = v0[v14];
        if (v4 == null) goto L_00f4;
        v3 = 1;
        return v3;
        v2 = v20;
        return v3;
    }

    public void run() {
        v7 = this;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0, java.lang.String p1, java.lang.String p2, java.lang.Runnable p3, java.lang.Runnable p4) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v19 = p3;
        v20 = p4;
        v21 = v31;
        v0 = v15;
        v1 = v20;
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v15);
        v2 = result;
        v3 = 0;
        if (v2 == null) goto L_00cc;
        v2 = v21;
        // direct: androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType -> android.view.ViewParent
        result = androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType(v15, v2);
        v11 = result;
        if (v11 != null) goto L_0042;
        return v3;
        v12 = 1;
        if (v16 != null) goto L_0064;
        if (v17 != null) goto L_0064;
        if (v18 != null) goto L_0064;
        if (v19 == null) goto L_0056;
        goto L_0064;
        if (v1 == null) goto L_00d0;
        v0[v1] = v3;
        v0[v1] = v3;
        goto L_00d0;
        v4 = 0;
        v5 = 0;
        if (v1 == null) goto L_0084;
        v6 = v0.mView; // android.view.View
        android.view.View.getLocationInWindow(v6, v1);
        v4 = v0[v1];
        v5 = v0[v1];
        v13 = v4;
        v14 = v5;
        goto L_0088;
        v13 = v4;
        v14 = v5;
        v5 = v0.mView; // android.view.View
        v4 = v11;
        v6 = v16;
        v7 = v17;
        v8 = v18;
        v9 = v19;
        v10 = v21;
        androidx.core.view.ViewParentCompat.onNestedScroll(v4, v5, v6, v7, v8, v9, v10);
        if (v1 == null) goto L_00ca;
        v4 = v0.mView; // android.view.View
        android.view.View.getLocationInWindow(v4, v1);
        v4 = v0[v1];
        v4 -= v13;
        v0[v1] = v4;
        v3 = v0[v1];
        v3 -= v14;
        v0[v1] = v3;
        return v12;
        v2 = v21;
        return v3;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0, java.lang.String p1, java.util.List p2, java.util.List p3) {
        v1 = this;
        v0 = 0;
        // virtual: androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent(v1, v0);
        v0 = result;
        return v0;
    }

    public void run() {
        v1 = this;
        v2 = v7;
        // direct: androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType -> android.view.ViewParent
        result = androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0, java.lang.String p1, int p2, java.lang.Runnable p3, java.lang.Runnable p4) {
        v1 = this;
        v0 = v1.mIsNestedScrollingEnabled; // boolean
        return v0;
    }

    public void onClick(android.view.View p0) {
        v1 = this;
        v0 = v1.mView; // android.view.View
        androidx.core.view.ViewCompat.stopNestedScroll(v0);
        return;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mView; // android.view.View
        androidx.core.view.ViewCompat.stopNestedScroll(v0);
        return;
    }

    public void onClick(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mIsNestedScrollingEnabled; // boolean
        if (v0 == null) goto L_001a;
        v0 = v1.mView; // android.view.View
        androidx.core.view.ViewCompat.stopNestedScroll(v0);
        v1.mIsNestedScrollingEnabled = v2; // boolean
        return;
    }

    public void onClick(android.content.DialogInterface p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        // virtual: androidx.core.view.NestedScrollingChildHelper.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.startNestedScroll(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        // virtual: androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent(v4, v6);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_001c;
        return v1;
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v4);
        v0 = result;
        if (v0 == null) goto L_0076;
        v0 = v4.mView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v2 = v4.mView; // android.view.View
        if (v0 == null) goto L_0076;
        v3 = v4.mView; // android.view.View
        // static: androidx.core.view.ViewParentCompat.onStartNestedScroll -> boolean
        result = androidx.core.view.ViewParentCompat.onStartNestedScroll(v0, v2, v3, v5, v6);
        v3 = result;
        if (v3 == null) goto L_005e;
        androidx.core.view.NestedScrollingChildHelper.setNestedScrollingParentForType(v4, v6, v0);
        v3 = v4.mView; // android.view.View
        androidx.core.view.ViewParentCompat.onNestedScrollAccepted(v0, v2, v3, v5, v6);
        return v1;
        v3 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v3 == null) goto L_006c;
        v2 = v0;
        v2 = (android.view.View) v0;
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v0);
        v0 = result;
        goto L_0038;
        v0 = 0;
        return v0;
    }

    public void onClick(android.view.View p0) {
        v1 = this;
        v0 = 0;
        androidx.core.view.NestedScrollingChildHelper.stopNestedScroll(v1, v0);
        return;
    }

    public void NestedScrollingChildHelper(com.hihidev.dev.MainActivity p0) {
        v2 = this;
        v3 = p0;
        // direct: androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType -> android.view.ViewParent
        result = androidx.core.view.NestedScrollingChildHelper.getNestedScrollingParentForType(v2, v3);
        v0 = result;
        if (v0 == null) goto L_0026;
        v1 = v2.mView; // android.view.View
        androidx.core.view.ViewParentCompat.onStopNestedScroll(v0, v1, v3);
        v1 = 0;
        androidx.core.view.NestedScrollingChildHelper.setNestedScrollingParentForType(v2, v3, v1);
        return;
    }

}
