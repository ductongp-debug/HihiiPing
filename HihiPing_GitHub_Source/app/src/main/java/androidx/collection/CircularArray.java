package androidx.collection;

// Decompiled from: Landroidx/collection/CircularArray;
public final class CircularArray {


    // --- Instance Fields ---
    private int mCapacityBitmask;
    private java.lang.Object[] mElements;
    private int mHead;
    private int mTail;

    public void CircularArray() {
        v1 = this;
        v0 = 8;
        v1 = /* new androidx.collection.CircularArray(v0); */ androidx.collection.CircularArray.<init>(v1, v0);
        return;
    }

    public void CircularArray(int p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 1;
        if (v3 < v0) goto L_0064;
        v1 = 2.0f; // 0x40000000
        if (v3 > v1) goto L_0052;
        // static: java.lang.Integer.bitCount -> int
        result = java.lang.Integer.bitCount(v3);
        v1 = result;
        if (v1 == v0) goto L_003a;
        v1 = v3 + -1;
        // static: java.lang.Integer.highestOneBit -> int
        result = java.lang.Integer.highestOneBit(v1);
        v1 = result;
        v0 = v1 << 1;
        goto L_003c;
        v0 = v3;
        v1 = v0 + -1;
        v2.mCapacityBitmask = v1; // int
        v1 = new java.lang.Object[v0];
        v1 = (java.lang.Object[]) v0;
        v2.mElements = v1; // java.lang.Object[]
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "capacity must be <= 2^30";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "capacity must be >= 1";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private void doubleCapacity() {
        v7 = this;
        v0 = v7.mElements; // java.lang.Object[]
        v1 = v0.length;
        v2 = v7.mHead; // int
        v3 = v1 - v2;
        v4 = v1 << 1;
        if (v4 < 0) goto L_0050;
        v5 = new java.lang.Object[v4];
        v6 = 0;
        java.lang.System.arraycopy(v0, v2, v5, v6, v3);
        v0 = v7.mElements; // java.lang.Object[]
        v2 = v7.mHead; // int
        java.lang.System.arraycopy(v0, v6, v5, v3, v2);
        v0 = v5;
        v0 = (java.lang.Object[]) v0;
        v7.mElements = v0; // java.lang.Object[]
        v7.mHead = v6; // int
        v7.mTail = v1; // int
        v0 = v4 + -1;
        v7.mCapacityBitmask = v0; // int
        return;
        v0 = new java.lang.RuntimeException();
        v2 = "Max array capacity exceeded";
        v0 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v0, v2);
        throw v0;
    }

    public void sceneChangeSetup(android.view.ViewGroup p0, androidx.transition.Transition p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mHead; // int
        v0 = v0 + -1;
        v1 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v2.mHead = v0; // int
        v1 = v2.mElements; // java.lang.Object[]
        v0[v1] = v3;
        v1 = v2.mTail; // int
        if (v0 != v1) goto L_0030;
        androidx.collection.CircularArray.doubleCapacity(v2);
        return;
    }

    public void setTransition(androidx.transition.Scene p0, androidx.transition.Scene p1, androidx.transition.Transition p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mElements; // java.lang.Object[]
        v1 = v2.mTail; // int
        v0[v0] = v3;
        v1 = v1 + 1;
        v0 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v2.mTail = v0; // int
        v1 = v2.mHead; // int
        if (v0 != v1) goto L_0030;
        androidx.collection.CircularArray.doubleCapacity(v2);
        return;
    }

    public void setTransition(androidx.transition.Scene p0, androidx.transition.Transition p1) {
        v1 = this;
        // virtual: androidx.collection.CircularArray.size -> int
        result = androidx.collection.CircularArray.size(v1);
        v0 = result;
        androidx.collection.CircularArray.removeFromStart(v1, v0);
        return;
    }

    public void CircularArray() {
        v3 = this;
        v4 = v9;
        if (v4 < 0) goto L_002e;
        // virtual: androidx.collection.CircularArray.size -> int
        result = androidx.collection.CircularArray.size(v3);
        v0 = result;
        if (v4 >= v0) goto L_002e;
        v0 = v3.mElements; // java.lang.Object[]
        v1 = v3.mHead; // int
        v1 += v4;
        v2 = v3.mCapacityBitmask; // int
        v1 &= v2;
        v0 = v0[v0];
        return v0;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        v0 = v2.mHead; // int
        v1 = v2.mTail; // int
        if (v0 == v1) goto L_001a;
        v1 = v2.mElements; // java.lang.Object[]
        v0 = v0[v1];
        return v0;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public java.lang.String[] getPropagationProperties() {
        v3 = this;
        v0 = v3.mHead; // int
        v1 = v3.mTail; // int
        if (v0 == v1) goto L_0024;
        v0 = v3.mElements; // java.lang.Object[]
        v1 = v1 + -1;
        v2 = v3.mCapacityBitmask; // int
        v1 &= v2;
        v0 = v0[v0];
        return v0;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public long getStartDelay(android.view.ViewGroup p0, androidx.transition.Transition p1, androidx.transition.TransitionValues p2, androidx.transition.TransitionValues p3) {
        v2 = this;
        v0 = v2.mHead; // int
        v1 = v2.mTail; // int
        if (v0 != v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void CircularArray(androidx.transition.TransitionSet p0, androidx.transition.Transition p1) {
        v4 = this;
        v0 = v4.mHead; // int
        v1 = v4.mTail; // int
        if (v0 == v1) goto L_002e;
        v1 = v4.mElements; // java.lang.Object[]
        v2 = v0[v1];
        v3 = 0;
        v0[v1] = v3;
        v0 = v0 + 1;
        v1 = v4.mCapacityBitmask; // int
        v0 &= v1;
        v4.mHead = v0; // int
        return v2;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public void onTransitionEnd(androidx.transition.Transition p0) {
        v4 = this;
        v0 = v4.mHead; // int
        v1 = v4.mTail; // int
        if (v0 == v1) goto L_002e;
        v1 = v1 + -1;
        v0 = v4.mCapacityBitmask; // int
        v0 &= v1;
        v1 = v4.mElements; // java.lang.Object[]
        v2 = v0[v1];
        v3 = 0;
        v0[v1] = v3;
        v4.mTail = v0; // int
        return v2;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public void CircularArray(androidx.transition.TransitionSet p0) {
        v6 = this;
        v7 = p0;
        if (v7 > 0) goto L_000e;
        return;
        // virtual: androidx.collection.CircularArray.size -> int
        result = androidx.collection.CircularArray.size(v6);
        v0 = result;
        if (v7 > v0) goto L_007c;
        v0 = 0;
        v1 = v6.mTail; // int
        if (v7 >= v1) goto L_0028;
        v0 = v1 - v7;
        v1 = v0;
        v2 = v6.mTail; // int
        v3 = 0;
        if (v1 >= v2) goto L_0042;
        v2 = v6.mElements; // java.lang.Object[]
        v0[v2] = v3;
        v1 = v1 + 1;
        goto L_002a;
        v1 = v2 - v0;
        v7 -= v1;
        v2 -= v1;
        v6.mTail = v2; // int
        if (v7 <= 0) goto L_007a;
        v2 = v6.mElements; // java.lang.Object[]
        v2 = v2.length;
        v6.mTail = v2; // int
        v2 -= v7;
        v4 = v2;
        v5 = v6.mTail; // int
        if (v4 >= v5) goto L_0076;
        v5 = v6.mElements; // java.lang.Object[]
        v0[v5] = v3;
        v4 = v4 + 1;
        goto L_0060;
        v6.mTail = v2; // int
        return;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public void onTransitionEnd(androidx.transition.Transition p0) {
        v5 = this;
        v6 = p0;
        if (v6 > 0) goto L_000e;
        return;
        // virtual: androidx.collection.CircularArray.size -> int
        result = androidx.collection.CircularArray.size(v5);
        v0 = result;
        if (v6 > v0) goto L_007c;
        v0 = v5.mElements; // java.lang.Object[]
        v0 = v0.length;
        v1 = v5.mHead; // int
        v2 = v0 - v1;
        if (v6 >= v2) goto L_0030;
        v0 = v1 + v6;
        v1 = v5.mHead; // int
        v2 = 0;
        if (v1 >= v0) goto L_0048;
        v3 = v5.mElements; // java.lang.Object[]
        v0[v3] = v2;
        v1 = v1 + 1;
        goto L_0034;
        v1 = v5.mHead; // int
        v3 = v0 - v1;
        v6 -= v3;
        v1 += v3;
        v4 = v5.mCapacityBitmask; // int
        v1 &= v4;
        v5.mHead = v1; // int
        if (v6 <= 0) goto L_007a;
        v1 = 0;
        if (v1 >= v6) goto L_0076;
        v4 = v5.mElements; // java.lang.Object[]
        v0[v4] = v2;
        v1 = v1 + 1;
        goto L_0064;
        v5.mHead = v6; // int
        return;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public void onTransitionStart(androidx.transition.Transition p0) {
        v2 = this;
        v0 = v2.mTail; // int
        v1 = v2.mHead; // int
        v0 -= v1;
        v1 = v2.mCapacityBitmask; // int
        v0 &= v1;
        return v0;
    }

}
