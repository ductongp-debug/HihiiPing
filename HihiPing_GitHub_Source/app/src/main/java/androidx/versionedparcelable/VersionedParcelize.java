package androidx.versionedparcelable;

// Decompiled from: Landroidx/versionedparcelable/VersionedParcelize;
public interface VersionedParcelize extends java.lang.annotation.Annotation {


    public abstract boolean allowSerialization();

    public abstract int[] deprecatedIds();

    public abstract boolean ignoreParcelables();

    public abstract boolean isCustom();

    public abstract java.lang.String jetifyAs();

}
