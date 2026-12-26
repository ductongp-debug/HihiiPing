package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/LoginHelper;
public final class LoginHelper {


    private void LoginHelper() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static com.hihidev.dev.LoginHelper$LoginResult checkKey(android.content.Context p0, java.lang.String p1) {
        v0 = 415;
        result = noxid.fox.sckit.VMPPBridge.s_LL_L(v0, p0, p1); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.LoginHelper$LoginResult) v0;
        return v0;
    }

    public static java.lang.String getHwid(android.content.Context p0) {
        v0 = 452;
        result = noxid.fox.sckit.VMPPBridge.s_L_L(v0, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    private static com.hihidev.dev.LoginHelper$LoginResult makeResult(boolean p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        v0 = new com.hihidev.dev.LoginHelper$LoginResult();
        v0 = /* new com.hihidev.dev.LoginHelper$LoginResult(v1, v2); */ com.hihidev.dev.LoginHelper$LoginResult.<init>(v0, v1, v2);
        return v0;
    }

}
