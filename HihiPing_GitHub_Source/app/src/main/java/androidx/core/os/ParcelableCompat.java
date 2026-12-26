package androidx.core.os;

// Decompiled from: Landroidx/core/os/ParcelableCompat;
public final class ParcelableCompat {


    private void ParcelableCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.os.Parcelable$Creator newCreator(androidx.core.os.ParcelableCompatCreatorCallbacks p0) {
        v1 = p0;
        v0 = new androidx.core.os.ParcelableCompat$ParcelableCompatCreatorHoneycombMR2();
        v0 = /* new androidx.core.os.ParcelableCompat$ParcelableCompatCreatorHoneycombMR2(v1); */ androidx.core.os.ParcelableCompat$ParcelableCompatCreatorHoneycombMR2.<init>(v0, v1);
        return v0;
    }

}
