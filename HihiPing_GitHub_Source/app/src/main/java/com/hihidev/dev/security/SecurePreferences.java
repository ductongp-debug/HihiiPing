package com.hihidev.dev.security;

// Decompiled from: Lcom/hihidev/dev/security/SecurePreferences;
public class SecurePreferences {

    // --- Static Fields ---
    private static final int GCM_TAG_BITS;
    private static java.lang.String KEY_ALIAS;
    private static java.lang.String KS_PREFIX;
    private static java.lang.String PREF_NAME;

    // --- Instance Fields ---
    private final android.content.SharedPreferences legacyPrefs;
    private final android.content.SharedPreferences prefs;
    private final java.lang.String salt;

    static {
        v0 = "RealPing.SecurePreferences.v3";
        com.hihidev.dev.security.SecurePreferences.KEY_ALIAS = v0; // static java.lang.String
        v0 = "ks4:";
        com.hihidev.dev.security.SecurePreferences.KS_PREFIX = v0; // static java.lang.String
        v0 = "sec_cfg_v3";
        com.hihidev.dev.security.SecurePreferences.PREF_NAME = v0; // static java.lang.String
        return;
    }

    public void SecurePreferences(android.content.Context p0) {
        v5 = this;
        v6 = p0;
        v5 = /* new java.lang.Object(); */ java.lang.Object.<init>(v5);
        if (v6 == null) goto L_002a;
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v6);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v6);
        v0 = result;
        goto L_002c;
        v0 = v6;
        v1 = 0;
        v2 = 0;
        if (v0 == null) goto L_004e;
        v3 = "sec_cfg_v3";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v0, v3, v2);
        v3 = result;
        v1 = v3;
        goto L_004e;
        v3 = exception;
        goto L_0044;
        v5.prefs = v1; // android.content.SharedPreferences
        v3 = 0;
        if (v0 == null) goto L_006e;
        v4 = "sec_cfg_v2";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v0, v4, v2);
        v2 = result;
        v3 = v2;
        goto L_006e;
        v2 = exception;
        v5.legacyPrefs = v3; // android.content.SharedPreferences
        if (v0 == null) goto L_0082;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v0);
        v2 = result;
        goto L_0088;
        v2 = "hihidev_dev";
        v5.salt = v2; // java.lang.String
        return;
    }

    private java.lang.String decode(java.lang.String p0) {
        v0 = 1141;
        result = noxid.fox.sckit.VMPPBridge.i_L_L(v0, this, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    private java.lang.String encode(java.lang.String p0) {
        v0 = 1149;
        result = noxid.fox.sckit.VMPPBridge.i_L_L(v0, this, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    private javax.crypto.SecretKey getKeystoreKey() {
        v6 = this;
        v0 = "AndroidKeyStore";
        v1 = "RealPing.SecurePreferences.v3";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 0;
        v4 = 23;
        if (v2 >= v4) goto L_0020;
        return v3;
        // static: java.security.KeyStore.getInstance -> java.security.KeyStore
        result = java.security.KeyStore.getInstance(v0);
        v2 = result;
        java.security.KeyStore.load(v2, v3);
        // virtual: java.security.KeyStore.containsAlias -> boolean
        result = java.security.KeyStore.containsAlias(v2, v1);
        v4 = result;
        if (v4 == null) goto L_005a;
        // virtual: java.security.KeyStore.getEntry -> java.security.KeyStore$Entry
        result = java.security.KeyStore.getEntry(v2, v1, v3);
        v4 = result;
        v5 = (v4 instanceof java.security.KeyStore$SecretKeyEntry) ? 1 : 0;
        if (v5 == null) goto L_005a;
        v0 = v4;
        v0 = (java.security.KeyStore$SecretKeyEntry) v0;
        // virtual: java.security.KeyStore$SecretKeyEntry.getSecretKey -> javax.crypto.SecretKey
        result = java.security.KeyStore$SecretKeyEntry.getSecretKey(v0);
        v0 = result;
        return v0;
        v4 = "AES";
        // static: javax.crypto.KeyGenerator.getInstance -> javax.crypto.KeyGenerator
        result = javax.crypto.KeyGenerator.getInstance(v4, v0);
        v0 = result;
        v4 = new android.security.keystore.KeyGenParameterSpec$Builder();
        v5 = 3;
        v4 = /* new android.security.keystore.KeyGenParameterSpec$Builder(v1, v5); */ android.security.keystore.KeyGenParameterSpec$Builder.<init>(v4, v1, v5);
        v1 = "GCM";
        // filled-new-array java.lang.String[](v1)
        v1 = result;
        // virtual: android.security.keystore.KeyGenParameterSpec$Builder.setBlockModes -> android.security.keystore.KeyGenParameterSpec$Builder
        result = android.security.keystore.KeyGenParameterSpec$Builder.setBlockModes(v4, v1);
        v1 = result;
        v4 = "NoPadding";
        // filled-new-array java.lang.String[](v4)
        v4 = result;
        // virtual: android.security.keystore.KeyGenParameterSpec$Builder.setEncryptionPaddings -> android.security.keystore.KeyGenParameterSpec$Builder
        result = android.security.keystore.KeyGenParameterSpec$Builder.setEncryptionPaddings(v1, v4);
        v1 = result;
        v4 = 1;
        // virtual: android.security.keystore.KeyGenParameterSpec$Builder.setRandomizedEncryptionRequired -> android.security.keystore.KeyGenParameterSpec$Builder
        result = android.security.keystore.KeyGenParameterSpec$Builder.setRandomizedEncryptionRequired(v1, v4);
        v1 = result;
        // virtual: android.security.keystore.KeyGenParameterSpec$Builder.build -> android.security.keystore.KeyGenParameterSpec
        result = android.security.keystore.KeyGenParameterSpec$Builder.build(v1);
        v1 = result;
        javax.crypto.KeyGenerator.init(v0, v1);
        // virtual: javax.crypto.KeyGenerator.generateKey -> javax.crypto.SecretKey
        result = javax.crypto.KeyGenerator.generateKey(v0);
        v3 = result;
        return v3;
        v0 = exception;
        return v3;
    }

    private java.lang.String hashKey(java.lang.String p0) {
        v0 = 1158;
        result = noxid.fox.sckit.VMPPBridge.i_L_L(v0, this, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    private java.lang.String legacyDecode(java.lang.String p0) {
        v6 = this;
        v7 = p0;
        v0 = 2;
        // static: android.util.Base64.decode -> byte[]
        result = android.util.Base64.decode(v7, v0);
        v0 = result;
        v1 = v6.salt; // java.lang.String
        v2 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v1, v2);
        v1 = result;
        v2 = v1.length;
        if (v2 != null) goto L_002a;
        return v7;
        v2 = v0.length;
        v2 = new byte[v2];
        v3 = 0;
        v4 = v0.length;
        if (v3 >= v4) goto L_0056;
        v4 = v0[v0];
        v5 = v1.length;
        v5 = v3 % v5;
        v5 = v0[v1];
        v4 ^= v5;
        v4 = (byte) v4;
        v0[v2] = v4;
        v3 = v3 + 1;
        goto L_0032;
        v3 = new java.lang.String();
        v4 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        v3 = /* new java.lang.String(v2, v4); */ java.lang.String.<init>(v3, v2, v4);
        return v3;
        v0 = exception;
        return v7;
    }

    private java.lang.String legacyEncode(java.lang.String p0) {
        v6 = this;
        v7 = p0;
        v0 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v7, v0);
        v0 = result;
        v1 = v6.salt; // java.lang.String
        v2 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v1, v2);
        v1 = result;
        v2 = v1.length;
        if (v2 != null) goto L_002c;
        return v7;
        v2 = v0.length;
        v2 = new byte[v2];
        v3 = 0;
        v4 = v0.length;
        if (v3 >= v4) goto L_0058;
        v4 = v0[v0];
        v5 = v1.length;
        v5 = v3 % v5;
        v5 = v0[v1];
        v4 ^= v5;
        v4 = (byte) v4;
        v0[v2] = v4;
        v3 = v3 + 1;
        goto L_0034;
        v3 = 2;
        // static: android.util.Base64.encodeToString -> java.lang.String
        result = android.util.Base64.encodeToString(v2, v3);
        v3 = result;
        return v3;
        v0 = exception;
        return v7;
    }

    private java.lang.String legacyHashKey(java.lang.String p0) {
        v0 = 1160;
        result = noxid.fox.sckit.VMPPBridge.i_L_L(v0, this, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    public void method_46553() {
        v2 = this;
        v0 = v2.prefs; // android.content.SharedPreferences
        if (v0 != null) goto L_000e;
        return;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v0 = result;
        // interface: android.content.SharedPreferences$Editor.clear -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.clear(v0);
        v0 = result;
        android.content.SharedPreferences$Editor.apply(v0);
        goto L_002a;
        v0 = exception;
        v0 = v2.legacyPrefs; // android.content.SharedPreferences
        if (v0 == null) goto L_0056;
        v1 = v2.prefs; // android.content.SharedPreferences
        if (v0 == v1) goto L_0056;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v0 = result;
        // interface: android.content.SharedPreferences$Editor.clear -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.clear(v0);
        v0 = result;
        android.content.SharedPreferences$Editor.apply(v0);
        goto L_0056;
        v0 = exception;
        return;
    }

    public void method_46557() {
        v3 = this;
        v4 = v11;
        v5 = v0;
        v0 = 0;
        // virtual: com.hihidev.dev.security.SecurePreferences.getString -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.getString(v3, v4, v0);
        v0 = result;
        if (v0 != null) goto L_001c;
        return v5;
        // static: java.lang.Long.parseLong -> long
        result = java.lang.Long.parseLong(v0);
        v1 = result;
        return v1;
        v1 = exception;
        return v5;
    }

    public void method_46558() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.prefs; // android.content.SharedPreferences
        if (v0 == null) goto L_00e2;
        if (v6 != null) goto L_001c;
        goto L_00e2;
        // direct: com.hihidev.dev.security.SecurePreferences.hashKey -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.hashKey(v5, v6);
        v0 = result;
        v1 = v5.prefs; // android.content.SharedPreferences
        // interface: android.content.SharedPreferences.contains -> boolean
        result = android.content.SharedPreferences.contains(v1, v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_0046;
        v1 = v5.prefs; // android.content.SharedPreferences
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v1, v0, v2);
        v1 = result;
        goto L_0048;
        v1 = v2;
        if (v1 != null) goto L_0082;
        v3 = v5.legacyPrefs; // android.content.SharedPreferences
        if (v3 == null) goto L_0082;
        // direct: com.hihidev.dev.security.SecurePreferences.legacyHashKey -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.legacyHashKey(v5, v6);
        v4 = result;
        // interface: android.content.SharedPreferences.getString -> java.lang.String
        result = android.content.SharedPreferences.getString(v3, v4, v2);
        v2 = result;
        if (v2 == null) goto L_0082;
        // direct: com.hihidev.dev.security.SecurePreferences.legacyDecode -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.legacyDecode(v5, v2);
        v3 = result;
        if (v3 == null) goto L_0082;
        com.hihidev.dev.security.SecurePreferences.putString(v5, v6, v3);
        goto L_0080;
        v4 = exception;
        return v3;
        if (v1 != null) goto L_0088;
        return v7;
        // direct: com.hihidev.dev.security.SecurePreferences.decode -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.decode(v5, v1);
        v2 = result;
        if (v2 != null) goto L_0096;
        return v7;
        v3 = "ks4:";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v1, v3);
        v3 = result;
        if (v3 != null) goto L_00dc;
        // direct: com.hihidev.dev.security.SecurePreferences.getKeystoreKey -> javax.crypto.SecretKey
        result = com.hihidev.dev.security.SecurePreferences.getKeystoreKey(v5);
        v3 = result;
        if (v3 == null) goto L_00dc;
        v3 = v5.prefs; // android.content.SharedPreferences
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v3);
        v3 = result;
        // direct: com.hihidev.dev.security.SecurePreferences.encode -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.encode(v5, v2);
        v4 = result;
        // interface: android.content.SharedPreferences$Editor.putString -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putString(v3, v0, v4);
        v3 = result;
        android.content.SharedPreferences$Editor.apply(v3);
        goto L_00dc;
        v3 = exception;
        return v2;
        v0 = exception;
        return v7;
        return v7;
    }

    public void method_46563() {
        v1 = this;
        v2 = v9;
        v3 = v0;
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v3, v4);
        v0 = result;
        com.hihidev.dev.security.SecurePreferences.putString(v1, v2, v0);
        return;
    }

    public void method_46564() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.prefs; // android.content.SharedPreferences
        if (v0 == null) goto L_0072;
        if (v4 != null) goto L_001c;
        goto L_0072;
        // direct: com.hihidev.dev.security.SecurePreferences.hashKey -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.hashKey(v3, v4);
        v0 = result;
        if (v5 != null) goto L_0046;
        v1 = v3.prefs; // android.content.SharedPreferences
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v1);
        v1 = result;
        // interface: android.content.SharedPreferences$Editor.remove -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.remove(v1, v0);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        goto L_006e;
        v1 = v3.prefs; // android.content.SharedPreferences
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v1);
        v1 = result;
        // direct: com.hihidev.dev.security.SecurePreferences.encode -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.encode(v3, v5);
        v2 = result;
        // interface: android.content.SharedPreferences$Editor.putString -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putString(v1, v0, v2);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        goto L_006e;
        v0 = exception;
        return;
        return;
    }

    public void method_46565() {
        v2 = this;
        v3 = v8;
        v0 = v2.prefs; // android.content.SharedPreferences
        if (v0 == null) goto L_006a;
        if (v3 != null) goto L_0018;
        goto L_006a;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v0 = result;
        // direct: com.hihidev.dev.security.SecurePreferences.hashKey -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.hashKey(v2, v3);
        v1 = result;
        // interface: android.content.SharedPreferences$Editor.remove -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.remove(v0, v1);
        v0 = result;
        android.content.SharedPreferences$Editor.apply(v0);
        goto L_003c;
        v0 = exception;
        v0 = v2.legacyPrefs; // android.content.SharedPreferences
        if (v0 == null) goto L_0068;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v0 = result;
        // direct: com.hihidev.dev.security.SecurePreferences.legacyHashKey -> java.lang.String
        result = com.hihidev.dev.security.SecurePreferences.legacyHashKey(v2, v3);
        v1 = result;
        // interface: android.content.SharedPreferences$Editor.remove -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.remove(v0, v1);
        v0 = result;
        android.content.SharedPreferences$Editor.apply(v0);
        goto L_0068;
        v0 = exception;
        return;
        return;
    }

}
