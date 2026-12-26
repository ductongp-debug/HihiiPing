package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/LayoutState;
 class LayoutState {

    // --- Static Fields ---
    static final int INVALID_LAYOUT;
    static final int ITEM_DIRECTION_HEAD;
    static final int ITEM_DIRECTION_TAIL;
    static final int LAYOUT_END;
    static final int LAYOUT_START;
    static java.lang.String TAG;

    // --- Instance Fields ---
     int mAvailable;
     int mCurrentPosition;
     int mEndLine;
     boolean mInfinite;
     int mItemDirection;
     int mLayoutDirection;
     boolean mRecycle;
     int mStartLine;
     boolean mStopInFocusable;

    static {
        v0 = "LayoutState";
        androidx.recyclerview.widget.LayoutState.TAG = v0; // static java.lang.String
        return;
    }

     void LayoutState() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 1;
        v1.mRecycle = v0; // boolean
        v0 = 0;
        v1.mStartLine = v0; // int
        v1.mEndLine = v0; // int
        return;
    }

     void method_29741() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCurrentPosition; // int
        if (v0 < 0) goto L_0020;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

     void method_29742() {
        v3 = this;
        v4 = v9;
        v0 = v3.mCurrentPosition; // int
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.getViewForPosition -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$Recycler.getViewForPosition(v4, v0);
        v0 = result;
        v1 = v3.mCurrentPosition; // int
        v2 = v3.mItemDirection; // int
        v1 += v2;
        v3.mCurrentPosition = v1; // int
        return v0;
    }

    public void method_29743() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "LayoutState{mAvailable=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mAvailable; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mCurrentPosition=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mCurrentPosition; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mItemDirection=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mItemDirection; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mLayoutDirection=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mLayoutDirection; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mStartLine=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mStartLine; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mEndLine=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mEndLine; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 125;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}
