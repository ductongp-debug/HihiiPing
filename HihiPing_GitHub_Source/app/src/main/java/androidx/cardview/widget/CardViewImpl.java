package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/CardViewImpl;
 interface CardViewImpl {


    public abstract android.content.res.ColorStateList getBackgroundColor(androidx.cardview.widget.CardViewDelegate p0);

    public abstract float getElevation(androidx.cardview.widget.CardViewDelegate p0);

    public abstract float getMaxElevation(androidx.cardview.widget.CardViewDelegate p0);

    public abstract float getMinHeight(androidx.cardview.widget.CardViewDelegate p0);

    public abstract float getMinWidth(androidx.cardview.widget.CardViewDelegate p0);

    public abstract float getRadius(androidx.cardview.widget.CardViewDelegate p0);

    public abstract void initStatic();

    public abstract void initialize(androidx.cardview.widget.CardViewDelegate p0, android.content.Context p1, android.content.res.ColorStateList p2, float p3, float p4, float p5);

    public abstract void onCompatPaddingChanged(androidx.cardview.widget.CardViewDelegate p0);

    public abstract void onPreventCornerOverlapChanged(androidx.cardview.widget.CardViewDelegate p0);

    public abstract void setBackgroundColor(androidx.cardview.widget.CardViewDelegate p0, android.content.res.ColorStateList p1);

    public abstract void setElevation(androidx.cardview.widget.CardViewDelegate p0, float p1);

    public abstract void setMaxElevation(androidx.cardview.widget.CardViewDelegate p0, float p1);

    public abstract void setRadius(androidx.cardview.widget.CardViewDelegate p0, float p1);

    public abstract void updatePadding(androidx.cardview.widget.CardViewDelegate p0);

}
