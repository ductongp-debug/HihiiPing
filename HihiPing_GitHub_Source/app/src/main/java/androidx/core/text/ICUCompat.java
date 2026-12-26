package androidx.core.text;

// Decompiled from: Landroidx/core/text/ICUCompat;
public final class ICUCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Method sAddLikelySubtagsMethod;
    private static java.lang.reflect.Method sGetScriptMethod;

    static {
        v0 = "ICUCompat";
        androidx.core.text.ICUCompat.TAG = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = "addLikelySubtags";
        v2 = "libcore.icu.ICU";
        v3 = 0;
        v4 = 1;
        v5 = 21;
        if (v0 < v5) goto L_0056;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v2);
        v0 = result;
        v2 = new java.lang.Class[v4];
        v4 = java.util.Locale.class;
        v0[v2] = v4;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v0, v1, v2);
        v1 = result;
        androidx.core.text.ICUCompat.sAddLikelySubtagsMethod = v1; // static java.lang.reflect.Method
        goto L_00b2;
        v0 = exception;
        v1 = new java.lang.IllegalStateException();
        v1 = /* new java.lang.IllegalStateException(v0); */ java.lang.IllegalStateException.<init>(v1, v0);
        throw v1;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v2);
        v0 = result;
        if (v0 == null) goto L_0098;
        v2 = "getScript";
        v5 = new java.lang.Class[v4];
        v6 = java.lang.String.class;
        v0[v5] = v6;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v0, v2, v5);
        v2 = result;
        androidx.core.text.ICUCompat.sGetScriptMethod = v2; // static java.lang.reflect.Method
        v2 = new java.lang.Class[v4];
        v4 = java.lang.String.class;
        v0[v2] = v4;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v0, v1, v2);
        v1 = result;
        androidx.core.text.ICUCompat.sAddLikelySubtagsMethod = v1; // static java.lang.reflect.Method
        goto L_00b2;
        v0 = exception;
        v1 = 0;
        androidx.core.text.ICUCompat.sGetScriptMethod = v1; // static java.lang.reflect.Method
        androidx.core.text.ICUCompat.sAddLikelySubtagsMethod = v1; // static java.lang.reflect.Method
        v1 = "ICUCompat";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        return;
    }

    private void ICUCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static java.lang.String addLikelySubtags(java.util.Locale p0) {
        v5 = p0;
        v0 = "ICUCompat";
        // virtual: java.util.Locale.toString -> java.lang.String
        result = java.util.Locale.toString(v5);
        v1 = result;
        v2 = androidx.core.text.ICUCompat.sAddLikelySubtagsMethod; // static java.lang.reflect.Method
        if (v2 == null) goto L_0048;
        v3 = 1;
        v3 = new java.lang.Object[v3];
        v4 = 0;
        v0[v3] = v1;
        v4 = 0;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v4, v3);
        v2 = result;
        v2 = (java.lang.String) v0;
        return v2;
        v2 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v2);
        goto L_004a;
        v2 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v2);
        return v1;
    }

    private static java.lang.String getScript(java.lang.String p0) {
        v5 = p0;
        v0 = "ICUCompat";
        v1 = 0;
        v2 = androidx.core.text.ICUCompat.sGetScriptMethod; // static java.lang.reflect.Method
        if (v2 == null) goto L_0040;
        v3 = 1;
        v3 = new java.lang.Object[v3];
        v4 = 0;
        v0[v3] = v5;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v2, v1, v3);
        v2 = result;
        v2 = (java.lang.String) v0;
        return v2;
        v2 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v2);
        goto L_0042;
        v2 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v2);
        return v1;
    }

    public static java.lang.String maximizeAndGetScript(java.util.Locale p0) {
        v4 = p0;
        v0 = "ICUCompat";
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 0;
        v3 = 21;
        if (v1 < v3) goto L_005c;
        v1 = 1;
        v1 = new java.lang.Object[v1];
        v3 = 0;
        v0[v1] = v4;
        v3 = androidx.core.text.ICUCompat.sAddLikelySubtagsMethod; // static java.lang.reflect.Method
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v2, v1);
        v2 = result;
        v2 = (java.util.Locale) v0;
        // virtual: java.util.Locale.getScript -> java.lang.String
        result = java.util.Locale.getScript(v2);
        v0 = result;
        return v0;
        v1 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        goto L_0052;
        v1 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        // virtual: java.util.Locale.getScript -> java.lang.String
        result = java.util.Locale.getScript(v4);
        v0 = result;
        return v0;
        // static: androidx.core.text.ICUCompat.addLikelySubtags -> java.lang.String
        result = androidx.core.text.ICUCompat.addLikelySubtags(v4);
        v0 = result;
        if (v0 == null) goto L_0072;
        // static: androidx.core.text.ICUCompat.getScript -> java.lang.String
        result = androidx.core.text.ICUCompat.getScript(v0);
        v1 = result;
        return v1;
        return v2;
    }

}
