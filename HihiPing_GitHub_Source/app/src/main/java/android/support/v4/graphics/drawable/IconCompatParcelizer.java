package android.support.v4.graphics.drawable;

// Decompiled from: Landroid/support/v4/graphics/drawable/IconCompatParcelizer;
public final class IconCompatParcelizer extends androidx.core.graphics.drawable.IconCompatParcelizer {


    public void IconCompatParcelizer() {
        v0 = this;
        v0 = /* new androidx.core.graphics.drawable.IconCompatParcelizer(); */ androidx.core.graphics.drawable.IconCompatParcelizer.<init>(v0);
        return;
    }

    public static androidx.core.graphics.drawable.IconCompat read(androidx.versionedparcelable.VersionedParcel p0) {
        v1 = p0;
        // static: androidx.core.graphics.drawable.IconCompatParcelizer.read -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompatParcelizer.read(v1);
        v0 = result;
        return v0;
    }

    public static void write(androidx.core.graphics.drawable.IconCompat p0, androidx.versionedparcelable.VersionedParcel p1) {
        v0 = p0;
        v1 = p1;
        androidx.core.graphics.drawable.IconCompatParcelizer.write(v0, v1);
        return;
    }

}
