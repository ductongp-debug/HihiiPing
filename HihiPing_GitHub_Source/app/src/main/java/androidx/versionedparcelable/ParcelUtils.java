package androidx.versionedparcelable;

// Decompiled from: Landroidx/versionedparcelable/ParcelUtils;
public class ParcelUtils {


    private void ParcelUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.versionedparcelable.VersionedParcelable fromInputStream(java.io.InputStream p0) {
        v2 = p0;
        v0 = new androidx.versionedparcelable.VersionedParcelStream();
        v1 = 0;
        v0 = /* new androidx.versionedparcelable.VersionedParcelStream(v2, v1); */ androidx.versionedparcelable.VersionedParcelStream.<init>(v0, v2, v1);
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readVersionedParcelable -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.VersionedParcelStream.readVersionedParcelable(v0);
        v1 = result;
        return v1;
    }

    public static androidx.versionedparcelable.VersionedParcelable fromParcelable(android.os.Parcelable p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.versionedparcelable.ParcelImpl) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.versionedparcelable.ParcelImpl) v0;
        // virtual: androidx.versionedparcelable.ParcelImpl.getVersionedParcel -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.ParcelImpl.getVersionedParcel(v0);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Invalid parcel";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static void toOutputStream(androidx.versionedparcelable.VersionedParcelable p0, java.io.OutputStream p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.versionedparcelable.VersionedParcelStream();
        v1 = 0;
        v0 = /* new androidx.versionedparcelable.VersionedParcelStream(v1, v3); */ androidx.versionedparcelable.VersionedParcelStream.<init>(v0, v1, v3);
        androidx.versionedparcelable.VersionedParcelStream.writeVersionedParcelable(v0, v2);
        androidx.versionedparcelable.VersionedParcelStream.closeField(v0);
        return;
    }

    public static android.os.Parcelable toParcelable(androidx.versionedparcelable.VersionedParcelable p0) {
        v1 = p0;
        v0 = new androidx.versionedparcelable.ParcelImpl();
        v0 = /* new androidx.versionedparcelable.ParcelImpl(v1); */ androidx.versionedparcelable.ParcelImpl.<init>(v0, v1);
        return v0;
    }

}
