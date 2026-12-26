package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/IconCompatParcelizer;
public class IconCompatParcelizer {


    public void IconCompatParcelizer() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.core.graphics.drawable.IconCompat read(androidx.versionedparcelable.VersionedParcel p0) {
        v3 = p0;
        v0 = new androidx.core.graphics.drawable.IconCompat();
        v0 = /* new androidx.core.graphics.drawable.IconCompat(); */ androidx.core.graphics.drawable.IconCompat.<init>(v0);
        v1 = v0.mType; // int
        v2 = 1;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3, v1, v2);
        v1 = result;
        v0.mType = v1; // int
        v1 = v0.mData; // byte[]
        v2 = 2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readByteArray -> byte[]
        result = androidx.versionedparcelable.VersionedParcel.readByteArray(v3, v1, v2);
        v1 = result;
        v0.mData = v1; // byte[]
        v1 = v0.mParcelable; // android.os.Parcelable
        v2 = 3;
        // virtual: androidx.versionedparcelable.VersionedParcel.readParcelable -> android.os.Parcelable
        result = androidx.versionedparcelable.VersionedParcel.readParcelable(v3, v1, v2);
        v1 = result;
        v0.mParcelable = v1; // android.os.Parcelable
        v1 = v0.mInt1; // int
        v2 = 4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3, v1, v2);
        v1 = result;
        v0.mInt1 = v1; // int
        v1 = v0.mInt2; // int
        v2 = 5;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3, v1, v2);
        v1 = result;
        v0.mInt2 = v1; // int
        v1 = v0.mTintList; // android.content.res.ColorStateList
        v2 = 6;
        // virtual: androidx.versionedparcelable.VersionedParcel.readParcelable -> android.os.Parcelable
        result = androidx.versionedparcelable.VersionedParcel.readParcelable(v3, v1, v2);
        v1 = result;
        v1 = (android.content.res.ColorStateList) v0;
        v0.mTintList = v1; // android.content.res.ColorStateList
        v1 = v0.mTintModeStr; // java.lang.String
        v2 = 7;
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v3, v1, v2);
        v1 = result;
        v0.mTintModeStr = v1; // java.lang.String
        androidx.core.graphics.drawable.IconCompat.onPostParceling(v0);
        return v0;
    }

    public static void write(androidx.core.graphics.drawable.IconCompat p0, androidx.versionedparcelable.VersionedParcel p1) {
        v2 = p0;
        v3 = p1;
        v0 = 1;
        androidx.versionedparcelable.VersionedParcel.setSerializationFlags(v3, v0, v0);
        // virtual: androidx.versionedparcelable.VersionedParcel.isStream -> boolean
        result = androidx.versionedparcelable.VersionedParcel.isStream(v3);
        v1 = result;
        androidx.core.graphics.drawable.IconCompat.onPreParceling(v2, v1);
        v1 = v2.mType; // int
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v1, v0);
        v0 = v2.mData; // byte[]
        v1 = 2;
        androidx.versionedparcelable.VersionedParcel.writeByteArray(v3, v0, v1);
        v0 = v2.mParcelable; // android.os.Parcelable
        v1 = 3;
        androidx.versionedparcelable.VersionedParcel.writeParcelable(v3, v0, v1);
        v0 = v2.mInt1; // int
        v1 = 4;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0, v1);
        v0 = v2.mInt2; // int
        v1 = 5;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0, v1);
        v0 = v2.mTintList; // android.content.res.ColorStateList
        v1 = 6;
        androidx.versionedparcelable.VersionedParcel.writeParcelable(v3, v0, v1);
        v0 = v2.mTintModeStr; // java.lang.String
        v1 = 7;
        androidx.versionedparcelable.VersionedParcel.writeString(v3, v0, v1);
        return;
    }

}
