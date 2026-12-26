package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/ListViewCompat;
public final class ListViewCompat {


    private void ListViewCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean canScrollList(android.widget.ListView p0, int p1) {
        v8 = p0;
        v9 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        // virtual: android.widget.ListView.canScrollList -> boolean
        result = android.widget.ListView.canScrollList(v8, v9);
        v0 = result;
        return v0;
        // virtual: android.widget.ListView.getChildCount -> int
        result = android.widget.ListView.getChildCount(v8);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_002e;
        return v1;
        // virtual: android.widget.ListView.getFirstVisiblePosition -> int
        result = android.widget.ListView.getFirstVisiblePosition(v8);
        v2 = result;
        v3 = 1;
        if (v9 <= 0) goto L_007a;
        v4 = v0 + -1;
        // virtual: android.widget.ListView.getChildAt -> android.view.View
        result = android.widget.ListView.getChildAt(v8, v4);
        v4 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v4);
        v4 = result;
        v5 = v2 + v0;
        // virtual: android.widget.ListView.getCount -> int
        result = android.widget.ListView.getCount(v8);
        v6 = result;
        if (v5 < v6) goto L_0076;
        // virtual: android.widget.ListView.getHeight -> int
        result = android.widget.ListView.getHeight(v8);
        v6 = result;
        // virtual: android.widget.ListView.getListPaddingBottom -> int
        result = android.widget.ListView.getListPaddingBottom(v8);
        v7 = result;
        v6 -= v7;
        if (v4 <= v6) goto L_0078;
        v1 = 1;
        return v1;
        // virtual: android.widget.ListView.getChildAt -> android.view.View
        result = android.widget.ListView.getChildAt(v8, v1);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v4);
        v4 = result;
        if (v2 > 0) goto L_009a;
        // virtual: android.widget.ListView.getListPaddingTop -> int
        result = android.widget.ListView.getListPaddingTop(v8);
        v5 = result;
        if (v4 >= v5) goto L_009c;
        v1 = 1;
        return v1;
    }

    public static void scrollListBy(android.widget.ListView p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001c;
        android.widget.ListView.scrollListBy(v3, v4);
        goto L_004c;
        // virtual: android.widget.ListView.getFirstVisiblePosition -> int
        result = android.widget.ListView.getFirstVisiblePosition(v3);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_002c;
        return;
        v1 = 0;
        // virtual: android.widget.ListView.getChildAt -> android.view.View
        result = android.widget.ListView.getChildAt(v3, v1);
        v1 = result;
        if (v1 != null) goto L_003c;
        return;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v1);
        v2 = result;
        v2 -= v4;
        android.widget.ListView.setSelectionFromTop(v3, v0, v2);
        return;
    }

}
