package androidx.core.hardware.fingerprint;

// Decompiled from: Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;
public final class FingerprintManagerCompat {


    // --- Instance Fields ---
    private final android.content.Context mContext;

    private void FingerprintManagerCompat(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mContext = v1; // android.content.Context
        return;
    }

    public static androidx.core.hardware.fingerprint.FingerprintManagerCompat from(android.content.Context p0) {
        v1 = p0;
        v0 = new androidx.core.hardware.fingerprint.FingerprintManagerCompat();
        v0 = /* new androidx.core.hardware.fingerprint.FingerprintManagerCompat(v1); */ androidx.core.hardware.fingerprint.FingerprintManagerCompat.<init>(v0, v1);
        return v0;
    }

    private static android.hardware.fingerprint.FingerprintManager getFingerprintManagerOrNull(android.content.Context p0) {
        v2 = p0;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v2);
        v0 = result;
        v1 = "android.hardware.fingerprint";
        // virtual: android.content.pm.PackageManager.hasSystemFeature -> boolean
        result = android.content.pm.PackageManager.hasSystemFeature(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = android.hardware.fingerprint.FingerprintManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.hardware.fingerprint.FingerprintManager) v0;
        return v0;
        v0 = 0;
        return v0;
    }

    static androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject unwrapCryptoObject(android.hardware.fingerprint.FingerprintManager$CryptoObject p0) {
        v2 = p0;
        v0 = 0;
        if (v2 != null) goto L_000c;
        return v0;
        // virtual: android.hardware.fingerprint.FingerprintManager$CryptoObject.getCipher -> javax.crypto.Cipher
        result = android.hardware.fingerprint.FingerprintManager$CryptoObject.getCipher(v2);
        v1 = result;
        if (v1 == null) goto L_002c;
        v0 = new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject();
        // virtual: android.hardware.fingerprint.FingerprintManager$CryptoObject.getCipher -> javax.crypto.Cipher
        result = android.hardware.fingerprint.FingerprintManager$CryptoObject.getCipher(v2);
        v1 = result;
        v0 = /* new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject(v1); */ androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.<init>(v0, v1);
        return v0;
        // virtual: android.hardware.fingerprint.FingerprintManager$CryptoObject.getSignature -> java.security.Signature
        result = android.hardware.fingerprint.FingerprintManager$CryptoObject.getSignature(v2);
        v1 = result;
        if (v1 == null) goto L_004c;
        v0 = new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject();
        // virtual: android.hardware.fingerprint.FingerprintManager$CryptoObject.getSignature -> java.security.Signature
        result = android.hardware.fingerprint.FingerprintManager$CryptoObject.getSignature(v2);
        v1 = result;
        v0 = /* new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject(v1); */ androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.<init>(v0, v1);
        return v0;
        // virtual: android.hardware.fingerprint.FingerprintManager$CryptoObject.getMac -> javax.crypto.Mac
        result = android.hardware.fingerprint.FingerprintManager$CryptoObject.getMac(v2);
        v1 = result;
        if (v1 == null) goto L_006c;
        v0 = new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject();
        // virtual: android.hardware.fingerprint.FingerprintManager$CryptoObject.getMac -> javax.crypto.Mac
        result = android.hardware.fingerprint.FingerprintManager$CryptoObject.getMac(v2);
        v1 = result;
        v0 = /* new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject(v1); */ androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.<init>(v0, v1);
        return v0;
        return v0;
    }

    private static android.hardware.fingerprint.FingerprintManager$AuthenticationCallback wrapCallback(androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback p0) {
        v1 = p0;
        v0 = new androidx.core.hardware.fingerprint.FingerprintManagerCompat$1();
        v0 = /* new androidx.core.hardware.fingerprint.FingerprintManagerCompat$1(v1); */ androidx.core.hardware.fingerprint.FingerprintManagerCompat$1.<init>(v0, v1);
        return v0;
    }

    private static android.hardware.fingerprint.FingerprintManager$CryptoObject wrapCryptoObject(androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject p0) {
        v2 = p0;
        v0 = 0;
        if (v2 != null) goto L_000c;
        return v0;
        // virtual: androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getCipher -> javax.crypto.Cipher
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getCipher(v2);
        v1 = result;
        if (v1 == null) goto L_002c;
        v0 = new android.hardware.fingerprint.FingerprintManager$CryptoObject();
        // virtual: androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getCipher -> javax.crypto.Cipher
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getCipher(v2);
        v1 = result;
        v0 = /* new android.hardware.fingerprint.FingerprintManager$CryptoObject(v1); */ android.hardware.fingerprint.FingerprintManager$CryptoObject.<init>(v0, v1);
        return v0;
        // virtual: androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getSignature -> java.security.Signature
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getSignature(v2);
        v1 = result;
        if (v1 == null) goto L_004c;
        v0 = new android.hardware.fingerprint.FingerprintManager$CryptoObject();
        // virtual: androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getSignature -> java.security.Signature
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getSignature(v2);
        v1 = result;
        v0 = /* new android.hardware.fingerprint.FingerprintManager$CryptoObject(v1); */ android.hardware.fingerprint.FingerprintManager$CryptoObject.<init>(v0, v1);
        return v0;
        // virtual: androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getMac -> javax.crypto.Mac
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getMac(v2);
        v1 = result;
        if (v1 == null) goto L_006c;
        v0 = new android.hardware.fingerprint.FingerprintManager$CryptoObject();
        // virtual: androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getMac -> javax.crypto.Mac
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject.getMac(v2);
        v1 = result;
        v0 = /* new android.hardware.fingerprint.FingerprintManager$CryptoObject(v1); */ android.hardware.fingerprint.FingerprintManager$CryptoObject.<init>(v0, v1);
        return v0;
        return v0;
    }

    public void applyToPath(android.graphics.Matrix p0, android.graphics.Path p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0068;
        v0 = v7.mContext; // android.content.Context
        // static: androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull -> android.hardware.fingerprint.FingerprintManager
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull(v0);
        v0 = result;
        if (v0 == null) goto L_0068;
        if (v10 == null) goto L_0046;
        // virtual: androidx.core.os.CancellationSignal.getCancellationSignalObject -> java.lang.Object
        result = androidx.core.os.CancellationSignal.getCancellationSignalObject(v10);
        v1 = result;
        v1 = (android.os.CancellationSignal) v0;
        goto L_0048;
        v1 = 0;
        v3 = v1;
        // static: androidx.core.hardware.fingerprint.FingerprintManagerCompat.wrapCryptoObject -> android.hardware.fingerprint.FingerprintManager$CryptoObject
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat.wrapCryptoObject(v8);
        v2 = result;
        // static: androidx.core.hardware.fingerprint.FingerprintManagerCompat.wrapCallback -> android.hardware.fingerprint.FingerprintManager$AuthenticationCallback
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat.wrapCallback(v11);
        v5 = result;
        v1 = v0;
        v4 = v9;
        v6 = v12;
        android.hardware.fingerprint.FingerprintManager.authenticate(v1, v2, v3, v4, v5, v6);
        return;
    }

    public void FingerprintManagerCompat() {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 23;
        if (v0 < v2) goto L_0032;
        v0 = v3.mContext; // android.content.Context
        // static: androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull -> android.hardware.fingerprint.FingerprintManager
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        // virtual: android.hardware.fingerprint.FingerprintManager.hasEnrolledFingerprints -> boolean
        result = android.hardware.fingerprint.FingerprintManager.hasEnrolledFingerprints(v0);
        v2 = result;
        if (v2 == null) goto L_0030;
        v1 = 1;
        return v1;
        return v1;
    }

    public void FingerprintManagerCompat(float p0, float p1) {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 23;
        if (v0 < v2) goto L_0032;
        v0 = v3.mContext; // android.content.Context
        // static: androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull -> android.hardware.fingerprint.FingerprintManager
        result = androidx.core.hardware.fingerprint.FingerprintManagerCompat.getFingerprintManagerOrNull(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        // virtual: android.hardware.fingerprint.FingerprintManager.isHardwareDetected -> boolean
        result = android.hardware.fingerprint.FingerprintManager.isHardwareDetected(v0);
        v2 = result;
        if (v2 == null) goto L_0030;
        v1 = 1;
        return v1;
        return v1;
    }

}
