package androidx.annotation;

// Decompiled from: Landroidx/annotation/VisibleForTesting;
public interface VisibleForTesting extends java.lang.annotation.Annotation {

    // --- Static Fields ---
    public static final int NONE;
    public static final int PACKAGE_PRIVATE;
    public static final int PRIVATE;
    public static final int PROTECTED;

    public abstract int otherwise();

}
