package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/ScrollerCompat;
public final class ScrollerCompat {


    // --- Instance Fields ---
     android.widget.OverScroller mScroller;

     void ScrollerCompat(android.content.Context p0, android.view.animation.Interpolator p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new android.widget.OverScroller();
        if (v3 == null) goto L_0022;
        v0 = /* new android.widget.OverScroller(v2, v3); */ android.widget.OverScroller.<init>(v0, v2, v3);
        goto L_0028;
        v0 = /* new android.widget.OverScroller(v2); */ android.widget.OverScroller.<init>(v0, v2);
        v1.mScroller = v0; // android.widget.OverScroller
        return;
    }

    public static androidx.core.widget.ScrollerCompat create(android.content.Context p0) {
        v1 = p0;
        v0 = 0;
        // static: androidx.core.widget.ScrollerCompat.create -> androidx.core.widget.ScrollerCompat
        result = androidx.core.widget.ScrollerCompat.create(v1, v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.widget.ScrollerCompat create(android.content.Context p0, android.view.animation.Interpolator p1) {
        v1 = p0;
        v2 = p1;
        v0 = new androidx.core.widget.ScrollerCompat();
        v0 = /* new androidx.core.widget.ScrollerCompat(v1, v2); */ androidx.core.widget.ScrollerCompat.<init>(v0, v1, v2);
        return v0;
    }

    public void method_24277() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.abortAnimation(v0);
        return;
    }

    public void method_24278() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.computeScrollOffset -> boolean
        result = android.widget.OverScroller.computeScrollOffset(v0);
        v0 = result;
        return v0;
    }

    public void method_24281() {
        v10 = this;
        v11 = v23;
        v12 = v24;
        v13 = v25;
        v14 = v26;
        v15 = v27;
        v16 = v28;
        v17 = v29;
        v18 = v30;
        v0 = v10;
        v1 = v0.mScroller; // android.widget.OverScroller
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        android.widget.OverScroller.fling(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        return;
    }

    public void method_24282() {
        v12 = this;
        v13 = v27;
        v14 = v28;
        v15 = v29;
        v16 = v30;
        v17 = v31;
        v18 = v32;
        v19 = v33;
        v20 = v34;
        v21 = v35;
        v22 = v36;
        v0 = v12;
        v1 = v0.mScroller; // android.widget.OverScroller
        v2 = v13;
        v3 = v14;
        v4 = v15;
        v5 = v16;
        v6 = v17;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        v10 = v21;
        v11 = v22;
        android.widget.OverScroller.fling(v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11);
        return;
    }

    public void method_24283() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrVelocity -> float
        result = android.widget.OverScroller.getCurrVelocity(v0);
        v0 = result;
        return v0;
    }

    public void method_24284() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrX -> int
        result = android.widget.OverScroller.getCurrX(v0);
        v0 = result;
        return v0;
    }

    public void method_24285() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v0);
        v0 = result;
        return v0;
    }

    public void method_24286() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getFinalX -> int
        result = android.widget.OverScroller.getFinalX(v0);
        v0 = result;
        return v0;
    }

    public void method_24287() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getFinalY -> int
        result = android.widget.OverScroller.getFinalY(v0);
        v0 = result;
        return v0;
    }

    public void method_24288() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.isFinished -> boolean
        result = android.widget.OverScroller.isFinished(v0);
        v0 = result;
        return v0;
    }

    public void method_24289() {
        v1 = this;
        v0 = v1.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.isOverScrolled -> boolean
        result = android.widget.OverScroller.isOverScrolled(v0);
        v0 = result;
        return v0;
    }

    public void method_24290() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.notifyHorizontalEdgeReached(v0, v2, v3, v4);
        return;
    }

    public void method_24291() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.notifyVerticalEdgeReached(v0, v2, v3, v4);
        return;
    }

    public void method_24292() {
        v7 = this;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v13 = v23;
        v0 = v7.mScroller; // android.widget.OverScroller
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        result = android.widget.OverScroller.springBack(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public void method_24293() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.startScroll(v0, v2, v3, v4, v5);
        return;
    }

    public void method_24294() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = v6.mScroller; // android.widget.OverScroller
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        android.widget.OverScroller.startScroll(v0, v1, v2, v3, v4, v5);
        return;
    }

}
