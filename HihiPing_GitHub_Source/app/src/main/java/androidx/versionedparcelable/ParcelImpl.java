package androidx.versionedparcelable;

// Decompiled from: Landroidx/versionedparcelable/ParcelImpl;
public class ParcelImpl implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
    private final androidx.versionedparcelable.VersionedParcelable mParcel;

    static {
        v0 = new androidx.versionedparcelable.ParcelImpl$1();
        v0 = /* new androidx.versionedparcelable.ParcelImpl$1(); */ androidx.versionedparcelable.ParcelImpl$1.<init>(v0);
        androidx.versionedparcelable.ParcelImpl.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    protected void ParcelImpl(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.versionedparcelable.VersionedParcelParcel();
        v0 = /* new androidx.versionedparcelable.VersionedParcelParcel(v2); */ androidx.versionedparcelable.VersionedParcelParcel.<init>(v0, v2);
        // virtual: androidx.versionedparcelable.VersionedParcelParcel.readVersionedParcelable -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.VersionedParcelParcel.readVersionedParcelable(v0);
        v0 = result;
        v1.mParcel = v0; // androidx.versionedparcelable.VersionedParcelable
        return;
    }

    public void ParcelImpl(androidx.versionedparcelable.VersionedParcelable p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mParcel = v1; // androidx.versionedparcelable.VersionedParcelable
        return;
    }

    public void method_35893() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_35894() {
        v1 = this;
        v0 = v1.mParcel; // androidx.versionedparcelable.VersionedParcelable
        return v0;
    }

    public void method_35895() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new androidx.versionedparcelable.VersionedParcelParcel();
        v0 = /* new androidx.versionedparcelable.VersionedParcelParcel(v3); */ androidx.versionedparcelable.VersionedParcelParcel.<init>(v0, v3);
        v1 = v2.mParcel; // androidx.versionedparcelable.VersionedParcelable
        androidx.versionedparcelable.VersionedParcelParcel.writeVersionedParcelable(v0, v1);
        return;
    }

}
