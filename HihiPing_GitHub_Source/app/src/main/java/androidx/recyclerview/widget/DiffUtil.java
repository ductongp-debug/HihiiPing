package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/DiffUtil;
public class DiffUtil {

    // --- Static Fields ---
    private static final java.util.Comparator SNAKE_COMPARATOR;

    static {
        v0 = new androidx.recyclerview.widget.DiffUtil$1();
        v0 = /* new androidx.recyclerview.widget.DiffUtil$1(); */ androidx.recyclerview.widget.DiffUtil$1.<init>(v0);
        androidx.recyclerview.widget.DiffUtil.SNAKE_COMPARATOR = v0; // static java.util.Comparator
        return;
    }

    private void DiffUtil() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.recyclerview.widget.DiffUtil$DiffResult calculateDiff(androidx.recyclerview.widget.DiffUtil$Callback p0) {
        v1 = p0;
        v0 = 1;
        // static: androidx.recyclerview.widget.DiffUtil.calculateDiff -> androidx.recyclerview.widget.DiffUtil$DiffResult
        result = androidx.recyclerview.widget.DiffUtil.calculateDiff(v1, v0);
        v0 = result;
        return v0;
    }

    public static androidx.recyclerview.widget.DiffUtil$DiffResult calculateDiff(androidx.recyclerview.widget.DiffUtil$Callback p0, boolean p1) {
        v19 = p0;
        v20 = p1;
        result = androidx.recyclerview.widget.DiffUtil$Callback.getOldListSize(v19); // int
        v0 = result;
        result = androidx.recyclerview.widget.DiffUtil$Callback.getNewListSize(v19); // int
        v1 = result;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v3 = new java.util.ArrayList();
        v3 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v3);
        v9 = v3;
        v3 = new androidx.recyclerview.widget.DiffUtil$Range();
        v4 = 0;
        v3 = /* new androidx.recyclerview.widget.DiffUtil$Range(v4, v0, v4, v1); */ androidx.recyclerview.widget.DiffUtil$Range.<init>(v3, v4, v0, v4, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v9, v3);
        v3 = v0 + v1;
        v4 = v0 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v4);
        v4 = result;
        v18 = v3 + v4;
        v3 = v18 * 2;
        v8 = new int[v3];
        v3 = v18 * 2;
        v7 = new int[v3];
        v3 = new java.util.ArrayList();
        v3 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v3);
        v6 = v3;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v9);
        v3 = result;
        if (v3 != null) goto L_01fe;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v9);
        v3 = result;
        v3 = v3 + -1;
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v9, v3);
        v3 = result;
        v3 = (androidx.recyclerview.widget.DiffUtil$Range) v0;
        v11 = v3.oldListStart; // int
        v12 = v3.oldListEnd; // int
        v13 = v3.newListStart; // int
        v14 = v3.newListEnd; // int
        v10 = v19;
        v15 = v8;
        v16 = v7;
        v17 = v18;
        result = androidx.recyclerview.widget.DiffUtil.diffPartial(v10, v11, v12, v13, v14, v15, v16, v17); // androidx.recyclerview.widget.DiffUtil$Snake
        v4 = result;
        if (v4 == null) goto L_01f4;
        v5 = v4.size; // int
        if (v5 <= 0) goto L_00cc;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v4);
        v5 = v4.x; // int
        v10 = v3.oldListStart; // int
        v5 += v10;
        v4.x = v5; // int
        v5 = v4.y; // int
        v10 = v3.newListStart; // int
        v5 += v10;
        v4.y = v5; // int
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v6);
        v5 = result;
        if (v5 == null) goto L_0100;
        v5 = new androidx.recyclerview.widget.DiffUtil$Range();
        v5 = /* new androidx.recyclerview.widget.DiffUtil$Range(); */ androidx.recyclerview.widget.DiffUtil$Range.<init>(v5);
        goto L_0118;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v6);
        v5 = result;
        v5 = v5 + -1;
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v6, v5);
        v5 = result;
        v5 = (androidx.recyclerview.widget.DiffUtil$Range) v0;
        v10 = v3.oldListStart; // int
        v5.oldListStart = v10; // int
        v10 = v3.newListStart; // int
        v5.newListStart = v10; // int
        v10 = v4.reverse; // boolean
        if (v10 == null) goto L_0142;
        v10 = v4.x; // int
        v5.oldListEnd = v10; // int
        v10 = v4.y; // int
        v5.newListEnd = v10; // int
        goto L_0174;
        v10 = v4.removal; // boolean
        if (v10 == null) goto L_0160;
        v10 = v4.x; // int
        v10 = v10 + -1;
        v5.oldListEnd = v10; // int
        v10 = v4.y; // int
        v5.newListEnd = v10; // int
        goto L_0174;
        v10 = v4.x; // int
        v5.oldListEnd = v10; // int
        v10 = v4.y; // int
        v10 = v10 + -1;
        v5.newListEnd = v10; // int
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v9, v5);
        v10 = v3;
        v11 = v4.reverse; // boolean
        if (v11 == null) goto L_01d0;
        v11 = v4.removal; // boolean
        if (v11 == null) goto L_01ae;
        v11 = v4.x; // int
        v12 = v4.size; // int
        v11 += v12;
        v11 = v11 + 1;
        v10.oldListStart = v11; // int
        v11 = v4.y; // int
        v12 = v4.size; // int
        v11 += v12;
        v10.newListStart = v11; // int
        goto L_01ec;
        v11 = v4.x; // int
        v12 = v4.size; // int
        v11 += v12;
        v10.oldListStart = v11; // int
        v11 = v4.y; // int
        v12 = v4.size; // int
        v11 += v12;
        v11 = v11 + 1;
        v10.newListStart = v11; // int
        goto L_01ec;
        v11 = v4.x; // int
        v12 = v4.size; // int
        v11 += v12;
        v10.oldListStart = v11; // int
        v11 = v4.y; // int
        v12 = v4.size; // int
        v11 += v12;
        v10.newListStart = v11; // int
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v9, v10);
        goto L_01fa;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v6, v3);
        goto L_0070;
        v3 = androidx.recyclerview.widget.DiffUtil.SNAKE_COMPARATOR; // static java.util.Comparator
        java.util.Collections.sort(v2, v3);
        v10 = new androidx.recyclerview.widget.DiffUtil$DiffResult();
        v3 = v10;
        v4 = v19;
        v5 = v2;
        v11 = v6;
        v6 = v8;
        v12 = v7;
        v13 = v8;
        v8 = v20;
        androidx.recyclerview.widget.DiffUtil$DiffResult.<init>(v3, v4, v5, v6, v7, v8);
        return v10;
    }

    private static androidx.recyclerview.widget.DiffUtil$Snake diffPartial(androidx.recyclerview.widget.DiffUtil$Callback p0, int p1, int p2, int p3, int p4, int[] p5, int[] p6, int p7) {
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v21 = p3;
        v22 = p4;
        v23 = p5;
        v24 = p6;
        v25 = p7;
        v0 = v18;
        v1 = v23;
        v2 = v24;
        v3 = v20 - v19;
        v4 = v22 - v21;
        v5 = v20 - v19;
        v6 = 1;
        if (v5 < v6) goto L_02c4;
        v5 = v22 - v21;
        if (v5 >= v6) goto L_004e;
        v17 = v3;
        goto L_02c8;
        v5 = v3 - v4;
        v7 = v3 + v4;
        v7 += v6;
        v7 = v7 / 2;
        v8 = v25 - v7;
        v8 -= v6;
        v9 = v25 + v7;
        v9 += v6;
        v10 = 0;
        java.util.Arrays.fill(v1, v8, v9, v10);
        v8 = v25 - v7;
        v8 -= v6;
        v8 += v5;
        v9 = v25 + v7;
        v9 += v6;
        v9 += v5;
        java.util.Arrays.fill(v2, v8, v9, v3);
        v8 = v5 % 2;
        if (v8 == null) goto L_0092;
        v8 = 1;
        goto L_0094;
        v8 = 0;
        v9 = 0;
        if (v9 > v7) goto L_02ae;
        v11 = -v9;
        if (v11 > v9) goto L_018e;
        v12 = -v9;
        if (v11 == v12) goto L_00d4;
        if (v11 == v9) goto L_00c4;
        v12 = v25 + v11;
        v12 -= v6;
        v12 = v0[v1];
        v13 = v25 + v11;
        v13 += v6;
        v13 = v0[v1];
        if (v12 >= v13) goto L_00c4;
        goto L_00d4;
        v12 = v25 + v11;
        v12 -= v6;
        v12 = v0[v1];
        v12 += v6;
        v13 = 1;
        goto L_00e0;
        v12 = v25 + v11;
        v12 += v6;
        v12 = v0[v1];
        v13 = 0;
        v14 = v12 - v11;
        if (v12 >= v3) goto L_010c;
        if (v14 >= v4) goto L_010c;
        v15 = v19 + v12;
        v10 = v21 + v14;
        // virtual: androidx.recyclerview.widget.DiffUtil$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.DiffUtil$Callback.areItemsTheSame(v0, v15, v10);
        v10 = result;
        if (v10 == null) goto L_010c;
        v12 = v12 + 1;
        v14 = v14 + 1;
        v10 = 0;
        goto L_00e4;
        v10 = v25 + v11;
        v0[v1] = v12;
        if (v8 == null) goto L_0186;
        v10 = v5 - v9;
        v10 += v6;
        if (v11 < v10) goto L_0186;
        v10 = v5 + v9;
        v10 -= v6;
        if (v11 > v10) goto L_0186;
        v10 = v25 + v11;
        v10 = v0[v1];
        v15 = v25 + v11;
        v15 = v0[v2];
        if (v10 < v15) goto L_0182;
        v6 = new androidx.recyclerview.widget.DiffUtil$Snake();
        v6 = /* new androidx.recyclerview.widget.DiffUtil$Snake(); */ androidx.recyclerview.widget.DiffUtil$Snake.<init>(v6);
        v10 = v25 + v11;
        v10 = v0[v2];
        v6.x = v10; // int
        v10 = v6.x; // int
        v10 -= v11;
        v6.y = v10; // int
        v10 = v25 + v11;
        v10 = v0[v1];
        v15 = v25 + v11;
        v15 = v0[v2];
        v10 -= v15;
        v6.size = v10; // int
        v6.removal = v13; // boolean
        v10 = 0;
        v6.reverse = v10; // boolean
        return v6;
        v10 = 0;
        goto L_0188;
        v10 = 0;
        v11 = v11 + 2;
        goto L_009c;
        v11 = -v9;
        if (v11 > v9) goto L_02a0;
        v12 = v11 + v5;
        v13 = v9 + v5;
        if (v12 == v13) goto L_01d2;
        v13 = -v9;
        v13 += v5;
        if (v12 == v13) goto L_01c2;
        v13 = v25 + v12;
        v13 -= v6;
        v13 = v0[v2];
        v14 = v25 + v12;
        v14 += v6;
        v14 = v0[v2];
        if (v13 >= v14) goto L_01c2;
        goto L_01d2;
        v13 = v25 + v12;
        v13 += v6;
        v13 = v0[v2];
        v13 -= v6;
        v14 = 1;
        goto L_01de;
        v13 = v25 + v12;
        v13 -= v6;
        v13 = v0[v2];
        v14 = 0;
        v15 = v13 - v12;
        if (v13 <= 0) goto L_021a;
        if (v15 <= 0) goto L_021a;
        v16 = v19 + v13;
        v10 = v16 + -1;
        v16 = v21 + v15;
        v17 = v3;
        v3 = v16 + -1;
        // virtual: androidx.recyclerview.widget.DiffUtil$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.DiffUtil$Callback.areItemsTheSame(v0, v10, v3);
        v3 = result;
        if (v3 == null) goto L_021e;
        v13 = v13 + -1;
        v15 = v15 + -1;
        v3 = v17;
        v10 = 0;
        goto L_01e2;
        v17 = v3;
        v3 = v25 + v12;
        v0[v2] = v13;
        if (v8 != null) goto L_0292;
        v3 = v11 + v5;
        v10 = -v9;
        if (v3 < v10) goto L_0292;
        v3 = v11 + v5;
        if (v3 > v9) goto L_0292;
        v3 = v25 + v12;
        v3 = v0[v1];
        v10 = v25 + v12;
        v10 = v0[v2];
        if (v3 < v10) goto L_0292;
        v3 = new androidx.recyclerview.widget.DiffUtil$Snake();
        v3 = /* new androidx.recyclerview.widget.DiffUtil$Snake(); */ androidx.recyclerview.widget.DiffUtil$Snake.<init>(v3);
        v10 = v25 + v12;
        v10 = v0[v2];
        v3.x = v10; // int
        v10 = v3.x; // int
        v10 -= v12;
        v3.y = v10; // int
        v10 = v25 + v12;
        v10 = v0[v1];
        v16 = v25 + v12;
        v0 = v1[v2];
        v10 = v10 - v16;
        v3.size = v10; // int
        v3.removal = v14; // boolean
        v3.reverse = v6; // boolean
        return v3;
        v11 = v11 + 2;
        v3 = v17;
        v10 = 0;
        goto L_0190;
        v17 = v3;
        v9 = v9 + 1;
        v10 = 0;
        goto L_0096;
        v17 = v3;
        v3 = new java.lang.IllegalStateException();
        v6 = "DiffUtil hit an unexpected case while trying to calculate the optimal path. Please make sure your data is not changing during the diff calculation.";
        v3 = /* new java.lang.IllegalStateException(v6); */ java.lang.IllegalStateException.<init>(v3, v6);
        throw v3;
        v17 = v3;
        v3 = 0;
        return v3;
    }

}
