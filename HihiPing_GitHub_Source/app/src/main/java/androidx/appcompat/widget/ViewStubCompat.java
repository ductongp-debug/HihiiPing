package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ViewStubCompat;
public final class ViewStubCompat extends android.view.View {


    // --- Instance Fields ---
    private androidx.appcompat.widget.ViewStubCompat$OnInflateListener mInflateListener;
    private int mInflatedId;
    private java.lang.ref.WeakReference mInflatedViewRef;
    private android.view.LayoutInflater mInflater;
    private int mLayoutResource;

    public void ViewStubCompat(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ViewStubCompat(v2, v3, v0); */ androidx.appcompat.widget.ViewStubCompat.<init>(v1, v2, v3, v0);
        return;
    }

    public void ViewStubCompat(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new android.view.View(v5, v6, v7); */ android.view.View.<init>(v4, v5, v6, v7);
        v0 = 0;
        v4.mLayoutResource = v0; // int
        v1 = androidx.appcompat.R$styleable.ViewStubCompat; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v1, v7, v0);
        v1 = result;
        v2 = androidx.appcompat.R$styleable.ViewStubCompat_android_inflatedId; // static int
        v3 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v3);
        v2 = result;
        v4.mInflatedId = v2; // int
        v2 = androidx.appcompat.R$styleable.ViewStubCompat_android_layout; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v0 = result;
        v4.mLayoutResource = v0; // int
        v0 = androidx.appcompat.R$styleable.ViewStubCompat_android_id; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v0, v3);
        v0 = result;
        androidx.appcompat.widget.ViewStubCompat.setId(v4, v0);
        android.content.res.TypedArray.recycle(v1);
        v0 = 8;
        androidx.appcompat.widget.ViewStubCompat.setVisibility(v4, v0);
        v0 = 1;
        androidx.appcompat.widget.ViewStubCompat.setWillNotDraw(v4, v0);
        return;
    }

    static {
        v0 = v5;
        v1 = v6;
        return;
    }

    public void ViewStubCompat() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void ViewStubCompat(androidx.swiperefreshlayout.widget.CircleImageView p0, int p1) {
        v1 = this;
        v0 = v1.mInflatedId; // int
        return v0;
    }

    public void draw(android.graphics.Canvas p0, android.graphics.Paint p1) {
        v1 = this;
        v0 = v1.mInflater; // android.view.LayoutInflater
        return v0;
    }

    public android.graphics.RectF rect() {
        v1 = this;
        v0 = v1.mLayoutResource; // int
        return v0;
    }

    public void ViewStubCompat(android.content.Context p0, int p1) {
        v7 = this;
        // virtual: androidx.appcompat.widget.ViewStubCompat.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.ViewStubCompat.getParent(v7);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_00ba;
        v1 = v7.mLayoutResource; // int
        if (v1 == null) goto L_00a8;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        v2 = v7.mInflater; // android.view.LayoutInflater
        if (v2 == null) goto L_0034;
        v2 = v7.mInflater; // android.view.LayoutInflater
        goto L_0044;
        // virtual: androidx.appcompat.widget.ViewStubCompat.getContext -> android.content.Context
        result = androidx.appcompat.widget.ViewStubCompat.getContext(v7);
        v2 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v2);
        v2 = result;
        v3 = v7.mLayoutResource; // int
        v4 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v2, v3, v1, v4);
        v3 = result;
        v4 = v7.mInflatedId; // int
        v5 = -1;
        if (v4 == v5) goto L_0062;
        android.view.View.setId(v3, v4);
        // virtual: android.view.ViewGroup.indexOfChild -> int
        result = android.view.ViewGroup.indexOfChild(v1, v7);
        v4 = result;
        android.view.ViewGroup.removeViewInLayout(v1, v7);
        // virtual: androidx.appcompat.widget.ViewStubCompat.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.ViewStubCompat.getLayoutParams(v7);
        v5 = result;
        if (v5 == null) goto L_0084;
        android.view.ViewGroup.addView(v1, v3, v4, v5);
        goto L_008a;
        android.view.ViewGroup.addView(v1, v3, v4);
        v6 = new java.lang.ref.WeakReference();
        v6 = /* new java.lang.ref.WeakReference(v3); */ java.lang.ref.WeakReference.<init>(v6, v3);
        v7.mInflatedViewRef = v6; // java.lang.ref.WeakReference
        v6 = v7.mInflateListener; // androidx.appcompat.widget.ViewStubCompat$OnInflateListener
        if (v6 == null) goto L_00a6;
        androidx.appcompat.widget.ViewStubCompat$OnInflateListener.onInflate(v6, v7, v3);
        return v3;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "ViewStub must have a valid layoutResource";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        v1 = new java.lang.IllegalStateException();
        v2 = "ViewStub must have a non-null ViewGroup viewParent";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    protected void bringToFront() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.appcompat.widget.ViewStubCompat.setMeasuredDimension(v1, v0, v0);
        return;
    }

    public boolean elevationSupported() {
        v0 = this;
        v1 = v6;
        v0.mInflatedId = v1; // int
        return;
    }

    public android.view.animation.Animation getAnimation() {
        v0 = this;
        v1 = v6;
        v0.mInflater = v1; // android.view.LayoutInflater
        return;
    }

    public android.graphics.drawable.Drawable getBackground() {
        v0 = this;
        v1 = v6;
        v0.mLayoutResource = v1; // int
        return;
    }

    public int getHeight() {
        v0 = this;
        v1 = v6;
        v0.mInflateListener = v1; // androidx.appcompat.widget.ViewStubCompat$OnInflateListener
        return;
    }

    public int getMeasuredHeight() {
        v3 = this;
        v4 = v9;
        v0 = v3.mInflatedViewRef; // java.lang.ref.WeakReference
        if (v0 == null) goto L_003a;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        if (v0 == null) goto L_0028;
        android.view.View.setVisibility(v0, v4);
        goto L_0050;
        v1 = new java.lang.IllegalStateException();
        v2 = "setVisibility called on un-referenced view";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
        android.view.View.setVisibility(v3, v4);
        if (v4 == null) goto L_004a;
        v0 = 4;
        if (v4 != v0) goto L_0050;
        // virtual: androidx.appcompat.widget.ViewStubCompat.inflate -> android.view.View
        result = androidx.appcompat.widget.ViewStubCompat.inflate(v3);
        return;
    }

}
