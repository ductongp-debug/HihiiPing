package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/EdgeEffectCompat;
public final class EdgeEffectCompat {


    // --- Instance Fields ---
    private android.widget.EdgeEffect mEdgeEffect;

    public void EdgeEffectCompat(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new android.widget.EdgeEffect();
        v0 = /* new android.widget.EdgeEffect(v2); */ android.widget.EdgeEffect.<init>(v0, v2);
        v1.mEdgeEffect = v0; // android.widget.EdgeEffect
        return;
    }

    public static void onPull(android.widget.EdgeEffect p0, float p1, float p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        android.widget.EdgeEffect.onPull(v2, v3, v4);
        goto L_0026;
        android.widget.EdgeEffect.onPull(v2, v3);
        return;
    }

    public java.lang.Object[] toArray(java.lang.Object[] p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean hasNext() {
        v1 = this;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        android.widget.EdgeEffect.finish(v0);
        return;
    }

    public java.lang.Object next() {
        v1 = this;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v0);
        v0 = result;
        return v0;
    }

    public int previousIndex() {
        v1 = this;
        v2 = v7;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onAbsorb(v0, v2);
        v0 = 1;
        return v0;
    }

    public void EdgeEffectCompat(java.lang.String p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onPull(v0, v2);
        v0 = 1;
        return v0;
    }

    public void EdgeEffectCompat(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        androidx.core.widget.EdgeEffectCompat.onPull(v0, v2, v3);
        v0 = 1;
        return v0;
    }

    public java.lang.Object clone() {
        v1 = this;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v0);
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v0);
        v0 = result;
        return v0;
    }

    public boolean equals(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mEdgeEffect; // android.widget.EdgeEffect
        android.widget.EdgeEffect.setSize(v0, v2, v3);
        return;
    }

}
