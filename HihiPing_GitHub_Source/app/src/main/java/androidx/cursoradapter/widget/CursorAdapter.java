package androidx.cursoradapter.widget;

// Decompiled from: Landroidx/cursoradapter/widget/CursorAdapter;
public abstract class CursorAdapter extends android.widget.BaseAdapter implements android.widget.Filterable, androidx.cursoradapter.widget.CursorFilter$CursorFilterClient {

    // --- Static Fields ---
    public static final int FLAG_AUTO_REQUERY;
    public static final int FLAG_REGISTER_CONTENT_OBSERVER;

    // --- Instance Fields ---
    protected boolean mAutoRequery;
    protected androidx.cursoradapter.widget.CursorAdapter$ChangeObserver mChangeObserver;
    protected android.content.Context mContext;
    protected android.database.Cursor mCursor;
    protected androidx.cursoradapter.widget.CursorFilter mCursorFilter;
    protected android.database.DataSetObserver mDataSetObserver;
    protected boolean mDataValid;
    protected android.widget.FilterQueryProvider mFilterQueryProvider;
    protected int mRowIDColumn;

    public void CursorAdapter(android.content.Context p0, android.database.Cursor p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new android.widget.BaseAdapter(); */ android.widget.BaseAdapter.<init>(v1);
        v0 = 1;
        androidx.cursoradapter.widget.CursorAdapter.init(v1, v2, v3, v0);
        return;
    }

    public void CursorAdapter(android.content.Context p0, android.database.Cursor p1, int p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new android.widget.BaseAdapter(); */ android.widget.BaseAdapter.<init>(v0);
        androidx.cursoradapter.widget.CursorAdapter.init(v0, v1, v2, v3);
        return;
    }

    public void CursorAdapter(android.content.Context p0, android.database.Cursor p1, boolean p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.widget.BaseAdapter(); */ android.widget.BaseAdapter.<init>(v1);
        if (v4 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 2;
        androidx.cursoradapter.widget.CursorAdapter.init(v1, v2, v3, v0);
        return;
    }

    public abstract void method_24429();

    public void method_24430() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.cursoradapter.widget.CursorAdapter.swapCursor -> android.database.Cursor
        result = androidx.cursoradapter.widget.CursorAdapter.swapCursor(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001a;
        android.database.Cursor.close(v0);
        return;
    }

    public void method_24431() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_0012;
        v0 = "";
        goto L_001a;
        // virtual: java.lang.Object.toString -> java.lang.String
        result = java.lang.Object.toString(v2);
        v0 = result;
        return v0;
    }

    public void method_24432() {
        v1 = this;
        v0 = v1.mDataValid; // boolean
        if (v0 == null) goto L_001e;
        v0 = v1.mCursor; // android.database.Cursor
        if (v0 == null) goto L_001e;
        // interface: android.database.Cursor.getCount -> int
        result = android.database.Cursor.getCount(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_24433() {
        v1 = this;
        v0 = v1.mCursor; // android.database.Cursor
        return v0;
    }

    public void method_24434() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mDataValid; // boolean
        if (v0 == null) goto L_004a;
        v0 = v3.mCursor; // android.database.Cursor
        // interface: android.database.Cursor.moveToPosition -> boolean
        result = android.database.Cursor.moveToPosition(v0, v4);
        if (v5 != null) goto L_0038;
        v0 = v3.mContext; // android.content.Context
        v1 = v3.mCursor; // android.database.Cursor
        // virtual: androidx.cursoradapter.widget.CursorAdapter.newDropDownView -> android.view.View
        result = androidx.cursoradapter.widget.CursorAdapter.newDropDownView(v3, v0, v1, v6);
        v0 = result;
        goto L_003a;
        v0 = v5;
        v1 = v3.mContext; // android.content.Context
        v2 = v3.mCursor; // android.database.Cursor
        androidx.cursoradapter.widget.CursorAdapter.bindView(v3, v0, v1, v2);
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_24435() {
        v1 = this;
        v0 = v1.mCursorFilter; // androidx.cursoradapter.widget.CursorFilter
        if (v0 != null) goto L_001a;
        v0 = new androidx.cursoradapter.widget.CursorFilter();
        v0 = /* new androidx.cursoradapter.widget.CursorFilter(v1); */ androidx.cursoradapter.widget.CursorFilter.<init>(v0, v1);
        v1.mCursorFilter = v0; // androidx.cursoradapter.widget.CursorFilter
        v0 = v1.mCursorFilter; // androidx.cursoradapter.widget.CursorFilter
        return v0;
    }

    public void method_24436() {
        v1 = this;
        v0 = v1.mFilterQueryProvider; // android.widget.FilterQueryProvider
        return v0;
    }

    public void method_24437() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDataValid; // boolean
        if (v0 == null) goto L_0024;
        v0 = v1.mCursor; // android.database.Cursor
        if (v0 == null) goto L_0024;
        // interface: android.database.Cursor.moveToPosition -> boolean
        result = android.database.Cursor.moveToPosition(v0, v2);
        v0 = v1.mCursor; // android.database.Cursor
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_24438() {
        v3 = this;
        v4 = v9;
        v0 = v3.mDataValid; // boolean
        v1 = 0L;
        if (v0 == null) goto L_003c;
        v0 = v3.mCursor; // android.database.Cursor
        if (v0 == null) goto L_003c;
        // interface: android.database.Cursor.moveToPosition -> boolean
        result = android.database.Cursor.moveToPosition(v0, v4);
        v0 = result;
        if (v0 == null) goto L_003a;
        v0 = v3.mCursor; // android.database.Cursor
        v1 = v3.mRowIDColumn; // int
        // interface: android.database.Cursor.getLong -> long
        result = android.database.Cursor.getLong(v0, v1);
        v0 = result;
        return v0;
        return v1;
        return v1;
    }

    public void method_24439() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mDataValid; // boolean
        if (v0 == null) goto L_0080;
        v0 = v3.mCursor; // android.database.Cursor
        // interface: android.database.Cursor.moveToPosition -> boolean
        result = android.database.Cursor.moveToPosition(v0, v4);
        v0 = result;
        if (v0 == null) goto L_0050;
        if (v5 != null) goto L_003e;
        v0 = v3.mContext; // android.content.Context
        v1 = v3.mCursor; // android.database.Cursor
        // virtual: androidx.cursoradapter.widget.CursorAdapter.newView -> android.view.View
        result = androidx.cursoradapter.widget.CursorAdapter.newView(v3, v0, v1, v6);
        v0 = result;
        goto L_0040;
        v0 = v5;
        v1 = v3.mContext; // android.content.Context
        v2 = v3.mCursor; // android.database.Cursor
        androidx.cursoradapter.widget.CursorAdapter.bindView(v3, v0, v1, v2);
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "couldn't move cursor to position ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "this should only be called when the cursor is valid";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_24440() {
        v1 = this;
        v0 = 1;
        return v0;
    }

     void method_24441() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v6 & 1;
        v1 = 0;
        v2 = 1;
        if (v0 != v2) goto L_0026;
        v6 = v6 | 2;
        v3.mAutoRequery = v2; // boolean
        goto L_002a;
        v3.mAutoRequery = v1; // boolean
        if (v5 == null) goto L_0030;
        v1 = 1;
        v0 = v1;
        v3.mCursor = v5; // android.database.Cursor
        v3.mDataValid = v0; // boolean
        v3.mContext = v4; // android.content.Context
        if (v0 == null) goto L_0052;
        v1 = "_id";
        // interface: android.database.Cursor.getColumnIndexOrThrow -> int
        result = android.database.Cursor.getColumnIndexOrThrow(v5, v1);
        v1 = result;
        goto L_0054;
        v1 = -1;
        v3.mRowIDColumn = v1; // int
        v1 = v6 & 2;
        v2 = 2;
        if (v1 != v2) goto L_0080;
        v1 = new androidx.cursoradapter.widget.CursorAdapter$ChangeObserver();
        v1 = /* new androidx.cursoradapter.widget.CursorAdapter$ChangeObserver(v3); */ androidx.cursoradapter.widget.CursorAdapter$ChangeObserver.<init>(v1, v3);
        v3.mChangeObserver = v1; // androidx.cursoradapter.widget.CursorAdapter$ChangeObserver
        v1 = new androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver();
        v1 = /* new androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver(v3); */ androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver.<init>(v1, v3);
        v3.mDataSetObserver = v1; // android.database.DataSetObserver
        goto L_008a;
        v1 = 0;
        v3.mChangeObserver = v1; // androidx.cursoradapter.widget.CursorAdapter$ChangeObserver
        v3.mDataSetObserver = v1; // android.database.DataSetObserver
        if (v0 == null) goto L_00aa;
        v1 = v3.mChangeObserver; // androidx.cursoradapter.widget.CursorAdapter$ChangeObserver
        if (v1 == null) goto L_009c;
        android.database.Cursor.registerContentObserver(v5, v1);
        v1 = v3.mDataSetObserver; // android.database.DataSetObserver
        if (v1 == null) goto L_00aa;
        android.database.Cursor.registerDataSetObserver(v5, v1);
        return;
    }

    protected void method_24442() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        if (v4 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 2;
        androidx.cursoradapter.widget.CursorAdapter.init(v1, v2, v3, v0);
        return;
    }

    public void method_24443() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.cursoradapter.widget.CursorAdapter.newView -> android.view.View
        result = androidx.cursoradapter.widget.CursorAdapter.newView(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public abstract void method_24444();

    protected void method_24447() {
        v1 = this;
        v0 = v1.mAutoRequery; // boolean
        if (v0 == null) goto L_0030;
        v0 = v1.mCursor; // android.database.Cursor
        if (v0 == null) goto L_0030;
        // interface: android.database.Cursor.isClosed -> boolean
        result = android.database.Cursor.isClosed(v0);
        v0 = result;
        if (v0 != null) goto L_0030;
        v0 = v1.mCursor; // android.database.Cursor
        // interface: android.database.Cursor.requery -> boolean
        result = android.database.Cursor.requery(v0);
        v0 = result;
        v1.mDataValid = v0; // boolean
        return;
    }

    public void method_24448() {
        v1 = this;
        v2 = v7;
        v0 = v1.mFilterQueryProvider; // android.widget.FilterQueryProvider
        if (v0 == null) goto L_001a;
        // interface: android.widget.FilterQueryProvider.runQuery -> android.database.Cursor
        result = android.widget.FilterQueryProvider.runQuery(v0, v2);
        v0 = result;
        return v0;
        v0 = v1.mCursor; // android.database.Cursor
        return v0;
    }

    public void method_24449() {
        v0 = this;
        v1 = v6;
        v0.mFilterQueryProvider = v1; // android.widget.FilterQueryProvider
        return;
    }

    public void method_24450() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCursor; // android.database.Cursor
        if (v3 != v0) goto L_0014;
        v0 = 0;
        return v0;
        v0 = v2.mCursor; // android.database.Cursor
        if (v0 == null) goto L_0038;
        v1 = v2.mChangeObserver; // androidx.cursoradapter.widget.CursorAdapter$ChangeObserver
        if (v1 == null) goto L_002a;
        android.database.Cursor.unregisterContentObserver(v0, v1);
        v1 = v2.mDataSetObserver; // android.database.DataSetObserver
        if (v1 == null) goto L_0038;
        android.database.Cursor.unregisterDataSetObserver(v0, v1);
        v2.mCursor = v3; // android.database.Cursor
        if (v3 == null) goto L_007c;
        v1 = v2.mChangeObserver; // androidx.cursoradapter.widget.CursorAdapter$ChangeObserver
        if (v1 == null) goto L_004e;
        android.database.Cursor.registerContentObserver(v3, v1);
        v1 = v2.mDataSetObserver; // android.database.DataSetObserver
        if (v1 == null) goto L_005c;
        android.database.Cursor.registerDataSetObserver(v3, v1);
        v1 = "_id";
        // interface: android.database.Cursor.getColumnIndexOrThrow -> int
        result = android.database.Cursor.getColumnIndexOrThrow(v3, v1);
        v1 = result;
        v2.mRowIDColumn = v1; // int
        v1 = 1;
        v2.mDataValid = v1; // boolean
        androidx.cursoradapter.widget.CursorAdapter.notifyDataSetChanged(v2);
        goto L_008e;
        v1 = -1;
        v2.mRowIDColumn = v1; // int
        v1 = 0;
        v2.mDataValid = v1; // boolean
        androidx.cursoradapter.widget.CursorAdapter.notifyDataSetInvalidated(v2);
        return v0;
    }

}

// --- Inner/Anonymous class: CursorAdapter$ChangeObserver ---
// Decompiled from: Landroidx/cursoradapter/widget/CursorAdapter$ChangeObserver;
 class CursorAdapter$ChangeObserver extends android.database.ContentObserver {


    // --- Instance Fields ---
    final androidx.cursoradapter.widget.CursorAdapter this$0;

     void ChangeObserver(androidx.cursoradapter.widget.CursorAdapter p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.cursoradapter.widget.CursorAdapter
        v1 = new android.os.Handler();
        v1 = /* new android.os.Handler(); */ android.os.Handler.<init>(v1);
        v0 = /* new android.database.ContentObserver(v1); */ android.database.ContentObserver.<init>(v0, v1);
        return;
    }

    public void method_24413() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_24414() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.cursoradapter.widget.CursorAdapter
        androidx.cursoradapter.widget.CursorAdapter.onContentChanged(v0);
        return;
    }

}

// --- Inner/Anonymous class: CursorAdapter$MyDataSetObserver ---
// Decompiled from: Landroidx/cursoradapter/widget/CursorAdapter$MyDataSetObserver;
 class CursorAdapter$MyDataSetObserver extends android.database.DataSetObserver {


    // --- Instance Fields ---
    final androidx.cursoradapter.widget.CursorAdapter this$0;

     void MyDataSetObserver(androidx.cursoradapter.widget.CursorAdapter p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.cursoradapter.widget.CursorAdapter
        v0 = /* new android.database.DataSetObserver(); */ android.database.DataSetObserver.<init>(v0);
        return;
    }

    public void method_24419() {
        v2 = this;
        v0 = v2.this$0; // androidx.cursoradapter.widget.CursorAdapter
        v1 = 1;
        v0.mDataValid = v1; // boolean
        v0 = v2.this$0; // androidx.cursoradapter.widget.CursorAdapter
        androidx.cursoradapter.widget.CursorAdapter.notifyDataSetChanged(v0);
        return;
    }

    public void method_24420() {
        v2 = this;
        v0 = v2.this$0; // androidx.cursoradapter.widget.CursorAdapter
        v1 = 0;
        v0.mDataValid = v1; // boolean
        v0 = v2.this$0; // androidx.cursoradapter.widget.CursorAdapter
        androidx.cursoradapter.widget.CursorAdapter.notifyDataSetInvalidated(v0);
        return;
    }

}
