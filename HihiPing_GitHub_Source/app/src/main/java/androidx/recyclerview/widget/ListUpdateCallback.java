package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ListUpdateCallback;
public interface ListUpdateCallback {


    public abstract void onChanged(int p0, int p1, java.lang.Object p2);

    public abstract void onInserted(int p0, int p1);

    public abstract void onMoved(int p0, int p1);

    public abstract void onRemoved(int p0, int p1);

}
