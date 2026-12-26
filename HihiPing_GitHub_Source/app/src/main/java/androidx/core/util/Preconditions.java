package androidx.core.util;

// Decompiled from: Landroidx/core/util/Preconditions;
public class Preconditions {


    private void Preconditions() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void checkArgument(boolean p0) {
        v1 = p0;
        if (v1 == null) goto L_000a;
        return;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
    }

    public static void checkArgument(boolean p0, java.lang.Object p1) {
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_000e;
        return;
        v0 = new java.lang.IllegalArgumentException();
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v3);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static float checkArgumentFinite(float p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // static: java.lang.Float.isNaN -> boolean
        result = java.lang.Float.isNaN(v3);
        v0 = result;
        if (v0 != null) goto L_0052;
        // static: java.lang.Float.isInfinite -> boolean
        result = java.lang.Float.isInfinite(v3);
        v0 = result;
        if (v0 != null) goto L_0022;
        return v3;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " must not be infinite";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " must not be NaN";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static float checkArgumentInRange(float p0, float p1, float p2, java.lang.String p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        // static: java.lang.Float.isNaN -> boolean
        result = java.lang.Float.isNaN(v6);
        v0 = result;
        if (v0 != null) goto L_00b2;
        v0 = 2;
        v1 = 1;
        v2 = 0;
        v3 = 3;
        v4 = cmpg-float(v6, v7);
        if (v4 < 0) goto L_0074;
        v4 = cmpl-float(v6, v8);
        if (v4 > 0) goto L_0036;
        return v6;
        v4 = new java.lang.IllegalArgumentException();
        v5 = java.util.Locale.US; // static java.util.Locale
        v3 = new java.lang.Object[v3];
        v0[v3] = v9;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v7);
        v2 = result;
        v0[v3] = v2;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v8);
        v1 = result;
        v0[v3] = v1;
        v0 = "%s is out of range of [%f, %f] (too high)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v5, v0, v3);
        v0 = result;
        v4 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v4, v0);
        throw v4;
        v4 = new java.lang.IllegalArgumentException();
        v5 = java.util.Locale.US; // static java.util.Locale
        v3 = new java.lang.Object[v3];
        v0[v3] = v9;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v7);
        v2 = result;
        v0[v3] = v2;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v8);
        v1 = result;
        v0[v3] = v1;
        v0 = "%s is out of range of [%f, %f] (too low)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v5, v0, v3);
        v0 = result;
        v4 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v4, v0);
        throw v4;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v9);
        v2 = " must not be NaN";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static int checkArgumentInRange(int p0, int p1, int p2, java.lang.String p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = 2;
        v1 = 1;
        v2 = 0;
        v3 = 3;
        if (v6 < v7) goto L_0060;
        if (v6 > v8) goto L_0022;
        return v6;
        v4 = new java.lang.IllegalArgumentException();
        v5 = java.util.Locale.US; // static java.util.Locale
        v3 = new java.lang.Object[v3];
        v0[v3] = v9;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v2 = result;
        v0[v3] = v2;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v1 = result;
        v0[v3] = v1;
        v0 = "%s is out of range of [%d, %d] (too high)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v5, v0, v3);
        v0 = result;
        v4 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v4, v0);
        throw v4;
        v4 = new java.lang.IllegalArgumentException();
        v5 = java.util.Locale.US; // static java.util.Locale
        v3 = new java.lang.Object[v3];
        v0[v3] = v9;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v2 = result;
        v0[v3] = v2;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v1 = result;
        v0[v3] = v1;
        v0 = "%s is out of range of [%d, %d] (too low)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v5, v0, v3);
        v0 = result;
        v4 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v4, v0);
        throw v4;
    }

    public static long checkArgumentInRange(long p0, long p1, long p2, java.lang.String p3) {
        v6 = v0;
        v8 = v0;
        v10 = v0;
        v12 = p3;
        v0 = 2;
        v1 = 1;
        v2 = 0;
        v3 = 3;
        v4 = cmp-long(v6, v8);
        if (v4 < 0) goto L_0068;
        v4 = cmp-long(v6, v10);
        if (v4 > 0) goto L_002a;
        return v6;
        v4 = new java.lang.IllegalArgumentException();
        v5 = java.util.Locale.US; // static java.util.Locale
        v3 = new java.lang.Object[v3];
        v0[v3] = v12;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v8, v9);
        v2 = result;
        v0[v3] = v2;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v10, v11);
        v1 = result;
        v0[v3] = v1;
        v0 = "%s is out of range of [%d, %d] (too high)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v5, v0, v3);
        v0 = result;
        v4 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v4, v0);
        throw v4;
        v4 = new java.lang.IllegalArgumentException();
        v5 = java.util.Locale.US; // static java.util.Locale
        v3 = new java.lang.Object[v3];
        v0[v3] = v12;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v8, v9);
        v2 = result;
        v0[v3] = v2;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v10, v11);
        v1 = result;
        v0[v3] = v1;
        v0 = "%s is out of range of [%d, %d] (too low)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v5, v0, v3);
        v0 = result;
        v4 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v4, v0);
        throw v4;
    }

    public static int checkArgumentNonnegative(int p0) {
        v1 = p0;
        if (v1 < 0) goto L_000a;
        return v1;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
    }

    public static int checkArgumentNonnegative(int p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        if (v1 < 0) goto L_000e;
        return v1;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v0, v2);
        throw v0;
    }

    public static long checkArgumentNonnegative(long p0) {
        v3 = v0;
        v0 = 0L;
        v2 = cmp-long(v3, v0);
        if (v2 < 0) goto L_0012;
        return v3;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
    }

    public static long checkArgumentNonnegative(long p0, java.lang.String p1) {
        v3 = v0;
        v5 = p1;
        v0 = 0L;
        v2 = cmp-long(v3, v0);
        if (v2 < 0) goto L_0016;
        return v3;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(v5); */ java.lang.IllegalArgumentException.<init>(v0, v5);
        throw v0;
    }

    public static int checkArgumentPositive(int p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        if (v1 <= 0) goto L_000e;
        return v1;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v0, v2);
        throw v0;
    }

    public static float[] checkArrayElementsInRange(float[] p0, float p1, float p2, java.lang.String p3) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v12);
        v1 = " must not be null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v9, v0);
        v0 = 0;
        v1 = v9.length;
        if (v0 >= v1) goto L_0148;
        v1 = v0[v9];
        // static: java.lang.Float.isNaN -> boolean
        result = java.lang.Float.isNaN(v1);
        v2 = result;
        if (v2 != null) goto L_0106;
        v2 = 3;
        v3 = 2;
        v4 = 0;
        v5 = 4;
        v6 = 1;
        v7 = cmpg-float(v1, v10);
        if (v7 < 0) goto L_00bc;
        v7 = cmpl-float(v1, v11);
        if (v7 > 0) goto L_0072;
        v0 = v0 + 1;
        goto L_003c;
        v7 = new java.lang.IllegalArgumentException();
        v8 = java.util.Locale.US; // static java.util.Locale
        v5 = new java.lang.Object[v5];
        v0[v5] = v12;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v4 = result;
        v0[v5] = v4;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v10);
        v4 = result;
        v0[v5] = v4;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v11);
        v3 = result;
        v0[v5] = v3;
        v2 = "%s[%d] is out of range of [%f, %f] (too high)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v8, v2, v5);
        v2 = result;
        v7 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v7, v2);
        throw v7;
        v7 = new java.lang.IllegalArgumentException();
        v8 = java.util.Locale.US; // static java.util.Locale
        v5 = new java.lang.Object[v5];
        v0[v5] = v12;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v4 = result;
        v0[v5] = v4;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v10);
        v4 = result;
        v0[v5] = v4;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v11);
        v3 = result;
        v0[v5] = v3;
        v2 = "%s[%d] is out of range of [%f, %f] (too low)";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v8, v2, v5);
        v2 = result;
        v7 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v7, v2);
        throw v7;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v12);
        v4 = "[";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        v4 = "] must not be NaN";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        return v9;
    }

    public static java.lang.Object[] checkArrayElementsNotNull(java.lang.Object[] p0, java.lang.String p1) {
        v6 = p0;
        v7 = p1;
        if (v6 == null) goto L_005c;
        v0 = 0;
        v1 = v6.length;
        if (v0 >= v1) goto L_005a;
        v1 = v0[v6];
        if (v1 == null) goto L_0022;
        v0 = v0 + 1;
        goto L_000e;
        v1 = new java.lang.NullPointerException();
        v2 = java.util.Locale.US; // static java.util.Locale
        v3 = 2;
        v3 = new java.lang.Object[v3];
        v4 = 0;
        v0[v3] = v7;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v4 = result;
        v5 = 1;
        v0[v3] = v4;
        v4 = "%s[%d] must not be null";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v2, v4, v3);
        v2 = result;
        v1 = /* new java.lang.NullPointerException(v2); */ java.lang.NullPointerException.<init>(v1, v2);
        throw v1;
        return v6;
        v0 = new java.lang.NullPointerException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        v2 = " must not be null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public static java.util.Collection checkCollectionElementsNotNull(java.util.Collection p0, java.lang.String p1) {
        v8 = p0;
        v9 = p1;
        if (v8 == null) goto L_0072;
        v0 = 0L;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v8);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0070;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        if (v3 == null) goto L_0038;
        v4 = 1L;
        v0 += v4;
        goto L_0018;
        v2 = new java.lang.NullPointerException();
        v4 = java.util.Locale.US; // static java.util.Locale
        v5 = 2;
        v5 = new java.lang.Object[v5];
        v6 = 0;
        v0[v5] = v9;
        v6 = 1;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v0, v1);
        v7 = result;
        v0[v5] = v7;
        v6 = "%s[%d] must not be null";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v4, v6, v5);
        v4 = result;
        v2 = /* new java.lang.NullPointerException(v4); */ java.lang.NullPointerException.<init>(v2, v4);
        throw v2;
        return v8;
        v0 = new java.lang.NullPointerException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v9);
        v2 = " must not be null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public static java.util.Collection checkCollectionNotEmpty(java.util.Collection p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_004a;
        // interface: java.util.Collection.isEmpty -> boolean
        result = java.util.Collection.isEmpty(v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v3;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is empty";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.NullPointerException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " must not be null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public static int checkFlagsArgument(int p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = v3 & v4;
        if (v0 != v3) goto L_0012;
        return v3;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Requested flags 0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", but only 0x";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v4);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " are allowed";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static java.lang.Object checkNotNull(java.lang.Object p0) {
        v1 = p0;
        if (v1 == null) goto L_000a;
        return v1;
        v0 = new java.lang.NullPointerException();
        v0 = /* new java.lang.NullPointerException(); */ java.lang.NullPointerException.<init>(v0);
        throw v0;
    }

    public static java.lang.Object checkNotNull(java.lang.Object p0, java.lang.Object p1) {
        v2 = p0;
        v3 = p1;
        if (v2 == null) goto L_000e;
        return v2;
        v0 = new java.lang.NullPointerException();
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v3);
        v1 = result;
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public static void checkState(boolean p0) {
        v1 = p0;
        v0 = 0;
        androidx.core.util.Preconditions.checkState(v1, v0);
        return;
    }

    public static void checkState(boolean p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        if (v1 == null) goto L_000e;
        return;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v0, v2);
        throw v0;
    }

    public static java.lang.CharSequence checkStringNotEmpty(java.lang.CharSequence p0) {
        v1 = p0;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v0 = result;
        if (v0 != null) goto L_0012;
        return v1;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
    }

    public static java.lang.CharSequence checkStringNotEmpty(java.lang.CharSequence p0, java.lang.Object p1) {
        v2 = p0;
        v3 = p1;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 != null) goto L_0016;
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v3);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}
