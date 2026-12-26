package androidx.cursoradapter.widget;

// Decompiled from: Landroidx/cursoradapter/widget/SimpleCursorAdapter;
public class SimpleCursorAdapter extends androidx.cursoradapter.widget.ResourceCursorAdapter {


    // --- Instance Fields ---
    private androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter mCursorToStringConverter;
    protected int[] mFrom;
     java.lang.String[] mOriginalFrom;
    private int mStringConversionColumn;
    protected int[] mTo;
    private androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder mViewBinder;

    public void SimpleCursorAdapter(android.content.Context p0, int p1, android.database.Cursor p2, java.lang.String[] p3, int[] p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v1 = /* new androidx.cursoradapter.widget.ResourceCursorAdapter(v2, v3, v4); */ androidx.cursoradapter.widget.ResourceCursorAdapter.<init>(v1, v2, v3, v4);
        v0 = -1;
        v1.mStringConversionColumn = v0; // int
        v1.mTo = v6; // int[]
        v1.mOriginalFrom = v5; // java.lang.String[]
        androidx.cursoradapter.widget.SimpleCursorAdapter.findColumns(v1, v4, v5);
        return;
    }

    public void SimpleCursorAdapter(android.content.Context p0, int p1, android.database.Cursor p2, java.lang.String[] p3, int[] p4, int p5) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v1 = /* new androidx.cursoradapter.widget.ResourceCursorAdapter(v2, v3, v4, v7); */ androidx.cursoradapter.widget.ResourceCursorAdapter.<init>(v1, v2, v3, v4, v7);
        v0 = -1;
        v1.mStringConversionColumn = v0; // int
        v1.mTo = v6; // int[]
        v1.mOriginalFrom = v5; // java.lang.String[]
        androidx.cursoradapter.widget.SimpleCursorAdapter.findColumns(v1, v4, v5);
        return;
    }

    private void findColumns(android.database.Cursor p0, java.lang.String[] p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        if (v5 == null) goto L_004a;
        v0 = v6.length;
        v1 = v4.mFrom; // int[]
        if (v1 == null) goto L_0020;
        v1 = v1.length;
        if (v1 == v0) goto L_0028;
        v1 = new int[v0];
        v4.mFrom = v1; // int[]
        v1 = 0;
        if (v1 >= v0) goto L_0048;
        v2 = v4.mFrom; // int[]
        v3 = v0[v6];
        // interface: android.database.Cursor.getColumnIndexOrThrow -> int
        result = android.database.Cursor.getColumnIndexOrThrow(v5, v3);
        v3 = result;
        v0[v2] = v3;
        v1 = v1 + 1;
        goto L_002a;
        goto L_0050;
        v0 = 0;
        v4.mFrom = v0; // int[]
        return;
    }

    public void method_24529() {
        v11 = this;
        v12 = v19;
        v13 = v20;
        v14 = v21;
        v0 = v11.mViewBinder; // androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder
        v1 = v11.mTo; // int[]
        v1 = v1.length;
        v2 = v11.mFrom; // int[]
        v3 = v11.mTo; // int[]
        v4 = 0;
        if (v4 >= v1) goto L_00e0;
        v5 = v0[v3];
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v12, v5);
        v5 = result;
        if (v5 == null) goto L_00da;
        v6 = 0;
        if (v0 == null) goto L_004a;
        v7 = v0[v2];
        // interface: androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder.setViewValue -> boolean
        result = androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder.setViewValue(v0, v5, v14, v7);
        v6 = result;
        if (v6 != null) goto L_00da;
        v7 = v0[v2];
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v14, v7);
        v7 = result;
        if (v7 != null) goto L_0062;
        v7 = "";
        v8 = (v5 instanceof android.widget.TextView) ? 1 : 0;
        if (v8 == null) goto L_0078;
        v8 = v5;
        v8 = (android.widget.TextView) v0;
        androidx.cursoradapter.widget.SimpleCursorAdapter.setViewText(v11, v8, v7);
        goto L_00da;
        v8 = (v5 instanceof android.widget.ImageView) ? 1 : 0;
        if (v8 == null) goto L_008e;
        v8 = v5;
        v8 = (android.widget.ImageView) v0;
        androidx.cursoradapter.widget.SimpleCursorAdapter.setViewImage(v11, v8, v7);
        goto L_00da;
        v8 = new java.lang.IllegalStateException();
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v5);
        v10 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v10);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v10 = " is not a ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v10 = " view that can be bounds by this SimpleCursorAdapter";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v8 = /* new java.lang.IllegalStateException(v9); */ java.lang.IllegalStateException.<init>(v8, v9);
        throw v8;
        v4 = v4 + 1;
        goto L_0024;
        return;
    }

    public void method_24530() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v0.mOriginalFrom = v2; // java.lang.String[]
        v0.mTo = v3; // int[]
        androidx.cursoradapter.widget.SimpleCursorAdapter.findColumns(v0, v1, v2);
        androidx.cursoradapter.widget.ResourceCursorAdapter.changeCursor(v0, v1);
        return;
    }

    public void method_24531() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCursorToStringConverter; // androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter
        if (v0 == null) goto L_001a;
        // interface: androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter.convertToString -> java.lang.CharSequence
        result = androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter.convertToString(v0, v3);
        v0 = result;
        return v0;
        v0 = v2.mStringConversionColumn; // int
        v1 = -1;
        if (v0 <= v1) goto L_002e;
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v3, v0);
        v0 = result;
        return v0;
        // super: androidx.cursoradapter.widget.ResourceCursorAdapter.convertToString -> java.lang.CharSequence
        result = androidx.cursoradapter.widget.ResourceCursorAdapter.convertToString(v2, v3);
        v0 = result;
        return v0;
    }

    public void method_24533() {
        v1 = this;
        v0 = v1.mCursorToStringConverter; // androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter
        return v0;
    }

    public void method_24534() {
        v1 = this;
        v0 = v1.mStringConversionColumn; // int
        return v0;
    }

    public void method_24535() {
        v1 = this;
        v0 = v1.mViewBinder; // androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder
        return v0;
    }

    public void method_24536() {
        v0 = this;
        v1 = v6;
        v0.mCursorToStringConverter = v1; // androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter
        return;
    }

    public void method_24537() {
        v0 = this;
        v1 = v6;
        v0.mStringConversionColumn = v1; // int
        return;
    }

    public void method_24538() {
        v0 = this;
        v1 = v6;
        v0.mViewBinder = v1; // androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder
        return;
    }

    public void method_24539() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v4);
        v0 = result;
        android.widget.ImageView.setImageResource(v3, v0);
        goto L_002c;
        v0 = exception;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v4);
        v1 = result;
        android.widget.ImageView.setImageURI(v3, v1);
        return;
    }

    public void method_24540() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        android.widget.TextView.setText(v1, v2);
        return;
    }

    public void method_24541() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOriginalFrom; // java.lang.String[]
        androidx.cursoradapter.widget.SimpleCursorAdapter.findColumns(v1, v2, v0);
        // super: androidx.cursoradapter.widget.ResourceCursorAdapter.swapCursor -> android.database.Cursor
        result = androidx.cursoradapter.widget.ResourceCursorAdapter.swapCursor(v1, v2);
        v0 = result;
        return v0;
    }

}
