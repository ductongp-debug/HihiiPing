package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/ToolbarActionBar;
 class ToolbarActionBar extends androidx.appcompat.app.ActionBar {


    // --- Instance Fields ---
     androidx.appcompat.widget.DecorToolbar mDecorToolbar;
    private boolean mLastMenuVisibility;
    private boolean mMenuCallbackSet;
    private final androidx.appcompat.widget.Toolbar$OnMenuItemClickListener mMenuClicker;
    private final java.lang.Runnable mMenuInvalidator;
    private java.util.ArrayList mMenuVisibilityListeners;
     boolean mToolbarMenuPrepared;
     android.view.Window$Callback mWindowCallback;

     void ToolbarActionBar(androidx.appcompat.widget.Toolbar p0, java.lang.CharSequence p1, android.view.Window$Callback p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v3 = /* new androidx.appcompat.app.ActionBar(); */ androidx.appcompat.app.ActionBar.<init>(v3);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mMenuVisibilityListeners = v0; // java.util.ArrayList
        v0 = new androidx.appcompat.app.ToolbarActionBar$1();
        v0 = /* new androidx.appcompat.app.ToolbarActionBar$1(v3); */ androidx.appcompat.app.ToolbarActionBar$1.<init>(v0, v3);
        v3.mMenuInvalidator = v0; // java.lang.Runnable
        v0 = new androidx.appcompat.app.ToolbarActionBar$2();
        v0 = /* new androidx.appcompat.app.ToolbarActionBar$2(v3); */ androidx.appcompat.app.ToolbarActionBar$2.<init>(v0, v3);
        v3.mMenuClicker = v0; // androidx.appcompat.widget.Toolbar$OnMenuItemClickListener
        v1 = new androidx.appcompat.widget.ToolbarWidgetWrapper();
        v2 = 0;
        v1 = /* new androidx.appcompat.widget.ToolbarWidgetWrapper(v4, v2); */ androidx.appcompat.widget.ToolbarWidgetWrapper.<init>(v1, v4, v2);
        v3.mDecorToolbar = v1; // androidx.appcompat.widget.DecorToolbar
        v1 = new androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper();
        v1 = /* new androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper(v3, v6); */ androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper.<init>(v1, v3, v6);
        v3.mWindowCallback = v1; // android.view.Window$Callback
        v2 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setWindowCallback(v2, v1);
        androidx.appcompat.widget.Toolbar.setOnMenuItemClickListener(v4, v0);
        v0 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setWindowTitle(v0, v5);
        return;
    }

    private android.view.Menu getMenu() {
        v3 = this;
        v0 = v3.mMenuCallbackSet; // boolean
        if (v0 != null) goto L_0030;
        v0 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v1 = new androidx.appcompat.app.ToolbarActionBar$ActionMenuPresenterCallback();
        v1 = /* new androidx.appcompat.app.ToolbarActionBar$ActionMenuPresenterCallback(v3); */ androidx.appcompat.app.ToolbarActionBar$ActionMenuPresenterCallback.<init>(v1, v3);
        v2 = new androidx.appcompat.app.ToolbarActionBar$MenuBuilderCallback();
        v2 = /* new androidx.appcompat.app.ToolbarActionBar$MenuBuilderCallback(v3); */ androidx.appcompat.app.ToolbarActionBar$MenuBuilderCallback.<init>(v2, v3);
        androidx.appcompat.widget.DecorToolbar.setMenuCallbacks(v0, v1, v2);
        v0 = 1;
        v3.mMenuCallbackSet = v0; // boolean
        v0 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.DecorToolbar.getMenu(v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object getValue() {
        v1 = this;
        v2 = v7;
        v0 = v1.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    public boolean hasNext() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public int hashCode() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public java.lang.Object next() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public java.util.Map$Entry next() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void remove() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hideOverflowMenu(v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object setValue(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hasExpandedActionView -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hasExpandedActionView(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.collapseActionView(v0);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.String toString() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLastMenuVisibility; // boolean
        if (v4 != v0) goto L_0012;
        return;
        v3.mLastMenuVisibility = v4; // boolean
        v0 = v3.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0044;
        v2 = v3.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.app.ActionBar$OnMenuVisibilityListener) v0;
        androidx.appcompat.app.ActionBar$OnMenuVisibilityListener.onMenuVisibilityChanged(v2, v4);
        v1 = v1 + 1;
        goto L_0024;
        return;
    }

    public void ToolbarActionBar(androidx.collection.MapCollections p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getCustomView -> android.view.View
        result = androidx.appcompat.widget.DecorToolbar.getCustomView(v0);
        v0 = result;
        return v0;
    }

    public boolean add(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDisplayOptions -> int
        result = androidx.appcompat.widget.DecorToolbar.getDisplayOptions(v0);
        v0 = result;
        return v0;
    }

    public boolean addAll(java.util.Collection p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v0);
        v0 = result;
        return v0;
    }

    public void clear() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getHeight -> int
        result = androidx.appcompat.widget.DecorToolbar.getHeight(v0);
        v0 = result;
        return v0;
    }

    public boolean containsAll(java.util.Collection p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public boolean isEmpty() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public java.util.Iterator iterator() {
        v1 = this;
        v0 = -1;
        return v0;
    }

    public boolean remove(java.lang.Object p0) {
        v2 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public boolean removeAll(java.util.Collection p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getSubtitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.DecorToolbar.getSubtitle(v0);
        v0 = result;
        return v0;
    }

    public boolean retainAll(java.util.Collection p0) {
        v2 = this;
        v3 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public int size() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public java.lang.Object[] toArray() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.DecorToolbar.getContext(v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object[] toArray(java.lang.Object[] p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.DecorToolbar.getTitle(v0);
        v0 = result;
        return v0;
    }

    public void ToolbarActionBar() {
        v1 = this;
        v0 = v1.mWindowCallback; // android.view.Window$Callback
        return v0;
    }

    public void colClear() {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v1 = 8;
        androidx.appcompat.widget.DecorToolbar.setVisibility(v0, v1);
        return;
    }

    public java.lang.Object colGetEntry(int p0, int p1) {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        v1 = v2.mMenuInvalidator; // java.lang.Runnable
        // virtual: android.view.ViewGroup.removeCallbacks -> boolean
        result = android.view.ViewGroup.removeCallbacks(v0, v1);
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        v1 = v2.mMenuInvalidator; // java.lang.Runnable
        androidx.core.view.ViewCompat.postOnAnimation(v0, v1);
        v0 = 1;
        return v0;
    }

    public java.util.Map colGetMap() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getVisibility -> int
        result = androidx.appcompat.widget.DecorToolbar.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public int colGetSize() {
        v1 = this;
        // super: androidx.appcompat.app.ActionBar.isTitleTruncated -> boolean
        result = androidx.appcompat.app.ActionBar.isTitleTruncated(v1);
        v0 = result;
        return v0;
    }

    public int colIndexOfKey(java.lang.Object p0) {
        v2 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public int colIndexOfValue(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.app.ActionBar.onConfigurationChanged(v0, v1);
        return;
    }

     void colPut(java.lang.Object p0, java.lang.Object p1) {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        v1 = v2.mMenuInvalidator; // java.lang.Runnable
        // virtual: android.view.ViewGroup.removeCallbacks -> boolean
        result = android.view.ViewGroup.removeCallbacks(v0, v1);
        return;
    }

    public void colRemoveAt(int p0) {
        v5 = this;
        v6 = p0;
        v7 = v13;
        // direct: androidx.appcompat.app.ToolbarActionBar.getMenu -> android.view.Menu
        result = androidx.appcompat.app.ToolbarActionBar.getMenu(v5);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0054;
        if (v7 == null) goto L_0028;
        // virtual: android.view.KeyEvent.getDeviceId -> int
        result = android.view.KeyEvent.getDeviceId(v7);
        v2 = result;
        goto L_002a;
        v2 = -1;
        // static: android.view.KeyCharacterMap.load -> android.view.KeyCharacterMap
        result = android.view.KeyCharacterMap.load(v2);
        v2 = result;
        // virtual: android.view.KeyCharacterMap.getKeyboardType -> int
        result = android.view.KeyCharacterMap.getKeyboardType(v2);
        v3 = result;
        v4 = 1;
        if (v3 == v4) goto L_0042;
        goto L_0044;
        v4 = 0;
        android.view.Menu.setQwertyMode(v0, v4);
        // interface: android.view.Menu.performShortcut -> boolean
        result = android.view.Menu.performShortcut(v0, v6, v7, v1);
        v1 = result;
        return v1;
        return v1;
    }

    public java.lang.Object colSetValue(int p0, java.lang.Object p1) {
        v2 = this;
        v3 = p0;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v3);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_001c;
        // virtual: androidx.appcompat.app.ToolbarActionBar.openOptionsMenu -> boolean
        result = androidx.appcompat.app.ToolbarActionBar.openOptionsMenu(v2);
        return v1;
    }

    public boolean containsAllHelper(java.util.Map p0, java.util.Collection p1) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorToolbar.showOverflowMenu(v0);
        v0 = result;
        return v0;
    }

     boolean equalsSetHelper(java.util.Set p0, java.lang.Object p1) {
        v5 = this;
        // direct: androidx.appcompat.app.ToolbarActionBar.getMenu -> android.view.Menu
        result = androidx.appcompat.app.ToolbarActionBar.getMenu(v5);
        v0 = result;
        v1 = (v0 instanceof androidx.appcompat.view.menu.MenuBuilder) ? 1 : 0;
        v2 = 0;
        if (v1 == null) goto L_001e;
        v1 = v0;
        v1 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        goto L_0020;
        v1 = v2;
        if (v1 == null) goto L_002a;
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v1);
        android.view.Menu.clear(v0);
        v3 = v5.mWindowCallback; // android.view.Window$Callback
        v4 = 0;
        // interface: android.view.Window$Callback.onCreatePanelMenu -> boolean
        result = android.view.Window$Callback.onCreatePanelMenu(v3, v4, v0);
        v3 = result;
        if (v3 == null) goto L_0052;
        v3 = v5.mWindowCallback; // android.view.Window$Callback
        // interface: android.view.Window$Callback.onPreparePanel -> boolean
        result = android.view.Window$Callback.onPreparePanel(v3, v4, v2, v0);
        v2 = result;
        if (v2 != null) goto L_0058;
        android.view.Menu.clear(v0);
        if (v1 == null) goto L_0062;
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v1);
        return;
        v2 = exception;
        if (v1 == null) goto L_0070;
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v1);
        throw v2;
    }

    public java.util.Set getEntrySet() {
        v2 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public java.util.Set getKeySet() {
        v1 = this;
        v2 = v7;
        v0 = v1.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

    public java.util.Collection getValues() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public boolean removeAllHelper(java.util.Map p0, java.util.Collection p1) {
        v2 = this;
        v3 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public boolean retainAllHelper(java.util.Map p0, java.util.Collection p1) {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: android.view.ViewGroup.hasFocus -> boolean
        result = android.view.ViewGroup.hasFocus(v0);
        v1 = result;
        if (v1 != null) goto L_002a;
        // virtual: android.view.ViewGroup.requestFocus -> boolean
        result = android.view.ViewGroup.requestFocus(v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    public java.lang.Object[] toArrayHelper(int p0) {
        v2 = this;
        v3 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Tabs are not supported in toolbar action bars";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public java.lang.Object[] toArrayHelper(java.lang.Object[] p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setBackgroundDrawable(v0, v2);
        return;
    }

    static {
        v3 = v8;
        v4 = v9;
        v0 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.DecorToolbar.getContext(v0);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v1 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v1);
        v1 = result;
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v4, v1, v2);
        v1 = result;
        androidx.appcompat.app.ToolbarActionBar.setCustomView(v3, v1);
        return;
    }

    public void ToolbarActionBar() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.appcompat.app.ActionBar$LayoutParams();
        v1 = -2;
        v0 = /* new androidx.appcompat.app.ActionBar$LayoutParams(v1, v1); */ androidx.appcompat.app.ActionBar$LayoutParams.<init>(v0, v1, v1);
        androidx.appcompat.app.ToolbarActionBar.setCustomView(v2, v3, v0);
        return;
    }

    public void ToolbarActionBar(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        if (v2 == null) goto L_0016;
        android.view.View.setLayoutParams(v2, v3);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setCustomView(v0, v2);
        return;
    }

    public void ToolbarActionBar(androidx.collection.SimpleArrayMap p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void allocArrays(int p0) {
        v2 = this;
        v3 = p0;
        v0 = 4;
        if (v3 == null) goto L_0012;
        v1 = 4;
        goto L_0014;
        v1 = 0;
        androidx.appcompat.app.ToolbarActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public int binarySearchHashes(int[] p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = -1;
        androidx.appcompat.app.ToolbarActionBar.setDisplayOptions(v1, v2, v0);
        return;
    }

    public void clear() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDisplayOptions -> int
        result = androidx.appcompat.widget.DecorToolbar.getDisplayOptions(v0);
        v0 = result;
        v1 = v4.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v2 = v5 & v6;
        v3 = ~v6;
        v3 &= v0;
        v2 |= v3;
        androidx.appcompat.widget.DecorToolbar.setDisplayOptions(v1, v2);
        return;
    }

    public boolean containsKey(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = 16;
        if (v3 == null) goto L_0016;
        v1 = 16;
        goto L_0018;
        v1 = 0;
        androidx.appcompat.app.ToolbarActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public boolean containsValue(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = 2;
        if (v3 == null) goto L_0012;
        v1 = 2;
        goto L_0014;
        v1 = 0;
        androidx.appcompat.app.ToolbarActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public void ensureCapacity(int p0) {
        v2 = this;
        v3 = p0;
        v0 = 8;
        if (v3 == null) goto L_0016;
        v1 = 8;
        goto L_0018;
        v1 = 0;
        androidx.appcompat.app.ToolbarActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public boolean equals(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        androidx.appcompat.app.ToolbarActionBar.setDisplayOptions(v1, v2, v0);
        return;
    }

    public void freeArrays(int[] p0, java.lang.Object[] p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        androidx.core.view.ViewCompat.setElevation(v0, v2);
        return;
    }

    public java.lang.Object get(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationContentDescription(v0, v2);
        return;
    }

    public int hashCode() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationContentDescription(v0, v2);
        return;
    }

    public int indexOf(java.lang.Object p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationIcon(v0, v2);
        return;
    }

    public int indexOfKey(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationIcon(v0, v2);
        return;
    }

    public int indexOfNull() {
        v0 = this;
        v1 = v6;
        return;
    }

    public int indexOfValue(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setIcon(v0, v2);
        return;
    }

    public boolean isEmpty() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setIcon(v0, v2);
        return;
    }

    public java.lang.Object keyAt(int p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v1 = new androidx.appcompat.app.NavItemSelectedListener();
        v1 = /* new androidx.appcompat.app.NavItemSelectedListener(v4); */ androidx.appcompat.app.NavItemSelectedListener.<init>(v1, v4);
        androidx.appcompat.widget.DecorToolbar.setDropdownParams(v0, v3, v1);
        return;
    }

    public java.lang.Object put(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setLogo(v0, v2);
        return;
    }

    public void putAll(androidx.collection.SimpleArrayMap p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setLogo(v0, v2);
        return;
    }

    public java.lang.Object remove(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = 2;
        if (v3 == v0) goto L_001a;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationMode(v0, v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Tabs not supported in this configuration";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public java.lang.Object removeAt(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getNavigationMode -> int
        result = androidx.appcompat.widget.DecorToolbar.getNavigationMode(v0);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalStateException();
        v1 = "setSelectedNavigationIndex not valid for current navigation mode";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setDropdownSelectedPosition(v0, v3);
        return;
        v0 = v0;
        v0 = v0;
        v0 = result;
    }

    public java.lang.Object setValueAt(int p0, java.lang.Object p1) {
        v0 = this;
        v1 = p0;
        return;
    }

    public int size() {
        v0 = this;
        v1 = v6;
        return;
    }

    public java.lang.String toString() {
        v0 = this;
        v1 = v6;
        return;
    }

    public java.lang.Object valueAt(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        if (v3 == null) goto L_0022;
        // interface: androidx.appcompat.widget.DecorToolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.DecorToolbar.getContext(v0);
        v1 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v1, v3);
        v1 = result;
        goto L_0024;
        v1 = 0;
        androidx.appcompat.widget.DecorToolbar.setSubtitle(v0, v1);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setSubtitle(v0, v2);
        return;
    }

    public void ToolbarActionBar() {
        v2 = this;
        v3 = v8;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        if (v3 == null) goto L_0022;
        // interface: androidx.appcompat.widget.DecorToolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.DecorToolbar.getContext(v0);
        v1 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v1, v3);
        v1 = result;
        goto L_0024;
        v1 = 0;
        androidx.appcompat.widget.DecorToolbar.setTitle(v0, v1);
        return;
    }

    public void ToolbarActionBar(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setTitle(v0, v2);
        return;
    }

    public void append(int p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setWindowTitle(v0, v2);
        return;
    }

    public void clear() {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v1 = 0;
        androidx.appcompat.widget.DecorToolbar.setVisibility(v0, v1);
        return;
    }

}
