package androidx.collection;

// Decompiled from: Landroidx/collection/CircularIntArray;
public final class CircularIntArray {


    // --- Instance Fields ---
    private int mCapacityBitmask;
    private int[] mElements;
    private int mHead;
    private int mTail;

    public void CircularIntArray() {
        v1 = this;
        v0 = 8;
        v1 = /* new androidx.collection.CircularIntArray(v0); */ androidx.collection.CircularIntArray.<init>(v1, v0);
        return;
    }

    public void CircularIntArray(int p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 1;
        if (v3 < v0) goto L_0060;
        v1 = 2.0f; // 0x40000000
        if (v3 > v1) goto L_004e;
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
        v1 = new int[v0];
        v2.mElements = v1; // int[]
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
        v0 = v7.mElements; // int[]
        v1 = v0.length;
        v2 = v7.mHead; // int
        v3 = v1 - v2;
        v4 = v1 << 1;
        if (v4 < 0) goto L_004a;
        v5 = new int[v4];
        v6 = 0;
        java.lang.System.arraycopy(v0, v2, v5, v6, v3);
        v0 = v7.mElements; // int[]
        v2 = v7.mHead; // int
        java.lang.System.arraycopy(v0, v6, v5, v3, v2);
        v7.mElements = v5; // int[]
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

    public androidx.transition.Transition clone() {
        v2 = this;
        v3 = v8;
        v0 = v2.mHead; // int
        v0 = v0 + -1;
        v1 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v2.mHead = v0; // int
        v1 = v2.mElements; // int[]
        v0[v1] = v3;
        v1 = v2.mTail; // int
        if (v0 != v1) goto L_0030;
        androidx.collection.CircularIntArray.doubleCapacity(v2);
        return;
    }

    public java.lang.Object clone() {
        v2 = this;
        v3 = v8;
        v0 = v2.mElements; // int[]
        v1 = v2.mTail; // int
        v0[v0] = v3;
        v1 = v1 + 1;
        v0 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v2.mTail = v0; // int
        v1 = v2.mHead; // int
        if (v0 != v1) goto L_0030;
        androidx.collection.CircularIntArray.doubleCapacity(v2);
        return;
    }

    public void createAnimators(android.view.ViewGroup p0, androidx.transition.TransitionValuesMaps p1, androidx.transition.TransitionValuesMaps p2, java.util.ArrayList p3, java.util.ArrayList p4) {
        v1 = this;
        v0 = v1.mHead; // int
        v1.mTail = v0; // int
        return;
    }

    public androidx.transition.Transition excludeTarget(int p0, boolean p1) {
        v3 = this;
        v4 = p0;
        if (v4 < 0) goto L_002e;
        // virtual: androidx.collection.CircularIntArray.size -> int
        result = androidx.collection.CircularIntArray.size(v3);
        v0 = result;
        if (v4 >= v0) goto L_002e;
        v0 = v3.mElements; // int[]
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

    public androidx.transition.Transition excludeTarget(android.view.View p0, boolean p1) {
        v2 = this;
        v0 = v2.mHead; // int
        v1 = v2.mTail; // int
        if (v0 == v1) goto L_001a;
        v1 = v2.mElements; // int[]
        v0 = v0[v1];
        return v0;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public androidx.transition.Transition excludeTarget(java.lang.Class p0, boolean p1) {
        v3 = this;
        v0 = v3.mHead; // int
        v1 = v3.mTail; // int
        if (v0 == v1) goto L_0024;
        v0 = v3.mElements; // int[]
        v1 = v1 + -1;
        v2 = v3.mCapacityBitmask; // int
        v1 &= v2;
        v0 = v0[v0];
        return v0;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public androidx.transition.Transition excludeTarget(java.lang.String p0, boolean p1) {
        v2 = this;
        v0 = v2.mHead; // int
        v1 = v2.mTail; // int
        if (v0 != v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void forceToEnd(android.view.ViewGroup p0) {
        v3 = this;
        v0 = v3.mHead; // int
        v1 = v3.mTail; // int
        if (v0 == v1) goto L_0028;
        v1 = v3.mElements; // int[]
        v1 = v0[v1];
        v0 = v0 + 1;
        v2 = v3.mCapacityBitmask; // int
        v0 &= v2;
        v3.mHead = v0; // int
        return v1;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public androidx.transition.Transition$EpicenterCallback getEpicenterCallback() {
        v2 = this;
        v0 = v2.mHead; // int
        v1 = v2.mTail; // int
        if (v0 == v1) goto L_0028;
        v1 = v1 + -1;
        v0 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v1 = v2.mElements; // int[]
        v1 = v0[v1];
        v2.mTail = v0; // int
        return v1;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public android.animation.TimeInterpolator getInterpolator() {
        v2 = this;
        v3 = v8;
        if (v3 > 0) goto L_000e;
        return;
        // virtual: androidx.collection.CircularIntArray.size -> int
        result = androidx.collection.CircularIntArray.size(v2);
        v0 = result;
        if (v3 > v0) goto L_002c;
        v0 = v2.mTail; // int
        v0 -= v3;
        v1 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v2.mTail = v0; // int
        return;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public androidx.transition.TransitionValues getMatchedTransitionValues(android.view.View p0, boolean p1) {
        v2 = this;
        v3 = p0;
        if (v3 > 0) goto L_000e;
        return;
        // virtual: androidx.collection.CircularIntArray.size -> int
        result = androidx.collection.CircularIntArray.size(v2);
        v0 = result;
        if (v3 > v0) goto L_002c;
        v0 = v2.mHead; // int
        v0 += v3;
        v1 = v2.mCapacityBitmask; // int
        v0 &= v1;
        v2.mHead = v0; // int
        return;
        v0 = new java.lang.ArrayIndexOutOfBoundsException();
        v0 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v0);
        throw v0;
    }

    public int getOrdering() {
        v2 = this;
        v0 = v2.mTail; // int
        v1 = v2.mHead; // int
        v0 -= v1;
        v1 = v2.mCapacityBitmask; // int
        v0 &= v1;
        return v0;
    }

}
