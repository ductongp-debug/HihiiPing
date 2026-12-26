package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/TileList;
 class TileList {


    // --- Instance Fields ---
     androidx.recyclerview.widget.TileList$Tile mLastAccessedTile;
    final int mTileSize;
    private final android.util.SparseArray mTiles;

    public void TileList(int p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new android.util.SparseArray();
        v1 = 10;
        v0 = /* new android.util.SparseArray(v1); */ android.util.SparseArray.<init>(v0, v1);
        v2.mTiles = v0; // android.util.SparseArray
        v2.mTileSize = v3; // int
        return;
    }

    public void method_32719() {
        v3 = this;
        v4 = v9;
        v0 = v3.mTiles; // android.util.SparseArray
        v1 = v4.mStartPosition; // int
        // virtual: android.util.SparseArray.indexOfKey -> int
        result = android.util.SparseArray.indexOfKey(v0, v1);
        v0 = result;
        if (v0 >= 0) goto L_002e;
        v1 = v3.mTiles; // android.util.SparseArray
        v2 = v4.mStartPosition; // int
        android.util.SparseArray.put(v1, v2, v4);
        v1 = 0;
        return v1;
        v1 = v3.mTiles; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v1, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.TileList$Tile) v0;
        v2 = v3.mTiles; // android.util.SparseArray
        android.util.SparseArray.setValueAt(v2, v0, v4);
        v2 = v3.mLastAccessedTile; // androidx.recyclerview.widget.TileList$Tile
        if (v2 != v1) goto L_0054;
        v3.mLastAccessedTile = v4; // androidx.recyclerview.widget.TileList$Tile
        return v1;
    }

    public void method_32720() {
        v1 = this;
        v0 = v1.mTiles; // android.util.SparseArray
        android.util.SparseArray.clear(v0);
        return;
    }

    public void method_32721() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTiles; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v0, v2);
        v0 = result;
        v0 = (androidx.recyclerview.widget.TileList$Tile) v0;
        return v0;
    }

    public void method_32722() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLastAccessedTile; // androidx.recyclerview.widget.TileList$Tile
        if (v0 == null) goto L_001c;
        // virtual: androidx.recyclerview.widget.TileList$Tile.containsPosition -> boolean
        result = androidx.recyclerview.widget.TileList$Tile.containsPosition(v0, v4);
        v0 = result;
        if (v0 != null) goto L_0050;
        v0 = v3.mTileSize; // int
        v0 = v4 % v0;
        v0 = v4 - v0;
        v1 = v3.mTiles; // android.util.SparseArray
        // virtual: android.util.SparseArray.indexOfKey -> int
        result = android.util.SparseArray.indexOfKey(v1, v0);
        v1 = result;
        if (v1 >= 0) goto L_003c;
        v2 = 0;
        return v2;
        v2 = v3.mTiles; // android.util.SparseArray
        // virtual: android.util.SparseArray.valueAt -> java.lang.Object
        result = android.util.SparseArray.valueAt(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.TileList$Tile) v0;
        v3.mLastAccessedTile = v2; // androidx.recyclerview.widget.TileList$Tile
        v0 = v3.mLastAccessedTile; // androidx.recyclerview.widget.TileList$Tile
        // virtual: androidx.recyclerview.widget.TileList$Tile.getByPosition -> java.lang.Object
        result = androidx.recyclerview.widget.TileList$Tile.getByPosition(v0, v4);
        v0 = result;
        return v0;
    }

    public void method_32723() {
        v2 = this;
        v3 = v8;
        v0 = v2.mTiles; // android.util.SparseArray
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.TileList$Tile) v0;
        v1 = v2.mLastAccessedTile; // androidx.recyclerview.widget.TileList$Tile
        if (v1 != v0) goto L_0026;
        v1 = 0;
        v2.mLastAccessedTile = v1; // androidx.recyclerview.widget.TileList$Tile
        v1 = v2.mTiles; // android.util.SparseArray
        android.util.SparseArray.delete(v1, v3);
        return v0;
    }

    public void method_32724() {
        v1 = this;
        v0 = v1.mTiles; // android.util.SparseArray
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v0);
        v0 = result;
        return v0;
    }

}
