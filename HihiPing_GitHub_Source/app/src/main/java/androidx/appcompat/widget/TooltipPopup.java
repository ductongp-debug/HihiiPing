package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TooltipPopup;
 class TooltipPopup {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final android.view.View mContentView;
    private final android.content.Context mContext;
    private final android.view.WindowManager$LayoutParams mLayoutParams;
    private final android.widget.TextView mMessageView;
    private final int[] mTmpAnchorPos;
    private final int[] mTmpAppPos;
    private final android.graphics.Rect mTmpDisplayFrame;

    static {
        v0 = "TooltipPopup";
        androidx.appcompat.widget.TooltipPopup.TAG = v0; // static java.lang.String
        return;
    }

     void TooltipPopup(android.content.Context p0) {
        v4 = this;
        v5 = p0;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        v0 = new android.view.WindowManager$LayoutParams();
        v0 = /* new android.view.WindowManager$LayoutParams(); */ android.view.WindowManager$LayoutParams.<init>(v0);
        v4.mLayoutParams = v0; // android.view.WindowManager$LayoutParams
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v4.mTmpDisplayFrame = v1; // android.graphics.Rect
        v1 = 2;
        v2 = new int[v1];
        v4.mTmpAnchorPos = v2; // int[]
        v1 = new int[v1];
        v4.mTmpAppPos = v1; // int[]
        v4.mContext = v5; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v5);
        v1 = result;
        v2 = androidx.appcompat.R$layout.abc_tooltip; // static int
        v3 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v2, v3);
        v1 = result;
        v4.mContentView = v1; // android.view.View
        v2 = androidx.appcompat.R$id.message; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v2);
        v1 = result;
        v1 = (android.widget.TextView) v0;
        v4.mMessageView = v1; // android.widget.TextView
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v1 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v1);
        v1 = result;
        android.view.WindowManager$LayoutParams.setTitle(v0, v1);
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v5);
        v1 = result;
        v0.packageName = v1; // java.lang.String
        v1 = 1002;
        v0.type = v1; // int
        v1 = -2;
        v0.width = v1; // int
        v0.height = v1; // int
        v1 = -3;
        v0.format = v1; // int
        v1 = androidx.appcompat.R$style.Animation_AppCompat_Tooltip; // static int
        v0.windowAnimations = v1; // int
        v1 = 24;
        v0.flags = v1; // int
        return;
    }

    private void computePosition(android.view.View p0, int p1, int p2, boolean p3, android.view.WindowManager$LayoutParams p4) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v21 = p4;
        v0 = v16;
        v1 = v21;
        result = android.view.View.getApplicationWindowToken(v17); // android.os.IBinder
        v2 = result;
        v1.token = v2; // android.os.IBinder
        v2 = v0.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        v3 = androidx.appcompat.R$dimen.tooltip_precise_anchor_threshold; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v2, v3);
        v2 = result;
        result = android.view.View.getWidth(v17); // int
        v3 = result;
        if (v3 < v2) goto L_0056;
        v3 = v18;
        goto L_0062;
        result = android.view.View.getWidth(v17); // int
        v3 = result;
        v3 = v3 / 2;
        result = android.view.View.getHeight(v17); // int
        v4 = result;
        if (v4 < v2) goto L_0090;
        v4 = v0.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v4 = result;
        v5 = androidx.appcompat.R$dimen.tooltip_precise_anchor_extra_offset; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v4, v5);
        v4 = result;
        v5 = v19 + v4;
        v4 = v19 - v4;
        goto L_009a;
        result = android.view.View.getHeight(v17); // int
        v5 = result;
        v4 = 0;
        v6 = 49;
        v1.gravity = v6; // int
        v6 = v0.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v6);
        v6 = result;
        if (v20 == null) goto L_00b8;
        v7 = androidx.appcompat.R$dimen.tooltip_y_offset_touch; // static int
        goto L_00bc;
        v7 = androidx.appcompat.R$dimen.tooltip_y_offset_non_touch; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v6, v7);
        v6 = result;
        result = androidx.appcompat.widget.TooltipPopup.getAppRootView(v17); // android.view.View
        v7 = result;
        if (v7 != null) goto L_00e4;
        v8 = "TooltipPopup";
        v9 = "Cannot find app view";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v8, v9);
        return;
        v8 = v0.mTmpDisplayFrame; // android.graphics.Rect
        android.view.View.getWindowVisibleDisplayFrame(v7, v8);
        v8 = v0.mTmpDisplayFrame; // android.graphics.Rect
        v8 = v8.left; // int
        v9 = 0;
        if (v8 >= 0) goto L_0158;
        v8 = v0.mTmpDisplayFrame; // android.graphics.Rect
        v8 = v8.top; // int
        if (v8 >= 0) goto L_0158;
        v8 = v0.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v8 = result;
        v10 = "status_bar_height";
        v11 = "dimen";
        v12 = "android";
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v8, v10, v11, v12);
        v10 = result;
        if (v10 == null) goto L_013c;
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v8, v10);
        v11 = result;
        goto L_013e;
        v11 = 0;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v8);
        v12 = result;
        v13 = v0.mTmpDisplayFrame; // android.graphics.Rect
        v14 = v12.widthPixels; // int
        v15 = v12.heightPixels; // int
        android.graphics.Rect.set(v13, v9, v11, v14, v15);
        v8 = v0.mTmpAppPos; // int[]
        android.view.View.getLocationOnScreen(v7, v8);
        v8 = v0.mTmpAnchorPos; // int[]
        v10 = v17;
        android.view.View.getLocationOnScreen(v10, v8);
        v8 = v0.mTmpAnchorPos; // int[]
        v11 = v0[v8];
        v12 = v0.mTmpAppPos; // int[]
        v13 = v0[v12];
        v11 -= v13;
        v0[v8] = v11;
        v11 = 1;
        v13 = v0[v8];
        v12 = v0[v12];
        v13 -= v12;
        v0[v8] = v13;
        v8 = v0[v8];
        v8 += v3;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v7);
        v12 = result;
        v12 = v12 / 2;
        v8 -= v12;
        v1.x = v8; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v9, v9);
        v8 = result;
        v9 = v0.mContentView; // android.view.View
        android.view.View.measure(v9, v8, v8);
        v9 = v0.mContentView; // android.view.View
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v9);
        v9 = result;
        v12 = v0.mTmpAnchorPos; // int[]
        v13 = v0[v12];
        v13 += v4;
        v13 -= v6;
        v13 -= v9;
        v11 = v0[v12];
        v11 += v5;
        v11 += v6;
        if (v20 == null) goto L_01f6;
        if (v13 < 0) goto L_01f0;
        v1.y = v13; // int
        goto L_0214;
        v1.y = v11; // int
        goto L_0214;
        v12 = v11 + v9;
        v14 = v0.mTmpDisplayFrame; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v14);
        v14 = result;
        if (v12 > v14) goto L_0210;
        v1.y = v11; // int
        goto L_0214;
        v1.y = v13; // int
        return;
    }

    private static android.view.View getAppRootView(android.view.View p0) {
        v4 = p0;
        // virtual: android.view.View.getRootView -> android.view.View
        result = android.view.View.getRootView(v4);
        v0 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v2 = (v1 instanceof android.view.WindowManager$LayoutParams) ? 1 : 0;
        if (v2 == null) goto L_002e;
        v2 = v1;
        v2 = (android.view.WindowManager$LayoutParams) v0;
        v2 = v2.type; // int
        v3 = 2;
        if (v2 != v3) goto L_002e;
        return v0;
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v4);
        v2 = result;
        v3 = (v2 instanceof android.content.ContextWrapper) ? 1 : 0;
        if (v3 == null) goto L_006e;
        v3 = (v2 instanceof android.app.Activity) ? 1 : 0;
        if (v3 == null) goto L_005e;
        v3 = v2;
        v3 = (android.app.Activity) v0;
        // virtual: android.app.Activity.getWindow -> android.view.Window
        result = android.app.Activity.getWindow(v3);
        v3 = result;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v3);
        v3 = result;
        return v3;
        v3 = v2;
        v3 = (android.content.ContextWrapper) v0;
        // virtual: android.content.ContextWrapper.getBaseContext -> android.content.Context
        result = android.content.ContextWrapper.getBaseContext(v3);
        v2 = result;
        goto L_0036;
        return v0;
    }

     void setCoveredFadeColor(int p0) {
        v2 = this;
        // virtual: androidx.appcompat.widget.TooltipPopup.isShowing -> boolean
        result = androidx.appcompat.widget.TooltipPopup.isShowing(v2);
        v0 = result;
        if (v0 != null) goto L_0012;
        return;
        v0 = v2.mContext; // android.content.Context
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        v1 = v2.mContentView; // android.view.View
        android.view.WindowManager.removeView(v0, v1);
        return;
    }

     void setMeasuredDimension(int p0, int p1) {
        v1 = this;
        v0 = v1.mContentView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

     void setPanelSlideListener(androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener p0) {
        v7 = this;
        v8 = p0;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        // virtual: androidx.appcompat.widget.TooltipPopup.isShowing -> boolean
        result = androidx.appcompat.widget.TooltipPopup.isShowing(v7);
        v0 = result;
        if (v0 == null) goto L_002a;
        androidx.appcompat.widget.TooltipPopup.hide(v7);
        v0 = v7.mMessageView; // android.widget.TextView
        android.widget.TextView.setText(v0, v12);
        v6 = v7.mLayoutParams; // android.view.WindowManager$LayoutParams
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        androidx.appcompat.widget.TooltipPopup.computePosition(v1, v2, v3, v4, v5, v6);
        v0 = v7.mContext; // android.content.Context
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        v1 = v7.mContentView; // android.view.View
        v2 = v7.mLayoutParams; // android.view.WindowManager$LayoutParams
        android.view.WindowManager.addView(v0, v1, v2);
        return;
    }

}
