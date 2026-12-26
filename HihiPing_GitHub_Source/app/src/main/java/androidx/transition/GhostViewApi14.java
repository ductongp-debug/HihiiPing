package androidx.transition;

// Decompiled from: Landroidx/transition/GhostViewApi14;
 class GhostViewApi14 extends android.view.View implements androidx.transition.GhostViewImpl {


    // --- Instance Fields ---
     android.graphics.Matrix mCurrentMatrix;
    private int mDeltaX;
    private int mDeltaY;
    private final android.graphics.Matrix mMatrix;
    private final android.view.ViewTreeObserver$OnPreDrawListener mOnPreDrawListener;
     int mReferences;
     android.view.ViewGroup mStartParent;
     android.view.View mStartView;
    final android.view.View mView;

     void GhostViewApi14(android.view.View p0) {
        v2 = this;
        v3 = p0;
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v3);
        v0 = result;
        v2 = /* new android.view.View(v0); */ android.view.View.<init>(v2, v0);
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v2.mMatrix = v0; // android.graphics.Matrix
        v0 = new androidx.transition.GhostViewApi14$1();
        v0 = /* new androidx.transition.GhostViewApi14$1(v2); */ androidx.transition.GhostViewApi14$1.<init>(v0, v2);
        v2.mOnPreDrawListener = v0; // android.view.ViewTreeObserver$OnPreDrawListener
        v2.mView = v3; // android.view.View
        v0 = 2;
        v1 = 0;
        androidx.transition.GhostViewApi14.setLayerType(v2, v0, v1);
        return;
    }

    static androidx.transition.GhostViewImpl addGhost(android.view.View p0, android.view.ViewGroup p1) {
        v3 = p0;
        v4 = p1;
        // static: androidx.transition.GhostViewApi14.getGhostView -> androidx.transition.GhostViewApi14
        result = androidx.transition.GhostViewApi14.getGhostView(v3);
        v0 = result;
        if (v0 != null) goto L_0036;
        // static: androidx.transition.GhostViewApi14.findFrameLayout -> android.widget.FrameLayout
        result = androidx.transition.GhostViewApi14.findFrameLayout(v4);
        v1 = result;
        if (v1 != null) goto L_0024;
        v2 = 0;
        return v2;
        v2 = new androidx.transition.GhostViewApi14();
        v2 = /* new androidx.transition.GhostViewApi14(v3); */ androidx.transition.GhostViewApi14.<init>(v2, v3);
        v0 = v2;
        android.widget.FrameLayout.addView(v1, v0);
        v1 = v0.mReferences; // int
        v1 = v1 + 1;
        v0.mReferences = v1; // int
        return v0;
    }

    private static android.widget.FrameLayout findFrameLayout(android.view.ViewGroup p0) {
        v2 = p0;
        v0 = (v2 instanceof android.widget.FrameLayout) ? 1 : 0;
        if (v0 != null) goto L_0028;
        // virtual: android.view.ViewGroup.getParent -> android.view.ViewParent
        result = android.view.ViewGroup.getParent(v2);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 != null) goto L_0020;
        v1 = 0;
        return v1;
        v2 = v0;
        v2 = (android.view.ViewGroup) v0;
        goto L_0004;
        v0 = v2;
        v0 = (android.widget.FrameLayout) v0;
        return v0;
    }

    static androidx.transition.GhostViewApi14 getGhostView(android.view.View p0) {
        v1 = p0;
        v0 = androidx.transition.R$id.ghost_view; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v1, v0);
        v0 = result;
        v0 = (androidx.transition.GhostViewApi14) v0;
        return v0;
    }

    static void removeGhost(android.view.View p0) {
        v3 = p0;
        // static: androidx.transition.GhostViewApi14.getGhostView -> androidx.transition.GhostViewApi14
        result = androidx.transition.GhostViewApi14.getGhostView(v3);
        v0 = result;
        if (v0 == null) goto L_0042;
        v1 = v0.mReferences; // int
        v1 = v1 + -1;
        v0.mReferences = v1; // int
        if (v1 > 0) goto L_0042;
        // virtual: androidx.transition.GhostViewApi14.getParent -> android.view.ViewParent
        result = androidx.transition.GhostViewApi14.getParent(v0);
        v1 = result;
        v2 = (v1 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v2 == null) goto L_0042;
        v2 = v1;
        v2 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.endViewTransition(v2, v0);
        android.view.ViewGroup.removeView(v2, v0);
        return;
    }

    private static void setGhostView(android.view.View p0, androidx.transition.GhostViewApi14 p1) {
        v1 = p0;
        v2 = p1;
        v0 = androidx.transition.R$id.ghost_view; // static int
        android.view.View.setTag(v1, v0, v2);
        return;
    }

    protected void method_34081() {
        v6 = this;
        android.view.View.onAttachedToWindow(v6);
        v0 = v6.mView; // android.view.View
        androidx.transition.GhostViewApi14.setGhostView(v0, v6);
        v0 = 2;
        v1 = new int[v0];
        v0 = new int[v0];
        androidx.transition.GhostViewApi14.getLocationOnScreen(v6, v1);
        v2 = v6.mView; // android.view.View
        android.view.View.getLocationOnScreen(v2, v0);
        v2 = 0;
        v3 = v0[v0];
        v3 = (float) v3;
        v4 = v6.mView; // android.view.View
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v4);
        v4 = result;
        v3 -= v4;
        v3 = (int) v3;
        v0[v0] = v3;
        v3 = 1;
        v4 = v0[v0];
        v4 = (float) v4;
        v5 = v6.mView; // android.view.View
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v5);
        v5 = result;
        v4 -= v5;
        v4 = (int) v4;
        v0[v0] = v4;
        v4 = v0[v0];
        v2 = v0[v1];
        v4 -= v2;
        v6.mDeltaX = v4; // int
        v2 = v0[v0];
        v3 = v0[v1];
        v2 -= v3;
        v6.mDeltaY = v2; // int
        v2 = v6.mView; // android.view.View
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v2);
        v2 = result;
        v3 = v6.mOnPreDrawListener; // android.view.ViewTreeObserver$OnPreDrawListener
        android.view.ViewTreeObserver.addOnPreDrawListener(v2, v3);
        v2 = v6.mView; // android.view.View
        v3 = 4;
        android.view.View.setVisibility(v2, v3);
        return;
    }

    protected void method_34082() {
        v2 = this;
        v0 = v2.mView; // android.view.View
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v0);
        v0 = result;
        v1 = v2.mOnPreDrawListener; // android.view.ViewTreeObserver$OnPreDrawListener
        android.view.ViewTreeObserver.removeOnPreDrawListener(v0, v1);
        v0 = v2.mView; // android.view.View
        v1 = 0;
        android.view.View.setVisibility(v0, v1);
        v0 = v2.mView; // android.view.View
        v1 = 0;
        androidx.transition.GhostViewApi14.setGhostView(v0, v1);
        android.view.View.onDetachedFromWindow(v2);
        return;
    }

    protected void method_34083() {
        v3 = this;
        v4 = v9;
        v0 = v3.mMatrix; // android.graphics.Matrix
        v1 = v3.mCurrentMatrix; // android.graphics.Matrix
        android.graphics.Matrix.set(v0, v1);
        v0 = v3.mMatrix; // android.graphics.Matrix
        v1 = v3.mDeltaX; // int
        v1 = (float) v1;
        v2 = v3.mDeltaY; // int
        v2 = (float) v2;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v0, v1, v2);
        v0 = v3.mMatrix; // android.graphics.Matrix
        android.graphics.Canvas.setMatrix(v4, v0);
        v0 = v3.mView; // android.view.View
        android.view.View.draw(v0, v4);
        return;
    }

    public void method_34085() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        v0.mStartParent = v1; // android.view.ViewGroup
        v0.mStartView = v2; // android.view.View
        return;
    }

    public void method_34088() {
        v2 = this;
        v3 = v8;
        android.view.View.setVisibility(v2, v3);
        v0 = v2.mView; // android.view.View
        if (v3 != null) goto L_001a;
        v1 = 4;
        goto L_001c;
        v1 = 0;
        android.view.View.setVisibility(v0, v1);
        return;
    }

}
