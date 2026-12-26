package androidx.core.os;

// Decompiled from: Landroidx/core/os/HandlerCompat;
public final class HandlerCompat {


    private void HandlerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean postDelayed(android.os.Handler p0, java.lang.Runnable p1, java.lang.Object p2, long p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0026;
        // virtual: android.os.Handler.postDelayed -> boolean
        result = android.os.Handler.postDelayed(v2, v3, v4, v5, v6);
        v0 = result;
        return v0;
        // static: android.os.Message.obtain -> android.os.Message
        result = android.os.Message.obtain(v2, v3);
        v0 = result;
        v0.obj = v4; // java.lang.Object
        // virtual: android.os.Handler.sendMessageDelayed -> boolean
        result = android.os.Handler.sendMessageDelayed(v2, v0, v5, v6);
        v1 = result;
        return v1;
    }

}
