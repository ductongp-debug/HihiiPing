package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/ListViewAutoScrollHelper;
public class ListViewAutoScrollHelper extends androidx.core.widget.AutoScrollHelper {


    // --- Instance Fields ---
    private final android.widget.ListView mTarget;

    public void ListViewAutoScrollHelper(android.widget.ListView p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.core.widget.AutoScrollHelper(v1); */ androidx.core.widget.AutoScrollHelper.<init>(v0, v1);
        v0.mTarget = v1; // android.widget.ListView
        return;
    }

    public void putAll(java.util.Map p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    public java.lang.Object remove(java.lang.Object p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mTarget; // android.widget.ListView
        // virtual: android.widget.ListView.getCount -> int
        result = android.widget.ListView.getCount(v0);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        // virtual: android.widget.ListView.getChildCount -> int
        result = android.widget.ListView.getChildCount(v0);
        v3 = result;
        // virtual: android.widget.ListView.getFirstVisiblePosition -> int
        result = android.widget.ListView.getFirstVisiblePosition(v0);
        v4 = result;
        v5 = v4 + v3;
        if (v10 <= 0) goto L_005c;
        if (v5 < v1) goto L_007a;
        v6 = v3 + -1;
        // virtual: android.widget.ListView.getChildAt -> android.view.View
        result = android.widget.ListView.getChildAt(v0, v6);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v6);
        v7 = result;
        // virtual: android.widget.ListView.getHeight -> int
        result = android.widget.ListView.getHeight(v0);
        v8 = result;
        if (v7 > v8) goto L_005a;
        return v2;
        goto L_007a;
        if (v10 >= 0) goto L_007e;
        if (v4 > 0) goto L_007a;
        // virtual: android.widget.ListView.getChildAt -> android.view.View
        result = android.widget.ListView.getChildAt(v0, v2);
        v6 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v7 = result;
        if (v7 < 0) goto L_007a;
        return v2;
        v2 = 1;
        return v2;
        return v2;
    }

    public java.util.Collection values() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mTarget; // android.widget.ListView
        androidx.core.widget.ListViewCompat.scrollListBy(v0, v3);
        return;
    }

}
