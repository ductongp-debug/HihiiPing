package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/OpReorderer;
 class OpReorderer {


    // --- Instance Fields ---
    final androidx.recyclerview.widget.OpReorderer$Callback mCallback;

     void OpReorderer(androidx.recyclerview.widget.OpReorderer$Callback p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mCallback = v1; // androidx.recyclerview.widget.OpReorderer$Callback
        return;
    }

    private int getLastMoveOutOfOrder(java.util.List p0) {
        v5 = this;
        v6 = p0;
        v0 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v6);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_0040;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v3 = v2.cmd; // int
        v4 = 8;
        if (v3 != v4) goto L_0038;
        if (v0 == null) goto L_003a;
        return v1;
        v0 = 1;
        v1 = v1 + -1;
        goto L_0016;
        v1 = -1;
        return v1;
    }

    private void swapMoveAdd(java.util.List p0, int p1, androidx.recyclerview.widget.AdapterHelper$UpdateOp p2, int p3, androidx.recyclerview.widget.AdapterHelper$UpdateOp p4) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v0 = 0;
        v1 = v6.itemCount; // int
        v2 = v8.positionStart; // int
        if (v1 >= v2) goto L_002a;
        v0 = v0 + -1;
        v1 = v6.positionStart; // int
        v2 = v8.positionStart; // int
        if (v1 >= v2) goto L_003a;
        v0 = v0 + 1;
        v1 = v8.positionStart; // int
        v2 = v6.positionStart; // int
        if (v1 > v2) goto L_0054;
        v1 = v6.positionStart; // int
        v2 = v8.itemCount; // int
        v1 += v2;
        v6.positionStart = v1; // int
        v1 = v8.positionStart; // int
        v2 = v6.itemCount; // int
        if (v1 > v2) goto L_006e;
        v1 = v6.itemCount; // int
        v2 = v8.itemCount; // int
        v1 += v2;
        v6.itemCount = v1; // int
        v1 = v8.positionStart; // int
        v1 += v0;
        v8.positionStart = v1; // int
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v4, v5, v8);
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v4, v7, v6);
        return;
    }

    private void swapMoveOp(java.util.List p0, int p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v9, v10);
        v0 = result;
        v0 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v9, v11);
        v1 = result;
        v7 = v1;
        v7 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v1 = v7.cmd; // int
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0072;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v0;
        v5 = v11;
        v6 = v7;
        androidx.recyclerview.widget.OpReorderer.swapMoveUpdate(v1, v2, v3, v4, v5, v6);
        goto L_0072;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v0;
        v5 = v11;
        v6 = v7;
        androidx.recyclerview.widget.OpReorderer.swapMoveRemove(v1, v2, v3, v4, v5, v6);
        goto L_0072;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v0;
        v5 = v11;
        v6 = v7;
        androidx.recyclerview.widget.OpReorderer.swapMoveAdd(v1, v2, v3, v4, v5, v6);
        return;
        v0 = v0;
        v0 = v0;
        v0 = 844424931049472L;
        v0 = v0;
    }

     void method_30214() {
        v3 = this;
        v4 = v9;
        // direct: androidx.recyclerview.widget.OpReorderer.getLastMoveOutOfOrder -> int
        result = androidx.recyclerview.widget.OpReorderer.getLastMoveOutOfOrder(v3, v4);
        v0 = result;
        v1 = v0;
        v2 = -1;
        if (v0 == v2) goto L_0024;
        v0 = v1 + 1;
        androidx.recyclerview.widget.OpReorderer.swapMoveOp(v3, v4, v1, v0);
        goto L_0008;
        return;
    }

     void method_30217() {
        v8 = this;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v0 = 0;
        v1 = 0;
        v2 = v11.positionStart; // int
        v3 = v11.itemCount; // int
        v4 = 1;
        if (v2 >= v3) goto L_004e;
        v2 = 0;
        v3 = v13.positionStart; // int
        v5 = v11.positionStart; // int
        if (v3 != v5) goto L_0072;
        v3 = v13.itemCount; // int
        v5 = v11.itemCount; // int
        v6 = v11.positionStart; // int
        v5 -= v6;
        if (v3 != v5) goto L_0072;
        v1 = 1;
        goto L_0072;
        v2 = 1;
        v3 = v13.positionStart; // int
        v5 = v11.itemCount; // int
        v5 += v4;
        if (v3 != v5) goto L_0072;
        v3 = v13.itemCount; // int
        v5 = v11.positionStart; // int
        v6 = v11.itemCount; // int
        v5 -= v6;
        if (v3 != v5) goto L_0072;
        v1 = 1;
        v3 = v11.itemCount; // int
        v5 = v13.positionStart; // int
        v6 = 2;
        if (v3 >= v5) goto L_008c;
        v3 = v13.positionStart; // int
        v3 -= v4;
        v13.positionStart = v3; // int
        goto L_00ca;
        v3 = v11.itemCount; // int
        v5 = v13.positionStart; // int
        v7 = v13.itemCount; // int
        v5 += v7;
        if (v3 >= v5) goto L_00ca;
        v3 = v13.itemCount; // int
        v3 -= v4;
        v13.itemCount = v3; // int
        v11.cmd = v6; // int
        v11.itemCount = v4; // int
        v3 = v13.itemCount; // int
        if (v3 != null) goto L_00c8;
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v9, v12);
        v3 = v8.mCallback; // androidx.recyclerview.widget.OpReorderer$Callback
        androidx.recyclerview.widget.OpReorderer$Callback.recycleUpdateOp(v3, v13);
        return;
        v3 = v11.positionStart; // int
        v5 = v13.positionStart; // int
        if (v3 > v5) goto L_00e2;
        v3 = v13.positionStart; // int
        v3 += v4;
        v13.positionStart = v3; // int
        goto L_0126;
        v3 = v11.positionStart; // int
        v5 = v13.positionStart; // int
        v7 = v13.itemCount; // int
        v5 += v7;
        if (v3 >= v5) goto L_0126;
        v3 = v13.positionStart; // int
        v5 = v13.itemCount; // int
        v3 += v5;
        v5 = v11.positionStart; // int
        v3 -= v5;
        v5 = v8.mCallback; // androidx.recyclerview.widget.OpReorderer$Callback
        v7 = v11.positionStart; // int
        v7 += v4;
        v4 = 0;
        // interface: androidx.recyclerview.widget.OpReorderer$Callback.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.OpReorderer$Callback.obtainUpdateOp(v5, v6, v7, v3, v4);
        v0 = result;
        v4 = v11.positionStart; // int
        v5 = v13.positionStart; // int
        v4 -= v5;
        v13.itemCount = v4; // int
        if (v1 == null) goto L_0142;
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v9, v10, v13);
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v9, v12);
        v3 = v8.mCallback; // androidx.recyclerview.widget.OpReorderer$Callback
        androidx.recyclerview.widget.OpReorderer$Callback.recycleUpdateOp(v3, v11);
        return;
        if (v2 == null) goto L_01b4;
        if (v0 == null) goto L_017e;
        v3 = v11.positionStart; // int
        v4 = v0.positionStart; // int
        if (v3 <= v4) goto L_0164;
        v3 = v11.positionStart; // int
        v4 = v0.itemCount; // int
        v3 -= v4;
        v11.positionStart = v3; // int
        v3 = v11.itemCount; // int
        v4 = v0.positionStart; // int
        if (v3 <= v4) goto L_017e;
        v3 = v11.itemCount; // int
        v4 = v0.itemCount; // int
        v3 -= v4;
        v11.itemCount = v3; // int
        v3 = v11.positionStart; // int
        v4 = v13.positionStart; // int
        if (v3 <= v4) goto L_0198;
        v3 = v11.positionStart; // int
        v4 = v13.itemCount; // int
        v3 -= v4;
        v11.positionStart = v3; // int
        v3 = v11.itemCount; // int
        v4 = v13.positionStart; // int
        if (v3 <= v4) goto L_0220;
        v3 = v11.itemCount; // int
        v4 = v13.itemCount; // int
        v3 -= v4;
        v11.itemCount = v3; // int
        goto L_0220;
        if (v0 == null) goto L_01ec;
        v3 = v11.positionStart; // int
        v4 = v0.positionStart; // int
        if (v3 < v4) goto L_01d2;
        v3 = v11.positionStart; // int
        v4 = v0.itemCount; // int
        v3 -= v4;
        v11.positionStart = v3; // int
        v3 = v11.itemCount; // int
        v4 = v0.positionStart; // int
        if (v3 < v4) goto L_01ec;
        v3 = v11.itemCount; // int
        v4 = v0.itemCount; // int
        v3 -= v4;
        v11.itemCount = v3; // int
        v3 = v11.positionStart; // int
        v4 = v13.positionStart; // int
        if (v3 < v4) goto L_0206;
        v3 = v11.positionStart; // int
        v4 = v13.itemCount; // int
        v3 -= v4;
        v11.positionStart = v3; // int
        v3 = v11.itemCount; // int
        v4 = v13.positionStart; // int
        if (v3 < v4) goto L_0220;
        v3 = v11.itemCount; // int
        v4 = v13.itemCount; // int
        v3 -= v4;
        v11.itemCount = v3; // int
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v9, v10, v13);
        v3 = v11.positionStart; // int
        v4 = v11.itemCount; // int
        if (v3 == v4) goto L_023a;
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v9, v12, v11);
        goto L_0240;
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v9, v12);
        if (v0 == null) goto L_024a;
        java.util.List.add(v9, v10, v0);
        return;
    }

     void method_30218() {
        v7 = this;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v0 = 0;
        v1 = 0;
        v2 = v10.itemCount; // int
        v3 = v12.positionStart; // int
        v4 = 4;
        v5 = 1;
        if (v2 >= v3) goto L_0038;
        v2 = v12.positionStart; // int
        v2 -= v5;
        v12.positionStart = v2; // int
        goto L_0068;
        v2 = v10.itemCount; // int
        v3 = v12.positionStart; // int
        v6 = v12.itemCount; // int
        v3 += v6;
        if (v2 >= v3) goto L_0068;
        v2 = v12.itemCount; // int
        v2 -= v5;
        v12.itemCount = v2; // int
        v2 = v7.mCallback; // androidx.recyclerview.widget.OpReorderer$Callback
        v3 = v10.positionStart; // int
        v6 = v12.payload; // java.lang.Object
        // interface: androidx.recyclerview.widget.OpReorderer$Callback.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.OpReorderer$Callback.obtainUpdateOp(v2, v4, v3, v5, v6);
        v0 = result;
        v2 = v10.positionStart; // int
        v3 = v12.positionStart; // int
        if (v2 > v3) goto L_0080;
        v2 = v12.positionStart; // int
        v2 += v5;
        v12.positionStart = v2; // int
        goto L_00c2;
        v2 = v10.positionStart; // int
        v3 = v12.positionStart; // int
        v6 = v12.itemCount; // int
        v3 += v6;
        if (v2 >= v3) goto L_00c2;
        v2 = v12.positionStart; // int
        v3 = v12.itemCount; // int
        v2 += v3;
        v3 = v10.positionStart; // int
        v2 -= v3;
        v3 = v7.mCallback; // androidx.recyclerview.widget.OpReorderer$Callback
        v6 = v10.positionStart; // int
        v6 += v5;
        v5 = v12.payload; // java.lang.Object
        // interface: androidx.recyclerview.widget.OpReorderer$Callback.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.OpReorderer$Callback.obtainUpdateOp(v3, v4, v6, v2, v5);
        v1 = result;
        v3 = v12.itemCount; // int
        v3 -= v2;
        v12.itemCount = v3; // int
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v8, v11, v10);
        v2 = v12.itemCount; // int
        if (v2 <= 0) goto L_00d8;
        // interface: java.util.List.set -> java.lang.Object
        result = java.util.List.set(v8, v9, v12);
        goto L_00e8;
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v8, v9);
        v2 = v7.mCallback; // androidx.recyclerview.widget.OpReorderer$Callback
        androidx.recyclerview.widget.OpReorderer$Callback.recycleUpdateOp(v2, v12);
        if (v0 == null) goto L_00f2;
        java.util.List.add(v8, v9, v0);
        if (v1 == null) goto L_00fc;
        java.util.List.add(v8, v9, v1);
        return;
    }

}
