package androidx.cursoradapter.widget;

// Decompiled from: Landroidx/cursoradapter/widget/ResourceCursorAdapter;
public abstract class ResourceCursorAdapter extends androidx.cursoradapter.widget.CursorAdapter {


    // --- Instance Fields ---
    private int mDropDownLayout;
    private android.view.LayoutInflater mInflater;
    private int mLayout;

    public void ResourceCursorAdapter(android.content.Context p0, int p1, android.database.Cursor p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new androidx.cursoradapter.widget.CursorAdapter(v2, v4); */ androidx.cursoradapter.widget.CursorAdapter.<init>(v1, v2, v4);
        v1.mDropDownLayout = v3; // int
        v1.mLayout = v3; // int
        v0 = "layout_inflater";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.view.LayoutInflater) v0;
        v1.mInflater = v0; // android.view.LayoutInflater
        return;
    }

    public void ResourceCursorAdapter(android.content.Context p0, int p1, android.database.Cursor p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new androidx.cursoradapter.widget.CursorAdapter(v2, v4, v5); */ androidx.cursoradapter.widget.CursorAdapter.<init>(v1, v2, v4, v5);
        v1.mDropDownLayout = v3; // int
        v1.mLayout = v3; // int
        v0 = "layout_inflater";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.view.LayoutInflater) v0;
        v1.mInflater = v0; // android.view.LayoutInflater
        return;
    }

    public void ResourceCursorAdapter(android.content.Context p0, int p1, android.database.Cursor p2, boolean p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new androidx.cursoradapter.widget.CursorAdapter(v2, v4, v5); */ androidx.cursoradapter.widget.CursorAdapter.<init>(v1, v2, v4, v5);
        v1.mDropDownLayout = v3; // int
        v1.mLayout = v3; // int
        v0 = "layout_inflater";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.view.LayoutInflater) v0;
        v1.mInflater = v0; // android.view.LayoutInflater
        return;
    }

    public void method_24499() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mInflater; // android.view.LayoutInflater
        v1 = v3.mDropDownLayout; // int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v6, v2);
        v0 = result;
        return v0;
    }

    public void method_24500() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mInflater; // android.view.LayoutInflater
        v1 = v3.mLayout; // int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v6, v2);
        v0 = result;
        return v0;
    }

    public void method_24503() {
        v0 = this;
        v1 = v6;
        v0.mDropDownLayout = v1; // int
        return;
    }

    public void method_24504() {
        v0 = this;
        v1 = v6;
        v0.mLayout = v1; // int
        return;
    }

}
