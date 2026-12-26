package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/PathParser;
public class PathParser {

    // --- Static Fields ---
    private static java.lang.String LOGTAG;

    static {
        v0 = "PathParser";
        androidx.core.graphics.PathParser.LOGTAG = v0; // static java.lang.String
        return;
    }

    private void PathParser() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void addNode(java.util.ArrayList p0, char p1, float[] p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = new androidx.core.graphics.PathParser$PathDataNode();
        v0 = /* new androidx.core.graphics.PathParser$PathDataNode(v2, v3); */ androidx.core.graphics.PathParser$PathDataNode.<init>(v0, v2, v3);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v0);
        return;
    }

    public static boolean canMorph(androidx.core.graphics.PathParser$PathDataNode[] p0, androidx.core.graphics.PathParser$PathDataNode[] p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        if (v4 == null) goto L_0060;
        if (v5 != null) goto L_0014;
        goto L_0060;
        v1 = v4.length;
        v2 = v5.length;
        if (v1 == v2) goto L_001e;
        return v0;
        v1 = 0;
        v2 = v4.length;
        if (v1 >= v2) goto L_005c;
        v2 = v0[v4];
        v2 = v2.mType; // char
        v3 = v0[v5];
        v3 = v3.mType; // char
        if (v2 != v3) goto L_005a;
        v2 = v0[v4];
        v2 = v2.mParams; // float[]
        v2 = v2.length;
        v3 = v0[v5];
        v3 = v3.mParams; // float[]
        v3 = v3.length;
        if (v2 == v3) goto L_0054;
        goto L_005a;
        v1 = v1 + 1;
        goto L_0020;
        return v0;
        v0 = 1;
        return v0;
        return v0;
    }

    static float[] copyOfRange(float[] p0, int p1, int p2) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        if (v6 > v7) goto L_0044;
        v0 = v5.length;
        if (v6 < 0) goto L_0038;
        if (v6 > v0) goto L_0038;
        v1 = v7 - v6;
        v2 = v0 - v6;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v2);
        v2 = result;
        v3 = new float[v1];
        v4 = 0;
        java.lang.System.arraycopy(v5, v6, v3, v4, v2);
        return v3;
        v1 = new java.lang.ArrayIndexOutOfBoundsException();
        v1 = /* new java.lang.ArrayIndexOutOfBoundsException(); */ java.lang.ArrayIndexOutOfBoundsException.<init>(v1);
        throw v1;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
    }

    public static androidx.core.graphics.PathParser$PathDataNode[] createNodesFromPathData(java.lang.String p0) {
        v6 = p0;
        if (v6 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = 0;
        v1 = 1;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v6);
        v3 = result;
        v4 = 0;
        if (v1 >= v3) goto L_006c;
        // static: androidx.core.graphics.PathParser.nextStart -> int
        result = androidx.core.graphics.PathParser.nextStart(v6, v1);
        v1 = result;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v6, v0, v1);
        v3 = result;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v3);
        v3 = result;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v5 = result;
        if (v5 <= 0) goto L_0062;
        // static: androidx.core.graphics.PathParser.getFloats -> float[]
        result = androidx.core.graphics.PathParser.getFloats(v3);
        v5 = result;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v3, v4);
        v4 = result;
        androidx.core.graphics.PathParser.addNode(v2, v4, v5);
        v0 = v1;
        v1 = v1 + 1;
        goto L_001a;
        v3 = v1 - v0;
        v5 = 1;
        if (v3 != v5) goto L_0094;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v6);
        v3 = result;
        if (v0 >= v3) goto L_0094;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v6, v0);
        v3 = result;
        v4 = new float[v4];
        androidx.core.graphics.PathParser.addNode(v2, v3, v4);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v3 = result;
        v3 = new androidx.core.graphics.PathParser$PathDataNode[v3];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v2, v3);
        v3 = result;
        v3 = (androidx.core.graphics.PathParser$PathDataNode[]) v0;
        return v3;
    }

    public static android.graphics.Path createPathFromPathData(java.lang.String p0) {
        v6 = p0;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        // static: androidx.core.graphics.PathParser.createNodesFromPathData -> androidx.core.graphics.PathParser$PathDataNode[]
        result = androidx.core.graphics.PathParser.createNodesFromPathData(v6);
        v1 = result;
        if (v1 == null) goto L_0056;
        androidx.core.graphics.PathParser$PathDataNode.nodesToPath(v1, v0);
        return v0;
        v2 = exception;
        v3 = new java.lang.RuntimeException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Error in parsing ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.lang.RuntimeException(v4, v2); */ java.lang.RuntimeException.<init>(v3, v4, v2);
        throw v3;
        v2 = 0;
        return v2;
    }

    public static androidx.core.graphics.PathParser$PathDataNode[] deepCopyNodes(androidx.core.graphics.PathParser$PathDataNode[] p0) {
        v4 = p0;
        if (v4 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = v4.length;
        v0 = new androidx.core.graphics.PathParser$PathDataNode[v0];
        v1 = 0;
        v2 = v4.length;
        if (v1 >= v2) goto L_0032;
        v2 = new androidx.core.graphics.PathParser$PathDataNode();
        v3 = v0[v4];
        v2 = /* new androidx.core.graphics.PathParser$PathDataNode(v3); */ androidx.core.graphics.PathParser$PathDataNode.<init>(v2, v3);
        v0[v0] = v2;
        v1 = v1 + 1;
        goto L_0014;
        return v0;
    }

    private static void extract(java.lang.String p0, int p1, androidx.core.graphics.PathParser$ExtractFloatResult p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = v8;
        v1 = 0;
        v2 = 0;
        v9.mEndWithNegOrDot = v2; // boolean
        v2 = 0;
        v3 = 0;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v7);
        v4 = result;
        if (v0 >= v4) goto L_0070;
        v4 = v3;
        v3 = 0;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v7, v0);
        v5 = result;
        v6 = 1;
        switch (v5) { /* packed/sparse-switch */ }
        goto L_0064;
        v3 = 1;
        goto L_0064;
        if (v2 != null) goto L_0048;
        v2 = 1;
        goto L_0064;
        v1 = 1;
        v9.mEndWithNegOrDot = v6; // boolean
        goto L_0064;
        if (v0 == v8) goto L_0064;
        if (v4 != null) goto L_0064;
        v1 = 1;
        v9.mEndWithNegOrDot = v6; // boolean
        goto L_0064;
        v1 = 1;
        if (v1 == null) goto L_006a;
        goto L_0070;
        v0 = v0 + 1;
        goto L_001a;
        v9.mEndPosition = v0; // int
        return;
        v0 = v0;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = cmpg-float(v0, v0);
        v0 = v0[v0];
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0 = 0L;
        v0 = 0L;
        return;
        v0 = v0;
        v0 = v0;
    }

    private static float[] getFloats(java.lang.String p0) {
        v9 = p0;
        v0 = 0;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v9, v0);
        v1 = result;
        v2 = 122;
        if (v1 == v2) goto L_00d4;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v9, v0);
        v1 = result;
        v2 = 90;
        if (v1 != v2) goto L_0028;
        goto L_00d4;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v9);
        v1 = result;
        v1 = new float[v1];
        v2 = 0;
        v3 = 1;
        v4 = 0;
        v5 = new androidx.core.graphics.PathParser$ExtractFloatResult();
        v5 = /* new androidx.core.graphics.PathParser$ExtractFloatResult(); */ androidx.core.graphics.PathParser$ExtractFloatResult.<init>(v5);
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v9);
        v6 = result;
        if (v3 >= v6) goto L_008c;
        androidx.core.graphics.PathParser.extract(v9, v3, v5);
        v7 = v5.mEndPosition; // int
        v4 = v7;
        if (v3 >= v4) goto L_007a;
        v7 = v2 + 1;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v9, v3, v4);
        v8 = result;
        // static: java.lang.Float.parseFloat -> float
        result = java.lang.Float.parseFloat(v8);
        v8 = result;
        v0[v1] = v8;
        v2 = v7;
        v7 = v5.mEndWithNegOrDot; // boolean
        if (v7 == null) goto L_0086;
        v3 = v4;
        goto L_004c;
        v3 = v4 + 1;
        goto L_004c;
        // static: androidx.core.graphics.PathParser.copyOfRange -> float[]
        result = androidx.core.graphics.PathParser.copyOfRange(v1, v0, v2);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "error in parsing \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v9);
        v3 = "\"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = new float[v0];
        return v0;
    }

    private static int nextStart(java.lang.String p0, int p1) {
        v3 = p0;
        v4 = p1;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v0 = result;
        if (v4 >= v0) goto L_0056;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v3, v4);
        v0 = result;
        v1 = v0 + -65;
        v2 = v0 + -90;
        v1 = v1 * v2;
        if (v1 <= 0) goto L_003c;
        v1 = v0 + -97;
        v2 = v0 + -122;
        v1 = v1 * v2;
        if (v1 > 0) goto L_004e;
        v1 = 101;
        if (v0 == v1) goto L_004e;
        v1 = 69;
        if (v0 == v1) goto L_004e;
        return v4;
        v4 = v4 + 1;
        goto L_0008;
        return v4;
    }

    public static void updateNodes(androidx.core.graphics.PathParser$PathDataNode[] p0, androidx.core.graphics.PathParser$PathDataNode[] p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        v1 = v5.length;
        if (v0 >= v1) goto L_0054;
        v1 = v0[v4];
        v2 = v0[v5];
        v2 = v2.mType; // char
        v1.mType = v2; // char
        v1 = 0;
        v2 = v0[v5];
        v2 = v2.mParams; // float[]
        v2 = v2.length;
        if (v1 >= v2) goto L_004e;
        v2 = v0[v4];
        v2 = v2.mParams; // float[]
        v3 = v0[v5];
        v3 = v3.mParams; // float[]
        v3 = v0[v3];
        v0[v2] = v3;
        v1 = v1 + 1;
        goto L_0022;
        v0 = v0 + 1;
        goto L_000a;
        return;
    }

}
