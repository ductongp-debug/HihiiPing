package local.diagnostics;

// Decompiled from: Llocal/diagnostics/TombstoneReader;
public final class TombstoneReader {

    // --- Static Fields ---
    private static final java.nio.charset.Charset UTF8;

    static {
        v0 = "UTF-8";
        // static: java.nio.charset.Charset.forName -> java.nio.charset.Charset
        result = java.nio.charset.Charset.forName(v0);
        v0 = result;
        local.diagnostics.TombstoneReader.UTF8 = v0; // static java.nio.charset.Charset
        return;
    }

    public void TombstoneReader() {
        super();
        return;
    }

    static java.nio.charset.Charset access$000() {
        v0 = local.diagnostics.TombstoneReader.UTF8; // static java.nio.charset.Charset
        return v0;
    }

    static local.diagnostics.TombstoneReader$Node access$100(byte[] p0) {
        // static: local.diagnostics.TombstoneReader.parse -> local.diagnostics.TombstoneReader$Node
        result = local.diagnostics.TombstoneReader.parse(p0);
        p0 = result;
        return p0;
    }

    private static local.diagnostics.TombstoneReader$Node parse(byte[] p0) {
        v0 = new local.diagnostics.TombstoneReader$Node();
        v1 = 0;
        v0 = /* new local.diagnostics.TombstoneReader$Node(v1); */ local.diagnostics.TombstoneReader$Node.<init>(v0, v1);
        v1 = 1;
        v2 = new int[v1];
        v3 = 0;
        v0[v2] = v3;
        v4 = v0[v2];
        v5 = p0.length;
        if (v4 >= v5) goto L_0142;
        // static: local.diagnostics.TombstoneReader.varint -> long
        result = local.diagnostics.TombstoneReader.varint(p0, v2);
        v4 = result;
        v6 = 3;
        v6 = v4 >>> v6;
        v7 = (int) v6;
        v8 = 7L;
        v4 &= v8;
        v5 = (int) v4;
        if (v7 != null) goto L_0042;
        goto L_0142;
        if (v5 != null) goto L_0058;
        // static: local.diagnostics.TombstoneReader.varint -> long
        result = local.diagnostics.TombstoneReader.varint(p0, v2);
        v4 = result;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v4, v5);
        v4 = result;
        goto L_00fe;
        v4 = 2;
        v8 = 0L;
        if (v5 != v4) goto L_00a6;
        // static: local.diagnostics.TombstoneReader.varint -> long
        result = local.diagnostics.TombstoneReader.varint(p0, v2);
        v4 = result;
        v6 = cmp-long(v4, v8);
        if (v6 < 0) goto L_0142;
        v6 = p0.length;
        v8 = v0[v2];
        v6 -= v8;
        v8 = (long) v6;
        v6 = cmp-long(v4, v8);
        if (v6 <= 0) goto L_0086;
        goto L_0142;
        v6 = v0[v2];
        v8 = v0[v2];
        v5 = (int) v4;
        v8 += v5;
        // static: java.util.Arrays.copyOfRange -> byte[]
        result = java.util.Arrays.copyOfRange(p0, v6, v8);
        v4 = result;
        v6 = v0[v2];
        v6 += v5;
        v0[v2] = v6;
        goto L_00fe;
        if (v5 == v1) goto L_00b0;
        v4 = 5;
        if (v5 != v4) goto L_0142;
        if (v5 != v1) goto L_00ba;
        v4 = 8;
        goto L_00bc;
        v4 = 4;
        v5 = p0.length;
        v6 = v0[v2];
        v5 -= v6;
        if (v4 <= v5) goto L_00ca;
        goto L_0142;
        v5 = 0;
        if (v5 >= v4) goto L_00f6;
        v6 = v0[v2];
        v10 = v6 + 1;
        v0[v2] = v10;
        v6 = v0[p0];
        v10 = (long) v6;
        v12 = 255L;
        v10 &= v12;
        v6 = v5 * 8;
        v10 <<= v6;
        v8 |= v10;
        v5 = v5 + 1;
        goto L_00cc;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v8, v9);
        v4 = result;
        v5 = v0.fields; // java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v6 = result;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v5, v6);
        v5 = result;
        v5 = (java.util.List) v0;
        if (v5 != null) goto L_0136;
        v5 = new java.util.ArrayList();
        v5 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v5);
        v6 = v0.fields; // java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v7 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v6, v7, v5);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v5, v4);
        goto L_0018;
        p0 = exception;
        return v0;
    }

    public static java.lang.String render(byte[] p0) {
        result = local.diagnostics.TombstoneReader.parse(p0); // local.diagnostics.TombstoneReader$Node
        v0 = result;
        v1 = 10;
        // virtual: local.diagnostics.TombstoneReader$Node.message -> local.diagnostics.TombstoneReader$Node
        result = local.diagnostics.TombstoneReader$Node.message(v0, v1);
        v2 = result;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Native tombstone\nPID ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = result;
        v5 = 5;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v0, v5);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6, v7);
        v4 = result;
        v6 = " TID ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        v4 = result;
        v6 = 6;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v0, v6);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7, v8);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        v4 = "Signal ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = result;
        v7 = 1;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v2, v7);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v8, v9);
        v4 = result;
        v8 = 32;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v8);
        v4 = result;
        v9 = 2;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v2, v9);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v4 = result;
        v10 = "; code ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v4 = result;
        v10 = 3;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v2, v10);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10, v11);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v8);
        v4 = result;
        v10 = 4;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v2, v10);
        v11 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v11);
        v4 = result;
        v11 = "; fault 0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v11);
        v4 = result;
        v11 = 9;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v2, v11);
        v11 = result;
        // static: java.lang.Long.toHexString -> java.lang.String
        result = java.lang.Long.toHexString(v11, v12);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        v2 = 14;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v0, v2);
        v4 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v4);
        v4 = result;
        if (v4 != null) goto L_013c;
        v4 = "Abort: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v0, v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        v2 = 15;
        // virtual: local.diagnostics.TombstoneReader$Node.messages -> java.util.List
        result = local.diagnostics.TombstoneReader$Node.messages(v0, v2);
        v2 = result;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v4 = result;
        if (v4 == null) goto L_018c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v4 = result;
        v4 = (local.diagnostics.TombstoneReader$Node) v0;
        v11 = "Cause: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v11);
        v11 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v4, v7);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v11, v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        goto L_0150;
        v2 = 16;
        // virtual: local.diagnostics.TombstoneReader$Node.messages -> java.util.List
        result = local.diagnostics.TombstoneReader$Node.messages(v0, v2);
        v2 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v0, v6);
        v11 = result;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v2);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v13 = result;
        if (v13 == null) goto L_01e2;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v13 = result;
        v13 = (local.diagnostics.TombstoneReader$Node) v0;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v13, v7);
        v14 = result;
        v16 = cmp-long(v14, v11);
        if (v16 != null) goto L_01b2;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v13);
        goto L_01b2;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v2);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v13 = result;
        if (v13 == null) goto L_021a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v13 = result;
        v13 = (local.diagnostics.TombstoneReader$Node) v0;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v13, v7);
        v14 = result;
        v16 = cmp-long(v14, v11);
        if (v16 == null) goto L_01ea;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v13);
        goto L_01ea;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v0 = result;
        v11 = 0;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v12 = result;
        if (v12 == null) goto L_03c2;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v12 = result;
        v12 = (local.diagnostics.TombstoneReader$Node) v0;
        v13 = v11 + 1;
        if (v11 < v10) goto L_024a;
        goto L_03c2;
        // virtual: local.diagnostics.TombstoneReader$Node.message -> local.diagnostics.TombstoneReader$Node
        result = local.diagnostics.TombstoneReader$Node.message(v12, v9);
        v11 = result;
        v14 = "\nThread ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v14);
        v14 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v12, v7);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v14, v4, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v8);
        v4 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v11, v9);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        // virtual: local.diagnostics.TombstoneReader$Node.messages -> java.util.List
        result = local.diagnostics.TombstoneReader$Node.messages(v11, v10);
        v4 = result;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v4);
        v4 = result;
        v5 = 0;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v11 = result;
        if (v11 == null) goto L_03b4;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v11 = result;
        v11 = (local.diagnostics.TombstoneReader$Node) v0;
        v12 = 48;
        if (v5 < v12) goto L_02c4;
        v12 = 5;
        goto L_03b6;
        v12 = 35;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v12);
        v12 = result;
        v14 = v5 + 1;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v5);
        v5 = result;
        v12 = " pc ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v12);
        v5 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v11, v7);
        v16 = result;
        result = java.lang.Long.toHexString(v16, v17); // java.lang.String
        v12 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v12);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v8);
        v5 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v11, v6);
        v12 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v12);
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v11, v10);
        v5 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v5);
        v5 = result;
        if (v5 != null) goto L_0370;
        v5 = " (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        v5 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v11, v10);
        v12 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v12);
        v5 = result;
        v12 = 43;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v12);
        v5 = result;
        v12 = 5;
        // virtual: local.diagnostics.TombstoneReader$Node.number -> long
        result = local.diagnostics.TombstoneReader$Node.number(v11, v12);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6, v7);
        v5 = result;
        v6 = 41;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        goto L_0372;
        v12 = 5;
        v5 = 8;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v11, v5);
        v6 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v6);
        v6 = result;
        if (v6 != null) goto L_03a4;
        v6 = " BuildId:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v6);
        v6 = result;
        // virtual: local.diagnostics.TombstoneReader$Node.text -> java.lang.String
        result = local.diagnostics.TombstoneReader$Node.text(v11, v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v5 = v14;
        v6 = 6;
        v7 = 1;
        goto L_029e;
        v12 = 5;
        v11 = v13;
        v5 = 5;
        v6 = 6;
        v7 = 1;
        goto L_0226;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v2);
        v0 = result;
        if (v0 == null) goto L_03d8;
        v0 = "No thread frames available; trace may be truncated.\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        return v0;
    }

    private static long varint(byte[] p0, int[] p1) {
        v0 = 0L;
        v2 = 0;
        v3 = 0;
        v4 = 64;
        if (v3 >= v4) goto L_0058;
        v4 = v0[p1];
        v5 = p0.length;
        if (v4 >= v5) goto L_0048;
        v4 = v0[p1];
        v5 = v4 + 1;
        v0[p1] = v5;
        v4 = v0[p0];
        v4 = v4 & 255;
        v5 = v4 & 127;
        v5 = (long) v5;
        v5 <<= v3;
        v0 |= v5;
        v4 = v4 & 128;
        if (v4 != null) goto L_0042;
        return v0;
        v3 = v3 + 7;
        goto L_0008;
        p0 = new java.lang.IllegalArgumentException();
        p1 = "Truncated protobuf";
        p0 = /* new java.lang.IllegalArgumentException(p1); */ java.lang.IllegalArgumentException.<init>(p0, p1);
        throw p0;
        p0 = new java.lang.IllegalArgumentException();
        p1 = "Invalid varint";
        p0 = /* new java.lang.IllegalArgumentException(p1); */ java.lang.IllegalArgumentException.<init>(p0, p1);
        goto L_006a;
        throw p0;
        goto L_0068;
    }

}
