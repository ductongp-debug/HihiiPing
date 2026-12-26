package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/AutoSizeableTextView;
public interface AutoSizeableTextView {

    // --- Static Fields ---
    public static final boolean PLATFORM_SUPPORTS_AUTOSIZE;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        androidx.core.widget.AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE = v0; // static boolean
        return;
    }

    public abstract boolean isEmpty();

    public abstract void set(int p0, int p1, boolean p2);

    public abstract void set(int p0, boolean p1);

    public abstract int get(int p0);

    public abstract java.util.Calendar getInstance();

    public abstract boolean add(java.lang.Object p0);

    public abstract boolean contains(java.lang.Object p0);

    public abstract boolean isEmpty();

}
