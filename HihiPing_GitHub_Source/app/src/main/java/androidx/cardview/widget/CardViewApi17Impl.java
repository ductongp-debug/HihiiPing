package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/CardViewApi17Impl;
 class CardViewApi17Impl extends androidx.cardview.widget.CardViewBaseImpl {


     void CardViewApi17Impl() {
        v0 = this;
        v0 = /* new androidx.cardview.widget.CardViewBaseImpl(); */ androidx.cardview.widget.CardViewBaseImpl.<init>(v0);
        return;
    }

    public void restore(android.view.View p0) {
        v1 = this;
        v0 = new androidx.cardview.widget.CardViewApi17Impl$1();
        v0 = /* new androidx.cardview.widget.CardViewApi17Impl$1(v1); */ androidx.cardview.widget.CardViewApi17Impl$1.<init>(v0, v1);
        androidx.cardview.widget.RoundRectDrawableWithShadow.sRoundRectHelper = v0; // static androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper
        return;
    }

}
