package androidx.cursoradapter.widget;

// Decompiled from: Landroidx/cursoradapter/widget/CursorFilter;
 class CursorFilter extends android.widget.Filter {


    // --- Instance Fields ---
     androidx.cursoradapter.widget.CursorFilter$CursorFilterClient mClient;

     void CursorFilter(androidx.cursoradapter.widget.CursorFilter$CursorFilterClient p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new android.widget.Filter(); */ android.widget.Filter.<init>(v0);
        v0.mClient = v1; // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
        return;
    }

    public void method_24483() {
        v2 = this;
        v3 = v8;
        v0 = v2.mClient; // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
        v1 = v3;
        v1 = (android.database.Cursor) v0;
        // interface: androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.convertToString -> java.lang.CharSequence
        result = androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.convertToString(v0, v1);
        v0 = result;
        return v0;
    }

    protected void method_24484() {
        v3 = this;
        v4 = v9;
        v0 = v3.mClient; // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
        // interface: androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.runQueryOnBackgroundThread -> android.database.Cursor
        result = androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.runQueryOnBackgroundThread(v0, v4);
        v0 = result;
        v1 = new android.widget.Filter$FilterResults();
        v1 = /* new android.widget.Filter$FilterResults(); */ android.widget.Filter$FilterResults.<init>(v1);
        if (v0 == null) goto L_0034;
        // interface: android.database.Cursor.getCount -> int
        result = android.database.Cursor.getCount(v0);
        v2 = result;
        v1.count = v2; // int
        v1.values = v0; // java.lang.Object
        goto L_0040;
        v2 = 0;
        v1.count = v2; // int
        v2 = 0;
        v1.values = v2; // java.lang.Object
        return v1;
    }

    protected void method_24485() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mClient; // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
        // interface: androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.getCursor -> android.database.Cursor
        result = androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.getCursor(v0);
        v0 = result;
        v1 = v5.values; // java.lang.Object
        if (v1 == null) goto L_003a;
        v1 = v5.values; // java.lang.Object
        if (v1 == v0) goto L_003a;
        v1 = v3.mClient; // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
        v2 = v5.values; // java.lang.Object
        v2 = (android.database.Cursor) v0;
        androidx.cursoradapter.widget.CursorFilter$CursorFilterClient.changeCursor(v1, v2);
        return;
    }

}
