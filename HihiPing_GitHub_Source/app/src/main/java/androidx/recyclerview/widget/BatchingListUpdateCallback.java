package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/BatchingListUpdateCallback;
public class BatchingListUpdateCallback implements androidx.recyclerview.widget.ListUpdateCallback {

    // --- Static Fields ---
    private static final int TYPE_ADD;
    private static final int TYPE_CHANGE;
    private static final int TYPE_NONE;
    private static final int TYPE_REMOVE;

    // --- Instance Fields ---
     int mLastEventCount;
     java.lang.Object mLastEventPayload;
     int mLastEventPosition;
     int mLastEventType;
    final androidx.recyclerview.widget.ListUpdateCallback mWrapped;

    public void BatchingListUpdateCallback(androidx.recyclerview.widget.ListUpdateCallback p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mLastEventType = v0; // int
        v0 = -1;
        v1.mLastEventPosition = v0; // int
        v1.mLastEventCount = v0; // int
        v0 = 0;
        v1.mLastEventPayload = v0; // java.lang.Object
        v1.mWrapped = v2; // androidx.recyclerview.widget.ListUpdateCallback
        return;
    }

    public void method_28859() {
        v4 = this;
        v0 = v4.mLastEventType; // int
        if (v0 != null) goto L_000e;
        return;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0056;
        v0 = v4.mWrapped; // androidx.recyclerview.widget.ListUpdateCallback
        v1 = v4.mLastEventPosition; // int
        v2 = v4.mLastEventCount; // int
        v3 = v4.mLastEventPayload; // java.lang.Object
        androidx.recyclerview.widget.ListUpdateCallback.onChanged(v0, v1, v2, v3);
        goto L_0056;
        v0 = v4.mWrapped; // androidx.recyclerview.widget.ListUpdateCallback
        v1 = v4.mLastEventPosition; // int
        v2 = v4.mLastEventCount; // int
        androidx.recyclerview.widget.ListUpdateCallback.onRemoved(v0, v1, v2);
        goto L_0056;
        v0 = v4.mWrapped; // androidx.recyclerview.widget.ListUpdateCallback
        v1 = v4.mLastEventPosition; // int
        v2 = v4.mLastEventCount; // int
        androidx.recyclerview.widget.ListUpdateCallback.onInserted(v0, v1, v2);
        v0 = 0;
        v4.mLastEventPayload = v0; // java.lang.Object
        v0 = 0;
        v4.mLastEventType = v0; // int
        return;
        v1 = v0;
        v0 = "";
        return v0;
        v0 = v0;
    }

    public void method_28860() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v4.mLastEventType; // int
        v1 = 3;
        if (v0 != v1) goto L_0060;
        v0 = v4.mLastEventPosition; // int
        v2 = v4.mLastEventCount; // int
        v3 = v0 + v2;
        if (v5 > v3) goto L_0060;
        v3 = v5 + v6;
        if (v3 < v0) goto L_0060;
        v3 = v4.mLastEventPayload; // java.lang.Object
        if (v3 != v7) goto L_0060;
        v2 += v0;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v0);
        v0 = result;
        v4.mLastEventPosition = v0; // int
        v0 = v5 + v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v0);
        v0 = result;
        v1 = v4.mLastEventPosition; // int
        v0 -= v1;
        v4.mLastEventCount = v0; // int
        return;
        androidx.recyclerview.widget.BatchingListUpdateCallback.dispatchLastEvent(v4);
        v4.mLastEventPosition = v5; // int
        v4.mLastEventCount = v6; // int
        v4.mLastEventPayload = v7; // java.lang.Object
        v4.mLastEventType = v1; // int
        return;
    }

    public void method_28861() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mLastEventType; // int
        v1 = 1;
        if (v0 != v1) goto L_003e;
        v0 = v4.mLastEventPosition; // int
        if (v5 < v0) goto L_003e;
        v2 = v4.mLastEventCount; // int
        v3 = v0 + v2;
        if (v5 > v3) goto L_003e;
        v2 += v6;
        v4.mLastEventCount = v2; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v0);
        v0 = result;
        v4.mLastEventPosition = v0; // int
        return;
        androidx.recyclerview.widget.BatchingListUpdateCallback.dispatchLastEvent(v4);
        v4.mLastEventPosition = v5; // int
        v4.mLastEventCount = v6; // int
        v4.mLastEventType = v1; // int
        return;
    }

    public void method_28862() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.recyclerview.widget.BatchingListUpdateCallback.dispatchLastEvent(v1);
        v0 = v1.mWrapped; // androidx.recyclerview.widget.ListUpdateCallback
        androidx.recyclerview.widget.ListUpdateCallback.onMoved(v0, v2, v3);
        return;
    }

    public void method_28863() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mLastEventType; // int
        v1 = 2;
        if (v0 != v1) goto L_0036;
        v0 = v3.mLastEventPosition; // int
        if (v0 < v4) goto L_0036;
        v2 = v4 + v5;
        if (v0 > v2) goto L_0036;
        v0 = v3.mLastEventCount; // int
        v0 += v5;
        v3.mLastEventCount = v0; // int
        v3.mLastEventPosition = v4; // int
        return;
        androidx.recyclerview.widget.BatchingListUpdateCallback.dispatchLastEvent(v3);
        v3.mLastEventPosition = v4; // int
        v3.mLastEventCount = v5; // int
        v3.mLastEventType = v1; // int
        return;
    }

}
