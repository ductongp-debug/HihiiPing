package androidx.core.net;

// Decompiled from: Landroidx/core/net/ConnectivityManagerCompat;
public final class ConnectivityManagerCompat {

    // --- Static Fields ---
    public static final int RESTRICT_BACKGROUND_STATUS_DISABLED;
    public static final int RESTRICT_BACKGROUND_STATUS_ENABLED;
    public static final int RESTRICT_BACKGROUND_STATUS_WHITELISTED;

    private void ConnectivityManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.net.NetworkInfo getNetworkInfoFromBroadcast(android.net.ConnectivityManager p0, android.content.Intent p1) {
        v2 = p0;
        v3 = p1;
        v0 = "networkInfo";
        // virtual: android.content.Intent.getParcelableExtra -> android.os.Parcelable
        result = android.content.Intent.getParcelableExtra(v3, v0);
        v0 = result;
        v0 = (android.net.NetworkInfo) v0;
        if (v0 == null) goto L_0030;
        // virtual: android.net.NetworkInfo.getType -> int
        result = android.net.NetworkInfo.getType(v0);
        v1 = result;
        // virtual: android.net.ConnectivityManager.getNetworkInfo -> android.net.NetworkInfo
        result = android.net.ConnectivityManager.getNetworkInfo(v2, v1);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public static int getRestrictBackgroundStatus(android.net.ConnectivityManager p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001a;
        // virtual: android.net.ConnectivityManager.getRestrictBackgroundStatus -> int
        result = android.net.ConnectivityManager.getRestrictBackgroundStatus(v2);
        v0 = result;
        return v0;
        v0 = 3;
        return v0;
    }

    public static boolean isActiveNetworkMetered(android.net.ConnectivityManager p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        // virtual: android.net.ConnectivityManager.isActiveNetworkMetered -> boolean
        result = android.net.ConnectivityManager.isActiveNetworkMetered(v3);
        v0 = result;
        return v0;
        // virtual: android.net.ConnectivityManager.getActiveNetworkInfo -> android.net.NetworkInfo
        result = android.net.ConnectivityManager.getActiveNetworkInfo(v3);
        v0 = result;
        v1 = 1;
        if (v0 != null) goto L_002a;
        return v1;
        // virtual: android.net.NetworkInfo.getType -> int
        result = android.net.NetworkInfo.getType(v0);
        v2 = result;
        switch (v2) { /* packed/sparse-switch */ }
        return v1;
        v1 = 0;
        return v1;
        return v1;
        v0 = result;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v4;
    }

}
