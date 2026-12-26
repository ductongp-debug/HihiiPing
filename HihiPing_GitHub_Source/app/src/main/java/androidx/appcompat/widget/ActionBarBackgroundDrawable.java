package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActionBarBackgroundDrawable;
 class ActionBarBackgroundDrawable extends android.graphics.drawable.Drawable {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ActionBarContainer mContainer;

    public void ActionBarBackgroundDrawable(androidx.appcompat.widget.ActionBarContainer p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v0);
        v0.mContainer = v1; // androidx.appcompat.widget.ActionBarContainer
        return;
    }

    public void setFullScreen(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mIsSplit; // boolean
        if (v0 == null) goto L_0030;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0070;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mSplitBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v2);
        goto L_0070;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_004a;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v2);
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mStackedBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0070;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mIsStacked; // boolean
        if (v0 == null) goto L_0070;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mStackedBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v2);
        return;
    }

    public void setItemCount(int p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void setMaxScrollX(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mIsSplit; // boolean
        if (v0 == null) goto L_0030;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mSplitBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_004a;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mSplitBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.getOutline(v0, v2);
        goto L_004a;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_004a;
        v0 = v1.mContainer; // androidx.appcompat.widget.ActionBarContainer
        v0 = v0.mBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.getOutline(v0, v2);
        return;
    }

    public void setMaxScrollX(android.view.accessibility.AccessibilityRecord p0, int p1) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void setMaxScrollY(int p0) {
        v0 = this;
        v1 = p0;
        return;
    }

}
