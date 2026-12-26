package androidx.annotation;

// Decompiled from: Landroidx/annotation/RequiresPermission;
public interface RequiresPermission extends java.lang.annotation.Annotation {


    public abstract java.lang.String[] allOf();

    public abstract java.lang.String[] anyOf();

    public abstract boolean conditional();

    public abstract java.lang.String value();

}
