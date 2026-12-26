package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/CardViewApi21Impl;
 class CardViewApi21Impl implements androidx.cardview.widget.CardViewImpl {


     void CardViewApi21Impl() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private androidx.cardview.widget.RoundRectDrawable getCardBackground(androidx.cardview.widget.CardViewDelegate p0) {
        v1 = this;
        v2 = p0;
        // interface: androidx.cardview.widget.CardViewDelegate.getCardBackground -> android.graphics.drawable.Drawable
        result = androidx.cardview.widget.CardViewDelegate.getCardBackground(v2);
        v0 = result;
        v0 = (androidx.cardview.widget.RoundRectDrawable) v0;
        return v0;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewApi21Impl.getCardBackground -> androidx.cardview.widget.RoundRectDrawable
        result = androidx.cardview.widget.CardViewApi21Impl.getCardBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawable.getColor -> android.content.res.ColorStateList
        result = androidx.cardview.widget.RoundRectDrawable.getColor(v0);
        v0 = result;
        return v0;
    }

    public void createGhostView(android.view.ViewGroup p0, androidx.transition.TransitionValues p1, androidx.transition.TransitionValues p2) {
        v1 = this;
        v2 = p0;
        // interface: androidx.cardview.widget.CardViewDelegate.getCardView -> android.view.View
        result = androidx.cardview.widget.CardViewDelegate.getCardView(v2);
        v0 = result;
        // virtual: android.view.View.getElevation -> float
        result = android.view.View.getElevation(v0);
        v0 = result;
        return v0;
    }

    public android.animation.ObjectAnimator createTransformAnimator(androidx.transition.TransitionValues p0, androidx.transition.TransitionValues p1, boolean p2) {
        v1 = this;
        v2 = p0;
        // direct: androidx.cardview.widget.CardViewApi21Impl.getCardBackground -> androidx.cardview.widget.RoundRectDrawable
        result = androidx.cardview.widget.CardViewApi21Impl.getCardBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawable.getPadding -> float
        result = androidx.cardview.widget.RoundRectDrawable.getPadding(v0);
        v0 = result;
        return v0;
    }

    public androidx.transition.TransitionValues getMatchedTransitionValues(android.view.View p0, boolean p1) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.cardview.widget.CardViewApi21Impl.getRadius -> float
        result = androidx.cardview.widget.CardViewApi21Impl.getRadius(v2, v3);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v0 = v0 * v1;
        return v0;
    }

    public androidx.transition.PathMotion getPathMotion() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.cardview.widget.CardViewApi21Impl.getRadius -> float
        result = androidx.cardview.widget.CardViewApi21Impl.getRadius(v2, v3);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v0 = v0 * v1;
        return v0;
    }

    public boolean getReparent() {
        v1 = this;
        v2 = v7;
        // direct: androidx.cardview.widget.CardViewApi21Impl.getCardBackground -> androidx.cardview.widget.RoundRectDrawable
        result = androidx.cardview.widget.CardViewApi21Impl.getCardBackground(v1, v2);
        v0 = result;
        // virtual: androidx.cardview.widget.RoundRectDrawable.getRadius -> float
        result = androidx.cardview.widget.RoundRectDrawable.getRadius(v0);
        v0 = result;
        return v0;
    }

    public boolean getReparentWithOverlay() {
        v0 = this;
        return;
    }

    public java.lang.String[] getTransitionProperties() {
        v3 = this;
        v4 = v14;
        v5 = v15;
        v6 = v16;
        v7 = v17;
        v8 = v18;
        v9 = v19;
        v0 = new androidx.cardview.widget.RoundRectDrawable();
        v0 = /* new androidx.cardview.widget.RoundRectDrawable(v6, v7); */ androidx.cardview.widget.RoundRectDrawable.<init>(v0, v6, v7);
        androidx.cardview.widget.CardViewDelegate.setCardBackground(v4, v0);
        // interface: androidx.cardview.widget.CardViewDelegate.getCardView -> android.view.View
        result = androidx.cardview.widget.CardViewDelegate.getCardView(v4);
        v1 = result;
        v2 = 1;
        android.view.View.setClipToOutline(v1, v2);
        android.view.View.setElevation(v1, v8);
        androidx.cardview.widget.CardViewApi21Impl.setMaxElevation(v3, v4, v9);
        return;
    }

    public boolean isValidTarget(android.view.View p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.cardview.widget.CardViewApi21Impl.getMaxElevation -> float
        result = androidx.cardview.widget.CardViewApi21Impl.getMaxElevation(v1, v2);
        v0 = result;
        androidx.cardview.widget.CardViewApi21Impl.setMaxElevation(v1, v2, v0);
        return;
    }

    public boolean parentsMatch(android.view.ViewGroup p0, android.view.ViewGroup p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.cardview.widget.CardViewApi21Impl.getMaxElevation -> float
        result = androidx.cardview.widget.CardViewApi21Impl.getMaxElevation(v1, v2);
        v0 = result;
        androidx.cardview.widget.CardViewApi21Impl.setMaxElevation(v1, v2, v0);
        return;
    }

    public void setIdentityTransforms(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // direct: androidx.cardview.widget.CardViewApi21Impl.getCardBackground -> androidx.cardview.widget.RoundRectDrawable
        result = androidx.cardview.widget.CardViewApi21Impl.getCardBackground(v1, v2);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawable.setColor(v0, v3);
        return;
    }

    public void setMatricesForParent(androidx.transition.TransitionValues p0, androidx.transition.TransitionValues p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // interface: androidx.cardview.widget.CardViewDelegate.getCardView -> android.view.View
        result = androidx.cardview.widget.CardViewDelegate.getCardView(v2);
        v0 = result;
        android.view.View.setElevation(v0, v3);
        return;
    }

    public void setReparent(boolean p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        // direct: androidx.cardview.widget.CardViewApi21Impl.getCardBackground -> androidx.cardview.widget.RoundRectDrawable
        result = androidx.cardview.widget.CardViewApi21Impl.getCardBackground(v3, v4);
        v0 = result;
        // interface: androidx.cardview.widget.CardViewDelegate.getUseCompatPadding -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getUseCompatPadding(v4);
        v1 = result;
        // interface: androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap(v4);
        v2 = result;
        androidx.cardview.widget.RoundRectDrawable.setPadding(v0, v5, v1, v2);
        androidx.cardview.widget.CardViewApi21Impl.updatePadding(v3, v4);
        return;
    }

    public void setReparentWithOverlay(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // direct: androidx.cardview.widget.CardViewApi21Impl.getCardBackground -> androidx.cardview.widget.RoundRectDrawable
        result = androidx.cardview.widget.CardViewApi21Impl.getCardBackground(v1, v2);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawable.setRadius(v0, v3);
        return;
    }

    public void setTransforms(android.view.View p0, float p1, float p2, float p3, float p4, float p5, float p6, float p7, float p8) {
        v5 = this;
        v6 = p0;
        // interface: androidx.cardview.widget.CardViewDelegate.getUseCompatPadding -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getUseCompatPadding(v6);
        v0 = result;
        if (v0 != null) goto L_001e;
        v0 = 0;
        androidx.cardview.widget.CardViewDelegate.setShadowPadding(v6, v0, v0, v0, v0);
        return;
        // virtual: androidx.cardview.widget.CardViewApi21Impl.getMaxElevation -> float
        result = androidx.cardview.widget.CardViewApi21Impl.getMaxElevation(v5, v6);
        v0 = result;
        // virtual: androidx.cardview.widget.CardViewApi21Impl.getRadius -> float
        result = androidx.cardview.widget.CardViewApi21Impl.getRadius(v5, v6);
        v1 = result;
        // interface: androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap(v6);
        v2 = result;
        // static: androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(v0, v1, v2);
        v2 = result;
        v2 = (double) v2;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v2, v3);
        v2 = result;
        v2 = (int) v2;
        // interface: androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap -> boolean
        result = androidx.cardview.widget.CardViewDelegate.getPreventCornerOverlap(v6);
        v3 = result;
        // static: androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(v0, v1, v3);
        v3 = result;
        v3 = (double) v3;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v3, v4);
        v3 = result;
        v3 = (int) v3;
        androidx.cardview.widget.CardViewDelegate.setShadowPadding(v6, v2, v3, v2, v3);
        return;
    }

}
