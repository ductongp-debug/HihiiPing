package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/CardViewDelegate;
 interface CardViewDelegate {


    public abstract android.graphics.drawable.Drawable getCardBackground();

    public abstract android.view.View getCardView();

    public abstract boolean getPreventCornerOverlap();

    public abstract boolean getUseCompatPadding();

    public abstract void setCardBackground(android.graphics.drawable.Drawable p0);

    public abstract void setMinWidthHeightInternal(int p0, int p1);

    public abstract void setShadowPadding(int p0, int p1, int p2, int p3);

}
