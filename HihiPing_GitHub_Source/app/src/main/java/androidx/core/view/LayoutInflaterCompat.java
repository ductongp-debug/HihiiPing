package androidx.core.view;

// Decompiled from: Landroidx/core/view/LayoutInflaterCompat;
public final class LayoutInflaterCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static boolean sCheckedField;
    private static java.lang.reflect.Field sLayoutInflaterFactory2Field;

    static {
        v0 = "LayoutInflaterCompatHC";
        androidx.core.view.LayoutInflaterCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void LayoutInflaterCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void forceSetFactory2(android.view.LayoutInflater p0, android.view.LayoutInflater$Factory2 p1) {
        v6 = p0;
        v7 = p1;
        v0 = androidx.core.view.LayoutInflaterCompat.sCheckedField; // static boolean
        v1 = "; inflation may have unexpected results.";
        v2 = "LayoutInflaterCompatHC";
        if (v0 != null) goto L_007e;
        v0 = 1;
        v3 = android.view.LayoutInflater.class;
        v4 = "mFactory2";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v3, v4);
        v3 = result;
        androidx.core.view.LayoutInflaterCompat.sLayoutInflaterFactory2Field = v3; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v3, v0);
        goto L_007a;
        v3 = exception;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "forceSetFactory2 Could not find field 'mFactory2' on class ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = android.view.LayoutInflater.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4, v3);
        androidx.core.view.LayoutInflaterCompat.sCheckedField = v0; // static boolean
        v0 = androidx.core.view.LayoutInflaterCompat.sLayoutInflaterFactory2Field; // static java.lang.reflect.Field
        if (v0 == null) goto L_00c0;
        java.lang.reflect.Field.set(v0, v6, v7);
        goto L_00c0;
        v0 = exception;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "forceSetFactory2 could not set the Factory2 on LayoutInflater ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v1 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        return;
    }

    public static androidx.core.view.LayoutInflaterFactory getFactory(android.view.LayoutInflater p0) {
        v2 = p0;
        // virtual: android.view.LayoutInflater.getFactory -> android.view.LayoutInflater$Factory
        result = android.view.LayoutInflater.getFactory(v2);
        v0 = result;
        v1 = (v0 instanceof androidx.core.view.LayoutInflaterCompat$Factory2Wrapper) ? 1 : 0;
        if (v1 == null) goto L_0020;
        v1 = v0;
        v1 = (androidx.core.view.LayoutInflaterCompat$Factory2Wrapper) v0;
        v1 = v1.mDelegateFactory; // androidx.core.view.LayoutInflaterFactory
        return v1;
        v1 = 0;
        return v1;
    }

    public static void setFactory(android.view.LayoutInflater p0, androidx.core.view.LayoutInflaterFactory p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 21;
        if (v0 < v2) goto L_002c;
        if (v4 == null) goto L_0024;
        v1 = new androidx.core.view.LayoutInflaterCompat$Factory2Wrapper();
        v1 = /* new androidx.core.view.LayoutInflaterCompat$Factory2Wrapper(v4); */ androidx.core.view.LayoutInflaterCompat$Factory2Wrapper.<init>(v1, v4);
        android.view.LayoutInflater.setFactory2(v3, v1);
        goto L_0066;
        if (v4 == null) goto L_003a;
        v1 = new androidx.core.view.LayoutInflaterCompat$Factory2Wrapper();
        v1 = /* new androidx.core.view.LayoutInflaterCompat$Factory2Wrapper(v4); */ androidx.core.view.LayoutInflaterCompat$Factory2Wrapper.<init>(v1, v4);
        v0 = v1;
        android.view.LayoutInflater.setFactory2(v3, v0);
        // virtual: android.view.LayoutInflater.getFactory -> android.view.LayoutInflater$Factory
        result = android.view.LayoutInflater.getFactory(v3);
        v1 = result;
        v2 = (v1 instanceof android.view.LayoutInflater$Factory2) ? 1 : 0;
        if (v2 == null) goto L_0060;
        v2 = v1;
        v2 = (android.view.LayoutInflater$Factory2) v0;
        androidx.core.view.LayoutInflaterCompat.forceSetFactory2(v3, v2);
        goto L_0066;
        androidx.core.view.LayoutInflaterCompat.forceSetFactory2(v3, v0);
        return;
    }

    public static void setFactory2(android.view.LayoutInflater p0, android.view.LayoutInflater$Factory2 p1) {
        v2 = p0;
        v3 = p1;
        android.view.LayoutInflater.setFactory2(v2, v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_003e;
        // virtual: android.view.LayoutInflater.getFactory -> android.view.LayoutInflater$Factory
        result = android.view.LayoutInflater.getFactory(v2);
        v0 = result;
        v1 = (v0 instanceof android.view.LayoutInflater$Factory2) ? 1 : 0;
        if (v1 == null) goto L_0038;
        v1 = v0;
        v1 = (android.view.LayoutInflater$Factory2) v0;
        androidx.core.view.LayoutInflaterCompat.forceSetFactory2(v2, v1);
        goto L_003e;
        androidx.core.view.LayoutInflaterCompat.forceSetFactory2(v2, v3);
        return;
    }

}
