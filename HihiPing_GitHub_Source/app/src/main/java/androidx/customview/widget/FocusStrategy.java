package androidx.customview.widget;

// Decompiled from: Landroidx/customview/widget/FocusStrategy;
 class FocusStrategy {


    private void FocusStrategy() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static boolean beamBeats(int p0, android.graphics.Rect p1, android.graphics.Rect p2, android.graphics.Rect p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        // static: androidx.customview.widget.FocusStrategy.beamsOverlap -> boolean
        result = androidx.customview.widget.FocusStrategy.beamsOverlap(v6, v7, v8);
        v0 = result;
        // static: androidx.customview.widget.FocusStrategy.beamsOverlap -> boolean
        result = androidx.customview.widget.FocusStrategy.beamsOverlap(v6, v7, v9);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_0068;
        if (v0 != null) goto L_002c;
        goto L_0068;
        // static: androidx.customview.widget.FocusStrategy.isToDirectionOf -> boolean
        result = androidx.customview.widget.FocusStrategy.isToDirectionOf(v6, v7, v9);
        v3 = result;
        v4 = 1;
        if (v3 != null) goto L_003c;
        return v4;
        v3 = 17;
        if (v6 == v3) goto L_0066;
        v3 = 66;
        if (v6 != v3) goto L_004e;
        goto L_0066;
        // static: androidx.customview.widget.FocusStrategy.majorAxisDistance -> int
        result = androidx.customview.widget.FocusStrategy.majorAxisDistance(v6, v7, v8);
        v3 = result;
        // static: androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdge -> int
        result = androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdge(v6, v7, v9);
        v5 = result;
        if (v3 >= v5) goto L_0064;
        v2 = 1;
        return v2;
        return v4;
        return v2;
    }

    private static boolean beamsOverlap(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = 1;
        v1 = 0;
        switch (v4) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2 = v6.right; // int
        v3 = v5.left; // int
        if (v2 < v3) goto L_0042;
        v2 = v6.left; // int
        v3 = v5.right; // int
        if (v2 > v3) goto L_0042;
        goto L_0044;
        v0 = 0;
        return v0;
        v2 = v6.bottom; // int
        v3 = v5.top; // int
        if (v2 < v3) goto L_0060;
        v2 = v6.top; // int
        v3 = v5.bottom; // int
        if (v2 > v3) goto L_0060;
        goto L_0062;
        v0 = 0;
        return v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        v0 = "str_786432";
        v0 = "str_786432";
    }

    public static java.lang.Object findNextFocusInAbsoluteDirection(java.lang.Object p0, androidx.customview.widget.FocusStrategy$CollectionAdapter p1, androidx.customview.widget.FocusStrategy$BoundsAdapter p2, java.lang.Object p3, android.graphics.Rect p4, int p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(v11); */ android.graphics.Rect.<init>(v0, v11);
        v1 = 0;
        switch (v12) { /* packed/sparse-switch */ }
        v1 = new java.lang.IllegalArgumentException();
        v2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v11);
        v2 = result;
        v2 = v2 + 1;
        v2 = -v2;
        android.graphics.Rect.offset(v0, v1, v2);
        goto L_0090;
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v11);
        v2 = result;
        v2 = v2 + 1;
        v2 = -v2;
        android.graphics.Rect.offset(v0, v2, v1);
        goto L_0090;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v11);
        v2 = result;
        v2 = v2 + 1;
        android.graphics.Rect.offset(v0, v1, v2);
        goto L_0090;
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v11);
        v2 = result;
        v2 = v2 + 1;
        android.graphics.Rect.offset(v0, v2, v1);
        v1 = 0;
        // interface: androidx.customview.widget.FocusStrategy$CollectionAdapter.size -> int
        result = androidx.customview.widget.FocusStrategy$CollectionAdapter.size(v8, v7);
        v2 = result;
        v3 = new android.graphics.Rect();
        v3 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v3);
        v4 = 0;
        if (v4 >= v2) goto L_00d8;
        // interface: androidx.customview.widget.FocusStrategy$CollectionAdapter.get -> java.lang.Object
        result = androidx.customview.widget.FocusStrategy$CollectionAdapter.get(v8, v7, v4);
        v5 = result;
        if (v5 != v10) goto L_00b8;
        goto L_00d2;
        androidx.customview.widget.FocusStrategy$BoundsAdapter.obtainBounds(v9, v5, v3);
        // static: androidx.customview.widget.FocusStrategy.isBetterCandidate -> boolean
        result = androidx.customview.widget.FocusStrategy.isBetterCandidate(v12, v11, v3, v0);
        v6 = result;
        if (v6 == null) goto L_00d2;
        android.graphics.Rect.set(v0, v3);
        v1 = v5;
        v4 = v4 + 1;
        goto L_00a6;
        return v1;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = 786432L;
    }

    public static java.lang.Object findNextFocusInRelativeDirection(java.lang.Object p0, androidx.customview.widget.FocusStrategy$CollectionAdapter p1, androidx.customview.widget.FocusStrategy$BoundsAdapter p2, java.lang.Object p3, int p4, boolean p5, boolean p6) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v10 = p5;
        v11 = p6;
        // interface: androidx.customview.widget.FocusStrategy$CollectionAdapter.size -> int
        result = androidx.customview.widget.FocusStrategy$CollectionAdapter.size(v6, v5);
        v0 = result;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v1, v0);
        v2 = 0;
        if (v2 >= v0) goto L_0048;
        // interface: androidx.customview.widget.FocusStrategy$CollectionAdapter.get -> java.lang.Object
        result = androidx.customview.widget.FocusStrategy$CollectionAdapter.get(v6, v5, v2);
        v3 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v3);
        v2 = v2 + 1;
        goto L_0030;
        v2 = new androidx.customview.widget.FocusStrategy$SequentialComparator();
        v2 = /* new androidx.customview.widget.FocusStrategy$SequentialComparator(v10, v7); */ androidx.customview.widget.FocusStrategy$SequentialComparator.<init>(v2, v10, v7);
        java.util.Collections.sort(v1, v2);
        switch (v9) { /* packed/sparse-switch */ }
        v3 = new java.lang.IllegalArgumentException();
        v4 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.";
        v3 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v3, v4);
        throw v3;
        // static: androidx.customview.widget.FocusStrategy.getNextFocusable -> java.lang.Object
        result = androidx.customview.widget.FocusStrategy.getNextFocusable(v8, v1, v11);
        v3 = result;
        return v3;
        // static: androidx.customview.widget.FocusStrategy.getPreviousFocusable -> java.lang.Object
        result = androidx.customview.widget.FocusStrategy.getPreviousFocusable(v8, v1, v11);
        v3 = result;
        return v3;
        v0 = v1;
        return v0;
        v0 = result;
    }

    private static java.lang.Object getNextFocusable(java.lang.Object p0, java.util.ArrayList p1, boolean p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v0 = result;
        if (v3 != null) goto L_001c;
        v1 = -1;
        goto L_0024;
        // virtual: java.util.ArrayList.lastIndexOf -> int
        result = java.util.ArrayList.lastIndexOf(v4, v3);
        v1 = result;
        v1 = v1 + 1;
        if (v1 >= v0) goto L_0036;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v2 = result;
        return v2;
        if (v5 == null) goto L_004a;
        if (v0 <= 0) goto L_004a;
        v2 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v2);
        v2 = result;
        return v2;
        v2 = 0;
        return v2;
    }

    private static java.lang.Object getPreviousFocusable(java.lang.Object p0, java.util.ArrayList p1, boolean p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v0 = result;
        if (v3 != null) goto L_001c;
        v1 = v0;
        goto L_0024;
        // virtual: java.util.ArrayList.indexOf -> int
        result = java.util.ArrayList.indexOf(v4, v3);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_0036;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v2 = result;
        return v2;
        if (v5 == null) goto L_004c;
        if (v0 <= 0) goto L_004c;
        v2 = v0 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v2);
        v2 = result;
        return v2;
        v2 = 0;
        return v2;
    }

    private static int getWeightedDistanceFor(int p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v2 * 13;
        v0 = v0 * v2;
        v1 = v3 * v3;
        v0 += v1;
        return v0;
    }

    private static boolean isBetterCandidate(int p0, android.graphics.Rect p1, android.graphics.Rect p2, android.graphics.Rect p3) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        // static: androidx.customview.widget.FocusStrategy.isCandidate -> boolean
        result = androidx.customview.widget.FocusStrategy.isCandidate(v6, v7, v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0020;
        return v1;
        // static: androidx.customview.widget.FocusStrategy.isCandidate -> boolean
        result = androidx.customview.widget.FocusStrategy.isCandidate(v6, v8, v5);
        v0 = result;
        v2 = 1;
        if (v0 != null) goto L_0030;
        return v2;
        // static: androidx.customview.widget.FocusStrategy.beamBeats -> boolean
        result = androidx.customview.widget.FocusStrategy.beamBeats(v5, v6, v7, v8);
        v0 = result;
        if (v0 == null) goto L_003e;
        return v2;
        // static: androidx.customview.widget.FocusStrategy.beamBeats -> boolean
        result = androidx.customview.widget.FocusStrategy.beamBeats(v5, v6, v8, v7);
        v0 = result;
        if (v0 == null) goto L_004c;
        return v1;
        // static: androidx.customview.widget.FocusStrategy.majorAxisDistance -> int
        result = androidx.customview.widget.FocusStrategy.majorAxisDistance(v5, v6, v7);
        v0 = result;
        // static: androidx.customview.widget.FocusStrategy.minorAxisDistance -> int
        result = androidx.customview.widget.FocusStrategy.minorAxisDistance(v5, v6, v7);
        v3 = result;
        // static: androidx.customview.widget.FocusStrategy.getWeightedDistanceFor -> int
        result = androidx.customview.widget.FocusStrategy.getWeightedDistanceFor(v0, v3);
        v0 = result;
        // static: androidx.customview.widget.FocusStrategy.majorAxisDistance -> int
        result = androidx.customview.widget.FocusStrategy.majorAxisDistance(v5, v6, v8);
        v3 = result;
        // static: androidx.customview.widget.FocusStrategy.minorAxisDistance -> int
        result = androidx.customview.widget.FocusStrategy.minorAxisDistance(v5, v6, v8);
        v4 = result;
        // static: androidx.customview.widget.FocusStrategy.getWeightedDistanceFor -> int
        result = androidx.customview.widget.FocusStrategy.getWeightedDistanceFor(v3, v4);
        v3 = result;
        if (v0 >= v3) goto L_0086;
        v1 = 1;
        return v1;
    }

    private static boolean isCandidate(android.graphics.Rect p0, android.graphics.Rect p1, int p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = 1;
        v1 = 0;
        switch (v6) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2 = v4.top; // int
        v3 = v5.top; // int
        if (v2 < v3) goto L_0040;
        v2 = v4.bottom; // int
        v3 = v5.top; // int
        if (v2 > v3) goto L_004e;
        v2 = v4.bottom; // int
        v3 = v5.bottom; // int
        if (v2 >= v3) goto L_004e;
        goto L_0050;
        v0 = 0;
        return v0;
        v2 = v4.left; // int
        v3 = v5.left; // int
        if (v2 < v3) goto L_006a;
        v2 = v4.right; // int
        v3 = v5.left; // int
        if (v2 > v3) goto L_0078;
        v2 = v4.right; // int
        v3 = v5.right; // int
        if (v2 >= v3) goto L_0078;
        goto L_007a;
        v0 = 0;
        return v0;
        v2 = v4.bottom; // int
        v3 = v5.bottom; // int
        if (v2 > v3) goto L_0094;
        v2 = v4.top; // int
        v3 = v5.bottom; // int
        if (v2 < v3) goto L_00a2;
        v2 = v4.top; // int
        v3 = v5.top; // int
        if (v2 <= v3) goto L_00a2;
        goto L_00a4;
        v0 = 0;
        return v0;
        v2 = v4.right; // int
        v3 = v5.right; // int
        if (v2 > v3) goto L_00be;
        v2 = v4.left; // int
        v3 = v5.right; // int
        if (v2 < v3) goto L_00cc;
        v2 = v4.left; // int
        v3 = v5.left; // int
        if (v2 <= v3) goto L_00cc;
        goto L_00ce;
        v0 = 0;
        return v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        v0[v0] = v0;
        if (v0 > v0) goto L_00e8;
        v0 = v0.length;
        v0 = result;
    }

    private static boolean isToDirectionOf(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = 1;
        v1 = 0;
        switch (v4) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2 = v5.bottom; // int
        v3 = v6.top; // int
        if (v2 > v3) goto L_0036;
        goto L_0038;
        v0 = 0;
        return v0;
        v2 = v5.right; // int
        v3 = v6.left; // int
        if (v2 > v3) goto L_0048;
        goto L_004a;
        v0 = 0;
        return v0;
        v2 = v5.top; // int
        v3 = v6.bottom; // int
        if (v2 < v3) goto L_005a;
        goto L_005c;
        v0 = 0;
        return v0;
        v2 = v5.left; // int
        v3 = v6.right; // int
        if (v2 < v3) goto L_006c;
        goto L_006e;
        v0 = 0;
        return v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        throw v0;
        } // end synchronized v0
        v0 = 0.0f; // 0x00000000
        v0 = result;
    }

    private static int majorAxisDistance(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.customview.widget.FocusStrategy.majorAxisDistanceRaw -> int
        result = androidx.customview.widget.FocusStrategy.majorAxisDistanceRaw(v2, v3, v4);
        v0 = result;
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v0 = result;
        return v0;
    }

    private static int majorAxisDistanceRaw(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v4.top; // int
        v1 = v3.bottom; // int
        v0 -= v1;
        return v0;
        v0 = v4.left; // int
        v1 = v3.right; // int
        v0 -= v1;
        return v0;
        v0 = v3.top; // int
        v1 = v4.bottom; // int
        v0 -= v1;
        return v0;
        v0 = v3.left; // int
        v1 = v4.right; // int
        v0 -= v1;
        return v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        } // end synchronized v0
        v0 = 3377699721707520L;
    }

    private static int majorAxisDistanceToFarEdge(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdgeRaw -> int
        result = androidx.customview.widget.FocusStrategy.majorAxisDistanceToFarEdgeRaw(v2, v3, v4);
        v0 = result;
        v1 = 1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v0 = result;
        return v0;
    }

    private static int majorAxisDistanceToFarEdgeRaw(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v4.bottom; // int
        v1 = v3.bottom; // int
        v0 -= v1;
        return v0;
        v0 = v4.right; // int
        v1 = v3.right; // int
        v0 -= v1;
        return v0;
        v0 = v3.top; // int
        v1 = v4.top; // int
        v0 -= v1;
        return v0;
        v0 = v3.left; // int
        v1 = v4.left; // int
        v0 -= v1;
        return v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        } // end synchronized v0
        v0 = 3377699721707520L;
    }

    private static int minorAxisDistance(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        switch (v3) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v4.left; // int
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v4);
        v1 = result;
        v1 = v1 / 2;
        v0 += v1;
        v1 = v5.left; // int
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v5);
        v2 = result;
        v2 = v2 / 2;
        v1 += v2;
        v0 -= v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v0 = result;
        return v0;
        v0 = v4.top; // int
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v4);
        v1 = result;
        v1 = v1 / 2;
        v0 += v1;
        v1 = v5.top; // int
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v5);
        v2 = result;
        v2 = v2 / 2;
        v1 += v2;
        v0 -= v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v0 = result;
        return v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        // filled-new-array byte()
        // filled-new-array byte()
    }

}
