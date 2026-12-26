package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/CardViewBaseImpl;
 class CardViewBaseImpl implements androidx.cardview.widget.CardViewImpl {


    // --- Instance Fields ---
    final android.graphics.RectF mCornerRect;

     void CardViewBaseImpl() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v1.mCornerRect = v0; // android.graphics.RectF
        return;
    }

    private androidx.cardview.widget.RoundRectDrawableWithShadow createBackground(android.content.Context p0, android.content.res.ColorStateList p1, float p2, float p3, float p4) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v6 = new androidx.cardview.widget.RoundRectDrawableWithShadow();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v1 = result;
        v0 = v6;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.cardview.widget.RoundRectDrawableWithShadow.<init>(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    private androidx.cardview.widget.RoundRectDrawableWithShadow getShadowBackground(androidx.cardview.widget.CardViewDelegate p0) {
        v1 = this;
        v2 = p0;
        // interface: androidx.cardview.widget.CardViewDelegate.getCardBackground -> android.graphics.drawable.Drawable
        result = androidx.cardview.widget.CardViewDelegate.getCardBackground(v2);
        v0 = result;
        v0 = (androidx.cardview.widget.RoundRectDrawableWithShadow) v0;
        return v0;
    }

    public androidx.transition.Transition addListener(androidx.transition.Transition$TransitionListener p0) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getColor -> android.content.res.ColorStateList
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getColor(v0);
        v0 = result;
        return v0;
    }

    public void captureStartValues(androidx.transition.TransitionValues p0) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getShadowSize -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getShadowSize(v0);
        v0 = result;
        return v0;
    }

    public android.animation.Animator createAnimation(android.view.View p0, float p1, float p2) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getMaxShadowSize -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getMaxShadowSize(v0);
        v0 = result;
        return v0;
    }

    public int getMode() {
        v1 = this;
        v2 = v7;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getMinHeight -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getMinHeight(v0);
        v0 = result;
        return v0;
    }

    public float getStartAlpha(androidx.transition.TransitionValues p0, float p1) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getMinWidth -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getMinWidth(v0);
        v0 = result;
        return v0;
    }

    public android.animation.Animator onAppear(android.view.ViewGroup p0, android.view.View p1, androidx.transition.TransitionValues p2, androidx.transition.TransitionValues p3) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getCornerRadius -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getCornerRadius(v0);
        v0 = result;
        return v0;
    }

    public void setMode(int p0) {
        v1 = this;
        v0 = new androidx.cardview.widget.CardViewBaseImpl$1();
        v0 = /* new androidx.cardview.widget.CardViewBaseImpl$1(v1); */ androidx.cardview.widget.CardViewBaseImpl$1.<init>(v0, v1);
        androidx.cardview.widget.RoundRectDrawableWithShadow.sRoundRectHelper = v0; // static androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper
        return;
    }

    public void CardViewBaseImpl(float[] p0) {
        v6 = this;
        v7 = p0;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v0 = v6;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        result = androidx.cardview.widget.CardViewBaseImpl.createBackground(v0, v1, v2, v3, v4, v5); // androidx.cardview.widget.RoundRectDrawableWithShadow
        v0 = result;
        // interface: androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap(v7);
        v1 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setAddPaddingForCorners(v0, v1);
        androidx.cardview.widget.CardViewDelegate.setCardBackground(v7, v0);
        androidx.cardview.widget.CardViewBaseImpl.updatePadding(v6, v7);
        return;
    }

    public java.lang.Object evaluate(float p0, java.lang.Object p1, java.lang.Object p2) {
        v0 = this;
        v1 = p0;
        return;
    }

    public float[] evaluate(float p0, float[] p1, float[] p2) {
        v2 = this;
        v3 = p0;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v2, v3);
        v0 = result;
        // interface: androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap(v3);
        v1 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setAddPaddingForCorners(v0, v1);
        androidx.cardview.widget.CardViewBaseImpl.updatePadding(v2, v3);
        return;
    }

    public void CardViewBaseImpl(androidx.transition.FragmentTransitionSupport p0, android.graphics.Rect p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setColor(v0, v3);
        return;
    }

    public android.graphics.Rect onGetEpicenter(androidx.transition.Transition p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setShadowSize(v0, v3);
        return;
    }

    public void CardViewBaseImpl(androidx.transition.FragmentTransitionSupport p0, android.view.View p1, java.util.ArrayList p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setMaxShadowSize(v0, v3);
        androidx.cardview.widget.CardViewBaseImpl.updatePadding(v1, v2);
        return;
    }

    public void onTransitionCancel(androidx.transition.Transition p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v1, v2);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setCornerRadius(v0, v3);
        androidx.cardview.widget.CardViewBaseImpl.updatePadding(v1, v2);
        return;
    }

    public void onTransitionEnd(androidx.transition.Transition p0) {
        v5 = this;
        v6 = p0;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        // direct: androidx.cardview.widget.CardViewBaseImpl.getShadowBackground -> androidx.cardview.widget.RoundRectDrawableWithShadow
        result = androidx.cardview.widget.CardViewBaseImpl.getShadowBackground(v5, v6);
        v1 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.getMaxShadowAndCornerPadding(v1, v0);
        // virtual: androidx.cardview.widget.CardViewBaseImpl.getMinWidth -> float
        result = androidx.cardview.widget.CardViewBaseImpl.getMinWidth(v5, v6);
        v1 = result;
        v1 = (double) v1;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v1, v2);
        v1 = result;
        v1 = (int) v1;
        // virtual: androidx.cardview.widget.CardViewBaseImpl.getMinHeight -> float
        result = androidx.cardview.widget.CardViewBaseImpl.getMinHeight(v5, v6);
        v2 = result;
        v2 = (double) v2;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v2, v3);
        v2 = result;
        v2 = (int) v2;
        androidx.cardview.widget.CardViewDelegate.setMinWidthHeightInternal(v6, v1, v2);
        v1 = v0.left; // int
        v2 = v0.top; // int
        v3 = v0.right; // int
        v4 = v0.bottom; // int
        androidx.cardview.widget.CardViewDelegate.setShadowPadding(v6, v1, v2, v3, v4);
        return;
    }

}

// --- Inner/Anonymous class: CardViewBaseImpl$1 ---
// Decompiled from: Landroidx/cardview/widget/CardViewBaseImpl$1;
 class CardViewBaseImpl$1 implements androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper {


    // --- Instance Fields ---
    final androidx.cardview.widget.CardViewBaseImpl this$0;

     void 1(androidx.cardview.widget.CardViewBaseImpl p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.cardview.widget.CardViewBaseImpl
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public android.graphics.Rect getEpicenter() {
        v16 = this;
        v17 = v25;
        v18 = v26;
        v19 = v27;
        v20 = v28;
        v0 = v16;
        v7 = v17;
        v8 = v18;
        v1 = 2.0f; // 0x40000000
        v9 = v19 * v1;
        result = android.graphics.RectF.width(v18); // float
        v1 = result;
        v1 -= v9;
        v10 = 1.0f; // 0x3f800000
        v11 = v1 - v10;
        result = android.graphics.RectF.height(v18); // float
        v1 = result;
        v1 -= v9;
        v12 = v1 - v10;
        v1 = cmpl-float(v19, v10);
        if (v1 < 0) goto L_0186;
        v1 = 0.5f; // 0x3f000000
        v13 = v19 + v1;
        v1 = v0.this$0; // androidx.cardview.widget.CardViewBaseImpl
        v1 = v1.mCornerRect; // android.graphics.RectF
        v2 = -v13;
        v3 = -v13;
        android.graphics.RectF.set(v1, v2, v3, v13, v13);
        result = android.graphics.Canvas.save(v17); // int
        v14 = result;
        v1 = v8.left; // float
        v1 += v13;
        v2 = v8.top; // float
        v2 += v13;
        android.graphics.Canvas.translate(v7, v1, v2);
        v1 = v0.this$0; // androidx.cardview.widget.CardViewBaseImpl
        v2 = v1.mCornerRect; // android.graphics.RectF
        v3 = 180.0f; // 0x43340000
        v4 = 90.0f; // 0x42b40000
        v5 = 1;
        v1 = v17;
        v6 = v20;
        android.graphics.Canvas.drawArc(v1, v2, v3, v4, v5, v6);
        v15 = 0;
        android.graphics.Canvas.translate(v7, v11, v15);
        v6 = 90.0f; // 0x42b40000
        android.graphics.Canvas.rotate(v7, v6);
        v1 = v0.this$0; // androidx.cardview.widget.CardViewBaseImpl
        v2 = v1.mCornerRect; // android.graphics.RectF
        v1 = v17;
        v10 = 90.0f; // 0x42b40000
        v6 = v20;
        android.graphics.Canvas.drawArc(v1, v2, v3, v4, v5, v6);
        android.graphics.Canvas.translate(v7, v12, v15);
        android.graphics.Canvas.rotate(v7, v10);
        v1 = v0.this$0; // androidx.cardview.widget.CardViewBaseImpl
        v2 = v1.mCornerRect; // android.graphics.RectF
        v1 = v17;
        android.graphics.Canvas.drawArc(v1, v2, v3, v4, v5, v6);
        android.graphics.Canvas.translate(v7, v11, v15);
        android.graphics.Canvas.rotate(v7, v10);
        v1 = v0.this$0; // androidx.cardview.widget.CardViewBaseImpl
        v2 = v1.mCornerRect; // android.graphics.RectF
        v1 = v17;
        android.graphics.Canvas.drawArc(v1, v2, v3, v4, v5, v6);
        android.graphics.Canvas.restoreToCount(v7, v14);
        v1 = v8.left; // float
        v1 += v13;
        v2 = 1.0f; // 0x3f800000
        v3 = v1 - v2;
        v4 = v8.top; // float
        v1 = v8.right; // float
        v1 -= v13;
        v5 = v1 + v2;
        v1 = v8.top; // float
        v6 = v1 + v13;
        v1 = v17;
        v2 = v3;
        v3 = v4;
        v4 = v5;
        v5 = v6;
        v6 = v20;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        v1 = v8.left; // float
        v1 += v13;
        v2 = 1.0f; // 0x3f800000
        v3 = v1 - v2;
        v1 = v8.bottom; // float
        v4 = v1 - v13;
        v1 = v8.right; // float
        v1 -= v13;
        v5 = v1 + v2;
        v6 = v8.bottom; // float
        v1 = v17;
        v2 = v3;
        v3 = v4;
        v4 = v5;
        v5 = v6;
        v6 = v20;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        v2 = v8.left; // float
        v1 = v8.top; // float
        v3 = v1 + v19;
        v4 = v8.right; // float
        v1 = v8.bottom; // float
        v5 = v1 - v19;
        v1 = v17;
        v6 = v20;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        return;
    }

}
