package androidx.transition;

// Decompiled from: Landroidx/transition/ViewOverlayApi14;
 class ViewOverlayApi14 implements androidx.transition.ViewOverlayImpl {


    // --- Instance Fields ---
    protected androidx.transition.ViewOverlayApi14$OverlayViewGroup mOverlayViewGroup;

    private void ViewOverlayApi14() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

     void ViewOverlayApi14(android.content.Context p0, android.view.ViewGroup p1, android.view.View p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.transition.ViewOverlayApi14$OverlayViewGroup();
        v0 = /* new androidx.transition.ViewOverlayApi14$OverlayViewGroup(v2, v3, v4, v1); */ androidx.transition.ViewOverlayApi14$OverlayViewGroup.<init>(v0, v2, v3, v4, v1);
        v1.mOverlayViewGroup = v0; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        return;
    }

    static androidx.transition.ViewOverlayApi14 createFrom(android.view.View p0) {
        v5 = p0;
        // static: androidx.transition.ViewOverlayApi14.getContentView -> android.view.ViewGroup
        result = androidx.transition.ViewOverlayApi14.getContentView(v5);
        v0 = result;
        if (v0 == null) goto L_0054;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0040;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v2);
        v3 = result;
        v4 = (v3 instanceof androidx.transition.ViewOverlayApi14$OverlayViewGroup) ? 1 : 0;
        if (v4 == null) goto L_003a;
        v4 = v3;
        v4 = (androidx.transition.ViewOverlayApi14$OverlayViewGroup) v0;
        v4 = v4.mViewOverlay; // androidx.transition.ViewOverlayApi14
        return v4;
        v2 = v2 + 1;
        goto L_001a;
        v2 = new androidx.transition.ViewGroupOverlayApi14();
        // virtual: android.view.ViewGroup.getContext -> android.content.Context
        result = android.view.ViewGroup.getContext(v0);
        v3 = result;
        v2 = /* new androidx.transition.ViewGroupOverlayApi14(v3, v0, v5); */ androidx.transition.ViewGroupOverlayApi14.<init>(v2, v3, v0, v5);
        return v2;
        v1 = 0;
        return v1;
    }

    static android.view.ViewGroup getContentView(android.view.View p0) {
        v3 = p0;
        v0 = v3;
        if (v0 == null) goto L_004c;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v0);
        v1 = result;
        v2 = 16908290;
        if (v1 != v2) goto L_002c;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_002c;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        return v1;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        v1 = (v1 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_0006;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        v0 = v1;
        v0 = (android.view.ViewGroup) v0;
        goto L_0006;
        v1 = 0;
        return v1;
    }

    public void method_34963() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.add(v0, v2);
        return;
    }

    public void method_34964() {
        v1 = this;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.clear(v0);
        return;
    }

     void method_34967() {
        v1 = this;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        return v0;
    }

     void method_34968() {
        v1 = this;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        // virtual: androidx.transition.ViewOverlayApi14$OverlayViewGroup.isEmpty -> boolean
        result = androidx.transition.ViewOverlayApi14$OverlayViewGroup.isEmpty(v0);
        v0 = result;
        return v0;
    }

    public void method_34969() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOverlayViewGroup; // androidx.transition.ViewOverlayApi14$OverlayViewGroup
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.remove(v0, v2);
        return;
    }

}

// --- Inner/Anonymous class: ViewOverlayApi14$OverlayViewGroup$TouchInterceptor ---
// Decompiled from: Landroidx/transition/ViewOverlayApi14$OverlayViewGroup$TouchInterceptor;
 class ViewOverlayApi14$OverlayViewGroup$TouchInterceptor extends android.view.View {


     void TouchInterceptor(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new android.view.View(v1); */ android.view.View.<init>(v0, v1);
        return;
    }

}

// --- Inner/Anonymous class: ViewOverlayApi14$OverlayViewGroup ---
// Decompiled from: Landroidx/transition/ViewOverlayApi14$OverlayViewGroup;
 class ViewOverlayApi14$OverlayViewGroup extends android.view.ViewGroup {

    // --- Static Fields ---
    static java.lang.reflect.Method sInvalidateChildInParentFastMethod;

    // --- Instance Fields ---
     java.util.ArrayList mDrawables;
     android.view.ViewGroup mHostView;
     android.view.View mRequestingView;
     androidx.transition.ViewOverlayApi14 mViewOverlay;

    static {
        v0 = android.view.ViewGroup.class;
        v1 = "invalidateChildInParentFast";
        v2 = 3;
        v2 = new java.lang.Class[v2];
        v3 = 0;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v2] = v4;
        v3 = 1;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v2] = v4;
        v3 = 2;
        v4 = android.graphics.Rect.class;
        v0[v2] = v4;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v2);
        v0 = result;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.sInvalidateChildInParentFastMethod = v0; // static java.lang.reflect.Method
        goto L_003e;
        v0 = exception;
        return;
    }

     void OverlayViewGroup(android.content.Context p0, android.view.ViewGroup p1, android.view.View p2, androidx.transition.ViewOverlayApi14 p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new android.view.ViewGroup(v2); */ android.view.ViewGroup.<init>(v1, v2);
        v0 = 0;
        v1.mDrawables = v0; // java.util.ArrayList
        v1.mHostView = v3; // android.view.ViewGroup
        v1.mRequestingView = v4; // android.view.View
        // virtual: android.view.ViewGroup.getWidth -> int
        result = android.view.ViewGroup.getWidth(v3);
        v0 = result;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.setRight(v1, v0);
        // virtual: android.view.ViewGroup.getHeight -> int
        result = android.view.ViewGroup.getHeight(v3);
        v0 = result;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.setBottom(v1, v0);
        android.view.ViewGroup.addView(v3, v1);
        v1.mViewOverlay = v5; // androidx.transition.ViewOverlayApi14
        return;
    }

    private void getOffset(int[] p0) {
        v5 = this;
        v6 = p0;
        v0 = 2;
        v1 = new int[v0];
        v0 = new int[v0];
        v2 = v5.mHostView; // android.view.ViewGroup
        android.view.ViewGroup.getLocationOnScreen(v2, v1);
        v2 = v5.mRequestingView; // android.view.View
        android.view.View.getLocationOnScreen(v2, v0);
        v2 = 0;
        v3 = v0[v0];
        v4 = v0[v1];
        v3 -= v4;
        v0[v6] = v3;
        v2 = 1;
        v3 = v0[v0];
        v4 = v0[v1];
        v3 -= v4;
        v0[v6] = v3;
        return;
    }

    public void method_34922() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDrawables; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mDrawables = v0; // java.util.ArrayList
        v0 = v1.mDrawables; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v2);
        v0 = result;
        if (v0 != null) goto L_004c;
        v0 = v1.mDrawables; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v2);
        v0 = result;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.invalidate(v1, v0);
        android.graphics.drawable.Drawable.setCallback(v2, v1);
        return;
    }

    public void method_34923() {
        v6 = this;
        v7 = v12;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v7);
        v0 = result;
        v0 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        v1 = 1;
        if (v0 == null) goto L_009a;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v7);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        v2 = v6.mHostView; // android.view.ViewGroup
        if (v0 == v2) goto L_0082;
        // virtual: android.view.ViewGroup.getParent -> android.view.ViewParent
        result = android.view.ViewGroup.getParent(v0);
        v2 = result;
        if (v2 == null) goto L_0082;
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v0);
        v2 = result;
        if (v2 == null) goto L_0082;
        v2 = 2;
        v3 = new int[v2];
        v2 = new int[v2];
        android.view.ViewGroup.getLocationOnScreen(v0, v3);
        v4 = v6.mHostView; // android.view.ViewGroup
        android.view.ViewGroup.getLocationOnScreen(v4, v2);
        v4 = 0;
        v5 = v0[v3];
        v4 = v0[v2];
        v5 -= v4;
        androidx.core.view.ViewCompat.offsetLeftAndRight(v7, v5);
        v4 = v0[v3];
        v5 = v0[v2];
        v4 -= v5;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v4);
        android.view.ViewGroup.removeView(v0, v7);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v7);
        v2 = result;
        if (v2 == null) goto L_009a;
        android.view.ViewGroup.removeView(v0, v7);
        // virtual: androidx.transition.ViewOverlayApi14$OverlayViewGroup.getChildCount -> int
        result = androidx.transition.ViewOverlayApi14$OverlayViewGroup.getChildCount(v6);
        v0 = result;
        v0 -= v1;
        android.view.ViewGroup.addView(v6, v7, v0);
        return;
    }

    public void method_34924() {
        v1 = this;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.removeAllViews(v1);
        v0 = v1.mDrawables; // java.util.ArrayList
        if (v0 == null) goto L_0018;
        java.util.ArrayList.clear(v0);
        return;
    }

    protected void method_34925() {
        v6 = this;
        v7 = v12;
        v0 = 2;
        v1 = new int[v0];
        v0 = new int[v0];
        v2 = v6.mHostView; // android.view.ViewGroup
        android.view.ViewGroup.getLocationOnScreen(v2, v1);
        v2 = v6.mRequestingView; // android.view.View
        android.view.View.getLocationOnScreen(v2, v0);
        v2 = 0;
        v3 = v0[v0];
        v4 = v0[v1];
        v3 -= v4;
        v3 = (float) v3;
        v4 = 1;
        v5 = v0[v0];
        v4 = v0[v1];
        v5 -= v4;
        v4 = (float) v5;
        android.graphics.Canvas.translate(v7, v3, v4);
        v3 = new android.graphics.Rect();
        v4 = v6.mRequestingView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v4);
        v4 = result;
        v5 = v6.mRequestingView; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v5);
        v5 = result;
        v3 = /* new android.graphics.Rect(v2, v2, v4, v5); */ android.graphics.Rect.<init>(v3, v2, v2, v4, v5);
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v7, v3);
        android.view.ViewGroup.dispatchDraw(v6, v7);
        v3 = v6.mDrawables; // java.util.ArrayList
        if (v3 != null) goto L_0080;
        goto L_0088;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00aa;
        v4 = v6.mDrawables; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (android.graphics.drawable.Drawable) v0;
        android.graphics.drawable.Drawable.draw(v4, v7);
        v3 = v3 + 1;
        goto L_008a;
        return;
    }

    public void method_34926() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_34930() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mHostView; // android.view.ViewGroup
        if (v0 == null) goto L_0050;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v6);
        v0 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v1 = result;
        v2 = 2;
        v2 = new int[v2];
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.getOffset(v5, v2);
        v3 = 0;
        v3 = v0[v2];
        v3 += v0;
        v4 = 1;
        v4 = v0[v2];
        v4 += v1;
        android.graphics.Rect.offset(v7, v3, v4);
        v3 = v5.mHostView; // android.view.ViewGroup
        android.view.ViewGroup.invalidate(v3, v7);
        return;
    }

    public void method_34931() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mHostView; // android.view.ViewGroup
        if (v0 == null) goto L_0064;
        v0 = 0;
        v1 = v0[v5];
        v2 = 1;
        v3 = v0[v5];
        android.graphics.Rect.offset(v6, v1, v3);
        v1 = v4.mHostView; // android.view.ViewGroup
        v1 = (v1 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_005e;
        v0[v5] = v0;
        v0[v5] = v0;
        v1 = 2;
        v1 = new int[v1];
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.getOffset(v4, v1);
        v0 = v0[v1];
        v2 = v0[v1];
        android.graphics.Rect.offset(v6, v0, v2);
        // super: android.view.ViewGroup.invalidateChildInParent -> android.view.ViewParent
        result = android.view.ViewGroup.invalidateChildInParent(v4, v5, v6);
        v0 = result;
        return v0;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.invalidate(v4, v6);
        v0 = 0;
        return v0;
    }

    protected void method_34932() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v7.mHostView; // android.view.ViewGroup
        v0 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v0 == null) goto L_007a;
        v0 = androidx.transition.ViewOverlayApi14$OverlayViewGroup.sInvalidateChildInParentFastMethod; // static java.lang.reflect.Method
        if (v0 == null) goto L_007a;
        v0 = 2;
        v1 = new int[v0];
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.getOffset(v7, v1);
        v2 = androidx.transition.ViewOverlayApi14$OverlayViewGroup.sInvalidateChildInParentFastMethod; // static java.lang.reflect.Method
        v3 = v7.mHostView; // android.view.ViewGroup
        v4 = 3;
        v4 = new java.lang.Object[v4];
        v5 = 0;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v6 = result;
        v0[v4] = v6;
        v5 = 1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v6 = result;
        v0[v4] = v6;
        v0[v4] = v10;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v3, v4);
        goto L_007a;
        v0 = exception;
        java.lang.reflect.InvocationTargetException.printStackTrace(v0);
        goto L_007a;
        v0 = exception;
        java.lang.IllegalAccessException.printStackTrace(v0);
        v0 = 0;
        return v0;
    }

    public void method_34933() {
        v1 = this;
        v2 = v7;
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v2);
        v0 = result;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.invalidate(v1, v0);
        return;
    }

     void method_34934() {
        v1 = this;
        // virtual: androidx.transition.ViewOverlayApi14$OverlayViewGroup.getChildCount -> int
        result = androidx.transition.ViewOverlayApi14$OverlayViewGroup.getChildCount(v1);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = v1.mDrawables; // java.util.ArrayList
        if (v0 == null) goto L_0024;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    protected void method_34935() {
        v0 = this;
        v1 = v10;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        return;
    }

    public void method_34936() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDrawables; // java.util.ArrayList
        if (v0 == null) goto L_002c;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v2);
        v0 = result;
        androidx.transition.ViewOverlayApi14$OverlayViewGroup.invalidate(v1, v0);
        v0 = 0;
        android.graphics.drawable.Drawable.setCallback(v2, v0);
        return;
    }

    public void method_34937() {
        v1 = this;
        v2 = v7;
        android.view.ViewGroup.removeView(v1, v2);
        // virtual: androidx.transition.ViewOverlayApi14$OverlayViewGroup.isEmpty -> boolean
        result = androidx.transition.ViewOverlayApi14$OverlayViewGroup.isEmpty(v1);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = v1.mHostView; // android.view.ViewGroup
        android.view.ViewGroup.removeView(v0, v1);
        return;
    }

    protected void method_34941() {
        v1 = this;
        v2 = v7;
        // super: android.view.ViewGroup.verifyDrawable -> boolean
        result = android.view.ViewGroup.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.mDrawables; // java.util.ArrayList
        if (v0 == null) goto L_002a;
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

}
