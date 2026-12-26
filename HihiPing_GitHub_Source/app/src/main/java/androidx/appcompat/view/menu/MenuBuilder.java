package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuBuilder;
public class MenuBuilder implements androidx.core.internal.view.SupportMenu {

    // --- Static Fields ---
    private static java.lang.String ACTION_VIEW_STATES_KEY;
    private static java.lang.String EXPANDED_ACTION_VIEW_ID;
    private static java.lang.String PRESENTER_KEY;
    private static java.lang.String TAG;
    private static final int[] sCategoryToOrder;

    // --- Instance Fields ---
    private java.util.ArrayList mActionItems;
    private androidx.appcompat.view.menu.MenuBuilder$Callback mCallback;
    private final android.content.Context mContext;
    private android.view.ContextMenu$ContextMenuInfo mCurrentMenuInfo;
    private int mDefaultShowAsAction;
    private androidx.appcompat.view.menu.MenuItemImpl mExpandedItem;
    private android.util.SparseArray mFrozenViewStates;
    private boolean mGroupDividerEnabled;
     android.graphics.drawable.Drawable mHeaderIcon;
     java.lang.CharSequence mHeaderTitle;
     android.view.View mHeaderView;
    private boolean mIsActionItemsStale;
    private boolean mIsClosing;
    private boolean mIsVisibleItemsStale;
    private java.util.ArrayList mItems;
    private boolean mItemsChangedWhileDispatchPrevented;
    private java.util.ArrayList mNonActionItems;
    private boolean mOptionalIconsVisible;
    private boolean mOverrideVisibleItems;
    private java.util.concurrent.CopyOnWriteArrayList mPresenters;
    private boolean mPreventDispatchingItemsChanged;
    private boolean mQwertyMode;
    private final android.content.res.Resources mResources;
    private boolean mShortcutsVisible;
    private boolean mStructureChangedWhileDispatchPrevented;
    private java.util.ArrayList mTempShortcutItemList;
    private java.util.ArrayList mVisibleItems;

    static {
        v0 = "android:menu:actionviewstates";
        androidx.appcompat.view.menu.MenuBuilder.ACTION_VIEW_STATES_KEY = v0; // static java.lang.String
        v0 = "android:menu:expandedactionview";
        androidx.appcompat.view.menu.MenuBuilder.EXPANDED_ACTION_VIEW_ID = v0; // static java.lang.String
        v0 = "android:menu:presenters";
        androidx.appcompat.view.menu.MenuBuilder.PRESENTER_KEY = v0; // static java.lang.String
        v0 = "MenuBuilder";
        androidx.appcompat.view.menu.MenuBuilder.TAG = v0; // static java.lang.String
        v0 = 6;
        v0 = new int[v0];
        // fill-array-data v0
        androidx.appcompat.view.menu.MenuBuilder.sCategoryToOrder = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v2;
    }

    public void MenuBuilder(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mDefaultShowAsAction = v0; // int
        v2.mPreventDispatchingItemsChanged = v0; // boolean
        v2.mItemsChangedWhileDispatchPrevented = v0; // boolean
        v2.mStructureChangedWhileDispatchPrevented = v0; // boolean
        v2.mOptionalIconsVisible = v0; // boolean
        v2.mIsClosing = v0; // boolean
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mTempShortcutItemList = v1; // java.util.ArrayList
        v1 = new java.util.concurrent.CopyOnWriteArrayList();
        v1 = /* new java.util.concurrent.CopyOnWriteArrayList(); */ java.util.concurrent.CopyOnWriteArrayList.<init>(v1);
        v2.mPresenters = v1; // java.util.concurrent.CopyOnWriteArrayList
        v2.mGroupDividerEnabled = v0; // boolean
        v2.mContext = v3; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v0 = result;
        v2.mResources = v0; // android.content.res.Resources
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mItems = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mVisibleItems = v0; // java.util.ArrayList
        v0 = 1;
        v2.mIsVisibleItemsStale = v0; // boolean
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mActionItems = v1; // java.util.ArrayList
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2.mNonActionItems = v1; // java.util.ArrayList
        v2.mIsActionItemsStale = v0; // boolean
        androidx.appcompat.view.menu.MenuBuilder.setShortcutsVisibleInner(v2, v0);
        return;
    }

    private androidx.appcompat.view.menu.MenuItemImpl createNewMenuItem(int p0, int p1, int p2, int p3, java.lang.CharSequence p4, int p5) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        v14 = p4;
        v15 = p5;
        v8 = new androidx.appcompat.view.menu.MenuItemImpl();
        v0 = v8;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        androidx.appcompat.view.menu.MenuItemImpl.<init>(v0, v1, v2, v3, v4, v5, v6, v7);
        return v8;
    }

    private void dispatchPresenterUpdate(boolean p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.isEmpty -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v4);
        v0 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0068;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v2 != null) goto L_0060;
        v3 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v3, v1);
        goto L_0066;
        androidx.appcompat.view.menu.MenuPresenter.updateMenuView(v2, v5);
        goto L_002c;
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v4);
        return;
    }

    private void dispatchRestoreInstanceState(android.os.Bundle p0) {
        v6 = this;
        v7 = p0;
        v0 = "android:menu:presenters";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v7, v0);
        v0 = result;
        if (v0 == null) goto L_0092;
        v1 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.isEmpty -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_002c;
        goto L_0092;
        v1 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0090;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v3 != null) goto L_006c;
        v4 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v4, v2);
        goto L_008e;
        // interface: androidx.appcompat.view.menu.MenuPresenter.getId -> int
        result = androidx.appcompat.view.menu.MenuPresenter.getId(v3);
        v4 = result;
        if (v4 <= 0) goto L_008e;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v4);
        v5 = result;
        v5 = (android.os.Parcelable) v0;
        if (v5 == null) goto L_008e;
        androidx.appcompat.view.menu.MenuPresenter.onRestoreInstanceState(v3, v5);
        goto L_0038;
        return;
        return;
    }

    private void dispatchSaveInstanceState(android.os.Bundle p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.isEmpty -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v1 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0084;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v3 != null) goto L_0064;
        v4 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v4, v2);
        goto L_0082;
        // interface: androidx.appcompat.view.menu.MenuPresenter.getId -> int
        result = androidx.appcompat.view.menu.MenuPresenter.getId(v3);
        v4 = result;
        if (v4 <= 0) goto L_0082;
        // interface: androidx.appcompat.view.menu.MenuPresenter.onSaveInstanceState -> android.os.Parcelable
        result = androidx.appcompat.view.menu.MenuPresenter.onSaveInstanceState(v3);
        v5 = result;
        if (v5 == null) goto L_0082;
        android.util.SparseArray.put(v0, v4, v5);
        goto L_0030;
        v1 = "android:menu:presenters";
        android.os.Bundle.putSparseParcelableArray(v7, v1, v0);
        return;
    }

    private boolean dispatchSubMenuSelected(androidx.appcompat.view.menu.SubMenuBuilder p0, androidx.appcompat.view.menu.MenuPresenter p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.isEmpty -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 0;
        return v0;
        v0 = 0;
        if (v7 == null) goto L_002e;
        // interface: androidx.appcompat.view.menu.MenuPresenter.onSubMenuSelected -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter.onSubMenuSelected(v7, v6);
        v0 = result;
        v1 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_007c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v3 != null) goto L_006e;
        v4 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v4, v2);
        goto L_007a;
        if (v0 != null) goto L_007a;
        // interface: androidx.appcompat.view.menu.MenuPresenter.onSubMenuSelected -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter.onSubMenuSelected(v3, v6);
        v0 = result;
        goto L_003a;
        return v0;
    }

    private static int findInsertIndex(java.util.ArrayList p0, int p1) {
        v3 = p0;
        v4 = p1;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003c;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v0);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getOrdering -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getOrdering(v1);
        v2 = result;
        if (v2 > v4) goto L_0036;
        v2 = v0 + 1;
        return v2;
        v0 = v0 + -1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

    private static int getOrdering(int p0) {
        v3 = p0;
        v0 = nanf; // 0xffff0000
        v0 &= v3;
        v0 = v0 >> 16;
        if (v0 < 0) goto L_0030;
        v1 = androidx.appcompat.view.menu.MenuBuilder.sCategoryToOrder; // static int[]
        v2 = v1.length;
        if (v0 >= v2) goto L_0030;
        v1 = v0[v1];
        v1 = v1 << 16;
        v2 = 65535;
        v2 &= v3;
        v1 |= v2;
        return v1;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "order does not contain a valid category.";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    private void removeItemAtInt(int p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v2 < 0) goto L_003a;
        v0 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v2 < v0) goto L_0022;
        goto L_003a;
        v0 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v0, v2);
        if (v3 == null) goto L_0038;
        v0 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
        return;
    }

    private void setHeaderInternal(int p0, java.lang.CharSequence p1, int p2, android.graphics.drawable.Drawable p3, android.view.View p4) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getResources -> android.content.res.Resources
        result = androidx.appcompat.view.menu.MenuBuilder.getResources(v3);
        v0 = result;
        v1 = 0;
        if (v8 == null) goto L_0034;
        v3.mHeaderView = v8; // android.view.View
        v3.mHeaderTitle = v1; // java.lang.CharSequence
        v3.mHeaderIcon = v1; // android.graphics.drawable.Drawable
        goto L_0074;
        if (v4 <= 0) goto L_0046;
        // virtual: android.content.res.Resources.getText -> java.lang.CharSequence
        result = android.content.res.Resources.getText(v0, v4);
        v2 = result;
        v3.mHeaderTitle = v2; // java.lang.CharSequence
        goto L_004e;
        if (v5 == null) goto L_004e;
        v3.mHeaderTitle = v5; // java.lang.CharSequence
        if (v6 <= 0) goto L_0068;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v3);
        v2 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v2, v6);
        v2 = result;
        v3.mHeaderIcon = v2; // android.graphics.drawable.Drawable
        goto L_0070;
        if (v7 == null) goto L_0070;
        v3.mHeaderIcon = v7; // android.graphics.drawable.Drawable
        v3.mHeaderView = v1; // android.view.View
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v3, v1);
        return;
    }

    private void setShortcutsVisibleInner(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = 1;
        if (v4 == null) goto L_0040;
        v1 = v3.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v1);
        v1 = result;
        v1 = v1.keyboard; // int
        if (v1 == v0) goto L_0040;
        v1 = v3.mContext; // android.content.Context
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v1);
        v1 = result;
        v2 = v3.mContext; // android.content.Context
        // static: androidx.core.view.ViewConfigurationCompat.shouldShowMenuShortcutsWhenKeyboardPresent -> boolean
        result = androidx.core.view.ViewConfigurationCompat.shouldShowMenuShortcutsWhenKeyboardPresent(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0040;
        goto L_0042;
        v0 = 0;
        v3.mShortcutsVisible = v0; // boolean
        return;
    }

    public int checkRtl(java.lang.CharSequence p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v3);
        v0 = result;
        v1 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addInternal -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.addInternal(v2, v1, v1, v1, v0);
        v0 = result;
        return v0;
    }

    public int checkRtl(java.lang.CharSequence p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = v13;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v5);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addInternal -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.addInternal(v1, v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

    public void MenuBuilder(androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addInternal -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.addInternal(v1, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public boolean defaultIsRtl() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addInternal -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.addInternal(v1, v0, v0, v0, v2);
        v0 = result;
        return v0;
    }

    public boolean doCheck(java.lang.CharSequence p0, int p1, int p2) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v19 = v31;
        v20 = v32;
        v21 = v33;
        v22 = v34;
        v23 = v35;
        v0 = v15;
        v1 = v20;
        v2 = v0.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v2);
        v2 = result;
        v3 = 0;
        v4 = v19;
        v5 = v21;
        // virtual: android.content.pm.PackageManager.queryIntentActivityOptions -> java.util.List
        result = android.content.pm.PackageManager.queryIntentActivityOptions(v2, v4, v1, v5, v3);
        v6 = result;
        if (v6 == null) goto L_0056;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v6);
        v3 = result;
        v7 = v22 & 1;
        if (v7 != null) goto L_0064;
        androidx.appcompat.view.menu.MenuBuilder.removeGroup(v15, v16);
        v7 = 0;
        if (v7 >= v3) goto L_0106;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v7);
        v8 = result;
        v8 = (android.content.pm.ResolveInfo) v0;
        v9 = new android.content.Intent();
        v10 = v8.specificIndex; // int
        if (v10 >= 0) goto L_0086;
        v10 = v5;
        goto L_008e;
        v10 = v8.specificIndex; // int
        v10 = v0[v1];
        v9 = /* new android.content.Intent(v10); */ android.content.Intent.<init>(v9, v10);
        v10 = new android.content.ComponentName();
        v11 = v8.activityInfo; // android.content.pm.ActivityInfo
        v11 = v11.applicationInfo; // android.content.pm.ApplicationInfo
        v11 = v11.packageName; // java.lang.String
        v12 = v8.activityInfo; // android.content.pm.ActivityInfo
        v12 = v12.name; // java.lang.String
        v10 = /* new android.content.ComponentName(v11, v12); */ android.content.ComponentName.<init>(v10, v11, v12);
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v9, v10);
        // virtual: android.content.pm.ResolveInfo.loadLabel -> java.lang.CharSequence
        result = android.content.pm.ResolveInfo.loadLabel(v8, v2);
        v10 = result;
        v11 = v16;
        v12 = v17;
        v13 = v18;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.add -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.add(v15, v11, v12, v13, v10);
        v10 = result;
        // virtual: android.content.pm.ResolveInfo.loadIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.ResolveInfo.loadIcon(v8, v2);
        v14 = result;
        // interface: android.view.MenuItem.setIcon -> android.view.MenuItem
        result = android.view.MenuItem.setIcon(v10, v14);
        v10 = result;
        // interface: android.view.MenuItem.setIntent -> android.view.MenuItem
        result = android.view.MenuItem.setIntent(v10, v9);
        v10 = result;
        if (v23 == null) goto L_0100;
        v14 = v8.specificIndex; // int
        if (v14 < 0) goto L_0100;
        v14 = v8.specificIndex; // int
        v0[v23] = v10;
        v7 = v7 + 1;
        goto L_0066;
        v11 = v16;
        v12 = v17;
        v13 = v18;
        return v3;
    }

    protected boolean isRtl(java.lang.CharSequence p0, int p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = v20;
        // static: androidx.appcompat.view.menu.MenuBuilder.getOrdering -> int
        result = androidx.appcompat.view.menu.MenuBuilder.getOrdering(v11);
        v7 = result;
        v6 = v8.mDefaultShowAsAction; // int
        v0 = v8;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v7;
        v5 = v12;
        result = androidx.appcompat.view.menu.MenuBuilder.createNewMenuItem(v0, v1, v2, v3, v4, v5, v6); // androidx.appcompat.view.menu.MenuItemImpl
        v0 = result;
        v1 = v8.mCurrentMenuInfo; // android.view.ContextMenu$ContextMenuInfo
        if (v1 == null) goto L_0042;
        androidx.appcompat.view.menu.MenuItemImpl.setMenuInfo(v0, v1);
        v1 = v8.mItems; // java.util.ArrayList
        // static: androidx.appcompat.view.menu.MenuBuilder.findInsertIndex -> int
        result = androidx.appcompat.view.menu.MenuBuilder.findInsertIndex(v1, v7);
        v2 = result;
        java.util.ArrayList.add(v1, v2, v0);
        v1 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v8, v1);
        return v0;
    }

    public boolean isRtl(char[] p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v1, v2, v0);
        return;
    }

    public void MenuBuilder(androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        v1 = new java.lang.ref.WeakReference();
        v1 = /* new java.lang.ref.WeakReference(v3); */ java.lang.ref.WeakReference.<init>(v1, v3);
        // virtual: java.util.concurrent.CopyOnWriteArrayList.add -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.add(v0, v1);
        androidx.appcompat.view.menu.MenuPresenter.initForMenu(v3, v4, v2);
        v0 = 1;
        v2.mIsActionItemsStale = v0; // boolean
        return;
    }

    public boolean defaultIsRtl() {
        v2 = this;
        v3 = v8;
        v0 = v2.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v3);
        v0 = result;
        v1 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuBuilder.addSubMenu(v2, v1, v1, v1, v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v5);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuBuilder.addSubMenu(v1, v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

    public void MenuBuilder() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addInternal -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.addInternal(v3, v4, v5, v6, v7);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        v1 = new androidx.appcompat.view.menu.SubMenuBuilder();
        v2 = v3.mContext; // android.content.Context
        v1 = /* new androidx.appcompat.view.menu.SubMenuBuilder(v2, v3, v0); */ androidx.appcompat.view.menu.SubMenuBuilder.<init>(v1, v2, v3, v0);
        androidx.appcompat.view.menu.MenuItemImpl.setSubMenu(v0, v1);
        return v1;
    }

    public boolean defaultIsRtl() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.addSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuBuilder.addSubMenu(v1, v0, v0, v0, v2);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mCallback; // androidx.appcompat.view.menu.MenuBuilder$Callback
        if (v0 == null) goto L_0012;
        androidx.appcompat.view.menu.MenuBuilder$Callback.onMenuModeChange(v0, v1);
        return;
    }

    public void MenuBuilder() {
        v1 = this;
        v0 = v1.mExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0012;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.collapseItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.collapseItemActionView(v1, v0);
        v0 = v1.mItems; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        v0 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
    }

    public int isRtlText(int p0) {
        v2 = this;
        v0 = 1;
        v2.mPreventDispatchingItemsChanged = v0; // boolean
        androidx.appcompat.view.menu.MenuBuilder.clear(v2);
        androidx.appcompat.view.menu.MenuBuilder.clearHeader(v2);
        v1 = v2.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        java.util.concurrent.CopyOnWriteArrayList.clear(v1);
        v1 = 0;
        v2.mPreventDispatchingItemsChanged = v1; // boolean
        v2.mItemsChangedWhileDispatchPrevented = v1; // boolean
        v2.mStructureChangedWhileDispatchPrevented = v1; // boolean
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v2, v0);
        return;
    }

    public int isRtlTextOrFormat(int p0) {
        v1 = this;
        v0 = 0;
        v1.mHeaderIcon = v0; // android.graphics.drawable.Drawable
        v1.mHeaderTitle = v0; // java.lang.CharSequence
        v1.mHeaderView = v0; // android.view.View
        v0 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
    }

    static {
        v1 = v5;
        v0 = 1;
        androidx.appcompat.view.menu.MenuBuilder.close(v1, v0);
        return;
    }

    public final void MenuBuilder() {
        v4 = this;
        v5 = v10;
        v0 = v4.mIsClosing; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = 1;
        v4.mIsClosing = v0; // boolean
        v0 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0060;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v2 != null) goto L_0058;
        v3 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v3, v1);
        goto L_005e;
        androidx.appcompat.view.menu.MenuPresenter.onCloseMenu(v2, v4, v5);
        goto L_0024;
        v0 = 0;
        v4.mIsClosing = v0; // boolean
        return;
    }

    public int getLayoutDirectionFromFirstChar(java.util.Locale p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.isEmpty -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_008e;
        v0 = v5.mExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == v6) goto L_0022;
        goto L_008e;
        v0 = 0;
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v5);
        v1 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_007c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v3 != null) goto L_006a;
        v4 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v4, v2);
        goto L_007a;
        // interface: androidx.appcompat.view.menu.MenuPresenter.collapseItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter.collapseItemActionView(v3, v5, v6);
        v4 = result;
        v0 = v4;
        if (v4 == null) goto L_007a;
        goto L_007c;
        goto L_0036;
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v5);
        if (v0 == null) goto L_008c;
        v1 = 0;
        v5.mExpandedItem = v1; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
        v0 = 0;
        return v0;
    }

     java.lang.String htmlEncode(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mCallback; // androidx.appcompat.view.menu.MenuBuilder$Callback
        if (v0 == null) goto L_0024;
        // interface: androidx.appcompat.view.menu.MenuBuilder$Callback.onMenuItemSelected -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder$Callback.onMenuItemSelected(v0, v2, v3);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public int attemptMatch(java.lang.String p0, java.util.regex.MatchResult p1) {
        v5 = this;
        v6 = p0;
        v0 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.isEmpty -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 0;
        return v0;
        v0 = 0;
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v5);
        v1 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0076;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v3 != null) goto L_0064;
        v4 = v5.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v4, v2);
        goto L_0074;
        // interface: androidx.appcompat.view.menu.MenuPresenter.expandItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter.expandItemActionView(v3, v5, v6);
        v4 = result;
        v0 = v4;
        if (v4 == null) goto L_0074;
        goto L_0076;
        goto L_0030;
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v5);
        if (v0 == null) goto L_0084;
        v5.mExpandedItem = v6; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    public boolean checkHouseNumber(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findGroupIndex -> int
        result = androidx.appcompat.view.menu.MenuBuilder.findGroupIndex(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public java.lang.String findAddress(java.lang.String p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v4);
        v0 = result;
        if (v6 >= 0) goto L_001a;
        v6 = 0;
        v1 = v6;
        if (v1 >= v0) goto L_0044;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v2);
        v3 = result;
        if (v3 != v5) goto L_003e;
        return v1;
        v1 = v1 + 1;
        goto L_001c;
        v1 = -1;
        return v1;
    }

    public boolean isValidZipCode(java.lang.String p0) {
        v4 = this;
        v5 = p0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_005c;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getItemId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getItemId(v2);
        v3 = result;
        if (v3 != v5) goto L_0034;
        return v2;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v2);
        v3 = result;
        if (v3 == null) goto L_0056;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuItemImpl.getSubMenu(v2);
        v3 = result;
        // interface: android.view.SubMenu.findItem -> android.view.MenuItem
        result = android.view.SubMenu.findItem(v3, v5);
        v3 = result;
        if (v3 == null) goto L_0056;
        return v3;
        v1 = v1 + 1;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    public boolean isValidZipCode(java.lang.String p0, java.lang.String p1) {
        v4 = this;
        v5 = p0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003a;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getItemId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getItemId(v2);
        v3 = result;
        if (v3 != v5) goto L_0034;
        return v1;
        v1 = v1 + 1;
        goto L_0012;
        v1 = -1;
        return v1;
    }

     boolean isValidZipCode(java.lang.String p0, java.util.regex.MatchResult p1) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v0 = v12.mTempShortcutItemList; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey(v12, v0, v13, v14);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_002c;
        return v2;
        // virtual: android.view.KeyEvent.getMetaState -> int
        result = android.view.KeyEvent.getMetaState(v14);
        v1 = result;
        v3 = new android.view.KeyCharacterMap$KeyData();
        v3 = /* new android.view.KeyCharacterMap$KeyData(); */ android.view.KeyCharacterMap$KeyData.<init>(v3);
        // virtual: android.view.KeyEvent.getKeyData -> boolean
        result = android.view.KeyEvent.getKeyData(v14, v3);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v4 = result;
        v5 = 0;
        v6 = 1;
        if (v4 != v6) goto L_0062;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v5);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        return v2;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isQwertyMode -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isQwertyMode(v12);
        v6 = result;
        v7 = 0;
        if (v7 >= v4) goto L_00da;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v7);
        v8 = result;
        v8 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        if (v6 == null) goto L_008a;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getAlphabeticShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getAlphabeticShortcut(v8);
        v9 = result;
        goto L_0092;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getNumericShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getNumericShortcut(v8);
        v9 = result;
        v10 = v3.meta; // char[]
        v10 = v0[v10];
        if (v9 != v10) goto L_00a8;
        v10 = v1 & 2;
        if (v10 == null) goto L_00d2;
        v10 = v3.meta; // char[]
        v11 = 2;
        v10 = v0[v10];
        if (v9 != v10) goto L_00be;
        v10 = v1 & 2;
        if (v10 != null) goto L_00d2;
        if (v6 == null) goto L_00d4;
        v10 = 8;
        if (v9 != v10) goto L_00d4;
        v10 = 67;
        if (v13 != v10) goto L_00d4;
        return v8;
        v7 = v7 + 1;
        goto L_006c;
        return v2;
    }

     java.util.regex.MatchResult matchHouseNumber(java.lang.String p0, int p1) {
        v17 = this;
        v18 = p0;
        v19 = p1;
        v20 = v27;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v20;
        result = androidx.appcompat.view.menu.MenuBuilder.isQwertyMode(v17); // boolean
        v4 = result;
        result = android.view.KeyEvent.getModifiers(v20); // int
        v5 = result;
        v6 = new android.view.KeyCharacterMap$KeyData();
        v6 = /* new android.view.KeyCharacterMap$KeyData(); */ android.view.KeyCharacterMap$KeyData.<init>(v6);
        // virtual: android.view.KeyEvent.getKeyData -> boolean
        result = android.view.KeyEvent.getKeyData(v3, v6);
        v7 = result;
        v8 = 67;
        if (v7 != null) goto L_0050;
        if (v2 == v8) goto L_0050;
        return;
        v9 = v0.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v9);
        v9 = result;
        v10 = 0;
        if (v10 >= v9) goto L_0122;
        v11 = v0.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v11, v10);
        v11 = result;
        v11 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v11);
        v12 = result;
        if (v12 == null) goto L_0090;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuItemImpl.getSubMenu(v11);
        v12 = result;
        v12 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey(v12, v1, v2, v3);
        if (v4 == null) goto L_009e;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getAlphabeticShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getAlphabeticShortcut(v11);
        v12 = result;
        goto L_00a6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getNumericShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getNumericShortcut(v11);
        v12 = result;
        if (v4 == null) goto L_00b4;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getAlphabeticModifiers -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getAlphabeticModifiers(v11);
        v13 = result;
        goto L_00bc;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getNumericModifiers -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getNumericModifiers(v11);
        v13 = result;
        v14 = 69647;
        v15 = v5 & v14;
        v14 &= v13;
        v16 = 0;
        if (v15 != v14) goto L_00d4;
        v14 = 1;
        goto L_00d6;
        v14 = 0;
        if (v14 == null) goto L_011c;
        if (v12 == null) goto L_011c;
        v15 = v6.meta; // char[]
        v15 = v0[v15];
        if (v12 == v15) goto L_010a;
        v15 = v6.meta; // char[]
        v16 = 2;
        v15 = v0[v15];
        if (v12 == v15) goto L_010a;
        if (v4 == null) goto L_011c;
        v15 = 8;
        if (v12 != v15) goto L_011c;
        if (v2 != v8) goto L_011c;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isEnabled(v11);
        v15 = result;
        if (v15 == null) goto L_011c;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v11);
        v10 = v10 + 1;
        goto L_005e;
        return;
    }

    public java.util.regex.MatchResult matchState(java.lang.String p0, int p1) {
        v6 = this;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v6);
        v0 = result;
        v1 = v6.mIsActionItemsStale; // boolean
        if (v1 != null) goto L_0016;
        return;
        v1 = 0;
        v2 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0064;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v3);
        v4 = result;
        v4 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v4 != null) goto L_0058;
        v5 = v6.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v5, v3);
        goto L_0062;
        // interface: androidx.appcompat.view.menu.MenuPresenter.flagActionItems -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter.flagActionItems(v4);
        v5 = result;
        v1 |= v5;
        goto L_0024;
        if (v1 == null) goto L_00c0;
        v2 = v6.mActionItems; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        v2 = v6.mNonActionItems; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_00be;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v4 = result;
        v4 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isActionButton(v4);
        v5 = result;
        if (v5 == null) goto L_00ae;
        v5 = v6.mActionItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v5, v4);
        goto L_00b8;
        v5 = v6.mNonActionItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v5, v4);
        v3 = v3 + 1;
        goto L_0086;
        goto L_00e6;
        v2 = v6.mActionItems; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        v2 = v6.mNonActionItems; // java.util.ArrayList
        java.util.ArrayList.clear(v2);
        v2 = v6.mNonActionItems; // java.util.ArrayList
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v6);
        v3 = result;
        // virtual: java.util.ArrayList.addAll -> boolean
        result = java.util.ArrayList.addAll(v2, v3);
        v2 = 0;
        v6.mIsActionItemsStale = v2; // boolean
        return;
    }

    public void MenuBuilder() {
        v1 = this;
        androidx.appcompat.view.menu.MenuBuilder.flagActionItems(v1);
        v0 = v1.mActionItems; // java.util.ArrayList
        return v0;
    }

    protected int compare(androidx.core.text.util.LinkifyCompat$LinkSpec p0, androidx.core.text.util.LinkifyCompat$LinkSpec p1) {
        v1 = this;
        v0 = "android:menu:actionviewstates";
        return v0;
    }

    public int compare(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v0 = v1.mContext; // android.content.Context
        return v0;
    }

    public void MenuBuilder() {
        v1 = this;
        v0 = v1.mExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mHeaderIcon; // android.graphics.drawable.Drawable
        return v0;
    }

    public void MenuBuilder() {
        v1 = this;
        v0 = v1.mHeaderTitle; // java.lang.CharSequence
        return v0;
    }

    public void addLinkMovementMethod(android.widget.TextView p0) {
        v1 = this;
        v0 = v1.mHeaderView; // android.view.View
        return v0;
    }

    public void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v0 = result;
        v0 = (android.view.MenuItem) v0;
        return v0;
    }

    public void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2, android.text.util.Linkify$MatchFilter p3, android.text.util.Linkify$TransformFilter p4) {
        v1 = this;
        androidx.appcompat.view.menu.MenuBuilder.flagActionItems(v1);
        v0 = v1.mNonActionItems; // java.util.ArrayList
        return v0;
    }

     void addLinks(android.widget.TextView p0, java.util.regex.Pattern p1, java.lang.String p2, java.lang.String[] p3, android.text.util.Linkify$MatchFilter p4, android.text.util.Linkify$TransformFilter p5) {
        v1 = this;
        v0 = v1.mOptionalIconsVisible; // boolean
        return v0;
    }

     boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2) {
        v1 = this;
        v0 = v1.mResources; // android.content.res.Resources
        return v0;
    }

    public boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2, android.text.util.Linkify$MatchFilter p3, android.text.util.Linkify$TransformFilter p4) {
        v0 = this;
        return v0;
    }

    public boolean addLinks(android.text.Spannable p0, java.util.regex.Pattern p1, java.lang.String p2, java.lang.String[] p3, android.text.util.Linkify$MatchFilter p4, android.text.util.Linkify$TransformFilter p5) {
        v4 = this;
        v0 = v4.mIsVisibleItemsStale; // boolean
        if (v0 != null) goto L_0012;
        v0 = v4.mVisibleItems; // java.util.ArrayList
        return v0;
        v0 = v4.mVisibleItems; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        v0 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_005c;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isVisible -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isVisible(v2);
        v3 = result;
        if (v3 == null) goto L_0054;
        v3 = v4.mVisibleItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v2);
        v1 = v1 + 1;
        goto L_002a;
        v1 = 0;
        v4.mIsVisibleItemsStale = v1; // boolean
        v1 = 1;
        v4.mIsActionItemsStale = v1; // boolean
        v1 = v4.mVisibleItems; // java.util.ArrayList
        return v1;
    }

    public boolean addLinks(android.widget.TextView p0, int p1) {
        v5 = this;
        v0 = v5.mOverrideVisibleItems; // boolean
        v1 = 1;
        if (v0 == null) goto L_0010;
        return v1;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v5);
        v0 = result;
        v2 = 0;
        if (v2 >= v0) goto L_0042;
        v3 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isVisible -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isVisible(v3);
        v4 = result;
        if (v4 == null) goto L_003c;
        return v1;
        v2 = v2 + 1;
        goto L_001a;
        v1 = 0;
        return v1;
    }

    public void applyLink(java.lang.String p0, int p1, int p2, android.text.Spannable p3) {
        v1 = this;
        v0 = v1.mGroupDividerEnabled; // boolean
        return v0;
    }

     java.lang.String findAddress(java.lang.String p0) {
        v1 = this;
        v0 = v1.mQwertyMode; // boolean
        return v0;
    }

    public void gatherLinks(java.util.ArrayList p0, android.text.Spannable p1, java.util.regex.Pattern p2, java.lang.String[] p3, android.text.util.Linkify$MatchFilter p4, android.text.util.Linkify$TransformFilter p5) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey(v1, v2, v3);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void gatherMapLinks(java.util.ArrayList p0, android.text.Spannable p1) {
        v1 = this;
        v0 = v1.mShortcutsVisible; // boolean
        return v0;
    }

     java.lang.String makeUrl(java.lang.String p0, java.lang.String[] p1, java.util.regex.Matcher p2, android.text.util.Linkify$TransformFilter p3) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        v1.mIsActionItemsStale = v0; // boolean
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
    }

     void pruneOverlaps(java.util.ArrayList p0, android.text.Spannable p1) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        v1.mIsVisibleItemsStale = v0; // boolean
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
    }

    public boolean shouldAddLinksFallbackToFramework() {
        v2 = this;
        v3 = v8;
        v0 = v2.mPreventDispatchingItemsChanged; // boolean
        v1 = 1;
        if (v0 != null) goto L_0026;
        if (v3 == null) goto L_001e;
        v2.mIsVisibleItemsStale = v1; // boolean
        v2.mIsActionItemsStale = v1; // boolean
        androidx.appcompat.view.menu.MenuBuilder.dispatchPresenterUpdate(v2, v3);
        goto L_0032;
        v2.mItemsChangedWhileDispatchPrevented = v1; // boolean
        if (v3 == null) goto L_0032;
        v2.mStructureChangedWhileDispatchPrevented = v1; // boolean
        return;
    }

    public void MenuBuilder(java.io.File p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.findItem(v1, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v1, v0, v3);
        v0 = result;
        return v0;
    }

    public void delete() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v1, v2, v0, v3);
        v0 = result;
        return v0;
    }

    public void failWrite(java.io.FileOutputStream p0) {
        v7 = this;
        v8 = p0;
        v9 = v16;
        v10 = v17;
        v0 = v8;
        v0 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        v1 = 0;
        if (v0 == null) goto L_00f6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isEnabled(v0);
        v2 = result;
        if (v2 != null) goto L_002a;
        goto L_00f6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.invoke -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.invoke(v0);
        v2 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getSupportActionProvider -> androidx.core.view.ActionProvider
        result = androidx.appcompat.view.menu.MenuItemImpl.getSupportActionProvider(v0);
        v3 = result;
        v4 = 1;
        if (v3 == null) goto L_0050;
        // virtual: androidx.core.view.ActionProvider.hasSubMenu -> boolean
        result = androidx.core.view.ActionProvider.hasSubMenu(v3);
        v5 = result;
        if (v5 == null) goto L_0050;
        v5 = 1;
        goto L_0052;
        v5 = 0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasCollapsibleActionView -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasCollapsibleActionView(v0);
        v6 = result;
        if (v6 == null) goto L_0074;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.expandActionView -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.expandActionView(v0);
        v1 = result;
        v2 |= v1;
        if (v2 == null) goto L_00f4;
        androidx.appcompat.view.menu.MenuBuilder.close(v7, v4);
        goto L_00f4;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v0);
        v6 = result;
        if (v6 != null) goto L_0096;
        if (v5 == null) goto L_0086;
        goto L_0096;
        v1 = v10 & 1;
        if (v1 != null) goto L_00f4;
        androidx.appcompat.view.menu.MenuBuilder.close(v7, v4);
        goto L_00f4;
        v6 = v10 & 4;
        if (v6 != null) goto L_00a4;
        androidx.appcompat.view.menu.MenuBuilder.close(v7, v1);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v0);
        v1 = result;
        if (v1 != null) goto L_00c8;
        v1 = new androidx.appcompat.view.menu.SubMenuBuilder();
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v7);
        v6 = result;
        v1 = /* new androidx.appcompat.view.menu.SubMenuBuilder(v6, v7, v0); */ androidx.appcompat.view.menu.SubMenuBuilder.<init>(v1, v6, v7, v0);
        androidx.appcompat.view.menu.MenuItemImpl.setSubMenu(v0, v1);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuItemImpl.getSubMenu(v0);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.SubMenuBuilder) v0;
        if (v5 == null) goto L_00de;
        androidx.core.view.ActionProvider.onPrepareSubMenu(v3, v1);
        // direct: androidx.appcompat.view.menu.MenuBuilder.dispatchSubMenuSelected -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.dispatchSubMenuSelected(v7, v1, v9);
        v6 = result;
        v2 |= v6;
        if (v2 != null) goto L_00f2;
        androidx.appcompat.view.menu.MenuBuilder.close(v7, v4);
        return v2;
        return v1;
    }

    public void finishWrite(java.io.FileOutputStream p0) {
        v3 = this;
        v4 = p0;
        v5 = v12;
        v6 = v13;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey(v3, v4, v5);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0026;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v3, v0, v6);
        v1 = result;
        v2 = v6 & 2;
        if (v2 == null) goto L_0036;
        v2 = 1;
        androidx.appcompat.view.menu.MenuBuilder.close(v3, v2);
        return v1;
    }

    public java.io.File getBaseFile() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findGroupIndex -> int
        result = androidx.appcompat.view.menu.MenuBuilder.findGroupIndex(v4, v5);
        v0 = result;
        if (v0 < 0) goto L_005c;
        v1 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 -= v0;
        v2 = 0;
        v3 = v2 + 1;
        if (v2 >= v1) goto L_0054;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v2);
        v2 = result;
        if (v2 != v5) goto L_0054;
        v2 = 0;
        androidx.appcompat.view.menu.MenuBuilder.removeItemAtInt(v4, v0, v2);
        v2 = v3;
        goto L_0024;
        v2 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v4, v2);
        return;
    }

    public java.io.FileInputStream openRead() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItemIndex -> int
        result = androidx.appcompat.view.menu.MenuBuilder.findItemIndex(v2, v3);
        v0 = result;
        v1 = 1;
        androidx.appcompat.view.menu.MenuBuilder.removeItemAtInt(v2, v0, v1);
        return;
    }

    public byte[] readFully() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.appcompat.view.menu.MenuBuilder.removeItemAtInt(v1, v2, v0);
        return;
    }

    public boolean sync(java.io.FileOutputStream p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_004c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.lang.ref.WeakReference) v0;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuPresenter) v0;
        if (v2 == null) goto L_0040;
        if (v2 != v5) goto L_004a;
        v3 = v4.mPresenters; // java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v3, v1);
        goto L_0014;
        return;
    }

    public void accept(java.lang.Object p0) {
        v7 = this;
        v8 = p0;
        if (v8 != null) goto L_000e;
        return;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getActionViewStatesKey -> java.lang.String
        result = androidx.appcompat.view.menu.MenuBuilder.getActionViewStatesKey(v7);
        v0 = result;
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v8, v0);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v7);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_007a;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v7, v2);
        v3 = result;
        // interface: android.view.MenuItem.getActionView -> android.view.View
        result = android.view.MenuItem.getActionView(v3);
        v4 = result;
        if (v4 == null) goto L_0056;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v5 = result;
        v6 = -1;
        if (v5 == v6) goto L_0056;
        android.view.View.restoreHierarchyState(v4, v0);
        // interface: android.view.MenuItem.hasSubMenu -> boolean
        result = android.view.MenuItem.hasSubMenu(v3);
        v5 = result;
        if (v5 == null) goto L_0074;
        // interface: android.view.MenuItem.getSubMenu -> android.view.SubMenu
        result = android.view.MenuItem.getSubMenu(v3);
        v5 = result;
        v5 = (androidx.appcompat.view.menu.SubMenuBuilder) v0;
        androidx.appcompat.view.menu.SubMenuBuilder.restoreActionViewStates(v5, v8);
        v2 = v2 + 1;
        goto L_002a;
        v2 = "android:menu:expandedactionview";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v8, v2);
        v2 = result;
        if (v2 <= 0) goto L_009e;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.findItem(v7, v2);
        v3 = result;
        if (v3 == null) goto L_009e;
        // interface: android.view.MenuItem.expandActionView -> boolean
        result = android.view.MenuItem.expandActionView(v3);
        return;
    }

    public void MenuBuilder() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.view.menu.MenuBuilder.dispatchRestoreInstanceState(v0, v1);
        return;
    }

    public void buildShortClassTag(java.lang.Object p0, java.lang.StringBuilder p1) {
        v7 = this;
        v8 = p0;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v7);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0094;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v7, v2);
        v3 = result;
        // interface: android.view.MenuItem.getActionView -> android.view.View
        result = android.view.MenuItem.getActionView(v3);
        v4 = result;
        if (v4 == null) goto L_0070;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v5 = result;
        v6 = -1;
        if (v5 == v6) goto L_0070;
        if (v0 != null) goto L_004a;
        v5 = new android.util.SparseArray();
        v5 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v5);
        v0 = v5;
        android.view.View.saveHierarchyState(v4, v0);
        // interface: android.view.MenuItem.isActionViewExpanded -> boolean
        result = android.view.MenuItem.isActionViewExpanded(v3);
        v5 = result;
        if (v5 == null) goto L_0070;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v3);
        v5 = result;
        v6 = "android:menu:expandedactionview";
        android.os.Bundle.putInt(v8, v6, v5);
        // interface: android.view.MenuItem.hasSubMenu -> boolean
        result = android.view.MenuItem.hasSubMenu(v3);
        v5 = result;
        if (v5 == null) goto L_008e;
        // interface: android.view.MenuItem.getSubMenu -> android.view.SubMenu
        result = android.view.MenuItem.getSubMenu(v3);
        v5 = result;
        v5 = (androidx.appcompat.view.menu.SubMenuBuilder) v0;
        androidx.appcompat.view.menu.SubMenuBuilder.saveActionViewStates(v5, v8);
        v2 = v2 + 1;
        goto L_0014;
        if (v0 == null) goto L_00a6;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getActionViewStatesKey -> java.lang.String
        result = androidx.appcompat.view.menu.MenuBuilder.getActionViewStatesKey(v7);
        v2 = result;
        android.os.Bundle.putSparseParcelableArray(v8, v2, v0);
        return;
    }

    public void MenuBuilder(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.view.menu.MenuBuilder.dispatchSaveInstanceState(v0, v1);
        return;
    }

    public void close() {
        v0 = this;
        v1 = v6;
        v0.mCallback = v1; // androidx.appcompat.view.menu.MenuBuilder$Callback
        return;
    }

    public void flush() {
        v0 = this;
        v1 = v6;
        v0.mCurrentMenuInfo = v1; // android.view.ContextMenu$ContextMenuInfo
        return;
    }

    public void flushBuilder() {
        v0 = this;
        v1 = v6;
        v0.mDefaultShowAsAction = v1; // int
        return v0;
    }

     void write(char[] p0, int p1, int p2) {
        v5 = this;
        v6 = p0;
        // interface: android.view.MenuItem.getGroupId -> int
        result = android.view.MenuItem.getGroupId(v6);
        v0 = result;
        v1 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v5);
        v2 = 0;
        if (v2 >= v1) goto L_0076;
        v3 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v3);
        v4 = result;
        if (v4 != v0) goto L_0070;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isExclusiveCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isExclusiveCheckable(v3);
        v4 = result;
        if (v4 != null) goto L_0052;
        goto L_0070;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isCheckable(v3);
        v4 = result;
        if (v4 != null) goto L_0060;
        goto L_0070;
        if (v3 != v6) goto L_0068;
        v4 = 1;
        goto L_006a;
        v4 = 0;
        androidx.appcompat.view.menu.MenuItemImpl.setCheckedInt(v3, v4);
        v2 = v2 + 1;
        goto L_0024;
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v5);
        return;
    }

    public void MenuBuilder() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0050;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v2);
        v3 = result;
        if (v3 != v5) goto L_004a;
        androidx.appcompat.view.menu.MenuItemImpl.setExclusiveCheckable(v2, v7);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setCheckable -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setCheckable(v2, v6);
        v1 = v1 + 1;
        goto L_001e;
        return;
    }

    public boolean equals(java.lang.Object p0, java.lang.Object p1) {
        v0 = this;
        v1 = p0;
        v0.mGroupDividerEnabled = v1; // boolean
        return;
    }

    public int hash(java.lang.Object[] p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        v0 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0046;
        v2 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v2);
        v3 = result;
        if (v3 != v5) goto L_0040;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setEnabled -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setEnabled(v2, v6);
        v1 = v1 + 1;
        goto L_001a;
        return;
    }

    public int hashCode(java.lang.Object p0) {
        v5 = this;
        v6 = p0;
        v7 = v13;
        v0 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_0050;
        v3 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v3);
        v4 = result;
        if (v4 != v6) goto L_004a;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setVisibleInt -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.setVisibleInt(v3, v7);
        v4 = result;
        if (v4 == null) goto L_004a;
        v1 = 1;
        v2 = v2 + 1;
        goto L_001c;
        if (v1 == null) goto L_005c;
        v2 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v5, v2);
        return;
    }

    protected void MenuBuilder(java.lang.Object p0, java.lang.Object p1) {
        v6 = this;
        v7 = p0;
        v1 = 0;
        v2 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v3 = v7;
        androidx.appcompat.view.menu.MenuBuilder.setHeaderInternal(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    protected androidx.core.util.Pair create(java.lang.Object p0, java.lang.Object p1) {
        v6 = this;
        v7 = p0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v5 = 0;
        v0 = v6;
        v4 = v7;
        androidx.appcompat.view.menu.MenuBuilder.setHeaderInternal(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    protected int hashCode() {
        v6 = this;
        v7 = v12;
        v2 = 0;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        androidx.appcompat.view.menu.MenuBuilder.setHeaderInternal(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    protected java.lang.String toString() {
        v6 = this;
        v7 = v12;
        v1 = 0;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v2 = v7;
        androidx.appcompat.view.menu.MenuBuilder.setHeaderInternal(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    static {
        v6 = v11;
        v7 = v12;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = 0;
        v0 = v6;
        v5 = v7;
        androidx.appcompat.view.menu.MenuBuilder.setHeaderInternal(v0, v1, v2, v3, v4, v5);
        return v6;
    }

    public void MenuBuilder() {
        v0 = this;
        v1 = v6;
        v0.mOptionalIconsVisible = v1; // boolean
        return;
    }

    public java.lang.Object acquire() {
        v0 = this;
        v1 = v6;
        v0.mOverrideVisibleItems = v1; // boolean
        return;
    }

    public boolean release(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v1.mQwertyMode = v2; // boolean
        v0 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
    }

    public void MenuBuilder(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mShortcutsVisible; // boolean
        if (v0 != v2) goto L_0012;
        return;
        androidx.appcompat.view.menu.MenuBuilder.setShortcutsVisibleInner(v1, v2);
        v0 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return;
    }

    public boolean isInPool(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
    }

    public boolean release(java.lang.Object p0) {
        v2 = this;
        v0 = 0;
        v2.mPreventDispatchingItemsChanged = v0; // boolean
        v1 = v2.mItemsChangedWhileDispatchPrevented; // boolean
        if (v1 == null) goto L_0020;
        v2.mItemsChangedWhileDispatchPrevented = v0; // boolean
        v0 = v2.mStructureChangedWhileDispatchPrevented; // boolean
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v2, v0);
        return;
    }

    public void MenuBuilder(int p0) {
        v1 = this;
        v0 = v1.mPreventDispatchingItemsChanged; // boolean
        if (v0 != null) goto L_001c;
        v0 = 1;
        v1.mPreventDispatchingItemsChanged = v0; // boolean
        v0 = 0;
        v1.mItemsChangedWhileDispatchPrevented = v0; // boolean
        v1.mStructureChangedWhileDispatchPrevented = v0; // boolean
        return;
    }

}
