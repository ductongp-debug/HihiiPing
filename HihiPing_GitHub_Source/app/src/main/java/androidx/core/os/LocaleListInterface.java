package androidx.core.os;

// Decompiled from: Landroidx/core/os/LocaleListInterface;
 interface LocaleListInterface {


    public abstract boolean equals(java.lang.Object p0);

    public abstract java.util.Locale get(int p0);

    public abstract java.util.Locale getFirstMatch(java.lang.String[] p0);

    public abstract java.lang.Object getLocaleList();

    public abstract int hashCode();

    public abstract int indexOf(java.util.Locale p0);

    public abstract boolean isEmpty();

    public abstract void setLocaleList(java.util.Locale[] p0);

    public abstract int size();

    public abstract java.lang.String toLanguageTags();

    public abstract java.lang.String toString();

}
