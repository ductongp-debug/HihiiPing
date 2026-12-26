package com.hihidev.dev.security;

// Decompiled from: Lcom/hihidev/dev/security/TlsPinnedClient;
public final class TlsPinnedClient {

    // --- Static Fields ---
    private static final int CONNECT_TIMEOUT;
    private static final java.lang.String PIN_BACKUP;
    private static final java.lang.String PIN_PRIMARY;
    private static final int READ_TIMEOUT;
    private static volatile javax.net.ssl.SSLSocketFactory sPinnedSocketFactory;

    static {
        v0 = 2;
        // static: com.hihidev.dev.security.StringVault.get -> java.lang.String
        result = com.hihidev.dev.security.StringVault.get(v0);
        v0 = result;
        com.hihidev.dev.security.TlsPinnedClient.PIN_PRIMARY = v0; // static java.lang.String
        v1 = 5;
        // static: com.hihidev.dev.security.StringVault.get -> java.lang.String
        result = com.hihidev.dev.security.StringVault.get(v1);
        v1 = result;
        com.hihidev.dev.security.TlsPinnedClient.PIN_BACKUP = v1; // static java.lang.String
        if (v0 == null) goto L_0038;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        com.hihidev.dev.NativeBridge.nativeEnforceCertPin(v0);
        goto L_0038;
        v0 = exception;
        v0 = 0;
        com.hihidev.dev.security.TlsPinnedClient.sPinnedSocketFactory = v0; // static javax.net.ssl.SSLSocketFactory
        return;
    }

    private void TlsPinnedClient() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static java.lang.String access$000() {
        v0 = com.hihidev.dev.security.TlsPinnedClient.PIN_PRIMARY; // static java.lang.String
        return v0;
    }

    static java.lang.String access$100() {
        v0 = com.hihidev.dev.security.TlsPinnedClient.PIN_BACKUP; // static java.lang.String
        return v0;
    }

    static java.lang.String access$200(java.security.cert.X509Certificate p0) {
        v1 = p0;
        // static: com.hihidev.dev.security.TlsPinnedClient.spkiSha256 -> java.lang.String
        result = com.hihidev.dev.security.TlsPinnedClient.spkiSha256(v1);
        v0 = result;
        return v0;
    }

    public static boolean commitNativePin() {
        v0 = 1;
        v1 = com.hihidev.dev.security.TlsPinnedClient.PIN_PRIMARY; // static java.lang.String
        if (v1 == null) goto L_001c;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v1);
        v2 = result;
        if (v2 != null) goto L_001c;
        com.hihidev.dev.NativeBridge.nativeEnforceCertPin(v1);
        return v0;
        v1 = exception;
        return v0;
    }

    private static java.lang.String computeAuthHeader(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        // static: com.hihidev.dev.security.SessionManager.get -> com.hihidev.dev.security.SessionManager
        result = com.hihidev.dev.security.SessionManager.get();
        v0 = result;
        // virtual: com.hihidev.dev.security.SessionManager.getAccessToken -> java.lang.String
        result = com.hihidev.dev.security.SessionManager.getAccessToken(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_011c;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v2 = result;
        if (v2 == null) goto L_0032;
        goto L_011c;
        v2 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v0, v2);
        v2 = result;
        v3 = "REQUEST_AUTH_v2";
        // static: com.hihidev.dev.security.TlsPinnedClient.hkdfDerive -> byte[]
        result = com.hihidev.dev.security.TlsPinnedClient.hkdfDerive(v2, v3);
        v2 = result;
        if (v2 != null) goto L_0052;
        return v1;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v3 = result;
        v5 = 1000L;
        v3 /= v5;
        // static: com.hihidev.dev.security.TlsPinnedClient.urlPath -> java.lang.String
        result = com.hihidev.dev.security.TlsPinnedClient.urlPath(v10);
        v5 = result;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v9);
        v7 = "&";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        if (v11 == null) goto L_009a;
        v7 = v11;
        goto L_009e;
        v7 = "";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = "&ts=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v7 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v6, v7);
        v7 = result;
        // static: com.hihidev.dev.security.TlsPinnedClient.hmacSha256 -> byte[]
        result = com.hihidev.dev.security.TlsPinnedClient.hmacSha256(v2, v7);
        v7 = result;
        if (v7 != null) goto L_00d8;
        return v1;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v8 = "ts=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3, v4);
        v8 = "&sig=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        v8 = 10;
        // static: android.util.Base64.encodeToString -> java.lang.String
        result = android.util.Base64.encodeToString(v7, v8);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        return v1;
        return v1;
    }

    private static com.hihidev.dev.security.TlsPinnedClient$Response error(java.lang.String p0) {
        v7 = p0;
        v6 = new com.hihidev.dev.security.TlsPinnedClient$Response();
        v1 = 0;
        v2 = -1;
        v3 = 0;
        v5 = 0;
        v0 = v6;
        v4 = v7;
        com.hihidev.dev.security.TlsPinnedClient$Response.<init>(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    public static com.hihidev.dev.security.TlsPinnedClient$Response get(java.lang.String p0) {
        v2 = p0;
        v0 = "GET";
        v1 = 0;
        // static: com.hihidev.dev.security.TlsPinnedClient.request -> com.hihidev.dev.security.TlsPinnedClient$Response
        result = com.hihidev.dev.security.TlsPinnedClient.request(v0, v2, v1, v1);
        v0 = result;
        return v0;
    }

    private static javax.net.ssl.SSLSocketFactory getPinnedSocketFactory() {
        v0 = com.hihidev.dev.security.TlsPinnedClient.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.security.TlsPinnedClient.sPinnedSocketFactory; // static javax.net.ssl.SSLSocketFactory
        if (v1 == null) goto L_0016;
        v1 = com.hihidev.dev.security.TlsPinnedClient.sPinnedSocketFactory; // static javax.net.ssl.SSLSocketFactory
        } // end synchronized v0
        return v1;
        v1 = 1;
        v1 = new javax.net.ssl.TrustManager[v1];
        v2 = 0;
        v3 = new com.hihidev.dev.security.TlsPinnedClient$1();
        v3 = /* new com.hihidev.dev.security.TlsPinnedClient$1(); */ com.hihidev.dev.security.TlsPinnedClient$1.<init>(v3);
        v0[v1] = v3;
        v2 = "TLS";
        // static: javax.net.ssl.SSLContext.getInstance -> javax.net.ssl.SSLContext
        result = javax.net.ssl.SSLContext.getInstance(v2);
        v2 = result;
        v3 = 0;
        v4 = new java.security.SecureRandom();
        v4 = /* new java.security.SecureRandom(); */ java.security.SecureRandom.<init>(v4);
        javax.net.ssl.SSLContext.init(v2, v3, v1, v4);
        // virtual: javax.net.ssl.SSLContext.getSocketFactory -> javax.net.ssl.SSLSocketFactory
        result = javax.net.ssl.SSLContext.getSocketFactory(v2);
        v3 = result;
        com.hihidev.dev.security.TlsPinnedClient.sPinnedSocketFactory = v3; // static javax.net.ssl.SSLSocketFactory
        goto L_0070;
        v1 = exception;
        v2 = "TlsPinnedClient";
        v3 = "Failed to init pinned socket factory";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v3, v1);
        v1 = com.hihidev.dev.security.TlsPinnedClient.sPinnedSocketFactory; // static javax.net.ssl.SSLSocketFactory
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private static byte[] hkdfDerive(byte[] p0, java.lang.String p1) {
        v0 = 1208;
        result = noxid.fox.sckit.VMPPBridge.s_LL_L(v0, p0, p1); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    private static byte[] hmacSha256(byte[] p0, byte[] p1) {
        v0 = 1213;
        result = noxid.fox.sckit.VMPPBridge.s_LL_L(v0, p0, p1); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    public static com.hihidev.dev.security.TlsPinnedClient$Response post(java.lang.String p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        v0 = "POST";
        v1 = 0;
        // static: com.hihidev.dev.security.TlsPinnedClient.request -> com.hihidev.dev.security.TlsPinnedClient$Response
        result = com.hihidev.dev.security.TlsPinnedClient.request(v0, v2, v3, v1);
        v0 = result;
        return v0;
    }

    public static com.hihidev.dev.security.TlsPinnedClient$Response post(java.lang.String p0, java.lang.String p1, java.util.Map p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = "POST";
        // static: com.hihidev.dev.security.TlsPinnedClient.request -> com.hihidev.dev.security.TlsPinnedClient$Response
        result = com.hihidev.dev.security.TlsPinnedClient.request(v0, v1, v2, v3);
        v0 = result;
        return v0;
    }

    private static java.lang.String readStream(java.io.InputStream p0) {
        v4 = p0;
        v0 = new java.io.BufferedReader();
        v1 = new java.io.InputStreamReader();
        v2 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        v1 = /* new java.io.InputStreamReader(v4, v2); */ java.io.InputStreamReader.<init>(v1, v4, v2);
        v0 = /* new java.io.BufferedReader(v1); */ java.io.BufferedReader.<init>(v0, v1);
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.io.BufferedReader.readLine -> java.lang.String
        result = java.io.BufferedReader.readLine(v0);
        v2 = result;
        v3 = v2;
        if (v2 == null) goto L_003e;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        goto L_0026;
        java.io.BufferedReader.close(v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v2 = result;
        return v2;
    }

    private static com.hihidev.dev.security.TlsPinnedClient$Response request(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.util.Map p3) {
        v0 = 1214;
        result = noxid.fox.sckit.VMPPBridge.s_LLLL_L(v0, p0, p1, p2, p3); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.security.TlsPinnedClient$Response) v0;
        return v0;
    }

    private static java.lang.String spkiSha256(java.security.cert.X509Certificate p0) {
        v0 = 1244;
        result = noxid.fox.sckit.VMPPBridge.s_L_L(v0, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    private static java.lang.String urlPath(java.lang.String p0) {
        v5 = p0;
        v0 = new java.net.URL();
        v0 = /* new java.net.URL(v5); */ java.net.URL.<init>(v0, v5);
        // virtual: java.net.URL.getPath -> java.lang.String
        result = java.net.URL.getPath(v0);
        v1 = result;
        // virtual: java.net.URL.getQuery -> java.lang.String
        result = java.net.URL.getQuery(v0);
        v2 = result;
        if (v2 == null) goto L_0050;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v4 = "?";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        goto L_0052;
        v3 = v1;
        return v3;
        v0 = exception;
        v1 = "/";
        return v1;
    }

    private static boolean verifyPin(javax.net.ssl.HttpsURLConnection p0) {
        v0 = 1237;
        result = noxid.fox.sckit.VMPPBridge.s_L_Z(v0, p0); // boolean
        v0 = result;
        return v0;
    }

}
